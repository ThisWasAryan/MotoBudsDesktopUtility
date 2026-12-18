package androidx.lifecycle;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.o;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.JvmName;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"lifecycle-livedata_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@JvmName
public final class FlowLiveDataConversions {
    public static final Flow a(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        return FlowKt.d(FlowKt.e(new FlowLiveDataConversions$asFlow$1(mutableLiveData, null)), -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CoroutineLiveData b(SharedFlowImpl sharedFlowImpl) {
        sharedFlowImpl.getClass();
        FlowLiveDataConversions$asLiveData$1 flowLiveDataConversions$asLiveData$1 = new FlowLiveDataConversions$asLiveData$1(sharedFlowImpl, null);
        CoroutineLiveData coroutineLiveData = new CoroutineLiveData();
        CompletableJob completableJobA = SupervisorKt.a(null);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        MainCoroutineDispatcher mainCoroutineDispatcherT0 = MainDispatcherLoader.a.T0();
        mainCoroutineDispatcherT0.getClass();
        coroutineLiveData.m = new BlockRunner(coroutineLiveData, flowLiveDataConversions$asLiveData$1, CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(mainCoroutineDispatcherT0, EmptyCoroutineContext.f).G(completableJobA)), new o(13, coroutineLiveData));
        if (sharedFlowImpl instanceof StateFlow) {
            if (ArchTaskExecutor.a().a.a()) {
                coroutineLiveData.k(((StateFlow) sharedFlowImpl).getValue());
                return coroutineLiveData;
            }
            coroutineLiveData.i(((StateFlow) sharedFlowImpl).getValue());
        }
        return coroutineLiveData;
    }
}
