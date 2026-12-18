package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ShapeAppearancePathProvider {
    public final ShapePath[] a = new ShapePath[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final ShapePath g = new ShapePath();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public final boolean l = true;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Lazy {
        public static final ShapeAppearancePathProvider a = new ShapeAppearancePathProvider();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    public interface PathListener {
        void a(ShapePath shapePath, Matrix matrix, int i);

        void b(ShapePath shapePath, Matrix matrix, int i);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ShapeAppearancePathSpec {
    }

    public ShapeAppearancePathProvider() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new ShapePath();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    public static ShapeAppearancePathProvider b() {
        return Lazy.a;
    }

    public final void a(ShapeAppearanceModel shapeAppearanceModel, float f, RectF rectF, PathListener pathListener, Path path) {
        Matrix[] matrixArr;
        float[] fArr;
        int i;
        ShapePath[] shapePathArr;
        Matrix[] matrixArr2;
        EdgeTreatment edgeTreatment;
        CornerSize cornerSize;
        CornerTreatment cornerTreatment;
        path.rewind();
        Path path2 = this.e;
        path2.rewind();
        Path path3 = this.f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i2 = 0;
        while (true) {
            matrixArr = this.c;
            fArr = this.h;
            shapePathArr = this.a;
            matrixArr2 = this.b;
            if (i2 >= 4) {
                break;
            }
            if (i2 == 1) {
                cornerSize = shapeAppearanceModel.g;
            } else if (i2 != 2) {
                cornerSize = i2 != 3 ? shapeAppearanceModel.f : shapeAppearanceModel.e;
            } else {
                cornerSize = shapeAppearanceModel.h;
            }
            if (i2 == 1) {
                cornerTreatment = shapeAppearanceModel.c;
            } else if (i2 != 2) {
                cornerTreatment = i2 != 3 ? shapeAppearanceModel.b : shapeAppearanceModel.a;
            } else {
                cornerTreatment = shapeAppearanceModel.d;
            }
            ShapePath shapePath = shapePathArr[i2];
            cornerTreatment.getClass();
            cornerTreatment.a(shapePath, f, cornerSize.a(rectF));
            int i3 = i2 + 1;
            float f2 = (i3 % 4) * 90;
            matrixArr2[i2].reset();
            PointF pointF = this.d;
            if (i2 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i2 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i2 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f2);
            ShapePath shapePath2 = shapePathArr[i2];
            fArr[0] = shapePath2.c;
            fArr[1] = shapePath2.d;
            matrixArr2[i2].mapPoints(fArr);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr[0], fArr[1]);
            matrixArr[i2].preRotate(f2);
            i2 = i3;
        }
        char c = 1;
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            ShapePath shapePath3 = shapePathArr[i4];
            fArr[0] = shapePath3.a;
            fArr[c] = shapePath3.b;
            matrixArr2[i4].mapPoints(fArr);
            if (i4 == 0) {
                path.moveTo(fArr[0], fArr[c]);
            } else {
                path.lineTo(fArr[0], fArr[c]);
            }
            shapePathArr[i4].b(matrixArr2[i4], path);
            if (pathListener != null) {
                pathListener.a(shapePathArr[i4], matrixArr2[i4], i4);
            }
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            ShapePath shapePath4 = shapePathArr[i4];
            fArr[0] = shapePath4.c;
            fArr[1] = shapePath4.d;
            matrixArr2[i4].mapPoints(fArr);
            ShapePath shapePath5 = shapePathArr[i6];
            float f3 = shapePath5.a;
            float[] fArr2 = this.i;
            fArr2[0] = f3;
            fArr2[1] = shapePath5.b;
            matrixArr2[i6].mapPoints(fArr2);
            Matrix[] matrixArr3 = matrixArr;
            double d = fArr[0] - fArr2[0];
            float f4 = fArr[1] - fArr2[1];
            ShapePath[] shapePathArr2 = shapePathArr;
            float fMax = Math.max(((float) Math.hypot(d, f4)) - 0.001f, 0.0f);
            ShapePath shapePath6 = shapePathArr2[i4];
            fArr[0] = shapePath6.c;
            fArr[1] = shapePath6.d;
            matrixArr2[i4].mapPoints(fArr);
            float fAbs = (i4 == 1 || i4 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            ShapePath shapePath7 = this.g;
            shapePath7.e(0.0f, 0.0f, 270.0f, 0.0f);
            if (i4 == 1) {
                edgeTreatment = shapeAppearanceModel.k;
            } else if (i4 != 2) {
                edgeTreatment = i4 != 3 ? shapeAppearanceModel.j : shapeAppearanceModel.i;
            } else {
                edgeTreatment = shapeAppearanceModel.l;
            }
            edgeTreatment.b(fMax, fAbs, f, shapePath7);
            Path path4 = this.j;
            path4.reset();
            shapePath7.b(matrixArr3[i4], path4);
            if (this.l && (edgeTreatment.a() || c(path4, i4) || c(path4, i6))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = shapePath7.a;
                c = 1;
                fArr[1] = shapePath7.b;
                matrixArr3[i4].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                shapePath7.b(matrixArr3[i4], path2);
            } else {
                c = 1;
                shapePath7.b(matrixArr3[i4], path);
            }
            if (pathListener != null) {
                pathListener.b(shapePath7, matrixArr3[i4], i4);
            }
            shapePathArr = shapePathArr2;
            i4 = i5;
            matrixArr = matrixArr3;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean c(Path path, int i) {
        Path path2 = this.k;
        path2.reset();
        this.a[i].b(this.b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
