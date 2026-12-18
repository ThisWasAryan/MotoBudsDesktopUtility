package com.google.android.gms.tasks;

import android.os.Looper;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.j;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class Tasks {
    public static Object a(Task task) throws InterruptedException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            j.m("Must not be called on the main application thread");
            return null;
        }
        Preconditions.e();
        Preconditions.g(task, "Task must not be null");
        if (task.l()) {
            return f(task);
        }
        zzad zzadVar = new zzad();
        Executor executor = TaskExecutors.b;
        task.e(executor, zzadVar);
        task.d(executor, zzadVar);
        task.a(executor, zzadVar);
        zzadVar.f.await();
        return f(task);
    }

    public static Object b(Task task, long j) throws TimeoutException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            j.m("Must not be called on the main application thread");
            return null;
        }
        Preconditions.e();
        Preconditions.g(task, "Task must not be null");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Preconditions.g(timeUnit, "TimeUnit must not be null");
        if (task.l()) {
            return f(task);
        }
        zzad zzadVar = new zzad();
        Executor executor = TaskExecutors.b;
        task.e(executor, zzadVar);
        task.d(executor, zzadVar);
        task.a(executor, zzadVar);
        if (zzadVar.f.await(j, timeUnit)) {
            return f(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static Task c(Executor executor, Callable callable) {
        Preconditions.g(executor, "Executor must not be null");
        zzw zzwVar = new zzw();
        executor.execute(new zzz(zzwVar, callable));
        return zzwVar;
    }

    public static Task d(Exception exc) {
        zzw zzwVar = new zzw();
        zzwVar.o(exc);
        return zzwVar;
    }

    public static Task e(Object obj) {
        zzw zzwVar = new zzw();
        zzwVar.p(obj);
        return zzwVar;
    }

    public static Object f(Task task) throws ExecutionException {
        if (task.m()) {
            return task.i();
        }
        if (task.k()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.h());
    }
}
