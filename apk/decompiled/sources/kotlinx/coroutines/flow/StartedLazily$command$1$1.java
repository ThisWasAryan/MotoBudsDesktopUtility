package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class StartedLazily$command$1$1<T> implements FlowCollector {
    public final /* synthetic */ Ref.BooleanRef f;
    public final /* synthetic */ FlowCollector g;

    public StartedLazily$command$1$1(Ref.BooleanRef booleanRef, FlowCollector flowCollector) {
        this.f = booleanRef;
        this.g = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, Continuation continuation) {
        StartedLazily$command$1$1$emit$1 startedLazily$command$1$1$emit$1;
        if (continuation instanceof StartedLazily$command$1$1$emit$1) {
            startedLazily$command$1$1$emit$1 = (StartedLazily$command$1$1$emit$1) continuation;
            int i2 = startedLazily$command$1$1$emit$1.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                startedLazily$command$1$1$emit$1.k = i2 - Integer.MIN_VALUE;
            } else {
                startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, continuation);
            }
        } else {
            startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, continuation);
        }
        Object obj = startedLazily$command$1$1$emit$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = startedLazily$command$1$1$emit$1.k;
        Unit unit = Unit.a;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.b(obj);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        if (i > 0) {
            Ref.BooleanRef booleanRef = this.f;
            if (!booleanRef.f) {
                booleanRef.f = true;
                SharingCommand sharingCommand = SharingCommand.f;
                startedLazily$command$1$1$emit$1.k = 1;
                if (this.g.emit(sharingCommand, startedLazily$command$1$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return unit;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return a(((Number) obj).intValue(), continuation);
    }
}
