package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.f1;
import defpackage.j;
import defpackage.s6;
import defpackage.wa;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.ChannelFlowOperatorImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.flow.internal.NopCollector;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.intrinsics.UndispatchedKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlinx/coroutines/flow/FlowKt__BuildersKt", "kotlinx/coroutines/flow/FlowKt__ChannelsKt", "kotlinx/coroutines/flow/FlowKt__CollectKt", "kotlinx/coroutines/flow/FlowKt__CollectionKt", "kotlinx/coroutines/flow/FlowKt__ContextKt", "kotlinx/coroutines/flow/FlowKt__CountKt", "kotlinx/coroutines/flow/FlowKt__DelayKt", "kotlinx/coroutines/flow/FlowKt__DistinctKt", "kotlinx/coroutines/flow/FlowKt__EmittersKt", "kotlinx/coroutines/flow/FlowKt__ErrorsKt", "kotlinx/coroutines/flow/FlowKt__LimitKt", "kotlinx/coroutines/flow/FlowKt__LogicKt", "kotlinx/coroutines/flow/FlowKt__MergeKt", "kotlinx/coroutines/flow/FlowKt__MigrationKt", "kotlinx/coroutines/flow/FlowKt__ReduceKt", "kotlinx/coroutines/flow/FlowKt__ShareKt", "kotlinx/coroutines/flow/FlowKt__TransformKt", "kotlinx/coroutines/flow/FlowKt__ZipKt"}, k = 4, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class FlowKt {
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ContinuationImpl continuationImpl) {
        FlowKt__LogicKt$any$1 flowKt__LogicKt$any$1;
        FlowKt__LogicKt$any$$inlined$collectWhile$1 flowKt__LogicKt$any$$inlined$collectWhile$1;
        Ref.BooleanRef booleanRef;
        AbortFlowException e;
        if (continuationImpl instanceof FlowKt__LogicKt$any$1) {
            flowKt__LogicKt$any$1 = (FlowKt__LogicKt$any$1) continuationImpl;
            int i = flowKt__LogicKt$any$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__LogicKt$any$1.l = i - Integer.MIN_VALUE;
            } else {
                flowKt__LogicKt$any$1 = new FlowKt__LogicKt$any$1(continuationImpl);
            }
        } else {
            flowKt__LogicKt$any$1 = new FlowKt__LogicKt$any$1(continuationImpl);
        }
        Object obj = flowKt__LogicKt$any$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = flowKt__LogicKt$any$1.l;
        if (i2 != 0) {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            flowKt__LogicKt$any$$inlined$collectWhile$1 = flowKt__LogicKt$any$1.j;
            booleanRef = flowKt__LogicKt$any$1.i;
            try {
                ResultKt.b(obj);
            } catch (AbortFlowException e2) {
                e = e2;
                if (e.f == flowKt__LogicKt$any$$inlined$collectWhile$1) {
                    throw e;
                }
                JobKt.f(flowKt__LogicKt$any$1.getJ());
            }
            return Boolean.valueOf(booleanRef.f);
        }
        ResultKt.b(obj);
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        flowKt__LogicKt$any$$inlined$collectWhile$1 = new FlowKt__LogicKt$any$$inlined$collectWhile$1(booleanRef2);
        try {
            flowKt__LogicKt$any$1.i = booleanRef2;
            flowKt__LogicKt$any$1.j = flowKt__LogicKt$any$$inlined$collectWhile$1;
            flowKt__LogicKt$any$1.l = 1;
            throw null;
        } catch (AbortFlowException e3) {
            booleanRef = booleanRef2;
            e = e3;
        }
        if (e.f == flowKt__LogicKt$any$$inlined$collectWhile$1) {
            throw e;
        }
        JobKt.f(flowKt__LogicKt$any$1.getJ());
        return Boolean.valueOf(booleanRef.f);
    }

    public static final SharedFlow b(SharedFlowImpl sharedFlowImpl) {
        return new ReadonlySharedFlow(sharedFlowImpl);
    }

    public static final StateFlow c(MutableStateFlow mutableStateFlow) {
        return new ReadonlyStateFlow(mutableStateFlow, null);
    }

    public static Flow d(Flow flow, int i) {
        BufferOverflow bufferOverflow = BufferOverflow.f;
        if (i < 0 && i != -2 && i != -1) {
            j.v(wa.e(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i == -1) {
            bufferOverflow = BufferOverflow.g;
            i = 0;
        }
        return flow instanceof FusibleFlow ? FusibleFlow.d((FusibleFlow) flow, null, i, bufferOverflow, 1) : new ChannelFlowOperatorImpl(flow, EmptyCoroutineContext.f, i, bufferOverflow);
    }

    public static final Flow e(Function2 function2) {
        return new CallbackFlowBuilder(function2, EmptyCoroutineContext.f, -2, BufferOverflow.f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable f(ContinuationImpl continuationImpl, Flow flow, FlowCollector flowCollector) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$1 flowKt__ErrorsKt$catchImpl$1;
        Ref.ObjectRef objectRef;
        Throwable th;
        Job job;
        CancellationException cancellationExceptionR;
        if (continuationImpl instanceof FlowKt__ErrorsKt$catchImpl$1) {
            flowKt__ErrorsKt$catchImpl$1 = (FlowKt__ErrorsKt$catchImpl$1) continuationImpl;
            int i = flowKt__ErrorsKt$catchImpl$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ErrorsKt$catchImpl$1.k = i - Integer.MIN_VALUE;
            } else {
                flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(continuationImpl);
            }
        } else {
            flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(continuationImpl);
        }
        Object obj = flowKt__ErrorsKt$catchImpl$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = flowKt__ErrorsKt$catchImpl$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                FlowCollector flowKt__ErrorsKt$catchImpl$2 = new FlowKt__ErrorsKt$catchImpl$2(flowCollector, objectRef2);
                flowKt__ErrorsKt$catchImpl$1.i = objectRef2;
                flowKt__ErrorsKt$catchImpl$1.k = 1;
                if (flow.b(flowKt__ErrorsKt$catchImpl$2, flowKt__ErrorsKt$catchImpl$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return null;
            } catch (Throwable th2) {
                objectRef = objectRef2;
                th = th2;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            objectRef = flowKt__ErrorsKt$catchImpl$1.i;
            try {
                ResultKt.b(obj);
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        Throwable th4 = (Throwable) objectRef.f;
        if ((th4 != null && th4.equals(th)) || ((job = (Job) flowKt__ErrorsKt$catchImpl$1.getJ().F(Job.Key.f)) != null && job.isCancelled() && (cancellationExceptionR = job.R()) != null && cancellationExceptionR.equals(th))) {
            throw th;
        }
        if (th4 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            ExceptionsKt.a(th4, th);
            throw th4;
        }
        ExceptionsKt.a(th, th4);
        throw th;
    }

    public static final Object g(Flow flow, Function2 function2, ContinuationImpl continuationImpl) {
        int i = FlowKt__MergeKt.a;
        Object objB = d(new ChannelFlowTransformLatest(new FlowKt__MergeKt$mapLatest$1(function2, null), flow, EmptyCoroutineContext.f, -2, BufferOverflow.f), 0).b(NopCollector.f, continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        Unit unit = Unit.a;
        if (objB != coroutineSingletons) {
            objB = unit;
        }
        return objB == coroutineSingletons ? objB : unit;
    }

    public static final Flow h(BufferedChannel bufferedChannel) {
        return new ChannelAsFlow(bufferedChannel, true);
    }

    public static final Flow i(FusibleFlow fusibleFlow, long j) {
        if (j < 0) {
            j.x("Debounce timeout should not be negative");
            return null;
        }
        if (j == 0) {
            return fusibleFlow;
        }
        final FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(new s6(j, 0), fusibleFlow, null);
        return new Flow<Object>() { // from class: kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                FlowCoroutineKt$scopedFlow$1$1 flowCoroutineKt$scopedFlow$1$1 = new FlowCoroutineKt$scopedFlow$1$1(flowKt__DelayKt$debounceInternal$1, flowCollector, null);
                FlowCoroutine flowCoroutine = new FlowCoroutine(continuation, continuation.getJ());
                Object objA = UndispatchedKt.a(flowCoroutine, true, flowCoroutine, flowCoroutineKt$scopedFlow$1$1);
                return objA == CoroutineSingletons.f ? objA : Unit.a;
            }
        };
    }

    public static final Flow j(Function2 function2, Flow flow) {
        TypeIntrinsics.c(2, function2);
        return ((flow instanceof DistinctFlowImpl) && ((DistinctFlowImpl) flow).g == function2) ? flow : new DistinctFlowImpl(function2, flow);
    }

    public static final Flow k(Flow flow) {
        if (flow instanceof StateFlow) {
            return flow;
        }
        boolean z = flow instanceof DistinctFlowImpl;
        f1 f1Var = FlowKt__DistinctKt.b;
        return (z && ((DistinctFlowImpl) flow).g == f1Var) ? flow : new DistinctFlowImpl(f1Var, flow);
    }

    public static final Object l(ContinuationImpl continuationImpl, Flow flow, FlowCollector flowCollector) throws Throwable {
        if (flowCollector instanceof ThrowingCollector) {
            throw ((ThrowingCollector) flowCollector).f;
        }
        Object objB = flow.b(flowCollector, continuationImpl);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    public static final Object m(FlowCollector flowCollector, ReceiveChannel receiveChannel, Continuation continuation) {
        Object objA = FlowKt__ChannelsKt.a(flowCollector, receiveChannel, true, continuation);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    public static final Flow n() {
        return EmptyFlow.f;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.flow.FlowCollector, kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$1] */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlinx.coroutines.flow.Flow] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v9, types: [kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$1] */
    public static final Object o(Flow flow, Continuation continuation) {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Ref.ObjectRef objectRef;
        AbortFlowException e;
        ?? r6;
        if (continuation instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) continuation;
            int i = flowKt__ReduceKt$first$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$1.l = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuation);
            }
        } else {
            flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuation);
        }
        Object obj = flowKt__ReduceKt$first$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = flowKt__ReduceKt$first$1.l;
        Symbol symbol = NullSurrogateKt.a;
        if (i2 == 0) {
            ResultKt.b(obj);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f = symbol;
            ?? r2 = new FlowCollector<Object>() { // from class: kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation2) {
                    objectRef2.f = obj2;
                    throw new AbortFlowException(this);
                }
            };
            try {
                flowKt__ReduceKt$first$1.i = objectRef2;
                flowKt__ReduceKt$first$1.j = r2;
                flowKt__ReduceKt$first$1.l = 1;
                if (flow.b(r2, flowKt__ReduceKt$first$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e2) {
                objectRef = objectRef2;
                e = e2;
                r6 = r2;
                if (e.f == r6) {
                    throw e;
                }
                JobKt.f(flowKt__ReduceKt$first$1.getJ());
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r6 = flowKt__ReduceKt$first$1.j;
            objectRef = flowKt__ReduceKt$first$1.i;
            try {
                ResultKt.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                if (e.f == r6) {
                    throw e;
                }
                JobKt.f(flowKt__ReduceKt$first$1.getJ());
            }
        }
        Object obj2 = objectRef.f;
        if (obj2 != symbol) {
            return obj2;
        }
        j.z("Expected at least one element");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object p(Flow flow, Function2 function2, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        Ref.ObjectRef objectRef;
        AbortFlowException e;
        FlowKt__ReduceKt$first$$inlined$collectWhile$2 flowKt__ReduceKt$first$$inlined$collectWhile$2;
        if (continuationImpl instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) continuationImpl;
            int i = flowKt__ReduceKt$first$3.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.l = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$first$3.k;
        Object obj2 = CoroutineSingletons.f;
        int i2 = flowKt__ReduceKt$first$3.l;
        Symbol symbol = NullSurrogateKt.a;
        if (i2 == 0) {
            ResultKt.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f = symbol;
            FlowKt__ReduceKt$first$$inlined$collectWhile$2 flowKt__ReduceKt$first$$inlined$collectWhile$3 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2(function2, objectRef2);
            try {
                flowKt__ReduceKt$first$3.i = objectRef2;
                flowKt__ReduceKt$first$3.j = flowKt__ReduceKt$first$$inlined$collectWhile$3;
                flowKt__ReduceKt$first$3.l = 1;
                if (flow.b(flowKt__ReduceKt$first$$inlined$collectWhile$3, flowKt__ReduceKt$first$3) == obj2) {
                    return obj2;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e2) {
                objectRef = objectRef2;
                e = e2;
                flowKt__ReduceKt$first$$inlined$collectWhile$2 = flowKt__ReduceKt$first$$inlined$collectWhile$3;
                if (e.f == flowKt__ReduceKt$first$$inlined$collectWhile$2) {
                    throw e;
                }
                JobKt.f(flowKt__ReduceKt$first$3.getJ());
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            flowKt__ReduceKt$first$$inlined$collectWhile$2 = flowKt__ReduceKt$first$3.j;
            objectRef = flowKt__ReduceKt$first$3.i;
            try {
                ResultKt.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                if (e.f == flowKt__ReduceKt$first$$inlined$collectWhile$2) {
                    throw e;
                }
                JobKt.f(flowKt__ReduceKt$first$3.getJ());
            }
        }
        Object obj3 = objectRef.f;
        if (obj3 != symbol) {
            return obj3;
        }
        j.z("Expected at least one element matching the predicate");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object q(Flow flow, Function2 function2, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$firstOrNull$3 flowKt__ReduceKt$firstOrNull$3;
        Ref.ObjectRef objectRef;
        AbortFlowException e;
        FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2;
        if (continuationImpl instanceof FlowKt__ReduceKt$firstOrNull$3) {
            flowKt__ReduceKt$firstOrNull$3 = (FlowKt__ReduceKt$firstOrNull$3) continuationImpl;
            int i = flowKt__ReduceKt$firstOrNull$3.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$3.l = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$3 = new FlowKt__ReduceKt$firstOrNull$3(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$firstOrNull$3 = new FlowKt__ReduceKt$firstOrNull$3(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$firstOrNull$3.k;
        Object obj2 = CoroutineSingletons.f;
        int i2 = flowKt__ReduceKt$firstOrNull$3.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$3 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2(function2, objectRef2);
            try {
                flowKt__ReduceKt$firstOrNull$3.i = objectRef2;
                flowKt__ReduceKt$firstOrNull$3.j = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$3;
                flowKt__ReduceKt$firstOrNull$3.l = 1;
                if (flow.b(flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$3, flowKt__ReduceKt$firstOrNull$3) == obj2) {
                    return obj2;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e2) {
                objectRef = objectRef2;
                e = e2;
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$3;
                if (e.f == flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) {
                    throw e;
                }
                JobKt.f(flowKt__ReduceKt$firstOrNull$3.getJ());
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 = flowKt__ReduceKt$firstOrNull$3.j;
            objectRef = flowKt__ReduceKt$firstOrNull$3.i;
            try {
                ResultKt.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                if (e.f == flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) {
                    throw e;
                }
                JobKt.f(flowKt__ReduceKt$firstOrNull$3.getJ());
            }
        }
        return objectRef.f;
    }

    public static final Flow r(Function2 function2) {
        return new SafeFlow(function2);
    }

    public static final void s(FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1, CoroutineScope coroutineScope) {
        BuildersKt.c(coroutineScope, null, null, new FlowKt__CollectKt$launchIn$1(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1, null), 3);
    }

    public static final Flow t(BufferedChannel bufferedChannel) {
        return new ChannelAsFlow(bufferedChannel, false);
    }

    public static final StateFlow u(Flow flow, ContextScope contextScope, SharingStarted sharingStarted, Float f) {
        SharingConfig sharingConfigA = FlowKt__ShareKt.a(flow);
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(f);
        return new ReadonlyStateFlow(mutableStateFlowA, BuildersKt.b(contextScope, sharingConfigA.b, sharingStarted.equals(SharingStarted.Companion.a) ? CoroutineStart.f : CoroutineStart.i, new FlowKt__ShareKt$launchSharing$1(sharingStarted, sharingConfigA.a, mutableStateFlowA, f, null)));
    }
}
