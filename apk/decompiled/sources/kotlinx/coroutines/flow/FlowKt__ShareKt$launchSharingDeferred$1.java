package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", f = "Share.kt", l = {337}, m = "invokeSuspend", v = 1)
final class FlowKt__ShareKt$launchSharingDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Ref.ObjectRef j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Flow m;
    public final /* synthetic */ CompletableDeferred n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ShareKt$launchSharingDeferred$1(Flow flow, CompletableDeferred completableDeferred, Continuation continuation) {
        super(2, continuation);
        this.m = flow;
        this.n = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt__ShareKt$launchSharingDeferred$1 flowKt__ShareKt$launchSharingDeferred$1 = new FlowKt__ShareKt$launchSharingDeferred$1(this.m, this.n, continuation);
        flowKt__ShareKt$launchSharingDeferred$1.l = obj;
        return flowKt__ShareKt$launchSharingDeferred$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlowKt__ShareKt$launchSharingDeferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        final CoroutineScope coroutineScope = (CoroutineScope) this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        final CompletableDeferred completableDeferred = this.n;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                Flow flow = this.m;
                FlowCollector flowCollector = new FlowCollector() { // from class: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Ref.ObjectRef objectRef3 = objectRef2;
                        MutableStateFlow mutableStateFlow = (MutableStateFlow) objectRef3.f;
                        if (mutableStateFlow != null) {
                            mutableStateFlow.setValue(obj2);
                        } else {
                            MutableStateFlow mutableStateFlowA = StateFlowKt.a(obj2);
                            completableDeferred.b1(new Result(new ReadonlyStateFlow(mutableStateFlowA, JobKt.g(coroutineScope.getM()))));
                            objectRef3.f = mutableStateFlowA;
                        }
                        return Unit.a;
                    }
                };
                this.l = null;
                this.j = objectRef2;
                this.k = 1;
                if (flow.b(flowCollector, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef = objectRef2;
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                objectRef = this.j;
                ResultKt.b(obj);
            }
            if (objectRef.f == null) {
                completableDeferred.b1(new Result(new Result.Failure(new NoSuchElementException("Flow is empty"))));
            }
            return Unit.a;
        } catch (Throwable th) {
            completableDeferred.f(th);
            throw th;
        }
    }
}
