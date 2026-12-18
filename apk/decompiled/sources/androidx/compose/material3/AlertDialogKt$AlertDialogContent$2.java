package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class AlertDialogKt$AlertDialogContent$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ ComposableLambdaImpl g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ Function2 i;
    public final /* synthetic */ Function2 j;
    public final /* synthetic */ Function2 k;
    public final /* synthetic */ Shape l;
    public final /* synthetic */ long m;
    public final /* synthetic */ float n;
    public final /* synthetic */ long o;
    public final /* synthetic */ long p;
    public final /* synthetic */ long q;
    public final /* synthetic */ long r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertDialogKt$AlertDialogContent$2(ComposableLambdaImpl composableLambdaImpl, Modifier modifier, Function2 function2, Function2 function3, Function2 function4, Shape shape, long j, float f, long j2, long j3, long j4, long j5, int i) {
        super(2);
        this.g = composableLambdaImpl;
        this.h = modifier;
        this.i = function2;
        this.j = function3;
        this.k = function4;
        this.l = shape;
        this.m = j;
        this.n = f;
        this.o = j2;
        this.p = j3;
        this.q = j4;
        this.r = j5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        final ComposableLambdaImpl composableLambdaImpl;
        final Function2 function2;
        final Function2 function3;
        final Function2 function4;
        final long j;
        long j2;
        Modifier modifier;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(7);
        PaddingValuesImpl paddingValuesImpl = AlertDialogKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(1522575799);
        int i = iA | 48;
        Function2 function5 = this.i;
        int i2 = i | (composerImplO.k(function5) ? 256 : 128);
        Function2 function6 = this.j;
        int i3 = i2 | (composerImplO.k(function6) ? 2048 : 1024);
        Function2 function7 = this.k;
        int i4 = i3 | (composerImplO.k(function7) ? 16384 : 8192);
        Shape shape = this.l;
        int i5 = i4 | (composerImplO.I(shape) ? 131072 : 65536);
        long j3 = this.m;
        int i6 = i5 | (composerImplO.i(j3) ? 1048576 : 524288);
        float f = this.n;
        int i7 = i6 | (composerImplO.g(f) ? 8388608 : 4194304);
        final long j4 = this.o;
        int i8 = i7 | (composerImplO.i(j4) ? 67108864 : 33554432);
        long j5 = this.p;
        int i9 = i8 | (composerImplO.i(j5) ? 536870912 : 268435456);
        final long j6 = this.q;
        char c = composerImplO.i(j6) ? (char) 4 : (char) 2;
        final long j7 = this.r;
        int i10 = c | (composerImplO.i(j7) ? ' ' : (char) 16);
        int i11 = i9 & 306783379;
        ComposableLambdaImpl composableLambdaImpl2 = this.g;
        if (i11 == 306783378 && (i10 & 19) == 18 && composerImplO.r()) {
            composerImplO.v();
            modifier = this.h;
            composableLambdaImpl = composableLambdaImpl2;
            function2 = function5;
            function3 = function6;
            function4 = function7;
            j2 = j3;
            j = j5;
        } else {
            composableLambdaImpl = composableLambdaImpl2;
            function2 = function5;
            function3 = function6;
            function4 = function7;
            j = j5;
            int i12 = i9 >> 12;
            Modifier.Companion companion = Modifier.Companion.f;
            j2 = j3;
            SurfaceKt.a(companion, shape, j2, 0L, f, 0.0f, null, ComposableLambdaKt.b(composerImplO, -2126308228, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) throws Throwable {
                    Throwable th;
                    Composer composer = (Composer) obj3;
                    if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                        composer.v();
                    } else {
                        PaddingValuesImpl paddingValuesImpl2 = AlertDialogKt.a;
                        Modifier.Companion companion2 = Modifier.Companion.f;
                        Modifier modifierE = PaddingKt.e(companion2, paddingValuesImpl2);
                        composer.e(-483455358);
                        MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer);
                        composer.e(-1323940314);
                        int p = composer.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
                        ComposeUiNode.b.getClass();
                        Function0 function0 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
                        if (composer.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer.q();
                        if (composer.getO()) {
                            composer.t(function0);
                        } else {
                            composer.A();
                        }
                        Function2 function8 = ComposeUiNode.Companion.g;
                        Updater.a(composer, measurePolicyA, function8);
                        Function2 function9 = ComposeUiNode.Companion.f;
                        Updater.a(composer, persistentCompositionLocalMapZ, function9);
                        Function2 function10 = ComposeUiNode.Companion.j;
                        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                            e3.t(p, composer, p, function10);
                        }
                        e3.w(composer, composableLambdaImplC, composer, 0, 2058660585);
                        composer.e(76440827);
                        final Function2 function11 = function2;
                        if (function11 == null) {
                            th = null;
                        } else {
                            th = null;
                            CompositionLocalKt.a(ContentColorKt.a.b(new Color(j)), ComposableLambdaKt.b(composer, 934657765, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    Composer composer2 = (Composer) obj5;
                                    if ((((Number) obj6).intValue() & 3) == 2 && composer2.r()) {
                                        composer2.v();
                                    } else {
                                        Modifier modifierA = ColumnScopeInstance.a.a(PaddingKt.e(Modifier.Companion.f, AlertDialogKt.b), Alignment.Companion.l);
                                        composer2.e(733328855);
                                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer2);
                                        composer2.e(-1323940314);
                                        int p2 = composer2.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer2.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function1 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierA);
                                        if (composer2.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer2.q();
                                        if (composer2.getO()) {
                                            composer2.t(function1);
                                        } else {
                                            composer2.A();
                                        }
                                        Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer2, persistentCompositionLocalMapZ2, ComposeUiNode.Companion.f);
                                        Function2 function12 = ComposeUiNode.Companion.j;
                                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p2))) {
                                            e3.t(p2, composer2, p2, function12);
                                        }
                                        e3.w(composer2, composableLambdaImplC2, composer2, 0, 2058660585);
                                        function11.invoke(composer2, 0);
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
                        composer.e(76441222);
                        final Function2 function12 = function3;
                        if (function12 != null) {
                            ProvideContentColorTextStyleKt.a(j6, TypographyKt.a(MaterialTheme.b(composer), TypographyKeyTokens.h), ComposableLambdaKt.b(composer, 434448772, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    Composer composer2 = (Composer) obj5;
                                    if ((((Number) obj6).intValue() & 3) == 2 && composer2.r()) {
                                        composer2.v();
                                    } else {
                                        Modifier modifierA = ColumnScopeInstance.a.a(PaddingKt.e(Modifier.Companion.f, AlertDialogKt.c), function11 == null ? Alignment.Companion.k : Alignment.Companion.l);
                                        composer2.e(733328855);
                                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer2);
                                        composer2.e(-1323940314);
                                        int p2 = composer2.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer2.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function1 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierA);
                                        if (composer2.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer2.q();
                                        if (composer2.getO()) {
                                            composer2.t(function1);
                                        } else {
                                            composer2.A();
                                        }
                                        Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer2, persistentCompositionLocalMapZ2, ComposeUiNode.Companion.f);
                                        Function2 function13 = ComposeUiNode.Companion.j;
                                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p2))) {
                                            e3.t(p2, composer2, p2, function13);
                                        }
                                        e3.w(composer2, composableLambdaImplC2, composer2, 0, 2058660585);
                                        function12.invoke(composer2, 0);
                                        composer2.G();
                                        composer2.H();
                                        composer2.G();
                                        composer2.G();
                                    }
                                    return Unit.a;
                                }
                            }), composer, 384);
                        }
                        composer.G();
                        composer.e(76442054);
                        final Function2 function13 = function4;
                        if (function13 != null) {
                            ProvideContentColorTextStyleKt.a(j7, TypographyKt.a(MaterialTheme.b(composer), TypographyKeyTokens.g), ComposableLambdaKt.b(composer, -796843771, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    Composer composer2 = (Composer) obj5;
                                    if ((((Number) obj6).intValue() & 3) == 2 && composer2.r()) {
                                        composer2.v();
                                    } else {
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.a;
                                        Modifier modifierA = columnScopeInstance.a(PaddingKt.e(columnScopeInstance.b(false), AlertDialogKt.d), Alignment.Companion.k);
                                        composer2.e(733328855);
                                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer2);
                                        composer2.e(-1323940314);
                                        int p2 = composer2.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer2.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function1 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierA);
                                        if (composer2.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer2.q();
                                        if (composer2.getO()) {
                                            composer2.t(function1);
                                        } else {
                                            composer2.A();
                                        }
                                        Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer2, persistentCompositionLocalMapZ2, ComposeUiNode.Companion.f);
                                        Function2 function14 = ComposeUiNode.Companion.j;
                                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p2))) {
                                            e3.t(p2, composer2, p2, function14);
                                        }
                                        e3.w(composer2, composableLambdaImplC2, composer2, 0, 2058660585);
                                        function13.invoke(composer2, 0);
                                        composer2.G();
                                        composer2.H();
                                        composer2.G();
                                        composer2.G();
                                    }
                                    return Unit.a;
                                }
                            }), composer, 384);
                        }
                        composer.G();
                        Modifier modifierA = ColumnScopeInstance.a.a(companion2, Alignment.Companion.m);
                        composer.e(733328855);
                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer);
                        composer.e(-1323940314);
                        int p2 = composer.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer.z();
                        ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierA);
                        if (composer.s() == null) {
                            ComposablesKt.b();
                            throw th;
                        }
                        composer.q();
                        if (composer.getO()) {
                            composer.t(function0);
                        } else {
                            composer.A();
                        }
                        Updater.a(composer, measurePolicyC, function8);
                        Updater.a(composer, persistentCompositionLocalMapZ2, function9);
                        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p2))) {
                            e3.t(p2, composer, p2, function10);
                        }
                        e3.w(composer, composableLambdaImplC2, composer, 0, 2058660585);
                        ProvideContentColorTextStyleKt.a(j4, TypographyKt.a(MaterialTheme.b(composer), TypographyKeyTokens.i), composableLambdaImpl, composer, 0);
                        composer.G();
                        composer.H();
                        composer.G();
                        composer.G();
                        composer.G();
                        composer.H();
                        composer.G();
                        composer.G();
                    }
                    return Unit.a;
                }
            }), composerImplO, (i12 & 896) | (i12 & 112) | 12582918 | ((i9 >> 9) & 57344), 104);
            modifier = companion;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl;
            recomposeScopeImplV.d = new AlertDialogKt$AlertDialogContent$2(composableLambdaImpl3, modifier, function2, function3, function4, shape, j2, f, j4, j, j6, j7, iA);
        }
        return Unit.a;
    }
}
