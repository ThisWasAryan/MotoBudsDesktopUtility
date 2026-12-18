package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class LocalDateTimeFormatKt {
    public static final Lazy a = LazyKt.b(LocalDateTimeFormatKt$ISO_DATETIME$2.g);
    public static final IncompleteLocalDateTime b = new IncompleteLocalDateTime(new IncompleteLocalDate(null, null, null, null), new IncompleteLocalTime());
}
