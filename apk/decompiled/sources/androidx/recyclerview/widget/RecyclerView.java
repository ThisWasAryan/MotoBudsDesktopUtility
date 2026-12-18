package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.customview.view.AbsSavedState;
import androidx.preference.Preference;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import defpackage.y5;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, NestedScrollingChild2, NestedScrollingChild3 {
    public static final int[] C0 = {R.attr.nestedScrollingEnabled};
    public static final Class[] D0;
    public static final Interpolator E0;
    public boolean A;
    public final Runnable A0;
    public boolean B;
    public final AnonymousClass4 B0;
    public boolean C;
    public int D;
    public boolean E;
    public final AccessibilityManager F;
    public ArrayList G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public EdgeEffectFactory L;
    public EdgeEffect M;
    public EdgeEffect N;
    public EdgeEffect O;
    public EdgeEffect P;
    public ItemAnimator Q;
    public int R;
    public int S;
    public VelocityTracker T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public int b0;
    public OnFlingListener c0;
    public final int d0;
    public final int e0;
    public final RecyclerViewDataObserver f;
    public final float f0;
    public final Recycler g;
    public final float g0;
    public SavedState h;
    public boolean h0;
    public final AdapterHelper i;
    public final ViewFlinger i0;
    public final ChildHelper j;
    public GapWorker j0;
    public final ViewInfoStore k;
    public final GapWorker.LayoutPrefetchRegistryImpl k0;
    public boolean l;
    public final State l0;
    public final Runnable m;
    public OnScrollListener m0;
    public final Rect n;
    public ArrayList n0;
    public final Rect o;
    public boolean o0;
    public final RectF p;
    public boolean p0;
    public Adapter q;
    public final ItemAnimatorRestoreListener q0;
    public LayoutManager r;
    public boolean r0;
    public RecyclerListener s;
    public RecyclerViewAccessibilityDelegate s0;
    public final ArrayList t;
    public ChildDrawingOrderCallback t0;
    public final ArrayList u;
    public final int[] u0;
    public OnItemTouchListener v;
    public NestedScrollingChildHelper v0;
    public boolean w;
    public final int[] w0;
    public boolean x;
    public final int[] x0;
    public boolean y;
    public final int[] y0;
    public int z;
    public final ArrayList z0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AnonymousClass3 implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass4 implements ViewInfoStore.ProcessCallback {
        public AnonymousClass4() {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass5 implements ChildHelper.Callback {
        public AnonymousClass5() {
        }

        public final void a(View view) {
            ViewHolder viewHolderJ = RecyclerView.J(view);
            if (viewHolderJ != null) {
                int i = viewHolderJ.p;
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.P()) {
                    viewHolderJ.q = i;
                    recyclerView.z0.add(viewHolderJ);
                } else {
                    View view2 = viewHolderJ.a;
                    WeakHashMap weakHashMap = ViewCompat.a;
                    view2.setImportantForAccessibility(i);
                }
                viewHolderJ.p = 0;
            }
        }

        public final void b(int i) {
            RecyclerView recyclerView = RecyclerView.this;
            View childAt = recyclerView.getChildAt(i);
            if (childAt != null) {
                recyclerView.o(childAt);
                childAt.clearAnimation();
            }
            recyclerView.removeViewAt(i);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass6 implements AdapterHelper.Callback {
        public AnonymousClass6() {
        }

        public final void a(AdapterHelper.UpdateOp updateOp) {
            int i = updateOp.a;
            RecyclerView recyclerView = RecyclerView.this;
            if (i == 1) {
                recyclerView.r.b0(updateOp.b, updateOp.d);
                return;
            }
            if (i == 2) {
                recyclerView.r.e0(updateOp.b, updateOp.d);
            } else if (i == 4) {
                recyclerView.r.f0(updateOp.b, updateOp.d);
            } else {
                if (i != 8) {
                    return;
                }
                recyclerView.r.d0(updateOp.b, updateOp.d);
            }
        }

        public final ViewHolder b(int i) {
            RecyclerView recyclerView = RecyclerView.this;
            int childCount = RecyclerView.this.getChildCount();
            ViewHolder viewHolder = null;
            for (int i2 = 0; i2 < childCount; i2++) {
                ViewHolder viewHolderJ = RecyclerView.J(RecyclerView.this.getChildAt(i2));
                if (viewHolderJ != null && !viewHolderJ.h() && viewHolderJ.c == i) {
                    if (!recyclerView.j.c.contains(viewHolderJ.a)) {
                        viewHolder = viewHolderJ;
                        break;
                    }
                    viewHolder = viewHolderJ;
                }
            }
            if (viewHolder != null) {
                if (!recyclerView.j.c.contains(viewHolder.a)) {
                    return viewHolder;
                }
            }
            return null;
        }

        public final void c(int i, int i2, Object obj) {
            int i3;
            int i4;
            RecyclerView recyclerView = RecyclerView.this;
            int childCount = RecyclerView.this.getChildCount();
            int i5 = i2 + i;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = RecyclerView.this.getChildAt(i6);
                ViewHolder viewHolderJ = RecyclerView.J(childAt);
                if (viewHolderJ != null && !viewHolderJ.o() && (i4 = viewHolderJ.c) >= i && i4 < i5) {
                    viewHolderJ.a(2);
                    if (obj == null) {
                        viewHolderJ.a(1024);
                    } else if ((1024 & viewHolderJ.j) == 0) {
                        if (viewHolderJ.k == null) {
                            ArrayList arrayList = new ArrayList();
                            viewHolderJ.k = arrayList;
                            viewHolderJ.l = Collections.unmodifiableList(arrayList);
                        }
                        viewHolderJ.k.add(obj);
                    }
                    ((LayoutParams) childAt.getLayoutParams()).c = true;
                }
            }
            Recycler recycler = recyclerView.g;
            ArrayList arrayList2 = recycler.c;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ViewHolder viewHolder = (ViewHolder) arrayList2.get(size);
                if (viewHolder != null && (i3 = viewHolder.c) >= i && i3 < i5) {
                    viewHolder.a(2);
                    recycler.e(size);
                }
            }
            recyclerView.p0 = true;
        }

        public final void d(int i, int i2) {
            RecyclerView recyclerView = RecyclerView.this;
            int childCount = RecyclerView.this.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                ViewHolder viewHolderJ = RecyclerView.J(RecyclerView.this.getChildAt(i3));
                if (viewHolderJ != null && !viewHolderJ.o() && viewHolderJ.c >= i) {
                    viewHolderJ.l(i2, false);
                    recyclerView.l0.f = true;
                }
            }
            ArrayList arrayList = recyclerView.g.c;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ViewHolder viewHolder = (ViewHolder) arrayList.get(i4);
                if (viewHolder != null && viewHolder.c >= i) {
                    viewHolder.l(i2, true);
                }
            }
            recyclerView.requestLayout();
            recyclerView.o0 = true;
        }

        public final void e(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            RecyclerView recyclerView = RecyclerView.this;
            int childCount = RecyclerView.this.getChildCount();
            int i10 = -1;
            if (i < i2) {
                i4 = i;
                i3 = i2;
                i5 = -1;
            } else {
                i3 = i;
                i4 = i2;
                i5 = 1;
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                ViewHolder viewHolderJ = RecyclerView.J(RecyclerView.this.getChildAt(i11));
                if (viewHolderJ != null && (i9 = viewHolderJ.c) >= i4 && i9 <= i3) {
                    if (i9 == i) {
                        viewHolderJ.l(i2 - i, false);
                    } else {
                        viewHolderJ.l(i5, false);
                    }
                    recyclerView.l0.f = true;
                }
            }
            ArrayList arrayList = recyclerView.g.c;
            if (i < i2) {
                i7 = i;
                i6 = i2;
            } else {
                i6 = i;
                i7 = i2;
                i10 = 1;
            }
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                ViewHolder viewHolder = (ViewHolder) arrayList.get(i12);
                if (viewHolder != null && (i8 = viewHolder.c) >= i7 && i8 <= i6) {
                    if (i8 == i) {
                        viewHolder.l(i2 - i, false);
                    } else {
                        viewHolder.l(i10, false);
                    }
                }
            }
            recyclerView.requestLayout();
            recyclerView.o0 = true;
        }

        public final void f(int i, int i2) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.S(i, i2, true);
            recyclerView.o0 = true;
            recyclerView.l0.c += i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AdapterDataObservable extends Observable<AdapterDataObserver> {
        public final boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public final void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public final void c(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).e(i, i2);
            }
        }

        public final void d(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).c(i, i2, obj);
            }
        }

        public final void e(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).d(i, i2);
            }
        }

        public final void f(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).f(i, i2);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface ChildDrawingOrderCallback {
        int a();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class EdgeEffectFactory {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        public @interface EdgeDirection {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class ItemAnimator {
        public ItemAnimatorRestoreListener a;
        public ArrayList b;
        public long c;
        public long d;
        public long e;
        public long f;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        public @interface AdapterChanges {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public interface ItemAnimatorFinishedListener {
            void a();
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public interface ItemAnimatorListener {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class ItemHolderInfo {
            public int a;
            public int b;

            public final void a(ViewHolder viewHolder) {
                View view = viewHolder.a;
                this.a = view.getLeft();
                this.b = view.getTop();
                view.getRight();
                view.getBottom();
            }
        }

        public static void e(ViewHolder viewHolder) {
            RecyclerView recyclerView;
            int i = viewHolder.j;
            if (viewHolder.f() || (i & 4) != 0 || (recyclerView = viewHolder.r) == null) {
                return;
            }
            recyclerView.G(viewHolder);
        }

        public abstract boolean a(ViewHolder viewHolder, ItemHolderInfo itemHolderInfo, ItemHolderInfo itemHolderInfo2);

        public abstract boolean b(ViewHolder viewHolder, ViewHolder viewHolder2, ItemHolderInfo itemHolderInfo, ItemHolderInfo itemHolderInfo2);

        public abstract boolean c(ViewHolder viewHolder, ItemHolderInfo itemHolderInfo, ItemHolderInfo itemHolderInfo2);

        public abstract boolean d(ViewHolder viewHolder, ItemHolderInfo itemHolderInfo, ItemHolderInfo itemHolderInfo2);

        public boolean f(ViewHolder viewHolder) {
            return true;
        }

        public boolean g(ViewHolder viewHolder, List list) {
            return f(viewHolder);
        }

        public final void h(ViewHolder viewHolder) {
            ItemAnimatorRestoreListener itemAnimatorRestoreListener = this.a;
            if (itemAnimatorRestoreListener != null) {
                RecyclerView recyclerView = RecyclerView.this;
                boolean z = true;
                viewHolder.n(true);
                View view = viewHolder.a;
                if (viewHolder.h != null && viewHolder.i == null) {
                    viewHolder.h = null;
                }
                viewHolder.i = null;
                if ((viewHolder.j & 16) != 0) {
                    return;
                }
                Recycler recycler = recyclerView.g;
                recyclerView.i0();
                ChildHelper childHelper = recyclerView.j;
                ChildHelper.Bucket bucket = childHelper.b;
                AnonymousClass5 anonymousClass5 = childHelper.a;
                int iIndexOfChild = RecyclerView.this.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    childHelper.e(view);
                } else if (bucket.d(iIndexOfChild)) {
                    bucket.f(iIndexOfChild);
                    childHelper.e(view);
                    anonymousClass5.b(iIndexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    ViewHolder viewHolderJ = RecyclerView.J(view);
                    recycler.j(viewHolderJ);
                    recycler.g(viewHolderJ);
                }
                recyclerView.k0(!z);
                if (z || !viewHolder.j()) {
                    return;
                }
                recyclerView.removeDetachedView(view, false);
            }
        }

        public abstract void i(ViewHolder viewHolder);

        public abstract void j();

        public abstract boolean k();

        public abstract void l();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class ItemAnimatorRestoreListener implements ItemAnimator.ItemAnimatorListener {
        public ItemAnimatorRestoreListener() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface OnChildAttachStateChangeListener {
        void b(View view);

        void c(View view);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class OnFlingListener {
        public abstract boolean a(int i, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface OnItemTouchListener {
        void a(MotionEvent motionEvent);

        boolean d(MotionEvent motionEvent);

        void e(boolean z);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Orientation {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class RecycledViewPool {
        public SparseArray a;
        public int b;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class ScrapData {
            public final ArrayList a = new ArrayList();
            public final int b = 5;
            public long c = 0;
            public long d = 0;
        }

        public final ScrapData a(int i) {
            SparseArray sparseArray = this.a;
            ScrapData scrapData = (ScrapData) sparseArray.get(i);
            if (scrapData != null) {
                return scrapData;
            }
            ScrapData scrapData2 = new ScrapData();
            sparseArray.put(i, scrapData2);
            return scrapData2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class Recycler {
        public final ArrayList a;
        public ArrayList b;
        public final ArrayList c;
        public final List d;
        public int e;
        public int f;
        public RecycledViewPool g;
        public ViewCacheExtension h;

        public Recycler() {
            ArrayList arrayList = new ArrayList();
            this.a = arrayList;
            this.b = null;
            this.c = new ArrayList();
            this.d = Collections.unmodifiableList(arrayList);
            this.e = 2;
            this.f = 2;
        }

        public final void a(ViewHolder viewHolder, boolean z) {
            RecyclerView.j(viewHolder);
            View view = viewHolder.a;
            RecyclerView recyclerView = RecyclerView.this;
            RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = recyclerView.s0;
            if (recyclerViewAccessibilityDelegate != null) {
                AccessibilityDelegateCompat accessibilityDelegateCompatL = recyclerViewAccessibilityDelegate.l();
                ViewCompat.x(view, accessibilityDelegateCompatL instanceof RecyclerViewAccessibilityDelegate.ItemDelegate ? (AccessibilityDelegateCompat) ((RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatL).j.remove(view) : null);
            }
            if (z) {
                RecyclerListener recyclerListener = recyclerView.s;
                if (recyclerListener != null) {
                    recyclerListener.a();
                }
                Adapter adapter = recyclerView.q;
                if (adapter != null) {
                    adapter.s(viewHolder);
                }
                if (recyclerView.l0 != null) {
                    recyclerView.k.d(viewHolder);
                }
            }
            viewHolder.r = null;
            RecycledViewPool recycledViewPoolC = c();
            recycledViewPoolC.getClass();
            int i = viewHolder.f;
            ArrayList arrayList = recycledViewPoolC.a(i).a;
            if (((RecycledViewPool.ScrapData) recycledViewPoolC.a.get(i)).b <= arrayList.size()) {
                return;
            }
            viewHolder.m();
            arrayList.add(viewHolder);
        }

        public final int b(int i) {
            RecyclerView recyclerView = RecyclerView.this;
            State state = recyclerView.l0;
            if (i >= 0 && i < state.b()) {
                return !state.g ? i : recyclerView.i.f(i, 0);
            }
            StringBuilder sbP = e3.p("invalid position ", i, ". State item count is ");
            sbP.append(state.b());
            sbP.append(recyclerView.z());
            throw new IndexOutOfBoundsException(sbP.toString());
        }

        public final RecycledViewPool c() {
            if (this.g == null) {
                RecycledViewPool recycledViewPool = new RecycledViewPool();
                recycledViewPool.a = new SparseArray();
                recycledViewPool.b = 0;
                this.g = recycledViewPool;
            }
            return this.g;
        }

        public final void d() {
            ArrayList arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                e(size);
            }
            arrayList.clear();
            int[] iArr = RecyclerView.C0;
            GapWorker.LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = RecyclerView.this.k0;
            int[] iArr2 = layoutPrefetchRegistryImpl.c;
            if (iArr2 != null) {
                Arrays.fill(iArr2, -1);
            }
            layoutPrefetchRegistryImpl.d = 0;
        }

        public final void e(int i) {
            ArrayList arrayList = this.c;
            a((ViewHolder) arrayList.get(i), true);
            arrayList.remove(i);
        }

        public final void f(View view) {
            ViewHolder viewHolderJ = RecyclerView.J(view);
            boolean zJ = viewHolderJ.j();
            RecyclerView recyclerView = RecyclerView.this;
            if (zJ) {
                recyclerView.removeDetachedView(view, false);
            }
            if (viewHolderJ.i()) {
                viewHolderJ.n.j(viewHolderJ);
            } else if (viewHolderJ.p()) {
                viewHolderJ.j &= -33;
            }
            g(viewHolderJ);
            if (recyclerView.Q == null || viewHolderJ.g()) {
                return;
            }
            recyclerView.Q.i(viewHolderJ);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0032  */
        /* JADX WARN: Code duplicated, block: B:46:0x0081  */
        /* JADX WARN: Code duplicated, block: B:48:0x008d  */
        /* JADX WARN: Code duplicated, block: B:50:0x0094  */
        /* JADX WARN: Code duplicated, block: B:53:0x009d A[LOOP:2: B:49:0x0092->B:53:0x009d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:79:0x00a0 A[EDGE_INSN: B:79:0x00a0->B:54:0x00a0 BREAK  A[LOOP:1: B:45:0x007f->B:52:0x009a, LOOP_LABEL: LOOP:1: B:45:0x007f->B:52:0x009a], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x00a0 A[EDGE_INSN: B:81:0x00a0->B:54:0x00a0 BREAK  A[LOOP:1: B:45:0x007f->B:52:0x009a], SYNTHETIC] */
        public final void g(ViewHolder viewHolder) {
            boolean z;
            boolean z2;
            int i;
            int i2;
            int i3;
            int i4;
            RecyclerView recyclerView = RecyclerView.this;
            GapWorker.LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView.k0;
            boolean zI = viewHolder.i();
            View view = viewHolder.a;
            boolean z3 = false;
            boolean z4 = true;
            if (zI || view.getParent() != null) {
                StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(viewHolder.i());
                sb.append(" isAttached:");
                sb.append(view.getParent() != null);
                sb.append(recyclerView.z());
                throw new IllegalArgumentException(sb.toString());
            }
            if (viewHolder.j()) {
                StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                sb2.append(viewHolder);
                j.l(recyclerView.z(), sb2);
                return;
            }
            if (viewHolder.o()) {
                j.x("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.z()));
                return;
            }
            if ((viewHolder.j & 16) == 0) {
                WeakHashMap weakHashMap = ViewCompat.a;
                if (view.hasTransientState()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            Adapter adapter = recyclerView.q;
            if ((adapter != null && z && adapter.q(viewHolder)) || viewHolder.g()) {
                if (this.f <= 0 || (viewHolder.j & 526) != 0) {
                    z2 = false;
                } else {
                    ArrayList arrayList = this.c;
                    int size = arrayList.size();
                    if (size >= this.f && size > 0) {
                        e(0);
                        size--;
                    }
                    int[] iArr = RecyclerView.C0;
                    if (size > 0) {
                        int i5 = viewHolder.c;
                        if (layoutPrefetchRegistryImpl.c != null) {
                            int i6 = layoutPrefetchRegistryImpl.d * 2;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= i6) {
                                    i = size - 1;
                                    loop1: while (i >= 0) {
                                        i2 = ((ViewHolder) arrayList.get(i)).c;
                                        if (layoutPrefetchRegistryImpl.c != null) {
                                            break;
                                        }
                                        i3 = layoutPrefetchRegistryImpl.d * 2;
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < i3) {
                                                break loop1;
                                            } else if (layoutPrefetchRegistryImpl.c[i4] == i2) {
                                                break;
                                            } else {
                                                i4 += 2;
                                            }
                                        }
                                        i--;
                                    }
                                    size = i + 1;
                                } else if (layoutPrefetchRegistryImpl.c[i7] != i5) {
                                    i7 += 2;
                                }
                            }
                        } else {
                            i = size - 1;
                            loop1: while (i >= 0) {
                                i2 = ((ViewHolder) arrayList.get(i)).c;
                                if (layoutPrefetchRegistryImpl.c != null) {
                                    break;
                                    break;
                                }
                                i3 = layoutPrefetchRegistryImpl.d * 2;
                                i4 = 0;
                                while (true) {
                                    if (i4 < i3) {
                                        break loop1;
                                        break loop1;
                                    } else if (layoutPrefetchRegistryImpl.c[i4] == i2) {
                                        break;
                                    } else {
                                        i4 += 2;
                                    }
                                }
                                i--;
                            }
                            size = i + 1;
                        }
                    }
                    arrayList.add(size, viewHolder);
                    z2 = true;
                }
                if (z2) {
                    z4 = false;
                } else {
                    a(viewHolder, true);
                }
                z3 = z2;
            } else {
                z4 = false;
            }
            recyclerView.k.d(viewHolder);
            if (z3 || z4 || !z) {
                return;
            }
            viewHolder.r = null;
        }

        public final void h(View view) {
            ItemAnimator itemAnimator;
            ViewHolder viewHolderJ = RecyclerView.J(view);
            int i = viewHolderJ.j & 12;
            RecyclerView recyclerView = RecyclerView.this;
            if (i == 0 && viewHolderJ.k() && (itemAnimator = recyclerView.Q) != null && !itemAnimator.g(viewHolderJ, viewHolderJ.c())) {
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                viewHolderJ.n = this;
                viewHolderJ.o = true;
                this.b.add(viewHolderJ);
                return;
            }
            if (viewHolderJ.f() && !viewHolderJ.h() && !recyclerView.q.b) {
                j.x("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.z()));
                return;
            }
            viewHolderJ.n = this;
            viewHolderJ.o = false;
            this.a.add(viewHolderJ);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:111:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:113:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:114:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:122:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:129:0x020b  */
        /* JADX WARN: Code duplicated, block: B:131:0x0215  */
        /* JADX WARN: Code duplicated, block: B:132:0x0220  */
        /* JADX WARN: Code duplicated, block: B:134:0x0226  */
        /* JADX WARN: Code duplicated, block: B:136:0x0231  */
        /* JADX WARN: Code duplicated, block: B:139:0x024f  */
        /* JADX WARN: Code duplicated, block: B:142:0x025a  */
        /* JADX WARN: Code duplicated, block: B:144:0x0262  */
        /* JADX WARN: Code duplicated, block: B:146:0x026c  */
        /* JADX WARN: Code duplicated, block: B:148:0x027a  */
        /* JADX WARN: Code duplicated, block: B:150:0x0286  */
        /* JADX WARN: Code duplicated, block: B:166:0x02e1  */
        /* JADX WARN: Code duplicated, block: B:177:0x0306  */
        /* JADX WARN: Code duplicated, block: B:185:0x031e  */
        /* JADX WARN: Code duplicated, block: B:188:0x0325  */
        /* JADX WARN: Code duplicated, block: B:190:0x0335  */
        /* JADX WARN: Code duplicated, block: B:193:0x0347  */
        /* JADX WARN: Code duplicated, block: B:195:0x0355  */
        /* JADX WARN: Code duplicated, block: B:197:0x035d  */
        /* JADX WARN: Code duplicated, block: B:199:0x0365  */
        /* JADX WARN: Code duplicated, block: B:202:0x0379 A[LOOP:4: B:198:0x0363->B:202:0x0379, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:203:0x037c A[EDGE_INSN: B:203:0x037c->B:204:0x037d BREAK  A[LOOP:4: B:198:0x0363->B:202:0x0379]] */
        /* JADX WARN: Code duplicated, block: B:205:0x037f  */
        /* JADX WARN: Code duplicated, block: B:208:0x0387  */
        /* JADX WARN: Code duplicated, block: B:210:0x038f  */
        /* JADX WARN: Code duplicated, block: B:216:0x03a3  */
        /* JADX WARN: Code duplicated, block: B:218:0x03a7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:222:0x03ba  */
        /* JADX WARN: Code duplicated, block: B:226:0x03d3  */
        /* JADX WARN: Code duplicated, block: B:230:0x0400  */
        /* JADX WARN: Code duplicated, block: B:237:0x0412  */
        /* JADX WARN: Code duplicated, block: B:238:0x0415  */
        /* JADX WARN: Code duplicated, block: B:240:0x0418  */
        /* JADX WARN: Code duplicated, block: B:242:0x0420  */
        /* JADX WARN: Code duplicated, block: B:248:0x0443  */
        /* JADX WARN: Code duplicated, block: B:250:0x0449  */
        /* JADX WARN: Code duplicated, block: B:252:0x044f  */
        /* JADX WARN: Code duplicated, block: B:253:0x0452  */
        /* JADX WARN: Code duplicated, block: B:255:0x0455  */
        /* JADX WARN: Code duplicated, block: B:261:0x0475  */
        /* JADX WARN: Code duplicated, block: B:263:0x0481  */
        /* JADX WARN: Code duplicated, block: B:267:0x048c  */
        /* JADX WARN: Code duplicated, block: B:270:0x04a5  */
        /* JADX WARN: Code duplicated, block: B:273:0x04b2  */
        /* JADX WARN: Code duplicated, block: B:276:0x04bb  */
        /* JADX WARN: Code duplicated, block: B:278:0x04be  */
        /* JADX WARN: Code duplicated, block: B:280:0x04c8  */
        /* JADX WARN: Code duplicated, block: B:284:0x04d0  */
        /* JADX WARN: Code duplicated, block: B:286:0x04d8  */
        /* JADX WARN: Code duplicated, block: B:288:0x04e1 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:291:0x04ec  */
        /* JADX WARN: Code duplicated, block: B:294:0x04f2  */
        /* JADX WARN: Code duplicated, block: B:298:0x04fb  */
        /* JADX WARN: Code duplicated, block: B:299:0x0505  */
        /* JADX WARN: Code duplicated, block: B:301:0x050b  */
        /* JADX WARN: Code duplicated, block: B:302:0x0515  */
        /* JADX WARN: Code duplicated, block: B:305:0x051b A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:317:0x00bd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:322:0x02d7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:327:0x02ff A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:331:0x037c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:332:0x0371 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:333:0x00ea A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:338:0x01cb A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x007c A[EDGE_INSN: B:35:0x007c->B:36:0x007d BREAK  A[LOOP:0: B:14:0x0024->B:20:0x003e]] */
        /* JADX WARN: Code duplicated, block: B:42:0x0089  */
        /* JADX WARN: Code duplicated, block: B:44:0x0090  */
        /* JADX WARN: Code duplicated, block: B:58:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:68:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:70:0x0101  */
        /* JADX WARN: Code duplicated, block: B:72:0x0107  */
        /* JADX WARN: Code duplicated, block: B:77:0x0123  */
        /* JADX WARN: Code duplicated, block: B:80:0x012c  */
        /* JADX WARN: Code duplicated, block: B:93:0x0178  */
        /* JADX WARN: Code duplicated, block: B:95:0x018a  */
        /* JADX WARN: Code duplicated, block: B:97:0x019e  */
        /* JADX WARN: Code duplicated, block: B:99:0x01a4  */
        /* JADX WARN: Instruction removed from duplicated block: B:95:0x018a, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v49 */
        /* JADX WARN: Type inference failed for: r7v51 */
        /* JADX WARN: Type inference failed for: r7v54 */
        /* JADX WARN: Type inference failed for: r7v64 */
        /* JADX WARN: Type inference failed for: r7v65 */
        /* JADX WARN: Type inference failed for: r7v66 */
        public final ViewHolder i(long j, int i) {
            ViewHolder viewHolderD;
            int i2;
            ArrayList arrayList;
            ArrayList arrayList2;
            int i3;
            long j2;
            long j3;
            View view;
            boolean z;
            int iF;
            int i4;
            long nanoTime;
            long nanoTime2;
            long j4;
            AccessibilityManager accessibilityManager;
            int i5;
            int i6;
            int i7;
            RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate;
            AccessibilityDelegateCompat accessibilityDelegateCompatL;
            RecyclerViewAccessibilityDelegate.ItemDelegate itemDelegate;
            AccessibilityDelegateCompat accessibilityDelegateCompatD;
            long j5;
            int i8;
            ViewGroup.LayoutParams layoutParams;
            LayoutParams layoutParams2;
            ?? r7;
            int i9;
            int i10;
            int iF2;
            int iG;
            Adapter adapter;
            RecyclerView recyclerViewE;
            long nanoTime3;
            long j6;
            long j7;
            int i11;
            RecycledViewPool.ScrapData scrapData;
            ViewHolder viewHolder;
            ArrayList arrayList3;
            int size;
            ViewCacheExtension viewCacheExtension;
            View viewA;
            long jF;
            int size2;
            int i12;
            int size3;
            ViewHolder viewHolder2;
            long j8;
            int size4;
            int i13;
            ArrayList arrayList4;
            int size5;
            int i14;
            View view2;
            int size6;
            int i15;
            ViewHolder viewHolder3;
            ViewHolder viewHolderJ;
            ChildHelper childHelper;
            ChildHelper.Bucket bucket;
            int iIndexOfChild;
            ChildHelper.Bucket bucket2;
            int iIndexOfChild2;
            int iB;
            View childAt;
            ViewHolder viewHolderJ2;
            ViewHolder viewHolderJ3;
            int i16;
            ?? r8;
            ViewHolder viewHolder4;
            int size7;
            int iF3;
            RecyclerView recyclerView = RecyclerView.this;
            State state = recyclerView.l0;
            if (i < 0 || i >= state.b()) {
                StringBuilder sbH = wa.h(i, i, "Invalid item position ", "(", "). Item count:");
                sbH.append(state.b());
                sbH.append(recyclerView.z());
                throw new IndexOutOfBoundsException(sbH.toString());
            }
            if (state.g) {
                ArrayList arrayList5 = this.b;
                if (arrayList5 != null && (size7 = arrayList5.size()) != 0) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= size7) {
                            if (recyclerView.q.b && (iF3 = recyclerView.i.f(i, 0)) > 0 && iF3 < recyclerView.q.e()) {
                                long jF2 = recyclerView.q.f(iF3);
                                int i18 = 0;
                                while (true) {
                                    if (i18 >= size7) {
                                        viewHolderD = null;
                                        break;
                                    }
                                    ViewHolder viewHolder5 = (ViewHolder) this.b.get(i18);
                                    if (!viewHolder5.p() && viewHolder5.e == jF2) {
                                        viewHolder5.a(32);
                                        viewHolderD = viewHolder5;
                                        break;
                                    }
                                    i18++;
                                }
                            } else {
                                viewHolderD = null;
                                break;
                            }
                        } else {
                            viewHolderD = (ViewHolder) this.b.get(i17);
                            if (!viewHolderD.p() && viewHolderD.b() == i) {
                                viewHolderD.a(32);
                                break;
                            }
                            i17++;
                        }
                    }
                } else {
                    viewHolderD = null;
                    break;
                }
                if (viewHolderD != null) {
                    i2 = 1;
                }
                arrayList = this.a;
                arrayList2 = this.c;
                if (viewHolderD == null) {
                    size4 = arrayList.size();
                    i13 = 0;
                    while (true) {
                        if (i13 < size4) {
                            arrayList4 = recyclerView.j.c;
                            size5 = arrayList4.size();
                            i14 = 0;
                            while (true) {
                                if (i14 < size5) {
                                    i3 = 1;
                                    view2 = null;
                                    break;
                                }
                                view2 = (View) arrayList4.get(i14);
                                viewHolderJ3 = RecyclerView.J(view2);
                                i3 = 1;
                                if (viewHolderJ3.b() != i && !viewHolderJ3.f() && !viewHolderJ3.h()) {
                                    break;
                                }
                                i14++;
                            }
                            if (view2 != null) {
                                size6 = arrayList2.size();
                                i15 = 0;
                                while (true) {
                                    if (i15 < size6) {
                                        viewHolderD = null;
                                        break;
                                    }
                                    viewHolder3 = (ViewHolder) arrayList2.get(i15);
                                    if (viewHolder3.f() && viewHolder3.b() == i && !viewHolder3.d()) {
                                        arrayList2.remove(i15);
                                        viewHolderD = viewHolder3;
                                        break;
                                    }
                                    i15++;
                                }
                            } else {
                                viewHolderJ = RecyclerView.J(view2);
                                childHelper = recyclerView.j;
                                bucket = childHelper.b;
                                iIndexOfChild = RecyclerView.this.indexOfChild(view2);
                                if (iIndexOfChild >= 0) {
                                    y5.p(view2, "view is not a child, cannot hide ");
                                    return null;
                                }
                                if (bucket.d(iIndexOfChild)) {
                                    throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                                }
                                bucket.a(iIndexOfChild);
                                childHelper.e(view2);
                                ChildHelper childHelper2 = recyclerView.j;
                                bucket2 = childHelper2.b;
                                iIndexOfChild2 = RecyclerView.this.indexOfChild(view2);
                                if (iIndexOfChild2 == -1 && !bucket2.d(iIndexOfChild2)) {
                                    iB = iIndexOfChild2 - bucket2.b(iIndexOfChild2);
                                } else {
                                    iB = -1;
                                }
                                if (iB != -1) {
                                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                                    sb.append(viewHolderJ);
                                    y5.i(recyclerView.z(), sb);
                                    return null;
                                }
                                ChildHelper childHelper3 = recyclerView.j;
                                int iD = childHelper3.d(iB);
                                childHelper3.b.f(iD);
                                RecyclerView recyclerView2 = RecyclerView.this;
                                childAt = recyclerView2.getChildAt(iD);
                                if (childAt != null && (viewHolderJ2 = RecyclerView.J(childAt)) != null) {
                                    if (!viewHolderJ2.j() && !viewHolderJ2.o()) {
                                        StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                                        sb2.append(viewHolderJ2);
                                        j.l(recyclerView2.z(), sb2);
                                        return null;
                                    }
                                    viewHolderJ2.a(256);
                                }
                                recyclerView2.detachViewFromParent(iD);
                                h(view2);
                                viewHolderJ.a(8224);
                                viewHolderD = viewHolderJ;
                                break;
                            }
                        } else {
                            viewHolder4 = (ViewHolder) arrayList.get(i13);
                            if (viewHolder4.p() && viewHolder4.b() == i && !viewHolder4.f() && (state.g || !viewHolder4.h())) {
                                viewHolder4.a(32);
                                viewHolderD = viewHolder4;
                                i3 = 1;
                                break;
                            }
                            i13++;
                        }
                    }
                    if (viewHolderD != null) {
                        if (!viewHolderD.h()) {
                            r8 = state.g;
                        } else {
                            i16 = viewHolderD.c;
                            if (i16 >= 0 || i16 >= recyclerView.q.e()) {
                                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + viewHolderD + recyclerView.z());
                            }
                            if (state.g || recyclerView.q.g(viewHolderD.c) == viewHolderD.f) {
                                Adapter adapter2 = recyclerView.q;
                                if (!adapter2.b || viewHolderD.e == adapter2.f(viewHolderD.c)) {
                                    r8 = i3;
                                } else {
                                    r8 = 0;
                                }
                            } else {
                                r8 = 0;
                            }
                        }
                        if (r8 == 0) {
                            viewHolderD.a(4);
                            if (viewHolderD.i()) {
                                recyclerView.removeDetachedView(viewHolderD.a, false);
                                viewHolderD.n.j(viewHolderD);
                            } else if (viewHolderD.p()) {
                                viewHolderD.j &= -33;
                            }
                            g(viewHolderD);
                            viewHolderD = null;
                        } else {
                            i2 = i3;
                        }
                    }
                } else {
                    i3 = 1;
                }
                if (viewHolderD == null) {
                    iF2 = recyclerView.i.f(i, 0);
                    if (iF2 >= 0) {
                        j2 = 3;
                        if (iF2 < recyclerView.q.e()) {
                            iG = recyclerView.q.g(iF2);
                            adapter = recyclerView.q;
                            j3 = 4;
                            if (adapter.b) {
                                jF = adapter.f(iF2);
                                size2 = arrayList.size() - 1;
                                while (true) {
                                    if (size2 >= 0) {
                                        i12 = iF2;
                                        size3 = arrayList2.size() - 1;
                                        while (true) {
                                            if (size3 >= 0) {
                                                viewHolder2 = (ViewHolder) arrayList2.get(size3);
                                                if (viewHolder2.e == jF || viewHolder2.d()) {
                                                    size3--;
                                                } else {
                                                    if (iG == viewHolder2.f) {
                                                        arrayList2.remove(size3);
                                                        viewHolderD = viewHolder2;
                                                        break;
                                                    }
                                                    e(size3);
                                                }
                                            }
                                            viewHolderD = null;
                                            break;
                                        }
                                    }
                                    ViewHolder viewHolder6 = (ViewHolder) arrayList.get(size2);
                                    i12 = iF2;
                                    j8 = viewHolder6.e;
                                    View view3 = viewHolder6.a;
                                    if (j8 != jF && !viewHolder6.p()) {
                                        if (iG == viewHolder6.f) {
                                            viewHolder6.a(32);
                                            if (viewHolder6.h() && !state.g) {
                                                viewHolder6.j = (viewHolder6.j & (-15)) | 2;
                                            }
                                            viewHolderD = viewHolder6;
                                            break;
                                        }
                                        arrayList.remove(size2);
                                        recyclerView.removeDetachedView(view3, false);
                                        ViewHolder viewHolderJ4 = RecyclerView.J(view3);
                                        viewHolderJ4.n = null;
                                        viewHolderJ4.o = false;
                                        viewHolderJ4.j &= -33;
                                        g(viewHolderJ4);
                                    }
                                    size2--;
                                    iF2 = i12;
                                }
                                if (viewHolderD != null) {
                                    viewHolderD.c = i12;
                                    i2 = i3;
                                }
                            }
                            if (viewHolderD == null && (viewCacheExtension = this.h) != null && (viewA = viewCacheExtension.a()) != null) {
                                viewHolderD = recyclerView.I(viewA);
                                if (viewHolderD != null) {
                                    j.x("getViewForPositionAndType returned a view which does not have a ViewHolder".concat(recyclerView.z()));
                                    return null;
                                }
                                if (viewHolderD.o()) {
                                    j.x("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view.".concat(recyclerView.z()));
                                    return null;
                                }
                            }
                            if (viewHolderD == null) {
                                scrapData = (RecycledViewPool.ScrapData) c().a.get(iG);
                                if (scrapData != null) {
                                    viewHolder = null;
                                    break;
                                }
                                arrayList3 = scrapData.a;
                                if (arrayList3.isEmpty()) {
                                    size = arrayList3.size() - 1;
                                    while (true) {
                                        if (size >= 0) {
                                            viewHolder = null;
                                            break;
                                        }
                                        if (!((ViewHolder) arrayList3.get(size)).d()) {
                                            viewHolder = (ViewHolder) arrayList3.remove(size);
                                            break;
                                        }
                                        size--;
                                    }
                                } else {
                                    viewHolder = null;
                                    break;
                                }
                                if (viewHolder != null) {
                                    viewHolder.m();
                                    int[] iArr = RecyclerView.C0;
                                }
                                viewHolderD = viewHolder;
                            }
                            if (viewHolderD == null) {
                                long nanoTime4 = recyclerView.getNanoTime();
                                if (j != Long.MAX_VALUE) {
                                    j7 = this.g.a(iG).c;
                                    if (j7 != 0 || j7 + nanoTime4 < j) {
                                        i11 = i3;
                                    } else {
                                        i11 = 0;
                                    }
                                    if (i11 == 0) {
                                        return null;
                                    }
                                }
                                viewHolderD = recyclerView.q.d(recyclerView, iG);
                                int[] iArr2 = RecyclerView.C0;
                                recyclerViewE = RecyclerView.E(viewHolderD.a);
                                if (recyclerViewE != null) {
                                    viewHolderD.b = new WeakReference(recyclerViewE);
                                }
                                nanoTime3 = recyclerView.getNanoTime() - nanoTime4;
                                RecycledViewPool.ScrapData scrapDataA = this.g.a(iG);
                                j6 = scrapDataA.c;
                                if (j6 != 0) {
                                    nanoTime3 = (nanoTime3 / 4) + ((j6 / 4) * 3);
                                }
                                scrapDataA.c = nanoTime3;
                            }
                        }
                    }
                    StringBuilder sbH2 = wa.h(i, iF2, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
                    sbH2.append(state.b());
                    sbH2.append(recyclerView.z());
                    throw new IndexOutOfBoundsException(sbH2.toString());
                }
                j2 = 3;
                j3 = 4;
                view = viewHolderD.a;
                if (i2 != 0 && !state.g) {
                    i9 = viewHolderD.j;
                    if ((i9 & 8192) != 0) {
                        i10 = i3;
                    } else {
                        i10 = 0;
                    }
                    if (i10 != 0) {
                        viewHolderD.j = i9 & (-8193);
                        if (state.j) {
                            ItemAnimator.e(viewHolderD);
                            ItemAnimator itemAnimator = recyclerView.Q;
                            viewHolderD.c();
                            itemAnimator.getClass();
                            ItemAnimator.ItemHolderInfo itemHolderInfo = new ItemAnimator.ItemHolderInfo();
                            itemHolderInfo.a(viewHolderD);
                            recyclerView.Z(viewHolderD, itemHolderInfo);
                        }
                    }
                }
                if (state.g || !viewHolderD.e()) {
                    if (viewHolderD.e()) {
                        if ((viewHolderD.j & 2) != 0) {
                            i8 = i3;
                        } else {
                            i8 = 0;
                        }
                        if (i8 == 0 || viewHolderD.f()) {
                        }
                        layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams2 = (LayoutParams) recyclerView.generateDefaultLayoutParams();
                            view.setLayoutParams(layoutParams2);
                        } else if (recyclerView.checkLayoutParams(layoutParams)) {
                            layoutParams2 = (LayoutParams) layoutParams;
                        } else {
                            layoutParams2 = (LayoutParams) recyclerView.generateLayoutParams(layoutParams);
                            view.setLayoutParams(layoutParams2);
                        }
                        layoutParams2.a = viewHolderD;
                        r7 = z;
                        r7 = z;
                        if (i2 != 0 && i7 != 0) {
                            r7 = i6;
                        }
                        layoutParams2.d = r7;
                        return viewHolderD;
                    }
                    z = false;
                    z = false;
                    iF = recyclerView.i.f(i, 0);
                    viewHolderD.r = recyclerView;
                    i4 = viewHolderD.f;
                    nanoTime = recyclerView.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        j5 = this.g.a(i4).d;
                        if (j5 != 0 || j5 + nanoTime < j) {
                            recyclerView.q.c(viewHolderD, iF);
                            nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                            RecycledViewPool.ScrapData scrapDataA2 = this.g.a(viewHolderD.f);
                            j4 = scrapDataA2.d;
                            if (j4 != 0) {
                                nanoTime2 = (nanoTime2 / j3) + ((j4 / j3) * j2);
                            }
                            scrapDataA2.d = nanoTime2;
                            accessibilityManager = recyclerView.F;
                            if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                                i5 = i3;
                            } else {
                                i5 = 0;
                            }
                            if (i5 != 0) {
                                WeakHashMap weakHashMap = ViewCompat.a;
                                i6 = i3;
                                if (view.getImportantForAccessibility() == 0) {
                                    view.setImportantForAccessibility(i6);
                                }
                                recyclerViewAccessibilityDelegate = recyclerView.s0;
                                if (recyclerViewAccessibilityDelegate != null) {
                                    accessibilityDelegateCompatL = recyclerViewAccessibilityDelegate.l();
                                    if (accessibilityDelegateCompatL instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                                        itemDelegate = (RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatL;
                                        accessibilityDelegateCompatD = ViewCompat.d(view);
                                        if (accessibilityDelegateCompatD != null && accessibilityDelegateCompatD != itemDelegate) {
                                            itemDelegate.j.put(view, accessibilityDelegateCompatD);
                                        }
                                    }
                                    ViewCompat.x(view, accessibilityDelegateCompatL);
                                }
                            } else {
                                i6 = i3;
                            }
                            if (state.g) {
                                viewHolderD.g = i;
                            }
                            i7 = i6;
                        } else {
                            i7 = 0;
                            i6 = i3;
                        }
                    } else {
                        recyclerView.q.c(viewHolderD, iF);
                        nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                        RecycledViewPool.ScrapData scrapDataA3 = this.g.a(viewHolderD.f);
                        j4 = scrapDataA3.d;
                        if (j4 != 0) {
                            nanoTime2 = (nanoTime2 / j3) + ((j4 / j3) * j2);
                        }
                        scrapDataA3.d = nanoTime2;
                        accessibilityManager = recyclerView.F;
                        if (accessibilityManager == null) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                        }
                        if (i5 != 0) {
                            WeakHashMap weakHashMap2 = ViewCompat.a;
                            i6 = i3;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(i6);
                            }
                            recyclerViewAccessibilityDelegate = recyclerView.s0;
                            if (recyclerViewAccessibilityDelegate != null) {
                                accessibilityDelegateCompatL = recyclerViewAccessibilityDelegate.l();
                                if (accessibilityDelegateCompatL instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                                    itemDelegate = (RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatL;
                                    accessibilityDelegateCompatD = ViewCompat.d(view);
                                    if (accessibilityDelegateCompatD != null) {
                                        itemDelegate.j.put(view, accessibilityDelegateCompatD);
                                    }
                                }
                                ViewCompat.x(view, accessibilityDelegateCompatL);
                            }
                        } else {
                            i6 = i3;
                        }
                        if (state.g) {
                            viewHolderD.g = i;
                        }
                        i7 = i6;
                    }
                    layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams2 = (LayoutParams) recyclerView.generateDefaultLayoutParams();
                        view.setLayoutParams(layoutParams2);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        layoutParams2 = (LayoutParams) recyclerView.generateLayoutParams(layoutParams);
                        view.setLayoutParams(layoutParams2);
                    } else {
                        layoutParams2 = (LayoutParams) layoutParams;
                    }
                    layoutParams2.a = viewHolderD;
                    r7 = z;
                    r7 = z;
                    if (i2 != 0) {
                        r7 = i6;
                    }
                    layoutParams2.d = r7;
                    return viewHolderD;
                }
                viewHolderD.g = i;
                i6 = i3;
                i7 = 0;
                z = false;
                layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams2 = (LayoutParams) recyclerView.generateDefaultLayoutParams();
                    view.setLayoutParams(layoutParams2);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    layoutParams2 = (LayoutParams) recyclerView.generateLayoutParams(layoutParams);
                    view.setLayoutParams(layoutParams2);
                } else {
                    layoutParams2 = (LayoutParams) layoutParams;
                }
                layoutParams2.a = viewHolderD;
                r7 = z;
                r7 = z;
                if (i2 != 0) {
                    r7 = i6;
                }
                layoutParams2.d = r7;
                return viewHolderD;
            }
            viewHolderD = null;
            i2 = 0;
            arrayList = this.a;
            arrayList2 = this.c;
            if (viewHolderD == null) {
                size4 = arrayList.size();
                i13 = 0;
                while (true) {
                    if (i13 < size4) {
                        arrayList4 = recyclerView.j.c;
                        size5 = arrayList4.size();
                        i14 = 0;
                        while (true) {
                            if (i14 < size5) {
                                i3 = 1;
                                view2 = null;
                                break;
                            }
                            view2 = (View) arrayList4.get(i14);
                            viewHolderJ3 = RecyclerView.J(view2);
                            i3 = 1;
                            if (viewHolderJ3.b() != i) {
                            }
                            i14++;
                        }
                        if (view2 != null) {
                            size6 = arrayList2.size();
                            i15 = 0;
                            while (true) {
                                if (i15 < size6) {
                                    viewHolderD = null;
                                    break;
                                }
                                viewHolder3 = (ViewHolder) arrayList2.get(i15);
                                if (viewHolder3.f()) {
                                }
                                i15++;
                            }
                        } else {
                            viewHolderJ = RecyclerView.J(view2);
                            childHelper = recyclerView.j;
                            bucket = childHelper.b;
                            iIndexOfChild = RecyclerView.this.indexOfChild(view2);
                            if (iIndexOfChild >= 0) {
                                y5.p(view2, "view is not a child, cannot hide ");
                                return null;
                            }
                            if (bucket.d(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                            }
                            bucket.a(iIndexOfChild);
                            childHelper.e(view2);
                            ChildHelper childHelper4 = recyclerView.j;
                            bucket2 = childHelper4.b;
                            iIndexOfChild2 = RecyclerView.this.indexOfChild(view2);
                            if (iIndexOfChild2 == -1) {
                                iB = -1;
                            } else {
                                iB = iIndexOfChild2 - bucket2.b(iIndexOfChild2);
                            }
                            if (iB != -1) {
                                StringBuilder sb3 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                                sb3.append(viewHolderJ);
                                y5.i(recyclerView.z(), sb3);
                                return null;
                            }
                            ChildHelper childHelper5 = recyclerView.j;
                            int iD2 = childHelper5.d(iB);
                            childHelper5.b.f(iD2);
                            RecyclerView recyclerView3 = RecyclerView.this;
                            childAt = recyclerView3.getChildAt(iD2);
                            if (childAt != null) {
                                if (!viewHolderJ2.j()) {
                                }
                                viewHolderJ2.a(256);
                            }
                            recyclerView3.detachViewFromParent(iD2);
                            h(view2);
                            viewHolderJ.a(8224);
                            viewHolderD = viewHolderJ;
                            break;
                        }
                    } else {
                        viewHolder4 = (ViewHolder) arrayList.get(i13);
                        if (viewHolder4.p()) {
                        }
                        i13++;
                    }
                }
                if (viewHolderD != null) {
                    if (!viewHolderD.h()) {
                        i16 = viewHolderD.c;
                        if (i16 >= 0) {
                        }
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + viewHolderD + recyclerView.z());
                    }
                    r8 = state.g;
                    if (r8 == 0) {
                        viewHolderD.a(4);
                        if (viewHolderD.i()) {
                            recyclerView.removeDetachedView(viewHolderD.a, false);
                            viewHolderD.n.j(viewHolderD);
                        } else if (viewHolderD.p()) {
                            viewHolderD.j &= -33;
                        }
                        g(viewHolderD);
                        viewHolderD = null;
                    } else {
                        i2 = i3;
                    }
                }
            } else {
                i3 = 1;
            }
            if (viewHolderD == null) {
                iF2 = recyclerView.i.f(i, 0);
                if (iF2 >= 0) {
                    j2 = 3;
                    if (iF2 < recyclerView.q.e()) {
                        iG = recyclerView.q.g(iF2);
                        adapter = recyclerView.q;
                        j3 = 4;
                        if (adapter.b) {
                            jF = adapter.f(iF2);
                            size2 = arrayList.size() - 1;
                            while (true) {
                                if (size2 >= 0) {
                                    i12 = iF2;
                                    size3 = arrayList2.size() - 1;
                                    while (true) {
                                        if (size3 >= 0) {
                                            viewHolder2 = (ViewHolder) arrayList2.get(size3);
                                            if (viewHolder2.e == jF) {
                                            }
                                            size3--;
                                        }
                                        viewHolderD = null;
                                        break;
                                    }
                                }
                                ViewHolder viewHolder7 = (ViewHolder) arrayList.get(size2);
                                i12 = iF2;
                                j8 = viewHolder7.e;
                                View view4 = viewHolder7.a;
                                if (j8 != jF) {
                                }
                                size2--;
                                iF2 = i12;
                            }
                            if (viewHolderD != null) {
                                viewHolderD.c = i12;
                                i2 = i3;
                            }
                        }
                        if (viewHolderD == null) {
                            viewHolderD = recyclerView.I(viewA);
                            if (viewHolderD != null) {
                                j.x("getViewForPositionAndType returned a view which does not have a ViewHolder".concat(recyclerView.z()));
                                return null;
                            }
                            if (viewHolderD.o()) {
                                j.x("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view.".concat(recyclerView.z()));
                                return null;
                            }
                        }
                        if (viewHolderD == null) {
                            scrapData = (RecycledViewPool.ScrapData) c().a.get(iG);
                            if (scrapData != null) {
                                viewHolder = null;
                                break;
                            }
                            arrayList3 = scrapData.a;
                            if (arrayList3.isEmpty()) {
                                viewHolder = null;
                                break;
                            }
                            size = arrayList3.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    viewHolder = null;
                                    break;
                                }
                                if (!((ViewHolder) arrayList3.get(size)).d()) {
                                    viewHolder = (ViewHolder) arrayList3.remove(size);
                                    break;
                                }
                                size--;
                            }
                            if (viewHolder != null) {
                                viewHolder.m();
                                int[] iArr3 = RecyclerView.C0;
                            }
                            viewHolderD = viewHolder;
                        }
                        if (viewHolderD == null) {
                            long nanoTime5 = recyclerView.getNanoTime();
                            if (j != Long.MAX_VALUE) {
                                j7 = this.g.a(iG).c;
                                if (j7 != 0) {
                                    i11 = i3;
                                } else {
                                    i11 = i3;
                                }
                                if (i11 == 0) {
                                    return null;
                                }
                            }
                            viewHolderD = recyclerView.q.d(recyclerView, iG);
                            int[] iArr4 = RecyclerView.C0;
                            recyclerViewE = RecyclerView.E(viewHolderD.a);
                            if (recyclerViewE != null) {
                                viewHolderD.b = new WeakReference(recyclerViewE);
                            }
                            nanoTime3 = recyclerView.getNanoTime() - nanoTime5;
                            RecycledViewPool.ScrapData scrapDataA4 = this.g.a(iG);
                            j6 = scrapDataA4.c;
                            if (j6 != 0) {
                                nanoTime3 = (nanoTime3 / 4) + ((j6 / 4) * 3);
                            }
                            scrapDataA4.c = nanoTime3;
                        }
                    }
                }
                StringBuilder sbH3 = wa.h(i, iF2, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
                sbH3.append(state.b());
                sbH3.append(recyclerView.z());
                throw new IndexOutOfBoundsException(sbH3.toString());
            }
            j2 = 3;
            j3 = 4;
            view = viewHolderD.a;
            if (i2 != 0) {
                i9 = viewHolderD.j;
                if ((i9 & 8192) != 0) {
                    i10 = i3;
                } else {
                    i10 = 0;
                }
                if (i10 != 0) {
                    viewHolderD.j = i9 & (-8193);
                    if (state.j) {
                        ItemAnimator.e(viewHolderD);
                        ItemAnimator itemAnimator2 = recyclerView.Q;
                        viewHolderD.c();
                        itemAnimator2.getClass();
                        ItemAnimator.ItemHolderInfo itemHolderInfo2 = new ItemAnimator.ItemHolderInfo();
                        itemHolderInfo2.a(viewHolderD);
                        recyclerView.Z(viewHolderD, itemHolderInfo2);
                    }
                }
            }
            if (state.g) {
                if (viewHolderD.e()) {
                    if ((viewHolderD.j & 2) != 0) {
                        i8 = i3;
                    } else {
                        i8 = 0;
                    }
                    if (i8 == 0) {
                    }
                }
                z = false;
                z = false;
                iF = recyclerView.i.f(i, 0);
                viewHolderD.r = recyclerView;
                i4 = viewHolderD.f;
                nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j5 = this.g.a(i4).d;
                    if (j5 != 0) {
                        recyclerView.q.c(viewHolderD, iF);
                        nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                        RecycledViewPool.ScrapData scrapDataA5 = this.g.a(viewHolderD.f);
                        j4 = scrapDataA5.d;
                        if (j4 != 0) {
                            nanoTime2 = (nanoTime2 / j3) + ((j4 / j3) * j2);
                        }
                        scrapDataA5.d = nanoTime2;
                        accessibilityManager = recyclerView.F;
                        if (accessibilityManager == null) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                        }
                        if (i5 != 0) {
                            WeakHashMap weakHashMap3 = ViewCompat.a;
                            i6 = i3;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(i6);
                            }
                            recyclerViewAccessibilityDelegate = recyclerView.s0;
                            if (recyclerViewAccessibilityDelegate != null) {
                                accessibilityDelegateCompatL = recyclerViewAccessibilityDelegate.l();
                                if (accessibilityDelegateCompatL instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                                    itemDelegate = (RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatL;
                                    accessibilityDelegateCompatD = ViewCompat.d(view);
                                    if (accessibilityDelegateCompatD != null) {
                                        itemDelegate.j.put(view, accessibilityDelegateCompatD);
                                    }
                                }
                                ViewCompat.x(view, accessibilityDelegateCompatL);
                            }
                        } else {
                            i6 = i3;
                        }
                        if (state.g) {
                            viewHolderD.g = i;
                        }
                        i7 = i6;
                    } else {
                        recyclerView.q.c(viewHolderD, iF);
                        nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                        RecycledViewPool.ScrapData scrapDataA6 = this.g.a(viewHolderD.f);
                        j4 = scrapDataA6.d;
                        if (j4 != 0) {
                            nanoTime2 = (nanoTime2 / j3) + ((j4 / j3) * j2);
                        }
                        scrapDataA6.d = nanoTime2;
                        accessibilityManager = recyclerView.F;
                        if (accessibilityManager == null) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                        }
                        if (i5 != 0) {
                            WeakHashMap weakHashMap4 = ViewCompat.a;
                            i6 = i3;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(i6);
                            }
                            recyclerViewAccessibilityDelegate = recyclerView.s0;
                            if (recyclerViewAccessibilityDelegate != null) {
                                accessibilityDelegateCompatL = recyclerViewAccessibilityDelegate.l();
                                if (accessibilityDelegateCompatL instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                                    itemDelegate = (RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatL;
                                    accessibilityDelegateCompatD = ViewCompat.d(view);
                                    if (accessibilityDelegateCompatD != null) {
                                        itemDelegate.j.put(view, accessibilityDelegateCompatD);
                                    }
                                }
                                ViewCompat.x(view, accessibilityDelegateCompatL);
                            }
                        } else {
                            i6 = i3;
                        }
                        if (state.g) {
                            viewHolderD.g = i;
                        }
                        i7 = i6;
                    }
                } else {
                    recyclerView.q.c(viewHolderD, iF);
                    nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                    RecycledViewPool.ScrapData scrapDataA7 = this.g.a(viewHolderD.f);
                    j4 = scrapDataA7.d;
                    if (j4 != 0) {
                        nanoTime2 = (nanoTime2 / j3) + ((j4 / j3) * j2);
                    }
                    scrapDataA7.d = nanoTime2;
                    accessibilityManager = recyclerView.F;
                    if (accessibilityManager == null) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                    }
                    if (i5 != 0) {
                        WeakHashMap weakHashMap5 = ViewCompat.a;
                        i6 = i3;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(i6);
                        }
                        recyclerViewAccessibilityDelegate = recyclerView.s0;
                        if (recyclerViewAccessibilityDelegate != null) {
                            accessibilityDelegateCompatL = recyclerViewAccessibilityDelegate.l();
                            if (accessibilityDelegateCompatL instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                                itemDelegate = (RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatL;
                                accessibilityDelegateCompatD = ViewCompat.d(view);
                                if (accessibilityDelegateCompatD != null) {
                                    itemDelegate.j.put(view, accessibilityDelegateCompatD);
                                }
                            }
                            ViewCompat.x(view, accessibilityDelegateCompatL);
                        }
                    } else {
                        i6 = i3;
                    }
                    if (state.g) {
                        viewHolderD.g = i;
                    }
                    i7 = i6;
                }
            } else {
                if (viewHolderD.e()) {
                    if ((viewHolderD.j & 2) != 0) {
                        i8 = i3;
                    } else {
                        i8 = 0;
                    }
                    if (i8 == 0) {
                    }
                }
                z = false;
                z = false;
                iF = recyclerView.i.f(i, 0);
                viewHolderD.r = recyclerView;
                i4 = viewHolderD.f;
                nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j5 = this.g.a(i4).d;
                    if (j5 != 0) {
                        recyclerView.q.c(viewHolderD, iF);
                        nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                        RecycledViewPool.ScrapData scrapDataA8 = this.g.a(viewHolderD.f);
                        j4 = scrapDataA8.d;
                        if (j4 != 0) {
                            nanoTime2 = (nanoTime2 / j3) + ((j4 / j3) * j2);
                        }
                        scrapDataA8.d = nanoTime2;
                        accessibilityManager = recyclerView.F;
                        if (accessibilityManager == null) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                        }
                        if (i5 != 0) {
                            WeakHashMap weakHashMap6 = ViewCompat.a;
                            i6 = i3;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(i6);
                            }
                            recyclerViewAccessibilityDelegate = recyclerView.s0;
                            if (recyclerViewAccessibilityDelegate != null) {
                                accessibilityDelegateCompatL = recyclerViewAccessibilityDelegate.l();
                                if (accessibilityDelegateCompatL instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                                    itemDelegate = (RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatL;
                                    accessibilityDelegateCompatD = ViewCompat.d(view);
                                    if (accessibilityDelegateCompatD != null) {
                                        itemDelegate.j.put(view, accessibilityDelegateCompatD);
                                    }
                                }
                                ViewCompat.x(view, accessibilityDelegateCompatL);
                            }
                        } else {
                            i6 = i3;
                        }
                        if (state.g) {
                            viewHolderD.g = i;
                        }
                        i7 = i6;
                    } else {
                        recyclerView.q.c(viewHolderD, iF);
                        nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                        RecycledViewPool.ScrapData scrapDataA9 = this.g.a(viewHolderD.f);
                        j4 = scrapDataA9.d;
                        if (j4 != 0) {
                            nanoTime2 = (nanoTime2 / j3) + ((j4 / j3) * j2);
                        }
                        scrapDataA9.d = nanoTime2;
                        accessibilityManager = recyclerView.F;
                        if (accessibilityManager == null) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                        }
                        if (i5 != 0) {
                            WeakHashMap weakHashMap7 = ViewCompat.a;
                            i6 = i3;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(i6);
                            }
                            recyclerViewAccessibilityDelegate = recyclerView.s0;
                            if (recyclerViewAccessibilityDelegate != null) {
                                accessibilityDelegateCompatL = recyclerViewAccessibilityDelegate.l();
                                if (accessibilityDelegateCompatL instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                                    itemDelegate = (RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatL;
                                    accessibilityDelegateCompatD = ViewCompat.d(view);
                                    if (accessibilityDelegateCompatD != null) {
                                        itemDelegate.j.put(view, accessibilityDelegateCompatD);
                                    }
                                }
                                ViewCompat.x(view, accessibilityDelegateCompatL);
                            }
                        } else {
                            i6 = i3;
                        }
                        if (state.g) {
                            viewHolderD.g = i;
                        }
                        i7 = i6;
                    }
                } else {
                    recyclerView.q.c(viewHolderD, iF);
                    nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                    RecycledViewPool.ScrapData scrapDataA10 = this.g.a(viewHolderD.f);
                    j4 = scrapDataA10.d;
                    if (j4 != 0) {
                        nanoTime2 = (nanoTime2 / j3) + ((j4 / j3) * j2);
                    }
                    scrapDataA10.d = nanoTime2;
                    accessibilityManager = recyclerView.F;
                    if (accessibilityManager == null) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                    }
                    if (i5 != 0) {
                        WeakHashMap weakHashMap8 = ViewCompat.a;
                        i6 = i3;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(i6);
                        }
                        recyclerViewAccessibilityDelegate = recyclerView.s0;
                        if (recyclerViewAccessibilityDelegate != null) {
                            accessibilityDelegateCompatL = recyclerViewAccessibilityDelegate.l();
                            if (accessibilityDelegateCompatL instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                                itemDelegate = (RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatL;
                                accessibilityDelegateCompatD = ViewCompat.d(view);
                                if (accessibilityDelegateCompatD != null) {
                                    itemDelegate.j.put(view, accessibilityDelegateCompatD);
                                }
                            }
                            ViewCompat.x(view, accessibilityDelegateCompatL);
                        }
                    } else {
                        i6 = i3;
                    }
                    if (state.g) {
                        viewHolderD.g = i;
                    }
                    i7 = i6;
                }
            }
            layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams2 = (LayoutParams) recyclerView.generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams2);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                layoutParams2 = (LayoutParams) recyclerView.generateLayoutParams(layoutParams);
                view.setLayoutParams(layoutParams2);
            } else {
                layoutParams2 = (LayoutParams) layoutParams;
            }
            layoutParams2.a = viewHolderD;
            r7 = z;
            r7 = z;
            if (i2 != 0) {
                r7 = i6;
            }
            layoutParams2.d = r7;
            return viewHolderD;
        }

        public final void j(ViewHolder viewHolder) {
            if (viewHolder.o) {
                this.b.remove(viewHolder);
            } else {
                this.a.remove(viewHolder);
            }
            viewHolder.n = null;
            viewHolder.o = false;
            viewHolder.j &= -33;
        }

        public final void k() {
            LayoutManager layoutManager = RecyclerView.this.r;
            this.f = this.e + (layoutManager != null ? layoutManager.j : 0);
            ArrayList arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
                e(size);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface RecyclerListener {
        void a();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class RecyclerViewDataObserver extends AdapterDataObserver {
        public RecyclerViewDataObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void a() {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            recyclerView.l0.f = true;
            recyclerView.Y(true);
            if (recyclerView.i.g()) {
                return;
            }
            recyclerView.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void c(int i, int i2, Object obj) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            AdapterHelper adapterHelper = recyclerView.i;
            ArrayList arrayList = adapterHelper.b;
            if (i2 < 1) {
                return;
            }
            arrayList.add(adapterHelper.h(obj, 4, i, i2));
            adapterHelper.f |= 4;
            if (arrayList.size() == 1) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void d(int i, int i2) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            AdapterHelper adapterHelper = recyclerView.i;
            ArrayList arrayList = adapterHelper.b;
            if (i2 < 1) {
                return;
            }
            arrayList.add(adapterHelper.h(null, 1, i, i2));
            adapterHelper.f |= 1;
            if (arrayList.size() == 1) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void e(int i, int i2) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            AdapterHelper adapterHelper = recyclerView.i;
            ArrayList arrayList = adapterHelper.b;
            if (i == i2) {
                return;
            }
            arrayList.add(adapterHelper.h(null, 8, i, i2));
            adapterHelper.f |= 8;
            if (arrayList.size() == 1) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void f(int i, int i2) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            AdapterHelper adapterHelper = recyclerView.i;
            ArrayList arrayList = adapterHelper.b;
            if (i2 < 1) {
                return;
            }
            arrayList.add(adapterHelper.h(null, 2, i, i2));
            adapterHelper.f |= 2;
            if (arrayList.size() == 1) {
                g();
            }
        }

        public final void g() {
            int[] iArr = RecyclerView.C0;
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.x || !recyclerView.w) {
                recyclerView.E = true;
                recyclerView.requestLayout();
            } else {
                Runnable runnable = recyclerView.m;
                WeakHashMap weakHashMap = ViewCompat.a;
                recyclerView.postOnAnimation(runnable);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class SmoothScroller {
        public int a = -1;
        public RecyclerView b;
        public LayoutManager c;
        public boolean d;
        public boolean e;
        public View f;
        public final Action g;
        public boolean h;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Action {
            public int a;
            public int b;
            public int c;
            public int d;
            public Interpolator e;
            public boolean f;
            public int g;

            public final void a(RecyclerView recyclerView) {
                int i = this.d;
                if (i >= 0) {
                    this.d = -1;
                    recyclerView.Q(i);
                    this.f = false;
                    return;
                }
                if (!this.f) {
                    this.g = 0;
                    return;
                }
                Interpolator interpolator = this.e;
                if (interpolator != null && this.c < 1) {
                    j.m("If you provide an interpolator, you must set a positive duration");
                    return;
                }
                int i2 = this.c;
                if (i2 < 1) {
                    j.m("Scroll duration must be a positive number");
                    return;
                }
                recyclerView.i0.b(this.a, this.b, i2, interpolator);
                int i3 = this.g + 1;
                this.g = i3;
                if (i3 > 10) {
                    Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                }
                this.f = false;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public interface ScrollVectorProvider {
            PointF a(int i);
        }

        public SmoothScroller() {
            Action action = new Action();
            action.d = -1;
            action.f = false;
            action.g = 0;
            action.a = 0;
            action.b = 0;
            action.c = Integer.MIN_VALUE;
            action.e = null;
            this.g = action;
        }

        public PointF a(int i) {
            Object obj = this.c;
            if (obj instanceof ScrollVectorProvider) {
                return ((ScrollVectorProvider) obj).a(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + ScrollVectorProvider.class.getCanonicalName());
            return null;
        }

        public final void b(int i, int i2) {
            PointF pointFA;
            RecyclerView recyclerView = this.b;
            if (this.a == -1 || recyclerView == null) {
                f();
            }
            if (this.d && this.f == null && this.c != null && (pointFA = a(this.a)) != null) {
                float f = pointFA.x;
                if (f != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.d0((int) Math.signum(f), (int) Math.signum(pointFA.y), null);
                }
            }
            this.d = false;
            View view = this.f;
            Action action = this.g;
            if (view != null) {
                this.b.getClass();
                ViewHolder viewHolderJ = RecyclerView.J(view);
                if ((viewHolderJ != null ? viewHolderJ.b() : -1) == this.a) {
                    View view2 = this.f;
                    State state = recyclerView.l0;
                    e(view2, action);
                    action.a(recyclerView);
                    f();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f = null;
                }
            }
            if (this.e) {
                State state2 = recyclerView.l0;
                c(i, i2, action);
                boolean z = action.d >= 0;
                action.a(recyclerView);
                if (z && this.e) {
                    this.d = true;
                    recyclerView.i0.a();
                }
            }
        }

        public abstract void c(int i, int i2, Action action);

        public abstract void d();

        public abstract void e(View view, Action action);

        public final void f() {
            if (this.e) {
                this.e = false;
                d();
                this.b.l0.a = -1;
                this.f = null;
                this.a = -1;
                this.d = false;
                LayoutManager layoutManager = this.c;
                if (layoutManager.e == this) {
                    layoutManager.e = null;
                }
                this.c = null;
                this.b = null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class State {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public int l;
        public long m;
        public int n;

        public final void a(int i) {
            if ((this.d & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.d));
        }

        public final int b() {
            return this.g ? this.b - this.c : this.e;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("State{mTargetPosition=");
            sb.append(this.a);
            sb.append(", mData=null, mItemCount=");
            sb.append(this.e);
            sb.append(", mIsMeasuring=");
            sb.append(this.i);
            sb.append(", mPreviousLayoutItemCount=");
            sb.append(this.b);
            sb.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            sb.append(this.c);
            sb.append(", mStructureChanged=");
            sb.append(this.f);
            sb.append(", mInPreLayout=");
            sb.append(this.g);
            sb.append(", mRunSimpleAnimations=");
            sb.append(this.j);
            sb.append(", mRunPredictiveAnimations=");
            return l.q(sb, this.k, '}');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class ViewCacheExtension {
        public abstract View a();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class ViewFlinger implements Runnable {
        public int f;
        public int g;
        public OverScroller h;
        public Interpolator i;
        public boolean j;
        public boolean k;

        public ViewFlinger() {
            Interpolator interpolator = RecyclerView.E0;
            this.i = interpolator;
            this.j = false;
            this.k = false;
            this.h = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        public final void a() {
            if (this.j) {
                this.k = true;
                return;
            }
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = ViewCompat.a;
            recyclerView.postOnAnimation(this);
        }

        public final void b(int i, int i2, int i3, Interpolator interpolator) {
            int iRound;
            RecyclerView recyclerView = RecyclerView.this;
            if (i3 == Integer.MIN_VALUE) {
                int iAbs = Math.abs(i);
                int iAbs2 = Math.abs(i2);
                boolean z = iAbs > iAbs2;
                int iSqrt = (int) Math.sqrt(0.0d);
                int iSqrt2 = (int) Math.sqrt((i2 * i2) + (i * i));
                int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
                int i4 = width / 2;
                float f = width;
                float f2 = i4;
                float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                if (iSqrt > 0) {
                    iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
                } else {
                    if (!z) {
                        iAbs = iAbs2;
                    }
                    iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
                }
                i3 = Math.min(iRound, 2000);
            }
            int i5 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.E0;
            }
            if (this.i != interpolator) {
                this.i = interpolator;
                this.h = new OverScroller(recyclerView.getContext(), interpolator);
            }
            this.g = 0;
            this.f = 0;
            recyclerView.setScrollState(2);
            this.h.startScroll(0, 0, i, i2, i5);
            a();
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            RecyclerView recyclerView = RecyclerView.this;
            int[] iArr = recyclerView.y0;
            if (recyclerView.r == null) {
                recyclerView.removeCallbacks(this);
                this.h.abortAnimation();
                return;
            }
            this.k = false;
            this.j = true;
            recyclerView.m();
            OverScroller overScroller = this.h;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i6 = currX - this.f;
                int i7 = currY - this.g;
                this.f = currX;
                this.g = currY;
                int[] iArr2 = recyclerView.y0;
                iArr2[0] = 0;
                iArr2[1] = 0;
                if (recyclerView.s(i6, i7, 1, iArr2, null)) {
                    i = i6 - iArr[0];
                    i2 = i7 - iArr[1];
                } else {
                    i = i6;
                    i2 = i7;
                }
                if (recyclerView.getOverScrollMode() != 2) {
                    recyclerView.l(i, i2);
                }
                if (recyclerView.q != null) {
                    iArr[0] = 0;
                    iArr[1] = 0;
                    recyclerView.d0(i, i2, iArr);
                    i3 = iArr[0];
                    i4 = iArr[1];
                    i -= i3;
                    i2 -= i4;
                    SmoothScroller smoothScroller = recyclerView.r.e;
                    if (smoothScroller != null && !smoothScroller.d && smoothScroller.e) {
                        int iB = recyclerView.l0.b();
                        if (iB == 0) {
                            smoothScroller.f();
                        } else if (smoothScroller.a >= iB) {
                            smoothScroller.a = iB - 1;
                            smoothScroller.b(i3, i4);
                        } else {
                            smoothScroller.b(i3, i4);
                        }
                    }
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                if (!recyclerView.t.isEmpty()) {
                    recyclerView.invalidate();
                }
                int[] iArr3 = recyclerView.y0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.t(i3, i4, i, i2, null, 1, iArr3);
                int i8 = i - iArr[0];
                int i9 = i2 - iArr[1];
                if (i3 != 0 || i4 != 0) {
                    recyclerView.u(i3, i4);
                }
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i8 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i9 != 0));
                SmoothScroller smoothScroller2 = recyclerView.r.e;
                if ((smoothScroller2 == null || !smoothScroller2.d) && z) {
                    if (recyclerView.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i8 < 0) {
                            i5 = -currVelocity;
                        } else {
                            i5 = i8 > 0 ? currVelocity : 0;
                        }
                        if (i9 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i9 <= 0) {
                            currVelocity = 0;
                        }
                        if (i5 < 0) {
                            recyclerView.w();
                            if (recyclerView.M.isFinished()) {
                                recyclerView.M.onAbsorb(-i5);
                            }
                        } else if (i5 > 0) {
                            recyclerView.x();
                            if (recyclerView.O.isFinished()) {
                                recyclerView.O.onAbsorb(i5);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView.y();
                            if (recyclerView.N.isFinished()) {
                                recyclerView.N.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView.v();
                            if (recyclerView.P.isFinished()) {
                                recyclerView.P.onAbsorb(currVelocity);
                            }
                        }
                        if (i5 != 0 || currVelocity != 0) {
                            WeakHashMap weakHashMap = ViewCompat.a;
                            recyclerView.postInvalidateOnAnimation();
                        }
                    }
                    GapWorker.LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView.k0;
                    int[] iArr4 = layoutPrefetchRegistryImpl.c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    layoutPrefetchRegistryImpl.d = 0;
                } else {
                    a();
                    GapWorker gapWorker = recyclerView.j0;
                    if (gapWorker != null) {
                        gapWorker.a(recyclerView, i3, i4);
                    }
                }
            }
            SmoothScroller smoothScroller3 = recyclerView.r.e;
            if (smoothScroller3 != null && smoothScroller3.d) {
                smoothScroller3.b(0, 0);
            }
            this.j = false;
            if (!this.k) {
                recyclerView.setScrollState(0);
                recyclerView.l0(1);
            } else {
                recyclerView.removeCallbacks(this);
                WeakHashMap weakHashMap2 = ViewCompat.a;
                recyclerView.postOnAnimation(this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class ViewHolder {
        public static final List s = Collections.EMPTY_LIST;
        public final View a;
        public WeakReference b;
        public int j;
        public RecyclerView r;
        public int c = -1;
        public int d = -1;
        public long e = -1;
        public int f = -1;
        public int g = -1;
        public ViewHolder h = null;
        public ViewHolder i = null;
        public ArrayList k = null;
        public List l = null;
        public int m = 0;
        public Recycler n = null;
        public boolean o = false;
        public int p = 0;
        public int q = -1;

        public ViewHolder(View view) {
            if (view != null) {
                this.a = view;
            } else {
                j.x("itemView may not be null");
                throw null;
            }
        }

        public final void a(int i) {
            this.j = i | this.j;
        }

        public final int b() {
            int i = this.g;
            return i == -1 ? this.c : i;
        }

        public final List c() {
            ArrayList arrayList;
            return ((this.j & 1024) != 0 || (arrayList = this.k) == null || arrayList.size() == 0) ? s : this.l;
        }

        public final boolean d() {
            View view = this.a;
            return (view.getParent() == null || view.getParent() == this.r) ? false : true;
        }

        public final boolean e() {
            return (this.j & 1) != 0;
        }

        public final boolean f() {
            return (this.j & 4) != 0;
        }

        public final boolean g() {
            if ((this.j & 16) != 0) {
                return false;
            }
            WeakHashMap weakHashMap = ViewCompat.a;
            return !this.a.hasTransientState();
        }

        public final boolean h() {
            return (this.j & 8) != 0;
        }

        public final boolean i() {
            return this.n != null;
        }

        public final boolean j() {
            return (this.j & 256) != 0;
        }

        public final boolean k() {
            return (this.j & 2) != 0;
        }

        public final void l(int i, boolean z) {
            if (this.d == -1) {
                this.d = this.c;
            }
            if (this.g == -1) {
                this.g = this.c;
            }
            if (z) {
                this.g += i;
            }
            this.c += i;
            View view = this.a;
            if (view.getLayoutParams() != null) {
                ((LayoutParams) view.getLayoutParams()).c = true;
            }
        }

        public final void m() {
            this.j = 0;
            this.c = -1;
            this.d = -1;
            this.e = -1L;
            this.g = -1;
            this.m = 0;
            this.h = null;
            this.i = null;
            ArrayList arrayList = this.k;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.j &= -1025;
            this.p = 0;
            this.q = -1;
            RecyclerView.j(this);
        }

        public final void n(boolean z) {
            int i = this.m;
            int i2 = z ? i - 1 : i + 1;
            this.m = i2;
            if (i2 < 0) {
                this.m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.j |= 16;
            } else if (z && i2 == 0) {
                this.j &= -17;
            }
        }

        public final boolean o() {
            return (this.j & 128) != 0;
        }

        public final boolean p() {
            return (this.j & 32) != 0;
        }

        public final String toString() {
            StringBuilder sbR = l.r(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
            sbR.append(Integer.toHexString(hashCode()));
            sbR.append(" position=");
            sbR.append(this.c);
            sbR.append(" id=");
            sbR.append(this.e);
            sbR.append(", oldPos=");
            sbR.append(this.d);
            sbR.append(", pLpos:");
            sbR.append(this.g);
            StringBuilder sb = new StringBuilder(sbR.toString());
            if (i()) {
                sb.append(" scrap ");
                sb.append(this.o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (f()) {
                sb.append(" invalid");
            }
            if (!e()) {
                sb.append(" unbound");
            }
            if ((this.j & 2) != 0) {
                sb.append(" update");
            }
            if (h()) {
                sb.append(" removed");
            }
            if (o()) {
                sb.append(" ignored");
            }
            if (j()) {
                sb.append(" tmpDetached");
            }
            if (!g()) {
                sb.append(" not recyclable(" + this.m + ")");
            }
            if ((this.j & 512) != 0 || f()) {
                sb.append(" undefined adapter position");
            }
            if (this.a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    static {
        Class cls = Integer.TYPE;
        D0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        E0 = new AnonymousClass3();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        int i2;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i);
        this.f = new RecyclerViewDataObserver();
        this.g = new Recycler();
        this.k = new ViewInfoStore();
        this.m = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.1
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView = RecyclerView.this;
                if (!recyclerView.y || recyclerView.isLayoutRequested()) {
                    return;
                }
                if (!recyclerView.w) {
                    recyclerView.requestLayout();
                } else if (recyclerView.B) {
                    recyclerView.A = true;
                } else {
                    recyclerView.m();
                }
            }
        };
        this.n = new Rect();
        this.o = new Rect();
        this.p = new RectF();
        this.t = new ArrayList();
        this.u = new ArrayList();
        this.z = 0;
        this.H = false;
        this.I = false;
        this.J = 0;
        this.K = 0;
        this.L = new EdgeEffectFactory();
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.a = null;
        defaultItemAnimator.b = new ArrayList();
        defaultItemAnimator.c = 120L;
        defaultItemAnimator.d = 120L;
        defaultItemAnimator.e = 250L;
        defaultItemAnimator.f = 250L;
        defaultItemAnimator.g = true;
        defaultItemAnimator.h = new ArrayList();
        defaultItemAnimator.i = new ArrayList();
        defaultItemAnimator.j = new ArrayList();
        defaultItemAnimator.k = new ArrayList();
        defaultItemAnimator.l = new ArrayList();
        defaultItemAnimator.m = new ArrayList();
        defaultItemAnimator.n = new ArrayList();
        defaultItemAnimator.o = new ArrayList();
        defaultItemAnimator.p = new ArrayList();
        defaultItemAnimator.q = new ArrayList();
        defaultItemAnimator.r = new ArrayList();
        this.Q = defaultItemAnimator;
        this.R = 0;
        this.S = -1;
        this.f0 = Float.MIN_VALUE;
        this.g0 = Float.MIN_VALUE;
        this.h0 = true;
        this.i0 = new ViewFlinger();
        this.k0 = new GapWorker.LayoutPrefetchRegistryImpl();
        State state = new State();
        state.a = -1;
        state.b = 0;
        state.c = 0;
        state.d = 1;
        state.e = 0;
        state.f = false;
        state.g = false;
        state.h = false;
        state.i = false;
        state.j = false;
        state.k = false;
        this.l0 = state;
        this.o0 = false;
        this.p0 = false;
        ItemAnimatorRestoreListener itemAnimatorRestoreListener = new ItemAnimatorRestoreListener();
        this.q0 = itemAnimatorRestoreListener;
        this.r0 = false;
        this.u0 = new int[2];
        this.w0 = new int[2];
        this.x0 = new int[2];
        this.y0 = new int[2];
        this.z0 = new ArrayList();
        this.A0 = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.2
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView = RecyclerView.this;
                ItemAnimator itemAnimator = recyclerView.Q;
                if (itemAnimator != null) {
                    itemAnimator.l();
                }
                recyclerView.r0 = false;
            }
        };
        this.B0 = new AnonymousClass4();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.b0 = viewConfiguration.getScaledTouchSlop();
        this.f0 = ViewConfigurationCompat.a(viewConfiguration);
        this.g0 = ViewConfigurationCompat.b(viewConfiguration);
        this.d0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.e0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.Q.a = itemAnimatorRestoreListener;
        this.i = new AdapterHelper(new AnonymousClass6());
        this.j = new ChildHelper(new AnonymousClass5());
        if (ViewCompat.j(this) == 0) {
            ViewCompat.D(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.F = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new RecyclerViewAccessibilityDelegate(this));
        int[] iArr = androidx.recyclerview.R.styleable.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.l = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                j.x("Trying to set fast scroller without both required drawables.".concat(z()));
                throw null;
            }
            Resources resources = getContext().getResources();
            i2 = 4;
            new FastScroller(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.motorola.motobuds.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.motorola.motobuds.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.motorola.motobuds.R.dimen.fastscroll_margin));
        } else {
            i2 = 4;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(LayoutManager.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(D0);
                        objArr = new Object[i2];
                        objArr[0] = context;
                        objArr[r11] = attributeSet;
                        objArr[2] = Integer.valueOf(i);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((LayoutManager) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    h9.i(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", str, e3);
                    throw null;
                } catch (ClassNotFoundException e4) {
                    h9.i(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", str, e4);
                    throw null;
                } catch (IllegalAccessException e5) {
                    h9.i(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", str, e5);
                    throw null;
                } catch (InstantiationException e6) {
                    h9.i(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e6);
                    throw null;
                } catch (InvocationTargetException e7) {
                    h9.i(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e7);
                    throw null;
                }
            }
        }
        int[] iArr2 = C0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
    }

    public static RecyclerView E(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewE = E(viewGroup.getChildAt(i));
            if (recyclerViewE != null) {
                return recyclerViewE;
            }
        }
        return null;
    }

    public static ViewHolder J(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).a;
    }

    public static void K(Rect rect, View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    private NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.v0 == null) {
            this.v0 = new NestedScrollingChildHelper(this);
        }
        return this.v0;
    }

    public static void j(ViewHolder viewHolder) {
        WeakReference weakReference = viewHolder.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == viewHolder.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            viewHolder.b = null;
        }
    }

    public final void A(State state) {
        if (getScrollState() != 2) {
            state.getClass();
            return;
        }
        OverScroller overScroller = this.i0.h;
        overScroller.getFinalX();
        overScroller.getCurrX();
        state.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View B(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean C(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            OnItemTouchListener onItemTouchListener = (OnItemTouchListener) arrayList.get(i);
            if (onItemTouchListener.d(motionEvent) && action != 3) {
                this.v = onItemTouchListener;
                return true;
            }
        }
        return false;
    }

    public final void D(int[] iArr) {
        ChildHelper childHelper = this.j;
        int iC = childHelper.c();
        if (iC == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iC; i3++) {
            ViewHolder viewHolderJ = J(childHelper.b(i3));
            if (!viewHolderJ.o()) {
                int iB = viewHolderJ.b();
                if (iB < i) {
                    i = iB;
                }
                if (iB > i2) {
                    i2 = iB;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final ViewHolder F(int i) {
        ViewHolder viewHolder = null;
        if (this.H) {
            return null;
        }
        ChildHelper childHelper = this.j;
        int childCount = RecyclerView.this.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ViewHolder viewHolderJ = J(RecyclerView.this.getChildAt(i2));
            if (viewHolderJ != null && !viewHolderJ.h() && G(viewHolderJ) == i) {
                if (!childHelper.c.contains(viewHolderJ.a)) {
                    return viewHolderJ;
                }
                viewHolder = viewHolderJ;
            }
        }
        return viewHolder;
    }

    public final int G(ViewHolder viewHolder) {
        if ((viewHolder.j & 524) == 0 && viewHolder.e()) {
            int i = viewHolder.c;
            ArrayList arrayList = this.i.b;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                AdapterHelper.UpdateOp updateOp = (AdapterHelper.UpdateOp) arrayList.get(i2);
                int i3 = updateOp.a;
                if (i3 != 1) {
                    if (i3 == 2) {
                        int i4 = updateOp.b;
                        if (i4 <= i) {
                            int i5 = updateOp.d;
                            if (i4 + i5 <= i) {
                                i -= i5;
                            }
                        } else {
                            continue;
                        }
                    } else if (i3 == 8) {
                        int i6 = updateOp.b;
                        if (i6 == i) {
                            i = updateOp.d;
                        } else {
                            if (i6 < i) {
                                i--;
                            }
                            if (updateOp.d <= i) {
                                i++;
                            }
                        }
                    }
                } else if (updateOp.b <= i) {
                    i += updateOp.d;
                }
            }
            return i;
        }
        return -1;
    }

    public final long H(ViewHolder viewHolder) {
        return this.q.b ? viewHolder.e : viewHolder.c;
    }

    public final ViewHolder I(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return J(view);
        }
        j.p("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final Rect L(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        boolean z = layoutParams.c;
        Rect rect = layoutParams.b;
        if (!z || (this.l0.g && (layoutParams.a.k() || layoutParams.a.f()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.t;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.n;
            rect2.set(0, 0, 0, 0);
            ((ItemDecoration) arrayList.get(i)).f(rect2, view, this);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.c = false;
        return rect;
    }

    public final boolean M() {
        return getScrollingChildHelper().f(1);
    }

    public final boolean N() {
        return !this.y || this.H || this.i.g();
    }

    public final void O() {
        if (this.t.size() == 0) {
            return;
        }
        LayoutManager layoutManager = this.r;
        if (layoutManager != null) {
            layoutManager.c("Cannot invalidate item decorations during a scroll or layout");
        }
        R();
        requestLayout();
    }

    public final boolean P() {
        return this.J > 0;
    }

    public final void Q(int i) {
        if (this.r == null) {
            return;
        }
        setScrollState(2);
        this.r.t0(i);
        awakenScrollBars();
    }

    public final void R() {
        ChildHelper childHelper = this.j;
        int childCount = RecyclerView.this.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((LayoutParams) RecyclerView.this.getChildAt(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = this.g.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            LayoutParams layoutParams = (LayoutParams) ((ViewHolder) arrayList.get(i2)).a.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.c = true;
            }
        }
    }

    public final void S(int i, int i2, boolean z) {
        int i3 = i + i2;
        ChildHelper childHelper = this.j;
        int childCount = RecyclerView.this.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            ViewHolder viewHolderJ = J(RecyclerView.this.getChildAt(i4));
            if (viewHolderJ != null && !viewHolderJ.o()) {
                int i5 = viewHolderJ.c;
                State state = this.l0;
                if (i5 >= i3) {
                    viewHolderJ.l(-i2, z);
                    state.f = true;
                } else if (i5 >= i) {
                    viewHolderJ.a(8);
                    viewHolderJ.l(-i2, z);
                    viewHolderJ.c = i - 1;
                    state.f = true;
                }
            }
        }
        Recycler recycler = this.g;
        ArrayList arrayList = recycler.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ViewHolder viewHolder = (ViewHolder) arrayList.get(size);
            if (viewHolder != null) {
                int i6 = viewHolder.c;
                if (i6 >= i3) {
                    viewHolder.l(-i2, z);
                } else if (i6 >= i) {
                    viewHolder.a(8);
                    recycler.e(size);
                }
            }
        }
        requestLayout();
    }

    public final void T() {
        this.J++;
    }

    public final void U(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.J - 1;
        this.J = i2;
        if (i2 < 1) {
            this.J = 0;
            if (z) {
                int i3 = this.D;
                this.D = 0;
                if (i3 != 0 && (accessibilityManager = this.F) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.z0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ViewHolder viewHolder = (ViewHolder) arrayList.get(size);
                    if (viewHolder.a.getParent() == this && !viewHolder.o() && (i = viewHolder.q) != -1) {
                        View view = viewHolder.a;
                        WeakHashMap weakHashMap = ViewCompat.a;
                        view.setImportantForAccessibility(i);
                        viewHolder.q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void V(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.S) {
            int i = actionIndex == 0 ? 1 : 0;
            this.S = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.W = x;
            this.U = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.a0 = y;
            this.V = y;
        }
    }

    public final void W() {
        if (this.r0 || !this.w) {
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        postOnAnimation(this.A0);
        this.r0 = true;
    }

    public final void X() {
        boolean z;
        boolean z2 = this.H;
        AdapterHelper adapterHelper = this.i;
        boolean z3 = false;
        if (z2) {
            adapterHelper.k(adapterHelper.b);
            adapterHelper.k(adapterHelper.c);
            adapterHelper.f = 0;
            if (this.I) {
                this.r.c0();
            }
        }
        if (this.Q != null && this.r.F0()) {
            adapterHelper.j();
        } else {
            adapterHelper.c();
        }
        boolean z4 = this.o0 || this.p0;
        boolean z5 = this.y && this.Q != null && ((z = this.H) || z4 || this.r.f) && (!z || this.q.b);
        State state = this.l0;
        state.j = z5;
        if (z5 && z4 && !this.H && this.Q != null && this.r.F0()) {
            z3 = true;
        }
        state.k = z3;
    }

    public final void Y(boolean z) {
        this.I = z | this.I;
        this.H = true;
        ChildHelper childHelper = this.j;
        int childCount = RecyclerView.this.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewHolder viewHolderJ = J(RecyclerView.this.getChildAt(i));
            if (viewHolderJ != null && !viewHolderJ.o()) {
                viewHolderJ.a(6);
            }
        }
        R();
        Recycler recycler = this.g;
        ArrayList arrayList = recycler.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ViewHolder viewHolder = (ViewHolder) arrayList.get(i2);
            if (viewHolder != null) {
                viewHolder.a(6);
                viewHolder.a(1024);
            }
        }
        Adapter adapter = RecyclerView.this.q;
        if (adapter == null || !adapter.b) {
            recycler.d();
        }
    }

    public final void Z(ViewHolder viewHolder, ItemAnimator.ItemHolderInfo itemHolderInfo) {
        viewHolder.j &= -8193;
        boolean z = this.l0.h;
        ViewInfoStore viewInfoStore = this.k;
        if (z && viewHolder.k() && !viewHolder.h() && !viewHolder.o()) {
            viewInfoStore.b.j(H(viewHolder), viewHolder);
        }
        SimpleArrayMap simpleArrayMap = viewInfoStore.a;
        ViewInfoStore.InfoRecord infoRecordA = (ViewInfoStore.InfoRecord) simpleArrayMap.get(viewHolder);
        if (infoRecordA == null) {
            infoRecordA = ViewInfoStore.InfoRecord.a();
            simpleArrayMap.put(viewHolder, infoRecordA);
        }
        infoRecordA.b = itemHolderInfo;
        infoRecordA.a |= 4;
    }

    public final void a0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.n;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.c) {
                Rect rect2 = layoutParams2.b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.r.q0(this, view, this.n, !this.y, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null) {
            layoutManager.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0() {
        VelocityTracker velocityTracker = this.T;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        l0(0);
        EdgeEffect edgeEffect = this.M;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.M.isFinished();
        }
        EdgeEffect edgeEffect2 = this.N;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.N.isFinished();
        }
        EdgeEffect edgeEffect3 = this.O;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.O.isFinished();
        }
        EdgeEffect edgeEffect4 = this.P;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.P.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = ViewCompat.a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fb A[DONT_INVERT, PHI: r7
  0x00fb: PHI (r7v10 boolean) = (r7v8 boolean), (r7v11 boolean) binds: [B:34:0x00e2, B:32:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0105  */
    public final boolean c0(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        m();
        Adapter adapter = this.q;
        int[] iArr = this.y0;
        if (adapter != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            d0(i, i2, iArr);
            i3 = iArr[0];
            i4 = iArr[1];
            i5 = i - i3;
            i6 = i2 - i4;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if (!this.t.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        t(i3, i4, i5, i6, this.w0, 0, iArr);
        int i7 = iArr[0];
        int i8 = i5 - i7;
        int i9 = iArr[1];
        int i10 = i6 - i9;
        boolean z3 = (i7 == 0 && i9 == 0) ? false : true;
        int i11 = this.W;
        int[] iArr2 = this.w0;
        int i12 = iArr2[0];
        this.W = i11 - i12;
        int i13 = this.a0;
        int i14 = iArr2[1];
        this.a0 = i13 - i14;
        int[] iArr3 = this.x0;
        iArr3[0] = iArr3[0] + i12;
        iArr3[1] = iArr3[1] + i14;
        if (getOverScrollMode() != 2) {
            if (motionEvent == null || (motionEvent.getSource() & 8194) == 8194) {
                z = true;
            } else {
                float x = motionEvent.getX();
                float f = i8;
                float y = motionEvent.getY();
                float f2 = i10;
                if (f < 0.0f) {
                    w();
                    z = true;
                    EdgeEffectCompat.a(this.M, (-f) / getWidth(), 1.0f - (y / getHeight()));
                } else {
                    z = true;
                    if (f > 0.0f) {
                        x();
                        EdgeEffectCompat.a(this.O, f / getWidth(), y / getHeight());
                    } else {
                        z2 = false;
                    }
                    if (f2 < 0.0f) {
                        y();
                        EdgeEffectCompat.a(this.N, (-f2) / getHeight(), x / getWidth());
                    } else if (f2 > 0.0f) {
                        v();
                        EdgeEffectCompat.a(this.P, f2 / getHeight(), 1.0f - (x / getWidth()));
                    } else if (z2 || f != 0.0f || f2 != 0.0f) {
                        WeakHashMap weakHashMap = ViewCompat.a;
                        postInvalidateOnAnimation();
                    }
                    z2 = z;
                    if (z2) {
                        WeakHashMap weakHashMap2 = ViewCompat.a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap weakHashMap3 = ViewCompat.a;
                        postInvalidateOnAnimation();
                    }
                }
                z2 = z;
                if (f2 < 0.0f) {
                    y();
                    EdgeEffectCompat.a(this.N, (-f2) / getHeight(), x / getWidth());
                } else if (f2 > 0.0f) {
                    v();
                    EdgeEffectCompat.a(this.P, f2 / getHeight(), 1.0f - (x / getWidth()));
                } else if (z2) {
                    WeakHashMap weakHashMap4 = ViewCompat.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap5 = ViewCompat.a;
                    postInvalidateOnAnimation();
                }
                z2 = z;
                if (z2) {
                    WeakHashMap weakHashMap6 = ViewCompat.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap7 = ViewCompat.a;
                    postInvalidateOnAnimation();
                }
            }
            l(i, i2);
        } else {
            z = true;
        }
        if (i3 != 0 || i4 != 0) {
            u(i3, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (!z3 && i3 == 0 && i4 == 0) {
            return false;
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.r.f((LayoutParams) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null && layoutManager.d()) {
            return this.r.j(this.l0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null && layoutManager.d()) {
            return this.r.k(this.l0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null && layoutManager.d()) {
            return this.r.l(this.l0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null && layoutManager.e()) {
            return this.r.m(this.l0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null && layoutManager.e()) {
            return this.r.n(this.l0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null && layoutManager.e()) {
            return this.r.o(this.l0);
        }
        return 0;
    }

    public final void d0(int i, int i2, int[] iArr) {
        ViewHolder viewHolder;
        i0();
        T();
        Trace.beginSection("RV Scroll");
        State state = this.l0;
        A(state);
        Recycler recycler = this.g;
        int iS0 = i != 0 ? this.r.s0(i, recycler, state) : 0;
        int iU0 = i2 != 0 ? this.r.u0(i2, recycler, state) : 0;
        Trace.endSection();
        ChildHelper childHelper = this.j;
        int iC = childHelper.c();
        for (int i3 = 0; i3 < iC; i3++) {
            View viewB = childHelper.b(i3);
            ViewHolder viewHolderI = I(viewB);
            if (viewHolderI != null && (viewHolder = viewHolderI.i) != null) {
                View view = viewHolder.a;
                int left = viewB.getLeft();
                int top = viewB.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        U(true);
        k0(false);
        if (iArr != null) {
            iArr[0] = iS0;
            iArr[1] = iU0;
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.t;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((ItemDecoration) arrayList.get(i)).h(canvas, this);
        }
        EdgeEffect edgeEffect = this.M;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.l ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.M;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.N;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.l) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.N;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.O;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.l ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.O;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.P;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.l) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.P;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.Q == null || arrayList.size() <= 0 || !this.Q.k()) ? z : true) {
            WeakHashMap weakHashMap = ViewCompat.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e0(int i) {
        SmoothScroller smoothScroller;
        if (this.B) {
            return;
        }
        setScrollState(0);
        ViewFlinger viewFlinger = this.i0;
        RecyclerView.this.removeCallbacks(viewFlinger);
        viewFlinger.h.abortAnimation();
        LayoutManager layoutManager = this.r;
        if (layoutManager != null && (smoothScroller = layoutManager.e) != null) {
            smoothScroller.f();
        }
        LayoutManager layoutManager2 = this.r;
        if (layoutManager2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager2.t0(i);
            awakenScrollBars();
        }
    }

    public final void f(ViewHolder viewHolder) {
        View view = viewHolder.a;
        boolean z = view.getParent() == this;
        this.g.j(I(view));
        boolean zJ = viewHolder.j();
        ChildHelper childHelper = this.j;
        if (zJ) {
            childHelper.a(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (z) {
            int iIndexOfChild = RecyclerView.this.indexOfChild(view);
            if (iIndexOfChild < 0) {
                y5.p(view, "view is not a child, cannot hide ");
                return;
            }
            childHelper.b.h(iIndexOfChild);
            childHelper.c.add(view);
            AnonymousClass5 anonymousClass5 = childHelper.a;
            ViewHolder viewHolderJ = J(view);
            if (viewHolderJ != null) {
                View view2 = viewHolderJ.a;
                RecyclerView recyclerView = RecyclerView.this;
                int i = viewHolderJ.q;
                if (i != -1) {
                    viewHolderJ.p = i;
                } else {
                    WeakHashMap weakHashMap = ViewCompat.a;
                    viewHolderJ.p = view2.getImportantForAccessibility();
                }
                if (recyclerView.P()) {
                    viewHolderJ.q = 4;
                    recyclerView.z0.add(viewHolderJ);
                    return;
                } else {
                    WeakHashMap weakHashMap2 = ViewCompat.a;
                    view2.setImportantForAccessibility(4);
                    return;
                }
            }
            return;
        }
        RecyclerView recyclerView2 = RecyclerView.this;
        int childCount = recyclerView2.getChildCount();
        childHelper.b.e(childCount, true);
        childHelper.c.add(view);
        ViewHolder viewHolderJ2 = J(view);
        if (viewHolderJ2 != null) {
            View view3 = viewHolderJ2.a;
            int i2 = viewHolderJ2.q;
            if (i2 != -1) {
                viewHolderJ2.p = i2;
            } else {
                WeakHashMap weakHashMap3 = ViewCompat.a;
                viewHolderJ2.p = view3.getImportantForAccessibility();
            }
            if (recyclerView2.P()) {
                viewHolderJ2.q = 4;
                recyclerView2.z0.add(viewHolderJ2);
            } else {
                WeakHashMap weakHashMap4 = ViewCompat.a;
                view3.setImportantForAccessibility(4);
            }
        }
        recyclerView2.addView(view, childCount);
        ViewHolder viewHolderJ3 = J(view);
        Adapter adapter = recyclerView2.q;
        if (adapter != null && viewHolderJ3 != null) {
            adapter.r(viewHolderJ3);
        }
        ArrayList arrayList = recyclerView2.G;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((OnChildAttachStateChangeListener) recyclerView2.G.get(size)).c(view);
            }
        }
    }

    public final void f0(Adapter adapter, boolean z) {
        Adapter adapter2 = this.q;
        RecyclerViewDataObserver recyclerViewDataObserver = this.f;
        if (adapter2 != null) {
            adapter2.v(recyclerViewDataObserver);
            this.q.p(this);
        }
        ItemAnimator itemAnimator = this.Q;
        if (itemAnimator != null) {
            itemAnimator.j();
        }
        LayoutManager layoutManager = this.r;
        Recycler recycler = this.g;
        if (layoutManager != null) {
            layoutManager.m0(recycler);
            this.r.n0(recycler);
        }
        recycler.a.clear();
        recycler.d();
        AdapterHelper adapterHelper = this.i;
        adapterHelper.k(adapterHelper.b);
        adapterHelper.k(adapterHelper.c);
        adapterHelper.f = 0;
        Adapter adapter3 = this.q;
        this.q = adapter;
        if (adapter != null) {
            adapter.t(recyclerViewDataObserver);
            adapter.m(this);
        }
        Adapter adapter4 = this.q;
        recycler.a.clear();
        recycler.d();
        RecycledViewPool recycledViewPoolC = recycler.c();
        if (adapter3 != null) {
            recycledViewPoolC.b--;
        }
        if (!z && recycledViewPoolC.b == 0) {
            SparseArray sparseArray = recycledViewPoolC.a;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((RecycledViewPool.ScrapData) sparseArray.valueAt(i)).a.clear();
            }
        }
        if (adapter4 != null) {
            recycledViewPoolC.b++;
        } else {
            recycledViewPoolC.getClass();
        }
        this.l0.f = true;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0161  */
    /* JADX WARN: Code duplicated, block: B:136:0x0198 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x0199  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        View viewW;
        int i2;
        byte b;
        boolean z;
        this.r.getClass();
        boolean z2 = true;
        boolean z3 = (this.q == null || this.r == null || P() || this.B) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        State state = this.l0;
        Recycler recycler = this.g;
        if (z3 && (i == 2 || i == 1)) {
            if (this.r.e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? 130 : 33) == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z && this.r.d()) {
                z = focusFinder.findNextFocus(this, view, (this.r.G() == 1) ^ (i == 2) ? 66 : 17) == null;
            }
            if (z) {
                m();
                if (B(view) != null) {
                    i0();
                    this.r.W(view, i, recycler, state);
                    k0(false);
                }
                return null;
            }
            viewW = focusFinder.findNextFocus(this, view, i);
            if (viewW == null) {
            }
            if (viewW != null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (z2) {
                return viewW;
            }
            return super.focusSearch(view, i);
        }
        View viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
        if (viewFindNextFocus == null && z3) {
            m();
            if (B(view) != null) {
                i0();
                viewW = this.r.W(view, i, recycler, state);
                k0(false);
            }
            return null;
        }
        viewW = viewFindNextFocus;
        if (viewW == null && !viewW.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i);
            }
            a0(viewW, null);
            return view;
        }
        if (viewW != null || viewW == this) {
            z2 = false;
        } else if (B(viewW) == null) {
            z2 = false;
        } else if (view != null && B(view) != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.n;
            rect.set(0, 0, width, height);
            int width2 = viewW.getWidth();
            int height2 = viewW.getHeight();
            Rect rect2 = this.o;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewW, rect2);
            int i3 = this.r.G() == 1 ? -1 : 1;
            int i4 = rect.left;
            int i5 = rect2.left;
            if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
                i2 = 1;
            } else {
                int i6 = rect.right;
                int i7 = rect2.right;
                i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
            }
            int i8 = rect.top;
            int i9 = rect2.top;
            if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
                b = 1;
            } else {
                int i10 = rect.bottom;
                int i11 = rect2.bottom;
                b = ((i10 > i11 || i8 >= i11) && i8 > i9) ? (byte) -1 : (byte) 0;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 17) {
                        if (i != 33) {
                            if (i != 66) {
                                if (i != 130) {
                                    throw new IllegalArgumentException("Invalid direction: " + i + z());
                                }
                                if (b <= 0) {
                                    z2 = false;
                                }
                            } else if (i2 <= 0) {
                                z2 = false;
                            }
                        } else if (b >= 0) {
                            z2 = false;
                        }
                    } else if (i2 >= 0) {
                        z2 = false;
                    }
                } else if (b <= 0 && (b != 0 || i2 * i3 < 0)) {
                    z2 = false;
                }
            } else if (b >= 0 && (b != 0 || i2 * i3 > 0)) {
                z2 = false;
            }
        }
        if (z2) {
            return viewW;
        }
        return super.focusSearch(view, i);
    }

    public final void g(ItemDecoration itemDecoration) {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null) {
            layoutManager.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.t;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(itemDecoration);
        R();
        requestLayout();
    }

    public final void g0(int i, int i2, boolean z) {
        LayoutManager layoutManager = this.r;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.B) {
            return;
        }
        if (!layoutManager.d()) {
            i = 0;
        }
        if (!this.r.e()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            j0(i3, 1);
        }
        this.i0.b(i, i2, Integer.MIN_VALUE, null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null) {
            return layoutManager.r();
        }
        j.m("RecyclerView has no LayoutManager".concat(z()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null) {
            return layoutManager.s(getContext(), attributeSet);
        }
        j.m("RecyclerView has no LayoutManager".concat(z()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    @Nullable
    public Adapter getAdapter() {
        return this.q;
    }

    @Override // android.view.View
    public int getBaseline() {
        LayoutManager layoutManager = this.r;
        if (layoutManager == null) {
            return super.getBaseline();
        }
        layoutManager.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        ChildDrawingOrderCallback childDrawingOrderCallback = this.t0;
        if (childDrawingOrderCallback == null) {
            return super.getChildDrawingOrder(i, i2);
        }
        childDrawingOrderCallback.a();
        throw null;
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.l;
    }

    @Nullable
    public RecyclerViewAccessibilityDelegate getCompatAccessibilityDelegate() {
        return this.s0;
    }

    @NonNull
    public EdgeEffectFactory getEdgeEffectFactory() {
        return this.L;
    }

    @Nullable
    public ItemAnimator getItemAnimator() {
        return this.Q;
    }

    public int getItemDecorationCount() {
        return this.t.size();
    }

    @Nullable
    public LayoutManager getLayoutManager() {
        return this.r;
    }

    public int getMaxFlingVelocity() {
        return this.e0;
    }

    public int getMinFlingVelocity() {
        return this.d0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    @Nullable
    public OnFlingListener getOnFlingListener() {
        return this.c0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.h0;
    }

    @NonNull
    public RecycledViewPool getRecycledViewPool() {
        return this.g.c();
    }

    public int getScrollState() {
        return this.R;
    }

    public final void h(OnScrollListener onScrollListener) {
        if (this.n0 == null) {
            this.n0 = new ArrayList();
        }
        this.n0.add(onScrollListener);
    }

    public final void h0(int i) {
        if (this.B) {
            return;
        }
        LayoutManager layoutManager = this.r;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager.D0(i, this);
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(String str) {
        if (!P()) {
            if (this.K > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(z()));
            }
        } else if (str == null) {
            j.m("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(z()));
        } else {
            j.m(str);
        }
    }

    public final void i0() {
        int i = this.z + 1;
        this.z = i;
        if (i != 1 || this.B) {
            return;
        }
        this.A = false;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.w;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.B;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j0(int i, int i2) {
        getScrollingChildHelper().h(i, i2);
    }

    public final void k() {
        ChildHelper childHelper = this.j;
        int childCount = RecyclerView.this.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewHolder viewHolderJ = J(RecyclerView.this.getChildAt(i));
            if (!viewHolderJ.o()) {
                viewHolderJ.d = -1;
                viewHolderJ.g = -1;
            }
        }
        Recycler recycler = this.g;
        ArrayList arrayList = recycler.a;
        ArrayList arrayList2 = recycler.c;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            ViewHolder viewHolder = (ViewHolder) arrayList2.get(i2);
            viewHolder.d = -1;
            viewHolder.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ViewHolder viewHolder2 = (ViewHolder) arrayList.get(i3);
            viewHolder2.d = -1;
            viewHolder2.g = -1;
        }
        ArrayList arrayList3 = recycler.b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ViewHolder viewHolder3 = (ViewHolder) recycler.b.get(i4);
                viewHolder3.d = -1;
                viewHolder3.g = -1;
            }
        }
    }

    public final void k0(boolean z) {
        if (this.z < 1) {
            this.z = 1;
        }
        if (!z && !this.B) {
            this.A = false;
        }
        if (this.z == 1) {
            if (z && this.A && !this.B && this.r != null && this.q != null) {
                p();
            }
            if (!this.B) {
                this.A = false;
            }
        }
        this.z--;
    }

    public final void l(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.M;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.M.onRelease();
            zIsFinished = this.M.isFinished();
        }
        EdgeEffect edgeEffect2 = this.O;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.O.onRelease();
            zIsFinished |= this.O.isFinished();
        }
        EdgeEffect edgeEffect3 = this.N;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.N.onRelease();
            zIsFinished |= this.N.isFinished();
        }
        EdgeEffect edgeEffect4 = this.P;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.P.onRelease();
            zIsFinished |= this.P.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = ViewCompat.a;
            postInvalidateOnAnimation();
        }
    }

    public final void l0(int i) {
        getScrollingChildHelper().i(i);
    }

    public final void m() {
        if (!this.y || this.H) {
            Trace.beginSection("RV FullInvalidate");
            p();
            Trace.endSection();
            return;
        }
        AdapterHelper adapterHelper = this.i;
        if (adapterHelper.g()) {
            int i = adapterHelper.f;
            if ((i & 4) == 0 || (i & 11) != 0) {
                if (adapterHelper.g()) {
                    Trace.beginSection("RV FullInvalidate");
                    p();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            i0();
            T();
            adapterHelper.j();
            if (!this.A) {
                ChildHelper childHelper = this.j;
                int iC = childHelper.c();
                for (int i2 = 0; i2 < iC; i2++) {
                    ViewHolder viewHolderJ = J(childHelper.b(i2));
                    if (viewHolderJ != null && !viewHolderJ.o() && viewHolderJ.k()) {
                        p();
                    }
                }
                adapterHelper.b();
            }
            k0(true);
            U(true);
            Trace.endSection();
        }
    }

    public final void n(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = ViewCompat.a;
        setMeasuredDimension(LayoutManager.g(i, paddingRight, getMinimumWidth()), LayoutManager.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void o(View view) {
        J(view);
        ArrayList arrayList = this.G;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((OnChildAttachStateChangeListener) this.G.get(size)).b(view);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.J = 0;
        this.w = true;
        this.y = this.y && !isLayoutRequested();
        LayoutManager layoutManager = this.r;
        if (layoutManager != null) {
            layoutManager.g = true;
            layoutManager.U(this);
        }
        this.r0 = false;
        ThreadLocal threadLocal = GapWorker.j;
        GapWorker gapWorker = (GapWorker) threadLocal.get();
        this.j0 = gapWorker;
        if (gapWorker == null) {
            GapWorker gapWorker2 = new GapWorker();
            gapWorker2.f = new ArrayList();
            gapWorker2.i = new ArrayList();
            this.j0 = gapWorker2;
            WeakHashMap weakHashMap = ViewCompat.a;
            Display display = getDisplay();
            if (isInEditMode() || display == null) {
                refreshRate = 60.0f;
            } else {
                refreshRate = display.getRefreshRate();
                if (refreshRate < 30.0f) {
                    refreshRate = 60.0f;
                }
            }
            GapWorker gapWorker3 = this.j0;
            gapWorker3.h = (long) (1.0E9f / refreshRate);
            threadLocal.set(gapWorker3);
        }
        this.j0.f.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        SmoothScroller smoothScroller;
        super.onDetachedFromWindow();
        ItemAnimator itemAnimator = this.Q;
        if (itemAnimator != null) {
            itemAnimator.j();
        }
        setScrollState(0);
        ViewFlinger viewFlinger = this.i0;
        RecyclerView.this.removeCallbacks(viewFlinger);
        viewFlinger.h.abortAnimation();
        LayoutManager layoutManager = this.r;
        if (layoutManager != null && (smoothScroller = layoutManager.e) != null) {
            smoothScroller.f();
        }
        this.w = false;
        LayoutManager layoutManager2 = this.r;
        if (layoutManager2 != null) {
            layoutManager2.g = false;
            layoutManager2.V(this);
        }
        this.z0.clear();
        removeCallbacks(this.A0);
        this.k.getClass();
        while (ViewInfoStore.InfoRecord.d.a() != null) {
        }
        GapWorker gapWorker = this.j0;
        if (gapWorker != null) {
            gapWorker.f.remove(this);
            this.j0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.t;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ItemDecoration) arrayList.get(i)).g(canvas, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.r != null && !this.B && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.r.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.r.d() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.r.e()) {
                    f = -axisValue2;
                } else if (this.r.d()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                c0((int) (axisValue * this.f0), (int) (f * this.g0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.B) {
            this.v = null;
            if (C(motionEvent)) {
                b0();
                setScrollState(0);
                return true;
            }
            LayoutManager layoutManager = this.r;
            if (layoutManager != null) {
                boolean zD = layoutManager.d();
                boolean zE = this.r.e();
                if (this.T == null) {
                    this.T = VelocityTracker.obtain();
                }
                this.T.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.C) {
                        this.C = false;
                    }
                    this.S = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.W = x;
                    this.U = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.a0 = y;
                    this.V = y;
                    if (this.R == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        l0(1);
                    }
                    int[] iArr = this.x0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = zD;
                    if (zE) {
                        i = (zD ? 1 : 0) | 2;
                    }
                    j0(i, 0);
                } else if (actionMasked == 1) {
                    this.T.clear();
                    l0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.S);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.S + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.R != 1) {
                        int i2 = x2 - this.U;
                        int i3 = y2 - this.V;
                        if (!zD || Math.abs(i2) <= this.b0) {
                            z = false;
                        } else {
                            this.W = x2;
                            z = true;
                        }
                        if (zE && Math.abs(i3) > this.b0) {
                            this.a0 = y2;
                            z = true;
                        }
                        if (z) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    b0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.S = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.W = x3;
                    this.U = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.a0 = y3;
                    this.V = y3;
                } else if (actionMasked == 6) {
                    V(motionEvent);
                }
                if (this.R == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("RV OnLayout");
        p();
        Trace.endSection();
        this.y = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        LayoutManager layoutManager = this.r;
        if (layoutManager == null) {
            n(i, i2);
            return;
        }
        boolean zP = layoutManager.P();
        State state = this.l0;
        if (zP) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.r.b.n(i, i2);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.q == null) {
                return;
            }
            if (state.d == 1) {
                q();
            }
            this.r.w0(i, i2);
            state.i = true;
            r();
            this.r.y0(i, i2);
            if (this.r.B0()) {
                this.r.w0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                state.i = true;
                r();
                this.r.y0(i, i2);
                return;
            }
            return;
        }
        if (this.x) {
            this.r.b.n(i, i2);
            return;
        }
        if (this.E) {
            i0();
            T();
            X();
            U(true);
            if (state.k) {
                state.g = true;
            } else {
                this.i.c();
                state.g = false;
            }
            this.E = false;
            k0(false);
        } else if (state.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        Adapter adapter = this.q;
        if (adapter != null) {
            state.e = adapter.e();
        } else {
            state.e = 0;
        }
        i0();
        this.r.b.n(i, i2);
        k0(false);
        state.g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (P()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.h = savedState;
        super.onRestoreInstanceState(savedState.f);
        LayoutManager layoutManager = this.r;
        if (layoutManager == null || (parcelable2 = this.h.h) == null) {
            return;
        }
        layoutManager.i0(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.h;
        if (savedState2 != null) {
            savedState.h = savedState2.h;
            return savedState;
        }
        LayoutManager layoutManager = this.r;
        if (layoutManager != null) {
            savedState.h = layoutManager.j0();
            return savedState;
        }
        savedState.h = null;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.P = null;
        this.N = null;
        this.O = null;
        this.M = null;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00fb A[PHI: r1
  0x00fb: PHI (r1v49 int) = (r1v34 int), (r1v53 int) binds: [B:50:0x00e6, B:55:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v7, types: [boolean] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zC;
        boolean z;
        if (!this.B && !this.C) {
            OnItemTouchListener onItemTouchListener = this.v;
            if (onItemTouchListener == null) {
                zC = motionEvent.getAction() == 0 ? false : C(motionEvent);
            } else {
                onItemTouchListener.a(motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.v = null;
                }
                zC = true;
            }
            if (zC) {
                b0();
                setScrollState(0);
                return true;
            }
            LayoutManager layoutManager = this.r;
            if (layoutManager != null) {
                boolean zD = layoutManager.d();
                boolean zE = this.r.e();
                if (this.T == null) {
                    this.T = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.x0;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.T.addMovement(motionEventObtain);
                        VelocityTracker velocityTracker = this.T;
                        int i = this.e0;
                        velocityTracker.computeCurrentVelocity(1000, i);
                        float f = zD ? -this.T.getXVelocity(this.S) : 0.0f;
                        float f2 = zE ? -this.T.getYVelocity(this.S) : 0.0f;
                        if (f == 0.0f && f2 == 0.0f) {
                            setScrollState(0);
                        } else {
                            int i2 = (int) f;
                            int i3 = (int) f2;
                            LayoutManager layoutManager2 = this.r;
                            if (layoutManager2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.B) {
                                int iD = layoutManager2.d();
                                boolean zE2 = this.r.e();
                                int i4 = this.d0;
                                if (iD == 0 || Math.abs(i2) < i4) {
                                    i2 = 0;
                                }
                                if (!zE2 || Math.abs(i3) < i4) {
                                    i3 = 0;
                                }
                                if (i2 != 0 || i3 != 0) {
                                    float f3 = i2;
                                    float f4 = i3;
                                    if (!dispatchNestedPreFling(f3, f4)) {
                                        boolean z2 = iD != 0 || zE2;
                                        dispatchNestedFling(f3, f4, z2);
                                        OnFlingListener onFlingListener = this.c0;
                                        if (onFlingListener == null || !onFlingListener.a(i2, i3)) {
                                            if (z2) {
                                                if (zE2) {
                                                    iD = (iD == true ? 1 : 0) | 2;
                                                }
                                                j0(iD, 1);
                                                int i5 = -i;
                                                int iMax = Math.max(i5, Math.min(i2, i));
                                                int iMax2 = Math.max(i5, Math.min(i3, i));
                                                ViewFlinger viewFlinger = this.i0;
                                                RecyclerView recyclerView = RecyclerView.this;
                                                recyclerView.setScrollState(2);
                                                viewFlinger.g = 0;
                                                viewFlinger.f = 0;
                                                Interpolator interpolator = viewFlinger.i;
                                                Interpolator interpolator2 = E0;
                                                if (interpolator != interpolator2) {
                                                    viewFlinger.i = interpolator2;
                                                    viewFlinger.h = new OverScroller(recyclerView.getContext(), interpolator2);
                                                }
                                                viewFlinger.h.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                viewFlinger.a();
                                            }
                                        }
                                    }
                                }
                            }
                            setScrollState(0);
                        }
                        b0();
                    } else if (actionMasked == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.S);
                        if (iFindPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.S + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        int iMax3 = this.W - x;
                        int iMax4 = this.a0 - y;
                        if (this.R != 1) {
                            if (zD) {
                                int i6 = this.b0;
                                iMax3 = iMax3 > 0 ? Math.max(0, iMax3 - i6) : Math.min(0, iMax3 + i6);
                                if (iMax3 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            if (zE) {
                                int i7 = this.b0;
                                iMax4 = iMax4 > 0 ? Math.max(0, iMax4 - i7) : Math.min(0, iMax4 + i7);
                                if (iMax4 != 0) {
                                    z = true;
                                }
                            }
                            if (z) {
                                setScrollState(1);
                            }
                        }
                        int i8 = iMax3;
                        int i9 = iMax4;
                        if (this.R == 1) {
                            int[] iArr2 = this.y0;
                            iArr2[0] = 0;
                            iArr2[1] = 0;
                            boolean zS = s(zD ? i8 : 0, zE ? i9 : 0, 0, iArr2, this.w0);
                            int[] iArr3 = this.w0;
                            if (zS) {
                                i8 -= iArr2[0];
                                i9 -= iArr2[1];
                                iArr[0] = iArr[0] + iArr3[0];
                                iArr[1] = iArr[1] + iArr3[1];
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            int i10 = i9;
                            this.W = x - iArr3[0];
                            this.a0 = y - iArr3[1];
                            if (c0(zD ? i8 : 0, zE ? i10 : 0, motionEvent)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            GapWorker gapWorker = this.j0;
                            if (gapWorker != null && (i8 != 0 || i10 != 0)) {
                                gapWorker.a(this, i8, i10);
                            }
                        }
                    } else if (actionMasked == 3) {
                        b0();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.S = motionEvent.getPointerId(actionIndex);
                        int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.W = x2;
                        this.U = x2;
                        int y2 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.a0 = y2;
                        this.V = y2;
                    } else if (actionMasked == 6) {
                        V(motionEvent);
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                this.S = motionEvent.getPointerId(0);
                int x3 = (int) (motionEvent.getX() + 0.5f);
                this.W = x3;
                this.U = x3;
                int y3 = (int) (motionEvent.getY() + 0.5f);
                this.a0 = y3;
                this.V = y3;
                int i11 = zD;
                if (zE) {
                    i11 = (zD ? 1 : 0) | 2;
                }
                j0(i11, 0);
                this.T.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:153:0x032a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0370  */
    /* JADX WARN: Code duplicated, block: B:174:0x0373  */
    /* JADX WARN: Code duplicated, block: B:180:0x0386  */
    /* JADX WARN: Code duplicated, block: B:182:0x038c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0391  */
    /* JADX WARN: Code duplicated, block: B:188:0x0399  */
    /* JADX WARN: Code duplicated, block: B:191:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:194:0x03a9 A[LOOP:4: B:187:0x0397->B:194:0x03a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:197:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:200:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:203:0x03c6 A[LOOP:5: B:196:0x03b4->B:203:0x03c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:206:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:237:0x03ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x03ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0384 A[SYNTHETIC] */
    public final void p() {
        boolean z;
        long j;
        ViewHolder viewHolder;
        View view;
        int i;
        int iB;
        int i2;
        int iMin;
        ViewHolder viewHolderF;
        View view2;
        ViewHolder viewHolderF2;
        int i3;
        View viewFindViewById;
        boolean z2;
        int i4;
        boolean z3;
        if (this.q == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.r == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        State state = this.l0;
        boolean z4 = false;
        state.i = false;
        boolean z5 = true;
        if (state.d == 1) {
            q();
            this.r.v0(this);
            r();
        } else {
            AdapterHelper adapterHelper = this.i;
            if ((adapterHelper.c.isEmpty() || adapterHelper.b.isEmpty()) && this.r.n == getWidth() && this.r.o == getHeight()) {
                this.r.v0(this);
            } else {
                this.r.v0(this);
                r();
            }
        }
        state.a(4);
        i0();
        T();
        state.d = 1;
        boolean z6 = state.j;
        ChildHelper childHelper = this.j;
        Recycler recycler = this.g;
        ViewInfoStore viewInfoStore = this.k;
        if (z6) {
            int iC = childHelper.c() - 1;
            while (iC >= 0) {
                ViewHolder viewHolderJ = J(childHelper.b(iC));
                if (viewHolderJ.o()) {
                    z3 = z5;
                } else {
                    long jH = H(viewHolderJ);
                    this.Q.getClass();
                    ItemAnimator.ItemHolderInfo itemHolderInfo = new ItemAnimator.ItemHolderInfo();
                    itemHolderInfo.a(viewHolderJ);
                    LongSparseArray longSparseArray = viewInfoStore.b;
                    z3 = z5;
                    SimpleArrayMap simpleArrayMap = viewInfoStore.a;
                    ViewHolder viewHolder2 = (ViewHolder) longSparseArray.c(jH);
                    if (viewHolder2 == null || viewHolder2.o()) {
                        viewInfoStore.a(viewHolderJ, itemHolderInfo);
                    } else {
                        ViewInfoStore.InfoRecord infoRecord = (ViewInfoStore.InfoRecord) simpleArrayMap.get(viewHolder2);
                        boolean z7 = (infoRecord == null || (infoRecord.a & 1) == 0) ? z4 : z3;
                        ViewInfoStore.InfoRecord infoRecord2 = (ViewInfoStore.InfoRecord) simpleArrayMap.get(viewHolderJ);
                        boolean z8 = (infoRecord2 == null || (infoRecord2.a & 1) == 0) ? z4 : z3;
                        if (z7 && viewHolder2 == viewHolderJ) {
                            viewInfoStore.a(viewHolderJ, itemHolderInfo);
                        } else {
                            ItemAnimator.ItemHolderInfo itemHolderInfoB = viewInfoStore.b(viewHolder2, 4);
                            viewInfoStore.a(viewHolderJ, itemHolderInfo);
                            ItemAnimator.ItemHolderInfo itemHolderInfoB2 = viewInfoStore.b(viewHolderJ, 8);
                            if (itemHolderInfoB == null) {
                                int iC2 = childHelper.c();
                                for (int i5 = 0; i5 < iC2; i5++) {
                                    ViewHolder viewHolderJ2 = J(childHelper.b(i5));
                                    if (viewHolderJ2 != viewHolderJ && H(viewHolderJ2) == jH) {
                                        Adapter adapter = this.q;
                                        if (adapter == null || !adapter.b) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(viewHolderJ2);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(viewHolderJ);
                                            y5.i(z(), sb);
                                            return;
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(viewHolderJ2);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(viewHolderJ);
                                        y5.i(z(), sb2);
                                        return;
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + viewHolder2 + " cannot be found but it is necessary for " + viewHolderJ + z());
                            } else {
                                viewHolder2.n(false);
                                if (z7) {
                                    f(viewHolder2);
                                }
                                if (viewHolder2 != viewHolderJ) {
                                    if (z8) {
                                        f(viewHolderJ);
                                    }
                                    viewHolder2.h = viewHolderJ;
                                    f(viewHolder2);
                                    recycler.j(viewHolder2);
                                    viewHolderJ.n(false);
                                    viewHolderJ.i = viewHolder2;
                                }
                                if (this.Q.b(viewHolder2, viewHolderJ, itemHolderInfoB, itemHolderInfoB2)) {
                                    W();
                                }
                            }
                        }
                    }
                }
                iC--;
                z5 = z3;
                z4 = false;
            }
            z = z5;
            SimpleArrayMap simpleArrayMap2 = viewInfoStore.a;
            for (int i6 = simpleArrayMap2.h - 1; i6 >= 0; i6--) {
                ViewHolder viewHolder3 = (ViewHolder) simpleArrayMap2.f(i6);
                ViewInfoStore.InfoRecord infoRecord3 = (ViewInfoStore.InfoRecord) simpleArrayMap2.g(i6);
                int i7 = infoRecord3.a;
                int i8 = i7 & 3;
                AnonymousClass4 anonymousClass4 = this.B0;
                if (i8 == 3) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.r.o0(viewHolder3.a, recyclerView.g);
                } else if ((i7 & 1) != 0) {
                    ItemAnimator.ItemHolderInfo itemHolderInfo2 = infoRecord3.b;
                    if (itemHolderInfo2 == null) {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        recyclerView2.r.o0(viewHolder3.a, recyclerView2.g);
                    } else {
                        ItemAnimator.ItemHolderInfo itemHolderInfo3 = infoRecord3.c;
                        RecyclerView recyclerView3 = RecyclerView.this;
                        recyclerView3.g.j(viewHolder3);
                        recyclerView3.f(viewHolder3);
                        viewHolder3.n(false);
                        if (recyclerView3.Q.c(viewHolder3, itemHolderInfo2, itemHolderInfo3)) {
                            recyclerView3.W();
                        }
                    }
                } else if ((i7 & 14) == 14) {
                    ItemAnimator.ItemHolderInfo itemHolderInfo4 = infoRecord3.b;
                    ItemAnimator.ItemHolderInfo itemHolderInfo5 = infoRecord3.c;
                    RecyclerView recyclerView4 = RecyclerView.this;
                    viewHolder3.n(false);
                    if (recyclerView4.Q.a(viewHolder3, itemHolderInfo4, itemHolderInfo5)) {
                        recyclerView4.W();
                    }
                } else if ((i7 & 12) == 12) {
                    ItemAnimator.ItemHolderInfo itemHolderInfo6 = infoRecord3.b;
                    ItemAnimator.ItemHolderInfo itemHolderInfo7 = infoRecord3.c;
                    anonymousClass4.getClass();
                    viewHolder3.n(false);
                    RecyclerView recyclerView5 = RecyclerView.this;
                    boolean z9 = recyclerView5.H;
                    ItemAnimator itemAnimator = recyclerView5.Q;
                    if (z9) {
                        if (itemAnimator.b(viewHolder3, viewHolder3, itemHolderInfo6, itemHolderInfo7)) {
                            recyclerView5.W();
                        }
                    } else if (itemAnimator.d(viewHolder3, itemHolderInfo6, itemHolderInfo7)) {
                        recyclerView5.W();
                    }
                } else if ((i7 & 4) != 0) {
                    ItemAnimator.ItemHolderInfo itemHolderInfo8 = infoRecord3.b;
                    RecyclerView recyclerView6 = RecyclerView.this;
                    recyclerView6.g.j(viewHolder3);
                    recyclerView6.f(viewHolder3);
                    viewHolder3.n(false);
                    if (recyclerView6.Q.c(viewHolder3, itemHolderInfo8, null)) {
                        recyclerView6.W();
                    }
                } else {
                    if ((i7 & 8) != 0) {
                        ItemAnimator.ItemHolderInfo itemHolderInfo9 = infoRecord3.b;
                        ItemAnimator.ItemHolderInfo itemHolderInfo10 = infoRecord3.c;
                        RecyclerView recyclerView7 = RecyclerView.this;
                        i4 = 0;
                        viewHolder3.n(false);
                        if (recyclerView7.Q.a(viewHolder3, itemHolderInfo9, itemHolderInfo10)) {
                            recyclerView7.W();
                        }
                    }
                    infoRecord3.a = i4;
                    infoRecord3.b = null;
                    infoRecord3.c = null;
                    ViewInfoStore.InfoRecord.d.b(infoRecord3);
                }
                i4 = 0;
                infoRecord3.a = i4;
                infoRecord3.b = null;
                infoRecord3.c = null;
                ViewInfoStore.InfoRecord.d.b(infoRecord3);
            }
        } else {
            z = true;
        }
        this.r.n0(recycler);
        state.b = state.e;
        this.H = false;
        this.I = false;
        state.j = false;
        state.k = false;
        this.r.f = false;
        ArrayList arrayList = recycler.b;
        if (arrayList != null) {
            arrayList.clear();
        }
        LayoutManager layoutManager = this.r;
        if (layoutManager.k) {
            layoutManager.j = 0;
            layoutManager.k = false;
            recycler.k();
        }
        this.r.h0(state);
        boolean z10 = z;
        U(z10);
        k0(false);
        viewInfoStore.a.clear();
        viewInfoStore.b.a();
        int[] iArr = this.u0;
        int i9 = iArr[0];
        int i10 = iArr[z10 ? 1 : 0];
        D(iArr);
        if (iArr[0] != i9 || iArr[z10 ? 1 : 0] != i10) {
            u(0, 0);
        }
        if (this.h0 && this.q != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j = state.m;
                if (j == -1) {
                    viewHolder = null;
                } else {
                    viewHolder = null;
                }
                if (viewHolder != null) {
                    view2 = viewHolder.a;
                    if (!childHelper.c.contains(view2)) {
                        if (childHelper.c() <= 0) {
                            view = null;
                        } else {
                            i = state.l;
                            if (i == -1) {
                                i = 0;
                            }
                            iB = state.b();
                            i2 = i;
                            while (true) {
                                if (i2 < iB) {
                                    viewHolderF2 = F(i2);
                                    if (viewHolderF2 != null) {
                                        view = viewHolderF2.a;
                                        if (!view.hasFocusable()) {
                                            i2++;
                                        }
                                    }
                                }
                                iMin = Math.min(iB, i) - 1;
                                while (true) {
                                    if (iMin >= 0) {
                                        viewHolderF = F(iMin);
                                        if (viewHolderF != null) {
                                            view2 = viewHolderF.a;
                                            if (view2.hasFocusable()) {
                                                view = view2;
                                            } else {
                                                iMin--;
                                            }
                                        }
                                    }
                                    view = null;
                                }
                            }
                        }
                    } else if (childHelper.c() <= 0) {
                        view = null;
                    } else {
                        i = state.l;
                        if (i == -1) {
                            i = 0;
                        }
                        iB = state.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                viewHolderF2 = F(i2);
                                if (viewHolderF2 != null) {
                                    view = viewHolderF2.a;
                                    if (!view.hasFocusable()) {
                                        i2++;
                                    }
                                }
                            }
                            iMin = Math.min(iB, i) - 1;
                            while (true) {
                                if (iMin >= 0) {
                                    viewHolderF = F(iMin);
                                    if (viewHolderF != null) {
                                        view2 = viewHolderF.a;
                                        if (view2.hasFocusable()) {
                                            view = view2;
                                        } else {
                                            iMin--;
                                        }
                                    }
                                }
                                view = null;
                            }
                        }
                    }
                } else if (childHelper.c() <= 0) {
                    view = null;
                } else {
                    i = state.l;
                    if (i == -1) {
                        i = 0;
                    }
                    iB = state.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            viewHolderF2 = F(i2);
                            if (viewHolderF2 != null) {
                                view = viewHolderF2.a;
                                if (!view.hasFocusable()) {
                                    i2++;
                                }
                            }
                        }
                        iMin = Math.min(iB, i) - 1;
                        while (true) {
                            if (iMin >= 0) {
                                viewHolderF = F(iMin);
                                if (viewHolderF != null) {
                                    view2 = viewHolderF.a;
                                    if (view2.hasFocusable()) {
                                        view = view2;
                                    } else {
                                        iMin--;
                                    }
                                }
                            }
                            view = null;
                        }
                    }
                }
                if (view != null) {
                    i3 = state.n;
                    if (i3 != -1) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            } else if (childHelper.c.contains(getFocusedChild())) {
                j = state.m;
                if (j == -1 && (z2 = this.q.b) && z2) {
                    int childCount = RecyclerView.this.getChildCount();
                    viewHolder = null;
                    for (int i11 = 0; i11 < childCount; i11++) {
                        ViewHolder viewHolderJ3 = J(RecyclerView.this.getChildAt(i11));
                        if (viewHolderJ3 != null && !viewHolderJ3.h() && viewHolderJ3.e == j) {
                            if (!childHelper.c.contains(viewHolderJ3.a)) {
                                viewHolder = viewHolderJ3;
                                break;
                            }
                            viewHolder = viewHolderJ3;
                        }
                    }
                } else {
                    viewHolder = null;
                }
                if (viewHolder != null) {
                    view2 = viewHolder.a;
                    if (!childHelper.c.contains(view2) && view2.hasFocusable()) {
                        view = view2;
                    } else if (childHelper.c() <= 0) {
                        view = null;
                    } else {
                        i = state.l;
                        if (i == -1) {
                            i = 0;
                        }
                        iB = state.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                viewHolderF2 = F(i2);
                                if (viewHolderF2 != null) {
                                    view = viewHolderF2.a;
                                    if (!view.hasFocusable()) {
                                        i2++;
                                    }
                                }
                            }
                            iMin = Math.min(iB, i) - 1;
                            while (true) {
                                if (iMin >= 0) {
                                    viewHolderF = F(iMin);
                                    if (viewHolderF != null) {
                                        view2 = viewHolderF.a;
                                        if (view2.hasFocusable()) {
                                            view = view2;
                                        } else {
                                            iMin--;
                                        }
                                    }
                                }
                                view = null;
                            }
                        }
                    }
                } else if (childHelper.c() <= 0) {
                    view = null;
                } else {
                    i = state.l;
                    if (i == -1) {
                        i = 0;
                    }
                    iB = state.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            viewHolderF2 = F(i2);
                            if (viewHolderF2 != null) {
                                view = viewHolderF2.a;
                                if (!view.hasFocusable()) {
                                    i2++;
                                }
                            }
                        }
                        iMin = Math.min(iB, i) - 1;
                        while (true) {
                            if (iMin >= 0) {
                                viewHolderF = F(iMin);
                                if (viewHolderF != null) {
                                    view2 = viewHolderF.a;
                                    if (view2.hasFocusable()) {
                                        view = view2;
                                    } else {
                                        iMin--;
                                    }
                                }
                            }
                            view = null;
                        }
                    }
                }
                if (view != null) {
                    i3 = state.n;
                    if (i3 != -1 && (viewFindViewById = view.findViewById(i3)) != null && viewFindViewById.isFocusable()) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            }
        }
        state.m = -1L;
        state.l = -1;
        state.n = -1;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    public final void q() {
        int iG;
        ViewInfoStore.InfoRecord infoRecord;
        View viewB;
        State state = this.l0;
        state.a(1);
        A(state);
        state.i = false;
        i0();
        ViewInfoStore viewInfoStore = this.k;
        SimpleArrayMap simpleArrayMap = viewInfoStore.a;
        SimpleArrayMap simpleArrayMap2 = viewInfoStore.a;
        simpleArrayMap.clear();
        LongSparseArray longSparseArray = viewInfoStore.b;
        longSparseArray.a();
        T();
        X();
        ViewHolder viewHolderI = null;
        View focusedChild = (this.h0 && hasFocus() && this.q != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewB = B(focusedChild)) != null) {
            viewHolderI = I(viewB);
        }
        if (viewHolderI == null) {
            state.m = -1L;
            state.l = -1;
            state.n = -1;
        } else {
            state.m = this.q.b ? viewHolderI.e : -1L;
            if (this.H) {
                iG = -1;
            } else if (viewHolderI.h()) {
                iG = viewHolderI.d;
            } else {
                RecyclerView recyclerView = viewHolderI.r;
                if (recyclerView == null) {
                    iG = -1;
                } else {
                    iG = recyclerView.G(viewHolderI);
                }
            }
            state.l = iG;
            View focusedChild2 = viewHolderI.a;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            state.n = id;
        }
        state.h = state.j && this.p0;
        this.p0 = false;
        this.o0 = false;
        state.g = state.k;
        state.e = this.q.e();
        D(this.u0);
        boolean z = state.j;
        ChildHelper childHelper = this.j;
        if (z) {
            int iC = childHelper.c();
            for (int i = 0; i < iC; i++) {
                ViewHolder viewHolderJ = J(childHelper.b(i));
                if (!viewHolderJ.o() && (!viewHolderJ.f() || this.q.b)) {
                    ItemAnimator itemAnimator = this.Q;
                    ItemAnimator.e(viewHolderJ);
                    viewHolderJ.c();
                    itemAnimator.getClass();
                    ItemAnimator.ItemHolderInfo itemHolderInfo = new ItemAnimator.ItemHolderInfo();
                    itemHolderInfo.a(viewHolderJ);
                    ViewInfoStore.InfoRecord infoRecordA = (ViewInfoStore.InfoRecord) simpleArrayMap2.get(viewHolderJ);
                    if (infoRecordA == null) {
                        infoRecordA = ViewInfoStore.InfoRecord.a();
                        simpleArrayMap2.put(viewHolderJ, infoRecordA);
                    }
                    infoRecordA.b = itemHolderInfo;
                    infoRecordA.a |= 4;
                    if (state.h && viewHolderJ.k() && !viewHolderJ.h() && !viewHolderJ.o() && !viewHolderJ.f()) {
                        longSparseArray.j(H(viewHolderJ), viewHolderJ);
                    }
                }
            }
        }
        if (state.k) {
            int childCount = RecyclerView.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                ViewHolder viewHolderJ2 = J(RecyclerView.this.getChildAt(i2));
                if (!viewHolderJ2.o() && viewHolderJ2.d == -1) {
                    viewHolderJ2.d = viewHolderJ2.c;
                }
            }
            boolean z2 = state.f;
            state.f = false;
            this.r.g0(this.g, state);
            state.f = z2;
            for (int i3 = 0; i3 < childHelper.c(); i3++) {
                ViewHolder viewHolderJ3 = J(childHelper.b(i3));
                if (!viewHolderJ3.o() && ((infoRecord = (ViewInfoStore.InfoRecord) simpleArrayMap2.get(viewHolderJ3)) == null || (infoRecord.a & 4) == 0)) {
                    ItemAnimator.e(viewHolderJ3);
                    boolean z3 = (viewHolderJ3.j & 8192) != 0;
                    ItemAnimator itemAnimator2 = this.Q;
                    viewHolderJ3.c();
                    itemAnimator2.getClass();
                    ItemAnimator.ItemHolderInfo itemHolderInfo2 = new ItemAnimator.ItemHolderInfo();
                    itemHolderInfo2.a(viewHolderJ3);
                    if (z3) {
                        Z(viewHolderJ3, itemHolderInfo2);
                    } else {
                        ViewInfoStore.InfoRecord infoRecordA2 = (ViewInfoStore.InfoRecord) simpleArrayMap2.get(viewHolderJ3);
                        if (infoRecordA2 == null) {
                            infoRecordA2 = ViewInfoStore.InfoRecord.a();
                            simpleArrayMap2.put(viewHolderJ3, infoRecordA2);
                        }
                        infoRecordA2.a |= 2;
                        infoRecordA2.b = itemHolderInfo2;
                    }
                }
            }
            k();
        } else {
            k();
        }
        U(true);
        k0(false);
        state.d = 2;
    }

    public final void r() {
        i0();
        T();
        State state = this.l0;
        state.a(6);
        this.i.c();
        state.e = this.q.e();
        state.c = 0;
        state.g = false;
        this.r.g0(this.g, state);
        state.f = false;
        this.h = null;
        state.j = state.j && this.Q != null;
        state.d = 4;
        U(true);
        k0(false);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        ViewHolder viewHolderJ = J(view);
        if (viewHolderJ != null) {
            if (viewHolderJ.j()) {
                viewHolderJ.j &= -257;
            } else if (!viewHolderJ.o()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(viewHolderJ);
                j.l(z(), sb);
                return;
            }
        }
        view.clearAnimation();
        o(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        SmoothScroller smoothScroller = this.r.e;
        if ((smoothScroller == null || !smoothScroller.e) && !P() && view2 != null) {
            a0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.r.q0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((OnItemTouchListener) arrayList.get(i)).e(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.z != 0 || this.B) {
            this.A = true;
        } else {
            super.requestLayout();
        }
    }

    public final boolean s(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        LayoutManager layoutManager = this.r;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.B) {
            return;
        }
        boolean zD = layoutManager.d();
        boolean zE = this.r.e();
        if (zD || zE) {
            if (!zD) {
                i = 0;
            }
            if (!zE) {
                i2 = 0;
            }
            c0(i, i2, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!P()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.D |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(@Nullable RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate) {
        this.s0 = recyclerViewAccessibilityDelegate;
        ViewCompat.x(this, recyclerViewAccessibilityDelegate);
    }

    public void setAdapter(@Nullable Adapter adapter) {
        setLayoutFrozen(false);
        f0(adapter, false);
        Y(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(@Nullable ChildDrawingOrderCallback childDrawingOrderCallback) {
        if (childDrawingOrderCallback == this.t0) {
            return;
        }
        this.t0 = childDrawingOrderCallback;
        setChildrenDrawingOrderEnabled(childDrawingOrderCallback != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.l) {
            this.P = null;
            this.N = null;
            this.O = null;
            this.M = null;
        }
        this.l = z;
        super.setClipToPadding(z);
        if (this.y) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull EdgeEffectFactory edgeEffectFactory) {
        edgeEffectFactory.getClass();
        this.L = edgeEffectFactory;
        this.P = null;
        this.N = null;
        this.O = null;
        this.M = null;
    }

    public void setHasFixedSize(boolean z) {
        this.x = z;
    }

    public void setItemAnimator(@Nullable ItemAnimator itemAnimator) {
        ItemAnimator itemAnimator2 = this.Q;
        if (itemAnimator2 != null) {
            itemAnimator2.j();
            this.Q.a = null;
        }
        this.Q = itemAnimator;
        if (itemAnimator != null) {
            itemAnimator.a = this.q0;
        }
    }

    public void setItemViewCacheSize(int i) {
        Recycler recycler = this.g;
        recycler.e = i;
        recycler.k();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(@Nullable LayoutManager layoutManager) {
        AnonymousClass5 anonymousClass5;
        SmoothScroller smoothScroller;
        if (layoutManager == this.r) {
            return;
        }
        setScrollState(0);
        ViewFlinger viewFlinger = this.i0;
        RecyclerView.this.removeCallbacks(viewFlinger);
        viewFlinger.h.abortAnimation();
        LayoutManager layoutManager2 = this.r;
        if (layoutManager2 != null && (smoothScroller = layoutManager2.e) != null) {
            smoothScroller.f();
        }
        LayoutManager layoutManager3 = this.r;
        Recycler recycler = this.g;
        if (layoutManager3 != null) {
            ItemAnimator itemAnimator = this.Q;
            if (itemAnimator != null) {
                itemAnimator.j();
            }
            this.r.m0(recycler);
            this.r.n0(recycler);
            recycler.a.clear();
            recycler.d();
            if (this.w) {
                LayoutManager layoutManager4 = this.r;
                layoutManager4.g = false;
                layoutManager4.V(this);
            }
            this.r.z0(null);
            this.r = null;
        } else {
            recycler.a.clear();
            recycler.d();
        }
        ChildHelper childHelper = this.j;
        childHelper.b.g();
        ArrayList arrayList = childHelper.c;
        int size = arrayList.size() - 1;
        while (true) {
            anonymousClass5 = childHelper.a;
            if (size < 0) {
                break;
            }
            anonymousClass5.a((View) arrayList.get(size));
            arrayList.remove(size);
            size--;
        }
        RecyclerView recyclerView = RecyclerView.this;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.o(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.r = layoutManager;
        if (layoutManager != null) {
            if (layoutManager.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(layoutManager);
                String strZ = layoutManager.b.z();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(strZ);
                throw new IllegalArgumentException(sb.toString());
            }
            layoutManager.z0(this);
            if (this.w) {
                LayoutManager layoutManager5 = this.r;
                layoutManager5.g = true;
                layoutManager5.U(this);
            }
        }
        recycler.k();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            j.x("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().g(z);
    }

    public void setOnFlingListener(@Nullable OnFlingListener onFlingListener) {
        this.c0 = onFlingListener;
    }

    @Deprecated
    public void setOnScrollListener(@Nullable OnScrollListener onScrollListener) {
        this.m0 = onScrollListener;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.h0 = z;
    }

    public void setRecycledViewPool(@Nullable RecycledViewPool recycledViewPool) {
        Recycler recycler = this.g;
        RecycledViewPool recycledViewPool2 = recycler.g;
        if (recycledViewPool2 != null) {
            recycledViewPool2.b--;
        }
        recycler.g = recycledViewPool;
        if (recycledViewPool == null || RecyclerView.this.getAdapter() == null) {
            return;
        }
        recycler.g.b++;
    }

    public void setRecyclerListener(@Nullable RecyclerListener recyclerListener) {
        this.s = recyclerListener;
    }

    public void setScrollState(int i) {
        SmoothScroller smoothScroller;
        if (i == this.R) {
            return;
        }
        this.R = i;
        if (i != 2) {
            ViewFlinger viewFlinger = this.i0;
            RecyclerView.this.removeCallbacks(viewFlinger);
            viewFlinger.h.abortAnimation();
            LayoutManager layoutManager = this.r;
            if (layoutManager != null && (smoothScroller = layoutManager.e) != null) {
                smoothScroller.f();
            }
        }
        LayoutManager layoutManager2 = this.r;
        if (layoutManager2 != null) {
            layoutManager2.k0(i);
        }
        OnScrollListener onScrollListener = this.m0;
        if (onScrollListener != null) {
            onScrollListener.a(i, this);
        }
        ArrayList arrayList = this.n0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((OnScrollListener) this.n0.get(size)).a(i, this);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.b0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.b0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(@Nullable ViewCacheExtension viewCacheExtension) {
        this.g.h = viewCacheExtension;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().h(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        SmoothScroller smoothScroller;
        if (z != this.B) {
            i("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.B = false;
                if (this.A && this.r != null && this.q != null) {
                    requestLayout();
                }
                this.A = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.B = true;
            this.C = true;
            setScrollState(0);
            ViewFlinger viewFlinger = this.i0;
            RecyclerView.this.removeCallbacks(viewFlinger);
            viewFlinger.h.abortAnimation();
            LayoutManager layoutManager = this.r;
            if (layoutManager == null || (smoothScroller = layoutManager.e) == null) {
                return;
            }
            smoothScroller.f();
        }
    }

    public final void t(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final void u(int i, int i2) {
        this.K++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        OnScrollListener onScrollListener = this.m0;
        if (onScrollListener != null) {
            onScrollListener.b(this, i, i2);
        }
        ArrayList arrayList = this.n0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((OnScrollListener) this.n0.get(size)).b(this, i, i2);
            }
        }
        this.K--;
    }

    public final void v() {
        if (this.P != null) {
            return;
        }
        this.L.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.P = edgeEffect;
        if (this.l) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void w() {
        if (this.M != null) {
            return;
        }
        this.L.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.M = edgeEffect;
        if (this.l) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void x() {
        if (this.O != null) {
            return;
        }
        this.L.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.O = edgeEffect;
        if (this.l) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void y() {
        if (this.N != null) {
            return;
        }
        this.L.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.N = edgeEffect;
        if (this.l) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String z() {
        return " " + super.toString() + ", adapter:" + this.q + ", layout:" + this.r + ", context:" + getContext();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public Parcelable h;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.h = parcel.readParcelable(classLoader == null ? LayoutManager.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.h, 0);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class AnonymousClass1 implements Parcelable.ClassLoaderCreator<SavedState> {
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
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public ViewHolder a;
        public final Rect b;
        public boolean c;
        public boolean d;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class AdapterDataObserver {
        public void c(int i, int i2, Object obj) {
            b();
        }

        public void a() {
        }

        public void b() {
        }

        public void d(int i, int i2) {
        }

        public void e(int i, int i2) {
        }

        public void f(int i, int i2) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class LayoutManager {
        public ChildHelper a;
        public RecyclerView b;
        public final ViewBoundsCheck c;
        public final ViewBoundsCheck d;
        public SmoothScroller e;
        public boolean f;
        public boolean g;
        public final boolean h;
        public final boolean i;
        public int j;
        public boolean k;
        public int l;
        public int m;
        public int n;
        public int o;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public interface LayoutPrefetchRegistry {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Properties {
            public int a;
            public int b;
            public boolean c;
            public boolean d;
        }

        public LayoutManager() {
            ViewBoundsCheck.Callback callback = new ViewBoundsCheck.Callback() { // from class: androidx.recyclerview.widget.RecyclerView.LayoutManager.1
                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                public final int a(View view) {
                    return LayoutManager.A(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).leftMargin;
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                public final int b() {
                    return LayoutManager.this.I();
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                public final int c() {
                    LayoutManager layoutManager = LayoutManager.this;
                    return layoutManager.n - layoutManager.J();
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                public final View d(int i) {
                    return LayoutManager.this.u(i);
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                public final int e(View view) {
                    return LayoutManager.D(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).rightMargin;
                }
            };
            ViewBoundsCheck.Callback callback2 = new ViewBoundsCheck.Callback() { // from class: androidx.recyclerview.widget.RecyclerView.LayoutManager.2
                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                public final int a(View view) {
                    return LayoutManager.E(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).topMargin;
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                public final int b() {
                    return LayoutManager.this.K();
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                public final int c() {
                    LayoutManager layoutManager = LayoutManager.this;
                    return layoutManager.o - layoutManager.H();
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                public final View d(int i) {
                    return LayoutManager.this.u(i);
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                public final int e(View view) {
                    return LayoutManager.y(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
                }
            };
            this.c = new ViewBoundsCheck(callback);
            this.d = new ViewBoundsCheck(callback2);
            this.f = false;
            this.g = false;
            this.h = true;
            this.i = true;
        }

        public static int A(View view) {
            return view.getLeft() - ((LayoutParams) view.getLayoutParams()).b.left;
        }

        public static int B(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public static int C(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public static int D(View view) {
            return view.getRight() + ((LayoutParams) view.getLayoutParams()).b.right;
        }

        public static int E(View view) {
            return view.getTop() - ((LayoutParams) view.getLayoutParams()).b.top;
        }

        public static int L(View view) {
            return ((LayoutParams) view.getLayoutParams()).a.b();
        }

        public static Properties M(Context context, AttributeSet attributeSet, int i, int i2) {
            Properties properties = new Properties();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.recyclerview.R.styleable.a, i, i2);
            properties.a = typedArrayObtainStyledAttributes.getInt(0, 1);
            properties.b = typedArrayObtainStyledAttributes.getInt(10, 1);
            properties.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
            properties.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
            typedArrayObtainStyledAttributes.recycle();
            return properties;
        }

        public static boolean Q(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public static void R(View view, int i, int i2, int i3, int i4) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        public static int g(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int w(boolean z, int i, int i2, int i3, int i4) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 >= 0) {
                    i2 = 1073741824;
                } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                    i2 = 0;
                    i4 = 0;
                } else {
                    i4 = iMax;
                }
            } else if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 == -1) {
                i4 = iMax;
            } else if (i4 != -2) {
                i2 = 0;
                i4 = 0;
            } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                i4 = iMax;
                i2 = Integer.MIN_VALUE;
            } else {
                i4 = iMax;
                i2 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        public static int y(View view) {
            return view.getBottom() + ((LayoutParams) view.getLayoutParams()).b.bottom;
        }

        public final boolean A0(View view, int i, int i2, LayoutParams layoutParams) {
            return (!view.isLayoutRequested() && this.h && Q(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && Q(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        public boolean B0() {
            return false;
        }

        public final boolean C0(View view, int i, int i2, LayoutParams layoutParams) {
            return (this.h && Q(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && Q(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        public void D0(int i, RecyclerView recyclerView) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public final void E0(SmoothScroller smoothScroller) {
            SmoothScroller smoothScroller2 = this.e;
            if (smoothScroller2 != null && smoothScroller != smoothScroller2 && smoothScroller2.e) {
                smoothScroller2.f();
            }
            this.e = smoothScroller;
            RecyclerView recyclerView = this.b;
            ViewFlinger viewFlinger = recyclerView.i0;
            RecyclerView.this.removeCallbacks(viewFlinger);
            viewFlinger.h.abortAnimation();
            if (smoothScroller.h) {
                Log.w("RecyclerView", "An instance of " + smoothScroller.getClass().getSimpleName() + " was started more than once. Each instance of" + smoothScroller.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            smoothScroller.b = recyclerView;
            smoothScroller.c = this;
            int i = smoothScroller.a;
            if (i == -1) {
                j.x("Invalid target position");
                return;
            }
            recyclerView.l0.a = i;
            smoothScroller.e = true;
            smoothScroller.d = true;
            smoothScroller.f = recyclerView.r.q(i);
            smoothScroller.b.i0.a();
            smoothScroller.h = true;
        }

        public final int F() {
            RecyclerView recyclerView = this.b;
            Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.e();
            }
            return 0;
        }

        public boolean F0() {
            return false;
        }

        public final int G() {
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = ViewCompat.a;
            return recyclerView.getLayoutDirection();
        }

        public final int H() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public final int I() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public final int J() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public final int K() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int N(Recycler recycler, State state) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || recyclerView.q == null || !e()) {
                return 1;
            }
            return this.b.q.e();
        }

        public final void O(Rect rect, View view) {
            Matrix matrix;
            Rect rect2 = ((LayoutParams) view.getLayoutParams()).b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.b.p;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean P() {
            return false;
        }

        public void S(int i) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                int iC = recyclerView.j.c();
                for (int i2 = 0; i2 < iC; i2++) {
                    recyclerView.j.b(i2).offsetLeftAndRight(i);
                }
            }
        }

        public void T(int i) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                int iC = recyclerView.j.c();
                for (int i2 = 0; i2 < iC; i2++) {
                    recyclerView.j.b(i2).offsetTopAndBottom(i);
                }
            }
        }

        public View W(View view, int i, Recycler recycler, State state) {
            return null;
        }

        public void X(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.b;
            Recycler recycler = recyclerView.g;
            if (accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            Adapter adapter = this.b.q;
            if (adapter != null) {
                accessibilityEvent.setItemCount(adapter.e());
            }
        }

        public void Y(Recycler recycler, State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.a(8192);
                accessibilityNodeInfoCompat.n(true);
            }
            if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.a(4096);
                accessibilityNodeInfoCompat.n(true);
            }
            accessibilityNodeInfoCompat.k(AccessibilityNodeInfoCompat.CollectionInfoCompat.a(N(recycler, state), x(recycler, state), 0));
        }

        public final void Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            ViewHolder viewHolderJ = RecyclerView.J(view);
            if (viewHolderJ == null || viewHolderJ.h()) {
                return;
            }
            ChildHelper childHelper = this.a;
            if (childHelper.c.contains(viewHolderJ.a)) {
                return;
            }
            RecyclerView recyclerView = this.b;
            a0(recyclerView.g, recyclerView.l0, view, accessibilityNodeInfoCompat);
        }

        public void a0(Recycler recycler, State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.l(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(false, e() ? L(view) : 0, 1, d() ? L(view) : 0, 1));
        }

        public final void b(View view, int i, boolean z) {
            ViewHolder viewHolderJ;
            ViewHolder viewHolderJ2 = RecyclerView.J(view);
            if (z || viewHolderJ2.h()) {
                SimpleArrayMap simpleArrayMap = this.b.k.a;
                ViewInfoStore.InfoRecord infoRecordA = (ViewInfoStore.InfoRecord) simpleArrayMap.get(viewHolderJ2);
                if (infoRecordA == null) {
                    infoRecordA = ViewInfoStore.InfoRecord.a();
                    simpleArrayMap.put(viewHolderJ2, infoRecordA);
                }
                infoRecordA.a |= 1;
            } else {
                this.b.k.c(viewHolderJ2);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (viewHolderJ2.p() || viewHolderJ2.i()) {
                if (viewHolderJ2.i()) {
                    viewHolderJ2.n.j(viewHolderJ2);
                } else {
                    viewHolderJ2.j &= -33;
                }
                this.a.a(view, i, view.getLayoutParams(), false);
            } else {
                ViewParent parent = view.getParent();
                RecyclerView recyclerView = this.b;
                ChildHelper childHelper = this.a;
                if (parent == recyclerView) {
                    ChildHelper.Bucket bucket = childHelper.b;
                    int iIndexOfChild = RecyclerView.this.indexOfChild(view);
                    int iB = (iIndexOfChild == -1 || bucket.d(iIndexOfChild)) ? -1 : iIndexOfChild - bucket.b(iIndexOfChild);
                    if (i == -1) {
                        i = this.a.c();
                    }
                    if (iB == -1) {
                        throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.z());
                    }
                    if (iB != i) {
                        LayoutManager layoutManager = this.b.r;
                        View viewU = layoutManager.u(iB);
                        if (viewU == null) {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + layoutManager.b.toString());
                        }
                        layoutManager.u(iB);
                        ChildHelper childHelper2 = layoutManager.a;
                        int iD = childHelper2.d(iB);
                        childHelper2.b.f(iD);
                        RecyclerView recyclerView2 = RecyclerView.this;
                        View childAt = recyclerView2.getChildAt(iD);
                        if (childAt != null && (viewHolderJ = RecyclerView.J(childAt)) != null) {
                            if (viewHolderJ.j() && !viewHolderJ.o()) {
                                StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                                sb.append(viewHolderJ);
                                j.l(recyclerView2.z(), sb);
                                return;
                            }
                            viewHolderJ.a(256);
                        }
                        recyclerView2.detachViewFromParent(iD);
                        LayoutParams layoutParams2 = (LayoutParams) viewU.getLayoutParams();
                        ViewHolder viewHolderJ3 = RecyclerView.J(viewU);
                        boolean zH = viewHolderJ3.h();
                        RecyclerView recyclerView3 = layoutManager.b;
                        if (zH) {
                            SimpleArrayMap simpleArrayMap2 = recyclerView3.k.a;
                            ViewInfoStore.InfoRecord infoRecordA2 = (ViewInfoStore.InfoRecord) simpleArrayMap2.get(viewHolderJ3);
                            if (infoRecordA2 == null) {
                                infoRecordA2 = ViewInfoStore.InfoRecord.a();
                                simpleArrayMap2.put(viewHolderJ3, infoRecordA2);
                            }
                            infoRecordA2.a = 1 | infoRecordA2.a;
                        } else {
                            recyclerView3.k.c(viewHolderJ3);
                        }
                        layoutManager.a.a(viewU, i, layoutParams2, viewHolderJ3.h());
                    }
                } else {
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int childCount = i < 0 ? recyclerView4.getChildCount() : childHelper.d(i);
                    childHelper.b.e(childCount, false);
                    recyclerView4.addView(view, childCount);
                    ViewHolder viewHolderJ4 = RecyclerView.J(view);
                    Adapter adapter = recyclerView4.q;
                    if (adapter != null && viewHolderJ4 != null) {
                        adapter.r(viewHolderJ4);
                    }
                    ArrayList arrayList = recyclerView4.G;
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            ((OnChildAttachStateChangeListener) recyclerView4.G.get(size)).c(view);
                        }
                    }
                    layoutParams.c = true;
                    SmoothScroller smoothScroller = this.e;
                    if (smoothScroller != null && smoothScroller.e) {
                        smoothScroller.b.getClass();
                        ViewHolder viewHolderJ5 = RecyclerView.J(view);
                        if ((viewHolderJ5 != null ? viewHolderJ5.b() : -1) == smoothScroller.a) {
                            smoothScroller.f = view;
                        }
                    }
                }
            }
            if (layoutParams.d) {
                viewHolderJ2.a.invalidate();
                layoutParams.d = false;
            }
        }

        public void c(String str) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.i(str);
            }
        }

        public boolean d() {
            return false;
        }

        public boolean e() {
            return false;
        }

        public boolean f(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        public void g0(Recycler recycler, State state) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public int j(State state) {
            return 0;
        }

        public Parcelable j0() {
            return null;
        }

        public int k(State state) {
            return 0;
        }

        public int l(State state) {
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x003f A[PHI: r2
  0x003f: PHI (r2v8 int) = (r2v4 int), (r2v12 int) binds: [B:23:0x005b, B:15:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean l0(Recycler recycler, State state, int i, Bundle bundle) {
            int iK;
            int I;
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                if (i == 4096) {
                    iK = recyclerView.canScrollVertically(1) ? (this.o - K()) - H() : 0;
                    if (this.b.canScrollHorizontally(1)) {
                        I = (this.n - I()) - J();
                    } else {
                        I = 0;
                    }
                } else if (i != 8192) {
                    iK = 0;
                    I = 0;
                } else {
                    iK = recyclerView.canScrollVertically(-1) ? -((this.o - K()) - H()) : 0;
                    if (this.b.canScrollHorizontally(-1)) {
                        I = -((this.n - I()) - J());
                    } else {
                        I = 0;
                    }
                }
                if (iK != 0 || I != 0) {
                    this.b.g0(I, iK, true);
                    return true;
                }
            }
            return false;
        }

        public int m(State state) {
            return 0;
        }

        public final void m0(Recycler recycler) {
            for (int iV = v() - 1; iV >= 0; iV--) {
                if (!RecyclerView.J(u(iV)).o()) {
                    View viewU = u(iV);
                    p0(iV);
                    recycler.f(viewU);
                }
            }
        }

        public int n(State state) {
            return 0;
        }

        public final void n0(Recycler recycler) {
            ArrayList arrayList;
            int size = recycler.a.size();
            int i = size - 1;
            while (true) {
                arrayList = recycler.a;
                if (i < 0) {
                    break;
                }
                View view = ((ViewHolder) arrayList.get(i)).a;
                ViewHolder viewHolderJ = RecyclerView.J(view);
                if (!viewHolderJ.o()) {
                    viewHolderJ.n(false);
                    if (viewHolderJ.j()) {
                        this.b.removeDetachedView(view, false);
                    }
                    ItemAnimator itemAnimator = this.b.Q;
                    if (itemAnimator != null) {
                        itemAnimator.i(viewHolderJ);
                    }
                    viewHolderJ.n(true);
                    ViewHolder viewHolderJ2 = RecyclerView.J(view);
                    viewHolderJ2.n = null;
                    viewHolderJ2.o = false;
                    viewHolderJ2.j &= -33;
                    recycler.g(viewHolderJ2);
                }
                i--;
            }
            arrayList.clear();
            ArrayList arrayList2 = recycler.b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (size > 0) {
                this.b.invalidate();
            }
        }

        public int o(State state) {
            return 0;
        }

        public final void o0(View view, Recycler recycler) {
            ChildHelper childHelper = this.a;
            AnonymousClass5 anonymousClass5 = childHelper.a;
            int iIndexOfChild = RecyclerView.this.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (childHelper.b.f(iIndexOfChild)) {
                    childHelper.e(view);
                }
                anonymousClass5.b(iIndexOfChild);
            }
            recycler.f(view);
        }

        public final void p(Recycler recycler) {
            ViewHolder viewHolderJ;
            for (int iV = v() - 1; iV >= 0; iV--) {
                View viewU = u(iV);
                ViewHolder viewHolderJ2 = RecyclerView.J(viewU);
                if (!viewHolderJ2.o()) {
                    if (!viewHolderJ2.f() || viewHolderJ2.h() || this.b.q.b) {
                        u(iV);
                        ChildHelper childHelper = this.a;
                        int iD = childHelper.d(iV);
                        childHelper.b.f(iD);
                        RecyclerView recyclerView = RecyclerView.this;
                        View childAt = recyclerView.getChildAt(iD);
                        if (childAt != null && (viewHolderJ = RecyclerView.J(childAt)) != null) {
                            if (viewHolderJ.j() && !viewHolderJ.o()) {
                                StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                                sb.append(viewHolderJ);
                                j.l(recyclerView.z(), sb);
                                return;
                            }
                            viewHolderJ.a(256);
                        }
                        recyclerView.detachViewFromParent(iD);
                        recycler.h(viewU);
                        this.b.k.c(viewHolderJ2);
                    } else {
                        p0(iV);
                        recycler.g(viewHolderJ2);
                    }
                }
            }
        }

        public final void p0(int i) {
            if (u(i) != null) {
                ChildHelper childHelper = this.a;
                int iD = childHelper.d(i);
                AnonymousClass5 anonymousClass5 = childHelper.a;
                View childAt = RecyclerView.this.getChildAt(iD);
                if (childAt == null) {
                    return;
                }
                if (childHelper.b.f(iD)) {
                    childHelper.e(childAt);
                }
                anonymousClass5.b(iD);
            }
        }

        public View q(int i) {
            int iV = v();
            for (int i2 = 0; i2 < iV; i2++) {
                View viewU = u(i2);
                ViewHolder viewHolderJ = RecyclerView.J(viewU);
                if (viewHolderJ != null && viewHolderJ.b() == i && !viewHolderJ.o() && (this.b.l0.g || !viewHolderJ.h())) {
                    return viewU;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
        public boolean q0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int I = I();
            int iK = K();
            int iJ = this.n - J();
            int iH = this.o - H();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - I;
            int iMin = Math.min(0, i);
            int i2 = top - iK;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iJ;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iH);
            if (G() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            int[] iArr = {iMax, iMin2};
            int i4 = iArr[0];
            int i5 = iArr[1];
            if (z2) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild != null) {
                    int I2 = I();
                    int iK2 = K();
                    int iJ2 = this.n - J();
                    int iH2 = this.o - H();
                    Rect rect2 = this.b.n;
                    z(rect2, focusedChild);
                    if (rect2.left - i4 < iJ2 && rect2.right - i4 > I2 && rect2.top - i5 < iH2 && rect2.bottom - i5 > iK2) {
                        if (i4 == 0) {
                        }
                        if (z) {
                            recyclerView.scrollBy(i4, i5);
                            return true;
                        }
                        recyclerView.g0(i4, i5, false);
                        return true;
                    }
                }
            } else if (i4 == 0 || i5 != 0) {
                if (z) {
                    recyclerView.scrollBy(i4, i5);
                    return true;
                }
                recyclerView.g0(i4, i5, false);
                return true;
            }
            return false;
        }

        public abstract LayoutParams r();

        public final void r0() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public LayoutParams s(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        public int s0(int i, Recycler recycler, State state) {
            return 0;
        }

        public LayoutParams t(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof LayoutParams) {
                return new LayoutParams((LayoutParams) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
        }

        public final View u(int i) {
            ChildHelper childHelper = this.a;
            if (childHelper != null) {
                return childHelper.b(i);
            }
            return null;
        }

        public int u0(int i, Recycler recycler, State state) {
            return 0;
        }

        public final int v() {
            ChildHelper childHelper = this.a;
            if (childHelper != null) {
                return childHelper.c();
            }
            return 0;
        }

        public final void v0(RecyclerView recyclerView) {
            w0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public final void w0(int i, int i2) {
            this.n = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.l = mode;
            if (mode == 0) {
                int[] iArr = RecyclerView.C0;
            }
            this.o = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.m = mode2;
            if (mode2 == 0) {
                int[] iArr2 = RecyclerView.C0;
            }
        }

        public int x(Recycler recycler, State state) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || recyclerView.q == null || !d()) {
                return 1;
            }
            return this.b.q.e();
        }

        public void x0(Rect rect, int i, int i2) {
            int iJ = J() + I() + rect.width();
            int iH = H() + K() + rect.height();
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = ViewCompat.a;
            this.b.setMeasuredDimension(g(i, iJ, recyclerView.getMinimumWidth()), g(i2, iH, this.b.getMinimumHeight()));
        }

        public final void y0(int i, int i2) {
            int iV = v();
            if (iV == 0) {
                this.b.n(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < iV; i7++) {
                View viewU = u(i7);
                Rect rect = this.b.n;
                z(rect, viewU);
                int i8 = rect.left;
                if (i8 < i6) {
                    i6 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i4) {
                    i4 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i5) {
                    i5 = i11;
                }
            }
            this.b.n.set(i6, i4, i3, i5);
            x0(this.b.n, i, i2);
        }

        public void z(Rect rect, View view) {
            RecyclerView.K(rect, view);
        }

        public final void z0(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.b = null;
                this.a = null;
                this.n = 0;
                this.o = 0;
            } else {
                this.b = recyclerView;
                this.a = recyclerView.j;
                this.n = recyclerView.getWidth();
                this.o = recyclerView.getHeight();
            }
            this.l = 1073741824;
            this.m = 1073741824;
        }

        public void c0() {
        }

        public void U(RecyclerView recyclerView) {
        }

        public void V(RecyclerView recyclerView) {
        }

        public void h0(State state) {
        }

        public void i0(Parcelable parcelable) {
        }

        public void k0(int i) {
        }

        public void t0(int i) {
        }

        public void b0(int i, int i2) {
        }

        public void d0(int i, int i2) {
        }

        public void e0(int i, int i2) {
        }

        public void f0(int i, int i2) {
        }

        public void i(int i, LayoutPrefetchRegistry layoutPrefetchRegistry) {
        }

        public void h(int i, int i2, State state, LayoutPrefetchRegistry layoutPrefetchRegistry) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Adapter<VH extends ViewHolder> {
        public final AdapterDataObservable a = new AdapterDataObservable();
        public boolean b = false;

        public final void c(ViewHolder viewHolder, int i) {
            viewHolder.c = i;
            if (this.b) {
                viewHolder.e = f(i);
            }
            viewHolder.j = (viewHolder.j & (-520)) | 1;
            Trace.beginSection("RV OnBindView");
            viewHolder.c();
            n(viewHolder, i);
            ArrayList arrayList = viewHolder.k;
            if (arrayList != null) {
                arrayList.clear();
            }
            viewHolder.j &= -1025;
            ViewGroup.LayoutParams layoutParams = viewHolder.a.getLayoutParams();
            if (layoutParams instanceof LayoutParams) {
                ((LayoutParams) layoutParams).c = true;
            }
            Trace.endSection();
        }

        public final ViewHolder d(ViewGroup viewGroup, int i) {
            try {
                Trace.beginSection("RV CreateView");
                ViewHolder viewHolderO = o(viewGroup, i);
                if (viewHolderO.a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                viewHolderO.f = i;
                Trace.endSection();
                return viewHolderO;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }

        public abstract int e();

        public long f(int i) {
            return -1L;
        }

        public int g(int i) {
            return 0;
        }

        public final void h() {
            this.a.b();
        }

        public final void i(int i) {
            this.a.d(i, 1, null);
        }

        public final void j(int i, Preference preference) {
            this.a.d(i, 1, preference);
        }

        public final void k(int i) {
            this.a.e(i, 1);
        }

        public final void l(int i) {
            this.a.f(i, 1);
        }

        public abstract void n(ViewHolder viewHolder, int i);

        public abstract ViewHolder o(ViewGroup viewGroup, int i);

        public boolean q(ViewHolder viewHolder) {
            return false;
        }

        public final void t(AdapterDataObserver adapterDataObserver) {
            this.a.registerObserver(adapterDataObserver);
        }

        public final void u(boolean z) {
            if (this.a.a()) {
                j.m("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            } else {
                this.b = z;
            }
        }

        public final void v(AdapterDataObserver adapterDataObserver) {
            this.a.unregisterObserver(adapterDataObserver);
        }

        public void m(RecyclerView recyclerView) {
        }

        public void p(RecyclerView recyclerView) {
        }

        public void r(ViewHolder viewHolder) {
        }

        public void s(ViewHolder viewHolder) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SimpleOnItemTouchListener implements OnItemTouchListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final boolean d(MotionEvent motionEvent) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void a(MotionEvent motionEvent) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void e(boolean z) {
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutManager layoutManager = this.r;
        if (layoutManager != null) {
            return layoutManager.t(layoutParams);
        }
        j.m("RecyclerView has no LayoutManager".concat(z()));
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class ItemDecoration {
        public void f(Rect rect, View view, RecyclerView recyclerView) {
            ((LayoutParams) view.getLayoutParams()).a.getClass();
            rect.set(0, 0, 0, 0);
        }

        public void g(Canvas canvas, RecyclerView recyclerView) {
        }

        public void h(Canvas canvas, RecyclerView recyclerView) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class OnScrollListener {
        public void a(int i, RecyclerView recyclerView) {
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.motorola.motobuds.R.attr.recyclerViewStyle);
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
