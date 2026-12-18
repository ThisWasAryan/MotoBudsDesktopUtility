package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.motion.widget.FloatLayout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MotionLabel extends View implements FloatLayout {
    public int f;
    public boolean g;
    public float h;
    public float i;
    public float j;
    public float k;
    public String l;
    public int m;
    public int n;
    public int o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;

    /* JADX INFO: renamed from: androidx.constraintlayout.utils.widget.MotionLabel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.utils.widget.MotionLabel$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            throw null;
        }
    }

    private float getHorizontalOffset() {
        Float.isNaN(this.k);
        this.l.getClass();
        throw null;
    }

    private float getVerticalOffset() {
        Float.isNaN(this.k);
        throw null;
    }

    public final void a() {
        Float.isNaN(this.t);
        Float.isNaN(this.u);
        Float.isNaN(this.v);
        Float.isNaN(this.w);
        throw null;
    }

    public float getRound() {
        return this.i;
    }

    public float getRoundPercent() {
        return this.h;
    }

    public float getScaleFromTextSize() {
        return this.k;
    }

    public float getTextBackgroundPanX() {
        return this.t;
    }

    public float getTextBackgroundPanY() {
        return this.u;
    }

    public float getTextBackgroundRotate() {
        return this.w;
    }

    public float getTextBackgroundZoom() {
        return this.v;
    }

    public int getTextOutlineColor() {
        return this.f;
    }

    public float getTextPanX() {
        return this.r;
    }

    public float getTextPanY() {
        return this.s;
    }

    public float getTextureHeight() {
        return this.p;
    }

    public float getTextureWidth() {
        return this.q;
    }

    public Typeface getTypeface() {
        throw null;
    }

    @Override // android.view.View
    public final void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        boolean zIsNaN = Float.isNaN(this.k);
        float f = zIsNaN ? 1.0f : this.j / this.k;
        boolean z = this.g;
        if (z || !zIsNaN) {
            if (z || f != 1.0f) {
                throw null;
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = Float.isNaN(this.k) ? 1.0f : this.j / this.k;
        super.onDraw(canvas);
        if (this.g || f != 1.0f) {
            throw null;
        }
        canvas.drawText(this.l, 0.0f + this.m + getHorizontalOffset(), this.n + getVerticalOffset(), null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.m = getPaddingLeft();
        getPaddingRight();
        this.n = getPaddingTop();
        getPaddingBottom();
        if (mode == 1073741824 && mode2 == 1073741824) {
            setMeasuredDimension(size, size2);
        } else {
            this.l.getClass();
            throw null;
        }
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i) {
        if ((i & 8388615) == 0) {
            i |= 8388611;
        }
        if ((i & 112) == 0) {
            i |= 48;
        }
        if (i != this.o) {
            invalidate();
        }
        this.o = i;
        int i2 = i & 112;
        if (i2 == 48) {
            this.s = -1.0f;
        } else if (i2 != 80) {
            this.s = 0.0f;
        } else {
            this.s = 1.0f;
        }
        int i3 = i & 8388615;
        if (i3 != 3) {
            if (i3 != 5) {
                if (i3 != 8388611) {
                    if (i3 != 8388613) {
                        this.r = 0.0f;
                        return;
                    }
                }
            }
            this.r = 1.0f;
            return;
        }
        this.r = -1.0f;
    }

    @RequiresApi
    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.i = f;
            float f2 = this.h;
            this.h = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.i != f;
        this.i = f;
        if (f != 0.0f) {
            setClipToOutline(true);
            getWidth();
            getHeight();
            throw null;
        }
        setClipToOutline(false);
        if (z) {
            invalidateOutline();
        }
    }

    @RequiresApi
    public void setRoundPercent(float f) {
        boolean z = this.h != f;
        this.h = f;
        if (f != 0.0f) {
            setClipToOutline(true);
            Math.min(getWidth(), getHeight());
            throw null;
        }
        setClipToOutline(false);
        if (z) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f) {
        this.k = f;
    }

    public void setText(CharSequence charSequence) {
        this.l = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f) {
        this.t = f;
        a();
        throw null;
    }

    public void setTextBackgroundPanY(float f) {
        this.u = f;
        a();
        throw null;
    }

    public void setTextBackgroundRotate(float f) {
        this.w = f;
        a();
        throw null;
    }

    public void setTextBackgroundZoom(float f) {
        this.v = f;
        a();
        throw null;
    }

    public void setTextFillColor(int i) {
        invalidate();
    }

    public void setTextOutlineColor(int i) {
        this.f = i;
        this.g = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f) {
        this.g = true;
        if (Float.isNaN(f)) {
            this.g = false;
        }
        invalidate();
    }

    public void setTextPanX(float f) {
        this.r = f;
        invalidate();
    }

    public void setTextPanY(float f) {
        this.s = f;
        invalidate();
    }

    public void setTextSize(float f) {
        this.j = f;
        StringBuilder sb = new StringBuilder();
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        sb.append(".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()");
        sb.append("  ");
        sb.append(f);
        sb.append(" / ");
        sb.append(this.k);
        Log.v("MotionLabel", sb.toString());
        Float.isNaN(this.k);
        throw null;
    }

    public void setTextureHeight(float f) {
        this.p = f;
        a();
        throw null;
    }

    public void setTextureWidth(float f) {
        this.q = f;
        a();
        throw null;
    }

    public void setTypeface(Typeface typeface) {
        throw null;
    }
}
