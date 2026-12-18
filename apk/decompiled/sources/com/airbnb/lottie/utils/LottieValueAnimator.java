package com.airbnb.lottie.utils;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import defpackage.yb;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LottieValueAnimator extends BaseLottieAnimator implements Choreographer.FrameCallback {
    public float h;
    public boolean i;
    public long j;
    public float k;
    public int l;
    public float m;
    public float n;
    public LottieComposition o;
    public boolean p;

    public final float c() {
        LottieComposition lottieComposition = this.o;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.k;
        float f2 = lottieComposition.k;
        return (f - f2) / (lottieComposition.l - f2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        a(h());
        i(true);
    }

    public final float d() {
        LottieComposition lottieComposition = this.o;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.n;
        return f == 2.1474836E9f ? lottieComposition.l : f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z = false;
        if (this.p) {
            i(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        LottieComposition lottieComposition = this.o;
        if (lottieComposition == null || !this.p) {
            return;
        }
        long j2 = this.j;
        float fAbs = (j2 != 0 ? j - j2 : 0L) / ((1.0E9f / lottieComposition.m) / Math.abs(this.h));
        float f = this.k;
        if (h()) {
            fAbs = -fAbs;
        }
        float f2 = f + fAbs;
        this.k = f2;
        float f3 = f();
        float fD = d();
        PointF pointF = MiscUtils.a;
        if (f2 >= f3 && f2 <= fD) {
            z = true;
        }
        this.k = MiscUtils.b(this.k, f(), d());
        this.j = j;
        b();
        if (!z) {
            if (getRepeatCount() == -1 || this.l < getRepeatCount()) {
                Iterator it = this.g.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.l++;
                if (getRepeatMode() == 2) {
                    this.i = !this.i;
                    this.h = -this.h;
                } else {
                    this.k = h() ? d() : f();
                }
                this.j = j;
            } else {
                this.k = this.h < 0.0f ? f() : d();
                i(true);
                a(h());
            }
        }
        if (this.o != null) {
            float f4 = this.k;
            float f5 = this.m;
            if (f4 < f5 || f4 > this.n) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(f5), Float.valueOf(this.n), Float.valueOf(this.k)));
            }
        }
        L.a();
    }

    public final float f() {
        LottieComposition lottieComposition = this.o;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.m;
        return f == -2.1474836E9f ? lottieComposition.k : f;
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float f;
        float fD;
        float f2;
        if (this.o == null) {
            return 0.0f;
        }
        if (h()) {
            f = d() - this.k;
            fD = d();
            f2 = f();
        } else {
            f = this.k - f();
            fD = d();
            f2 = f();
        }
        return f / (fD - f2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(c());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        LottieComposition lottieComposition = this.o;
        if (lottieComposition == null) {
            return 0L;
        }
        return (long) lottieComposition.b();
    }

    public final boolean h() {
        return this.h < 0.0f;
    }

    public final void i(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.p = false;
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.p;
    }

    public final void j(float f) {
        if (this.k == f) {
            return;
        }
        this.k = MiscUtils.b(f, f(), d());
        this.j = 0L;
        b();
    }

    public final void k(float f, float f2) {
        if (f > f2) {
            yb.l("minFrame (", f, ") must be <= maxFrame (", f2, ")");
            return;
        }
        LottieComposition lottieComposition = this.o;
        float f3 = lottieComposition == null ? -3.4028235E38f : lottieComposition.k;
        float f4 = lottieComposition == null ? Float.MAX_VALUE : lottieComposition.l;
        float fB = MiscUtils.b(f, f3, f4);
        float fB2 = MiscUtils.b(f2, f3, f4);
        if (fB == this.m && fB2 == this.n) {
            return;
        }
        this.m = fB;
        this.n = fB2;
        j((int) MiscUtils.b(this.k, fB, fB2));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.i) {
            return;
        }
        this.i = false;
        this.h = -this.h;
    }
}
