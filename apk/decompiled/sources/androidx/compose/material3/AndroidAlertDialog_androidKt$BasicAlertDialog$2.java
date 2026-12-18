package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class AndroidAlertDialog_androidKt$BasicAlertDialog$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ DialogProperties i;
    public final /* synthetic */ ComposableLambdaImpl j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidAlertDialog_androidKt$BasicAlertDialog$2(Function0 function0, Modifier modifier, DialogProperties dialogProperties, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.g = function0;
        this.h = modifier;
        this.i = dialogProperties;
        this.j = composableLambdaImpl;
        this.k = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.k | 1);
        ComposerImpl composerImplO = ((Composer) obj).o(-543157267);
        int i2 = iA & 6;
        Function0 function0 = this.g;
        if (i2 == 0) {
            i = (composerImplO.k(function0) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        final Modifier modifier = this.h;
        if (i3 == 0) {
            i |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i4 = iA & 384;
        DialogProperties dialogProperties = this.i;
        if (i4 == 0) {
            i |= composerImplO.I(dialogProperties) ? 256 : 128;
        }
        int i5 = iA & 3072;
        final ComposableLambdaImpl composableLambdaImpl = this.j;
        if (i5 == 0) {
            i |= composerImplO.k(composableLambdaImpl) ? 2048 : 1024;
        }
        if ((i & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
        } else {
            AndroidDialog_androidKt.a(function0, dialogProperties, ComposableLambdaKt.b(composerImplO, -777289724, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt$BasicAlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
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
                public final Object invoke(Object obj3, Object obj4) {
                    Composer composer = (Composer) obj3;
                    if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                        composer.v();
                    } else {
                        final String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_dialog, composer);
                        PaddingValuesImpl paddingValuesImpl = AlertDialogKt.a;
                        Modifier modifierM = SizeKt.m(modifier, 280.0f, 0.0f, 560.0f, 10);
                        composer.e(-874813489);
                        boolean zI = composer.I(strA);
                        Object objF = composer.f();
                        if (zI || objF == Composer.Companion.a) {
                            objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt$BasicAlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj5) {
                                    SemanticsPropertiesKt.n((SemanticsPropertyReceiver) obj5, strA);
                                    return Unit.a;
                                }
                            };
                            composer.C(objF);
                        }
                        composer.G();
                        Modifier modifierK = modifierM.K(SemanticsModifierKt.b(Modifier.Companion.f, false, (Function1) objF));
                        composer.e(733328855);
                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, true, composer);
                        composer.e(-1323940314);
                        int p = composer.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
                        ComposeUiNode.b.getClass();
                        Function0 function1 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierK);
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
                        Updater.a(composer, measurePolicyC, ComposeUiNode.Companion.g);
                        Updater.a(composer, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function2 = ComposeUiNode.Companion.j;
                        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                            e3.t(p, composer, p, function2);
                        }
                        e3.w(composer, composableLambdaImplC, composer, 0, 2058660585);
                        composableLambdaImpl.invoke(composer, 0);
                        composer.G();
                        composer.H();
                        composer.G();
                        composer.G();
                    }
                    return Unit.a;
                }
            }), composerImplO, ((i >> 3) & 112) | (i & 14) | 384);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new AndroidAlertDialog_androidKt$BasicAlertDialog$2(function0, modifier, dialogProperties, composableLambdaImpl, iA);
        }
        return Unit.a;
    }
}
