package androidx.compose.foundation.text2;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text2.input.CodepointTransformation;
import androidx.compose.foundation.text2.input.CodepointTransformationKt;
import androidx.compose.foundation.text2.input.ImeActionHandler;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.InputTransformationKt;
import androidx.compose.foundation.text2.input.TextFieldLineLimits;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class BasicSecureTextFieldKt$BasicSecureTextField$4 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ TextFieldState g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ ImeActionHandler i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ InputTransformation n;
    public final /* synthetic */ TextStyle o;
    public final /* synthetic */ MutableInteractionSource p;
    public final /* synthetic */ Brush q;
    public final /* synthetic */ Function2 r;
    public final /* synthetic */ TextFieldDecorator s;
    public final /* synthetic */ ScrollState t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicSecureTextFieldKt$BasicSecureTextField$4(TextFieldState textFieldState, Modifier modifier, ImeActionHandler imeActionHandler, int i, int i2, int i3, boolean z, InputTransformation inputTransformation, TextStyle textStyle, MutableInteractionSource mutableInteractionSource, Brush brush, Function2 function2, TextFieldDecorator textFieldDecorator, ScrollState scrollState, int i4, int i5) {
        super(2);
        this.g = textFieldState;
        this.h = modifier;
        this.i = imeActionHandler;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = z;
        this.n = inputTransformation;
        this.o = textStyle;
        this.p = mutableInteractionSource;
        this.q = brush;
        this.r = function2;
        this.s = textFieldDecorator;
        this.t = scrollState;
        this.u = i4;
        this.v = i5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        CodepointTransformation codepointTransformationA;
        final TextFieldDecorator textFieldDecorator;
        final Brush brush;
        final Function2 function2;
        final TextStyle textStyle;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.u | 1);
        int iA2 = RecomposeScopeImplKt.a(this.v);
        ComposerImpl composerImplO = ((Composer) obj).o(1073441926);
        int i3 = iA & 14;
        final TextFieldState textFieldState = this.g;
        if (i3 == 0) {
            i = (composerImplO.I(textFieldState) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i4 = iA & 112;
        Modifier modifier = this.h;
        if (i4 == 0) {
            i |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i5 = iA & 896;
        final ImeActionHandler imeActionHandler = this.i;
        if (i5 == 0) {
            i |= composerImplO.I(imeActionHandler) ? 256 : 128;
        }
        int i6 = iA & 7168;
        int i7 = 32;
        final int i8 = this.j;
        if (i6 == 0) {
            i |= composerImplO.h(i8) ? 2048 : 1024;
        }
        int i9 = 57344 & iA;
        int i10 = this.k;
        if (i9 == 0) {
            i |= composerImplO.h(i10) ? 16384 : 8192;
        }
        int i11 = 458752 & iA;
        final int i12 = this.l;
        if (i11 == 0) {
            i |= composerImplO.h(i12) ? 131072 : 65536;
        }
        int i13 = 3670016 & iA;
        int i14 = 256;
        final boolean z = this.m;
        if (i13 == 0) {
            i |= composerImplO.c(z) ? 1048576 : 524288;
        }
        int i15 = 29360128 & iA;
        final InputTransformation inputTransformation = this.n;
        if (i15 == 0) {
            i |= composerImplO.I(inputTransformation) ? 8388608 : 4194304;
        }
        int i16 = iA & 234881024;
        TextStyle textStyle2 = this.o;
        if (i16 == 0) {
            i |= composerImplO.I(textStyle2) ? 67108864 : 33554432;
        }
        int i17 = iA & 1879048192;
        final MutableInteractionSource mutableInteractionSource = this.p;
        if (i17 == 0) {
            i |= composerImplO.I(mutableInteractionSource) ? 536870912 : 268435456;
        }
        int i18 = iA2 & 14;
        Brush brush2 = this.q;
        if (i18 == 0) {
            i2 = iA2 | (composerImplO.I(brush2) ? 4 : 2);
        } else {
            i2 = iA2;
        }
        int i19 = iA2 & 112;
        Function2 function3 = this.r;
        if (i19 == 0) {
            if (!composerImplO.k(function3)) {
                i7 = 16;
            }
            i2 |= i7;
        }
        int i20 = iA2 & 896;
        TextFieldDecorator textFieldDecorator2 = this.s;
        if (i20 == 0) {
            if (!composerImplO.I(textFieldDecorator2)) {
                i14 = 128;
            }
            i2 |= i14;
        }
        int i21 = iA2 & 7168;
        final ScrollState scrollState = this.t;
        if (i21 == 0) {
            i2 |= composerImplO.I(scrollState) ? 2048 : 1024;
        }
        int i22 = i2;
        if ((i & 1533916891) == 306783378 && (i22 & 5851) == 1170 && composerImplO.r()) {
            composerImplO.v();
            function2 = function3;
            textFieldDecorator = textFieldDecorator2;
            brush = brush2;
            textStyle = textStyle2;
        } else {
            composerImplO.n0();
            if ((iA & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            composerImplO.e(773894976);
            composerImplO.e(-492369756);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF == composer$Companion$Empty$1) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                composerImplO.C(compositionScopedCoroutineScopeCanceller);
                objF = compositionScopedCoroutineScopeCanceller;
            }
            composerImplO.T(false);
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF).f;
            composerImplO.T(false);
            composerImplO.e(1157296644);
            boolean zI = composerImplO.I(contextScope);
            Object objF2 = composerImplO.f();
            if (zI || objF2 == composer$Companion$Empty$1) {
                objF2 = new SecureTextFieldController(contextScope);
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            final SecureTextFieldController secureTextFieldController = (SecureTextFieldController) objF2;
            boolean z2 = i10 == 1;
            if (!z2) {
                secureTextFieldController.a.c(-1);
            }
            if (z2) {
                codepointTransformationA = secureTextFieldController.b;
            } else {
                codepointTransformationA = i10 == 2 ? CodepointTransformationKt.a() : null;
            }
            final CodepointTransformation codepointTransformation = codepointTransformationA;
            final Modifier modifierK = SemanticsModifierKt.b(modifier, true, BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.g).K(z2 ? secureTextFieldController.c : Modifier.Companion.f);
            textFieldDecorator = textFieldDecorator2;
            brush = brush2;
            function2 = function3;
            textStyle = textStyle2;
            final boolean z3 = z2;
            Function2<Composer, Integer, Unit> function4 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    KeyboardActions keyboardActions;
                    Composer composer = (Composer) obj3;
                    if ((((Number) obj4).intValue() & 11) == 2 && composer.r()) {
                        composer.v();
                    } else {
                        boolean z4 = z3;
                        InputTransformation inputTransformationA = inputTransformation;
                        if (z4) {
                            inputTransformationA = InputTransformationKt.a(inputTransformationA, secureTextFieldController.a);
                        }
                        InputTransformation inputTransformation2 = inputTransformationA;
                        KeyboardOptions keyboardOptions = new KeyboardOptions(false, 0, i12, i8, 17);
                        ImeActionHandler imeActionHandler2 = imeActionHandler;
                        if (imeActionHandler2 != null) {
                            final BasicSecureTextFieldKt$BasicSecureTextField$3$1$1 basicSecureTextFieldKt$BasicSecureTextField$3$1$1 = new BasicSecureTextFieldKt$BasicSecureTextField$3$1$1(imeActionHandler2);
                            keyboardActions = new KeyboardActions(new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$KeyboardActions$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj5) {
                                    KeyboardActionScope keyboardActionScope = (KeyboardActionScope) obj5;
                                    if (!((BasicSecureTextFieldKt$BasicSecureTextField$3$1$1) basicSecureTextFieldKt$BasicSecureTextField$3$1$1).f.b(7)) {
                                        keyboardActionScope.a(7);
                                    }
                                    return Unit.a;
                                }
                            }, new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$KeyboardActions$2
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj5) {
                                    KeyboardActionScope keyboardActionScope = (KeyboardActionScope) obj5;
                                    if (!((BasicSecureTextFieldKt$BasicSecureTextField$3$1$1) basicSecureTextFieldKt$BasicSecureTextField$3$1$1).f.b(2)) {
                                        keyboardActionScope.a(2);
                                    }
                                    return Unit.a;
                                }
                            }, new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$KeyboardActions$3
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj5) {
                                    KeyboardActionScope keyboardActionScope = (KeyboardActionScope) obj5;
                                    if (!((BasicSecureTextFieldKt$BasicSecureTextField$3$1$1) basicSecureTextFieldKt$BasicSecureTextField$3$1$1).f.b(6)) {
                                        keyboardActionScope.a(6);
                                    }
                                    return Unit.a;
                                }
                            }, new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$KeyboardActions$4
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj5) {
                                    KeyboardActionScope keyboardActionScope = (KeyboardActionScope) obj5;
                                    if (!((BasicSecureTextFieldKt$BasicSecureTextField$3$1$1) basicSecureTextFieldKt$BasicSecureTextField$3$1$1).f.b(5)) {
                                        keyboardActionScope.a(5);
                                    }
                                    return Unit.a;
                                }
                            }, new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$KeyboardActions$5
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj5) {
                                    KeyboardActionScope keyboardActionScope = (KeyboardActionScope) obj5;
                                    if (!((BasicSecureTextFieldKt$BasicSecureTextField$3$1$1) basicSecureTextFieldKt$BasicSecureTextField$3$1$1).f.b(3)) {
                                        keyboardActionScope.a(3);
                                    }
                                    return Unit.a;
                                }
                            }, new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$KeyboardActions$6
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj5) {
                                    KeyboardActionScope keyboardActionScope = (KeyboardActionScope) obj5;
                                    if (!((BasicSecureTextFieldKt$BasicSecureTextField$3$1$1) basicSecureTextFieldKt$BasicSecureTextField$3$1$1).f.b(4)) {
                                        keyboardActionScope.a(4);
                                    }
                                    return Unit.a;
                                }
                            });
                        } else {
                            keyboardActions = KeyboardActions.g;
                        }
                        BasicTextField2Kt.a(textFieldState, modifierK, z, false, inputTransformation2, textStyle, keyboardOptions, keyboardActions, TextFieldLineLimits.SingleLine.a, function2, mutableInteractionSource, brush, codepointTransformation, textFieldDecorator, scrollState, composer, 100666368, 0);
                    }
                    return Unit.a;
                }
            };
            mutableInteractionSource = mutableInteractionSource;
            BasicSecureTextFieldKt.a(ComposableLambdaKt.b(composerImplO, -1415093334, function4), composerImplO, 6);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new BasicSecureTextFieldKt$BasicSecureTextField$4(textFieldState, modifier, imeActionHandler, i8, i10, i12, z, inputTransformation, textStyle, mutableInteractionSource, brush, function2, textFieldDecorator, scrollState, iA, iA2);
        }
        return Unit.a;
    }
}
