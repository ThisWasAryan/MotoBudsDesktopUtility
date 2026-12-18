package androidx.compose.ui.graphics.colorspace;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.ColorKt;
import defpackage.zb;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector;", "", "Companion", "RgbConnector", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class Connector {
    public static final Connector$Companion$identity$1 e;
    public static final Connector f;
    public static final Connector g;
    public final ColorSpace a;
    public final ColorSpace b;
    public final ColorSpace c;
    public final float[] d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector$Companion;", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector$RgbConnector;", "Landroidx/compose/ui/graphics/colorspace/Connector;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class RgbConnector extends Connector {
        public final Rgb h;
        public final Rgb i;
        public final float[] j;

        public RgbConnector(Rgb rgb, Rgb rgb2) {
            float[] fArrE;
            super(rgb2, rgb, rgb2, null);
            this.h = rgb;
            this.i = rgb2;
            float[] fArr = Adaptation.b.a;
            WhitePoint whitePoint = rgb.d;
            float[] fArr2 = rgb.i;
            WhitePoint whitePoint2 = rgb2.d;
            float[] fArr3 = rgb2.j;
            if (ColorSpaceKt.c(whitePoint, whitePoint2)) {
                fArrE = ColorSpaceKt.e(fArr3, fArr2);
            } else {
                float[] fArrA = whitePoint.a();
                float[] fArrA2 = whitePoint2.a();
                WhitePoint whitePoint3 = Illuminant.b;
                boolean zC = ColorSpaceKt.c(whitePoint, whitePoint3);
                float[] fArr4 = Illuminant.e;
                fArrE = ColorSpaceKt.e(ColorSpaceKt.c(whitePoint2, whitePoint3) ? fArr3 : ColorSpaceKt.d(ColorSpaceKt.e(ColorSpaceKt.b(fArr, fArrA2, Arrays.copyOf(fArr4, 3)), rgb2.i)), zC ? fArr2 : ColorSpaceKt.e(ColorSpaceKt.b(fArr, fArrA, Arrays.copyOf(fArr4, 3)), fArr2));
            }
            this.j = fArrE;
        }

        @Override // androidx.compose.ui.graphics.colorspace.Connector
        public final long a(float f, float f2, float f3, float f4) {
            zb zbVar = this.h.p;
            float fD = (float) zbVar.d(f);
            float fD2 = (float) zbVar.d(f2);
            float fD3 = (float) zbVar.d(f3);
            float[] fArr = this.j;
            float fG = ColorSpaceKt.g(fD, fD2, fD3, fArr);
            float fH = ColorSpaceKt.h(fD, fD2, fD3, fArr);
            float fI = ColorSpaceKt.i(fD, fD2, fD3, fArr);
            Rgb rgb = this.i;
            float fD4 = (float) rgb.m.d(fG);
            zb zbVar2 = rgb.m;
            return ColorKt.a(fD4, (float) zbVar2.d(fH), (float) zbVar2.d(fI), f4, rgb);
        }
    }

    static {
        Rgb rgb = ColorSpaces.c;
        e = new Connector$Companion$identity$1(rgb, rgb, 1);
        Oklab oklab = ColorSpaces.t;
        f = new Connector(rgb, oklab, 0);
        g = new Connector(oklab, rgb, 0);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Illegal instructions before constructor call */
    public Connector(ColorSpace colorSpace, ColorSpace colorSpace2, int i) {
        float[] fArr;
        ColorSpace colorSpaceA = ColorModel.a(colorSpace.b, 12884901888L) ? ColorSpaceKt.a(colorSpace) : colorSpace;
        ColorSpace colorSpaceA2 = ColorModel.a(colorSpace2.b, 12884901888L) ? ColorSpaceKt.a(colorSpace2) : colorSpace2;
        if (i == 3) {
            boolean zA = ColorModel.a(colorSpace.b, 12884901888L);
            boolean zA2 = ColorModel.a(colorSpace2.b, 12884901888L);
            if (!(zA && zA2) && (zA || zA2)) {
                WhitePoint whitePoint = ((Rgb) (zA ? colorSpace : colorSpace2)).d;
                float[] fArrA = Illuminant.e;
                float[] fArrA2 = zA ? whitePoint.a() : fArrA;
                fArrA = zA2 ? whitePoint.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            } else {
                fArr = null;
            }
        } else {
            fArr = null;
        }
        this(colorSpace2, colorSpaceA, colorSpaceA2, fArr);
    }

    public long a(float f2, float f3, float f4, float f5) {
        ColorSpace colorSpace = this.b;
        long jE = colorSpace.e(f2, f3, f4);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE & 4294967295L));
        float fG = colorSpace.g(f2, f3, f4);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fG *= fArr[2];
        }
        float f6 = fIntBitsToFloat2;
        float f7 = fIntBitsToFloat;
        return this.c.h(f7, f6, fG, f5, this.a);
    }

    public Connector(ColorSpace colorSpace, ColorSpace colorSpace2, ColorSpace colorSpace3, float[] fArr) {
        this.a = colorSpace;
        this.b = colorSpace2;
        this.c = colorSpace3;
        this.d = fArr;
    }
}
