package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.nio.channels.FileLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/datastore/core/MultiProcessCoordinator;", "Landroidx/datastore/core/InterProcessCoordinator;", "Companion", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MultiProcessCoordinator implements InterProcessCoordinator {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/datastore/core/MultiProcessCoordinator$Companion;", "", "", "DEADLOCK_ERROR_MESSAGE", "Ljava/lang/String;", "", "INITIAL_WAIT_MILLIS", "J", "MAX_WAIT_MILLIS", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.datastore.core.MultiProcessCoordinator$tryLock$1] */
    /* JADX WARN: Type inference failed for: r4v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v6, types: [kotlinx.coroutines.sync.Mutex, kotlinx.coroutines.sync.MutexImpl] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    @Override // androidx.datastore.core.InterProcessCoordinator
    public final Object a(Function2 function2, ContinuationImpl continuationImpl) {
        ?? multiProcessCoordinator$tryLock$1;
        if (continuationImpl instanceof MultiProcessCoordinator$tryLock$1) {
            MultiProcessCoordinator$tryLock$1 multiProcessCoordinator$tryLock$2 = (MultiProcessCoordinator$tryLock$1) continuationImpl;
            int i = multiProcessCoordinator$tryLock$2.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                multiProcessCoordinator$tryLock$2.m = i - Integer.MIN_VALUE;
                multiProcessCoordinator$tryLock$1 = multiProcessCoordinator$tryLock$2;
            } else {
                multiProcessCoordinator$tryLock$1 = new MultiProcessCoordinator$tryLock$1(this, continuationImpl);
            }
        } else {
            multiProcessCoordinator$tryLock$1 = new MultiProcessCoordinator$tryLock$1(this, continuationImpl);
        }
        Object obj = multiProcessCoordinator$tryLock$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ?? r5 = multiProcessCoordinator$tryLock$1.m;
        if (r5 == 0) {
            ResultKt.b(obj);
            throw null;
        }
        try {
            if (r5 == 1) {
                boolean z = multiProcessCoordinator$tryLock$1.j;
                MutexImpl mutexImpl = multiProcessCoordinator$tryLock$1.i;
                ResultKt.b(obj);
                if (z) {
                    mutexImpl.d(null);
                }
                return obj;
            }
            if (r5 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r5 = multiProcessCoordinator$tryLock$1.j;
            multiProcessCoordinator$tryLock$1 = multiProcessCoordinator$tryLock$1.i;
            try {
                ResultKt.b(obj);
                kotlin.io.CloseableKt.a(null, null);
                if (r5 != 0) {
                    multiProcessCoordinator$tryLock$1.d(null);
                }
                return obj;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        kotlin.io.CloseableKt.a(null, th2);
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            if (r5 != 0) {
                multiProcessCoordinator$tryLock$1.d(null);
            }
            throw th4;
        }
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public final Object b(ContinuationImpl continuationImpl) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0068 A[Catch: all -> 0x006c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x006c, blocks: (B:28:0x0068, B:42:0x0082, B:43:0x0085), top: B:60:0x0026, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0082 A[Catch: all -> 0x006c, TRY_ENTER, TryCatch #5 {all -> 0x006c, blocks: (B:28:0x0068, B:42:0x0082, B:43:0x0085), top: B:60:0x0026, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.MultiProcessCoordinator$lock$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.functions.Function1] */
    @Override // androidx.datastore.core.InterProcessCoordinator
    public final Object c(Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        ?? multiProcessCoordinator$lock$1;
        Throwable th;
        java.io.Closeable closeable;
        FileLock fileLock;
        Mutex mutex;
        if (continuationImpl instanceof MultiProcessCoordinator$lock$1) {
            MultiProcessCoordinator$lock$1 multiProcessCoordinator$lock$2 = (MultiProcessCoordinator$lock$1) continuationImpl;
            int i = multiProcessCoordinator$lock$2.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                multiProcessCoordinator$lock$2.n = i - Integer.MIN_VALUE;
                multiProcessCoordinator$lock$1 = multiProcessCoordinator$lock$2;
            } else {
                multiProcessCoordinator$lock$1 = new MultiProcessCoordinator$lock$1(this, continuationImpl);
            }
        } else {
            multiProcessCoordinator$lock$1 = new MultiProcessCoordinator$lock$1(this, continuationImpl);
        }
        Object obj = multiProcessCoordinator$lock$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = multiProcessCoordinator$lock$1.n;
        if (i2 == 0) {
            ResultKt.b(obj);
            multiProcessCoordinator$lock$1.i = this;
            multiProcessCoordinator$lock$1.j = function1;
            multiProcessCoordinator$lock$1.k = null;
            multiProcessCoordinator$lock$1.n = 1;
            throw null;
        }
        if (i2 != 1) {
            try {
                try {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fileLock = (FileLock) multiProcessCoordinator$lock$1.k;
                        closeable = (java.io.Closeable) multiProcessCoordinator$lock$1.j;
                        mutex = (Mutex) multiProcessCoordinator$lock$1.i;
                        try {
                            ResultKt.b(obj);
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            kotlin.io.CloseableKt.a(closeable, null);
                            mutex.d(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th;
                        }
                    }
                    closeable = (java.io.Closeable) multiProcessCoordinator$lock$1.k;
                    Mutex mutex2 = (Mutex) multiProcessCoordinator$lock$1.j;
                    ?? r3 = (Function1) multiProcessCoordinator$lock$1.i;
                    try {
                        ResultKt.b(obj);
                        FileLock fileLock2 = (FileLock) obj;
                        try {
                            multiProcessCoordinator$lock$1.i = mutex2;
                            multiProcessCoordinator$lock$1.j = closeable;
                            multiProcessCoordinator$lock$1.k = fileLock2;
                            multiProcessCoordinator$lock$1.n = 3;
                            Object objI = r3.i(multiProcessCoordinator$lock$1);
                            if (objI == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            obj = objI;
                            fileLock = fileLock2;
                            mutex = mutex2;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            kotlin.io.CloseableKt.a(closeable, null);
                            mutex.d(null);
                            return obj;
                        } catch (Throwable th3) {
                            th = th3;
                            fileLock = fileLock2;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fileLock = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    kotlin.io.CloseableKt.a(2, th6);
                    throw th7;
                }
            }
        } else {
            Mutex mutex3 = (Mutex) multiProcessCoordinator$lock$1.k;
            MultiProcessCoordinator multiProcessCoordinator = (MultiProcessCoordinator) multiProcessCoordinator$lock$1.i;
            ResultKt.b(obj);
            try {
                multiProcessCoordinator.getClass();
                throw null;
            } catch (Throwable th8) {
                multiProcessCoordinator$lock$1 = mutex3;
                th = th8;
            }
        }
        multiProcessCoordinator$lock$1.d(null);
        throw th;
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    /* JADX INFO: renamed from: d */
    public final Flow getC() {
        return null;
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public final Object e(Continuation continuation) {
        throw null;
    }
}
