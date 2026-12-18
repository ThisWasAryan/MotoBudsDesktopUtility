package androidx.room.coroutines;

import android.database.SQLException;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.BaseRoomConnectionManager;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import defpackage.j;
import defpackage.o;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.internal.ThreadLocalElement;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/coroutines/ConnectionPoolImpl;", "Landroidx/room/coroutines/ConnectionPool;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ConnectionPoolImpl implements ConnectionPool {
    public final Pool f;
    public final Pool g;
    public final ConnectionElementKey h;
    public final ThreadLocal i;
    public volatile boolean j;
    public final long k;
    public final int l;

    public ConnectionPoolImpl(final BaseRoomConnectionManager.DriverWrapper driverWrapper, final String str, int i) {
        str.getClass();
        this.h = new ConnectionElementKey();
        this.i = new ThreadLocal();
        Duration.Companion companion = Duration.g;
        this.k = DurationKt.e(30, DurationUnit.SECONDS);
        this.l = 2;
        if (i <= 0) {
            j.x("Maximum number of readers must be greater than 0");
            throw null;
        }
        final int i2 = 0;
        this.f = new Pool(i, new Function0() { // from class: s4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                String str2 = str;
                BaseRoomConnectionManager.DriverWrapper driverWrapper2 = driverWrapper;
                switch (i3) {
                    case 0:
                        SQLiteConnection sQLiteConnectionA = driverWrapper2.a(str2);
                        SQLite.a(sQLiteConnectionA, "PRAGMA query_only = 1");
                        return sQLiteConnectionA;
                    default:
                        return driverWrapper2.a(str2);
                }
            }
        });
        final int i3 = 1;
        this.g = new Pool(1, new Function0() { // from class: s4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                String str2 = str;
                BaseRoomConnectionManager.DriverWrapper driverWrapper2 = driverWrapper;
                switch (i4) {
                    case 0:
                        SQLiteConnection sQLiteConnectionA = driverWrapper2.a(str2);
                        SQLite.a(sQLiteConnectionA, "PRAGMA query_only = 1");
                        return sQLiteConnectionA;
                    default:
                        return driverWrapper2.a(str2);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0148 A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #1 {all -> 0x01a1, blocks: (B:64:0x0121, B:69:0x013d, B:71:0x0148, B:86:0x01a5, B:87:0x01ac), top: B:109:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0179  */
    /* JADX WARN: Code duplicated, block: B:77:0x0181  */
    /* JADX WARN: Code duplicated, block: B:79:0x0185  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0192  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a5 A[Catch: all -> 0x01a1, TRY_ENTER, TryCatch #1 {all -> 0x01a1, blocks: (B:64:0x0121, B:69:0x013d, B:71:0x0148, B:86:0x01a5, B:87:0x01ac), top: B:109:0x0121 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.room.coroutines.a] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.room.coroutines.Pool] */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.room.coroutines.Pool] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v8, types: [androidx.room.coroutines.Pool, java.lang.Object] */
    @Override // androidx.room.coroutines.ConnectionPool
    public final Object S0(boolean z, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        ConnectionPoolImpl$useConnection$1 connectionPoolImpl$useConnection$1;
        Ref.ObjectRef objectRef;
        Throwable th;
        ?? r2;
        CoroutineContext j;
        Function2 function3;
        ConnectionElementKey connectionElementKey;
        ?? r13;
        Ref.ObjectRef objectRef2;
        ?? r14;
        boolean z2;
        Object obj;
        Ref.ObjectRef objectRef3;
        ?? r3;
        PooledConnectionImpl pooledConnectionImpl;
        final boolean z3 = z;
        if (continuationImpl instanceof ConnectionPoolImpl$useConnection$1) {
            connectionPoolImpl$useConnection$1 = (ConnectionPoolImpl$useConnection$1) continuationImpl;
            int i = connectionPoolImpl$useConnection$1.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                connectionPoolImpl$useConnection$1.r = i - Integer.MIN_VALUE;
            } else {
                connectionPoolImpl$useConnection$1 = new ConnectionPoolImpl$useConnection$1(this, continuationImpl);
            }
        } else {
            connectionPoolImpl$useConnection$1 = new ConnectionPoolImpl$useConnection$1(this, continuationImpl);
        }
        Object objF = connectionPoolImpl$useConnection$1.p;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = connectionPoolImpl$useConnection$1.r;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.b(objF);
                return objF;
            }
            if (i2 == 2) {
                ResultKt.b(objF);
                return objF;
            }
            if (i2 == 3) {
                z3 = connectionPoolImpl$useConnection$1.i;
                connectionElementKey = (ConnectionElementKey) connectionPoolImpl$useConnection$1.o;
                Ref.ObjectRef objectRef4 = connectionPoolImpl$useConnection$1.n;
                CoroutineContext coroutineContext = connectionPoolImpl$useConnection$1.m;
                Ref.ObjectRef objectRef5 = connectionPoolImpl$useConnection$1.l;
                Pool pool = (Pool) connectionPoolImpl$useConnection$1.k;
                function3 = (Function2) connectionPoolImpl$useConnection$1.j;
                try {
                    ResultKt.b(objF);
                    objectRef2 = objectRef4;
                    objectRef = objectRef5;
                    j = coroutineContext;
                    r13 = pool;
                    try {
                        ConnectionWithLock connectionWithLock = (ConnectionWithLock) objF;
                        connectionWithLock.getClass();
                        j.getClass();
                        connectionWithLock.h = j;
                        connectionWithLock.i = new Throwable();
                        if (this.f == this.g && z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objectRef2.f = new PooledConnectionImpl(connectionElementKey, connectionWithLock, z2);
                        obj = objectRef.f;
                        if (obj != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        PooledConnectionImpl pooledConnectionImpl2 = (PooledConnectionImpl) obj;
                        ConnectionElement connectionElement = new ConnectionElement(this.h, pooledConnectionImpl2);
                        ThreadLocal threadLocal = this.i;
                        threadLocal.getClass();
                        CoroutineContext coroutineContextC = CoroutineContext.Element.DefaultImpls.c(connectionElement, new ThreadLocalElement(pooledConnectionImpl2, threadLocal));
                        ConnectionPoolImpl$useConnection$4 connectionPoolImpl$useConnection$4 = new ConnectionPoolImpl$useConnection$4(function3, objectRef, null);
                        connectionPoolImpl$useConnection$1.j = r13;
                        connectionPoolImpl$useConnection$1.k = objectRef;
                        connectionPoolImpl$useConnection$1.l = null;
                        connectionPoolImpl$useConnection$1.m = null;
                        connectionPoolImpl$useConnection$1.n = null;
                        connectionPoolImpl$useConnection$1.o = null;
                        connectionPoolImpl$useConnection$1.r = 4;
                        objF = BuildersKt.f(coroutineContextC, connectionPoolImpl$useConnection$4, connectionPoolImpl$useConnection$1);
                        if (objF != coroutineSingletons) {
                            objectRef3 = objectRef;
                            r3 = r13;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th2) {
                        th = th2;
                        r14 = r13;
                        r2 = r14;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    objectRef = objectRef5;
                    r14 = pool;
                    r2 = r14;
                    throw th;
                }
            }
            if (i2 != 4) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            objectRef3 = (Ref.ObjectRef) connectionPoolImpl$useConnection$1.k;
            Pool pool2 = (Pool) connectionPoolImpl$useConnection$1.j;
            try {
                ResultKt.b(objF);
                r3 = pool2;
            } catch (Throwable th4) {
                objectRef = objectRef3;
                th = th4;
                r2 = pool2;
            }
            pooledConnectionImpl = (PooledConnectionImpl) objectRef3.f;
            if (pooledConnectionImpl != null) {
                if (!pooledConnectionImpl.e) {
                    pooledConnectionImpl.e = true;
                    if (pooledConnectionImpl.b.f.x()) {
                        SQLite.a(pooledConnectionImpl.b, "ROLLBACK TRANSACTION");
                    }
                }
                ConnectionWithLock connectionWithLock2 = pooledConnectionImpl.b;
                connectionWithLock2.h = null;
                connectionWithLock2.i = null;
                r3.e(connectionWithLock2);
            }
            return objF;
        }
        ResultKt.b(objF);
        if (this.j) {
            SQLite.b(21, "Connection pool is closed");
            throw null;
        }
        PooledConnectionImpl pooledConnectionImpl3 = (PooledConnectionImpl) this.i.get();
        if (pooledConnectionImpl3 == null) {
            ConnectionElement connectionElement2 = (ConnectionElement) connectionPoolImpl$useConnection$1.getJ().F(this.h);
            pooledConnectionImpl3 = connectionElement2 != null ? connectionElement2.g : null;
        }
        if (pooledConnectionImpl3 == null) {
            ?? r4 = z3 ? this.f : this.g;
            objectRef = new Ref.ObjectRef();
            try {
                j = connectionPoolImpl$useConnection$1.getJ();
                ConnectionElementKey connectionElementKey2 = this.h;
                long j2 = this.k;
                ?? r11 = new Function0() { // from class: androidx.room.coroutines.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String str = z3 ? "reader" : "writer";
                        StringBuilder sb = new StringBuilder();
                        sb.append("Timed out attempting to acquire a " + str + " connection.");
                        sb.append("\n\nWriter pool:\n");
                        ConnectionPoolImpl connectionPoolImpl = this.f;
                        connectionPoolImpl.g.d(sb);
                        sb.append("Reader pool:");
                        sb.append('\n');
                        connectionPoolImpl.f.d(sb);
                        try {
                            SQLite.b(5, sb.toString());
                            throw null;
                        } catch (SQLException e) {
                            int i3 = connectionPoolImpl.l;
                            if (i3 == 1) {
                                throw e;
                            }
                            if (i3 == 2) {
                                e.printStackTrace();
                            }
                            return Unit.a;
                        }
                    }
                };
                connectionPoolImpl$useConnection$1.j = function2;
                connectionPoolImpl$useConnection$1.k = r4;
                connectionPoolImpl$useConnection$1.l = objectRef;
                connectionPoolImpl$useConnection$1.m = j;
                connectionPoolImpl$useConnection$1.n = objectRef;
                connectionPoolImpl$useConnection$1.o = connectionElementKey2;
                connectionPoolImpl$useConnection$1.i = z3;
                connectionPoolImpl$useConnection$1.r = 3;
                Object objB = r4.b(j2, r11, connectionPoolImpl$useConnection$1);
                if (objB != coroutineSingletons) {
                    function3 = function2;
                    connectionElementKey = connectionElementKey2;
                    r13 = r4;
                    objF = objB;
                    objectRef2 = objectRef;
                    ConnectionWithLock connectionWithLock3 = (ConnectionWithLock) objF;
                    connectionWithLock3.getClass();
                    j.getClass();
                    connectionWithLock3.h = j;
                    connectionWithLock3.i = new Throwable();
                    if (this.f == this.g) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    objectRef2.f = new PooledConnectionImpl(connectionElementKey, connectionWithLock3, z2);
                    obj = objectRef.f;
                    if (obj != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    PooledConnectionImpl pooledConnectionImpl4 = (PooledConnectionImpl) obj;
                    ConnectionElement connectionElement3 = new ConnectionElement(this.h, pooledConnectionImpl4);
                    ThreadLocal threadLocal2 = this.i;
                    threadLocal2.getClass();
                    CoroutineContext coroutineContextC2 = CoroutineContext.Element.DefaultImpls.c(connectionElement3, new ThreadLocalElement(pooledConnectionImpl4, threadLocal2));
                    ConnectionPoolImpl$useConnection$4 connectionPoolImpl$useConnection$5 = new ConnectionPoolImpl$useConnection$4(function3, objectRef, null);
                    connectionPoolImpl$useConnection$1.j = r13;
                    connectionPoolImpl$useConnection$1.k = objectRef;
                    connectionPoolImpl$useConnection$1.l = null;
                    connectionPoolImpl$useConnection$1.m = null;
                    connectionPoolImpl$useConnection$1.n = null;
                    connectionPoolImpl$useConnection$1.o = null;
                    connectionPoolImpl$useConnection$1.r = 4;
                    objF = BuildersKt.f(coroutineContextC2, connectionPoolImpl$useConnection$5, connectionPoolImpl$useConnection$1);
                    if (objF != coroutineSingletons) {
                        objectRef3 = objectRef;
                        r3 = r13;
                        pooledConnectionImpl = (PooledConnectionImpl) objectRef3.f;
                        if (pooledConnectionImpl != null) {
                            if (!pooledConnectionImpl.e) {
                                pooledConnectionImpl.e = true;
                                if (pooledConnectionImpl.b.f.x()) {
                                    SQLite.a(pooledConnectionImpl.b, "ROLLBACK TRANSACTION");
                                }
                            }
                            ConnectionWithLock connectionWithLock4 = pooledConnectionImpl.b;
                            connectionWithLock4.h = null;
                            connectionWithLock4.i = null;
                            r3.e(connectionWithLock4);
                        }
                        return objF;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                r2 = r4;
            }
        } else {
            if (!z3 && pooledConnectionImpl3.c) {
                SQLite.b(1, "Cannot upgrade connection from reader to writer");
                throw null;
            }
            if (connectionPoolImpl$useConnection$1.getJ().F(this.h) == null) {
                ConnectionElement connectionElement4 = new ConnectionElement(this.h, pooledConnectionImpl3);
                ThreadLocal threadLocal3 = this.i;
                threadLocal3.getClass();
                CoroutineContext coroutineContextC3 = CoroutineContext.Element.DefaultImpls.c(connectionElement4, new ThreadLocalElement(pooledConnectionImpl3, threadLocal3));
                ConnectionPoolImpl$useConnection$2 connectionPoolImpl$useConnection$2 = new ConnectionPoolImpl$useConnection$2(function2, pooledConnectionImpl3, null);
                connectionPoolImpl$useConnection$1.r = 1;
                Object objF2 = BuildersKt.f(coroutineContextC3, connectionPoolImpl$useConnection$2, connectionPoolImpl$useConnection$1);
                if (objF2 != coroutineSingletons) {
                    return objF2;
                }
            } else {
                connectionPoolImpl$useConnection$1.r = 2;
                Object objInvoke = function2.invoke(pooledConnectionImpl3, connectionPoolImpl$useConnection$1);
                if (objInvoke != coroutineSingletons) {
                    return objInvoke;
                }
            }
        }
        return coroutineSingletons;
        try {
            throw th;
        } catch (Throwable th6) {
            try {
                PooledConnectionImpl pooledConnectionImpl5 = (PooledConnectionImpl) objectRef.f;
                if (pooledConnectionImpl5 == null) {
                    throw th6;
                }
                if (!pooledConnectionImpl5.e) {
                    pooledConnectionImpl5.e = true;
                    if (pooledConnectionImpl5.b.f.x()) {
                        SQLite.a(pooledConnectionImpl5.b, "ROLLBACK TRANSACTION");
                    }
                }
                ConnectionWithLock connectionWithLock5 = pooledConnectionImpl5.b;
                connectionWithLock5.h = null;
                connectionWithLock5.i = null;
                r2.e(connectionWithLock5);
                throw th6;
            } catch (Throwable th7) {
                ExceptionsKt.a(th, th7);
                throw th6;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.f.c();
        this.g.c();
    }

    public ConnectionPoolImpl(BaseRoomConnectionManager.DriverWrapper driverWrapper) {
        this.h = new ConnectionElementKey();
        this.i = new ThreadLocal();
        Duration.Companion companion = Duration.g;
        this.k = DurationKt.e(30, DurationUnit.SECONDS);
        this.l = 2;
        Pool pool = new Pool(1, new o(12, driverWrapper));
        this.f = pool;
        this.g = pool;
    }
}
