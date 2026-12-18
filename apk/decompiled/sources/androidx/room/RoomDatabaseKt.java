package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.internal.ThreadLocalElement;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/room/RoomDatabaseKt__RoomDatabaseKt", "androidx/room/RoomDatabaseKt__RoomDatabase_androidKt"}, k = 4, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class RoomDatabaseKt {
    public static final Object a(final RoomDatabase roomDatabase, Continuation continuation, Function1 function1) throws DispatchException {
        if (roomDatabase.r() && roomDatabase.u() && roomDatabase.s()) {
            return function1.i(continuation);
        }
        if (continuation.getJ().F(RoomExternalOperationElement.f) == null) {
            return function1.i(continuation);
        }
        final RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 = new RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1(null, function1);
        TransactionElement transactionElement = (TransactionElement) continuation.getJ().F(TransactionElement.g);
        ContinuationInterceptor continuationInterceptor = transactionElement != null ? transactionElement.f : null;
        if (continuationInterceptor != null) {
            return BuildersKt.f(continuationInterceptor, roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1, continuation);
        }
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        try {
            TransactionExecutor transactionExecutor = roomDatabase.d;
            if (transactionExecutor == null) {
                Intrinsics.f("internalTransactionExecutor");
                throw null;
            }
            transactionExecutor.execute(new Runnable() { // from class: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1

                /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
                @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1", f = "RoomDatabase.android.kt", l = {2087}, m = "invokeSuspend")
                final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int j;
                    public /* synthetic */ Object k;
                    public final /* synthetic */ RoomDatabase l;
                    public final /* synthetic */ CancellableContinuationImpl m;
                    public final /* synthetic */ Function2 n;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(RoomDatabase roomDatabase, CancellableContinuationImpl cancellableContinuationImpl, Function2 function2, Continuation continuation) {
                        super(2, continuation);
                        this.l = roomDatabase;
                        this.m = cancellableContinuationImpl;
                        this.n = function2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.l, this.m, this.n, continuation);
                        anonymousClass1.k = obj;
                        return anonymousClass1;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Continuation continuation;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                        int i = this.j;
                        if (i == 0) {
                            ResultKt.b(obj);
                            CoroutineContext.Element elementF = ((CoroutineScope) this.k).getM().F(ContinuationInterceptor.Key.f);
                            elementF.getClass();
                            ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) elementF;
                            CoroutineContext coroutineContextG = continuationInterceptor.G(new TransactionElement(continuationInterceptor));
                            CoroutineContext coroutineContextG2 = coroutineContextG.G(new ThreadLocalElement(coroutineContextG, this.l.i));
                            CancellableContinuationImpl cancellableContinuationImpl = this.m;
                            this.k = cancellableContinuationImpl;
                            this.j = 1;
                            obj = BuildersKt.f(coroutineContextG2, this.n, this);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            continuation = cancellableContinuationImpl;
                        } else {
                            if (i != 1) {
                                j.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            continuation = (Continuation) this.k;
                            ResultKt.b(obj);
                        }
                        continuation.resumeWith(obj);
                        return Unit.a;
                    }
                }

                @Override // java.lang.Runnable
                public final void run() throws DispatchException {
                    CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                    try {
                        BuildersKt.d(cancellableContinuationImpl2.j.l0(ContinuationInterceptor.Key.f), new AnonymousClass1(roomDatabase, cancellableContinuationImpl2, roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1, null));
                    } catch (Throwable th) {
                        cancellableContinuationImpl2.b(th);
                    }
                }
            });
            Object objQ = cancellableContinuationImpl.q();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            return objQ;
        } catch (RejectedExecutionException e) {
            cancellableContinuationImpl.b(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
    }
}
