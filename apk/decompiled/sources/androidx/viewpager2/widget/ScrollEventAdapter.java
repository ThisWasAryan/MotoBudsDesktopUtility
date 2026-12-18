package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.j;
import defpackage.wa;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class ScrollEventAdapter extends RecyclerView.OnScrollListener {
    public ViewPager2.OnPageChangeCallback a;
    public final ViewPager2 b;
    public final RecyclerView c;
    public final LinearLayoutManager d;
    public int e;
    public int f;
    public final ScrollEventValues g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ScrollEventValues {
        public int a;
        public float b;
        public int c;
    }

    public ScrollEventAdapter(ViewPager2 viewPager2) {
        this.b = viewPager2;
        RecyclerView recyclerView = viewPager2.o;
        this.c = recyclerView;
        this.d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.g = new ScrollEventValues();
        e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void a(int i, RecyclerView recyclerView) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback;
        int i2 = this.e;
        if (!(i2 == 1 && this.f == 1) && i == 1) {
            this.e = 1;
            int i3 = this.i;
            if (i3 != -1) {
                this.h = i3;
                this.i = -1;
            } else if (this.h == -1) {
                this.h = this.d.Q0();
            }
            d(1);
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 2) {
            if (this.k) {
                d(2);
                this.j = true;
                return;
            }
            return;
        }
        ScrollEventValues scrollEventValues = this.g;
        if ((i2 == 1 || i2 == 4) && i == 0) {
            f();
            if (!this.k) {
                int i4 = scrollEventValues.a;
                if (i4 != -1 && (onPageChangeCallback = this.a) != null) {
                    onPageChangeCallback.b(0.0f, i4, 0);
                }
            } else if (scrollEventValues.c == 0) {
                int i5 = this.h;
                int i6 = scrollEventValues.a;
                if (i5 != i6) {
                    c(i6);
                }
            }
            d(0);
            e();
        }
        if (this.e == 2 && i == 0 && this.l) {
            f();
            if (scrollEventValues.c == 0) {
                int i7 = this.i;
                int i8 = scrollEventValues.a;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    c(i8);
                }
                d(0);
                e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        this.k = true;
        f();
        boolean z = this.j;
        ScrollEventValues scrollEventValues = this.g;
        if (z) {
            this.j = false;
            if (i2 <= 0) {
                if (i2 == 0) {
                    if ((i < 0) == (this.b.l.G() == 1)) {
                        if (scrollEventValues.c != 0) {
                            i3 = scrollEventValues.a + 1;
                        }
                    }
                }
                i3 = scrollEventValues.a;
            } else if (scrollEventValues.c != 0) {
                i3 = scrollEventValues.a + 1;
            } else {
                i3 = scrollEventValues.a;
            }
            this.i = i3;
            if (this.h != i3) {
                c(i3);
            }
        } else if (this.e == 0) {
            int i4 = scrollEventValues.a;
            if (i4 == -1) {
                i4 = 0;
            }
            c(i4);
        }
        int i5 = scrollEventValues.a;
        if (i5 == -1) {
            i5 = 0;
        }
        float f = scrollEventValues.b;
        int i6 = scrollEventValues.c;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.a;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.b(f, i5, i6);
        }
        int i7 = scrollEventValues.a;
        int i8 = this.i;
        if ((i7 == i8 || i8 == -1) && scrollEventValues.c == 0 && this.f != 1) {
            d(0);
            e();
        }
    }

    public final void c(int i) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.a;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.c(i);
        }
    }

    public final void d(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.a;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.a(i);
        }
    }

    public final void e() {
        this.e = 0;
        this.f = 0;
        ScrollEventValues scrollEventValues = this.g;
        scrollEventValues.a = -1;
        scrollEventValues.b = 0.0f;
        scrollEventValues.c = 0;
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.l = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    /* JADX WARN: Code duplicated, block: B:65:0x013c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146 A[LOOP:2: B:64:0x013a->B:67:0x0146, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0149 A[SYNTHETIC] */
    public final void f() {
        int top;
        int iV;
        int top2;
        int i;
        int bottom;
        int i2;
        LinearLayoutManager linearLayoutManager = this.d;
        int iQ0 = linearLayoutManager.Q0();
        ScrollEventValues scrollEventValues = this.g;
        scrollEventValues.a = iQ0;
        if (iQ0 == -1) {
            scrollEventValues.a = -1;
            scrollEventValues.b = 0.0f;
            scrollEventValues.c = 0;
            return;
        }
        View viewQ = linearLayoutManager.q(iQ0);
        if (viewQ == null) {
            scrollEventValues.a = -1;
            scrollEventValues.b = 0.0f;
            scrollEventValues.c = 0;
            return;
        }
        int i3 = ((RecyclerView.LayoutParams) viewQ.getLayoutParams()).b.left;
        int i4 = ((RecyclerView.LayoutParams) viewQ.getLayoutParams()).b.right;
        int i5 = ((RecyclerView.LayoutParams) viewQ.getLayoutParams()).b.top;
        int i6 = ((RecyclerView.LayoutParams) viewQ.getLayoutParams()).b.bottom;
        ViewGroup.LayoutParams layoutParams = viewQ.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i3 += marginLayoutParams.leftMargin;
            i4 += marginLayoutParams.rightMargin;
            i5 += marginLayoutParams.topMargin;
            i6 += marginLayoutParams.bottomMargin;
        }
        int height = viewQ.getHeight() + i5 + i6;
        int width = viewQ.getWidth() + i3 + i4;
        int i7 = linearLayoutManager.p;
        RecyclerView recyclerView = this.c;
        if (i7 == 0) {
            top = (viewQ.getLeft() - i3) - recyclerView.getPaddingLeft();
            if (this.b.l.G() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewQ.getTop() - i5) - recyclerView.getPaddingTop();
        }
        int i8 = -top;
        scrollEventValues.c = i8;
        if (i8 >= 0) {
            scrollEventValues.b = height != 0 ? i8 / height : 0.0f;
            return;
        }
        int iV2 = linearLayoutManager.v();
        if (iV2 != 0) {
            boolean z = linearLayoutManager.p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iV2, 2);
            for (int i9 = 0; i9 < iV2; i9++) {
                View viewU = linearLayoutManager.u(i9);
                if (viewU == null) {
                    j.m("null view contained in the view hierarchy");
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = viewU.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : AnimateLayoutChangeDetector.a;
                int[] iArr2 = iArr[i9];
                if (z) {
                    top2 = viewU.getLeft();
                    i = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewU.getTop();
                    i = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i;
                int[] iArr3 = iArr[i9];
                if (z) {
                    bottom = viewU.getRight();
                    i2 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewU.getBottom();
                    i2 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i2;
            }
            Arrays.sort(iArr, new AnimateLayoutChangeDetector.AnonymousClass1());
            int i10 = 1;
            while (true) {
                if (i10 >= iV2) {
                    int[] iArr4 = iArr[0];
                    int i11 = iArr4[1];
                    int i12 = iArr4[0];
                    int i13 = i11 - i12;
                    if (i12 <= 0 && iArr[iV2 - 1][1] >= i13) {
                        if (linearLayoutManager.v() <= 1) {
                        }
                    }
                } else if (iArr[i10 - 1][1] == iArr[i10][0]) {
                    i10++;
                }
                iV = linearLayoutManager.v();
                for (int i14 = 0; i14 < iV; i14++) {
                    if (!AnimateLayoutChangeDetector.a(linearLayoutManager.u(i14))) {
                        j.m("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                        return;
                    }
                }
            }
        } else if (linearLayoutManager.v() <= 1) {
            iV = linearLayoutManager.v();
            while (i14 < iV) {
                if (!AnimateLayoutChangeDetector.a(linearLayoutManager.u(i14))) {
                    j.m("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    return;
                }
            }
        }
        Locale locale = Locale.US;
        j.m(wa.e(scrollEventValues.c, "Page can only be offset by a positive amount, not by "));
    }
}
