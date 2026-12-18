package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent$Interval;", "Interval", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@ExperimentalFoundationApi
@SourceDebugExtension
public abstract class LazyLayoutIntervalContent<Interval extends Interval> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ExperimentalFoundationApi
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent$Interval;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface Interval {
        default Function1 a() {
            return LazyLayoutIntervalContent$Interval$type$1.g;
        }

        /* JADX INFO: renamed from: getKey */
        default Function1 getA() {
            return null;
        }
    }

    public final Object d(int i) {
        IntervalList.Interval intervalC = getC().c(i);
        return intervalC.c.a().i(Integer.valueOf(i - intervalC.a));
    }

    /* JADX INFO: renamed from: e */
    public abstract MutableIntervalList getC();

    public final Object f(int i) {
        Object objI;
        IntervalList.Interval intervalC = getC().c(i);
        int i2 = i - intervalC.a;
        Function1 key = intervalC.c.getA();
        return (key == null || (objI = key.i(Integer.valueOf(i2))) == null) ? new DefaultLazyKey(i) : objI;
    }
}
