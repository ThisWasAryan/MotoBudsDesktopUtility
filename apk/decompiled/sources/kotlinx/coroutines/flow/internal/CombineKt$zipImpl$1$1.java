package kotlinx.coroutines.flow.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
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
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", l = {123}, m = "invokeSuspend", v = 1)
final class CombineKt$zipImpl$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object j;
    public JobImpl k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ FlowCollector n;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", f = "Combine.kt", l = {124}, m = "invokeSuspend", v = 1)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ CoroutineContext k;
        public final /* synthetic */ Object l;
        public final /* synthetic */ ReceiveChannel m;
        public final /* synthetic */ FlowCollector n;
        public final /* synthetic */ JobImpl o;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
        final class AnonymousClass1<T> implements FlowCollector {

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
            @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", f = "Combine.kt", l = {126, 129, 129}, m = "invokeSuspend", v = 1)
            @SourceDebugExtension
            final class C01461 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
                public FlowCollector j;
                public int k;
                public final /* synthetic */ ReceiveChannel l;
                public final /* synthetic */ FlowCollector m;
                public final /* synthetic */ Object n;
                public final /* synthetic */ JobImpl o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01461(ReceiveChannel receiveChannel, FlowCollector flowCollector, Object obj, JobImpl jobImpl, Continuation continuation) {
                    super(2, continuation);
                    this.l = receiveChannel;
                    this.m = flowCollector;
                    this.n = obj;
                    this.o = jobImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01461(this.l, this.m, this.n, this.o, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01461) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
                
                    if (r1.emit(r6, r5) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
                
                    if (r6 == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
                
                    return r0;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                        int r1 = r5.k
                        r2 = 2
                        r3 = 1
                        r4 = 0
                        if (r1 == 0) goto L35
                        if (r1 == r3) goto L2d
                        r3 = 3
                        if (r1 == r2) goto L1a
                        if (r1 != r3) goto L14
                        kotlin.ResultKt.b(r6)
                        goto L2a
                    L14:
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        defpackage.j.m(r5)
                        return r4
                    L1a:
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.j
                        kotlin.ResultKt.b(r6)
                        r5.j = r4
                        r5.k = r3
                        java.lang.Object r5 = r1.emit(r6, r5)
                        if (r5 != r0) goto L2a
                        goto L44
                    L2a:
                        kotlin.Unit r5 = kotlin.Unit.a
                        return r5
                    L2d:
                        kotlin.ResultKt.b(r6)
                        kotlinx.coroutines.channels.ChannelResult r6 = (kotlinx.coroutines.channels.ChannelResult) r6
                        java.lang.Object r6 = r6.a
                        goto L45
                    L35:
                        kotlin.ResultKt.b(r6)
                        r5.k = r3
                        kotlinx.coroutines.channels.ReceiveChannel r6 = r5.l
                        kotlinx.coroutines.channels.ChannelCoroutine r6 = (kotlinx.coroutines.channels.ChannelCoroutine) r6
                        java.lang.Object r6 = r6.q(r5)
                        if (r6 != r0) goto L45
                    L44:
                        return r0
                    L45:
                        boolean r0 = r6 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
                        if (r0 == 0) goto L57
                        java.lang.Throwable r6 = kotlinx.coroutines.channels.ChannelResult.a(r6)
                        if (r6 != 0) goto L56
                        kotlinx.coroutines.flow.internal.AbortFlowException r6 = new kotlinx.coroutines.flow.internal.AbortFlowException
                        kotlinx.coroutines.JobImpl r5 = r5.o
                        r6.<init>(r5)
                    L56:
                        throw r6
                    L57:
                        kotlinx.coroutines.flow.FlowCollector r6 = r5.m
                        r5.j = r6
                        r5.k = r2
                        throw r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.AnonymousClass2.AnonymousClass1.C01461.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                CombineKt$zipImpl$1$1$2$1$emit$1 combineKt$zipImpl$1$1$2$1$emit$1;
                if (continuation instanceof CombineKt$zipImpl$1$1$2$1$emit$1) {
                    combineKt$zipImpl$1$1$2$1$emit$1 = (CombineKt$zipImpl$1$1$2$1$emit$1) continuation;
                    int i = combineKt$zipImpl$1$1$2$1$emit$1.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        combineKt$zipImpl$1$1$2$1$emit$1.k = i - Integer.MIN_VALUE;
                    } else {
                        combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, continuation);
                    }
                } else {
                    combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, continuation);
                }
                Object obj2 = combineKt$zipImpl$1$1$2$1$emit$1.i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i2 = combineKt$zipImpl$1$1$2$1$emit$1.k;
                Unit unit = Unit.a;
                if (i2 == 0) {
                    ResultKt.b(obj2);
                    C01461 c01461 = new C01461(null, null, obj, null, null);
                    combineKt$zipImpl$1$1$2$1$emit$1.k = 1;
                    return ChannelFlowKt.a(null, unit, null, c01461, combineKt$zipImpl$1$1$2$1$emit$1) == coroutineSingletons ? coroutineSingletons : unit;
                }
                if (i2 == 1) {
                    ResultKt.b(obj2);
                    return unit;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CoroutineContext coroutineContext, Object obj, ReceiveChannel receiveChannel, FlowCollector flowCollector, JobImpl jobImpl, Continuation continuation) {
            super(2, continuation);
            this.k = coroutineContext;
            this.l = obj;
            this.m = receiveChannel;
            this.n = flowCollector;
            this.o = jobImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.k, this.l, this.m, this.n, this.o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((Unit) obj, (Continuation) obj2);
            Unit unit = Unit.a;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                this.j = 1;
                throw null;
            }
            if (i == 1) {
                ResultKt.b(obj);
                return Unit.a;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineKt$zipImpl$1$1(FlowCollector flowCollector, Continuation continuation) {
        super(2, continuation);
        this.n = flowCollector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CombineKt$zipImpl$1$1 combineKt$zipImpl$1$1 = new CombineKt$zipImpl$1$1(this.n, continuation);
        combineKt$zipImpl$1$1.m = obj;
        return combineKt$zipImpl$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CombineKt$zipImpl$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091 A[Catch: all -> 0x001a, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x001a, blocks: (B:6:0x0016, B:32:0x0089, B:36:0x0091), top: B:39:0x0016 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        AbortFlowException abortFlowException;
        ReceiveChannel receiveChannel;
        JobImpl jobImpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.l;
        Unit unit = Unit.a;
        if (i != 0) {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jobImpl = this.k;
            receiveChannel = (ReceiveChannel) this.j;
            try {
                try {
                    ResultKt.b(obj);
                    receiveChannel.i(null);
                    return unit;
                } catch (AbortFlowException e) {
                    abortFlowException = e;
                    if (abortFlowException.f == jobImpl) {
                        throw abortFlowException;
                    }
                    receiveChannel.i(null);
                    return unit;
                }
            } catch (Throwable th2) {
                th = th2;
                receiveChannel.i(null);
                throw th;
            }
        }
        ResultKt.b(obj);
        ReceiveChannel receiveChannelC = ProduceKt.c(coroutineScope, 0, new CombineKt$zipImpl$1$1$second$1(2, null), 3);
        final JobImpl jobImplA = JobKt.a();
        ((SendChannel) receiveChannelC).r(new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.1
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                JobImpl jobImpl2 = jobImplA;
                if (jobImpl2.a()) {
                    jobImpl2.B(new AbortFlowException(jobImpl2));
                }
                return Unit.a;
            }
        });
        try {
            CoroutineContext g = coroutineScope.getG();
            Object objB = ThreadContextKt.b(g);
            CoroutineContext coroutineContextG = coroutineScope.getG().G(jobImplA);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(g, objB, receiveChannelC, this.n, jobImplA, null);
            this.m = null;
            this.j = receiveChannelC;
            this.k = jobImplA;
            this.l = 1;
            try {
                if (ChannelFlowKt.a(coroutineContextG, unit, ThreadContextKt.b(coroutineContextG), anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                receiveChannel = receiveChannelC;
                receiveChannel.i(null);
                return unit;
            } catch (AbortFlowException e2) {
                abortFlowException = e2;
                receiveChannel = receiveChannelC;
                jobImpl = jobImplA;
                if (abortFlowException.f == jobImpl) {
                    throw abortFlowException;
                }
                receiveChannel.i(null);
                return unit;
            } catch (Throwable th3) {
                th = th3;
                receiveChannel = receiveChannelC;
                receiveChannel.i(null);
                throw th;
            }
        } catch (AbortFlowException e3) {
            abortFlowException = e3;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
