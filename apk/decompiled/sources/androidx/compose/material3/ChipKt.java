package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import defpackage.e3;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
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
public final class ChipKt {
    public static final /* synthetic */ int a = 0;

    public static final void a(final Function2 function2, final TextStyle textStyle, final long j, final Function2 function3, final Function2 function4, final Function2 function5, final long j2, final long j3, final PaddingValues paddingValues, Composer composer, final int i) {
        Function2 function6;
        int i2;
        Function2 function7;
        Function2 function8;
        Function2 function9;
        long j4;
        long j5;
        ComposerImpl composerImplO = composer.o(-782878228);
        if ((i & 6) == 0) {
            function6 = function2;
            i2 = (composerImplO.k(function6) ? 4 : 2) | i;
        } else {
            function6 = function2;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.I(textStyle) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.i(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function7 = function3;
            i2 |= composerImplO.k(function7) ? 2048 : 1024;
        } else {
            function7 = function3;
        }
        if ((i & 24576) == 0) {
            function8 = function4;
            i2 |= composerImplO.k(function8) ? 16384 : 8192;
        } else {
            function8 = function4;
        }
        if ((196608 & i) == 0) {
            function9 = function5;
            i2 |= composerImplO.k(function9) ? 131072 : 65536;
        } else {
            function9 = function5;
        }
        if ((1572864 & i) == 0) {
            j4 = j2;
            i2 |= composerImplO.i(j4) ? 1048576 : 524288;
        } else {
            j4 = j2;
        }
        if ((12582912 & i) == 0) {
            j5 = j3;
            i2 |= composerImplO.i(j5) ? 8388608 : 4194304;
        } else {
            j5 = j3;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerImplO.g(32.0f) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= composerImplO.I(paddingValues) ? 536870912 : 268435456;
        }
        if ((i2 & 306783379) == 306783378 && composerImplO.r()) {
            composerImplO.v();
        } else {
            final Function2 function10 = function6;
            final Function2 function11 = function7;
            final Function2 function12 = function8;
            final Function2 function13 = function9;
            final long j6 = j4;
            final long j7 = j5;
            CompositionLocalKt.b(new ProvidedValue[]{ContentColorKt.a.b(new Color(j)), TextKt.a.b(textStyle)}, ComposableLambdaKt.b(composerImplO, 1748799148, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ChipKt$ChipContent$1

                /* JADX INFO: renamed from: androidx.compose.material3.ChipKt$ChipContent$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                @SourceDebugExtension
                final class AnonymousClass1 implements MeasurePolicy {
                    public static final AnonymousClass1 a = new AnonymousClass1();

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult a(MeasureScope measureScope, List list, long j) {
                        Object obj;
                        Object obj2;
                        int size = list.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                obj = null;
                                break;
                            }
                            obj = list.get(i);
                            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj), "leadingIcon")) {
                                break;
                            }
                            i++;
                        }
                        Measurable measurable = (Measurable) obj;
                        final Placeable placeableV = measurable != null ? measurable.v(Constraints.b(j, 0, 0, 0, 0, 10)) : null;
                        float f = TextFieldImplKt.b;
                        int i2 = placeableV != null ? placeableV.f : 0;
                        final int i3 = placeableV != null ? placeableV.g : 0;
                        int size2 = list.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                obj2 = null;
                                break;
                            }
                            obj2 = list.get(i4);
                            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj2), "trailingIcon")) {
                                break;
                            }
                            i4++;
                        }
                        Measurable measurable2 = (Measurable) obj2;
                        final Placeable placeableV2 = measurable2 != null ? measurable2.v(Constraints.b(j, 0, 0, 0, 0, 10)) : null;
                        int i5 = placeableV2 != null ? placeableV2.f : 0;
                        final int i6 = placeableV2 != null ? placeableV2.g : 0;
                        int size3 = list.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Measurable measurable3 = (Measurable) list.get(i7);
                            if (Intrinsics.a(LayoutIdKt.a(measurable3), "label")) {
                                final Placeable placeableV3 = measurable3.v(ConstraintsKt.i(-(i2 + i5), 0, 2, j));
                                int i8 = placeableV3.f + i2 + i5;
                                final int iMax = Math.max(i3, Math.max(placeableV3.g, i6));
                                final int i9 = i2;
                                return measureScope.V(i8, iMax, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ChipKt.ChipContent.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj3) {
                                        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj3;
                                        int i10 = iMax;
                                        BiasAlignment.Vertical vertical = Alignment.Companion.i;
                                        Placeable placeable = placeableV;
                                        if (placeable != null) {
                                            Placeable.PlacementScope.g(placementScope, placeable, 0, vertical.a(i3, i10));
                                        }
                                        Placeable placeable2 = placeableV3;
                                        int i11 = i9;
                                        Placeable.PlacementScope.g(placementScope, placeable2, i11, 0);
                                        Placeable placeable3 = placeableV2;
                                        if (placeable3 != null) {
                                            Placeable.PlacementScope.g(placementScope, placeable3, i11 + placeable2.f, vertical.a(i6, i10));
                                        }
                                        return Unit.a;
                                    }
                                });
                            }
                            i7++;
                            i2 = i2;
                        }
                        j.z("Collection contains no element matching the predicate.");
                        return null;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    Throwable th;
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        Modifier.Companion companion = Modifier.Companion.f;
                        Modifier modifierE = PaddingKt.e(SizeKt.b(companion, 32.0f, 1), paddingValues);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function0 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function0);
                        } else {
                            composer2.A();
                        }
                        Function2 function14 = ComposeUiNode.Companion.g;
                        Updater.a(composer2, AnonymousClass1.a, function14);
                        Function2 function15 = ComposeUiNode.Companion.f;
                        Updater.a(composer2, persistentCompositionLocalMapZ, function15);
                        Function2 function16 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function16);
                        }
                        e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                        composer2.e(651014416);
                        BiasAlignment biasAlignment = Alignment.Companion.d;
                        Function2 function17 = function12;
                        Function2 function18 = function11;
                        if (function17 == null && function18 == null) {
                            function16 = function16;
                            th = null;
                        } else {
                            th = null;
                            Modifier modifierB = LayoutIdKt.b(companion, "leadingIcon");
                            composer2.e(733328855);
                            MeasurePolicy measurePolicyC = BoxKt.c(biasAlignment, false, composer2);
                            composer2.e(-1323940314);
                            int p2 = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer2.z();
                            ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierB);
                            if (composer2.s() == null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer2.q();
                            if (composer2.getO()) {
                                composer2.t(function0);
                            } else {
                                composer2.A();
                            }
                            Updater.a(composer2, measurePolicyC, function14);
                            Updater.a(composer2, persistentCompositionLocalMapZ2, function15);
                            if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p2))) {
                                e3.t(p2, composer2, p2, function16);
                            }
                            e3.w(composer2, composableLambdaImplC2, composer2, 0, 2058660585);
                            if (function17 != null) {
                                composer2.e(1725997168);
                                function17.invoke(composer2, 0);
                                composer2.G();
                            } else if (function18 != null) {
                                composer2.e(1725997271);
                                CompositionLocalKt.a(ContentColorKt.a.b(new Color(j6)), function18, composer2, 0);
                                composer2.G();
                            } else {
                                composer2.e(1725997533);
                                composer2.G();
                            }
                            e3.v(composer2);
                        }
                        composer2.G();
                        Modifier modifierB2 = LayoutIdKt.b(companion, "label");
                        int i3 = ChipKt.a;
                        Modifier modifierG = PaddingKt.g(modifierB2, 8.0f, 0.0f);
                        composer2.e(693286680);
                        MeasurePolicy measurePolicyA = RowKt.a(Arrangement.a, Alignment.Companion.i, composer2);
                        composer2.e(-1323940314);
                        int p3 = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ3 = composer2.z();
                        ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierG);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw th;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function0);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyA, function14);
                        Updater.a(composer2, persistentCompositionLocalMapZ3, function15);
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p3))) {
                            e3.t(p3, composer2, p3, function16);
                        }
                        e3.w(composer2, composableLambdaImplC3, composer2, 0, 2058660585);
                        function10.invoke(composer2, 0);
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                        composer2.e(-313041442);
                        Function2 function19 = function13;
                        if (function19 != null) {
                            Modifier modifierB3 = LayoutIdKt.b(companion, "trailingIcon");
                            composer2.e(733328855);
                            MeasurePolicy measurePolicyC2 = BoxKt.c(biasAlignment, false, composer2);
                            composer2.e(-1323940314);
                            int p4 = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ4 = composer2.z();
                            ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(modifierB3);
                            if (composer2.s() == null) {
                                ComposablesKt.b();
                                throw th;
                            }
                            composer2.q();
                            if (composer2.getO()) {
                                composer2.t(function0);
                            } else {
                                composer2.A();
                            }
                            Updater.a(composer2, measurePolicyC2, function14);
                            Updater.a(composer2, persistentCompositionLocalMapZ4, function15);
                            if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p4))) {
                                e3.t(p4, composer2, p4, function16);
                            }
                            e3.w(composer2, composableLambdaImplC4, composer2, 0, 2058660585);
                            CompositionLocalKt.a(ContentColorKt.a.b(new Color(j7)), function19, composer2, 0);
                            composer2.G();
                            composer2.H();
                            composer2.G();
                            composer2.G();
                        }
                        composer2.G();
                        composer2.G();
                        composer2.H();
                        composer2.G();
                    }
                    return Unit.a;
                }
            }), composerImplO, 48);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ChipKt$ChipContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    ChipKt.a(function2, textStyle, j, function3, function4, function5, j2, j3, paddingValues, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
