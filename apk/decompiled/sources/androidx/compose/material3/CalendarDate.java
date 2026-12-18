package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/CalendarDate;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class CalendarDate implements Comparable<CalendarDate> {
    public final int f;
    public final int g;
    public final int h;
    public final long i;

    public CalendarDate(int i, int i2, int i3, long j) {
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(CalendarDate calendarDate) {
        return Intrinsics.c(this.i, calendarDate.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarDate)) {
            return false;
        }
        CalendarDate calendarDate = (CalendarDate) obj;
        return this.f == calendarDate.f && this.g == calendarDate.g && this.h == calendarDate.h && this.i == calendarDate.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + l.a(this.h, l.a(this.g, Integer.hashCode(this.f) * 31, 31), 31);
    }

    public final String toString() {
        return "CalendarDate(year=" + this.f + ", month=" + this.g + ", dayOfMonth=" + this.h + ", utcTimeMillis=" + this.i + ')';
    }
}
