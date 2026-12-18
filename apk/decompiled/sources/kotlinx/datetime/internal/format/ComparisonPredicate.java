package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/internal/format/ComparisonPredicate;", "T", "E", "Lkotlinx/datetime/internal/format/Predicate;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class ComparisonPredicate<T, E> implements Predicate<T> {
    public final Object a;
    public final OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1 b;

    public ComparisonPredicate(Object obj, OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1 optionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1) {
        this.a = obj;
        this.b = optionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1;
    }

    @Override // kotlinx.datetime.internal.format.Predicate
    public final boolean test(Object obj) {
        return Intrinsics.a(this.b.i(obj), this.a);
    }
}
