package androidx.compose.ui.input.nestedscroll;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import androidx.compose.ui.modifier.SingleLocalMap;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Velocity;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/ui/Modifier$Node;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class NestedScrollNode extends Modifier.Node implements ModifierLocalModifierNode, NestedScrollConnection, DelegatableNode {
    public NestedScrollConnection s;
    public NestedScrollDispatcher t;
    public final SingleLocalMap u;

    public NestedScrollNode(NestedScrollConnection nestedScrollConnection, NestedScrollDispatcher nestedScrollDispatcher) {
        this.s = nestedScrollConnection;
        this.t = nestedScrollDispatcher == null ? new NestedScrollDispatcher() : nestedScrollDispatcher;
        this.u = ModifierLocalModifierNodeKt.a(new Pair(NestedScrollNodeKt.a, this));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long A0(long j, int i) {
        NestedScrollConnection nestedScrollConnectionO1 = O1();
        long jA0 = nestedScrollConnectionO1 != null ? nestedScrollConnectionO1.A0(j, i) : Offset.b;
        return Offset.g(jA0, this.s.A0(Offset.f(j, jA0), i));
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        NestedScrollDispatcher nestedScrollDispatcher = this.t;
        nestedScrollDispatcher.a = this;
        nestedScrollDispatcher.b = new NestedScrollNode$updateDispatcherFields$1(this);
        nestedScrollDispatcher.c = B1();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        NestedScrollDispatcher nestedScrollDispatcher = this.t;
        if (nestedScrollDispatcher.a == this) {
            nestedScrollDispatcher.a = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object M(long j, long j2, Continuation continuation) {
        NestedScrollNode$onPostFling$1 nestedScrollNode$onPostFling$1;
        long j3;
        long j4;
        long j5;
        long j6;
        if (continuation instanceof NestedScrollNode$onPostFling$1) {
            nestedScrollNode$onPostFling$1 = (NestedScrollNode$onPostFling$1) continuation;
            int i = nestedScrollNode$onPostFling$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                nestedScrollNode$onPostFling$1.n = i - Integer.MIN_VALUE;
            } else {
                nestedScrollNode$onPostFling$1 = new NestedScrollNode$onPostFling$1(this, (ContinuationImpl) continuation);
            }
        } else {
            nestedScrollNode$onPostFling$1 = new NestedScrollNode$onPostFling$1(this, (ContinuationImpl) continuation);
        }
        NestedScrollNode$onPostFling$1 nestedScrollNode$onPostFling$2 = nestedScrollNode$onPostFling$1;
        Object objM = nestedScrollNode$onPostFling$2.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = nestedScrollNode$onPostFling$2.n;
        if (i2 == 0) {
            ResultKt.b(objM);
            NestedScrollConnection nestedScrollConnection = this.s;
            nestedScrollNode$onPostFling$2.i = this;
            nestedScrollNode$onPostFling$2.j = j;
            nestedScrollNode$onPostFling$2.k = j2;
            nestedScrollNode$onPostFling$2.n = 1;
            objM = nestedScrollConnection.M(j, j2, nestedScrollNode$onPostFling$2);
            if (objM != coroutineSingletons) {
                j3 = j2;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            long j7 = nestedScrollNode$onPostFling$2.k;
            long j8 = nestedScrollNode$onPostFling$2.j;
            NestedScrollNode nestedScrollNode = nestedScrollNode$onPostFling$2.i;
            ResultKt.b(objM);
            this = nestedScrollNode;
            j = j8;
            j3 = j7;
        } else {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j6 = nestedScrollNode$onPostFling$2.j;
            ResultKt.b(objM);
        }
        j5 = ((Velocity) objM).a;
        j4 = j6;
        return new Velocity(Velocity.e(j4, j5));
        j4 = ((Velocity) objM).a;
        NestedScrollConnection nestedScrollConnectionO1 = this.O1();
        if (nestedScrollConnectionO1 != null) {
            long jE = Velocity.e(j, j4);
            long jD = Velocity.d(j3, j4);
            nestedScrollNode$onPostFling$2.i = null;
            nestedScrollNode$onPostFling$2.j = j4;
            nestedScrollNode$onPostFling$2.n = 2;
            objM = nestedScrollConnectionO1.M(jE, jD, nestedScrollNode$onPostFling$2);
            if (objM != coroutineSingletons) {
                j6 = j4;
                j5 = ((Velocity) objM).a;
                j4 = j6;
            }
            return coroutineSingletons;
        }
        j5 = Velocity.b;
        return new Velocity(Velocity.e(j4, j5));
    }

    public final CoroutineScope N1() {
        NestedScrollNode nestedScrollNode = this.r ? (NestedScrollNode) k(NestedScrollNodeKt.a) : null;
        if (nestedScrollNode != null) {
            return nestedScrollNode.N1();
        }
        CoroutineScope coroutineScope = this.t.c;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        j.m("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    public final NestedScrollConnection O1() {
        if (this.r) {
            return (NestedScrollConnection) k(NestedScrollNodeKt.a);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r12 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        if (r12 == r1) goto L26;
     */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q0(long r10, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            if (r0 == 0) goto L13
            r0 = r12
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L1a
        L13:
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r12 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r12
            r0.<init>(r9, r12)
        L1a:
            java.lang.Object r12 = r0.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.m
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            long r9 = r0.j
            kotlin.ResultKt.b(r12)
            goto L72
        L2f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r9)
            return r3
        L35:
            long r10 = r0.j
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r9 = r0.i
            kotlin.ResultKt.b(r12)
            goto L53
        L3d:
            kotlin.ResultKt.b(r12)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r12 = r9.O1()
            if (r12 == 0) goto L5c
            r0.i = r9
            r0.j = r10
            r0.m = r5
            java.lang.Object r12 = r12.Q0(r10, r0)
            if (r12 != r1) goto L53
            goto L71
        L53:
            androidx.compose.ui.unit.Velocity r12 = (androidx.compose.ui.unit.Velocity) r12
            long r5 = r12.a
        L57:
            r7 = r10
            r11 = r9
            r9 = r5
            r5 = r7
            goto L5f
        L5c:
            long r5 = androidx.compose.ui.unit.Velocity.b
            goto L57
        L5f:
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r11 = r11.s
            long r5 = androidx.compose.ui.unit.Velocity.d(r5, r9)
            r0.i = r3
            r0.j = r9
            r0.m = r4
            java.lang.Object r12 = r11.Q0(r5, r0)
            if (r12 != r1) goto L72
        L71:
            return r1
        L72:
            androidx.compose.ui.unit.Velocity r12 = (androidx.compose.ui.unit.Velocity) r12
            long r11 = r12.a
            long r9 = androidx.compose.ui.unit.Velocity.e(r9, r11)
            androidx.compose.ui.unit.Velocity r11 = new androidx.compose.ui.unit.Velocity
            r11.<init>(r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollNode.Q0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long X(long j, int i, long j2) {
        long jX = this.s.X(j, i, j2);
        NestedScrollConnection nestedScrollConnectionO1 = O1();
        return Offset.g(jX, nestedScrollConnectionO1 != null ? nestedScrollConnectionO1.X(Offset.g(j, jX), i, Offset.f(j2, jX)) : Offset.b);
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public final ModifierLocalMap x0() {
        return this.u;
    }
}
