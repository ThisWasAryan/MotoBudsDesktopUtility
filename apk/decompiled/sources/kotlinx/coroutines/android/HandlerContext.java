package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.q;
import defpackage.q1;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.NonDisposableHandle;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/android/HandlerContext;", "Lkotlinx/coroutines/android/HandlerDispatcher;", "Lkotlinx/coroutines/Delay;", "kotlinx-coroutines-android"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HandlerContext extends HandlerDispatcher implements Delay {
    public static final /* synthetic */ int l = 0;
    public final Handler h;
    public final String i;
    public final boolean j;
    public final HandlerContext k;

    public HandlerContext(Handler handler, String str, boolean z) {
        this.h = handler;
        this.i = str;
        this.j = z;
        this.k = z ? this : new HandlerContext(handler, str, true);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final boolean E0(CoroutineContext coroutineContext) {
        return (this.j && Intrinsics.a(Looper.myLooper(), this.h.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.Delay
    public final DisposableHandle T(long j, final Runnable runnable, CoroutineContext coroutineContext) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.h.postDelayed(runnable, j)) {
            return new DisposableHandle() { // from class: q7
                @Override // kotlinx.coroutines.DisposableHandle
                public final void b() {
                    this.f.h.removeCallbacks(runnable);
                }
            };
        }
        f1(coroutineContext, runnable);
        return NonDisposableHandle.f;
    }

    @Override // kotlinx.coroutines.MainCoroutineDispatcher
    public final MainCoroutineDispatcher T0() {
        return this.k;
    }

    @Override // kotlinx.coroutines.Delay
    public final void c(long j, CancellableContinuationImpl cancellableContinuationImpl) {
        q qVar = new q(cancellableContinuationImpl, 9, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.h.postDelayed(qVar, j)) {
            cancellableContinuationImpl.t(new q1(this, 18, qVar));
        } else {
            f1(cancellableContinuationImpl.j, qVar);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof HandlerContext)) {
            return false;
        }
        HandlerContext handlerContext = (HandlerContext) obj;
        return handlerContext.h == this.h && handlerContext.j == this.j;
    }

    public final void f1(CoroutineContext coroutineContext, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        Job job = (Job) coroutineContext.F(Job.Key.f);
        if (job != null) {
            job.i(cancellationException);
        }
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler.h.n0(coroutineContext, runnable);
    }

    public final int hashCode() {
        return (this.j ? 1231 : 1237) ^ System.identityHashCode(this.h);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void n0(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.h.post(runnable)) {
            return;
        }
        f1(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.MainCoroutineDispatcher, kotlinx.coroutines.CoroutineDispatcher
    public final String toString() {
        MainCoroutineDispatcher mainCoroutineDispatcherT0;
        String string;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        MainCoroutineDispatcher mainCoroutineDispatcher = MainDispatcherLoader.a;
        if (this == mainCoroutineDispatcher) {
            string = "Dispatchers.Main";
        } else {
            try {
                mainCoroutineDispatcherT0 = mainCoroutineDispatcher.T0();
            } catch (UnsupportedOperationException unused) {
                mainCoroutineDispatcherT0 = null;
            }
            string = this == mainCoroutineDispatcherT0 ? "Dispatchers.Main.immediate" : null;
        }
        if (string == null) {
            string = this.i;
            if (string == null) {
                string = this.h.toString();
            }
            if (this.j) {
                return string + ".immediate";
            }
        }
        return string;
    }

    public HandlerContext(Handler handler) {
        this(handler, null, false);
    }
}
