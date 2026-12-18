package defpackage;

import android.view.View;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.Extras;
import coil3.Image_androidKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import coil3.util.ContextsKt;
import com.lenovo.quantum.sdk.DebugSseQuantumClient;
import com.motorola.buds.core.database.entities.GeminiMetricsEntity;
import com.motorola.buds.core.firmware.FirmwareUtils;
import com.motorola.budslib.kmp.bluetooth.gatt.GattCallbackDispatcher;
import com.motorola.budslib.kmp.sdk.constant.configs.CheckpointActionData;
import com.motorola.metrics.entity.MetricsEntity;
import com.motorola.motobuds.R;
import com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions;
import com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment;
import com.motorola.otalib.downloadservice.dataobjects.builders.DownloadRequestBuilder;
import com.motorola.otalib.main.InstallStatusInfo;
import io.ktor.client.HttpClient;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.plugins.DefaultTransformKt;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.SaveBodyPluginConfig;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.cache.HttpCache;
import io.ktor.client.plugins.cache.HttpCacheEntry;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import io.ktor.client.plugins.sse.SSEConfig;
import io.ktor.http.ContentType;
import io.ktor.http.CookieKt;
import io.ktor.http.CookieUtilsKt;
import io.ktor.http.FileContentTypeKt;
import io.ktor.util.AttributeKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u4 implements Function1 {
    public final /* synthetic */ int f;

    public /* synthetic */ u4(int i) {
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) throws Exception {
        int i = this.f;
        Unit unit = Unit.a;
        switch (i) {
            case 0:
                return Boolean.valueOf(CookieUtilsKt.a(((Character) obj).charValue()));
            case 1:
                MatchResult matchResult = (MatchResult) obj;
                Set set = CookieKt.a;
                matchResult.getClass();
                MatchGroup matchGroupC = matchResult.getC().c(2);
                String str = matchGroupC != null ? matchGroupC.a : "";
                MatchGroup matchGroupC2 = matchResult.getC().c(4);
                return new Pair(str, matchGroupC2 != null ? matchGroupC2.a : "");
            case 2:
                Pair pair = (Pair) obj;
                Set set2 = CookieKt.a;
                pair.getClass();
                String str2 = (String) pair.g;
                if (StringsKt.S(str2, "\"", false) && StringsKt.t(str2, "\"", false)) {
                    return new Pair(pair.f, StringsKt.K(str2));
                }
                return pair;
            case 3:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof CoroutineDispatcher) {
                    return (CoroutineDispatcher) element;
                }
                return null;
            case 4:
                MetricsEntity metricsEntity = (MetricsEntity) obj;
                metricsEntity.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tag", metricsEntity.getTag());
                jSONObject.put("event", metricsEntity.getEvent());
                jSONObject.put("deviceTs", metricsEntity.getMetricTimestamp());
                jSONObject.put("tz", metricsEntity.getMetricTimezone());
                jSONObject.put("version", metricsEntity.getMetricsVersion());
                String string = jSONObject.toString();
                string.getClass();
                byte[] bytes = string.getBytes(Charsets.a);
                bytes.getClass();
                return Integer.valueOf(bytes.length);
            case 5:
                return unit;
            case 6:
                return DebugSseQuantumClient.client$lambda$0$0((SSEConfig) obj);
            case 7:
                String str3 = (String) obj;
                Map map = DeviceStateAppFunctions.c;
                str3.getClass();
                return "\"" + str3 + "\"";
            case 8:
                ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
                AttributeKey attributeKey = DoubleReceivePluginKt.a;
                clientPluginBuilder.getClass();
                ((SaveBodyPluginConfig) clientPluginBuilder.b).getClass();
                DoubleReceivePluginKt.a().i("The SaveBodyPlugin plugin is deprecated and can be safely removed. Request bodies are now saved in memory by default for all non-streaming responses.");
                return unit;
            case 9:
                JsonBuilder jsonBuilder = (JsonBuilder) obj;
                int i2 = DownloadRequestBuilder.a;
                jsonBuilder.getClass();
                jsonBuilder.b = true;
                return unit;
            case 10:
                CoroutineContext.Element element2 = (CoroutineContext.Element) obj;
                if (element2 instanceof ExecutorCoroutineDispatcher) {
                    return (ExecutorCoroutineDispatcher) element2;
                }
                return null;
            case 11:
                Pair pair2 = (Pair) obj;
                Lazy lazy = FileContentTypeKt.a;
                pair2.getClass();
                return new Pair((ContentType) pair2.g, (String) pair2.f);
            case 12:
                return ((CheckpointActionData) obj).d;
            case 13:
                String str4 = FirmwareUpdateFragment.C0;
                ((View) obj).getClass();
                return unit;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                JsonBuilder jsonBuilder2 = (JsonBuilder) obj;
                Json json = FirmwareUtils.a;
                jsonBuilder2.getClass();
                jsonBuilder2.b = true;
                jsonBuilder2.c = true;
                return unit;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                return obj;
            case 16:
                ((CreationExtras) obj).getClass();
                return new FragmentNavigator.ClearEntryStateViewModel();
            case 17:
                Pair pair3 = (Pair) obj;
                pair3.getClass();
                return (String) pair3.f;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                Byte b = (Byte) obj;
                b.byteValue();
                int i3 = GattCallbackDispatcher.n;
                return String.format("%02X", Arrays.copyOf(new Object[]{b}, 1));
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("DELETE FROM gemini_metrics_table");
                try {
                    sQLiteStatementS1.J1();
                    return Integer.valueOf(SQLiteConnectionUtil.b(sQLiteConnection));
                } finally {
                    sQLiteStatementS1.close();
                }
            case 20:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                SQLiteStatement sQLiteStatementS2 = sQLiteConnection2.S1("SELECT * FROM gemini_metrics_table");
                try {
                    int iC = SQLiteStatementUtil.c(sQLiteStatementS2, "br_edr_address");
                    int iC2 = SQLiteStatementUtil.c(sQLiteStatementS2, "nc_success_cnt");
                    int iC3 = SQLiteStatementUtil.c(sQLiteStatementS2, "nc_fail_cnt");
                    int iC4 = SQLiteStatementUtil.c(sQLiteStatementS2, "vb_success_cnt");
                    int iC5 = SQLiteStatementUtil.c(sQLiteStatementS2, "vb_fail_cnt");
                    int iC6 = SQLiteStatementUtil.c(sQLiteStatementS2, "dc_success_cnt");
                    int iC7 = SQLiteStatementUtil.c(sQLiteStatementS2, "dc_fail_cnt");
                    int iC8 = SQLiteStatementUtil.c(sQLiteStatementS2, "ie_success_cnt");
                    int iC9 = SQLiteStatementUtil.c(sQLiteStatementS2, "ie_fail_cnt");
                    int iC10 = SQLiteStatementUtil.c(sQLiteStatementS2, "ct_success_cnt");
                    int iC11 = SQLiteStatementUtil.c(sQLiteStatementS2, "ct_fail_cnt");
                    int iC12 = SQLiteStatementUtil.c(sQLiteStatementS2, "cr_success_cnt");
                    int iC13 = SQLiteStatementUtil.c(sQLiteStatementS2, "cr_fail_cnt");
                    int iC14 = SQLiteStatementUtil.c(sQLiteStatementS2, "eq_success_cnt");
                    int iC15 = SQLiteStatementUtil.c(sQLiteStatementS2, "eq_fail_cnt");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementS2.J1()) {
                        int i4 = iC14;
                        ArrayList arrayList2 = arrayList;
                        int i5 = iC2;
                        int i6 = iC3;
                        int i7 = iC4;
                        int i8 = iC5;
                        int i9 = iC15;
                        arrayList2.add(new GeminiMetricsEntity(sQLiteStatementS2.a1(iC), (int) sQLiteStatementS2.getLong(iC2), (int) sQLiteStatementS2.getLong(iC3), (int) sQLiteStatementS2.getLong(iC4), (int) sQLiteStatementS2.getLong(iC5), (int) sQLiteStatementS2.getLong(iC6), (int) sQLiteStatementS2.getLong(iC7), (int) sQLiteStatementS2.getLong(iC8), (int) sQLiteStatementS2.getLong(iC9), (int) sQLiteStatementS2.getLong(iC10), (int) sQLiteStatementS2.getLong(iC11), (int) sQLiteStatementS2.getLong(iC12), (int) sQLiteStatementS2.getLong(iC13), (int) sQLiteStatementS2.getLong(i4), (int) sQLiteStatementS2.getLong(i9)));
                        iC14 = i4;
                        iC4 = i7;
                        iC15 = i9;
                        iC2 = i5;
                        iC5 = i8;
                        arrayList = arrayList2;
                        iC3 = i6;
                    }
                    ArrayList arrayList3 = arrayList;
                    sQLiteStatementS2.close();
                    return arrayList3;
                } catch (Throwable th) {
                    sQLiteStatementS2.close();
                    throw th;
                }
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                CachedResponseData cachedResponseData = (CachedResponseData) obj;
                AttributeKey attributeKey2 = HttpCache.e;
                cachedResponseData.getClass();
                return cachedResponseData.g;
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                HttpCacheEntry httpCacheEntry = (HttpCacheEntry) obj;
                httpCacheEntry.getClass();
                return httpCacheEntry.d;
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                HttpClient httpClient = (HttpClient) obj;
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = HttpClient.p;
                httpClient.getClass();
                DefaultTransformKt.a(httpClient);
                return unit;
            case 24:
                ((HttpClientEngineConfig) obj).getClass();
                return unit;
            case 25:
                obj.getClass();
                return unit;
            case 26:
                Extras.Key key = ImageRequests_androidKt.a;
                return Image_androidKt.b(ContextsKt.a(((ImageRequest) obj).a, R.drawable.buds_detail_bg));
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                Extras.Key key2 = ImageRequests_androidKt.a;
                return Image_androidKt.b(ContextsKt.a(((ImageRequest) obj).a, R.drawable.buds_detail_bg));
            case 28:
                Extras.Key key3 = ImageRequests_androidKt.a;
                return Image_androidKt.b(ContextsKt.a(((ImageRequest) obj).a, R.drawable.buds_detail_bg));
            default:
                JsonBuilder jsonBuilder3 = (JsonBuilder) obj;
                InstallStatusInfo.Companion companion = InstallStatusInfo.Companion;
                jsonBuilder3.getClass();
                jsonBuilder3.a = true;
                return unit;
        }
    }
}
