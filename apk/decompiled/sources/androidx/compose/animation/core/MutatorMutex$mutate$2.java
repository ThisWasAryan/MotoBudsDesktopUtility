package androidx.compose.animation.core;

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
@DebugMetadata(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {184, 132}, m = "invokeSuspend")
@SourceDebugExtension
final class MutatorMutex$mutate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public Mutex j;
    public Object k;
    public MutatorMutex l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ MutatorMutex o;
    public final /* synthetic */ Function1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutatorMutex$mutate$2(MutatorMutex mutatorMutex, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.o = mutatorMutex;
        this.p = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MutatorMutex$mutate$2 mutatorMutex$mutate$2 = new MutatorMutex$mutate$2(this.o, this.p, continuation);
        mutatorMutex$mutate$2.n = obj;
        return mutatorMutex$mutate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MutatorMutex$mutate$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutatorMutex.Mutator mutator;
        MutatorMutex mutatorMutex;
        Mutex mutex;
        Function1 function1;
        MutatorMutex mutatorMutex2;
        Throwable th;
        MutatorMutex.Mutator mutator2;
        Mutex mutex2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ?? r1 = this.m;
        try {
            try {
                if (r1 == 0) {
                    ResultKt.b(obj);
                    CoroutineContext.Element elementF = ((CoroutineScope) this.n).getK().F(Job.Key.f);
                    elementF.getClass();
                    mutator = new MutatorMutex.Mutator((Job) elementF);
                    mutatorMutex = this.o;
                    AtomicReference atomicReference3 = mutatorMutex.a;
                    loop2: while (true) {
                        MutatorMutex.Mutator mutator3 = (MutatorMutex.Mutator) atomicReference3.get();
                        if (mutator3 != null) {
                            MutatePriority mutatePriority = MutatePriority.f;
                            if (mutatePriority.compareTo(mutatePriority) < 0) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        do {
                            if (atomicReference3.compareAndSet(mutator3, mutator)) {
                                if (mutator3 != null) {
                                    mutator3.a.i(new MutationInterruptedException("Mutation interrupted"));
                                }
                                mutex = mutatorMutex.b;
                                this.n = mutator;
                                this.j = mutex;
                                Function1 function2 = this.p;
                                this.k = function2;
                                this.l = mutatorMutex;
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
                        mutatorMutex2 = (MutatorMutex) this.k;
                        mutex2 = this.j;
                        mutator2 = (MutatorMutex.Mutator) this.n;
                        try {
                            ResultKt.b(obj);
                            atomicReference2 = mutatorMutex2.a;
                            while (!atomicReference2.compareAndSet(mutator2, null) && atomicReference2.get() == mutator2) {
                            }
                            mutex2.d(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = mutatorMutex2.a;
                            while (!atomicReference.compareAndSet(mutator2, null)) {
                            }
                            throw th;
                        }
                    }
                    MutatorMutex mutatorMutex3 = this.l;
                    function1 = (Function1) this.k;
                    mutex = this.j;
                    MutatorMutex.Mutator mutator4 = (MutatorMutex.Mutator) this.n;
                    ResultKt.b(obj);
                    mutatorMutex = mutatorMutex3;
                    mutator = mutator4;
                }
                this.n = mutator;
                this.j = mutex;
                this.k = mutatorMutex;
                this.l = null;
                this.m = 2;
                Object objI = function1.i(this);
                if (objI != coroutineSingletons) {
                    mutatorMutex2 = mutatorMutex;
                    obj = objI;
                    mutator2 = mutator;
                    mutex2 = mutex;
                    atomicReference2 = mutatorMutex2.a;
                    while (!atomicReference2.compareAndSet(mutator2, null)) {
                    }
                    mutex2.d(null);
                    return obj;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                mutatorMutex2 = mutatorMutex;
                th = th3;
                mutator2 = mutator;
                atomicReference = mutatorMutex2.a;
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
