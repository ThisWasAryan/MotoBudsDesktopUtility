package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class BasicTextFieldKt$BasicTextField$5 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ String g;
    public final /* synthetic */ Function1 h;
    public final /* synthetic */ Modifier i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ TextStyle l;
    public final /* synthetic */ KeyboardOptions m;
    public final /* synthetic */ KeyboardActions n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;
    public final /* synthetic */ VisualTransformation r;
    public final /* synthetic */ Function1 s;
    public final /* synthetic */ MutableInteractionSource t;
    public final /* synthetic */ Brush u;
    public final /* synthetic */ Function3 v;
    public final /* synthetic */ int w;
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextFieldKt$BasicTextField$5(String str, Function1 function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3, int i, int i2, VisualTransformation visualTransformation, Function1 function2, MutableInteractionSource mutableInteractionSource, Brush brush, Function3 function3, int i3, int i4, int i5) {
        super(2);
        this.g = str;
        this.h = function1;
        this.i = modifier;
        this.j = z;
        this.k = z2;
        this.l = textStyle;
        this.m = keyboardOptions;
        this.n = keyboardActions;
        this.o = z3;
        this.p = i;
        this.q = i2;
        this.r = visualTransformation;
        this.s = function2;
        this.t = mutableInteractionSource;
        this.u = brush;
        this.v = function3;
        this.w = i3;
        this.x = i4;
        this.y = i5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        MutableInteractionSource mutableInteractionSource;
        Function3 function3;
        ComposerImpl composerImpl;
        int i10;
        TextStyle textStyle;
        VisualTransformation visualTransformation;
        boolean z;
        int i11;
        Function1 function1;
        Modifier modifier;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.w | 1);
        int iA2 = RecomposeScopeImplKt.a(this.x);
        ComposerImpl composerImplO = ((Composer) obj).o(945255183);
        int i12 = iA & 14;
        String str = this.g;
        if (i12 == 0) {
            i = (composerImplO.I(str) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i13 = iA & 112;
        final Function1 function2 = this.h;
        if (i13 == 0) {
            i |= composerImplO.k(function2) ? 32 : 16;
        }
        int i14 = iA & 896;
        Modifier modifier2 = this.i;
        if (i14 == 0) {
            i |= composerImplO.I(modifier2) ? 256 : 128;
        }
        int i15 = iA & 7168;
        boolean z2 = this.j;
        if (i15 == 0) {
            i |= composerImplO.c(z2) ? 2048 : 1024;
        }
        int i16 = this.y;
        int i17 = i16 & 16;
        boolean z3 = this.k;
        if (i17 != 0) {
            i |= 24576;
        } else if ((iA & 57344) == 0) {
            i |= composerImplO.c(z3) ? 16384 : 8192;
        }
        int i18 = iA & 458752;
        TextStyle textStyle2 = this.l;
        if (i18 == 0) {
            i |= composerImplO.I(textStyle2) ? 131072 : 65536;
        }
        int i19 = iA & 3670016;
        KeyboardOptions keyboardOptions = this.m;
        if (i19 == 0) {
            i |= composerImplO.I(keyboardOptions) ? 1048576 : 524288;
        }
        int i20 = iA & 29360128;
        KeyboardActions keyboardActions = this.n;
        if (i20 == 0) {
            i |= composerImplO.I(keyboardActions) ? 8388608 : 4194304;
        }
        int i21 = iA & 234881024;
        boolean z4 = this.o;
        if (i21 == 0) {
            i |= composerImplO.c(z4) ? 67108864 : 33554432;
        }
        int i22 = iA & 1879048192;
        int i23 = this.p;
        if (i22 == 0) {
            i |= ((i16 & 512) == 0 && composerImplO.h(i23)) ? 536870912 : 268435456;
        }
        int i24 = i16 & 1024;
        int i25 = this.q;
        if (i24 != 0) {
            i2 = iA2 | 6;
        } else if ((iA2 & 14) == 0) {
            i2 = iA2 | (composerImplO.h(i25) ? 4 : 2);
        } else {
            i2 = iA2;
        }
        int i26 = i;
        int i27 = i16 & 2048;
        VisualTransformation visualTransformation2 = this.r;
        if (i27 != 0) {
            i2 |= 48;
        } else if ((iA2 & 112) == 0) {
            i2 |= composerImplO.I(visualTransformation2) ? 32 : 16;
        }
        VisualTransformation visualTransformation3 = visualTransformation2;
        int i28 = i2;
        boolean z5 = z3;
        int i29 = i16 & 4096;
        Function1 function4 = this.s;
        if (i29 != 0) {
            i3 = i28 | 384;
        } else if ((iA2 & 896) == 0) {
            i3 = i28 | (composerImplO.k(function4) ? 256 : 128);
        } else {
            i3 = i28;
        }
        int i30 = i3;
        int i31 = iA2 & 7168;
        MutableInteractionSource mutableInteractionSource2 = this.t;
        if (i31 == 0) {
            i4 = i30 | (composerImplO.I(mutableInteractionSource2) ? 2048 : 1024);
        } else {
            i4 = i30;
        }
        int i32 = iA2 & 57344;
        Brush brush = this.u;
        if (i32 == 0) {
            i4 |= composerImplO.I(brush) ? 16384 : 8192;
        }
        int i33 = iA2 & 458752;
        Function3 function5 = this.v;
        if (i33 == 0) {
            i4 |= composerImplO.k(function5) ? 131072 : 65536;
        }
        if ((i26 & 1533916891) == 306783378 && (374491 & i4) == 74898 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
            i10 = i16;
            textStyle = textStyle2;
            i11 = i23;
            function3 = function5;
            visualTransformation = visualTransformation3;
            function1 = function4;
            z = z5;
            modifier = modifier2;
            mutableInteractionSource = mutableInteractionSource2;
        } else {
            composerImplO.n0();
            if ((iA & 1) == 0 || composerImplO.Z()) {
                if (i17 != 0) {
                    z5 = false;
                }
                if ((i16 & 512) != 0) {
                    i6 = z4 ? 1 : Integer.MAX_VALUE;
                    i5 = i26 & (-1879048193);
                } else {
                    i5 = i26;
                    i6 = i23;
                }
                if (i24 != 0) {
                    i25 = 1;
                }
                VisualTransformation visualTransformation4 = i27 != 0 ? VisualTransformation.Companion.a : visualTransformation3;
                if (i29 != 0) {
                    function4 = BasicTextFieldKt$BasicTextField$1.g;
                }
                i7 = i6;
                visualTransformation3 = visualTransformation4;
                i8 = i25;
                i9 = i5;
            } else {
                composerImplO.v();
                i9 = (i16 & 512) != 0 ? i26 & (-1879048193) : i26;
                i8 = i25;
                i7 = i23;
            }
            Function1 function6 = function4;
            boolean z6 = z5;
            composerImplO.U();
            composerImplO.e(-492369756);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF == composer$Companion$Empty$1) {
                objF = SnapshotStateKt.e(new TextFieldValue(0L, 6, str), StructuralEqualityPolicy.a);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            final MutableState mutableState = (MutableState) objF;
            TextFieldValue textFieldValue = (TextFieldValue) mutableState.getF();
            mutableInteractionSource = mutableInteractionSource2;
            final TextFieldValue textFieldValue2 = new TextFieldValue(new AnnotatedString(6, str, null), textFieldValue.b, textFieldValue.c);
            composerImplO.e(223633121);
            boolean zI = composerImplO.I(textFieldValue2) | composerImplO.I(mutableState);
            Object objF2 = composerImplO.f();
            if (zI || objF2 == composer$Companion$Empty$1) {
                objF2 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        TextFieldValue textFieldValue3 = textFieldValue2;
                        long j = textFieldValue3.b;
                        MutableState mutableState2 = mutableState;
                        if (!TextRange.b(j, ((TextFieldValue) mutableState2.getF()).b) || !Intrinsics.a(textFieldValue3.c, ((TextFieldValue) mutableState2.getF()).c)) {
                            mutableState2.setValue(textFieldValue3);
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            composerImplO.J((Function0) objF2);
            composerImplO.e(1157296644);
            boolean zI2 = composerImplO.I(str);
            Object objF3 = composerImplO.f();
            if (zI2 || objF3 == composer$Companion$Empty$1) {
                objF3 = SnapshotStateKt.e(str, StructuralEqualityPolicy.a);
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            final MutableState mutableState2 = (MutableState) objF3;
            function3 = function5;
            ImeOptions imeOptionsA = keyboardOptions.a(z4);
            boolean z7 = !z4;
            int i34 = i4;
            int i35 = z4 ? 1 : i8;
            int i36 = z4 ? 1 : i7;
            composerImplO.e(223633776);
            boolean zI3 = composerImplO.I(mutableState) | composerImplO.I(mutableState2) | composerImplO.k(function2);
            Object objF4 = composerImplO.f();
            if (zI3 || objF4 == composer$Companion$Empty$1) {
                objF4 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        TextFieldValue textFieldValue3 = (TextFieldValue) obj3;
                        mutableState.setValue(textFieldValue3);
                        MutableState mutableState3 = mutableState2;
                        boolean zA = Intrinsics.a((String) mutableState3.getF(), textFieldValue3.a.f);
                        AnnotatedString annotatedString = textFieldValue3.a;
                        mutableState3.setValue(annotatedString.f);
                        if (!zA) {
                            function2.i(annotatedString.f);
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF4);
            }
            Function1 function7 = (Function1) objF4;
            composerImplO.T(false);
            int i37 = i34 << 9;
            VisualTransformation visualTransformation5 = visualTransformation3;
            composerImpl = composerImplO;
            i10 = i16;
            textStyle = textStyle2;
            brush = brush;
            CoreTextFieldKt.a(textFieldValue2, function7, modifier2, textStyle, visualTransformation5, function6, mutableInteractionSource, brush, z7, i36, i35, imeOptionsA, keyboardActions, z2, z6, function3, composerImpl, (i9 & 896) | ((i9 >> 6) & 7168) | (i37 & 57344) | (i37 & 458752) | (i37 & 3670016) | (i37 & 29360128), (i9 & 57344) | ((i9 >> 15) & 896) | (i9 & 7168) | (i34 & 458752));
            visualTransformation = visualTransformation5;
            z = z6;
            i11 = i7;
            i25 = i8;
            function1 = function6;
            modifier = modifier2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new BasicTextFieldKt$BasicTextField$5(str, function2, modifier, z2, z, textStyle, keyboardOptions, keyboardActions, z4, i11, i25, visualTransformation, function1, mutableInteractionSource, brush, function3, iA, iA2, i10);
        }
        return Unit.a;
    }
}
