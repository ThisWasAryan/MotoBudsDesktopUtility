package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.f1;
import defpackage.j;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlinx/coroutines/BuildersKt__BuildersKt", "kotlinx/coroutines/BuildersKt__Builders_commonKt", "kotlinx/coroutines/BuildersKt__Builders_concurrentKt"}, k = 4, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class BuildersKt {
    public static Deferred a(CoroutineScope coroutineScope, CoroutineContext coroutineContext, Function2 function2, int i) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f;
        }
        CoroutineStart coroutineStart = CoroutineStart.f;
        CoroutineContext coroutineContextB = CoroutineContextKt.b(coroutineScope, coroutineContext);
        CoroutineStart coroutineStart2 = CoroutineStart.f;
        DeferredCoroutine deferredCoroutine = new DeferredCoroutine(coroutineContextB, true);
        deferredCoroutine.B0(coroutineStart, deferredCoroutine, function2);
        return deferredCoroutine;
    }

    public static final Job b(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        CoroutineContext coroutineContextB = CoroutineContextKt.b(coroutineScope, coroutineContext);
        coroutineStart.getClass();
        AbstractCoroutine lazyStandaloneCoroutine = coroutineStart == CoroutineStart.g ? new LazyStandaloneCoroutine(coroutineContextB, function2) : new StandaloneCoroutine(coroutineContextB, true);
        lazyStandaloneCoroutine.B0(coroutineStart, lazyStandaloneCoroutine, function2);
        return lazyStandaloneCoroutine;
    }

    public static /* synthetic */ Job c(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.f;
        }
        return b(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    public static final Object d(CoroutineContext coroutineContext, Function2 function2) throws Throwable {
        EventLoop eventLoopA;
        CoroutineContext coroutineContextB;
        long jG1;
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContext.F(ContinuationInterceptor.Key.f);
        GlobalScope globalScope = GlobalScope.f;
        if (continuationInterceptor == null) {
            eventLoopA = ThreadLocalEventLoop.a();
            coroutineContextB = CoroutineContextKt.b(globalScope, coroutineContext.G(eventLoopA));
        } else {
            eventLoopA = (EventLoop) ThreadLocalEventLoop.a.get();
            coroutineContextB = CoroutineContextKt.b(globalScope, coroutineContext);
        }
        BlockingCoroutine blockingCoroutine = new BlockingCoroutine(coroutineContextB, Thread.currentThread(), eventLoopA);
        blockingCoroutine.B0(CoroutineStart.f, blockingCoroutine, function2);
        EventLoop eventLoop = blockingCoroutine.j;
        if (eventLoop != null) {
            int i = EventLoop.k;
            eventLoop.A1(false);
        }
        while (true) {
            if (eventLoop != null) {
                try {
                    jG1 = eventLoop.G1();
                } catch (Throwable th) {
                    if (eventLoop != null) {
                        int i2 = EventLoop.k;
                        eventLoop.T0(false);
                    }
                    throw th;
                }
            } else {
                jG1 = Long.MAX_VALUE;
            }
            if (blockingCoroutine.x1()) {
                break;
            }
            LockSupport.parkNanos(blockingCoroutine, jG1);
            if (Thread.interrupted()) {
                blockingCoroutine.A(new InterruptedException());
            }
        }
        if (eventLoop != null) {
            int i3 = EventLoop.k;
            eventLoop.T0(false);
        }
        Object objA = JobSupportKt.a(JobSupport.f.get(blockingCoroutine));
        CompletedExceptionally completedExceptionally = objA instanceof CompletedExceptionally ? (CompletedExceptionally) objA : null;
        if (completedExceptionally == null) {
            return objA;
        }
        throw completedExceptionally.a;
    }

    public static final Object f(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) throws Throwable {
        Object objA;
        CoroutineContext context = continuation.getJ();
        CoroutineContext coroutineContextG = !((Boolean) coroutineContext.t1(Boolean.FALSE, new f1(9))).booleanValue() ? context.G(coroutineContext) : CoroutineContextKt.a(context, coroutineContext, false);
        JobKt.f(coroutineContextG);
        if (coroutineContextG == context) {
            ScopeCoroutine scopeCoroutine = new ScopeCoroutine(continuation, coroutineContextG);
            objA = UndispatchedKt.a(scopeCoroutine, true, scopeCoroutine, function2);
        } else {
            ContinuationInterceptor.Key key = ContinuationInterceptor.Key.f;
            if (Intrinsics.a(coroutineContextG.F(key), context.F(key))) {
                UndispatchedCoroutine undispatchedCoroutine = new UndispatchedCoroutine(continuation, coroutineContextG);
                CoroutineContext coroutineContext2 = undispatchedCoroutine.h;
                Object objC = ThreadContextKt.c(coroutineContext2, null);
                try {
                    Object objA2 = UndispatchedKt.a(undispatchedCoroutine, true, undispatchedCoroutine, function2);
                    ThreadContextKt.a(coroutineContext2, objC);
                    objA = objA2;
                } catch (Throwable th) {
                    ThreadContextKt.a(coroutineContext2, objC);
                    throw th;
                }
            } else {
                DispatchedCoroutine dispatchedCoroutine = new DispatchedCoroutine(continuation, coroutineContextG);
                try {
                    DispatchedContinuationKt.a(Unit.a, IntrinsicsKt.b(IntrinsicsKt.a(dispatchedCoroutine, dispatchedCoroutine, function2)));
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = DispatchedCoroutine.j;
                    do {
                        int i = atomicIntegerFieldUpdater.get(dispatchedCoroutine);
                        if (i != 0) {
                            if (i != 2) {
                                j.m("Already suspended");
                                return null;
                            }
                            objA = JobSupportKt.a(JobSupport.f.get(dispatchedCoroutine));
                            if (objA instanceof CompletedExceptionally) {
                                throw ((CompletedExceptionally) objA).a;
                            }
                        }
                    } while (!atomicIntegerFieldUpdater.compareAndSet(dispatchedCoroutine, 0, 1));
                    objA = CoroutineSingletons.f;
                } catch (Throwable th2) {
                    CancellableKt.a(dispatchedCoroutine, th2);
                    throw null;
                }
            }
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        return objA;
    }
}
