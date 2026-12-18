package androidx.work.impl.utils;

import androidx.work.impl.utils.taskexecutor.SerialExecutor;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class SerialExecutorImpl implements SerialExecutor {
    public final Executor g;
    public Runnable h;
    public final ArrayDeque f = new ArrayDeque();
    public final Object i = new Object();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Task implements Runnable {
        public final SerialExecutorImpl f;
        public final Runnable g;

        public Task(SerialExecutorImpl serialExecutorImpl, Runnable runnable) {
            this.f = serialExecutorImpl;
            this.g = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.g.run();
                synchronized (this.f.i) {
                    this.f.a();
                }
            } catch (Throwable th) {
                synchronized (this.f.i) {
                    this.f.a();
                    throw th;
                }
            }
        }
    }

    public SerialExecutorImpl(Executor executor) {
        this.g = executor;
    }

    public final void a() {
        Runnable runnable = (Runnable) this.f.poll();
        this.h = runnable;
        if (runnable != null) {
            this.g.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.i) {
            try {
                this.f.add(new Task(this, runnable));
                if (this.h == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
