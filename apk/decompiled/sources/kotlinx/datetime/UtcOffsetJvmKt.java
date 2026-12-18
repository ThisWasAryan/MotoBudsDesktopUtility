package kotlinx.datetime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.qd;
import java.time.DateTimeException;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UtcOffsetJvmKt {
    public static final Lazy a = LazyKt.b(UtcOffsetJvmKt$isoFormat$2.g);
    public static final Lazy b = LazyKt.b(UtcOffsetJvmKt$isoBasicFormat$2.g);
    public static final Lazy c = LazyKt.b(UtcOffsetJvmKt$fourDigitsFormat$2.g);

    public static final UtcOffset a(String str, DateTimeFormatter dateTimeFormatter) {
        try {
            return new UtcOffset((ZoneOffset) dateTimeFormatter.parse(str, new qd()));
        } catch (DateTimeException e) {
            throw new DateTimeFormatException(e);
        }
    }
}
