package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/datastore/core/DataStoreInMemoryCache;", "T", "", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DataStoreInMemoryCache<T> {
    public final MutableStateFlow a = StateFlowKt.a(UnInitialized.b);

    public final State a() {
        return (State) this.a.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    public final void b(State state) {
        MutableStateFlow mutableStateFlow;
        Object value;
        State state2;
        state.getClass();
        do {
            mutableStateFlow = this.a;
            value = mutableStateFlow.getValue();
            state2 = (State) value;
            if (state2 instanceof ReadException ? true : Intrinsics.a(state2, UnInitialized.b)) {
                state2 = state;
            } else if (state2 instanceof Data) {
                if (state.a > state2.a) {
                    state2 = state;
                }
            } else if (!(state2 instanceof Final)) {
                y5.d();
                return;
            }
        } while (!mutableStateFlow.c(value, state2));
    }
}
