package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/DatePickerFormatterImpl;", "Landroidx/compose/material3/DatePickerFormatter;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DatePickerFormatterImpl implements DatePickerFormatter {
    @Override // androidx.compose.material3.DatePickerFormatter
    public final String a(Long l, Locale locale, boolean z) {
        if (l == null) {
            return null;
        }
        return CalendarModel_androidKt.a(l.longValue(), z ? "yMMMMEEEEd" : "yMMMd", locale, null);
    }

    @Override // androidx.compose.material3.DatePickerFormatter
    public final String b(Long l, Locale locale) {
        return CalendarModel_androidKt.a(l.longValue(), "yMMMM", locale, null);
    }

    public final boolean equals(Object obj) {
        return obj instanceof DatePickerFormatterImpl;
    }

    public final int hashCode() {
        return 436998964;
    }
}
