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
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements ItemTouchHelper.ViewDropHandler, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public final AnchorInfo A;
    public final LayoutChunkResult B;
    public final int C;
    public final int[] D;
    public int p;
    public LayoutState q;
    public OrientationHelper r;
    public boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public int x;
    public int y;
    public SavedState z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AnchorInfo {
        public OrientationHelper a;
        public int b;
        public int c;
        public boolean d;
        public boolean e;

        public AnchorInfo() {
            c();
        }

        public final void a() {
            boolean z = this.d;
            OrientationHelper orientationHelper = this.a;
            this.c = z ? orientationHelper.g() : orientationHelper.k();
        }

        public final void b(View view, int i) {
            OrientationHelper orientationHelper = this.a;
            int iL = Integer.MIN_VALUE == orientationHelper.b ? 0 : orientationHelper.l() - orientationHelper.b;
            if (iL >= 0) {
                boolean z = this.d;
                OrientationHelper orientationHelper2 = this.a;
                if (z) {
                    int iB = orientationHelper2.b(view);
                    OrientationHelper orientationHelper3 = this.a;
                    this.c = (Integer.MIN_VALUE != orientationHelper3.b ? orientationHelper3.l() - orientationHelper3.b : 0) + iB;
                } else {
                    this.c = orientationHelper2.e(view);
                }
                this.b = i;
                return;
            }
            this.b = i;
            boolean z2 = this.d;
            OrientationHelper orientationHelper4 = this.a;
            if (!z2) {
                int iE = orientationHelper4.e(view);
                int iK = iE - this.a.k();
                this.c = iE;
                if (iK > 0) {
                    int iG = (this.a.g() - Math.min(0, (this.a.g() - iL) - this.a.b(view))) - (this.a.c(view) + iE);
                    if (iG < 0) {
                        this.c -= Math.min(iK, -iG);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG2 = (orientationHelper4.g() - iL) - this.a.b(view);
            this.c = this.a.g() - iG2;
            if (iG2 > 0) {
                int iC = this.c - this.a.c(view);
                int iK2 = this.a.k();
                int iMin = iC - (Math.min(this.a.e(view) - iK2, 0) + iK2);
                if (iMin < 0) {
                    this.c = Math.min(iG2, -iMin) + this.c;
                }
            }
        }

        public final void c() {
            this.b = -1;
            this.c = Integer.MIN_VALUE;
            this.d = false;
            this.e = false;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
            sb.append(this.b);
            sb.append(", mCoordinate=");
            sb.append(this.c);
            sb.append(", mLayoutFromEnd=");
            sb.append(this.d);
            sb.append(", mValid=");
            return l.q(sb, this.e, '}');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LayoutChunkResult {
        public int a;
        public boolean b;
        public boolean c;
        public boolean d;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LayoutState {
        public boolean a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public List k;
        public boolean l;

        public final void a(View view) {
            int iB;
            int size = this.k.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = ((RecyclerView.ViewHolder) this.k.get(i2)).a;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.a.h() && (iB = (layoutParams.a.b() - this.d) * this.e) >= 0 && iB < i) {
                    view2 = view3;
                    if (iB == 0) {
                        break;
                    } else {
                        i = iB;
                    }
                }
            }
            if (view2 == null) {
                this.d = -1;
            } else {
                this.d = ((RecyclerView.LayoutParams) view2.getLayoutParams()).a.b();
            }
        }

        public final View b(RecyclerView.Recycler recycler) {
            List list = this.k;
            if (list == null) {
                View view = recycler.i(Long.MAX_VALUE, this.d).a;
                this.d += this.e;
                return view;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view2 = ((RecyclerView.ViewHolder) this.k.get(i)).a;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view2.getLayoutParams();
                if (!layoutParams.a.h() && this.d == layoutParams.a.b()) {
                    a(view2);
                    return view2;
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public int f;
        public int g;
        public boolean h;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class AnonymousClass1 implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.f = parcel.readInt();
                savedState.g = parcel.readInt();
                savedState.h = parcel.readInt() == 1;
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
            parcel.writeInt(this.h ? 1 : 0);
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new AnchorInfo();
        this.B = new LayoutChunkResult();
        this.C = 2;
        this.D = new int[2];
        RecyclerView.LayoutManager.Properties propertiesM = RecyclerView.LayoutManager.M(context, attributeSet, i, i2);
        g1(propertiesM.a);
        boolean z = propertiesM.c;
        c(null);
        if (z != this.t) {
            this.t = z;
            r0();
        }
        h1(propertiesM.d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean B0() {
        if (this.m != 1073741824 && this.l != 1073741824) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                ViewGroup.LayoutParams layoutParams = u(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void D0(int i, RecyclerView recyclerView) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.a = i;
        E0(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean F0() {
        return this.z == null && this.s == this.v;
    }

    public void G0(RecyclerView.State state, int[] iArr) {
        int i;
        int iL = state.a != -1 ? this.r.l() : 0;
        if (this.q.f == -1) {
            i = 0;
        } else {
            i = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i;
    }

    public void H0(RecyclerView.State state, LayoutState layoutState, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i = layoutState.d;
        if (i < 0 || i >= state.b()) {
            return;
        }
        ((GapWorker.LayoutPrefetchRegistryImpl) layoutPrefetchRegistry).a(i, Math.max(0, layoutState.g));
    }

    public final int I0(RecyclerView.State state) {
        if (v() == 0) {
            return 0;
        }
        M0();
        OrientationHelper orientationHelper = this.r;
        boolean z = !this.w;
        return ScrollbarHelper.a(state, orientationHelper, P0(z), O0(z), this, this.w);
    }

    public final int J0(RecyclerView.State state) {
        if (v() == 0) {
            return 0;
        }
        M0();
        OrientationHelper orientationHelper = this.r;
        boolean z = !this.w;
        return ScrollbarHelper.b(state, orientationHelper, P0(z), O0(z), this, this.w, this.u);
    }

    public final int K0(RecyclerView.State state) {
        if (v() == 0) {
            return 0;
        }
        M0();
        OrientationHelper orientationHelper = this.r;
        boolean z = !this.w;
        return ScrollbarHelper.c(state, orientationHelper, P0(z), O0(z), this, this.w);
    }

    public final int L0(int i) {
        if (i == 1) {
            return (this.p != 1 && Z0()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.p != 1 && Z0()) ? -1 : 1;
        }
        if (i == 17) {
            return this.p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void M0() {
        if (this.q == null) {
            LayoutState layoutState = new LayoutState();
            layoutState.a = true;
            layoutState.h = 0;
            layoutState.i = 0;
            layoutState.k = null;
            this.q = layoutState;
        }
    }

    public final int N0(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state, boolean z) {
        int i;
        int i2 = layoutState.c;
        int i3 = layoutState.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                layoutState.g = i3 + i2;
            }
            c1(recycler, layoutState);
        }
        int i4 = layoutState.c + layoutState.h;
        while (true) {
            if ((!layoutState.l && i4 <= 0) || (i = layoutState.d) < 0 || i >= state.b()) {
                break;
            }
            LayoutChunkResult layoutChunkResult = this.B;
            layoutChunkResult.a = 0;
            layoutChunkResult.b = false;
            layoutChunkResult.c = false;
            layoutChunkResult.d = false;
            a1(recycler, state, layoutState, layoutChunkResult);
            if (!layoutChunkResult.b) {
                int i5 = layoutState.b;
                int i6 = layoutChunkResult.a;
                layoutState.b = (layoutState.f * i6) + i5;
                if (!layoutChunkResult.c || layoutState.k != null || !state.g) {
                    layoutState.c -= i6;
                    i4 -= i6;
                }
                int i7 = layoutState.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    layoutState.g = i8;
                    int i9 = layoutState.c;
                    if (i9 < 0) {
                        layoutState.g = i8 + i9;
                    }
                    c1(recycler, layoutState);
                }
                if (z && layoutChunkResult.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - layoutState.c;
    }

    public final View O0(boolean z) {
        return this.u ? T0(0, v(), z) : T0(v() - 1, -1, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean P() {
        return true;
    }

    public final View P0(boolean z) {
        return this.u ? T0(v() - 1, -1, z) : T0(0, v(), z);
    }

    public final int Q0() {
        View viewT0 = T0(0, v(), false);
        if (viewT0 == null) {
            return -1;
        }
        return RecyclerView.LayoutManager.L(viewT0);
    }

    public final int R0() {
        View viewT0 = T0(v() - 1, -1, false);
        if (viewT0 == null) {
            return -1;
        }
        return RecyclerView.LayoutManager.L(viewT0);
    }

    public final View S0(int i, int i2) {
        int i3;
        int i4;
        M0();
        if (i2 <= i && i2 >= i) {
            return u(i);
        }
        if (this.r.e(u(i)) < this.r.k()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.p == 0 ? this.c.a(i, i2, i3, i4) : this.d.a(i, i2, i3, i4);
    }

    public final View T0(int i, int i2, boolean z) {
        M0();
        int i3 = z ? 24579 : 320;
        return this.p == 0 ? this.c.a(i, i2, i3, 320) : this.d.a(i, i2, i3, 320);
    }

    public View U0(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3) {
        M0();
        int iK = this.r.k();
        int iG = this.r.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewU = u(i);
            int iL = RecyclerView.LayoutManager.L(viewU);
            if (iL >= 0 && iL < i3) {
                if (((RecyclerView.LayoutParams) viewU.getLayoutParams()).a.h()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.r.e(viewU) < iG && this.r.b(viewU) >= iK) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    public final int V0(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iG;
        int iG2 = this.r.g() - i;
        if (iG2 <= 0) {
            return 0;
        }
        int i2 = -f1(-iG2, recycler, state);
        int i3 = i + i2;
        if (!z || (iG = this.r.g() - i3) <= 0) {
            return i2;
        }
        this.r.o(iG);
        return iG + i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View W(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iL0;
        View viewS0;
        e1();
        if (v() != 0 && (iL0 = L0(i)) != Integer.MIN_VALUE) {
            M0();
            i1(iL0, (int) (this.r.l() * 0.33333334f), false, state);
            LayoutState layoutState = this.q;
            layoutState.g = Integer.MIN_VALUE;
            layoutState.a = false;
            N0(recycler, layoutState, state, true);
            boolean z = this.u;
            if (iL0 == -1) {
                viewS0 = z ? S0(v() - 1, -1) : S0(0, v());
            } else {
                viewS0 = z ? S0(0, v()) : S0(v() - 1, -1);
            }
            View viewY0 = iL0 == -1 ? Y0() : X0();
            if (!viewY0.hasFocusable()) {
                return viewS0;
            }
            if (viewS0 != null) {
                return viewY0;
            }
        }
        return null;
    }

    public final int W0(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iK;
        int iK2 = i - this.r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i2 = -f1(iK2, recycler, state);
        int i3 = i + i2;
        if (!z || (iK = i3 - this.r.k()) <= 0) {
            return i2;
        }
        this.r.o(-iK);
        return i2 - iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void X(AccessibilityEvent accessibilityEvent) {
        super.X(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(Q0());
            accessibilityEvent.setToIndex(R0());
        }
    }

    public final View X0() {
        return u(this.u ? 0 : v() - 1);
    }

    public final View Y0() {
        return u(this.u ? v() - 1 : 0);
    }

    public final boolean Z0() {
        return G() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF a(int i) {
        if (v() == 0) {
            return null;
        }
        int i2 = (i < RecyclerView.LayoutManager.L(u(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public void a1(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutState layoutState, LayoutChunkResult layoutChunkResult) {
        int i;
        int iD;
        int i2;
        int iD2;
        View viewB = layoutState.b(recycler);
        if (viewB == null) {
            layoutChunkResult.b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewB.getLayoutParams();
        List list = layoutState.k;
        boolean z = this.u;
        int i3 = layoutState.f;
        if (list == null) {
            if (z == (i3 == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (z == (i3 == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) viewB.getLayoutParams();
        Rect rectL = this.b.L(viewB);
        int i4 = rectL.left + rectL.right;
        int i5 = rectL.top + rectL.bottom;
        int iW = RecyclerView.LayoutManager.w(d(), this.n, this.l, J() + I() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams2).width);
        int iW2 = RecyclerView.LayoutManager.w(e(), this.o, this.m, H() + K() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i5, ((ViewGroup.MarginLayoutParams) layoutParams2).height);
        if (A0(viewB, iW, iW2, layoutParams2)) {
            viewB.measure(iW, iW2);
        }
        layoutChunkResult.a = this.r.c(viewB);
        if (this.p == 1) {
            if (Z0()) {
                iD2 = this.n - J();
                iD = iD2 - this.r.d(viewB);
            } else {
                int I = I();
                iD2 = this.r.d(viewB) + I;
                iD = I;
            }
            int i6 = layoutState.f;
            i2 = layoutState.b;
            int i7 = layoutChunkResult.a;
            if (i6 == -1) {
                int i8 = i2 - i7;
                i = i2;
                i2 = i8;
            } else {
                i = i7 + i2;
            }
        } else {
            int iK = K();
            int iD3 = this.r.d(viewB) + iK;
            int i9 = layoutState.f;
            int i10 = layoutState.b;
            int i11 = layoutChunkResult.a;
            if (i9 == -1) {
                int i12 = i10 - i11;
                iD2 = i10;
                i2 = iK;
                i = iD3;
                iD = i12;
            } else {
                int i13 = i10 + i11;
                i = iD3;
                iD = i10;
                i2 = iK;
                iD2 = i13;
            }
        }
        RecyclerView.LayoutManager.R(viewB, iD, i2, iD2, i);
        if (layoutParams.a.h() || layoutParams.a.k()) {
            layoutChunkResult.c = true;
        }
        layoutChunkResult.d = viewB.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void c(String str) {
        if (this.z == null) {
            super.c(str);
        }
    }

    public final void c1(RecyclerView.Recycler recycler, LayoutState layoutState) {
        if (!layoutState.a || layoutState.l) {
            return;
        }
        int i = layoutState.g;
        int i2 = layoutState.i;
        if (layoutState.f == -1) {
            int iV = v();
            if (i < 0) {
                return;
            }
            int iF = (this.r.f() - i) + i2;
            if (this.u) {
                for (int i3 = 0; i3 < iV; i3++) {
                    View viewU = u(i3);
                    if (this.r.e(viewU) < iF || this.r.n(viewU) < iF) {
                        d1(recycler, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iV - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewU2 = u(i5);
                if (this.r.e(viewU2) < iF || this.r.n(viewU2) < iF) {
                    d1(recycler, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iV2 = v();
        if (!this.u) {
            for (int i7 = 0; i7 < iV2; i7++) {
                View viewU3 = u(i7);
                if (this.r.b(viewU3) > i6 || this.r.m(viewU3) > i6) {
                    d1(recycler, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iV2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewU4 = u(i9);
            if (this.r.b(viewU4) > i6 || this.r.m(viewU4) > i6) {
                d1(recycler, i8, i9);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean d() {
        return this.p == 0;
    }

    public final void d1(RecyclerView.Recycler recycler, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View viewU = u(i);
                p0(i);
                recycler.f(viewU);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View viewU2 = u(i3);
            p0(i3);
            recycler.f(viewU2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean e() {
        return this.p == 1;
    }

    public final void e1() {
        if (this.p == 1 || !Z0()) {
            this.u = this.t;
        } else {
            this.u = !this.t;
        }
    }

    public final int f1(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (v() != 0 && i != 0) {
            M0();
            this.q.a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            i1(i2, iAbs, true, state);
            LayoutState layoutState = this.q;
            int iN0 = N0(recycler, layoutState, state, false) + layoutState.g;
            if (iN0 >= 0) {
                if (iAbs > iN0) {
                    i = i2 * iN0;
                }
                this.r.o(-i);
                this.q.j = i;
                return i;
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:123:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x020b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0221  */
    /* JADX WARN: Code duplicated, block: B:127:0x0236  */
    /* JADX WARN: Code duplicated, block: B:129:0x0240  */
    /* JADX WARN: Code duplicated, block: B:131:0x024a  */
    /* JADX WARN: Code duplicated, block: B:132:0x024c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0257  */
    /* JADX WARN: Code duplicated, block: B:137:0x0263  */
    /* JADX WARN: Code duplicated, block: B:139:0x0269  */
    /* JADX WARN: Code duplicated, block: B:141:0x0277  */
    /* JADX WARN: Code duplicated, block: B:143:0x0285  */
    /* JADX WARN: Code duplicated, block: B:145:0x028b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0290  */
    /* JADX WARN: Code duplicated, block: B:150:0x029e  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:97:0x0187  */
    /* JADX WARN: Code duplicated, block: B:98:0x018b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void g0(RecyclerView.Recycler recycler, RecyclerView.State state) {
        View focusedChild;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z;
        boolean z2;
        RecyclerView.Recycler recycler2;
        View viewU0;
        boolean z3;
        OrientationHelper orientationHelper;
        boolean zF0;
        boolean z4;
        OrientationHelper orientationHelper2;
        int iK;
        int iB;
        int iK2;
        OrientationHelper orientationHelper3;
        int iL;
        RecyclerView.LayoutParams layoutParams;
        int iB2;
        LinearLayoutManager linearLayoutManager;
        int i;
        int iE;
        LinearLayoutManager linearLayoutManager2;
        int i2;
        int i3;
        ?? r5;
        List list;
        int i4;
        int i5;
        int iV0;
        int i6;
        View viewQ;
        int iE2;
        int iG;
        int i7;
        LinearLayoutManager linearLayoutManager3 = this;
        RecyclerView.State state2 = state;
        int i8 = -1;
        if (!(linearLayoutManager3.z == null && linearLayoutManager3.x == -1) && state2.b() == 0) {
            m0(recycler);
            return;
        }
        SavedState savedState = linearLayoutManager3.z;
        if (savedState != null && (i7 = savedState.f) >= 0) {
            linearLayoutManager3.x = i7;
        }
        linearLayoutManager3.M0();
        boolean z5 = false;
        linearLayoutManager3.q.a = false;
        linearLayoutManager3.e1();
        RecyclerView recyclerView2 = linearLayoutManager3.b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || linearLayoutManager3.a.c.contains(focusedChild)) {
            focusedChild = null;
        }
        AnchorInfo anchorInfo = linearLayoutManager3.A;
        if (anchorInfo.e && linearLayoutManager3.x == -1 && linearLayoutManager3.z == null) {
            if (focusedChild != null && (linearLayoutManager3.r.e(focusedChild) >= linearLayoutManager3.r.g() || linearLayoutManager3.r.b(focusedChild) <= linearLayoutManager3.r.k())) {
                anchorInfo.b(focusedChild, RecyclerView.LayoutManager.L(focusedChild));
            }
            recycler2 = recycler;
            linearLayoutManager2 = linearLayoutManager3;
        } else {
            anchorInfo.c();
            anchorInfo.d = linearLayoutManager3.u ^ linearLayoutManager3.v;
            if (!state2.g && (i = linearLayoutManager3.x) != -1) {
                if (i < 0 || i >= state2.b()) {
                    linearLayoutManager3.x = -1;
                    linearLayoutManager3.y = Integer.MIN_VALUE;
                    if (linearLayoutManager3.v() != 0) {
                        recyclerView = linearLayoutManager3.b;
                        if (recyclerView != null) {
                            focusedChild2 = null;
                        } else {
                            focusedChild2 = null;
                        }
                        if (focusedChild2 != null) {
                            layoutParams = (RecyclerView.LayoutParams) focusedChild2.getLayoutParams();
                            if (layoutParams.a.h()) {
                            }
                        }
                        if (linearLayoutManager3.s != linearLayoutManager3.v) {
                            recycler2 = recycler;
                        } else {
                            z = anchorInfo.d;
                            z2 = linearLayoutManager3.u;
                            if (z) {
                                if (z2) {
                                    viewU0 = linearLayoutManager3.U0(recycler, state2, 0, linearLayoutManager3.v(), state2.b());
                                } else {
                                    viewU0 = U0(recycler, state, v() - 1, -1, state.b());
                                }
                                linearLayoutManager3 = this;
                                recycler2 = recycler;
                                state2 = state;
                            } else if (z2) {
                                LinearLayoutManager linearLayoutManager4 = this;
                                recycler2 = recycler;
                                state2 = state;
                                viewU0 = linearLayoutManager4.U0(recycler2, state2, v() - 1, -1, state.b());
                                linearLayoutManager3 = linearLayoutManager4;
                            } else {
                                LinearLayoutManager linearLayoutManager5 = this;
                                recycler2 = recycler;
                                state2 = state;
                                viewU0 = linearLayoutManager5.U0(recycler2, state2, 0, v(), state.b());
                                linearLayoutManager3 = linearLayoutManager5;
                            }
                            if (viewU0 != null) {
                                int iL2 = RecyclerView.LayoutManager.L(viewU0);
                                z3 = anchorInfo.d;
                                orientationHelper = anchorInfo.a;
                                if (z3) {
                                    int iB3 = orientationHelper.b(viewU0);
                                    orientationHelper3 = anchorInfo.a;
                                    if (Integer.MIN_VALUE == orientationHelper3.b) {
                                        iL = 0;
                                    } else {
                                        iL = orientationHelper3.l() - orientationHelper3.b;
                                    }
                                    anchorInfo.c = iL + iB3;
                                } else {
                                    anchorInfo.c = orientationHelper.e(viewU0);
                                }
                                anchorInfo.b = iL2;
                                linearLayoutManager = linearLayoutManager3;
                                if (!state2.g) {
                                    zF0 = linearLayoutManager3.F0();
                                    linearLayoutManager = linearLayoutManager3;
                                    if (zF0) {
                                        if (linearLayoutManager3.r.e(viewU0) < linearLayoutManager3.r.g()) {
                                            iB = linearLayoutManager3.r.b(viewU0);
                                            iK2 = linearLayoutManager3.r.k();
                                            linearLayoutManager = linearLayoutManager3;
                                            if (iB < iK2) {
                                                z4 = anchorInfo.d;
                                                orientationHelper2 = linearLayoutManager3.r;
                                                if (z4) {
                                                    iK = orientationHelper2.g();
                                                } else {
                                                    iK = orientationHelper2.k();
                                                }
                                                anchorInfo.c = iK;
                                                linearLayoutManager = linearLayoutManager3;
                                            }
                                        } else {
                                            z4 = anchorInfo.d;
                                            orientationHelper2 = linearLayoutManager3.r;
                                            if (z4) {
                                                iK = orientationHelper2.g();
                                            } else {
                                                iK = orientationHelper2.k();
                                            }
                                            anchorInfo.c = iK;
                                            linearLayoutManager = linearLayoutManager3;
                                        }
                                    }
                                }
                            }
                        }
                        anchorInfo.a();
                        if (linearLayoutManager3.v) {
                            iB2 = state2.b() - 1;
                        } else {
                            iB2 = 0;
                        }
                        anchorInfo.b = iB2;
                        linearLayoutManager = linearLayoutManager3;
                    } else {
                        recycler2 = recycler;
                        anchorInfo.a();
                        if (linearLayoutManager3.v) {
                            iB2 = state2.b() - 1;
                        } else {
                            iB2 = 0;
                        }
                        anchorInfo.b = iB2;
                        linearLayoutManager = linearLayoutManager3;
                    }
                } else {
                    int i9 = linearLayoutManager3.x;
                    anchorInfo.b = i9;
                    SavedState savedState2 = linearLayoutManager3.z;
                    if (savedState2 != null && savedState2.f >= 0) {
                        boolean z6 = savedState2.h;
                        anchorInfo.d = z6;
                        OrientationHelper orientationHelper4 = linearLayoutManager3.r;
                        if (z6) {
                            anchorInfo.c = orientationHelper4.g() - linearLayoutManager3.z.g;
                        } else {
                            anchorInfo.c = orientationHelper4.k() + linearLayoutManager3.z.g;
                        }
                    } else if (linearLayoutManager3.y == Integer.MIN_VALUE) {
                        View viewQ2 = linearLayoutManager3.q(i9);
                        if (viewQ2 == null) {
                            if (linearLayoutManager3.v() > 0) {
                                anchorInfo.d = (linearLayoutManager3.x < RecyclerView.LayoutManager.L(linearLayoutManager3.u(0))) == linearLayoutManager3.u;
                            }
                            anchorInfo.a();
                        } else if (linearLayoutManager3.r.c(viewQ2) > linearLayoutManager3.r.l()) {
                            anchorInfo.a();
                        } else {
                            int iE3 = linearLayoutManager3.r.e(viewQ2) - linearLayoutManager3.r.k();
                            OrientationHelper orientationHelper5 = linearLayoutManager3.r;
                            if (iE3 < 0) {
                                anchorInfo.c = orientationHelper5.k();
                                anchorInfo.d = false;
                            } else if (orientationHelper5.g() - linearLayoutManager3.r.b(viewQ2) < 0) {
                                anchorInfo.c = linearLayoutManager3.r.g();
                                anchorInfo.d = true;
                            } else {
                                boolean z7 = anchorInfo.d;
                                OrientationHelper orientationHelper6 = linearLayoutManager3.r;
                                if (z7) {
                                    int iB4 = orientationHelper6.b(viewQ2);
                                    OrientationHelper orientationHelper7 = linearLayoutManager3.r;
                                    iE = (Integer.MIN_VALUE == orientationHelper7.b ? 0 : orientationHelper7.l() - orientationHelper7.b) + iB4;
                                } else {
                                    iE = orientationHelper6.e(viewQ2);
                                }
                                anchorInfo.c = iE;
                            }
                        }
                    } else {
                        boolean z8 = linearLayoutManager3.u;
                        anchorInfo.d = z8;
                        OrientationHelper orientationHelper8 = linearLayoutManager3.r;
                        if (z8) {
                            anchorInfo.c = orientationHelper8.g() - linearLayoutManager3.y;
                        } else {
                            anchorInfo.c = orientationHelper8.k() + linearLayoutManager3.y;
                        }
                    }
                }
                recycler2 = recycler;
                linearLayoutManager = linearLayoutManager3;
            } else if (linearLayoutManager3.v() != 0) {
                recyclerView = linearLayoutManager3.b;
                if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || linearLayoutManager3.a.c.contains(focusedChild2)) {
                    focusedChild2 = null;
                }
                if (focusedChild2 != null) {
                    layoutParams = (RecyclerView.LayoutParams) focusedChild2.getLayoutParams();
                    if (layoutParams.a.h() && layoutParams.a.b() >= 0 && layoutParams.a.b() < state2.b()) {
                        anchorInfo.b(focusedChild2, RecyclerView.LayoutManager.L(focusedChild2));
                        recycler2 = recycler;
                        linearLayoutManager = linearLayoutManager3;
                    }
                }
                if (linearLayoutManager3.s != linearLayoutManager3.v) {
                    recycler2 = recycler;
                } else {
                    z = anchorInfo.d;
                    z2 = linearLayoutManager3.u;
                    if (z) {
                        if (z2) {
                            viewU0 = linearLayoutManager3.U0(recycler, state2, 0, linearLayoutManager3.v(), state2.b());
                        } else {
                            viewU0 = U0(recycler, state, v() - 1, -1, state.b());
                        }
                        linearLayoutManager3 = this;
                        recycler2 = recycler;
                        state2 = state;
                    } else if (z2) {
                        LinearLayoutManager linearLayoutManager6 = this;
                        recycler2 = recycler;
                        state2 = state;
                        viewU0 = linearLayoutManager6.U0(recycler2, state2, v() - 1, -1, state.b());
                        linearLayoutManager3 = linearLayoutManager6;
                    } else {
                        LinearLayoutManager linearLayoutManager7 = this;
                        recycler2 = recycler;
                        state2 = state;
                        viewU0 = linearLayoutManager7.U0(recycler2, state2, 0, v(), state.b());
                        linearLayoutManager3 = linearLayoutManager7;
                    }
                    if (viewU0 != null) {
                        int iL3 = RecyclerView.LayoutManager.L(viewU0);
                        z3 = anchorInfo.d;
                        orientationHelper = anchorInfo.a;
                        if (z3) {
                            int iB5 = orientationHelper.b(viewU0);
                            orientationHelper3 = anchorInfo.a;
                            if (Integer.MIN_VALUE == orientationHelper3.b) {
                                iL = 0;
                            } else {
                                iL = orientationHelper3.l() - orientationHelper3.b;
                            }
                            anchorInfo.c = iL + iB5;
                        } else {
                            anchorInfo.c = orientationHelper.e(viewU0);
                        }
                        anchorInfo.b = iL3;
                        linearLayoutManager = linearLayoutManager3;
                        if (!state2.g) {
                            zF0 = linearLayoutManager3.F0();
                            linearLayoutManager = linearLayoutManager3;
                            if (zF0) {
                                if (linearLayoutManager3.r.e(viewU0) < linearLayoutManager3.r.g()) {
                                    iB = linearLayoutManager3.r.b(viewU0);
                                    iK2 = linearLayoutManager3.r.k();
                                    linearLayoutManager = linearLayoutManager3;
                                    if (iB < iK2) {
                                        z4 = anchorInfo.d;
                                        orientationHelper2 = linearLayoutManager3.r;
                                        if (z4) {
                                            iK = orientationHelper2.g();
                                        } else {
                                            iK = orientationHelper2.k();
                                        }
                                        anchorInfo.c = iK;
                                        linearLayoutManager = linearLayoutManager3;
                                    }
                                } else {
                                    z4 = anchorInfo.d;
                                    orientationHelper2 = linearLayoutManager3.r;
                                    if (z4) {
                                        iK = orientationHelper2.g();
                                    } else {
                                        iK = orientationHelper2.k();
                                    }
                                    anchorInfo.c = iK;
                                    linearLayoutManager = linearLayoutManager3;
                                }
                            }
                        }
                    }
                }
                anchorInfo.a();
                if (linearLayoutManager3.v) {
                    iB2 = state2.b() - 1;
                } else {
                    iB2 = 0;
                }
                anchorInfo.b = iB2;
                linearLayoutManager = linearLayoutManager3;
            } else {
                recycler2 = recycler;
                anchorInfo.a();
                if (linearLayoutManager3.v) {
                    iB2 = state2.b() - 1;
                } else {
                    iB2 = 0;
                }
                anchorInfo.b = iB2;
                linearLayoutManager = linearLayoutManager3;
            }
            anchorInfo.e = true;
            linearLayoutManager2 = linearLayoutManager;
        }
        LayoutState layoutState = linearLayoutManager2.q;
        layoutState.f = layoutState.j >= 0 ? 1 : -1;
        int[] iArr = linearLayoutManager2.D;
        iArr[0] = 0;
        iArr[1] = 0;
        linearLayoutManager2.G0(state2, iArr);
        int iK3 = linearLayoutManager2.r.k() + Math.max(0, iArr[0]);
        int iH = linearLayoutManager2.r.h() + Math.max(0, iArr[1]);
        if (state2.g && (i6 = linearLayoutManager2.x) != -1 && linearLayoutManager2.y != Integer.MIN_VALUE && (viewQ = linearLayoutManager2.q(i6)) != null) {
            boolean z9 = linearLayoutManager2.u;
            OrientationHelper orientationHelper9 = linearLayoutManager2.r;
            if (z9) {
                iG = orientationHelper9.g() - linearLayoutManager2.r.b(viewQ);
                iE2 = linearLayoutManager2.y;
            } else {
                iE2 = orientationHelper9.e(viewQ) - linearLayoutManager2.r.k();
                iG = linearLayoutManager2.y;
            }
            int i10 = iG - iE2;
            if (i10 > 0) {
                iK3 += i10;
            } else {
                iH -= i10;
            }
        }
        boolean z10 = anchorInfo.d;
        boolean z11 = linearLayoutManager2.u;
        if (!z10 ? !z11 : z11) {
            i8 = 1;
        }
        linearLayoutManager2.b1(recycler2, state2, anchorInfo, i8);
        p(recycler);
        linearLayoutManager2.q.l = linearLayoutManager2.r.i() == 0 && linearLayoutManager2.r.f() == 0;
        linearLayoutManager2.q.getClass();
        linearLayoutManager2.q.i = 0;
        boolean z12 = anchorInfo.d;
        int i11 = anchorInfo.b;
        if (z12) {
            linearLayoutManager2.k1(i11, anchorInfo.c);
            LayoutState layoutState2 = linearLayoutManager2.q;
            layoutState2.h = iK3;
            linearLayoutManager2.N0(recycler2, layoutState2, state2, false);
            LayoutState layoutState3 = linearLayoutManager2.q;
            i3 = layoutState3.b;
            int i12 = layoutState3.d;
            int i13 = layoutState3.c;
            if (i13 > 0) {
                iH += i13;
            }
            linearLayoutManager2.j1(anchorInfo.b, anchorInfo.c);
            LayoutState layoutState4 = linearLayoutManager2.q;
            layoutState4.h = iH;
            layoutState4.d += layoutState4.e;
            linearLayoutManager2.N0(recycler2, layoutState4, state2, false);
            LayoutState layoutState5 = linearLayoutManager2.q;
            i2 = layoutState5.b;
            int i14 = layoutState5.c;
            if (i14 > 0) {
                linearLayoutManager2.k1(i12, i3);
                LayoutState layoutState6 = linearLayoutManager2.q;
                layoutState6.h = i14;
                linearLayoutManager2.N0(recycler2, layoutState6, state2, false);
                i3 = linearLayoutManager2.q.b;
            }
        } else {
            linearLayoutManager2.j1(i11, anchorInfo.c);
            LayoutState layoutState7 = linearLayoutManager2.q;
            layoutState7.h = iH;
            linearLayoutManager2.N0(recycler2, layoutState7, state2, false);
            LayoutState layoutState8 = linearLayoutManager2.q;
            i2 = layoutState8.b;
            int i15 = layoutState8.d;
            int i16 = layoutState8.c;
            if (i16 > 0) {
                iK3 += i16;
            }
            linearLayoutManager2.k1(anchorInfo.b, anchorInfo.c);
            LayoutState layoutState9 = linearLayoutManager2.q;
            layoutState9.h = iK3;
            layoutState9.d += layoutState9.e;
            linearLayoutManager2.N0(recycler2, layoutState9, state2, false);
            LayoutState layoutState10 = linearLayoutManager2.q;
            i3 = layoutState10.b;
            int i17 = layoutState10.c;
            if (i17 > 0) {
                linearLayoutManager2.j1(i15, i2);
                LayoutState layoutState11 = linearLayoutManager2.q;
                layoutState11.h = i17;
                linearLayoutManager2.N0(recycler2, layoutState11, state2, false);
                i2 = linearLayoutManager2.q.b;
            }
        }
        if (linearLayoutManager2.v() > 0) {
            if (linearLayoutManager2.u ^ linearLayoutManager2.v) {
                int iV1 = linearLayoutManager2.V0(i2, recycler2, state2, true);
                i4 = i3 + iV1;
                i5 = i2 + iV1;
                iV0 = linearLayoutManager2.W0(i4, recycler2, state2, false);
            } else {
                int iW0 = linearLayoutManager2.W0(i3, recycler2, state2, true);
                i4 = i3 + iW0;
                i5 = i2 + iW0;
                iV0 = linearLayoutManager2.V0(i5, recycler2, state2, false);
            }
            i3 = i4 + iV0;
            i2 = i5 + iV0;
        }
        if (state2.k && linearLayoutManager2.v() != 0 && !state2.g && linearLayoutManager2.F0()) {
            List list2 = recycler2.d;
            int size = list2.size();
            int iL4 = RecyclerView.LayoutManager.L(linearLayoutManager2.u(0));
            int i18 = 0;
            int iC = 0;
            int iC2 = 0;
            while (i18 < size) {
                RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) list2.get(i18);
                boolean zH = viewHolder.h();
                View view = viewHolder.a;
                if (!zH) {
                    boolean z13 = viewHolder.b() < iL4 ? true : z5;
                    boolean z14 = linearLayoutManager2.u;
                    OrientationHelper orientationHelper10 = linearLayoutManager2.r;
                    if (z13 != z14) {
                        iC += orientationHelper10.c(view);
                    } else {
                        iC2 += orientationHelper10.c(view);
                    }
                }
                i18++;
                z5 = false;
            }
            linearLayoutManager2.q.k = list2;
            if (iC > 0) {
                linearLayoutManager2.k1(RecyclerView.LayoutManager.L(linearLayoutManager2.Y0()), i3);
                LayoutState layoutState12 = linearLayoutManager2.q;
                layoutState12.h = iC;
                r5 = 0;
                layoutState12.c = 0;
                layoutState12.a(null);
                linearLayoutManager2.N0(recycler2, linearLayoutManager2.q, state2, false);
            } else {
                r5 = 0;
            }
            if (iC2 > 0) {
                linearLayoutManager2.j1(RecyclerView.LayoutManager.L(linearLayoutManager2.X0()), i2);
                LayoutState layoutState13 = linearLayoutManager2.q;
                layoutState13.h = iC2;
                layoutState13.c = r5;
                list = null;
                layoutState13.a(null);
                linearLayoutManager2.N0(recycler2, linearLayoutManager2.q, state2, r5);
            } else {
                list = null;
            }
            linearLayoutManager2.q.k = list;
        }
        if (state2.g) {
            anchorInfo.c();
        } else {
            OrientationHelper orientationHelper11 = linearLayoutManager2.r;
            orientationHelper11.b = orientationHelper11.l();
        }
        linearLayoutManager2.s = linearLayoutManager2.v;
    }

    public final void g1(int i) {
        if (i != 0 && i != 1) {
            j.x(wa.e(i, "invalid orientation:"));
            return;
        }
        c(null);
        if (i != this.p || this.r == null) {
            OrientationHelper orientationHelperA = OrientationHelper.a(this, i);
            this.r = orientationHelperA;
            this.A.a = orientationHelperA;
            this.p = i;
            r0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void h(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        if (this.p != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        M0();
        i1(i > 0 ? 1 : -1, Math.abs(i), true, state);
        H0(state, this.q, layoutPrefetchRegistry);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void h0(RecyclerView.State state) {
        this.z = null;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.A.c();
    }

    public void h1(boolean z) {
        c(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        r0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void i(int i, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        boolean z;
        int i2;
        SavedState savedState = this.z;
        if (savedState == null || (i2 = savedState.f) < 0) {
            e1();
            z = this.u;
            i2 = this.x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = savedState.h;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.C && i2 >= 0 && i2 < i; i4++) {
            ((GapWorker.LayoutPrefetchRegistryImpl) layoutPrefetchRegistry).a(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void i0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.z = (SavedState) parcelable;
            r0();
        }
    }

    public final void i1(int i, int i2, boolean z, RecyclerView.State state) {
        int iK;
        this.q.l = this.r.i() == 0 && this.r.f() == 0;
        this.q.f = i;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        G0(state, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        LayoutState layoutState = this.q;
        int i3 = z2 ? iMax2 : iMax;
        layoutState.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        layoutState.i = iMax;
        if (z2) {
            layoutState.h = this.r.h() + i3;
            View viewX0 = X0();
            LayoutState layoutState2 = this.q;
            layoutState2.e = this.u ? -1 : 1;
            int iL = RecyclerView.LayoutManager.L(viewX0);
            LayoutState layoutState3 = this.q;
            layoutState2.d = iL + layoutState3.e;
            layoutState3.b = this.r.b(viewX0);
            iK = this.r.b(viewX0) - this.r.g();
        } else {
            View viewY0 = Y0();
            LayoutState layoutState4 = this.q;
            layoutState4.h = this.r.k() + layoutState4.h;
            LayoutState layoutState5 = this.q;
            layoutState5.e = this.u ? 1 : -1;
            int iL2 = RecyclerView.LayoutManager.L(viewY0);
            LayoutState layoutState6 = this.q;
            layoutState5.d = iL2 + layoutState6.e;
            layoutState6.b = this.r.e(viewY0);
            iK = (-this.r.e(viewY0)) + this.r.k();
        }
        LayoutState layoutState7 = this.q;
        layoutState7.c = i2;
        if (z) {
            layoutState7.c = i2 - iK;
        }
        layoutState7.g = iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int j(RecyclerView.State state) {
        return I0(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable j0() {
        SavedState savedState = this.z;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.f = savedState.f;
            savedState2.g = savedState.g;
            savedState2.h = savedState.h;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (v() <= 0) {
            savedState3.f = -1;
            return savedState3;
        }
        M0();
        boolean z = this.s ^ this.u;
        savedState3.h = z;
        if (z) {
            View viewX0 = X0();
            savedState3.g = this.r.g() - this.r.b(viewX0);
            savedState3.f = RecyclerView.LayoutManager.L(viewX0);
            return savedState3;
        }
        View viewY0 = Y0();
        savedState3.f = RecyclerView.LayoutManager.L(viewY0);
        savedState3.g = this.r.e(viewY0) - this.r.k();
        return savedState3;
    }

    public final void j1(int i, int i2) {
        this.q.c = this.r.g() - i2;
        LayoutState layoutState = this.q;
        layoutState.e = this.u ? -1 : 1;
        layoutState.d = i;
        layoutState.f = 1;
        layoutState.b = i2;
        layoutState.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int k(RecyclerView.State state) {
        return J0(state);
    }

    public final void k1(int i, int i2) {
        this.q.c = i2 - this.r.k();
        LayoutState layoutState = this.q;
        layoutState.d = i;
        layoutState.e = this.u ? 1 : -1;
        layoutState.f = -1;
        layoutState.b = i2;
        layoutState.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int l(RecyclerView.State state) {
        return K0(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int m(RecyclerView.State state) {
        return I0(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int n(RecyclerView.State state) {
        return J0(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int o(RecyclerView.State state) {
        return K0(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View q(int i) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iL = i - RecyclerView.LayoutManager.L(u(0));
        if (iL >= 0 && iL < iV) {
            View viewU = u(iL);
            if (RecyclerView.LayoutManager.L(viewU) == i) {
                return viewU;
            }
        }
        return super.q(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams r() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int s0(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.p == 1) {
            return 0;
        }
        return f1(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void t0(int i) {
        this.x = i;
        this.y = Integer.MIN_VALUE;
        SavedState savedState = this.z;
        if (savedState != null) {
            savedState.f = -1;
        }
        r0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int u0(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.p == 0) {
            return 0;
        }
        return f1(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void V(RecyclerView recyclerView) {
    }

    public LinearLayoutManager(int i) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new AnchorInfo();
        this.B = new LayoutChunkResult();
        this.C = 2;
        this.D = new int[2];
        g1(i);
        c(null);
        if (this.t) {
            this.t = false;
            r0();
        }
    }

    public void b1(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo, int i) {
    }
}
