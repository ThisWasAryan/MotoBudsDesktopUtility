package androidx.compose.material3;

import androidx.compose.foundation.layout.AlignmentLineKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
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
final class SnackbarKt$NewLineButtonSnackbar$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ ComposableLambdaImpl g;
    public final /* synthetic */ Function2 h;
    public final /* synthetic */ Function2 i;
    public final /* synthetic */ TextStyle j;
    public final /* synthetic */ long k;
    public final /* synthetic */ long l;
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarKt$NewLineButtonSnackbar$2(ComposableLambdaImpl composableLambdaImpl, Function2 function2, Function2 function3, TextStyle textStyle, long j, long j2, int i) {
        super(2);
        this.g = composableLambdaImpl;
        this.h = function2;
        this.i = function3;
        this.j = textStyle;
        this.k = j;
        this.l = j2;
        this.m = i;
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
        int i2;
        Function2 function2;
        Function2 function3;
        long j;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.m | 1);
        ComposerImpl composerImplO = ((Composer) obj).o(-1332496681);
        int i3 = iA & 6;
        ComposableLambdaImpl composableLambdaImpl = this.g;
        if (i3 == 0) {
            i = (composerImplO.k(composableLambdaImpl) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i4 = iA & 48;
        Function2 function4 = this.h;
        if (i4 == 0) {
            i |= composerImplO.k(function4) ? 32 : 16;
        }
        int i5 = iA & 384;
        Function2 function5 = this.i;
        if (i5 == 0) {
            i |= composerImplO.k(function5) ? 256 : 128;
        }
        int i6 = iA & 3072;
        int i7 = i;
        TextStyle textStyle = this.j;
        if (i6 == 0) {
            i2 = (composerImplO.I(textStyle) ? 2048 : 1024) | i7;
        } else {
            i2 = i7;
        }
        int i8 = iA & 24576;
        long j2 = this.k;
        if (i8 == 0) {
            i2 |= composerImplO.i(j2) ? 16384 : 8192;
        }
        int i9 = 196608 & iA;
        long j3 = this.l;
        if (i9 == 0) {
            i2 |= composerImplO.i(j3) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImplO.r()) {
            composerImplO.v();
            function3 = function5;
            j = j3;
            function2 = function4;
        } else {
            Modifier.Companion companion = Modifier.Companion.f;
            Modifier modifierJ = PaddingKt.j(SizeKt.o(companion, 600.0f, 1).K(SizeKt.a), 16.0f, 0.0f, 0.0f, 2.0f, 6);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composerImplO);
            composerImplO.e(-1323940314);
            int i10 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            int i11 = i2;
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierJ);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Function2 function6 = ComposeUiNode.Companion.g;
            Updater.a(composerImplO, measurePolicyA, function6);
            Function2 function7 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO, function7);
            Function2 function8 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i10))) {
                l.v(i10, composerImplO, i10, function8);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            Modifier modifierJ2 = PaddingKt.j((!Dp.a(30.0f, Float.NaN) ? AlignmentLineKt.b(androidx.compose.ui.layout.AlignmentLineKt.a, 30.0f, 0.0f, 4) : companion).K(!Dp.a(12.0f, Float.NaN) ? AlignmentLineKt.b(androidx.compose.ui.layout.AlignmentLineKt.b, 0.0f, 12.0f, 2) : companion), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            composerImplO.e(733328855);
            BiasAlignment biasAlignment = Alignment.Companion.a;
            MeasurePolicy measurePolicyC = BoxKt.c(biasAlignment, false, composerImplO);
            composerImplO.e(-1323940314);
            int i12 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierJ2);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC, function6);
            Updater.a(composerImplO, persistentCompositionLocalMapO2, function7);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i12))) {
                l.v(i12, composerImplO, i12, function8);
            }
            l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
            composableLambdaImpl.invoke(composerImplO, Integer.valueOf(i11 & 14));
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            composerImplO.T(false);
            Modifier modifierJ3 = PaddingKt.j(ColumnScopeInstance.a.a(companion, Alignment.Companion.m), 0.0f, 0.0f, function5 == null ? 8.0f : 0.0f, 0.0f, 11);
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC2 = BoxKt.c(biasAlignment, false, composerImplO);
            composerImplO.e(-1323940314);
            int i13 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierJ3);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC2, function6);
            Updater.a(composerImplO, persistentCompositionLocalMapO3, function7);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i13))) {
                l.v(i13, composerImplO, i13, function8);
            }
            l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
            composerImplO.e(693286680);
            MeasurePolicy measurePolicyA2 = RowKt.a(Arrangement.a, Alignment.Companion.h, composerImplO);
            composerImplO.e(-1323940314);
            int i14 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(companion);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA2, function6);
            Updater.a(composerImplO, persistentCompositionLocalMapO4, function7);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i14))) {
                l.v(i14, composerImplO, i14, function8);
            }
            l.y(composerImplO, composableLambdaImplC4, composerImplO, 0, 2058660585);
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = ContentColorKt.a;
            textStyle = textStyle;
            function2 = function4;
            CompositionLocalKt.b(new ProvidedValue[]{dynamicProvidableCompositionLocal.b(new Color(j2)), TextKt.a.b(textStyle)}, function2, composerImplO, i11 & 112);
            composerImplO.e(302367084);
            if (function5 != null) {
                j = j3;
                function3 = function5;
                CompositionLocalKt.a(dynamicProvidableCompositionLocal.b(new Color(j)), function3, composerImplO, (i11 >> 3) & 112);
            } else {
                function3 = function5;
                j = j3;
            }
            l.z(composerImplO, false, false, true, false);
            l.z(composerImplO, false, false, true, false);
            l.z(composerImplO, false, false, true, false);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new SnackbarKt$NewLineButtonSnackbar$2(composableLambdaImpl, function2, function3, textStyle, j2, j, iA);
        }
        return Unit.a;
    }
}
