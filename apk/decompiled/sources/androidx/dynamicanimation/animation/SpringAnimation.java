package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import defpackage.j;
import defpackage.y5;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class SpringAnimation extends DynamicAnimation<SpringAnimation> {
    public SpringForce s;
    public float t;
    public boolean u;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public final boolean c(long j) {
        boolean z = this.u;
        float f = this.t;
        if (z) {
            if (f != Float.MAX_VALUE) {
                this.s.i = f;
                this.t = Float.MAX_VALUE;
            }
            this.b = (float) this.s.i;
            this.a = 0.0f;
            this.u = false;
            return true;
        }
        SpringForce springForce = this.s;
        if (f != Float.MAX_VALUE) {
            double d = springForce.i;
            long j2 = j / 2;
            DynamicAnimation.MassState massStateB = springForce.b(this.b, this.a, j2);
            SpringForce springForce2 = this.s;
            springForce2.i = this.t;
            this.t = Float.MAX_VALUE;
            DynamicAnimation.MassState massStateB2 = springForce2.b(massStateB.a, massStateB.b, j2);
            this.b = massStateB2.a;
            this.a = massStateB2.b;
        } else {
            DynamicAnimation.MassState massStateB3 = springForce.b(this.b, this.a, j);
            this.b = massStateB3.a;
            this.a = massStateB3.b;
        }
        float fMax = Math.max(this.b, this.h);
        this.b = fMax;
        float fMin = Math.min(fMax, this.g);
        this.b = fMin;
        float f2 = this.a;
        SpringForce springForce3 = this.s;
        springForce3.getClass();
        if (Math.abs(f2) >= springForce3.e || Math.abs(fMin - ((float) springForce3.i)) >= springForce3.d) {
            return false;
        }
        this.b = (float) this.s.i;
        this.a = 0.0f;
        return true;
    }

    public final void d(float f) {
        if (this.f) {
            this.t = f;
            return;
        }
        if (this.s == null) {
            this.s = new SpringForce(f);
        }
        SpringForce springForce = this.s;
        double d = f;
        springForce.i = d;
        double d2 = (float) d;
        float f2 = this.g;
        if (d2 > f2) {
            y5.s("Final position of the spring cannot be greater than the max value.");
            return;
        }
        float f3 = this.h;
        if (d2 < f3) {
            y5.s("Final position of the spring cannot be less than the min value.");
            return;
        }
        double dAbs = Math.abs(this.j * 0.75f);
        springForce.d = dAbs;
        springForce.e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z = this.f;
        if (z || z) {
            return;
        }
        this.f = true;
        if (!this.c) {
            this.b = this.e.a(this.d);
        }
        float f4 = this.b;
        if (f4 > f2 || f4 < f3) {
            j.x("Starting value need to be in between min value and max value");
            return;
        }
        ThreadLocal threadLocal = AnimationHandler.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new AnimationHandler());
        }
        AnimationHandler animationHandler = (AnimationHandler) threadLocal.get();
        ArrayList arrayList = animationHandler.b;
        if (arrayList.size() == 0) {
            if (animationHandler.d == null) {
                animationHandler.d = new AnimationHandler.FrameCallbackProvider16(animationHandler.c);
            }
            animationHandler.d.a();
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public final void e() {
        if (this.s.b <= 0.0d) {
            y5.s("Spring animations can only come to an end when there is damping");
        } else {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new AndroidRuntimeException("Animations may only be started on the main thread");
            }
            if (this.f) {
                this.u = true;
            }
        }
    }
}
