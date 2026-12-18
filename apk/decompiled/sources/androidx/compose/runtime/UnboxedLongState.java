package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/UnboxedLongState;", "Landroidx/compose/runtime/LongState;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class UnboxedLongState implements LongState {
    @Override // androidx.compose.runtime.LongState
    public final long a() {
        throw null;
    }

    @Override // androidx.compose.runtime.LongState, androidx.compose.runtime.State
    public final Long getValue() {
        throw null;
    }

    public final String toString() {
        return "UnboxedLongState(baseState=null)@" + hashCode();
    }

    @Override // androidx.compose.runtime.LongState, androidx.compose.runtime.State
    public final Object getValue() {
        throw null;
    }
}
