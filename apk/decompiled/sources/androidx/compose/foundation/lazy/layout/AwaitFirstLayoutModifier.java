package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
import androidx.compose.ui.node.NodeCoordinator;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "Landroidx/compose/ui/layout/OnGloballyPositionedModifier;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AwaitFirstLayoutModifier implements OnGloballyPositionedModifier {
    public boolean f;
    public SafeContinuation g;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        AwaitFirstLayoutModifier$waitForFirstLayout$1 awaitFirstLayoutModifier$waitForFirstLayout$1;
        SafeContinuation safeContinuation;
        if (continuationImpl instanceof AwaitFirstLayoutModifier$waitForFirstLayout$1) {
            awaitFirstLayoutModifier$waitForFirstLayout$1 = (AwaitFirstLayoutModifier$waitForFirstLayout$1) continuationImpl;
            int i = awaitFirstLayoutModifier$waitForFirstLayout$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                awaitFirstLayoutModifier$waitForFirstLayout$1.l = i - Integer.MIN_VALUE;
            } else {
                awaitFirstLayoutModifier$waitForFirstLayout$1 = new AwaitFirstLayoutModifier$waitForFirstLayout$1(this, continuationImpl);
            }
        } else {
            awaitFirstLayoutModifier$waitForFirstLayout$1 = new AwaitFirstLayoutModifier$waitForFirstLayout$1(this, continuationImpl);
        }
        Object obj = awaitFirstLayoutModifier$waitForFirstLayout$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = awaitFirstLayoutModifier$waitForFirstLayout$1.l;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (!this.f) {
                SafeContinuation safeContinuation2 = this.g;
                awaitFirstLayoutModifier$waitForFirstLayout$1.i = safeContinuation2;
                awaitFirstLayoutModifier$waitForFirstLayout$1.l = 1;
                SafeContinuation safeContinuation3 = new SafeContinuation(IntrinsicsKt.b(awaitFirstLayoutModifier$waitForFirstLayout$1), CoroutineSingletons.g);
                this.g = safeContinuation3;
                if (safeContinuation3.a() == coroutineSingletons) {
                    return coroutineSingletons;
                }
                safeContinuation = safeContinuation2;
            }
            return unit;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        safeContinuation = awaitFirstLayoutModifier$waitForFirstLayout$1.i;
        ResultKt.b(obj);
        if (safeContinuation != null) {
            safeContinuation.resumeWith(unit);
        }
        return unit;
    }

    @Override // androidx.compose.ui.layout.OnGloballyPositionedModifier
    public final void x(NodeCoordinator nodeCoordinator) {
        if (this.f) {
            return;
        }
        this.f = true;
        SafeContinuation safeContinuation = this.g;
        if (safeContinuation != null) {
            safeContinuation.resumeWith(Unit.a);
        }
        this.g = null;
    }
}
