package com.motorola.budslib.kmp.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/utils/CommonFlow;", "T", "Lkotlinx/coroutines/flow/Flow;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CommonFlow<T> implements Flow<T> {
    public final Flow f;

    public CommonFlow(Flow flow) {
        flow.getClass();
        this.f = flow;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object b(FlowCollector flowCollector, Continuation continuation) {
        return this.f.b(flowCollector, continuation);
    }

    public final Object getValue() {
        Flow flow = this.f;
        StateFlow stateFlow = flow instanceof StateFlow ? (StateFlow) flow : null;
        if (stateFlow != null) {
            return stateFlow.getValue();
        }
        return null;
    }
}
