package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.NestedScrollingParent3;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {
    public static final /* synthetic */ int g0 = 0;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public long J;
    public float K;
    public boolean L;
    public boolean M;
    public TransitionListener N;
    public int O;
    public int P;
    public int Q;
    public boolean R;
    public long S;
    public boolean T;
    public int U;
    public long V;
    public float W;
    public int a0;
    public float b0;
    public boolean c0;
    public boolean d0;
    public TransitionState e0;
    public boolean f0;
    public MotionScene x;
    public Interpolator y;
    public float z;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass5 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TransitionState.values().length];
            a = iArr;
            try {
                iArr[0] = 1;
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
                a[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class DecelerateInterpolator extends MotionInterpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class DevModeDraw {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class Model {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface MotionTracker {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class MyTracker implements MotionTracker {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class StateCache {
        public float a;
        public float b;
        public int c;
        public int d;

        public final void a() {
            int i = this.c;
            if (i != -1 || this.d != -1) {
                int i2 = this.d;
                if (i == -1) {
                    throw null;
                }
                if (i2 != -1) {
                    throw null;
                }
                throw null;
            }
            boolean zIsNaN = Float.isNaN(this.b);
            float f = this.a;
            if (!zIsNaN) {
                throw null;
            }
            if (!Float.isNaN(f)) {
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface TransitionListener {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class TransitionState {
        public static final TransitionState f;
        public static final TransitionState g;
        public static final TransitionState h;
        public static final /* synthetic */ TransitionState[] i;

        /* JADX INFO: Fake field, exist only in values array */
        TransitionState EF0;

        static {
            TransitionState transitionState = new TransitionState("UNDEFINED", 0);
            TransitionState transitionState2 = new TransitionState("SETUP", 1);
            f = transitionState2;
            TransitionState transitionState3 = new TransitionState("MOVING", 2);
            g = transitionState3;
            TransitionState transitionState4 = new TransitionState("FINISHED", 3);
            h = transitionState4;
            i = new TransitionState[]{transitionState, transitionState2, transitionState3, transitionState4};
        }

        public static TransitionState valueOf(String str) {
            return (TransitionState) Enum.valueOf(TransitionState.class, str);
        }

        public static TransitionState[] values() {
            return (TransitionState[]) i.clone();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        throw null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void f(int i) {
        this.p = null;
    }

    public int[] getConstraintSetIds() {
        MotionScene motionScene = this.x;
        if (motionScene == null) {
            return null;
        }
        motionScene.getClass();
        throw null;
    }

    public int getCurrentState() {
        return this.B;
    }

    public ArrayList<MotionScene.Transition> getDefinedTransitions() {
        MotionScene motionScene = this.x;
        if (motionScene == null) {
            return null;
        }
        motionScene.getClass();
        return null;
    }

    public DesignTool getDesignTool() {
        return null;
    }

    public int getEndState() {
        return this.C;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.I;
    }

    public MotionScene getScene() {
        return this.x;
    }

    public int getStartState() {
        return this.A;
    }

    public float getTargetPosition() {
        return this.K;
    }

    public Bundle getTransitionState() {
        throw null;
    }

    public long getTransitionTimeMs() {
        MotionScene motionScene = this.x;
        if (motionScene != null) {
            MotionScene.Transition transition = motionScene.a;
            this.G = (transition != null ? transition.a : motionScene.b) / 1000.0f;
        }
        return (long) (this.G * 1000.0f);
    }

    public float getVelocity() {
        return this.z;
    }

    public final void i(float f) {
        MotionScene motionScene = this.x;
        if (motionScene == null) {
            return;
        }
        float f2 = this.I;
        float f3 = this.H;
        if (f2 != f3 && this.L) {
            this.I = f3;
        }
        float f4 = this.I;
        if (f4 == f) {
            return;
        }
        this.K = f;
        MotionScene.Transition transition = motionScene.a;
        this.G = (transition != null ? transition.a : motionScene.b) / 1000.0f;
        setProgress(f);
        this.y = this.x.a();
        this.L = false;
        getNanoTime();
        this.M = true;
        this.H = f4;
        this.I = f4;
        invalidate();
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void j(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.R || i != 0 || i2 != 0) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.R = false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean l(View view, View view2, int i, int i2) {
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void m(View view, View view2, int i, int i2) {
        this.S = getNanoTime();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void o(View view, int i, int i2, int[] iArr, int i3) {
        boolean z;
        MotionScene motionScene = this.x;
        if (motionScene == null || motionScene.a == null) {
            return;
        }
        float f = this.H;
        this.S = getNanoTime();
        boolean z2 = true;
        if (f != this.H) {
            iArr[0] = i;
            iArr[1] = i2;
        }
        if (this.J == -1) {
            this.J = getNanoTime();
        }
        float f2 = this.I;
        if (f2 > 0.0f && f2 < 1.0f) {
            this.B = -1;
        }
        if (!this.T && (!this.M || this.K == f2)) {
            if (f2 >= 1.0f) {
                int i4 = this.B;
                int i5 = this.C;
                z = i4 != i5;
                this.B = i5;
            } else if (f2 <= 0.0f) {
                int i6 = this.B;
                int i7 = this.A;
                z = i6 != i7;
                this.B = i7;
            } else {
                z = false;
            }
            this.f0 |= z;
            if (z && !this.c0) {
                throw null;
            }
            this.H = f2;
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.R = true;
            return;
        }
        float fSignum = Math.signum(this.K - f2);
        long nanoTime = getNanoTime();
        float f3 = (((nanoTime - this.J) * fSignum) * 1.0E-9f) / this.G;
        float f4 = this.I + f3;
        if (this.L) {
            f4 = this.K;
        }
        if ((fSignum > 0.0f && f4 >= this.K) || (fSignum <= 0.0f && f4 <= this.K)) {
            f4 = this.K;
            this.M = false;
        }
        this.I = f4;
        this.H = f4;
        this.J = nanoTime;
        this.z = f3;
        if (Math.abs(f3) > 1.0E-5f) {
            setState(TransitionState.g);
        }
        if ((fSignum > 0.0f && f4 >= this.K) || (fSignum <= 0.0f && f4 <= this.K)) {
            f4 = this.K;
            this.M = false;
        }
        TransitionState transitionState = TransitionState.h;
        if (f4 >= 1.0f || f4 <= 0.0f) {
            this.M = false;
            setState(transitionState);
        }
        int childCount = getChildCount();
        this.T = false;
        getNanoTime();
        Interpolator interpolator = this.y;
        if (interpolator != null) {
            interpolator.getInterpolation(f4);
        }
        Interpolator interpolator2 = this.y;
        if (interpolator2 != null) {
            float interpolation = interpolator2.getInterpolation((fSignum / this.G) + f4);
            this.z = interpolation;
            this.z = interpolation - this.y.getInterpolation(f4);
        }
        if (childCount > 0) {
            getChildAt(0);
            throw null;
        }
        if ((fSignum <= 0.0f || f4 < this.K) && (fSignum > 0.0f || f4 > this.K)) {
            z2 = false;
        }
        if (this.T || this.M || !z2) {
            throw null;
        }
        setState(transitionState);
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        if (this.x != null && this.B != -1) {
            throw null;
        }
        r();
        if (!this.d0) {
            throw null;
        }
        post(new Runnable() { // from class: androidx.constraintlayout.motion.widget.MotionLayout.4
            @Override // java.lang.Runnable
            public final void run() {
                throw null;
            }
        });
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionScene motionScene = this.x;
        if (motionScene != null && this.F) {
            motionScene.getClass();
            MotionScene.Transition transition = this.x.a;
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.c0 = true;
        try {
            if (this.x == null) {
                super.onLayout(z, i, i2, i3, i4);
                this.c0 = false;
                return;
            }
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.P != i5 || this.Q != i6) {
                throw null;
            }
            this.P = i5;
            this.Q = i6;
            this.c0 = false;
        } catch (Throwable th) {
            this.c0 = false;
            throw th;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.x == null) {
            super.onMeasure(i, i2);
            return;
        }
        boolean z = (this.D == i && this.E == i2) ? false : true;
        if (this.f0) {
            this.f0 = false;
            r();
            this.N.getClass();
            throw null;
        }
        boolean z2 = this.m ? true : z;
        this.D = i;
        this.E = i2;
        this.x.getClass();
        this.x.getClass();
        if (!z2) {
            throw null;
        }
        if (this.A != -1) {
            super.onMeasure(i, i2);
            this.x.getClass();
            throw null;
        }
        if (z2) {
            super.onMeasure(i, i2);
        }
        getPaddingTop();
        getPaddingBottom();
        getPaddingLeft();
        getPaddingRight();
        this.h.r();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.x != null) {
            e();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        MotionScene motionScene = this.x;
        if (motionScene == null || !this.F) {
            return super.onTouchEvent(motionEvent);
        }
        motionScene.getClass();
        throw null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            throw null;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        throw null;
    }

    public final void p() {
        this.N.getClass();
        if (this.b0 != this.H) {
            if (this.a0 != -1) {
                throw null;
            }
            this.a0 = -1;
            this.b0 = this.H;
            throw null;
        }
    }

    public final void q() {
        this.N.getClass();
        if (this.a0 != -1) {
            this.N.getClass();
            throw null;
        }
        this.a0 = this.B;
        throw null;
    }

    public final void r() {
        if (this.x != null) {
            throw null;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        throw null;
    }

    public final void s(float f, float f2) {
        if (!super.isAttachedToWindow()) {
            throw null;
        }
        setProgress(f);
        setState(TransitionState.g);
        this.z = f2;
        if (f2 != 0.0f) {
            i(f2 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f == 0.0f || f == 1.0f) {
                return;
            }
            i(f > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void setDebugMode(int i) {
        this.O = i;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.d0 = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.F = z;
    }

    public void setInterpolatedProgress(float f) {
        if (this.x == null) {
            setProgress(f);
        } else {
            setState(TransitionState.g);
            setProgress(((AccelerateDecelerateInterpolator) this.x.a()).getInterpolation(f));
        }
    }

    public void setOnHide(float f) {
        throw null;
    }

    public void setOnShow(float f) {
        throw null;
    }

    public void setProgress(float f) {
        if (f < 0.0f || f > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!super.isAttachedToWindow()) {
            throw null;
        }
        TransitionState transitionState = TransitionState.h;
        TransitionState transitionState2 = TransitionState.g;
        if (f <= 0.0f) {
            if (this.I == 1.0f && this.B == this.C) {
                setState(transitionState2);
            }
            this.B = this.A;
            if (this.I == 0.0f) {
                setState(transitionState);
            }
        } else if (f >= 1.0f) {
            if (this.I == 0.0f && this.B == this.A) {
                setState(transitionState2);
            }
            this.B = this.C;
            if (this.I == 1.0f) {
                setState(transitionState);
            }
        } else {
            this.B = -1;
            setState(transitionState2);
        }
        if (this.x == null) {
            return;
        }
        this.L = true;
        this.K = f;
        this.H = f;
        this.J = -1L;
        this.M = true;
        invalidate();
    }

    public void setScene(MotionScene motionScene) {
        this.x = motionScene;
        e();
        motionScene.getClass();
        throw null;
    }

    public void setStartState(int i) {
        if (!super.isAttachedToWindow()) {
            throw null;
        }
        this.B = i;
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.h;
        if (transitionState == transitionState2 && this.B == -1) {
            return;
        }
        TransitionState transitionState3 = this.e0;
        this.e0 = transitionState;
        TransitionState transitionState4 = TransitionState.g;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            p();
        }
        int iOrdinal = transitionState3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && transitionState == transitionState2) {
                q();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            p();
        }
        if (transitionState == transitionState2) {
            q();
        }
    }

    public void setTransition(MotionScene.Transition transition) {
        this.x.a = transition;
        setState(TransitionState.f);
        if (this.B == (this.x.a == null ? -1 : 0)) {
            this.I = 1.0f;
            this.H = 1.0f;
            this.K = 1.0f;
        } else {
            this.I = 0.0f;
            this.H = 0.0f;
            this.K = 0.0f;
        }
        transition.getClass();
        this.J = getNanoTime();
        MotionScene motionScene = this.x;
        MotionScene.Transition transition2 = motionScene.a;
        int i = transition2 == null ? -1 : 0;
        int i2 = transition2 == null ? -1 : 0;
        if (i == this.A && i2 == this.C) {
            return;
        }
        this.A = i;
        this.C = i2;
        if (transition2 == null || i2 != 0 || i != 0) {
            throw null;
        }
        motionScene.getClass();
        throw null;
    }

    public void setTransitionDuration(int i) {
        MotionScene motionScene = this.x;
        if (motionScene == null) {
            Log.e("MotionLayout", "MotionScene not defined");
            return;
        }
        MotionScene.Transition transition = motionScene.a;
        if (transition != null) {
            transition.a = Math.max(i, 8);
        } else {
            motionScene.b = i;
        }
    }

    public void setTransitionListener(TransitionListener transitionListener) {
        this.N = transitionListener;
    }

    public void setTransitionState(Bundle bundle) {
        bundle.getFloat("motion.progress");
        throw null;
    }

    public final void t(int i) {
        if (!super.isAttachedToWindow()) {
            throw null;
        }
        int i2 = this.B;
        if (i2 == i) {
            return;
        }
        if (this.A == i) {
            i(0.0f);
            return;
        }
        if (this.C == i) {
            i(1.0f);
            return;
        }
        this.C = i;
        if (i2 == -1) {
            this.K = 1.0f;
            this.H = 0.0f;
            this.I = 0.0f;
            this.J = getNanoTime();
            getNanoTime();
            this.L = false;
            MotionScene motionScene = this.x;
            MotionScene.Transition transition = motionScene.a;
            this.G = (transition != null ? transition.a : motionScene.b) / 1000.0f;
            this.A = -1;
            MotionScene.Transition transition2 = this.x.a;
            throw null;
        }
        if (!super.isAttachedToWindow()) {
            throw null;
        }
        MotionScene motionScene2 = this.x;
        if (motionScene2 == null) {
            i(1.0f);
            this.I = 0.0f;
            i(1.0f);
        } else {
            this.A = i2;
            this.C = i;
            if (motionScene2.a != null && i == 0 && i2 != 0) {
                throw null;
            }
            throw null;
        }
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return Debug.a(context, this.A) + "->" + Debug.a(context, this.C) + " (pos:" + this.I + " Dpos/Dt:" + this.z;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void n(View view, int i) {
    }

    public void setTransition(int i) {
        MotionScene motionScene = this.x;
        if (motionScene == null) {
            return;
        }
        motionScene.getClass();
        throw null;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void k(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
