package androidx.compose.ui.graphics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Oklab;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.util.MathHelpersKt;
import defpackage.h9;
import defpackage.j;
import defpackage.zb;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ColorKt {
    public static final long a(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        float fC = colorSpace.c(0);
        if (f <= colorSpace.b(0) && fC <= f) {
            float fC2 = colorSpace.c(1);
            if (f2 <= colorSpace.b(1) && fC2 <= f2) {
                float fC3 = colorSpace.c(2);
                if (f3 <= colorSpace.b(2) && fC3 <= f3 && 0.0f <= f4 && f4 <= 1.0f) {
                    if (colorSpace.getQ()) {
                        long j = (((long) ((((((int) ((f * 255.0f) + 0.5f)) << 16) | (((int) ((f4 * 255.0f) + 0.5f)) << 24)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((f3 * 255.0f) + 0.5f)))) & 4294967295L) << 32;
                        int i = Color.h;
                        return j;
                    }
                    if (((int) (colorSpace.b >> 32)) != 3) {
                        j.x("Color only works with ColorSpaces with 3 components");
                        return 0L;
                    }
                    int i2 = colorSpace.c;
                    if (i2 == -1) {
                        j.x("Unknown color space, please use a color space in ColorSpaces");
                        return 0L;
                    }
                    long jA = ((((long) Float16.a(f2)) & 65535) << 32) | ((((long) Float16.a(f)) & 65535) << 48) | ((((long) Float16.a(f3)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i2) & 63);
                    int i3 = Color.h;
                    return jA;
                }
            }
        }
        throw new IllegalArgumentException(("red = " + f + ", green = " + f2 + ", blue = " + f3 + ", alpha = " + f4 + " outside the range for " + colorSpace).toString());
    }

    public static final long b(int i) {
        long j = ((long) i) << 32;
        int i2 = Color.h;
        return j;
    }

    public static final long c(long j) {
        long j2 = (j & 4294967295L) << 32;
        int i = Color.h;
        return j2;
    }

    public static long d(int i, int i2, int i3) {
        return b(((i & 255) << 16) | (-16777216) | ((i2 & 255) << 8) | (i3 & 255));
    }

    public static final long e(long j, long j2) {
        float f;
        float f2;
        long jA = Color.a(j, Color.f(j2));
        float fD = Color.d(j2);
        float fD2 = Color.d(jA);
        float f3 = 1.0f - fD2;
        float f4 = (fD * f3) + fD2;
        float fH = Color.h(jA);
        float fH2 = Color.h(j2);
        float f5 = 0.0f;
        if (f4 == 0.0f) {
            f = 0.0f;
        } else {
            f = (((fH2 * fD) * f3) + (fH * fD2)) / f4;
        }
        float fG = Color.g(jA);
        float fG2 = Color.g(j2);
        if (f4 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fG2 * fD) * f3) + (fG * fD2)) / f4;
        }
        float fE = Color.e(jA);
        float fE2 = Color.e(j2);
        if (f4 != 0.0f) {
            f5 = (((fE2 * fD) * f3) + (fE * fD2)) / f4;
        }
        return a(f, f2, f5, f4, Color.f(j2));
    }

    public static final long f(long j, long j2, float f) {
        Oklab oklab = ColorSpaces.t;
        long jA = Color.a(j, oklab);
        long jA2 = Color.a(j2, oklab);
        float fD = Color.d(jA);
        float fH = Color.h(jA);
        float fG = Color.g(jA);
        float fE = Color.e(jA);
        float fD2 = Color.d(jA2);
        float fH2 = Color.h(jA2);
        float fG2 = Color.g(jA2);
        float fE2 = Color.e(jA2);
        return Color.a(a(MathHelpersKt.a(fH, fH2, f), MathHelpersKt.a(fG, fG2, f), MathHelpersKt.a(fE, fE2, f), MathHelpersKt.a(fD, fD2, f), oklab), Color.f(j2));
    }

    public static final float g(long j) {
        ColorSpace colorSpaceF = Color.f(j);
        if (!ColorModel.a(colorSpaceF.b, 12884901888L)) {
            h9.w(ColorModel.b(colorSpaceF.b), "The specified color must be encoded in an RGB color space. The supplied color space is ");
            return 0.0f;
        }
        zb zbVar = ((Rgb) colorSpaceF).p;
        double d = zbVar.d(Color.h(j));
        float fD = (float) ((zbVar.d(Color.e(j)) * 0.0722d) + (zbVar.d(Color.g(j)) * 0.7152d) + (d * 0.2126d));
        if (fD <= 0.0f) {
            return 0.0f;
        }
        if (fD >= 1.0f) {
            return 1.0f;
        }
        return fD;
    }

    public static final int h(long j) {
        float[] fArr = ColorSpaces.a;
        return (int) (Color.a(j, ColorSpaces.c) >>> 32);
    }
}
