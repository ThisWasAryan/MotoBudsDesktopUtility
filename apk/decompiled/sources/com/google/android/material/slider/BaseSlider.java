package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.SeekBar;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.shape.CornerTreatment;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.slider.BaseOnChangeListener;
import com.google.android.material.slider.BaseOnSliderTouchListener;
import com.google.android.material.slider.BaseSlider;
import com.motorola.motobuds.R;
import defpackage.e3;
import defpackage.j;
import defpackage.yb;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends BaseOnChangeListener<S>, T extends BaseOnSliderTouchListener<S>> extends View {
    public static final /* synthetic */ int S = 0;
    public int A;
    public float B;
    public float[] C;
    public boolean D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public ColorStateList J;
    public ColorStateList K;
    public ColorStateList L;
    public ColorStateList M;
    public ColorStateList N;
    public Drawable O;
    public ArrayList P;
    public float Q;
    public int R;
    public boolean f;
    public ValueAnimator g;
    public ValueAnimator h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float s;
    public MotionEvent t;
    public LabelFormatter u;
    public boolean v;
    public float w;
    public float x;
    public ArrayList y;
    public int z;

    /* JADX INFO: renamed from: com.google.android.material.slider.BaseSlider$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((Float) valueAnimator.getAnimatedValue()).getClass();
            int i = BaseSlider.S;
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.slider.BaseSlider$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FullCornerDirection.values().length];
            a = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AccessibilityEventSender implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AccessibilityHelper extends ExploreByTouchHelper {
        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void n(ArrayList arrayList) {
            throw null;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean q(int i, int i2) {
            throw null;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void t(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.s);
            throw null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class FullCornerDirection {
        public static final FullCornerDirection f;
        public static final FullCornerDirection g;
        public static final FullCornerDirection h;
        public static final /* synthetic */ FullCornerDirection[] i;

        /* JADX INFO: Fake field, exist only in values array */
        FullCornerDirection EF0;

        static {
            FullCornerDirection fullCornerDirection = new FullCornerDirection("BOTH", 0);
            FullCornerDirection fullCornerDirection2 = new FullCornerDirection("LEFT", 1);
            f = fullCornerDirection2;
            FullCornerDirection fullCornerDirection3 = new FullCornerDirection("RIGHT", 2);
            g = fullCornerDirection3;
            FullCornerDirection fullCornerDirection4 = new FullCornerDirection("NONE", 3);
            h = fullCornerDirection4;
            i = new FullCornerDirection[]{fullCornerDirection, fullCornerDirection2, fullCornerDirection3, fullCornerDirection4};
        }

        public static FullCornerDirection valueOf(String str) {
            return (FullCornerDirection) Enum.valueOf(FullCornerDirection.class, str);
        }

        public static FullCornerDirection[] values() {
            return (FullCornerDirection[]) i.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new AnonymousClass1();
        public float f;
        public float g;
        public ArrayList h;
        public float i;
        public boolean j;

        /* JADX INFO: renamed from: com.google.android.material.slider.BaseSlider$SliderState$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class AnonymousClass1 implements Parcelable.Creator<SliderState> {
            @Override // android.os.Parcelable.Creator
            public final SliderState createFromParcel(Parcel parcel) {
                SliderState sliderState = new SliderState(parcel);
                sliderState.f = parcel.readFloat();
                sliderState.g = parcel.readFloat();
                ArrayList arrayList = new ArrayList();
                sliderState.h = arrayList;
                parcel.readList(arrayList, Float.class.getClassLoader());
                sliderState.i = parcel.readFloat();
                sliderState.j = parcel.createBooleanArray()[0];
                return sliderState;
            }

            @Override // android.os.Parcelable.Creator
            public final SliderState[] newArray(int i) {
                return new SliderState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.f);
            parcel.writeFloat(this.g);
            parcel.writeList(this.h);
            parcel.writeFloat(this.i);
            parcel.writeBooleanArray(new boolean[]{this.j});
        }
    }

    public final int a() {
        int i = this.i;
        if (i == 1 || i == 3) {
            throw null;
        }
        return 0;
    }

    public final ValueAnimator b(boolean z) {
        int iC;
        TimeInterpolator timeInterpolatorD;
        float fFloatValue = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z ? this.h : this.g;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : 0.0f);
        if (z) {
            iC = MotionUtils.c(getContext(), R.attr.motionDurationMedium4, 83);
            timeInterpolatorD = MotionUtils.d(getContext(), R.attr.motionEasingEmphasizedInterpolator, AnimationUtils.e);
        } else {
            iC = MotionUtils.c(getContext(), R.attr.motionDurationShort3, 117);
            timeInterpolatorD = MotionUtils.d(getContext(), R.attr.motionEasingEmphasizedAccelerateInterpolator, AnimationUtils.c);
        }
        valueAnimatorOfFloat.setDuration(iC);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorD);
        valueAnimatorOfFloat.addUpdateListener(new AnonymousClass1());
        return valueAnimatorOfFloat;
    }

    public final void c(Canvas canvas, int i, int i2, float f, Drawable drawable) {
        canvas.save();
        canvas.translate(((int) (n(f) * i)) - (drawable.getBounds().width() / 2.0f), i2 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void d() {
        if (this.f) {
            this.f = false;
            ValueAnimator valueAnimatorB = b(false);
            this.h = valueAnimatorB;
            this.g = null;
            valueAnimatorB.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.slider.BaseSlider.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    ViewUtils.d(ViewUtils.c(BaseSlider.this));
                    int i = BaseSlider.S;
                    throw null;
                }
            });
            this.h.start();
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        throw null;
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        f(this.N);
        throw null;
    }

    public final float[] e() {
        float fFloatValue = ((Float) this.y.get(0)).floatValue();
        float fFloatValue2 = ((Float) e3.d(this.y, 1)).floatValue();
        if (this.y.size() == 1) {
            fFloatValue = this.w;
        }
        float fN = n(fFloatValue);
        float fN2 = n(fFloatValue2);
        return j() ? new float[]{fN2, fN} : new float[]{fN, fN2};
    }

    public final void f(ColorStateList colorStateList) {
        colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final Drawable g(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        int intrinsicWidth = drawableNewDrawable.getIntrinsicWidth();
        int intrinsicHeight = drawableNewDrawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawableNewDrawable.setBounds(0, 0, this.k, this.l);
            return drawableNewDrawable;
        }
        float fMax = Math.max(this.k, this.l) / Math.max(intrinsicWidth, intrinsicHeight);
        drawableNewDrawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        return drawableNewDrawable;
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @VisibleForTesting
    public final int getAccessibilityFocusedVirtualViewId() {
        throw null;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public int getThumbRadius() {
        return this.k / 2;
    }

    @NonNull
    public List<Float> getValues() {
        return new ArrayList(this.y);
    }

    public final boolean h(double d) {
        double dDoubleValue = new BigDecimal(Double.toString(d)).divide(new BigDecimal(Float.toString(this.B)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final boolean i(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean j() {
        WeakHashMap weakHashMap = ViewCompat.a;
        return getLayoutDirection() == 1;
    }

    public final void k() {
        if (this.B <= 0.0f) {
            return;
        }
        s();
        int iMin = Math.min((int) (((this.x - this.w) / this.B) + 1.0f), (this.G / 0) + 1);
        if (this.C.length != iMin * 2) {
            this.C = new float[iMin * 2];
        }
        float f = this.G / (iMin - 1);
        for (int i = 0; i < iMin * 2; i += 2) {
            float[] fArr = this.C;
            fArr[i] = ((i / 2.0f) * f) + 0.0f;
            a();
            fArr[i + 1] = 0.0f;
        }
    }

    public final boolean l(int i) {
        int i2 = this.A;
        long j = ((long) i2) + ((long) i);
        long size = this.y.size() - 1;
        if (j < 0) {
            j = 0;
        } else if (j > size) {
            j = size;
        }
        int i3 = (int) j;
        this.A = i3;
        if (i3 == i2) {
            return false;
        }
        if (this.z != -1) {
            this.z = i3;
        }
        r();
        postInvalidate();
        return true;
    }

    public final void m(int i) {
        if (j()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        l(i);
    }

    public final float n(float f) {
        float f2 = this.w;
        float f3 = (f - f2) / (this.x - f2);
        return j() ? 1.0f - f3 : f3;
    }

    public boolean o() {
        if (this.z != -1) {
            return true;
        }
        float f = this.Q;
        if (j()) {
            f = 1.0f - f;
        }
        float f2 = this.x;
        float f3 = this.w;
        float fA = e3.a(f2, f3, f, f3);
        float fU = u(fA);
        this.z = 0;
        float fAbs = Math.abs(((Float) this.y.get(0)).floatValue() - fA);
        for (int i = 1; i < this.y.size(); i++) {
            float fAbs2 = Math.abs(((Float) this.y.get(i)).floatValue() - fA);
            float fU2 = u(((Float) this.y.get(i)).floatValue());
            if (Float.compare(fAbs2, fAbs) > 0) {
                break;
            }
            boolean z = !j() ? fU2 - fU >= 0.0f : fU2 - fU <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.z = i;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fU2 - fU) < 0.0f) {
                        this.z = -1;
                        return false;
                    }
                    if (z) {
                        this.z = i;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.z != -1;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(null);
        throw null;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.f = false;
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0102 A[LOOP:0: B:37:0x009c->B:57:0x0102, LOOP_END] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        BaseSlider<S, L, T> baseSlider;
        Canvas canvas2;
        float f;
        if (this.I) {
            s();
            k();
        }
        super.onDraw(canvas);
        a();
        int i = 0;
        float fFloatValue = ((Float) this.y.get(0)).floatValue();
        float fFloatValue2 = ((Float) e3.d(this.y, 1)).floatValue();
        if (fFloatValue2 < this.x || (this.y.size() > 1 && fFloatValue > this.w)) {
            int i2 = this.G;
            float[] fArrE = e();
            float f2 = i2;
            if ((fArrE[1] * f2) + 0.0f < i2) {
                if (this.n > 0) {
                    throw null;
                }
                Paint.Style style = Paint.Style.STROKE;
                throw null;
            }
            if ((fArrE[0] * f2) + 0.0f > 0.0f) {
                if (this.n > 0) {
                    throw null;
                }
                Paint.Style style2 = Paint.Style.STROKE;
                throw null;
            }
        }
        if (fFloatValue2 > this.w) {
            int i3 = this.G;
            float[] fArrE2 = e();
            float f3 = i3;
            float fU = (fArrE2[1] * f3) + 0.0f;
            float fU2 = (fArrE2[0] * f3) + 0.0f;
            if (this.n <= 0) {
                Paint.Style style3 = Paint.Style.STROKE;
                throw null;
            }
            FullCornerDirection fullCornerDirection = this.y.size() == 1 ? j() ? FullCornerDirection.g : FullCornerDirection.f : FullCornerDirection.h;
            for (int i4 = 0; i4 < this.y.size(); i4++) {
                if (this.y.size() > 1) {
                    if (i4 > 0) {
                        fU2 = u(((Float) this.y.get(i4 - 1)).floatValue());
                    }
                    fU = u(((Float) this.y.get(i4)).floatValue());
                    if (j()) {
                        fU = fU2;
                        fU2 = fU;
                    }
                }
                int iOrdinal = fullCornerDirection.ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        fU2 += this.n;
                        fU = (this.j / 2.0f) + fU;
                    } else if (iOrdinal == 3) {
                        f = this.n;
                        fU2 += f;
                    }
                    if (fU2 >= fU) {
                        throw null;
                    }
                } else {
                    fU2 -= this.j / 2.0f;
                    f = this.n;
                }
                fU -= f;
                if (fU2 >= fU) {
                    throw null;
                }
            }
        }
        if (this.D && this.B > 0.0f) {
            float[] fArrE3 = e();
            int iCeil = (int) Math.ceil(((this.C.length / 2.0f) - 1.0f) * fArrE3[0]);
            int iFloor = (int) Math.floor(((this.C.length / 2.0f) - 1.0f) * fArrE3[1]);
            if (iCeil > 0) {
                canvas.drawPoints(this.C, 0, iCeil * 2, null);
            }
            if (iCeil <= iFloor) {
                canvas.drawPoints(this.C, iCeil * 2, ((iFloor - iCeil) + 1) * 2, null);
            }
            int i5 = (iFloor + 1) * 2;
            float[] fArr = this.C;
            if (i5 < fArr.length) {
                canvas.drawPoints(fArr, i5, fArr.length - i5, null);
            }
        }
        if (this.q > 0) {
            if (this.y.size() >= 1) {
                float fFloatValue3 = ((Float) e3.d(this.y, 1)).floatValue();
                float f4 = this.x;
                if (fFloatValue3 < f4) {
                    canvas.drawPoint(u(f4), 0.0f, null);
                }
            }
            if (this.y.size() > 1) {
                float fFloatValue4 = ((Float) this.y.get(0)).floatValue();
                float f5 = this.w;
                if (fFloatValue4 > f5) {
                    canvas.drawPoint(u(f5), 0.0f, null);
                }
            }
        }
        if ((this.v || isFocused()) && isEnabled()) {
            int i6 = this.G;
            if (!(getBackground() instanceof RippleDrawable)) {
                canvas.drawCircle((int) ((n(((Float) this.y.get(this.A)).floatValue()) * i6) + 0.0f), 0.0f, this.m, null);
            }
        }
        int i7 = this.i;
        if (i7 == 0 || i7 == 1) {
            if (this.z != -1 && isEnabled()) {
                if (this.f) {
                    throw null;
                }
                this.f = true;
                ValueAnimator valueAnimatorB = b(true);
                this.g = valueAnimatorB;
                this.h = null;
                valueAnimatorB.start();
                throw null;
            }
            d();
        } else if (i7 == 2) {
            d();
        } else {
            if (i7 != 3) {
                yb.i(this.i, "Unexpected labelBehavior: ");
                return;
            }
            if (isEnabled()) {
                Rect rect = new Rect();
                ViewUtils.c(this).getHitRect(rect);
                if (getLocalVisibleRect(rect)) {
                    if (this.f) {
                        throw null;
                    }
                    this.f = true;
                    ValueAnimator valueAnimatorB2 = b(true);
                    this.g = valueAnimatorB2;
                    this.h = null;
                    valueAnimatorB2.start();
                    throw null;
                }
            }
            d();
        }
        int i8 = this.G;
        while (i < this.y.size()) {
            float fFloatValue5 = ((Float) this.y.get(i)).floatValue();
            Drawable drawable = this.O;
            if (drawable != null) {
                baseSlider = this;
                canvas2 = canvas;
                baseSlider.c(canvas2, i8, 0, fFloatValue5, drawable);
            } else {
                baseSlider = this;
                canvas2 = canvas;
                if (i < baseSlider.P.size()) {
                    baseSlider.c(canvas2, i8, 0, fFloatValue5, (Drawable) baseSlider.P.get(i));
                } else {
                    if (!baseSlider.isEnabled()) {
                        canvas2.drawCircle((baseSlider.n(fFloatValue5) * i8) + 0.0f, 0.0f, baseSlider.getThumbRadius(), null);
                    }
                    baseSlider.c(canvas2, i8, 0, fFloatValue5, null);
                }
            }
            i++;
            this = baseSlider;
            canvas = canvas2;
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!z) {
            this.z = -1;
            throw null;
        }
        if (i == 1) {
            l(Integer.MAX_VALUE);
            throw null;
        }
        if (i == 2) {
            l(Integer.MIN_VALUE);
            throw null;
        }
        if (i == 17) {
            m(Integer.MAX_VALUE);
            throw null;
        }
        if (i != 66) {
            throw null;
        }
        m(Integer.MIN_VALUE);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Float fValueOf;
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.y.size() == 1) {
            this.z = 0;
        }
        Boolean boolValueOf = null;
        if (this.z == -1) {
            if (i != 61) {
                if (i == 66) {
                    this.z = this.A;
                    postInvalidate();
                    boolValueOf = Boolean.TRUE;
                } else if (i == 81) {
                    l(1);
                    boolValueOf = Boolean.TRUE;
                } else if (i == 69) {
                    l(-1);
                    boolValueOf = Boolean.TRUE;
                } else if (i != 70) {
                    switch (i) {
                        case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                            m(-1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                            m(1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                            this.z = this.A;
                            postInvalidate();
                            boolValueOf = Boolean.TRUE;
                            break;
                    }
                } else {
                    l(1);
                    boolValueOf = Boolean.TRUE;
                }
            } else if (keyEvent.hasNoModifiers()) {
                boolValueOf = Boolean.valueOf(l(1));
            } else {
                boolValueOf = keyEvent.isShiftPressed() ? Boolean.valueOf(l(-1)) : Boolean.FALSE;
            }
            return boolValueOf != null ? boolValueOf.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        boolean zIsLongPress = this.H | keyEvent.isLongPress();
        this.H = zIsLongPress;
        float fRound = this.B;
        float fA = 0.0f;
        if (zIsLongPress) {
            if (fRound == 0.0f) {
                fRound = 1.0f;
            }
            float f = (this.x - this.w) / fRound;
            if (f > 20.0f) {
                fRound *= Math.round(f / 20.0f);
            }
        } else if (fRound == 0.0f) {
            fRound = 1.0f;
        }
        if (i == 21) {
            if (!j()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i == 22) {
            if (j()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i != 69) {
            fValueOf = (i == 70 || i == 81) ? Float.valueOf(fRound) : null;
        } else {
            fValueOf = Float.valueOf(-fRound);
        }
        if (fValueOf == null) {
            if (i != 23) {
                if (i == 61) {
                    if (keyEvent.hasNoModifiers()) {
                        return l(1);
                    }
                    if (keyEvent.isShiftPressed()) {
                        return l(-1);
                    }
                    return false;
                }
                if (i != 66) {
                    return super.onKeyDown(i, keyEvent);
                }
            }
            this.z = -1;
            postInvalidate();
            return true;
        }
        float fFloatValue = fValueOf.floatValue() + ((Float) this.y.get(this.z)).floatValue();
        int i2 = this.z;
        this.A = i2;
        if (Math.abs(fFloatValue - ((Float) this.y.get(i2)).floatValue()) < 1.0E-4d) {
            return true;
        }
        float minSeparation = getMinSeparation();
        if (this.R == 0) {
            if (minSeparation != 0.0f) {
                float f2 = (minSeparation - 0.0f) / this.G;
                float f3 = this.w;
                fA = e3.a(f3, this.x, f2, f3);
            }
            minSeparation = fA;
        }
        if (j()) {
            minSeparation = -minSeparation;
        }
        int i3 = i2 + 1;
        int i4 = i2 - 1;
        this.y.set(i2, Float.valueOf(MathUtils.a(fFloatValue, i4 < 0 ? this.w : minSeparation + ((Float) this.y.get(i4)).floatValue(), i3 >= this.y.size() ? this.x : ((Float) this.y.get(i3)).floatValue() - minSeparation)));
        throw null;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.H = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.i;
        if (i3 == 1 || i3 == 3) {
            throw null;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(0, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.w = sliderState.f;
        this.x = sliderState.g;
        p(sliderState.h);
        this.B = sliderState.i;
        if (sliderState.j) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.f = this.w;
        sliderState.g = this.x;
        sliderState.h = new ArrayList(this.y);
        sliderState.i = this.B;
        sliderState.j = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.G = Math.max(i, 0);
        k();
        r();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int i;
        if (isEnabled()) {
            float x = motionEvent.getX();
            float f = (x - 0.0f) / this.G;
            this.Q = f;
            float fMax = Math.max(0.0f, f);
            this.Q = fMax;
            this.Q = Math.min(1.0f, fMax);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.s = x;
                if (!i(motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (o()) {
                        requestFocus();
                        this.v = true;
                        q();
                        r();
                        int i2 = this.n;
                        if (i2 > 0) {
                            int i3 = this.k;
                            this.o = i3;
                            this.p = i2;
                            int iRound = Math.round(i3 * 0.5f);
                            int i4 = this.k - iRound;
                            setThumbWidth(iRound);
                            setThumbTrackGapSize(this.n - (i4 / 2));
                        }
                        invalidate();
                        throw null;
                    }
                }
            } else if (actionMasked == 1) {
                this.v = false;
                motionEvent2 = this.t;
                if (motionEvent2 == null && motionEvent2.getActionMasked() == 0 && Math.abs(this.t.getX() - motionEvent.getX()) <= 0.0f && Math.abs(this.t.getY() - motionEvent.getY()) <= 0.0f && o()) {
                    throw null;
                }
                if (this.z != -1) {
                    q();
                    r();
                    if (this.n > 0 && (i = this.o) != -1 && this.p != -1) {
                        setThumbWidth(i);
                        setThumbTrackGapSize(this.p);
                    }
                    this.z = -1;
                    throw null;
                }
                invalidate();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    this.v = false;
                    motionEvent2 = this.t;
                    if (motionEvent2 == null) {
                    }
                    if (this.z != -1) {
                        q();
                        r();
                        if (this.n > 0) {
                            setThumbWidth(i);
                            setThumbTrackGapSize(this.p);
                        }
                        this.z = -1;
                        throw null;
                    }
                    invalidate();
                }
            } else if (this.v) {
                if (o()) {
                    this.v = true;
                    q();
                    r();
                    invalidate();
                }
            } else if (!i(motionEvent) || Math.abs(x - this.s) >= 0.0f) {
                getParent().requestDisallowInterceptTouchEvent(true);
                throw null;
            }
            setPressed(this.v);
            this.t = MotionEvent.obtain(motionEvent);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0 && ViewUtils.d(ViewUtils.c(this)) != null) {
            throw null;
        }
    }

    public final void p(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            j.x("At least one value must be set");
            return;
        }
        Collections.sort(arrayList);
        if (this.y.size() == arrayList.size() && this.y.equals(arrayList)) {
            return;
        }
        this.y = arrayList;
        this.I = true;
        this.A = 0;
        r();
        throw null;
    }

    public final void q() {
        double dRound;
        float f = this.Q;
        float f2 = this.B;
        float fA = 0.0f;
        if (f2 > 0.0f) {
            int i = (int) ((this.x - this.w) / f2);
            dRound = ((double) Math.round(f * i)) / ((double) i);
        } else {
            dRound = f;
        }
        if (j()) {
            dRound = 1.0d - dRound;
        }
        float f3 = this.x;
        float f4 = this.w;
        float f5 = (float) ((dRound * ((double) (f3 - f4))) + ((double) f4));
        int i2 = this.z;
        this.A = i2;
        if (Math.abs(f5 - ((Float) this.y.get(i2)).floatValue()) < 1.0E-4d) {
            return;
        }
        float minSeparation = getMinSeparation();
        if (this.R == 0) {
            if (minSeparation != 0.0f) {
                float f6 = (minSeparation - 0.0f) / this.G;
                float f7 = this.w;
                fA = e3.a(f7, this.x, f6, f7);
            }
            minSeparation = fA;
        }
        if (j()) {
            minSeparation = -minSeparation;
        }
        int i3 = i2 + 1;
        int i4 = i2 - 1;
        this.y.set(i2, Float.valueOf(MathUtils.a(f5, i4 < 0 ? this.w : minSeparation + ((Float) this.y.get(i4)).floatValue(), i3 >= this.y.size() ? this.x : ((Float) this.y.get(i3)).floatValue() - minSeparation)));
        throw null;
    }

    public final void r() {
        if (!(getBackground() instanceof RippleDrawable) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iN = (int) ((n(((Float) this.y.get(this.A)).floatValue()) * this.G) + 0.0f);
            a();
            int i = this.m;
            DrawableCompat.g(background, iN - i, 0 - i, iN + i, i);
        }
    }

    public final void s() {
        if (this.I) {
            float f = this.w;
            float f2 = this.x;
            if (f >= f2) {
                j.n("valueFrom(", f, ") must be smaller than valueTo(", f2);
                return;
            }
            if (f2 <= f) {
                j.n("valueTo(", f2, ") must be greater than valueFrom(", f);
                return;
            }
            if (this.B > 0.0f && !t(f2)) {
                throw new IllegalStateException("The stepSize(" + this.B + ") must be 0, or a factor of the valueFrom(" + this.w + ")-valueTo(" + this.x + ") range");
            }
            ArrayList arrayList = this.y;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Float f3 = (Float) obj;
                if (f3.floatValue() < this.w || f3.floatValue() > this.x) {
                    throw new IllegalStateException("Slider value(" + f3 + ") must be greater or equal to valueFrom(" + this.w + "), and lower or equal to valueTo(" + this.x + ")");
                }
                if (this.B > 0.0f && !t(f3.floatValue())) {
                    float f4 = this.w;
                    float f5 = this.B;
                    throw new IllegalStateException("Value(" + f3 + ") must be equal to valueFrom(" + f4 + ") plus a multiple of stepSize(" + f5 + ") when using stepSize(" + f5 + ")");
                }
            }
            float minSeparation = getMinSeparation();
            if (minSeparation < 0.0f) {
                throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
            }
            float f6 = this.B;
            if (f6 > 0.0f && minSeparation > 0.0f) {
                if (this.R != 1) {
                    j.n("minSeparation(", minSeparation, ") cannot be set as a dimension when using stepSize(", f6);
                    return;
                }
                if (minSeparation < f6 || !h(minSeparation)) {
                    float f7 = this.B;
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f7 + ") when using stepSize(" + f7 + ")");
                }
            }
            float f8 = this.B;
            if (f8 != 0.0f) {
                if (((int) f8) != f8) {
                    Log.w("BaseSlider", "Floating point value used for stepSize(" + f8 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f9 = this.w;
                if (((int) f9) != f9) {
                    Log.w("BaseSlider", "Floating point value used for valueFrom(" + f9 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f10 = this.x;
                if (((int) f10) != f10) {
                    Log.w("BaseSlider", "Floating point value used for valueTo(" + f10 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
            }
            this.I = false;
        }
    }

    public void setActiveThumbIndex(int i) {
        this.z = i;
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        this.O = g(drawable);
        this.P.clear();
        postInvalidate();
    }

    public void setCustomThumbDrawablesForValues(@NonNull Drawable... drawableArr) {
        this.O = null;
        this.P = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.P.add(g(drawable));
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setHaloRadius(int i) {
        if (i == this.m) {
            return;
        }
        this.m = i;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setRadius(this.m);
        } else {
            postInvalidate();
        }
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.J)) {
            return;
        }
        this.J = colorStateList;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
        } else {
            f(colorStateList);
            throw null;
        }
    }

    public void setSeparationUnit(int i) {
        this.R = i;
        this.I = true;
        postInvalidate();
    }

    public void setStepSize(float f) {
        if (f >= 0.0f) {
            if (this.B != f) {
                this.B = f;
                this.I = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The stepSize(" + f + ") must be 0, or a factor of the valueFrom(" + this.w + ")-valueTo(" + this.x + ") range");
    }

    public void setThumbHeight(int i) {
        if (i == this.l) {
            return;
        }
        this.l = i;
        throw null;
    }

    public void setThumbRadius(int i) {
        int i2 = i * 2;
        setThumbWidth(i2);
        setThumbHeight(i2);
    }

    public void setThumbTrackGapSize(int i) {
        if (this.n == i) {
            return;
        }
        this.n = i;
        invalidate();
    }

    public void setThumbWidth(int i) {
        if (i == this.k) {
            return;
        }
        this.k = i;
        ShapeAppearanceModel.Builder builder = new ShapeAppearanceModel.Builder();
        float f = this.k / 2.0f;
        CornerTreatment cornerTreatmentA = MaterialShapeUtils.a(0);
        builder.a = cornerTreatmentA;
        builder.b = cornerTreatmentA;
        builder.c = cornerTreatmentA;
        builder.d = cornerTreatmentA;
        builder.b(f);
        builder.a();
        throw null;
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.K)) {
            return;
        }
        this.K = colorStateList;
        f(colorStateList);
        throw null;
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.L)) {
            return;
        }
        this.L = colorStateList;
        f(colorStateList);
        throw null;
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.M)) {
            return;
        }
        this.M = colorStateList;
        f(colorStateList);
        throw null;
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.N)) {
            return;
        }
        this.N = colorStateList;
        f(colorStateList);
        throw null;
    }

    public void setValues(@NonNull Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        p(arrayList);
    }

    public final boolean t(float f) {
        return h(new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.w)), MathContext.DECIMAL64).doubleValue());
    }

    public final float u(float f) {
        return (n(f) * this.G) + 0.0f;
    }

    public void setValues(@NonNull List<Float> list) {
        p(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(@NonNull @DrawableRes int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            drawableArr[i] = getResources().getDrawable(iArr[i]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }
}
