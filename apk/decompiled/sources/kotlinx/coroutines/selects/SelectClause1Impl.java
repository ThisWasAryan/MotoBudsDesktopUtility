package kotlinx.coroutines.selects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/selects/SelectClause1Impl;", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class SelectClause1Impl<Q> implements SelectClause1<Q> {
    public final BufferedChannel a;
    public final Function3 b;
    public final Function3 c;
    public final Function3 d;

    public SelectClause1Impl(BufferedChannel bufferedChannel, Function3 function3, Function3 function4, i1 i1Var) {
        this.a = bufferedChannel;
        this.b = function3;
        this.c = function4;
        this.d = i1Var;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Function3 getB() {
        return this.b;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    /* JADX INFO: renamed from: b */
    public final Object getA() {
        return this.a;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Function3 getD() {
        return this.d;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Function3 getC() {
        return this.c;
    }
}
