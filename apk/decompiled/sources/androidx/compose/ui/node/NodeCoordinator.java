package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/node/OwnerScope;", "Companion", "HitTestSource", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class NodeCoordinator extends LookaheadCapablePlaceable implements Measurable, LayoutCoordinates, OwnerScope {
    public static final Function1 G = null;
    public static final Function1 H = null;
    public static final ReusableGraphicsLayerScope I;
    public static final LayerPositionalProperties J;
    public static final float[] K;
    public static final NodeCoordinator$Companion$PointerInputSource$1 L;
    public static final NodeCoordinator$Companion$SemanticsSource$1 M;
    public MutableRect A;
    public LayerPositionalProperties B;
    public boolean E;
    public OwnedLayer F;
    public final LayoutNode n;
    public NodeCoordinator o;
    public NodeCoordinator p;
    public boolean q;
    public boolean r;
    public Function1 s;
    public Density t;
    public LayoutDirection u;
    public MeasureResult w;
    public LinkedHashMap x;
    public float z;
    public float v = 0.8f;
    public long y = IntOffset.b;
    public final Function1 C = new Function1<Canvas, Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$drawBlock$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            final Canvas canvas = (Canvas) obj;
            final NodeCoordinator nodeCoordinator = this.g;
            LayoutNode layoutNode = nodeCoordinator.n;
            if (layoutNode.L()) {
                OwnerSnapshotObserver snapshotObserver = LayoutNodeKt.a(layoutNode).getSnapshotObserver();
                Function1 function1 = NodeCoordinator.G;
                snapshotObserver.b(nodeCoordinator, NodeCoordinator$Companion$onCommitAffectingLayer$1.g, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$drawBlock$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Function1 function2 = NodeCoordinator.G;
                        nodeCoordinator.A0(canvas);
                        return Unit.a;
                    }
                });
                nodeCoordinator.E = false;
            } else {
                nodeCoordinator.E = true;
            }
            return Unit.a;
        }
    };
    public final Function0 D = new NodeCoordinator$invalidateParentLayer$1(this);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator$Companion;", "", "", "ExpectAttachedLayoutCoordinates", "Ljava/lang/String;", "UnmeasuredError", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "graphicsLayerScope", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Lkotlin/Function1;", "Landroidx/compose/ui/node/NodeCoordinator;", "", "onCommitAffectingLayer", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingLayerParams", "Landroidx/compose/ui/node/LayerPositionalProperties;", "tmpLayerPositionalProperties", "Landroidx/compose/ui/node/LayerPositionalProperties;", "Landroidx/compose/ui/graphics/Matrix;", "tmpMatrix", "[F", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface HitTestSource {
        int a();

        boolean b(Modifier.Node node);

        void c(LayoutNode layoutNode, long j, HitTestResult hitTestResult, boolean z, boolean z2);

        boolean d(LayoutNode layoutNode);
    }

    static {
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = new ReusableGraphicsLayerScope();
        reusableGraphicsLayerScope.g = 1.0f;
        reusableGraphicsLayerScope.h = 1.0f;
        reusableGraphicsLayerScope.i = 1.0f;
        long j = GraphicsLayerScopeKt.a;
        reusableGraphicsLayerScope.l = j;
        reusableGraphicsLayerScope.m = j;
        reusableGraphicsLayerScope.o = 8.0f;
        reusableGraphicsLayerScope.p = TransformOrigin.b;
        reusableGraphicsLayerScope.q = RectangleShapeKt.a;
        long j2 = Size.c;
        reusableGraphicsLayerScope.s = DensityKt.b();
        I = reusableGraphicsLayerScope;
        J = new LayerPositionalProperties();
        K = Matrix.a();
        L = new NodeCoordinator$Companion$PointerInputSource$1();
        M = new NodeCoordinator$Companion$SemanticsSource$1();
    }

    public NodeCoordinator(LayoutNode layoutNode) {
        this.n = layoutNode;
        this.t = layoutNode.y;
        this.u = layoutNode.z;
    }

    public static NodeCoordinator G1(LayoutCoordinates layoutCoordinates) {
        NodeCoordinator nodeCoordinator;
        LookaheadLayoutCoordinates lookaheadLayoutCoordinates = layoutCoordinates instanceof LookaheadLayoutCoordinates ? (LookaheadLayoutCoordinates) layoutCoordinates : null;
        if (lookaheadLayoutCoordinates != null && (nodeCoordinator = lookaheadLayoutCoordinates.f.n) != null) {
            return nodeCoordinator;
        }
        layoutCoordinates.getClass();
        return (NodeCoordinator) layoutCoordinates;
    }

    public final void A0(Canvas canvas) {
        NodeCoordinator nodeCoordinator;
        Canvas canvas2;
        Modifier.Node nodeT0 = T0(4);
        if (nodeT0 == null) {
            A1(canvas);
            return;
        }
        LayoutNode layoutNode = this.n;
        layoutNode.getClass();
        LayoutNodeDrawScope sharedDrawScope = LayoutNodeKt.a(layoutNode).getSharedDrawScope();
        long jC = IntSizeKt.c(this.h);
        sharedDrawScope.getClass();
        MutableVector mutableVector = null;
        while (nodeT0 != null) {
            if (nodeT0 instanceof DrawModifierNode) {
                nodeCoordinator = this;
                canvas2 = canvas;
                sharedDrawScope.b(canvas2, jC, nodeCoordinator, (DrawModifierNode) nodeT0);
            } else {
                nodeCoordinator = this;
                canvas2 = canvas;
                if ((nodeT0.h & 4) != 0 && (nodeT0 instanceof DelegatingNode)) {
                    int i = 0;
                    for (Modifier.Node node = ((DelegatingNode) nodeT0).t; node != null; node = node.k) {
                        if ((node.h & 4) != 0) {
                            i++;
                            if (i == 1) {
                                nodeT0 = node;
                            } else {
                                if (mutableVector == null) {
                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                }
                                if (nodeT0 != null) {
                                    mutableVector.c(nodeT0);
                                    nodeT0 = null;
                                }
                                mutableVector.c(node);
                            }
                        }
                    }
                    if (i == 1) {
                    }
                }
                canvas = canvas2;
                this = nodeCoordinator;
            }
            nodeT0 = DelegatableNodeKt.b(mutableVector);
            canvas = canvas2;
            this = nodeCoordinator;
        }
    }

    public void A1(Canvas canvas) {
        NodeCoordinator nodeCoordinator = this.o;
        if (nodeCoordinator != null) {
            nodeCoordinator.x0(canvas);
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates B() {
        if (Q0().r) {
            u1();
            return this.n.F.c.p;
        }
        j.m("LayoutCoordinate operations are only valid when isAttached is true");
        return null;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: B0 */
    public final float getG() {
        return this.n.y.getG();
    }

    public final void B1(long j, float f, Function1 function1) {
        J1(function1, false);
        if (!IntOffset.b(this.y, j)) {
            this.y = j;
            LayoutNode layoutNode = this.n;
            layoutNode.G.o.k0();
            OwnedLayer ownedLayer = this.F;
            if (ownedLayer != null) {
                ownedLayer.j(j);
            } else {
                NodeCoordinator nodeCoordinator = this.p;
                if (nodeCoordinator != null) {
                    nodeCoordinator.n1();
                }
            }
            LookaheadCapablePlaceable.o0(this);
            Owner owner = layoutNode.p;
            if (owner != null) {
                owner.k(layoutNode);
            }
        }
        this.z = f;
    }

    public abstract void C0();

    public final void D1(MutableRect mutableRect, boolean z, boolean z2) {
        OwnedLayer ownedLayer = this.F;
        if (ownedLayer != null) {
            if (this.r) {
                if (z2) {
                    long jM0 = M0();
                    float fD = Size.d(jM0) / 2.0f;
                    float fB = Size.b(jM0) / 2.0f;
                    long j = this.h;
                    mutableRect.a(-fD, -fB, ((int) (j >> 32)) + fD, ((int) (j & 4294967295L)) + fB);
                } else if (z) {
                    long j2 = this.h;
                    mutableRect.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (mutableRect.b()) {
                    return;
                }
            }
            ownedLayer.i(mutableRect, false);
        }
        long j3 = this.y;
        int i = IntOffset.c;
        float f = (int) (j3 >> 32);
        mutableRect.a += f;
        mutableRect.c += f;
        float f2 = (int) (j3 & 4294967295L);
        mutableRect.b += f2;
        mutableRect.d += f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final void E1(MeasureResult measureResult) {
        MeasureResult measureResult2 = this.w;
        if (measureResult != measureResult2) {
            this.w = measureResult;
            LayoutNode layoutNode = this.n;
            if (measureResult2 == null || measureResult.getA() != measureResult2.getA() || measureResult.getB() != measureResult2.getB()) {
                int a = measureResult.getA();
                int b = measureResult.getB();
                OwnedLayer ownedLayer = this.F;
                if (ownedLayer != null) {
                    ownedLayer.f(IntSizeKt.a(a, b));
                } else {
                    NodeCoordinator nodeCoordinator = this.p;
                    if (nodeCoordinator != null) {
                        nodeCoordinator.n1();
                    }
                }
                b0(IntSizeKt.a(a, b));
                K1(false);
                boolean zH = NodeKindKt.h(4);
                Modifier.Node nodeQ0 = Q0();
                if (zH || (nodeQ0 = nodeQ0.j) != null) {
                    for (Modifier.Node nodeY0 = Y0(zH); nodeY0 != null && (nodeY0.i & 4) != 0; nodeY0 = nodeY0.k) {
                        if ((nodeY0.h & 4) != 0) {
                            ?? B = nodeY0;
                            ?? mutableVector = 0;
                            while (B != 0) {
                                if (B instanceof DrawModifierNode) {
                                    ((DrawModifierNode) B).r0();
                                } else if ((B.h & 4) != 0 && (B instanceof DelegatingNode)) {
                                    Modifier.Node node = ((DelegatingNode) B).t;
                                    int i = 0;
                                    B = B;
                                    mutableVector = mutableVector;
                                    while (node != null) {
                                        if ((node.h & 4) != 0) {
                                            i++;
                                            mutableVector = mutableVector;
                                            if (i == 1) {
                                                B = node;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (B != 0) {
                                                    mutableVector.c(B);
                                                    B = 0;
                                                }
                                                mutableVector.c(node);
                                            }
                                        }
                                        node = node.k;
                                        B = B;
                                        mutableVector = mutableVector;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = DelegatableNodeKt.b(mutableVector);
                            }
                        }
                        if (nodeY0 == nodeQ0) {
                            break;
                        }
                    }
                }
                Owner owner = layoutNode.p;
                if (owner != null) {
                    owner.k(layoutNode);
                }
            }
            LinkedHashMap linkedHashMap = this.x;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && measureResult.getC().isEmpty()) || Intrinsics.a(measureResult.getC(), this.x)) {
                return;
            }
            layoutNode.G.o.y.g();
            LinkedHashMap linkedHashMap2 = this.x;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.x = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(measureResult.getC());
        }
    }

    public final NodeCoordinator F0(NodeCoordinator nodeCoordinator) {
        LayoutNode layoutNodeZ = nodeCoordinator.n;
        LayoutNode layoutNode = this.n;
        if (layoutNodeZ == layoutNode) {
            Modifier.Node nodeQ0 = nodeCoordinator.Q0();
            Modifier.Node node = Q0().f;
            if (!node.r) {
                j.m("visitLocalAncestors called on an unattached node");
                return null;
            }
            for (Modifier.Node node2 = node.j; node2 != null; node2 = node2.j) {
                if ((node2.h & 2) != 0 && node2 == nodeQ0) {
                    return nodeCoordinator;
                }
            }
            return this;
        }
        while (layoutNodeZ.r > layoutNode.r) {
            layoutNodeZ = layoutNodeZ.z();
            layoutNodeZ.getClass();
        }
        LayoutNode layoutNodeZ2 = layoutNode;
        while (layoutNodeZ2.r > layoutNodeZ.r) {
            layoutNodeZ2 = layoutNodeZ2.z();
            layoutNodeZ2.getClass();
        }
        while (layoutNodeZ != layoutNodeZ2) {
            layoutNodeZ = layoutNodeZ.z();
            layoutNodeZ2 = layoutNodeZ2.z();
            if (layoutNodeZ == null || layoutNodeZ2 == null) {
                j.x("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (layoutNodeZ2 != layoutNode) {
            if (layoutNodeZ != nodeCoordinator.n) {
                return layoutNodeZ.F.b;
            }
            return nodeCoordinator;
        }
        return this;
    }

    public final void F1(final Modifier.Node node, final HitTestSource hitTestSource, final long j, final HitTestResult hitTestResult, final boolean z, final boolean z2, final float f) {
        if (node == null) {
            m1(hitTestSource, j, hitTestResult, z, z2);
            return;
        }
        if (!hitTestSource.b(node)) {
            F1(NodeCoordinatorKt.a(node, hitTestSource.a()), hitTestSource, j, hitTestResult, z, z2, f);
            return;
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$speculativeHit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Modifier.Node nodeA = NodeCoordinatorKt.a(node, hitTestSource.a());
                Function1 function1 = NodeCoordinator.G;
                this.g.F1(nodeA, hitTestSource, j, hitTestResult, z, z2, f);
                return Unit.a;
            }
        };
        if (hitTestResult.h == hitTestResult.i - 1) {
            hitTestResult.c(node, f, z2, function0);
            if (hitTestResult.h + 1 == hitTestResult.i - 1) {
                hitTestResult.e();
                return;
            }
            return;
        }
        long jB = hitTestResult.b();
        int i = hitTestResult.h;
        hitTestResult.h = hitTestResult.i - 1;
        hitTestResult.c(node, f, z2, function0);
        if (hitTestResult.h + 1 < hitTestResult.i - 1 && DistanceAndInLayer.a(jB, hitTestResult.b()) > 0) {
            int i2 = hitTestResult.h + 1;
            int i3 = i + 1;
            Object[] objArr = hitTestResult.f;
            ArraysKt.m(i3, i2, hitTestResult.i, objArr, objArr);
            long[] jArr = hitTestResult.g;
            System.arraycopy(jArr, i2, jArr, i3, hitTestResult.i - i2);
            hitTestResult.h = ((hitTestResult.i + i) - hitTestResult.h) - 1;
        }
        hitTestResult.e();
        hitTestResult.h = i;
    }

    public final long H0(long j) {
        long j2 = this.y;
        float fD = Offset.d(j);
        int i = IntOffset.c;
        long jA = OffsetKt.a(fD - ((int) (j2 >> 32)), Offset.e(j) - ((int) (j2 & 4294967295L)));
        OwnedLayer ownedLayer = this.F;
        return ownedLayer != null ? ownedLayer.e(jA, true) : jA;
    }

    public final long H1(long j) {
        OwnedLayer ownedLayer = this.F;
        if (ownedLayer != null) {
            j = ownedLayer.e(j, false);
        }
        long j2 = this.y;
        float fD = Offset.d(j);
        int i = IntOffset.c;
        return OffsetKt.a(fD + ((int) (j2 >> 32)), Offset.e(j) + ((int) (j2 & 4294967295L)));
    }

    public final void I1(NodeCoordinator nodeCoordinator, float[] fArr) {
        if (Intrinsics.a(nodeCoordinator, this)) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.p;
        nodeCoordinator2.getClass();
        nodeCoordinator2.I1(nodeCoordinator, fArr);
        if (!IntOffset.b(this.y, IntOffset.b)) {
            float[] fArr2 = K;
            Matrix.d(fArr2);
            long j = this.y;
            Matrix.f(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            Matrix.e(fArr, fArr2);
        }
        OwnedLayer ownedLayer = this.F;
        if (ownedLayer != null) {
            ownedLayer.h(fArr);
        }
    }

    public final void J1(Function1 function1, boolean z) {
        Owner owner;
        LayoutNode layoutNode = this.n;
        boolean z2 = (!z && this.s == function1 && Intrinsics.a(this.t, layoutNode.y) && this.u == layoutNode.z) ? false : true;
        this.s = function1;
        this.t = layoutNode.y;
        this.u = layoutNode.z;
        boolean zK = layoutNode.K();
        Function0 function0 = this.D;
        if (!zK || function1 == null) {
            OwnedLayer ownedLayer = this.F;
            if (ownedLayer != null) {
                ownedLayer.destroy();
                layoutNode.J = true;
                ((NodeCoordinator$invalidateParentLayer$1) function0).invoke();
                if (Q0().r && (owner = layoutNode.p) != null) {
                    owner.k(layoutNode);
                }
            }
            this.F = null;
            this.E = false;
            return;
        }
        if (this.F != null) {
            if (z2) {
                K1(true);
                return;
            }
            return;
        }
        OwnedLayer ownedLayerB = LayoutNodeKt.a(layoutNode).b(function0, this.C);
        ownedLayerB.f(this.h);
        ownedLayerB.j(this.y);
        this.F = ownedLayerB;
        K1(true);
        layoutNode.J = true;
        ((NodeCoordinator$invalidateParentLayer$1) function0).invoke();
    }

    /* JADX INFO: renamed from: K0 */
    public abstract LookaheadDelegate getP();

    public final void K1(boolean z) {
        Owner owner;
        OwnedLayer ownedLayer = this.F;
        final Function1 function1 = this.s;
        if (ownedLayer == null) {
            if (function1 == null) {
                return;
            }
            j.m("null layer with a non-null layerBlock");
            return;
        }
        if (function1 == null) {
            j.m("updateLayerParameters requires a non-null layerBlock");
            return;
        }
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = I;
        reusableGraphicsLayerScope.R0(1.0f);
        reusableGraphicsLayerScope.d0(1.0f);
        reusableGraphicsLayerScope.q(1.0f);
        reusableGraphicsLayerScope.S(0.0f);
        reusableGraphicsLayerScope.D(0.0f);
        long j = GraphicsLayerScopeKt.a;
        reusableGraphicsLayerScope.L0(j);
        reusableGraphicsLayerScope.e1(j);
        reusableGraphicsLayerScope.Q(0.0f);
        reusableGraphicsLayerScope.q1(8.0f);
        reusableGraphicsLayerScope.c1(TransformOrigin.b);
        reusableGraphicsLayerScope.z0(RectangleShapeKt.a);
        reusableGraphicsLayerScope.Z0(false);
        reusableGraphicsLayerScope.W0(null);
        long j2 = Size.c;
        reusableGraphicsLayerScope.f = 0;
        LayoutNode layoutNode = this.n;
        reusableGraphicsLayerScope.s = layoutNode.y;
        IntSizeKt.c(this.h);
        LayoutNodeKt.a(layoutNode).getSnapshotObserver().b(this, NodeCoordinator$Companion$onCommitAffectingLayerParams$1.g, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$updateLayerParameters$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                function1.i(NodeCoordinator.I);
                return Unit.a;
            }
        });
        LayerPositionalProperties layerPositionalProperties = this.B;
        if (layerPositionalProperties == null) {
            layerPositionalProperties = new LayerPositionalProperties();
            this.B = layerPositionalProperties;
        }
        layerPositionalProperties.a = reusableGraphicsLayerScope.g;
        layerPositionalProperties.b = reusableGraphicsLayerScope.h;
        layerPositionalProperties.c = 0.0f;
        layerPositionalProperties.d = reusableGraphicsLayerScope.j;
        layerPositionalProperties.e = 0.0f;
        layerPositionalProperties.f = 0.0f;
        layerPositionalProperties.g = reusableGraphicsLayerScope.n;
        layerPositionalProperties.h = reusableGraphicsLayerScope.o;
        layerPositionalProperties.i = reusableGraphicsLayerScope.p;
        ownedLayer.c(reusableGraphicsLayerScope, layoutNode.z, layoutNode.y);
        this.r = reusableGraphicsLayerScope.r;
        this.v = reusableGraphicsLayerScope.i;
        if (!z || (owner = layoutNode.p) == null) {
            return;
        }
        owner.k(layoutNode);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long L(long j) {
        if (!Q0().r) {
            j.m("LayoutCoordinate operations are only valid when isAttached is true");
            return 0L;
        }
        u1();
        while (this != null) {
            j = this.H1(j);
            this = this.p;
        }
        return j;
    }

    public final long M0() {
        return this.t.w(this.n.A.c());
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean P() {
        return (this.F == null || this.q || !this.n.K()) ? false : true;
    }

    public abstract Modifier.Node Q0();

    public final Modifier.Node T0(int i) {
        boolean zH = NodeKindKt.h(i);
        Modifier.Node nodeQ0 = Q0();
        if (!zH && (nodeQ0 = nodeQ0.j) == null) {
            return null;
        }
        for (Modifier.Node nodeY0 = Y0(zH); nodeY0 != null && (nodeY0.i & i) != 0; nodeY0 = nodeY0.k) {
            if ((nodeY0.h & i) != 0) {
                return nodeY0;
            }
            if (nodeY0 == nodeQ0) {
                return null;
            }
        }
        return null;
    }

    @Override // androidx.compose.ui.layout.Placeable
    public void X(long j, float f, Function1 function1) {
        B1(j, f, function1);
    }

    public final Modifier.Node Y0(boolean z) {
        Modifier.Node nodeQ0;
        NodeChain nodeChain = this.n.F;
        if (nodeChain.c == this) {
            return nodeChain.e;
        }
        NodeCoordinator nodeCoordinator = this.p;
        if (!z) {
            if (nodeCoordinator != null) {
                return nodeCoordinator.Q0();
            }
            return null;
        }
        if (nodeCoordinator == null || (nodeQ0 = nodeCoordinator.Q0()) == null) {
            return null;
        }
        return nodeQ0.k;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long a() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: b */
    public final Object getV() {
        LayoutNode layoutNode = this.n;
        if (!layoutNode.F.d(64)) {
            return null;
        }
        Q0();
        kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
        for (Modifier.Node node = layoutNode.F.d; node != null; node = node.j) {
            if ((node.h & 64) != 0) {
                ?? B = node;
                ?? mutableVector = 0;
                while (B != 0) {
                    if (B instanceof ParentDataModifierNode) {
                        objectRef.f = ((ParentDataModifierNode) B).p(layoutNode.y, objectRef.f);
                    } else if ((B.h & 64) != 0 && (B instanceof DelegatingNode)) {
                        Modifier.Node node2 = ((DelegatingNode) B).t;
                        int i = 0;
                        B = B;
                        mutableVector = mutableVector;
                        while (node2 != null) {
                            if ((node2.h & 64) != 0) {
                                i++;
                                mutableVector = mutableVector;
                                if (i == 1) {
                                    B = node2;
                                } else {
                                    if (mutableVector == 0) {
                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (B != 0) {
                                        mutableVector.c(B);
                                        B = 0;
                                    }
                                    mutableVector.c(node2);
                                }
                            }
                            node2 = node2.k;
                            B = B;
                            mutableVector = mutableVector;
                        }
                        if (i == 1) {
                        }
                    }
                    B = DelegatableNodeKt.b(mutableVector);
                }
            }
        }
        return objectRef.f;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long e(long j) {
        return LayoutNodeKt.a(this.n).e(L(j));
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
    
        if (androidx.compose.ui.node.DistanceAndInLayer.a(r18.b(), androidx.compose.ui.node.HitTestResultKt.a(r9, r20)) > 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f1(androidx.compose.ui.node.NodeCoordinator.HitTestSource r15, long r16, androidx.compose.ui.node.HitTestResult r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.f1(androidx.compose.ui.node.NodeCoordinator$HitTestSource, long, androidx.compose.ui.node.HitTestResult, boolean, boolean):void");
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: getDensity */
    public final float getF() {
        return this.n.y.getF();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: getLayoutDirection */
    public final LayoutDirection getF() {
        return this.n.z;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LookaheadCapablePlaceable i0() {
        return this.o;
    }

    @Override // androidx.compose.ui.node.MeasureScopeWithLayoutNode
    /* JADX INFO: renamed from: i1, reason: from getter */
    public final LayoutNode getN() {
        return this.n;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long j(LayoutCoordinates layoutCoordinates, long j) {
        if (layoutCoordinates instanceof LookaheadLayoutCoordinates) {
            long j2 = ((LookaheadLayoutCoordinates) layoutCoordinates).j(this, OffsetKt.a(-Offset.d(j), -Offset.e(j)));
            return OffsetKt.a(-Offset.d(j2), -Offset.e(j2));
        }
        NodeCoordinator nodeCoordinatorG1 = G1(layoutCoordinates);
        nodeCoordinatorG1.u1();
        NodeCoordinator nodeCoordinatorF0 = F0(nodeCoordinatorG1);
        while (nodeCoordinatorG1 != nodeCoordinatorF0) {
            j = nodeCoordinatorG1.H1(j);
            nodeCoordinatorG1 = nodeCoordinatorG1.p;
            nodeCoordinatorG1.getClass();
        }
        return r0(nodeCoordinatorF0, j);
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final boolean j0() {
        return this.w != null;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates k() {
        if (Q0().r) {
            u1();
            return this.p;
        }
        j.m("LayoutCoordinate operations are only valid when isAttached is true");
        return null;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final MeasureResult k0() {
        MeasureResult measureResult = this.w;
        if (measureResult != null) {
            return measureResult;
        }
        j.m("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    public void m1(HitTestSource hitTestSource, long j, HitTestResult hitTestResult, boolean z, boolean z2) {
        NodeCoordinator nodeCoordinator = this.o;
        if (nodeCoordinator != null) {
            nodeCoordinator.f1(hitTestSource, nodeCoordinator.H0(j), hitTestResult, z, z2);
        }
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: n0, reason: from getter */
    public final long getO() {
        return this.y;
    }

    public final void n1() {
        OwnedLayer ownedLayer = this.F;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
            return;
        }
        NodeCoordinator nodeCoordinator = this.p;
        if (nodeCoordinator != null) {
            nodeCoordinator.n1();
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final boolean p() {
        return Q0().r;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final void p0() {
        X(this.y, this.z, this.s);
    }

    public final void q0(NodeCoordinator nodeCoordinator, MutableRect mutableRect, boolean z) {
        if (nodeCoordinator == this) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.p;
        if (nodeCoordinator2 != null) {
            nodeCoordinator2.q0(nodeCoordinator, mutableRect, z);
        }
        long j = this.y;
        int i = IntOffset.c;
        float f = (int) (j >> 32);
        mutableRect.a -= f;
        mutableRect.c -= f;
        float f2 = (int) (j & 4294967295L);
        mutableRect.b -= f2;
        mutableRect.d -= f2;
        OwnedLayer ownedLayer = this.F;
        if (ownedLayer != null) {
            ownedLayer.i(mutableRect, true);
            if (this.r && z) {
                long j2 = this.h;
                mutableRect.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final Rect r(LayoutCoordinates layoutCoordinates, boolean z) {
        if (!Q0().r) {
            j.m("LayoutCoordinate operations are only valid when isAttached is true");
            return null;
        }
        if (!layoutCoordinates.p()) {
            j.j(layoutCoordinates, " is not attached!", "LayoutCoordinates ");
            return null;
        }
        NodeCoordinator nodeCoordinatorG1 = G1(layoutCoordinates);
        nodeCoordinatorG1.u1();
        NodeCoordinator nodeCoordinatorF0 = F0(nodeCoordinatorG1);
        MutableRect mutableRect = this.A;
        if (mutableRect == null) {
            mutableRect = new MutableRect();
            mutableRect.a = 0.0f;
            mutableRect.b = 0.0f;
            mutableRect.c = 0.0f;
            mutableRect.d = 0.0f;
            this.A = mutableRect;
        }
        mutableRect.a = 0.0f;
        mutableRect.b = 0.0f;
        mutableRect.c = (int) (layoutCoordinates.a() >> 32);
        mutableRect.d = (int) (layoutCoordinates.a() & 4294967295L);
        while (nodeCoordinatorG1 != nodeCoordinatorF0) {
            nodeCoordinatorG1.D1(mutableRect, z, false);
            if (mutableRect.b()) {
                return Rect.e;
            }
            nodeCoordinatorG1 = nodeCoordinatorG1.p;
            nodeCoordinatorG1.getClass();
        }
        q0(nodeCoordinatorF0, mutableRect, z);
        return new Rect(mutableRect.a, mutableRect.b, mutableRect.c, mutableRect.d);
    }

    public final long r0(NodeCoordinator nodeCoordinator, long j) {
        if (nodeCoordinator == this) {
            return j;
        }
        NodeCoordinator nodeCoordinator2 = this.p;
        return (nodeCoordinator2 == null || Intrinsics.a(nodeCoordinator, nodeCoordinator2)) ? H0(j) : H0(nodeCoordinator2.r0(nodeCoordinator, j));
    }

    public final long s0(long j) {
        return SizeKt.a(Math.max(0.0f, (Size.d(j) - T()) / 2.0f), Math.max(0.0f, (Size.b(j) - O()) / 2.0f));
    }

    public final boolean s1() {
        if (this.F != null && this.v <= 0.0f) {
            return true;
        }
        NodeCoordinator nodeCoordinator = this.p;
        if (nodeCoordinator != null) {
            return nodeCoordinator.s1();
        }
        return false;
    }

    public final float t0(long j, long j2) {
        if (T() >= Size.d(j2) && O() >= Size.b(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long jS0 = s0(j2);
        float fD = Size.d(jS0);
        float fB = Size.b(jS0);
        float fD2 = Offset.d(j);
        float fMax = Math.max(0.0f, fD2 < 0.0f ? -fD2 : fD2 - T());
        float fE = Offset.e(j);
        long jA = OffsetKt.a(fMax, Math.max(0.0f, fE < 0.0f ? -fE : fE - O()));
        if ((fD > 0.0f || fB > 0.0f) && Offset.d(jA) <= fD && Offset.e(jA) <= fB) {
            return (Offset.e(jA) * Offset.e(jA)) + (Offset.d(jA) * Offset.d(jA));
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void u1() {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.n.G;
        LayoutNode.LayoutState layoutState = layoutNodeLayoutDelegate.a.G.c;
        LayoutNode.LayoutState layoutState2 = LayoutNode.LayoutState.h;
        LayoutNode.LayoutState layoutState3 = LayoutNode.LayoutState.i;
        if (layoutState == layoutState2 || layoutState == layoutState3) {
            if (layoutNodeLayoutDelegate.o.B) {
                layoutNodeLayoutDelegate.d(true);
            } else {
                layoutNodeLayoutDelegate.c(true);
            }
        }
        if (layoutState == layoutState3) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.p;
            if (lookaheadPassDelegate == null || !lookaheadPassDelegate.y) {
                layoutNodeLayoutDelegate.c(true);
            } else {
                layoutNodeLayoutDelegate.d(true);
            }
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long x(long j) {
        if (Q0().r) {
            LayoutCoordinates layoutCoordinatesC = LayoutCoordinatesKt.c(this);
            return j(layoutCoordinatesC, Offset.f(LayoutNodeKt.a(this.n).h(j), LayoutCoordinatesKt.e(layoutCoordinatesC)));
        }
        j.m("LayoutCoordinate operations are only valid when isAttached is true");
        return 0L;
    }

    public final void x0(Canvas canvas) {
        OwnedLayer ownedLayer = this.F;
        if (ownedLayer != null) {
            ownedLayer.b(canvas);
            return;
        }
        long j = this.y;
        int i = IntOffset.c;
        float f = (int) (j >> 32);
        float f2 = (int) (j & 4294967295L);
        canvas.p(f, f2);
        A0(canvas);
        canvas.p(-f, -f2);
    }

    public final void y0(Canvas canvas, Paint paint) {
        long j = this.h;
        canvas.n(new Rect(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f), paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final void y1() {
        Modifier.Node nodeQ0;
        boolean zH = NodeKindKt.h(128);
        Modifier.Node nodeY0 = Y0(zH);
        if (nodeY0 == null || (nodeY0.f.i & 128) == 0) {
            return;
        }
        Snapshot snapshotA = Snapshot.Companion.a();
        try {
            Snapshot snapshotJ = snapshotA.j();
            try {
                if (!zH) {
                    nodeQ0 = Q0().j;
                    if (nodeQ0 == null) {
                    }
                    Snapshot.p(snapshotJ);
                    snapshotA.c();
                }
                nodeQ0 = Q0();
                for (Modifier.Node nodeY1 = Y0(zH); nodeY1 != null && (nodeY1.i & 128) != 0; nodeY1 = nodeY1.k) {
                    if ((nodeY1.h & 128) != 0) {
                        ?? B = nodeY1;
                        ?? mutableVector = 0;
                        while (B != 0) {
                            if (B instanceof LayoutAwareModifierNode) {
                                ((LayoutAwareModifierNode) B).c(this.h);
                            } else if ((B.h & 128) != 0 && (B instanceof DelegatingNode)) {
                                Modifier.Node node = ((DelegatingNode) B).t;
                                int i = 0;
                                B = B;
                                mutableVector = mutableVector;
                                while (node != null) {
                                    if ((node.h & 128) != 0) {
                                        i++;
                                        mutableVector = mutableVector;
                                        if (i == 1) {
                                            B = node;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (B != 0) {
                                                mutableVector.c(B);
                                                B = 0;
                                            }
                                            mutableVector.c(node);
                                        }
                                    }
                                    node = node.k;
                                    B = B;
                                    mutableVector = mutableVector;
                                }
                                if (i == 1) {
                                }
                            }
                            B = DelegatableNodeKt.b(mutableVector);
                        }
                    }
                    if (nodeY1 == nodeQ0) {
                        break;
                    }
                }
                Snapshot.p(snapshotJ);
                snapshotA.c();
            } catch (Throwable th) {
                Snapshot.p(snapshotJ);
                throw th;
            }
        } catch (Throwable th2) {
            snapshotA.c();
            throw th2;
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final void z(LayoutCoordinates layoutCoordinates, float[] fArr) {
        NodeCoordinator nodeCoordinatorG1 = G1(layoutCoordinates);
        nodeCoordinatorG1.u1();
        NodeCoordinator nodeCoordinatorF0 = F0(nodeCoordinatorG1);
        Matrix.d(fArr);
        while (!nodeCoordinatorG1.equals(nodeCoordinatorF0)) {
            OwnedLayer ownedLayer = nodeCoordinatorG1.F;
            if (ownedLayer != null) {
                ownedLayer.a(fArr);
            }
            long j = nodeCoordinatorG1.y;
            if (!IntOffset.b(j, IntOffset.b)) {
                float[] fArr2 = K;
                Matrix.d(fArr2);
                Matrix.f(fArr2, (int) (j >> 32), (int) (j & 4294967295L));
                Matrix.e(fArr, fArr2);
            }
            nodeCoordinatorG1 = nodeCoordinatorG1.p;
            nodeCoordinatorG1.getClass();
        }
        I1(nodeCoordinatorF0, fArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void z1() {
        boolean zH = NodeKindKt.h(128);
        Modifier.Node nodeQ0 = Q0();
        if (!zH && (nodeQ0 = nodeQ0.j) == null) {
            return;
        }
        for (Modifier.Node nodeY0 = Y0(zH); nodeY0 != null && (nodeY0.i & 128) != 0; nodeY0 = nodeY0.k) {
            if ((nodeY0.h & 128) != 0) {
                ?? B = nodeY0;
                ?? mutableVector = 0;
                while (B != 0) {
                    if (B instanceof LayoutAwareModifierNode) {
                        ((LayoutAwareModifierNode) B).g(this);
                    } else if ((B.h & 128) != 0 && (B instanceof DelegatingNode)) {
                        Modifier.Node node = ((DelegatingNode) B).t;
                        int i = 0;
                        B = B;
                        mutableVector = mutableVector;
                        while (node != null) {
                            if ((node.h & 128) != 0) {
                                i++;
                                mutableVector = mutableVector;
                                if (i == 1) {
                                    B = node;
                                } else {
                                    if (mutableVector == 0) {
                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (B != 0) {
                                        mutableVector.c(B);
                                        B = 0;
                                    }
                                    mutableVector.c(node);
                                }
                            }
                            node = node.k;
                            B = B;
                            mutableVector = mutableVector;
                        }
                        if (i == 1) {
                        }
                    }
                    B = DelegatableNodeKt.b(mutableVector);
                }
            }
            if (nodeY0 == nodeQ0) {
                return;
            }
        }
    }
}
