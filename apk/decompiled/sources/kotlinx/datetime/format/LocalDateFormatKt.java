package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlinx.datetime.DateTimeFormatException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class LocalDateFormatKt {
    public static final Lazy a = LazyKt.b(LocalDateFormatKt$ISO_DATE$2.g);
    public static final Lazy b = LazyKt.b(LocalDateFormatKt$ISO_DATE_BASIC$2.g);
    public static final IncompleteLocalDate c = new IncompleteLocalDate(null, null, null, null);

    public static final DateTimeFormat a() {
        return (DateTimeFormat) a.getValue();
    }

    public static final void b(Object obj, String str) {
        if (obj == null) {
            throw new DateTimeFormatException(e3.m("Can not create a ", str, " from the given input: the field ", str, " is missing"));
        }
    }
}
