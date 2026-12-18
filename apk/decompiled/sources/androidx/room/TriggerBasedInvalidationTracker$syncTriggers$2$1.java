package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "connection", "Landroidx/room/Transactor;"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", f = "InvalidationTracker.kt", l = {307, 314}, m = "invokeSuspend")
@SourceDebugExtension
final class TriggerBasedInvalidationTracker$syncTriggers$2$1 extends SuspendLambda implements Function2<Transactor, Continuation<? super Unit>, Object> {
    public ReentrantLock j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ TriggerBasedInvalidationTracker m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$syncTriggers$2$1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, Continuation continuation) {
        super(2, continuation);
        this.m = triggerBasedInvalidationTracker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TriggerBasedInvalidationTracker$syncTriggers$2$1 triggerBasedInvalidationTracker$syncTriggers$2$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1(this.m, continuation);
        triggerBasedInvalidationTracker$syncTriggers$2$1.l = obj;
        return triggerBasedInvalidationTracker$syncTriggers$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TriggerBasedInvalidationTracker$syncTriggers$2$1) create((Transactor) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Transactor transactor;
        Object objC;
        ObservedTableStates observedTableStates;
        ReentrantLock reentrantLock;
        ObservedTableStates.ObserveOp[] observeOpArr;
        ObservedTableStates.ObserveOp observeOp;
        ObservedTableStates observedTableStates2;
        ReentrantLock reentrantLock2;
        boolean z;
        Unit unit = Unit.a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        boolean z2 = false;
        if (i == 0) {
            ResultKt.b(obj);
            transactor = (Transactor) this.l;
            this.l = transactor;
            this.k = 1;
            objC = transactor.c(this);
            if (objC != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i != 1) {
            if (i != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            reentrantLock2 = this.j;
            observedTableStates2 = (ObservedTableStates) this.l;
            try {
                ResultKt.b(obj);
                reentrantLock = reentrantLock2;
                observedTableStates = observedTableStates2;
                observedTableStates.f = false;
                reentrantLock.unlock();
                return unit;
            } catch (Throwable th) {
                th = th;
                z = false;
                try {
                    observedTableStates2.f = z;
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    reentrantLock = reentrantLock2;
                    reentrantLock.unlock();
                    throw th;
                }
            }
        }
        transactor = (Transactor) this.l;
        ResultKt.b(obj);
        objC = obj;
        if (((Boolean) objC).booleanValue()) {
            return unit;
        }
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = this.m;
        observedTableStates = triggerBasedInvalidationTracker.h;
        reentrantLock = observedTableStates.e;
        reentrantLock.lock();
        try {
            observedTableStates.f = true;
            ReentrantLock reentrantLock3 = observedTableStates.a;
            reentrantLock3.lock();
            try {
                if (observedTableStates.d) {
                    observedTableStates.d = false;
                    int length = observedTableStates.b.length;
                    observeOpArr = new ObservedTableStates.ObserveOp[length];
                    int i2 = 0;
                    boolean z3 = false;
                    while (i2 < length) {
                        boolean z4 = observedTableStates.b[i2] > 0 ? true : z2;
                        boolean[] zArr = observedTableStates.c;
                        if (z4 != zArr[i2]) {
                            zArr[i2] = z4;
                            observeOp = z4 ? ObservedTableStates.ObserveOp.g : ObservedTableStates.ObserveOp.h;
                            z3 = true;
                        } else {
                            observeOp = ObservedTableStates.ObserveOp.f;
                        }
                        observeOpArr[i2] = observeOp;
                        i2++;
                        z2 = false;
                    }
                    if (!z3) {
                        observeOpArr = null;
                    }
                } else {
                    observeOpArr = null;
                }
                reentrantLock3.unlock();
                if (observeOpArr != null) {
                    try {
                        if (observeOpArr.length != 0) {
                            Transactor.SQLiteTransactionType sQLiteTransactionType = Transactor.SQLiteTransactionType.g;
                            TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1 triggerBasedInvalidationTracker$syncTriggers$2$1$1$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(observeOpArr, triggerBasedInvalidationTracker, transactor, null);
                            this.l = observedTableStates;
                            this.j = reentrantLock;
                            this.k = 2;
                            if (transactor.a(sQLiteTransactionType, triggerBasedInvalidationTracker$syncTriggers$2$1$1$1, this) != coroutineSingletons) {
                                observedTableStates2 = observedTableStates;
                                reentrantLock2 = reentrantLock;
                                reentrantLock = reentrantLock2;
                                observedTableStates = observedTableStates2;
                            }
                            return coroutineSingletons;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        observedTableStates2 = observedTableStates;
                        reentrantLock2 = reentrantLock;
                        z = false;
                        observedTableStates2.f = z;
                        throw th;
                    }
                }
                observedTableStates.f = false;
                reentrantLock.unlock();
                return unit;
            } catch (Throwable th4) {
                reentrantLock3.unlock();
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
            reentrantLock.unlock();
            throw th;
        }
    }
}
