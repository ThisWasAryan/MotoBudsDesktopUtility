package androidx.loader.content;

import android.os.SystemClock;
import androidx.core.os.OperationCanceledException;
import defpackage.j;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AsyncTaskLoader<D> extends Loader<D> {
    public volatile LoadTask b;
    public volatile LoadTask c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class LoadTask extends ModernAsyncTask<Void, Void, D> implements Runnable {
        public final CountDownLatch l = new CountDownLatch(1);

        public LoadTask() {
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final Object a() {
            try {
                AsyncTaskLoader.this.e();
                throw null;
            } catch (OperationCanceledException e) {
                if (this.i.get()) {
                    return null;
                }
                throw e;
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final void b(Object obj) {
            CountDownLatch countDownLatch = this.l;
            try {
                AsyncTaskLoader.this.c(this, obj);
            } finally {
                countDownLatch.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final void c(Object obj) {
            try {
                AsyncTaskLoader asyncTaskLoader = AsyncTaskLoader.this;
                if (asyncTaskLoader.b != this) {
                    asyncTaskLoader.c(this, obj);
                } else {
                    asyncTaskLoader.a = false;
                    SystemClock.uptimeMillis();
                    asyncTaskLoader.b = null;
                    asyncTaskLoader.a(obj);
                }
            } finally {
                this.l.countDown();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            AsyncTaskLoader.this.d();
        }
    }

    public final void c(LoadTask loadTask, Object obj) {
        f(obj);
        if (this.c == loadTask) {
            SystemClock.uptimeMillis();
            this.c = null;
            d();
        }
    }

    public final void d() {
        if (this.c != null || this.b == null) {
            return;
        }
        this.b.getClass();
        LoadTask loadTask = this.b;
        if (loadTask.h == ModernAsyncTask.Status.f) {
            loadTask.h = ModernAsyncTask.Status.g;
            loadTask.f.getClass();
            throw null;
        }
        int iOrdinal = loadTask.h.ordinal();
        if (iOrdinal == 1) {
            j.m("Cannot execute task: the task is already running.");
        } else if (iOrdinal != 2) {
            j.m("We should never reach this state");
        } else {
            j.m("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
    }

    public abstract Object e();

    public final void g() {
        if (this.b != null) {
            LoadTask loadTask = this.c;
            LoadTask loadTask2 = this.b;
            if (loadTask != null) {
                loadTask2.getClass();
                this.b = null;
            } else {
                loadTask2.getClass();
                LoadTask loadTask3 = this.b;
                loadTask3.i.set(true);
                if (loadTask3.g.cancel(false)) {
                    this.c = this.b;
                    b();
                }
                this.b = null;
            }
        }
        this.b = new LoadTask();
        d();
    }

    public void b() {
    }

    public void f(Object obj) {
    }
}
