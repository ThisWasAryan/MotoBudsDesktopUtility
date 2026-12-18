package androidx.compose.ui.graphics.colorspace;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Lab;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Lab extends ColorSpace {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Lab$Companion;", "", "", "A", "F", "B", "C", "D", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] a(float[] fArr) {
        float f = fArr[0];
        float[] fArr2 = Illuminant.e;
        float f2 = f / fArr2[0];
        float f3 = fArr[1] / fArr2[1];
        float f4 = fArr[2] / fArr2[2];
        float fPow = f2 > 0.008856452f ? (float) Math.pow(f2, 0.3333333432674408d) : (f2 * 7.787037f) + 0.13793103f;
        float fPow2 = f3 > 0.008856452f ? (float) Math.pow(f3, 0.3333333432674408d) : (f3 * 7.787037f) + 0.13793103f;
        float fPow3 = f4 > 0.008856452f ? (float) Math.pow(f4, 0.3333333432674408d) : (f4 * 7.787037f) + 0.13793103f;
        fArr[0] = RangesKt.b((116.0f * fPow2) - 16.0f, 0.0f, 100.0f);
        fArr[1] = RangesKt.b((fPow - fPow2) * 500.0f, -128.0f, 128.0f);
        fArr[2] = RangesKt.b((fPow2 - fPow3) * 200.0f, -128.0f, 128.0f);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float b(int i) {
        return i == 0 ? 100.0f : 128.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float c(int i) {
        return i == 0 ? 0.0f : -128.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long e(float f, float f2, float f3) {
        float fB = (RangesKt.b(f, 0.0f, 100.0f) + 16.0f) / 116.0f;
        float fB2 = (RangesKt.b(f2, -128.0f, 128.0f) * 0.002f) + fB;
        float f4 = fB2 > 0.20689656f ? fB2 * fB2 * fB2 : (fB2 - 0.13793103f) * 0.12841855f;
        float f5 = fB > 0.20689656f ? fB * fB * fB : (fB - 0.13793103f) * 0.12841855f;
        float[] fArr = Illuminant.e;
        float f6 = f4 * fArr[0];
        return (((long) Float.floatToRawIntBits(f5 * fArr[1])) & 4294967295L) | (((long) Float.floatToRawIntBits(f6)) << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] f(float[] fArr) {
        fArr[0] = RangesKt.b(fArr[0], 0.0f, 100.0f);
        fArr[1] = RangesKt.b(fArr[1], -128.0f, 128.0f);
        float fB = RangesKt.b(fArr[2], -128.0f, 128.0f);
        fArr[2] = fB;
        float f = (fArr[0] + 16.0f) / 116.0f;
        float f2 = (fArr[1] * 0.002f) + f;
        float f3 = f - (fB * 0.005f);
        float f4 = f2 > 0.20689656f ? f2 * f2 * f2 : (f2 - 0.13793103f) * 0.12841855f;
        float f5 = f > 0.20689656f ? f * f * f : (f - 0.13793103f) * 0.12841855f;
        float f6 = f3 > 0.20689656f ? f3 * f3 * f3 : (f3 - 0.13793103f) * 0.12841855f;
        float[] fArr2 = Illuminant.e;
        fArr[0] = f4 * fArr2[0];
        fArr[1] = f5 * fArr2[1];
        fArr[2] = f6 * fArr2[2];
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float g(float f, float f2, float f3) {
        float fB = ((RangesKt.b(f, 0.0f, 100.0f) + 16.0f) / 116.0f) - (RangesKt.b(f3, -128.0f, 128.0f) * 0.005f);
        return (fB > 0.20689656f ? fB * fB * fB : 0.12841855f * (fB - 0.13793103f)) * Illuminant.e[2];
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long h(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        float[] fArr = Illuminant.e;
        float f5 = f / fArr[0];
        float f6 = f2 / fArr[1];
        float f7 = f3 / fArr[2];
        float fPow = f5 > 0.008856452f ? (float) Math.pow(f5, 0.3333333432674408d) : (f5 * 7.787037f) + 0.13793103f;
        float fPow2 = f6 > 0.008856452f ? (float) Math.pow(f6, 0.3333333432674408d) : (f6 * 7.787037f) + 0.13793103f;
        return ColorKt.a(RangesKt.b((116.0f * fPow2) - 16.0f, 0.0f, 100.0f), RangesKt.b((fPow - fPow2) * 500.0f, -128.0f, 128.0f), RangesKt.b((fPow2 - (f7 > 0.008856452f ? (float) Math.pow(f7, 0.3333333432674408d) : (f7 * 7.787037f) + 0.13793103f)) * 200.0f, -128.0f, 128.0f), f4, colorSpace);
    }
}
