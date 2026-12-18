package com.google.android.material.transition.platform;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.annotation.RequiresApi;
import com.google.android.material.canvas.CanvasCompat;
import defpackage.e3;
import defpackage.y5;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class TransitionUtils {
    public static final RectF a = new RectF();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface CornerSizeBinaryOperator {
    }

    public static View a(View view) {
        String resourceName = view.getResources().getResourceName(0);
        while (view != null) {
            if (view.getId() != 0) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        y5.f(resourceName, " is not a valid ancestor");
        return null;
    }

    public static RectF b(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new RectF(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }

    public static float c(float f, float f2, float f3) {
        return e3.a(f2, f, f3, f);
    }

    public static float d(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (z && (f5 < 0.0f || f5 > 1.0f)) {
            return c(f, f2, f5);
        }
        if (f5 < f3) {
            return f;
        }
        return f5 > f4 ? f2 : c(f, f2, (f5 - f3) / (f4 - f3));
    }

    public static int e(float f, float f2, float f3, int i, int i2) {
        if (f3 < f) {
            return i;
        }
        return f3 > f2 ? i2 : (int) c(i, i2, (f3 - f) / (f2 - f));
    }

    public static void f(Canvas canvas, Rect rect, float f, float f2, float f3, int i, CanvasCompat.CanvasOperation canvasOperation) {
        if (i <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        if (i < 255) {
            RectF rectF = a;
            rectF.set(rect);
            canvas.saveLayerAlpha(rectF, i);
        }
        canvasOperation.a(canvas);
        canvas.restoreToCount(iSave);
    }
}
