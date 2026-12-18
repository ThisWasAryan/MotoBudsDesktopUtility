package kotlinx.coroutines.selects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/selects/SelectClause0Impl;", "Lkotlinx/coroutines/selects/SelectClause0;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class SelectClause0Impl implements SelectClause0 {
    public final Object a;
    public final Function3 b;
    public final Function3 c;

    public SelectClause0Impl(Object obj) {
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.n;
        this.a = obj;
        this.b = onTimeout$selectClause$1;
        Function3 function3 = SelectKt.a;
        this.c = SelectKt$DUMMY_PROCESS_RESULT_FUNCTION$1.f;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Function3 getB() {
        return this.b;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Object getA() {
        return this.a;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    public final Function3 c() {
        return null;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Function3 getC() {
        return this.c;
    }
}
