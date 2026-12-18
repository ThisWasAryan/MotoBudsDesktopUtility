package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetcher;", "Landroidx/compose/runtime/RememberObserver;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$Prefetcher;", "Ljava/lang/Runnable;", "Landroid/view/Choreographer$FrameCallback;", "Companion", "PrefetchRequest", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@ExperimentalFoundationApi
@SourceDebugExtension
public final class LazyLayoutPrefetcher implements RememberObserver, LazyLayoutPrefetchState.Prefetcher, Runnable, Choreographer.FrameCallback {
    public static long p;
    public final LazyLayoutPrefetchState f;
    public final SubcomposeLayoutState g;
    public final LazyLayoutItemContentFactory h;
    public final View i;
    public long k;
    public long l;
    public boolean m;
    public boolean o;
    public final MutableVector j = new MutableVector(new PrefetchRequest[16]);
    public final Choreographer n = Choreographer.getInstance();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetcher$Companion;", "", "", "frameIntervalNs", "J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetcher$PrefetchRequest;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class PrefetchRequest implements LazyLayoutPrefetchState.PrefetchHandle {
        public final int a;
        public final long b;
        public SubcomposeLayoutState.PrecomposedSlotHandle c;
        public boolean d;

        public PrefetchRequest(long j, int i) {
            this.a = i;
            this.b = j;
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
        public final void cancel() {
            if (this.d) {
                return;
            }
            this.d = true;
            SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.c;
            if (precomposedSlotHandle != null) {
                precomposedSlotHandle.b();
            }
            this.c = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    public LazyLayoutPrefetcher(LazyLayoutPrefetchState lazyLayoutPrefetchState, SubcomposeLayoutState subcomposeLayoutState, LazyLayoutItemContentFactory lazyLayoutItemContentFactory, View view) {
        float refreshRate;
        this.f = lazyLayoutPrefetchState;
        this.g = subcomposeLayoutState;
        this.h = lazyLayoutItemContentFactory;
        this.i = view;
        if (p == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            p = (long) (1.0E9f / refreshRate);
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void c() {
        this.o = false;
        this.f.a = null;
        this.i.removeCallbacks(this);
        this.n.removeFrameCallback(this);
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void d() {
        this.f.a = this;
        this.o = true;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.o) {
            this.i.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        MutableVector mutableVector = this.j;
        if (!mutableVector.m() && this.m && this.o) {
            View view = this.i;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime()) + p;
                boolean z = System.nanoTime() > nanos;
                boolean z2 = false;
                while (mutableVector.n() && !z2) {
                    PrefetchRequest prefetchRequest = (PrefetchRequest) mutableVector.f[0];
                    LazyLayoutItemContentFactory lazyLayoutItemContentFactory = this.h;
                    LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) ((LazyLayoutKt$LazyLayout$3$itemContentFactory$1$1) lazyLayoutItemContentFactory.b).invoke();
                    boolean z3 = prefetchRequest.d;
                    int i = prefetchRequest.a;
                    if (!z3) {
                        int iB = lazyLayoutItemProvider.b();
                        if (i >= 0 && i < iB) {
                            if (prefetchRequest.c == null) {
                                Trace.beginSection("compose:lazylist:prefetch:compose");
                                try {
                                    long jNanoTime = System.nanoTime();
                                    boolean z4 = z2;
                                    if ((jNanoTime + this.k < nanos) || z) {
                                        Object objD = lazyLayoutItemProvider.d(i);
                                        prefetchRequest.c = this.g.a().d(objD, lazyLayoutItemContentFactory.a(objD, i, lazyLayoutItemProvider.e(i)));
                                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                                        long j = this.k;
                                        if (j != 0) {
                                            jNanoTime2 = (jNanoTime2 / 4) + ((j / 4) * 3);
                                        }
                                        this.k = jNanoTime2;
                                        z = false;
                                        z2 = z4;
                                    } else {
                                        z2 = true;
                                    }
                                    Trace.endSection();
                                } catch (Throwable th) {
                                    Trace.endSection();
                                    throw th;
                                }
                            } else {
                                boolean z5 = z2;
                                Trace.beginSection("compose:lazylist:prefetch:measure");
                                try {
                                    long jNanoTime3 = System.nanoTime();
                                    if ((this.l + jNanoTime3 < nanos) || z) {
                                        SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = prefetchRequest.c;
                                        precomposedSlotHandle.getClass();
                                        int iA = precomposedSlotHandle.a();
                                        for (int i2 = 0; i2 < iA; i2++) {
                                            precomposedSlotHandle.c(prefetchRequest.b, i2);
                                        }
                                        long jNanoTime4 = System.nanoTime() - jNanoTime3;
                                        long j2 = this.l;
                                        if (j2 != 0) {
                                            jNanoTime4 = (jNanoTime4 / 4) + ((j2 / 4) * 3);
                                        }
                                        this.l = jNanoTime4;
                                        mutableVector.p(0);
                                        z = false;
                                        z2 = z5;
                                    } else {
                                        z2 = true;
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                    }
                    mutableVector.p(0);
                    z2 = z2;
                }
                if (z2) {
                    this.n.postFrameCallback(this);
                    return;
                } else {
                    this.m = false;
                    return;
                }
            }
        }
        this.m = false;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void b() {
    }
}
