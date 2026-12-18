package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import defpackage.f;
import defpackage.j;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", l = {1003}, m = "invokeSuspend")
@SourceDebugExtension
final class Recomposer$recompositionRunner$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public f j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Recomposer m;
    public final /* synthetic */ Function3 n;
    public final /* synthetic */ MonotonicFrameClock o;

    /* JADX INFO: renamed from: androidx.compose.runtime.Recomposer$recompositionRunner$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$3", f = "Recomposer.kt", l = {1004}, m = "invokeSuspend")
    final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ Object k;
        public final /* synthetic */ Function3 l;
        public final /* synthetic */ MonotonicFrameClock m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function3 function3, MonotonicFrameClock monotonicFrameClock, Continuation continuation) {
            super(2, continuation);
            this.l = function3;
            this.m = monotonicFrameClock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.l, this.m, continuation);
            anonymousClass3.k = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.k;
                this.j = 1;
                if (((Recomposer$runRecomposeAndApplyChanges$2) this.l).g(coroutineScope, this.m, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$recompositionRunner$2(Recomposer recomposer, Function3 function3, MonotonicFrameClock monotonicFrameClock, Continuation continuation) {
        super(2, continuation);
        this.m = recomposer;
        this.n = function3;
        this.o = monotonicFrameClock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Recomposer$recompositionRunner$2 recomposer$recompositionRunner$2 = new Recomposer$recompositionRunner$2(this.m, this.n, this.o, continuation);
        recomposer$recompositionRunner$2.l = obj;
        return recomposer$recompositionRunner$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Recomposer$recompositionRunner$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0115 A[EDGE_INSN: B:101:0x0115->B:76:0x0115 BREAK  A[LOOP:1: B:71:0x0100->B:103:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba A[Catch: all -> 0x00bd, TryCatch #5 {all -> 0x00bd, blocks: (B:42:0x00b6, B:44:0x00ba, B:47:0x00bf), top: B:96:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1 A[Catch: all -> 0x00f4, TryCatch #2 {all -> 0x00f4, blocks: (B:63:0x00ed, B:65:0x00f1, B:68:0x00f6), top: B:91:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00dd A[EDGE_INSN: B:98:0x00dd->B:54:0x00dd BREAK  A[LOOP:0: B:50:0x00c9->B:100:?], SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Job jobG;
        MutableStateFlow mutableStateFlow;
        PersistentSet persistentSet;
        PersistentSet persistentSetAdd;
        f fVar;
        Throwable th;
        List listA;
        Recomposer recomposer;
        Recomposer.RecomposerInfoImpl recomposerInfoImpl;
        MutableStateFlow mutableStateFlow2;
        PersistentSet persistentSet2;
        PersistentSet persistentSetRemove;
        Recomposer recomposer2;
        Recomposer.RecomposerInfoImpl recomposerInfoImpl2;
        MutableStateFlow mutableStateFlow3;
        PersistentSet persistentSet3;
        PersistentSet persistentSetRemove2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        if (i != 0) {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fVar = this.j;
            jobG = (Job) this.l;
            try {
                ResultKt.b(obj);
                fVar.b();
                recomposer2 = this.m;
                synchronized (recomposer2.b) {
                    try {
                        if (recomposer2.c == jobG) {
                            recomposer2.c = null;
                        }
                        recomposer2.x();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                MutableStateFlow mutableStateFlow4 = Recomposer.w;
                recomposerInfoImpl2 = this.m.v;
                do {
                    mutableStateFlow3 = Recomposer.w;
                    persistentSet3 = (PersistentSet) mutableStateFlow3.getValue();
                    persistentSetRemove2 = persistentSet3.remove((Object) recomposerInfoImpl2);
                    if (persistentSet3 != persistentSetRemove2) {
                        break;
                    }
                } while (!mutableStateFlow3.c(persistentSet3, persistentSetRemove2));
                return Unit.a;
            } catch (Throwable th3) {
                th = th3;
                fVar.b();
                recomposer = this.m;
                synchronized (recomposer.b) {
                    try {
                        if (recomposer.c == jobG) {
                            recomposer.c = null;
                        }
                        recomposer.x();
                        MutableStateFlow mutableStateFlow5 = Recomposer.w;
                        recomposerInfoImpl = this.m.v;
                        do {
                            mutableStateFlow2 = Recomposer.w;
                            persistentSet2 = (PersistentSet) mutableStateFlow2.getValue();
                            persistentSetRemove = persistentSet2.remove((Object) recomposerInfoImpl);
                            if (persistentSet2 != persistentSetRemove) {
                                break;
                            }
                        } while (!mutableStateFlow2.c(persistentSet2, persistentSetRemove));
                        throw th;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
        ResultKt.b(obj);
        jobG = JobKt.g(((CoroutineScope) this.l).getM());
        Recomposer recomposer3 = this.m;
        synchronized (recomposer3.b) {
            Throwable th5 = recomposer3.d;
            if (th5 != null) {
                throw th5;
            }
            if (((Recomposer.State) recomposer3.s.getValue()).compareTo(Recomposer.State.g) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (recomposer3.c != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            recomposer3.c = jobG;
            recomposer3.x();
        }
        final Recomposer recomposer4 = this.m;
        f fVarC = Snapshot.Companion.c(new Function2<Set<? extends Object>, Snapshot, Unit>() { // from class: androidx.compose.runtime.Recomposer$recompositionRunner$2$unregisterApplyObserver$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                CancellableContinuation cancellableContinuationX;
                Set set = (Set) obj2;
                Recomposer recomposer5 = recomposer4;
                synchronized (recomposer5.b) {
                    try {
                        if (((Recomposer.State) recomposer5.s.getValue()).compareTo(Recomposer.State.j) >= 0) {
                            if (set instanceof IdentityArraySet) {
                                IdentityArraySet identityArraySet = (IdentityArraySet) set;
                                Object[] objArr = identityArraySet.g;
                                int i2 = identityArraySet.f;
                                for (int i3 = 0; i3 < i2; i3++) {
                                    Object obj4 = objArr[i3];
                                    obj4.getClass();
                                    if (!(obj4 instanceof StateObjectImpl) || ((StateObjectImpl) obj4).v(1)) {
                                        recomposer5.g.add(obj4);
                                    }
                                }
                            } else {
                                for (Object obj5 : set) {
                                    if (!(obj5 instanceof StateObjectImpl) || ((StateObjectImpl) obj5).v(1)) {
                                        recomposer5.g.add(obj5);
                                    }
                                }
                            }
                            cancellableContinuationX = recomposer5.x();
                        } else {
                            cancellableContinuationX = null;
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                if (cancellableContinuationX != null) {
                    ((CancellableContinuationImpl) cancellableContinuationX).resumeWith(Unit.a);
                }
                return Unit.a;
            }
        });
        MutableStateFlow mutableStateFlow6 = Recomposer.w;
        Recomposer.RecomposerInfoImpl recomposerInfoImpl3 = this.m.v;
        do {
            mutableStateFlow = Recomposer.w;
            persistentSet = (PersistentSet) mutableStateFlow.getValue();
            persistentSetAdd = persistentSet.add((Object) recomposerInfoImpl3);
            if (persistentSet == persistentSetAdd) {
                break;
            }
        } while (!mutableStateFlow.c(persistentSet, persistentSetAdd));
        try {
            Recomposer recomposer5 = this.m;
            synchronized (recomposer5.b) {
                listA = recomposer5.A();
            }
            int size = listA.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((ControlledComposition) listA.get(i2)).u();
            }
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.n, this.o, null);
            this.l = jobG;
            this.j = fVarC;
            this.k = 1;
            if (CoroutineScopeKt.c(anonymousClass3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            fVar = fVarC;
            fVar.b();
            recomposer2 = this.m;
            synchronized (recomposer2.b) {
                if (recomposer2.c == jobG) {
                    recomposer2.c = null;
                }
                recomposer2.x();
                MutableStateFlow mutableStateFlow7 = Recomposer.w;
                recomposerInfoImpl2 = this.m.v;
                do {
                    mutableStateFlow3 = Recomposer.w;
                    persistentSet3 = (PersistentSet) mutableStateFlow3.getValue();
                    persistentSetRemove2 = persistentSet3.remove((Object) recomposerInfoImpl2);
                    if (persistentSet3 != persistentSetRemove2) {
                        break;
                        break;
                    }
                } while (!mutableStateFlow3.c(persistentSet3, persistentSetRemove2));
                return Unit.a;
            }
        } catch (Throwable th6) {
            fVar = fVarC;
            th = th6;
            fVar.b();
            recomposer = this.m;
            synchronized (recomposer.b) {
                if (recomposer.c == jobG) {
                    recomposer.c = null;
                }
                recomposer.x();
            }
            MutableStateFlow mutableStateFlow8 = Recomposer.w;
            recomposerInfoImpl = this.m.v;
            do {
                mutableStateFlow2 = Recomposer.w;
                persistentSet2 = (PersistentSet) mutableStateFlow2.getValue();
                persistentSetRemove = persistentSet2.remove((Object) recomposerInfoImpl);
                if (persistentSet2 != persistentSetRemove) {
                    break;
                    break;
                }
            } while (!mutableStateFlow2.c(persistentSet2, persistentSetRemove));
            throw th;
        }
    }
}
