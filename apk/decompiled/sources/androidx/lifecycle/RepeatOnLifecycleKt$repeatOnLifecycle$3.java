package androidx.lifecycle;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {83}, m = "invokeSuspend")
final class RepeatOnLifecycleKt$repeatOnLifecycle$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Lifecycle l;
    public final /* synthetic */ Function2 m;

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {161}, m = "invokeSuspend")
    @SourceDebugExtension
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Ref.ObjectRef j;
        public Ref.ObjectRef k;
        public CoroutineScope l;
        public int m;
        public final /* synthetic */ Lifecycle n;
        public final /* synthetic */ CoroutineScope o;
        public final /* synthetic */ Function2 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Lifecycle lifecycle, CoroutineScope coroutineScope, Function2 function2, Continuation continuation) {
            super(2, continuation);
            Lifecycle.State state = Lifecycle.State.f;
            this.n = lifecycle;
            this.o = coroutineScope;
            this.p = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            Lifecycle.State state = Lifecycle.State.f;
            return new AnonymousClass1(this.n, this.o, this.p, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x007a  */
        /* JADX WARN: Code duplicated, block: B:29:0x0083  */
        /* JADX WARN: Code duplicated, block: B:38:0x0095  */
        /* JADX WARN: Code duplicated, block: B:41:0x009e  */
        /* JADX WARN: Code duplicated, block: B:49:? A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Ref.ObjectRef objectRef;
            Throwable th;
            Ref.ObjectRef objectRef2;
            Job job;
            LifecycleEventObserver lifecycleEventObserver;
            Job job2;
            LifecycleEventObserver lifecycleEventObserver2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.m;
            Unit unit = Unit.a;
            Lifecycle lifecycle = this.n;
            if (i == 0) {
                ResultKt.b(obj);
                if (lifecycle.getD() != Lifecycle.State.f) {
                    final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    objectRef = new Ref.ObjectRef();
                    try {
                        Lifecycle.State state = Lifecycle.State.i;
                        final CoroutineScope coroutineScope = this.o;
                        final Function2 function2 = this.p;
                        this.j = objectRef3;
                        this.k = objectRef;
                        this.l = coroutineScope;
                        this.m = 1;
                        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(this));
                        cancellableContinuationImpl.r();
                        try {
                            Lifecycle.Event.INSTANCE.getClass();
                            final Lifecycle.Event eventB = Lifecycle.Event.Companion.b(state);
                            final Lifecycle.Event eventA = Lifecycle.Event.Companion.a(state);
                            final MutexImpl mutexImpl = new MutexImpl();
                            LifecycleEventObserver lifecycleEventObserver3 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                                /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {166, 110}, m = "invokeSuspend")
                                @SourceDebugExtension
                                final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    public Mutex j;
                                    public SuspendLambda k;
                                    public int l;
                                    public final /* synthetic */ MutexImpl m;
                                    public final /* synthetic */ Function2 n;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass1(MutexImpl mutexImpl, Function2 function2, Continuation continuation) {
                                        super(2, continuation);
                                        this.m = mutexImpl;
                                        this.n = function2;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new AnonymousClass1(this.m, this.n, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function2] */
                                    /* JADX WARN: Type inference failed for: r1v5 */
                                    /* JADX WARN: Type inference failed for: r1v6 */
                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) throws Throwable {
                                        Mutex mutex;
                                        ?? r1;
                                        Throwable th;
                                        Mutex mutex2;
                                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                        int i = this.l;
                                        try {
                                            if (i == 0) {
                                                ResultKt.b(obj);
                                                mutex = this.m;
                                                this.j = mutex;
                                                Function function = this.n;
                                                this.k = (SuspendLambda) function;
                                                this.l = 1;
                                                r1 = function;
                                                if (mutex.a(this) != coroutineSingletons) {
                                                }
                                                return coroutineSingletons;
                                            }
                                            if (i != 1) {
                                                if (i != 2) {
                                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                                    return null;
                                                }
                                                mutex2 = this.j;
                                                try {
                                                    ResultKt.b(obj);
                                                    mutex2.d(null);
                                                    return Unit.a;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    mutex2.d(null);
                                                    throw th;
                                                }
                                            }
                                            Function2 function2 = (Function2) this.k;
                                            Mutex mutex3 = this.j;
                                            ResultKt.b(obj);
                                            mutex = mutex3;
                                            r1 = function2;
                                            RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(r1, null);
                                            this.j = mutex;
                                            this.k = null;
                                            this.l = 2;
                                            if (CoroutineScopeKt.c(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) != coroutineSingletons) {
                                                mutex2 = mutex;
                                                mutex2.d(null);
                                                return Unit.a;
                                            }
                                            return coroutineSingletons;
                                        } catch (Throwable th3) {
                                            Mutex mutex4 = mutex;
                                            th = th3;
                                            mutex2 = mutex4;
                                            mutex2.d(null);
                                            throw th;
                                        }
                                    }
                                }

                                @Override // androidx.lifecycle.LifecycleEventObserver
                                public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                    Lifecycle.Event event2 = eventB;
                                    Ref.ObjectRef objectRef4 = objectRef3;
                                    if (event == event2) {
                                        objectRef4.f = BuildersKt.c(coroutineScope, null, null, new AnonymousClass1(mutexImpl, function2, null), 3);
                                        return;
                                    }
                                    if (event == eventA) {
                                        Job job3 = (Job) objectRef4.f;
                                        if (job3 != null) {
                                            job3.i(null);
                                        }
                                        objectRef4.f = null;
                                    }
                                    if (event == Lifecycle.Event.ON_DESTROY) {
                                        cancellableContinuationImpl.resumeWith(Unit.a);
                                    }
                                }
                            };
                            objectRef.f = lifecycleEventObserver3;
                            lifecycle.a(lifecycleEventObserver3);
                            if (cancellableContinuationImpl.q() == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            objectRef2 = objectRef3;
                            job2 = (Job) objectRef2.f;
                            if (job2 != null) {
                                job2.i(null);
                            }
                            lifecycleEventObserver2 = (LifecycleEventObserver) objectRef.f;
                            if (lifecycleEventObserver2 != null) {
                                lifecycle.c(lifecycleEventObserver2);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            objectRef2 = objectRef3;
                            job = (Job) objectRef2.f;
                            if (job != null) {
                                job.i(null);
                            }
                            lifecycleEventObserver = (LifecycleEventObserver) objectRef.f;
                            if (lifecycleEventObserver != null) {
                                throw th;
                            }
                            lifecycle.c(lifecycleEventObserver);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                objectRef = this.k;
                objectRef2 = this.j;
                try {
                    ResultKt.b(obj);
                    job2 = (Job) objectRef2.f;
                    if (job2 != null) {
                        job2.i(null);
                    }
                    lifecycleEventObserver2 = (LifecycleEventObserver) objectRef.f;
                    if (lifecycleEventObserver2 != null) {
                        lifecycle.c(lifecycleEventObserver2);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    job = (Job) objectRef2.f;
                    if (job != null) {
                        job.i(null);
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) objectRef.f;
                    if (lifecycleEventObserver != null) {
                        throw th;
                    }
                    lifecycle.c(lifecycleEventObserver);
                    throw th;
                }
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatOnLifecycleKt$repeatOnLifecycle$3(Lifecycle lifecycle, Function2 function2, Continuation continuation) {
        super(2, continuation);
        Lifecycle.State state = Lifecycle.State.f;
        this.l = lifecycle;
        this.m = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Lifecycle.State state = Lifecycle.State.f;
        RepeatOnLifecycleKt$repeatOnLifecycle$3 repeatOnLifecycleKt$repeatOnLifecycle$3 = new RepeatOnLifecycleKt$repeatOnLifecycle$3(this.l, this.m, continuation);
        repeatOnLifecycleKt$repeatOnLifecycle$3.k = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.k;
            DefaultScheduler defaultScheduler = Dispatchers.a;
            MainCoroutineDispatcher mainCoroutineDispatcherT0 = MainDispatcherLoader.a.T0();
            Lifecycle.State state = Lifecycle.State.f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.l, coroutineScope, this.m, null);
            this.j = 1;
            if (BuildersKt.f(mainCoroutineDispatcherT0, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        return Unit.a;
    }
}
