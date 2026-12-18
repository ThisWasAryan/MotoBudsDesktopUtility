package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MotionUtils;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {
    public static final /* synthetic */ int A = 0;
    public final int f;
    public final TimeInterpolator g;
    public final ValueAnimator h;
    public boolean i;
    public float j;
    public float k;
    public boolean l;
    public final int m;
    public boolean n;
    public final ArrayList o;
    public final int p;
    public final float q;
    public final Paint r;
    public final RectF s;
    public final int t;
    public float u;
    public boolean v;
    public OnActionUpListener w;
    public double x;
    public int y;
    public int z;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends AnimatorListenerAdapter {
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface OnActionUpListener {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface OnRotateListener {
        void c(float f, boolean z);
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = new ValueAnimator();
        this.o = new ArrayList();
        Paint paint = new Paint();
        this.r = paint;
        this.s = new RectF();
        this.z = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.k, i, com.motorola.motobuds.R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.f = MotionUtils.c(context, com.motorola.motobuds.R.attr.motionDurationLong2, 200);
        this.g = MotionUtils.d(context, com.motorola.motobuds.R.attr.motionEasingEmphasizedInterpolator, AnimationUtils.b);
        this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.t = resources.getDimensionPixelSize(com.motorola.motobuds.R.dimen.material_clock_hand_stroke_width);
        this.q = resources.getDimensionPixelSize(com.motorola.motobuds.R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f, false);
        this.m = ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = ViewCompat.a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(float f, float f2) {
        int degrees = (int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)));
        int i = degrees + 90;
        return i < 0 ? degrees + 450 : i;
    }

    public final void b(float f, boolean z) {
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            c(f, false);
            return;
        }
        float f2 = this.u;
        if (Math.abs(f2 - f) > 180.0f) {
            if (f2 > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (f2 < 180.0f && f > 180.0f) {
                f2 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f2), Float.valueOf(f));
        valueAnimator.setFloatValues(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        valueAnimator.setDuration(this.f);
        valueAnimator.setInterpolator(this.g);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i = ClockHandView.A;
                this.a.c(((Float) valueAnimator2.getAnimatedValue()).floatValue(), true);
            }
        });
        valueAnimator.addListener(new AnonymousClass1());
        valueAnimator.start();
    }

    public final void c(float f, boolean z) {
        float f2 = f % 360.0f;
        this.u = f2;
        this.x = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int i = this.z;
        int iRound = this.y;
        if (i == 2) {
            iRound = Math.round(iRound * 0.66f);
        }
        float f3 = width;
        float f4 = iRound;
        float fCos = (((float) Math.cos(this.x)) * f4) + f3;
        float fSin = (f4 * ((float) Math.sin(this.x))) + height;
        float f5 = this.p;
        this.s.set(fCos - f5, fSin - f5, fCos + f5, fSin + f5);
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((OnRotateListener) obj).c(f2, z);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int i = this.z;
        int iRound = this.y;
        if (i == 2) {
            iRound = Math.round(iRound * 0.66f);
        }
        float f = width;
        float f2 = iRound;
        float fCos = (((float) Math.cos(this.x)) * f2) + f;
        float f3 = height;
        float fSin = (f2 * ((float) Math.sin(this.x))) + f3;
        Paint paint = this.r;
        paint.setStrokeWidth(0.0f);
        int i2 = this.p;
        canvas.drawCircle(fCos, fSin, i2, paint);
        double dSin = Math.sin(this.x);
        double d = iRound - i2;
        paint.setStrokeWidth(this.t);
        canvas.drawLine(f, f3, width + ((int) (Math.cos(this.x) * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f, f3, this.q, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.h.isRunning()) {
            return;
        }
        b(this.u, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        OnActionUpListener onActionUpListener;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i = (int) (x - this.j);
                int i2 = (int) (y - this.k);
                this.l = (i2 * i2) + (i * i) > this.m;
                z3 = this.v;
                z2 = actionMasked == 1;
                if (this.n) {
                    this.z = ((float) Math.hypot((double) (x - ((float) (getWidth() / 2))), (double) (y - ((float) (getHeight() / 2))))) > ((float) Math.round(((float) this.y) * 0.66f)) + ViewUtils.b(getContext(), 12) ? 1 : 2;
                }
                z = false;
            } else {
                z2 = false;
                z = false;
                z3 = false;
            }
        } else {
            this.j = x;
            this.k = y;
            this.l = true;
            this.v = false;
            z = true;
            z2 = false;
            z3 = false;
        }
        boolean z5 = this.v;
        float fA = a(x, y);
        boolean z6 = this.u != fA;
        if (z && z6) {
            z4 = true;
        } else if (z6 || z3) {
            b(fA, z2 && this.i);
            z4 = true;
        } else {
            z4 = false;
        }
        boolean z7 = z4 | z5;
        this.v = z7;
        if (z7 && z2 && (onActionUpListener = this.w) != null) {
            float fA2 = a(x, y);
            boolean z8 = this.l;
            TimePickerClockPresenter timePickerClockPresenter = (TimePickerClockPresenter) onActionUpListener;
            TimePickerView timePickerView = timePickerClockPresenter.f;
            timePickerClockPresenter.j = true;
            TimeModel timeModel = timePickerClockPresenter.g;
            int i3 = timeModel.j;
            int i4 = timeModel.i;
            if (timeModel.k == 10) {
                timePickerView.z.b(timePickerClockPresenter.i, false);
                AccessibilityManager accessibilityManager = (AccessibilityManager) ContextCompat.h(timePickerView.getContext(), AccessibilityManager.class);
                if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                    timePickerClockPresenter.d(12, true);
                }
            } else {
                int iRound = Math.round(fA2);
                if (!z8) {
                    int i5 = (((iRound + 15) / 30) * 5) % 60;
                    timeModel.j = i5;
                    timePickerClockPresenter.h = i5 * 6;
                }
                timePickerView.z.b(timePickerClockPresenter.h, z8);
            }
            timePickerClockPresenter.j = false;
            timePickerClockPresenter.e();
            if (timeModel.j != i3 || timeModel.i != i4) {
                timePickerView.performHapticFeedback(4);
            }
        }
        return true;
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.motorola.motobuds.R.attr.materialClockStyle);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }
}
