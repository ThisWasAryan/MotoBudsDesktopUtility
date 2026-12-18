package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.material3.tokens.PrimaryNavigationTabTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import defpackage.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TabRowKt {
    public static final TweenSpec a = AnimationSpecKt.d(250, 0, EasingKt.a, 2);

    public static final void a(int i, final Modifier modifier, long j, long j2, final ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, final ComposableLambdaImpl composableLambdaImpl3, Composer composer, final int i2) {
        final int i3;
        int i4;
        int i5;
        long j3;
        long j4;
        ComposerImpl composerImpl;
        final long j5;
        final long j6;
        ComposerImpl composerImplO = composer.o(-1199178586);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = (composerImplO.h(i3) ? 4 : 2) | i2;
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImplO.I(modifier) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerImplO.k(composableLambdaImpl) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerImplO.k(composableLambdaImpl2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerImplO.k(composableLambdaImpl3) ? 1048576 : 524288;
        }
        if ((599187 & i4) == 599186 && composerImplO.r()) {
            composerImplO.v();
            j5 = j;
            j6 = j2;
            composerImpl = composerImplO;
        } else {
            composerImplO.n0();
            if ((i2 & 1) == 0 || composerImplO.Z()) {
                composerImplO.e(-2069154037);
                long jD = ColorSchemeKt.d(PrimaryNavigationTabTokens.b, composerImplO);
                composerImplO.G();
                composerImplO.e(1410362619);
                long jD2 = ColorSchemeKt.d(PrimaryNavigationTabTokens.d, composerImplO);
                composerImplO.G();
                i5 = i4 & (-8065);
                j3 = jD;
                j4 = jD2;
            } else {
                composerImplO.v();
                i5 = i4 & (-8065);
                j3 = j;
                j4 = j2;
            }
            composerImplO.U();
            composerImpl = composerImplO;
            b(modifier, j3, j4, composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, composerImpl, (i5 >> 3) & 524286);
            j5 = j3;
            j6 = j4;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowKt$TabRow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    TabRowKt.a(i3, modifier, j5, j6, composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, (Composer) obj, RecomposeScopeImplKt.a(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(Modifier modifier, final long j, final long j2, final ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, final ComposableLambdaImpl composableLambdaImpl3, Composer composer, final int i) {
        final Modifier modifier2;
        int i2;
        ComposerImpl composerImpl;
        ComposerImpl composerImplO = composer.o(-160898917);
        if ((i & 6) == 0) {
            modifier2 = modifier;
            i2 = (composerImplO.I(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.i(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.i(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl3) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
        } else {
            int i3 = i2 << 3;
            composerImpl = composerImplO;
            SurfaceKt.a(SelectableGroupKt.a(modifier2), null, j, j2, 0.0f, 0.0f, null, ComposableLambdaKt.b(composerImplO, -1617702432, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowKt$TabRowWithSubcomposeImpl$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        FillElement fillElement = SizeKt.a;
                        composer2.e(-1028159188);
                        final ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl3;
                        boolean zI = composer2.I(composableLambdaImpl4);
                        final ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl2;
                        boolean zI2 = zI | composer2.I(composableLambdaImpl5);
                        final ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl;
                        boolean zI3 = zI2 | composer2.I(composableLambdaImpl6);
                        Object objF = composer2.f();
                        if (zI3 || objF == Composer.Companion.a) {
                            objF = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material3.TabRowKt$TabRowWithSubcomposeImpl$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    final SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj3;
                                    final long j3 = ((Constraints) obj4).a;
                                    final int i4 = Constraints.i(j3);
                                    List listF = subcomposeMeasureScope.F(TabSlots.f, composableLambdaImpl4);
                                    int size = listF.size();
                                    final Ref.IntRef intRef = new Ref.IntRef();
                                    if (size > 0) {
                                        intRef.f = i4 / size;
                                    }
                                    Integer numValueOf = 0;
                                    int size2 = listF.size();
                                    for (int i5 = 0; i5 < size2; i5++) {
                                        numValueOf = Integer.valueOf(Math.max(((Measurable) listF.get(i5)).c(intRef.f), numValueOf.intValue()));
                                    }
                                    final int iIntValue = numValueOf.intValue();
                                    final ArrayList arrayList = new ArrayList(listF.size());
                                    int size3 = listF.size();
                                    int iD = 0;
                                    while (iD < size3) {
                                        Measurable measurable = (Measurable) listF.get(iD);
                                        int i6 = intRef.f;
                                        iD = l.d(measurable, Constraints.a(i6, i6, iIntValue, iIntValue), arrayList, iD, 1);
                                    }
                                    final ArrayList arrayList2 = new ArrayList(size);
                                    for (int i7 = 0; i7 < size; i7++) {
                                        Dp dp = new Dp(subcomposeMeasureScope.n(Math.min(((Measurable) listF.get(i7)).u(iIntValue), intRef.f)) - (TabKt.c * 2.0f));
                                        Dp dp2 = new Dp(24.0f);
                                        if (dp.compareTo(dp2) < 0) {
                                            dp = dp2;
                                        }
                                        arrayList2.add(new TabPosition(subcomposeMeasureScope.n(intRef.f) * i7, subcomposeMeasureScope.n(intRef.f), dp.f));
                                    }
                                    final ComposableLambdaImpl composableLambdaImpl7 = composableLambdaImpl5;
                                    final ComposableLambdaImpl composableLambdaImpl8 = composableLambdaImpl6;
                                    return subcomposeMeasureScope.V(i4, iIntValue, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TabRowKt$TabRowWithSubcomposeImpl$1$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj5) {
                                            int i8;
                                            Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj5;
                                            ArrayList arrayList3 = arrayList;
                                            int size4 = arrayList3.size();
                                            for (int i9 = 0; i9 < size4; i9++) {
                                                Placeable.PlacementScope.g(placementScope, (Placeable) arrayList3.get(i9), intRef.f * i9, 0);
                                            }
                                            TabSlots tabSlots = TabSlots.g;
                                            ComposableLambdaImpl composableLambdaImpl9 = composableLambdaImpl7;
                                            SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                            List listF2 = subcomposeMeasureScope2.F(tabSlots, composableLambdaImpl9);
                                            int size5 = listF2.size();
                                            int i10 = 0;
                                            while (true) {
                                                i8 = iIntValue;
                                                if (i10 >= size5) {
                                                    break;
                                                }
                                                Placeable placeableV = ((Measurable) listF2.get(i10)).v(Constraints.b(j3, 0, 0, 0, 0, 11));
                                                Placeable.PlacementScope.g(placementScope, placeableV, 0, i8 - placeableV.g);
                                                i10++;
                                            }
                                            final ComposableLambdaImpl composableLambdaImpl10 = composableLambdaImpl8;
                                            final ArrayList arrayList4 = arrayList2;
                                            List listF3 = subcomposeMeasureScope2.F(TabSlots.h, new ComposableLambdaImpl(1621992604, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowKt.TabRowWithSubcomposeImpl.1.1.1.1.3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer3 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer3.r()) {
                                                        composer3.v();
                                                    } else {
                                                        composableLambdaImpl10.g(arrayList4, composer3, 0);
                                                    }
                                                    return Unit.a;
                                                }
                                            }, true));
                                            int size6 = listF3.size();
                                            for (int i11 = 0; i11 < size6; i11++) {
                                                Placeable.PlacementScope.g(placementScope, ((Measurable) listF3.get(i11)).v(Constraints.Companion.c(i4, i8)), 0, 0);
                                            }
                                            return Unit.a;
                                        }
                                    });
                                }
                            };
                            composer2.C(objF);
                        }
                        composer2.G();
                        SubcomposeLayoutKt.a(fillElement, (Function2) objF, composer2, 6, 0);
                    }
                    return Unit.a;
                }
            }), composerImpl, (i3 & 896) | 12582912 | (i3 & 7168), 114);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowKt$TabRowWithSubcomposeImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    TabRowKt.b(modifier2, j, j2, composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
