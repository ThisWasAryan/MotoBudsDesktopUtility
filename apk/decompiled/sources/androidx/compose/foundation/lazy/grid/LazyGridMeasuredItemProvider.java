package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Constraints;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b \u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class LazyGridMeasuredItemProvider {
    public final LazyGridItemProvider a;
    public final LazyLayoutMeasureScope b;
    public final int c;

    public LazyGridMeasuredItemProvider(LazyGridItemProvider lazyGridItemProvider, LazyLayoutMeasureScope lazyLayoutMeasureScope, int i) {
        this.a = lazyGridItemProvider;
        this.b = lazyLayoutMeasureScope;
        this.c = i;
    }

    public abstract LazyGridMeasuredItem a(int i, int i2, int i3, Object obj, Object obj2, List list);

    public final LazyGridMeasuredItem b(int i, int i2, long j) {
        int iJ;
        LazyGridItemProvider lazyGridItemProvider = this.a;
        Object objD = lazyGridItemProvider.d(i);
        Object objE = lazyGridItemProvider.e(i);
        List listG0 = this.b.g0(j, i);
        if (Constraints.g(j)) {
            iJ = Constraints.k(j);
        } else {
            if (!Constraints.f(j)) {
                j.x("does not have fixed height");
                return null;
            }
            iJ = Constraints.j(j);
        }
        return a(i, iJ, i2, objD, objE, listG0);
    }
}
