package coil3.network.okhttp.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.network.NetworkClient;
import coil3.network.NetworkRequest;
import coil3.network.NetworkResponse;
import defpackage.j;
import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/network/okhttp/internal/CallFactoryNetworkClient;", "Lcoil3/network/NetworkClient;", "callFactory", "Lokhttp3/Call$Factory;", "coil-network-okhttp"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@JvmInline
public final class CallFactoryNetworkClient implements NetworkClient {
    public final OkHttpClient a;

    public /* synthetic */ CallFactoryNetworkClient(OkHttpClient okHttpClient) {
        this.a = okHttpClient;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object b(OkHttpClient okHttpClient, NetworkRequest networkRequest, Function2 function2, ContinuationImpl continuationImpl) throws IOException {
        CallFactoryNetworkClient$executeRequest$1 callFactoryNetworkClient$executeRequest$1;
        Function2 function3;
        Closeable closeable;
        Throwable th;
        Closeable closeable2;
        if (continuationImpl instanceof CallFactoryNetworkClient$executeRequest$1) {
            callFactoryNetworkClient$executeRequest$1 = (CallFactoryNetworkClient$executeRequest$1) continuationImpl;
            int i = callFactoryNetworkClient$executeRequest$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                callFactoryNetworkClient$executeRequest$1.l = i - Integer.MIN_VALUE;
            } else {
                callFactoryNetworkClient$executeRequest$1 = new CallFactoryNetworkClient$executeRequest$1(continuationImpl);
            }
        } else {
            callFactoryNetworkClient$executeRequest$1 = new CallFactoryNetworkClient$executeRequest$1(continuationImpl);
        }
        Object objB = callFactoryNetworkClient$executeRequest$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = callFactoryNetworkClient$executeRequest$1.l;
        if (i2 == 0) {
            ResultKt.b(objB);
            callFactoryNetworkClient$executeRequest$1.i = function2;
            callFactoryNetworkClient$executeRequest$1.j = okHttpClient;
            callFactoryNetworkClient$executeRequest$1.l = 1;
            objB = UtilsKt.b(networkRequest, callFactoryNetworkClient$executeRequest$1);
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable2 = (Closeable) callFactoryNetworkClient$executeRequest$1.i;
                try {
                    ResultKt.b(objB);
                    CloseableKt.a(closeable2, null);
                    return objB;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.a(closeable2, th);
                        throw th3;
                    }
                }
            }
            function3 = (Function2) callFactoryNetworkClient$executeRequest$1.i;
            ResultKt.b(objB);
            closeable = (Closeable) objB;
            try {
                NetworkResponse networkResponseA = UtilsKt.a((Response) closeable);
                callFactoryNetworkClient$executeRequest$1.i = closeable;
                callFactoryNetworkClient$executeRequest$1.l = 3;
                objB = function3.invoke(networkResponseA, callFactoryNetworkClient$executeRequest$1);
                if (objB != coroutineSingletons) {
                    closeable2 = closeable;
                    CloseableKt.a(closeable2, null);
                    return objB;
                }
                return coroutineSingletons;
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
                throw th;
            }
        }
        okHttpClient = callFactoryNetworkClient$executeRequest$1.j;
        function2 = (Function2) callFactoryNetworkClient$executeRequest$1.i;
        ResultKt.b(objB);
        RealCall realCallA = okHttpClient.a((Request) objB);
        callFactoryNetworkClient$executeRequest$1.i = function2;
        callFactoryNetworkClient$executeRequest$1.j = null;
        callFactoryNetworkClient$executeRequest$1.l = 2;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(callFactoryNetworkClient$executeRequest$1));
        cancellableContinuationImpl.r();
        ContinuationCallback continuationCallback = new ContinuationCallback(realCallA, cancellableContinuationImpl);
        realCallA.d(continuationCallback);
        cancellableContinuationImpl.t(continuationCallback);
        objB = cancellableContinuationImpl.q();
        if (objB != coroutineSingletons) {
            function3 = function2;
            closeable = (Closeable) objB;
            NetworkResponse networkResponseA2 = UtilsKt.a((Response) closeable);
            callFactoryNetworkClient$executeRequest$1.i = closeable;
            callFactoryNetworkClient$executeRequest$1.l = 3;
            objB = function3.invoke(networkResponseA2, callFactoryNetworkClient$executeRequest$1);
            if (objB != coroutineSingletons) {
                closeable2 = closeable;
                CloseableKt.a(closeable2, null);
                return objB;
            }
        }
        return coroutineSingletons;
    }

    @Override // coil3.network.NetworkClient
    public final Object a(NetworkRequest networkRequest, Function2 function2, Continuation continuation) {
        return b(this.a, networkRequest, function2, (ContinuationImpl) continuation);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CallFactoryNetworkClient) {
            return this.a == ((CallFactoryNetworkClient) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CallFactoryNetworkClient(callFactory=" + this.a + ')';
    }
}
