package androidx.lifecycle;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/EmittedSource;", "Lkotlinx/coroutines/DisposableHandle;", "lifecycle-livedata_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class EmittedSource implements DisposableHandle {
    public final LiveData f;
    public final MediatorLiveData g;
    public boolean h;

    public EmittedSource(LiveData liveData, MediatorLiveData mediatorLiveData) {
        liveData.getClass();
        mediatorLiveData.getClass();
        this.f = liveData;
        this.g = mediatorLiveData;
    }

    @Override // kotlinx.coroutines.DisposableHandle
    public final void b() {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(CoroutineScopeKt.a(MainDispatcherLoader.a.T0()), null, null, new EmittedSource$dispose$1(this, null), 3);
    }
}
