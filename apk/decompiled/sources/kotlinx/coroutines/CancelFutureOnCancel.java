package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.ScheduledFuture;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/CancelFutureOnCancel;", "Lkotlinx/coroutines/CancelHandler;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class CancelFutureOnCancel implements CancelHandler {
    public final ScheduledFuture f;

    public CancelFutureOnCancel(ScheduledFuture scheduledFuture) {
        this.f = scheduledFuture;
    }

    @Override // kotlinx.coroutines.CancelHandler
    public final void d(Throwable th) {
        this.f.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.f + ']';
    }
}
