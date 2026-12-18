package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.MeasureScopeWithLayoutNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ListItemKt {
    public static final void a(final Function2 function2, final Function2 function3, final ComposableLambdaImpl composableLambdaImpl, final Function2 function4, final Function2 function5, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(2052297037);
        if ((i & 6) == 0) {
            i2 = (composerImplO.k(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.k(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.k(function4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.k(function5) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerImplO.r()) {
            composerImplO.v();
        } else {
            final LayoutDirection layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            List listH = CollectionsKt.H(composableLambdaImpl, function4 == null ? ComposableSingletons$ListItemKt.a : function4, function5 == null ? ComposableSingletons$ListItemKt.b : function5, function2 == null ? ComposableSingletons$ListItemKt.c : function2, function3 == null ? ComposableSingletons$ListItemKt.d : function3);
            composerImplO.e(1361340338);
            boolean zI = composerImplO.I(layoutDirection);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF == composer$Companion$Empty$1) {
                objF = new MultiContentMeasurePolicy() { // from class: androidx.compose.material3.ListItemKt$ListItemLayout$1$1
                    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
                    public final MeasureResult c(final MeasureScope measureScope, ArrayList arrayList, long j) {
                        char c;
                        int iB1;
                        float f;
                        List list = (List) arrayList.get(0);
                        List list2 = (List) arrayList.get(1);
                        List list3 = (List) arrayList.get(2);
                        List list4 = (List) arrayList.get(3);
                        List list5 = (List) arrayList.get(4);
                        long jH = ConstraintsKt.h(-measureScope.b1(32.0f), -measureScope.b1(16.0f), Constraints.b(j, 0, 0, 0, 0, 10));
                        Measurable measurable = (Measurable) CollectionsKt.y(list4);
                        Placeable placeableV = measurable != null ? measurable.v(jH) : null;
                        float f2 = TextFieldImplKt.b;
                        int i3 = placeableV != null ? placeableV.f : 0;
                        Measurable measurable2 = (Measurable) CollectionsKt.y(list5);
                        final Placeable placeableV2 = measurable2 != null ? measurable2.v(ConstraintsKt.i(-i3, 0, 2, jH)) : null;
                        int i4 = i3 + (placeableV2 != null ? placeableV2.f : 0);
                        Measurable measurable3 = (Measurable) CollectionsKt.y(list);
                        Placeable placeableV3 = measurable3 != null ? measurable3.v(ConstraintsKt.i(-i4, 0, 2, jH)) : null;
                        int i5 = placeableV3 != null ? placeableV3.g : 0;
                        Measurable measurable4 = (Measurable) CollectionsKt.y(list3);
                        final Placeable placeableV4 = measurable4 != null ? measurable4.v(ConstraintsKt.h(-i4, -i5, jH)) : null;
                        int i6 = i5 + (placeableV4 != null ? placeableV4.g : 0);
                        boolean z = (placeableV4 == null || placeableV4.A(AlignmentLineKt.a) == placeableV4.A(AlignmentLineKt.b)) ? false : true;
                        Measurable measurable5 = (Measurable) CollectionsKt.y(list2);
                        Placeable placeableV5 = measurable5 != null ? measurable5.v(ConstraintsKt.h(-i4, -i6, jH)) : null;
                        boolean z2 = placeableV5 != null;
                        boolean z3 = placeableV4 != null;
                        if ((z2 && z3) || z) {
                            c = 3;
                        } else {
                            c = (z2 || z3) ? (char) 2 : (char) 1;
                        }
                        boolean z4 = c == 3;
                        float f3 = z4 ? 12.0f : 8.0f;
                        float f4 = z4 ? 12.0f : 8.0f;
                        final PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(16.0f, f3, 16.0f, f4);
                        if (Constraints.e(j)) {
                            iB1 = Constraints.i(j);
                        } else {
                            LayoutDirection layoutDirection2 = layoutDirection;
                            iB1 = measureScope.b1(paddingValuesImpl.c(layoutDirection2) + paddingValuesImpl.b(layoutDirection2)) + (placeableV != 0 ? placeableV.f : 0) + Math.max(placeableV3 != null ? placeableV3.f : 0, Math.max(placeableV5 != null ? placeableV5.f : 0, placeableV4 != null ? placeableV4.f : 0)) + (placeableV2 != null ? placeableV2.f : 0);
                        }
                        if (c == 1) {
                            f = 56.0f;
                        } else {
                            f = c == 2 ? 72.0f : 88.0f;
                        }
                        float f5 = f4 + f3;
                        int iMax = Math.max(Math.max(Constraints.j(j), measureScope.b1(f)), Math.max(placeableV != 0 ? placeableV.g : 0, Math.max((placeableV3 != null ? placeableV3.g : 0) + (placeableV5 != null ? placeableV5.g : 0) + (placeableV4 != null ? placeableV4.g : 0), placeableV2 != null ? placeableV2.g : 0)) + measureScope.b1(f5));
                        int iH = Constraints.h(j);
                        final int i7 = iMax > iH ? iH : iMax;
                        final LayoutDirection layoutDirection3 = layoutDirection;
                        final Placeable placeable = placeableV3;
                        final boolean z5 = z4;
                        final Placeable placeable2 = placeableV5;
                        final Placeable placeable3 = placeableV;
                        final int i8 = iB1;
                        return measureScope.V(i8, i7, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ListItemKt$place$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj) {
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                                PaddingValuesImpl paddingValuesImpl2 = paddingValuesImpl;
                                LayoutDirection layoutDirection4 = layoutDirection3;
                                float fD = PaddingKt.d(paddingValuesImpl2, layoutDirection4);
                                MeasureScope measureScope2 = measureScope;
                                int iB2 = measureScope2.b1(fD);
                                int iB3 = measureScope2.b1(PaddingKt.c(paddingValuesImpl2, layoutDirection4));
                                int iB4 = measureScope2.b1(paddingValuesImpl2.b);
                                BiasAlignment.Vertical vertical = Alignment.Companion.i;
                                int i9 = i7;
                                boolean z6 = z5;
                                Placeable placeable4 = placeable3;
                                if (placeable4 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable4, iB2, z6 ? iB4 : vertical.a(placeable4.g, i9));
                                }
                                Placeable placeable5 = placeableV2;
                                if (placeable5 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable5, (i8 - iB3) - placeable5.f, z6 ? iB4 : vertical.a(placeable5.g, i9));
                                }
                                float f6 = TextFieldImplKt.b;
                                int i10 = iB2 + (placeable4 != null ? placeable4.f : 0);
                                Placeable placeable6 = placeableV4;
                                Placeable placeable7 = placeable2;
                                Placeable placeable8 = placeable;
                                if (!z6) {
                                    iB4 = vertical.a((placeable8 != null ? placeable8.g : 0) + (placeable7 != null ? placeable7.g : 0) + (placeable6 != null ? placeable6.g : 0), i9);
                                }
                                if (placeable7 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable7, i10, iB4);
                                }
                                int i11 = iB4 + (placeable7 != null ? placeable7.g : 0);
                                if (placeable8 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable8, i10, i11);
                                }
                                int i12 = i11 + (placeable8 != null ? placeable8.g : 0);
                                if (placeable6 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable6, i10, i12);
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                composerImplO.C(objF);
            }
            final MultiContentMeasurePolicy multiContentMeasurePolicy = (MultiContentMeasurePolicy) objF;
            composerImplO.T(false);
            composerImplO.e(1399185516);
            ComposableLambdaImpl composableLambdaImplA = LayoutKt.a(listH);
            composerImplO.e(1157296644);
            boolean zI2 = composerImplO.I(multiContentMeasurePolicy);
            Object objF2 = composerImplO.f();
            if (zI2 || objF2 == composer$Companion$Empty$1) {
                objF2 = new MeasurePolicy() { // from class: androidx.compose.ui.layout.MultiContentMeasurePolicyKt$createMeasurePolicy$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult a(MeasureScope measureScope, List list, long j) {
                        return multiContentMeasurePolicy.c(measureScope, MeasureScopeWithLayoutNodeKt.a(measureScope), j);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final int b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return multiContentMeasurePolicy.b(intrinsicMeasureScope, MeasureScopeWithLayoutNodeKt.a(intrinsicMeasureScope), i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final int c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return multiContentMeasurePolicy.e(intrinsicMeasureScope, MeasureScopeWithLayoutNodeKt.a(intrinsicMeasureScope), i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final int d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return multiContentMeasurePolicy.a(intrinsicMeasureScope, MeasureScopeWithLayoutNodeKt.a(intrinsicMeasureScope), i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final int e(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return multiContentMeasurePolicy.d(intrinsicMeasureScope, MeasureScopeWithLayoutNodeKt.a(intrinsicMeasureScope), i3);
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            MeasurePolicy measurePolicy = (MeasurePolicy) objF2;
            composerImplO.e(-1323940314);
            int i3 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(Modifier.Companion.f);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicy, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function6 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i3))) {
                l.v(i3, composerImplO, i3, function6);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            composableLambdaImplA.invoke(composerImplO, 0);
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ListItemKt$ListItemLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    ListItemKt.a(function2, function3, composableLambdaImpl, function4, function5, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
