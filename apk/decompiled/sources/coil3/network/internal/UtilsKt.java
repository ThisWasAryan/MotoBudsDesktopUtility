package coil3.network.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.network.NetworkResponseBody;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"coil-network-core_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UtilsKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(NetworkResponseBody networkResponseBody, ContinuationImpl continuationImpl) {
        UtilsKt$readBuffer$1 utilsKt$readBuffer$1;
        NetworkResponseBody networkResponseBody2;
        Throwable th;
        Buffer buffer;
        if (continuationImpl instanceof UtilsKt$readBuffer$1) {
            utilsKt$readBuffer$1 = (UtilsKt$readBuffer$1) continuationImpl;
            int i = utilsKt$readBuffer$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                utilsKt$readBuffer$1.l = i - Integer.MIN_VALUE;
            } else {
                utilsKt$readBuffer$1 = new UtilsKt$readBuffer$1(continuationImpl);
            }
        } else {
            utilsKt$readBuffer$1 = new UtilsKt$readBuffer$1(continuationImpl);
        }
        Object obj = utilsKt$readBuffer$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = utilsKt$readBuffer$1.l;
        if (i2 != 0) {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            buffer = utilsKt$readBuffer$1.j;
            networkResponseBody2 = utilsKt$readBuffer$1.i;
            try {
                ResultKt.b(obj);
                AutoCloseableKt.a(networkResponseBody2, null);
                return buffer;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    AutoCloseableKt.a(networkResponseBody2, th);
                    throw th3;
                }
            }
        }
        ResultKt.b(obj);
        try {
            Buffer buffer2 = new Buffer();
            utilsKt$readBuffer$1.i = networkResponseBody;
            utilsKt$readBuffer$1.j = buffer2;
            utilsKt$readBuffer$1.l = 1;
            networkResponseBody.v(buffer2);
            if (Unit.a == coroutineSingletons) {
                return coroutineSingletons;
            }
            networkResponseBody2 = networkResponseBody;
            buffer = buffer2;
            AutoCloseableKt.a(networkResponseBody2, null);
            return buffer;
        } catch (Throwable th4) {
            networkResponseBody2 = networkResponseBody;
            th = th4;
            throw th;
        }
    }
}
