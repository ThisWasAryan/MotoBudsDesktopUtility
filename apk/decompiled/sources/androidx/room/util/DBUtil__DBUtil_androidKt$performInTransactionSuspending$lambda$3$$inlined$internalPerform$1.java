package androidx.room.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.TransactionScope;
import androidx.room.Transactor;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "R", "transactor", "Landroidx/room/Transactor;", "androidx/room/util/DBUtil__DBUtilKt$internalPerform$2"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, 60, 172}, m = "invokeSuspend")
@SourceDebugExtension
public final class DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1 extends SuspendLambda implements Function2<Transactor, Continuation<Object>, Object> {
    public Transactor.SQLiteTransactionType j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ RoomDatabase m;
    public final /* synthetic */ Function1 n;

    /* JADX INFO: renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\n¨\u0006\u0003"}, d2 = {"<anonymous>", "R", "Landroidx/room/TransactionScope;", "androidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {60}, m = "invokeSuspend")
    @SourceDebugExtension
    public final class AnonymousClass1 extends SuspendLambda implements Function2<TransactionScope<Object>, Continuation<Object>, Object> {
        public int j;
        public /* synthetic */ Object k;
        public final /* synthetic */ Function1 l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.l = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation, this.l);
            anonymousClass1.k = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((TransactionScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.b(obj);
                    return obj;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
            this.j = 1;
            Object objI = this.l.i(this);
            return objI == coroutineSingletons ? coroutineSingletons : objI;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1(RoomDatabase roomDatabase, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.m = roomDatabase;
        this.n = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1(this.m, continuation, this.n);
        dBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1.l = obj;
        return dBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1) create((Transactor) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0092 A[PHI: r1 r10
  0x0092: PHI (r1v7 androidx.room.Transactor) = (r1v4 androidx.room.Transactor), (r1v11 androidx.room.Transactor) binds: [B:31:0x008f, B:15:0x0029] A[DONT_GENERATE, DONT_INLINE]
  0x0092: PHI (r10v13 java.lang.Object) = (r10v11 java.lang.Object), (r10v0 java.lang.Object) binds: [B:31:0x008f, B:15:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Transactor.SQLiteTransactionType sQLiteTransactionType;
        Transactor transactor;
        Transactor.SQLiteTransactionType sQLiteTransactionType2;
        Transactor transactor2;
        Transactor transactor3;
        Boolean boolC;
        Object obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        RoomDatabase roomDatabase = this.m;
        if (i == 0) {
            ResultKt.b(obj);
            Transactor transactor4 = (Transactor) this.l;
            sQLiteTransactionType = Transactor.SQLiteTransactionType.g;
            this.l = transactor4;
            this.j = sQLiteTransactionType;
            this.k = 1;
            Boolean boolC2 = transactor4.c(this);
            if (boolC2 != coroutineSingletons) {
                transactor = transactor4;
                obj = boolC2;
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            sQLiteTransactionType = this.j;
            transactor = (Transactor) this.l;
            ResultKt.b(obj);
        } else {
            if (i == 2) {
                sQLiteTransactionType = this.j;
                transactor3 = (Transactor) this.l;
                ResultKt.b(obj);
                sQLiteTransactionType2 = sQLiteTransactionType;
                transactor2 = transactor3;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.n);
                this.l = transactor2;
                this.j = null;
                this.k = 3;
                obj = transactor2.a(sQLiteTransactionType2, anonymousClass1, this);
                if (obj != coroutineSingletons) {
                    this.l = obj;
                    this.k = 4;
                    boolC = transactor2.c(this);
                    if (boolC != coroutineSingletons) {
                        Object obj3 = obj;
                        obj = boolC;
                        obj2 = obj3;
                    }
                }
                return coroutineSingletons;
            }
            if (i == 3) {
                transactor2 = (Transactor) this.l;
                ResultKt.b(obj);
                this.l = obj;
                this.k = 4;
                boolC = transactor2.c(this);
                if (boolC != coroutineSingletons) {
                    Object obj4 = obj;
                    obj = boolC;
                    obj2 = obj4;
                }
                return coroutineSingletons;
            }
            if (i != 4) {
                if (i == 5) {
                    ResultKt.b(obj);
                    return obj;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.l;
            ResultKt.b(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            roomDatabase.k().c();
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            sQLiteTransactionType2 = sQLiteTransactionType;
            transactor2 = transactor;
            AnonymousClass1 anonymousClass2 = new AnonymousClass1(null, this.n);
            this.l = transactor2;
            this.j = null;
            this.k = 3;
            obj = transactor2.a(sQLiteTransactionType2, anonymousClass2, this);
            if (obj != coroutineSingletons) {
                this.l = obj;
                this.k = 4;
                boolC = transactor2.c(this);
                if (boolC != coroutineSingletons) {
                    Object obj5 = obj;
                    obj = boolC;
                    obj2 = obj5;
                    if (!((Boolean) obj).booleanValue()) {
                        roomDatabase.k().c();
                    }
                    return obj2;
                }
            }
        } else {
            InvalidationTracker invalidationTrackerK = roomDatabase.k();
            this.l = transactor;
            this.j = sQLiteTransactionType;
            this.k = 2;
            if (invalidationTrackerK.d(this) != coroutineSingletons) {
                transactor3 = transactor;
                sQLiteTransactionType2 = sQLiteTransactionType;
                transactor2 = transactor3;
                AnonymousClass1 anonymousClass3 = new AnonymousClass1(null, this.n);
                this.l = transactor2;
                this.j = null;
                this.k = 3;
                obj = transactor2.a(sQLiteTransactionType2, anonymousClass3, this);
                if (obj != coroutineSingletons) {
                    this.l = obj;
                    this.k = 4;
                    boolC = transactor2.c(this);
                    if (boolC != coroutineSingletons) {
                        Object obj6 = obj;
                        obj = boolC;
                        obj2 = obj6;
                        if (!((Boolean) obj).booleanValue()) {
                            roomDatabase.k().c();
                        }
                        return obj2;
                    }
                }
            }
        }
        return coroutineSingletons;
    }
}
