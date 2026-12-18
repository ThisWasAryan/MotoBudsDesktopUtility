package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import defpackage.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class GapWorker implements Runnable {
    public static final ThreadLocal j = new ThreadLocal();
    public static final Comparator k = new AnonymousClass1();
    public ArrayList f;
    public long g;
    public long h;
    public ArrayList i;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GapWorker$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AnonymousClass1 implements Comparator<Task> {
        @Override // java.util.Comparator
        public final int compare(Task task, Task task2) {
            Task task3 = task;
            Task task4 = task2;
            RecyclerView recyclerView = task3.d;
            if ((recyclerView == null) == (task4.d == null)) {
                boolean z = task3.a;
                if (z == task4.a) {
                    int i = task4.b - task3.b;
                    if (i != 0) {
                        return i;
                    }
                    int i2 = task3.c - task4.c;
                    if (i2 != 0) {
                        return i2;
                    }
                    return 0;
                }
                if (z) {
                    return -1;
                }
            } else if (recyclerView != null) {
                return -1;
            }
            return 1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SuppressLint({"VisibleForTests"})
    public static class LayoutPrefetchRegistryImpl implements RecyclerView.LayoutManager.LayoutPrefetchRegistry {
        public int a;
        public int b;
        public int[] c;
        public int d;

        public final void a(int i, int i2) {
            if (i < 0) {
                j.x("Layout positions must be non-negative");
                return;
            }
            if (i2 < 0) {
                j.x("Pixel distance must be non-negative");
                return;
            }
            int i3 = this.d;
            int i4 = i3 * 2;
            int[] iArr = this.c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[i3 * 4];
                this.c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.c;
            iArr4[i4] = i;
            iArr4[i4 + 1] = i2;
            this.d++;
        }

        public final void b(RecyclerView recyclerView, boolean z) {
            this.d = 0;
            int[] iArr = this.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.r;
            if (recyclerView.q == null || layoutManager == null || !layoutManager.i) {
                return;
            }
            if (z) {
                if (!recyclerView.i.g()) {
                    layoutManager.i(recyclerView.q.e(), this);
                }
            } else if (!recyclerView.N()) {
                layoutManager.h(this.a, this.b, recyclerView.l0, this);
            }
            int i = this.d;
            if (i > layoutManager.j) {
                layoutManager.j = i;
                layoutManager.k = z;
                recyclerView.g.k();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Task {
        public boolean a;
        public int b;
        public int c;
        public RecyclerView d;
        public int e;
    }

    public static RecyclerView.ViewHolder c(RecyclerView recyclerView, int i, long j2) {
        int childCount = RecyclerView.this.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView.ViewHolder viewHolderJ = RecyclerView.J(RecyclerView.this.getChildAt(i2));
            if (viewHolderJ.c == i && !viewHolderJ.f()) {
                return null;
            }
        }
        RecyclerView.Recycler recycler = recyclerView.g;
        try {
            recyclerView.T();
            RecyclerView.ViewHolder viewHolderI = recycler.i(j2, i);
            if (viewHolderI != null) {
                if (!viewHolderI.e() || viewHolderI.f()) {
                    recycler.a(viewHolderI, false);
                } else {
                    recycler.f(viewHolderI.a);
                }
            }
            return viewHolderI;
        } finally {
            recyclerView.U(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.w && this.g == 0) {
            this.g = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView.k0;
        layoutPrefetchRegistryImpl.a = i;
        layoutPrefetchRegistryImpl.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    public final void b(long j2) {
        Task task;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Task task2;
        ArrayList arrayList = this.i;
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView3.k0;
            if (windowVisibility == 0) {
                layoutPrefetchRegistryImpl.b(recyclerView3, false);
                i += layoutPrefetchRegistryImpl.d;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl2 = recyclerView4.k0;
                int iAbs = Math.abs(layoutPrefetchRegistryImpl2.b) + Math.abs(layoutPrefetchRegistryImpl2.a);
                for (int i5 = 0; i5 < layoutPrefetchRegistryImpl2.d * 2; i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        task2 = new Task();
                        arrayList.add(task2);
                    } else {
                        task2 = (Task) arrayList.get(i3);
                    }
                    int[] iArr = layoutPrefetchRegistryImpl2.c;
                    int i6 = iArr[i5 + 1];
                    task2.a = i6 <= iAbs;
                    task2.b = iAbs;
                    task2.c = i6;
                    task2.d = recyclerView4;
                    task2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, k);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (task = (Task) arrayList.get(i7)).d) != null; i7++) {
            RecyclerView.ViewHolder viewHolderC = c(recyclerView, task.e, task.a ? Long.MAX_VALUE : j2);
            if (viewHolderC != null && viewHolderC.b != null && viewHolderC.e() && !viewHolderC.f() && (recyclerView2 = (RecyclerView) viewHolderC.b.get()) != null) {
                if (recyclerView2.H && RecyclerView.this.getChildCount() != 0) {
                    RecyclerView.Recycler recycler = recyclerView2.g;
                    RecyclerView.ItemAnimator itemAnimator = recyclerView2.Q;
                    if (itemAnimator != null) {
                        itemAnimator.j();
                    }
                    RecyclerView.LayoutManager layoutManager = recyclerView2.r;
                    if (layoutManager != null) {
                        layoutManager.m0(recycler);
                        recyclerView2.r.n0(recycler);
                    }
                    recycler.a.clear();
                    recycler.d();
                }
                LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl3 = recyclerView2.k0;
                layoutPrefetchRegistryImpl3.b(recyclerView2, true);
                if (layoutPrefetchRegistryImpl3.d != 0) {
                    try {
                        Trace.beginSection("RV Nested Prefetch");
                        RecyclerView.State state = recyclerView2.l0;
                        RecyclerView.Adapter adapter = recyclerView2.q;
                        state.d = 1;
                        state.e = adapter.e();
                        state.g = false;
                        state.h = false;
                        state.i = false;
                        for (int i8 = 0; i8 < layoutPrefetchRegistryImpl3.d * 2; i8 += 2) {
                            c(recyclerView2, layoutPrefetchRegistryImpl3.c[i8], j2);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            task.a = false;
            task.b = 0;
            task.c = 0;
            task.d = null;
            task.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f;
        try {
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.h);
                }
            }
        } finally {
            this.g = 0L;
            Trace.endSection();
        }
    }
}
