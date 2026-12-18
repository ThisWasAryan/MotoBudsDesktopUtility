package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.e3;
import defpackage.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {
    public final LazySpanLookup B;
    public final int C;
    public boolean D;
    public boolean E;
    public SavedState F;
    public final Rect G;
    public final AnchorInfo H;
    public final boolean I;
    public int[] J;
    public final Runnable K;
    public final int p;
    public final Span[] q;
    public final OrientationHelper r;
    public final OrientationHelper s;
    public final int t;
    public int u;
    public final LayoutState v;
    public boolean w;
    public final BitSet y;
    public boolean x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnchorInfo {
        public int a;
        public int b;
        public boolean c;
        public boolean d;
        public boolean e;
        public int[] f;

        public AnchorInfo() {
            a();
        }

        public final void a() {
            this.a = -1;
            this.b = Integer.MIN_VALUE;
            this.c = false;
            this.d = false;
            this.e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LayoutParams extends RecyclerView.LayoutParams {
        public Span e;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LazySpanLookup {
        public int[] a;
        public ArrayList b;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @SuppressLint({"BanParcelableUsage"})
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new AnonymousClass1();
            public int f;
            public int g;
            public int[] h;
            public boolean i;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            public static class AnonymousClass1 implements Parcelable.Creator<FullSpanItem> {
                @Override // android.os.Parcelable.Creator
                public final FullSpanItem createFromParcel(Parcel parcel) {
                    FullSpanItem fullSpanItem = new FullSpanItem();
                    fullSpanItem.f = parcel.readInt();
                    fullSpanItem.g = parcel.readInt();
                    fullSpanItem.i = parcel.readInt() == 1;
                    int i = parcel.readInt();
                    if (i > 0) {
                        int[] iArr = new int[i];
                        fullSpanItem.h = iArr;
                        parcel.readIntArray(iArr);
                    }
                    return fullSpanItem;
                }

                @Override // android.os.Parcelable.Creator
                public final FullSpanItem[] newArray(int i) {
                    return new FullSpanItem[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final String toString() {
                return "FullSpanItem{mPosition=" + this.f + ", mGapDir=" + this.g + ", mHasUnwantedGapAfter=" + this.i + ", mGapPerSpan=" + Arrays.toString(this.h) + '}';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f);
                parcel.writeInt(this.g);
                parcel.writeInt(this.i ? 1 : 0);
                int[] iArr = this.h;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.h);
                }
            }
        }

        public final void a(int i) {
            int[] iArr = this.a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int length = iArr.length;
                while (length <= i) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public final void b(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            a(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.a, i, i3, -1);
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.b.get(size);
                int i4 = fullSpanItem.f;
                if (i4 >= i) {
                    fullSpanItem.f = i4 + i2;
                }
            }
        }

        public final void c(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            a(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.b.get(size);
                int i4 = fullSpanItem.f;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.b.remove(size);
                    } else {
                        fullSpanItem.f = i4 - i2;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public int f;
        public int g;
        public int h;
        public int[] i;
        public int j;
        public int[] k;
        public ArrayList l;
        public boolean m;
        public boolean n;
        public boolean o;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class AnonymousClass1 implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.f = parcel.readInt();
                savedState.g = parcel.readInt();
                int i = parcel.readInt();
                savedState.h = i;
                if (i > 0) {
                    int[] iArr = new int[i];
                    savedState.i = iArr;
                    parcel.readIntArray(iArr);
                }
                int i2 = parcel.readInt();
                savedState.j = i2;
                if (i2 > 0) {
                    int[] iArr2 = new int[i2];
                    savedState.k = iArr2;
                    parcel.readIntArray(iArr2);
                }
                savedState.m = parcel.readInt() == 1;
                savedState.n = parcel.readInt() == 1;
                savedState.o = parcel.readInt() == 1;
                savedState.l = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
            if (this.h > 0) {
                parcel.writeIntArray(this.i);
            }
            parcel.writeInt(this.j);
            if (this.j > 0) {
                parcel.writeIntArray(this.k);
            }
            parcel.writeInt(this.m ? 1 : 0);
            parcel.writeInt(this.n ? 1 : 0);
            parcel.writeInt(this.o ? 1 : 0);
            parcel.writeList(this.l);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class Span {
        public final ArrayList a = new ArrayList();
        public int b = Integer.MIN_VALUE;
        public int c = Integer.MIN_VALUE;
        public int d = 0;
        public final int e;

        public Span(int i) {
            this.e = i;
        }

        public final void a() {
            View view = (View) e3.d(this.a, 1);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            this.c = StaggeredGridLayoutManager.this.r.b(view);
            layoutParams.getClass();
        }

        public final void b() {
            this.a.clear();
            this.b = Integer.MIN_VALUE;
            this.c = Integer.MIN_VALUE;
            this.d = 0;
        }

        public final int c() {
            boolean z = StaggeredGridLayoutManager.this.w;
            ArrayList arrayList = this.a;
            return z ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
        }

        public final int d() {
            boolean z = StaggeredGridLayoutManager.this.w;
            ArrayList arrayList = this.a;
            return z ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
        }

        public final int e(int i, int i2) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            int iK = staggeredGridLayoutManager.r.k();
            int iG = staggeredGridLayoutManager.r.g();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = (View) this.a.get(i);
                int iE = staggeredGridLayoutManager.r.e(view);
                int iB = staggeredGridLayoutManager.r.b(view);
                boolean z = iE <= iG;
                boolean z2 = iB >= iK;
                if (z && z2 && (iE < iK || iB > iG)) {
                    return RecyclerView.LayoutManager.L(view);
                }
                i += i3;
            }
            return -1;
        }

        public final int f(int i) {
            int i2 = this.c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            a();
            return this.c;
        }

        public final View g(int i, int i2) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            View view = null;
            ArrayList arrayList = this.a;
            if (i2 != -1) {
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    View view2 = (View) arrayList.get(size);
                    if ((staggeredGridLayoutManager.w && RecyclerView.LayoutManager.L(view2) >= i) || ((!staggeredGridLayoutManager.w && RecyclerView.LayoutManager.L(view2) <= i) || !view2.hasFocusable())) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                View view3 = (View) arrayList.get(i3);
                if ((staggeredGridLayoutManager.w && RecyclerView.LayoutManager.L(view3) <= i) || ((!staggeredGridLayoutManager.w && RecyclerView.LayoutManager.L(view3) >= i) || !view3.hasFocusable())) {
                    break;
                }
                i3++;
                view = view3;
            }
            return view;
        }

        public final int h(int i) {
            int i2 = this.b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            ArrayList arrayList = this.a;
            if (arrayList.size() == 0) {
                return i;
            }
            View view = (View) arrayList.get(0);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            this.b = StaggeredGridLayoutManager.this.r.e(view);
            layoutParams.getClass();
            return this.b;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = -1;
        this.w = false;
        LazySpanLookup lazySpanLookup = new LazySpanLookup();
        this.B = lazySpanLookup;
        this.C = 2;
        this.G = new Rect();
        this.H = new AnchorInfo();
        this.I = true;
        this.K = new Runnable() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.1
            @Override // java.lang.Runnable
            public final void run() {
                StaggeredGridLayoutManager.this.G0();
            }
        };
        RecyclerView.LayoutManager.Properties propertiesM = RecyclerView.LayoutManager.M(context, attributeSet, i, i2);
        int i3 = propertiesM.a;
        if (i3 != 0 && i3 != 1) {
            j.x("invalid orientation.");
            throw null;
        }
        c(null);
        if (i3 != this.t) {
            this.t = i3;
            OrientationHelper orientationHelper = this.r;
            this.r = this.s;
            this.s = orientationHelper;
            r0();
        }
        int i4 = propertiesM.b;
        c(null);
        if (i4 != this.p) {
            int[] iArr = lazySpanLookup.a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            lazySpanLookup.b = null;
            r0();
            this.p = i4;
            this.y = new BitSet(this.p);
            this.q = new Span[this.p];
            for (int i5 = 0; i5 < this.p; i5++) {
                this.q[i5] = new Span(i5);
            }
            r0();
        }
        boolean z = propertiesM.c;
        c(null);
        SavedState savedState = this.F;
        if (savedState != null && savedState.m != z) {
            savedState.m = z;
        }
        this.w = z;
        r0();
        LayoutState layoutState = new LayoutState();
        layoutState.a = true;
        layoutState.f = 0;
        layoutState.g = 0;
        this.v = layoutState;
        this.r = OrientationHelper.a(this, this.t);
        this.s = OrientationHelper.a(this, 1 - this.t);
    }

    public static int g1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void D0(int i, RecyclerView recyclerView) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.a = i;
        E0(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean F0() {
        return this.F == null;
    }

    public final boolean G0() {
        int iN0;
        if (v() != 0 && this.C != 0 && this.g) {
            if (this.x) {
                iN0 = O0();
                N0();
            } else {
                iN0 = N0();
                O0();
            }
            if (iN0 == 0 && S0() != null) {
                LazySpanLookup lazySpanLookup = this.B;
                int[] iArr = lazySpanLookup.a;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                lazySpanLookup.b = null;
                this.f = true;
                r0();
                return true;
            }
        }
        return false;
    }

    public final int H0(RecyclerView.State state) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return ScrollbarHelper.b(state, this.r, K0(z), J0(z), this, this.I, this.x);
    }

    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    public final int I0(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state) {
        int i;
        Span[] spanArr;
        int iP0;
        BitSet bitSet;
        Span[] spanArr2;
        Span span;
        ?? r5;
        int iH;
        int iC;
        int iC2;
        int iG;
        BitSet bitSet2;
        int i2;
        int i3;
        RecyclerView.Recycler recycler2 = recycler;
        BitSet bitSet3 = this.y;
        int i4 = this.p;
        bitSet3.set(0, i4, true);
        LayoutState layoutState2 = this.v;
        if (layoutState2.i) {
            i = layoutState.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = layoutState.e == 1 ? layoutState.g + layoutState.b : layoutState.f - layoutState.b;
        }
        int i5 = layoutState.e;
        int i6 = 0;
        while (true) {
            spanArr = this.q;
            if (i6 >= i4) {
                break;
            }
            if (!spanArr[i6].a.isEmpty()) {
                f1(spanArr[i6], i5, i);
            }
            i6++;
        }
        boolean z = this.x;
        OrientationHelper orientationHelper = this.r;
        int iG2 = z ? orientationHelper.g() : orientationHelper.k();
        boolean z2 = false;
        while (true) {
            int i7 = layoutState.c;
            if (i7 < 0 || i7 >= state.b() || (!layoutState2.i && bitSet3.isEmpty())) {
                break;
            }
            View view = recycler2.i(Long.MAX_VALUE, layoutState.c).a;
            layoutState.c += layoutState.d;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int iB = layoutParams.a.b();
            LazySpanLookup lazySpanLookup = this.B;
            int[] iArr = lazySpanLookup.a;
            int i8 = (iArr == null || iB >= iArr.length) ? -1 : iArr[iB];
            if (i8 == -1) {
                if (W0(layoutState.e)) {
                    i3 = i4 - 1;
                    i4 = -1;
                    i2 = -1;
                } else {
                    i2 = 1;
                    i3 = 0;
                }
                Span span2 = null;
                int i9 = i2;
                if (layoutState.e == 1) {
                    int iK = orientationHelper.k();
                    spanArr2 = spanArr;
                    int i10 = i3;
                    int i11 = Integer.MAX_VALUE;
                    while (i10 != i4) {
                        int i12 = i10;
                        Span span3 = spanArr2[i12];
                        BitSet bitSet4 = bitSet3;
                        int iF = span3.f(iK);
                        if (iF < i11) {
                            i11 = iF;
                            span2 = span3;
                        }
                        i10 = i12 + i9;
                        bitSet3 = bitSet4;
                    }
                    bitSet = bitSet3;
                } else {
                    bitSet = bitSet3;
                    spanArr2 = spanArr;
                    int iG3 = orientationHelper.g();
                    int i13 = i3;
                    int i14 = Integer.MIN_VALUE;
                    while (i13 != i4) {
                        Span span4 = spanArr2[i13];
                        int i15 = i4;
                        int iH2 = span4.h(iG3);
                        if (iH2 > i14) {
                            i14 = iH2;
                            span2 = span4;
                        }
                        i13 += i9;
                        i4 = i15;
                    }
                }
                span = span2;
                lazySpanLookup.a(iB);
                lazySpanLookup.a[iB] = span.e;
            } else {
                bitSet = bitSet3;
                i4 = i4;
                spanArr2 = spanArr;
                span = spanArr2[i8];
            }
            layoutParams.e = span;
            if (layoutState.e == 1) {
                r5 = 0;
                b(view, -1, false);
            } else {
                r5 = 0;
                b(view, 0, false);
            }
            int i16 = this.t;
            if (i16 == 1) {
                U0(view, RecyclerView.LayoutManager.w(r5, this.u, this.l, r5, ((ViewGroup.MarginLayoutParams) layoutParams).width), RecyclerView.LayoutManager.w(true, this.o, this.m, H() + K(), ((ViewGroup.MarginLayoutParams) layoutParams).height));
            } else {
                U0(view, RecyclerView.LayoutManager.w(true, this.n, this.l, J() + I(), ((ViewGroup.MarginLayoutParams) layoutParams).width), RecyclerView.LayoutManager.w(false, this.u, this.m, 0, ((ViewGroup.MarginLayoutParams) layoutParams).height));
            }
            if (layoutState.e == 1) {
                iC = span.f(iG2);
                iH = orientationHelper.c(view) + iC;
            } else {
                iH = span.h(iG2);
                iC = iH - orientationHelper.c(view);
            }
            int i17 = layoutState.e;
            Span span5 = layoutParams.e;
            if (i17 == 1) {
                span5.getClass();
                LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                layoutParams2.e = span5;
                ArrayList arrayList = span5.a;
                arrayList.add(view);
                span5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    span5.b = Integer.MIN_VALUE;
                }
                if (layoutParams2.a.h() || layoutParams2.a.k()) {
                    span5.d = StaggeredGridLayoutManager.this.r.c(view) + span5.d;
                }
            } else {
                span5.getClass();
                LayoutParams layoutParams3 = (LayoutParams) view.getLayoutParams();
                layoutParams3.e = span5;
                ArrayList arrayList2 = span5.a;
                arrayList2.add(0, view);
                span5.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    span5.c = Integer.MIN_VALUE;
                }
                if (layoutParams3.a.h() || layoutParams3.a.k()) {
                    span5.d = StaggeredGridLayoutManager.this.r.c(view) + span5.d;
                }
            }
            boolean zT0 = T0();
            OrientationHelper orientationHelper2 = this.s;
            if (zT0 && i16 == 1) {
                iG = orientationHelper2.g() - (((i4 - 1) - span.e) * this.u);
                iC2 = iG - orientationHelper2.c(view);
            } else {
                int iK2 = (span.e * this.u) + orientationHelper2.k();
                int iC3 = orientationHelper2.c(view) + iK2;
                iC2 = iK2;
                iG = iC3;
            }
            z2 = true;
            if (i16 == 1) {
                RecyclerView.LayoutManager.R(view, iC2, iC, iG, iH);
            } else {
                RecyclerView.LayoutManager.R(view, iC, iC2, iH, iG);
            }
            f1(span, layoutState2.e, i);
            recycler2 = recycler;
            Y0(recycler2, layoutState2);
            if (layoutState2.h && view.hasFocusable()) {
                bitSet2 = bitSet;
                bitSet2.set(span.e, false);
            } else {
                bitSet2 = bitSet;
            }
            bitSet3 = bitSet2;
            i4 = i4;
            spanArr = spanArr2;
        }
        if (!z2) {
            Y0(recycler2, layoutState2);
        }
        if (layoutState2.e == -1) {
            iP0 = orientationHelper.k() - Q0(orientationHelper.k());
        } else {
            iP0 = P0(orientationHelper.g()) - orientationHelper.g();
        }
        if (iP0 > 0) {
            return Math.min(layoutState.b, iP0);
        }
        return 0;
    }

    public final View J0(boolean z) {
        OrientationHelper orientationHelper = this.r;
        int iK = orientationHelper.k();
        int iG = orientationHelper.g();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iE = orientationHelper.e(viewU);
            int iB = orientationHelper.b(viewU);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View K0(boolean z) {
        OrientationHelper orientationHelper = this.r;
        int iK = orientationHelper.k();
        int iG = orientationHelper.g();
        int iV = v();
        View view = null;
        for (int i = 0; i < iV; i++) {
            View viewU = u(i);
            int iE = orientationHelper.e(viewU);
            if (orientationHelper.b(viewU) > iK && iE < iG) {
                if (iE >= iK || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void L0(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iG;
        int iP0 = P0(Integer.MIN_VALUE);
        if (iP0 != Integer.MIN_VALUE && (iG = this.r.g() - iP0) > 0) {
            int i = iG - (-c1(-iG, recycler, state));
            if (!z || i <= 0) {
                return;
            }
            this.r.o(i);
        }
    }

    public final void M0(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iK;
        int iQ0 = Q0(Integer.MAX_VALUE);
        if (iQ0 != Integer.MAX_VALUE && (iK = iQ0 - this.r.k()) > 0) {
            int iC1 = iK - c1(iK, recycler, state);
            if (!z || iC1 <= 0) {
                return;
            }
            this.r.o(-iC1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int N(RecyclerView.Recycler recycler, RecyclerView.State state) {
        return this.t == 0 ? this.p : super.N(recycler, state);
    }

    public final int N0() {
        if (v() == 0) {
            return 0;
        }
        return RecyclerView.LayoutManager.L(u(0));
    }

    public final int O0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return RecyclerView.LayoutManager.L(u(iV - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean P() {
        return this.C != 0;
    }

    public final int P0(int i) {
        int iF = this.q[0].f(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iF2 = this.q[i2].f(i);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    public final int Q0(int i) {
        int iH = this.q[0].h(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iH2 = this.q[i2].h(i);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0032  */
    /* JADX WARN: Code duplicated, block: B:24:0x0039  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046 A[LOOP:0: B:23:0x0037->B:27:0x0046, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067 A[LOOP:1: B:32:0x0058->B:36:0x0067, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x004a A[EDGE_INSN: B:62:0x004a->B:29:0x004a BREAK  A[LOOP:0: B:23:0x0037->B:27:0x0046], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x006b A[EDGE_INSN: B:64:0x006b->B:38:0x006b BREAK  A[LOOP:1: B:32:0x0058->B:36:0x0067], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public final void R0(int i, int i2, int i3) {
        int i4;
        int i5;
        LazySpanLookup lazySpanLookup;
        int[] iArr;
        int iO0;
        ArrayList arrayList;
        int size;
        LazySpanLookup.FullSpanItem fullSpanItem;
        int size2;
        int i6;
        int i7;
        int[] iArr2;
        int iO1 = this.x ? O0() : N0();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            lazySpanLookup = this.B;
            iArr = lazySpanLookup.a;
            if (iArr != null && i5 < iArr.length) {
                arrayList = lazySpanLookup.b;
                if (arrayList == null) {
                    i7 = -1;
                } else {
                    size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            fullSpanItem = null;
                            break;
                        }
                        fullSpanItem = (LazySpanLookup.FullSpanItem) lazySpanLookup.b.get(size);
                        if (fullSpanItem.f == i5) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    if (fullSpanItem != null) {
                        lazySpanLookup.b.remove(fullSpanItem);
                    }
                    size2 = lazySpanLookup.b.size();
                    i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            i6 = -1;
                            break;
                        } else if (((LazySpanLookup.FullSpanItem) lazySpanLookup.b.get(i6)).f >= i5) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    if (i6 != -1) {
                        LazySpanLookup.FullSpanItem fullSpanItem2 = (LazySpanLookup.FullSpanItem) lazySpanLookup.b.get(i6);
                        lazySpanLookup.b.remove(i6);
                        i7 = fullSpanItem2.f;
                    } else {
                        i7 = -1;
                    }
                }
                iArr2 = lazySpanLookup.a;
                if (i7 == -1) {
                    Arrays.fill(iArr2, i5, iArr2.length, -1);
                    int length = lazySpanLookup.a.length;
                } else {
                    Arrays.fill(iArr2, i5, i7 + 1, -1);
                }
            }
            if (i3 != 1) {
                lazySpanLookup.b(i, i2);
            } else if (i3 != 2) {
                lazySpanLookup.c(i, i2);
            } else if (i3 == 8) {
                lazySpanLookup.c(i, 1);
                lazySpanLookup.b(i2, 1);
            }
            if (i4 <= iO1) {
                return;
            }
            if (this.x) {
                iO0 = N0();
            } else {
                iO0 = O0();
            }
            if (i5 <= iO0) {
                r0();
            }
        }
        i4 = i + i2;
        i5 = i;
        lazySpanLookup = this.B;
        iArr = lazySpanLookup.a;
        if (iArr != null) {
            arrayList = lazySpanLookup.b;
            if (arrayList == null) {
                i7 = -1;
            } else {
                size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        fullSpanItem = null;
                        break;
                    }
                    fullSpanItem = (LazySpanLookup.FullSpanItem) lazySpanLookup.b.get(size);
                    if (fullSpanItem.f == i5) {
                        break;
                        break;
                    }
                    size--;
                }
                if (fullSpanItem != null) {
                    lazySpanLookup.b.remove(fullSpanItem);
                }
                size2 = lazySpanLookup.b.size();
                i6 = 0;
                while (true) {
                    if (i6 < size2) {
                        i6 = -1;
                        break;
                    } else {
                        if (((LazySpanLookup.FullSpanItem) lazySpanLookup.b.get(i6)).f >= i5) {
                            break;
                            break;
                        }
                        i6++;
                    }
                }
                if (i6 != -1) {
                    LazySpanLookup.FullSpanItem fullSpanItem3 = (LazySpanLookup.FullSpanItem) lazySpanLookup.b.get(i6);
                    lazySpanLookup.b.remove(i6);
                    i7 = fullSpanItem3.f;
                } else {
                    i7 = -1;
                }
            }
            iArr2 = lazySpanLookup.a;
            if (i7 == -1) {
                Arrays.fill(iArr2, i5, iArr2.length, -1);
                int length2 = lazySpanLookup.a.length;
            } else {
                Arrays.fill(iArr2, i5, i7 + 1, -1);
            }
        }
        if (i3 != 1) {
            lazySpanLookup.b(i, i2);
        } else if (i3 != 2) {
            lazySpanLookup.c(i, i2);
        } else if (i3 == 8) {
            lazySpanLookup.c(i, 1);
            lazySpanLookup.b(i2, 1);
        }
        if (i4 <= iO1) {
            return;
        }
        if (this.x) {
            iO0 = N0();
        } else {
            iO0 = O0();
        }
        if (i5 <= iO0) {
            r0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void S(int i) {
        super.S(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            Span span = this.q[i2];
            int i3 = span.b;
            if (i3 != Integer.MIN_VALUE) {
                span.b = i3 + i;
            }
            int i4 = span.c;
            if (i4 != Integer.MIN_VALUE) {
                span.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002a A[SYNTHETIC] */
    public final View S0() {
        boolean z;
        boolean z2;
        int iV = v();
        int i = iV - 1;
        int i2 = this.p;
        BitSet bitSet = new BitSet(i2);
        bitSet.set(0, i2, true);
        byte b = (this.t == 1 && T0()) ? (byte) 1 : (byte) -1;
        if (this.x) {
            iV = -1;
        } else {
            i = 0;
        }
        int i3 = i < iV ? 1 : -1;
        while (i != iV) {
            View viewU = u(i);
            LayoutParams layoutParams = (LayoutParams) viewU.getLayoutParams();
            boolean z3 = bitSet.get(layoutParams.e.e);
            OrientationHelper orientationHelper = this.r;
            if (z3) {
                Span span = layoutParams.e;
                if (this.x) {
                    int i4 = span.c;
                    if (i4 == Integer.MIN_VALUE) {
                        span.a();
                        i4 = span.c;
                    }
                    if (i4 < orientationHelper.g()) {
                        ((LayoutParams) ((View) e3.d(span.a, 1)).getLayoutParams()).getClass();
                        return viewU;
                    }
                } else {
                    int i5 = span.b;
                    ArrayList arrayList = span.a;
                    if (i5 == Integer.MIN_VALUE) {
                        View view = (View) arrayList.get(0);
                        LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                        span.b = StaggeredGridLayoutManager.this.r.e(view);
                        layoutParams2.getClass();
                        i5 = span.b;
                    }
                    if (i5 > orientationHelper.k()) {
                        ((LayoutParams) ((View) arrayList.get(0)).getLayoutParams()).getClass();
                        return viewU;
                    }
                }
                bitSet.clear(layoutParams.e.e);
            }
            i += i3;
            if (i != iV) {
                View viewU2 = u(i);
                if (this.x) {
                    int iB = orientationHelper.b(viewU);
                    int iB2 = orientationHelper.b(viewU2);
                    if (iB >= iB2) {
                        if (iB == iB2) {
                            if (layoutParams.e.e - ((LayoutParams) viewU2.getLayoutParams()).e.e < 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (b < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return viewU;
                }
                int iE = orientationHelper.e(viewU);
                int iE2 = orientationHelper.e(viewU2);
                if (iE <= iE2) {
                    if (iE == iE2) {
                        if (layoutParams.e.e - ((LayoutParams) viewU2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                        }
                    } else {
                        continue;
                    }
                }
                return viewU;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void T(int i) {
        super.T(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            Span span = this.q[i2];
            int i3 = span.b;
            if (i3 != Integer.MIN_VALUE) {
                span.b = i3 + i;
            }
            int i4 = span.c;
            if (i4 != Integer.MIN_VALUE) {
                span.c = i4 + i;
            }
        }
    }

    public final boolean T0() {
        return G() == 1;
    }

    public final void U0(View view, int i, int i2) {
        RecyclerView recyclerView = this.b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.L(view));
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iG1 = g1(i, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int iG2 = g1(i2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect.bottom);
        if (A0(view, iG1, iG2, layoutParams)) {
            view.measure(iG1, iG2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void V(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0189  */
    /* JADX WARN: Code duplicated, block: B:108:0x018b  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:257:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:268:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x01de A[SYNTHETIC] */
    public final void V0(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        SavedState savedState;
        int iV;
        int i2;
        int iL;
        int iL2;
        int iV2;
        boolean z4;
        int i3;
        boolean z5;
        SavedState savedState2 = this.F;
        AnchorInfo anchorInfo = this.H;
        if (!(savedState2 == null && this.z == -1) && state.b() == 0) {
            m0(recycler);
            anchorInfo.a();
            return;
        }
        boolean z6 = anchorInfo.e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
        boolean z7 = (z6 && this.z == -1 && this.F == null) ? false : true;
        Span[] spanArr = this.q;
        int i4 = this.p;
        LazySpanLookup lazySpanLookup = this.B;
        if (z7) {
            anchorInfo.a();
            SavedState savedState3 = this.F;
            OrientationHelper orientationHelper = this.r;
            if (savedState3 != null) {
                int i5 = savedState3.h;
                if (i5 > 0) {
                    if (i5 == i4) {
                        for (int i6 = 0; i6 < i4; i6++) {
                            spanArr[i6].b();
                            SavedState savedState4 = this.F;
                            int iG = savedState4.i[i6];
                            if (iG != Integer.MIN_VALUE) {
                                iG += savedState4.n ? orientationHelper.g() : orientationHelper.k();
                            }
                            Span span = spanArr[i6];
                            span.b = iG;
                            span.c = iG;
                        }
                    } else {
                        savedState3.i = null;
                        savedState3.h = 0;
                        savedState3.j = 0;
                        savedState3.k = null;
                        savedState3.l = null;
                        savedState3.f = savedState3.g;
                    }
                }
                SavedState savedState5 = this.F;
                this.E = savedState5.o;
                boolean z8 = savedState5.m;
                c(null);
                SavedState savedState6 = this.F;
                if (savedState6 != null && savedState6.m != z8) {
                    savedState6.m = z8;
                }
                this.w = z8;
                r0();
                b1();
                SavedState savedState7 = this.F;
                int i7 = savedState7.f;
                if (i7 != -1) {
                    this.z = i7;
                    anchorInfo.c = savedState7.n;
                } else {
                    anchorInfo.c = this.x;
                }
                if (savedState7.j > 1) {
                    lazySpanLookup.a = savedState7.k;
                    lazySpanLookup.b = savedState7.l;
                }
            } else {
                b1();
                anchorInfo.c = this.x;
            }
            if (state.g || (i3 = this.z) == -1) {
                if (this.D) {
                    int iB = state.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iL2 = 0;
                            break;
                        }
                        iL2 = RecyclerView.LayoutManager.L(u(iV2));
                        if (iL2 < 0 && iL2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = state.b();
                    iV = v();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iV) {
                            iL2 = 0;
                            break;
                        }
                        iL = RecyclerView.LayoutManager.L(u(i2));
                        if (iL < 0 && iL < iB2) {
                            iL2 = iL;
                            break;
                        }
                        i2++;
                    }
                }
                anchorInfo.a = iL2;
                anchorInfo.b = Integer.MIN_VALUE;
                z4 = true;
            } else if (i3 < 0 || i3 >= state.b()) {
                this.z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = state.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iL2 = 0;
                            break;
                        } else {
                            iL2 = RecyclerView.LayoutManager.L(u(iV2));
                            if (iL2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = state.b();
                    iV = v();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iV) {
                            iL2 = 0;
                            break;
                        } else {
                            iL = RecyclerView.LayoutManager.L(u(i2));
                            if (iL < 0) {
                            }
                            i2++;
                        }
                    }
                }
                anchorInfo.a = iL2;
                anchorInfo.b = Integer.MIN_VALUE;
                z4 = true;
            } else {
                SavedState savedState8 = this.F;
                if (savedState8 == null || savedState8.f == -1 || savedState8.h < 1) {
                    View viewQ = q(this.z);
                    if (viewQ != null) {
                        anchorInfo.a = this.x ? O0() : N0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (anchorInfo.c) {
                                anchorInfo.b = (orientationHelper.g() - this.A) - orientationHelper.b(viewQ);
                            } else {
                                anchorInfo.b = (orientationHelper.k() + this.A) - orientationHelper.e(viewQ);
                            }
                        } else if (orientationHelper.c(viewQ) > orientationHelper.l()) {
                            anchorInfo.b = anchorInfo.c ? orientationHelper.g() : orientationHelper.k();
                        } else {
                            int iE = orientationHelper.e(viewQ) - orientationHelper.k();
                            if (iE < 0) {
                                anchorInfo.b = -iE;
                            } else {
                                int iG2 = orientationHelper.g() - orientationHelper.b(viewQ);
                                if (iG2 < 0) {
                                    anchorInfo.b = iG2;
                                } else {
                                    anchorInfo.b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i8 = this.z;
                        anchorInfo.a = i8;
                        int i9 = this.A;
                        if (i9 == Integer.MIN_VALUE) {
                            if (v() != 0) {
                                if ((i8 < N0()) != this.x) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                            } else if (this.x) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            anchorInfo.c = z5;
                            OrientationHelper orientationHelper2 = staggeredGridLayoutManager.r;
                            anchorInfo.b = z5 ? orientationHelper2.g() : orientationHelper2.k();
                        } else {
                            boolean z9 = anchorInfo.c;
                            OrientationHelper orientationHelper3 = staggeredGridLayoutManager.r;
                            if (z9) {
                                anchorInfo.b = orientationHelper3.g() - i9;
                            } else {
                                anchorInfo.b = orientationHelper3.k() + i9;
                            }
                        }
                        z4 = true;
                        anchorInfo.d = true;
                    }
                } else {
                    anchorInfo.b = Integer.MIN_VALUE;
                    anchorInfo.a = this.z;
                }
                z4 = true;
            }
            anchorInfo.e = z4;
        }
        if (this.F == null && this.z == -1 && !(anchorInfo.c == this.D && T0() == this.E)) {
            int[] iArr = lazySpanLookup.a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            lazySpanLookup.b = null;
            i = 1;
            anchorInfo.d = true;
        } else {
            i = 1;
        }
        if (v() > 0 && ((savedState = this.F) == null || savedState.h < i)) {
            if (anchorInfo.d) {
                for (int i10 = 0; i10 < i4; i10++) {
                    spanArr[i10].b();
                    int i11 = anchorInfo.b;
                    if (i11 != Integer.MIN_VALUE) {
                        Span span2 = spanArr[i10];
                        span2.b = i11;
                        span2.c = i11;
                    }
                }
            } else if (z7 || anchorInfo.f == null) {
                for (int i12 = 0; i12 < i4; i12++) {
                    Span span3 = spanArr[i12];
                    boolean z10 = this.x;
                    int i13 = anchorInfo.b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    int iF = z10 ? span3.f(Integer.MIN_VALUE) : span3.h(Integer.MIN_VALUE);
                    span3.b();
                    if (iF != Integer.MIN_VALUE && ((!z10 || iF >= staggeredGridLayoutManager2.r.g()) && (z10 || iF <= staggeredGridLayoutManager2.r.k()))) {
                        if (i13 != Integer.MIN_VALUE) {
                            iF += i13;
                        }
                        span3.c = iF;
                        span3.b = iF;
                    }
                }
                int length = spanArr.length;
                int[] iArr2 = anchorInfo.f;
                if (iArr2 == null || iArr2.length < length) {
                    anchorInfo.f = new int[staggeredGridLayoutManager.q.length];
                }
                for (int i14 = 0; i14 < length; i14++) {
                    anchorInfo.f[i14] = spanArr[i14].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i15 = 0; i15 < i4; i15++) {
                    Span span4 = spanArr[i15];
                    span4.b();
                    int i16 = anchorInfo.f[i15];
                    span4.b = i16;
                    span4.c = i16;
                }
            }
        }
        p(recycler);
        LayoutState layoutState = this.v;
        layoutState.a = false;
        OrientationHelper orientationHelper4 = this.s;
        int iL3 = orientationHelper4.l();
        this.u = iL3 / i4;
        View.MeasureSpec.makeMeasureSpec(iL3, orientationHelper4.i());
        e1(anchorInfo.a, state);
        if (anchorInfo.c) {
            d1(-1);
            I0(recycler, layoutState, state);
            d1(1);
            layoutState.c = anchorInfo.a + layoutState.d;
            I0(recycler, layoutState, state);
        } else {
            d1(1);
            I0(recycler, layoutState, state);
            d1(-1);
            layoutState.c = anchorInfo.a + layoutState.d;
            I0(recycler, layoutState, state);
        }
        if (orientationHelper4.i() != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i17 = 0; i17 < iV3; i17++) {
                View viewU = u(i17);
                float fC = orientationHelper4.c(viewU);
                if (fC >= fMax) {
                    ((LayoutParams) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i18 = this.u;
            int iRound = Math.round(fMax * i4);
            if (orientationHelper4.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, orientationHelper4.l());
            }
            this.u = iRound / i4;
            View.MeasureSpec.makeMeasureSpec(iRound, orientationHelper4.i());
            if (this.u != i18) {
                for (int i19 = 0; i19 < iV3; i19++) {
                    View viewU2 = u(i19);
                    LayoutParams layoutParams = (LayoutParams) viewU2.getLayoutParams();
                    layoutParams.getClass();
                    boolean zT0 = T0();
                    int i20 = this.t;
                    if (zT0 && i20 == 1) {
                        int i21 = -((i4 - 1) - layoutParams.e.e);
                        viewU2.offsetLeftAndRight((this.u * i21) - (i21 * i18));
                    } else {
                        int i22 = layoutParams.e.e;
                        int i23 = this.u * i22;
                        int i24 = i22 * i18;
                        if (i20 == 1) {
                            viewU2.offsetLeftAndRight(i23 - i24);
                        } else {
                            viewU2.offsetTopAndBottom(i23 - i24);
                        }
                    }
                }
            }
        }
        if (v() <= 0) {
            z2 = true;
        } else if (this.x) {
            z2 = true;
            L0(recycler, state, true);
            M0(recycler, state, false);
        } else {
            z2 = true;
            M0(recycler, state, true);
            L0(recycler, state, false);
        }
        if (!z || state.g || this.C == 0 || v() <= 0 || S0() == null) {
            z3 = false;
        } else {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            if (G0()) {
                z3 = z2;
            } else {
                z3 = false;
            }
        }
        if (state.g) {
            anchorInfo.a();
        }
        this.D = anchorInfo.c;
        this.E = T0();
        if (z3) {
            anchorInfo.a();
            V0(recycler, state, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0046  */
    /* JADX WARN: Code duplicated, block: B:34:0x004d  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View W(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        View viewB;
        int i2;
        if (v() != 0) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || (viewB = recyclerView.B(view)) == null || this.a.c.contains(viewB)) {
                viewB = null;
            }
            if (viewB != null) {
                b1();
                int i3 = this.t;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 17) {
                            if (i != 33) {
                                if (i == 66 ? i3 == 0 : !(i != 130 || i3 != 1)) {
                                    i2 = 1;
                                }
                            } else if (i3 == 1) {
                                i2 = -1;
                            }
                            i2 = Integer.MIN_VALUE;
                        } else if (i3 == 0) {
                            i2 = -1;
                        } else {
                            i2 = Integer.MIN_VALUE;
                        }
                    } else if (i3 != 1 && T0()) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                } else if (i3 != 1 && T0()) {
                    i2 = 1;
                } else {
                    i2 = -1;
                }
                if (i2 != Integer.MIN_VALUE) {
                    LayoutParams layoutParams = (LayoutParams) viewB.getLayoutParams();
                    layoutParams.getClass();
                    Span span = layoutParams.e;
                    int iO0 = i2 == 1 ? O0() : N0();
                    e1(iO0, state);
                    d1(i2);
                    LayoutState layoutState = this.v;
                    layoutState.c = layoutState.d + iO0;
                    layoutState.b = (int) (this.r.l() * 0.33333334f);
                    layoutState.h = true;
                    layoutState.a = false;
                    I0(recycler, layoutState, state);
                    this.D = this.x;
                    View viewG = span.g(iO0, i2);
                    if (viewG != null && viewG != viewB) {
                        return viewG;
                    }
                    boolean zW0 = W0(i2);
                    Span[] spanArr = this.q;
                    int i4 = this.p;
                    if (zW0) {
                        for (int i5 = i4 - 1; i5 >= 0; i5--) {
                            View viewG2 = spanArr[i5].g(iO0, i2);
                            if (viewG2 != null && viewG2 != viewB) {
                                return viewG2;
                            }
                        }
                    } else {
                        for (int i6 = 0; i6 < i4; i6++) {
                            View viewG3 = spanArr[i6].g(iO0, i2);
                            if (viewG3 != null && viewG3 != viewB) {
                                return viewG3;
                            }
                        }
                    }
                    boolean z = (this.w ^ true) == (i2 == -1);
                    View viewQ = q(z ? span.c() : span.d());
                    if (viewQ != null && viewQ != viewB) {
                        return viewQ;
                    }
                    if (W0(i2)) {
                        for (int i7 = i4 - 1; i7 >= 0; i7--) {
                            if (i7 != span.e) {
                                View viewQ2 = q(z ? spanArr[i7].c() : spanArr[i7].d());
                                if (viewQ2 != null && viewQ2 != viewB) {
                                    return viewQ2;
                                }
                            }
                        }
                    } else {
                        for (int i8 = 0; i8 < i4; i8++) {
                            View viewQ3 = q(z ? spanArr[i8].c() : spanArr[i8].d());
                            if (viewQ3 != null && viewQ3 != viewB) {
                                return viewQ3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final boolean W0(int i) {
        if (this.t == 0) {
            return (i == -1) != this.x;
        }
        return ((i == -1) == this.x) == T0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void X(AccessibilityEvent accessibilityEvent) {
        super.X(accessibilityEvent);
        if (v() > 0) {
            View viewK0 = K0(false);
            View viewJ0 = J0(false);
            if (viewK0 == null || viewJ0 == null) {
                return;
            }
            int iL = RecyclerView.LayoutManager.L(viewK0);
            int iL2 = RecyclerView.LayoutManager.L(viewJ0);
            if (iL < iL2) {
                accessibilityEvent.setFromIndex(iL);
                accessibilityEvent.setToIndex(iL2);
            } else {
                accessibilityEvent.setFromIndex(iL2);
                accessibilityEvent.setToIndex(iL);
            }
        }
    }

    public final void X0(int i, RecyclerView.State state) {
        int iN0;
        int i2;
        if (i > 0) {
            iN0 = O0();
            i2 = 1;
        } else {
            iN0 = N0();
            i2 = -1;
        }
        LayoutState layoutState = this.v;
        layoutState.a = true;
        e1(iN0, state);
        d1(i2);
        layoutState.c = iN0 + layoutState.d;
        layoutState.b = Math.abs(i);
    }

    public final void Y0(RecyclerView.Recycler recycler, LayoutState layoutState) {
        if (!layoutState.a || layoutState.i) {
            return;
        }
        int i = layoutState.b;
        int i2 = layoutState.e;
        if (i == 0) {
            if (i2 == -1) {
                Z0(recycler, layoutState.g);
                return;
            } else {
                a1(recycler, layoutState.f);
                return;
            }
        }
        int i3 = this.p;
        Span[] spanArr = this.q;
        int i4 = 1;
        if (i2 == -1) {
            int i5 = layoutState.f;
            int iH = spanArr[0].h(i5);
            while (i4 < i3) {
                int iH2 = spanArr[i4].h(i5);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i4++;
            }
            int i6 = i5 - iH;
            int iMin = layoutState.g;
            if (i6 >= 0) {
                iMin -= Math.min(i6, layoutState.b);
            }
            Z0(recycler, iMin);
            return;
        }
        int i7 = layoutState.g;
        int iF = spanArr[0].f(i7);
        while (i4 < i3) {
            int iF2 = spanArr[i4].f(i7);
            if (iF2 < iF) {
                iF = iF2;
            }
            i4++;
        }
        int i8 = iF - layoutState.g;
        int iMin2 = layoutState.f;
        if (i8 >= 0) {
            iMin2 += Math.min(i8, layoutState.b);
        }
        a1(recycler, iMin2);
    }

    public final void Z0(RecyclerView.Recycler recycler, int i) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            OrientationHelper orientationHelper = this.r;
            if (orientationHelper.e(viewU) < i || orientationHelper.n(viewU) < i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) viewU.getLayoutParams();
            layoutParams.getClass();
            if (layoutParams.e.a.size() == 1) {
                return;
            }
            Span span = layoutParams.e;
            ArrayList arrayList = span.a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.e = null;
            if (layoutParams2.a.h() || layoutParams2.a.k()) {
                span.d -= StaggeredGridLayoutManager.this.r.c(view);
            }
            if (size == 1) {
                span.b = Integer.MIN_VALUE;
            }
            span.c = Integer.MIN_VALUE;
            o0(viewU, recycler);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF a(int i) {
        int i2 = -1;
        if (v() != 0) {
            if ((i < N0()) == this.x) {
                i2 = 1;
            }
        } else if (this.x) {
            i2 = 1;
        }
        PointF pointF = new PointF();
        if (i2 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = i2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i2;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void a0(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            Z(view, accessibilityNodeInfoCompat);
            return;
        }
        Span span = ((LayoutParams) layoutParams).e;
        if (this.t == 0) {
            accessibilityNodeInfoCompat.l(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(false, span == null ? -1 : span.e, 1, -1, -1));
        } else {
            accessibilityNodeInfoCompat.l(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(false, -1, -1, span == null ? -1 : span.e, 1));
        }
    }

    public final void a1(RecyclerView.Recycler recycler, int i) {
        while (v() > 0) {
            View viewU = u(0);
            OrientationHelper orientationHelper = this.r;
            if (orientationHelper.b(viewU) > i || orientationHelper.m(viewU) > i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) viewU.getLayoutParams();
            layoutParams.getClass();
            if (layoutParams.e.a.size() == 1) {
                return;
            }
            Span span = layoutParams.e;
            ArrayList arrayList = span.a;
            View view = (View) arrayList.remove(0);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.e = null;
            if (arrayList.size() == 0) {
                span.c = Integer.MIN_VALUE;
            }
            if (layoutParams2.a.h() || layoutParams2.a.k()) {
                span.d -= StaggeredGridLayoutManager.this.r.c(view);
            }
            span.b = Integer.MIN_VALUE;
            o0(viewU, recycler);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void b0(int i, int i2) {
        R0(i, i2, 1);
    }

    public final void b1() {
        if (this.t == 1 || !T0()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void c0() {
        LazySpanLookup lazySpanLookup = this.B;
        int[] iArr = lazySpanLookup.a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        lazySpanLookup.b = null;
        r0();
    }

    public final int c1(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        X0(i, state);
        LayoutState layoutState = this.v;
        int iI0 = I0(recycler, layoutState, state);
        if (layoutState.b >= iI0) {
            i = i < 0 ? -iI0 : iI0;
        }
        this.r.o(-i);
        this.D = this.x;
        layoutState.b = 0;
        Y0(recycler, layoutState);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean d() {
        return this.t == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void d0(int i, int i2) {
        R0(i, i2, 8);
    }

    public final void d1(int i) {
        LayoutState layoutState = this.v;
        layoutState.e = i;
        layoutState.d = this.x != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean e() {
        return this.t == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void e0(int i, int i2) {
        R0(i, i2, 2);
    }

    public final void e1(int i, RecyclerView.State state) {
        int iL;
        int iL2;
        int i2;
        LayoutState layoutState = this.v;
        boolean z = false;
        layoutState.b = 0;
        layoutState.c = i;
        RecyclerView.SmoothScroller smoothScroller = this.e;
        OrientationHelper orientationHelper = this.r;
        if (smoothScroller == null || !smoothScroller.e || (i2 = state.a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.x == (i2 < i)) {
                iL = orientationHelper.l();
                iL2 = 0;
            } else {
                iL2 = orientationHelper.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.l) {
            layoutState.g = orientationHelper.f() + iL;
            layoutState.f = -iL2;
        } else {
            layoutState.f = orientationHelper.k() - iL2;
            layoutState.g = orientationHelper.g() + iL;
        }
        layoutState.h = false;
        layoutState.a = true;
        if (orientationHelper.i() == 0 && orientationHelper.f() == 0) {
            z = true;
        }
        layoutState.i = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean f(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void f0(int i, int i2) {
        R0(i, i2, 4);
    }

    public final void f1(Span span, int i, int i2) {
        int i3 = span.d;
        int i4 = span.e;
        BitSet bitSet = this.y;
        if (i != -1) {
            int i5 = span.c;
            if (i5 == Integer.MIN_VALUE) {
                span.a();
                i5 = span.c;
            }
            if (i5 - i3 >= i2) {
                bitSet.set(i4, false);
                return;
            }
            return;
        }
        int i6 = span.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) span.a.get(0);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            span.b = StaggeredGridLayoutManager.this.r.e(view);
            layoutParams.getClass();
            i6 = span.b;
        }
        if (i6 + i3 <= i2) {
            bitSet.set(i4, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void g0(RecyclerView.Recycler recycler, RecyclerView.State state) {
        V0(recycler, state, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void h(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        LayoutState layoutState;
        int iF;
        if (this.t != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        X0(i, state);
        int[] iArr = this.J;
        int i3 = this.p;
        if (iArr == null || iArr.length < i3) {
            this.J = new int[i3];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            layoutState = this.v;
            if (i4 >= i3) {
                break;
            }
            int i6 = layoutState.d;
            Span[] spanArr = this.q;
            if (i6 == -1) {
                int i7 = layoutState.f;
                iF = i7 - spanArr[i4].h(i7);
            } else {
                iF = spanArr[i4].f(layoutState.g) - layoutState.g;
            }
            if (iF >= 0) {
                this.J[i5] = iF;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.J, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = layoutState.c;
            if (i9 < 0 || i9 >= state.b()) {
                return;
            }
            ((GapWorker.LayoutPrefetchRegistryImpl) layoutPrefetchRegistry).a(layoutState.c, this.J[i8]);
            layoutState.c += layoutState.d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void h0(RecyclerView.State state) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void i0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.F = (SavedState) parcelable;
            r0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int j(RecyclerView.State state) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return ScrollbarHelper.a(state, this.r, K0(z), J0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable j0() {
        int iH;
        int iK;
        int[] iArr;
        SavedState savedState = this.F;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.h = savedState.h;
            savedState2.f = savedState.f;
            savedState2.g = savedState.g;
            savedState2.i = savedState.i;
            savedState2.j = savedState.j;
            savedState2.k = savedState.k;
            savedState2.m = savedState.m;
            savedState2.n = savedState.n;
            savedState2.o = savedState.o;
            savedState2.l = savedState.l;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        savedState3.m = this.w;
        savedState3.n = this.D;
        savedState3.o = this.E;
        LazySpanLookup lazySpanLookup = this.B;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.a) == null) {
            savedState3.j = 0;
        } else {
            savedState3.k = iArr;
            savedState3.j = iArr.length;
            savedState3.l = lazySpanLookup.b;
        }
        if (v() <= 0) {
            savedState3.f = -1;
            savedState3.g = -1;
            savedState3.h = 0;
            return savedState3;
        }
        savedState3.f = this.D ? O0() : N0();
        View viewJ0 = this.x ? J0(true) : K0(true);
        savedState3.g = viewJ0 != null ? RecyclerView.LayoutManager.L(viewJ0) : -1;
        int i = this.p;
        savedState3.h = i;
        savedState3.i = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = this.D;
            OrientationHelper orientationHelper = this.r;
            Span[] spanArr = this.q;
            if (z) {
                iH = spanArr[i2].f(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iK = orientationHelper.g();
                    iH -= iK;
                }
            } else {
                iH = spanArr[i2].h(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iK = orientationHelper.k();
                    iH -= iK;
                }
            }
            savedState3.i[i2] = iH;
        }
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int k(RecyclerView.State state) {
        return H0(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void k0(int i) {
        if (i == 0) {
            G0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int l(RecyclerView.State state) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return ScrollbarHelper.c(state, this.r, K0(z), J0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int m(RecyclerView.State state) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return ScrollbarHelper.a(state, this.r, K0(z), J0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int n(RecyclerView.State state) {
        return H0(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int o(RecyclerView.State state) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return ScrollbarHelper.c(state, this.r, K0(z), J0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams r() {
        return this.t == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams s(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int s0(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return c1(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void t0(int i) {
        SavedState savedState = this.F;
        if (savedState != null && savedState.f != i) {
            savedState.i = null;
            savedState.h = 0;
            savedState.f = -1;
            savedState.g = -1;
        }
        this.z = i;
        this.A = Integer.MIN_VALUE;
        r0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int u0(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return c1(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int x(RecyclerView.Recycler recycler, RecyclerView.State state) {
        return this.t == 1 ? this.p : super.x(recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void x0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        int iJ = J() + I();
        int iH = H() + K();
        int i3 = this.t;
        int i4 = this.p;
        if (i3 == 1) {
            int iHeight = rect.height() + iH;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = ViewCompat.a;
            iG2 = RecyclerView.LayoutManager.g(i2, iHeight, recyclerView.getMinimumHeight());
            iG = RecyclerView.LayoutManager.g(i, (this.u * i4) + iJ, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iJ;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = ViewCompat.a;
            iG = RecyclerView.LayoutManager.g(i, iWidth, recyclerView2.getMinimumWidth());
            iG2 = RecyclerView.LayoutManager.g(i2, (this.u * i4) + iH, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iG, iG2);
    }
}
