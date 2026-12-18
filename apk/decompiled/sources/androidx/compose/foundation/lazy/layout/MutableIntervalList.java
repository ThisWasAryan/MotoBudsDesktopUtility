package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "T", "Landroidx/compose/foundation/lazy/layout/IntervalList;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@ExperimentalFoundationApi
@SourceDebugExtension
public final class MutableIntervalList<T> implements IntervalList<T> {
    public final MutableVector a = new MutableVector(new IntervalList.Interval[16]);
    public int b;
    public IntervalList.Interval c;

    public final void a(int i, LazyLayoutIntervalContent.Interval interval) {
        if (i < 0) {
            j.v(wa.e(i, "size should be >=0, but was "));
        } else {
            if (i == 0) {
                return;
            }
            IntervalList.Interval interval2 = new IntervalList.Interval(this.b, i, interval);
            this.b += i;
            this.a.c(interval2);
        }
    }

    public final void b(int i) {
        if (i < 0 || i >= this.b) {
            h9.f(this.b, e3.p("Index ", i, ", size "));
        }
    }

    public final IntervalList.Interval c(int i) {
        b(i);
        IntervalList.Interval interval = this.c;
        if (interval != null) {
            int i2 = interval.a;
            if (i < interval.b + i2 && i2 <= i) {
                return interval;
            }
        }
        MutableVector mutableVector = this.a;
        IntervalList.Interval interval2 = (IntervalList.Interval) mutableVector.f[IntervalListKt.a(i, mutableVector)];
        this.c = interval2;
        return interval2;
    }
}
