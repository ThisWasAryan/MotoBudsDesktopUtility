package androidx.work.impl;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import defpackage.j;
import defpackage.qa;
import defpackage.y5;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.JobImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.work.impl.WorkerWrapper$launch$1", f = "WorkerWrapper.kt", l = {98}, m = "invokeSuspend")
@SourceDebugExtension
final class WorkerWrapper$launch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public int j;
    public final /* synthetic */ WorkerWrapper k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerWrapper$launch$1(WorkerWrapper workerWrapper, Continuation continuation) {
        super(2, continuation);
        this.k = workerWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WorkerWrapper$launch$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WorkerWrapper$launch$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final WorkerWrapper.Resolution failed;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        final WorkerWrapper workerWrapper = this.k;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                JobImpl jobImpl = workerWrapper.m;
                WorkerWrapper$launch$1$resolution$1 workerWrapper$launch$1$resolution$1 = new WorkerWrapper$launch$1$resolution$1(workerWrapper, null);
                this.j = 1;
                obj = BuildersKt.f(jobImpl, workerWrapper$launch$1$resolution$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            failed = (WorkerWrapper.Resolution) obj;
        } catch (WorkerStoppedException e) {
            failed = new WorkerWrapper.Resolution.ResetWorkerStatus(e.f);
        } catch (CancellationException unused) {
            failed = new WorkerWrapper.Resolution.Failed();
        } catch (Throwable th) {
            Logger.e().d(WorkerWrapperKt.a, "Unexpected error in WorkerWrapper", th);
            failed = new WorkerWrapper.Resolution.Failed();
        }
        Object objV = workerWrapper.h.v(new qa(8, new Callable() { // from class: androidx.work.impl.a
            /* JADX WARN: Code duplicated, block: B:14:0x0050  */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkerWrapper workerWrapper2 = workerWrapper;
                String str = workerWrapper2.c;
                WorkSpecDao workSpecDao = workerWrapper2.i;
                WorkerWrapper.Resolution resolution = failed;
                boolean z = resolution instanceof WorkerWrapper.Resolution.Finished;
                WorkInfo.State state = WorkInfo.State.f;
                boolean z2 = true;
                boolean z3 = false;
                if (z) {
                    ListenableWorker.Result result = ((WorkerWrapper.Resolution.Finished) resolution).a;
                    WorkInfo.State state2 = workSpecDao.getState(str);
                    workerWrapper2.h.D().delete(str);
                    if (state2 == null) {
                        z2 = false;
                    } else if (state2 == WorkInfo.State.g) {
                        WorkSpec workSpec = workerWrapper2.a;
                        String str2 = workerWrapper2.l;
                        if (result instanceof ListenableWorker.Result.Success) {
                            String str3 = WorkerWrapperKt.a;
                            Logger.e().f(str3, "Worker result SUCCESS for " + str2);
                            if (workSpec.isPeriodic()) {
                                workerWrapper2.c();
                            } else {
                                workSpecDao.setState(WorkInfo.State.h, str);
                                Data data = ((ListenableWorker.Result.Success) result).a;
                                data.getClass();
                                workSpecDao.setOutput(str, data);
                                workerWrapper2.f.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                DependencyDao dependencyDao = workerWrapper2.j;
                                for (String str4 : dependencyDao.getDependentWorkIds(str)) {
                                    if (workSpecDao.getState(str4) == WorkInfo.State.j && dependencyDao.hasCompletedAllPrerequisites(str4)) {
                                        String str5 = WorkerWrapperKt.a;
                                        Logger.e().f(str5, "Setting status to enqueued for " + str4);
                                        workSpecDao.setState(state, str4);
                                        workSpecDao.setLastEnqueueTime(str4, jCurrentTimeMillis);
                                    }
                                }
                            }
                        } else if (result instanceof ListenableWorker.Result.Retry) {
                            String str6 = WorkerWrapperKt.a;
                            Logger.e().f(str6, "Worker result RETRY for " + str2);
                            workerWrapper2.b(-256);
                        } else {
                            String str7 = WorkerWrapperKt.a;
                            Logger.e().f(str7, "Worker result FAILURE for " + str2);
                            if (workSpec.isPeriodic()) {
                                workerWrapper2.c();
                            } else {
                                workerWrapper2.d(result);
                            }
                        }
                        z2 = false;
                    } else if (state2.a()) {
                        z2 = false;
                    } else {
                        workerWrapper2.b(-512);
                    }
                    z3 = z2;
                } else if (resolution instanceof WorkerWrapper.Resolution.Failed) {
                    workerWrapper2.d(((WorkerWrapper.Resolution.Failed) resolution).a);
                } else {
                    if (!(resolution instanceof WorkerWrapper.Resolution.ResetWorkerStatus)) {
                        y5.d();
                        return null;
                    }
                    int i2 = ((WorkerWrapper.Resolution.ResetWorkerStatus) resolution).a;
                    WorkInfo.State state3 = workSpecDao.getState(str);
                    if (state3 == null || state3.a()) {
                        String str8 = WorkerWrapperKt.a;
                        Logger.e().a(str8, "Status for " + str + " is " + state3 + " ; not doing any work");
                        z2 = false;
                    } else {
                        String str9 = WorkerWrapperKt.a;
                        Logger.e().a(str9, "Status for " + str + " is " + state3 + "; not doing any work and rescheduling for later execution");
                        workSpecDao.setState(state, str);
                        workSpecDao.setStopReason(str, i2);
                        workSpecDao.markWorkSpecScheduled(str, -1L);
                    }
                    z3 = z2;
                }
                return Boolean.valueOf(z3);
            }
        }));
        objV.getClass();
        return objV;
    }
}
