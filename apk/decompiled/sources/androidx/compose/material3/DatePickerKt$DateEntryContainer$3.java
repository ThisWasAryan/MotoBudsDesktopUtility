package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DatePickerKt$DateEntryContainer$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Modifier g;
    public final /* synthetic */ Function2 h;
    public final /* synthetic */ Function2 i;
    public final /* synthetic */ Function2 j;
    public final /* synthetic */ DatePickerColors k;
    public final /* synthetic */ TextStyle l;
    public final /* synthetic */ float m;
    public final /* synthetic */ ComposableLambdaImpl n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerKt$DateEntryContainer$3(Modifier modifier, Function2 function2, Function2 function3, Function2 function4, DatePickerColors datePickerColors, TextStyle textStyle, float f, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.g = modifier;
        this.h = function2;
        this.i = function3;
        this.j = function4;
        this.k = datePickerColors;
        this.l = textStyle;
        this.m = f;
        this.n = composableLambdaImpl;
        this.o = i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        float f;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.o | 1);
        float f2 = DatePickerKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(1507356255);
        int i2 = iA & 6;
        Modifier modifier = this.g;
        if (i2 == 0) {
            i = (composerImplO.I(modifier) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        final Function2 function5 = this.h;
        if (i3 == 0) {
            i |= composerImplO.k(function5) ? 32 : 16;
        }
        int i4 = iA & 384;
        final Function2 function6 = this.i;
        if (i4 == 0) {
            i |= composerImplO.k(function6) ? 256 : 128;
        }
        int i5 = iA & 3072;
        final Function2 function7 = this.j;
        if (i5 == 0) {
            i |= composerImplO.k(function7) ? 2048 : 1024;
        }
        int i6 = iA & 24576;
        final DatePickerColors datePickerColors = this.k;
        if (i6 == 0) {
            i |= composerImplO.I(datePickerColors) ? 16384 : 8192;
        }
        int i7 = 196608 & iA;
        final TextStyle textStyle = this.l;
        if (i7 == 0) {
            i |= composerImplO.I(textStyle) ? 131072 : 65536;
        }
        int i8 = 1572864 & iA;
        float f3 = this.m;
        if (i8 == 0) {
            i |= composerImplO.g(f3) ? 1048576 : 524288;
        }
        int i9 = 12582912 & iA;
        ComposableLambdaImpl composableLambdaImpl = this.n;
        if (i9 == 0) {
            i |= composerImplO.k(composableLambdaImpl) ? 8388608 : 4194304;
        }
        if ((4793491 & i) == 4793490 && composerImplO.r()) {
            composerImplO.v();
            function4 = function5;
            function2 = function6;
            function3 = function7;
            f = f3;
        } else {
            Modifier modifierB = SemanticsModifierKt.b(SizeKt.m(modifier, 360.0f, 0.0f, 0.0f, 14), false, DatePickerKt$DateEntryContainer$1.g);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composerImplO);
            composerImplO.e(-1323940314);
            int i10 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierB);
            composerImplO.q();
            int i11 = i;
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function8 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i10))) {
                l.v(i10, composerImplO, i10, function8);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            datePickerColors.getClass();
            function2 = function6;
            function3 = function7;
            function4 = function5;
            f = f3;
            DatePickerKt.a(function4, 0L, 0L, f, ComposableLambdaKt.b(composerImplO, -229007058, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Arrangement.Horizontal horizontal;
                    Composer composer = (Composer) obj3;
                    if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                        composer.v();
                    } else {
                        FillElement fillElement = SizeKt.a;
                        composer.e(-483455358);
                        MeasurePolicy measurePolicyA2 = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer);
                        composer.e(-1323940314);
                        int p = composer.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
                        ComposeUiNode.b.getClass();
                        Function0 function1 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(fillElement);
                        if (composer.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer.q();
                        if (composer.getO()) {
                            composer.t(function1);
                        } else {
                            composer.A();
                        }
                        Function2 function9 = ComposeUiNode.Companion.g;
                        Updater.a(composer, measurePolicyA2, function9);
                        Function2 function10 = ComposeUiNode.Companion.f;
                        Updater.a(composer, persistentCompositionLocalMapZ, function10);
                        Function2 function11 = ComposeUiNode.Companion.j;
                        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                            e3.t(p, composer, p, function11);
                        }
                        e3.w(composer, composableLambdaImplC2, composer, 0, 2058660585);
                        final Function2 function12 = function6;
                        Function2 function13 = function7;
                        if (function12 == null || function13 == null) {
                            horizontal = function12 != null ? Arrangement.a : Arrangement.b;
                        } else {
                            horizontal = Arrangement.g;
                        }
                        composer.e(693286680);
                        MeasurePolicy measurePolicyA3 = RowKt.a(horizontal, Alignment.Companion.i, composer);
                        composer.e(-1323940314);
                        int p2 = composer.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer.z();
                        ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(fillElement);
                        if (composer.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer.q();
                        if (composer.getO()) {
                            composer.t(function1);
                        } else {
                            composer.A();
                        }
                        Updater.a(composer, measurePolicyA3, function9);
                        Updater.a(composer, persistentCompositionLocalMapZ2, function10);
                        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p2))) {
                            e3.t(p2, composer, p2, function11);
                        }
                        e3.w(composer, composableLambdaImplC3, composer, 0, 2058660585);
                        composer.e(-1011363262);
                        if (function12 != null) {
                            TextKt.a(textStyle, ComposableLambdaKt.b(composer, -962031352, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1$1$1$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    Composer composer2 = (Composer) obj5;
                                    if ((((Number) obj6).intValue() & 3) == 2 && composer2.r()) {
                                        composer2.v();
                                    } else {
                                        Modifier modifierA = RowScopeInstance.a.a(Modifier.Companion.f, 1.0f);
                                        composer2.e(733328855);
                                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer2);
                                        composer2.e(-1323940314);
                                        int p3 = composer2.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ3 = composer2.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function14 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(modifierA);
                                        if (composer2.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer2.q();
                                        if (composer2.getO()) {
                                            composer2.t(function14);
                                        } else {
                                            composer2.A();
                                        }
                                        Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer2, persistentCompositionLocalMapZ3, ComposeUiNode.Companion.f);
                                        Function2 function15 = ComposeUiNode.Companion.j;
                                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p3))) {
                                            e3.t(p3, composer2, p3, function15);
                                        }
                                        e3.w(composer2, composableLambdaImplC4, composer2, 0, 2058660585);
                                        function12.invoke(composer2, 0);
                                        composer2.G();
                                        composer2.H();
                                        composer2.G();
                                        composer2.G();
                                    }
                                    return Unit.a;
                                }
                            }), composer, 48);
                        }
                        composer.G();
                        composer.e(1449827808);
                        if (function13 != null) {
                            function13.invoke(composer, 0);
                        }
                        composer.G();
                        composer.G();
                        composer.H();
                        composer.G();
                        composer.G();
                        composer.e(1680523079);
                        if (function5 != null || function12 != null || function13 != null) {
                            datePickerColors.getClass();
                            DividerKt.a(null, 0.0f, 0L, composer, 0, 3);
                        }
                        composer.G();
                        composer.G();
                        composer.H();
                        composer.G();
                        composer.G();
                    }
                    return Unit.a;
                }
            }), composerImplO, (i11 & 112) | 196614 | (57344 & (i11 >> 6)));
            composableLambdaImpl.invoke(composerImplO, Integer.valueOf((i11 >> 21) & 14));
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new DatePickerKt$DateEntryContainer$3(modifier, function4, function2, function3, datePickerColors, textStyle, f, composableLambdaImpl, iA);
        }
        return Unit.a;
    }
}
