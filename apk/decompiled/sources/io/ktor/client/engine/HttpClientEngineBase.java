package io.ktor.client.engine;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.engine.okhttp.OkHttpEngine;
import io.ktor.util.CoroutinesUtilsKt$SilentSupervisor$$inlined$CoroutineExceptionHandler$1;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/engine/HttpClientEngineBase;", "Lio/ktor/client/engine/HttpClientEngine;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class HttpClientEngineBase implements HttpClientEngine {
    public static final /* synthetic */ AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(HttpClientEngineBase.class, "closed");
    public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(HttpClientEngineBase.class, "clientRefCount$internal");
    public final Lazy f;
    public final Lazy g;

    @NotNull
    private volatile /* synthetic */ int closed = 0;

    @NotNull
    public volatile /* synthetic */ int clientRefCount$internal = 0;

    public HttpClientEngineBase() {
        final int i2 = 0;
        this.f = LazyKt.b(new Function0(this) { // from class: c8
            public final /* synthetic */ HttpClientEngineBase g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                HttpClientEngineBase httpClientEngineBase = this.g;
                switch (i3) {
                    case 0:
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = HttpClientEngineBase.h;
                        ((OkHttpEngine) httpClientEngineBase).j.getClass();
                        DefaultScheduler defaultScheduler = Dispatchers.a;
                        return DefaultIoScheduler.h;
                    default:
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = HttpClientEngineBase.h;
                        return CoroutineContext.Element.DefaultImpls.c((JobSupport) SupervisorKt.a(null), new CoroutinesUtilsKt$SilentSupervisor$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key.f)).G((CoroutineDispatcher) httpClientEngineBase.f.getValue()).G(new CoroutineName("ktor-okhttp-context"));
                }
            }
        });
        final int i3 = 1;
        this.g = LazyKt.b(new Function0(this) { // from class: c8
            public final /* synthetic */ HttpClientEngineBase g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                HttpClientEngineBase httpClientEngineBase = this.g;
                switch (i4) {
                    case 0:
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = HttpClientEngineBase.h;
                        ((OkHttpEngine) httpClientEngineBase).j.getClass();
                        DefaultScheduler defaultScheduler = Dispatchers.a;
                        return DefaultIoScheduler.h;
                    default:
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = HttpClientEngineBase.h;
                        return CoroutineContext.Element.DefaultImpls.c((JobSupport) SupervisorKt.a(null), new CoroutinesUtilsKt$SilentSupervisor$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key.f)).G((CoroutineDispatcher) httpClientEngineBase.f.getValue()).G(new CoroutineName("ktor-okhttp-context"));
                }
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (h.compareAndSet(this, 0, 1)) {
            CoroutineContext.Element elementF = getF().F(Job.Key.f);
            CompletableJob completableJob = elementF instanceof CompletableJob ? (CompletableJob) elementF : null;
            if (completableJob == null) {
                return;
            }
            completableJob.e();
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext */
    public CoroutineContext getF() {
        return (CoroutineContext) this.g.getValue();
    }
}
