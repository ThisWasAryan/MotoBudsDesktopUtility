package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.ColorLightTokens;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ColorSchemeKt {
    public static final StaticProvidableCompositionLocal a = new StaticProvidableCompositionLocal(ColorSchemeKt$LocalColorScheme$1.g);
    public static final StaticProvidableCompositionLocal b = new StaticProvidableCompositionLocal(ColorSchemeKt$LocalTonalElevationEnabled$1.g);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[ColorSchemeKeyTokens.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[7] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[8] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[9] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[10] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[13] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[14] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[17] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[18] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[42] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[19] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[20] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[23] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[24] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[25] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[26] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[29] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[30] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[31] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[34] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[43] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[35] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[36] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[37] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[38] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[39] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[40] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[41] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[44] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[45] = 36;
            } catch (NoSuchFieldError unused36) {
            }
        }
    }

    public static final long a(ColorScheme colorScheme, long j) {
        long j2 = colorScheme.a;
        long j3 = colorScheme.q;
        if (Color.c(j, j2)) {
            return colorScheme.b;
        }
        if (Color.c(j, colorScheme.f)) {
            return colorScheme.g;
        }
        if (Color.c(j, colorScheme.j)) {
            return colorScheme.k;
        }
        if (Color.c(j, colorScheme.n)) {
            return colorScheme.o;
        }
        if (Color.c(j, colorScheme.w)) {
            return colorScheme.x;
        }
        if (Color.c(j, colorScheme.c)) {
            return colorScheme.d;
        }
        if (Color.c(j, colorScheme.h)) {
            return colorScheme.i;
        }
        if (Color.c(j, colorScheme.l)) {
            return colorScheme.m;
        }
        if (Color.c(j, colorScheme.y)) {
            return colorScheme.z;
        }
        if (Color.c(j, colorScheme.u)) {
            return colorScheme.v;
        }
        if (Color.c(j, colorScheme.p)) {
            return j3;
        }
        if (Color.c(j, colorScheme.r)) {
            return colorScheme.s;
        }
        if (Color.c(j, colorScheme.D) || Color.c(j, colorScheme.F) || Color.c(j, colorScheme.G) || Color.c(j, colorScheme.H) || Color.c(j, colorScheme.I) || Color.c(j, colorScheme.J)) {
            return j3;
        }
        int i = Color.h;
        return Color.g;
    }

    public static final long b(long j, Composer composer) {
        long jA = a(MaterialTheme.a(composer), j);
        return jA != Color.g ? jA : ((Color) composer.w(ContentColorKt.a)).a;
    }

    public static final long c(ColorScheme colorScheme, ColorSchemeKeyTokens colorSchemeKeyTokens) {
        switch (colorSchemeKeyTokens.ordinal()) {
            case 0:
                return colorScheme.n;
            case 1:
                return colorScheme.w;
            case 2:
                return colorScheme.y;
            case 3:
                return colorScheme.v;
            case 4:
                return colorScheme.e;
            case 5:
                return colorScheme.u;
            case 6:
                return colorScheme.o;
            case 7:
                return colorScheme.x;
            case 8:
                return colorScheme.z;
            case 9:
                return colorScheme.b;
            case 10:
                return colorScheme.d;
            case 11:
            case 12:
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
            case 16:
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
            case 28:
            case 32:
            case 33:
            default:
                int i = Color.h;
                return Color.g;
            case 13:
                return colorScheme.g;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                return colorScheme.i;
            case 17:
                return colorScheme.q;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                return colorScheme.s;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                return colorScheme.k;
            case 20:
                return colorScheme.m;
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                return colorScheme.A;
            case 24:
                return colorScheme.B;
            case 25:
                return colorScheme.a;
            case 26:
                return colorScheme.c;
            case 29:
                return colorScheme.C;
            case 30:
                return colorScheme.f;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return colorScheme.h;
            case 34:
                return colorScheme.p;
            case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                return colorScheme.D;
            case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                return colorScheme.F;
            case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                return colorScheme.G;
            case 38:
                return colorScheme.H;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                return colorScheme.I;
            case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                return colorScheme.J;
            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                return colorScheme.E;
            case 42:
                return colorScheme.t;
            case 43:
                return colorScheme.r;
            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                return colorScheme.j;
            case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                return colorScheme.l;
        }
    }

    public static final long d(ColorSchemeKeyTokens colorSchemeKeyTokens, Composer composer) {
        return c(MaterialTheme.a(composer), colorSchemeKeyTokens);
    }

    public static ColorScheme e(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, int i, int i2) {
        long j33 = (i & 1) != 0 ? ColorLightTokens.t : j;
        return new ColorScheme(j33, (i & 2) != 0 ? ColorLightTokens.j : j2, (i & 4) != 0 ? ColorLightTokens.u : j3, (i & 8) != 0 ? ColorLightTokens.k : j4, (i & 16) != 0 ? ColorLightTokens.e : j5, (i & 32) != 0 ? ColorLightTokens.w : j6, (i & 64) != 0 ? ColorLightTokens.l : j7, (i & 128) != 0 ? ColorLightTokens.x : j8, (i & 256) != 0 ? ColorLightTokens.m : j9, (i & 512) != 0 ? ColorLightTokens.H : j10, (i & 1024) != 0 ? ColorLightTokens.p : j11, (i & 2048) != 0 ? ColorLightTokens.I : j12, (i & 4096) != 0 ? ColorLightTokens.q : j13, (i & 8192) != 0 ? ColorLightTokens.a : j14, (i & 16384) != 0 ? ColorLightTokens.g : j15, (32768 & i) != 0 ? ColorLightTokens.y : j16, (65536 & i) != 0 ? ColorLightTokens.n : j17, (131072 & i) != 0 ? ColorLightTokens.G : j18, (262144 & i) != 0 ? ColorLightTokens.o : j19, (524288 & i) != 0 ? j33 : j20, (1048576 & i) != 0 ? ColorLightTokens.f : j21, (2097152 & i) != 0 ? ColorLightTokens.d : j22, ColorLightTokens.b, ColorLightTokens.h, ColorLightTokens.c, ColorLightTokens.i, (67108864 & i) != 0 ? ColorLightTokens.r : j23, (134217728 & i) != 0 ? ColorLightTokens.s : j24, (268435456 & i) != 0 ? ColorLightTokens.v : j25, (536870912 & i) != 0 ? ColorLightTokens.z : j26, (i2 & 8) != 0 ? ColorLightTokens.F : j32, (1073741824 & i) != 0 ? ColorLightTokens.A : j27, (i & Integer.MIN_VALUE) != 0 ? ColorLightTokens.B : j28, (i2 & 1) != 0 ? ColorLightTokens.C : j29, (i2 & 2) != 0 ? ColorLightTokens.D : j30, (i2 & 4) != 0 ? ColorLightTokens.E : j31);
    }

    public static final long f(ColorScheme colorScheme, float f) {
        return Dp.a(f, 0.0f) ? colorScheme.p : ColorKt.e(Color.b(((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f, colorScheme.t), colorScheme.p);
    }
}
