package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.ExperimentalComposeUiApi;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeCoordinator;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeMeasuringIntrinsics;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.h9;
import defpackage.j;
import defpackage.wa;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/layout/IntermediateLayoutModifierNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "IntermediateMeasurablePlaceable", "IntermediateMeasureScopeImpl", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class IntermediateLayoutModifierNode extends Modifier.Node implements LayoutModifierNode {
    public IntermediateMeasurablePlaceable s;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/IntermediateLayoutModifierNode$IntermediateMeasurablePlaceable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/Placeable;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public final class IntermediateMeasurablePlaceable extends Placeable implements Measurable {
        public Measurable k;
        public Placeable l;

        public IntermediateMeasurablePlaceable(Measurable measurable) {
            this.k = measurable;
        }

        @Override // androidx.compose.ui.layout.Measured
        public final int A(AlignmentLine alignmentLine) {
            Placeable placeable = this.l;
            placeable.getClass();
            return placeable.A(alignmentLine);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int N(int i) {
            return this.k.N(i);
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final void X(long j, float f, Function1 function1) {
            Unit unit;
            NodeCoordinator nodeCoordinator = IntermediateLayoutModifierNode.this.f.m;
            nodeCoordinator.getClass();
            Placeable.PlacementScope placementScope = nodeCoordinator.m;
            if (function1 != null) {
                Placeable placeable = this.l;
                if (placeable != null) {
                    placementScope.getClass();
                    Placeable.PlacementScope.l(placeable, j, f, function1);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            Placeable placeable2 = this.l;
            if (placeable2 != null) {
                placementScope.getClass();
                Placeable.PlacementScope.e(placeable2, j, f);
            }
        }

        @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: b */
        public final Object getV() {
            return this.k.getV();
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int c(int i) {
            return this.k.c(i);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int s(int i) {
            return this.k.s(i);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int u(int i) {
            return this.k.u(i);
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final Placeable v(long j) {
            Placeable placeableV = this.k.v(j);
            e0(j);
            b0(IntSizeKt.a(placeableV.f, placeableV.g));
            this.l = placeableV;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\u0004\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/IntermediateLayoutModifierNode$IntermediateMeasureScopeImpl;", "Landroidx/compose/ui/layout/IntermediateMeasureScope;", "Lkotlinx/coroutines/CoroutineScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @ExperimentalComposeUiApi
    @SourceDebugExtension
    public final class IntermediateMeasureScopeImpl implements IntermediateMeasureScope, CoroutineScope {
        public IntermediateMeasureScopeImpl() {
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* JADX INFO: renamed from: B0 */
        public final float getG() {
            NodeCoordinator nodeCoordinator = IntermediateLayoutModifierNode.this.m;
            nodeCoordinator.getClass();
            return nodeCoordinator.getG();
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean D0() {
            return false;
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult V(final int i, final int i2, final Map map, final Function1 function1) {
            if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
                final IntermediateLayoutModifierNode intermediateLayoutModifierNode = IntermediateLayoutModifierNode.this;
                return new MeasureResult(i, i2, map, function1, intermediateLayoutModifierNode) { // from class: androidx.compose.ui.layout.IntermediateLayoutModifierNode$IntermediateMeasureScopeImpl$layout$1
                    public final int a;
                    public final int b;
                    public final Map c;
                    public final /* synthetic */ Function1 d;
                    public final /* synthetic */ IntermediateLayoutModifierNode e;

                    {
                        this.d = function1;
                        this.e = intermediateLayoutModifierNode;
                        this.a = i;
                        this.b = i2;
                        this.c = map;
                    }

                    @Override // androidx.compose.ui.layout.MeasureResult
                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final int getB() {
                        return this.b;
                    }

                    @Override // androidx.compose.ui.layout.MeasureResult
                    /* JADX INFO: renamed from: c, reason: from getter */
                    public final int getA() {
                        return this.a;
                    }

                    @Override // androidx.compose.ui.layout.MeasureResult
                    /* JADX INFO: renamed from: g, reason: from getter */
                    public final Map getC() {
                        return this.c;
                    }

                    @Override // androidx.compose.ui.layout.MeasureResult
                    public final void h() {
                        NodeCoordinator nodeCoordinator = this.e.m;
                        nodeCoordinator.getClass();
                        this.d.i(nodeCoordinator.m);
                    }
                };
            }
            h9.g(wa.d(i, i2, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215."));
            return null;
        }

        @Override // kotlinx.coroutines.CoroutineScope
        /* JADX INFO: renamed from: getCoroutineContext */
        public final CoroutineContext getG() {
            return IntermediateLayoutModifierNode.this.B1().getG();
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: getDensity */
        public final float getF() {
            NodeCoordinator nodeCoordinator = IntermediateLayoutModifierNode.this.m;
            nodeCoordinator.getClass();
            return nodeCoordinator.getF();
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        /* JADX INFO: renamed from: getLayoutDirection */
        public final LayoutDirection getF() {
            NodeCoordinator nodeCoordinator = IntermediateLayoutModifierNode.this.m;
            nodeCoordinator.getClass();
            return nodeCoordinator.n.z;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        NodeChain nodeChain;
        LookaheadDelegate p;
        NodeCoordinator nodeCoordinator = this.m;
        if (((nodeCoordinator == null || (p = nodeCoordinator.getP()) == null) ? null : p.q) == null) {
            j.m("could not fetch lookahead coordinates");
            return;
        }
        LayoutNode layoutNode = DelegatableNodeKt.e(this).j;
        if (layoutNode == null || !layoutNode.i) {
            Modifier.Node node = this.f;
            if (!node.r) {
                j.m("visitAncestors called on an unattached node");
                return;
            }
            Modifier.Node node2 = node.j;
            LayoutNode layoutNodeE = DelegatableNodeKt.e(this);
            while (layoutNodeE != null) {
                if ((layoutNodeE.F.e.i & 512) != 0) {
                    while (node2 != null) {
                        if ((node2.h & 512) != 0) {
                            Modifier.Node nodeB = node2;
                            MutableVector mutableVector = null;
                            while (nodeB != null) {
                                if (!(nodeB instanceof IntermediateLayoutModifierNode) && (nodeB.h & 512) != 0 && (nodeB instanceof DelegatingNode)) {
                                    int i = 0;
                                    for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                        if ((node3.h & 512) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nodeB = node3;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeB != null) {
                                                    mutableVector.c(nodeB);
                                                    nodeB = null;
                                                }
                                                mutableVector.c(node3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                nodeB = DelegatableNodeKt.b(mutableVector);
                            }
                        }
                        node2 = node2.j;
                    }
                }
                layoutNodeE = layoutNodeE.z();
                node2 = (layoutNodeE == null || (nodeChain = layoutNodeE.F) == null) ? null : nodeChain.d;
            }
        }
    }

    public final MeasureResult N1(Measurable measurable, long j, long j2, long j3) {
        IntermediateMeasurablePlaceable intermediateMeasurablePlaceable = this.s;
        if (intermediateMeasurablePlaceable == null) {
            intermediateMeasurablePlaceable = new IntermediateMeasurablePlaceable(measurable);
        }
        this.s = intermediateMeasurablePlaceable;
        intermediateMeasurablePlaceable.k = measurable;
        throw null;
    }

    public final int O1(LayoutModifierNodeCoordinator layoutModifierNodeCoordinator, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return NodeMeasuringIntrinsics.a(new IntermediateLayoutModifierNode$maxIntermediateIntrinsicHeight$1(), layoutModifierNodeCoordinator, intrinsicMeasurable, i);
    }

    public final int P1(LayoutModifierNodeCoordinator layoutModifierNodeCoordinator, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return NodeMeasuringIntrinsics.b(new IntermediateLayoutModifierNode$maxIntermediateIntrinsicWidth$1(), layoutModifierNodeCoordinator, intrinsicMeasurable, i);
    }

    public final int Q1(LayoutModifierNodeCoordinator layoutModifierNodeCoordinator, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return NodeMeasuringIntrinsics.c(new IntermediateLayoutModifierNode$minIntermediateIntrinsicHeight$1(), layoutModifierNodeCoordinator, intrinsicMeasurable, i);
    }

    public final int R1(LayoutModifierNodeCoordinator layoutModifierNodeCoordinator, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return NodeMeasuringIntrinsics.d(new IntermediateLayoutModifierNode$minIntermediateIntrinsicWidth$1(), layoutModifierNodeCoordinator, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableV = measurable.v(j);
        return measureScope.V(placeableV.f, placeableV.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.layout.IntermediateLayoutModifierNode$measure$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope.d((Placeable.PlacementScope) obj, placeableV, 0, 0);
                return Unit.a;
            }
        });
    }
}
