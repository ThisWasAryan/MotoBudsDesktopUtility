package androidx.room.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import defpackage.j;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreAndMutexImpl;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/coroutines/Pool;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class Pool {
    public final int a;
    public final Function0 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final ConnectionWithLock[] f;
    public final Semaphore g;
    public final ArrayDeque h;

    public Pool(int i, Function0 function0) {
        this.a = i;
        this.b = function0;
        this.f = new ConnectionWithLock[i];
        this.g = SemaphoreKt.a(i);
        this.h = new ArrayDeque(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(ContinuationImpl continuationImpl) {
        Pool$acquire$1 pool$acquire$1;
        ArrayDeque arrayDeque = this.h;
        if (continuationImpl instanceof Pool$acquire$1) {
            pool$acquire$1 = (Pool$acquire$1) continuationImpl;
            int i = pool$acquire$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                pool$acquire$1.k = i - Integer.MIN_VALUE;
            } else {
                pool$acquire$1 = new Pool$acquire$1(this, continuationImpl);
            }
        } else {
            pool$acquire$1 = new Pool$acquire$1(this, continuationImpl);
        }
        Object obj = pool$acquire$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = pool$acquire$1.k;
        Object obj2 = this.g;
        if (i2 == 0) {
            ResultKt.b(obj);
            pool$acquire$1.k = 1;
            if (((SemaphoreAndMutexImpl) obj2).b(pool$acquire$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        try {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                if (this.e) {
                    SQLite.b(21, "Connection pool is closed");
                    throw null;
                }
                if (arrayDeque.isEmpty() && this.d < this.a) {
                    ConnectionWithLock connectionWithLock = new ConnectionWithLock((SQLiteConnection) this.b.invoke());
                    ConnectionWithLock[] connectionWithLockArr = this.f;
                    int i3 = this.d;
                    this.d = i3 + 1;
                    connectionWithLockArr[i3] = connectionWithLock;
                    arrayDeque.addLast(connectionWithLock);
                }
                ConnectionWithLock connectionWithLock2 = (ConnectionWithLock) arrayDeque.removeLast();
                reentrantLock.unlock();
                return connectionWithLock2;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            ((SemaphoreAndMutexImpl) obj2).c();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:29:0x0069, B:31:0x006d, B:35:0x0075, B:39:0x007c), top: B:44:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:29:0x0069, B:31:0x006d, B:35:0x0075, B:39:0x007c), top: B:44:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x007c A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:29:0x0069, B:31:0x006d, B:35:0x0075, B:39:0x007c), top: B:44:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0056 -> B:24:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r9, androidx.room.coroutines.a r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof androidx.room.coroutines.Pool$acquireWithTimeout$1
            if (r0 == 0) goto L13
            r0 = r12
            androidx.room.coroutines.Pool$acquireWithTimeout$1 r0 = (androidx.room.coroutines.Pool$acquireWithTimeout$1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            androidx.room.coroutines.Pool$acquireWithTimeout$1 r0 = new androidx.room.coroutines.Pool$acquireWithTimeout$1
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.l
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.n
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L30
            long r9 = r0.i
            kotlin.jvm.internal.Ref$ObjectRef r11 = r0.k
            kotlin.jvm.functions.Function0 r2 = r0.j
            kotlin.ResultKt.b(r12)     // Catch: java.lang.Throwable -> L2e
            goto L58
        L2e:
            r12 = move-exception
            goto L64
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r4
        L36:
            kotlin.ResultKt.b(r12)
        L39:
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            androidx.room.coroutines.Pool$acquireWithTimeout$2 r2 = new androidx.room.coroutines.Pool$acquireWithTimeout$2     // Catch: java.lang.Throwable -> L62
            r2.<init>(r12, r8, r4)     // Catch: java.lang.Throwable -> L62
            r0.j = r11     // Catch: java.lang.Throwable -> L62
            r0.k = r12     // Catch: java.lang.Throwable -> L62
            r0.i = r9     // Catch: java.lang.Throwable -> L62
            r0.n = r3     // Catch: java.lang.Throwable -> L62
            long r5 = kotlinx.coroutines.DelayKt.d(r9)     // Catch: java.lang.Throwable -> L62
            java.lang.Object r2 = kotlinx.coroutines.TimeoutKt.b(r5, r2, r0)     // Catch: java.lang.Throwable -> L62
            if (r2 != r1) goto L56
            return r1
        L56:
            r2 = r11
            r11 = r12
        L58:
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r4
            goto L69
        L5d:
            r7 = r2
            r2 = r11
            r11 = r12
            r12 = r7
            goto L64
        L62:
            r2 = move-exception
            goto L5d
        L64:
            r7 = r12
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r7
        L69:
            boolean r5 = r0 instanceof kotlinx.coroutines.TimeoutCancellationException     // Catch: java.lang.Throwable -> L71
            if (r5 == 0) goto L73
            r11.invoke()     // Catch: java.lang.Throwable -> L71
            goto L7a
        L71:
            r9 = move-exception
            goto L7d
        L73:
            if (r0 != 0) goto L7c
            java.lang.Object r12 = r12.f     // Catch: java.lang.Throwable -> L71
            if (r12 == 0) goto L7a
            return r12
        L7a:
            r0 = r2
            goto L39
        L7c:
            throw r0     // Catch: java.lang.Throwable -> L71
        L7d:
            java.lang.Object r10 = r12.f
            androidx.room.coroutines.ConnectionWithLock r10 = (androidx.room.coroutines.ConnectionWithLock) r10
            if (r10 == 0) goto L86
            r8.e(r10)
        L86:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.Pool.b(long, androidx.room.coroutines.a, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (ConnectionWithLock connectionWithLock : this.f) {
                if (connectionWithLock != null) {
                    connectionWithLock.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(StringBuilder sb) {
        ArrayDeque arrayDeque = this.h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            ListBuilder listBuilderR = CollectionsKt.r();
            int i = arrayDeque.h;
            for (int i2 = 0; i2 < i; i2++) {
                listBuilderR.add(arrayDeque.get(i2));
            }
            ListBuilder listBuilderN = CollectionsKt.n(listBuilderR);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("permits=");
            SemaphoreAndMutexImpl semaphoreAndMutexImpl = (SemaphoreAndMutexImpl) this.g;
            semaphoreAndMutexImpl.getClass();
            sb2.append(Math.max(SemaphoreAndMutexImpl.l.get(semaphoreAndMutexImpl), 0));
            sb2.append(", ");
            sb.append(sb2.toString());
            sb.append("queue=(size=" + listBuilderN.getM() + ")[" + CollectionsKt.D(listBuilderN, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            ConnectionWithLock[] connectionWithLockArr = this.f;
            int length = connectionWithLockArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                ConnectionWithLock connectionWithLock = connectionWithLockArr[i4];
                i3++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("\t\t[");
                sb3.append(i3);
                sb3.append("] - ");
                sb3.append(connectionWithLock != null ? connectionWithLock.f.toString() : null);
                sb.append(sb3.toString());
                sb.append('\n');
                if (connectionWithLock != null) {
                    connectionWithLock.c(sb);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e(ConnectionWithLock connectionWithLock) {
        connectionWithLock.getClass();
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.addLast(connectionWithLock);
            reentrantLock.unlock();
            ((SemaphoreAndMutexImpl) this.g).c();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
