package androidx.work.impl.workers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.concurrent.futures.ListenableFutureKt;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.j;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Landroidx/work/ListenableWorker$Result;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.work.impl.workers.ConstraintTrackingWorker$runWorker$2", f = "ConstraintTrackingWorker.kt", l = {134}, m = "invokeSuspend")
@SourceDebugExtension
final class ConstraintTrackingWorker$runWorker$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object> {
    public ListenableFuture j;
    public Object k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ ListenableWorker n;
    public final /* synthetic */ WorkConstraintsTracker o;
    public final /* synthetic */ WorkSpec p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker$runWorker$2(ListenableWorker listenableWorker, WorkConstraintsTracker workConstraintsTracker, WorkSpec workSpec, Continuation continuation) {
        super(2, continuation);
        this.n = listenableWorker;
        this.o = workConstraintsTracker;
        this.p = workSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ConstraintTrackingWorker$runWorker$2 constraintTrackingWorker$runWorker$2 = new ConstraintTrackingWorker$runWorker$2(this.n, this.o, this.p, continuation);
        constraintTrackingWorker$runWorker$2.m = obj;
        return constraintTrackingWorker$runWorker$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConstraintTrackingWorker$runWorker$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r1v4, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CancellationException cancellationException;
        AtomicInteger atomicInteger;
        ListenableFuture listenableFuture;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ?? r1 = this.l;
        ListenableWorker listenableWorker = this.n;
        boolean z = true;
        try {
            try {
                if (r1 == 0) {
                    ResultKt.b(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.m;
                    AtomicInteger atomicInteger2 = new AtomicInteger(-256);
                    ListenableFuture listenableFutureA = listenableWorker.a();
                    Job jobC = BuildersKt.c(coroutineScope, null, null, new ConstraintTrackingWorker$runWorker$2$constraintTrackingJob$1(this.o, this.p, atomicInteger2, listenableFutureA, null), 3);
                    try {
                        this.m = atomicInteger2;
                        this.j = listenableFutureA;
                        this.k = jobC;
                        this.l = 1;
                        obj = ListenableFutureKt.a(listenableFutureA, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        atomicInteger = atomicInteger2;
                        listenableFuture = listenableFutureA;
                        r1 = jobC;
                    } catch (CancellationException e) {
                        cancellationException = e;
                        atomicInteger = atomicInteger2;
                        listenableFuture = listenableFutureA;
                        String str = ConstraintTrackingWorkerKt.a;
                        Logger.e().b(str, "Delegated worker " + listenableWorker.getClass() + " was cancelled", cancellationException);
                        if (atomicInteger.get() != -256) {
                            z = false;
                        }
                        if (listenableFuture.isCancelled() || !z) {
                            throw cancellationException;
                        }
                        throw new ConstraintTrackingWorker.ConstraintUnsatisfiedException(atomicInteger.get());
                    }
                } else {
                    if (r1 != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Job job = (Job) this.k;
                    listenableFuture = this.j;
                    atomicInteger = (AtomicInteger) this.m;
                    try {
                        ResultKt.b(obj);
                        r1 = job;
                    } catch (CancellationException e2) {
                        cancellationException = e2;
                        String str2 = ConstraintTrackingWorkerKt.a;
                        Logger.e().b(str2, "Delegated worker " + listenableWorker.getClass() + " was cancelled", cancellationException);
                        if (atomicInteger.get() != -256) {
                            z = false;
                        }
                        if (listenableFuture.isCancelled()) {
                            throw cancellationException;
                        }
                        throw cancellationException;
                    }
                }
                ListenableWorker.Result result = (ListenableWorker.Result) obj;
                r1.i(null);
                return result;
            } catch (Throwable th) {
                String str3 = ConstraintTrackingWorkerKt.a;
                Logger.e().b(str3, "Delegated worker " + listenableWorker.getClass() + " threw exception in startWork.", th);
                throw th;
            }
        } catch (Throwable th2) {
            r1.i(null);
            throw th2;
        }
    }
}
