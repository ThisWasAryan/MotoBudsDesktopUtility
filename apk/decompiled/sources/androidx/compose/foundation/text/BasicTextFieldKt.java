package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002¨\u0006\u0004²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0003\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "textFieldValueState", "", "lastTextValue", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BasicTextFieldKt {
    /* JADX WARN: Code duplicated, block: B:118:0x0167  */
    /* JADX WARN: Code duplicated, block: B:120:0x016f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0174  */
    /* JADX WARN: Code duplicated, block: B:125:0x017c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0182  */
    /* JADX WARN: Code duplicated, block: B:131:0x018c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0192  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:145:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:156:0x01fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:160:0x020a  */
    /* JADX WARN: Code duplicated, block: B:162:0x020e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0211  */
    /* JADX WARN: Code duplicated, block: B:165:0x0215  */
    /* JADX WARN: Code duplicated, block: B:166:0x0218  */
    /* JADX WARN: Code duplicated, block: B:168:0x021c  */
    /* JADX WARN: Code duplicated, block: B:169:0x021f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0235  */
    /* JADX WARN: Code duplicated, block: B:174:0x0238  */
    /* JADX WARN: Code duplicated, block: B:177:0x023d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0255  */
    /* JADX WARN: Code duplicated, block: B:182:0x0259  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x01c0, please report this as an issue */
    public static final void a(final TextFieldValue textFieldValue, final Function1 function1, final Modifier modifier, final boolean z, boolean z2, final TextStyle textStyle, final KeyboardOptions keyboardOptions, final KeyboardActions keyboardActions, final boolean z3, int i, int i2, VisualTransformation visualTransformation, Function1 function2, final MutableInteractionSource mutableInteractionSource, final Brush brush, final Function3 function3, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        boolean z4;
        boolean z5;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        VisualTransformation visualTransformation2;
        Function1 function4;
        int i12;
        int i13;
        boolean z6;
        int i14;
        VisualTransformation visualTransformation3;
        int i15;
        int i16;
        boolean zI;
        Object objF;
        ComposerImpl composerImpl;
        final VisualTransformation visualTransformation4;
        final boolean z7;
        final Function1 function5;
        final int i17;
        final int i18;
        RecomposeScopeImpl recomposeScopeImplV;
        ComposerImpl composerImplO = composer.o(1804514146);
        if ((i3 & 14) == 0) {
            i6 = (composerImplO.I(textFieldValue) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 112) == 0) {
            i6 |= composerImplO.k(function1) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i6 |= composerImplO.I(modifier) ? 256 : 128;
        }
        if ((i3 & 7168) == 0) {
            z4 = z;
            i6 |= composerImplO.c(z4) ? 2048 : 1024;
        } else {
            z4 = z;
        }
        int i19 = i5 & 16;
        if (i19 != 0) {
            i6 |= 24576;
            z5 = z2;
        } else {
            z5 = z2;
            if ((i3 & 57344) == 0) {
                i6 |= composerImplO.c(z5) ? 16384 : 8192;
            }
        }
        if ((i3 & 458752) == 0) {
            i6 |= composerImplO.I(textStyle) ? 131072 : 65536;
        }
        if ((i3 & 3670016) == 0) {
            i6 |= composerImplO.I(keyboardOptions) ? 1048576 : 524288;
        }
        if ((i3 & 29360128) == 0) {
            i6 |= composerImplO.I(keyboardActions) ? 8388608 : 4194304;
        }
        if ((i3 & 234881024) == 0) {
            i6 |= composerImplO.c(z3) ? 67108864 : 33554432;
        }
        if ((i3 & 1879048192) == 0) {
            if ((i5 & 512) == 0) {
                i7 = i;
                int i20 = composerImplO.h(i7) ? 536870912 : 268435456;
                i6 |= i20;
            } else {
                i7 = i;
            }
            i6 |= i20;
        } else {
            i7 = i;
        }
        int i21 = i5 & 1024;
        if (i21 != 0) {
            i8 = i4 | 6;
        } else if ((i4 & 14) == 0) {
            i8 = i4 | (composerImplO.h(i2) ? 4 : 2);
        } else {
            i8 = i4;
        }
        int i22 = i5 & 2048;
        if (i22 != 0) {
            i8 |= 48;
        } else if ((i4 & 112) == 0) {
            i8 |= composerImplO.I(visualTransformation) ? 32 : 16;
        }
        int i23 = i8;
        int i24 = i6;
        int i25 = i5 & 4096;
        if (i25 == 0) {
            i9 = i23;
            if ((i4 & 896) == 0) {
                i9 |= composerImplO.k(function2) ? 256 : 128;
            }
            if ((i4 & 7168) != 0) {
                i9 |= composerImplO.I(mutableInteractionSource) ? 2048 : 1024;
            }
            if ((i4 & 57344) == 0) {
                i9 |= composerImplO.I(brush) ? 16384 : 8192;
            }
            if ((i4 & 458752) == 0) {
                i9 |= composerImplO.k(function3) ? 131072 : 65536;
            }
            if ((i24 & 1533916891) != 306783378 && (i9 & 374491) == 74898 && composerImplO.r()) {
                composerImplO.v();
                i18 = i2;
                visualTransformation4 = visualTransformation;
                function5 = function2;
                composerImpl = composerImplO;
                z7 = z5;
                i17 = i7;
            } else {
                composerImplO.n0();
                if ((i3 & 1) != 0 || composerImplO.Z()) {
                    if (i19 != 0) {
                        z5 = false;
                    }
                    if ((i5 & 512) != 0) {
                        if (z3) {
                            i15 = 1;
                        } else {
                            i15 = Integer.MAX_VALUE;
                        }
                        i7 = i15;
                        i10 = i24 & (-1879048193);
                    } else {
                        i10 = i24;
                    }
                    if (i21 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i2;
                    }
                    if (i22 != 0) {
                        visualTransformation2 = VisualTransformation.Companion.a;
                    } else {
                        visualTransformation2 = visualTransformation;
                    }
                    if (i25 != 0) {
                        function4 = BasicTextFieldKt$BasicTextField$6.g;
                    } else {
                        function4 = function2;
                    }
                    i12 = i7;
                    i13 = i11;
                    z6 = z5;
                    i14 = i10;
                    visualTransformation3 = visualTransformation2;
                } else {
                    composerImplO.v();
                    if ((i5 & 512) != 0) {
                        i13 = i2;
                        visualTransformation3 = visualTransformation;
                        i12 = i7;
                        z6 = z5;
                        i14 = i24 & (-1879048193);
                        function4 = function2;
                    } else {
                        i13 = i2;
                        visualTransformation3 = visualTransformation;
                        function4 = function2;
                        i12 = i7;
                        z6 = z5;
                        i14 = i24;
                    }
                }
                composerImplO.U();
                ImeOptions imeOptionsA = keyboardOptions.a(z3);
                Function1 function6 = function4;
                boolean z8 = !z3;
                if (z3) {
                    i16 = 1;
                } else {
                    i16 = i13;
                }
                int i26 = z3 ? 1 : i12;
                composerImplO.e(223641526);
                zI = composerImplO.I(textFieldValue) | composerImplO.k(function1);
                objF = composerImplO.f();
                if (zI || objF == Composer.Companion.a) {
                    objF = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            TextFieldValue textFieldValue2 = (TextFieldValue) obj;
                            if (!Intrinsics.a(textFieldValue, textFieldValue2)) {
                                function1.i(textFieldValue2);
                            }
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                int i27 = i9 << 9;
                int i28 = ((i14 >> 6) & 7168) | (i14 & 910) | (i27 & 57344) | (i27 & 458752) | (i27 & 3670016) | (i27 & 29360128);
                int i29 = (i14 & 7168) | ((i14 >> 15) & 896) | (i14 & 57344) | (i9 & 458752);
                int i30 = i16;
                composerImpl = composerImplO;
                CoreTextFieldKt.a(textFieldValue, (Function1) objF, modifier, textStyle, visualTransformation3, function6, mutableInteractionSource, brush, z8, i26, i30, imeOptionsA, keyboardActions, z4, z6, function3, composerImpl, i28, i29);
                visualTransformation4 = visualTransformation3;
                z7 = z6;
                function5 = function6;
                i17 = i12;
                i18 = i13;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i3 | 1);
                        int iA2 = RecomposeScopeImplKt.a(i4);
                        int i31 = i5;
                        BasicTextFieldKt.a(textFieldValue, function1, modifier, z, z7, textStyle, keyboardOptions, keyboardActions, z3, i17, i18, visualTransformation4, function5, mutableInteractionSource, brush, function3, (Composer) obj, iA, iA2, i31);
                        return Unit.a;
                    }
                };
            }
        }
        i9 = i23 | 384;
        if ((i4 & 7168) != 0) {
            i9 |= composerImplO.I(mutableInteractionSource) ? 2048 : 1024;
        }
        if ((i4 & 57344) == 0) {
            i9 |= composerImplO.I(brush) ? 16384 : 8192;
        }
        if ((i4 & 458752) == 0) {
            i9 |= composerImplO.k(function3) ? 131072 : 65536;
        }
        if ((i24 & 1533916891) != 306783378) {
            composerImplO.n0();
            if ((i3 & 1) != 0) {
                if (i19 != 0) {
                    z5 = false;
                }
                if ((i5 & 512) != 0) {
                    if (z3) {
                        i15 = 1;
                    } else {
                        i15 = Integer.MAX_VALUE;
                    }
                    i7 = i15;
                    i10 = i24 & (-1879048193);
                } else {
                    i10 = i24;
                }
                if (i21 != 0) {
                    i11 = 1;
                } else {
                    i11 = i2;
                }
                if (i22 != 0) {
                    visualTransformation2 = VisualTransformation.Companion.a;
                } else {
                    visualTransformation2 = visualTransformation;
                }
                if (i25 != 0) {
                    function4 = BasicTextFieldKt$BasicTextField$6.g;
                } else {
                    function4 = function2;
                }
                i12 = i7;
                i13 = i11;
                z6 = z5;
                i14 = i10;
                visualTransformation3 = visualTransformation2;
            } else {
                if (i19 != 0) {
                    z5 = false;
                }
                if ((i5 & 512) != 0) {
                    if (z3) {
                        i15 = 1;
                    } else {
                        i15 = Integer.MAX_VALUE;
                    }
                    i7 = i15;
                    i10 = i24 & (-1879048193);
                } else {
                    i10 = i24;
                }
                if (i21 != 0) {
                    i11 = 1;
                } else {
                    i11 = i2;
                }
                if (i22 != 0) {
                    visualTransformation2 = VisualTransformation.Companion.a;
                } else {
                    visualTransformation2 = visualTransformation;
                }
                if (i25 != 0) {
                    function4 = BasicTextFieldKt$BasicTextField$6.g;
                } else {
                    function4 = function2;
                }
                i12 = i7;
                i13 = i11;
                z6 = z5;
                i14 = i10;
                visualTransformation3 = visualTransformation2;
            }
            composerImplO.U();
            ImeOptions imeOptionsA2 = keyboardOptions.a(z3);
            Function1 function7 = function4;
            boolean z9 = !z3;
            if (z3) {
                i16 = 1;
            } else {
                i16 = i13;
            }
            if (z3) {
            }
            composerImplO.e(223641526);
            zI = composerImplO.I(textFieldValue) | composerImplO.k(function1);
            objF = composerImplO.f();
            if (zI) {
                objF = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        TextFieldValue textFieldValue2 = (TextFieldValue) obj;
                        if (!Intrinsics.a(textFieldValue, textFieldValue2)) {
                            function1.i(textFieldValue2);
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            } else {
                objF = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        TextFieldValue textFieldValue2 = (TextFieldValue) obj;
                        if (!Intrinsics.a(textFieldValue, textFieldValue2)) {
                            function1.i(textFieldValue2);
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            int i210 = i9 << 9;
            int i211 = ((i14 >> 6) & 7168) | (i14 & 910) | (i210 & 57344) | (i210 & 458752) | (i210 & 3670016) | (i210 & 29360128);
            int i212 = (i14 & 7168) | ((i14 >> 15) & 896) | (i14 & 57344) | (i9 & 458752);
            int i31 = i16;
            composerImpl = composerImplO;
            CoreTextFieldKt.a(textFieldValue, (Function1) objF, modifier, textStyle, visualTransformation3, function7, mutableInteractionSource, brush, z9, i26, i31, imeOptionsA2, keyboardActions, z4, z6, function3, composerImpl, i211, i212);
            visualTransformation4 = visualTransformation3;
            z7 = z6;
            function5 = function7;
            i17 = i12;
            i18 = i13;
        } else {
            composerImplO.n0();
            if ((i3 & 1) != 0) {
                if (i19 != 0) {
                    z5 = false;
                }
                if ((i5 & 512) != 0) {
                    if (z3) {
                        i15 = 1;
                    } else {
                        i15 = Integer.MAX_VALUE;
                    }
                    i7 = i15;
                    i10 = i24 & (-1879048193);
                } else {
                    i10 = i24;
                }
                if (i21 != 0) {
                    i11 = 1;
                } else {
                    i11 = i2;
                }
                if (i22 != 0) {
                    visualTransformation2 = VisualTransformation.Companion.a;
                } else {
                    visualTransformation2 = visualTransformation;
                }
                if (i25 != 0) {
                    function4 = BasicTextFieldKt$BasicTextField$6.g;
                } else {
                    function4 = function2;
                }
                i12 = i7;
                i13 = i11;
                z6 = z5;
                i14 = i10;
                visualTransformation3 = visualTransformation2;
            } else {
                if (i19 != 0) {
                    z5 = false;
                }
                if ((i5 & 512) != 0) {
                    if (z3) {
                        i15 = 1;
                    } else {
                        i15 = Integer.MAX_VALUE;
                    }
                    i7 = i15;
                    i10 = i24 & (-1879048193);
                } else {
                    i10 = i24;
                }
                if (i21 != 0) {
                    i11 = 1;
                } else {
                    i11 = i2;
                }
                if (i22 != 0) {
                    visualTransformation2 = VisualTransformation.Companion.a;
                } else {
                    visualTransformation2 = visualTransformation;
                }
                if (i25 != 0) {
                    function4 = BasicTextFieldKt$BasicTextField$6.g;
                } else {
                    function4 = function2;
                }
                i12 = i7;
                i13 = i11;
                z6 = z5;
                i14 = i10;
                visualTransformation3 = visualTransformation2;
            }
            composerImplO.U();
            ImeOptions imeOptionsA3 = keyboardOptions.a(z3);
            Function1 function8 = function4;
            boolean z10 = !z3;
            if (z3) {
                i16 = 1;
            } else {
                i16 = i13;
            }
            if (z3) {
            }
            composerImplO.e(223641526);
            zI = composerImplO.I(textFieldValue) | composerImplO.k(function1);
            objF = composerImplO.f();
            if (zI) {
                objF = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        TextFieldValue textFieldValue2 = (TextFieldValue) obj;
                        if (!Intrinsics.a(textFieldValue, textFieldValue2)) {
                            function1.i(textFieldValue2);
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            } else {
                objF = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        TextFieldValue textFieldValue2 = (TextFieldValue) obj;
                        if (!Intrinsics.a(textFieldValue, textFieldValue2)) {
                            function1.i(textFieldValue2);
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            int i213 = i9 << 9;
            int i214 = ((i14 >> 6) & 7168) | (i14 & 910) | (i213 & 57344) | (i213 & 458752) | (i213 & 3670016) | (i213 & 29360128);
            int i215 = (i14 & 7168) | ((i14 >> 15) & 896) | (i14 & 57344) | (i9 & 458752);
            int i32 = i16;
            composerImpl = composerImplO;
            CoreTextFieldKt.a(textFieldValue, (Function1) objF, modifier, textStyle, visualTransformation3, function8, mutableInteractionSource, brush, z10, i26, i32, imeOptionsA3, keyboardActions, z4, z6, function3, composerImpl, i214, i215);
            visualTransformation4 = visualTransformation3;
            z7 = z6;
            function5 = function8;
            i17 = i12;
            i18 = i13;
        }
        recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i3 | 1);
                    int iA2 = RecomposeScopeImplKt.a(i4);
                    int i33 = i5;
                    BasicTextFieldKt.a(textFieldValue, function1, modifier, z, z7, textStyle, keyboardOptions, keyboardActions, z3, i17, i18, visualTransformation4, function5, mutableInteractionSource, brush, function3, (Composer) obj, iA, iA2, i33);
                    return Unit.a;
                }
            };
        }
    }
}
