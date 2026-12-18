package com.google.android.material.bottomsheet;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.activity.BackEventCompat;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.Insets;
import androidx.core.math.MathUtils;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.widget.ViewDragHelper;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MaterialBackHandler;
import com.google.android.material.motion.MaterialBottomContainerBackHelper;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.motorola.motobuds.R;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements MaterialBackHandler {
    public int A;
    public int B;
    public final boolean C;
    public final ShapeAppearanceModel D;
    public boolean E;
    public final StateSettlingTracker F;
    public final ValueAnimator G;
    public final int H;
    public int I;
    public int J;
    public final float K;
    public int L;
    public final float M;
    public boolean N;
    public boolean O;
    public final boolean P;
    public int Q;
    public ViewDragHelper R;
    public boolean S;
    public int T;
    public boolean U;
    public final float V;
    public int W;
    public int X;
    public int Y;
    public WeakReference Z;
    public WeakReference a0;
    public WeakReference b0;
    public final ArrayList c0;
    public VelocityTracker d0;
    public MaterialBottomContainerBackHelper e0;
    public final int f;
    public int f0;
    public boolean g;
    public int g0;
    public final float h;
    public boolean h0;
    public final int i;
    public HashMap i0;
    public int j;
    public final SparseIntArray j0;
    public boolean k;
    public final ViewDragHelper.Callback k0;
    public int l;
    public final int m;
    public final MaterialShapeDrawable n;
    public final ColorStateList o;
    public final int p;
    public int q;
    public int r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface SaveFlags {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface StableState {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface State {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class StateSettlingTracker {
        public int a;
        public boolean b;
        public final Runnable c = new Runnable() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.StateSettlingTracker.1
            @Override // java.lang.Runnable
            public final void run() {
                StateSettlingTracker stateSettlingTracker = StateSettlingTracker.this;
                stateSettlingTracker.b = false;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                ViewDragHelper viewDragHelper = bottomSheetBehavior.R;
                if (viewDragHelper != null && viewDragHelper.h()) {
                    stateSettlingTracker.a(stateSettlingTracker.a);
                } else if (bottomSheetBehavior.Q == 2) {
                    bottomSheetBehavior.N(stateSettlingTracker.a);
                }
            }
        };

        public StateSettlingTracker() {
        }

        public final void a(int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            WeakReference weakReference = bottomSheetBehavior.Z;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.a = i;
            if (this.b) {
                return;
            }
            View view = (View) bottomSheetBehavior.Z.get();
            WeakHashMap weakHashMap = ViewCompat.a;
            view.postOnAnimation(this.c);
            this.b = true;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i;
        this.f = 0;
        this.g = true;
        this.p = -1;
        this.q = -1;
        this.F = new StateSettlingTracker();
        this.K = 0.5f;
        this.M = -1.0f;
        this.P = true;
        this.Q = 4;
        this.V = 0.1f;
        this.c0 = new ArrayList();
        this.g0 = -1;
        this.j0 = new SparseIntArray();
        this.k0 = new ViewDragHelper.Callback() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.5
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int a(View view, int i2) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int b(View view, int i2) {
                return MathUtils.b(i2, BottomSheetBehavior.this.G(), d());
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int d() {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                return bottomSheetBehavior.N ? bottomSheetBehavior.Y : bottomSheetBehavior.L;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void h(int i2) {
                if (i2 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    if (bottomSheetBehavior.P) {
                        bottomSheetBehavior.N(1);
                    }
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void i(View view, int i2, int i3) {
                BottomSheetBehavior.this.C(i3);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0049  */
            /* JADX WARN: Code duplicated, block: B:34:0x0082  */
            /* JADX WARN: Code duplicated, block: B:6:0x000d  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void j(View view, float f, float f2) {
                int i2 = 6;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (f2 < 0.0f) {
                    if (bottomSheetBehavior.g) {
                        i2 = 3;
                    } else {
                        int top = view.getTop();
                        System.currentTimeMillis();
                        if (top <= bottomSheetBehavior.J) {
                            i2 = 3;
                        }
                    }
                } else if (bottomSheetBehavior.N && bottomSheetBehavior.O(view, f2)) {
                    if (Math.abs(f) >= Math.abs(f2) || f2 <= bottomSheetBehavior.i) {
                        if (view.getTop() > (bottomSheetBehavior.G() + bottomSheetBehavior.Y) / 2) {
                            i2 = 5;
                        } else if (bottomSheetBehavior.g || Math.abs(view.getTop() - bottomSheetBehavior.G()) < Math.abs(view.getTop() - bottomSheetBehavior.J)) {
                            i2 = 3;
                        }
                    } else {
                        i2 = 5;
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top2 = view.getTop();
                    if (!bottomSheetBehavior.g) {
                        int i3 = bottomSheetBehavior.J;
                        if (top2 < i3) {
                            if (top2 < Math.abs(top2 - bottomSheetBehavior.L)) {
                                i2 = 3;
                            }
                        } else if (Math.abs(top2 - i3) >= Math.abs(top2 - bottomSheetBehavior.L)) {
                            i2 = 4;
                        }
                    } else if (Math.abs(top2 - bottomSheetBehavior.I) < Math.abs(top2 - bottomSheetBehavior.L)) {
                        i2 = 3;
                    } else {
                        i2 = 4;
                    }
                } else if (bottomSheetBehavior.g) {
                    i2 = 4;
                } else {
                    int top3 = view.getTop();
                    if (Math.abs(top3 - bottomSheetBehavior.J) >= Math.abs(top3 - bottomSheetBehavior.L)) {
                        i2 = 4;
                    }
                }
                bottomSheetBehavior.P(view, i2, true);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean k(View view, int i2) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                int i3 = bottomSheetBehavior.Q;
                if (i3 == 1 || bottomSheetBehavior.h0) {
                    return false;
                }
                if (i3 == 3 && bottomSheetBehavior.f0 == i2) {
                    WeakReference weakReference = bottomSheetBehavior.b0;
                    View view2 = weakReference != null ? (View) weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                System.currentTimeMillis();
                WeakReference weakReference2 = bottomSheetBehavior.Z;
                return weakReference2 != null && weakReference2.get() == view;
            }
        };
        this.m = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.R.styleable.e);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.o = MaterialResources.a(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.D = ShapeAppearanceModel.c(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        ShapeAppearanceModel shapeAppearanceModel = this.D;
        if (shapeAppearanceModel != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(shapeAppearanceModel);
            this.n = materialShapeDrawable;
            materialShapeDrawable.j(context);
            ColorStateList colorStateList = this.o;
            if (colorStateList != null) {
                this.n.m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.n.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z(), 1.0f);
        this.G = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.G.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                MaterialShapeDrawable materialShapeDrawable2 = BottomSheetBehavior.this.n;
                if (materialShapeDrawable2 != null) {
                    materialShapeDrawable2.n(fFloatValue);
                }
            }
        });
        this.M = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) {
            M(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        } else {
            M(i);
        }
        L(typedArrayObtainStyledAttributes.getBoolean(8, false));
        this.s = typedArrayObtainStyledAttributes.getBoolean(13, false);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.g != z) {
            this.g = z;
            if (this.Z != null) {
                y();
            }
            N((this.g && this.Q == 6) ? 3 : this.Q);
            S(this.Q, true);
            Q();
        }
        this.O = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.P = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f <= 0.0f || f >= 1.0f) {
            j.x("ratio must be a float value between 0 and 1");
            throw null;
        }
        this.K = f;
        if (this.Z != null) {
            this.J = (int) ((1.0f - f) * this.Y);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
            if (dimensionPixelOffset < 0) {
                j.x("offset must be greater than or equal to 0");
                throw null;
            }
            this.H = dimensionPixelOffset;
            S(this.Q, true);
        } else {
            int i2 = typedValuePeekValue2.data;
            if (i2 < 0) {
                j.x("offset must be greater than or equal to 0");
                throw null;
            }
            this.H = i2;
            S(this.Q, true);
        }
        this.i = typedArrayObtainStyledAttributes.getInt(11, 500);
        this.t = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.u = typedArrayObtainStyledAttributes.getBoolean(18, false);
        this.v = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.w = typedArrayObtainStyledAttributes.getBoolean(20, true);
        this.x = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.y = typedArrayObtainStyledAttributes.getBoolean(15, false);
        this.z = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.C = typedArrayObtainStyledAttributes.getBoolean(23, true);
        typedArrayObtainStyledAttributes.recycle();
        this.h = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static View D(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (ViewCompat.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewD = D(viewGroup.getChildAt(i));
            if (viewD != null) {
                return viewD;
            }
        }
        return null;
    }

    public static BottomSheetBehavior E(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.LayoutParams)) {
            j.x("The view is not a child of CoordinatorLayout");
            return null;
        }
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).a;
        if (behavior instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behavior;
        }
        j.x("The view is not associated with BottomSheetBehavior");
        return null;
    }

    public static int F(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    public final int A() {
        int iMin;
        int i;
        int i2;
        if (this.k) {
            iMin = Math.min(Math.max(this.l, this.Y - ((this.X * 9) / 16)), this.W);
            i = this.A;
        } else {
            if (!this.s && !this.t && (i2 = this.r) > 0) {
                return Math.max(this.j, i2 + this.m);
            }
            iMin = this.j;
            i = this.A;
        }
        return iMin + i;
    }

    public final void B(View view, int i) {
        if (view == null) {
            return;
        }
        ViewCompat.t(view, 524288);
        ViewCompat.q(view, 0);
        ViewCompat.t(view, 262144);
        ViewCompat.q(view, 0);
        ViewCompat.t(view, 1048576);
        ViewCompat.q(view, 0);
        SparseIntArray sparseIntArray = this.j0;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 != -1) {
            ViewCompat.t(view, i2);
            ViewCompat.q(view, 0);
            sparseIntArray.delete(i);
        }
    }

    public final void C(int i) {
        View view = (View) this.Z.get();
        if (view != null) {
            ArrayList arrayList = this.c0;
            if (arrayList.isEmpty()) {
                return;
            }
            int i2 = this.L;
            if (i <= i2 && i2 != G()) {
                G();
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((BottomSheetCallback) arrayList.get(i3)).b(view);
            }
        }
    }

    public final int G() {
        if (this.g) {
            return this.I;
        }
        return Math.max(this.H, this.w ? 0 : this.B);
    }

    public final int H(int i) {
        if (i == 3) {
            return G();
        }
        if (i == 4) {
            return this.L;
        }
        if (i == 5) {
            return this.Y;
        }
        if (i == 6) {
            return this.J;
        }
        j.x(wa.e(i, "Invalid state to get top offset: "));
        return 0;
    }

    public final boolean I() {
        WeakReference weakReference = this.Z;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.Z.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void J() {
        this.f0 = -1;
        this.g0 = -1;
        VelocityTracker velocityTracker = this.d0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.d0 = null;
        }
    }

    public final void K(BottomSheetDragHandleView bottomSheetDragHandleView) {
        WeakReference weakReference;
        if (bottomSheetDragHandleView != null || (weakReference = this.a0) == null) {
            this.a0 = new WeakReference(bottomSheetDragHandleView);
            R(bottomSheetDragHandleView, 1);
        } else {
            B((View) weakReference.get(), 1);
            this.a0 = null;
        }
    }

    public final void L(boolean z) {
        if (this.N != z) {
            this.N = z;
            if (!z && this.Q == 5) {
                e(4);
            }
            Q();
        }
    }

    public final void M(int i) {
        boolean z = this.k;
        if (i == -1) {
            if (z) {
                return;
            } else {
                this.k = true;
            }
        } else {
            if (!z && this.j == i) {
                return;
            }
            this.k = false;
            this.j = Math.max(0, i);
        }
        U();
    }

    public final void N(int i) {
        View view;
        if (this.Q == i) {
            return;
        }
        this.Q = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z = this.N;
        }
        WeakReference weakReference = this.Z;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = 0;
        if (i == 3) {
            T(true);
        } else if (i == 6 || i == 5 || i == 4) {
            T(false);
        }
        S(i, true);
        while (true) {
            ArrayList arrayList = this.c0;
            if (i2 >= arrayList.size()) {
                Q();
                return;
            } else {
                ((BottomSheetCallback) arrayList.get(i2)).c(view, i);
                i2++;
            }
        }
    }

    public final boolean O(View view, float f) {
        if (this.O) {
            return true;
        }
        if (view.getTop() < this.L) {
            return false;
        }
        return Math.abs(((f * this.V) + ((float) view.getTop())) - ((float) this.L)) / ((float) A()) > 0.5f;
    }

    public final void P(View view, int i, boolean z) {
        int iH = H(i);
        ViewDragHelper viewDragHelper = this.R;
        if (viewDragHelper == null || (!z ? viewDragHelper.u(view, view.getLeft(), iH) : viewDragHelper.s(view.getLeft(), iH))) {
            N(i);
            return;
        }
        N(2);
        S(i, true);
        this.F.a(i);
    }

    public final void Q() {
        WeakReference weakReference = this.Z;
        if (weakReference != null) {
            R((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.a0;
        if (weakReference2 != null) {
            R((View) weakReference2.get(), 1);
        }
    }

    public final void R(View view, int i) {
        int iA;
        int i2;
        if (view == null) {
            return;
        }
        B(view, i);
        final int i3 = 6;
        if (!this.g && this.Q != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            AccessibilityViewCommand accessibilityViewCommand = new AccessibilityViewCommand() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.6
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                public final boolean a(View view2) {
                    BottomSheetBehavior.this.e(i3);
                    return true;
                }
            };
            ArrayList arrayListF = ViewCompat.f(view);
            int i4 = 0;
            while (true) {
                if (i4 >= arrayListF.size()) {
                    int i5 = 0;
                    int i6 = -1;
                    while (true) {
                        int[] iArr = ViewCompat.b;
                        if (i5 >= 32 || i6 != -1) {
                            break;
                        }
                        int i7 = iArr[i5];
                        boolean z = true;
                        for (int i8 = 0; i8 < arrayListF.size(); i8++) {
                            z &= ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) arrayListF.get(i8)).a() != i7;
                        }
                        if (z) {
                            i6 = i7;
                        }
                        i5++;
                    }
                    iA = i6;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) arrayListF.get(i4)).a).getLabel())) {
                    iA = ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) arrayListF.get(i4)).a();
                    break;
                }
                i4++;
            }
            if (iA != -1) {
                i2 = iA;
                AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, i2, string, accessibilityViewCommand, null);
                AccessibilityDelegateCompat accessibilityDelegateCompatD = ViewCompat.d(view);
                if (accessibilityDelegateCompatD == null) {
                    accessibilityDelegateCompatD = new AccessibilityDelegateCompat();
                }
                ViewCompat.x(view, accessibilityDelegateCompatD);
                ViewCompat.t(view, accessibilityActionCompat.a());
                ViewCompat.f(view).add(accessibilityActionCompat);
                ViewCompat.q(view, 0);
            } else {
                i2 = iA;
            }
            this.j0.put(i, i2);
        }
        if (this.N) {
            final int i9 = 5;
            if (this.Q != 5) {
                ViewCompat.u(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.n, new AccessibilityViewCommand() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.6
                    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                    public final boolean a(View view2) {
                        BottomSheetBehavior.this.e(i9);
                        return true;
                    }
                });
            }
        }
        int i10 = this.Q;
        final int i11 = 4;
        final int i12 = 3;
        if (i10 == 3) {
            i3 = this.g ? 4 : 6;
            ViewCompat.u(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.m, new AccessibilityViewCommand() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.6
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                public final boolean a(View view2) {
                    BottomSheetBehavior.this.e(i3);
                    return true;
                }
            });
        } else if (i10 == 4) {
            i3 = this.g ? 3 : 6;
            ViewCompat.u(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.l, new AccessibilityViewCommand() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.6
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                public final boolean a(View view2) {
                    BottomSheetBehavior.this.e(i3);
                    return true;
                }
            });
        } else {
            if (i10 != 6) {
                return;
            }
            ViewCompat.u(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.m, new AccessibilityViewCommand() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.6
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                public final boolean a(View view2) {
                    BottomSheetBehavior.this.e(i11);
                    return true;
                }
            });
            ViewCompat.u(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.l, new AccessibilityViewCommand() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.6
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                public final boolean a(View view2) {
                    BottomSheetBehavior.this.e(i12);
                    return true;
                }
            });
        }
    }

    public final void S(int i, boolean z) {
        MaterialShapeDrawable materialShapeDrawable;
        if (i == 2) {
            return;
        }
        boolean z2 = this.Q == 3 && (this.C || I());
        if (this.E == z2 || (materialShapeDrawable = this.n) == null) {
            return;
        }
        this.E = z2;
        ValueAnimator valueAnimator = this.G;
        if (!z || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            materialShapeDrawable.n(this.E ? z() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
        } else {
            valueAnimator.setFloatValues(materialShapeDrawable.f.i, z2 ? z() : 1.0f);
            valueAnimator.start();
        }
    }

    public final void T(boolean z) {
        WeakReference weakReference = this.Z;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.i0 != null) {
                    return;
                } else {
                    this.i0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.Z.get() && z) {
                    this.i0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.i0 = null;
        }
    }

    public final void U() {
        View view;
        if (this.Z != null) {
            y();
            if (this.Q != 4 || (view = (View) this.Z.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    public final void b(BackEventCompat backEventCompat) {
        MaterialBottomContainerBackHelper materialBottomContainerBackHelper = this.e0;
        if (materialBottomContainerBackHelper == null) {
            return;
        }
        materialBottomContainerBackHelper.f = backEventCompat;
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    public final void c(BackEventCompat backEventCompat) {
        MaterialBottomContainerBackHelper materialBottomContainerBackHelper = this.e0;
        if (materialBottomContainerBackHelper == null) {
            return;
        }
        if (materialBottomContainerBackHelper.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        BackEventCompat backEventCompat2 = materialBottomContainerBackHelper.f;
        materialBottomContainerBackHelper.f = backEventCompat;
        if (backEventCompat2 == null) {
            return;
        }
        materialBottomContainerBackHelper.d(backEventCompat.c);
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    public final void d() {
        MaterialBottomContainerBackHelper materialBottomContainerBackHelper = this.e0;
        if (materialBottomContainerBackHelper == null) {
            return;
        }
        BackEventCompat backEventCompat = materialBottomContainerBackHelper.f;
        materialBottomContainerBackHelper.f = null;
        if (backEventCompat == null || Build.VERSION.SDK_INT < 34) {
            e(this.N ? 5 : 4);
            return;
        }
        if (this.N) {
            materialBottomContainerBackHelper.c(backEventCompat, new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    bottomSheetBehavior.N(5);
                    WeakReference weakReference = bottomSheetBehavior.Z;
                    if (weakReference == null || weakReference.get() == null) {
                        return;
                    }
                    ((View) bottomSheetBehavior.Z.get()).requestLayout();
                }
            });
            return;
        }
        AnimatorSet animatorSetB = materialBottomContainerBackHelper.b();
        animatorSetB.setDuration(AnimationUtils.c(backEventCompat.c, materialBottomContainerBackHelper.c, materialBottomContainerBackHelper.d));
        animatorSetB.start();
        e(4);
    }

    public final void e(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(l.p(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.N && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        final int i2 = (i == 6 && this.g && H(i) <= this.I) ? 3 : i;
        WeakReference weakReference = this.Z;
        if (weakReference == null || weakReference.get() == null) {
            N(i);
            return;
        }
        final View view = (View) this.Z.get();
        Runnable runnable = new Runnable() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.1
            @Override // java.lang.Runnable
            public final void run() {
                BottomSheetBehavior.this.P(view, i2, false);
            }
        };
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = ViewCompat.a;
            if (view.isAttachedToWindow()) {
                view.post(runnable);
                return;
            }
        }
        runnable.run();
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    public final void f() {
        MaterialBottomContainerBackHelper materialBottomContainerBackHelper = this.e0;
        if (materialBottomContainerBackHelper == null || materialBottomContainerBackHelper.a() == null) {
            return;
        }
        AnimatorSet animatorSetB = materialBottomContainerBackHelper.b();
        animatorSetB.setDuration(materialBottomContainerBackHelper.e);
        animatorSetB.start();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void i(CoordinatorLayout.LayoutParams layoutParams) {
        this.Z = null;
        this.R = null;
        this.e0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void l() {
        this.Z = null;
        this.R = null;
        this.e0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i;
        ViewDragHelper viewDragHelper;
        if (!view.isShown() || !this.P) {
            this.S = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            J();
        }
        if (this.d0 == null) {
            this.d0 = VelocityTracker.obtain();
        }
        this.d0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.g0 = (int) motionEvent.getY();
            if (this.Q != 2) {
                WeakReference weakReference = this.b0;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.q(view2, x, this.g0)) {
                    this.f0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.h0 = true;
                }
            }
            this.S = this.f0 == -1 && !coordinatorLayout.q(view, x, this.g0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.h0 = false;
            this.f0 = -1;
            if (this.S) {
                this.S = false;
                return false;
            }
        }
        if (this.S || (viewDragHelper = this.R) == null || !viewDragHelper.t(motionEvent)) {
            WeakReference weakReference2 = this.b0;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.S || this.Q == 1 || coordinatorLayout.q(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.R == null || (i = this.g0) == -1 || Math.abs(i - motionEvent.getY()) <= this.R.b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean n(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = ViewCompat.a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i2 = 0;
        if (this.Z == null) {
            this.l = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            final boolean z = (this.s || this.k) ? false : true;
            if (this.t || this.u || this.v || this.x || this.y || this.z || z) {
                ViewUtils.a(view, new ViewUtils.OnApplyWindowInsetsListener() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.4
                    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
                    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
                    public final WindowInsetsCompat a(View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
                        boolean z2;
                        Insets insetsE = windowInsetsCompat.e(7);
                        Insets insetsE2 = windowInsetsCompat.e(32);
                        int i3 = insetsE.b;
                        int i4 = insetsE.c;
                        int i5 = insetsE.a;
                        BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                        bottomSheetBehavior.B = i3;
                        boolean zE = ViewUtils.e(view2);
                        int paddingBottom = view2.getPaddingBottom();
                        int paddingLeft = view2.getPaddingLeft();
                        int paddingRight = view2.getPaddingRight();
                        boolean z3 = bottomSheetBehavior.t;
                        if (z3) {
                            int iH = windowInsetsCompat.h();
                            bottomSheetBehavior.A = iH;
                            paddingBottom = iH + relativePadding.d;
                        }
                        if (bottomSheetBehavior.u) {
                            paddingLeft = (zE ? relativePadding.c : relativePadding.a) + i5;
                        }
                        if (bottomSheetBehavior.v) {
                            paddingRight = (zE ? relativePadding.a : relativePadding.c) + i4;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        boolean z4 = true;
                        if (!bottomSheetBehavior.x || marginLayoutParams.leftMargin == i5) {
                            z2 = false;
                        } else {
                            marginLayoutParams.leftMargin = i5;
                            z2 = true;
                        }
                        if (bottomSheetBehavior.y && marginLayoutParams.rightMargin != i4) {
                            marginLayoutParams.rightMargin = i4;
                            z2 = true;
                        }
                        if (bottomSheetBehavior.z) {
                            int i6 = marginLayoutParams.topMargin;
                            int i7 = insetsE.b;
                            if (i6 != i7) {
                                marginLayoutParams.topMargin = i7;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            z4 = z2;
                        }
                        if (z4) {
                            view2.setLayoutParams(marginLayoutParams);
                        }
                        view2.setPadding(paddingLeft, view2.getPaddingTop(), paddingRight, paddingBottom);
                        boolean z5 = z;
                        if (z5) {
                            bottomSheetBehavior.r = insetsE2.d;
                        }
                        if (!z3 && !z5) {
                            return windowInsetsCompat;
                        }
                        bottomSheetBehavior.U();
                        return windowInsetsCompat;
                    }
                });
            }
            ViewCompat.J(view, new InsetsAnimationCallback(view));
            this.Z = new WeakReference(view);
            this.e0 = new MaterialBottomContainerBackHelper(view);
            MaterialShapeDrawable materialShapeDrawable = this.n;
            if (materialShapeDrawable != null) {
                view.setBackground(materialShapeDrawable);
                float fI = this.M;
                if (fI == -1.0f) {
                    fI = ViewCompat.i(view);
                }
                materialShapeDrawable.l(fI);
            } else {
                ColorStateList colorStateList = this.o;
                if (colorStateList != null) {
                    ViewCompat.A(view, colorStateList);
                }
            }
            Q();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.R == null) {
            this.R = new ViewDragHelper(coordinatorLayout.getContext(), coordinatorLayout, this.k0);
        }
        int top = view.getTop();
        coordinatorLayout.s(view, i);
        this.X = coordinatorLayout.getWidth();
        this.Y = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.W = height;
        int iMin = this.Y;
        int i3 = iMin - height;
        int i4 = this.B;
        if (i3 < i4) {
            int i5 = this.q;
            if (this.w) {
                if (i5 != -1) {
                    iMin = Math.min(iMin, i5);
                }
                this.W = iMin;
            } else {
                int iMin2 = iMin - i4;
                if (i5 != -1) {
                    iMin2 = Math.min(iMin2, i5);
                }
                this.W = iMin2;
            }
        }
        this.I = Math.max(0, this.Y - this.W);
        this.J = (int) ((1.0f - this.K) * this.Y);
        y();
        int i6 = this.Q;
        if (i6 == 3) {
            view.offsetTopAndBottom(G());
        } else if (i6 == 6) {
            view.offsetTopAndBottom(this.J);
        } else if (this.N && i6 == 5) {
            view.offsetTopAndBottom(this.Y);
        } else if (i6 == 4) {
            view.offsetTopAndBottom(this.L);
        } else if (i6 == 1 || i6 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        S(this.Q, false);
        this.b0 = new WeakReference(D(view));
        while (true) {
            ArrayList arrayList = this.c0;
            if (i2 >= arrayList.size()) {
                return true;
            }
            ((BottomSheetCallback) arrayList.get(i2)).a(view);
            i2++;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean o(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(F(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.p, marginLayoutParams.width), F(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.q, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean p(View view) {
        WeakReference weakReference = this.b0;
        return (weakReference == null || view != weakReference.get() || this.Q == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference weakReference = this.b0;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i4 = top - i2;
        boolean z = this.P;
        if (i2 > 0) {
            if (i4 < G()) {
                int iG = top - G();
                iArr[1] = iG;
                int i5 = -iG;
                WeakHashMap weakHashMap = ViewCompat.a;
                view.offsetTopAndBottom(i5);
                N(3);
            } else {
                if (!z) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap2 = ViewCompat.a;
                view.offsetTopAndBottom(-i2);
                N(1);
            }
        } else if (i2 < 0 && !view2.canScrollVertically(-1)) {
            int i6 = this.L;
            if (i4 > i6 && !this.N) {
                int i7 = top - i6;
                iArr[1] = i7;
                int i8 = -i7;
                WeakHashMap weakHashMap3 = ViewCompat.a;
                view.offsetTopAndBottom(i8);
                N(4);
            } else {
                if (!z) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap4 = ViewCompat.a;
                view.offsetTopAndBottom(-i2);
                N(1);
            }
        }
        C(view.getTop());
        this.T = i2;
        this.U = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void t(View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        int i = this.f;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.j = savedState.i;
            }
            if (i == -1 || (i & 2) == 2) {
                this.g = savedState.j;
            }
            if (i == -1 || (i & 4) == 4) {
                this.N = savedState.k;
            }
            if (i == -1 || (i & 8) == 8) {
                this.O = savedState.l;
            }
        }
        int i2 = savedState.h;
        if (i2 == 1 || i2 == 2) {
            this.Q = 4;
        } else {
            this.Q = i2;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable u(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new SavedState(this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        this.T = 0;
        this.U = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void w(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        int top;
        int top2;
        int i2;
        float yVelocity;
        int i3 = 3;
        if (view.getTop() == G()) {
            N(3);
            return;
        }
        WeakReference weakReference = this.b0;
        if (weakReference != null && view2 == weakReference.get() && this.U) {
            if (this.T > 0) {
                if (!this.g && view.getTop() > this.J) {
                    i3 = 6;
                }
            } else if (this.N) {
                VelocityTracker velocityTracker = this.d0;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.h);
                    yVelocity = this.d0.getYVelocity(this.f0);
                }
                if (O(view, yVelocity)) {
                    i3 = 5;
                } else if (this.T == 0) {
                    top2 = view.getTop();
                    if (this.g) {
                        i2 = this.J;
                        if (top2 < i2) {
                            if (top2 >= Math.abs(top2 - this.L)) {
                            }
                        } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.L)) {
                            i3 = 4;
                        }
                        i3 = 6;
                    } else if (Math.abs(top2 - this.I) >= Math.abs(top2 - this.L)) {
                        i3 = 4;
                    }
                } else {
                    if (!this.g) {
                        top = view.getTop();
                        if (Math.abs(top - this.J) < Math.abs(top - this.L)) {
                            i3 = 6;
                        }
                    }
                    i3 = 4;
                }
            } else if (this.T == 0) {
                top2 = view.getTop();
                if (this.g) {
                    i2 = this.J;
                    if (top2 < i2) {
                        if (top2 >= Math.abs(top2 - this.L)) {
                        }
                    } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.L)) {
                        i3 = 4;
                    }
                    i3 = 6;
                } else if (Math.abs(top2 - this.I) >= Math.abs(top2 - this.L)) {
                    i3 = 4;
                }
            } else {
                if (!this.g) {
                    top = view.getTop();
                    if (Math.abs(top - this.J) < Math.abs(top - this.L)) {
                        i3 = 6;
                    }
                }
                i3 = 4;
            }
            P(view, i3, false);
            this.U = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean x(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.Q;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.R;
        boolean z = this.P;
        if (viewDragHelper != null && (z || i == 1)) {
            viewDragHelper.m(motionEvent);
        }
        if (actionMasked == 0) {
            J();
        }
        if (this.d0 == null) {
            this.d0 = VelocityTracker.obtain();
        }
        this.d0.addMovement(motionEvent);
        if (this.R != null && ((z || this.Q == 1) && actionMasked == 2 && !this.S)) {
            float fAbs = Math.abs(this.g0 - motionEvent.getY());
            ViewDragHelper viewDragHelper2 = this.R;
            if (fAbs > viewDragHelper2.b) {
                viewDragHelper2.c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.S;
    }

    public final void y() {
        int iA = A();
        boolean z = this.g;
        int i = this.Y;
        if (z) {
            this.L = Math.max(i - iA, this.I);
        } else {
            this.L = i - iA;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    public final float z() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        float f;
        float f2 = 0.0f;
        MaterialShapeDrawable materialShapeDrawable = this.n;
        if (materialShapeDrawable != null && (weakReference = this.Z) != null && weakReference.get() != null) {
            View view = (View) this.Z.get();
            if (I() && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                float fH = materialShapeDrawable.h();
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    float radius = roundedCorner.getRadius();
                    if (radius <= 0.0f || fH <= 0.0f) {
                        f = 0.0f;
                    } else {
                        f = radius / fH;
                    }
                } else {
                    f = 0.0f;
                }
                float fA = materialShapeDrawable.f.a.f.a(materialShapeDrawable.g());
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                    float radius2 = roundedCorner2.getRadius();
                    if (radius2 > 0.0f && fA > 0.0f) {
                        f2 = radius2 / fA;
                    }
                }
                return Math.max(f, f2);
            }
        }
        return 0.0f;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public final int h;
        public final int i;
        public final boolean j;
        public final boolean k;
        public final boolean l;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.h = parcel.readInt();
            this.i = parcel.readInt();
            this.j = parcel.readInt() == 1;
            this.k = parcel.readInt() == 1;
            this.l = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeInt(this.k ? 1 : 0);
            parcel.writeInt(this.l ? 1 : 0);
        }

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class AnonymousClass1 implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        }

        public SavedState(BottomSheetBehavior bottomSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.h = bottomSheetBehavior.Q;
            this.i = bottomSheetBehavior.j;
            this.j = bottomSheetBehavior.g;
            this.k = bottomSheetBehavior.N;
            this.l = bottomSheetBehavior.O;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class BottomSheetCallback {
        public abstract void b(View view);

        public abstract void c(View view, int i);

        public void a(View view) {
        }
    }

    public BottomSheetBehavior() {
        this.f = 0;
        this.g = true;
        this.p = -1;
        this.q = -1;
        this.F = new StateSettlingTracker();
        this.K = 0.5f;
        this.M = -1.0f;
        this.P = true;
        this.Q = 4;
        this.V = 0.1f;
        this.c0 = new ArrayList();
        this.g0 = -1;
        this.j0 = new SparseIntArray();
        this.k0 = new ViewDragHelper.Callback() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.5
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int a(View view, int i2) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int b(View view, int i2) {
                return MathUtils.b(i2, BottomSheetBehavior.this.G(), d());
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int d() {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                return bottomSheetBehavior.N ? bottomSheetBehavior.Y : bottomSheetBehavior.L;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void h(int i2) {
                if (i2 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    if (bottomSheetBehavior.P) {
                        bottomSheetBehavior.N(1);
                    }
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void i(View view, int i2, int i3) {
                BottomSheetBehavior.this.C(i3);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0049  */
            /* JADX WARN: Code duplicated, block: B:34:0x0082  */
            /* JADX WARN: Code duplicated, block: B:6:0x000d  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void j(View view, float f, float f2) {
                int i2 = 6;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (f2 < 0.0f) {
                    if (bottomSheetBehavior.g) {
                        i2 = 3;
                    } else {
                        int top = view.getTop();
                        System.currentTimeMillis();
                        if (top <= bottomSheetBehavior.J) {
                            i2 = 3;
                        }
                    }
                } else if (bottomSheetBehavior.N && bottomSheetBehavior.O(view, f2)) {
                    if (Math.abs(f) >= Math.abs(f2) || f2 <= bottomSheetBehavior.i) {
                        if (view.getTop() > (bottomSheetBehavior.G() + bottomSheetBehavior.Y) / 2) {
                            i2 = 5;
                        } else if (bottomSheetBehavior.g || Math.abs(view.getTop() - bottomSheetBehavior.G()) < Math.abs(view.getTop() - bottomSheetBehavior.J)) {
                            i2 = 3;
                        }
                    } else {
                        i2 = 5;
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top2 = view.getTop();
                    if (!bottomSheetBehavior.g) {
                        int i3 = bottomSheetBehavior.J;
                        if (top2 < i3) {
                            if (top2 < Math.abs(top2 - bottomSheetBehavior.L)) {
                                i2 = 3;
                            }
                        } else if (Math.abs(top2 - i3) >= Math.abs(top2 - bottomSheetBehavior.L)) {
                            i2 = 4;
                        }
                    } else if (Math.abs(top2 - bottomSheetBehavior.I) < Math.abs(top2 - bottomSheetBehavior.L)) {
                        i2 = 3;
                    } else {
                        i2 = 4;
                    }
                } else if (bottomSheetBehavior.g) {
                    i2 = 4;
                } else {
                    int top3 = view.getTop();
                    if (Math.abs(top3 - bottomSheetBehavior.J) >= Math.abs(top3 - bottomSheetBehavior.L)) {
                        i2 = 4;
                    }
                }
                bottomSheetBehavior.P(view, i2, true);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean k(View view, int i2) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                int i3 = bottomSheetBehavior.Q;
                if (i3 == 1 || bottomSheetBehavior.h0) {
                    return false;
                }
                if (i3 == 3 && bottomSheetBehavior.f0 == i2) {
                    WeakReference weakReference = bottomSheetBehavior.b0;
                    View view2 = weakReference != null ? (View) weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                System.currentTimeMillis();
                WeakReference weakReference2 = bottomSheetBehavior.Z;
                return weakReference2 != null && weakReference2.get() == view;
            }
        };
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void r(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }
}
