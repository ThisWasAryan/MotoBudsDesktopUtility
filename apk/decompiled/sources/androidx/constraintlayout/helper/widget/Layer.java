package androidx.constraintlayout.helper.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class Layer extends ConstraintHelper {
    public float A;
    public float B;
    public float n;
    public float o;
    public float p;
    public ConstraintLayout q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public View[] z;

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void f(ConstraintLayout constraintLayout) {
        e(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                typedArrayObtainStyledAttributes.getIndex(i);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void k() {
        int i;
        if (this.q != null && (i = this.g) != 0) {
            if (this.z.length != i) {
                this.z = new View[i];
            }
            for (int i2 = 0; i2 < this.g; i2++) {
                this.z[i2] = this.q.a(this.f[i2]);
            }
        }
        this.t = Float.NaN;
        this.u = Float.NaN;
        ConstraintWidget constraintWidget = ((ConstraintLayout.LayoutParams) getLayoutParams()).q0;
        constraintWidget.P(0);
        constraintWidget.M(0);
        n();
        layout(((int) this.x) - getPaddingLeft(), ((int) this.y) - getPaddingTop(), getPaddingRight() + ((int) this.v), getPaddingBottom() + ((int) this.w));
        o();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void l(ConstraintLayout constraintLayout) {
        this.q = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.p = rotation;
        } else {
            if (Float.isNaN(this.p)) {
                return;
            }
            this.p = rotation;
        }
    }

    public final void n() {
        if (this.q == null) {
            return;
        }
        if (Float.isNaN(this.t) || Float.isNaN(this.u)) {
            if (!Float.isNaN(this.n) && !Float.isNaN(this.o)) {
                this.u = this.o;
                this.t = this.n;
                return;
            }
            View[] viewArrH = h(this.q);
            int left = viewArrH[0].getLeft();
            int top = viewArrH[0].getTop();
            int right = viewArrH[0].getRight();
            int bottom = viewArrH[0].getBottom();
            for (int i = 0; i < this.g; i++) {
                View view = viewArrH[i];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.v = right;
            this.w = bottom;
            this.x = left;
            this.y = top;
            if (Float.isNaN(this.n)) {
                this.t = (left + right) / 2;
            } else {
                this.t = this.n;
            }
            if (Float.isNaN(this.o)) {
                this.u = (top + bottom) / 2;
            } else {
                this.u = this.o;
            }
        }
    }

    public final void o() {
        if (this.q == null) {
            return;
        }
        n();
        double radians = Float.isNaN(this.p) ? 0.0d : Math.toRadians(this.p);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f = this.r;
        float f2 = f * fCos;
        float f3 = this.s;
        float f4 = (-f3) * fSin;
        float f5 = f * fSin;
        float f6 = f3 * fCos;
        for (int i = 0; i < this.g; i++) {
            View view = this.z[i];
            int right = (view.getRight() + view.getLeft()) / 2;
            int bottom = (view.getBottom() + view.getTop()) / 2;
            float f7 = right - this.t;
            float f8 = bottom - this.u;
            float f9 = (((f4 * f8) + (f2 * f7)) - f7) + this.A;
            float f10 = (((f6 * f8) + (f7 * f5)) - f8) + this.B;
            view.setTranslationX(f9);
            view.setTranslationY(f10);
            view.setScaleY(this.s);
            view.setScaleX(this.r);
            if (!Float.isNaN(this.p)) {
                view.setRotation(this.p);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.q = (ConstraintLayout) getParent();
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i = 0; i < this.g; i++) {
            View viewA = this.q.a(this.f[i]);
            if (viewA != null) {
                viewA.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewA.setTranslationZ(viewA.getTranslationZ() + elevation);
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        d();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.n = f;
        o();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.o = f;
        o();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.p = f;
        o();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.r = f;
        o();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.s = f;
        o();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.A = f;
        o();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.B = f;
        o();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        d();
    }
}
