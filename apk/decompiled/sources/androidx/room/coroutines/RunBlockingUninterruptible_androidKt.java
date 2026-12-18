package androidx.room.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"room-runtime"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class RunBlockingUninterruptible_androidKt {
    public static final Object a(Function2 function2) {
        Thread.interrupted();
        return BuildersKt.d(EmptyCoroutineContext.f, new RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1(function2, null));
    }
}
