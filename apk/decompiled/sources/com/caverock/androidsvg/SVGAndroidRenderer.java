package com.caverock.androidsvg;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class SVGAndroidRenderer {
    public static HashSet g;
    public final Canvas a;
    public SVG b;
    public RendererState c;
    public Stack d;
    public Stack e;
    public Stack f;

    /* JADX INFO: renamed from: com.caverock.androidsvg.SVGAndroidRenderer$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[SVG.Style.LineJoin.values().length];
            c = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[SVG.Style.LineCap.values().length];
            b = iArr2;
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[1] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[2] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[PreserveAspectRatio.Alignment.values().length];
            a = iArr3;
            try {
                iArr3[2] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[5] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[8] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[3] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[6] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[9] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[4] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[7] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class MarkerPositionCalculator implements SVG.PathInterface {
        public final ArrayList a;
        public float b;
        public float c;
        public MarkerVector d;
        public boolean e;
        public boolean f;
        public int g;
        public boolean h;

        public MarkerPositionCalculator(SVGAndroidRenderer sVGAndroidRenderer, SVG.PathDefinition pathDefinition) {
            ArrayList arrayList = new ArrayList();
            this.a = arrayList;
            this.d = null;
            this.e = false;
            this.f = true;
            this.g = -1;
            if (pathDefinition == null) {
                return;
            }
            pathDefinition.h(this);
            if (this.h) {
                this.d.b((MarkerVector) arrayList.get(this.g));
                arrayList.set(this.g, this.d);
                this.h = false;
            }
            MarkerVector markerVector = this.d;
            if (markerVector != null) {
                arrayList.add(markerVector);
            }
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void a(float f, float f2) {
            boolean z = this.h;
            ArrayList arrayList = this.a;
            if (z) {
                this.d.b((MarkerVector) arrayList.get(this.g));
                arrayList.set(this.g, this.d);
                this.h = false;
            }
            MarkerVector markerVector = this.d;
            if (markerVector != null) {
                arrayList.add(markerVector);
            }
            this.b = f;
            this.c = f2;
            this.d = new MarkerVector(f, f2, 0.0f, 0.0f);
            this.g = arrayList.size();
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
            if (this.f || this.e) {
                this.d.a(f, f2);
                this.a.add(this.d);
                this.e = false;
            }
            this.d = new MarkerVector(f5, f6, f5 - f3, f6 - f4);
            this.h = false;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void c(float f, float f2) {
            this.d.a(f, f2);
            this.a.add(this.d);
            MarkerVector markerVector = this.d;
            this.d = new MarkerVector(f, f2, f - markerVector.a, f2 - markerVector.b);
            this.h = false;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void close() {
            this.a.add(this.d);
            c(this.b, this.c);
            this.h = true;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void d(float f, float f2, float f3, float f4) {
            this.d.a(f, f2);
            this.a.add(this.d);
            this.d = new MarkerVector(f3, f4, f3 - f, f4 - f2);
            this.h = false;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void e(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            this.e = true;
            this.f = false;
            MarkerVector markerVector = this.d;
            SVGAndroidRenderer.a(markerVector.a, markerVector.b, f, f2, f3, z, z2, f4, f5, this);
            this.f = true;
            this.h = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class MarkerVector {
        public final float a;
        public final float b;
        public float c;
        public float d;
        public boolean e = false;

        public MarkerVector(float f, float f2, float f3, float f4) {
            this.c = 0.0f;
            this.d = 0.0f;
            this.a = f;
            this.b = f2;
            double dSqrt = Math.sqrt((f4 * f4) + (f3 * f3));
            if (dSqrt != 0.0d) {
                this.c = (float) (((double) f3) / dSqrt);
                this.d = (float) (((double) f4) / dSqrt);
            }
        }

        public final void a(float f, float f2) {
            float f3 = f - this.a;
            float f4 = f2 - this.b;
            double dSqrt = Math.sqrt((f4 * f4) + (f3 * f3));
            if (dSqrt != 0.0d) {
                f3 = (float) (((double) f3) / dSqrt);
                f4 = (float) (((double) f4) / dSqrt);
            }
            float f5 = this.c;
            if (f3 != (-f5) || f4 != (-this.d)) {
                this.c = f5 + f3;
                this.d += f4;
            } else {
                this.e = true;
                this.c = -f4;
                this.d = f3;
            }
        }

        public final void b(MarkerVector markerVector) {
            float f = markerVector.c;
            float f2 = this.c;
            if (f == (-f2)) {
                float f3 = markerVector.d;
                if (f3 == (-this.d)) {
                    this.e = true;
                    this.c = -f3;
                    this.d = markerVector.c;
                    return;
                }
            }
            this.c = f2 + f;
            this.d += markerVector.d;
        }

        public final String toString() {
            return "(" + this.a + "," + this.b + " " + this.c + "," + this.d + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class PathConverter implements SVG.PathInterface {
        public final Path a = new Path();
        public float b;
        public float c;

        public PathConverter(SVG.PathDefinition pathDefinition) {
            if (pathDefinition == null) {
                return;
            }
            pathDefinition.h(this);
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void a(float f, float f2) {
            this.a.moveTo(f, f2);
            this.b = f;
            this.c = f2;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
            this.a.cubicTo(f, f2, f3, f4, f5, f6);
            this.b = f5;
            this.c = f6;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void c(float f, float f2) {
            this.a.lineTo(f, f2);
            this.b = f;
            this.c = f2;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void close() {
            this.a.close();
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void d(float f, float f2, float f3, float f4) {
            this.a.quadTo(f, f2, f3, f4);
            this.b = f3;
            this.c = f4;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void e(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            SVGAndroidRenderer.a(this.b, this.c, f, f2, f3, z, z2, f4, f5, this);
            this.b = f4;
            this.c = f5;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class PathTextDrawer extends PlainTextDrawer {
        public final Path d;

        public PathTextDrawer(Path path, float f) {
            super(f, 0.0f);
            this.d = path;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.PlainTextDrawer, com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final void b(String str) {
            SVGAndroidRenderer sVGAndroidRenderer = SVGAndroidRenderer.this;
            if (sVGAndroidRenderer.V()) {
                RendererState rendererState = sVGAndroidRenderer.c;
                if (rendererState.b) {
                    sVGAndroidRenderer.a.drawTextOnPath(str, this.d, this.a, this.b, rendererState.d);
                }
                RendererState rendererState2 = sVGAndroidRenderer.c;
                if (rendererState2.c) {
                    sVGAndroidRenderer.a.drawTextOnPath(str, this.d, this.a, this.b, rendererState2.e);
                }
            }
            this.a = sVGAndroidRenderer.c.d.measureText(str) + this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class PlainTextDrawer extends TextProcessor {
        public float a;
        public float b;

        public PlainTextDrawer(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public void b(String str) {
            SVGAndroidRenderer sVGAndroidRenderer = SVGAndroidRenderer.this;
            Canvas canvas = sVGAndroidRenderer.a;
            if (sVGAndroidRenderer.V()) {
                RendererState rendererState = sVGAndroidRenderer.c;
                if (rendererState.b) {
                    canvas.drawText(str, this.a, this.b, rendererState.d);
                }
                RendererState rendererState2 = sVGAndroidRenderer.c;
                if (rendererState2.c) {
                    canvas.drawText(str, this.a, this.b, rendererState2.e);
                }
            }
            this.a = sVGAndroidRenderer.c.d.measureText(str) + this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class PlainTextToPath extends TextProcessor {
        public float a;
        public final float b;
        public final Path c;

        public PlainTextToPath(float f, float f2, Path path) {
            this.a = f;
            this.b = f2;
            this.c = path;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final boolean a(SVG.TextContainer textContainer) {
            if (!(textContainer instanceof SVG.TextPath)) {
                return true;
            }
            Log.w("SVGAndroidRenderer", "Using <textPath> elements in a clip path is not supported.");
            return false;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final void b(String str) {
            String str2;
            SVGAndroidRenderer sVGAndroidRenderer = SVGAndroidRenderer.this;
            if (sVGAndroidRenderer.V()) {
                Path path = new Path();
                str2 = str;
                sVGAndroidRenderer.c.d.getTextPath(str2, 0, str.length(), this.a, this.b, path);
                this.c.addPath(path);
            } else {
                str2 = str;
            }
            this.a = sVGAndroidRenderer.c.d.measureText(str2) + this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class TextBoundsCalculator extends TextProcessor {
        public float a;
        public final float b;
        public final RectF c = new RectF();

        public TextBoundsCalculator(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final boolean a(SVG.TextContainer textContainer) {
            if (!(textContainer instanceof SVG.TextPath)) {
                return true;
            }
            SVG.TextPath textPath = (SVG.TextPath) textContainer;
            SVG.SvgElementBase svgElementBaseI = textContainer.a.i(textPath.n);
            if (svgElementBaseI == null) {
                SVGAndroidRenderer.o("TextPath path reference '%s' not found", textPath.n);
                return false;
            }
            SVG.Path path = (SVG.Path) svgElementBaseI;
            PathConverter pathConverter = new PathConverter(path.o);
            Matrix matrix = path.n;
            Path path2 = pathConverter.a;
            if (matrix != null) {
                path2.transform(matrix);
            }
            RectF rectF = new RectF();
            path2.computeBounds(rectF, true);
            this.c.union(rectF);
            return false;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final void b(String str) {
            SVGAndroidRenderer sVGAndroidRenderer = SVGAndroidRenderer.this;
            if (sVGAndroidRenderer.V()) {
                Rect rect = new Rect();
                sVGAndroidRenderer.c.d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.a, this.b);
                this.c.union(rectF);
            }
            this.a = sVGAndroidRenderer.c.d.measureText(str) + this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public abstract class TextProcessor {
        public boolean a(SVG.TextContainer textContainer) {
            return true;
        }

        public abstract void b(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class TextWidthCalculator extends TextProcessor {
        public float a = 0.0f;

        public TextWidthCalculator() {
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final void b(String str) {
            this.a = SVGAndroidRenderer.this.c.d.measureText(str) + this.a;
        }
    }

    public SVGAndroidRenderer(Canvas canvas) {
        this.a = canvas;
    }

    public static void N(RendererState rendererState, boolean z, SVG.SvgPaint svgPaint) {
        int i;
        SVG.Style style = rendererState.a;
        float fFloatValue = (z ? style.i : style.k).floatValue();
        if (svgPaint instanceof SVG.Colour) {
            i = ((SVG.Colour) svgPaint).f;
        } else if (!(svgPaint instanceof SVG.CurrentColor)) {
            return;
        } else {
            i = rendererState.a.s.f;
        }
        int i2 = i(i, fFloatValue);
        if (z) {
            rendererState.d.setColor(i2);
        } else {
            rendererState.e.setColor(i2);
        }
    }

    public static void a(float f, float f2, float f3, float f4, float f5, boolean z, boolean z2, float f6, float f7, SVG.PathInterface pathInterface) {
        if (f == f6 && f2 == f7) {
            return;
        }
        if (f3 == 0.0f || f4 == 0.0f) {
            pathInterface.c(f6, f7);
            return;
        }
        float fAbs = Math.abs(f3);
        float fAbs2 = Math.abs(f4);
        double radians = Math.toRadians(((double) f5) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d = ((double) (f - f6)) / 2.0d;
        double d2 = ((double) (f2 - f7)) / 2.0d;
        double d3 = (dSin * d2) + (dCos * d);
        double d4 = (dCos * d2) + ((-dSin) * d);
        double d5 = fAbs * fAbs;
        double d6 = fAbs2 * fAbs2;
        double d7 = d3 * d3;
        double d8 = d4 * d4;
        double d9 = (d8 / d6) + (d7 / d5);
        if (d9 > 0.99999d) {
            double dSqrt = Math.sqrt(d9) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d5 = fAbs * fAbs;
            d6 = fAbs2 * fAbs2;
        }
        double d10 = z == z2 ? -1.0d : 1.0d;
        double d11 = d5 * d6;
        double d12 = d5 * d8;
        double d13 = d6 * d7;
        double d14 = ((d11 - d12) - d13) / (d12 + d13);
        if (d14 < 0.0d) {
            d14 = 0.0d;
        }
        double dSqrt2 = Math.sqrt(d14) * d10;
        double d15 = fAbs;
        double d16 = fAbs2;
        double d17 = ((d15 * d4) / d16) * dSqrt2;
        double d18 = dSqrt2 * (-((d16 * d3) / d15));
        double d19 = ((dCos * d17) - (dSin * d18)) + (((double) (f + f6)) / 2.0d);
        double d20 = (dCos * d18) + (dSin * d17) + (((double) (f2 + f7)) / 2.0d);
        double d21 = (d3 - d17) / d15;
        double d22 = (d4 - d18) / d16;
        double d23 = ((-d3) - d17) / d15;
        double d24 = ((-d4) - d18) / d16;
        double d25 = (d22 * d22) + (d21 * d21);
        double dAcos = Math.acos(d21 / Math.sqrt(d25)) * (d22 < 0.0d ? -1.0d : 1.0d);
        double dSqrt3 = Math.sqrt(((d24 * d24) + (d23 * d23)) * d25);
        double d26 = (d22 * d24) + (d21 * d23);
        double d27 = d26 / dSqrt3;
        double dAcos2 = ((d21 * d24) - (d22 * d23) < 0.0d ? -1.0d : 1.0d) * (d27 < -1.0d ? 3.141592653589793d : d27 > 1.0d ? 0.0d : Math.acos(d27));
        if (!z2 && dAcos2 > 0.0d) {
            dAcos2 -= 6.283185307179586d;
        } else if (z2 && dAcos2 < 0.0d) {
            dAcos2 += 6.283185307179586d;
        }
        double d28 = dAcos2 % 6.283185307179586d;
        double d29 = dAcos % 6.283185307179586d;
        int iCeil = (int) Math.ceil((Math.abs(d28) * 2.0d) / 3.141592653589793d);
        double d30 = d28 / ((double) iCeil);
        double d31 = d30 / 2.0d;
        double dSin2 = (Math.sin(d31) * 1.3333333333333333d) / (Math.cos(d31) + 1.0d);
        int i = iCeil * 6;
        float[] fArr = new float[i];
        int i2 = 0;
        int i3 = 0;
        while (i2 < iCeil) {
            double d32 = d29;
            double d33 = (((double) i2) * d30) + d32;
            double dCos2 = Math.cos(d33);
            double dSin3 = Math.sin(d33);
            int i4 = i2;
            int i5 = i3;
            fArr[i5] = (float) (dCos2 - (dSin2 * dSin3));
            fArr[i3 + 1] = (float) ((dCos2 * dSin2) + dSin3);
            double d34 = d33 + d30;
            double dCos3 = Math.cos(d34);
            double dSin4 = Math.sin(d34);
            fArr[i5 + 2] = (float) ((dSin2 * dSin4) + dCos3);
            fArr[i5 + 3] = (float) (dSin4 - (dSin2 * dCos3));
            fArr[i5 + 4] = (float) dCos3;
            i3 = i5 + 6;
            fArr[i5 + 5] = (float) dSin4;
            i2 = i4 + 1;
            d29 = d32;
            iCeil = iCeil;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f5);
        matrix.postTranslate((float) d19, (float) d20);
        matrix.mapPoints(fArr);
        fArr[i - 2] = f6;
        fArr[i - 1] = f7;
        for (int i6 = 0; i6 < i; i6 += 6) {
            pathInterface.b(fArr[i6], fArr[i6 + 1], fArr[i6 + 2], fArr[i6 + 3], fArr[i6 + 4], fArr[i6 + 5]);
        }
    }

    public static SVG.Box c(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new SVG.Box(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r6 != 9) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Matrix e(com.caverock.androidsvg.SVG.Box r9, com.caverock.androidsvg.SVG.Box r10, com.caverock.androidsvg.PreserveAspectRatio r11) {
        /*
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r11 == 0) goto L8c
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = r11.a
            if (r1 != 0) goto Ld
            goto L8c
        Ld:
            float r2 = r9.c
            float r3 = r10.c
            float r2 = r2 / r3
            float r3 = r9.d
            float r4 = r10.d
            float r3 = r3 / r4
            float r4 = r10.a
            float r4 = -r4
            float r5 = r10.b
            float r5 = -r5
            com.caverock.androidsvg.PreserveAspectRatio r6 = com.caverock.androidsvg.PreserveAspectRatio.c
            boolean r6 = r11.equals(r6)
            if (r6 == 0) goto L33
            float r10 = r9.a
            float r9 = r9.b
            r0.preTranslate(r10, r9)
            r0.preScale(r2, r3)
            r0.preTranslate(r4, r5)
            return r0
        L33:
            com.caverock.androidsvg.PreserveAspectRatio$Scale r11 = r11.b
            com.caverock.androidsvg.PreserveAspectRatio$Scale r6 = com.caverock.androidsvg.PreserveAspectRatio.Scale.g
            if (r11 != r6) goto L3e
            float r11 = java.lang.Math.max(r2, r3)
            goto L42
        L3e:
            float r11 = java.lang.Math.min(r2, r3)
        L42:
            float r2 = r9.c
            float r2 = r2 / r11
            float r3 = r9.d
            float r3 = r3 / r11
            int r6 = r1.ordinal()
            r7 = 2
            r8 = 1073741824(0x40000000, float:2.0)
            if (r6 == r7) goto L68
            r7 = 3
            if (r6 == r7) goto L63
            r7 = 5
            if (r6 == r7) goto L68
            r7 = 6
            if (r6 == r7) goto L63
            r7 = 8
            if (r6 == r7) goto L68
            r7 = 9
            if (r6 == r7) goto L63
            goto L6d
        L63:
            float r6 = r10.c
            float r6 = r6 - r2
        L66:
            float r4 = r4 - r6
            goto L6d
        L68:
            float r6 = r10.c
            float r6 = r6 - r2
            float r6 = r6 / r8
            goto L66
        L6d:
            int r1 = r1.ordinal()
            switch(r1) {
                case 4: goto L7a;
                case 5: goto L7a;
                case 6: goto L7a;
                case 7: goto L75;
                case 8: goto L75;
                case 9: goto L75;
                default: goto L74;
            }
        L74:
            goto L7f
        L75:
            float r10 = r10.d
            float r10 = r10 - r3
        L78:
            float r5 = r5 - r10
            goto L7f
        L7a:
            float r10 = r10.d
            float r10 = r10 - r3
            float r10 = r10 / r8
            goto L78
        L7f:
            float r10 = r9.a
            float r9 = r9.b
            r0.preTranslate(r10, r9)
            r0.preScale(r11, r11)
            r0.preTranslate(r4, r5)
        L8c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGAndroidRenderer.e(com.caverock.androidsvg.SVG$Box, com.caverock.androidsvg.SVG$Box, com.caverock.androidsvg.PreserveAspectRatio):android.graphics.Matrix");
    }

    public static Typeface h(String str, Integer num, SVG.Style.FontStyle fontStyle) {
        int i;
        boolean z = fontStyle == SVG.Style.FontStyle.g;
        if (num.intValue() > 500) {
            i = z ? 3 : 1;
        } else {
            i = z ? 2 : 0;
        }
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i);
            case "serif":
                return Typeface.create(Typeface.SERIF, i);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i);
            default:
                return null;
        }
    }

    public static int i(int i, float f) {
        int i2 = 255;
        int iRound = Math.round(((i >> 24) & 255) * f);
        if (iRound < 0) {
            i2 = 0;
        } else if (iRound <= 255) {
            i2 = iRound;
        }
        return (i & 16777215) | (i2 << 24);
    }

    public static void o(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    public static void q(SVG.GradientElement gradientElement, String str) {
        SVG.SvgElementBase svgElementBaseI = gradientElement.a.i(str);
        if (svgElementBaseI == null) {
            Log.w("SVGAndroidRenderer", "Gradient reference '" + str + "' not found");
            return;
        }
        if (!(svgElementBaseI instanceof SVG.GradientElement)) {
            o("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (svgElementBaseI == gradientElement) {
            o("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        SVG.GradientElement gradientElement2 = (SVG.GradientElement) svgElementBaseI;
        if (gradientElement.i == null) {
            gradientElement.i = gradientElement2.i;
        }
        if (gradientElement.j == null) {
            gradientElement.j = gradientElement2.j;
        }
        if (gradientElement.k == null) {
            gradientElement.k = gradientElement2.k;
        }
        if (gradientElement.h.isEmpty()) {
            gradientElement.h = gradientElement2.h;
        }
        try {
            if (gradientElement instanceof SVG.SvgLinearGradient) {
                SVG.SvgLinearGradient svgLinearGradient = (SVG.SvgLinearGradient) gradientElement;
                SVG.SvgLinearGradient svgLinearGradient2 = (SVG.SvgLinearGradient) svgElementBaseI;
                if (svgLinearGradient.m == null) {
                    svgLinearGradient.m = svgLinearGradient2.m;
                }
                if (svgLinearGradient.n == null) {
                    svgLinearGradient.n = svgLinearGradient2.n;
                }
                if (svgLinearGradient.o == null) {
                    svgLinearGradient.o = svgLinearGradient2.o;
                }
                if (svgLinearGradient.p == null) {
                    svgLinearGradient.p = svgLinearGradient2.p;
                }
            } else {
                r((SVG.SvgRadialGradient) gradientElement, (SVG.SvgRadialGradient) svgElementBaseI);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = gradientElement2.l;
        if (str2 != null) {
            q(gradientElement, str2);
        }
    }

    public static void r(SVG.SvgRadialGradient svgRadialGradient, SVG.SvgRadialGradient svgRadialGradient2) {
        if (svgRadialGradient.m == null) {
            svgRadialGradient.m = svgRadialGradient2.m;
        }
        if (svgRadialGradient.n == null) {
            svgRadialGradient.n = svgRadialGradient2.n;
        }
        if (svgRadialGradient.o == null) {
            svgRadialGradient.o = svgRadialGradient2.o;
        }
        if (svgRadialGradient.p == null) {
            svgRadialGradient.p = svgRadialGradient2.p;
        }
        if (svgRadialGradient.q == null) {
            svgRadialGradient.q = svgRadialGradient2.q;
        }
    }

    public static void s(SVG.Pattern pattern, String str) {
        SVG.SvgElementBase svgElementBaseI = pattern.a.i(str);
        if (svgElementBaseI == null) {
            Log.w("SVGAndroidRenderer", "Pattern reference '" + str + "' not found");
            return;
        }
        if (!(svgElementBaseI instanceof SVG.Pattern)) {
            o("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (svgElementBaseI == pattern) {
            o("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        SVG.Pattern pattern2 = (SVG.Pattern) svgElementBaseI;
        if (pattern.p == null) {
            pattern.p = pattern2.p;
        }
        if (pattern.q == null) {
            pattern.q = pattern2.q;
        }
        if (pattern.r == null) {
            pattern.r = pattern2.r;
        }
        if (pattern.s == null) {
            pattern.s = pattern2.s;
        }
        if (pattern.t == null) {
            pattern.t = pattern2.t;
        }
        if (pattern.u == null) {
            pattern.u = pattern2.u;
        }
        if (pattern.v == null) {
            pattern.v = pattern2.v;
        }
        if (pattern.i.isEmpty()) {
            pattern.i = pattern2.i;
        }
        if (pattern.o == null) {
            pattern.o = pattern2.o;
        }
        if (pattern.n == null) {
            pattern.n = pattern2.n;
        }
        String str2 = pattern2.w;
        if (str2 != null) {
            s(pattern, str2);
        }
    }

    public static boolean w(SVG.Style style, long j) {
        return (style.f & j) != 0;
    }

    public static Path z(SVG.PolyLine polyLine) {
        Path path = new Path();
        float[] fArr = polyLine.o;
        path.moveTo(fArr[0], fArr[1]);
        int i = 2;
        while (true) {
            float[] fArr2 = polyLine.o;
            if (i >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i], fArr2[i + 1]);
            i += 2;
        }
        if (polyLine instanceof SVG.Polygon) {
            path.close();
        }
        if (polyLine.h == null) {
            polyLine.h = c(path);
        }
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    public final Path A(SVG.Rect rect) {
        float fD;
        float f;
        float fMin;
        SVG.Length length;
        float fD2;
        SVG.Length length2;
        float f2;
        float fD3;
        float f3;
        float f4;
        float f5;
        Path path;
        SVG.Length length3 = rect.s;
        if (length3 == null && rect.t == null) {
            fD = 0.0f;
        } else {
            SVG.Length length4 = rect.t;
            if (length3 != null) {
                if (length4 == null) {
                    fD = length3.d(this);
                } else {
                    fD = length3.d(this);
                    f = rect.t.f(this);
                }
                fMin = Math.min(fD, rect.q.d(this) / 2.0f);
                float fMin2 = Math.min(f, rect.r.f(this) / 2.0f);
                length = rect.o;
                if (length != null) {
                    fD2 = length.d(this);
                } else {
                    fD2 = 0.0f;
                }
                length2 = rect.p;
                if (length2 != null) {
                    f2 = length2.f(this);
                } else {
                    f2 = 0.0f;
                }
                fD3 = rect.q.d(this);
                f3 = rect.r.f(this);
                if (rect.h == null) {
                    rect.h = new SVG.Box(fD2, f2, fD3, f3);
                }
                f4 = fD3 + fD2;
                f5 = f2 + f3;
                path = new Path();
                if (fMin != 0.0f || fMin2 == 0.0f) {
                    path.moveTo(fD2, f2);
                    path.lineTo(f4, f2);
                    path.lineTo(f4, f5);
                    path.lineTo(fD2, f5);
                    path.lineTo(fD2, f2);
                } else {
                    float f6 = fMin * 0.5522848f;
                    float f7 = 0.5522848f * fMin2;
                    float f8 = f2 + fMin2;
                    path.moveTo(fD2, f8);
                    float f9 = f8 - f7;
                    float f10 = fD2 + fMin;
                    float f11 = f10 - f6;
                    path.cubicTo(fD2, f9, f11, f2, f10, f2);
                    float f12 = f4 - fMin;
                    path.lineTo(f12, f2);
                    float f13 = f12 + f6;
                    path.cubicTo(f13, f2, f4, f9, f4, f8);
                    float f14 = f5 - fMin2;
                    path.lineTo(f4, f14);
                    float f15 = f14 + f7;
                    path.cubicTo(f4, f15, f13, f5, f12, f5);
                    path.lineTo(f10, f5);
                    float f16 = fD2;
                    path.cubicTo(f11, f5, f16, f15, fD2, f14);
                    path.lineTo(f16, f8);
                }
                path.close();
                return path;
            }
            fD = length4.f(this);
        }
        f = fD;
        fMin = Math.min(fD, rect.q.d(this) / 2.0f);
        float fMin3 = Math.min(f, rect.r.f(this) / 2.0f);
        length = rect.o;
        if (length != null) {
            fD2 = length.d(this);
        } else {
            fD2 = 0.0f;
        }
        length2 = rect.p;
        if (length2 != null) {
            f2 = length2.f(this);
        } else {
            f2 = 0.0f;
        }
        fD3 = rect.q.d(this);
        f3 = rect.r.f(this);
        if (rect.h == null) {
            rect.h = new SVG.Box(fD2, f2, fD3, f3);
        }
        f4 = fD3 + fD2;
        f5 = f2 + f3;
        path = new Path();
        if (fMin != 0.0f) {
            path.moveTo(fD2, f2);
            path.lineTo(f4, f2);
            path.lineTo(f4, f5);
            path.lineTo(fD2, f5);
            path.lineTo(fD2, f2);
        } else {
            path.moveTo(fD2, f2);
            path.lineTo(f4, f2);
            path.lineTo(f4, f5);
            path.lineTo(fD2, f5);
            path.lineTo(fD2, f2);
        }
        path.close();
        return path;
    }

    public final SVG.Box B(SVG.Length length, SVG.Length length2, SVG.Length length3, SVG.Length length4) {
        float fD = length != null ? length.d(this) : 0.0f;
        float f = length2 != null ? length2.f(this) : 0.0f;
        RendererState rendererState = this.c;
        SVG.Box box = rendererState.g;
        if (box == null) {
            box = rendererState.f;
        }
        return new SVG.Box(fD, f, length3 != null ? length3.d(this) : box.c, length4 != null ? length4.f(this) : box.d);
    }

    public final Path C(SVG.SvgElement svgElement, boolean z) {
        Path path;
        Path pathC;
        Path pathB;
        this.d.push(this.c);
        RendererState rendererState = new RendererState(this.c);
        this.c = rendererState;
        T(rendererState, svgElement);
        if (!k() || !V()) {
            this.c = (RendererState) this.d.pop();
            return null;
        }
        if (svgElement instanceof SVG.Use) {
            if (!z) {
                o("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            SVG.Use use = (SVG.Use) svgElement;
            SVG.SvgElementBase svgElementBaseI = svgElement.a.i(use.o);
            if (svgElementBaseI == null) {
                o("Use reference '%s' not found", use.o);
                this.c = (RendererState) this.d.pop();
                return null;
            }
            if (!(svgElementBaseI instanceof SVG.SvgElement)) {
                this.c = (RendererState) this.d.pop();
                return null;
            }
            pathC = C((SVG.SvgElement) svgElementBaseI, false);
            if (pathC != null) {
                if (use.h == null) {
                    use.h = c(pathC);
                }
                Matrix matrix = use.n;
                if (matrix != null) {
                    pathC.transform(matrix);
                }
                if (this.c.a.J != null && (pathB = b(svgElement, svgElement.h)) != null) {
                    pathC.op(pathB, Path.Op.INTERSECT);
                }
                this.c = (RendererState) this.d.pop();
                return pathC;
            }
            return null;
        }
        boolean z2 = svgElement instanceof SVG.GraphicsElement;
        SVG.Style.FillRule fillRule = SVG.Style.FillRule.g;
        if (z2) {
            SVG.GraphicsElement graphicsElement = (SVG.GraphicsElement) svgElement;
            if (svgElement instanceof SVG.Path) {
                PathConverter pathConverter = new PathConverter(((SVG.Path) svgElement).o);
                SVG.Box box = svgElement.h;
                Path path2 = pathConverter.a;
                if (box == null) {
                    svgElement.h = c(path2);
                }
                path = path2;
            } else if (svgElement instanceof SVG.Rect) {
                path = A((SVG.Rect) svgElement);
            } else if (svgElement instanceof SVG.Circle) {
                path = x((SVG.Circle) svgElement);
            } else if (svgElement instanceof SVG.Ellipse) {
                path = y((SVG.Ellipse) svgElement);
            } else {
                path = svgElement instanceof SVG.PolyLine ? z((SVG.PolyLine) svgElement) : null;
            }
            if (path != null) {
                if (graphicsElement.h == null) {
                    graphicsElement.h = c(path);
                }
                Matrix matrix2 = graphicsElement.n;
                if (matrix2 != null) {
                    path.transform(matrix2);
                }
                SVG.Style.FillRule fillRule2 = this.c.a.K;
                path.setFillType((fillRule2 == null || fillRule2 != fillRule) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
            }
            return null;
        }
        if (!(svgElement instanceof SVG.Text)) {
            o("Invalid %s element found in clipPath definition", svgElement.o());
            return null;
        }
        SVG.Text text = (SVG.Text) svgElement;
        ArrayList arrayList = text.n;
        float f = 0.0f;
        float fD = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((SVG.Length) text.n.get(0)).d(this);
        ArrayList arrayList2 = text.o;
        float f2 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((SVG.Length) text.o.get(0)).f(this);
        ArrayList arrayList3 = text.p;
        float fD2 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((SVG.Length) text.p.get(0)).d(this);
        ArrayList arrayList4 = text.q;
        if (arrayList4 != null && arrayList4.size() != 0) {
            f = ((SVG.Length) text.q.get(0)).f(this);
        }
        if (this.c.a.z != SVG.Style.TextAnchor.f) {
            float fD3 = d(text);
            if (this.c.a.z == SVG.Style.TextAnchor.g) {
                fD3 /= 2.0f;
            }
            fD -= fD3;
        }
        if (text.h == null) {
            TextBoundsCalculator textBoundsCalculator = new TextBoundsCalculator(fD, f2);
            n(text, textBoundsCalculator);
            RectF rectF = textBoundsCalculator.c;
            text.h = new SVG.Box(rectF.left, rectF.top, rectF.width(), rectF.height());
        }
        path = new Path();
        n(text, new PlainTextToPath(fD + fD2, f2 + f, path));
        Matrix matrix3 = text.r;
        if (matrix3 != null) {
            path.transform(matrix3);
        }
        SVG.Style.FillRule fillRule3 = this.c.a.K;
        path.setFillType((fillRule3 == null || fillRule3 != fillRule) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
        pathC = path;
        if (this.c.a.J != null) {
            pathC.op(pathB, Path.Op.INTERSECT);
        }
        this.c = (RendererState) this.d.pop();
        return pathC;
    }

    public final void D(SVG.Box box) {
        if (this.c.a.L != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            Canvas canvas = this.a;
            canvas.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            canvas.saveLayer(null, paint2, 31);
            SVG.Mask mask = (SVG.Mask) this.b.i(this.c.a.L);
            L(mask, box);
            canvas.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            canvas.saveLayer(null, paint3, 31);
            L(mask, box);
            canvas.restore();
            canvas.restore();
        }
        O();
    }

    public final boolean E() {
        SVG.SvgElementBase svgElementBaseI;
        int i = 0;
        if (this.c.a.r.floatValue() >= 1.0f && this.c.a.L == null) {
            return false;
        }
        int iFloatValue = (int) (this.c.a.r.floatValue() * 256.0f);
        if (iFloatValue >= 0) {
            i = 255;
            if (iFloatValue <= 255) {
                i = iFloatValue;
            }
        }
        this.a.saveLayerAlpha(null, i, 31);
        this.d.push(this.c);
        RendererState rendererState = new RendererState(this.c);
        this.c = rendererState;
        String str = rendererState.a.L;
        if (str != null && ((svgElementBaseI = this.b.i(str)) == null || !(svgElementBaseI instanceof SVG.Mask))) {
            o("Mask reference '%s' not found", this.c.a.L);
            this.c.a.L = null;
        }
        return true;
    }

    public final void F(SVG.Svg svg, SVG.Box box, SVG.Box box2, PreserveAspectRatio preserveAspectRatio) {
        if (box.c == 0.0f || box.d == 0.0f) {
            return;
        }
        if (preserveAspectRatio == null && (preserveAspectRatio = svg.n) == null) {
            preserveAspectRatio = PreserveAspectRatio.d;
        }
        T(this.c, svg);
        if (k()) {
            RendererState rendererState = this.c;
            rendererState.f = box;
            if (!rendererState.a.A.booleanValue()) {
                SVG.Box box3 = this.c.f;
                M(box3.a, box3.b, box3.c, box3.d);
            }
            f(svg, this.c.f);
            RendererState rendererState2 = this.c;
            Canvas canvas = this.a;
            if (box2 != null) {
                canvas.concat(e(rendererState2.f, box2, preserveAspectRatio));
                this.c.g = svg.o;
            } else {
                SVG.Box box4 = rendererState2.f;
                canvas.translate(box4.a, box4.b);
            }
            boolean zE = E();
            U();
            H(svg, true);
            if (zE) {
                D(svg.h);
            }
            R(svg);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G(SVG.SvgObject svgObject) {
        SVG.Length length;
        String str;
        int iIndexOf;
        Set setA;
        SVG.Length length2;
        Boolean bool;
        if (svgObject instanceof SVG.NotDirectlyRendered) {
            return;
        }
        P();
        if ((svgObject instanceof SVG.SvgElementBase) && (bool = ((SVG.SvgElementBase) svgObject).d) != null) {
            this.c.h = bool.booleanValue();
        }
        if (svgObject instanceof SVG.Svg) {
            SVG.Svg svg = (SVG.Svg) svgObject;
            F(svg, B(svg.p, svg.q, svg.r, svg.s), svg.o, svg.n);
        } else {
            Bitmap bitmapDecodeByteArray = null;
            float f = 0.0f;
            if (svgObject instanceof SVG.Use) {
                SVG.Use use = (SVG.Use) svgObject;
                SVG.Unit unit = SVG.Unit.j;
                Canvas canvas = this.a;
                SVG.Length length3 = use.r;
                if ((length3 == null || !length3.i()) && ((length2 = use.s) == null || !length2.i())) {
                    T(this.c, use);
                    if (k()) {
                        SVG.SvgObject svgObjectI = use.a.i(use.o);
                        if (svgObjectI == null) {
                            o("Use reference '%s' not found", use.o);
                        } else {
                            Matrix matrix = use.n;
                            if (matrix != null) {
                                canvas.concat(matrix);
                            }
                            SVG.Length length4 = use.p;
                            float fD = length4 != null ? length4.d(this) : 0.0f;
                            SVG.Length length5 = use.q;
                            canvas.translate(fD, length5 != null ? length5.f(this) : 0.0f);
                            f(use, use.h);
                            boolean zE = E();
                            this.e.push(use);
                            this.f.push(this.a.getMatrix());
                            if (svgObjectI instanceof SVG.Svg) {
                                SVG.Svg svg2 = (SVG.Svg) svgObjectI;
                                SVG.Box boxB = B(null, null, use.r, use.s);
                                P();
                                F(svg2, boxB, svg2.o, svg2.n);
                                O();
                            } else if (svgObjectI instanceof SVG.Symbol) {
                                SVG.Length length6 = use.r;
                                if (length6 == null) {
                                    length6 = new SVG.Length(100.0f, unit);
                                }
                                SVG.Length length7 = use.s;
                                if (length7 == null) {
                                    length7 = new SVG.Length(100.0f, unit);
                                }
                                SVG.Box boxB2 = B(null, null, length6, length7);
                                P();
                                SVG.Symbol symbol = (SVG.Symbol) svgObjectI;
                                if (boxB2.c != 0.0f && boxB2.d != 0.0f) {
                                    PreserveAspectRatio preserveAspectRatio = symbol.n;
                                    if (preserveAspectRatio == null) {
                                        preserveAspectRatio = PreserveAspectRatio.d;
                                    }
                                    T(this.c, symbol);
                                    RendererState rendererState = this.c;
                                    rendererState.f = boxB2;
                                    if (!rendererState.a.A.booleanValue()) {
                                        SVG.Box box = this.c.f;
                                        M(box.a, box.b, box.c, box.d);
                                    }
                                    SVG.Box box2 = symbol.o;
                                    RendererState rendererState2 = this.c;
                                    if (box2 != null) {
                                        canvas.concat(e(rendererState2.f, box2, preserveAspectRatio));
                                        this.c.g = symbol.o;
                                    } else {
                                        SVG.Box box3 = rendererState2.f;
                                        canvas.translate(box3.a, box3.b);
                                    }
                                    boolean zE2 = E();
                                    H(symbol, true);
                                    if (zE2) {
                                        D(symbol.h);
                                    }
                                    R(symbol);
                                }
                                O();
                            } else {
                                G(svgObjectI);
                            }
                            this.e.pop();
                            this.f.pop();
                            if (zE) {
                                D(use.h);
                            }
                            R(use);
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Switch) {
                SVG.Switch r14 = (SVG.Switch) svgObject;
                T(this.c, r14);
                if (k()) {
                    Matrix matrix2 = r14.n;
                    if (matrix2 != null) {
                        this.a.concat(matrix2);
                    }
                    f(r14, r14.h);
                    boolean zE3 = E();
                    String language = Locale.getDefault().getLanguage();
                    for (SVG.SvgObject svgObject2 : r14.i) {
                        if (svgObject2 instanceof SVG.SvgConditional) {
                            SVG.SvgConditional svgConditional = (SVG.SvgConditional) svgObject2;
                            if (svgConditional.b() == null && ((setA = svgConditional.a()) == null || (!setA.isEmpty() && setA.contains(language)))) {
                                Set setG = svgConditional.g();
                                if (setG != null) {
                                    if (g == null) {
                                        synchronized (SVGAndroidRenderer.class) {
                                            HashSet hashSet = new HashSet();
                                            g = hashSet;
                                            hashSet.add("Structure");
                                            g.add("BasicStructure");
                                            g.add("ConditionalProcessing");
                                            g.add("Image");
                                            g.add("Style");
                                            g.add("ViewportAttribute");
                                            g.add("Shape");
                                            g.add("BasicText");
                                            g.add("PaintAttribute");
                                            g.add("BasicPaintAttribute");
                                            g.add("OpacityAttribute");
                                            g.add("BasicGraphicsAttribute");
                                            g.add("Marker");
                                            g.add("Gradient");
                                            g.add("Pattern");
                                            g.add("Clip");
                                            g.add("BasicClip");
                                            g.add("Mask");
                                            g.add("View");
                                        }
                                    }
                                    if (setG.isEmpty() || !g.containsAll(setG)) {
                                    }
                                }
                                Set setM = svgConditional.m();
                                if (setM == null) {
                                    Set setN = svgConditional.n();
                                    if (setN == null) {
                                        G(svgObject2);
                                        break;
                                    }
                                    setN.isEmpty();
                                } else {
                                    setM.isEmpty();
                                }
                            }
                        }
                    }
                    if (zE3) {
                        D(r14.h);
                    }
                    R(r14);
                }
            } else if (svgObject instanceof SVG.Group) {
                SVG.Group group = (SVG.Group) svgObject;
                T(this.c, group);
                if (k()) {
                    Matrix matrix3 = group.n;
                    if (matrix3 != null) {
                        this.a.concat(matrix3);
                    }
                    f(group, group.h);
                    boolean zE4 = E();
                    H(group, true);
                    if (zE4) {
                        D(group.h);
                    }
                    R(group);
                }
            } else if (svgObject instanceof SVG.Image) {
                SVG.Image image = (SVG.Image) svgObject;
                Canvas canvas2 = this.a;
                SVG.Length length8 = image.r;
                if (length8 != null && !length8.i() && (length = image.s) != null && !length.i() && (str = image.o) != null) {
                    PreserveAspectRatio preserveAspectRatio2 = image.n;
                    if (preserveAspectRatio2 == null) {
                        preserveAspectRatio2 = PreserveAspectRatio.d;
                    }
                    if (str.startsWith("data:") && str.length() >= 14 && (iIndexOf = str.indexOf(44)) >= 12 && ";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
                        try {
                            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
                            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                        } catch (Exception e) {
                            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e);
                        }
                    }
                    if (bitmapDecodeByteArray != null) {
                        SVG.Box box4 = new SVG.Box(0.0f, 0.0f, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
                        T(this.c, image);
                        if (k() && V()) {
                            Matrix matrix4 = image.t;
                            if (matrix4 != null) {
                                canvas2.concat(matrix4);
                            }
                            SVG.Length length9 = image.p;
                            float fD2 = length9 != null ? length9.d(this) : 0.0f;
                            SVG.Length length10 = image.q;
                            float f2 = length10 != null ? length10.f(this) : 0.0f;
                            float fD3 = image.r.d(this);
                            float fD4 = image.s.d(this);
                            RendererState rendererState3 = this.c;
                            rendererState3.f = new SVG.Box(fD2, f2, fD3, fD4);
                            if (!rendererState3.a.A.booleanValue()) {
                                SVG.Box box5 = this.c.f;
                                M(box5.a, box5.b, box5.c, box5.d);
                            }
                            image.h = this.c.f;
                            R(image);
                            f(image, image.h);
                            boolean zE5 = E();
                            U();
                            canvas2.save();
                            canvas2.concat(e(this.c.f, box4, preserveAspectRatio2));
                            canvas2.drawBitmap(bitmapDecodeByteArray, 0.0f, 0.0f, new Paint(this.c.a.R != SVG.Style.RenderQuality.h ? 2 : 0));
                            canvas2.restore();
                            if (zE5) {
                                D(image.h);
                            }
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Path) {
                SVG.Path path = (SVG.Path) svgObject;
                if (path.o != null) {
                    T(this.c, path);
                    if (k() && V()) {
                        RendererState rendererState4 = this.c;
                        if (rendererState4.c || rendererState4.b) {
                            Matrix matrix5 = path.n;
                            if (matrix5 != null) {
                                this.a.concat(matrix5);
                            }
                            Path path2 = new PathConverter(path.o).a;
                            if (path.h == null) {
                                path.h = c(path2);
                            }
                            R(path);
                            g(path);
                            f(path, path.h);
                            boolean zE6 = E();
                            RendererState rendererState5 = this.c;
                            if (rendererState5.b) {
                                SVG.Style.FillRule fillRule = rendererState5.a.h;
                                path2.setFillType((fillRule == null || fillRule != SVG.Style.FillRule.g) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                l(path, path2);
                            }
                            if (this.c.c) {
                                m(path2);
                            }
                            K(path);
                            if (zE6) {
                                D(path.h);
                            }
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Rect) {
                SVG.Rect rect = (SVG.Rect) svgObject;
                SVG.Length length11 = rect.q;
                if (length11 != null && rect.r != null && !length11.i() && !rect.r.i()) {
                    T(this.c, rect);
                    if (k() && V()) {
                        Matrix matrix6 = rect.n;
                        if (matrix6 != null) {
                            this.a.concat(matrix6);
                        }
                        Path pathA = A(rect);
                        R(rect);
                        g(rect);
                        f(rect, rect.h);
                        boolean zE7 = E();
                        if (this.c.b) {
                            l(rect, pathA);
                        }
                        if (this.c.c) {
                            m(pathA);
                        }
                        if (zE7) {
                            D(rect.h);
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Circle) {
                SVG.Circle circle = (SVG.Circle) svgObject;
                SVG.Length length12 = circle.q;
                if (length12 != null && !length12.i()) {
                    T(this.c, circle);
                    if (k() && V()) {
                        Matrix matrix7 = circle.n;
                        if (matrix7 != null) {
                            this.a.concat(matrix7);
                        }
                        Path pathX = x(circle);
                        R(circle);
                        g(circle);
                        f(circle, circle.h);
                        boolean zE8 = E();
                        if (this.c.b) {
                            l(circle, pathX);
                        }
                        if (this.c.c) {
                            m(pathX);
                        }
                        if (zE8) {
                            D(circle.h);
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Ellipse) {
                SVG.Ellipse ellipse = (SVG.Ellipse) svgObject;
                SVG.Length length13 = ellipse.q;
                if (length13 != null && ellipse.r != null && !length13.i() && !ellipse.r.i()) {
                    T(this.c, ellipse);
                    if (k() && V()) {
                        Matrix matrix8 = ellipse.n;
                        if (matrix8 != null) {
                            this.a.concat(matrix8);
                        }
                        Path pathY = y(ellipse);
                        R(ellipse);
                        g(ellipse);
                        f(ellipse, ellipse.h);
                        boolean zE9 = E();
                        if (this.c.b) {
                            l(ellipse, pathY);
                        }
                        if (this.c.c) {
                            m(pathY);
                        }
                        if (zE9) {
                            D(ellipse.h);
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Line) {
                SVG.Line line = (SVG.Line) svgObject;
                T(this.c, line);
                if (k() && V() && this.c.c) {
                    Matrix matrix9 = line.n;
                    if (matrix9 != null) {
                        this.a.concat(matrix9);
                    }
                    SVG.Length length14 = line.o;
                    float fD5 = length14 == null ? 0.0f : length14.d(this);
                    SVG.Length length15 = line.p;
                    float f3 = length15 == null ? 0.0f : length15.f(this);
                    SVG.Length length16 = line.q;
                    float fD6 = length16 == null ? 0.0f : length16.d(this);
                    SVG.Length length17 = line.r;
                    f = length17 != null ? length17.f(this) : 0.0f;
                    if (line.h == null) {
                        line.h = new SVG.Box(Math.min(fD5, fD6), Math.min(f3, f), Math.abs(fD6 - fD5), Math.abs(f - f3));
                    }
                    Path path3 = new Path();
                    path3.moveTo(fD5, f3);
                    path3.lineTo(fD6, f);
                    R(line);
                    g(line);
                    f(line, line.h);
                    boolean zE10 = E();
                    m(path3);
                    K(line);
                    if (zE10) {
                        D(line.h);
                    }
                }
            } else if (svgObject instanceof SVG.Polygon) {
                SVG.Polygon polygon = (SVG.Polygon) svgObject;
                T(this.c, polygon);
                if (k() && V()) {
                    RendererState rendererState6 = this.c;
                    if (rendererState6.c || rendererState6.b) {
                        Matrix matrix10 = polygon.n;
                        if (matrix10 != null) {
                            this.a.concat(matrix10);
                        }
                        if (polygon.o.length >= 2) {
                            Path pathZ = z(polygon);
                            R(polygon);
                            g(polygon);
                            f(polygon, polygon.h);
                            boolean zE11 = E();
                            if (this.c.b) {
                                l(polygon, pathZ);
                            }
                            if (this.c.c) {
                                m(pathZ);
                            }
                            K(polygon);
                            if (zE11) {
                                D(polygon.h);
                            }
                        }
                    }
                }
            } else if (svgObject instanceof SVG.PolyLine) {
                SVG.PolyLine polyLine = (SVG.PolyLine) svgObject;
                T(this.c, polyLine);
                if (k() && V()) {
                    RendererState rendererState7 = this.c;
                    if (rendererState7.c || rendererState7.b) {
                        Matrix matrix11 = polyLine.n;
                        if (matrix11 != null) {
                            this.a.concat(matrix11);
                        }
                        if (polyLine.o.length >= 2) {
                            Path pathZ2 = z(polyLine);
                            R(polyLine);
                            SVG.Style.FillRule fillRule2 = this.c.a.h;
                            pathZ2.setFillType((fillRule2 == null || fillRule2 != SVG.Style.FillRule.g) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            g(polyLine);
                            f(polyLine, polyLine.h);
                            boolean zE12 = E();
                            if (this.c.b) {
                                l(polyLine, pathZ2);
                            }
                            if (this.c.c) {
                                m(pathZ2);
                            }
                            K(polyLine);
                            if (zE12) {
                                D(polyLine.h);
                            }
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Text) {
                SVG.Text text = (SVG.Text) svgObject;
                T(this.c, text);
                if (k()) {
                    Matrix matrix12 = text.r;
                    if (matrix12 != null) {
                        this.a.concat(matrix12);
                    }
                    ArrayList arrayList = text.n;
                    float fD7 = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((SVG.Length) text.n.get(0)).d(this);
                    ArrayList arrayList2 = text.o;
                    float f4 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((SVG.Length) text.o.get(0)).f(this);
                    ArrayList arrayList3 = text.p;
                    float fD8 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((SVG.Length) text.p.get(0)).d(this);
                    ArrayList arrayList4 = text.q;
                    if (arrayList4 != null && arrayList4.size() != 0) {
                        f = ((SVG.Length) text.q.get(0)).f(this);
                    }
                    SVG.Style.TextAnchor textAnchorV = v();
                    if (textAnchorV != SVG.Style.TextAnchor.f) {
                        float fD9 = d(text);
                        if (textAnchorV == SVG.Style.TextAnchor.g) {
                            fD9 /= 2.0f;
                        }
                        fD7 -= fD9;
                    }
                    if (text.h == null) {
                        TextBoundsCalculator textBoundsCalculator = new TextBoundsCalculator(fD7, f4);
                        n(text, textBoundsCalculator);
                        RectF rectF = textBoundsCalculator.c;
                        text.h = new SVG.Box(rectF.left, rectF.top, rectF.width(), textBoundsCalculator.c.height());
                    }
                    R(text);
                    g(text);
                    f(text, text.h);
                    boolean zE13 = E();
                    n(text, new PlainTextDrawer(fD7 + fD8, f4 + f));
                    if (zE13) {
                        D(text.h);
                    }
                }
            }
        }
        O();
    }

    public final void H(SVG.SvgConditionalContainer svgConditionalContainer, boolean z) {
        if (z) {
            this.e.push(svgConditionalContainer);
            this.f.push(this.a.getMatrix());
        }
        Iterator it = svgConditionalContainer.i.iterator();
        while (it.hasNext()) {
            G((SVG.SvgObject) it.next());
        }
        if (z) {
            this.e.pop();
            this.f.pop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    public final void I(SVG svg, RenderOptions renderOptions) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        CSSParser.Ruleset ruleset = svg.b;
        this.b = svg;
        SVG.Svg svg2 = svg.a;
        if (svg2 == null) {
            Log.w("SVGAndroidRenderer", "Nothing to render. Document is empty.");
            return;
        }
        SVG.Box box = svg2.o;
        PreserveAspectRatio preserveAspectRatio = svg2.n;
        CSSParser.Ruleset ruleset2 = renderOptions.a;
        if (ruleset2 == null) {
            z = false;
        } else {
            ArrayList arrayList2 = ruleset2.a;
            if ((arrayList2 != null ? arrayList2.size() : 0) > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            ruleset.b(renderOptions.a);
        }
        this.c = new RendererState();
        this.d = new Stack();
        S(this.c, SVG.Style.a());
        RendererState rendererState = this.c;
        rendererState.f = null;
        rendererState.h = false;
        this.d.push(new RendererState(rendererState));
        this.f = new Stack();
        this.e = new Stack();
        Boolean bool = svg2.d;
        if (bool != null) {
            this.c.h = bool.booleanValue();
        }
        P();
        SVG.Box box2 = new SVG.Box(renderOptions.b);
        SVG.Length length = svg2.r;
        if (length != null) {
            box2.c = length.b(this, box2.c);
        }
        SVG.Length length2 = svg2.s;
        if (length2 != null) {
            box2.d = length2.b(this, box2.d);
        }
        F(svg2, box2, box, preserveAspectRatio);
        O();
        CSSParser.Ruleset ruleset3 = renderOptions.a;
        if (ruleset3 != null) {
            ArrayList arrayList3 = ruleset3.a;
            z2 = (arrayList3 != null ? arrayList3.size() : 0) > 0;
        }
        if (!z2 || (arrayList = ruleset.a) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((CSSParser.Rule) it.next()).c == CSSParser.Source.g) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code duplicated, block: B:70:0x0109  */
    public final void J(SVG.Marker marker, MarkerVector markerVector) {
        float fFloatValue;
        float f;
        float f2;
        float f3;
        P();
        Float f4 = marker.u;
        float f5 = 0.0f;
        if (f4 == null) {
            fFloatValue = 0.0f;
        } else if (Float.isNaN(f4.floatValue())) {
            float f6 = markerVector.c;
            if (f6 == 0.0f && markerVector.d == 0.0f) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = (float) Math.toDegrees(Math.atan2(markerVector.d, f6));
            }
        } else {
            fFloatValue = marker.u.floatValue();
        }
        float fC = marker.p ? 1.0f : this.c.a.l.c();
        this.c = t(marker);
        Matrix matrix = new Matrix();
        matrix.preTranslate(markerVector.a, markerVector.b);
        matrix.preRotate(fFloatValue);
        matrix.preScale(fC, fC);
        SVG.Length length = marker.q;
        float fD = length != null ? length.d(this) : 0.0f;
        SVG.Length length2 = marker.r;
        float f7 = length2 != null ? length2.f(this) : 0.0f;
        SVG.Length length3 = marker.s;
        float fD2 = length3 != null ? length3.d(this) : 3.0f;
        SVG.Length length4 = marker.t;
        float f8 = length4 != null ? length4.f(this) : 3.0f;
        SVG.Box box = marker.o;
        Canvas canvas = this.a;
        if (box != null) {
            float fMax = fD2 / box.c;
            float f9 = f8 / box.d;
            PreserveAspectRatio preserveAspectRatio = marker.n;
            if (preserveAspectRatio == null) {
                preserveAspectRatio = PreserveAspectRatio.d;
            }
            boolean zEquals = preserveAspectRatio.equals(PreserveAspectRatio.c);
            PreserveAspectRatio.Alignment alignment = preserveAspectRatio.a;
            if (!zEquals) {
                fMax = preserveAspectRatio.b == PreserveAspectRatio.Scale.g ? Math.max(fMax, f9) : Math.min(fMax, f9);
                f9 = fMax;
            }
            matrix.preTranslate((-fD) * fMax, (-f7) * f9);
            canvas.concat(matrix);
            SVG.Box box2 = marker.o;
            float f10 = box2.c * fMax;
            float f11 = box2.d * f9;
            int iOrdinal = alignment.ordinal();
            if (iOrdinal == 2) {
                f = (fD2 - f10) / 2.0f;
                f2 = 0.0f - f;
            } else {
                if (iOrdinal != 3) {
                    if (iOrdinal != 5) {
                        if (iOrdinal != 6) {
                            if (iOrdinal != 8) {
                                if (iOrdinal != 9) {
                                    f2 = 0.0f;
                                }
                            }
                        }
                    }
                    f = (fD2 - f10) / 2.0f;
                    f2 = 0.0f - f;
                }
                f = fD2 - f10;
                f2 = 0.0f - f;
            }
            switch (alignment.ordinal()) {
                case 4:
                case 5:
                case 6:
                    f3 = (f8 - f11) / 2.0f;
                    f5 = 0.0f - f3;
                    if (!this.c.a.A.booleanValue()) {
                        M(f2, f5, fD2, f8);
                    }
                    matrix.reset();
                    matrix.preScale(fMax, f9);
                    canvas.concat(matrix);
                    break;
                case 7:
                case 8:
                case 9:
                    f3 = f8 - f11;
                    f5 = 0.0f - f3;
                    if (!this.c.a.A.booleanValue()) {
                        M(f2, f5, fD2, f8);
                    }
                    matrix.reset();
                    matrix.preScale(fMax, f9);
                    canvas.concat(matrix);
                    break;
                default:
                    if (!this.c.a.A.booleanValue()) {
                        M(f2, f5, fD2, f8);
                    }
                    matrix.reset();
                    matrix.preScale(fMax, f9);
                    canvas.concat(matrix);
                    break;
            }
        } else {
            matrix.preTranslate(-fD, -f7);
            canvas.concat(matrix);
            if (!this.c.a.A.booleanValue()) {
                M(0.0f, 0.0f, fD2, f8);
            }
        }
        boolean zE = E();
        H(marker, false);
        if (zE) {
            D(marker.h);
        }
        O();
    }

    public final void K(SVG.GraphicsElement graphicsElement) {
        SVG.Marker marker;
        SVG.Marker marker2;
        SVG.Marker marker3;
        int i;
        float f;
        float f2;
        float f3;
        ArrayList arrayList;
        int size;
        SVG.Style style = this.c.a;
        String str = style.C;
        if (str == null && style.D == null && style.E == null) {
            return;
        }
        if (str == null) {
            marker = null;
        } else {
            SVG.SvgElementBase svgElementBaseI = graphicsElement.a.i(str);
            if (svgElementBaseI != null) {
                marker = (SVG.Marker) svgElementBaseI;
            } else {
                o("Marker reference '%s' not found", this.c.a.C);
                marker = null;
            }
        }
        String str2 = this.c.a.D;
        if (str2 == null) {
            marker2 = null;
        } else {
            SVG.SvgElementBase svgElementBaseI2 = graphicsElement.a.i(str2);
            if (svgElementBaseI2 != null) {
                marker2 = (SVG.Marker) svgElementBaseI2;
            } else {
                o("Marker reference '%s' not found", this.c.a.D);
                marker2 = null;
            }
        }
        String str3 = this.c.a.E;
        if (str3 == null) {
            marker3 = null;
        } else {
            SVG.SvgElementBase svgElementBaseI3 = graphicsElement.a.i(str3);
            if (svgElementBaseI3 != null) {
                marker3 = (SVG.Marker) svgElementBaseI3;
            } else {
                o("Marker reference '%s' not found", this.c.a.E);
                marker3 = null;
            }
        }
        float f4 = 0.0f;
        if (graphicsElement instanceof SVG.Path) {
            arrayList = new MarkerPositionCalculator(this, ((SVG.Path) graphicsElement).o).a;
            f2 = 0.0f;
            i = 1;
        } else if (graphicsElement instanceof SVG.Line) {
            SVG.Line line = (SVG.Line) graphicsElement;
            SVG.Length length = line.o;
            float fD = length != null ? length.d(this) : 0.0f;
            SVG.Length length2 = line.p;
            float f5 = length2 != null ? length2.f(this) : 0.0f;
            SVG.Length length3 = line.q;
            float fD2 = length3 != null ? length3.d(this) : 0.0f;
            SVG.Length length4 = line.r;
            float f6 = length4 != null ? length4.f(this) : 0.0f;
            ArrayList arrayList2 = new ArrayList(2);
            float f7 = fD2 - fD;
            i = 1;
            float f8 = f6 - f5;
            arrayList2.add(new MarkerVector(fD, f5, f7, f8));
            arrayList2.add(new MarkerVector(fD2, f6, f7, f8));
            f2 = 0.0f;
            arrayList = arrayList2;
        } else {
            i = 1;
            SVG.PolyLine polyLine = (SVG.PolyLine) graphicsElement;
            int length5 = polyLine.o.length;
            if (length5 < 2) {
                arrayList = null;
                f2 = 0.0f;
            } else {
                ArrayList arrayList3 = new ArrayList();
                float[] fArr = polyLine.o;
                MarkerVector markerVector = new MarkerVector(fArr[0], fArr[1], 0.0f, 0.0f);
                int i2 = 2;
                float f9 = 0.0f;
                float f10 = 0.0f;
                while (true) {
                    f = markerVector.b;
                    f2 = f4;
                    f3 = markerVector.a;
                    if (i2 >= length5) {
                        break;
                    }
                    float[] fArr2 = polyLine.o;
                    float f11 = fArr2[i2];
                    float f12 = fArr2[i2 + 1];
                    markerVector.a(f11, f12);
                    arrayList3.add(markerVector);
                    markerVector = new MarkerVector(f11, f12, f11 - f3, f12 - f);
                    i2 += 2;
                    f10 = f12;
                    f9 = f11;
                    f4 = f2;
                }
                if (polyLine instanceof SVG.Polygon) {
                    float[] fArr3 = polyLine.o;
                    float f13 = fArr3[0];
                    if (f9 != f13) {
                        float f14 = fArr3[1];
                        if (f10 != f14) {
                            markerVector.a(f13, f14);
                            arrayList3.add(markerVector);
                            MarkerVector markerVector2 = new MarkerVector(f13, f14, f13 - f3, f14 - f);
                            markerVector2.b((MarkerVector) arrayList3.get(0));
                            arrayList3.add(markerVector2);
                            arrayList3.set(0, markerVector2);
                        }
                    }
                } else {
                    arrayList3.add(markerVector);
                }
                arrayList = arrayList3;
            }
        }
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return;
        }
        SVG.Style style2 = this.c.a;
        style2.E = null;
        style2.D = null;
        style2.C = null;
        if (marker != null) {
            J(marker, (MarkerVector) arrayList.get(0));
        }
        if (marker2 != null && arrayList.size() > 2) {
            MarkerVector markerVector3 = (MarkerVector) arrayList.get(0);
            MarkerVector markerVector4 = (MarkerVector) arrayList.get(i);
            int i3 = 1;
            while (i3 < size - 1) {
                i3++;
                MarkerVector markerVector5 = (MarkerVector) arrayList.get(i3);
                if (markerVector4.e) {
                    float f15 = markerVector4.c;
                    float f16 = markerVector4.d;
                    float f17 = markerVector4.a;
                    float f18 = f17 - markerVector3.a;
                    float f19 = markerVector4.b;
                    float f20 = ((f19 - markerVector3.b) * f16) + (f18 * f15);
                    if (f20 == f2) {
                        f20 = ((markerVector5.a - f17) * f15) + ((markerVector5.b - f19) * f16);
                    }
                    if (f20 <= f2 && (f20 != f2 || (f15 <= f2 && f16 < f2))) {
                        markerVector4.c = -f15;
                        markerVector4.d = -f16;
                    }
                }
                J(marker2, markerVector4);
                markerVector3 = markerVector4;
                markerVector4 = markerVector5;
            }
        }
        if (marker3 != null) {
            J(marker3, (MarkerVector) arrayList.get(size - 1));
        }
    }

    public final void L(SVG.Mask mask, SVG.Box box) {
        float fD;
        float f;
        Boolean bool = mask.n;
        if (bool == null || !bool.booleanValue()) {
            SVG.Length length = mask.p;
            float fB = length != null ? length.b(this, 1.0f) : 1.2f;
            SVG.Length length2 = mask.q;
            float fB2 = length2 != null ? length2.b(this, 1.0f) : 1.2f;
            fD = fB * box.c;
            f = fB2 * box.d;
        } else {
            SVG.Length length3 = mask.p;
            fD = length3 != null ? length3.d(this) : box.c;
            SVG.Length length4 = mask.q;
            f = length4 != null ? length4.f(this) : box.d;
        }
        if (fD == 0.0f || f == 0.0f) {
            return;
        }
        P();
        RendererState rendererStateT = t(mask);
        this.c = rendererStateT;
        rendererStateT.a.r = Float.valueOf(1.0f);
        boolean zE = E();
        Canvas canvas = this.a;
        canvas.save();
        Boolean bool2 = mask.o;
        if (bool2 != null && !bool2.booleanValue()) {
            canvas.translate(box.a, box.b);
            canvas.scale(box.c, box.d);
        }
        H(mask, false);
        canvas.restore();
        if (zE) {
            D(box);
        }
        O();
    }

    public final void M(float f, float f2, float f3, float f4) {
        float fD = f3 + f;
        float f5 = f4 + f2;
        SVG.CSSClipRect cSSClipRect = this.c.a.B;
        if (cSSClipRect != null) {
            f += cSSClipRect.d.d(this);
            f2 += this.c.a.B.a.f(this);
            fD -= this.c.a.B.b.d(this);
            f5 -= this.c.a.B.c.f(this);
        }
        this.a.clipRect(f, f2, fD, f5);
    }

    public final void O() {
        this.a.restore();
        this.c = (RendererState) this.d.pop();
    }

    public final void P() {
        this.a.save();
        this.d.push(this.c);
        this.c = new RendererState(this.c);
    }

    public final String Q(String str, boolean z, boolean z2) {
        if (this.c.h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z2) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    public final void R(SVG.SvgElement svgElement) {
        if (svgElement.b == null || svgElement.h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) this.f.peek()).invert(matrix)) {
            SVG.Box box = svgElement.h;
            float f = box.a;
            float f2 = box.b;
            float fA = box.a();
            SVG.Box box2 = svgElement.h;
            float f3 = box2.b;
            float fA2 = box2.a();
            float fB = svgElement.h.b();
            SVG.Box box3 = svgElement.h;
            float[] fArr = {f, f2, fA, f3, fA2, fB, box3.a, box3.b()};
            matrix.preConcat(this.a.getMatrix());
            matrix.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            RectF rectF = new RectF(f4, f5, f4, f5);
            for (int i = 2; i <= 6; i += 2) {
                float f6 = fArr[i];
                if (f6 < rectF.left) {
                    rectF.left = f6;
                }
                if (f6 > rectF.right) {
                    rectF.right = f6;
                }
                float f7 = fArr[i + 1];
                if (f7 < rectF.top) {
                    rectF.top = f7;
                }
                if (f7 > rectF.bottom) {
                    rectF.bottom = f7;
                }
            }
            SVG.SvgElement svgElement2 = (SVG.SvgElement) this.e.peek();
            SVG.Box box4 = svgElement2.h;
            float f8 = rectF.left;
            float f9 = rectF.top;
            if (box4 == null) {
                svgElement2.h = new SVG.Box(f8, f9, rectF.right - f8, rectF.bottom - f9);
                return;
            }
            SVG.Box box5 = new SVG.Box(f8, f9, rectF.right - f8, rectF.bottom - f9);
            if (f8 < box4.a) {
                box4.a = f8;
            }
            if (f9 < box4.b) {
                box4.b = f9;
            }
            if (box5.a() > box4.a()) {
                box4.c = box5.a() - box4.a;
            }
            if (box5.b() > box4.b()) {
                box4.d = box5.b() - box4.b;
            }
        }
    }

    public final void S(RendererState rendererState, SVG.Style style) {
        if (w(style, 4096L)) {
            rendererState.a.s = style.s;
        }
        if (w(style, 2048L)) {
            rendererState.a.r = style.r;
        }
        boolean zW = w(style, 1L);
        SVG.Colour colour = SVG.Colour.h;
        if (zW) {
            rendererState.a.g = style.g;
            SVG.SvgPaint svgPaint = style.g;
            rendererState.b = (svgPaint == null || svgPaint == colour) ? false : true;
        }
        if (w(style, 4L)) {
            rendererState.a.i = style.i;
        }
        if (w(style, 6149L)) {
            N(rendererState, true, rendererState.a.g);
        }
        if (w(style, 2L)) {
            rendererState.a.h = style.h;
        }
        if (w(style, 8L)) {
            rendererState.a.j = style.j;
            SVG.SvgPaint svgPaint2 = style.j;
            rendererState.c = (svgPaint2 == null || svgPaint2 == colour) ? false : true;
        }
        if (w(style, 16L)) {
            rendererState.a.k = style.k;
        }
        if (w(style, 6168L)) {
            N(rendererState, false, rendererState.a.j);
        }
        if (w(style, 34359738368L)) {
            rendererState.a.Q = style.Q;
        }
        if (w(style, 32L)) {
            SVG.Style style2 = rendererState.a;
            SVG.Length length = style.l;
            style2.l = length;
            rendererState.e.setStrokeWidth(length.a(this));
        }
        if (w(style, 64L)) {
            SVG.Style style3 = rendererState.a;
            Paint paint = rendererState.e;
            style3.m = style.m;
            int iOrdinal = style.m.ordinal();
            if (iOrdinal == 0) {
                paint.setStrokeCap(Paint.Cap.BUTT);
            } else if (iOrdinal == 1) {
                paint.setStrokeCap(Paint.Cap.ROUND);
            } else if (iOrdinal == 2) {
                paint.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (w(style, 128L)) {
            SVG.Style style4 = rendererState.a;
            Paint paint2 = rendererState.e;
            style4.n = style.n;
            int iOrdinal2 = style.n.ordinal();
            if (iOrdinal2 == 0) {
                paint2.setStrokeJoin(Paint.Join.MITER);
            } else if (iOrdinal2 == 1) {
                paint2.setStrokeJoin(Paint.Join.ROUND);
            } else if (iOrdinal2 == 2) {
                paint2.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (w(style, 256L)) {
            rendererState.a.o = style.o;
            rendererState.e.setStrokeMiter(style.o.floatValue());
        }
        if (w(style, 512L)) {
            rendererState.a.p = style.p;
        }
        if (w(style, 1024L)) {
            rendererState.a.q = style.q;
        }
        Typeface typefaceH = null;
        if (w(style, 1536L)) {
            SVG.Style style5 = rendererState.a;
            Paint paint3 = rendererState.e;
            SVG.Length[] lengthArr = style5.p;
            if (lengthArr == null) {
                paint3.setPathEffect(null);
            } else {
                int length2 = lengthArr.length;
                int i = length2 % 2 == 0 ? length2 : length2 * 2;
                float[] fArr = new float[i];
                float f = 0.0f;
                for (int i2 = 0; i2 < i; i2++) {
                    float fA = style5.p[i2 % length2].a(this);
                    fArr[i2] = fA;
                    f += fA;
                }
                if (f == 0.0f) {
                    paint3.setPathEffect(null);
                } else {
                    float fA2 = style5.q.a(this);
                    if (fA2 < 0.0f) {
                        fA2 = (fA2 % f) + f;
                    }
                    paint3.setPathEffect(new DashPathEffect(fArr, fA2));
                }
            }
        }
        if (w(style, 16384L)) {
            float textSize = this.c.d.getTextSize();
            rendererState.a.u = style.u;
            rendererState.d.setTextSize(style.u.b(this, textSize));
            rendererState.e.setTextSize(style.u.b(this, textSize));
        }
        if (w(style, 8192L)) {
            rendererState.a.t = style.t;
        }
        if (w(style, 32768L)) {
            if (style.v.intValue() == -1 && rendererState.a.v.intValue() > 100) {
                SVG.Style style6 = rendererState.a;
                style6.v = Integer.valueOf(style6.v.intValue() - 100);
            } else if (style.v.intValue() != 1 || rendererState.a.v.intValue() >= 900) {
                rendererState.a.v = style.v;
            } else {
                SVG.Style style7 = rendererState.a;
                style7.v = Integer.valueOf(style7.v.intValue() + 100);
            }
        }
        if (w(style, 65536L)) {
            rendererState.a.w = style.w;
        }
        if (w(style, 106496L)) {
            SVG.Style style8 = rendererState.a;
            ArrayList arrayList = style8.t;
            if (arrayList != null && this.b != null) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    typefaceH = h((String) obj, style8.v, style8.w);
                    if (typefaceH != null) {
                        break;
                    }
                }
            }
            if (typefaceH == null) {
                typefaceH = h("serif", style8.v, style8.w);
            }
            rendererState.d.setTypeface(typefaceH);
            rendererState.e.setTypeface(typefaceH);
        }
        if (w(style, 131072L)) {
            SVG.Style style9 = rendererState.a;
            Paint paint4 = rendererState.e;
            Paint paint5 = rendererState.d;
            style9.x = style.x;
            SVG.Style.TextDecoration textDecoration = style.x;
            SVG.Style.TextDecoration textDecoration2 = SVG.Style.TextDecoration.i;
            paint5.setStrikeThruText(textDecoration == textDecoration2);
            SVG.Style.TextDecoration textDecoration3 = style.x;
            SVG.Style.TextDecoration textDecoration4 = SVG.Style.TextDecoration.g;
            paint5.setUnderlineText(textDecoration3 == textDecoration4);
            paint4.setStrikeThruText(style.x == textDecoration2);
            paint4.setUnderlineText(style.x == textDecoration4);
        }
        if (w(style, 68719476736L)) {
            rendererState.a.y = style.y;
        }
        if (w(style, 262144L)) {
            rendererState.a.z = style.z;
        }
        if (w(style, 524288L)) {
            rendererState.a.A = style.A;
        }
        if (w(style, 2097152L)) {
            rendererState.a.C = style.C;
        }
        if (w(style, 4194304L)) {
            rendererState.a.D = style.D;
        }
        if (w(style, 8388608L)) {
            rendererState.a.E = style.E;
        }
        if (w(style, 16777216L)) {
            rendererState.a.F = style.F;
        }
        if (w(style, 33554432L)) {
            rendererState.a.G = style.G;
        }
        if (w(style, 1048576L)) {
            rendererState.a.B = style.B;
        }
        if (w(style, 268435456L)) {
            rendererState.a.J = style.J;
        }
        if (w(style, 536870912L)) {
            rendererState.a.K = style.K;
        }
        if (w(style, 1073741824L)) {
            rendererState.a.L = style.L;
        }
        if (w(style, 67108864L)) {
            rendererState.a.H = style.H;
        }
        if (w(style, 134217728L)) {
            rendererState.a.I = style.I;
        }
        if (w(style, 8589934592L)) {
            rendererState.a.O = style.O;
        }
        if (w(style, 17179869184L)) {
            rendererState.a.P = style.P;
        }
        if (w(style, 137438953472L)) {
            rendererState.a.R = style.R;
        }
    }

    public final void T(RendererState rendererState, SVG.SvgElementBase svgElementBase) {
        int i = 0;
        boolean z = svgElementBase.b == null;
        SVG.Style style = rendererState.a;
        Float fValueOf = Float.valueOf(1.0f);
        Boolean bool = Boolean.TRUE;
        style.F = bool;
        if (!z) {
            bool = Boolean.FALSE;
        }
        style.A = bool;
        style.B = null;
        style.J = null;
        style.r = fValueOf;
        style.H = SVG.Colour.g;
        style.I = fValueOf;
        style.L = null;
        style.M = null;
        style.N = fValueOf;
        style.O = null;
        style.P = fValueOf;
        style.Q = SVG.Style.VectorEffect.f;
        SVG.Style style2 = svgElementBase.e;
        if (style2 != null) {
            S(rendererState, style2);
        }
        ArrayList arrayList = this.b.b.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.b.b.a;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                CSSParser.Rule rule = (CSSParser.Rule) obj;
                if (CSSParser.g(rule.a, svgElementBase)) {
                    S(rendererState, rule.b);
                }
            }
        }
        SVG.Style style3 = svgElementBase.f;
        if (style3 != null) {
            S(rendererState, style3);
        }
    }

    public final void U() {
        int i;
        SVG.Style style = this.c.a;
        SVG.SvgPaint svgPaint = style.O;
        if (svgPaint instanceof SVG.Colour) {
            i = ((SVG.Colour) svgPaint).f;
        } else if (!(svgPaint instanceof SVG.CurrentColor)) {
            return;
        } else {
            i = style.s.f;
        }
        Float f = style.P;
        if (f != null) {
            i = i(i, f.floatValue());
        }
        this.a.drawColor(i);
    }

    public final boolean V() {
        Boolean bool = this.c.a.G;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Path b(SVG.SvgElement svgElement, SVG.Box box) {
        Path pathC;
        SVG.SvgElementBase svgElementBaseI = svgElement.a.i(this.c.a.J);
        if (svgElementBaseI == null) {
            o("ClipPath reference '%s' not found", this.c.a.J);
            return null;
        }
        SVG.ClipPath clipPath = (SVG.ClipPath) svgElementBaseI;
        this.d.push(this.c);
        this.c = t(clipPath);
        Boolean bool = clipPath.o;
        boolean z = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z) {
            matrix.preTranslate(box.a, box.b);
            matrix.preScale(box.c, box.d);
        }
        Matrix matrix2 = clipPath.n;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (SVG.SvgObject svgObject : clipPath.i) {
            if ((svgObject instanceof SVG.SvgElement) && (pathC = C((SVG.SvgElement) svgObject, true)) != null) {
                path.op(pathC, Path.Op.UNION);
            }
        }
        if (this.c.a.J != null) {
            if (clipPath.h == null) {
                clipPath.h = c(path);
            }
            Path pathB = b(clipPath, clipPath.h);
            if (pathB != null) {
                path.op(pathB, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.c = (RendererState) this.d.pop();
        return path;
    }

    public final float d(SVG.TextContainer textContainer) {
        TextWidthCalculator textWidthCalculator = new TextWidthCalculator();
        n(textContainer, textWidthCalculator);
        return textWidthCalculator.a;
    }

    public final void f(SVG.SvgElement svgElement, SVG.Box box) {
        Path pathB;
        if (this.c.a.J == null || (pathB = b(svgElement, box)) == null) {
            return;
        }
        this.a.clipPath(pathB);
    }

    public final void g(SVG.SvgElement svgElement) {
        SVG.SvgPaint svgPaint = this.c.a.g;
        if (svgPaint instanceof SVG.PaintReference) {
            j(true, svgElement.h, (SVG.PaintReference) svgPaint);
        }
        SVG.SvgPaint svgPaint2 = this.c.a.j;
        if (svgPaint2 instanceof SVG.PaintReference) {
            j(false, svgElement.h, (SVG.PaintReference) svgPaint2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0099 A[PHI: r11 r12 r15 r17
  0x0099: PHI (r11v17 float) = (r11v14 float), (r11v24 float) binds: [B:67:0x00c9, B:50:0x0092] A[DONT_GENERATE, DONT_INLINE]
  0x0099: PHI (r12v17 float) = (r12v15 float), (r12v24 float) binds: [B:67:0x00c9, B:50:0x0092] A[DONT_GENERATE, DONT_INLINE]
  0x0099: PHI (r15v15 float) = (r15v13 float), (r15v29 float) binds: [B:67:0x00c9, B:50:0x0092] A[DONT_GENERATE, DONT_INLINE]
  0x0099: PHI (r17v2 float) = (r17v1 float), (r17v4 float) binds: [B:67:0x00c9, B:50:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z, SVG.Box box, SVG.PaintReference paintReference) {
        float fB;
        float f;
        float fB2;
        float f2;
        float fB3;
        float fB4;
        float fB5;
        float fB6;
        SVG.SvgElementBase svgElementBaseI = this.b.i(paintReference.f);
        int i = 0;
        int i2 = 0;
        if (svgElementBaseI == null) {
            o("%s reference '%s' not found", z ? "Fill" : "Stroke", paintReference.f);
            SVG.SvgPaint svgPaint = paintReference.g;
            RendererState rendererState = this.c;
            if (svgPaint != null) {
                N(rendererState, z, svgPaint);
                return;
            } else if (z) {
                rendererState.b = false;
                return;
            } else {
                rendererState.c = false;
                return;
            }
        }
        boolean z2 = svgElementBaseI instanceof SVG.SvgLinearGradient;
        SVG.GradientSpread gradientSpread = SVG.GradientSpread.g;
        SVG.GradientSpread gradientSpread2 = SVG.GradientSpread.f;
        SVG.Colour colour = SVG.Colour.g;
        if (z2) {
            SVG.SvgLinearGradient svgLinearGradient = (SVG.SvgLinearGradient) svgElementBaseI;
            String str = svgLinearGradient.l;
            if (str != null) {
                q(svgLinearGradient, str);
            }
            Boolean bool = svgLinearGradient.i;
            Object[] objArr = bool != null && bool.booleanValue();
            RendererState rendererState2 = this.c;
            Paint paint = z ? rendererState2.d : rendererState2.e;
            if (objArr == true) {
                SVG.Box box2 = rendererState2.g;
                if (box2 == null) {
                    box2 = rendererState2.f;
                }
                SVG.Length length = svgLinearGradient.m;
                fB3 = length != null ? length.d(this) : 0.0f;
                SVG.Length length2 = svgLinearGradient.n;
                fB4 = length2 != null ? length2.f(this) : 0.0f;
                f2 = 0.0f;
                SVG.Length length3 = svgLinearGradient.o;
                fB5 = length3 != null ? length3.d(this) : box2.c;
                SVG.Length length4 = svgLinearGradient.p;
                if (length4 != null) {
                    fB6 = length4.f(this);
                } else {
                    fB6 = f2;
                }
            } else {
                f2 = 0.0f;
                SVG.Length length5 = svgLinearGradient.m;
                fB3 = length5 != null ? length5.b(this, 1.0f) : 0.0f;
                SVG.Length length6 = svgLinearGradient.n;
                fB4 = length6 != null ? length6.b(this, 1.0f) : 0.0f;
                SVG.Length length7 = svgLinearGradient.o;
                fB5 = length7 != null ? length7.b(this, 1.0f) : 1.0f;
                SVG.Length length8 = svgLinearGradient.p;
                if (length8 != null) {
                    fB6 = length8.b(this, 1.0f);
                } else {
                    fB6 = f2;
                }
            }
            float f3 = fB4;
            float f4 = fB5;
            float f5 = fB6;
            float f6 = fB3;
            P();
            this.c = t(svgLinearGradient);
            Matrix matrix = new Matrix();
            if (objArr == false) {
                matrix.preTranslate(box.a, box.b);
                matrix.preScale(box.c, box.d);
            }
            Matrix matrix2 = svgLinearGradient.j;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            int size = svgLinearGradient.h.size();
            if (size == 0) {
                O();
                RendererState rendererState3 = this.c;
                if (z) {
                    rendererState3.b = false;
                    return;
                } else {
                    rendererState3.c = false;
                    return;
                }
            }
            int[] iArr = new int[size];
            float[] fArr = new float[size];
            Iterator it = svgLinearGradient.h.iterator();
            int i3 = 0;
            float f7 = -1.0f;
            while (it.hasNext()) {
                SVG.Stop stop = (SVG.Stop) ((SVG.SvgObject) it.next());
                Float f8 = stop.h;
                float fFloatValue = f8 != null ? f8.floatValue() : f2;
                if (i3 == 0 || fFloatValue >= f7) {
                    fArr[i3] = fFloatValue;
                    f7 = fFloatValue;
                } else {
                    fArr[i3] = f7;
                }
                P();
                T(this.c, stop);
                SVG.Style style = this.c.a;
                SVG.Colour colour2 = (SVG.Colour) style.H;
                if (colour2 == null) {
                    colour2 = colour;
                }
                iArr[i3] = i(colour2.f, style.I.floatValue());
                i3++;
                O();
            }
            if ((f6 == f4 && f3 == f5) || size == 1) {
                O();
                paint.setColor(iArr[size - 1]);
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            SVG.GradientSpread gradientSpread3 = svgLinearGradient.k;
            if (gradientSpread3 != null) {
                if (gradientSpread3 == gradientSpread2) {
                    tileMode = Shader.TileMode.MIRROR;
                } else if (gradientSpread3 == gradientSpread) {
                    tileMode = Shader.TileMode.REPEAT;
                }
            }
            Shader.TileMode tileMode2 = tileMode;
            O();
            LinearGradient linearGradient = new LinearGradient(f6, f3, f4, f5, iArr, fArr, tileMode2);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            int iFloatValue = (int) (this.c.a.i.floatValue() * 256.0f);
            if (iFloatValue >= 0) {
                i = iFloatValue > 255 ? 255 : iFloatValue;
            }
            paint.setAlpha(i);
            return;
        }
        if (!(svgElementBaseI instanceof SVG.SvgRadialGradient)) {
            if (svgElementBaseI instanceof SVG.SolidColor) {
                SVG.SolidColor solidColor = (SVG.SolidColor) svgElementBaseI;
                SVG.Style style2 = solidColor.e;
                if (z) {
                    if (w(style2, 2147483648L)) {
                        RendererState rendererState4 = this.c;
                        SVG.Style style3 = rendererState4.a;
                        SVG.SvgPaint svgPaint2 = solidColor.e.M;
                        style3.g = svgPaint2;
                        rendererState4.b = svgPaint2 != null;
                    }
                    if (w(solidColor.e, 4294967296L)) {
                        this.c.a.i = solidColor.e.N;
                    }
                    if (w(solidColor.e, 6442450944L)) {
                        RendererState rendererState5 = this.c;
                        N(rendererState5, z, rendererState5.a.g);
                        return;
                    }
                    return;
                }
                if (w(style2, 2147483648L)) {
                    RendererState rendererState6 = this.c;
                    SVG.Style style4 = rendererState6.a;
                    SVG.SvgPaint svgPaint3 = solidColor.e.M;
                    style4.j = svgPaint3;
                    rendererState6.c = svgPaint3 != null;
                }
                if (w(solidColor.e, 4294967296L)) {
                    this.c.a.k = solidColor.e.N;
                }
                if (w(solidColor.e, 6442450944L)) {
                    RendererState rendererState7 = this.c;
                    N(rendererState7, z, rendererState7.a.j);
                    return;
                }
                return;
            }
            return;
        }
        SVG.SvgRadialGradient svgRadialGradient = (SVG.SvgRadialGradient) svgElementBaseI;
        String str2 = svgRadialGradient.l;
        if (str2 != null) {
            q(svgRadialGradient, str2);
        }
        Boolean bool2 = svgRadialGradient.i;
        Object[] objArr2 = bool2 != null && bool2.booleanValue();
        RendererState rendererState8 = this.c;
        Paint paint2 = z ? rendererState8.d : rendererState8.e;
        if (objArr2 == true) {
            SVG.Length length9 = new SVG.Length(50.0f, SVG.Unit.j);
            SVG.Length length10 = svgRadialGradient.m;
            float fD = length10 != null ? length10.d(this) : length9.d(this);
            SVG.Length length11 = svgRadialGradient.n;
            fB = length11 != null ? length11.f(this) : length9.f(this);
            SVG.Length length12 = svgRadialGradient.o;
            fB2 = length12 != null ? length12.a(this) : length9.a(this);
            f = fD;
        } else {
            SVG.Length length13 = svgRadialGradient.m;
            float fB7 = length13 != null ? length13.b(this, 1.0f) : 0.5f;
            SVG.Length length14 = svgRadialGradient.n;
            fB = length14 != null ? length14.b(this, 1.0f) : 0.5f;
            SVG.Length length15 = svgRadialGradient.o;
            f = fB7;
            fB2 = length15 != null ? length15.b(this, 1.0f) : 0.5f;
        }
        float f9 = fB;
        P();
        this.c = t(svgRadialGradient);
        Matrix matrix3 = new Matrix();
        if (objArr2 == false) {
            matrix3.preTranslate(box.a, box.b);
            matrix3.preScale(box.c, box.d);
        }
        Matrix matrix4 = svgRadialGradient.j;
        if (matrix4 != null) {
            matrix3.preConcat(matrix4);
        }
        int size2 = svgRadialGradient.h.size();
        if (size2 == 0) {
            O();
            RendererState rendererState9 = this.c;
            if (z) {
                rendererState9.b = false;
                return;
            } else {
                rendererState9.c = false;
                return;
            }
        }
        int[] iArr2 = new int[size2];
        float[] fArr2 = new float[size2];
        Iterator it2 = svgRadialGradient.h.iterator();
        int i4 = 0;
        float f10 = -1.0f;
        while (it2.hasNext()) {
            SVG.Stop stop2 = (SVG.Stop) ((SVG.SvgObject) it2.next());
            Float f11 = stop2.h;
            float fFloatValue2 = f11 != null ? f11.floatValue() : 0.0f;
            if (i4 == 0 || fFloatValue2 >= f10) {
                fArr2[i4] = fFloatValue2;
                f10 = fFloatValue2;
            } else {
                fArr2[i4] = f10;
            }
            P();
            T(this.c, stop2);
            SVG.Style style5 = this.c.a;
            SVG.Colour colour3 = (SVG.Colour) style5.H;
            if (colour3 == null) {
                colour3 = colour;
            }
            iArr2[i4] = i(colour3.f, style5.I.floatValue());
            i4++;
            O();
        }
        if (fB2 == 0.0f || size2 == 1) {
            O();
            paint2.setColor(iArr2[size2 - 1]);
            return;
        }
        Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
        SVG.GradientSpread gradientSpread4 = svgRadialGradient.k;
        if (gradientSpread4 != null) {
            if (gradientSpread4 == gradientSpread2) {
                tileMode3 = Shader.TileMode.MIRROR;
            } else if (gradientSpread4 == gradientSpread) {
                tileMode3 = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode4 = tileMode3;
        O();
        RadialGradient radialGradient = new RadialGradient(f, f9, fB2, iArr2, fArr2, tileMode4);
        radialGradient.setLocalMatrix(matrix3);
        paint2.setShader(radialGradient);
        int iFloatValue2 = (int) (this.c.a.i.floatValue() * 256.0f);
        if (iFloatValue2 >= 0) {
            i2 = iFloatValue2 > 255 ? 255 : iFloatValue2;
        }
        paint2.setAlpha(i2);
    }

    public final boolean k() {
        Boolean bool = this.c.a.F;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    public final void l(SVG.SvgElement svgElement, Path path) {
        float f;
        float fD;
        float f2;
        float fD2;
        boolean z;
        boolean z2;
        SVG.SvgPaint svgPaint = this.c.a.g;
        boolean z3 = svgPaint instanceof SVG.PaintReference;
        Canvas canvas = this.a;
        if (z3) {
            SVG.SvgElementBase svgElementBaseI = this.b.i(((SVG.PaintReference) svgPaint).f);
            if (svgElementBaseI instanceof SVG.Pattern) {
                SVG.Pattern pattern = (SVG.Pattern) svgElementBaseI;
                Boolean bool = pattern.p;
                boolean z4 = bool != null && bool.booleanValue();
                String str = pattern.w;
                if (str != null) {
                    s(pattern, str);
                }
                SVG.Length length = pattern.s;
                if (z4) {
                    fD = length != null ? length.d(this) : 0.0f;
                    SVG.Length length2 = pattern.t;
                    f2 = length2 != null ? length2.f(this) : 0.0f;
                    SVG.Length length3 = pattern.u;
                    fD2 = length3 != null ? length3.d(this) : 0.0f;
                    SVG.Length length4 = pattern.v;
                    f = length4 != null ? length4.f(this) : 0.0f;
                } else {
                    float fB = length != null ? length.b(this, 1.0f) : 0.0f;
                    SVG.Length length5 = pattern.t;
                    float fB2 = length5 != null ? length5.b(this, 1.0f) : 0.0f;
                    SVG.Length length6 = pattern.u;
                    float fB3 = length6 != null ? length6.b(this, 1.0f) : 0.0f;
                    SVG.Length length7 = pattern.v;
                    float fB4 = length7 != null ? length7.b(this, 1.0f) : 0.0f;
                    SVG.Box box = svgElement.h;
                    float f3 = box.a;
                    float f4 = box.c;
                    float f5 = (fB * f4) + f3;
                    float f6 = box.b;
                    float f7 = box.d;
                    float f8 = fB3 * f4;
                    f = fB4 * f7;
                    fD = f5;
                    f2 = (fB2 * f7) + f6;
                    fD2 = f8;
                }
                if (fD2 == 0.0f || f == 0.0f) {
                    return;
                }
                PreserveAspectRatio preserveAspectRatio = pattern.n;
                if (preserveAspectRatio == null) {
                    preserveAspectRatio = PreserveAspectRatio.d;
                }
                P();
                canvas.clipPath(path);
                RendererState rendererState = new RendererState();
                S(rendererState, SVG.Style.a());
                rendererState.a.A = Boolean.FALSE;
                u(pattern, rendererState);
                this.c = rendererState;
                SVG.Box box2 = svgElement.h;
                Matrix matrix = pattern.r;
                if (matrix != null) {
                    canvas.concat(matrix);
                    Matrix matrix2 = new Matrix();
                    if (pattern.r.invert(matrix2)) {
                        SVG.Box box3 = svgElement.h;
                        float f9 = box3.a;
                        float f10 = box3.b;
                        float fA = box3.a();
                        z = true;
                        SVG.Box box4 = svgElement.h;
                        z2 = false;
                        float f11 = box4.b;
                        float fA2 = box4.a();
                        float fB5 = svgElement.h.b();
                        SVG.Box box5 = svgElement.h;
                        float[] fArr = {f9, f10, fA, f11, fA2, fB5, box5.a, box5.b()};
                        matrix2.mapPoints(fArr);
                        float f12 = fArr[0];
                        float f13 = fArr[1];
                        RectF rectF = new RectF(f12, f13, f12, f13);
                        for (int i = 2; i <= 6; i += 2) {
                            float f14 = fArr[i];
                            if (f14 < rectF.left) {
                                rectF.left = f14;
                            }
                            if (f14 > rectF.right) {
                                rectF.right = f14;
                            }
                            float f15 = fArr[i + 1];
                            if (f15 < rectF.top) {
                                rectF.top = f15;
                            }
                            if (f15 > rectF.bottom) {
                                rectF.bottom = f15;
                            }
                        }
                        float f16 = rectF.left;
                        float f17 = rectF.top;
                        box2 = new SVG.Box(f16, f17, rectF.right - f16, rectF.bottom - f17);
                    } else {
                        z = true;
                        z2 = false;
                    }
                } else {
                    z = true;
                    z2 = false;
                }
                float fFloor = (((float) Math.floor((box2.a - fD) / fD2)) * fD2) + fD;
                float fA3 = box2.a();
                float fB6 = box2.b();
                SVG.Box box6 = new SVG.Box(0.0f, 0.0f, fD2, f);
                boolean zE = E();
                for (float fFloor2 = (((float) Math.floor((box2.b - f2) / f)) * f) + f2; fFloor2 < fB6; fFloor2 += f) {
                    float f18 = fFloor;
                    while (f18 < fA3) {
                        box6.a = f18;
                        box6.b = fFloor2;
                        P();
                        if (!this.c.a.A.booleanValue()) {
                            M(box6.a, box6.b, box6.c, box6.d);
                        }
                        SVG.Box box7 = pattern.o;
                        if (box7 != null) {
                            canvas.concat(e(box6, box7, preserveAspectRatio));
                        } else {
                            Boolean bool2 = pattern.q;
                            boolean z5 = (bool2 == null || bool2.booleanValue()) ? z : z2;
                            canvas.translate(f18, fFloor2);
                            if (!z5) {
                                SVG.Box box8 = svgElement.h;
                                canvas.scale(box8.c, box8.d);
                            }
                        }
                        Iterator it = pattern.i.iterator();
                        while (it.hasNext()) {
                            G((SVG.SvgObject) it.next());
                        }
                        O();
                        f18 += fD2;
                        fB6 = fB6;
                        fFloor = fFloor;
                    }
                }
                if (zE) {
                    D(pattern.h);
                }
                O();
                return;
            }
        }
        canvas.drawPath(path, this.c.d);
    }

    public final void m(Path path) {
        RendererState rendererState = this.c;
        SVG.Style.VectorEffect vectorEffect = rendererState.a.Q;
        SVG.Style.VectorEffect vectorEffect2 = SVG.Style.VectorEffect.g;
        Canvas canvas = this.a;
        if (vectorEffect != vectorEffect2) {
            canvas.drawPath(path, rendererState.e);
            return;
        }
        Matrix matrix = canvas.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        canvas.setMatrix(new Matrix());
        Shader shader = this.c.e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        canvas.drawPath(path2, this.c.e);
        canvas.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    public final void n(SVG.TextContainer textContainer, TextProcessor textProcessor) {
        float f;
        float f2;
        float fD;
        SVG.Style.TextAnchor textAnchorV;
        if (k()) {
            Iterator it = textContainer.i.iterator();
            boolean z = true;
            while (it.hasNext()) {
                SVG.SvgObject svgObject = (SVG.SvgObject) it.next();
                if (svgObject instanceof SVG.TextSequence) {
                    textProcessor.b(Q(((SVG.TextSequence) svgObject).c, z, !it.hasNext()));
                } else if (textProcessor.a((SVG.TextContainer) svgObject)) {
                    boolean z2 = svgObject instanceof SVG.TextPath;
                    SVG.Style.TextAnchor textAnchor = SVG.Style.TextAnchor.g;
                    SVG.Style.TextAnchor textAnchor2 = SVG.Style.TextAnchor.f;
                    float f3 = 0.0f;
                    if (z2) {
                        P();
                        SVG.TextPath textPath = (SVG.TextPath) svgObject;
                        T(this.c, textPath);
                        if (k() && V()) {
                            SVG.SvgElementBase svgElementBaseI = textPath.a.i(textPath.n);
                            if (svgElementBaseI == null) {
                                o("TextPath reference '%s' not found", textPath.n);
                            } else {
                                SVG.Path path = (SVG.Path) svgElementBaseI;
                                PathConverter pathConverter = new PathConverter(path.o);
                                Matrix matrix = path.n;
                                Path path2 = pathConverter.a;
                                if (matrix != null) {
                                    path2.transform(matrix);
                                }
                                PathMeasure pathMeasure = new PathMeasure(path2, false);
                                SVG.Length length = textPath.o;
                                f3 = length != null ? length.b(this, pathMeasure.getLength()) : 0.0f;
                                SVG.Style.TextAnchor textAnchorV2 = v();
                                if (textAnchorV2 != textAnchor2) {
                                    float fD2 = d(textPath);
                                    if (textAnchorV2 == textAnchor) {
                                        fD2 /= 2.0f;
                                    }
                                    f3 -= fD2;
                                }
                                g((SVG.SvgElement) textPath.p);
                                boolean zE = E();
                                n(textPath, new PathTextDrawer(path2, f3));
                                if (zE) {
                                    D(textPath.h);
                                }
                            }
                        }
                        O();
                    } else if (svgObject instanceof SVG.TSpan) {
                        P();
                        SVG.TSpan tSpan = (SVG.TSpan) svgObject;
                        T(this.c, tSpan);
                        if (k()) {
                            ArrayList arrayList = tSpan.n;
                            boolean z3 = arrayList != null && arrayList.size() > 0;
                            boolean z4 = textProcessor instanceof PlainTextDrawer;
                            if (z4) {
                                float fD3 = !z3 ? ((PlainTextDrawer) textProcessor).a : ((SVG.Length) tSpan.n.get(0)).d(this);
                                ArrayList arrayList2 = tSpan.o;
                                f2 = (arrayList2 == null || arrayList2.size() == 0) ? ((PlainTextDrawer) textProcessor).b : ((SVG.Length) tSpan.o.get(0)).f(this);
                                ArrayList arrayList3 = tSpan.p;
                                fD = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((SVG.Length) tSpan.p.get(0)).d(this);
                                ArrayList arrayList4 = tSpan.q;
                                if (arrayList4 != null && arrayList4.size() != 0) {
                                    f3 = ((SVG.Length) tSpan.q.get(0)).f(this);
                                }
                                float f4 = fD3;
                                f = f3;
                                f3 = f4;
                            } else {
                                f = 0.0f;
                                f2 = 0.0f;
                                fD = 0.0f;
                            }
                            if (z3 && (textAnchorV = v()) != textAnchor2) {
                                float fD4 = d(tSpan);
                                if (textAnchorV == textAnchor) {
                                    fD4 /= 2.0f;
                                }
                                f3 -= fD4;
                            }
                            g((SVG.SvgElement) tSpan.r);
                            if (z4) {
                                PlainTextDrawer plainTextDrawer = (PlainTextDrawer) textProcessor;
                                plainTextDrawer.a = f3 + fD;
                                plainTextDrawer.b = f2 + f;
                            }
                            boolean zE2 = E();
                            n(tSpan, textProcessor);
                            if (zE2) {
                                D(tSpan.h);
                            }
                        }
                        O();
                    } else if (svgObject instanceof SVG.TRef) {
                        P();
                        SVG.TRef tRef = (SVG.TRef) svgObject;
                        T(this.c, tRef);
                        if (k()) {
                            g((SVG.SvgElement) tRef.o);
                            SVG.SvgElementBase svgElementBaseI2 = svgObject.a.i(tRef.n);
                            if (svgElementBaseI2 == null || !(svgElementBaseI2 instanceof SVG.TextContainer)) {
                                o("Tref reference '%s' not found", tRef.n);
                            } else {
                                StringBuilder sb = new StringBuilder();
                                p((SVG.TextContainer) svgElementBaseI2, sb);
                                if (sb.length() > 0) {
                                    textProcessor.b(sb.toString());
                                }
                            }
                        }
                        O();
                    }
                }
                z = false;
            }
        }
    }

    public final void p(SVG.TextContainer textContainer, StringBuilder sb) {
        Iterator it = textContainer.i.iterator();
        boolean z = true;
        while (it.hasNext()) {
            SVG.SvgObject svgObject = (SVG.SvgObject) it.next();
            if (svgObject instanceof SVG.TextContainer) {
                p((SVG.TextContainer) svgObject, sb);
            } else if (svgObject instanceof SVG.TextSequence) {
                sb.append(Q(((SVG.TextSequence) svgObject).c, z, !it.hasNext()));
            }
            z = false;
        }
    }

    public final RendererState t(SVG.SvgElementBase svgElementBase) {
        RendererState rendererState = new RendererState();
        S(rendererState, SVG.Style.a());
        u(svgElementBase, rendererState);
        return rendererState;
    }

    public final void u(SVG.SvgObject svgObject, RendererState rendererState) {
        int i;
        ArrayList arrayList = new ArrayList();
        while (true) {
            i = 0;
            if (svgObject instanceof SVG.SvgElementBase) {
                arrayList.add(0, (SVG.SvgElementBase) svgObject);
            }
            Object obj = svgObject.b;
            if (obj == null) {
                break;
            } else {
                svgObject = (SVG.SvgObject) obj;
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            T(rendererState, (SVG.SvgElementBase) obj2);
        }
        RendererState rendererState2 = this.c;
        rendererState.g = rendererState2.g;
        rendererState.f = rendererState2.f;
    }

    public final SVG.Style.TextAnchor v() {
        SVG.Style.TextAnchor textAnchor;
        SVG.Style style = this.c.a;
        if (style.y == SVG.Style.TextDirection.f || (textAnchor = style.z) == SVG.Style.TextAnchor.g) {
            return style.z;
        }
        SVG.Style.TextAnchor textAnchor2 = SVG.Style.TextAnchor.f;
        return textAnchor == textAnchor2 ? SVG.Style.TextAnchor.h : textAnchor2;
    }

    public final Path x(SVG.Circle circle) {
        SVG.Length length = circle.o;
        float fD = length != null ? length.d(this) : 0.0f;
        SVG.Length length2 = circle.p;
        float f = length2 != null ? length2.f(this) : 0.0f;
        float fA = circle.q.a(this);
        float f2 = fD - fA;
        float f3 = f - fA;
        float f4 = fD + fA;
        float f5 = f + fA;
        if (circle.h == null) {
            float f6 = 2.0f * fA;
            circle.h = new SVG.Box(f2, f3, f6, f6);
        }
        float f7 = fA * 0.5522848f;
        Path path = new Path();
        path.moveTo(fD, f3);
        float f8 = fD + f7;
        float f9 = f - f7;
        path.cubicTo(f8, f3, f4, f9, f4, f);
        float f10 = f + f7;
        path.cubicTo(f4, f10, f8, f5, fD, f5);
        float f11 = fD - f7;
        path.cubicTo(f11, f5, f2, f10, f2, f);
        path.cubicTo(f2, f9, f11, f3, fD, f3);
        path.close();
        return path;
    }

    public final Path y(SVG.Ellipse ellipse) {
        SVG.Length length = ellipse.o;
        float fD = length != null ? length.d(this) : 0.0f;
        SVG.Length length2 = ellipse.p;
        float f = length2 != null ? length2.f(this) : 0.0f;
        float fD2 = ellipse.q.d(this);
        float f2 = ellipse.r.f(this);
        float f3 = fD - fD2;
        float f4 = f - f2;
        float f5 = fD + fD2;
        float f6 = f + f2;
        if (ellipse.h == null) {
            ellipse.h = new SVG.Box(f3, f4, fD2 * 2.0f, 2.0f * f2);
        }
        float f7 = fD2 * 0.5522848f;
        float f8 = f2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fD, f4);
        float f9 = fD + f7;
        float f10 = f - f8;
        path.cubicTo(f9, f4, f5, f10, f5, f);
        float f11 = f + f8;
        path.cubicTo(f5, f11, f9, f6, fD, f6);
        float f12 = fD - f7;
        path.cubicTo(f12, f6, f3, f11, f3, f);
        path.cubicTo(f3, f10, f12, f4, fD, f4);
        path.close();
        return path;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class RendererState {
        public final SVG.Style a;
        public boolean b;
        public boolean c;
        public final Paint d;
        public final Paint e;
        public SVG.Box f;
        public SVG.Box g;
        public boolean h;

        public RendererState(RendererState rendererState) {
            this.b = rendererState.b;
            this.c = rendererState.c;
            this.d = new Paint(rendererState.d);
            this.e = new Paint(rendererState.e);
            SVG.Box box = rendererState.f;
            if (box != null) {
                this.f = new SVG.Box(box);
            }
            SVG.Box box2 = rendererState.g;
            if (box2 != null) {
                this.g = new SVG.Box(box2);
            }
            this.h = rendererState.h;
            try {
                this.a = (SVG.Style) rendererState.a.clone();
            } catch (CloneNotSupportedException e) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e);
                this.a = SVG.Style.a();
            }
        }

        public RendererState() {
            Paint paint = new Paint();
            this.d = paint;
            paint.setFlags(193);
            paint.setHinting(0);
            paint.setStyle(Paint.Style.FILL);
            Typeface typeface = Typeface.DEFAULT;
            paint.setTypeface(typeface);
            Paint paint2 = new Paint();
            this.e = paint2;
            paint2.setFlags(193);
            paint2.setHinting(0);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setTypeface(typeface);
            this.a = SVG.Style.a();
        }
    }
}
