package com.motorola.motobuds.ui.activity;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.nio.charset.Charset;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.RealCall;
import okio.BufferedSource;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$fetchVersion$2", f = "HomeActivity.kt", l = {}, m = "invokeSuspend", v = 2)
final class HomeActivity$fetchVersion$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Long>>, Object> {
    public final /* synthetic */ String j;
    public final /* synthetic */ HomeActivity k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$fetchVersion$2(String str, HomeActivity homeActivity, String str2, Continuation continuation) {
        super(2, continuation);
        this.j = str;
        this.k = homeActivity;
        this.l = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeActivity$fetchVersion$2(this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivity$fetchVersion$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[Catch: all -> 0x00a2, TRY_ENTER, TryCatch #0 {all -> 0x00a2, blocks: (B:14:0x005c, B:16:0x0062, B:18:0x0072, B:20:0x007b, B:30:0x0091, B:27:0x0089, B:29:0x008f), top: B:54:0x005c, outer: #4 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v22 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        Charset charsetForName;
        String str;
        String str2 = this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        try {
            Request.Builder builder = new Request.Builder();
            builder.c(this.j);
            Request request = new Request(builder);
            OkHttpClient okHttpClient = this.k.W;
            String th = null;
            if (okHttpClient == null) {
                Intrinsics.f("httpClient");
                throw null;
            }
            int i = 0;
            Response responseF = new RealCall(okHttpClient, request, false).f();
            if (!responseF.u) {
                return new Result(new Result.Failure(new Exception(str2 + " API failed: " + responseF.i)));
            }
            ResponseBody responseBody = responseF.l;
            if (responseBody != null) {
                BufferedSource bufferedSourceI1 = responseBody.I1();
                try {
                    MediaType g = responseBody.getG();
                    if (g != null) {
                        Regex regex = MediaType.c;
                        String[] strArr = g.b;
                        int iA = ProgressionUtilKt.a(0, strArr.length - 1, 2);
                        if (iA < 0) {
                            str = null;
                            break;
                        }
                        while (true) {
                            if (!StringsKt.w(strArr[i], "charset", true)) {
                                if (i == iA) {
                                    str = null;
                                    break;
                                }
                                i += 2;
                            } else {
                                str = strArr[i + 1];
                                break;
                            }
                        }
                        if (str == null) {
                            charsetForName = null;
                        } else {
                            try {
                                charsetForName = Charset.forName(str);
                            } catch (IllegalArgumentException unused) {
                                charsetForName = null;
                            }
                        }
                        if (charsetForName == null) {
                            charsetForName = Charsets.a;
                        }
                    } else {
                        charsetForName = Charsets.a;
                    }
                    String strR0 = bufferedSourceI1.R0(_UtilJvmKt.f(bufferedSourceI1, charsetForName));
                    try {
                        bufferedSourceI1.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    String str3 = th;
                    th = strR0;
                    th = str3;
                } catch (Throwable th3) {
                    th = th3;
                    if (bufferedSourceI1 != null) {
                        try {
                            bufferedSourceI1.close();
                        } catch (Throwable th4) {
                            ExceptionsKt.a(th, th4);
                        }
                    }
                }
                if (th != 0) {
                    throw th;
                }
                if (th != null) {
                    String string = new JSONObject(th).getJSONObject("data").getJSONObject("appInfo").getString("versioncode");
                    string.getClass();
                    long j = Long.parseLong(string);
                    Log.d(HomeActivity.c0, str2 + " version: " + j);
                    failure = new Long(j);
                }
            }
            return new Result(new Result.Failure(new Exception("Empty body")));
        } catch (Exception e) {
            Log.e(HomeActivity.c0, str2 + " error: " + e.getMessage());
            failure = new Result.Failure(e);
        }
        return new Result(failure);
    }
}
