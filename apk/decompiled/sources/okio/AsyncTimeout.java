package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lokio/AsyncTimeout;", "Lokio/Timeout;", "Watchdog", "Companion", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class AsyncTimeout extends Timeout {
    public static final PriorityQueue h;
    public static AsyncTimeout i;
    public static final ReentrantLock j;
    public static final Condition k;
    public static final long l;
    public static final long m;
    public int e;
    public int f = -1;
    public long g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Lokio/AsyncTimeout$Companion;", "", "", "TIMEOUT_WRITE_SIZE", "I", "", "IDLE_TIMEOUT_MILLIS", "J", "IDLE_TIMEOUT_NANOS", "STATE_IDLE", "STATE_IN_QUEUE", "STATE_TIMED_OUT", "STATE_CANCELED", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final void a(AsyncTimeout asyncTimeout) {
            PriorityQueue priorityQueue = AsyncTimeout.h;
            if (AsyncTimeout.i == null) {
                AsyncTimeout.i = new AsyncTimeout();
                Watchdog watchdog = new Watchdog("Okio Watchdog");
                watchdog.setDaemon(true);
                watchdog.start();
            }
            long jNanoTime = System.nanoTime();
            long j = asyncTimeout.c;
            boolean z = asyncTimeout.a;
            if (j != 0 && z) {
                asyncTimeout.g = Math.min(j, asyncTimeout.c() - jNanoTime) + jNanoTime;
            } else if (j != 0) {
                asyncTimeout.g = jNanoTime + j;
            } else {
                if (!z) {
                    h9.q();
                    return;
                }
                asyncTimeout.g = asyncTimeout.c();
            }
            PriorityQueue priorityQueue2 = AsyncTimeout.h;
            int i = priorityQueue2.a + 1;
            priorityQueue2.a = i;
            AsyncTimeout[] asyncTimeoutArr = priorityQueue2.b;
            if (i == asyncTimeoutArr.length) {
                AsyncTimeout[] asyncTimeoutArr2 = new AsyncTimeout[i * 2];
                ArraysKt.p(0, 0, 14, asyncTimeoutArr, asyncTimeoutArr2);
                priorityQueue2.b = asyncTimeoutArr2;
            }
            priorityQueue2.a(i, asyncTimeout);
            if (asyncTimeout.f == 1) {
                AsyncTimeout.k.signal();
            }
        }

        public static AsyncTimeout b() throws InterruptedException {
            PriorityQueue priorityQueue = AsyncTimeout.h;
            AsyncTimeout asyncTimeout = priorityQueue.b[1];
            if (asyncTimeout == null) {
                long jNanoTime = System.nanoTime();
                AsyncTimeout.k.await(AsyncTimeout.l, TimeUnit.MILLISECONDS);
                if (priorityQueue.b[1] != null || System.nanoTime() - jNanoTime < AsyncTimeout.m) {
                    return null;
                }
                return AsyncTimeout.i;
            }
            long jNanoTime2 = asyncTimeout.g - System.nanoTime();
            if (jNanoTime2 > 0) {
                AsyncTimeout.k.await(jNanoTime2, TimeUnit.NANOSECONDS);
                return null;
            }
            priorityQueue.b(asyncTimeout);
            asyncTimeout.e = 2;
            return asyncTimeout;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/AsyncTimeout$Watchdog;", "Ljava/lang/Thread;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Watchdog extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    PriorityQueue priorityQueue = AsyncTimeout.h;
                    ReentrantLock reentrantLock = AsyncTimeout.j;
                    reentrantLock.lock();
                    try {
                        AsyncTimeout asyncTimeoutB = Companion.b();
                        if (asyncTimeoutB == AsyncTimeout.i) {
                            AsyncTimeout.i = null;
                            reentrantLock.unlock();
                            return;
                        } else {
                            reentrantLock.unlock();
                            if (asyncTimeoutB != null) {
                                asyncTimeoutB.l();
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                } catch (InterruptedException unused) {
                    continue;
                }
            }
        }
    }

    static {
        PriorityQueue priorityQueue = new PriorityQueue();
        priorityQueue.b = new AsyncTimeout[8];
        h = priorityQueue;
        ReentrantLock reentrantLock = new ReentrantLock();
        j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        conditionNewCondition.getClass();
        k = conditionNewCondition;
        l = 60000L;
        m = TimeUnit.MILLISECONDS.toNanos(60000L);
    }

    public final void i() {
        long j2 = this.c;
        boolean z = this.a;
        if (j2 != 0 || z) {
            ReentrantLock reentrantLock = j;
            reentrantLock.lock();
            try {
                if (this.e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.e = 1;
                Companion.a(this);
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean j() {
        ReentrantLock reentrantLock = j;
        reentrantLock.lock();
        try {
            int i2 = this.e;
            this.e = 0;
            if (i2 != 1) {
                return i2 == 2;
            }
            h.b(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public IOException k(IOException iOException) {
        throw null;
    }

    public void l() {
    }
}
