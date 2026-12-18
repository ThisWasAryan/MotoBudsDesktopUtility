package androidx.compose.foundation;

import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.PointerInputModifierNode;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/HoverableNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class HoverableNode extends Modifier.Node implements PointerInputModifierNode {
    public MutableInteractionSource s;
    public HoverInteraction.Enter t;

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        P1();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N1(ContinuationImpl continuationImpl) {
        HoverableNode$emitEnter$1 hoverableNode$emitEnter$1;
        HoverInteraction.Enter enter;
        if (continuationImpl instanceof HoverableNode$emitEnter$1) {
            hoverableNode$emitEnter$1 = (HoverableNode$emitEnter$1) continuationImpl;
            int i = hoverableNode$emitEnter$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                hoverableNode$emitEnter$1.m = i - Integer.MIN_VALUE;
            } else {
                hoverableNode$emitEnter$1 = new HoverableNode$emitEnter$1(this, continuationImpl);
            }
        } else {
            hoverableNode$emitEnter$1 = new HoverableNode$emitEnter$1(this, continuationImpl);
        }
        Object obj = hoverableNode$emitEnter$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = hoverableNode$emitEnter$1.m;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (this.t == null) {
                enter = new HoverInteraction.Enter();
                MutableInteractionSource mutableInteractionSource = this.s;
                hoverableNode$emitEnter$1.i = this;
                hoverableNode$emitEnter$1.j = enter;
                hoverableNode$emitEnter$1.m = 1;
                if (mutableInteractionSource.a(enter, hoverableNode$emitEnter$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        HoverInteraction.Enter enter2 = hoverableNode$emitEnter$1.j;
        HoverableNode hoverableNode = (HoverableNode) hoverableNode$emitEnter$1.i;
        ResultKt.b(obj);
        enter = enter2;
        this = hoverableNode;
        this.t = enter;
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O1(ContinuationImpl continuationImpl) {
        HoverableNode$emitExit$1 hoverableNode$emitExit$1;
        if (continuationImpl instanceof HoverableNode$emitExit$1) {
            hoverableNode$emitExit$1 = (HoverableNode$emitExit$1) continuationImpl;
            int i = hoverableNode$emitExit$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                hoverableNode$emitExit$1.l = i - Integer.MIN_VALUE;
            } else {
                hoverableNode$emitExit$1 = new HoverableNode$emitExit$1(this, continuationImpl);
            }
        } else {
            hoverableNode$emitExit$1 = new HoverableNode$emitExit$1(this, continuationImpl);
        }
        Object obj = hoverableNode$emitExit$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = hoverableNode$emitExit$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            HoverInteraction.Enter enter = this.t;
            if (enter != null) {
                HoverInteraction.Exit exit = new HoverInteraction.Exit(enter);
                MutableInteractionSource mutableInteractionSource = this.s;
                hoverableNode$emitExit$1.i = this;
                hoverableNode$emitExit$1.l = 1;
                if (mutableInteractionSource.a(exit, hoverableNode$emitExit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = (HoverableNode) hoverableNode$emitExit$1.i;
        ResultKt.b(obj);
        this.t = null;
        return Unit.a;
    }

    public final void P1() {
        HoverInteraction.Enter enter = this.t;
        if (enter != null) {
            this.s.b(new HoverInteraction.Exit(enter));
            this.t = null;
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void k0(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        if (pointerEventPass == PointerEventPass.g) {
            int i = pointerEvent.d;
            if (i == 4) {
                BuildersKt.c(B1(), null, null, new HoverableNode$onPointerEvent$1(this, null), 3);
            } else if (i == 5) {
                BuildersKt.c(B1(), null, null, new HoverableNode$onPointerEvent$2(this, null), 3);
            }
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void n0() {
        P1();
    }
}
