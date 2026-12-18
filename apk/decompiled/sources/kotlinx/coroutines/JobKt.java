package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlinx/coroutines/JobKt__FutureKt", "kotlinx/coroutines/JobKt__JobKt"}, k = 4, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class JobKt {
    public static JobImpl a() {
        return new JobImpl(null);
    }

    public static void b(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.F(Job.Key.f);
        if (job != null) {
            job.i(null);
        }
    }

    public static final Object c(Job job, SuspendLambda suspendLambda) {
        job.i(null);
        Object objM = job.M(suspendLambda);
        return objM == CoroutineSingletons.f ? objM : Unit.a;
    }

    public static void d(CoroutineContext coroutineContext) {
        Sequence sequenceD;
        Job job = (Job) coroutineContext.F(Job.Key.f);
        if (job == null || (sequenceD = job.d()) == null) {
            return;
        }
        Iterator it = sequenceD.iterator();
        while (it.hasNext()) {
            ((Job) it.next()).i(null);
        }
    }

    public static void e(Job job) {
        Iterator it = job.d().iterator();
        while (it.hasNext()) {
            ((Job) it.next()).i(null);
        }
    }

    public static final void f(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.F(Job.Key.f);
        if (job != null && !job.a()) {
            throw job.R();
        }
    }

    public static final Job g(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.F(Job.Key.f);
        if (job != null) {
            return job;
        }
        j.B(coroutineContext, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final DisposableHandle h(Job job, boolean z, JobNode jobNode) {
        return job instanceof JobSupport ? ((JobSupport) job).Z(z, jobNode) : job.O(jobNode.m(), z, new JobKt__JobKt$invokeOnCompletion$1(1, jobNode, JobNode.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }

    public static final boolean i(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.F(Job.Key.f);
        if (job != null) {
            return job.a();
        }
        return true;
    }
}
