package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b \u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/datastore/core/RunOnce;", "", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class RunOnce {
    public final MutexImpl a = new MutexImpl();
    public final CompletableDeferred b = CompletableDeferredKt.a(null);

    public abstract Object a(ContinuationImpl continuationImpl);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        RunOnce$runIfNeeded$1 runOnce$runIfNeeded$1;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        RunOnce runOnce;
        if (continuationImpl instanceof RunOnce$runIfNeeded$1) {
            runOnce$runIfNeeded$1 = (RunOnce$runIfNeeded$1) continuationImpl;
            int i = runOnce$runIfNeeded$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                runOnce$runIfNeeded$1.m = i - Integer.MIN_VALUE;
            } else {
                runOnce$runIfNeeded$1 = new RunOnce$runIfNeeded$1(this, continuationImpl);
            }
        } else {
            runOnce$runIfNeeded$1 = new RunOnce$runIfNeeded$1(this, continuationImpl);
        }
        Object obj = runOnce$runIfNeeded$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = runOnce$runIfNeeded$1.m;
        Unit unit = Unit.a;
        try {
            if (i2 == 0) {
                ResultKt.b(obj);
                if (((JobSupport) this.b).x1()) {
                    return unit;
                }
                runOnce$runIfNeeded$1.i = this;
                mutex = this.a;
                runOnce$runIfNeeded$1.j = mutex;
                runOnce$runIfNeeded$1.m = 1;
                if (mutex.a(runOnce$runIfNeeded$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = runOnce$runIfNeeded$1.j;
                runOnce = runOnce$runIfNeeded$1.i;
                try {
                    ResultKt.b(obj);
                    runOnce.b.b1(unit);
                    mutex2.d(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.d(null);
                    throw th;
                }
            }
            Mutex mutex3 = runOnce$runIfNeeded$1.j;
            RunOnce runOnce2 = runOnce$runIfNeeded$1.i;
            ResultKt.b(obj);
            mutex = mutex3;
            this = runOnce2;
            if (((JobSupport) this.b).x1()) {
                mutex.d(null);
                return unit;
            }
            runOnce$runIfNeeded$1.i = this;
            runOnce$runIfNeeded$1.j = mutex;
            runOnce$runIfNeeded$1.m = 2;
            if (this.a(runOnce$runIfNeeded$1) != coroutineSingletons) {
                runOnce = this;
                mutex2 = mutex;
                runOnce.b.b1(unit);
                mutex2.d(null);
                return unit;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.d(null);
            throw th;
        }
    }
}
