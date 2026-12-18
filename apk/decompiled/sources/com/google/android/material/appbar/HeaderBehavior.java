package com.google.android.material.appbar;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {
    public Runnable h;
    public OverScroller i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public VelocityTracker n;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class FlingRunnable implements Runnable {
        public final CoordinatorLayout f;
        public final View g;

        public FlingRunnable(CoordinatorLayout coordinatorLayout, View view) {
            this.f = coordinatorLayout;
            this.g = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HeaderBehavior headerBehavior;
            OverScroller overScroller;
            View view = this.g;
            if (view == null || (overScroller = (headerBehavior = HeaderBehavior.this).i) == null) {
                return;
            }
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            CoordinatorLayout coordinatorLayout = this.f;
            if (!zComputeScrollOffset) {
                headerBehavior.F(coordinatorLayout, view);
                return;
            }
            headerBehavior.H(coordinatorLayout, view, headerBehavior.i.getCurrY());
            WeakHashMap weakHashMap = ViewCompat.a;
            view.postOnAnimation(this);
        }
    }

    public boolean C(View view) {
        return false;
    }

    public int D(View view) {
        return -view.getHeight();
    }

    public int E(View view) {
        return view.getHeight();
    }

    public int G(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        int iB;
        int iY = y();
        if (i2 == 0 || iY < i2 || iY > i3 || iY == (iB = MathUtils.b(i, i2, i3))) {
            return 0;
        }
        B(iB);
        return iY - iB;
    }

    public final void H(CoordinatorLayout coordinatorLayout, View view, int i) {
        G(coordinatorLayout, view, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean m(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y;
        boolean z;
        OverScroller overScroller;
        int iFindPointerIndex;
        if (this.m < 0) {
            this.m = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.j) {
            int i = this.k;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                int y2 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y2 - this.l) > this.m) {
                    this.l = y2;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.k = -1;
                    int x = (int) motionEvent.getX();
                    y = (int) motionEvent.getY();
                    if (C(view)) {
                        z = false;
                    } else {
                        z = false;
                    }
                    this.j = z;
                    if (z) {
                        this.l = y;
                        this.k = motionEvent.getPointerId(0);
                        if (this.n == null) {
                            this.n = VelocityTracker.obtain();
                        }
                        overScroller = this.i;
                        if (overScroller != null) {
                            this.i.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.n;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.k = -1;
                int x2 = (int) motionEvent.getX();
                y = (int) motionEvent.getY();
                if (C(view) || !coordinatorLayout.q(view, x2, y)) {
                    z = false;
                } else {
                    z = true;
                }
                this.j = z;
                if (z) {
                    this.l = y;
                    this.k = motionEvent.getPointerId(0);
                    if (this.n == null) {
                        this.n = VelocityTracker.obtain();
                    }
                    overScroller = this.i;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.i.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.n;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00da A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean x(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.k);
                if (iFindPointerIndex != -1) {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i = this.l - y;
                    this.l = y;
                    G(coordinatorLayout, view, z() - i, D(view), 0);
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i2 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.k = motionEvent.getPointerId(i2);
                    this.l = (int) (motionEvent.getY(i2) + 0.5f);
                }
            }
            z = false;
            velocityTracker2 = this.n;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.j || z;
        }
        VelocityTracker velocityTracker3 = this.n;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.n.computeCurrentVelocity(1000);
            float yVelocity = this.n.getYVelocity(this.k);
            int i3 = -E(view);
            Runnable runnable = this.h;
            if (runnable != null) {
                view.removeCallbacks(runnable);
                this.h = null;
            }
            if (this.i == null) {
                this.i = new OverScroller(view.getContext());
            }
            this.i.fling(0, y(), 0, Math.round(yVelocity), 0, 0, i3, 0);
            if (this.i.computeScrollOffset()) {
                FlingRunnable flingRunnable = new FlingRunnable(coordinatorLayout, view);
                this.h = flingRunnable;
                WeakHashMap weakHashMap = ViewCompat.a;
                view.postOnAnimation(flingRunnable);
            } else {
                F(coordinatorLayout, view);
            }
            z = true;
        }
        this.j = false;
        this.k = -1;
        velocityTracker = this.n;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.n = null;
        }
        velocityTracker2 = this.n;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.j) {
        }
        z = false;
        this.j = false;
        this.k = -1;
        velocityTracker = this.n;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.n = null;
        }
        velocityTracker2 = this.n;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.j) {
        }
    }

    public void F(CoordinatorLayout coordinatorLayout, View view) {
    }
}
