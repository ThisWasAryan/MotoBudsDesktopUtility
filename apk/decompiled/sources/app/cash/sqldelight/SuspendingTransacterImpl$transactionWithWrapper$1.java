package app.cash.sqldelight;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "app.cash.sqldelight.SuspendingTransacterImpl", f = "Transacter.kt", l = {397, 407, 412, 412, 412}, m = "transactionWithWrapper")
final class SuspendingTransacterImpl$transactionWithWrapper$1<R> extends ContinuationImpl {
    public /* synthetic */ Object i;
    public int j;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.j |= Integer.MIN_VALUE;
        throw null;
    }
}
