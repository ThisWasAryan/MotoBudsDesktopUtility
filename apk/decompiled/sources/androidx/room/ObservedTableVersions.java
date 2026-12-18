package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/ObservedTableVersions;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ObservedTableVersions {
    public final MutableStateFlow a;

    public ObservedTableVersions(int i) {
        this.a = StateFlowKt.a(new int[i]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(FlowCollector flowCollector, ContinuationImpl continuationImpl) {
        ObservedTableVersions$collect$1 observedTableVersions$collect$1;
        if (continuationImpl instanceof ObservedTableVersions$collect$1) {
            observedTableVersions$collect$1 = (ObservedTableVersions$collect$1) continuationImpl;
            int i = observedTableVersions$collect$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                observedTableVersions$collect$1.k = i - Integer.MIN_VALUE;
            } else {
                observedTableVersions$collect$1 = new ObservedTableVersions$collect$1(this, continuationImpl);
            }
        } else {
            observedTableVersions$collect$1 = new ObservedTableVersions$collect$1(this, continuationImpl);
        }
        Object obj = observedTableVersions$collect$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = observedTableVersions$collect$1.k;
        if (i2 != 0) {
            if (i2 == 1) {
                throw l.u(obj);
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.b(obj);
            observedTableVersions$collect$1.k = 1;
            this.a.b(flowCollector, observedTableVersions$collect$1);
        }
    }
}
