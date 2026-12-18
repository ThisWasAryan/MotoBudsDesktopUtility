package com.motorola.motobuds.cloudcmf;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.ListenableWorker;
import com.google.gson.Gson;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.features.BudsFeaturesConfig;
import com.motorola.motobuds.features.FeaturesConfigManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/work/ListenableWorker$Result;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.cloudcmf.DailyFeatureSyncWorker$doWork$2", f = "DailyFeatureSyncWorker.kt", l = {}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class DailyFeatureSyncWorker$doWork$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object> {
    public final /* synthetic */ DailyFeatureSyncWorker j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyFeatureSyncWorker$doWork$2(DailyFeatureSyncWorker dailyFeatureSyncWorker, Continuation continuation) {
        super(2, continuation);
        this.j = dailyFeatureSyncWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DailyFeatureSyncWorker$doWork$2(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DailyFeatureSyncWorker$doWork$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String version;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        Log.d("DailySync", "DailyFeatureSyncWorker started executing.");
        try {
            AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
            URL url = new URL("https://d2xbblc68nqw6k.cloudfront.net/".concat("buds_features.json"));
            Log.d("DailySync", "Downloading features JSON file from: " + url + " (Encryption enabled: false)");
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setReadTimeout(20000);
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    Log.e("DailySync", "Server error while downloading JSON. Response Code: " + responseCode);
                    ListenableWorker.Result.Retry retry = new ListenableWorker.Result.Retry();
                    httpURLConnection.disconnect();
                    return retry;
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    inputStream.getClass();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.a), 8192);
                    try {
                        String strA = TextStreamsKt.a(bufferedReader);
                        bufferedReader.close();
                        inputStream.close();
                        httpURLConnection.disconnect();
                        BudsFeaturesConfig budsFeaturesConfig = (BudsFeaturesConfig) new Gson().b(BudsFeaturesConfig.class, strA);
                        String version2 = budsFeaturesConfig.getVersion();
                        FeaturesConfigManager featuresConfigManager = this.j.h.b;
                        if (featuresConfigManager.b == null) {
                            featuresConfigManager.f();
                        }
                        BudsFeaturesConfig budsFeaturesConfig2 = featuresConfigManager.b;
                        if (budsFeaturesConfig2 == null || (version = budsFeaturesConfig2.getVersion()) == null) {
                            version = "0.0";
                        }
                        if (version2.compareTo(version) > 0) {
                            Log.d("DailySync", "New version detected (" + version2 + " > " + version + "). Updating local buds_features file");
                            ArrayList arrayListC = this.j.h.c();
                            FilesKt.b(new File(this.j.g.getCacheDir(), "buds_features.json"), strA);
                            FeaturesConfigManager featuresConfigManager2 = this.j.h.b;
                            featuresConfigManager2.b = null;
                            featuresConfigManager2.f();
                            ArrayList arrayListC2 = DailyFeatureSyncWorker.c(this.j, arrayListC, budsFeaturesConfig.getDevices());
                            if (arrayListC2.isEmpty()) {
                                Log.d("DailySync", "No new assets found to download");
                            }
                            DailyFeatureSyncWorker dailyFeatureSyncWorker = this.j;
                            int size = arrayListC2.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayListC2.get(i);
                                i++;
                                AssetInfo assetInfo = (AssetInfo) obj2;
                                Log.i("DailySync", "New asset detected! Triggering download for Model: " + assetInfo.a + ", Color: " + assetInfo.b);
                                AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
                                AssetManagerUtil.a.k(dailyFeatureSyncWorker.g, AssetManagerUtil.MODEL.Companion.b(assetInfo.a, 2, assetInfo.c), assetInfo.b);
                            }
                            Log.i("DailySync", "Successfully updated buds_features.json from version " + version + " to " + version2);
                        } else if (version.compareTo(version2) > 0) {
                            Log.i("DailySync", "Local version (" + version + ") is HIGHER than cloud (" + version2 + "). Hence, ignoring outdated cloud version");
                        } else {
                            Log.i("DailySync", "Local version (" + version + ") is up to date. Skipping update.");
                        }
                        return ListenableWorker.Result.a();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.a(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.a(inputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                httpURLConnection.disconnect();
                throw th5;
            }
        } catch (Exception e) {
            Log.e("DailySync", "DailyFeatureSyncWorker failed to sync features JSON", e);
            return new ListenableWorker.Result.Retry();
        }
    }
}
