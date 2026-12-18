package androidx.lifecycle;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/lifecycle/CoroutineLiveData;", "T", "Landroidx/lifecycle/MediatorLiveData;", "lifecycle-livedata_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class CoroutineLiveData<T> extends MediatorLiveData<T> {
    public BlockRunner m;
    public EmittedSource n;

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public final void g() {
        super.g();
        BlockRunner blockRunner = this.m;
        if (blockRunner != null) {
            Job job = blockRunner.f;
            if (job != null) {
                job.i(null);
            }
            blockRunner.f = null;
            if (blockRunner.e != null) {
                return;
            }
            blockRunner.e = BuildersKt.c(blockRunner.c, null, null, new BlockRunner$maybeRun$1(blockRunner, null), 3);
        }
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public final void h() {
        super.h();
        BlockRunner blockRunner = this.m;
        if (blockRunner != null) {
            if (blockRunner.f != null) {
                j.m("Cancel call cannot happen without a maybeRun");
                return;
            }
            ContextScope contextScope = blockRunner.c;
            DefaultScheduler defaultScheduler = Dispatchers.a;
            blockRunner.f = BuildersKt.c(contextScope, MainDispatcherLoader.a.T0(), null, new BlockRunner$cancel$1(blockRunner, null), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(ContinuationImpl continuationImpl) throws Throwable {
        CoroutineLiveData$clearSource$1 coroutineLiveData$clearSource$1;
        if (continuationImpl instanceof CoroutineLiveData$clearSource$1) {
            coroutineLiveData$clearSource$1 = (CoroutineLiveData$clearSource$1) continuationImpl;
            int i = coroutineLiveData$clearSource$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                coroutineLiveData$clearSource$1.k = i - Integer.MIN_VALUE;
            } else {
                coroutineLiveData$clearSource$1 = new CoroutineLiveData$clearSource$1(this, continuationImpl);
            }
        } else {
            coroutineLiveData$clearSource$1 = new CoroutineLiveData$clearSource$1(this, continuationImpl);
        }
        Object obj = coroutineLiveData$clearSource$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = coroutineLiveData$clearSource$1.k;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(obj);
            EmittedSource emittedSource = this.n;
            if (emittedSource != null) {
                coroutineLiveData$clearSource$1.k = 1;
                DefaultScheduler defaultScheduler = Dispatchers.a;
                Object objF = BuildersKt.f(MainDispatcherLoader.a.T0(), new EmittedSource$disposeNow$2(emittedSource, null), coroutineLiveData$clearSource$1);
                if (objF != coroutineSingletons) {
                    objF = unit;
                }
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        this.n = null;
        return unit;
    }
}
