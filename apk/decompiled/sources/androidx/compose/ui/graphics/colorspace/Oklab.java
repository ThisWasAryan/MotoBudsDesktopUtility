package androidx.compose.ui.graphics.colorspace;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Oklab;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Oklab extends ColorSpace {
    public static final float[] d;
    public static final float[] e;
    public static final float[] f;
    public static final float[] g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Oklab$Companion;", "", "", "InverseM1", "[F", "InverseM2", "M1", "M2", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        float[] fArrE = ColorSpaceKt.e(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, ColorSpaceKt.b(Adaptation.b.a, Illuminant.b.a(), Illuminant.d.a()));
        d = fArrE;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        e = fArr;
        f = ColorSpaceKt.d(fArrE);
        g = ColorSpaceKt.d(fArr);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] a(float[] fArr) {
        ColorSpaceKt.f(d, fArr);
        fArr[0] = Math.signum(fArr[0]) * ((float) Math.pow(Math.abs(fArr[0]), 0.3333333432674408d));
        fArr[1] = Math.signum(fArr[1]) * ((float) Math.pow(Math.abs(fArr[1]), 0.3333333432674408d));
        fArr[2] = Math.signum(fArr[2]) * ((float) Math.pow(Math.abs(fArr[2]), 0.3333333432674408d));
        ColorSpaceKt.f(e, fArr);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float b(int i) {
        return i == 0 ? 1.0f : 0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float c(int i) {
        return i == 0 ? 0.0f : -0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long e(float f2, float f3, float f4) {
        float fB = RangesKt.b(f2, 0.0f, 1.0f);
        float fB2 = RangesKt.b(f3, -0.5f, 0.5f);
        float fB3 = RangesKt.b(f4, -0.5f, 0.5f);
        float[] fArr = g;
        float fG = ColorSpaceKt.g(fB, fB2, fB3, fArr);
        float fH = ColorSpaceKt.h(fB, fB2, fB3, fArr);
        float fI = ColorSpaceKt.i(fB, fB2, fB3, fArr);
        float f5 = fG * fG * fG;
        float f6 = fH * fH * fH;
        float f7 = fI * fI * fI;
        float[] fArr2 = f;
        float fG2 = ColorSpaceKt.g(f5, f6, f7, fArr2);
        float fH2 = ColorSpaceKt.h(f5, f6, f7, fArr2);
        return (((long) Float.floatToRawIntBits(fG2)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fH2)));
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] f(float[] fArr) {
        fArr[0] = RangesKt.b(fArr[0], 0.0f, 1.0f);
        fArr[1] = RangesKt.b(fArr[1], -0.5f, 0.5f);
        fArr[2] = RangesKt.b(fArr[2], -0.5f, 0.5f);
        ColorSpaceKt.f(g, fArr);
        float f2 = fArr[0];
        fArr[0] = f2 * f2 * f2;
        float f3 = fArr[1];
        fArr[1] = f3 * f3 * f3;
        float f4 = fArr[2];
        fArr[2] = f4 * f4 * f4;
        ColorSpaceKt.f(f, fArr);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float g(float f2, float f3, float f4) {
        float fB = RangesKt.b(f2, 0.0f, 1.0f);
        float fB2 = RangesKt.b(f3, -0.5f, 0.5f);
        float fB3 = RangesKt.b(f4, -0.5f, 0.5f);
        float[] fArr = g;
        float fG = ColorSpaceKt.g(fB, fB2, fB3, fArr);
        float fH = ColorSpaceKt.h(fB, fB2, fB3, fArr);
        float fI = ColorSpaceKt.i(fB, fB2, fB3, fArr);
        return ColorSpaceKt.i(fG * fG * fG, fH * fH * fH, fI * fI * fI, f);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long h(float f2, float f3, float f4, float f5, ColorSpace colorSpace) {
        float[] fArr = d;
        float fG = ColorSpaceKt.g(f2, f3, f4, fArr);
        float fH = ColorSpaceKt.h(f2, f3, f4, fArr);
        float fI = ColorSpaceKt.i(f2, f3, f4, fArr);
        float fSignum = Math.signum(fG) * ((float) Math.pow(Math.abs(fG), 0.3333333432674408d));
        float fSignum2 = Math.signum(fH) * ((float) Math.pow(Math.abs(fH), 0.3333333432674408d));
        float fSignum3 = Math.signum(fI) * ((float) Math.pow(Math.abs(fI), 0.3333333432674408d));
        float[] fArr2 = e;
        return ColorKt.a(ColorSpaceKt.g(fSignum, fSignum2, fSignum3, fArr2), ColorSpaceKt.h(fSignum, fSignum2, fSignum3, fArr2), ColorSpaceKt.i(fSignum, fSignum2, fSignum3, fArr2), f5, colorSpace);
    }
}
