package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.input.VisualTransformation;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/OutlinedTextFieldDefaults;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OutlinedTextFieldDefaults {
    public static final OutlinedTextFieldDefaults a = new OutlinedTextFieldDefaults();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r20v0, types: [androidx.compose.material3.TextFieldColors] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.material3.TextFieldColors] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public final void a(final boolean z, final boolean z2, final InteractionSource interactionSource, final TextFieldColors textFieldColors, Shape shape, float f, float f2, Composer composer, final int i, final int i2) {
        int i3;
        ?? r1;
        final Shape shapeA;
        final float f3;
        final float f4;
        OutlinedTextFieldDefaults outlinedTextFieldDefaults;
        ?? r5;
        ?? O = composer.o(1461761386);
        if ((i & 6) == 0) {
            i3 = (O.c(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= O.c(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= O.I(interactionSource) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            ?? r2 = textFieldColors;
            i3 |= O.I(r2) ? 2048 : 1024;
            r1 = r2;
        } else {
            r1 = textFieldColors;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                shapeA = shape;
                int i4 = O.I(shapeA) ? 16384 : 8192;
                i3 |= i4;
            } else {
                shapeA = shape;
            }
            i3 |= i4;
        } else {
            shapeA = shape;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                f3 = f;
                int i5 = O.g(f3) ? 131072 : 65536;
                i3 |= i5;
            } else {
                f3 = f;
            }
            i3 |= i5;
        } else {
            f3 = f;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                f4 = f2;
                int i6 = O.g(f4) ? 1048576 : 524288;
                i3 |= i6;
            } else {
                f4 = f2;
            }
            i3 |= i6;
        } else {
            f4 = f2;
        }
        if ((12582912 & i) == 0) {
            outlinedTextFieldDefaults = this;
            i3 |= O.I(outlinedTextFieldDefaults) ? 8388608 : 4194304;
        } else {
            outlinedTextFieldDefaults = this;
        }
        if ((4793491 & i3) == 4793490 && O.r()) {
            O.v();
            r5 = O;
        } else {
            O.n0();
            if ((i & 1) == 0 || O.Z()) {
                if ((i2 & 16) != 0) {
                    shapeA = ShapesKt.a(ShapeKeyTokens.f, O);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    f3 = 2.0f;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                    f4 = 1.0f;
                }
            } else {
                O.v();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                }
            }
            float f5 = f3;
            int i7 = i3;
            Shape shape2 = shapeA;
            float f6 = f4;
            O.U();
            int i8 = i7 & 8190;
            int i9 = i7 >> 3;
            MutableState mutableStateA = TextFieldDefaultsKt.a(z, z2, interactionSource, r1, f5, f6, O, (i9 & 458752) | (57344 & i9) | i8);
            f3 = f5;
            ?? r6 = O;
            BorderStroke borderStroke = (BorderStroke) mutableStateA.getF();
            BoxKt.a(BackgroundKt.a(new BorderModifierNodeElement(borderStroke.a, borderStroke.b, shape2), ((Color) textFieldColors.a(z, z2, interactionSource, r6, i8).getF()).a, shape2), r6, 0);
            shapeA = shape2;
            f4 = f6;
            r5 = r6;
        }
        RecomposeScopeImpl recomposeScopeImplV = r5.V();
        if (recomposeScopeImplV != null) {
            final OutlinedTextFieldDefaults outlinedTextFieldDefaults2 = outlinedTextFieldDefaults;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$ContainerBox$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    this.g.a(z, z2, interactionSource, textFieldColors, shapeA, f3, f4, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0147  */
    /* JADX WARN: Code duplicated, block: B:105:0x014e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0152  */
    /* JADX WARN: Code duplicated, block: B:109:0x015c  */
    /* JADX WARN: Code duplicated, block: B:110:0x015f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0164  */
    /* JADX WARN: Code duplicated, block: B:115:0x016d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0170  */
    /* JADX WARN: Code duplicated, block: B:118:0x0176  */
    /* JADX WARN: Code duplicated, block: B:120:0x017e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0181  */
    /* JADX WARN: Code duplicated, block: B:124:0x0188  */
    /* JADX WARN: Code duplicated, block: B:127:0x0191  */
    /* JADX WARN: Code duplicated, block: B:129:0x0198  */
    /* JADX WARN: Code duplicated, block: B:131:0x019e  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01be  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:147:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:166:0x0204  */
    /* JADX WARN: Code duplicated, block: B:172:0x022b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0235  */
    /* JADX WARN: Code duplicated, block: B:181:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0259  */
    /* JADX WARN: Code duplicated, block: B:183:0x025b  */
    /* JADX WARN: Code duplicated, block: B:186:0x025f  */
    /* JADX WARN: Code duplicated, block: B:188:0x0262  */
    /* JADX WARN: Code duplicated, block: B:190:0x0265  */
    /* JADX WARN: Code duplicated, block: B:191:0x0267  */
    /* JADX WARN: Code duplicated, block: B:193:0x026b  */
    /* JADX WARN: Code duplicated, block: B:194:0x026d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0271  */
    /* JADX WARN: Code duplicated, block: B:197:0x0274  */
    /* JADX WARN: Code duplicated, block: B:199:0x0278  */
    /* JADX WARN: Code duplicated, block: B:200:0x027b  */
    /* JADX WARN: Code duplicated, block: B:203:0x0280  */
    /* JADX WARN: Code duplicated, block: B:206:0x0286  */
    /* JADX WARN: Code duplicated, block: B:207:0x0292  */
    /* JADX WARN: Code duplicated, block: B:212:0x0321  */
    /* JADX WARN: Code duplicated, block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0120  */
    /* JADX WARN: Code duplicated, block: B:93:0x0127  */
    /* JADX WARN: Code duplicated, block: B:95:0x012b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0135  */
    /* JADX WARN: Code duplicated, block: B:98:0x0138  */
    public final void b(final String str, final Function2 function2, final boolean z, final boolean z2, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean z3, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, final TextFieldColors textFieldColors, PaddingValues paddingValues, final Function2 function10, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        VisualTransformation visualTransformation2;
        boolean z4;
        Function2 function11;
        Function2 function12;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z5;
        Function2 function13;
        Function2 function14;
        Function2 function15;
        Function2 function16;
        PaddingValues paddingValuesImpl;
        boolean z6;
        PaddingValues paddingValues2;
        Function2 function17;
        Function2 function18;
        Function2 function19;
        Function2 function20;
        Function2 function21;
        Function2 function22;
        ComposerImpl composerImpl;
        final Function2 function23;
        final Function2 function24;
        final Function2 function25;
        final Function2 function26;
        final Function2 function27;
        final Function2 function28;
        final Function2 function29;
        final boolean z7;
        final PaddingValues paddingValues3;
        RecomposeScopeImpl recomposeScopeImplV;
        ComposerImpl composerImplO = composer.o(-350442135);
        if ((i & 6) == 0) {
            i4 = (composerImplO.I(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerImplO.k(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerImplO.c(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= composerImplO.c(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            visualTransformation2 = visualTransformation;
            i4 |= composerImplO.I(visualTransformation2) ? 16384 : 8192;
        } else {
            visualTransformation2 = visualTransformation;
        }
        int i17 = 65536;
        if ((i & 196608) == 0) {
            i4 |= composerImplO.I(interactionSource) ? 131072 : 65536;
        }
        int i18 = i3 & 64;
        if (i18 != 0) {
            i4 |= 1572864;
            z4 = z3;
        } else {
            z4 = z3;
            if ((i & 1572864) == 0) {
                i4 |= composerImplO.c(z4) ? 1048576 : 524288;
            }
        }
        int i19 = i3 & 128;
        if (i19 != 0) {
            i4 |= 12582912;
            function11 = function3;
        } else {
            function11 = function3;
            if ((i & 12582912) == 0) {
                i4 |= composerImplO.k(function11) ? 8388608 : 4194304;
            }
        }
        int i20 = i3 & 256;
        if (i20 != 0) {
            i4 |= 100663296;
            function12 = function4;
        } else {
            function12 = function4;
            if ((i & 100663296) == 0) {
                i4 |= composerImplO.k(function12) ? 67108864 : 33554432;
            }
        }
        int i21 = i3 & 512;
        if (i21 == 0) {
            if ((i & 805306368) == 0) {
                i4 |= composerImplO.k(function5) ? 536870912 : 268435456;
            }
            i5 = i3 & 1024;
            if (i5 != 0) {
                i6 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerImplO.k(function6)) {
                    i7 = 4;
                } else {
                    i7 = 2;
                }
                i6 = i2 | i7;
            } else {
                i6 = i2;
            }
            i8 = i3 & 2048;
            if (i8 != 0) {
                i6 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerImplO.k(function7)) {
                    i9 = 32;
                } else {
                    i9 = 16;
                }
                i6 |= i9;
            }
            i10 = i6;
            i11 = i3 & 4096;
            if (i11 != 0) {
                i13 = i10 | 384;
            } else {
                i12 = i10;
                if ((i2 & 384) != 0) {
                    if (composerImplO.k(function8)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i13 = i12;
            }
            i15 = i3 & 8192;
            if (i15 != 0) {
                i16 = i13;
                if ((i2 & 3072) == 0) {
                    i16 |= composerImplO.k(function9) ? 2048 : 1024;
                }
                if ((i2 & 24576) != 0) {
                    i16 |= composerImplO.I(textFieldColors) ? 16384 : 8192;
                }
                if ((i2 & 196608) != 0) {
                    if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) == 0 && composerImplO.I(paddingValues)) {
                        i17 = 131072;
                    }
                    i16 |= i17;
                }
                if ((i2 & 1572864) == 0) {
                    i16 |= composerImplO.k(function10) ? 1048576 : 524288;
                }
                if ((i2 & 12582912) == 0) {
                    i16 |= composerImplO.I(this) ? 8388608 : 4194304;
                }
                if ((i4 & 306783379) != 306783378 && (i16 & 4793491) == 4793490 && composerImplO.r()) {
                    composerImplO.v();
                    function27 = function5;
                    function25 = function7;
                    function24 = function8;
                    paddingValues3 = paddingValues;
                    composerImpl = composerImplO;
                    z7 = z4;
                    function29 = function11;
                    function28 = function12;
                    function26 = function6;
                    function23 = function9;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0 || composerImplO.Z()) {
                        if (i18 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        }
                        if (i20 != 0) {
                            function12 = null;
                        }
                        if (i21 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i5 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i8 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i11 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        Function2 function30 = i15 == 0 ? function9 : null;
                        if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                            float f = TextFieldImplKt.b;
                            paddingValuesImpl = new PaddingValuesImpl(f, f, f, f);
                            i16 &= -458753;
                        } else {
                            paddingValuesImpl = paddingValues;
                        }
                        z6 = z5;
                        paddingValues2 = paddingValuesImpl;
                        function17 = function30;
                        function18 = function11;
                        function19 = function14;
                        function20 = function12;
                        function21 = function15;
                        function22 = function16;
                    } else {
                        composerImplO.v();
                        if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                            i16 &= -458753;
                        }
                        function13 = function5;
                        function19 = function6;
                        function22 = function8;
                        function17 = function9;
                        paddingValues2 = paddingValues;
                        z6 = z4;
                        function18 = function11;
                        function20 = function12;
                        function21 = function7;
                    }
                    composerImplO.U();
                    int i22 = i4 << 3;
                    int i23 = i4 >> 3;
                    int i24 = i4 >> 9;
                    int i25 = i16 << 21;
                    composerImpl = composerImplO;
                    TextFieldImplKt.a(TextFieldType.g, str, function2, visualTransformation2, function18, function20, function13, function19, function21, function22, function17, z2, z, z6, interactionSource, paddingValues2, textFieldColors, function10, composerImpl, (i22 & 896) | (i22 & 112) | 6 | (i23 & 7168) | (i24 & 57344) | (i24 & 458752) | (i24 & 3670016) | (i25 & 29360128) | (i25 & 234881024) | (i25 & 1879048192), ((i16 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i24 & 7168) | (i23 & 57344) | (i16 & 458752) | ((i16 << 6) & 3670016) | ((i16 << 3) & 29360128));
                    function23 = function17;
                    function24 = function22;
                    function25 = function21;
                    function26 = function19;
                    function27 = function13;
                    function28 = function20;
                    function29 = function18;
                    z7 = z6;
                    paddingValues3 = paddingValues2;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i | 1);
                            int iA2 = RecomposeScopeImplKt.a(i2);
                            int i26 = i3;
                            this.g.b(str, function2, z, z2, visualTransformation, interactionSource, z7, function29, function28, function27, function26, function25, function24, function23, textFieldColors, paddingValues3, function10, (Composer) obj, iA, iA2, i26);
                            return Unit.a;
                        }
                    };
                }
            }
            i16 = i13 | 3072;
            if ((i2 & 24576) != 0) {
                i16 |= composerImplO.I(textFieldColors) ? 16384 : 8192;
            }
            if ((i2 & 196608) != 0) {
                if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) == 0) {
                    i17 = 131072;
                }
                i16 |= i17;
            }
            if ((i2 & 1572864) == 0) {
                i16 |= composerImplO.k(function10) ? 1048576 : 524288;
            }
            if ((i2 & 12582912) == 0) {
                i16 |= composerImplO.I(this) ? 8388608 : 4194304;
            }
            if ((i4 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i18 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    }
                    if (i20 != 0) {
                        function12 = null;
                    }
                    if (i21 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i5 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i8 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i11 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                        float f2 = TextFieldImplKt.b;
                        paddingValuesImpl = new PaddingValuesImpl(f2, f2, f2, f2);
                        i16 &= -458753;
                    } else {
                        paddingValuesImpl = paddingValues;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesImpl;
                    function17 = function30;
                    function18 = function11;
                    function19 = function14;
                    function20 = function12;
                    function21 = function15;
                    function22 = function16;
                } else {
                    if (i18 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    }
                    if (i20 != 0) {
                        function12 = null;
                    }
                    if (i21 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i5 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i8 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i11 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                        float f3 = TextFieldImplKt.b;
                        paddingValuesImpl = new PaddingValuesImpl(f3, f3, f3, f3);
                        i16 &= -458753;
                    } else {
                        paddingValuesImpl = paddingValues;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesImpl;
                    function17 = function30;
                    function18 = function11;
                    function19 = function14;
                    function20 = function12;
                    function21 = function15;
                    function22 = function16;
                }
                composerImplO.U();
                int i26 = i4 << 3;
                int i27 = i4 >> 3;
                int i28 = i4 >> 9;
                int i29 = i16 << 21;
                composerImpl = composerImplO;
                TextFieldImplKt.a(TextFieldType.g, str, function2, visualTransformation2, function18, function20, function13, function19, function21, function22, function17, z2, z, z6, interactionSource, paddingValues2, textFieldColors, function10, composerImpl, (i26 & 896) | (i26 & 112) | 6 | (i27 & 7168) | (i28 & 57344) | (i28 & 458752) | (i28 & 3670016) | (i29 & 29360128) | (i29 & 234881024) | (i29 & 1879048192), ((i16 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i28 & 7168) | (i27 & 57344) | (i16 & 458752) | ((i16 << 6) & 3670016) | ((i16 << 3) & 29360128));
                function23 = function17;
                function24 = function22;
                function25 = function21;
                function26 = function19;
                function27 = function13;
                function28 = function20;
                function29 = function18;
                z7 = z6;
                paddingValues3 = paddingValues2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i18 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    }
                    if (i20 != 0) {
                        function12 = null;
                    }
                    if (i21 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i5 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i8 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i11 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                        float f4 = TextFieldImplKt.b;
                        paddingValuesImpl = new PaddingValuesImpl(f4, f4, f4, f4);
                        i16 &= -458753;
                    } else {
                        paddingValuesImpl = paddingValues;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesImpl;
                    function17 = function30;
                    function18 = function11;
                    function19 = function14;
                    function20 = function12;
                    function21 = function15;
                    function22 = function16;
                } else {
                    if (i18 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    }
                    if (i20 != 0) {
                        function12 = null;
                    }
                    if (i21 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i5 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i8 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i11 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                        float f5 = TextFieldImplKt.b;
                        paddingValuesImpl = new PaddingValuesImpl(f5, f5, f5, f5);
                        i16 &= -458753;
                    } else {
                        paddingValuesImpl = paddingValues;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesImpl;
                    function17 = function30;
                    function18 = function11;
                    function19 = function14;
                    function20 = function12;
                    function21 = function15;
                    function22 = function16;
                }
                composerImplO.U();
                int i210 = i4 << 3;
                int i211 = i4 >> 3;
                int i212 = i4 >> 9;
                int i213 = i16 << 21;
                composerImpl = composerImplO;
                TextFieldImplKt.a(TextFieldType.g, str, function2, visualTransformation2, function18, function20, function13, function19, function21, function22, function17, z2, z, z6, interactionSource, paddingValues2, textFieldColors, function10, composerImpl, (i210 & 896) | (i210 & 112) | 6 | (i211 & 7168) | (i212 & 57344) | (i212 & 458752) | (i212 & 3670016) | (i213 & 29360128) | (i213 & 234881024) | (i213 & 1879048192), ((i16 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i212 & 7168) | (i211 & 57344) | (i16 & 458752) | ((i16 << 6) & 3670016) | ((i16 << 3) & 29360128));
                function23 = function17;
                function24 = function22;
                function25 = function21;
                function26 = function19;
                function27 = function13;
                function28 = function20;
                function29 = function18;
                z7 = z6;
                paddingValues3 = paddingValues2;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i | 1);
                        int iA2 = RecomposeScopeImplKt.a(i2);
                        int i214 = i3;
                        this.g.b(str, function2, z, z2, visualTransformation, interactionSource, z7, function29, function28, function27, function26, function25, function24, function23, textFieldColors, paddingValues3, function10, (Composer) obj, iA, iA2, i214);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 805306368;
        i5 = i3 & 1024;
        if (i5 != 0) {
            i6 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerImplO.k(function6)) {
                i7 = 4;
            } else {
                i7 = 2;
            }
            i6 = i2 | i7;
        } else {
            i6 = i2;
        }
        i8 = i3 & 2048;
        if (i8 != 0) {
            i6 |= 48;
        } else if ((i2 & 48) != 0) {
            if (composerImplO.k(function7)) {
                i9 = 32;
            } else {
                i9 = 16;
            }
            i6 |= i9;
        }
        i10 = i6;
        i11 = i3 & 4096;
        if (i11 != 0) {
            i13 = i10 | 384;
        } else {
            i12 = i10;
            if ((i2 & 384) != 0) {
                if (composerImplO.k(function8)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i13 = i12;
        }
        i15 = i3 & 8192;
        if (i15 != 0) {
            i16 = i13;
            if ((i2 & 3072) == 0) {
                i16 |= composerImplO.k(function9) ? 2048 : 1024;
            }
            if ((i2 & 24576) != 0) {
                i16 |= composerImplO.I(textFieldColors) ? 16384 : 8192;
            }
            if ((i2 & 196608) != 0) {
                if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) == 0) {
                    i17 = 131072;
                }
                i16 |= i17;
            }
            if ((i2 & 1572864) == 0) {
                i16 |= composerImplO.k(function10) ? 1048576 : 524288;
            }
            if ((i2 & 12582912) == 0) {
                i16 |= composerImplO.I(this) ? 8388608 : 4194304;
            }
            if ((i4 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i18 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    }
                    if (i20 != 0) {
                        function12 = null;
                    }
                    if (i21 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i5 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i8 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i11 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                        float f6 = TextFieldImplKt.b;
                        paddingValuesImpl = new PaddingValuesImpl(f6, f6, f6, f6);
                        i16 &= -458753;
                    } else {
                        paddingValuesImpl = paddingValues;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesImpl;
                    function17 = function30;
                    function18 = function11;
                    function19 = function14;
                    function20 = function12;
                    function21 = function15;
                    function22 = function16;
                } else {
                    if (i18 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    }
                    if (i20 != 0) {
                        function12 = null;
                    }
                    if (i21 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i5 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i8 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i11 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                        float f7 = TextFieldImplKt.b;
                        paddingValuesImpl = new PaddingValuesImpl(f7, f7, f7, f7);
                        i16 &= -458753;
                    } else {
                        paddingValuesImpl = paddingValues;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesImpl;
                    function17 = function30;
                    function18 = function11;
                    function19 = function14;
                    function20 = function12;
                    function21 = function15;
                    function22 = function16;
                }
                composerImplO.U();
                int i214 = i4 << 3;
                int i215 = i4 >> 3;
                int i216 = i4 >> 9;
                int i217 = i16 << 21;
                composerImpl = composerImplO;
                TextFieldImplKt.a(TextFieldType.g, str, function2, visualTransformation2, function18, function20, function13, function19, function21, function22, function17, z2, z, z6, interactionSource, paddingValues2, textFieldColors, function10, composerImpl, (i214 & 896) | (i214 & 112) | 6 | (i215 & 7168) | (i216 & 57344) | (i216 & 458752) | (i216 & 3670016) | (i217 & 29360128) | (i217 & 234881024) | (i217 & 1879048192), ((i16 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i216 & 7168) | (i215 & 57344) | (i16 & 458752) | ((i16 << 6) & 3670016) | ((i16 << 3) & 29360128));
                function23 = function17;
                function24 = function22;
                function25 = function21;
                function26 = function19;
                function27 = function13;
                function28 = function20;
                function29 = function18;
                z7 = z6;
                paddingValues3 = paddingValues2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i18 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    }
                    if (i20 != 0) {
                        function12 = null;
                    }
                    if (i21 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i5 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i8 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i11 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                        float f8 = TextFieldImplKt.b;
                        paddingValuesImpl = new PaddingValuesImpl(f8, f8, f8, f8);
                        i16 &= -458753;
                    } else {
                        paddingValuesImpl = paddingValues;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesImpl;
                    function17 = function30;
                    function18 = function11;
                    function19 = function14;
                    function20 = function12;
                    function21 = function15;
                    function22 = function16;
                } else {
                    if (i18 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    }
                    if (i20 != 0) {
                        function12 = null;
                    }
                    if (i21 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i5 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i8 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i11 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                        float f9 = TextFieldImplKt.b;
                        paddingValuesImpl = new PaddingValuesImpl(f9, f9, f9, f9);
                        i16 &= -458753;
                    } else {
                        paddingValuesImpl = paddingValues;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesImpl;
                    function17 = function30;
                    function18 = function11;
                    function19 = function14;
                    function20 = function12;
                    function21 = function15;
                    function22 = function16;
                }
                composerImplO.U();
                int i218 = i4 << 3;
                int i219 = i4 >> 3;
                int i2110 = i4 >> 9;
                int i2111 = i16 << 21;
                composerImpl = composerImplO;
                TextFieldImplKt.a(TextFieldType.g, str, function2, visualTransformation2, function18, function20, function13, function19, function21, function22, function17, z2, z, z6, interactionSource, paddingValues2, textFieldColors, function10, composerImpl, (i218 & 896) | (i218 & 112) | 6 | (i219 & 7168) | (i2110 & 57344) | (i2110 & 458752) | (i2110 & 3670016) | (i2111 & 29360128) | (i2111 & 234881024) | (i2111 & 1879048192), ((i16 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i2110 & 7168) | (i219 & 57344) | (i16 & 458752) | ((i16 << 6) & 3670016) | ((i16 << 3) & 29360128));
                function23 = function17;
                function24 = function22;
                function25 = function21;
                function26 = function19;
                function27 = function13;
                function28 = function20;
                function29 = function18;
                z7 = z6;
                paddingValues3 = paddingValues2;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i | 1);
                        int iA2 = RecomposeScopeImplKt.a(i2);
                        int i2112 = i3;
                        this.g.b(str, function2, z, z2, visualTransformation, interactionSource, z7, function29, function28, function27, function26, function25, function24, function23, textFieldColors, paddingValues3, function10, (Composer) obj, iA, iA2, i2112);
                        return Unit.a;
                    }
                };
            }
        }
        i16 = i13 | 3072;
        if ((i2 & 24576) != 0) {
            i16 |= composerImplO.I(textFieldColors) ? 16384 : 8192;
        }
        if ((i2 & 196608) != 0) {
            if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) == 0) {
                i17 = 131072;
            }
            i16 |= i17;
        }
        if ((i2 & 1572864) == 0) {
            i16 |= composerImplO.k(function10) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i16 |= composerImplO.I(this) ? 8388608 : 4194304;
        }
        if ((i4 & 306783379) != 306783378) {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if (i18 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i19 != 0) {
                    function11 = null;
                }
                if (i20 != 0) {
                    function12 = null;
                }
                if (i21 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i5 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i8 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i11 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i15 == 0) {
                }
                if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                    float f10 = TextFieldImplKt.b;
                    paddingValuesImpl = new PaddingValuesImpl(f10, f10, f10, f10);
                    i16 &= -458753;
                } else {
                    paddingValuesImpl = paddingValues;
                }
                z6 = z5;
                paddingValues2 = paddingValuesImpl;
                function17 = function30;
                function18 = function11;
                function19 = function14;
                function20 = function12;
                function21 = function15;
                function22 = function16;
            } else {
                if (i18 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i19 != 0) {
                    function11 = null;
                }
                if (i20 != 0) {
                    function12 = null;
                }
                if (i21 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i5 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i8 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i11 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i15 == 0) {
                }
                if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                    float f11 = TextFieldImplKt.b;
                    paddingValuesImpl = new PaddingValuesImpl(f11, f11, f11, f11);
                    i16 &= -458753;
                } else {
                    paddingValuesImpl = paddingValues;
                }
                z6 = z5;
                paddingValues2 = paddingValuesImpl;
                function17 = function30;
                function18 = function11;
                function19 = function14;
                function20 = function12;
                function21 = function15;
                function22 = function16;
            }
            composerImplO.U();
            int i2112 = i4 << 3;
            int i2113 = i4 >> 3;
            int i2114 = i4 >> 9;
            int i2115 = i16 << 21;
            composerImpl = composerImplO;
            TextFieldImplKt.a(TextFieldType.g, str, function2, visualTransformation2, function18, function20, function13, function19, function21, function22, function17, z2, z, z6, interactionSource, paddingValues2, textFieldColors, function10, composerImpl, (i2112 & 896) | (i2112 & 112) | 6 | (i2113 & 7168) | (i2114 & 57344) | (i2114 & 458752) | (i2114 & 3670016) | (i2115 & 29360128) | (i2115 & 234881024) | (i2115 & 1879048192), ((i16 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i2114 & 7168) | (i2113 & 57344) | (i16 & 458752) | ((i16 << 6) & 3670016) | ((i16 << 3) & 29360128));
            function23 = function17;
            function24 = function22;
            function25 = function21;
            function26 = function19;
            function27 = function13;
            function28 = function20;
            function29 = function18;
            z7 = z6;
            paddingValues3 = paddingValues2;
        } else {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if (i18 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i19 != 0) {
                    function11 = null;
                }
                if (i20 != 0) {
                    function12 = null;
                }
                if (i21 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i5 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i8 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i11 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i15 == 0) {
                }
                if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                    float f12 = TextFieldImplKt.b;
                    paddingValuesImpl = new PaddingValuesImpl(f12, f12, f12, f12);
                    i16 &= -458753;
                } else {
                    paddingValuesImpl = paddingValues;
                }
                z6 = z5;
                paddingValues2 = paddingValuesImpl;
                function17 = function30;
                function18 = function11;
                function19 = function14;
                function20 = function12;
                function21 = function15;
                function22 = function16;
            } else {
                if (i18 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i19 != 0) {
                    function11 = null;
                }
                if (i20 != 0) {
                    function12 = null;
                }
                if (i21 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i5 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i8 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i11 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i15 == 0) {
                }
                if ((i3 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                    float f13 = TextFieldImplKt.b;
                    paddingValuesImpl = new PaddingValuesImpl(f13, f13, f13, f13);
                    i16 &= -458753;
                } else {
                    paddingValuesImpl = paddingValues;
                }
                z6 = z5;
                paddingValues2 = paddingValuesImpl;
                function17 = function30;
                function18 = function11;
                function19 = function14;
                function20 = function12;
                function21 = function15;
                function22 = function16;
            }
            composerImplO.U();
            int i2116 = i4 << 3;
            int i2117 = i4 >> 3;
            int i2118 = i4 >> 9;
            int i2119 = i16 << 21;
            composerImpl = composerImplO;
            TextFieldImplKt.a(TextFieldType.g, str, function2, visualTransformation2, function18, function20, function13, function19, function21, function22, function17, z2, z, z6, interactionSource, paddingValues2, textFieldColors, function10, composerImpl, (i2116 & 896) | (i2116 & 112) | 6 | (i2117 & 7168) | (i2118 & 57344) | (i2118 & 458752) | (i2118 & 3670016) | (i2119 & 29360128) | (i2119 & 234881024) | (i2119 & 1879048192), ((i16 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i2118 & 7168) | (i2117 & 57344) | (i16 & 458752) | ((i16 << 6) & 3670016) | ((i16 << 3) & 29360128));
            function23 = function17;
            function24 = function22;
            function25 = function21;
            function26 = function19;
            function27 = function13;
            function28 = function20;
            function29 = function18;
            z7 = z6;
            paddingValues3 = paddingValues2;
        }
        recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    int iA2 = RecomposeScopeImplKt.a(i2);
                    int i21110 = i3;
                    this.g.b(str, function2, z, z2, visualTransformation, interactionSource, z7, function29, function28, function27, function26, function25, function24, function23, textFieldColors, paddingValues3, function10, (Composer) obj, iA, iA2, i21110);
                    return Unit.a;
                }
            };
        }
    }
}
