package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.saveable.SaverScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "", "Landroidx/compose/runtime/saveable/SaverScope;", "it", "Landroidx/compose/material3/DateRangePickerStateImpl;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DateRangePickerStateImpl$Companion$Saver$1 extends Lambda implements Function2<SaverScope, DateRangePickerStateImpl, List<? extends Object>> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DateRangePickerStateImpl dateRangePickerStateImpl = (DateRangePickerStateImpl) obj2;
        CalendarDate calendarDate = (CalendarDate) dateRangePickerStateImpl.d.getF();
        Long lValueOf = calendarDate != null ? Long.valueOf(calendarDate.i) : null;
        CalendarDate calendarDate2 = (CalendarDate) dateRangePickerStateImpl.e.getF();
        Long lValueOf2 = calendarDate2 != null ? Long.valueOf(calendarDate2.i) : null;
        Long lValueOf3 = Long.valueOf(dateRangePickerStateImpl.a());
        IntRange intRange = dateRangePickerStateImpl.a;
        return CollectionsKt.H(lValueOf, lValueOf2, lValueOf3, Integer.valueOf(intRange.f), Integer.valueOf(intRange.g), Integer.valueOf(((DisplayMode) dateRangePickerStateImpl.f.getF()).a));
    }
}
