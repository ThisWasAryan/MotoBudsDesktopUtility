package kotlinx.datetime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.time.ComparableTimeMark;
import kotlin.time.Duration;
import kotlin.time.ExperimentalTime;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/InstantTimeMark;", "Lkotlin/time/ComparableTimeMark;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@ExperimentalTime
final class InstantTimeMark implements ComparableTimeMark {
    @Override // java.lang.Comparable
    public final int compareTo(ComparableTimeMark comparableTimeMark) {
        return ComparableTimeMark.DefaultImpls.a(this, comparableTimeMark);
    }

    public final boolean equals(Object obj) {
        return obj instanceof InstantTimeMark;
    }

    public final int hashCode() {
        throw null;
    }

    @Override // kotlin.time.ComparableTimeMark
    public final long l0(ComparableTimeMark comparableTimeMark) {
        comparableTimeMark.getClass();
        if (comparableTimeMark instanceof InstantTimeMark) {
            Duration.Companion companion = Duration.g;
            return 0L;
        }
        j.p("Subtracting or comparing time marks from different time sources is not possible: ", this, " and ", comparableTimeMark);
        return 0L;
    }

    public final String toString() {
        return "InstantTimeMark(null, null)";
    }
}
