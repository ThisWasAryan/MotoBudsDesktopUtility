package com.google.common.util.concurrent;

import com.google.common.annotations.J2ktIncompatible;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
public final class ExecutionSequencer {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ExecutionSequencer$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements AsyncCallable<Object> {
        public final String toString() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ExecutionSequencer$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 implements AsyncCallable<Object> {
        public final String toString() {
            throw null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class RunningState {
        public static final RunningState f;
        public static final /* synthetic */ RunningState[] g;

        /* JADX INFO: Fake field, exist only in values array */
        RunningState EF0;

        static {
            RunningState runningState = new RunningState("NOT_RUN", 0);
            RunningState runningState2 = new RunningState("CANCELLED", 1);
            f = runningState2;
            g = new RunningState[]{runningState, runningState2, new RunningState("STARTED", 2)};
        }

        public static RunningState valueOf(String str) {
            return (RunningState) Enum.valueOf(RunningState.class, str);
        }

        public static RunningState[] values() {
            return (RunningState[]) g.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class TaskNonReentrantExecutor extends AtomicReference<RunningState> implements Executor, Runnable {
        public Runnable f;
        public Thread g;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            if (get() == RunningState.f) {
                return;
            }
            this.g = Thread.currentThread();
            try {
                throw null;
            } catch (Throwable th) {
                this.g = null;
                throw th;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (Thread.currentThread() == this.g) {
                throw null;
            }
            Runnable runnable = this.f;
            Objects.requireNonNull(runnable);
            this.f = null;
            runnable.run();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ThreadConfinedTaskQueue {
    }
}
