package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import defpackage.h9;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
abstract class ModernAsyncTask<Params, Progress, Result> {
    public static InternalHandler k;
    public final AnonymousClass2 f;
    public final FutureTask g;
    public volatile Status h = Status.f;
    public final AtomicBoolean i = new AtomicBoolean();
    public final AtomicBoolean j = new AtomicBoolean();

    /* JADX INFO: renamed from: androidx.loader.content.ModernAsyncTask$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Status.values().length];
            a = iArr;
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AsyncTaskResult<Data> {
        public final ModernAsyncTask a;
        public final Object[] b;

        public AsyncTaskResult(ModernAsyncTask modernAsyncTask, Object... objArr) {
            this.a = modernAsyncTask;
            this.b = objArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class InternalHandler extends Handler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            AsyncTaskResult asyncTaskResult = (AsyncTaskResult) message.obj;
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                ModernAsyncTask modernAsyncTask = asyncTaskResult.a;
            } else {
                ModernAsyncTask modernAsyncTask2 = asyncTaskResult.a;
                Object obj = asyncTaskResult.b[0];
                if (modernAsyncTask2.i.get()) {
                    modernAsyncTask2.b(obj);
                } else {
                    modernAsyncTask2.c(obj);
                }
                modernAsyncTask2.h = Status.h;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Status {
        public static final Status f;
        public static final Status g;
        public static final Status h;
        public static final /* synthetic */ Status[] i;

        static {
            Status status = new Status("PENDING", 0);
            f = status;
            Status status2 = new Status("RUNNING", 1);
            g = status2;
            Status status3 = new Status("FINISHED", 2);
            h = status3;
            i = new Status[]{status, status2, status3};
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) i.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class WorkerRunnable<Params, Result> implements Callable<Result> {
    }

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: androidx.loader.content.ModernAsyncTask.1
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "ModernAsyncTask #" + this.a.getAndIncrement());
            }
        };
        new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), threadFactory);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.loader.content.ModernAsyncTask$2, java.util.concurrent.Callable] */
    public ModernAsyncTask() {
        ?? r0 = new WorkerRunnable<Object, Object>() { // from class: androidx.loader.content.ModernAsyncTask.2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ModernAsyncTask modernAsyncTask = ModernAsyncTask.this;
                modernAsyncTask.j.set(true);
                Object objA = null;
                try {
                    Process.setThreadPriority(10);
                    objA = modernAsyncTask.a();
                    Binder.flushPendingCommands();
                    modernAsyncTask.d(objA);
                    return objA;
                } catch (Throwable th) {
                    try {
                        modernAsyncTask.i.set(true);
                        throw th;
                    } catch (Throwable th2) {
                        modernAsyncTask.d(objA);
                        throw th2;
                    }
                }
            }
        };
        this.f = r0;
        this.g = new FutureTask<Object>(r0) { // from class: androidx.loader.content.ModernAsyncTask.3
            @Override // java.util.concurrent.FutureTask
            public final void done() {
                ModernAsyncTask modernAsyncTask = ModernAsyncTask.this;
                AtomicBoolean atomicBoolean = modernAsyncTask.j;
                try {
                    Object obj = get();
                    if (atomicBoolean.get()) {
                        return;
                    }
                    modernAsyncTask.d(obj);
                } catch (InterruptedException e) {
                    Log.w("AsyncTask", e);
                } catch (CancellationException unused) {
                    if (atomicBoolean.get()) {
                        return;
                    }
                    modernAsyncTask.d(null);
                } catch (ExecutionException e2) {
                    h9.o("An error occurred while executing doInBackground()", e2.getCause());
                } catch (Throwable th) {
                    h9.o("An error occurred while executing doInBackground()", th);
                }
            }
        };
    }

    public abstract Object a();

    public final void d(Object obj) {
        InternalHandler internalHandler;
        synchronized (ModernAsyncTask.class) {
            try {
                if (k == null) {
                    k = new InternalHandler(Looper.getMainLooper());
                }
                internalHandler = k;
            } catch (Throwable th) {
                throw th;
            }
        }
        internalHandler.obtainMessage(1, new AsyncTaskResult(this, obj)).sendToTarget();
    }

    public void b(Object obj) {
    }

    public void c(Object obj) {
    }
}
