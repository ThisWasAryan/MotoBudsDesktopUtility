package androidx.compose.foundation.gestures;

import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/gestures/AbstractDraggableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class AbstractDraggableNode extends DelegatingNode implements PointerInputModifierNode, CompositionLocalConsumerModifierNode {
    public boolean A;
    public final Function1 B = new Function1<PointerInputChange, Boolean>() { // from class: androidx.compose.foundation.gestures.AbstractDraggableNode$_canDrag$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            return (Boolean) this.g.u.i((PointerInputChange) obj);
        }
    };
    public final Function0 C = new Function0<Boolean>() { // from class: androidx.compose.foundation.gestures.AbstractDraggableNode$_startDragImmediately$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return (Boolean) this.g.x.invoke();
        }
    };
    public final VelocityTracker D = new VelocityTracker();
    public boolean E;
    public final SuspendingPointerInputModifierNode F;
    public final BufferedChannel G;
    public DragInteraction.Start H;
    public Function1 u;
    public boolean v;
    public MutableInteractionSource w;
    public Function0 x;
    public Function3 y;
    public Function3 z;

    public AbstractDraggableNode(Function1 function1, boolean z, MutableInteractionSource mutableInteractionSource, Function0 function0, Function3 function3, Function3 function4, boolean z2) {
        this.u = function1;
        this.v = z;
        this.w = mutableInteractionSource;
        this.x = function0;
        this.y = function3;
        this.z = function4;
        this.A = z2;
        AbstractDraggableNode$pointerInputNode$1 abstractDraggableNode$pointerInputNode$1 = new AbstractDraggableNode$pointerInputNode$1(this, null);
        PointerEvent pointerEvent = SuspendingPointerInputFilterKt.a;
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = new SuspendingPointerInputModifierNodeImpl(abstractDraggableNode$pointerInputNode$1);
        N1(suspendingPointerInputModifierNodeImpl);
        this.F = suspendingPointerInputModifierNodeImpl;
        this.G = ChannelKt.a(Integer.MAX_VALUE, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (r2.a(r6, r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (r8.g(r9, r10, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object O1(androidx.compose.foundation.gestures.AbstractDraggableNode r8, kotlinx.coroutines.CoroutineScope r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1 r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1 r0 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.m
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r10)
            goto L6e
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r5
        L31:
            kotlinx.coroutines.CoroutineScope r9 = r0.j
            androidx.compose.foundation.gestures.AbstractDraggableNode r8 = r0.i
            kotlin.ResultKt.b(r10)
            goto L56
        L39:
            kotlin.ResultKt.b(r10)
            androidx.compose.foundation.interaction.DragInteraction$Start r10 = r8.H
            if (r10 == 0) goto L58
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r8.w
            if (r2 == 0) goto L56
            androidx.compose.foundation.interaction.DragInteraction$Cancel r6 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r6.<init>(r10)
            r0.i = r8
            r0.j = r9
            r0.m = r4
            java.lang.Object r10 = r2.a(r6, r0)
            if (r10 != r1) goto L56
            goto L6d
        L56:
            r8.H = r5
        L58:
            kotlin.jvm.functions.Function3 r8 = r8.z
            long r6 = androidx.compose.ui.unit.Velocity.b
            androidx.compose.ui.unit.Velocity r10 = new androidx.compose.ui.unit.Velocity
            r10.<init>(r6)
            r0.i = r5
            r0.j = r5
            r0.m = r3
            java.lang.Object r8 = r8.g(r9, r10, r0)
            if (r8 != r1) goto L6e
        L6d:
            return r1
        L6e:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode.O1(androidx.compose.foundation.gestures.AbstractDraggableNode, kotlinx.coroutines.CoroutineScope, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        if (r8.g(r9, r2, r0) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object P1(androidx.compose.foundation.gestures.AbstractDraggableNode r8, kotlinx.coroutines.CoroutineScope r9, androidx.compose.foundation.gestures.DragEvent.DragStarted r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            boolean r0 = r11 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1
            if (r0 == 0) goto L13
            r0 = r11
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1 r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1 r0 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.m
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.o
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r11)
            goto Laa
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r6
        L35:
            androidx.compose.foundation.interaction.DragInteraction$Start r8 = r0.l
            androidx.compose.foundation.gestures.DragEvent$DragStarted r9 = r0.k
            kotlinx.coroutines.CoroutineScope r10 = r0.j
            androidx.compose.foundation.gestures.AbstractDraggableNode r2 = r0.i
            kotlin.ResultKt.b(r11)
            goto L89
        L41:
            androidx.compose.foundation.gestures.DragEvent$DragStarted r10 = r0.k
            kotlinx.coroutines.CoroutineScope r9 = r0.j
            androidx.compose.foundation.gestures.AbstractDraggableNode r8 = r0.i
            kotlin.ResultKt.b(r11)
            goto L6a
        L4b:
            kotlin.ResultKt.b(r11)
            androidx.compose.foundation.interaction.DragInteraction$Start r11 = r8.H
            if (r11 == 0) goto L6a
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r8.w
            if (r2 == 0) goto L6a
            androidx.compose.foundation.interaction.DragInteraction$Cancel r7 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r7.<init>(r11)
            r0.i = r8
            r0.j = r9
            r0.k = r10
            r0.o = r5
            java.lang.Object r11 = r2.a(r7, r0)
            if (r11 != r1) goto L6a
            goto La9
        L6a:
            androidx.compose.foundation.interaction.DragInteraction$Start r11 = new androidx.compose.foundation.interaction.DragInteraction$Start
            r11.<init>()
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r8.w
            if (r2 == 0) goto L8e
            r0.i = r8
            r0.j = r9
            r0.k = r10
            r0.l = r11
            r0.o = r4
            java.lang.Object r2 = r2.a(r11, r0)
            if (r2 != r1) goto L84
            goto La9
        L84:
            r2 = r10
            r10 = r9
            r9 = r2
            r2 = r8
            r8 = r11
        L89:
            r11 = r10
            r10 = r9
            r9 = r11
            r11 = r8
            r8 = r2
        L8e:
            r8.H = r11
            kotlin.jvm.functions.Function3 r8 = r8.y
            long r10 = r10.a
            androidx.compose.ui.geometry.Offset r2 = new androidx.compose.ui.geometry.Offset
            r2.<init>(r10)
            r0.i = r6
            r0.j = r6
            r0.k = r6
            r0.l = r6
            r0.o = r3
            java.lang.Object r8 = r8.g(r9, r2, r0)
            if (r8 != r1) goto Laa
        La9:
            return r1
        Laa:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode.P1(androidx.compose.foundation.gestures.AbstractDraggableNode, kotlinx.coroutines.CoroutineScope, androidx.compose.foundation.gestures.DragEvent$DragStarted, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r2.a(r6, r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0071, code lost:
    
        if (r7.g(r8, r2, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object Q1(androidx.compose.foundation.gestures.AbstractDraggableNode r7, kotlinx.coroutines.CoroutineScope r8, androidx.compose.foundation.gestures.DragEvent.DragStopped r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1 r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1 r0 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.l
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.n
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r10)
            goto L74
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r5
        L31:
            androidx.compose.foundation.gestures.DragEvent$DragStopped r9 = r0.k
            kotlinx.coroutines.CoroutineScope r8 = r0.j
            androidx.compose.foundation.gestures.AbstractDraggableNode r7 = r0.i
            kotlin.ResultKt.b(r10)
            goto L5a
        L3b:
            kotlin.ResultKt.b(r10)
            androidx.compose.foundation.interaction.DragInteraction$Start r10 = r7.H
            if (r10 == 0) goto L5c
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r7.w
            if (r2 == 0) goto L5a
            androidx.compose.foundation.interaction.DragInteraction$Stop r6 = new androidx.compose.foundation.interaction.DragInteraction$Stop
            r6.<init>(r10)
            r0.i = r7
            r0.j = r8
            r0.k = r9
            r0.n = r4
            java.lang.Object r10 = r2.a(r6, r0)
            if (r10 != r1) goto L5a
            goto L73
        L5a:
            r7.H = r5
        L5c:
            kotlin.jvm.functions.Function3 r7 = r7.z
            long r9 = r9.a
            androidx.compose.ui.unit.Velocity r2 = new androidx.compose.ui.unit.Velocity
            r2.<init>(r9)
            r0.i = r5
            r0.j = r5
            r0.k = r5
            r0.n = r3
            java.lang.Object r7 = r7.g(r8, r2, r0)
            if (r7 != r1) goto L74
        L73:
            return r1
        L74:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode.Q1(androidx.compose.foundation.gestures.AbstractDraggableNode, kotlinx.coroutines.CoroutineScope, androidx.compose.foundation.gestures.DragEvent$DragStopped, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        this.E = false;
        R1();
    }

    public final void R1() {
        DragInteraction.Start start = this.H;
        if (start != null) {
            MutableInteractionSource mutableInteractionSource = this.w;
            if (mutableInteractionSource != null) {
                mutableInteractionSource.b(new DragInteraction.Cancel(start));
            }
            this.H = null;
        }
    }

    public abstract Object S1(Function2 function2, Continuation continuation);

    public abstract void T1(AbstractDragScope abstractDragScope, DragEvent.DragDelta dragDelta);

    public abstract PointerDirectionConfig U1();

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void k0(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        this.F.k0(pointerEvent, pointerEventPass, j);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void n0() {
        this.F.n0();
    }
}
