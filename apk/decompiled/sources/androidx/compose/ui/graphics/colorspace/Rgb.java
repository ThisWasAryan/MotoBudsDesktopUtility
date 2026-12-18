package androidx.compose.ui.graphics.colorspace;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.TransferParameters;
import defpackage.j;
import defpackage.yb;
import defpackage.zb;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Rgb;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Rgb extends ColorSpace {
    public static final yb r = new yb(1);
    public final WhitePoint d;
    public final float e;
    public final float f;
    public final TransferParameters g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final DoubleFunction k;
    public final Function1 l;
    public final zb m;
    public final DoubleFunction n;
    public final Function1 o;
    public final zb p;
    public final boolean q;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Rgb$Companion;", "", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "DoubleIdentity", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static float a(float[] fArr) {
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = fArr[3];
            float f5 = fArr[4];
            float f6 = fArr[5];
            float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
            return f7 < 0.0f ? -f7 : f7;
        }

        public static float b(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x020e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0213  */
    /* JADX WARN: Code duplicated, block: B:47:0x0217  */
    /* JADX WARN: Code duplicated, block: B:53:0x0235  */
    /* JADX WARN: Code duplicated, block: B:56:0x023e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0252  */
    /* JADX WARN: Code duplicated, block: B:65:0x026a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0284  */
    /* JADX WARN: Code duplicated, block: B:77:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0286 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public Rgb(String str, float[] fArr, WhitePoint whitePoint, float[] fArr2, DoubleFunction doubleFunction, DoubleFunction doubleFunction2, float f, float f2, TransferParameters transferParameters, int i) {
        int i2;
        float f3;
        float f4;
        boolean z;
        float[] fArr3;
        Rgb rgb;
        double d;
        int i3;
        super(12884901888L, i, str);
        this.d = whitePoint;
        this.e = f;
        this.f = f2;
        this.g = transferParameters;
        this.k = doubleFunction;
        this.l = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$oetf$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                double dDoubleValue = ((Number) obj).doubleValue();
                Rgb rgb2 = this.g;
                return Double.valueOf(RangesKt.a(rgb2.k.d(dDoubleValue), rgb2.e, rgb2.f));
            }
        };
        this.m = new zb(this, 0);
        this.n = doubleFunction2;
        this.o = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$eotf$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                double dDoubleValue = ((Number) obj).doubleValue();
                Rgb rgb2 = this.g;
                return Double.valueOf(rgb2.n.d(RangesKt.a(dDoubleValue, rgb2.e, rgb2.f)));
            }
        };
        this.p = new zb(this, 1);
        if (fArr.length != 6 && fArr.length != 9) {
            j.x("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f >= f2) {
            yb.l("Invalid range: min=", f, ", max=", f2, "; min must be strictly < max");
            throw null;
        }
        float[] fArr4 = new float[6];
        if (fArr.length == 9) {
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = f5 + f6 + fArr[2];
            fArr4[0] = f5 / f7;
            fArr4[1] = f6 / f7;
            float f8 = fArr[3];
            float f9 = fArr[4];
            float f10 = f8 + f9 + fArr[5];
            fArr4[2] = f8 / f10;
            fArr4[3] = f9 / f10;
            float f11 = fArr[6];
            float f12 = fArr[7];
            float f13 = f11 + f12 + fArr[8];
            fArr4[4] = f11 / f13;
            fArr4[5] = f12 / f13;
        } else {
            System.arraycopy(fArr, 0, fArr4, 0, 6);
        }
        this.h = fArr4;
        if (fArr2 == null) {
            float f14 = fArr4[0];
            float f15 = fArr4[1];
            float f16 = fArr4[2];
            float f17 = fArr4[3];
            float f18 = fArr4[4];
            float f19 = fArr4[5];
            f3 = 1.0f;
            float f20 = whitePoint.a;
            i2 = 0;
            float f21 = whitePoint.b;
            float f22 = 1.0f - f14;
            float f23 = f22 / f15;
            float f24 = 1.0f - f16;
            float f25 = 1.0f - f18;
            float f26 = (1.0f - f20) / f21;
            float f27 = f14 / f15;
            float f28 = (f16 / f17) - f27;
            float f29 = (f20 / f21) - f27;
            float f30 = (f24 / f17) - f23;
            float f31 = (f18 / f19) - f27;
            float f32 = (((f26 - f23) * f28) - (f29 * f30)) / ((((f25 / f19) - f23) * f28) - (f30 * f31));
            float f33 = (f29 - (f31 * f32)) / f28;
            float f34 = (1.0f - f33) - f32;
            float f35 = f34 / f15;
            float f36 = f33 / f17;
            float f37 = f32 / f19;
            this.i = new float[]{f14 * f35, f34, (f22 - f15) * f35, f16 * f36, f33, (f24 - f17) * f36, f18 * f37, f32, (f25 - f19) * f37};
        } else {
            i2 = 0;
            f3 = 1.0f;
            if (fArr2.length != 9) {
                yb.i(fArr2.length, "Transform must have 9 entries! Has ");
                throw null;
            }
            this.i = fArr2;
        }
        this.j = ColorSpaceKt.d(this.i);
        float fA = Companion.a(fArr4);
        float[] fArr5 = ColorSpaces.a;
        if (fA / Companion.a(ColorSpaces.b) > 0.9f) {
            float[] fArr6 = ColorSpaces.a;
            float f38 = fArr4[i2];
            float f39 = fArr6[i2];
            float f40 = fArr4[1];
            float f41 = fArr6[1];
            float f42 = fArr4[2] - fArr6[2];
            float f43 = fArr4[3] - fArr6[3];
            float f44 = fArr4[4];
            float f45 = fArr6[4];
            float f46 = fArr4[5];
            float f47 = fArr6[5];
            f4 = 0.0f;
            float[] fArr7 = new float[6];
            fArr7[i2] = f38 - f39;
            fArr7[1] = f40 - f41;
            fArr7[2] = f42;
            fArr7[3] = f43;
            fArr7[4] = f44 - f45;
            fArr7[5] = f46 - f47;
            if (Companion.b(fArr7[i2], fArr7[1], f39 - f45, f41 - f47) < 0.0f || Companion.b(fArr6[i2] - fArr6[2], fArr6[1] - fArr6[3], fArr7[i2], fArr7[1]) < 0.0f || Companion.b(fArr7[2], fArr7[3], fArr6[2] - fArr6[i2], fArr6[3] - fArr6[1]) < 0.0f || Companion.b(fArr6[2] - fArr6[4], fArr6[3] - fArr6[5], fArr7[2], fArr7[3]) < 0.0f || Companion.b(fArr7[4], fArr7[5], fArr6[4] - fArr6[2], fArr6[5] - fArr6[3]) < 0.0f || Companion.b(fArr6[4] - fArr6[i2], fArr6[5] - fArr6[1], fArr7[4], fArr7[5]) < 0.0f) {
            }
            if (i != 0) {
                fArr3 = ColorSpaces.a;
                if (fArr4 == fArr3) {
                    i3 = i2;
                    while (true) {
                        if (i3 < 6) {
                            if (Float.compare(fArr4[i3], fArr3[i3]) != 0 || Math.abs(fArr4[i3] - fArr3[i3]) <= 0.001f) {
                                i3++;
                            }
                        } else if (ColorSpaceKt.c(whitePoint, Illuminant.d)) {
                            float[] fArr8 = ColorSpaces.a;
                            rgb = ColorSpaces.c;
                            d = 0.0d;
                            while (true) {
                                if (d <= 1.0d) {
                                    z = 1;
                                } else if (Math.abs(doubleFunction.d(d) - rgb.k.d(d)) > 0.001d) {
                                }
                                d += 0.00392156862745098d;
                            }
                        }
                    }
                } else if (ColorSpaceKt.c(whitePoint, Illuminant.d) && f == f4 && f2 == f3) {
                    float[] fArr9 = ColorSpaces.a;
                    rgb = ColorSpaces.c;
                    d = 0.0d;
                    while (true) {
                        if (d <= 1.0d) {
                            z = 1;
                        } else if (Math.abs(doubleFunction.d(d) - rgb.k.d(d)) > 0.001d && Math.abs(doubleFunction2.d(d) - rgb.n.d(d)) <= 0.001d) {
                            d += 0.00392156862745098d;
                        }
                    }
                }
                z = i2;
            } else {
                z = 1;
            }
            this.q = z;
        }
        f4 = 0.0f;
        int i4 = (f > f4 ? 1 : (f == f4 ? 0 : -1));
        if (i != 0) {
            fArr3 = ColorSpaces.a;
            if (fArr4 == fArr3) {
                i3 = i2;
                while (true) {
                    if (i3 < 6) {
                        if (Float.compare(fArr4[i3], fArr3[i3]) != 0) {
                        }
                        i3++;
                    } else if (ColorSpaceKt.c(whitePoint, Illuminant.d)) {
                        float[] fArr10 = ColorSpaces.a;
                        rgb = ColorSpaces.c;
                        d = 0.0d;
                        while (true) {
                            if (d <= 1.0d) {
                                z = 1;
                            } else if (Math.abs(doubleFunction.d(d) - rgb.k.d(d)) > 0.001d) {
                            }
                            d += 0.00392156862745098d;
                        }
                    }
                }
            } else if (ColorSpaceKt.c(whitePoint, Illuminant.d)) {
                float[] fArr11 = ColorSpaces.a;
                rgb = ColorSpaces.c;
                d = 0.0d;
                while (true) {
                    if (d <= 1.0d) {
                        z = 1;
                    } else if (Math.abs(doubleFunction.d(d) - rgb.k.d(d)) > 0.001d) {
                    }
                    d += 0.00392156862745098d;
                }
            }
            z = i2;
        } else {
            z = 1;
        }
        this.q = z;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] a(float[] fArr) {
        ColorSpaceKt.f(this.j, fArr);
        double d = fArr[0];
        zb zbVar = this.m;
        fArr[0] = (float) zbVar.d(d);
        fArr[1] = (float) zbVar.d(fArr[1]);
        fArr[2] = (float) zbVar.d(fArr[2]);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float b(int i) {
        return this.f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float c(int i) {
        return this.e;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getQ() {
        return this.q;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long e(float f, float f2, float f3) {
        double d = f;
        zb zbVar = this.p;
        float fD = (float) zbVar.d(d);
        float fD2 = (float) zbVar.d(f2);
        float fD3 = (float) zbVar.d(f3);
        float[] fArr = this.i;
        return (((long) Float.floatToRawIntBits(ColorSpaceKt.g(fD, fD2, fD3, fArr))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(ColorSpaceKt.h(fD, fD2, fD3, fArr))));
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Rgb.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Rgb rgb = (Rgb) obj;
        if (Float.compare(rgb.e, this.e) != 0 || Float.compare(rgb.f, this.f) != 0 || !Intrinsics.a(this.d, rgb.d) || !Arrays.equals(this.h, rgb.h)) {
            return false;
        }
        TransferParameters transferParameters = rgb.g;
        TransferParameters transferParameters2 = this.g;
        if (transferParameters2 != null) {
            return Intrinsics.a(transferParameters2, transferParameters);
        }
        if (transferParameters == null) {
            return true;
        }
        if (Intrinsics.a(this.k, rgb.k)) {
            return Intrinsics.a(this.n, rgb.n);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] f(float[] fArr) {
        double d = fArr[0];
        zb zbVar = this.p;
        fArr[0] = (float) zbVar.d(d);
        fArr[1] = (float) zbVar.d(fArr[1]);
        fArr[2] = (float) zbVar.d(fArr[2]);
        ColorSpaceKt.f(this.i, fArr);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float g(float f, float f2, float f3) {
        double d = f;
        zb zbVar = this.p;
        return ColorSpaceKt.i((float) zbVar.d(d), (float) zbVar.d(f2), (float) zbVar.d(f3), this.i);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long h(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        float[] fArr = this.j;
        float fG = ColorSpaceKt.g(f, f2, f3, fArr);
        float fH = ColorSpaceKt.h(f, f2, f3, fArr);
        float fI = ColorSpaceKt.i(f, f2, f3, fArr);
        zb zbVar = this.m;
        return ColorKt.a((float) zbVar.d(fG), (float) zbVar.d(fH), (float) zbVar.d(fI), f4, colorSpace);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        TransferParameters transferParameters = this.g;
        int iHashCode2 = iFloatToIntBits2 + (transferParameters != null ? transferParameters.hashCode() : 0);
        if (transferParameters != null) {
            return iHashCode2;
        }
        return this.n.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, final TransferParameters transferParameters, int i) {
        DoubleFunction doubleFunction;
        DoubleFunction doubleFunction2;
        double d = transferParameters.f;
        double d2 = transferParameters.g;
        if (d == 0.0d && d2 == 0.0d) {
            final int i2 = 0;
            doubleFunction = new DoubleFunction() { // from class: bc
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double d(double d3) {
                    int i3 = i2;
                    TransferParameters transferParameters2 = transferParameters;
                    switch (i3) {
                        case 0:
                            double d4 = transferParameters2.b;
                            double d5 = transferParameters2.c;
                            double d6 = transferParameters2.d;
                            return d3 >= transferParameters2.e * d6 ? (Math.pow(d3, 1.0d / transferParameters2.a) - d5) / d4 : d3 / d6;
                        case 1:
                            double d7 = transferParameters2.b;
                            double d8 = transferParameters2.c;
                            double d9 = transferParameters2.d;
                            return d3 >= transferParameters2.e * d9 ? (Math.pow(d3 - transferParameters2.f, 1.0d / transferParameters2.a) - d8) / d7 : (d3 - transferParameters2.g) / d9;
                        case 2:
                            double d10 = transferParameters2.b;
                            return d3 >= transferParameters2.e ? Math.pow((d10 * d3) + transferParameters2.c, transferParameters2.a) : transferParameters2.d * d3;
                        default:
                            double d11 = transferParameters2.b;
                            double d12 = transferParameters2.c;
                            double d13 = transferParameters2.d;
                            return d3 >= transferParameters2.e ? Math.pow((d11 * d3) + d12, transferParameters2.a) + transferParameters2.f : (d13 * d3) + transferParameters2.g;
                    }
                }
            };
        } else {
            final int i3 = 1;
            doubleFunction = new DoubleFunction() { // from class: bc
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double d(double d3) {
                    int i4 = i3;
                    TransferParameters transferParameters2 = transferParameters;
                    switch (i4) {
                        case 0:
                            double d4 = transferParameters2.b;
                            double d5 = transferParameters2.c;
                            double d6 = transferParameters2.d;
                            return d3 >= transferParameters2.e * d6 ? (Math.pow(d3, 1.0d / transferParameters2.a) - d5) / d4 : d3 / d6;
                        case 1:
                            double d7 = transferParameters2.b;
                            double d8 = transferParameters2.c;
                            double d9 = transferParameters2.d;
                            return d3 >= transferParameters2.e * d9 ? (Math.pow(d3 - transferParameters2.f, 1.0d / transferParameters2.a) - d8) / d7 : (d3 - transferParameters2.g) / d9;
                        case 2:
                            double d10 = transferParameters2.b;
                            return d3 >= transferParameters2.e ? Math.pow((d10 * d3) + transferParameters2.c, transferParameters2.a) : transferParameters2.d * d3;
                        default:
                            double d11 = transferParameters2.b;
                            double d12 = transferParameters2.c;
                            double d13 = transferParameters2.d;
                            return d3 >= transferParameters2.e ? Math.pow((d11 * d3) + d12, transferParameters2.a) + transferParameters2.f : (d13 * d3) + transferParameters2.g;
                    }
                }
            };
        }
        if (d == 0.0d && d2 == 0.0d) {
            final int i4 = 2;
            doubleFunction2 = new DoubleFunction() { // from class: bc
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double d(double d3) {
                    int i5 = i4;
                    TransferParameters transferParameters2 = transferParameters;
                    switch (i5) {
                        case 0:
                            double d4 = transferParameters2.b;
                            double d5 = transferParameters2.c;
                            double d6 = transferParameters2.d;
                            return d3 >= transferParameters2.e * d6 ? (Math.pow(d3, 1.0d / transferParameters2.a) - d5) / d4 : d3 / d6;
                        case 1:
                            double d7 = transferParameters2.b;
                            double d8 = transferParameters2.c;
                            double d9 = transferParameters2.d;
                            return d3 >= transferParameters2.e * d9 ? (Math.pow(d3 - transferParameters2.f, 1.0d / transferParameters2.a) - d8) / d7 : (d3 - transferParameters2.g) / d9;
                        case 2:
                            double d10 = transferParameters2.b;
                            return d3 >= transferParameters2.e ? Math.pow((d10 * d3) + transferParameters2.c, transferParameters2.a) : transferParameters2.d * d3;
                        default:
                            double d11 = transferParameters2.b;
                            double d12 = transferParameters2.c;
                            double d13 = transferParameters2.d;
                            return d3 >= transferParameters2.e ? Math.pow((d11 * d3) + d12, transferParameters2.a) + transferParameters2.f : (d13 * d3) + transferParameters2.g;
                    }
                }
            };
        } else {
            final int i5 = 3;
            doubleFunction2 = new DoubleFunction() { // from class: bc
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double d(double d3) {
                    int i6 = i5;
                    TransferParameters transferParameters2 = transferParameters;
                    switch (i6) {
                        case 0:
                            double d4 = transferParameters2.b;
                            double d5 = transferParameters2.c;
                            double d6 = transferParameters2.d;
                            return d3 >= transferParameters2.e * d6 ? (Math.pow(d3, 1.0d / transferParameters2.a) - d5) / d4 : d3 / d6;
                        case 1:
                            double d7 = transferParameters2.b;
                            double d8 = transferParameters2.c;
                            double d9 = transferParameters2.d;
                            return d3 >= transferParameters2.e * d9 ? (Math.pow(d3 - transferParameters2.f, 1.0d / transferParameters2.a) - d8) / d7 : (d3 - transferParameters2.g) / d9;
                        case 2:
                            double d10 = transferParameters2.b;
                            return d3 >= transferParameters2.e ? Math.pow((d10 * d3) + transferParameters2.c, transferParameters2.a) : transferParameters2.d * d3;
                        default:
                            double d11 = transferParameters2.b;
                            double d12 = transferParameters2.c;
                            double d13 = transferParameters2.d;
                            return d3 >= transferParameters2.e ? Math.pow((d11 * d3) + d12, transferParameters2.a) + transferParameters2.f : (d13 * d3) + transferParameters2.g;
                    }
                }
            };
        }
        this(str, fArr, whitePoint, null, doubleFunction, doubleFunction2, 0.0f, 1.0f, transferParameters, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Rgb(String str, float[] fArr, WhitePoint whitePoint, final double d, float f, float f2, int i) {
        DoubleFunction doubleFunction;
        DoubleFunction doubleFunction2 = r;
        if (d == 1.0d) {
            doubleFunction = doubleFunction2;
        } else {
            final int i2 = 0;
            doubleFunction = new DoubleFunction() { // from class: ac
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double d(double d2) {
                    switch (i2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final int i3 = 1;
            doubleFunction2 = new DoubleFunction() { // from class: ac
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double d(double d2) {
                    switch (i3) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        this(str, fArr, whitePoint, null, doubleFunction, doubleFunction2, f, f2, new TransferParameters(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
