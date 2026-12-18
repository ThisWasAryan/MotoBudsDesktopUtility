package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.ExceptionsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class Recomposer$broadcastFrameClock$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Recomposer g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$broadcastFrameClock$1(Recomposer recomposer) {
        super(0);
        this.g = recomposer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CancellableContinuation cancellableContinuationX;
        Recomposer recomposer = this.g;
        synchronized (recomposer.b) {
            cancellableContinuationX = recomposer.x();
            if (((Recomposer.State) recomposer.s.getValue()).compareTo(Recomposer.State.g) <= 0) {
                throw ExceptionsKt.a("Recomposer shutdown; frame clock awaiter will never resume", recomposer.d);
            }
        }
        if (cancellableContinuationX != null) {
            ((CancellableContinuationImpl) cancellableContinuationX).resumeWith(Unit.a);
        }
        return Unit.a;
    }
}
