package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/UnboxedIntState;", "Landroidx/compose/runtime/IntState;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class UnboxedIntState implements IntState {
    @Override // androidx.compose.runtime.IntState
    public final int f() {
        throw null;
    }

    @Override // androidx.compose.runtime.IntState, androidx.compose.runtime.State
    public final Integer getValue() {
        throw null;
    }

    public final String toString() {
        return "UnboxedIntState(baseState=null)@" + hashCode();
    }

    @Override // androidx.compose.runtime.IntState, androidx.compose.runtime.State
    public final Object getValue() {
        throw null;
    }
}
