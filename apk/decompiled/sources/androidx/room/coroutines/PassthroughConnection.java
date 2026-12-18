package androidx.room.coroutines;

import android.database.SQLException;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.TransactionScope;
import androidx.room.Transactor;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import defpackage.j;
import defpackage.y5;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/coroutines/PassthroughConnection;", "Landroidx/room/Transactor;", "Landroidx/room/coroutines/RawConnectionAccessor;", "PassthroughTransactor", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class PassthroughConnection implements Transactor, RawConnectionAccessor {
    public final Function2 a;
    public final SQLiteConnection b;
    public final AtomicInteger c;
    public Transactor.SQLiteTransactionType d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/coroutines/PassthroughConnection$PassthroughTransactor;", "T", "Landroidx/room/TransactionScope;", "Landroidx/room/coroutines/RawConnectionAccessor;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public final class PassthroughTransactor<T> implements TransactionScope<T>, RawConnectionAccessor {
        public PassthroughTransactor() {
        }

        @Override // androidx.room.PooledConnection
        public final Object b(String str, Function1 function1, ContinuationImpl continuationImpl) {
            return PassthroughConnection.this.b(str, function1, continuationImpl);
        }

        @Override // androidx.room.coroutines.RawConnectionAccessor
        /* JADX INFO: renamed from: d */
        public final SQLiteConnection getB() {
            return PassthroughConnection.this.b;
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

    public PassthroughConnection(Function2 function2, SQLiteConnection sQLiteConnection) {
        sQLiteConnection.getClass();
        this.a = function2;
        this.b = sQLiteConnection;
        this.c = new AtomicInteger(0);
    }

    @Override // androidx.room.Transactor
    public final Object a(Transactor.SQLiteTransactionType sQLiteTransactionType, Function2 function2, SuspendLambda suspendLambda) {
        Object objInvoke = this.a.invoke(new PassthroughConnection$withTransaction$2(this, sQLiteTransactionType, function2, null), suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        return objInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.PooledConnection
    public final Object b(String str, Function1 function1, ContinuationImpl continuationImpl) {
        PassthroughConnection$usePrepared$1 passthroughConnection$usePrepared$1;
        if (continuationImpl instanceof PassthroughConnection$usePrepared$1) {
            passthroughConnection$usePrepared$1 = (PassthroughConnection$usePrepared$1) continuationImpl;
            int i = passthroughConnection$usePrepared$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                passthroughConnection$usePrepared$1.m = i - Integer.MIN_VALUE;
            } else {
                passthroughConnection$usePrepared$1 = new PassthroughConnection$usePrepared$1(this, continuationImpl);
            }
        } else {
            passthroughConnection$usePrepared$1 = new PassthroughConnection$usePrepared$1(this, continuationImpl);
        }
        Object objC = passthroughConnection$usePrepared$1.k;
        Object obj = CoroutineSingletons.f;
        int i2 = passthroughConnection$usePrepared$1.m;
        if (i2 == 0) {
            ResultKt.b(objC);
            passthroughConnection$usePrepared$1.i = str;
            passthroughConnection$usePrepared$1.j = function1;
            passthroughConnection$usePrepared$1.m = 1;
            objC = c(passthroughConnection$usePrepared$1);
            if (objC != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.b(objC);
                return objC;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function1 = passthroughConnection$usePrepared$1.j;
        str = passthroughConnection$usePrepared$1.i;
        ResultKt.b(objC);
        if (((Boolean) objC).booleanValue()) {
            PassthroughConnection$usePrepared$2 passthroughConnection$usePrepared$2 = new PassthroughConnection$usePrepared$2(this, str, function1, null);
            passthroughConnection$usePrepared$1.i = null;
            passthroughConnection$usePrepared$1.j = null;
            passthroughConnection$usePrepared$1.m = 2;
            Object objInvoke = this.a.invoke(passthroughConnection$usePrepared$2, passthroughConnection$usePrepared$1);
            return objInvoke == obj ? obj : objInvoke;
        }
        SQLiteStatement sQLiteStatementS1 = this.b.S1(str);
        try {
            Object objI = function1.i(sQLiteStatementS1);
            AutoCloseableKt.a(sQLiteStatementS1, null);
            return objI;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.a(sQLiteStatementS1, th);
                throw th2;
            }
        }
    }

    @Override // androidx.room.Transactor
    public final Boolean c(Continuation continuation) {
        return Boolean.valueOf(this.d != null || this.b.x());
    }

    @Override // androidx.room.coroutines.RawConnectionAccessor
    /* JADX INFO: renamed from: d, reason: from getter */
    public final SQLiteConnection getB() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Transactor.SQLiteTransactionType sQLiteTransactionType, Function2 function2, ContinuationImpl continuationImpl) {
        PassthroughConnection$transaction$1 passthroughConnection$transaction$1;
        if (continuationImpl instanceof PassthroughConnection$transaction$1) {
            passthroughConnection$transaction$1 = (PassthroughConnection$transaction$1) continuationImpl;
            int i = passthroughConnection$transaction$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                passthroughConnection$transaction$1.l = i - Integer.MIN_VALUE;
            } else {
                passthroughConnection$transaction$1 = new PassthroughConnection$transaction$1(this, continuationImpl);
            }
        } else {
            passthroughConnection$transaction$1 = new PassthroughConnection$transaction$1(this, continuationImpl);
        }
        Object objInvoke = passthroughConnection$transaction$1.j;
        Object obj = CoroutineSingletons.f;
        int i2 = passthroughConnection$transaction$1.l;
        AtomicInteger atomicInteger = this.c;
        int i3 = 1;
        SQLiteConnection sQLiteConnection = this.b;
        try {
            if (i2 == 0) {
                ResultKt.b(objInvoke);
                int iOrdinal = sQLiteTransactionType.ordinal();
                if (iOrdinal == 0) {
                    SQLite.a(sQLiteConnection, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    SQLite.a(sQLiteConnection, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        y5.d();
                        return null;
                    }
                    SQLite.a(sQLiteConnection, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.d = sQLiteTransactionType;
                }
                Object passthroughTransactor = new PassthroughTransactor();
                passthroughConnection$transaction$1.i = 1;
                passthroughConnection$transaction$1.l = 1;
                objInvoke = function2.invoke(passthroughTransactor, passthroughConnection$transaction$1);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = passthroughConnection$transaction$1.i;
                ResultKt.b(objInvoke);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.d = null;
            }
            if (i3 != 0) {
                SQLite.a(sQLiteConnection, "END TRANSACTION");
                return objInvoke;
            }
            SQLite.a(sQLiteConnection, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th) {
            th = th;
            try {
                if (th instanceof ConnectionPool.RollbackException) {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.d = null;
                    }
                    SQLite.a(sQLiteConnection, "ROLLBACK TRANSACTION");
                    return null;
                }
                try {
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (atomicInteger.decrementAndGet() == 0) {
                            this.d = null;
                        }
                        SQLite.a(sQLiteConnection, "ROLLBACK TRANSACTION");
                    } catch (SQLException e) {
                        if (th == null) {
                            throw e;
                        }
                        ExceptionsKt.a(th, e);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = null;
            }
        }
    }
}
