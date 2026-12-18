package androidx.room.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.TransactionScope;
import androidx.room.Transactor;
import androidx.room.coroutines.RawConnectionAccessor;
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
@DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, 60}, m = "invokeSuspend")
@SourceDebugExtension
public final class DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1 extends SuspendLambda implements Function2<Transactor, Continuation<Object>, Object> {
    public Transactor.SQLiteTransactionType j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ RoomDatabase o;
    public final /* synthetic */ Function1 p;

    /* JADX INFO: renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\n¨\u0006\u0003"}, d2 = {"<anonymous>", "R", "Landroidx/room/TransactionScope;", "androidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public final class AnonymousClass1 extends SuspendLambda implements Function2<TransactionScope<Object>, Continuation<Object>, Object> {
        public /* synthetic */ Object j;
        public final /* synthetic */ Function1 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.k = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation, this.k);
            anonymousClass1.j = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((TransactionScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            TransactionScope transactionScope = (TransactionScope) this.j;
            transactionScope.getClass();
            return this.k.i(((RawConnectionAccessor) transactionScope).getB());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1(RoomDatabase roomDatabase, Continuation continuation, Function1 function1, boolean z, boolean z2) {
        super(2, continuation);
        this.m = z;
        this.n = z2;
        this.o = roomDatabase;
        this.p = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1(this.o, continuation, this.p, this.m, this.n);
        dBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1.l = obj;
        return dBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1) create((Transactor) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009c A[DONT_INVERT, PHI: r1 r12
  0x009c: PHI (r1v11 androidx.room.Transactor) = (r1v8 androidx.room.Transactor), (r1v15 androidx.room.Transactor) binds: [B:34:0x0099, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r12v15 java.lang.Object) = (r12v13 java.lang.Object), (r12v0 java.lang.Object) binds: [B:34:0x0099, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc A[RETURN] */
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
        Function1 function1 = this.p;
        RoomDatabase roomDatabase = this.o;
        boolean z = this.n;
        if (i == 0) {
            ResultKt.b(obj);
            Transactor transactor4 = (Transactor) this.l;
            if (!this.m) {
                transactor4.getClass();
                return function1.i(((RawConnectionAccessor) transactor4).getB());
            }
            sQLiteTransactionType = z ? Transactor.SQLiteTransactionType.f : Transactor.SQLiteTransactionType.g;
            if (z) {
                Transactor.SQLiteTransactionType sQLiteTransactionType3 = sQLiteTransactionType;
                transactor = transactor4;
                sQLiteTransactionType2 = sQLiteTransactionType3;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, function1);
                this.l = transactor;
                this.j = null;
                this.k = 3;
                obj = transactor.a(sQLiteTransactionType2, anonymousClass1, this);
                if (obj != coroutineSingletons) {
                    if (z) {
                        return obj;
                    }
                    this.l = obj;
                    this.k = 4;
                    boolC = transactor.c(this);
                    if (boolC != coroutineSingletons) {
                        Object obj3 = obj;
                        obj = boolC;
                        obj2 = obj3;
                        if (!((Boolean) obj).booleanValue()) {
                            roomDatabase.k().c();
                        }
                        return obj2;
                    }
                }
            } else {
                this.l = transactor4;
                this.j = sQLiteTransactionType;
                this.k = 1;
                Boolean boolC2 = transactor4.c(this);
                if (boolC2 != coroutineSingletons) {
                    transactor2 = transactor4;
                    obj = boolC2;
                }
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            sQLiteTransactionType = this.j;
            transactor2 = (Transactor) this.l;
            ResultKt.b(obj);
        } else {
            if (i == 2) {
                sQLiteTransactionType = this.j;
                transactor3 = (Transactor) this.l;
                ResultKt.b(obj);
                sQLiteTransactionType2 = sQLiteTransactionType;
                transactor = transactor3;
                AnonymousClass1 anonymousClass2 = new AnonymousClass1(null, function1);
                this.l = transactor;
                this.j = null;
                this.k = 3;
                obj = transactor.a(sQLiteTransactionType2, anonymousClass2, this);
                if (obj != coroutineSingletons) {
                    if (z) {
                        return obj;
                    }
                    this.l = obj;
                    this.k = 4;
                    boolC = transactor.c(this);
                    if (boolC != coroutineSingletons) {
                        Object obj4 = obj;
                        obj = boolC;
                        obj2 = obj4;
                    }
                }
                return coroutineSingletons;
            }
            if (i == 3) {
                transactor = (Transactor) this.l;
                ResultKt.b(obj);
                if (z) {
                    return obj;
                }
                this.l = obj;
                this.k = 4;
                boolC = transactor.c(this);
                if (boolC != coroutineSingletons) {
                    Object obj5 = obj;
                    obj = boolC;
                    obj2 = obj5;
                }
                return coroutineSingletons;
            }
            if (i != 4) {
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
            transactor = transactor2;
            AnonymousClass1 anonymousClass3 = new AnonymousClass1(null, function1);
            this.l = transactor;
            this.j = null;
            this.k = 3;
            obj = transactor.a(sQLiteTransactionType2, anonymousClass3, this);
            if (obj != coroutineSingletons) {
                if (z) {
                    return obj;
                }
                this.l = obj;
                this.k = 4;
                boolC = transactor.c(this);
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
        } else {
            InvalidationTracker invalidationTrackerK = roomDatabase.k();
            this.l = transactor2;
            this.j = sQLiteTransactionType;
            this.k = 2;
            if (invalidationTrackerK.d(this) != coroutineSingletons) {
                transactor3 = transactor2;
                sQLiteTransactionType2 = sQLiteTransactionType;
                transactor = transactor3;
                AnonymousClass1 anonymousClass4 = new AnonymousClass1(null, function1);
                this.l = transactor;
                this.j = null;
                this.k = 3;
                obj = transactor.a(sQLiteTransactionType2, anonymousClass4, this);
                if (obj != coroutineSingletons) {
                    if (z) {
                        return obj;
                    }
                    this.l = obj;
                    this.k = 4;
                    boolC = transactor.c(this);
                    if (boolC != coroutineSingletons) {
                        Object obj7 = obj;
                        obj = boolC;
                        obj2 = obj7;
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
