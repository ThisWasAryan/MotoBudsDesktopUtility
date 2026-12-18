package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TextFieldDefaults$DecorationBox$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ TextFieldDefaults g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Function2 i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ VisualTransformation l;
    public final /* synthetic */ InteractionSource m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Function2 o;
    public final /* synthetic */ Function2 p;
    public final /* synthetic */ Function2 q;
    public final /* synthetic */ Function2 r;
    public final /* synthetic */ Function2 s;
    public final /* synthetic */ Function2 t;
    public final /* synthetic */ Function2 u;
    public final /* synthetic */ Shape v;
    public final /* synthetic */ TextFieldColors w;
    public final /* synthetic */ PaddingValues x;
    public final /* synthetic */ Function2 y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDefaults$DecorationBox$2(TextFieldDefaults textFieldDefaults, String str, Function2 function2, boolean z, boolean z2, VisualTransformation visualTransformation, InteractionSource interactionSource, boolean z3, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, Shape shape, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2 function10, int i, int i2, int i3) {
        super(2);
        this.g = textFieldDefaults;
        this.h = str;
        this.i = function2;
        this.j = z;
        this.k = z2;
        this.l = visualTransformation;
        this.m = interactionSource;
        this.n = z3;
        this.o = function3;
        this.p = function4;
        this.q = function5;
        this.r = function6;
        this.s = function7;
        this.t = function8;
        this.u = function9;
        this.v = shape;
        this.w = textFieldColors;
        this.x = paddingValues;
        this.y = function10;
        this.z = i;
        this.A = i2;
        this.B = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        Function2 function2;
        PaddingValues paddingValues;
        Shape shape;
        TextFieldColors textFieldColors;
        boolean z;
        Function2 function2B;
        Function2 function3;
        Function2 function4;
        PaddingValuesImpl paddingValuesImpl;
        Shape shape2;
        ComposerImpl composerImpl;
        InteractionSource interactionSource;
        String str;
        Function2 function5;
        Function2 function6;
        boolean z2;
        PaddingValues paddingValues2;
        Function2 function7;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.z | 1);
        int iA2 = RecomposeScopeImplKt.a(this.A);
        ComposerImpl composerImplO = ((Composer) obj).o(289640444);
        int i5 = iA & 6;
        String str2 = this.h;
        if (i5 == 0) {
            i = (composerImplO.I(str2) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i6 = iA & 48;
        Function2 function8 = this.i;
        if (i6 == 0) {
            i |= composerImplO.k(function8) ? 32 : 16;
        }
        int i7 = iA & 384;
        final boolean z3 = this.j;
        if (i7 == 0) {
            i |= composerImplO.c(z3) ? 256 : 128;
        }
        int i8 = iA & 3072;
        boolean z4 = this.k;
        if (i8 == 0) {
            i |= composerImplO.c(z4) ? 2048 : 1024;
        }
        int i9 = iA & 24576;
        VisualTransformation visualTransformation = this.l;
        if (i9 == 0) {
            i |= composerImplO.I(visualTransformation) ? 16384 : 8192;
        }
        int i10 = iA & 196608;
        boolean z5 = z4;
        final InteractionSource interactionSource2 = this.m;
        if (i10 == 0) {
            i |= composerImplO.I(interactionSource2) ? 131072 : 65536;
        }
        int i11 = this.B;
        int i12 = i11 & 64;
        boolean z6 = this.n;
        int i13 = 524288;
        if (i12 != 0) {
            i |= 1572864;
        } else if ((iA & 1572864) == 0) {
            i |= composerImplO.c(z6) ? 1048576 : 524288;
        }
        int i14 = i11 & 128;
        Function2 function9 = this.o;
        if (i14 != 0) {
            i |= 12582912;
        } else if ((iA & 12582912) == 0) {
            i |= composerImplO.k(function9) ? 8388608 : 4194304;
        }
        int i15 = iA & 100663296;
        Function2 function10 = function9;
        Function2 function11 = this.p;
        if (i15 == 0) {
            i |= composerImplO.k(function11) ? 67108864 : 33554432;
        }
        int i16 = iA & 805306368;
        Function2 function12 = this.q;
        if (i16 == 0) {
            i |= composerImplO.k(function12) ? 536870912 : 268435456;
        }
        int i17 = iA2 & 6;
        Function2 function13 = this.r;
        if (i17 == 0) {
            i2 = iA2 | (composerImplO.k(function13) ? 4 : 2);
        } else {
            i2 = iA2;
        }
        int i18 = i11 & 2048;
        Function2 function14 = this.s;
        if (i18 != 0) {
            i2 |= 48;
        } else if ((iA2 & 48) == 0) {
            i2 |= composerImplO.k(function14) ? 32 : 16;
        }
        int i19 = i2;
        int i20 = i11 & 4096;
        Function2 function15 = this.t;
        if (i20 != 0) {
            i3 = i19 | 384;
        } else if ((iA2 & 384) == 0) {
            i3 = i19 | (composerImplO.k(function15) ? 256 : 128);
        } else {
            i3 = i19;
        }
        Function2 function16 = function15;
        int i21 = i11 & 8192;
        Function2 function17 = this.u;
        if (i21 != 0) {
            i4 = i3 | 3072;
        } else {
            int i22 = i3;
            if ((iA2 & 3072) == 0) {
                i4 = i22 | (composerImplO.k(function17) ? 2048 : 1024);
            } else {
                i4 = i22;
            }
        }
        int i23 = iA2 & 24576;
        final Shape shape3 = this.v;
        if (i23 == 0) {
            i4 |= composerImplO.I(shape3) ? 16384 : 8192;
        }
        int i24 = iA2 & 196608;
        final TextFieldColors textFieldColors2 = this.w;
        if (i24 == 0) {
            i4 |= composerImplO.I(textFieldColors2) ? 131072 : 65536;
        }
        int i25 = iA2 & 1572864;
        PaddingValues paddingValues3 = this.x;
        if (i25 == 0) {
            if ((i11 & 65536) == 0 && composerImplO.I(paddingValues3)) {
                i13 = 1048576;
            }
            i4 |= i13;
        }
        int i26 = i11 & 131072;
        Function2 function18 = this.y;
        if (i26 != 0) {
            i4 |= 12582912;
        } else if ((iA2 & 12582912) == 0) {
            i4 |= composerImplO.k(function18) ? 8388608 : 4194304;
        }
        int i27 = iA2 & 100663296;
        TextFieldDefaults textFieldDefaults = this.g;
        if (i27 == 0) {
            i4 |= composerImplO.I(textFieldDefaults) ? 67108864 : 33554432;
        }
        if ((i & 306783379) == 306783378 && (38347923 & i4) == 38347922 && composerImplO.r()) {
            composerImplO.v();
            paddingValues2 = paddingValues3;
            shape2 = shape3;
            textFieldColors = textFieldColors2;
            z2 = z6;
            function5 = function16;
            function6 = function10;
            str = str2;
            interactionSource = interactionSource2;
            function7 = function17;
            z5 = z5;
            function2B = function18;
            composerImpl = composerImplO;
        } else {
            composerImplO.n0();
            if ((iA & 1) == 0 || composerImplO.Z()) {
                boolean z7 = i12 != 0 ? false : z6;
                if (i14 != 0) {
                    function10 = null;
                }
                Function2 function19 = i18 != 0 ? null : function14;
                if (i20 != 0) {
                    function16 = null;
                }
                function2 = i21 == 0 ? function17 : null;
                if ((i11 & 65536) != 0) {
                    if (function10 == null) {
                        float f = TextFieldImplKt.b;
                        paddingValuesImpl = new PaddingValuesImpl(f, f, f, f);
                    } else {
                        float f2 = TextFieldImplKt.b;
                        paddingValuesImpl = new PaddingValuesImpl(f2, 8.0f, f2, 8.0f);
                    }
                    i4 &= -3670017;
                    paddingValues = paddingValuesImpl;
                } else {
                    paddingValues = paddingValues3;
                }
                if (i26 != 0) {
                    final boolean z8 = z7;
                    shape = shape3;
                    textFieldColors = textFieldColors2;
                    z = z8;
                    function2B = ComposableLambdaKt.b(composerImplO, -435523791, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            Composer composer = (Composer) obj3;
                            if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                                composer.v();
                            } else {
                                TextFieldDefaults.a.a(z3, z8, interactionSource2, textFieldColors2, shape3, composer, 196608);
                            }
                            return Unit.a;
                        }
                    });
                } else {
                    boolean z9 = z7;
                    shape = shape3;
                    textFieldColors = textFieldColors2;
                    z = z9;
                    function2B = function18;
                }
                function3 = function19;
                function4 = function10;
            } else {
                composerImplO.v();
                if ((i11 & 65536) != 0) {
                    i4 &= -3670017;
                }
                z3 = z3;
                function3 = function14;
                function2 = function17;
                shape = shape3;
                textFieldColors = textFieldColors2;
                z5 = z5;
                function2B = function18;
                function16 = function16;
                function4 = function10;
                paddingValues = paddingValues3;
                z = z6;
            }
            composerImplO.U();
            int i28 = i << 3;
            int i29 = i >> 3;
            shape2 = shape;
            int i30 = (i29 & 7168) | (i28 & 896) | (i28 & 112) | 6;
            int i31 = i >> 9;
            int i32 = i4 << 21;
            composerImpl = composerImplO;
            interactionSource = interactionSource2;
            Function2 function20 = function2;
            TextFieldImplKt.a(TextFieldType.f, str2, function8, visualTransformation, function4, function11, function12, function13, function3, function16, function20, z5, z3, z, interactionSource, paddingValues, textFieldColors, function2B, composerImpl, i30 | (i31 & 57344) | (i31 & 458752) | (i31 & 3670016) | (i32 & 29360128) | (i32 & 234881024) | (i32 & 1879048192), ((i4 >> 9) & 14) | ((i >> 6) & 112) | (i & 896) | (i31 & 7168) | (i29 & 57344) | ((i4 >> 3) & 458752) | ((i4 << 3) & 3670016) | (i4 & 29360128));
            str = str2;
            Function2 function21 = function16;
            function14 = function3;
            z3 = z3;
            function5 = function21;
            function6 = function4;
            z2 = z;
            paddingValues2 = paddingValues;
            function7 = function20;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new TextFieldDefaults$DecorationBox$2(textFieldDefaults, str, function8, z3, z5, visualTransformation, interactionSource, z2, function6, function11, function12, function13, function14, function5, function7, shape2, textFieldColors, paddingValues2, function2B, iA, iA2, i11);
        }
        return Unit.a;
    }
}
