package defpackage;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.work.DirectExecutor;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c5 implements SynchronizationGuard.CriticalSection, CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ c5(Object obj, Object obj2, Object obj3) {
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object b(CallbackToFutureAdapter.Completer completer) {
        Executor executor = (Executor) this.f;
        String str = (String) this.g;
        Function0 function0 = (Function0) this.h;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        y8 y8Var = new y8(atomicBoolean, 0);
        ResolvableFuture resolvableFuture = completer.c;
        if (resolvableFuture != null) {
            resolvableFuture.x0(y8Var, DirectExecutor.f);
        }
        executor.execute(new z8(atomicBoolean, completer, function0, 0));
        return str;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object l() {
        DefaultScheduler defaultScheduler = (DefaultScheduler) this.f;
        TransportContext transportContext = (TransportContext) this.g;
        defaultScheduler.d.j1(transportContext, (EventInternal) this.h);
        defaultScheduler.a.a(transportContext, 1);
        return null;
    }
}
