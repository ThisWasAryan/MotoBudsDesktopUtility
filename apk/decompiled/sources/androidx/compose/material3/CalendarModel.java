package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b!\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/CalendarModel;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class CalendarModel {
    public final LinkedHashMap a = new LinkedHashMap();

    public abstract String a(long j, String str, Locale locale);

    public abstract CalendarDate b(long j);

    public abstract DateInputFormat c(Locale locale);

    /* JADX INFO: renamed from: d */
    public abstract int getB();

    public abstract CalendarMonth e(int i, int i2);

    public abstract CalendarMonth f(long j);

    public abstract CalendarMonth g(CalendarDate calendarDate);

    public abstract CalendarDate h();

    public abstract List i();

    public abstract CalendarDate j(String str, String str2);

    public abstract CalendarMonth k(CalendarMonth calendarMonth, int i);
}
