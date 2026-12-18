package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.StructuralEqualityPolicy;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b!\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/BaseDatePickerStateImpl;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class BaseDatePickerStateImpl {
    public final IntRange a;
    public final CalendarModelImpl b;
    public final ParcelableSnapshotMutableState c;

    public BaseDatePickerStateImpl(Long l, IntRange intRange) {
        CalendarMonth calendarMonthG;
        this.a = intRange;
        CalendarModelImpl calendarModelImpl = new CalendarModelImpl(null);
        this.b = calendarModelImpl;
        if (l != null) {
            calendarMonthG = calendarModelImpl.f(l.longValue());
            int i = calendarMonthG.a;
            if (!intRange.g(i)) {
                j.f(i, "The initial display month's year (", intRange);
                throw null;
            }
        } else {
            calendarMonthG = calendarModelImpl.g(calendarModelImpl.h());
        }
        this.c = SnapshotStateKt.e(calendarMonthG, StructuralEqualityPolicy.a);
    }

    public final long a() {
        return ((CalendarMonth) this.c.getF()).e;
    }
}
