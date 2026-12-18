package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldKt {
    public static final void a(Function2 function2, final Function2 function3, Function3 function4, final Function2 function5, final Function2 function6, final Function2 function7, final Function2 function8, final boolean z, float f, final ComposableLambdaImpl composableLambdaImpl, Function2 function9, final PaddingValues paddingValues, Composer composer, final int i) {
        int i2;
        boolean z2;
        Function2 function10;
        boolean z3;
        float f2;
        boolean z4;
        float f3;
        boolean z5;
        Function3 function11;
        Function2 function12;
        Function2 function13;
        boolean z6;
        boolean z7;
        ComposerImpl composerImplO = composer.o(-1830307184);
        int i3 = i & 6;
        Modifier.Companion companion = Modifier.Companion.f;
        if (i3 == 0) {
            i2 = i | (composerImplO.I(companion) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.k(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.k(function3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.k(function4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.k(function5) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(function6) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImplO.k(function7) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImplO.k(function8) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerImplO.c(z) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= composerImplO.g(f) ? 536870912 : 268435456;
        }
        int i4 = 6 | (composerImplO.k(function9) ? 32 : 16) | (composerImplO.I(paddingValues) ? 256 : 128);
        if ((i2 & 306783379) == 306783378 && (i4 & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
            function12 = function2;
            f3 = f;
            function13 = function9;
            function11 = function4;
        } else {
            composerImplO.e(243139239);
            boolean z8 = ((i2 & 234881024) == 67108864) | ((i2 & 1879048192) == 536870912) | ((i4 & 896) == 256);
            Object objF = composerImplO.f();
            if (z8 || objF == Composer.Companion.a) {
                objF = new TextFieldMeasurePolicy(z, f, paddingValues);
                composerImplO.C(objF);
            }
            TextFieldMeasurePolicy textFieldMeasurePolicy = (TextFieldMeasurePolicy) objF;
            composerImplO.T(false);
            LayoutDirection layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            composerImplO.e(-1323940314);
            int i5 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(companion);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Function2 function14 = ComposeUiNode.Companion.g;
            Updater.a(composerImplO, textFieldMeasurePolicy, function14);
            Function2 function15 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO, function15);
            Function2 function16 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                l.v(i5, composerImplO, i5, function16);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            composableLambdaImpl.invoke(composerImplO, 6);
            composerImplO.e(-95271705);
            BiasAlignment biasAlignment = Alignment.Companion.d;
            if (function5 != null) {
                Modifier modifierK = LayoutIdKt.b(companion, "Leading").K(TextFieldImplKt.i);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC = BoxKt.c(biasAlignment, false, composerImplO);
                composerImplO.e(-1323940314);
                int i6 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierK);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC, function14);
                Updater.a(composerImplO, persistentCompositionLocalMapO2, function15);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i6))) {
                    l.v(i6, composerImplO, i6, function16);
                }
                l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
                z2 = false;
                e3.u((i2 >> 12) & 14, function5, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                z2 = false;
            }
            composerImplO.T(z2);
            composerImplO.e(-95271370);
            if (function6 != null) {
                Modifier modifierK2 = LayoutIdKt.b(companion, "Trailing").K(TextFieldImplKt.i);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC2 = BoxKt.c(biasAlignment, z2, composerImplO);
                composerImplO.e(-1323940314);
                int i7 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierK2);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC2, function14);
                Updater.a(composerImplO, persistentCompositionLocalMapO3, function15);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i7))) {
                    l.v(i7, composerImplO, i7, function16);
                }
                l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
                z2 = false;
                e3.u((i2 >> 15) & 14, function6, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            }
            composerImplO.T(z2);
            float fD = PaddingKt.d(paddingValues, layoutDirection);
            float fC = PaddingKt.c(paddingValues, layoutDirection);
            if (function5 != null) {
                fD -= TextFieldImplKt.c;
                if (fD < 0.0f) {
                    fD = 0.0f;
                }
            }
            float f4 = fD;
            if (function6 != null) {
                fC -= TextFieldImplKt.c;
                if (fC < 0.0f) {
                    fC = 0.0f;
                }
            }
            composerImplO.e(-95270430);
            BiasAlignment biasAlignment2 = Alignment.Companion.a;
            if (function7 != null) {
                Modifier modifierJ = PaddingKt.j(SizeKt.p(SizeKt.e(LayoutIdKt.b(companion, "Prefix"), TextFieldImplKt.f, 2)), f4, 0.0f, TextFieldImplKt.e, 0.0f, 10);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC3 = BoxKt.c(biasAlignment2, false, composerImplO);
                composerImplO.e(-1323940314);
                int i8 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(modifierJ);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC3, function14);
                Updater.a(composerImplO, persistentCompositionLocalMapO4, function15);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i8))) {
                    l.v(i8, composerImplO, i8, function16);
                }
                l.y(composerImplO, composableLambdaImplC4, composerImplO, 0, 2058660585);
                function10 = function7;
                z3 = false;
                e3.u((i2 >> 18) & 14, function10, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                function10 = function7;
                z3 = false;
            }
            composerImplO.T(z3);
            composerImplO.e(-95270031);
            if (function8 != null) {
                float f5 = fC;
                Modifier modifierJ2 = PaddingKt.j(SizeKt.p(SizeKt.e(LayoutIdKt.b(companion, "Suffix"), TextFieldImplKt.f, 2)), TextFieldImplKt.e, 0.0f, f5, 0.0f, 10);
                f2 = f5;
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC4 = BoxKt.c(biasAlignment2, false, composerImplO);
                composerImplO.e(-1323940314);
                int p = composerImplO.getP();
                PersistentCompositionLocalMap persistentCompositionLocalMapO5 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC5 = LayoutKt.c(modifierJ2);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC4, function14);
                Updater.a(composerImplO, persistentCompositionLocalMapO5, function15);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p))) {
                    l.v(p, composerImplO, p, function16);
                }
                l.y(composerImplO, composableLambdaImplC5, composerImplO, 0, 2058660585);
                z4 = false;
                e3.u((i2 >> 21) & 14, function8, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                f2 = fC;
                z4 = false;
            }
            composerImplO.T(z4);
            composerImplO.e(-95269633);
            if (function3 != null) {
                f3 = f;
                Modifier modifierJ3 = PaddingKt.j(SizeKt.p(SizeKt.e(LayoutIdKt.b(companion, "Label"), MathHelpersKt.a(TextFieldImplKt.f, TextFieldImplKt.g, f3), 2)), f4, 0.0f, f2, 0.0f, 10);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC5 = BoxKt.c(biasAlignment2, false, composerImplO);
                composerImplO.e(-1323940314);
                int p2 = composerImplO.getP();
                PersistentCompositionLocalMap persistentCompositionLocalMapO6 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC6 = LayoutKt.c(modifierJ3);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC5, function14);
                Updater.a(composerImplO, persistentCompositionLocalMapO6, function15);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p2))) {
                    l.v(p2, composerImplO, p2, function16);
                }
                l.y(composerImplO, composableLambdaImplC6, composerImplO, 0, 2058660585);
                z5 = false;
                e3.u((i2 >> 6) & 14, function3, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                f3 = f;
                z5 = false;
            }
            composerImplO.T(z5);
            Modifier modifierJ4 = PaddingKt.j(SizeKt.p(SizeKt.e(companion, TextFieldImplKt.f, 2)), function10 == null ? f4 : 0.0f, 0.0f, function8 == null ? f2 : 0.0f, 0.0f, 10);
            composerImplO.e(-95268909);
            if (function4 != null) {
                function11 = function4;
                function11.g(LayoutIdKt.b(companion, "Hint").K(modifierJ4), composerImplO, Integer.valueOf((i2 >> 6) & 112));
            } else {
                function11 = function4;
            }
            composerImplO.T(false);
            Modifier modifierK3 = LayoutIdKt.b(companion, "TextField").K(modifierJ4);
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC6 = BoxKt.c(biasAlignment2, true, composerImplO);
            composerImplO.e(-1323940314);
            int p3 = composerImplO.getP();
            PersistentCompositionLocalMap persistentCompositionLocalMapO7 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC7 = LayoutKt.c(modifierK3);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC6, function14);
            Updater.a(composerImplO, persistentCompositionLocalMapO7, function15);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p3))) {
                l.v(p3, composerImplO, p3, function16);
            }
            l.y(composerImplO, composableLambdaImplC7, composerImplO, 0, 2058660585);
            function12 = function2;
            e3.u((i2 >> 3) & 14, function12, composerImplO, false, true);
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(243142996);
            if (function9 != null) {
                Modifier modifierE = PaddingKt.e(SizeKt.p(SizeKt.e(LayoutIdKt.b(companion, "Supporting"), TextFieldImplKt.h, 2)), TextFieldDefaults.b());
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC7 = BoxKt.c(biasAlignment2, false, composerImplO);
                composerImplO.e(-1323940314);
                int p4 = composerImplO.getP();
                PersistentCompositionLocalMap persistentCompositionLocalMapO8 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC8 = LayoutKt.c(modifierE);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC7, function14);
                Updater.a(composerImplO, persistentCompositionLocalMapO8, function15);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p4))) {
                    l.v(p4, composerImplO, p4, function16);
                }
                l.y(composerImplO, composableLambdaImplC8, composerImplO, 0, 2058660585);
                function13 = function9;
                z6 = false;
                z7 = true;
                e3.u((i4 >> 3) & 14, function13, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                function13 = function9;
                z6 = false;
                z7 = true;
            }
            l.z(composerImplO, z6, z6, z7, z6);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            final Function3 function17 = function11;
            final float f6 = f3;
            final Function2 function18 = function13;
            final Function2 function19 = function12;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldKt$TextFieldLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    TextFieldKt.a(function19, function3, function17, function5, function6, function7, function8, z, f6, composableLambdaImpl, function18, paddingValues, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final int b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, long j, float f2, PaddingValues paddingValues) {
        boolean z = i2 > 0;
        float d = (paddingValues.getD() + paddingValues.getB()) * f2;
        if (z) {
            d = MathHelpersKt.a(TextFieldImplKt.b * 2.0f * f2, d, f);
        }
        int[] iArr = {i7, i5, i6, MathHelpersKt.b(f, i2, 0)};
        for (int i9 = 0; i9 < 4; i9++) {
            i = Math.max(i, iArr[i9]);
        }
        return Math.max(Constraints.j(j), Math.max(i3, Math.max(i4, MathKt.b(d + MathHelpersKt.b(f, 0, i2) + i))) + i8);
    }

    public static final int c(boolean z, int i, int i2, Placeable placeable) {
        return z ? Alignment.Companion.i.a(placeable.g, i) : i2;
    }
}
