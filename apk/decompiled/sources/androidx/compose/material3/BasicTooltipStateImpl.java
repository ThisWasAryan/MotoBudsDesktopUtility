package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/BasicTooltipStateImpl;", "Landroidx/compose/material3/BasicTooltipState;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class BasicTooltipStateImpl implements BasicTooltipState {
    public CancellableContinuationImpl a;

    @Override // androidx.compose.material3.BasicTooltipState
    public final Object a(MutatePriority mutatePriority, SuspendLambda suspendLambda) {
        new BasicTooltipStateImpl$show$2(this, new BasicTooltipStateImpl$show$cancellableShow$1(this, null), null);
        throw null;
    }

    @Override // androidx.compose.material3.BasicTooltipState
    public final void b() throws DispatchException {
        CancellableContinuationImpl cancellableContinuationImpl = this.a;
        if (cancellableContinuationImpl != null) {
            cancellableContinuationImpl.b(null);
        }
    }

    @Override // androidx.compose.material3.BasicTooltipState
    public final void dismiss() {
        throw null;
    }

    @Override // androidx.compose.material3.BasicTooltipState
    public final boolean isVisible() {
        throw null;
    }
}
