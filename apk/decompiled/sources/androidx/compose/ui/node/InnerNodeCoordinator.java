package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/InnerNodeCoordinator;", "Landroidx/compose/ui/node/NodeCoordinator;", "Companion", "LookaheadDelegateImpl", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class InnerNodeCoordinator extends NodeCoordinator {
    public static final AndroidPaint P;
    public final TailModifierNode N;
    public LookaheadDelegate O;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/InnerNodeCoordinator$Companion;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/InnerNodeCoordinator$LookaheadDelegateImpl;", "Landroidx/compose/ui/node/LookaheadDelegate;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class LookaheadDelegateImpl extends LookaheadDelegate {
        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int N(int i) {
            IntrinsicsPolicy intrinsicsPolicy = this.n.n.x;
            MeasurePolicy measurePolicyA = intrinsicsPolicy.a();
            LayoutNode layoutNode = intrinsicsPolicy.a;
            return measurePolicyA.c(layoutNode.F.c, layoutNode.s(), i);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int c(int i) {
            IntrinsicsPolicy intrinsicsPolicy = this.n.n.x;
            MeasurePolicy measurePolicyA = intrinsicsPolicy.a();
            LayoutNode layoutNode = intrinsicsPolicy.a;
            return measurePolicyA.e(layoutNode.F.c, layoutNode.s(), i);
        }

        @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
        public final int h0(AlignmentLine alignmentLine) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.n.n.G.p;
            lookaheadPassDelegate.getClass();
            LookaheadAlignmentLines lookaheadAlignmentLines = lookaheadPassDelegate.v;
            if (!lookaheadPassDelegate.o) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                if (layoutNodeLayoutDelegate.c == LayoutNode.LayoutState.g) {
                    lookaheadAlignmentLines.f = true;
                    if (lookaheadAlignmentLines.b) {
                        layoutNodeLayoutDelegate.h = true;
                        layoutNodeLayoutDelegate.i = true;
                    }
                } else {
                    lookaheadAlignmentLines.g = true;
                }
            }
            LookaheadDelegate lookaheadDelegate = lookaheadPassDelegate.i().O;
            if (lookaheadDelegate != null) {
                lookaheadDelegate.l = true;
            }
            lookaheadPassDelegate.C();
            LookaheadDelegate lookaheadDelegate2 = lookaheadPassDelegate.i().O;
            if (lookaheadDelegate2 != null) {
                lookaheadDelegate2.l = false;
            }
            Integer num = (Integer) lookaheadAlignmentLines.i.get(alignmentLine);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            this.s.put(alignmentLine, Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate
        public final void r0() {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.n.n.G.p;
            lookaheadPassDelegate.getClass();
            lookaheadPassDelegate.n0();
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int s(int i) {
            IntrinsicsPolicy intrinsicsPolicy = this.n.n.x;
            MeasurePolicy measurePolicyA = intrinsicsPolicy.a();
            LayoutNode layoutNode = intrinsicsPolicy.a;
            return measurePolicyA.d(layoutNode.F.c, layoutNode.s(), i);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int u(int i) {
            IntrinsicsPolicy intrinsicsPolicy = this.n.n.x;
            MeasurePolicy measurePolicyA = intrinsicsPolicy.a();
            LayoutNode layoutNode = intrinsicsPolicy.a;
            return measurePolicyA.b(layoutNode.F.c, layoutNode.s(), i);
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final Placeable v(long j) {
            e0(j);
            NodeCoordinator nodeCoordinator = this.n;
            MutableVector mutableVectorC = nodeCoordinator.n.C();
            int i = mutableVectorC.h;
            if (i > 0) {
                Object[] objArr = mutableVectorC.f;
                int i2 = 0;
                do {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = ((LayoutNode) objArr[i2]).G.p;
                    lookaheadPassDelegate.getClass();
                    lookaheadPassDelegate.n = LayoutNode.UsageByParent.h;
                    i2++;
                } while (i2 < i);
            }
            LayoutNode layoutNode = nodeCoordinator.n;
            LookaheadDelegate.q0(this, layoutNode.w.a(this, layoutNode.s(), j));
            return this;
        }
    }

    static {
        AndroidPaint androidPaintA = AndroidPaint_androidKt.a();
        androidPaintA.f(Color.d);
        androidPaintA.o(1.0f);
        androidPaintA.p(1);
        P = androidPaintA;
    }

    public InnerNodeCoordinator(LayoutNode layoutNode) {
        super(layoutNode);
        TailModifierNode tailModifierNode = new TailModifierNode();
        tailModifierNode.i = 0;
        this.N = tailModifierNode;
        tailModifierNode.m = this;
        this.O = layoutNode.j != null ? new LookaheadDelegateImpl(this) : null;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void A1(Canvas canvas) {
        LayoutNode layoutNode = this.n;
        Owner ownerA = LayoutNodeKt.a(layoutNode);
        MutableVector mutableVectorB = layoutNode.B();
        int i = mutableVectorB.h;
        if (i > 0) {
            Object[] objArr = mutableVectorB.f;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                if (layoutNode2.L()) {
                    layoutNode2.r(canvas);
                }
                i2++;
            } while (i2 < i);
        }
        if (ownerA.getShowLayoutBounds()) {
            y0(canvas, P);
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void C0() {
        if (this.O == null) {
            this.O = new LookaheadDelegateImpl(this);
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    /* JADX INFO: renamed from: K0, reason: from getter */
    public final LookaheadDelegate getP() {
        return this.O;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int N(int i) {
        IntrinsicsPolicy intrinsicsPolicy = this.n.x;
        MeasurePolicy measurePolicyA = intrinsicsPolicy.a();
        LayoutNode layoutNode = intrinsicsPolicy.a;
        return measurePolicyA.c(layoutNode.F.c, layoutNode.t(), i);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final Modifier.Node Q0() {
        return this.N;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Placeable
    public final void X(long j, float f, Function1 function1) {
        B1(j, f, function1);
        if (this.k) {
            return;
        }
        z1();
        this.n.G.o.o0();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int c(int i) {
        IntrinsicsPolicy intrinsicsPolicy = this.n.x;
        MeasurePolicy measurePolicyA = intrinsicsPolicy.a();
        LayoutNode layoutNode = intrinsicsPolicy.a;
        return measurePolicyA.e(layoutNode.F.c, layoutNode.t(), i);
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final int h0(AlignmentLine alignmentLine) {
        LookaheadDelegate lookaheadDelegate = this.O;
        if (lookaheadDelegate != null) {
            return lookaheadDelegate.h0(alignmentLine);
        }
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = this.n.G.o;
        LayoutNodeAlignmentLines layoutNodeAlignmentLines = measurePassDelegate.y;
        if (!measurePassDelegate.q) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.c == LayoutNode.LayoutState.f) {
                layoutNodeAlignmentLines.f = true;
                if (layoutNodeAlignmentLines.b) {
                    layoutNodeLayoutDelegate.e = true;
                    layoutNodeLayoutDelegate.f = true;
                }
            } else {
                layoutNodeAlignmentLines.g = true;
            }
        }
        measurePassDelegate.i().l = true;
        measurePassDelegate.C();
        measurePassDelegate.i().l = false;
        Integer num = (Integer) layoutNodeAlignmentLines.i.get(alignmentLine);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:75:0x0103 A[EDGE_INSN: B:51:0x00bb->B:75:0x0103 BREAK  A[LOOP:1: B:42:0x00a3->B:72:0x00fa]] */
    /* JADX WARN: Code duplicated, block: B:78:0x0108 A[LOOP:0: B:26:0x0054->B:78:0x0108, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x010c A[EDGE_INSN: B:81:0x010c->B:79:0x010c BREAK  A[LOOP:0: B:26:0x0054->B:78:0x0108], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.runtime.collection.MutableVector] */
    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void m1(NodeCoordinator.HitTestSource hitTestSource, long j, HitTestResult hitTestResult, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        OwnedLayer ownedLayer;
        long j2 = j;
        LayoutNode layoutNode = this.n;
        if (!hitTestSource.d(layoutNode)) {
            z3 = z2;
            z4 = false;
        } else if (OffsetKt.b(j2) && ((ownedLayer = this.F) == null || !this.r || ownedLayer.d(j2))) {
            z3 = z2;
            z4 = true;
        } else if (z) {
            float fT0 = t0(j2, M0());
            if (Float.isInfinite(fT0) || Float.isNaN(fT0)) {
                z3 = z2;
                z4 = false;
            } else {
                z4 = true;
                z3 = false;
            }
        } else {
            z3 = z2;
            z4 = false;
        }
        if (z4) {
            int i = hitTestResult.h;
            MutableVector mutableVectorB = layoutNode.B();
            int i2 = mutableVectorB.h;
            if (i2 > 0) {
                Object[] objArr = mutableVectorB.f;
                int i3 = i2 - 1;
                loop0: while (true) {
                    LayoutNode layoutNode2 = (LayoutNode) objArr[i3];
                    if (layoutNode2.L()) {
                        hitTestSource.c(layoutNode2, j2, hitTestResult, z, z3);
                        long jB = hitTestResult.b();
                        if (Float.intBitsToFloat((int) (jB >> 32)) < 0.0f && ((int) (jB & 4294967295L)) != 0) {
                            Modifier.Node nodeY0 = layoutNode2.F.c.Y0(NodeKindKt.h(16));
                            if (nodeY0 == null || !nodeY0.r) {
                                break;
                            }
                            Modifier.Node node = nodeY0.f;
                            if (!node.r) {
                                j.m("visitLocalDescendants called on an unattached node");
                                return;
                            }
                            if ((node.i & 16) == 0) {
                                break;
                            }
                            Modifier.Node node2 = node.k;
                            while (true) {
                                if (node2 == null) {
                                    break loop0;
                                }
                                if ((node2.h & 16) != 0) {
                                    ?? B = node2;
                                    ?? mutableVector = 0;
                                    while (B != 0) {
                                        if (B instanceof PointerInputModifierNode) {
                                            if (((PointerInputModifierNode) B).f1()) {
                                                hitTestResult.h = hitTestResult.i - 1;
                                                break;
                                            }
                                        } else if ((B.h & 16) != 0 && (B instanceof DelegatingNode)) {
                                            Modifier.Node node3 = ((DelegatingNode) B).t;
                                            int i4 = 0;
                                            B = B;
                                            mutableVector = mutableVector;
                                            while (node3 != null) {
                                                if ((node3.h & 16) != 0) {
                                                    i4++;
                                                    mutableVector = mutableVector;
                                                    if (i4 == 1) {
                                                        B = node3;
                                                    } else {
                                                        if (mutableVector == 0) {
                                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                                        }
                                                        if (B != 0) {
                                                            mutableVector.c(B);
                                                            B = 0;
                                                        }
                                                        mutableVector.c(node3);
                                                    }
                                                }
                                                node3 = node3.k;
                                                B = B;
                                                mutableVector = mutableVector;
                                            }
                                            if (i4 == 1) {
                                            }
                                        }
                                        B = DelegatableNodeKt.b(mutableVector);
                                    }
                                }
                                node2 = node2.k;
                            }
                            i3--;
                            if (i3 < 0) {
                                break;
                                break;
                            }
                            j2 = j;
                        } else {
                            i3--;
                            if (i3 < 0) {
                                break;
                            } else {
                                j2 = j;
                            }
                        }
                    } else {
                        i3--;
                        if (i3 < 0) {
                            break;
                            break;
                        }
                        j2 = j;
                    }
                }
            }
            hitTestResult.h = i;
        }
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int s(int i) {
        IntrinsicsPolicy intrinsicsPolicy = this.n.x;
        MeasurePolicy measurePolicyA = intrinsicsPolicy.a();
        LayoutNode layoutNode = intrinsicsPolicy.a;
        return measurePolicyA.d(layoutNode.F.c, layoutNode.t(), i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int u(int i) {
        IntrinsicsPolicy intrinsicsPolicy = this.n.x;
        MeasurePolicy measurePolicyA = intrinsicsPolicy.a();
        LayoutNode layoutNode = intrinsicsPolicy.a;
        return measurePolicyA.b(layoutNode.F.c, layoutNode.t(), i);
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final Placeable v(long j) {
        e0(j);
        LayoutNode layoutNode = this.n;
        MutableVector mutableVectorC = layoutNode.C();
        int i = mutableVectorC.h;
        if (i > 0) {
            Object[] objArr = mutableVectorC.f;
            int i2 = 0;
            do {
                ((LayoutNode) objArr[i2]).G.o.p = LayoutNode.UsageByParent.h;
                i2++;
            } while (i2 < i);
        }
        E1(layoutNode.w.a(this, layoutNode.t(), j));
        y1();
        return this;
    }
}
