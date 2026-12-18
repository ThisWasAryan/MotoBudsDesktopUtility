package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.graphics.ColorUtils;
import androidx.core.math.MathUtils;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.animation.AnimationUtils;
import com.motorola.motobuds.R;
import defpackage.a4;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import defpackage.yb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends RecyclerView.LayoutManager implements Carousel, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public int A;
    public int B;
    public final int C;
    public int p;
    public int q;
    public int r;
    public final DebugItemDecoration s;
    public final MultiBrowseCarouselStrategy t;
    public KeylineStateList u;
    public KeylineState v;
    public int w;
    public HashMap x;
    public CarouselOrientationHelper y;
    public final View.OnLayoutChangeListener z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ChildCalculations {
        public final View a;
        public final float b;
        public final float c;
        public final KeylineRange d;

        public ChildCalculations(View view, float f, float f2, KeylineRange keylineRange) {
            this.a = view;
            this.b = f;
            this.c = f2;
            this.d = keylineRange;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class DebugItemDecoration extends RecyclerView.ItemDecoration {
        public final Paint a;
        public List b;

        public DebugItemDecoration() {
            Paint paint = new Paint();
            this.a = paint;
            this.b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void h(Canvas canvas, RecyclerView recyclerView) {
            Canvas canvas2;
            float dimension = recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width);
            Paint paint = this.a;
            paint.setStrokeWidth(dimension);
            for (KeylineState.Keyline keyline : this.b) {
                paint.setColor(ColorUtils.b(keyline.c, -65281, -16776961));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).U0()) {
                    canvas2 = canvas;
                    canvas2.drawLine(keyline.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).y.i(), keyline.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).y.d(), paint);
                } else {
                    canvas2 = canvas;
                    canvas2.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).y.f(), keyline.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).y.g(), keyline.b, paint);
                }
                canvas = canvas2;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class KeylineRange {
        public final KeylineState.Keyline a;
        public final KeylineState.Keyline b;

        public KeylineRange(KeylineState.Keyline keyline, KeylineState.Keyline keyline2) {
            if (keyline.a > keyline2.a) {
                yb.g();
                throw null;
            }
            this.a = keyline;
            this.b = keyline2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LayoutDirection {
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.s = new DebugItemDecoration();
        this.w = 0;
        this.z = new a4(0, this);
        this.B = -1;
        this.C = 0;
        this.t = new MultiBrowseCarouselStrategy();
        b1();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.R.styleable.g);
            this.C = typedArrayObtainStyledAttributes.getInt(0, 0);
            b1();
            d1(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static KeylineRange T0(List list, float f, boolean z) {
        float f2 = Float.MAX_VALUE;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        float f3 = -3.4028235E38f;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        for (int i5 = 0; i5 < list.size(); i5++) {
            KeylineState.Keyline keyline = (KeylineState.Keyline) list.get(i5);
            float f6 = z ? keyline.b : keyline.a;
            float fAbs = Math.abs(f6 - f);
            if (f6 <= f && fAbs <= f2) {
                i = i5;
                f2 = fAbs;
            }
            if (f6 > f && fAbs <= f4) {
                i3 = i5;
                f4 = fAbs;
            }
            if (f6 <= f5) {
                i2 = i5;
                f5 = f6;
            }
            if (f6 > f3) {
                i4 = i5;
                f3 = f6;
            }
        }
        if (i == -1) {
            i = i2;
        }
        if (i3 == -1) {
            i3 = i4;
        }
        return new KeylineRange((KeylineState.Keyline) list.get(i), (KeylineState.Keyline) list.get(i3));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void D0(int i, RecyclerView recyclerView) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext()) { // from class: com.google.android.material.carousel.CarouselLayoutManager.1
            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF a(int i2) {
                return CarouselLayoutManager.this.a(i2);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int h(View view, int i2) {
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                if (carouselLayoutManager.u == null || !carouselLayoutManager.U0()) {
                    return 0;
                }
                int iL = RecyclerView.LayoutManager.L(view);
                return (int) (carouselLayoutManager.p - carouselLayoutManager.R0(iL, carouselLayoutManager.P0(iL)));
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int i(View view, int i2) {
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                if (carouselLayoutManager.u == null || carouselLayoutManager.U0()) {
                    return 0;
                }
                int iL = RecyclerView.LayoutManager.L(view);
                return (int) (carouselLayoutManager.p - carouselLayoutManager.R0(iL, carouselLayoutManager.P0(iL)));
            }
        };
        linearSmoothScroller.a = i;
        E0(linearSmoothScroller);
    }

    public final void G0(View view, int i, ChildCalculations childCalculations) {
        float f = this.v.a / 2.0f;
        b(view, i, false);
        float f2 = childCalculations.c;
        this.y.j(view, (int) (f2 - f), (int) (f2 + f));
        e1(view, childCalculations.b, childCalculations.d);
    }

    public final float H0(float f, float f2) {
        return V0() ? f - f2 : f + f2;
    }

    public final void I0(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        float fL0 = L0(i);
        while (i < state.b()) {
            ChildCalculations childCalculationsY0 = Y0(recycler, fL0, i);
            KeylineRange keylineRange = childCalculationsY0.d;
            float f = childCalculationsY0.c;
            if (W0(f, keylineRange)) {
                return;
            }
            fL0 = H0(fL0, this.v.a);
            if (!X0(f, keylineRange)) {
                G0(childCalculationsY0.a, -1, childCalculationsY0);
            }
            i++;
        }
    }

    public final void J0(RecyclerView.Recycler recycler, int i) {
        float fL0 = L0(i);
        while (i >= 0) {
            ChildCalculations childCalculationsY0 = Y0(recycler, fL0, i);
            KeylineRange keylineRange = childCalculationsY0.d;
            float f = childCalculationsY0.c;
            if (X0(f, keylineRange)) {
                return;
            }
            float f2 = this.v.a;
            fL0 = V0() ? fL0 + f2 : fL0 - f2;
            if (!W0(f, keylineRange)) {
                G0(childCalculationsY0.a, 0, childCalculationsY0);
            }
            i--;
        }
    }

    public final float K0(View view, float f, KeylineRange keylineRange) {
        KeylineState.Keyline keyline = keylineRange.a;
        float f2 = keyline.b;
        KeylineState.Keyline keyline2 = keylineRange.b;
        float f3 = keyline2.b;
        float f4 = keyline.a;
        float f5 = keyline2.a;
        float fB = AnimationUtils.b(f2, f3, f4, f5, f);
        if (keyline2 != this.v.b() && keyline != this.v.d()) {
            return fB;
        }
        return (((1.0f - keyline2.c) + (this.y.b((RecyclerView.LayoutParams) view.getLayoutParams()) / this.v.a)) * (f - f5)) + fB;
    }

    public final float L0(int i) {
        return H0(this.y.h() - this.p, this.v.a * i);
    }

    public final void M0(RecyclerView.Recycler recycler, RecyclerView.State state) {
        while (v() > 0) {
            View viewU = u(0);
            float fO0 = O0(viewU);
            if (!X0(fO0, T0(this.v.b, fO0, true))) {
                break;
            } else {
                o0(viewU, recycler);
            }
        }
        while (v() - 1 >= 0) {
            View viewU2 = u(v() - 1);
            float fO1 = O0(viewU2);
            if (!W0(fO1, T0(this.v.b, fO1, true))) {
                break;
            } else {
                o0(viewU2, recycler);
            }
        }
        if (v() == 0) {
            J0(recycler, this.w - 1);
            I0(this.w, recycler, state);
        } else {
            int iL = RecyclerView.LayoutManager.L(u(0));
            int iL2 = RecyclerView.LayoutManager.L(u(v() - 1));
            J0(recycler, iL - 1);
            I0(iL2 + 1, recycler, state);
        }
    }

    public final int N0() {
        return U0() ? this.n : this.o;
    }

    public final float O0(View view) {
        Rect rect = new Rect();
        RecyclerView.K(rect, view);
        return U0() ? rect.centerX() : rect.centerY();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean P() {
        return true;
    }

    public final KeylineState P0(int i) {
        KeylineState keylineState;
        HashMap map = this.x;
        return (map == null || (keylineState = (KeylineState) map.get(Integer.valueOf(MathUtils.b(i, 0, Math.max(0, F() + (-1)))))) == null) ? this.u.a : keylineState;
    }

    public final int Q0(int i) {
        int iR0 = R0(i, this.u.b(this.p, this.q, this.r, true)) - this.p;
        if (this.x != null) {
            R0(i, P0(i));
        }
        return iR0;
    }

    public final int R0(int i, KeylineState keylineState) {
        if (!V0()) {
            return (int) ((keylineState.a / 2.0f) + ((i * keylineState.a) - keylineState.a().a));
        }
        float fN0 = N0() - keylineState.c().a;
        float f = keylineState.a;
        return (int) ((fN0 - (i * f)) - (f / 2.0f));
    }

    public final int S0(int i, KeylineState keylineState) {
        int i2 = Integer.MAX_VALUE;
        for (KeylineState.Keyline keyline : keylineState.b.subList(keylineState.c, keylineState.d + 1)) {
            float f = keylineState.a;
            float f2 = (f / 2.0f) + (i * f);
            int iN0 = (V0() ? (int) ((N0() - keyline.a) - f2) : (int) (f2 - keyline.a)) - this.p;
            if (Math.abs(i2) > Math.abs(iN0)) {
                i2 = iN0;
            }
        }
        return i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void U(RecyclerView recyclerView) {
        Context context = recyclerView.getContext();
        MultiBrowseCarouselStrategy multiBrowseCarouselStrategy = this.t;
        float dimension = multiBrowseCarouselStrategy.a;
        if (dimension <= 0.0f) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        multiBrowseCarouselStrategy.a = dimension;
        float dimension2 = multiBrowseCarouselStrategy.b;
        if (dimension2 <= 0.0f) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        multiBrowseCarouselStrategy.b = dimension2;
        b1();
        recyclerView.addOnLayoutChangeListener(this.z);
    }

    public final boolean U0() {
        return this.y.a == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void V(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.z);
    }

    public final boolean V0() {
        return U0() && G() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View W(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        byte b;
        if (v() == 0) {
            return null;
        }
        int i2 = this.y.a;
        if (i == 1) {
            b = -1;
        } else if (i == 2) {
            b = 1;
        } else if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        e3.y("Unknown focus request:", i, "CarouselLayoutManager");
                    } else if (i2 == 1) {
                        b = 1;
                    }
                    b = -2147483648;
                } else if (i2 != 0) {
                    b = -2147483648;
                } else if (V0()) {
                    b = -1;
                } else {
                    b = 1;
                }
            } else if (i2 == 1) {
                b = -1;
            } else {
                b = -2147483648;
            }
        } else if (i2 != 0) {
            b = -2147483648;
        } else if (V0()) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == -2147483648) {
            return null;
        }
        if (b == -1) {
            if (RecyclerView.LayoutManager.L(view) == 0) {
                return null;
            }
            int iL = RecyclerView.LayoutManager.L(u(0)) - 1;
            if (iL >= 0 && iL < F()) {
                ChildCalculations childCalculationsY0 = Y0(recycler, L0(iL), iL);
                G0(childCalculationsY0.a, 0, childCalculationsY0);
            }
            return u(V0() ? v() - 1 : 0);
        }
        if (RecyclerView.LayoutManager.L(view) == F() - 1) {
            return null;
        }
        int iL2 = RecyclerView.LayoutManager.L(u(v() - 1)) + 1;
        if (iL2 >= 0 && iL2 < F()) {
            ChildCalculations childCalculationsY1 = Y0(recycler, L0(iL2), iL2);
            G0(childCalculationsY1.a, -1, childCalculationsY1);
        }
        return u(V0() ? 0 : v() - 1);
    }

    public final boolean W0(float f, KeylineRange keylineRange) {
        KeylineState.Keyline keyline = keylineRange.a;
        float f2 = keyline.d;
        KeylineState.Keyline keyline2 = keylineRange.b;
        float fB = AnimationUtils.b(f2, keyline2.d, keyline.b, keyline2.b, f) / 2.0f;
        float f3 = V0() ? f + fB : f - fB;
        if (V0()) {
            return f3 < 0.0f;
        }
        return f3 > ((float) N0());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void X(AccessibilityEvent accessibilityEvent) {
        super.X(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(RecyclerView.LayoutManager.L(u(0)));
            accessibilityEvent.setToIndex(RecyclerView.LayoutManager.L(u(v() - 1)));
        }
    }

    public final boolean X0(float f, KeylineRange keylineRange) {
        KeylineState.Keyline keyline = keylineRange.a;
        float f2 = keyline.d;
        KeylineState.Keyline keyline2 = keylineRange.b;
        float fH0 = H0(f, AnimationUtils.b(f2, keyline2.d, keyline.b, keyline2.b, f) / 2.0f);
        if (V0()) {
            return fH0 > ((float) N0());
        }
        return fH0 < 0.0f;
    }

    public final ChildCalculations Y0(RecyclerView.Recycler recycler, float f, int i) {
        View view = recycler.i(Long.MAX_VALUE, i).a;
        Z0(view);
        float fH0 = H0(f, this.v.a / 2.0f);
        KeylineRange keylineRangeT0 = T0(this.v.b, fH0, false);
        return new ChildCalculations(view, fH0, K0(view, fH0, keylineRangeT0), keylineRangeT0);
    }

    public final void Z0(View view) {
        if (!(view instanceof Maskable)) {
            j.m("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        Rect rect = new Rect();
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.L(view));
        }
        int i = rect.left + rect.right;
        int i2 = rect.top + rect.bottom;
        KeylineStateList keylineStateList = this.u;
        view.measure(RecyclerView.LayoutManager.w(U0(), this.n, this.l, J() + I() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i, (int) ((keylineStateList == null || this.y.a != 0) ? ((ViewGroup.MarginLayoutParams) layoutParams).width : keylineStateList.a.a)), RecyclerView.LayoutManager.w(e(), this.o, this.m, H() + K() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i2, (int) ((keylineStateList == null || this.y.a != 1) ? ((ViewGroup.MarginLayoutParams) layoutParams).height : keylineStateList.a.a)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF a(int i) {
        if (this.u == null) {
            return null;
        }
        int iR0 = R0(i, P0(i)) - this.p;
        return U0() ? new PointF(iR0, 0.0f) : new PointF(0.0f, iR0);
    }

    /* JADX WARN: Failed to calculate best type for var: r4v68 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v68 ??, new type: com.google.android.material.carousel.KeylineState$Builder
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v68 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v68 ??, new type: com.google.android.material.carousel.KeylineState$Builder
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v30 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v30 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v31 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v32 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v32 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v30 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final void a1(androidx.recyclerview.widget.RecyclerView.Recycler r32) {
        /*
            Method dump skipped, instruction units count: 1667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.a1(androidx.recyclerview.widget.RecyclerView$Recycler):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void b0(int i, int i2) {
        int iF = F();
        int i3 = this.A;
        if (iF == i3 || this.u == null) {
            return;
        }
        MultiBrowseCarouselStrategy multiBrowseCarouselStrategy = this.t;
        if ((i3 < multiBrowseCarouselStrategy.c && F() >= multiBrowseCarouselStrategy.c) || (i3 >= multiBrowseCarouselStrategy.c && F() < multiBrowseCarouselStrategy.c)) {
            b1();
        }
        this.A = iF;
    }

    public final void b1() {
        this.u = null;
        r0();
    }

    public final int c1(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        if (this.u == null) {
            a1(recycler);
        }
        int i2 = this.p;
        int i3 = this.q;
        int i4 = this.r;
        int i5 = i2 + i;
        if (i5 < i3) {
            i = i3 - i2;
        } else if (i5 > i4) {
            i = i4 - i2;
        }
        this.p = i2 + i;
        f1(this.u);
        float f = this.v.a / 2.0f;
        float fL0 = L0(RecyclerView.LayoutManager.L(u(0)));
        Rect rect = new Rect();
        boolean zV0 = V0();
        KeylineState keylineState = this.v;
        float f2 = zV0 ? keylineState.c().b : keylineState.a().b;
        float f3 = Float.MAX_VALUE;
        for (int i6 = 0; i6 < v(); i6++) {
            View viewU = u(i6);
            float fH0 = H0(fL0, f);
            KeylineRange keylineRangeT0 = T0(this.v.b, fH0, false);
            float fK0 = K0(viewU, fH0, keylineRangeT0);
            RecyclerView.K(rect, viewU);
            e1(viewU, fH0, keylineRangeT0);
            this.y.l(viewU, rect, f, fK0);
            float fAbs = Math.abs(f2 - fK0);
            if (fAbs < f3) {
                this.B = RecyclerView.LayoutManager.L(viewU);
                f3 = fAbs;
            }
            fL0 = H0(fL0, this.v.a);
        }
        M0(recycler, state);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean d() {
        return U0();
    }

    public final void d1(int i) {
        CarouselOrientationHelper carouselOrientationHelper;
        if (i != 0 && i != 1) {
            j.x(wa.e(i, "invalid orientation:"));
            return;
        }
        c(null);
        CarouselOrientationHelper carouselOrientationHelper2 = this.y;
        if (carouselOrientationHelper2 == null || i != carouselOrientationHelper2.a) {
            if (i == 0) {
                carouselOrientationHelper = new CarouselOrientationHelper() { // from class: com.google.android.material.carousel.CarouselOrientationHelper.2
                    {
                        super(0);
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final void a(RectF rectF, RectF rectF2, RectF rectF3) {
                        float f = rectF2.left;
                        float f2 = rectF3.left;
                        if (f < f2 && rectF2.right > f2) {
                            float f3 = f2 - f;
                            rectF.left += f3;
                            rectF2.left += f3;
                        }
                        float f4 = rectF2.right;
                        float f5 = rectF3.right;
                        if (f4 <= f5 || rectF2.left >= f5) {
                            return;
                        }
                        float f6 = f4 - f5;
                        rectF.right = Math.max(rectF.right - f6, rectF.left);
                        rectF2.right = Math.max(rectF2.right - f6, rectF2.left);
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final float b(RecyclerView.LayoutParams layoutParams) {
                        return ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final RectF c(float f, float f2, float f3, float f4) {
                        return new RectF(f4, 0.0f, f2 - f4, f);
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int d() {
                        CarouselLayoutManager carouselLayoutManager = this.b;
                        return carouselLayoutManager.o - carouselLayoutManager.H();
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int e() {
                        CarouselLayoutManager carouselLayoutManager = this.b;
                        if (carouselLayoutManager.V0()) {
                            return 0;
                        }
                        return carouselLayoutManager.n;
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int f() {
                        return 0;
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int g() {
                        return this.b.n;
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int h() {
                        CarouselLayoutManager carouselLayoutManager = this.b;
                        if (carouselLayoutManager.V0()) {
                            return carouselLayoutManager.n;
                        }
                        return 0;
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int i() {
                        return this.b.K();
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final void j(View view, int i2, int i3) {
                        int iK = this.b.K();
                        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                        RecyclerView.LayoutManager.R(view, i2, iK, i3, RecyclerView.LayoutManager.B(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + iK);
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final void k(RectF rectF, RectF rectF2, RectF rectF3) {
                        if (rectF2.right <= rectF3.left) {
                            float fFloor = ((float) Math.floor(rectF.right)) - 1.0f;
                            rectF.right = fFloor;
                            rectF.left = Math.min(rectF.left, fFloor);
                        }
                        if (rectF2.left >= rectF3.right) {
                            float fCeil = ((float) Math.ceil(rectF.left)) + 1.0f;
                            rectF.left = fCeil;
                            rectF.right = Math.max(fCeil, rectF.right);
                        }
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final void l(View view, Rect rect, float f, float f2) {
                        view.offsetLeftAndRight((int) (f2 - (rect.left + f)));
                    }
                };
            } else {
                if (i != 1) {
                    j.x("invalid orientation");
                    return;
                }
                carouselOrientationHelper = new CarouselOrientationHelper() { // from class: com.google.android.material.carousel.CarouselOrientationHelper.1
                    {
                        super(1);
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final void a(RectF rectF, RectF rectF2, RectF rectF3) {
                        float f = rectF2.top;
                        float f2 = rectF3.top;
                        if (f < f2 && rectF2.bottom > f2) {
                            float f3 = f2 - f;
                            rectF.top += f3;
                            rectF3.top += f3;
                        }
                        float f4 = rectF2.bottom;
                        float f5 = rectF3.bottom;
                        if (f4 <= f5 || rectF2.top >= f5) {
                            return;
                        }
                        float f6 = f4 - f5;
                        rectF.bottom = Math.max(rectF.bottom - f6, rectF.top);
                        rectF2.bottom = Math.max(rectF2.bottom - f6, rectF2.top);
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final float b(RecyclerView.LayoutParams layoutParams) {
                        return ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final RectF c(float f, float f2, float f3, float f4) {
                        return new RectF(0.0f, f3, f2, f - f3);
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int d() {
                        return this.b.o;
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int e() {
                        return this.b.o;
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int f() {
                        return this.b.I();
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int g() {
                        CarouselLayoutManager carouselLayoutManager = this.b;
                        return carouselLayoutManager.n - carouselLayoutManager.J();
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int h() {
                        return 0;
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final int i() {
                        return 0;
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final void j(View view, int i2, int i3) {
                        int I = this.b.I();
                        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                        RecyclerView.LayoutManager.R(view, I, i2, RecyclerView.LayoutManager.C(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + I, i3);
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final void k(RectF rectF, RectF rectF2, RectF rectF3) {
                        if (rectF2.bottom <= rectF3.top) {
                            float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
                            rectF.bottom = fFloor;
                            rectF.top = Math.min(rectF.top, fFloor);
                        }
                        if (rectF2.top >= rectF3.bottom) {
                            float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
                            rectF.top = fCeil;
                            rectF.bottom = Math.max(fCeil, rectF.bottom);
                        }
                    }

                    @Override // com.google.android.material.carousel.CarouselOrientationHelper
                    public final void l(View view, Rect rect, float f, float f2) {
                        view.offsetTopAndBottom((int) (f2 - (rect.top + f)));
                    }
                };
            }
            this.y = carouselOrientationHelper;
            b1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean e() {
        return !U0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void e0(int i, int i2) {
        int iF = F();
        int i3 = this.A;
        if (iF == i3 || this.u == null) {
            return;
        }
        MultiBrowseCarouselStrategy multiBrowseCarouselStrategy = this.t;
        if ((i3 < multiBrowseCarouselStrategy.c && F() >= multiBrowseCarouselStrategy.c) || (i3 >= multiBrowseCarouselStrategy.c && F() < multiBrowseCarouselStrategy.c)) {
            b1();
        }
        this.A = iF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e1(View view, float f, KeylineRange keylineRange) {
        if (view instanceof Maskable) {
            KeylineState.Keyline keyline = keylineRange.a;
            float f2 = keyline.c;
            KeylineState.Keyline keyline2 = keylineRange.b;
            float fB = AnimationUtils.b(f2, keyline2.c, keyline.a, keyline2.a, f);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFC = this.y.c(height, width, AnimationUtils.b(0.0f, height / 2.0f, 0.0f, 1.0f, fB), AnimationUtils.b(0.0f, width / 2.0f, 0.0f, 1.0f, fB));
            float fK0 = K0(view, f, keylineRange);
            RectF rectF = new RectF(fK0 - (rectFC.width() / 2.0f), fK0 - (rectFC.height() / 2.0f), (rectFC.width() / 2.0f) + fK0, (rectFC.height() / 2.0f) + fK0);
            RectF rectF2 = new RectF(this.y.f(), this.y.i(), this.y.g(), this.y.d());
            this.t.getClass();
            this.y.a(rectFC, rectF, rectF2);
            this.y.k(rectFC, rectF, rectF2);
            ((Maskable) view).setMaskRectF(rectFC);
        }
    }

    public final void f1(KeylineStateList keylineStateList) {
        int i = this.r;
        int i2 = this.q;
        if (i <= i2) {
            this.v = V0() ? keylineStateList.a() : keylineStateList.c();
        } else {
            this.v = keylineStateList.b(this.p, i2, i, false);
        }
        List list = this.v.b;
        DebugItemDecoration debugItemDecoration = this.s;
        debugItemDecoration.getClass();
        debugItemDecoration.b = Collections.unmodifiableList(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void g0(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.b() <= 0 || N0() <= 0.0f) {
            m0(recycler);
            this.w = 0;
            return;
        }
        boolean zV0 = V0();
        int i = 1;
        boolean z = this.u == null;
        if (z) {
            a1(recycler);
        }
        KeylineStateList keylineStateList = this.u;
        boolean zV1 = V0();
        KeylineState keylineStateA = zV1 ? keylineStateList.a() : keylineStateList.c();
        float f = (zV1 ? keylineStateA.c() : keylineStateA.a()).a;
        float f2 = keylineStateA.a / 2.0f;
        int iH = (int) (this.y.h() - (V0() ? f + f2 : f - f2));
        KeylineStateList keylineStateList2 = this.u;
        boolean zV2 = V0();
        KeylineState keylineStateC = zV2 ? keylineStateList2.c() : keylineStateList2.a();
        KeylineState.Keyline keylineA = zV2 ? keylineStateC.a() : keylineStateC.c();
        int iB = (int) (((((state.b() - 1) * keylineStateC.a) * (zV2 ? -1.0f : 1.0f)) - (keylineA.a - this.y.h())) + (this.y.e() - keylineA.a) + (zV2 ? -keylineA.g : keylineA.h));
        int iMin = zV2 ? Math.min(0, iB) : Math.max(0, iB);
        this.q = zV0 ? iMin : iH;
        if (zV0) {
            iMin = iH;
        }
        this.r = iMin;
        if (z) {
            this.p = iH;
            KeylineStateList keylineStateList3 = this.u;
            int iF = F();
            int i2 = this.q;
            int i3 = this.r;
            boolean zV3 = V0();
            List list = keylineStateList3.b;
            List list2 = keylineStateList3.c;
            float f3 = keylineStateList3.a.a;
            HashMap map = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i4 >= iF) {
                    break;
                }
                int i6 = zV3 ? (iF - i4) - i : i4;
                int i7 = i;
                if (i6 * f3 * (zV3 ? -1 : i7) > i3 - keylineStateList3.g || i4 >= iF - list2.size()) {
                    map.put(Integer.valueOf(i6), (KeylineState) list2.get(MathUtils.b(i5, 0, list2.size() - 1)));
                    i5++;
                }
                i4++;
                i = i7;
            }
            int i8 = i;
            int i9 = 0;
            for (int i10 = iF - 1; i10 >= 0; i10--) {
                int i11 = zV3 ? (iF - i10) - 1 : i10;
                if (i11 * f3 * (zV3 ? -1 : i8) < i2 + keylineStateList3.f || i10 < list.size()) {
                    map.put(Integer.valueOf(i11), (KeylineState) list.get(MathUtils.b(i9, 0, list.size() - 1)));
                    i9++;
                }
            }
            this.x = map;
            int i12 = this.B;
            if (i12 != -1) {
                this.p = R0(i12, P0(i12));
            }
        }
        int i13 = this.p;
        int i14 = this.q;
        int i15 = this.r;
        this.p = (i13 < i14 ? i14 - i13 : i13 > i15 ? i15 - i13 : 0) + i13;
        this.w = MathUtils.b(this.w, 0, state.b());
        f1(this.u);
        p(recycler);
        M0(recycler, state);
        this.A = F();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void h0(RecyclerView.State state) {
        if (v() == 0) {
            this.w = 0;
        } else {
            this.w = RecyclerView.LayoutManager.L(u(0));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int j(RecyclerView.State state) {
        if (v() == 0 || this.u == null || F() <= 1) {
            return 0;
        }
        return (int) (this.n * (this.u.a.a / l(state)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int k(RecyclerView.State state) {
        return this.p;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int l(RecyclerView.State state) {
        return this.r - this.q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int m(RecyclerView.State state) {
        if (v() == 0 || this.u == null || F() <= 1) {
            return 0;
        }
        return (int) (this.o * (this.u.a.a / o(state)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int n(RecyclerView.State state) {
        return this.p;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int o(RecyclerView.State state) {
        return this.r - this.q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean q0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iS0;
        if (this.u == null || (iS0 = S0(RecyclerView.LayoutManager.L(view), P0(RecyclerView.LayoutManager.L(view)))) == 0) {
            return false;
        }
        int i = this.p;
        int i2 = this.q;
        int i3 = this.r;
        int i4 = i + iS0;
        if (i4 < i2) {
            iS0 = i2 - i;
        } else if (i4 > i3) {
            iS0 = i3 - i;
        }
        int iS1 = S0(RecyclerView.LayoutManager.L(view), this.u.b(i + iS0, i2, i3, false));
        if (U0()) {
            recyclerView.scrollBy(iS1, 0);
            return true;
        }
        recyclerView.scrollBy(0, iS1);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams r() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int s0(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (U0()) {
            return c1(i, recycler, state);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void t0(int i) {
        this.B = i;
        if (this.u == null) {
            return;
        }
        this.p = R0(i, P0(i));
        this.w = MathUtils.b(i, 0, Math.max(0, F() - 1));
        f1(this.u);
        r0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int u0(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (e()) {
            return c1(i, recycler, state);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void z(Rect rect, View view) {
        RecyclerView.K(rect, view);
        float fCenterY = rect.centerY();
        if (U0()) {
            fCenterY = rect.centerX();
        }
        KeylineRange keylineRangeT0 = T0(this.v.b, fCenterY, true);
        KeylineState.Keyline keyline = keylineRangeT0.a;
        float f = keyline.d;
        KeylineState.Keyline keyline2 = keylineRangeT0.b;
        float fB = AnimationUtils.b(f, keyline2.d, keyline.b, keyline2.b, fCenterY);
        float fWidth = U0() ? (rect.width() - fB) / 2.0f : 0.0f;
        float fHeight = U0() ? 0.0f : (rect.height() - fB) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    public CarouselLayoutManager() {
        MultiBrowseCarouselStrategy multiBrowseCarouselStrategy = new MultiBrowseCarouselStrategy();
        this.s = new DebugItemDecoration();
        this.w = 0;
        this.z = new a4(0, this);
        this.B = -1;
        this.C = 0;
        this.t = multiBrowseCarouselStrategy;
        b1();
        d1(0);
    }
}
