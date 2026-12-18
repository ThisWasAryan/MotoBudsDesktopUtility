package kotlinx.coroutines.scheduling;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.windows.NamedPipeClient;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import defpackage.y5;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.internal.ResizableAtomicArray;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\b\t\nR\u000b\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004R\u000b\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004R\u000b\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "Lkotlinx/atomicfu/AtomicLong;", "parkedWorkersStack", "controlState", "Lkotlinx/atomicfu/AtomicBoolean;", "_isTerminated", "Companion", "Worker", "WorkerState", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CoroutineScheduler implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater m = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater o = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated$volatile");
    public static final Symbol p = new Symbol("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final int f;
    public final int g;
    public final long h;
    public final String i;
    public final GlobalQueue j;
    public final GlobalQueue k;
    public final ResizableAtomicArray l;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\r¨\u0006\u0016"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Companion;", "", "Lkotlinx/coroutines/internal/Symbol;", "NOT_IN_STACK", "Lkotlinx/coroutines/internal/Symbol;", "", "PARKED", "I", "CLAIMED", "TERMINATED", "BLOCKING_SHIFT", "", "CREATED_MASK", "J", "BLOCKING_MASK", "CPU_PERMITS_SHIFT", "CPU_PERMITS_MASK", "MIN_SUPPORTED_POOL_SIZE", "MAX_SUPPORTED_POOL_SIZE", "PARKED_INDEX_MASK", "PARKED_VERSION_MASK", "PARKED_VERSION_INC", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                WorkerState workerState = WorkerState.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                WorkerState workerState2 = WorkerState.f;
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                WorkerState workerState3 = WorkerState.f;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                WorkerState workerState4 = WorkerState.f;
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001R*\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\b\u0010\u0012\u001a\u00020\u00118\u0006¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "Ljava/lang/Thread;", "", "index", "indexInArray", "I", "b", "()I", "f", "(I)V", "", "nextParkedWorker", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "g", "(Ljava/lang/Object;)V", "Lkotlinx/atomicfu/AtomicInt;", "workerCtl", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class Worker extends Thread {
        public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(Worker.class, "workerCtl$volatile");
        public final WorkQueue f;
        public final Ref.ObjectRef g;
        public WorkerState h;
        public long i;
        private volatile int indexInArray;
        public long j;
        public int k;
        public boolean l;

        @Nullable
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        public Worker(int i) {
            setDaemon(true);
            setContextClassLoader(CoroutineScheduler.class.getClassLoader());
            this.f = new WorkQueue();
            this.g = new Ref.ObjectRef();
            this.h = WorkerState.i;
            this.nextParkedWorker = CoroutineScheduler.p;
            int iNanoTime = (int) System.nanoTime();
            this.k = iNanoTime == 0 ? 42 : iNanoTime;
            f(i);
        }

        public final Task a(boolean z) {
            Task taskE;
            Task taskE2;
            long j;
            WorkerState workerState = this.h;
            WorkerState workerState2 = WorkerState.f;
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            Task task = null;
            WorkQueue workQueue = this.f;
            if (workerState != workerState2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.n;
                do {
                    j = atomicLongFieldUpdater.get(coroutineScheduler);
                    if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                        workQueue.getClass();
                        loop1: while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = WorkQueue.b;
                            Task task2 = (Task) atomicReferenceFieldUpdater.get(workQueue);
                            if (task2 == null || !task2.g) {
                                int i = WorkQueue.d.get(workQueue);
                                int i2 = WorkQueue.c.get(workQueue);
                                while (i != i2 && WorkQueue.e.get(workQueue) != 0) {
                                    i2--;
                                    Task taskC = workQueue.c(i2, true);
                                    if (taskC != null) {
                                        task = taskC;
                                        break;
                                    }
                                }
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(workQueue, task2, null)) {
                                    task = task2;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(workQueue) == task2);
                        }
                        if (task != null) {
                            return task;
                        }
                        Task task3 = (Task) coroutineScheduler.k.d();
                        return task3 == null ? i(1) : task3;
                    }
                } while (!CoroutineScheduler.n.compareAndSet(coroutineScheduler, j, j - 4398046511104L));
                this.h = WorkerState.f;
            }
            if (z) {
                boolean z2 = d(coroutineScheduler.f * 2) == 0;
                if (z2 && (taskE2 = e()) != null) {
                    return taskE2;
                }
                workQueue.getClass();
                Task taskB = (Task) WorkQueue.b.getAndSet(workQueue, null);
                if (taskB == null) {
                    taskB = workQueue.b();
                }
                if (taskB != null) {
                    return taskB;
                }
                if (!z2 && (taskE = e()) != null) {
                    return taskE;
                }
            } else {
                Task taskE3 = e();
                if (taskE3 != null) {
                    return taskE3;
                }
            }
            return i(3);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIndexInArray() {
            return this.indexInArray;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        public final int d(int i) {
            int i2 = this.k;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.k = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
        }

        public final Task e() {
            int iD = d(2);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            GlobalQueue globalQueue = coroutineScheduler.k;
            GlobalQueue globalQueue2 = coroutineScheduler.j;
            if (iD == 0) {
                Task task = (Task) globalQueue2.d();
                return task != null ? task : (Task) globalQueue.d();
            }
            Task task2 = (Task) globalQueue.d();
            return task2 != null ? task2 : (Task) globalQueue2.d();
        }

        public final void f(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.i);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public final void g(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(WorkerState workerState) {
            WorkerState workerState2 = this.h;
            boolean z = workerState2 == WorkerState.f;
            if (z) {
                CoroutineScheduler.n.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.h = workerState;
            }
            return z;
        }

        public final Task i(int i) {
            long j;
            Task taskB;
            long j2;
            long j3;
            Task task;
            AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.n;
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            int i2 = (int) (atomicLongFieldUpdater.get(coroutineScheduler) & 2097151);
            Task task2 = null;
            if (i2 < 2) {
                return null;
            }
            int iD = d(i2);
            int i3 = 0;
            long jMin = Long.MAX_VALUE;
            while (i3 < i2) {
                iD++;
                if (iD > i2) {
                    iD = 1;
                }
                Worker worker = (Worker) coroutineScheduler.l.b(iD);
                if (worker != null && worker != this) {
                    WorkQueue workQueue = worker.f;
                    workQueue.getClass();
                    if (i != 3) {
                        boolean z = i == 1;
                        int i4 = WorkQueue.d.get(workQueue);
                        int i5 = WorkQueue.c.get(workQueue);
                        while (true) {
                            if (i4 != i5) {
                                j = 0;
                                if (!z || WorkQueue.e.get(workQueue) != 0) {
                                    int i6 = i4 + 1;
                                    Task taskC = workQueue.c(i4, z);
                                    if (taskC != null) {
                                        taskB = taskC;
                                        break;
                                    }
                                    i4 = i6;
                                }
                            } else {
                                j = 0;
                            }
                            taskB = task2;
                            break;
                        }
                    } else {
                        taskB = workQueue.b();
                        j = 0;
                    }
                    Ref.ObjectRef objectRef = this.g;
                    if (taskB == null) {
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = WorkQueue.b;
                            Task task3 = (Task) atomicReferenceFieldUpdater.get(workQueue);
                            if (task3 == null) {
                                j2 = -1;
                            } else {
                                j2 = -1;
                                if (((task3.g ? 1 : 2) & i) != 0) {
                                    TasksKt.f.getClass();
                                    WorkQueue workQueue2 = workQueue;
                                    long jNanoTime = System.nanoTime() - task3.f;
                                    long j4 = TasksKt.b;
                                    if (jNanoTime < j4) {
                                        j3 = j4 - jNanoTime;
                                        task = null;
                                        break;
                                    }
                                    do {
                                        task = null;
                                        if (atomicReferenceFieldUpdater.compareAndSet(workQueue2, task3, null)) {
                                            objectRef.f = task3;
                                            j3 = -1;
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater.get(workQueue2) == task3);
                                    workQueue = workQueue2;
                                    task2 = null;
                                }
                            }
                            j3 = -2;
                            task = task2;
                            break;
                        }
                    } else {
                        objectRef.f = taskB;
                        task = task2;
                        j3 = -1;
                        j2 = -1;
                    }
                    if (j3 == j2) {
                        Task task4 = (Task) objectRef.f;
                        objectRef.f = task;
                        return task4;
                    }
                    if (j3 > j) {
                        jMin = Math.min(jMin, j3);
                    }
                }
                i3++;
                task2 = null;
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.j = jMin;
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            long j;
            loop0: while (true) {
                boolean z = false;
                while (true) {
                    if (CoroutineScheduler.o.get(CoroutineScheduler.this) != 1) {
                        WorkerState workerState = this.h;
                        WorkerState workerState2 = WorkerState.j;
                        if (workerState == workerState2) {
                            break loop0;
                        }
                        Task taskA = a(this.l);
                        if (taskA != null) {
                            this.j = 0L;
                            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                            this.i = 0L;
                            if (this.h == WorkerState.h) {
                                this.h = WorkerState.g;
                            }
                            if (!taskA.g) {
                                try {
                                    taskA.run();
                                    break;
                                } catch (Throwable th) {
                                    Thread threadCurrentThread = Thread.currentThread();
                                    threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                    break;
                                }
                            }
                            if (h(WorkerState.g) && !coroutineScheduler.g() && !coroutineScheduler.f(CoroutineScheduler.n.get(coroutineScheduler))) {
                                coroutineScheduler.g();
                            }
                            try {
                                taskA.run();
                            } catch (Throwable th2) {
                                Thread threadCurrentThread2 = Thread.currentThread();
                                threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                            }
                            CoroutineScheduler.n.addAndGet(coroutineScheduler, -2097152L);
                            if (this.h == workerState2) {
                                break;
                            }
                            this.h = WorkerState.i;
                            break;
                        }
                        this.l = false;
                        if (this.j == 0) {
                            Object obj = this.nextParkedWorker;
                            Symbol symbol = CoroutineScheduler.p;
                            if (obj != symbol) {
                                n.set(this, -1);
                                while (this.nextParkedWorker != CoroutineScheduler.p) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
                                    if (atomicIntegerFieldUpdater.get(this) != -1) {
                                        break;
                                    }
                                    CoroutineScheduler coroutineScheduler2 = CoroutineScheduler.this;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = CoroutineScheduler.o;
                                    if (atomicIntegerFieldUpdater2.get(coroutineScheduler2) == 1) {
                                        break;
                                    }
                                    WorkerState workerState3 = this.h;
                                    WorkerState workerState4 = WorkerState.j;
                                    if (workerState3 == workerState4) {
                                        break;
                                    }
                                    h(WorkerState.h);
                                    Thread.interrupted();
                                    if (this.i == 0) {
                                        j = 2097151;
                                        this.i = System.nanoTime() + CoroutineScheduler.this.h;
                                    } else {
                                        j = 2097151;
                                    }
                                    LockSupport.parkNanos(CoroutineScheduler.this.h);
                                    if (System.nanoTime() - this.i >= 0) {
                                        this.i = 0L;
                                        CoroutineScheduler coroutineScheduler3 = CoroutineScheduler.this;
                                        synchronized (coroutineScheduler3.l) {
                                            try {
                                                if (!(atomicIntegerFieldUpdater2.get(coroutineScheduler3) == 1)) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.n;
                                                    if (((int) (atomicLongFieldUpdater.get(coroutineScheduler3) & j)) > coroutineScheduler3.f && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i = this.indexInArray;
                                                        f(0);
                                                        coroutineScheduler3.e(this, i, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(coroutineScheduler3) & j);
                                                        if (andDecrement != i) {
                                                            Object objB = coroutineScheduler3.l.b(andDecrement);
                                                            objB.getClass();
                                                            Worker worker = (Worker) objB;
                                                            coroutineScheduler3.l.c(i, worker);
                                                            worker.f(i);
                                                            coroutineScheduler3.e(worker, andDecrement, i);
                                                        }
                                                        coroutineScheduler3.l.c(andDecrement, null);
                                                        this.h = workerState4;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                            } else {
                                CoroutineScheduler coroutineScheduler4 = CoroutineScheduler.this;
                                if (this.nextParkedWorker == symbol) {
                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = CoroutineScheduler.m;
                                    while (true) {
                                        long j2 = atomicLongFieldUpdater2.get(coroutineScheduler4);
                                        int i2 = this.indexInArray;
                                        this.nextParkedWorker = coroutineScheduler4.l.b((int) (j2 & 2097151));
                                        CoroutineScheduler coroutineScheduler5 = coroutineScheduler4;
                                        if (CoroutineScheduler.m.compareAndSet(coroutineScheduler5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i2))) {
                                            break;
                                        } else {
                                            coroutineScheduler4 = coroutineScheduler5;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (z) {
                                h(WorkerState.h);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.j);
                                this.j = 0L;
                                break;
                            }
                            z = true;
                        }
                    } else {
                        break loop0;
                    }
                }
            }
            h(WorkerState.j);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class WorkerState {
        public static final WorkerState f;
        public static final WorkerState g;
        public static final WorkerState h;
        public static final WorkerState i;
        public static final WorkerState j;
        public static final /* synthetic */ WorkerState[] k;
        public static final /* synthetic */ EnumEntries l;

        static {
            WorkerState workerState = new WorkerState("CPU_ACQUIRED", 0);
            f = workerState;
            WorkerState workerState2 = new WorkerState("BLOCKING", 1);
            g = workerState2;
            WorkerState workerState3 = new WorkerState("PARKING", 2);
            h = workerState3;
            WorkerState workerState4 = new WorkerState("DORMANT", 3);
            i = workerState4;
            WorkerState workerState5 = new WorkerState("TERMINATED", 4);
            j = workerState5;
            WorkerState[] workerStateArr = {workerState, workerState2, workerState3, workerState4, workerState5};
            k = workerStateArr;
            l = EnumEntriesKt.a(workerStateArr);
        }

        public static WorkerState valueOf(String str) {
            return (WorkerState) Enum.valueOf(WorkerState.class, str);
        }

        public static WorkerState[] values() {
            return (WorkerState[]) k.clone();
        }
    }

    public CoroutineScheduler(int i, int i2, long j, String str) {
        this.f = i;
        this.g = i2;
        this.h = j;
        this.i = str;
        if (i < 1) {
            j.v(e3.j("Core pool size ", i, " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            j.v(e3.e(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            j.v(e3.j("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            j.v(wa.f(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.j = new GlobalQueue();
        this.k = new GlobalQueue();
        this.l = new ResizableAtomicArray((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
    }

    public static /* synthetic */ void d(CoroutineScheduler coroutineScheduler, Runnable runnable, int i) {
        coroutineScheduler.c(runnable, false, (i & 4) == 0);
    }

    public final int a() {
        synchronized (this.l) {
            try {
                if (o.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = n;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.f) {
                    return 0;
                }
                if (i >= this.g) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.l.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Worker worker = new Worker(i3);
                this.l.c(i3, worker);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                worker.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Runnable runnable, boolean z, boolean z2) {
        Task taskImpl;
        WorkerState workerState;
        TasksKt.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof Task) {
            taskImpl = (Task) runnable;
            taskImpl.f = jNanoTime;
            taskImpl.g = z;
        } else {
            taskImpl = new TaskImpl(runnable, jNanoTime, z);
        }
        boolean z3 = taskImpl.g;
        AtomicLongFieldUpdater atomicLongFieldUpdater = n;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        Worker worker = threadCurrentThread instanceof Worker ? (Worker) threadCurrentThread : null;
        if (worker == null || CoroutineScheduler.this != this) {
            worker = null;
        }
        if (worker != null && (workerState = worker.h) != WorkerState.j && (taskImpl.g || workerState != WorkerState.g)) {
            worker.l = true;
            WorkQueue workQueue = worker.f;
            if (z2) {
                taskImpl = workQueue.a(taskImpl);
            } else {
                workQueue.getClass();
                Task task = (Task) WorkQueue.b.getAndSet(workQueue, taskImpl);
                taskImpl = task == null ? null : workQueue.a(task);
            }
        }
        if (taskImpl != null) {
            if (!(taskImpl.g ? this.k.a(taskImpl) : this.j.a(taskImpl))) {
                throw new RejectedExecutionException(l.p(new StringBuilder(), this.i, " was terminated"));
            }
        }
        if (z3) {
            if (g() || f(jAddAndGet)) {
                return;
            }
            g();
            return;
        }
        if (g() || f(atomicLongFieldUpdater.get(this))) {
            return;
        }
        g();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        Task taskA;
        if (o.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            Worker worker = threadCurrentThread instanceof Worker ? (Worker) threadCurrentThread : null;
            if (worker == null || CoroutineScheduler.this != this) {
                worker = null;
            }
            synchronized (this.l) {
                i = (int) (n.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objB = this.l.b(i2);
                    objB.getClass();
                    Worker worker2 = (Worker) objB;
                    if (worker2 != worker) {
                        while (worker2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(worker2);
                            worker2.join(NamedPipeClient.JOB_ID_TIMEOUT);
                        }
                        WorkQueue workQueue = worker2.f;
                        GlobalQueue globalQueue = this.k;
                        workQueue.getClass();
                        Task task = (Task) WorkQueue.b.getAndSet(workQueue, null);
                        if (task != null) {
                            globalQueue.a(task);
                        }
                        while (true) {
                            Task taskB = workQueue.b();
                            if (taskB == null) {
                                break;
                            } else {
                                globalQueue.a(taskB);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.k.b();
            this.j.b();
            while (true) {
                if (worker != null) {
                    taskA = worker.a(true);
                    if (taskA == null) {
                        taskA = (Task) this.j.d();
                        if (taskA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    taskA = (Task) this.j.d();
                    if (taskA == null && (taskA = (Task) this.k.d()) == null) {
                        break;
                    }
                }
                try {
                    taskA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (worker != null) {
                worker.h(WorkerState.j);
            }
            m.set(this, 0L);
            n.set(this, 0L);
        }
    }

    public final void e(Worker worker, int i, int i2) {
        while (true) {
            long j = m.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object nextParkedWorker = worker.getNextParkedWorker();
                    while (true) {
                        if (nextParkedWorker == p) {
                            i3 = -1;
                            break;
                        }
                        if (nextParkedWorker == null) {
                            i3 = 0;
                            break;
                        }
                        Worker worker2 = (Worker) nextParkedWorker;
                        int indexInArray = worker2.getIndexInArray();
                        if (indexInArray != 0) {
                            i3 = indexInArray;
                            break;
                        }
                        nextParkedWorker = worker2.getNextParkedWorker();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                CoroutineScheduler coroutineScheduler = this;
                if (m.compareAndSet(coroutineScheduler, j, ((long) i3) | j2)) {
                    return;
                } else {
                    this = coroutineScheduler;
                }
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(this, runnable, 6);
    }

    public final boolean f(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.f;
        if (i < i2) {
            int iA = a();
            if (iA == 1 && i2 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        CoroutineScheduler coroutineScheduler;
        Symbol symbol;
        int indexInArray;
        while (true) {
            long j = m.get(this);
            Worker worker = (Worker) this.l.b((int) (2097151 & j));
            if (worker == null) {
                worker = null;
                coroutineScheduler = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object nextParkedWorker = worker.getNextParkedWorker();
                while (true) {
                    symbol = p;
                    if (nextParkedWorker == symbol) {
                        indexInArray = -1;
                        break;
                    }
                    if (nextParkedWorker == null) {
                        indexInArray = 0;
                        break;
                    }
                    Worker worker2 = (Worker) nextParkedWorker;
                    indexInArray = worker2.getIndexInArray();
                    if (indexInArray != 0) {
                        break;
                    }
                    nextParkedWorker = worker2.getNextParkedWorker();
                    j = j;
                }
                if (indexInArray >= 0) {
                    CoroutineScheduler coroutineScheduler2 = this;
                    boolean zCompareAndSet = m.compareAndSet(coroutineScheduler2, j, ((long) indexInArray) | j2);
                    coroutineScheduler = coroutineScheduler2;
                    if (zCompareAndSet) {
                        worker.g(symbol);
                    }
                    this = coroutineScheduler;
                } else {
                    continue;
                }
            }
            if (worker == null) {
                return false;
            }
            if (Worker.n.compareAndSet(worker, -1, 0)) {
                LockSupport.unpark(worker);
                return true;
            }
            this = coroutineScheduler;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ResizableAtomicArray resizableAtomicArray = this.l;
        int iA = resizableAtomicArray.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            Worker worker = (Worker) resizableAtomicArray.b(i6);
            if (worker != null) {
                WorkQueue workQueue = worker.f;
                workQueue.getClass();
                int i7 = WorkQueue.b.get(workQueue) != null ? (WorkQueue.c.get(workQueue) - WorkQueue.d.get(workQueue)) + 1 : WorkQueue.c.get(workQueue) - WorkQueue.d.get(workQueue);
                int iOrdinal = worker.h.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        y5.d();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = n.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.i);
        sb4.append('@');
        sb4.append(DebugStringsKt.a(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.f;
        sb4.append(i8);
        sb4.append(", max = ");
        wa.n(sb4, this.g, "}, Worker States {CPU = ", i, ", blocking = ");
        wa.n(sb4, i2, ", parked = ", i3, ", dormant = ");
        wa.n(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.j.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.k.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
