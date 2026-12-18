package androidx.room.coroutines;

import android.database.SQLException;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.TransactionScope;
import androidx.room.Transactor;
import androidx.room.concurrent.ThreadLocal_jvmAndroidKt;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import defpackage.j;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Landroidx/room/coroutines/PooledConnectionImpl;", "Landroidx/room/Transactor;", "Landroidx/room/coroutines/RawConnectionAccessor;", "TransactionItem", "TransactionImpl", "StatementWrapper", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class PooledConnectionImpl implements Transactor, RawConnectionAccessor {
    public final ConnectionElementKey a;
    public final ConnectionWithLock b;
    public final boolean c;
    public final ArrayDeque d;
    public volatile boolean e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/coroutines/PooledConnectionImpl$StatementWrapper;", "Landroidx/sqlite/SQLiteStatement;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class StatementWrapper implements SQLiteStatement {
        public final SQLiteStatement f;
        public final long g;
        public final /* synthetic */ PooledConnectionImpl h;

        public StatementWrapper(PooledConnectionImpl pooledConnectionImpl, SQLiteStatement sQLiteStatement) {
            sQLiteStatement.getClass();
            this.h = pooledConnectionImpl;
            this.f = sQLiteStatement;
            this.g = ThreadLocal_jvmAndroidKt.a();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean J1() {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                return this.f.J1();
            }
            SQLite.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String a1(int i) {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                return this.f.a1(i);
            }
            SQLite.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws Exception {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                this.f.close();
            } else {
                SQLite.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final byte[] getBlob(int i) {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                return this.f.getBlob(i);
            }
            SQLite.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final int getColumnCount() {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                return this.f.getColumnCount();
            }
            SQLite.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getColumnName(int i) {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                return this.f.getColumnName(i);
            }
            SQLite.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                return this.f.getLong(i);
            }
            SQLite.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                return this.f.isNull(i);
            }
            SQLite.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void p(long j, int i) {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                this.f.p(j, i);
            } else {
                SQLite.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void q0(int i, String str) {
            str.getClass();
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                this.f.q0(i, str);
            } else {
                SQLite.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void reset() {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                this.f.reset();
            } else {
                SQLite.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void s1(byte[] bArr) {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                this.f.s1(bArr);
            } else {
                SQLite.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void u(int i) {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                this.f.u(i);
            } else {
                SQLite.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void y() {
            if (this.h.e) {
                SQLite.b(21, "Statement is recycled");
                throw null;
            }
            if (this.g == ThreadLocal_jvmAndroidKt.a()) {
                this.f.y();
            } else {
                SQLite.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/coroutines/PooledConnectionImpl$TransactionImpl;", "T", "Landroidx/room/TransactionScope;", "Landroidx/room/coroutines/RawConnectionAccessor;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class TransactionImpl<T> implements TransactionScope<T>, RawConnectionAccessor {
        public TransactionImpl() {
        }

        @Override // androidx.room.PooledConnection
        public final Object b(String str, Function1 function1, ContinuationImpl continuationImpl) {
            return PooledConnectionImpl.this.b(str, function1, continuationImpl);
        }

        @Override // androidx.room.coroutines.RawConnectionAccessor
        /* JADX INFO: renamed from: d */
        public final SQLiteConnection getB() {
            return PooledConnectionImpl.this.b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/coroutines/PooledConnectionImpl$TransactionItem;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class TransactionItem {
        public final int a;
        public final boolean b = false;

        public TransactionItem(int i) {
            this.a = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[Transactor.SQLiteTransactionType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Transactor.SQLiteTransactionType sQLiteTransactionType = Transactor.SQLiteTransactionType.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Transactor.SQLiteTransactionType sQLiteTransactionType2 = Transactor.SQLiteTransactionType.f;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public PooledConnectionImpl(ConnectionElementKey connectionElementKey, ConnectionWithLock connectionWithLock, boolean z) {
        connectionElementKey.getClass();
        this.a = connectionElementKey;
        this.b = connectionWithLock;
        this.c = z;
        this.d = new ArrayDeque();
    }

    @Override // androidx.room.Transactor
    public final Object a(Transactor.SQLiteTransactionType sQLiteTransactionType, Function2 function2, SuspendLambda suspendLambda) {
        if (this.e) {
            SQLite.b(21, "Connection is recycled");
            throw null;
        }
        ConnectionElement connectionElement = (ConnectionElement) suspendLambda.getG().F(this.a);
        if (connectionElement != null && connectionElement.g == this) {
            return g(sQLiteTransactionType, function2, suspendLambda);
        }
        SQLite.b(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.PooledConnection
    public final Object b(String str, Function1 function1, ContinuationImpl continuationImpl) {
        PooledConnectionImpl$usePrepared$1 pooledConnectionImpl$usePrepared$1;
        Mutex mutex;
        if (continuationImpl instanceof PooledConnectionImpl$usePrepared$1) {
            pooledConnectionImpl$usePrepared$1 = (PooledConnectionImpl$usePrepared$1) continuationImpl;
            int i = pooledConnectionImpl$usePrepared$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$usePrepared$1.n = i - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$usePrepared$1 = new PooledConnectionImpl$usePrepared$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$usePrepared$1 = new PooledConnectionImpl$usePrepared$1(this, continuationImpl);
        }
        Object obj = pooledConnectionImpl$usePrepared$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = pooledConnectionImpl$usePrepared$1.n;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (this.e) {
                SQLite.b(21, "Connection is recycled");
                throw null;
            }
            ConnectionElement connectionElement = (ConnectionElement) pooledConnectionImpl$usePrepared$1.getG().F(this.a);
            if (connectionElement == null || connectionElement.g != this) {
                SQLite.b(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            ConnectionWithLock connectionWithLock = this.b;
            pooledConnectionImpl$usePrepared$1.i = str;
            pooledConnectionImpl$usePrepared$1.j = function1;
            pooledConnectionImpl$usePrepared$1.k = connectionWithLock;
            pooledConnectionImpl$usePrepared$1.n = 1;
            Object objA = connectionWithLock.g.a(pooledConnectionImpl$usePrepared$1);
            mutex = connectionWithLock;
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) pooledConnectionImpl$usePrepared$1.k;
            function1 = pooledConnectionImpl$usePrepared$1.j;
            String str2 = pooledConnectionImpl$usePrepared$1.i;
            ResultKt.b(obj);
            mutex = mutex2;
            str = str2;
        }
        try {
            StatementWrapper statementWrapper = new StatementWrapper(this, this.b.S1(str));
            try {
                Object objI = function1.i(statementWrapper);
                AutoCloseableKt.a(statementWrapper, null);
                mutex.d(null);
                return objI;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.a(statementWrapper, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            mutex.d(null);
            throw th3;
        }
    }

    @Override // androidx.room.Transactor
    public final Boolean c(Continuation continuation) {
        if (this.e) {
            SQLite.b(21, "Connection is recycled");
            throw null;
        }
        ConnectionElement connectionElement = (ConnectionElement) continuation.getG().F(this.a);
        if (connectionElement != null && connectionElement.g == this) {
            return Boolean.valueOf(!this.d.isEmpty() || this.b.f.x());
        }
        SQLite.b(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // androidx.room.coroutines.RawConnectionAccessor
    /* JADX INFO: renamed from: d */
    public final SQLiteConnection getB() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(Transactor.SQLiteTransactionType sQLiteTransactionType, ContinuationImpl continuationImpl) {
        PooledConnectionImpl$beginTransaction$1 pooledConnectionImpl$beginTransaction$1;
        Mutex mutex;
        ArrayDeque arrayDeque = this.d;
        if (continuationImpl instanceof PooledConnectionImpl$beginTransaction$1) {
            pooledConnectionImpl$beginTransaction$1 = (PooledConnectionImpl$beginTransaction$1) continuationImpl;
            int i = pooledConnectionImpl$beginTransaction$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$beginTransaction$1.m = i - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$beginTransaction$1 = new PooledConnectionImpl$beginTransaction$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$beginTransaction$1 = new PooledConnectionImpl$beginTransaction$1(this, continuationImpl);
        }
        Object obj = pooledConnectionImpl$beginTransaction$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = pooledConnectionImpl$beginTransaction$1.m;
        ConnectionWithLock connectionWithLock = this.b;
        if (i2 == 0) {
            ResultKt.b(obj);
            pooledConnectionImpl$beginTransaction$1.i = sQLiteTransactionType;
            pooledConnectionImpl$beginTransaction$1.j = connectionWithLock;
            pooledConnectionImpl$beginTransaction$1.m = 1;
            if (connectionWithLock.g.a(pooledConnectionImpl$beginTransaction$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex = connectionWithLock;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) pooledConnectionImpl$beginTransaction$1.j;
            Transactor.SQLiteTransactionType sQLiteTransactionType2 = pooledConnectionImpl$beginTransaction$1.i;
            ResultKt.b(obj);
            mutex = mutex2;
            sQLiteTransactionType = sQLiteTransactionType2;
        }
        try {
            int i3 = arrayDeque.h;
            if (arrayDeque.isEmpty()) {
                int iOrdinal = sQLiteTransactionType.ordinal();
                if (iOrdinal == 0) {
                    SQLite.a(connectionWithLock, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    SQLite.a(connectionWithLock, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SQLite.a(connectionWithLock, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                SQLite.a(connectionWithLock, "SAVEPOINT '" + i3 + '\'');
            }
            arrayDeque.addLast(new TransactionItem(i3));
            Unit unit = Unit.a;
            mutex.d(null);
            return unit;
        } catch (Throwable th) {
            mutex.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f(boolean z, ContinuationImpl continuationImpl) {
        PooledConnectionImpl$endTransaction$1 pooledConnectionImpl$endTransaction$1;
        Mutex mutex;
        ArrayDeque arrayDeque = this.d;
        if (continuationImpl instanceof PooledConnectionImpl$endTransaction$1) {
            pooledConnectionImpl$endTransaction$1 = (PooledConnectionImpl$endTransaction$1) continuationImpl;
            int i = pooledConnectionImpl$endTransaction$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$endTransaction$1.m = i - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$endTransaction$1 = new PooledConnectionImpl$endTransaction$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$endTransaction$1 = new PooledConnectionImpl$endTransaction$1(this, continuationImpl);
        }
        Object obj = pooledConnectionImpl$endTransaction$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = pooledConnectionImpl$endTransaction$1.m;
        ConnectionWithLock connectionWithLock = this.b;
        if (i2 == 0) {
            ResultKt.b(obj);
            pooledConnectionImpl$endTransaction$1.j = connectionWithLock;
            pooledConnectionImpl$endTransaction$1.i = z;
            pooledConnectionImpl$endTransaction$1.m = 1;
            if (connectionWithLock.g.a(pooledConnectionImpl$endTransaction$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex = connectionWithLock;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = pooledConnectionImpl$endTransaction$1.i;
            mutex = (Mutex) pooledConnectionImpl$endTransaction$1.j;
            ResultKt.b(obj);
        }
        try {
            if (arrayDeque.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            TransactionItem transactionItem = (TransactionItem) CollectionsKt.U(arrayDeque);
            if (!z || transactionItem.b) {
                if (arrayDeque.isEmpty()) {
                    SQLite.a(connectionWithLock, "ROLLBACK TRANSACTION");
                } else {
                    SQLite.a(connectionWithLock, "ROLLBACK TRANSACTION TO SAVEPOINT '" + transactionItem.a + '\'');
                }
            } else if (arrayDeque.isEmpty()) {
                SQLite.a(connectionWithLock, "END TRANSACTION");
            } else {
                SQLite.a(connectionWithLock, "RELEASE SAVEPOINT '" + transactionItem.a + '\'');
            }
            Unit unit = Unit.a;
            mutex.d(null);
            return unit;
        } catch (Throwable th) {
            mutex.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(Transactor.SQLiteTransactionType sQLiteTransactionType, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        PooledConnectionImpl$transaction$1 pooledConnectionImpl$transaction$1;
        Throwable th;
        Throwable th2;
        int i;
        boolean z;
        if (continuationImpl instanceof PooledConnectionImpl$transaction$1) {
            pooledConnectionImpl$transaction$1 = (PooledConnectionImpl$transaction$1) continuationImpl;
            int i2 = pooledConnectionImpl$transaction$1.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$transaction$1.n = i2 - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$transaction$1 = new PooledConnectionImpl$transaction$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$transaction$1 = new PooledConnectionImpl$transaction$1(this, continuationImpl);
        }
        Object objInvoke = pooledConnectionImpl$transaction$1.l;
        Object obj = CoroutineSingletons.f;
        int i3 = pooledConnectionImpl$transaction$1.n;
        Throwable th3 = null;
        try {
            if (i3 == 0) {
                ResultKt.b(objInvoke);
                if (sQLiteTransactionType == null) {
                    sQLiteTransactionType = Transactor.SQLiteTransactionType.f;
                }
                pooledConnectionImpl$transaction$1.i = function2;
                pooledConnectionImpl$transaction$1.n = 1;
                if (e(sQLiteTransactionType, pooledConnectionImpl$transaction$1) != obj) {
                }
                return obj;
            }
            if (i3 == 1) {
                function2 = (Function2) pooledConnectionImpl$transaction$1.i;
                ResultKt.b(objInvoke);
            } else {
                if (i3 != 2) {
                    if (i3 == 3 || i3 == 4) {
                        Object obj2 = pooledConnectionImpl$transaction$1.i;
                        ResultKt.b(objInvoke);
                        return obj2;
                    }
                    if (i3 != 5) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = pooledConnectionImpl$transaction$1.j;
                    th2 = (Throwable) pooledConnectionImpl$transaction$1.i;
                    try {
                        ResultKt.b(objInvoke);
                        throw th;
                    } catch (SQLException e) {
                        e = e;
                        if (th2 != null) {
                            throw e;
                        }
                        ExceptionsKt.a(th2, e);
                        throw th;
                    }
                }
                i = pooledConnectionImpl$transaction$1.k;
                ResultKt.b(objInvoke);
            }
            z = i != 0;
            pooledConnectionImpl$transaction$1.i = objInvoke;
            pooledConnectionImpl$transaction$1.n = 3;
            if (f(z, pooledConnectionImpl$transaction$1) != obj) {
                return obj;
            }
            return objInvoke;
            TransactionImpl transactionImpl = new TransactionImpl();
            pooledConnectionImpl$transaction$1.i = null;
            pooledConnectionImpl$transaction$1.k = 1;
            pooledConnectionImpl$transaction$1.n = 2;
            objInvoke = function2.invoke(transactionImpl, pooledConnectionImpl$transaction$1);
            if (objInvoke != obj) {
                i = 1;
                if (i != 0) {
                }
                pooledConnectionImpl$transaction$1.i = objInvoke;
                pooledConnectionImpl$transaction$1.n = 3;
                if (f(z, pooledConnectionImpl$transaction$1) != obj) {
                    return objInvoke;
                }
            }
        } catch (Throwable th4) {
            try {
                if (th4 instanceof ConnectionPool.RollbackException) {
                    pooledConnectionImpl$transaction$1.i = null;
                    pooledConnectionImpl$transaction$1.n = 4;
                    if (f(false, pooledConnectionImpl$transaction$1) == obj) {
                        return obj;
                    }
                    return null;
                }
                try {
                    throw th4;
                } catch (Throwable th5) {
                    th3 = th4;
                    th = th5;
                    try {
                        pooledConnectionImpl$transaction$1.i = th3;
                        pooledConnectionImpl$transaction$1.j = th;
                        pooledConnectionImpl$transaction$1.n = 5;
                        if (f(false, pooledConnectionImpl$transaction$1) != obj) {
                            throw th;
                        }
                        return obj;
                    } catch (SQLException e2) {
                        e = e2;
                        th = th;
                        th2 = th3;
                        if (th2 != null) {
                            throw e;
                        }
                        ExceptionsKt.a(th2, e);
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
        return obj;
    }
}
