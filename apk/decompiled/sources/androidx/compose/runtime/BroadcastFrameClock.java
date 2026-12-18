package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/BroadcastFrameClock;", "Landroidx/compose/runtime/MonotonicFrameClock;", "FrameAwaiter", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BroadcastFrameClock implements MonotonicFrameClock {
    public final Function0 f;
    public Throwable h;
    public final Object g = new Object();
    public ArrayList i = new ArrayList();
    public ArrayList j = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/BroadcastFrameClock$FrameAwaiter;", "R", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class FrameAwaiter<R> {
        public final Function1 a;
        public final CancellableContinuationImpl b;

        public FrameAwaiter(Function1 function1, CancellableContinuationImpl cancellableContinuationImpl) {
            this.a = function1;
            this.b = cancellableContinuationImpl;
        }
    }

    public BroadcastFrameClock(Function0 function0) {
        this.f = function0;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element F(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.a(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext G(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.c(this, coroutineContext);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock
    public final Object H(Function1 function1, ContinuationImpl continuationImpl) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuationImpl));
        cancellableContinuationImpl.r();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.g) {
            Throwable th = this.h;
            if (th != null) {
                cancellableContinuationImpl.resumeWith(new Result.Failure(th));
            } else {
                objectRef.f = new FrameAwaiter(function1, cancellableContinuationImpl);
                boolean zIsEmpty = this.i.isEmpty();
                ArrayList arrayList = this.i;
                Object obj = objectRef.f;
                if (obj == null) {
                    Intrinsics.f("awaiter");
                    throw null;
                }
                arrayList.add((FrameAwaiter) obj);
                cancellableContinuationImpl.t(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.BroadcastFrameClock$withFrameNanos$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        BroadcastFrameClock broadcastFrameClock = this.g;
                        Object obj3 = broadcastFrameClock.g;
                        Ref.ObjectRef objectRef2 = objectRef;
                        synchronized (obj3) {
                            ArrayList arrayList2 = broadcastFrameClock.i;
                            Object obj4 = objectRef2.f;
                            if (obj4 == null) {
                                Intrinsics.f("awaiter");
                                throw null;
                            }
                            arrayList2.remove((BroadcastFrameClock.FrameAwaiter) obj4);
                        }
                        return Unit.a;
                    }
                });
                if (zIsEmpty) {
                    try {
                        ((Recomposer$broadcastFrameClock$1) this.f).invoke();
                    } catch (Throwable th2) {
                        synchronized (this.g) {
                            try {
                                if (this.h == null) {
                                    this.h = th2;
                                    ArrayList arrayList2 = this.i;
                                    int size = arrayList2.size();
                                    for (int i = 0; i < size; i++) {
                                        ((FrameAwaiter) arrayList2.get(i)).b.resumeWith(new Result.Failure(th2));
                                    }
                                    this.i.clear();
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        Object objQ = cancellableContinuationImpl.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        return objQ;
    }

    public final void b(long j) {
        Object failure;
        synchronized (this.g) {
            try {
                ArrayList arrayList = this.i;
                this.i = this.j;
                this.j = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    FrameAwaiter frameAwaiter = (FrameAwaiter) arrayList.get(i);
                    CancellableContinuationImpl cancellableContinuationImpl = frameAwaiter.b;
                    try {
                        failure = frameAwaiter.a.i(Long.valueOf(j));
                    } catch (Throwable th) {
                        failure = new Result.Failure(th);
                    }
                    cancellableContinuationImpl.resumeWith(failure);
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext l0(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.b(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object t1(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }
}
