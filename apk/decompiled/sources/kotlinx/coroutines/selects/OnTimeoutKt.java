package kotlinx.coroutines.selects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class OnTimeoutKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(SelectImplementation selectImplementation, long j, Function1 function1) {
        OnTimeout onTimeout = new OnTimeout(j);
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.n;
        TypeIntrinsics.c(3, onTimeout$selectClause$1);
        SelectClause0Impl selectClause0Impl = new SelectClause0Impl(onTimeout);
        selectImplementation.k(new SelectImplementation.ClauseData(selectClause0Impl.a, onTimeout$selectClause$1, selectClause0Impl.c, SelectKt.f, (SuspendLambda) function1, null), false);
    }
}
