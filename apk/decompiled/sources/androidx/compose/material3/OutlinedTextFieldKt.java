package androidx.compose.material3;

import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OutlinedTextFieldKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0148  */
    /* JADX WARN: Code duplicated, block: B:102:0x014b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0150  */
    /* JADX WARN: Code duplicated, block: B:107:0x0156  */
    /* JADX WARN: Code duplicated, block: B:108:0x0159  */
    /* JADX WARN: Code duplicated, block: B:110:0x015d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0164  */
    /* JADX WARN: Code duplicated, block: B:113:0x0167  */
    /* JADX WARN: Code duplicated, block: B:117:0x016f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0177  */
    /* JADX WARN: Code duplicated, block: B:120:0x017a  */
    /* JADX WARN: Code duplicated, block: B:122:0x017f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0185  */
    /* JADX WARN: Code duplicated, block: B:127:0x018b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0193  */
    /* JADX WARN: Code duplicated, block: B:133:0x019b  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01af  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:158:0x01da  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:171:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:172:0x0200  */
    /* JADX WARN: Code duplicated, block: B:174:0x0206  */
    /* JADX WARN: Code duplicated, block: B:176:0x020c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0214  */
    /* JADX WARN: Code duplicated, block: B:181:0x0219  */
    /* JADX WARN: Code duplicated, block: B:183:0x021f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0225  */
    /* JADX WARN: Code duplicated, block: B:186:0x0228  */
    /* JADX WARN: Code duplicated, block: B:188:0x022d  */
    /* JADX WARN: Code duplicated, block: B:191:0x0235  */
    /* JADX WARN: Code duplicated, block: B:193:0x023b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0244  */
    /* JADX WARN: Code duplicated, block: B:198:0x0249  */
    /* JADX WARN: Code duplicated, block: B:201:0x024f  */
    /* JADX WARN: Code duplicated, block: B:204:0x0258  */
    /* JADX WARN: Code duplicated, block: B:207:0x025f  */
    /* JADX WARN: Code duplicated, block: B:210:0x026c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0294  */
    /* JADX WARN: Code duplicated, block: B:221:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:234:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:236:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:238:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:241:0x02da  */
    /* JADX WARN: Code duplicated, block: B:243:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:244:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:246:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:247:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:249:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:250:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:253:0x02fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:255:0x0302  */
    /* JADX WARN: Code duplicated, block: B:257:0x0308  */
    /* JADX WARN: Code duplicated, block: B:260:0x030d  */
    /* JADX WARN: Code duplicated, block: B:262:0x0311  */
    /* JADX WARN: Code duplicated, block: B:264:0x0321  */
    /* JADX WARN: Code duplicated, block: B:266:0x0330  */
    /* JADX WARN: Code duplicated, block: B:269:0x0338  */
    /* JADX WARN: Code duplicated, block: B:270:0x034a  */
    /* JADX WARN: Code duplicated, block: B:274:0x0370  */
    /* JADX WARN: Code duplicated, block: B:276:0x0374  */
    /* JADX WARN: Code duplicated, block: B:279:0x039b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:286:0x0438  */
    /* JADX WARN: Code duplicated, block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00db  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:0x010a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0118  */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0123  */
    /* JADX WARN: Code duplicated, block: B:91:0x012d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0130  */
    /* JADX WARN: Code duplicated, block: B:96:0x013b  */
    /* JADX WARN: Code duplicated, block: B:97:0x013e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0142  */
    /* JADX WARN: Instruction removed from duplicated block: B:234:0x02cf, please report this as an issue */
    public static final void a(final TextFieldValue textFieldValue, final Function1 function1, final Modifier modifier, boolean z, boolean z2, TextStyle textStyle, final Function2 function2, final Function2 function3, Function2 function4, Function2 function5, final Function2 function6, final boolean z3, final VisualTransformation visualTransformation, final KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, final boolean z4, int i, int i2, MutableInteractionSource mutableInteractionSource, Shape shape, final TextFieldColors textFieldColors, Composer composer, final int i3, final int i4, final int i5, final int i6) {
        TextFieldValue textFieldValue2;
        int i7;
        Function1 function7;
        final boolean z5;
        int i8;
        final boolean z6;
        int i9;
        TextStyle textStyle2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Function2 function8;
        Function2 function9;
        KeyboardActions keyboardActions2;
        int i25;
        MutableInteractionSource mutableInteractionSource2;
        Shape shapeA;
        final int i26;
        final Shape shape2;
        int i27;
        final int i28;
        MutableInteractionSource mutableInteractionSource3;
        TextStyle textStyle3;
        final Function2 function10;
        final KeyboardActions keyboardActions3;
        final Function2 function11;
        Object objF;
        int i29;
        long jB;
        MutableState mutableStateA;
        long j;
        ComposerImpl composerImpl;
        final KeyboardActions keyboardActions4;
        final int i30;
        final Function2 function12;
        final Function2 function13;
        final Shape shape3;
        final TextStyle textStyle4;
        final int i31;
        final MutableInteractionSource mutableInteractionSource4;
        final boolean z7;
        final boolean z8;
        RecomposeScopeImpl recomposeScopeImplV;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        ComposerImpl composerImplO = composer.o(-1570442800);
        if ((i3 & 6) == 0) {
            textFieldValue2 = textFieldValue;
            i7 = (composerImplO.I(textFieldValue2) ? 4 : 2) | i3;
        } else {
            textFieldValue2 = textFieldValue;
            i7 = i3;
        }
        if ((i3 & 48) == 0) {
            function7 = function1;
            i7 |= composerImplO.k(function7) ? 32 : 16;
        } else {
            function7 = function1;
        }
        if ((i3 & 384) == 0) {
            i7 |= composerImplO.I(modifier) ? 256 : 128;
        }
        int i37 = i6 & 8;
        if (i37 == 0) {
            if ((i3 & 3072) == 0) {
                z5 = z;
                i7 |= composerImplO.c(z5) ? 2048 : 1024;
            }
            i8 = i6 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z6 = z2;
                    if (composerImplO.c(z6)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i7 |= i9;
                }
                if ((i3 & 196608) == 0) {
                    textStyle2 = textStyle;
                    if ((i6 & 32) == 0 || !composerImplO.I(textStyle2)) {
                        i36 = 65536;
                    } else {
                        i36 = 131072;
                    }
                    i7 |= i36;
                } else {
                    textStyle2 = textStyle;
                }
                if ((i3 & 1572864) == 0) {
                    if (composerImplO.k(function2)) {
                        i35 = 1048576;
                    } else {
                        i35 = 524288;
                    }
                    i7 |= i35;
                }
                if ((i3 & 12582912) == 0) {
                    if (composerImplO.k(function3)) {
                        i34 = 8388608;
                    } else {
                        i34 = 4194304;
                    }
                    i7 |= i34;
                }
                i10 = i6 & 256;
                i11 = 33554432;
                if (i10 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerImplO.k(function4)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i7 |= i12;
                    }
                    i13 = i6 & 512;
                    if (i13 != 0) {
                        if ((i3 & 805306368) == 0) {
                            if (composerImplO.k(function5)) {
                                i14 = 536870912;
                            } else {
                                i14 = 268435456;
                            }
                            i7 |= i14;
                        }
                        if ((i6 & 1024) != 0) {
                            i15 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (composerImplO.k(null)) {
                                i16 = 4;
                            } else {
                                i16 = 2;
                            }
                            i15 = i4 | i16;
                        } else {
                            i15 = i4;
                        }
                        if ((i6 & 2048) != 0) {
                            i15 |= 48;
                        } else if ((i4 & 48) == 0) {
                            if (composerImplO.k(null)) {
                                i17 = 32;
                            } else {
                                i17 = 16;
                            }
                            i15 |= i17;
                        }
                        if ((i4 & 384) != 0) {
                            if (composerImplO.k(function6)) {
                                i33 = 256;
                            } else {
                                i33 = 128;
                            }
                            i15 |= i33;
                        }
                        if ((i4 & 3072) == 0) {
                            i15 |= composerImplO.c(z3) ? 2048 : 1024;
                        }
                        if ((i4 & 24576) != 0) {
                            i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                        }
                        if ((i4 & 196608) == 0) {
                            i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                        }
                        i18 = i6 & 65536;
                        if (i18 != 0) {
                            i15 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (composerImplO.I(keyboardActions)) {
                                i19 = 1048576;
                            } else {
                                i19 = 524288;
                            }
                            i15 |= i19;
                        }
                        if ((i4 & 12582912) == 0) {
                            i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                        }
                        if ((i4 & 100663296) != 0) {
                            if ((i6 & 262144) == 0 && composerImplO.h(i)) {
                                i11 = 67108864;
                            }
                            i15 |= i11;
                        }
                        i20 = i6 & 524288;
                        if (i20 != 0) {
                            i15 |= 805306368;
                        } else if ((i4 & 805306368) == 0) {
                            i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                        }
                        i21 = i6 & 1048576;
                        if (i21 != 0) {
                            i22 = i5 | 6;
                        } else if ((i5 & 6) == 0) {
                            if (composerImplO.I(mutableInteractionSource)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i5 | i23;
                        } else {
                            i22 = i5;
                        }
                        if ((i5 & 48) != 0) {
                            if ((i6 & 2097152) == 0 || !composerImplO.I(shape)) {
                                i32 = 16;
                            } else {
                                i32 = 32;
                            }
                            i22 |= i32;
                        }
                        if ((i5 & 384) != 0) {
                            i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                        }
                        i24 = i22;
                        if ((i7 & 306783379) != 306783378 && (i15 & 306783379) == 306783378 && (i24 & 147) == 146 && composerImplO.r()) {
                            composerImplO.v();
                            function12 = function4;
                            function13 = function5;
                            keyboardActions4 = keyboardActions;
                            i30 = i;
                            i31 = i2;
                            mutableInteractionSource4 = mutableInteractionSource;
                            shape3 = shape;
                            composerImpl = composerImplO;
                            textStyle4 = textStyle2;
                        } else {
                            composerImplO.n0();
                            if ((i3 & 1) != 0 || composerImplO.Z()) {
                                if (i37 != 0) {
                                    z5 = true;
                                }
                                if (i8 != 0) {
                                    z6 = false;
                                }
                                if ((i6 & 32) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                    i7 &= -458753;
                                }
                                if (i10 != 0) {
                                    function8 = null;
                                } else {
                                    function8 = function4;
                                }
                                if (i13 != 0) {
                                    function9 = null;
                                } else {
                                    function9 = function5;
                                }
                                if (i18 != 0) {
                                    keyboardActions2 = KeyboardActions.g;
                                } else {
                                    keyboardActions2 = keyboardActions;
                                }
                                if ((i6 & 262144) != 0) {
                                    if (z4) {
                                        i25 = 1;
                                    } else {
                                        i25 = Integer.MAX_VALUE;
                                    }
                                    i15 &= -234881025;
                                } else {
                                    i25 = i;
                                }
                                int i38 = i20 == 0 ? i2 : 1;
                                if (i21 != 0) {
                                    composerImplO.e(1663544507);
                                    objF = composerImplO.f();
                                    if (objF == Composer.Companion.a) {
                                        objF = InteractionSourceKt.a();
                                        composerImplO.C(objF);
                                    }
                                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                                    composerImplO.T(false);
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                                if ((i6 & 2097152) != 0) {
                                    composerImplO.e(-1066756961);
                                    shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                    composerImplO.G();
                                    i24 &= -113;
                                } else {
                                    shapeA = shape;
                                }
                                i26 = i38;
                                shape2 = shapeA;
                                i27 = i24;
                                i28 = i25;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                textStyle3 = textStyle2;
                                function10 = function9;
                                keyboardActions3 = keyboardActions2;
                                function11 = function8;
                            } else {
                                composerImplO.v();
                                if ((i6 & 32) != 0) {
                                    i7 &= -458753;
                                }
                                if ((i6 & 262144) != 0) {
                                    i15 &= -234881025;
                                }
                                if ((i6 & 2097152) != 0) {
                                    i24 &= -113;
                                }
                                function11 = function4;
                                function10 = function5;
                                i28 = i;
                                i26 = i2;
                                mutableInteractionSource3 = mutableInteractionSource;
                                shape2 = shape;
                                i27 = i24;
                                textStyle3 = textStyle2;
                                keyboardActions3 = keyboardActions;
                            }
                            composerImplO.U();
                            i29 = i27;
                            composerImplO.e(1663544788);
                            jB = textStyle3.b();
                            if (jB != Color.g) {
                                j = jB;
                            } else {
                                textFieldColors.getClass();
                                composerImplO.e(68412911);
                                mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                                if (z5 && !z3) {
                                    ((Boolean) mutableStateA.getF()).getClass();
                                }
                                MutableState mutableStateJ = SnapshotStateKt.j(new Color(0L), composerImplO);
                                composerImplO.G();
                                j = ((Color) mutableStateJ.getF()).a;
                            }
                            composerImplO.T(false);
                            final TextStyle textStyleD = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = TextSelectionColorsKt.a;
                            textFieldColors.getClass();
                            composerImplO.e(997785083);
                            composerImplO.G();
                            ProvidedValue providedValueB = dynamicProvidableCompositionLocal.b(null);
                            final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                            final TextFieldValue textFieldValue3 = textFieldValue2;
                            final Function1 function14 = function7;
                            composerImpl = composerImplO;
                            CompositionLocalKt.a(providedValueB, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                                /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                    public static final AnonymousClass1 g = new AnonymousClass1(1);

                                    @Override // kotlin.jvm.functions.Function1
                                    public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                        return Unit.a;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Composer composer2 = (Composer) obj;
                                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                        composer2.v();
                                    } else {
                                        Function2 function15 = function2;
                                        Modifier modifierJ = modifier;
                                        if (function15 != null) {
                                            modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                        }
                                        Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                        composer2.e(-1885422187);
                                        MutableState mutableStateJ2 = SnapshotStateKt.j(new Color(0L), composer2);
                                        composer2.G();
                                        SolidColor solidColor = new SolidColor(((Color) mutableStateJ2.getF()).a);
                                        final Function2 function16 = function6;
                                        final Shape shape4 = shape2;
                                        final TextFieldValue textFieldValue4 = textFieldValue3;
                                        final boolean z9 = z5;
                                        final boolean z10 = z4;
                                        final VisualTransformation visualTransformation2 = visualTransformation;
                                        final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource5;
                                        final boolean z11 = z3;
                                        final Function2 function17 = function2;
                                        final Function2 function18 = function3;
                                        final Function2 function19 = function11;
                                        final Function2 function20 = function10;
                                        final TextFieldColors textFieldColors2 = textFieldColors;
                                        BasicTextFieldKt.a(textFieldValue4, function14, modifierA, z9, z6, textStyleD, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource6, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object g(Object obj3, Object obj4, Object obj5) {
                                                Function2 function21 = (Function2) obj3;
                                                Composer composer3 = (Composer) obj4;
                                                int iIntValue = ((Number) obj5).intValue();
                                                if ((iIntValue & 6) == 0) {
                                                    iIntValue |= composer3.k(function21) ? 4 : 2;
                                                }
                                                if ((iIntValue & 19) == 18 && composer3.r()) {
                                                    composer3.v();
                                                } else {
                                                    String str = textFieldValue4.a.f;
                                                    final Shape shape5 = shape4;
                                                    final boolean z12 = z9;
                                                    final boolean z13 = z11;
                                                    final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource6;
                                                    final TextFieldColors textFieldColors3 = textFieldColors2;
                                                    OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource7, z13, function17, function18, function19, function20, null, null, function16, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(2);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public final Object invoke(Object obj6, Object obj7) {
                                                            Composer composer4 = (Composer) obj6;
                                                            if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                                composer4.v();
                                                            } else {
                                                                OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource7, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                            }
                                                            return Unit.a;
                                                        }
                                                    }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                                }
                                                return Unit.a;
                                            }
                                        }), composer2, 0, 196608, 4096);
                                    }
                                    return Unit.a;
                                }
                            }), composerImpl, 48);
                            keyboardActions4 = keyboardActions3;
                            i30 = i28;
                            function12 = function11;
                            function13 = function10;
                            shape3 = shape2;
                            textStyle4 = textStyle3;
                            i31 = i26;
                            mutableInteractionSource4 = mutableInteractionSource5;
                        }
                        z7 = z5;
                        z8 = z6;
                        recomposeScopeImplV = composerImpl.V();
                        if (recomposeScopeImplV != null) {
                            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Number) obj2).intValue();
                                    int iA = RecomposeScopeImplKt.a(i3 | 1);
                                    int iA2 = RecomposeScopeImplKt.a(i4);
                                    int iA3 = RecomposeScopeImplKt.a(i5);
                                    int i39 = i6;
                                    OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i7 |= 805306368;
                    if ((i6 & 1024) != 0) {
                        i15 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerImplO.k(null)) {
                            i16 = 4;
                        } else {
                            i16 = 2;
                        }
                        i15 = i4 | i16;
                    } else {
                        i15 = i4;
                    }
                    if ((i6 & 2048) != 0) {
                        i15 |= 48;
                    } else if ((i4 & 48) == 0) {
                        if (composerImplO.k(null)) {
                            i17 = 32;
                        } else {
                            i17 = 16;
                        }
                        i15 |= i17;
                    }
                    if ((i4 & 384) != 0) {
                        if (composerImplO.k(function6)) {
                            i33 = 256;
                        } else {
                            i33 = 128;
                        }
                        i15 |= i33;
                    }
                    if ((i4 & 3072) == 0) {
                        i15 |= composerImplO.c(z3) ? 2048 : 1024;
                    }
                    if ((i4 & 24576) != 0) {
                        i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                    }
                    if ((i4 & 196608) == 0) {
                        i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                    }
                    i18 = i6 & 65536;
                    if (i18 != 0) {
                        i15 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerImplO.I(keyboardActions)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i15 |= i19;
                    }
                    if ((i4 & 12582912) == 0) {
                        i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                    }
                    if ((i4 & 100663296) != 0) {
                        if ((i6 & 262144) == 0) {
                            i11 = 67108864;
                        }
                        i15 |= i11;
                    }
                    i20 = i6 & 524288;
                    if (i20 != 0) {
                        i15 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                    }
                    i21 = i6 & 1048576;
                    if (i21 != 0) {
                        i22 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if (composerImplO.I(mutableInteractionSource)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i5 | i23;
                    } else {
                        i22 = i5;
                    }
                    if ((i5 & 48) != 0) {
                        if ((i6 & 2097152) == 0) {
                            i32 = 16;
                        } else {
                            i32 = 16;
                        }
                        i22 |= i32;
                    }
                    if ((i5 & 384) != 0) {
                        i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                    }
                    i24 = i22;
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i3 & 1) != 0) {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        } else {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        }
                        composerImplO.U();
                        i29 = i27;
                        composerImplO.e(1663544788);
                        jB = textStyle3.b();
                        if (jB != Color.g) {
                            j = jB;
                        } else {
                            textFieldColors.getClass();
                            composerImplO.e(68412911);
                            mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                            if (z5) {
                                ((Boolean) mutableStateA.getF()).getClass();
                            }
                            MutableState mutableStateJ2 = SnapshotStateKt.j(new Color(0L), composerImplO);
                            composerImplO.G();
                            j = ((Color) mutableStateJ2.getF()).a;
                        }
                        composerImplO.T(false);
                        final TextStyle textStyleD2 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal2 = TextSelectionColorsKt.a;
                        textFieldColors.getClass();
                        composerImplO.e(997785083);
                        composerImplO.G();
                        ProvidedValue providedValueB2 = dynamicProvidableCompositionLocal2.b(null);
                        final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource3;
                        final TextFieldValue textFieldValue4 = textFieldValue2;
                        final Function1 function15 = function7;
                        composerImpl = composerImplO;
                        CompositionLocalKt.a(providedValueB2, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                            /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                public static final AnonymousClass1 g = new AnonymousClass1(1);

                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Composer composer2 = (Composer) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    Function2 function16 = function2;
                                    Modifier modifierJ = modifier;
                                    if (function16 != null) {
                                        modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                    }
                                    Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                    composer2.e(-1885422187);
                                    MutableState mutableStateJ3 = SnapshotStateKt.j(new Color(0L), composer2);
                                    composer2.G();
                                    SolidColor solidColor = new SolidColor(((Color) mutableStateJ3.getF()).a);
                                    final Function2 function17 = function6;
                                    final Shape shape4 = shape2;
                                    final TextFieldValue textFieldValue5 = textFieldValue4;
                                    final boolean z9 = z5;
                                    final boolean z10 = z4;
                                    final VisualTransformation visualTransformation2 = visualTransformation;
                                    final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource6;
                                    final boolean z11 = z3;
                                    final Function2 function18 = function2;
                                    final Function2 function19 = function3;
                                    final Function2 function110 = function11;
                                    final Function2 function20 = function10;
                                    final TextFieldColors textFieldColors2 = textFieldColors;
                                    BasicTextFieldKt.a(textFieldValue5, function15, modifierA, z9, z6, textStyleD2, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource7, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj3, Object obj4, Object obj5) {
                                            Function2 function21 = (Function2) obj3;
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Number) obj5).intValue();
                                            if ((iIntValue & 6) == 0) {
                                                iIntValue |= composer3.k(function21) ? 4 : 2;
                                            }
                                            if ((iIntValue & 19) == 18 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                String str = textFieldValue5.a.f;
                                                final Shape shape5 = shape4;
                                                final boolean z12 = z9;
                                                final boolean z13 = z11;
                                                final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource7;
                                                final TextFieldColors textFieldColors3 = textFieldColors2;
                                                OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource8, z13, function18, function19, function110, function20, null, null, function17, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj6, Object obj7) {
                                                        Composer composer4 = (Composer) obj6;
                                                        if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                            composer4.v();
                                                        } else {
                                                            OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource8, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer2, 0, 196608, 4096);
                                }
                                return Unit.a;
                            }
                        }), composerImpl, 48);
                        keyboardActions4 = keyboardActions3;
                        i30 = i28;
                        function12 = function11;
                        function13 = function10;
                        shape3 = shape2;
                        textStyle4 = textStyle3;
                        i31 = i26;
                        mutableInteractionSource4 = mutableInteractionSource6;
                    } else {
                        composerImplO.n0();
                        if ((i3 & 1) != 0) {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        } else {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        }
                        composerImplO.U();
                        i29 = i27;
                        composerImplO.e(1663544788);
                        jB = textStyle3.b();
                        if (jB != Color.g) {
                            j = jB;
                        } else {
                            textFieldColors.getClass();
                            composerImplO.e(68412911);
                            mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                            if (z5) {
                                ((Boolean) mutableStateA.getF()).getClass();
                            }
                            MutableState mutableStateJ3 = SnapshotStateKt.j(new Color(0L), composerImplO);
                            composerImplO.G();
                            j = ((Color) mutableStateJ3.getF()).a;
                        }
                        composerImplO.T(false);
                        final TextStyle textStyleD3 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal3 = TextSelectionColorsKt.a;
                        textFieldColors.getClass();
                        composerImplO.e(997785083);
                        composerImplO.G();
                        ProvidedValue providedValueB3 = dynamicProvidableCompositionLocal3.b(null);
                        final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource3;
                        final TextFieldValue textFieldValue5 = textFieldValue2;
                        final Function1 function16 = function7;
                        composerImpl = composerImplO;
                        CompositionLocalKt.a(providedValueB3, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                            /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                public static final AnonymousClass1 g = new AnonymousClass1(1);

                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Composer composer2 = (Composer) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    Function2 function17 = function2;
                                    Modifier modifierJ = modifier;
                                    if (function17 != null) {
                                        modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                    }
                                    Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                    composer2.e(-1885422187);
                                    MutableState mutableStateJ4 = SnapshotStateKt.j(new Color(0L), composer2);
                                    composer2.G();
                                    SolidColor solidColor = new SolidColor(((Color) mutableStateJ4.getF()).a);
                                    final Function2 function18 = function6;
                                    final Shape shape4 = shape2;
                                    final TextFieldValue textFieldValue6 = textFieldValue5;
                                    final boolean z9 = z5;
                                    final boolean z10 = z4;
                                    final VisualTransformation visualTransformation2 = visualTransformation;
                                    final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource7;
                                    final boolean z11 = z3;
                                    final Function2 function19 = function2;
                                    final Function2 function110 = function3;
                                    final Function2 function111 = function11;
                                    final Function2 function20 = function10;
                                    final TextFieldColors textFieldColors2 = textFieldColors;
                                    BasicTextFieldKt.a(textFieldValue6, function16, modifierA, z9, z6, textStyleD3, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource8, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj3, Object obj4, Object obj5) {
                                            Function2 function21 = (Function2) obj3;
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Number) obj5).intValue();
                                            if ((iIntValue & 6) == 0) {
                                                iIntValue |= composer3.k(function21) ? 4 : 2;
                                            }
                                            if ((iIntValue & 19) == 18 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                String str = textFieldValue6.a.f;
                                                final Shape shape5 = shape4;
                                                final boolean z12 = z9;
                                                final boolean z13 = z11;
                                                final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource8;
                                                final TextFieldColors textFieldColors3 = textFieldColors2;
                                                OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource9, z13, function19, function110, function111, function20, null, null, function18, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj6, Object obj7) {
                                                        Composer composer4 = (Composer) obj6;
                                                        if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                            composer4.v();
                                                        } else {
                                                            OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource9, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer2, 0, 196608, 4096);
                                }
                                return Unit.a;
                            }
                        }), composerImpl, 48);
                        keyboardActions4 = keyboardActions3;
                        i30 = i28;
                        function12 = function11;
                        function13 = function10;
                        shape3 = shape2;
                        textStyle4 = textStyle3;
                        i31 = i26;
                        mutableInteractionSource4 = mutableInteractionSource7;
                    }
                    z7 = z5;
                    z8 = z6;
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i3 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i4);
                                int iA3 = RecomposeScopeImplKt.a(i5);
                                int i39 = i6;
                                OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                                return Unit.a;
                            }
                        };
                    }
                }
                i7 |= 100663296;
                i13 = i6 & 512;
                if (i13 != 0) {
                    if ((i3 & 805306368) == 0) {
                        if (composerImplO.k(function5)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i7 |= i14;
                    }
                    if ((i6 & 1024) != 0) {
                        i15 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerImplO.k(null)) {
                            i16 = 4;
                        } else {
                            i16 = 2;
                        }
                        i15 = i4 | i16;
                    } else {
                        i15 = i4;
                    }
                    if ((i6 & 2048) != 0) {
                        i15 |= 48;
                    } else if ((i4 & 48) == 0) {
                        if (composerImplO.k(null)) {
                            i17 = 32;
                        } else {
                            i17 = 16;
                        }
                        i15 |= i17;
                    }
                    if ((i4 & 384) != 0) {
                        if (composerImplO.k(function6)) {
                            i33 = 256;
                        } else {
                            i33 = 128;
                        }
                        i15 |= i33;
                    }
                    if ((i4 & 3072) == 0) {
                        i15 |= composerImplO.c(z3) ? 2048 : 1024;
                    }
                    if ((i4 & 24576) != 0) {
                        i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                    }
                    if ((i4 & 196608) == 0) {
                        i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                    }
                    i18 = i6 & 65536;
                    if (i18 != 0) {
                        i15 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerImplO.I(keyboardActions)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i15 |= i19;
                    }
                    if ((i4 & 12582912) == 0) {
                        i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                    }
                    if ((i4 & 100663296) != 0) {
                        if ((i6 & 262144) == 0) {
                            i11 = 67108864;
                        }
                        i15 |= i11;
                    }
                    i20 = i6 & 524288;
                    if (i20 != 0) {
                        i15 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                    }
                    i21 = i6 & 1048576;
                    if (i21 != 0) {
                        i22 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if (composerImplO.I(mutableInteractionSource)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i5 | i23;
                    } else {
                        i22 = i5;
                    }
                    if ((i5 & 48) != 0) {
                        if ((i6 & 2097152) == 0) {
                            i32 = 16;
                        } else {
                            i32 = 16;
                        }
                        i22 |= i32;
                    }
                    if ((i5 & 384) != 0) {
                        i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                    }
                    i24 = i22;
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i3 & 1) != 0) {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        } else {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        }
                        composerImplO.U();
                        i29 = i27;
                        composerImplO.e(1663544788);
                        jB = textStyle3.b();
                        if (jB != Color.g) {
                            j = jB;
                        } else {
                            textFieldColors.getClass();
                            composerImplO.e(68412911);
                            mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                            if (z5) {
                                ((Boolean) mutableStateA.getF()).getClass();
                            }
                            MutableState mutableStateJ4 = SnapshotStateKt.j(new Color(0L), composerImplO);
                            composerImplO.G();
                            j = ((Color) mutableStateJ4.getF()).a;
                        }
                        composerImplO.T(false);
                        final TextStyle textStyleD4 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal4 = TextSelectionColorsKt.a;
                        textFieldColors.getClass();
                        composerImplO.e(997785083);
                        composerImplO.G();
                        ProvidedValue providedValueB4 = dynamicProvidableCompositionLocal4.b(null);
                        final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource3;
                        final TextFieldValue textFieldValue6 = textFieldValue2;
                        final Function1 function17 = function7;
                        composerImpl = composerImplO;
                        CompositionLocalKt.a(providedValueB4, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                            /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                public static final AnonymousClass1 g = new AnonymousClass1(1);

                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Composer composer2 = (Composer) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    Function2 function18 = function2;
                                    Modifier modifierJ = modifier;
                                    if (function18 != null) {
                                        modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                    }
                                    Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                    composer2.e(-1885422187);
                                    MutableState mutableStateJ5 = SnapshotStateKt.j(new Color(0L), composer2);
                                    composer2.G();
                                    SolidColor solidColor = new SolidColor(((Color) mutableStateJ5.getF()).a);
                                    final Function2 function19 = function6;
                                    final Shape shape4 = shape2;
                                    final TextFieldValue textFieldValue7 = textFieldValue6;
                                    final boolean z9 = z5;
                                    final boolean z10 = z4;
                                    final VisualTransformation visualTransformation2 = visualTransformation;
                                    final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource8;
                                    final boolean z11 = z3;
                                    final Function2 function110 = function2;
                                    final Function2 function111 = function3;
                                    final Function2 function112 = function11;
                                    final Function2 function20 = function10;
                                    final TextFieldColors textFieldColors2 = textFieldColors;
                                    BasicTextFieldKt.a(textFieldValue7, function17, modifierA, z9, z6, textStyleD4, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource9, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj3, Object obj4, Object obj5) {
                                            Function2 function21 = (Function2) obj3;
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Number) obj5).intValue();
                                            if ((iIntValue & 6) == 0) {
                                                iIntValue |= composer3.k(function21) ? 4 : 2;
                                            }
                                            if ((iIntValue & 19) == 18 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                String str = textFieldValue7.a.f;
                                                final Shape shape5 = shape4;
                                                final boolean z12 = z9;
                                                final boolean z13 = z11;
                                                final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource9;
                                                final TextFieldColors textFieldColors3 = textFieldColors2;
                                                OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource10, z13, function110, function111, function112, function20, null, null, function19, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj6, Object obj7) {
                                                        Composer composer4 = (Composer) obj6;
                                                        if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                            composer4.v();
                                                        } else {
                                                            OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource10, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer2, 0, 196608, 4096);
                                }
                                return Unit.a;
                            }
                        }), composerImpl, 48);
                        keyboardActions4 = keyboardActions3;
                        i30 = i28;
                        function12 = function11;
                        function13 = function10;
                        shape3 = shape2;
                        textStyle4 = textStyle3;
                        i31 = i26;
                        mutableInteractionSource4 = mutableInteractionSource8;
                    } else {
                        composerImplO.n0();
                        if ((i3 & 1) != 0) {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        } else {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        }
                        composerImplO.U();
                        i29 = i27;
                        composerImplO.e(1663544788);
                        jB = textStyle3.b();
                        if (jB != Color.g) {
                            j = jB;
                        } else {
                            textFieldColors.getClass();
                            composerImplO.e(68412911);
                            mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                            if (z5) {
                                ((Boolean) mutableStateA.getF()).getClass();
                            }
                            MutableState mutableStateJ5 = SnapshotStateKt.j(new Color(0L), composerImplO);
                            composerImplO.G();
                            j = ((Color) mutableStateJ5.getF()).a;
                        }
                        composerImplO.T(false);
                        final TextStyle textStyleD5 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal5 = TextSelectionColorsKt.a;
                        textFieldColors.getClass();
                        composerImplO.e(997785083);
                        composerImplO.G();
                        ProvidedValue providedValueB5 = dynamicProvidableCompositionLocal5.b(null);
                        final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource3;
                        final TextFieldValue textFieldValue7 = textFieldValue2;
                        final Function1 function18 = function7;
                        composerImpl = composerImplO;
                        CompositionLocalKt.a(providedValueB5, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                            /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                public static final AnonymousClass1 g = new AnonymousClass1(1);

                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Composer composer2 = (Composer) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    Function2 function19 = function2;
                                    Modifier modifierJ = modifier;
                                    if (function19 != null) {
                                        modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                    }
                                    Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                    composer2.e(-1885422187);
                                    MutableState mutableStateJ6 = SnapshotStateKt.j(new Color(0L), composer2);
                                    composer2.G();
                                    SolidColor solidColor = new SolidColor(((Color) mutableStateJ6.getF()).a);
                                    final Function2 function110 = function6;
                                    final Shape shape4 = shape2;
                                    final TextFieldValue textFieldValue8 = textFieldValue7;
                                    final boolean z9 = z5;
                                    final boolean z10 = z4;
                                    final VisualTransformation visualTransformation2 = visualTransformation;
                                    final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource9;
                                    final boolean z11 = z3;
                                    final Function2 function111 = function2;
                                    final Function2 function112 = function3;
                                    final Function2 function113 = function11;
                                    final Function2 function20 = function10;
                                    final TextFieldColors textFieldColors2 = textFieldColors;
                                    BasicTextFieldKt.a(textFieldValue8, function18, modifierA, z9, z6, textStyleD5, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource10, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj3, Object obj4, Object obj5) {
                                            Function2 function21 = (Function2) obj3;
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Number) obj5).intValue();
                                            if ((iIntValue & 6) == 0) {
                                                iIntValue |= composer3.k(function21) ? 4 : 2;
                                            }
                                            if ((iIntValue & 19) == 18 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                String str = textFieldValue8.a.f;
                                                final Shape shape5 = shape4;
                                                final boolean z12 = z9;
                                                final boolean z13 = z11;
                                                final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource10;
                                                final TextFieldColors textFieldColors3 = textFieldColors2;
                                                OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource11, z13, function111, function112, function113, function20, null, null, function110, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj6, Object obj7) {
                                                        Composer composer4 = (Composer) obj6;
                                                        if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                            composer4.v();
                                                        } else {
                                                            OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource11, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer2, 0, 196608, 4096);
                                }
                                return Unit.a;
                            }
                        }), composerImpl, 48);
                        keyboardActions4 = keyboardActions3;
                        i30 = i28;
                        function12 = function11;
                        function13 = function10;
                        shape3 = shape2;
                        textStyle4 = textStyle3;
                        i31 = i26;
                        mutableInteractionSource4 = mutableInteractionSource9;
                    }
                    z7 = z5;
                    z8 = z6;
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i3 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i4);
                                int iA3 = RecomposeScopeImplKt.a(i5);
                                int i39 = i6;
                                OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                                return Unit.a;
                            }
                        };
                    }
                }
                i7 |= 805306368;
                if ((i6 & 1024) != 0) {
                    i15 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerImplO.k(null)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i4 | i16;
                } else {
                    i15 = i4;
                }
                if ((i6 & 2048) != 0) {
                    i15 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerImplO.k(null)) {
                        i17 = 32;
                    } else {
                        i17 = 16;
                    }
                    i15 |= i17;
                }
                if ((i4 & 384) != 0) {
                    if (composerImplO.k(function6)) {
                        i33 = 256;
                    } else {
                        i33 = 128;
                    }
                    i15 |= i33;
                }
                if ((i4 & 3072) == 0) {
                    i15 |= composerImplO.c(z3) ? 2048 : 1024;
                }
                if ((i4 & 24576) != 0) {
                    i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                }
                if ((i4 & 196608) == 0) {
                    i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                }
                i18 = i6 & 65536;
                if (i18 != 0) {
                    i15 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerImplO.I(keyboardActions)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i15 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                }
                if ((i4 & 100663296) != 0) {
                    if ((i6 & 262144) == 0) {
                        i11 = 67108864;
                    }
                    i15 |= i11;
                }
                i20 = i6 & 524288;
                if (i20 != 0) {
                    i15 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                }
                i21 = i6 & 1048576;
                if (i21 != 0) {
                    i22 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerImplO.I(mutableInteractionSource)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i5 | i23;
                } else {
                    i22 = i5;
                }
                if ((i5 & 48) != 0) {
                    if ((i6 & 2097152) == 0) {
                        i32 = 16;
                    } else {
                        i32 = 16;
                    }
                    i22 |= i32;
                }
                if ((i5 & 384) != 0) {
                    i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                }
                i24 = i22;
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ6 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ6.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD6 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal6 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB6 = dynamicProvidableCompositionLocal6.b(null);
                    final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue8 = textFieldValue2;
                    final Function1 function19 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB6, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function110 = function2;
                                Modifier modifierJ = modifier;
                                if (function110 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ7 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ7.getF()).a);
                                final Function2 function111 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue9 = textFieldValue8;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource10;
                                final boolean z11 = z3;
                                final Function2 function112 = function2;
                                final Function2 function113 = function3;
                                final Function2 function114 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue9, function19, modifierA, z9, z6, textStyleD6, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource11, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue9.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource11;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource12, z13, function112, function113, function114, function20, null, null, function111, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource12, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource10;
                } else {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ7 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ7.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD7 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal7 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB7 = dynamicProvidableCompositionLocal7.b(null);
                    final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue9 = textFieldValue2;
                    final Function1 function110 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB7, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function111 = function2;
                                Modifier modifierJ = modifier;
                                if (function111 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ8 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ8.getF()).a);
                                final Function2 function112 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue10 = textFieldValue9;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource11;
                                final boolean z11 = z3;
                                final Function2 function113 = function2;
                                final Function2 function114 = function3;
                                final Function2 function115 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue10, function110, modifierA, z9, z6, textStyleD7, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource12, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue10.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource12;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource13, z13, function113, function114, function115, function20, null, null, function112, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource13, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource11;
                }
                z7 = z5;
                z8 = z6;
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i3 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i4);
                            int iA3 = RecomposeScopeImplKt.a(i5);
                            int i39 = i6;
                            OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 24576;
            z6 = z2;
            if ((i3 & 196608) == 0) {
                textStyle2 = textStyle;
                if ((i6 & 32) == 0) {
                    i36 = 65536;
                } else {
                    i36 = 65536;
                }
                i7 |= i36;
            } else {
                textStyle2 = textStyle;
            }
            if ((i3 & 1572864) == 0) {
                if (composerImplO.k(function2)) {
                    i35 = 1048576;
                } else {
                    i35 = 524288;
                }
                i7 |= i35;
            }
            if ((i3 & 12582912) == 0) {
                if (composerImplO.k(function3)) {
                    i34 = 8388608;
                } else {
                    i34 = 4194304;
                }
                i7 |= i34;
            }
            i10 = i6 & 256;
            i11 = 33554432;
            if (i10 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerImplO.k(function4)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 512;
                if (i13 != 0) {
                    if ((i3 & 805306368) == 0) {
                        if (composerImplO.k(function5)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i7 |= i14;
                    }
                    if ((i6 & 1024) != 0) {
                        i15 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerImplO.k(null)) {
                            i16 = 4;
                        } else {
                            i16 = 2;
                        }
                        i15 = i4 | i16;
                    } else {
                        i15 = i4;
                    }
                    if ((i6 & 2048) != 0) {
                        i15 |= 48;
                    } else if ((i4 & 48) == 0) {
                        if (composerImplO.k(null)) {
                            i17 = 32;
                        } else {
                            i17 = 16;
                        }
                        i15 |= i17;
                    }
                    if ((i4 & 384) != 0) {
                        if (composerImplO.k(function6)) {
                            i33 = 256;
                        } else {
                            i33 = 128;
                        }
                        i15 |= i33;
                    }
                    if ((i4 & 3072) == 0) {
                        i15 |= composerImplO.c(z3) ? 2048 : 1024;
                    }
                    if ((i4 & 24576) != 0) {
                        i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                    }
                    if ((i4 & 196608) == 0) {
                        i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                    }
                    i18 = i6 & 65536;
                    if (i18 != 0) {
                        i15 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerImplO.I(keyboardActions)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i15 |= i19;
                    }
                    if ((i4 & 12582912) == 0) {
                        i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                    }
                    if ((i4 & 100663296) != 0) {
                        if ((i6 & 262144) == 0) {
                            i11 = 67108864;
                        }
                        i15 |= i11;
                    }
                    i20 = i6 & 524288;
                    if (i20 != 0) {
                        i15 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                    }
                    i21 = i6 & 1048576;
                    if (i21 != 0) {
                        i22 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if (composerImplO.I(mutableInteractionSource)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i5 | i23;
                    } else {
                        i22 = i5;
                    }
                    if ((i5 & 48) != 0) {
                        if ((i6 & 2097152) == 0) {
                            i32 = 16;
                        } else {
                            i32 = 16;
                        }
                        i22 |= i32;
                    }
                    if ((i5 & 384) != 0) {
                        i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                    }
                    i24 = i22;
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i3 & 1) != 0) {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        } else {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        }
                        composerImplO.U();
                        i29 = i27;
                        composerImplO.e(1663544788);
                        jB = textStyle3.b();
                        if (jB != Color.g) {
                            j = jB;
                        } else {
                            textFieldColors.getClass();
                            composerImplO.e(68412911);
                            mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                            if (z5) {
                                ((Boolean) mutableStateA.getF()).getClass();
                            }
                            MutableState mutableStateJ8 = SnapshotStateKt.j(new Color(0L), composerImplO);
                            composerImplO.G();
                            j = ((Color) mutableStateJ8.getF()).a;
                        }
                        composerImplO.T(false);
                        final TextStyle textStyleD8 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal8 = TextSelectionColorsKt.a;
                        textFieldColors.getClass();
                        composerImplO.e(997785083);
                        composerImplO.G();
                        ProvidedValue providedValueB8 = dynamicProvidableCompositionLocal8.b(null);
                        final MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource3;
                        final TextFieldValue textFieldValue10 = textFieldValue2;
                        final Function1 function111 = function7;
                        composerImpl = composerImplO;
                        CompositionLocalKt.a(providedValueB8, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                            /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                public static final AnonymousClass1 g = new AnonymousClass1(1);

                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Composer composer2 = (Composer) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    Function2 function112 = function2;
                                    Modifier modifierJ = modifier;
                                    if (function112 != null) {
                                        modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                    }
                                    Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                    composer2.e(-1885422187);
                                    MutableState mutableStateJ9 = SnapshotStateKt.j(new Color(0L), composer2);
                                    composer2.G();
                                    SolidColor solidColor = new SolidColor(((Color) mutableStateJ9.getF()).a);
                                    final Function2 function113 = function6;
                                    final Shape shape4 = shape2;
                                    final TextFieldValue textFieldValue11 = textFieldValue10;
                                    final boolean z9 = z5;
                                    final boolean z10 = z4;
                                    final VisualTransformation visualTransformation2 = visualTransformation;
                                    final MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource12;
                                    final boolean z11 = z3;
                                    final Function2 function114 = function2;
                                    final Function2 function115 = function3;
                                    final Function2 function116 = function11;
                                    final Function2 function20 = function10;
                                    final TextFieldColors textFieldColors2 = textFieldColors;
                                    BasicTextFieldKt.a(textFieldValue11, function111, modifierA, z9, z6, textStyleD8, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource13, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj3, Object obj4, Object obj5) {
                                            Function2 function21 = (Function2) obj3;
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Number) obj5).intValue();
                                            if ((iIntValue & 6) == 0) {
                                                iIntValue |= composer3.k(function21) ? 4 : 2;
                                            }
                                            if ((iIntValue & 19) == 18 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                String str = textFieldValue11.a.f;
                                                final Shape shape5 = shape4;
                                                final boolean z12 = z9;
                                                final boolean z13 = z11;
                                                final MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource13;
                                                final TextFieldColors textFieldColors3 = textFieldColors2;
                                                OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource14, z13, function114, function115, function116, function20, null, null, function113, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj6, Object obj7) {
                                                        Composer composer4 = (Composer) obj6;
                                                        if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                            composer4.v();
                                                        } else {
                                                            OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource14, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer2, 0, 196608, 4096);
                                }
                                return Unit.a;
                            }
                        }), composerImpl, 48);
                        keyboardActions4 = keyboardActions3;
                        i30 = i28;
                        function12 = function11;
                        function13 = function10;
                        shape3 = shape2;
                        textStyle4 = textStyle3;
                        i31 = i26;
                        mutableInteractionSource4 = mutableInteractionSource12;
                    } else {
                        composerImplO.n0();
                        if ((i3 & 1) != 0) {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        } else {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        }
                        composerImplO.U();
                        i29 = i27;
                        composerImplO.e(1663544788);
                        jB = textStyle3.b();
                        if (jB != Color.g) {
                            j = jB;
                        } else {
                            textFieldColors.getClass();
                            composerImplO.e(68412911);
                            mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                            if (z5) {
                                ((Boolean) mutableStateA.getF()).getClass();
                            }
                            MutableState mutableStateJ9 = SnapshotStateKt.j(new Color(0L), composerImplO);
                            composerImplO.G();
                            j = ((Color) mutableStateJ9.getF()).a;
                        }
                        composerImplO.T(false);
                        final TextStyle textStyleD9 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal9 = TextSelectionColorsKt.a;
                        textFieldColors.getClass();
                        composerImplO.e(997785083);
                        composerImplO.G();
                        ProvidedValue providedValueB9 = dynamicProvidableCompositionLocal9.b(null);
                        final MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource3;
                        final TextFieldValue textFieldValue11 = textFieldValue2;
                        final Function1 function112 = function7;
                        composerImpl = composerImplO;
                        CompositionLocalKt.a(providedValueB9, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                            /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                public static final AnonymousClass1 g = new AnonymousClass1(1);

                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Composer composer2 = (Composer) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    Function2 function113 = function2;
                                    Modifier modifierJ = modifier;
                                    if (function113 != null) {
                                        modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                    }
                                    Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                    composer2.e(-1885422187);
                                    MutableState mutableStateJ10 = SnapshotStateKt.j(new Color(0L), composer2);
                                    composer2.G();
                                    SolidColor solidColor = new SolidColor(((Color) mutableStateJ10.getF()).a);
                                    final Function2 function114 = function6;
                                    final Shape shape4 = shape2;
                                    final TextFieldValue textFieldValue12 = textFieldValue11;
                                    final boolean z9 = z5;
                                    final boolean z10 = z4;
                                    final VisualTransformation visualTransformation2 = visualTransformation;
                                    final MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource13;
                                    final boolean z11 = z3;
                                    final Function2 function115 = function2;
                                    final Function2 function116 = function3;
                                    final Function2 function117 = function11;
                                    final Function2 function20 = function10;
                                    final TextFieldColors textFieldColors2 = textFieldColors;
                                    BasicTextFieldKt.a(textFieldValue12, function112, modifierA, z9, z6, textStyleD9, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource14, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj3, Object obj4, Object obj5) {
                                            Function2 function21 = (Function2) obj3;
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Number) obj5).intValue();
                                            if ((iIntValue & 6) == 0) {
                                                iIntValue |= composer3.k(function21) ? 4 : 2;
                                            }
                                            if ((iIntValue & 19) == 18 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                String str = textFieldValue12.a.f;
                                                final Shape shape5 = shape4;
                                                final boolean z12 = z9;
                                                final boolean z13 = z11;
                                                final MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource14;
                                                final TextFieldColors textFieldColors3 = textFieldColors2;
                                                OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource15, z13, function115, function116, function117, function20, null, null, function114, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj6, Object obj7) {
                                                        Composer composer4 = (Composer) obj6;
                                                        if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                            composer4.v();
                                                        } else {
                                                            OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource15, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer2, 0, 196608, 4096);
                                }
                                return Unit.a;
                            }
                        }), composerImpl, 48);
                        keyboardActions4 = keyboardActions3;
                        i30 = i28;
                        function12 = function11;
                        function13 = function10;
                        shape3 = shape2;
                        textStyle4 = textStyle3;
                        i31 = i26;
                        mutableInteractionSource4 = mutableInteractionSource13;
                    }
                    z7 = z5;
                    z8 = z6;
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i3 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i4);
                                int iA3 = RecomposeScopeImplKt.a(i5);
                                int i39 = i6;
                                OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                                return Unit.a;
                            }
                        };
                    }
                }
                i7 |= 805306368;
                if ((i6 & 1024) != 0) {
                    i15 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerImplO.k(null)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i4 | i16;
                } else {
                    i15 = i4;
                }
                if ((i6 & 2048) != 0) {
                    i15 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerImplO.k(null)) {
                        i17 = 32;
                    } else {
                        i17 = 16;
                    }
                    i15 |= i17;
                }
                if ((i4 & 384) != 0) {
                    if (composerImplO.k(function6)) {
                        i33 = 256;
                    } else {
                        i33 = 128;
                    }
                    i15 |= i33;
                }
                if ((i4 & 3072) == 0) {
                    i15 |= composerImplO.c(z3) ? 2048 : 1024;
                }
                if ((i4 & 24576) != 0) {
                    i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                }
                if ((i4 & 196608) == 0) {
                    i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                }
                i18 = i6 & 65536;
                if (i18 != 0) {
                    i15 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerImplO.I(keyboardActions)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i15 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                }
                if ((i4 & 100663296) != 0) {
                    if ((i6 & 262144) == 0) {
                        i11 = 67108864;
                    }
                    i15 |= i11;
                }
                i20 = i6 & 524288;
                if (i20 != 0) {
                    i15 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                }
                i21 = i6 & 1048576;
                if (i21 != 0) {
                    i22 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerImplO.I(mutableInteractionSource)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i5 | i23;
                } else {
                    i22 = i5;
                }
                if ((i5 & 48) != 0) {
                    if ((i6 & 2097152) == 0) {
                        i32 = 16;
                    } else {
                        i32 = 16;
                    }
                    i22 |= i32;
                }
                if ((i5 & 384) != 0) {
                    i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                }
                i24 = i22;
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ10 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ10.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD10 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal10 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB10 = dynamicProvidableCompositionLocal10.b(null);
                    final MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue12 = textFieldValue2;
                    final Function1 function113 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB10, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function114 = function2;
                                Modifier modifierJ = modifier;
                                if (function114 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ11 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ11.getF()).a);
                                final Function2 function115 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue13 = textFieldValue12;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource14;
                                final boolean z11 = z3;
                                final Function2 function116 = function2;
                                final Function2 function117 = function3;
                                final Function2 function118 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue13, function113, modifierA, z9, z6, textStyleD10, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource15, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue13.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource15;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource16, z13, function116, function117, function118, function20, null, null, function115, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource16, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource14;
                } else {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ11 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ11.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD11 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal11 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB11 = dynamicProvidableCompositionLocal11.b(null);
                    final MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue13 = textFieldValue2;
                    final Function1 function114 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB11, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function115 = function2;
                                Modifier modifierJ = modifier;
                                if (function115 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ12 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ12.getF()).a);
                                final Function2 function116 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue14 = textFieldValue13;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource15;
                                final boolean z11 = z3;
                                final Function2 function117 = function2;
                                final Function2 function118 = function3;
                                final Function2 function119 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue14, function114, modifierA, z9, z6, textStyleD11, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource16, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue14.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource16;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource17, z13, function117, function118, function119, function20, null, null, function116, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource17, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource15;
                }
                z7 = z5;
                z8 = z6;
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i3 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i4);
                            int iA3 = RecomposeScopeImplKt.a(i5);
                            int i39 = i6;
                            OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 100663296;
            i13 = i6 & 512;
            if (i13 != 0) {
                if ((i3 & 805306368) == 0) {
                    if (composerImplO.k(function5)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i7 |= i14;
                }
                if ((i6 & 1024) != 0) {
                    i15 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerImplO.k(null)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i4 | i16;
                } else {
                    i15 = i4;
                }
                if ((i6 & 2048) != 0) {
                    i15 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerImplO.k(null)) {
                        i17 = 32;
                    } else {
                        i17 = 16;
                    }
                    i15 |= i17;
                }
                if ((i4 & 384) != 0) {
                    if (composerImplO.k(function6)) {
                        i33 = 256;
                    } else {
                        i33 = 128;
                    }
                    i15 |= i33;
                }
                if ((i4 & 3072) == 0) {
                    i15 |= composerImplO.c(z3) ? 2048 : 1024;
                }
                if ((i4 & 24576) != 0) {
                    i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                }
                if ((i4 & 196608) == 0) {
                    i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                }
                i18 = i6 & 65536;
                if (i18 != 0) {
                    i15 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerImplO.I(keyboardActions)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i15 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                }
                if ((i4 & 100663296) != 0) {
                    if ((i6 & 262144) == 0) {
                        i11 = 67108864;
                    }
                    i15 |= i11;
                }
                i20 = i6 & 524288;
                if (i20 != 0) {
                    i15 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                }
                i21 = i6 & 1048576;
                if (i21 != 0) {
                    i22 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerImplO.I(mutableInteractionSource)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i5 | i23;
                } else {
                    i22 = i5;
                }
                if ((i5 & 48) != 0) {
                    if ((i6 & 2097152) == 0) {
                        i32 = 16;
                    } else {
                        i32 = 16;
                    }
                    i22 |= i32;
                }
                if ((i5 & 384) != 0) {
                    i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                }
                i24 = i22;
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ12 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ12.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD12 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal12 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB12 = dynamicProvidableCompositionLocal12.b(null);
                    final MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue14 = textFieldValue2;
                    final Function1 function115 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB12, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function116 = function2;
                                Modifier modifierJ = modifier;
                                if (function116 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ13 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ13.getF()).a);
                                final Function2 function117 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue15 = textFieldValue14;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource16;
                                final boolean z11 = z3;
                                final Function2 function118 = function2;
                                final Function2 function119 = function3;
                                final Function2 function1110 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue15, function115, modifierA, z9, z6, textStyleD12, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource17, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue15.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource17;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource18, z13, function118, function119, function1110, function20, null, null, function117, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource18, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource16;
                } else {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ13 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ13.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD13 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal13 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB13 = dynamicProvidableCompositionLocal13.b(null);
                    final MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue15 = textFieldValue2;
                    final Function1 function116 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB13, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function117 = function2;
                                Modifier modifierJ = modifier;
                                if (function117 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ14 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ14.getF()).a);
                                final Function2 function118 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue16 = textFieldValue15;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource17;
                                final boolean z11 = z3;
                                final Function2 function119 = function2;
                                final Function2 function1110 = function3;
                                final Function2 function1111 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue16, function116, modifierA, z9, z6, textStyleD13, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource18, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue16.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource19 = mutableInteractionSource18;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource19, z13, function119, function1110, function1111, function20, null, null, function118, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource19, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource17;
                }
                z7 = z5;
                z8 = z6;
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i3 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i4);
                            int iA3 = RecomposeScopeImplKt.a(i5);
                            int i39 = i6;
                            OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 805306368;
            if ((i6 & 1024) != 0) {
                i15 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerImplO.k(null)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i4 | i16;
            } else {
                i15 = i4;
            }
            if ((i6 & 2048) != 0) {
                i15 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerImplO.k(null)) {
                    i17 = 32;
                } else {
                    i17 = 16;
                }
                i15 |= i17;
            }
            if ((i4 & 384) != 0) {
                if (composerImplO.k(function6)) {
                    i33 = 256;
                } else {
                    i33 = 128;
                }
                i15 |= i33;
            }
            if ((i4 & 3072) == 0) {
                i15 |= composerImplO.c(z3) ? 2048 : 1024;
            }
            if ((i4 & 24576) != 0) {
                i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
            }
            if ((i4 & 196608) == 0) {
                i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
            }
            i18 = i6 & 65536;
            if (i18 != 0) {
                i15 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerImplO.I(keyboardActions)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i15 |= i19;
            }
            if ((i4 & 12582912) == 0) {
                i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
            }
            if ((i4 & 100663296) != 0) {
                if ((i6 & 262144) == 0) {
                    i11 = 67108864;
                }
                i15 |= i11;
            }
            i20 = i6 & 524288;
            if (i20 != 0) {
                i15 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
            }
            i21 = i6 & 1048576;
            if (i21 != 0) {
                i22 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (composerImplO.I(mutableInteractionSource)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i5 | i23;
            } else {
                i22 = i5;
            }
            if ((i5 & 48) != 0) {
                if ((i6 & 2097152) == 0) {
                    i32 = 16;
                } else {
                    i32 = 16;
                }
                i22 |= i32;
            }
            if ((i5 & 384) != 0) {
                i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
            }
            i24 = i22;
            if ((i7 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                } else {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                }
                composerImplO.U();
                i29 = i27;
                composerImplO.e(1663544788);
                jB = textStyle3.b();
                if (jB != Color.g) {
                    j = jB;
                } else {
                    textFieldColors.getClass();
                    composerImplO.e(68412911);
                    mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                    if (z5) {
                        ((Boolean) mutableStateA.getF()).getClass();
                    }
                    MutableState mutableStateJ14 = SnapshotStateKt.j(new Color(0L), composerImplO);
                    composerImplO.G();
                    j = ((Color) mutableStateJ14.getF()).a;
                }
                composerImplO.T(false);
                final TextStyle textStyleD14 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal14 = TextSelectionColorsKt.a;
                textFieldColors.getClass();
                composerImplO.e(997785083);
                composerImplO.G();
                ProvidedValue providedValueB14 = dynamicProvidableCompositionLocal14.b(null);
                final MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource3;
                final TextFieldValue textFieldValue16 = textFieldValue2;
                final Function1 function117 = function7;
                composerImpl = composerImplO;
                CompositionLocalKt.a(providedValueB14, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                    /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object i(Object obj) {
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Function2 function118 = function2;
                            Modifier modifierJ = modifier;
                            if (function118 != null) {
                                modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            }
                            Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                            composer2.e(-1885422187);
                            MutableState mutableStateJ15 = SnapshotStateKt.j(new Color(0L), composer2);
                            composer2.G();
                            SolidColor solidColor = new SolidColor(((Color) mutableStateJ15.getF()).a);
                            final Function2 function119 = function6;
                            final Shape shape4 = shape2;
                            final TextFieldValue textFieldValue17 = textFieldValue16;
                            final boolean z9 = z5;
                            final boolean z10 = z4;
                            final VisualTransformation visualTransformation2 = visualTransformation;
                            final MutableInteractionSource mutableInteractionSource19 = mutableInteractionSource18;
                            final boolean z11 = z3;
                            final Function2 function1110 = function2;
                            final Function2 function1111 = function3;
                            final Function2 function1112 = function11;
                            final Function2 function20 = function10;
                            final TextFieldColors textFieldColors2 = textFieldColors;
                            BasicTextFieldKt.a(textFieldValue17, function117, modifierA, z9, z6, textStyleD14, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource19, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    Function2 function21 = (Function2) obj3;
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue = ((Number) obj5).intValue();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= composer3.k(function21) ? 4 : 2;
                                    }
                                    if ((iIntValue & 19) == 18 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        String str = textFieldValue17.a.f;
                                        final Shape shape5 = shape4;
                                        final boolean z12 = z9;
                                        final boolean z13 = z11;
                                        final MutableInteractionSource mutableInteractionSource110 = mutableInteractionSource19;
                                        final TextFieldColors textFieldColors3 = textFieldColors2;
                                        OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource110, z13, function1110, function1111, function1112, function20, null, null, function119, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj6, Object obj7) {
                                                Composer composer4 = (Composer) obj6;
                                                if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                    composer4.v();
                                                } else {
                                                    OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource110, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                }
                                                return Unit.a;
                                            }
                                        }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 0, 196608, 4096);
                        }
                        return Unit.a;
                    }
                }), composerImpl, 48);
                keyboardActions4 = keyboardActions3;
                i30 = i28;
                function12 = function11;
                function13 = function10;
                shape3 = shape2;
                textStyle4 = textStyle3;
                i31 = i26;
                mutableInteractionSource4 = mutableInteractionSource18;
            } else {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                } else {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                }
                composerImplO.U();
                i29 = i27;
                composerImplO.e(1663544788);
                jB = textStyle3.b();
                if (jB != Color.g) {
                    j = jB;
                } else {
                    textFieldColors.getClass();
                    composerImplO.e(68412911);
                    mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                    if (z5) {
                        ((Boolean) mutableStateA.getF()).getClass();
                    }
                    MutableState mutableStateJ15 = SnapshotStateKt.j(new Color(0L), composerImplO);
                    composerImplO.G();
                    j = ((Color) mutableStateJ15.getF()).a;
                }
                composerImplO.T(false);
                final TextStyle textStyleD15 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal15 = TextSelectionColorsKt.a;
                textFieldColors.getClass();
                composerImplO.e(997785083);
                composerImplO.G();
                ProvidedValue providedValueB15 = dynamicProvidableCompositionLocal15.b(null);
                final MutableInteractionSource mutableInteractionSource19 = mutableInteractionSource3;
                final TextFieldValue textFieldValue17 = textFieldValue2;
                final Function1 function118 = function7;
                composerImpl = composerImplO;
                CompositionLocalKt.a(providedValueB15, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                    /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object i(Object obj) {
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Function2 function119 = function2;
                            Modifier modifierJ = modifier;
                            if (function119 != null) {
                                modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            }
                            Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                            composer2.e(-1885422187);
                            MutableState mutableStateJ16 = SnapshotStateKt.j(new Color(0L), composer2);
                            composer2.G();
                            SolidColor solidColor = new SolidColor(((Color) mutableStateJ16.getF()).a);
                            final Function2 function1110 = function6;
                            final Shape shape4 = shape2;
                            final TextFieldValue textFieldValue18 = textFieldValue17;
                            final boolean z9 = z5;
                            final boolean z10 = z4;
                            final VisualTransformation visualTransformation2 = visualTransformation;
                            final MutableInteractionSource mutableInteractionSource110 = mutableInteractionSource19;
                            final boolean z11 = z3;
                            final Function2 function1111 = function2;
                            final Function2 function1112 = function3;
                            final Function2 function1113 = function11;
                            final Function2 function20 = function10;
                            final TextFieldColors textFieldColors2 = textFieldColors;
                            BasicTextFieldKt.a(textFieldValue18, function118, modifierA, z9, z6, textStyleD15, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource110, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    Function2 function21 = (Function2) obj3;
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue = ((Number) obj5).intValue();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= composer3.k(function21) ? 4 : 2;
                                    }
                                    if ((iIntValue & 19) == 18 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        String str = textFieldValue18.a.f;
                                        final Shape shape5 = shape4;
                                        final boolean z12 = z9;
                                        final boolean z13 = z11;
                                        final MutableInteractionSource mutableInteractionSource111 = mutableInteractionSource110;
                                        final TextFieldColors textFieldColors3 = textFieldColors2;
                                        OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource111, z13, function1111, function1112, function1113, function20, null, null, function1110, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj6, Object obj7) {
                                                Composer composer4 = (Composer) obj6;
                                                if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                    composer4.v();
                                                } else {
                                                    OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource111, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                }
                                                return Unit.a;
                                            }
                                        }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 0, 196608, 4096);
                        }
                        return Unit.a;
                    }
                }), composerImpl, 48);
                keyboardActions4 = keyboardActions3;
                i30 = i28;
                function12 = function11;
                function13 = function10;
                shape3 = shape2;
                textStyle4 = textStyle3;
                i31 = i26;
                mutableInteractionSource4 = mutableInteractionSource19;
            }
            z7 = z5;
            z8 = z6;
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i3 | 1);
                        int iA2 = RecomposeScopeImplKt.a(i4);
                        int iA3 = RecomposeScopeImplKt.a(i5);
                        int i39 = i6;
                        OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 3072;
        z5 = z;
        i8 = i6 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                z6 = z2;
                if (composerImplO.c(z6)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i7 |= i9;
            }
            if ((i3 & 196608) == 0) {
                textStyle2 = textStyle;
                if ((i6 & 32) == 0) {
                    i36 = 65536;
                } else {
                    i36 = 65536;
                }
                i7 |= i36;
            } else {
                textStyle2 = textStyle;
            }
            if ((i3 & 1572864) == 0) {
                if (composerImplO.k(function2)) {
                    i35 = 1048576;
                } else {
                    i35 = 524288;
                }
                i7 |= i35;
            }
            if ((i3 & 12582912) == 0) {
                if (composerImplO.k(function3)) {
                    i34 = 8388608;
                } else {
                    i34 = 4194304;
                }
                i7 |= i34;
            }
            i10 = i6 & 256;
            i11 = 33554432;
            if (i10 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerImplO.k(function4)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 512;
                if (i13 != 0) {
                    if ((i3 & 805306368) == 0) {
                        if (composerImplO.k(function5)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i7 |= i14;
                    }
                    if ((i6 & 1024) != 0) {
                        i15 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerImplO.k(null)) {
                            i16 = 4;
                        } else {
                            i16 = 2;
                        }
                        i15 = i4 | i16;
                    } else {
                        i15 = i4;
                    }
                    if ((i6 & 2048) != 0) {
                        i15 |= 48;
                    } else if ((i4 & 48) == 0) {
                        if (composerImplO.k(null)) {
                            i17 = 32;
                        } else {
                            i17 = 16;
                        }
                        i15 |= i17;
                    }
                    if ((i4 & 384) != 0) {
                        if (composerImplO.k(function6)) {
                            i33 = 256;
                        } else {
                            i33 = 128;
                        }
                        i15 |= i33;
                    }
                    if ((i4 & 3072) == 0) {
                        i15 |= composerImplO.c(z3) ? 2048 : 1024;
                    }
                    if ((i4 & 24576) != 0) {
                        i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                    }
                    if ((i4 & 196608) == 0) {
                        i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                    }
                    i18 = i6 & 65536;
                    if (i18 != 0) {
                        i15 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerImplO.I(keyboardActions)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i15 |= i19;
                    }
                    if ((i4 & 12582912) == 0) {
                        i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                    }
                    if ((i4 & 100663296) != 0) {
                        if ((i6 & 262144) == 0) {
                            i11 = 67108864;
                        }
                        i15 |= i11;
                    }
                    i20 = i6 & 524288;
                    if (i20 != 0) {
                        i15 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                    }
                    i21 = i6 & 1048576;
                    if (i21 != 0) {
                        i22 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if (composerImplO.I(mutableInteractionSource)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i5 | i23;
                    } else {
                        i22 = i5;
                    }
                    if ((i5 & 48) != 0) {
                        if ((i6 & 2097152) == 0) {
                            i32 = 16;
                        } else {
                            i32 = 16;
                        }
                        i22 |= i32;
                    }
                    if ((i5 & 384) != 0) {
                        i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                    }
                    i24 = i22;
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i3 & 1) != 0) {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        } else {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        }
                        composerImplO.U();
                        i29 = i27;
                        composerImplO.e(1663544788);
                        jB = textStyle3.b();
                        if (jB != Color.g) {
                            j = jB;
                        } else {
                            textFieldColors.getClass();
                            composerImplO.e(68412911);
                            mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                            if (z5) {
                                ((Boolean) mutableStateA.getF()).getClass();
                            }
                            MutableState mutableStateJ16 = SnapshotStateKt.j(new Color(0L), composerImplO);
                            composerImplO.G();
                            j = ((Color) mutableStateJ16.getF()).a;
                        }
                        composerImplO.T(false);
                        final TextStyle textStyleD16 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal16 = TextSelectionColorsKt.a;
                        textFieldColors.getClass();
                        composerImplO.e(997785083);
                        composerImplO.G();
                        ProvidedValue providedValueB16 = dynamicProvidableCompositionLocal16.b(null);
                        final MutableInteractionSource mutableInteractionSource110 = mutableInteractionSource3;
                        final TextFieldValue textFieldValue18 = textFieldValue2;
                        final Function1 function119 = function7;
                        composerImpl = composerImplO;
                        CompositionLocalKt.a(providedValueB16, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                            /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                public static final AnonymousClass1 g = new AnonymousClass1(1);

                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Composer composer2 = (Composer) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    Function2 function1110 = function2;
                                    Modifier modifierJ = modifier;
                                    if (function1110 != null) {
                                        modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                    }
                                    Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                    composer2.e(-1885422187);
                                    MutableState mutableStateJ17 = SnapshotStateKt.j(new Color(0L), composer2);
                                    composer2.G();
                                    SolidColor solidColor = new SolidColor(((Color) mutableStateJ17.getF()).a);
                                    final Function2 function1111 = function6;
                                    final Shape shape4 = shape2;
                                    final TextFieldValue textFieldValue19 = textFieldValue18;
                                    final boolean z9 = z5;
                                    final boolean z10 = z4;
                                    final VisualTransformation visualTransformation2 = visualTransformation;
                                    final MutableInteractionSource mutableInteractionSource111 = mutableInteractionSource110;
                                    final boolean z11 = z3;
                                    final Function2 function1112 = function2;
                                    final Function2 function1113 = function3;
                                    final Function2 function1114 = function11;
                                    final Function2 function20 = function10;
                                    final TextFieldColors textFieldColors2 = textFieldColors;
                                    BasicTextFieldKt.a(textFieldValue19, function119, modifierA, z9, z6, textStyleD16, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource111, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj3, Object obj4, Object obj5) {
                                            Function2 function21 = (Function2) obj3;
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Number) obj5).intValue();
                                            if ((iIntValue & 6) == 0) {
                                                iIntValue |= composer3.k(function21) ? 4 : 2;
                                            }
                                            if ((iIntValue & 19) == 18 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                String str = textFieldValue19.a.f;
                                                final Shape shape5 = shape4;
                                                final boolean z12 = z9;
                                                final boolean z13 = z11;
                                                final MutableInteractionSource mutableInteractionSource112 = mutableInteractionSource111;
                                                final TextFieldColors textFieldColors3 = textFieldColors2;
                                                OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource112, z13, function1112, function1113, function1114, function20, null, null, function1111, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj6, Object obj7) {
                                                        Composer composer4 = (Composer) obj6;
                                                        if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                            composer4.v();
                                                        } else {
                                                            OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource112, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer2, 0, 196608, 4096);
                                }
                                return Unit.a;
                            }
                        }), composerImpl, 48);
                        keyboardActions4 = keyboardActions3;
                        i30 = i28;
                        function12 = function11;
                        function13 = function10;
                        shape3 = shape2;
                        textStyle4 = textStyle3;
                        i31 = i26;
                        mutableInteractionSource4 = mutableInteractionSource110;
                    } else {
                        composerImplO.n0();
                        if ((i3 & 1) != 0) {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        } else {
                            if (i37 != 0) {
                                z5 = true;
                            }
                            if (i8 != 0) {
                                z6 = false;
                            }
                            if ((i6 & 32) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                                i7 &= -458753;
                            }
                            if (i10 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            if (i13 != 0) {
                                function9 = null;
                            } else {
                                function9 = function5;
                            }
                            if (i18 != 0) {
                                keyboardActions2 = KeyboardActions.g;
                            } else {
                                keyboardActions2 = keyboardActions;
                            }
                            if ((i6 & 262144) != 0) {
                                if (z4) {
                                    i25 = 1;
                                } else {
                                    i25 = Integer.MAX_VALUE;
                                }
                                i15 &= -234881025;
                            } else {
                                i25 = i;
                            }
                            if (i20 == 0) {
                            }
                            if (i21 != 0) {
                                composerImplO.e(1663544507);
                                objF = composerImplO.f();
                                if (objF == Composer.Companion.a) {
                                    objF = InteractionSourceKt.a();
                                    composerImplO.C(objF);
                                }
                                mutableInteractionSource2 = (MutableInteractionSource) objF;
                                composerImplO.T(false);
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i6 & 2097152) != 0) {
                                composerImplO.e(-1066756961);
                                shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                                composerImplO.G();
                                i24 &= -113;
                            } else {
                                shapeA = shape;
                            }
                            i26 = i38;
                            shape2 = shapeA;
                            i27 = i24;
                            i28 = i25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textStyle3 = textStyle2;
                            function10 = function9;
                            keyboardActions3 = keyboardActions2;
                            function11 = function8;
                        }
                        composerImplO.U();
                        i29 = i27;
                        composerImplO.e(1663544788);
                        jB = textStyle3.b();
                        if (jB != Color.g) {
                            j = jB;
                        } else {
                            textFieldColors.getClass();
                            composerImplO.e(68412911);
                            mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                            if (z5) {
                                ((Boolean) mutableStateA.getF()).getClass();
                            }
                            MutableState mutableStateJ17 = SnapshotStateKt.j(new Color(0L), composerImplO);
                            composerImplO.G();
                            j = ((Color) mutableStateJ17.getF()).a;
                        }
                        composerImplO.T(false);
                        final TextStyle textStyleD17 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal17 = TextSelectionColorsKt.a;
                        textFieldColors.getClass();
                        composerImplO.e(997785083);
                        composerImplO.G();
                        ProvidedValue providedValueB17 = dynamicProvidableCompositionLocal17.b(null);
                        final MutableInteractionSource mutableInteractionSource111 = mutableInteractionSource3;
                        final TextFieldValue textFieldValue19 = textFieldValue2;
                        final Function1 function1110 = function7;
                        composerImpl = composerImplO;
                        CompositionLocalKt.a(providedValueB17, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                            /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                public static final AnonymousClass1 g = new AnonymousClass1(1);

                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Composer composer2 = (Composer) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    Function2 function1111 = function2;
                                    Modifier modifierJ = modifier;
                                    if (function1111 != null) {
                                        modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                    }
                                    Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                    composer2.e(-1885422187);
                                    MutableState mutableStateJ18 = SnapshotStateKt.j(new Color(0L), composer2);
                                    composer2.G();
                                    SolidColor solidColor = new SolidColor(((Color) mutableStateJ18.getF()).a);
                                    final Function2 function1112 = function6;
                                    final Shape shape4 = shape2;
                                    final TextFieldValue textFieldValue110 = textFieldValue19;
                                    final boolean z9 = z5;
                                    final boolean z10 = z4;
                                    final VisualTransformation visualTransformation2 = visualTransformation;
                                    final MutableInteractionSource mutableInteractionSource112 = mutableInteractionSource111;
                                    final boolean z11 = z3;
                                    final Function2 function1113 = function2;
                                    final Function2 function1114 = function3;
                                    final Function2 function1115 = function11;
                                    final Function2 function20 = function10;
                                    final TextFieldColors textFieldColors2 = textFieldColors;
                                    BasicTextFieldKt.a(textFieldValue110, function1110, modifierA, z9, z6, textStyleD17, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource112, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj3, Object obj4, Object obj5) {
                                            Function2 function21 = (Function2) obj3;
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Number) obj5).intValue();
                                            if ((iIntValue & 6) == 0) {
                                                iIntValue |= composer3.k(function21) ? 4 : 2;
                                            }
                                            if ((iIntValue & 19) == 18 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                String str = textFieldValue110.a.f;
                                                final Shape shape5 = shape4;
                                                final boolean z12 = z9;
                                                final boolean z13 = z11;
                                                final MutableInteractionSource mutableInteractionSource113 = mutableInteractionSource112;
                                                final TextFieldColors textFieldColors3 = textFieldColors2;
                                                OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource113, z13, function1113, function1114, function1115, function20, null, null, function1112, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj6, Object obj7) {
                                                        Composer composer4 = (Composer) obj6;
                                                        if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                            composer4.v();
                                                        } else {
                                                            OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource113, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer2, 0, 196608, 4096);
                                }
                                return Unit.a;
                            }
                        }), composerImpl, 48);
                        keyboardActions4 = keyboardActions3;
                        i30 = i28;
                        function12 = function11;
                        function13 = function10;
                        shape3 = shape2;
                        textStyle4 = textStyle3;
                        i31 = i26;
                        mutableInteractionSource4 = mutableInteractionSource111;
                    }
                    z7 = z5;
                    z8 = z6;
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i3 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i4);
                                int iA3 = RecomposeScopeImplKt.a(i5);
                                int i39 = i6;
                                OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                                return Unit.a;
                            }
                        };
                    }
                }
                i7 |= 805306368;
                if ((i6 & 1024) != 0) {
                    i15 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerImplO.k(null)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i4 | i16;
                } else {
                    i15 = i4;
                }
                if ((i6 & 2048) != 0) {
                    i15 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerImplO.k(null)) {
                        i17 = 32;
                    } else {
                        i17 = 16;
                    }
                    i15 |= i17;
                }
                if ((i4 & 384) != 0) {
                    if (composerImplO.k(function6)) {
                        i33 = 256;
                    } else {
                        i33 = 128;
                    }
                    i15 |= i33;
                }
                if ((i4 & 3072) == 0) {
                    i15 |= composerImplO.c(z3) ? 2048 : 1024;
                }
                if ((i4 & 24576) != 0) {
                    i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                }
                if ((i4 & 196608) == 0) {
                    i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                }
                i18 = i6 & 65536;
                if (i18 != 0) {
                    i15 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerImplO.I(keyboardActions)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i15 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                }
                if ((i4 & 100663296) != 0) {
                    if ((i6 & 262144) == 0) {
                        i11 = 67108864;
                    }
                    i15 |= i11;
                }
                i20 = i6 & 524288;
                if (i20 != 0) {
                    i15 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                }
                i21 = i6 & 1048576;
                if (i21 != 0) {
                    i22 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerImplO.I(mutableInteractionSource)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i5 | i23;
                } else {
                    i22 = i5;
                }
                if ((i5 & 48) != 0) {
                    if ((i6 & 2097152) == 0) {
                        i32 = 16;
                    } else {
                        i32 = 16;
                    }
                    i22 |= i32;
                }
                if ((i5 & 384) != 0) {
                    i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                }
                i24 = i22;
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ18 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ18.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD18 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal18 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB18 = dynamicProvidableCompositionLocal18.b(null);
                    final MutableInteractionSource mutableInteractionSource112 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue110 = textFieldValue2;
                    final Function1 function1111 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB18, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function1112 = function2;
                                Modifier modifierJ = modifier;
                                if (function1112 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ19 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ19.getF()).a);
                                final Function2 function1113 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue111 = textFieldValue110;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource113 = mutableInteractionSource112;
                                final boolean z11 = z3;
                                final Function2 function1114 = function2;
                                final Function2 function1115 = function3;
                                final Function2 function1116 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue111, function1111, modifierA, z9, z6, textStyleD18, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource113, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue111.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource114 = mutableInteractionSource113;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource114, z13, function1114, function1115, function1116, function20, null, null, function1113, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource114, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource112;
                } else {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ19 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ19.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD19 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal19 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB19 = dynamicProvidableCompositionLocal19.b(null);
                    final MutableInteractionSource mutableInteractionSource113 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue111 = textFieldValue2;
                    final Function1 function1112 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB19, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function1113 = function2;
                                Modifier modifierJ = modifier;
                                if (function1113 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ110 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ110.getF()).a);
                                final Function2 function1114 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue112 = textFieldValue111;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource114 = mutableInteractionSource113;
                                final boolean z11 = z3;
                                final Function2 function1115 = function2;
                                final Function2 function1116 = function3;
                                final Function2 function1117 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue112, function1112, modifierA, z9, z6, textStyleD19, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource114, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue112.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource115 = mutableInteractionSource114;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource115, z13, function1115, function1116, function1117, function20, null, null, function1114, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource115, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource113;
                }
                z7 = z5;
                z8 = z6;
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i3 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i4);
                            int iA3 = RecomposeScopeImplKt.a(i5);
                            int i39 = i6;
                            OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 100663296;
            i13 = i6 & 512;
            if (i13 != 0) {
                if ((i3 & 805306368) == 0) {
                    if (composerImplO.k(function5)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i7 |= i14;
                }
                if ((i6 & 1024) != 0) {
                    i15 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerImplO.k(null)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i4 | i16;
                } else {
                    i15 = i4;
                }
                if ((i6 & 2048) != 0) {
                    i15 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerImplO.k(null)) {
                        i17 = 32;
                    } else {
                        i17 = 16;
                    }
                    i15 |= i17;
                }
                if ((i4 & 384) != 0) {
                    if (composerImplO.k(function6)) {
                        i33 = 256;
                    } else {
                        i33 = 128;
                    }
                    i15 |= i33;
                }
                if ((i4 & 3072) == 0) {
                    i15 |= composerImplO.c(z3) ? 2048 : 1024;
                }
                if ((i4 & 24576) != 0) {
                    i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                }
                if ((i4 & 196608) == 0) {
                    i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                }
                i18 = i6 & 65536;
                if (i18 != 0) {
                    i15 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerImplO.I(keyboardActions)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i15 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                }
                if ((i4 & 100663296) != 0) {
                    if ((i6 & 262144) == 0) {
                        i11 = 67108864;
                    }
                    i15 |= i11;
                }
                i20 = i6 & 524288;
                if (i20 != 0) {
                    i15 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                }
                i21 = i6 & 1048576;
                if (i21 != 0) {
                    i22 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerImplO.I(mutableInteractionSource)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i5 | i23;
                } else {
                    i22 = i5;
                }
                if ((i5 & 48) != 0) {
                    if ((i6 & 2097152) == 0) {
                        i32 = 16;
                    } else {
                        i32 = 16;
                    }
                    i22 |= i32;
                }
                if ((i5 & 384) != 0) {
                    i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                }
                i24 = i22;
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ110 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ110.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD110 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal110 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB110 = dynamicProvidableCompositionLocal110.b(null);
                    final MutableInteractionSource mutableInteractionSource114 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue112 = textFieldValue2;
                    final Function1 function1113 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB110, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function1114 = function2;
                                Modifier modifierJ = modifier;
                                if (function1114 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ111 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ111.getF()).a);
                                final Function2 function1115 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue113 = textFieldValue112;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource115 = mutableInteractionSource114;
                                final boolean z11 = z3;
                                final Function2 function1116 = function2;
                                final Function2 function1117 = function3;
                                final Function2 function1118 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue113, function1113, modifierA, z9, z6, textStyleD110, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource115, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue113.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource116 = mutableInteractionSource115;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource116, z13, function1116, function1117, function1118, function20, null, null, function1115, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource116, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource114;
                } else {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ111 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ111.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD111 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal111 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB111 = dynamicProvidableCompositionLocal111.b(null);
                    final MutableInteractionSource mutableInteractionSource115 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue113 = textFieldValue2;
                    final Function1 function1114 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB111, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function1115 = function2;
                                Modifier modifierJ = modifier;
                                if (function1115 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ112 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ112.getF()).a);
                                final Function2 function1116 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue114 = textFieldValue113;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource116 = mutableInteractionSource115;
                                final boolean z11 = z3;
                                final Function2 function1117 = function2;
                                final Function2 function1118 = function3;
                                final Function2 function1119 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue114, function1114, modifierA, z9, z6, textStyleD111, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource116, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue114.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource117 = mutableInteractionSource116;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource117, z13, function1117, function1118, function1119, function20, null, null, function1116, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource117, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource115;
                }
                z7 = z5;
                z8 = z6;
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i3 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i4);
                            int iA3 = RecomposeScopeImplKt.a(i5);
                            int i39 = i6;
                            OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 805306368;
            if ((i6 & 1024) != 0) {
                i15 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerImplO.k(null)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i4 | i16;
            } else {
                i15 = i4;
            }
            if ((i6 & 2048) != 0) {
                i15 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerImplO.k(null)) {
                    i17 = 32;
                } else {
                    i17 = 16;
                }
                i15 |= i17;
            }
            if ((i4 & 384) != 0) {
                if (composerImplO.k(function6)) {
                    i33 = 256;
                } else {
                    i33 = 128;
                }
                i15 |= i33;
            }
            if ((i4 & 3072) == 0) {
                i15 |= composerImplO.c(z3) ? 2048 : 1024;
            }
            if ((i4 & 24576) != 0) {
                i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
            }
            if ((i4 & 196608) == 0) {
                i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
            }
            i18 = i6 & 65536;
            if (i18 != 0) {
                i15 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerImplO.I(keyboardActions)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i15 |= i19;
            }
            if ((i4 & 12582912) == 0) {
                i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
            }
            if ((i4 & 100663296) != 0) {
                if ((i6 & 262144) == 0) {
                    i11 = 67108864;
                }
                i15 |= i11;
            }
            i20 = i6 & 524288;
            if (i20 != 0) {
                i15 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
            }
            i21 = i6 & 1048576;
            if (i21 != 0) {
                i22 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (composerImplO.I(mutableInteractionSource)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i5 | i23;
            } else {
                i22 = i5;
            }
            if ((i5 & 48) != 0) {
                if ((i6 & 2097152) == 0) {
                    i32 = 16;
                } else {
                    i32 = 16;
                }
                i22 |= i32;
            }
            if ((i5 & 384) != 0) {
                i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
            }
            i24 = i22;
            if ((i7 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                } else {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                }
                composerImplO.U();
                i29 = i27;
                composerImplO.e(1663544788);
                jB = textStyle3.b();
                if (jB != Color.g) {
                    j = jB;
                } else {
                    textFieldColors.getClass();
                    composerImplO.e(68412911);
                    mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                    if (z5) {
                        ((Boolean) mutableStateA.getF()).getClass();
                    }
                    MutableState mutableStateJ112 = SnapshotStateKt.j(new Color(0L), composerImplO);
                    composerImplO.G();
                    j = ((Color) mutableStateJ112.getF()).a;
                }
                composerImplO.T(false);
                final TextStyle textStyleD112 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal112 = TextSelectionColorsKt.a;
                textFieldColors.getClass();
                composerImplO.e(997785083);
                composerImplO.G();
                ProvidedValue providedValueB112 = dynamicProvidableCompositionLocal112.b(null);
                final MutableInteractionSource mutableInteractionSource116 = mutableInteractionSource3;
                final TextFieldValue textFieldValue114 = textFieldValue2;
                final Function1 function1115 = function7;
                composerImpl = composerImplO;
                CompositionLocalKt.a(providedValueB112, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                    /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object i(Object obj) {
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Function2 function1116 = function2;
                            Modifier modifierJ = modifier;
                            if (function1116 != null) {
                                modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            }
                            Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                            composer2.e(-1885422187);
                            MutableState mutableStateJ113 = SnapshotStateKt.j(new Color(0L), composer2);
                            composer2.G();
                            SolidColor solidColor = new SolidColor(((Color) mutableStateJ113.getF()).a);
                            final Function2 function1117 = function6;
                            final Shape shape4 = shape2;
                            final TextFieldValue textFieldValue115 = textFieldValue114;
                            final boolean z9 = z5;
                            final boolean z10 = z4;
                            final VisualTransformation visualTransformation2 = visualTransformation;
                            final MutableInteractionSource mutableInteractionSource117 = mutableInteractionSource116;
                            final boolean z11 = z3;
                            final Function2 function1118 = function2;
                            final Function2 function1119 = function3;
                            final Function2 function11110 = function11;
                            final Function2 function20 = function10;
                            final TextFieldColors textFieldColors2 = textFieldColors;
                            BasicTextFieldKt.a(textFieldValue115, function1115, modifierA, z9, z6, textStyleD112, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource117, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    Function2 function21 = (Function2) obj3;
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue = ((Number) obj5).intValue();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= composer3.k(function21) ? 4 : 2;
                                    }
                                    if ((iIntValue & 19) == 18 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        String str = textFieldValue115.a.f;
                                        final Shape shape5 = shape4;
                                        final boolean z12 = z9;
                                        final boolean z13 = z11;
                                        final MutableInteractionSource mutableInteractionSource118 = mutableInteractionSource117;
                                        final TextFieldColors textFieldColors3 = textFieldColors2;
                                        OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource118, z13, function1118, function1119, function11110, function20, null, null, function1117, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj6, Object obj7) {
                                                Composer composer4 = (Composer) obj6;
                                                if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                    composer4.v();
                                                } else {
                                                    OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource118, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                }
                                                return Unit.a;
                                            }
                                        }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 0, 196608, 4096);
                        }
                        return Unit.a;
                    }
                }), composerImpl, 48);
                keyboardActions4 = keyboardActions3;
                i30 = i28;
                function12 = function11;
                function13 = function10;
                shape3 = shape2;
                textStyle4 = textStyle3;
                i31 = i26;
                mutableInteractionSource4 = mutableInteractionSource116;
            } else {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                } else {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                }
                composerImplO.U();
                i29 = i27;
                composerImplO.e(1663544788);
                jB = textStyle3.b();
                if (jB != Color.g) {
                    j = jB;
                } else {
                    textFieldColors.getClass();
                    composerImplO.e(68412911);
                    mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                    if (z5) {
                        ((Boolean) mutableStateA.getF()).getClass();
                    }
                    MutableState mutableStateJ113 = SnapshotStateKt.j(new Color(0L), composerImplO);
                    composerImplO.G();
                    j = ((Color) mutableStateJ113.getF()).a;
                }
                composerImplO.T(false);
                final TextStyle textStyleD113 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal113 = TextSelectionColorsKt.a;
                textFieldColors.getClass();
                composerImplO.e(997785083);
                composerImplO.G();
                ProvidedValue providedValueB113 = dynamicProvidableCompositionLocal113.b(null);
                final MutableInteractionSource mutableInteractionSource117 = mutableInteractionSource3;
                final TextFieldValue textFieldValue115 = textFieldValue2;
                final Function1 function1116 = function7;
                composerImpl = composerImplO;
                CompositionLocalKt.a(providedValueB113, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                    /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object i(Object obj) {
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Function2 function1117 = function2;
                            Modifier modifierJ = modifier;
                            if (function1117 != null) {
                                modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            }
                            Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                            composer2.e(-1885422187);
                            MutableState mutableStateJ114 = SnapshotStateKt.j(new Color(0L), composer2);
                            composer2.G();
                            SolidColor solidColor = new SolidColor(((Color) mutableStateJ114.getF()).a);
                            final Function2 function1118 = function6;
                            final Shape shape4 = shape2;
                            final TextFieldValue textFieldValue116 = textFieldValue115;
                            final boolean z9 = z5;
                            final boolean z10 = z4;
                            final VisualTransformation visualTransformation2 = visualTransformation;
                            final MutableInteractionSource mutableInteractionSource118 = mutableInteractionSource117;
                            final boolean z11 = z3;
                            final Function2 function1119 = function2;
                            final Function2 function11110 = function3;
                            final Function2 function11111 = function11;
                            final Function2 function20 = function10;
                            final TextFieldColors textFieldColors2 = textFieldColors;
                            BasicTextFieldKt.a(textFieldValue116, function1116, modifierA, z9, z6, textStyleD113, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource118, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    Function2 function21 = (Function2) obj3;
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue = ((Number) obj5).intValue();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= composer3.k(function21) ? 4 : 2;
                                    }
                                    if ((iIntValue & 19) == 18 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        String str = textFieldValue116.a.f;
                                        final Shape shape5 = shape4;
                                        final boolean z12 = z9;
                                        final boolean z13 = z11;
                                        final MutableInteractionSource mutableInteractionSource119 = mutableInteractionSource118;
                                        final TextFieldColors textFieldColors3 = textFieldColors2;
                                        OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource119, z13, function1119, function11110, function11111, function20, null, null, function1118, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj6, Object obj7) {
                                                Composer composer4 = (Composer) obj6;
                                                if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                    composer4.v();
                                                } else {
                                                    OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource119, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                }
                                                return Unit.a;
                                            }
                                        }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 0, 196608, 4096);
                        }
                        return Unit.a;
                    }
                }), composerImpl, 48);
                keyboardActions4 = keyboardActions3;
                i30 = i28;
                function12 = function11;
                function13 = function10;
                shape3 = shape2;
                textStyle4 = textStyle3;
                i31 = i26;
                mutableInteractionSource4 = mutableInteractionSource117;
            }
            z7 = z5;
            z8 = z6;
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i3 | 1);
                        int iA2 = RecomposeScopeImplKt.a(i4);
                        int iA3 = RecomposeScopeImplKt.a(i5);
                        int i39 = i6;
                        OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 24576;
        z6 = z2;
        if ((i3 & 196608) == 0) {
            textStyle2 = textStyle;
            if ((i6 & 32) == 0) {
                i36 = 65536;
            } else {
                i36 = 65536;
            }
            i7 |= i36;
        } else {
            textStyle2 = textStyle;
        }
        if ((i3 & 1572864) == 0) {
            if (composerImplO.k(function2)) {
                i35 = 1048576;
            } else {
                i35 = 524288;
            }
            i7 |= i35;
        }
        if ((i3 & 12582912) == 0) {
            if (composerImplO.k(function3)) {
                i34 = 8388608;
            } else {
                i34 = 4194304;
            }
            i7 |= i34;
        }
        i10 = i6 & 256;
        i11 = 33554432;
        if (i10 != 0) {
            if ((i3 & 100663296) == 0) {
                if (composerImplO.k(function4)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i7 |= i12;
            }
            i13 = i6 & 512;
            if (i13 != 0) {
                if ((i3 & 805306368) == 0) {
                    if (composerImplO.k(function5)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i7 |= i14;
                }
                if ((i6 & 1024) != 0) {
                    i15 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerImplO.k(null)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i4 | i16;
                } else {
                    i15 = i4;
                }
                if ((i6 & 2048) != 0) {
                    i15 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerImplO.k(null)) {
                        i17 = 32;
                    } else {
                        i17 = 16;
                    }
                    i15 |= i17;
                }
                if ((i4 & 384) != 0) {
                    if (composerImplO.k(function6)) {
                        i33 = 256;
                    } else {
                        i33 = 128;
                    }
                    i15 |= i33;
                }
                if ((i4 & 3072) == 0) {
                    i15 |= composerImplO.c(z3) ? 2048 : 1024;
                }
                if ((i4 & 24576) != 0) {
                    i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
                }
                if ((i4 & 196608) == 0) {
                    i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
                }
                i18 = i6 & 65536;
                if (i18 != 0) {
                    i15 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerImplO.I(keyboardActions)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i15 |= i19;
                }
                if ((i4 & 12582912) == 0) {
                    i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
                }
                if ((i4 & 100663296) != 0) {
                    if ((i6 & 262144) == 0) {
                        i11 = 67108864;
                    }
                    i15 |= i11;
                }
                i20 = i6 & 524288;
                if (i20 != 0) {
                    i15 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
                }
                i21 = i6 & 1048576;
                if (i21 != 0) {
                    i22 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerImplO.I(mutableInteractionSource)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i5 | i23;
                } else {
                    i22 = i5;
                }
                if ((i5 & 48) != 0) {
                    if ((i6 & 2097152) == 0) {
                        i32 = 16;
                    } else {
                        i32 = 16;
                    }
                    i22 |= i32;
                }
                if ((i5 & 384) != 0) {
                    i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
                }
                i24 = i22;
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ114 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ114.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD114 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal114 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB114 = dynamicProvidableCompositionLocal114.b(null);
                    final MutableInteractionSource mutableInteractionSource118 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue116 = textFieldValue2;
                    final Function1 function1117 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB114, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function1118 = function2;
                                Modifier modifierJ = modifier;
                                if (function1118 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ115 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ115.getF()).a);
                                final Function2 function1119 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue117 = textFieldValue116;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource119 = mutableInteractionSource118;
                                final boolean z11 = z3;
                                final Function2 function11110 = function2;
                                final Function2 function11111 = function3;
                                final Function2 function11112 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue117, function1117, modifierA, z9, z6, textStyleD114, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource119, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue117.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource1110 = mutableInteractionSource119;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource1110, z13, function11110, function11111, function11112, function20, null, null, function1119, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource1110, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource118;
                } else {
                    composerImplO.n0();
                    if ((i3 & 1) != 0) {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    } else {
                        if (i37 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = false;
                        }
                        if ((i6 & 32) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                            i7 &= -458753;
                        }
                        if (i10 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i13 != 0) {
                            function9 = null;
                        } else {
                            function9 = function5;
                        }
                        if (i18 != 0) {
                            keyboardActions2 = KeyboardActions.g;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        if ((i6 & 262144) != 0) {
                            if (z4) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i15 &= -234881025;
                        } else {
                            i25 = i;
                        }
                        if (i20 == 0) {
                        }
                        if (i21 != 0) {
                            composerImplO.e(1663544507);
                            objF = composerImplO.f();
                            if (objF == Composer.Companion.a) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i6 & 2097152) != 0) {
                            composerImplO.e(-1066756961);
                            shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                            composerImplO.G();
                            i24 &= -113;
                        } else {
                            shapeA = shape;
                        }
                        i26 = i38;
                        shape2 = shapeA;
                        i27 = i24;
                        i28 = i25;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        textStyle3 = textStyle2;
                        function10 = function9;
                        keyboardActions3 = keyboardActions2;
                        function11 = function8;
                    }
                    composerImplO.U();
                    i29 = i27;
                    composerImplO.e(1663544788);
                    jB = textStyle3.b();
                    if (jB != Color.g) {
                        j = jB;
                    } else {
                        textFieldColors.getClass();
                        composerImplO.e(68412911);
                        mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                        if (z5) {
                            ((Boolean) mutableStateA.getF()).getClass();
                        }
                        MutableState mutableStateJ115 = SnapshotStateKt.j(new Color(0L), composerImplO);
                        composerImplO.G();
                        j = ((Color) mutableStateJ115.getF()).a;
                    }
                    composerImplO.T(false);
                    final TextStyle textStyleD115 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal115 = TextSelectionColorsKt.a;
                    textFieldColors.getClass();
                    composerImplO.e(997785083);
                    composerImplO.G();
                    ProvidedValue providedValueB115 = dynamicProvidableCompositionLocal115.b(null);
                    final MutableInteractionSource mutableInteractionSource119 = mutableInteractionSource3;
                    final TextFieldValue textFieldValue117 = textFieldValue2;
                    final Function1 function1118 = function7;
                    composerImpl = composerImplO;
                    CompositionLocalKt.a(providedValueB115, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                        /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                            public static final AnonymousClass1 g = new AnonymousClass1(1);

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Function2 function1119 = function2;
                                Modifier modifierJ = modifier;
                                if (function1119 != null) {
                                    modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                }
                                Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                                composer2.e(-1885422187);
                                MutableState mutableStateJ116 = SnapshotStateKt.j(new Color(0L), composer2);
                                composer2.G();
                                SolidColor solidColor = new SolidColor(((Color) mutableStateJ116.getF()).a);
                                final Function2 function11110 = function6;
                                final Shape shape4 = shape2;
                                final TextFieldValue textFieldValue118 = textFieldValue117;
                                final boolean z9 = z5;
                                final boolean z10 = z4;
                                final VisualTransformation visualTransformation2 = visualTransformation;
                                final MutableInteractionSource mutableInteractionSource1110 = mutableInteractionSource119;
                                final boolean z11 = z3;
                                final Function2 function11111 = function2;
                                final Function2 function11112 = function3;
                                final Function2 function11113 = function11;
                                final Function2 function20 = function10;
                                final TextFieldColors textFieldColors2 = textFieldColors;
                                BasicTextFieldKt.a(textFieldValue118, function1118, modifierA, z9, z6, textStyleD115, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource1110, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj3, Object obj4, Object obj5) {
                                        Function2 function21 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue = ((Number) obj5).intValue();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= composer3.k(function21) ? 4 : 2;
                                        }
                                        if ((iIntValue & 19) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            String str = textFieldValue118.a.f;
                                            final Shape shape5 = shape4;
                                            final boolean z12 = z9;
                                            final boolean z13 = z11;
                                            final MutableInteractionSource mutableInteractionSource1111 = mutableInteractionSource1110;
                                            final TextFieldColors textFieldColors3 = textFieldColors2;
                                            OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource1111, z13, function11111, function11112, function11113, function20, null, null, function11110, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Composer composer4 = (Composer) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                        composer4.v();
                                                    } else {
                                                        OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource1111, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                    }
                                                    return Unit.a;
                                                }
                                            }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 0, 196608, 4096);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, 48);
                    keyboardActions4 = keyboardActions3;
                    i30 = i28;
                    function12 = function11;
                    function13 = function10;
                    shape3 = shape2;
                    textStyle4 = textStyle3;
                    i31 = i26;
                    mutableInteractionSource4 = mutableInteractionSource119;
                }
                z7 = z5;
                z8 = z6;
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i3 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i4);
                            int iA3 = RecomposeScopeImplKt.a(i5);
                            int i39 = i6;
                            OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 805306368;
            if ((i6 & 1024) != 0) {
                i15 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerImplO.k(null)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i4 | i16;
            } else {
                i15 = i4;
            }
            if ((i6 & 2048) != 0) {
                i15 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerImplO.k(null)) {
                    i17 = 32;
                } else {
                    i17 = 16;
                }
                i15 |= i17;
            }
            if ((i4 & 384) != 0) {
                if (composerImplO.k(function6)) {
                    i33 = 256;
                } else {
                    i33 = 128;
                }
                i15 |= i33;
            }
            if ((i4 & 3072) == 0) {
                i15 |= composerImplO.c(z3) ? 2048 : 1024;
            }
            if ((i4 & 24576) != 0) {
                i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
            }
            if ((i4 & 196608) == 0) {
                i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
            }
            i18 = i6 & 65536;
            if (i18 != 0) {
                i15 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerImplO.I(keyboardActions)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i15 |= i19;
            }
            if ((i4 & 12582912) == 0) {
                i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
            }
            if ((i4 & 100663296) != 0) {
                if ((i6 & 262144) == 0) {
                    i11 = 67108864;
                }
                i15 |= i11;
            }
            i20 = i6 & 524288;
            if (i20 != 0) {
                i15 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
            }
            i21 = i6 & 1048576;
            if (i21 != 0) {
                i22 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (composerImplO.I(mutableInteractionSource)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i5 | i23;
            } else {
                i22 = i5;
            }
            if ((i5 & 48) != 0) {
                if ((i6 & 2097152) == 0) {
                    i32 = 16;
                } else {
                    i32 = 16;
                }
                i22 |= i32;
            }
            if ((i5 & 384) != 0) {
                i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
            }
            i24 = i22;
            if ((i7 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                } else {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                }
                composerImplO.U();
                i29 = i27;
                composerImplO.e(1663544788);
                jB = textStyle3.b();
                if (jB != Color.g) {
                    j = jB;
                } else {
                    textFieldColors.getClass();
                    composerImplO.e(68412911);
                    mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                    if (z5) {
                        ((Boolean) mutableStateA.getF()).getClass();
                    }
                    MutableState mutableStateJ116 = SnapshotStateKt.j(new Color(0L), composerImplO);
                    composerImplO.G();
                    j = ((Color) mutableStateJ116.getF()).a;
                }
                composerImplO.T(false);
                final TextStyle textStyleD116 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal116 = TextSelectionColorsKt.a;
                textFieldColors.getClass();
                composerImplO.e(997785083);
                composerImplO.G();
                ProvidedValue providedValueB116 = dynamicProvidableCompositionLocal116.b(null);
                final MutableInteractionSource mutableInteractionSource1110 = mutableInteractionSource3;
                final TextFieldValue textFieldValue118 = textFieldValue2;
                final Function1 function1119 = function7;
                composerImpl = composerImplO;
                CompositionLocalKt.a(providedValueB116, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                    /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object i(Object obj) {
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Function2 function11110 = function2;
                            Modifier modifierJ = modifier;
                            if (function11110 != null) {
                                modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            }
                            Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                            composer2.e(-1885422187);
                            MutableState mutableStateJ117 = SnapshotStateKt.j(new Color(0L), composer2);
                            composer2.G();
                            SolidColor solidColor = new SolidColor(((Color) mutableStateJ117.getF()).a);
                            final Function2 function11111 = function6;
                            final Shape shape4 = shape2;
                            final TextFieldValue textFieldValue119 = textFieldValue118;
                            final boolean z9 = z5;
                            final boolean z10 = z4;
                            final VisualTransformation visualTransformation2 = visualTransformation;
                            final MutableInteractionSource mutableInteractionSource1111 = mutableInteractionSource1110;
                            final boolean z11 = z3;
                            final Function2 function11112 = function2;
                            final Function2 function11113 = function3;
                            final Function2 function11114 = function11;
                            final Function2 function20 = function10;
                            final TextFieldColors textFieldColors2 = textFieldColors;
                            BasicTextFieldKt.a(textFieldValue119, function1119, modifierA, z9, z6, textStyleD116, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource1111, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    Function2 function21 = (Function2) obj3;
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue = ((Number) obj5).intValue();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= composer3.k(function21) ? 4 : 2;
                                    }
                                    if ((iIntValue & 19) == 18 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        String str = textFieldValue119.a.f;
                                        final Shape shape5 = shape4;
                                        final boolean z12 = z9;
                                        final boolean z13 = z11;
                                        final MutableInteractionSource mutableInteractionSource1112 = mutableInteractionSource1111;
                                        final TextFieldColors textFieldColors3 = textFieldColors2;
                                        OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource1112, z13, function11112, function11113, function11114, function20, null, null, function11111, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj6, Object obj7) {
                                                Composer composer4 = (Composer) obj6;
                                                if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                    composer4.v();
                                                } else {
                                                    OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource1112, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                }
                                                return Unit.a;
                                            }
                                        }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 0, 196608, 4096);
                        }
                        return Unit.a;
                    }
                }), composerImpl, 48);
                keyboardActions4 = keyboardActions3;
                i30 = i28;
                function12 = function11;
                function13 = function10;
                shape3 = shape2;
                textStyle4 = textStyle3;
                i31 = i26;
                mutableInteractionSource4 = mutableInteractionSource1110;
            } else {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                } else {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                }
                composerImplO.U();
                i29 = i27;
                composerImplO.e(1663544788);
                jB = textStyle3.b();
                if (jB != Color.g) {
                    j = jB;
                } else {
                    textFieldColors.getClass();
                    composerImplO.e(68412911);
                    mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                    if (z5) {
                        ((Boolean) mutableStateA.getF()).getClass();
                    }
                    MutableState mutableStateJ117 = SnapshotStateKt.j(new Color(0L), composerImplO);
                    composerImplO.G();
                    j = ((Color) mutableStateJ117.getF()).a;
                }
                composerImplO.T(false);
                final TextStyle textStyleD117 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal117 = TextSelectionColorsKt.a;
                textFieldColors.getClass();
                composerImplO.e(997785083);
                composerImplO.G();
                ProvidedValue providedValueB117 = dynamicProvidableCompositionLocal117.b(null);
                final MutableInteractionSource mutableInteractionSource1111 = mutableInteractionSource3;
                final TextFieldValue textFieldValue119 = textFieldValue2;
                final Function1 function11110 = function7;
                composerImpl = composerImplO;
                CompositionLocalKt.a(providedValueB117, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                    /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object i(Object obj) {
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Function2 function11111 = function2;
                            Modifier modifierJ = modifier;
                            if (function11111 != null) {
                                modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            }
                            Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                            composer2.e(-1885422187);
                            MutableState mutableStateJ118 = SnapshotStateKt.j(new Color(0L), composer2);
                            composer2.G();
                            SolidColor solidColor = new SolidColor(((Color) mutableStateJ118.getF()).a);
                            final Function2 function11112 = function6;
                            final Shape shape4 = shape2;
                            final TextFieldValue textFieldValue1110 = textFieldValue119;
                            final boolean z9 = z5;
                            final boolean z10 = z4;
                            final VisualTransformation visualTransformation2 = visualTransformation;
                            final MutableInteractionSource mutableInteractionSource1112 = mutableInteractionSource1111;
                            final boolean z11 = z3;
                            final Function2 function11113 = function2;
                            final Function2 function11114 = function3;
                            final Function2 function11115 = function11;
                            final Function2 function20 = function10;
                            final TextFieldColors textFieldColors2 = textFieldColors;
                            BasicTextFieldKt.a(textFieldValue1110, function11110, modifierA, z9, z6, textStyleD117, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource1112, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    Function2 function21 = (Function2) obj3;
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue = ((Number) obj5).intValue();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= composer3.k(function21) ? 4 : 2;
                                    }
                                    if ((iIntValue & 19) == 18 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        String str = textFieldValue1110.a.f;
                                        final Shape shape5 = shape4;
                                        final boolean z12 = z9;
                                        final boolean z13 = z11;
                                        final MutableInteractionSource mutableInteractionSource1113 = mutableInteractionSource1112;
                                        final TextFieldColors textFieldColors3 = textFieldColors2;
                                        OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource1113, z13, function11113, function11114, function11115, function20, null, null, function11112, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj6, Object obj7) {
                                                Composer composer4 = (Composer) obj6;
                                                if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                    composer4.v();
                                                } else {
                                                    OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource1113, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                }
                                                return Unit.a;
                                            }
                                        }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 0, 196608, 4096);
                        }
                        return Unit.a;
                    }
                }), composerImpl, 48);
                keyboardActions4 = keyboardActions3;
                i30 = i28;
                function12 = function11;
                function13 = function10;
                shape3 = shape2;
                textStyle4 = textStyle3;
                i31 = i26;
                mutableInteractionSource4 = mutableInteractionSource1111;
            }
            z7 = z5;
            z8 = z6;
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i3 | 1);
                        int iA2 = RecomposeScopeImplKt.a(i4);
                        int iA3 = RecomposeScopeImplKt.a(i5);
                        int i39 = i6;
                        OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 100663296;
        i13 = i6 & 512;
        if (i13 != 0) {
            if ((i3 & 805306368) == 0) {
                if (composerImplO.k(function5)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i7 |= i14;
            }
            if ((i6 & 1024) != 0) {
                i15 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerImplO.k(null)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i4 | i16;
            } else {
                i15 = i4;
            }
            if ((i6 & 2048) != 0) {
                i15 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerImplO.k(null)) {
                    i17 = 32;
                } else {
                    i17 = 16;
                }
                i15 |= i17;
            }
            if ((i4 & 384) != 0) {
                if (composerImplO.k(function6)) {
                    i33 = 256;
                } else {
                    i33 = 128;
                }
                i15 |= i33;
            }
            if ((i4 & 3072) == 0) {
                i15 |= composerImplO.c(z3) ? 2048 : 1024;
            }
            if ((i4 & 24576) != 0) {
                i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
            }
            if ((i4 & 196608) == 0) {
                i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
            }
            i18 = i6 & 65536;
            if (i18 != 0) {
                i15 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerImplO.I(keyboardActions)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i15 |= i19;
            }
            if ((i4 & 12582912) == 0) {
                i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
            }
            if ((i4 & 100663296) != 0) {
                if ((i6 & 262144) == 0) {
                    i11 = 67108864;
                }
                i15 |= i11;
            }
            i20 = i6 & 524288;
            if (i20 != 0) {
                i15 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
            }
            i21 = i6 & 1048576;
            if (i21 != 0) {
                i22 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (composerImplO.I(mutableInteractionSource)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i5 | i23;
            } else {
                i22 = i5;
            }
            if ((i5 & 48) != 0) {
                if ((i6 & 2097152) == 0) {
                    i32 = 16;
                } else {
                    i32 = 16;
                }
                i22 |= i32;
            }
            if ((i5 & 384) != 0) {
                i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
            }
            i24 = i22;
            if ((i7 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                } else {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                }
                composerImplO.U();
                i29 = i27;
                composerImplO.e(1663544788);
                jB = textStyle3.b();
                if (jB != Color.g) {
                    j = jB;
                } else {
                    textFieldColors.getClass();
                    composerImplO.e(68412911);
                    mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                    if (z5) {
                        ((Boolean) mutableStateA.getF()).getClass();
                    }
                    MutableState mutableStateJ118 = SnapshotStateKt.j(new Color(0L), composerImplO);
                    composerImplO.G();
                    j = ((Color) mutableStateJ118.getF()).a;
                }
                composerImplO.T(false);
                final TextStyle textStyleD118 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal118 = TextSelectionColorsKt.a;
                textFieldColors.getClass();
                composerImplO.e(997785083);
                composerImplO.G();
                ProvidedValue providedValueB118 = dynamicProvidableCompositionLocal118.b(null);
                final MutableInteractionSource mutableInteractionSource1112 = mutableInteractionSource3;
                final TextFieldValue textFieldValue1110 = textFieldValue2;
                final Function1 function11111 = function7;
                composerImpl = composerImplO;
                CompositionLocalKt.a(providedValueB118, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                    /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object i(Object obj) {
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Function2 function11112 = function2;
                            Modifier modifierJ = modifier;
                            if (function11112 != null) {
                                modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            }
                            Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                            composer2.e(-1885422187);
                            MutableState mutableStateJ119 = SnapshotStateKt.j(new Color(0L), composer2);
                            composer2.G();
                            SolidColor solidColor = new SolidColor(((Color) mutableStateJ119.getF()).a);
                            final Function2 function11113 = function6;
                            final Shape shape4 = shape2;
                            final TextFieldValue textFieldValue1111 = textFieldValue1110;
                            final boolean z9 = z5;
                            final boolean z10 = z4;
                            final VisualTransformation visualTransformation2 = visualTransformation;
                            final MutableInteractionSource mutableInteractionSource1113 = mutableInteractionSource1112;
                            final boolean z11 = z3;
                            final Function2 function11114 = function2;
                            final Function2 function11115 = function3;
                            final Function2 function11116 = function11;
                            final Function2 function20 = function10;
                            final TextFieldColors textFieldColors2 = textFieldColors;
                            BasicTextFieldKt.a(textFieldValue1111, function11111, modifierA, z9, z6, textStyleD118, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource1113, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    Function2 function21 = (Function2) obj3;
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue = ((Number) obj5).intValue();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= composer3.k(function21) ? 4 : 2;
                                    }
                                    if ((iIntValue & 19) == 18 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        String str = textFieldValue1111.a.f;
                                        final Shape shape5 = shape4;
                                        final boolean z12 = z9;
                                        final boolean z13 = z11;
                                        final MutableInteractionSource mutableInteractionSource1114 = mutableInteractionSource1113;
                                        final TextFieldColors textFieldColors3 = textFieldColors2;
                                        OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource1114, z13, function11114, function11115, function11116, function20, null, null, function11113, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj6, Object obj7) {
                                                Composer composer4 = (Composer) obj6;
                                                if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                    composer4.v();
                                                } else {
                                                    OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource1114, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                }
                                                return Unit.a;
                                            }
                                        }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 0, 196608, 4096);
                        }
                        return Unit.a;
                    }
                }), composerImpl, 48);
                keyboardActions4 = keyboardActions3;
                i30 = i28;
                function12 = function11;
                function13 = function10;
                shape3 = shape2;
                textStyle4 = textStyle3;
                i31 = i26;
                mutableInteractionSource4 = mutableInteractionSource1112;
            } else {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                } else {
                    if (i37 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = false;
                    }
                    if ((i6 & 32) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                        i7 &= -458753;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i13 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i18 != 0) {
                        keyboardActions2 = KeyboardActions.g;
                    } else {
                        keyboardActions2 = keyboardActions;
                    }
                    if ((i6 & 262144) != 0) {
                        if (z4) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i15 &= -234881025;
                    } else {
                        i25 = i;
                    }
                    if (i20 == 0) {
                    }
                    if (i21 != 0) {
                        composerImplO.e(1663544507);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((i6 & 2097152) != 0) {
                        composerImplO.e(-1066756961);
                        shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                        composerImplO.G();
                        i24 &= -113;
                    } else {
                        shapeA = shape;
                    }
                    i26 = i38;
                    shape2 = shapeA;
                    i27 = i24;
                    i28 = i25;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    textStyle3 = textStyle2;
                    function10 = function9;
                    keyboardActions3 = keyboardActions2;
                    function11 = function8;
                }
                composerImplO.U();
                i29 = i27;
                composerImplO.e(1663544788);
                jB = textStyle3.b();
                if (jB != Color.g) {
                    j = jB;
                } else {
                    textFieldColors.getClass();
                    composerImplO.e(68412911);
                    mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                    if (z5) {
                        ((Boolean) mutableStateA.getF()).getClass();
                    }
                    MutableState mutableStateJ119 = SnapshotStateKt.j(new Color(0L), composerImplO);
                    composerImplO.G();
                    j = ((Color) mutableStateJ119.getF()).a;
                }
                composerImplO.T(false);
                final TextStyle textStyleD119 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal119 = TextSelectionColorsKt.a;
                textFieldColors.getClass();
                composerImplO.e(997785083);
                composerImplO.G();
                ProvidedValue providedValueB119 = dynamicProvidableCompositionLocal119.b(null);
                final MutableInteractionSource mutableInteractionSource1113 = mutableInteractionSource3;
                final TextFieldValue textFieldValue1111 = textFieldValue2;
                final Function1 function11112 = function7;
                composerImpl = composerImplO;
                CompositionLocalKt.a(providedValueB119, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                    /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object i(Object obj) {
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Function2 function11113 = function2;
                            Modifier modifierJ = modifier;
                            if (function11113 != null) {
                                modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                            }
                            Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                            composer2.e(-1885422187);
                            MutableState mutableStateJ1110 = SnapshotStateKt.j(new Color(0L), composer2);
                            composer2.G();
                            SolidColor solidColor = new SolidColor(((Color) mutableStateJ1110.getF()).a);
                            final Function2 function11114 = function6;
                            final Shape shape4 = shape2;
                            final TextFieldValue textFieldValue1112 = textFieldValue1111;
                            final boolean z9 = z5;
                            final boolean z10 = z4;
                            final VisualTransformation visualTransformation2 = visualTransformation;
                            final MutableInteractionSource mutableInteractionSource1114 = mutableInteractionSource1113;
                            final boolean z11 = z3;
                            final Function2 function11115 = function2;
                            final Function2 function11116 = function3;
                            final Function2 function11117 = function11;
                            final Function2 function20 = function10;
                            final TextFieldColors textFieldColors2 = textFieldColors;
                            BasicTextFieldKt.a(textFieldValue1112, function11112, modifierA, z9, z6, textStyleD119, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource1114, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    Function2 function21 = (Function2) obj3;
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue = ((Number) obj5).intValue();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= composer3.k(function21) ? 4 : 2;
                                    }
                                    if ((iIntValue & 19) == 18 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        String str = textFieldValue1112.a.f;
                                        final Shape shape5 = shape4;
                                        final boolean z12 = z9;
                                        final boolean z13 = z11;
                                        final MutableInteractionSource mutableInteractionSource1115 = mutableInteractionSource1114;
                                        final TextFieldColors textFieldColors3 = textFieldColors2;
                                        OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource1115, z13, function11115, function11116, function11117, function20, null, null, function11114, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj6, Object obj7) {
                                                Composer composer4 = (Composer) obj6;
                                                if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                    composer4.v();
                                                } else {
                                                    OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource1115, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                                }
                                                return Unit.a;
                                            }
                                        }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 0, 196608, 4096);
                        }
                        return Unit.a;
                    }
                }), composerImpl, 48);
                keyboardActions4 = keyboardActions3;
                i30 = i28;
                function12 = function11;
                function13 = function10;
                shape3 = shape2;
                textStyle4 = textStyle3;
                i31 = i26;
                mutableInteractionSource4 = mutableInteractionSource1113;
            }
            z7 = z5;
            z8 = z6;
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i3 | 1);
                        int iA2 = RecomposeScopeImplKt.a(i4);
                        int iA3 = RecomposeScopeImplKt.a(i5);
                        int i39 = i6;
                        OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 805306368;
        if ((i6 & 1024) != 0) {
            i15 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerImplO.k(null)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i15 = i4 | i16;
        } else {
            i15 = i4;
        }
        if ((i6 & 2048) != 0) {
            i15 |= 48;
        } else if ((i4 & 48) == 0) {
            if (composerImplO.k(null)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i15 |= i17;
        }
        if ((i4 & 384) != 0) {
            if (composerImplO.k(function6)) {
                i33 = 256;
            } else {
                i33 = 128;
            }
            i15 |= i33;
        }
        if ((i4 & 3072) == 0) {
            i15 |= composerImplO.c(z3) ? 2048 : 1024;
        }
        if ((i4 & 24576) != 0) {
            i15 |= composerImplO.I(visualTransformation) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i15 |= composerImplO.I(keyboardOptions) ? 131072 : 65536;
        }
        i18 = i6 & 65536;
        if (i18 != 0) {
            i15 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (composerImplO.I(keyboardActions)) {
                i19 = 1048576;
            } else {
                i19 = 524288;
            }
            i15 |= i19;
        }
        if ((i4 & 12582912) == 0) {
            i15 |= composerImplO.c(z4) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) != 0) {
            if ((i6 & 262144) == 0) {
                i11 = 67108864;
            }
            i15 |= i11;
        }
        i20 = i6 & 524288;
        if (i20 != 0) {
            i15 |= 805306368;
        } else if ((i4 & 805306368) == 0) {
            i15 |= composerImplO.h(i2) ? 536870912 : 268435456;
        }
        i21 = i6 & 1048576;
        if (i21 != 0) {
            i22 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if (composerImplO.I(mutableInteractionSource)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i5 | i23;
        } else {
            i22 = i5;
        }
        if ((i5 & 48) != 0) {
            if ((i6 & 2097152) == 0) {
                i32 = 16;
            } else {
                i32 = 16;
            }
            i22 |= i32;
        }
        if ((i5 & 384) != 0) {
            i22 |= composerImplO.I(textFieldColors) ? 256 : 128;
        }
        i24 = i22;
        if ((i7 & 306783379) != 306783378) {
            composerImplO.n0();
            if ((i3 & 1) != 0) {
                if (i37 != 0) {
                    z5 = true;
                }
                if (i8 != 0) {
                    z6 = false;
                }
                if ((i6 & 32) != 0) {
                    textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                    i7 &= -458753;
                }
                if (i10 != 0) {
                    function8 = null;
                } else {
                    function8 = function4;
                }
                if (i13 != 0) {
                    function9 = null;
                } else {
                    function9 = function5;
                }
                if (i18 != 0) {
                    keyboardActions2 = KeyboardActions.g;
                } else {
                    keyboardActions2 = keyboardActions;
                }
                if ((i6 & 262144) != 0) {
                    if (z4) {
                        i25 = 1;
                    } else {
                        i25 = Integer.MAX_VALUE;
                    }
                    i15 &= -234881025;
                } else {
                    i25 = i;
                }
                if (i20 == 0) {
                }
                if (i21 != 0) {
                    composerImplO.e(1663544507);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((i6 & 2097152) != 0) {
                    composerImplO.e(-1066756961);
                    shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                    composerImplO.G();
                    i24 &= -113;
                } else {
                    shapeA = shape;
                }
                i26 = i38;
                shape2 = shapeA;
                i27 = i24;
                i28 = i25;
                mutableInteractionSource3 = mutableInteractionSource2;
                textStyle3 = textStyle2;
                function10 = function9;
                keyboardActions3 = keyboardActions2;
                function11 = function8;
            } else {
                if (i37 != 0) {
                    z5 = true;
                }
                if (i8 != 0) {
                    z6 = false;
                }
                if ((i6 & 32) != 0) {
                    textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                    i7 &= -458753;
                }
                if (i10 != 0) {
                    function8 = null;
                } else {
                    function8 = function4;
                }
                if (i13 != 0) {
                    function9 = null;
                } else {
                    function9 = function5;
                }
                if (i18 != 0) {
                    keyboardActions2 = KeyboardActions.g;
                } else {
                    keyboardActions2 = keyboardActions;
                }
                if ((i6 & 262144) != 0) {
                    if (z4) {
                        i25 = 1;
                    } else {
                        i25 = Integer.MAX_VALUE;
                    }
                    i15 &= -234881025;
                } else {
                    i25 = i;
                }
                if (i20 == 0) {
                }
                if (i21 != 0) {
                    composerImplO.e(1663544507);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((i6 & 2097152) != 0) {
                    composerImplO.e(-1066756961);
                    shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                    composerImplO.G();
                    i24 &= -113;
                } else {
                    shapeA = shape;
                }
                i26 = i38;
                shape2 = shapeA;
                i27 = i24;
                i28 = i25;
                mutableInteractionSource3 = mutableInteractionSource2;
                textStyle3 = textStyle2;
                function10 = function9;
                keyboardActions3 = keyboardActions2;
                function11 = function8;
            }
            composerImplO.U();
            i29 = i27;
            composerImplO.e(1663544788);
            jB = textStyle3.b();
            if (jB != Color.g) {
                j = jB;
            } else {
                textFieldColors.getClass();
                composerImplO.e(68412911);
                mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                if (z5) {
                    ((Boolean) mutableStateA.getF()).getClass();
                }
                MutableState mutableStateJ1110 = SnapshotStateKt.j(new Color(0L), composerImplO);
                composerImplO.G();
                j = ((Color) mutableStateJ1110.getF()).a;
            }
            composerImplO.T(false);
            final TextStyle textStyleD1110 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal1110 = TextSelectionColorsKt.a;
            textFieldColors.getClass();
            composerImplO.e(997785083);
            composerImplO.G();
            ProvidedValue providedValueB1110 = dynamicProvidableCompositionLocal1110.b(null);
            final MutableInteractionSource mutableInteractionSource1114 = mutableInteractionSource3;
            final TextFieldValue textFieldValue1112 = textFieldValue2;
            final Function1 function11113 = function7;
            composerImpl = composerImplO;
            CompositionLocalKt.a(providedValueB1110, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                    public static final AnonymousClass1 g = new AnonymousClass1(1);

                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Object i(Object obj) {
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        Function2 function11114 = function2;
                        Modifier modifierJ = modifier;
                        if (function11114 != null) {
                            modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                        }
                        Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                        composer2.e(-1885422187);
                        MutableState mutableStateJ1111 = SnapshotStateKt.j(new Color(0L), composer2);
                        composer2.G();
                        SolidColor solidColor = new SolidColor(((Color) mutableStateJ1111.getF()).a);
                        final Function2 function11115 = function6;
                        final Shape shape4 = shape2;
                        final TextFieldValue textFieldValue1113 = textFieldValue1112;
                        final boolean z9 = z5;
                        final boolean z10 = z4;
                        final VisualTransformation visualTransformation2 = visualTransformation;
                        final MutableInteractionSource mutableInteractionSource1115 = mutableInteractionSource1114;
                        final boolean z11 = z3;
                        final Function2 function11116 = function2;
                        final Function2 function11117 = function3;
                        final Function2 function11118 = function11;
                        final Function2 function20 = function10;
                        final TextFieldColors textFieldColors2 = textFieldColors;
                        BasicTextFieldKt.a(textFieldValue1113, function11113, modifierA, z9, z6, textStyleD1110, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource1115, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final Object g(Object obj3, Object obj4, Object obj5) {
                                Function2 function21 = (Function2) obj3;
                                Composer composer3 = (Composer) obj4;
                                int iIntValue = ((Number) obj5).intValue();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= composer3.k(function21) ? 4 : 2;
                                }
                                if ((iIntValue & 19) == 18 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    String str = textFieldValue1113.a.f;
                                    final Shape shape5 = shape4;
                                    final boolean z12 = z9;
                                    final boolean z13 = z11;
                                    final MutableInteractionSource mutableInteractionSource1116 = mutableInteractionSource1115;
                                    final TextFieldColors textFieldColors3 = textFieldColors2;
                                    OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource1116, z13, function11116, function11117, function11118, function20, null, null, function11115, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj6, Object obj7) {
                                            Composer composer4 = (Composer) obj6;
                                            if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                composer4.v();
                                            } else {
                                                OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource1116, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                }
                                return Unit.a;
                            }
                        }), composer2, 0, 196608, 4096);
                    }
                    return Unit.a;
                }
            }), composerImpl, 48);
            keyboardActions4 = keyboardActions3;
            i30 = i28;
            function12 = function11;
            function13 = function10;
            shape3 = shape2;
            textStyle4 = textStyle3;
            i31 = i26;
            mutableInteractionSource4 = mutableInteractionSource1114;
        } else {
            composerImplO.n0();
            if ((i3 & 1) != 0) {
                if (i37 != 0) {
                    z5 = true;
                }
                if (i8 != 0) {
                    z6 = false;
                }
                if ((i6 & 32) != 0) {
                    textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                    i7 &= -458753;
                }
                if (i10 != 0) {
                    function8 = null;
                } else {
                    function8 = function4;
                }
                if (i13 != 0) {
                    function9 = null;
                } else {
                    function9 = function5;
                }
                if (i18 != 0) {
                    keyboardActions2 = KeyboardActions.g;
                } else {
                    keyboardActions2 = keyboardActions;
                }
                if ((i6 & 262144) != 0) {
                    if (z4) {
                        i25 = 1;
                    } else {
                        i25 = Integer.MAX_VALUE;
                    }
                    i15 &= -234881025;
                } else {
                    i25 = i;
                }
                if (i20 == 0) {
                }
                if (i21 != 0) {
                    composerImplO.e(1663544507);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((i6 & 2097152) != 0) {
                    composerImplO.e(-1066756961);
                    shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                    composerImplO.G();
                    i24 &= -113;
                } else {
                    shapeA = shape;
                }
                i26 = i38;
                shape2 = shapeA;
                i27 = i24;
                i28 = i25;
                mutableInteractionSource3 = mutableInteractionSource2;
                textStyle3 = textStyle2;
                function10 = function9;
                keyboardActions3 = keyboardActions2;
                function11 = function8;
            } else {
                if (i37 != 0) {
                    z5 = true;
                }
                if (i8 != 0) {
                    z6 = false;
                }
                if ((i6 & 32) != 0) {
                    textStyle2 = (TextStyle) composerImplO.w(TextKt.a);
                    i7 &= -458753;
                }
                if (i10 != 0) {
                    function8 = null;
                } else {
                    function8 = function4;
                }
                if (i13 != 0) {
                    function9 = null;
                } else {
                    function9 = function5;
                }
                if (i18 != 0) {
                    keyboardActions2 = KeyboardActions.g;
                } else {
                    keyboardActions2 = keyboardActions;
                }
                if ((i6 & 262144) != 0) {
                    if (z4) {
                        i25 = 1;
                    } else {
                        i25 = Integer.MAX_VALUE;
                    }
                    i15 &= -234881025;
                } else {
                    i25 = i;
                }
                if (i20 == 0) {
                }
                if (i21 != 0) {
                    composerImplO.e(1663544507);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((i6 & 2097152) != 0) {
                    composerImplO.e(-1066756961);
                    shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                    composerImplO.G();
                    i24 &= -113;
                } else {
                    shapeA = shape;
                }
                i26 = i38;
                shape2 = shapeA;
                i27 = i24;
                i28 = i25;
                mutableInteractionSource3 = mutableInteractionSource2;
                textStyle3 = textStyle2;
                function10 = function9;
                keyboardActions3 = keyboardActions2;
                function11 = function8;
            }
            composerImplO.U();
            i29 = i27;
            composerImplO.e(1663544788);
            jB = textStyle3.b();
            if (jB != Color.g) {
                j = jB;
            } else {
                textFieldColors.getClass();
                composerImplO.e(68412911);
                mutableStateA = FocusInteractionKt.a(mutableInteractionSource3, composerImplO, ((((((i7 >> 9) & 14) | ((i15 >> 6) & 112)) | ((i29 << 6) & 896)) | ((i29 << 3) & 7168)) >> 6) & 14);
                if (z5) {
                    ((Boolean) mutableStateA.getF()).getClass();
                }
                MutableState mutableStateJ1111 = SnapshotStateKt.j(new Color(0L), composerImplO);
                composerImplO.G();
                j = ((Color) mutableStateJ1111.getF()).a;
            }
            composerImplO.T(false);
            final TextStyle textStyleD1111 = textStyle3.d(new TextStyle(j, 0L, null, null, 0L, 0, 0L, 16777214));
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal1111 = TextSelectionColorsKt.a;
            textFieldColors.getClass();
            composerImplO.e(997785083);
            composerImplO.G();
            ProvidedValue providedValueB1111 = dynamicProvidableCompositionLocal1111.b(null);
            final MutableInteractionSource mutableInteractionSource1115 = mutableInteractionSource3;
            final TextFieldValue textFieldValue1113 = textFieldValue2;
            final Function1 function11114 = function7;
            composerImpl = composerImplO;
            CompositionLocalKt.a(providedValueB1111, ComposableLambdaKt.b(composerImpl, 1830921872, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5

                /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                    public static final AnonymousClass1 g = new AnonymousClass1(1);

                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Object i(Object obj) {
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        Function2 function11115 = function2;
                        Modifier modifierJ = modifier;
                        if (function11115 != null) {
                            modifierJ = PaddingKt.j(SemanticsModifierKt.b(modifierJ, true, AnonymousClass1.g), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                        }
                        Modifier modifierA = SizeKt.a(TextFieldImplKt.c(modifierJ, z3, Strings_androidKt.a(com.motorola.motobuds.R.string.default_error_message, composer2)), 280.0f, 56.0f);
                        composer2.e(-1885422187);
                        MutableState mutableStateJ1112 = SnapshotStateKt.j(new Color(0L), composer2);
                        composer2.G();
                        SolidColor solidColor = new SolidColor(((Color) mutableStateJ1112.getF()).a);
                        final Function2 function11116 = function6;
                        final Shape shape4 = shape2;
                        final TextFieldValue textFieldValue1114 = textFieldValue1113;
                        final boolean z9 = z5;
                        final boolean z10 = z4;
                        final VisualTransformation visualTransformation2 = visualTransformation;
                        final MutableInteractionSource mutableInteractionSource1116 = mutableInteractionSource1115;
                        final boolean z11 = z3;
                        final Function2 function11117 = function2;
                        final Function2 function11118 = function3;
                        final Function2 function11119 = function11;
                        final Function2 function20 = function10;
                        final TextFieldColors textFieldColors2 = textFieldColors;
                        BasicTextFieldKt.a(textFieldValue1114, function11114, modifierA, z9, z6, textStyleD1111, keyboardOptions, keyboardActions3, z10, i28, i26, visualTransformation2, null, mutableInteractionSource1116, solidColor, ComposableLambdaKt.b(composer2, -757328870, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$5.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final Object g(Object obj3, Object obj4, Object obj5) {
                                Function2 function21 = (Function2) obj3;
                                Composer composer3 = (Composer) obj4;
                                int iIntValue = ((Number) obj5).intValue();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= composer3.k(function21) ? 4 : 2;
                                }
                                if ((iIntValue & 19) == 18 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    String str = textFieldValue1114.a.f;
                                    final Shape shape5 = shape4;
                                    final boolean z12 = z9;
                                    final boolean z13 = z11;
                                    final MutableInteractionSource mutableInteractionSource1117 = mutableInteractionSource1116;
                                    final TextFieldColors textFieldColors3 = textFieldColors2;
                                    OutlinedTextFieldDefaults.a.b(str, function21, z12, z10, visualTransformation2, mutableInteractionSource1117, z13, function11117, function11118, function11119, function20, null, null, function11116, textFieldColors3, null, ComposableLambdaKt.b(composer3, 255570733, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.5.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj6, Object obj7) {
                                            Composer composer4 = (Composer) obj6;
                                            if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                composer4.v();
                                            } else {
                                                OutlinedTextFieldDefaults.a.a(z12, z13, mutableInteractionSource1117, textFieldColors3, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer3, (iIntValue << 3) & 112, 14155776, LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE);
                                }
                                return Unit.a;
                            }
                        }), composer2, 0, 196608, 4096);
                    }
                    return Unit.a;
                }
            }), composerImpl, 48);
            keyboardActions4 = keyboardActions3;
            i30 = i28;
            function12 = function11;
            function13 = function10;
            shape3 = shape2;
            textStyle4 = textStyle3;
            i31 = i26;
            mutableInteractionSource4 = mutableInteractionSource1115;
        }
        z7 = z5;
        z8 = z6;
        recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i3 | 1);
                    int iA2 = RecomposeScopeImplKt.a(i4);
                    int iA3 = RecomposeScopeImplKt.a(i5);
                    int i39 = i6;
                    OutlinedTextFieldKt.a(textFieldValue, function1, modifier, z7, z8, textStyle4, function2, function3, function12, function13, function6, z3, visualTransformation, keyboardOptions, keyboardActions4, z4, i30, i31, mutableInteractionSource4, shape3, textFieldColors, (Composer) obj, iA, iA2, iA3, i39);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final Function2 function2, final Function3 function3, Function2 function4, final Function2 function5, final Function2 function6, final Function2 function7, Function2 function8, final boolean z, float f, final Function1 function1, final ComposableLambdaImpl composableLambdaImpl, Function2 function9, final PaddingValues paddingValues, Composer composer, final int i) {
        int i2;
        boolean z2;
        Function2 function10;
        boolean z3;
        boolean z4;
        Function2 function11;
        float f2;
        final Function2 function12;
        boolean z5;
        boolean z6;
        final Function2 function13 = function8;
        ComposerImpl composerImplO = composer.o(1408290209);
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
            i2 |= composerImplO.k(function13) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerImplO.c(z) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= composerImplO.g(f) ? 536870912 : 268435456;
        }
        int i4 = 48 | (composerImplO.k(function1) ? 4 : 2) | (composerImplO.k(function9) ? 256 : 128) | (composerImplO.I(paddingValues) ? 2048 : 1024);
        if ((i2 & 306783379) == 306783378 && (i4 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
            function12 = function9;
            function11 = function4;
            f2 = f;
        } else {
            composerImplO.e(-2058767641);
            boolean z7 = ((i4 & 7168) == 2048) | ((i4 & 14) == 4) | ((i2 & 234881024) == 67108864) | ((i2 & 1879048192) == 536870912);
            Object objF = composerImplO.f();
            if (z7 || objF == Composer.Companion.a) {
                objF = new OutlinedTextFieldMeasurePolicy(function1, z, f, paddingValues);
                composerImplO.C(objF);
            }
            OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = (OutlinedTextFieldMeasurePolicy) objF;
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
            Updater.a(composerImplO, outlinedTextFieldMeasurePolicy, function14);
            Function2 function15 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO, function15);
            Function2 function16 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                l.v(i5, composerImplO, i5, function16);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            composableLambdaImpl.invoke(composerImplO, 6);
            composerImplO.e(1116455313);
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
            composerImplO.e(1116455598);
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
            float f3 = fD;
            if (function6 != null) {
                fC -= TextFieldImplKt.c;
                if (fC < 0.0f) {
                    fC = 0.0f;
                }
            }
            composerImplO.e(1116456488);
            BiasAlignment biasAlignment2 = Alignment.Companion.a;
            if (function7 != null) {
                Modifier modifierJ = PaddingKt.j(SizeKt.p(SizeKt.e(LayoutIdKt.b(companion, "Prefix"), TextFieldImplKt.f, 2)), f3, 0.0f, TextFieldImplKt.e, 0.0f, 10);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC3 = BoxKt.c(biasAlignment2, false, composerImplO);
                composerImplO.e(-1323940314);
                int p = composerImplO.getP();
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
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p))) {
                    l.v(p, composerImplO, p, function16);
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
            composerImplO.e(1116456887);
            if (function8 != null) {
                Modifier modifierJ2 = PaddingKt.j(SizeKt.p(SizeKt.e(LayoutIdKt.b(companion, "Suffix"), TextFieldImplKt.f, 2)), TextFieldImplKt.e, 0.0f, fC, 0.0f, 10);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC4 = BoxKt.c(biasAlignment2, false, composerImplO);
                composerImplO.e(-1323940314);
                int p2 = composerImplO.getP();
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
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p2))) {
                    l.v(p2, composerImplO, p2, function16);
                }
                l.y(composerImplO, composableLambdaImplC5, composerImplO, 0, 2058660585);
                function13 = function8;
                z4 = false;
                e3.u((i2 >> 21) & 14, function13, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                function13 = function8;
                z4 = false;
            }
            composerImplO.T(z4);
            float f4 = TextFieldImplKt.f;
            Modifier modifierJ3 = PaddingKt.j(SizeKt.p(SizeKt.e(companion, f4, 2)), function10 == null ? f3 : 0.0f, 0.0f, function13 == null ? fC : 0.0f, 0.0f, 10);
            composerImplO.e(1116457597);
            if (function3 != null) {
                function3.g(LayoutIdKt.b(companion, "Hint").K(modifierJ3), composerImplO, Integer.valueOf((i2 >> 3) & 112));
            }
            composerImplO.T(false);
            Modifier modifierK3 = LayoutIdKt.b(companion, "TextField").K(modifierJ3);
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC5 = BoxKt.c(biasAlignment2, true, composerImplO);
            composerImplO.e(-1323940314);
            int p3 = composerImplO.getP();
            PersistentCompositionLocalMap persistentCompositionLocalMapO6 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC6 = LayoutKt.c(modifierK3);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC5, function14);
            Updater.a(composerImplO, persistentCompositionLocalMapO6, function15);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p3))) {
                l.v(p3, composerImplO, p3, function16);
            }
            l.y(composerImplO, composableLambdaImplC6, composerImplO, 0, 2058660585);
            boolean z8 = false;
            e3.u((i2 >> 3) & 14, function2, composerImplO, false, true);
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(1116458015);
            if (function4 != null) {
                f2 = f;
                Modifier modifierB = LayoutIdKt.b(SizeKt.p(SizeKt.e(companion, MathHelpersKt.a(f4, TextFieldImplKt.g, f2), 2)), "Label");
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC6 = BoxKt.c(biasAlignment2, false, composerImplO);
                composerImplO.e(-1323940314);
                int p4 = composerImplO.getP();
                PersistentCompositionLocalMap persistentCompositionLocalMapO7 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC7 = LayoutKt.c(modifierB);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC6, function14);
                Updater.a(composerImplO, persistentCompositionLocalMapO7, function15);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p4))) {
                    l.v(p4, composerImplO, p4, function16);
                }
                l.y(composerImplO, composableLambdaImplC7, composerImplO, 0, 2058660585);
                function11 = function4;
                z8 = false;
                e3.u((i2 >> 9) & 14, function11, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                function11 = function4;
                f2 = f;
            }
            composerImplO.T(z8);
            composerImplO.e(-2058764244);
            if (function9 != null) {
                Modifier modifierE = PaddingKt.e(SizeKt.p(SizeKt.e(LayoutIdKt.b(companion, "Supporting"), TextFieldImplKt.h, 2)), TextFieldDefaults.b());
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC7 = BoxKt.c(biasAlignment2, false, composerImplO);
                composerImplO.e(-1323940314);
                int p5 = composerImplO.getP();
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
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p5))) {
                    l.v(p5, composerImplO, p5, function16);
                }
                l.y(composerImplO, composableLambdaImplC8, composerImplO, 0, 2058660585);
                function12 = function9;
                z5 = true;
                z6 = false;
                e3.u((i4 >> 6) & 14, function12, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                function12 = function9;
                z5 = true;
                z6 = false;
            }
            l.z(composerImplO, z6, z6, z5, z6);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            final Function2 function17 = function11;
            final float f5 = f2;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextFieldLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    OutlinedTextFieldKt.b(function2, function3, function17, function5, function6, function7, function13, z, f5, function1, composableLambdaImpl, function12, paddingValues, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final int c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, long j, float f2, PaddingValues paddingValues) {
        int[] iArr = {i7, i3, i4, MathHelpersKt.b(f, i6, 0)};
        for (int i9 = 0; i9 < 4; i9++) {
            i5 = Math.max(i5, iArr[i9]);
        }
        float b = paddingValues.getB() * f2;
        return Math.max(Constraints.j(j), Math.max(i, Math.max(i2, MathKt.b(MathHelpersKt.a(b, Math.max(b, i6 / 2.0f), f) + i5 + (paddingValues.getD() * f2)))) + i8);
    }

    public static final int d(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, float f2, PaddingValues paddingValues) {
        int i8 = i3 + i4;
        int iMax = Math.max(i5 + i8, Math.max(i7 + i8, MathHelpersKt.b(f, i6, 0))) + i + i2;
        LayoutDirection layoutDirection = LayoutDirection.f;
        return Math.max(iMax, Math.max(MathKt.b((i6 + ((paddingValues.c(layoutDirection) + paddingValues.b(layoutDirection)) * f2)) * f), Constraints.k(j)));
    }

    public static final int e(boolean z, int i, int i2, Placeable placeable, Placeable placeable2) {
        if (z) {
            i2 = Alignment.Companion.i.a(placeable2.g, i);
        }
        float f = TextFieldImplKt.b;
        return Math.max(i2, (placeable != null ? placeable.g : 0) / 2);
    }
}
