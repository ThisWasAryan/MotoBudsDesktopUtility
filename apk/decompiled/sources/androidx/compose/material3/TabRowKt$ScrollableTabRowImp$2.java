package androidx.compose.material3;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TabRowKt$ScrollableTabRowImp$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ int g;
    public final /* synthetic */ Function3 h;
    public final /* synthetic */ Modifier i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ float l;
    public final /* synthetic */ Function2 m;
    public final /* synthetic */ Function2 n;
    public final /* synthetic */ ScrollState o;
    public final /* synthetic */ int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowKt$ScrollableTabRowImp$2(int i, Function3 function3, Modifier modifier, long j, long j2, float f, Function2 function2, Function2 function4, ScrollState scrollState, int i2) {
        super(2);
        this.g = i;
        this.h = function3;
        this.i = modifier;
        this.j = j;
        this.k = j2;
        this.l = f;
        this.m = function2;
        this.n = function4;
        this.o = scrollState;
        this.p = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        long j;
        ScrollState scrollState;
        ComposerImpl composerImpl;
        Modifier modifier;
        long j2;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.p | 1);
        TweenSpec tweenSpec = TabRowKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(-1696166011);
        int i2 = iA & 6;
        final int i3 = this.g;
        if (i2 == 0) {
            i = (composerImplO.h(i3) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i4 = iA & 48;
        final Function3 function3 = this.h;
        if (i4 == 0) {
            i |= composerImplO.k(function3) ? 32 : 16;
        }
        int i5 = iA & 384;
        Modifier modifier2 = this.i;
        if (i5 == 0) {
            i |= composerImplO.I(modifier2) ? 256 : 128;
        }
        int i6 = iA & 3072;
        long j3 = this.j;
        if (i6 == 0) {
            i |= composerImplO.i(j3) ? 2048 : 1024;
        }
        int i7 = iA & 24576;
        long j4 = this.k;
        if (i7 == 0) {
            i |= composerImplO.i(j4) ? 16384 : 8192;
        }
        int i8 = 196608 & iA;
        final float f = this.l;
        if (i8 == 0) {
            i |= composerImplO.g(f) ? 131072 : 65536;
        }
        int i9 = 1572864 & iA;
        final Function2 function2 = this.m;
        if (i9 == 0) {
            i |= composerImplO.k(function2) ? 1048576 : 524288;
        }
        int i10 = iA & 12582912;
        final Function2 function4 = this.n;
        if (i10 == 0) {
            i |= composerImplO.k(function4) ? 8388608 : 4194304;
        }
        int i11 = 100663296 & iA;
        final ScrollState scrollState2 = this.o;
        if (i11 == 0) {
            i |= composerImplO.I(scrollState2) ? 67108864 : 33554432;
        }
        if ((38347923 & i) == 38347922 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
            modifier = modifier2;
            j2 = j3;
            j = j4;
            scrollState = scrollState2;
        } else {
            composerImplO.n0();
            if ((iA & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            Function2<Composer, Integer, Unit> function5 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowKt$ScrollableTabRowImp$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Composer composer = (Composer) obj3;
                    if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                        composer.v();
                    } else {
                        composer.e(773894976);
                        composer.e(-492369756);
                        Object objF = composer.f();
                        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                        if (objF == composer$Companion$Empty$1) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composer));
                            composer.C(compositionScopedCoroutineScopeCanceller);
                            objF = compositionScopedCoroutineScopeCanceller;
                        }
                        composer.G();
                        ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF).f;
                        composer.G();
                        composer.e(121290627);
                        ScrollState scrollState3 = scrollState2;
                        boolean zI = composer.I(scrollState3) | composer.I(contextScope);
                        Object objF2 = composer.f();
                        if (zI || objF2 == composer$Companion$Empty$1) {
                            objF2 = new ScrollableTabData(scrollState3, contextScope);
                            composer.C(objF2);
                        }
                        final ScrollableTabData scrollableTabData = (ScrollableTabData) objF2;
                        composer.G();
                        Modifier modifierB = ClipKt.b(SelectableGroupKt.a(ScrollKt.a(SizeKt.q(SizeKt.a, Alignment.Companion.c, 2), scrollState3)));
                        composer.e(121291080);
                        boolean zG = composer.g(f) | composer.I(function4) | composer.I(function2) | composer.I(function3) | composer.k(scrollableTabData) | composer.h(i3);
                        Object objF3 = composer.f();
                        if (zG || objF3 == composer$Companion$Empty$1) {
                            final float f2 = f;
                            final Function2 function6 = function4;
                            final Function2 function7 = function2;
                            final int i12 = i3;
                            final Function3 function8 = function3;
                            Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function9 = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material3.TabRowKt$ScrollableTabRowImp$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    final SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj5;
                                    final long j5 = ((Constraints) obj6).a;
                                    TweenSpec tweenSpec2 = TabRowKt.a;
                                    int iB1 = subcomposeMeasureScope.b1(90.0f);
                                    final int iB2 = subcomposeMeasureScope.b1(f2);
                                    List listF = subcomposeMeasureScope.F(TabSlots.f, function6);
                                    Integer numValueOf = 0;
                                    int size = listF.size();
                                    for (int i13 = 0; i13 < size; i13++) {
                                        numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((Measurable) listF.get(i13)).c(Integer.MAX_VALUE)));
                                    }
                                    final int iIntValue = numValueOf.intValue();
                                    long jB = Constraints.b(j5, iB1, 0, iIntValue, iIntValue, 2);
                                    final ArrayList arrayList = new ArrayList();
                                    final ArrayList arrayList2 = new ArrayList();
                                    int size2 = listF.size();
                                    for (int i14 = 0; i14 < size2; i14++) {
                                        Measurable measurable = (Measurable) listF.get(i14);
                                        Placeable placeableV = measurable.v(jB);
                                        float fN = subcomposeMeasureScope.n(Math.min(measurable.u(placeableV.g), placeableV.f)) - (TabKt.c * 2.0f);
                                        arrayList.add(placeableV);
                                        arrayList2.add(new Dp(fN));
                                    }
                                    Integer numValueOf2 = Integer.valueOf(iB2 * 2);
                                    int size3 = arrayList.size();
                                    for (int i15 = 0; i15 < size3; i15++) {
                                        numValueOf2 = Integer.valueOf(numValueOf2.intValue() + ((Placeable) arrayList.get(i15)).f);
                                    }
                                    final int iIntValue2 = numValueOf2.intValue();
                                    final int i16 = i12;
                                    final Function3 function10 = function8;
                                    final Function2 function11 = function7;
                                    final ScrollableTabData scrollableTabData2 = scrollableTabData;
                                    return subcomposeMeasureScope.V(iIntValue2, iIntValue, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TabRowKt$ScrollableTabRowImp$1$1$1.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj7) {
                                            SubcomposeMeasureScope subcomposeMeasureScope2;
                                            int i17;
                                            Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj7;
                                            final ArrayList arrayList3 = new ArrayList();
                                            ArrayList arrayList4 = arrayList;
                                            int size4 = arrayList4.size();
                                            int i18 = iB2;
                                            int i19 = i18;
                                            int i20 = 0;
                                            while (true) {
                                                subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                if (i20 >= size4) {
                                                    break;
                                                }
                                                Placeable placeable = (Placeable) arrayList4.get(i20);
                                                Placeable.PlacementScope.g(placementScope, placeable, i19, 0);
                                                arrayList3.add(new TabPosition(subcomposeMeasureScope2.n(i19), subcomposeMeasureScope2.n(placeable.f), ((Dp) arrayList2.get(i20)).f));
                                                i19 += placeable.f;
                                                i20++;
                                            }
                                            List listF2 = subcomposeMeasureScope2.F(TabSlots.g, function11);
                                            int size5 = listF2.size();
                                            int i21 = 0;
                                            while (true) {
                                                i17 = iIntValue;
                                                if (i21 >= size5) {
                                                    break;
                                                }
                                                Measurable measurable2 = (Measurable) listF2.get(i21);
                                                long j6 = j5;
                                                int i22 = iIntValue2;
                                                Placeable placeableV2 = measurable2.v(Constraints.b(j6, i22, i22, 0, 0, 8));
                                                Placeable.PlacementScope.g(placementScope, placeableV2, 0, i17 - placeableV2.g);
                                                i21++;
                                            }
                                            final Function3 function12 = function10;
                                            List listF3 = subcomposeMeasureScope2.F(TabSlots.h, new ComposableLambdaImpl(358596038, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowKt.ScrollableTabRowImp.1.1.1.2.3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj8, Object obj9) {
                                                    Composer composer2 = (Composer) obj8;
                                                    if ((((Number) obj9).intValue() & 3) == 2 && composer2.r()) {
                                                        composer2.v();
                                                    } else {
                                                        function12.g(arrayList3, composer2, 0);
                                                    }
                                                    return Unit.a;
                                                }
                                            }, true));
                                            int size6 = listF3.size();
                                            for (int i23 = 0; i23 < size6; i23++) {
                                                Placeable.PlacementScope.g(placementScope, ((Measurable) listF3.get(i23)).v(Constraints.Companion.c(iIntValue2, i17)), 0, 0);
                                            }
                                            ScrollableTabData scrollableTabData3 = scrollableTabData2;
                                            ScrollState scrollState4 = scrollableTabData3.a;
                                            Integer num = scrollableTabData3.c;
                                            int i24 = i16;
                                            if (num == null || num.intValue() != i24) {
                                                scrollableTabData3.c = Integer.valueOf(i24);
                                                TabPosition tabPosition = (TabPosition) CollectionsKt.B(i24, arrayList3);
                                                if (tabPosition != null) {
                                                    TabPosition tabPosition2 = (TabPosition) CollectionsKt.E(arrayList3);
                                                    int iB3 = subcomposeMeasureScope2.b1(tabPosition2.a + tabPosition2.b) + i18;
                                                    int iF = iB3 - scrollState4.d.f();
                                                    int iB4 = subcomposeMeasureScope2.b1(tabPosition.a) - ((iF / 2) - (subcomposeMeasureScope2.b1(tabPosition.b) / 2));
                                                    int i25 = iB3 - iF;
                                                    if (i25 < 0) {
                                                        i25 = 0;
                                                    }
                                                    int iC = RangesKt.c(iB4, 0, i25);
                                                    if (scrollState4.a.f() != iC) {
                                                        BuildersKt.c(scrollableTabData3.b, null, null, new ScrollableTabData$onLaidOut$1$1(scrollableTabData3, iC, null), 3);
                                                    }
                                                }
                                            }
                                            return Unit.a;
                                        }
                                    });
                                }
                            };
                            composer.C(function9);
                            objF3 = function9;
                        }
                        composer.G();
                        SubcomposeLayoutKt.a(modifierB, (Function2) objF3, composer, 0, 0);
                    }
                    return Unit.a;
                }
            };
            j = j4;
            scrollState = scrollState2;
            i3 = i3;
            int i12 = ((i >> 6) & 14) | 12582912;
            int i13 = i >> 3;
            composerImpl = composerImplO;
            modifier = modifier2;
            j2 = j3;
            SurfaceKt.a(modifier, null, j2, j, 0.0f, 0.0f, null, ComposableLambdaKt.b(composerImplO, -1178901494, function5), composerImpl, i12 | (i13 & 896) | (i13 & 7168), 114);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new TabRowKt$ScrollableTabRowImp$2(i3, function3, modifier, j2, j, f, function2, function4, scrollState, iA);
        }
        return Unit.a;
    }
}
