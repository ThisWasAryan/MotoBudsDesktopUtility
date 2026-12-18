package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import defpackage.j;
import defpackage.r;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LottieTask<T> {
    public static final ExecutorService e = Executors.newCachedThreadPool();
    public final LinkedHashSet a = new LinkedHashSet(1);
    public final LinkedHashSet b = new LinkedHashSet(1);
    public final Handler c = new Handler(Looper.getMainLooper());
    public volatile LottieResult d = null;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class LottieFutureTask extends FutureTask<LottieResult<T>> {
        public LottieFutureTask(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            LottieTask lottieTask = LottieTask.this;
            if (isCancelled()) {
                return;
            }
            try {
                LottieResult<T> lottieResult = get();
                ExecutorService executorService = LottieTask.e;
                lottieTask.c(lottieResult);
            } catch (InterruptedException | ExecutionException e) {
                LottieResult lottieResult2 = new LottieResult(e);
                ExecutorService executorService2 = LottieTask.e;
                lottieTask.c(lottieResult2);
            }
        }
    }

    public LottieTask(Callable callable, boolean z) {
        if (!z) {
            e.execute(new LottieFutureTask(callable));
            return;
        }
        try {
            c((LottieResult) callable.call());
        } catch (Throwable th) {
            c(new LottieResult(th));
        }
    }

    public final synchronized void a(LottieListener lottieListener) {
        Throwable th;
        try {
            LottieResult lottieResult = this.d;
            if (lottieResult != null && (th = lottieResult.b) != null) {
                lottieListener.onResult(th);
            }
            this.b.add(lottieListener);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(LottieListener lottieListener) {
        Object obj;
        try {
            LottieResult lottieResult = this.d;
            if (lottieResult != null && (obj = lottieResult.a) != null) {
                lottieListener.onResult(obj);
            }
            this.a.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(LottieResult lottieResult) {
        if (this.d != null) {
            j.m("A task may only be set once.");
        } else {
            this.d = lottieResult;
            this.c.post(new r(16, this));
        }
    }
}
