package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.material3.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {177, 99}, m = "invokeSuspend")
@SourceDebugExtension
final class InternalMutatorMutex$mutate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public Mutex j;
    public Object k;
    public InternalMutatorMutex l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ MutatePriority o;
    public final /* synthetic */ InternalMutatorMutex p;
    public final /* synthetic */ Function1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalMutatorMutex$mutate$2(MutatePriority mutatePriority, InternalMutatorMutex internalMutatorMutex, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.o = mutatePriority;
        this.p = internalMutatorMutex;
        this.q = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InternalMutatorMutex$mutate$2 internalMutatorMutex$mutate$2 = new InternalMutatorMutex$mutate$2(this.o, this.p, this.q, continuation);
        internalMutatorMutex$mutate$2.n = obj;
        return internalMutatorMutex$mutate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InternalMutatorMutex$mutate$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InternalMutatorMutex.Mutator mutator;
        InternalMutatorMutex internalMutatorMutex;
        Mutex mutex;
        Function1 function1;
        InternalMutatorMutex internalMutatorMutex2;
        Throwable th;
        InternalMutatorMutex.Mutator mutator2;
        Mutex mutex2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ?? r1 = this.m;
        try {
            try {
                if (r1 == 0) {
                    ResultKt.b(obj);
                    CoroutineContext.Element elementF = ((CoroutineScope) this.n).getJ().F(Job.Key.f);
                    elementF.getClass();
                    mutator = new InternalMutatorMutex.Mutator(this.o, (Job) elementF);
                    internalMutatorMutex = this.p;
                    AtomicReference atomicReference3 = internalMutatorMutex.a;
                    loop2: while (true) {
                        InternalMutatorMutex.Mutator mutator3 = (InternalMutatorMutex.Mutator) atomicReference3.get();
                        if (mutator3 != null && mutator.a.compareTo(mutator3.a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(mutator3, mutator)) {
                                if (mutator3 != null) {
                                    mutator3.b.i(null);
                                }
                                mutex = internalMutatorMutex.b;
                                this.n = mutator;
                                this.j = mutex;
                                Function1 function2 = this.q;
                                this.k = function2;
                                this.l = internalMutatorMutex;
                                this.m = 1;
                                if (mutex.a(this) != coroutineSingletons) {
                                    function1 = function2;
                                    break loop2;
                                }
                                return coroutineSingletons;
                            }
                        } while (atomicReference3.get() == mutator3);
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        internalMutatorMutex2 = (InternalMutatorMutex) this.k;
                        mutex2 = this.j;
                        mutator2 = (InternalMutatorMutex.Mutator) this.n;
                        try {
                            ResultKt.b(obj);
                            atomicReference2 = internalMutatorMutex2.a;
                            while (!atomicReference2.compareAndSet(mutator2, null) && atomicReference2.get() == mutator2) {
                            }
                            mutex2.d(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = internalMutatorMutex2.a;
                            while (!atomicReference.compareAndSet(mutator2, null)) {
                            }
                            throw th;
                        }
                    }
                    InternalMutatorMutex internalMutatorMutex3 = this.l;
                    function1 = (Function1) this.k;
                    mutex = this.j;
                    InternalMutatorMutex.Mutator mutator4 = (InternalMutatorMutex.Mutator) this.n;
                    ResultKt.b(obj);
                    internalMutatorMutex = internalMutatorMutex3;
                    mutator = mutator4;
                }
                this.n = mutator;
                this.j = mutex;
                this.k = internalMutatorMutex;
                this.l = null;
                this.m = 2;
                Object objI = function1.i(this);
                if (objI != coroutineSingletons) {
                    internalMutatorMutex2 = internalMutatorMutex;
                    obj = objI;
                    mutator2 = mutator;
                    mutex2 = mutex;
                    atomicReference2 = internalMutatorMutex2.a;
                    while (!atomicReference2.compareAndSet(mutator2, null)) {
                    }
                    mutex2.d(null);
                    return obj;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                internalMutatorMutex2 = internalMutatorMutex;
                th = th3;
                mutator2 = mutator;
                atomicReference = internalMutatorMutex2.a;
                while (!atomicReference.compareAndSet(mutator2, null) && atomicReference.get() == mutator2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            r1.d(null);
            throw th4;
        }
    }
}
