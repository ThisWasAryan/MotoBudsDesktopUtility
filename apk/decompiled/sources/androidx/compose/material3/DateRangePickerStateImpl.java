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
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/material3/DateRangePickerStateImpl;", "Landroidx/compose/material3/BaseDatePickerStateImpl;", "Landroidx/compose/material3/DateRangePickerState;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DateRangePickerStateImpl extends BaseDatePickerStateImpl implements DateRangePickerState {
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;
    public final ParcelableSnapshotMutableState f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/DateRangePickerStateImpl$Companion;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public DateRangePickerStateImpl(Long l, Long l2, Long l3, IntRange intRange, int i) {
        super(l3, intRange);
        ParcelableSnapshotMutableState parcelableSnapshotMutableStateE = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
        this.d = parcelableSnapshotMutableStateE;
        ParcelableSnapshotMutableState parcelableSnapshotMutableStateE2 = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
        this.e = parcelableSnapshotMutableStateE2;
        CalendarModelImpl calendarModelImpl = this.b;
        CalendarDate calendarDateB = l != null ? calendarModelImpl.b(l.longValue()) : null;
        CalendarDate calendarDateB2 = l2 != null ? calendarModelImpl.b(l2.longValue()) : null;
        if (calendarDateB != null) {
            int i2 = calendarDateB.f;
            if (!intRange.g(i2)) {
                j.f(i2, "The provided start date year (", intRange);
                throw null;
            }
        }
        if (calendarDateB2 != null) {
            int i3 = calendarDateB2.f;
            if (!intRange.g(i3)) {
                j.f(i3, "The provided end date year (", intRange);
                throw null;
            }
        }
        if (calendarDateB2 != null) {
            if (calendarDateB == null) {
                j.x("An end date was provided without a start date.");
                throw null;
            }
            if (calendarDateB.i > calendarDateB2.i) {
                j.x("The provided end date appears before the start date.");
                throw null;
            }
        }
        parcelableSnapshotMutableStateE.setValue(calendarDateB);
        parcelableSnapshotMutableStateE2.setValue(calendarDateB2);
        this.f = SnapshotStateKt.e(new DisplayMode(i), StructuralEqualityPolicy.a);
    }
}
