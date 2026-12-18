package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class FlowKt__LimitKt$dropWhile$1$1<T> implements FlowCollector {
    public final /* synthetic */ Ref.BooleanRef f;
    public final /* synthetic */ FlowCollector g;
    public final /* synthetic */ Function2 h;

    public FlowKt__LimitKt$dropWhile$1$1(Ref.BooleanRef booleanRef, FlowCollector flowCollector, Function2 function2) {
        this.f = booleanRef;
        this.g = flowCollector;
        this.h = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__LimitKt$dropWhile$1$1$emit$1 flowKt__LimitKt$dropWhile$1$1$emit$1;
        if (continuation instanceof FlowKt__LimitKt$dropWhile$1$1$emit$1) {
            flowKt__LimitKt$dropWhile$1$1$emit$1 = (FlowKt__LimitKt$dropWhile$1$1$emit$1) continuation;
            int i = flowKt__LimitKt$dropWhile$1$1$emit$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$dropWhile$1$1$emit$1.l = i - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, continuation);
            }
        } else {
            flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, continuation);
        }
        Object objInvoke = flowKt__LimitKt$dropWhile$1$1$emit$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = flowKt__LimitKt$dropWhile$1$1$emit$1.l;
        FlowCollector flowCollector = this.g;
        Ref.BooleanRef booleanRef = this.f;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(objInvoke);
            if (booleanRef.f) {
                flowKt__LimitKt$dropWhile$1$1$emit$1.i = null;
                flowKt__LimitKt$dropWhile$1$1$emit$1.l = 1;
                if (flowCollector.emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) != coroutineSingletons) {
                    return unit;
                }
            } else {
                flowKt__LimitKt$dropWhile$1$1$emit$1.i = obj;
                flowKt__LimitKt$dropWhile$1$1$emit$1.l = 2;
                objInvoke = this.h.invoke(obj, flowKt__LimitKt$dropWhile$1$1$emit$1);
                if (objInvoke != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            ResultKt.b(objInvoke);
            return unit;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                ResultKt.b(objInvoke);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        obj = flowKt__LimitKt$dropWhile$1$1$emit$1.i;
        ResultKt.b(objInvoke);
        if (!((Boolean) objInvoke).booleanValue()) {
            booleanRef.f = true;
            flowKt__LimitKt$dropWhile$1$1$emit$1.i = null;
            flowKt__LimitKt$dropWhile$1$1$emit$1.l = 3;
            if (flowCollector.emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
