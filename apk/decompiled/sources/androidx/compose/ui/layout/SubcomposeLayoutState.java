package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import defpackage.j;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeLayoutState;", "", "PrecomposedSlotHandle", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SubcomposeLayoutState {
    public final SubcomposeSlotReusePolicy a;
    public LayoutNodeSubcompositionsState b;
    public final Function2 c = new Function2<LayoutNode, SubcomposeLayoutState, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            LayoutNode layoutNode = (LayoutNode) obj;
            SubcomposeLayoutState subcomposeLayoutState = this.g;
            SubcomposeSlotReusePolicy subcomposeSlotReusePolicy = subcomposeLayoutState.a;
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNode.H;
            if (layoutNodeSubcompositionsState == null) {
                layoutNodeSubcompositionsState = new LayoutNodeSubcompositionsState(layoutNode, subcomposeSlotReusePolicy);
                layoutNode.H = layoutNodeSubcompositionsState;
            }
            subcomposeLayoutState.b = layoutNodeSubcompositionsState;
            subcomposeLayoutState.a().b();
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsStateA = subcomposeLayoutState.a();
            if (layoutNodeSubcompositionsStateA.h != subcomposeSlotReusePolicy) {
                layoutNodeSubcompositionsStateA.h = subcomposeSlotReusePolicy;
                layoutNodeSubcompositionsStateA.c(false);
                LayoutNode.Z(layoutNodeSubcompositionsStateA.f, false, 3);
            }
            return Unit.a;
        }
    };
    public final Function2 d = new Function2<LayoutNode, CompositionContext, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setCompositionContext$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            this.g.a().g = (CompositionContext) obj2;
            return Unit.a;
        }
    };
    public final Function2 e = new Function2<LayoutNode, Function2<? super SubcomposeMeasureScope, ? super Constraints, ? extends MeasureResult>, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setMeasurePolicy$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            final Function2 function2 = (Function2) obj2;
            final LayoutNodeSubcompositionsState layoutNodeSubcompositionsStateA = this.g.a();
            ((LayoutNode) obj).c(new LayoutNode.NoIntrinsicsMeasurePolicy(layoutNodeSubcompositionsStateA.u) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                public final MeasureResult a(MeasureScope measureScope, List list, long j) {
                    final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNodeSubcompositionsStateA;
                    LayoutNodeSubcompositionsState.Scope scope = layoutNodeSubcompositionsState.m;
                    scope.f = measureScope.getF();
                    scope.g = measureScope.getG();
                    scope.h = measureScope.getH();
                    boolean zD0 = measureScope.D0();
                    Function2 function3 = function2;
                    if (zD0 || layoutNodeSubcompositionsState.f.j == null) {
                        layoutNodeSubcompositionsState.i = 0;
                        final MeasureResult measureResult = (MeasureResult) function3.invoke(scope, new Constraints(j));
                        final int i = layoutNodeSubcompositionsState.i;
                        return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$2
                            @Override // androidx.compose.ui.layout.MeasureResult
                            /* JADX INFO: renamed from: b */
                            public final int getB() {
                                return measureResult.getB();
                            }

                            @Override // androidx.compose.ui.layout.MeasureResult
                            /* JADX INFO: renamed from: c */
                            public final int getA() {
                                return measureResult.getA();
                            }

                            @Override // androidx.compose.ui.layout.MeasureResult
                            /* JADX INFO: renamed from: g */
                            public final Map getC() {
                                return measureResult.getC();
                            }

                            @Override // androidx.compose.ui.layout.MeasureResult
                            public final void h() {
                                int i2 = i;
                                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = layoutNodeSubcompositionsState;
                                layoutNodeSubcompositionsState2.i = i2;
                                measureResult.h();
                                layoutNodeSubcompositionsState2.a(layoutNodeSubcompositionsState2.i);
                            }
                        };
                    }
                    layoutNodeSubcompositionsState.j = 0;
                    final MeasureResult measureResult2 = (MeasureResult) function3.invoke(layoutNodeSubcompositionsState.n, new Constraints(j));
                    final int i2 = layoutNodeSubcompositionsState.j;
                    return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1
                        @Override // androidx.compose.ui.layout.MeasureResult
                        /* JADX INFO: renamed from: b */
                        public final int getB() {
                            return measureResult2.getB();
                        }

                        @Override // androidx.compose.ui.layout.MeasureResult
                        /* JADX INFO: renamed from: c */
                        public final int getA() {
                            return measureResult2.getA();
                        }

                        @Override // androidx.compose.ui.layout.MeasureResult
                        /* JADX INFO: renamed from: g */
                        public final Map getC() {
                            return measureResult2.getC();
                        }

                        @Override // androidx.compose.ui.layout.MeasureResult
                        public final void h() {
                            int i3 = i2;
                            final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = layoutNodeSubcompositionsState;
                            layoutNodeSubcompositionsState2.j = i3;
                            measureResult2.h();
                            CollectionsKt.S(layoutNodeSubcompositionsState2.q.entrySet(), new Function1<Map.Entry<Object, SubcomposeLayoutState.PrecomposedSlotHandle>, Boolean>() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$disposeUnusedSlotsInPostLookahead$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj3) {
                                    boolean z;
                                    Map.Entry entry = (Map.Entry) obj3;
                                    Object key = entry.getKey();
                                    SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = (SubcomposeLayoutState.PrecomposedSlotHandle) entry.getValue();
                                    LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                    int iL = layoutNodeSubcompositionsState3.r.l(key);
                                    if (iL < 0 || iL >= layoutNodeSubcompositionsState3.j) {
                                        precomposedSlotHandle.b();
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    return Boolean.valueOf(z);
                                }
                            });
                        }
                    };
                }
            });
            return Unit.a;
        }
    };

    public SubcomposeLayoutState(SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.a = subcomposeSlotReusePolicy;
    }

    public final LayoutNodeSubcompositionsState a() {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.b;
        if (layoutNodeSubcompositionsState != null) {
            return layoutNodeSubcompositionsState;
        }
        j.x("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface PrecomposedSlotHandle {
        default int a() {
            return 0;
        }

        void b();

        default void c(long j, int i) {
        }
    }
}
