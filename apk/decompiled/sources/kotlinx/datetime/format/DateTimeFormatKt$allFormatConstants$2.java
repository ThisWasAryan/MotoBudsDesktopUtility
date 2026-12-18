package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.internal.format.CachedFormatStructure;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", "", "Lkotlinx/datetime/internal/format/CachedFormatStructure;", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class DateTimeFormatKt$allFormatConstants$2 extends Lambda implements Function0<List<? extends Pair<? extends String, ? extends CachedFormatStructure<?>>>> {
    public static final DateTimeFormatKt$allFormatConstants$2 g = new DateTimeFormatKt$allFormatConstants$2(0);

    public static final CachedFormatStructure b(DateTimeFormat dateTimeFormat) {
        dateTimeFormat.getClass();
        return ((AbstractDateTimeFormat) dateTimeFormat).getA();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Pair pair = new Pair("dateTimeComponents(DateTimeComponents.Formats.RFC_1123)", b(DateTimeComponents.Formats.b));
        Pair pair2 = new Pair("dateTimeComponents(DateTimeComponents.Formats.ISO_DATE_TIME_OFFSET)", b(DateTimeComponents.Formats.a));
        Pair pair3 = new Pair("date(LocalDateTime.Formats.ISO)", b(LocalDateTime.Formats.a));
        DateTimeFormat dateTimeFormat = LocalDate.Formats.a;
        return CollectionsKt.H(pair, pair2, pair3, new Pair("date(LocalDate.Formats.ISO)", b(LocalDateFormatKt.a())), new Pair("date(LocalDate.Formats.ISO_BASIC)", b(LocalDate.Formats.a)), new Pair("time(LocalTime.Formats.ISO)", b((LocalTimeFormat) LocalTimeFormatKt.a.getValue())), new Pair("offset(UtcOffset.Formats.ISO)", b((UtcOffsetFormat) UtcOffsetFormatKt.a.getValue())), new Pair("offset(UtcOffset.Formats.ISO_BASIC)", b((UtcOffsetFormat) UtcOffsetFormatKt.b.getValue())), new Pair("offset(UtcOffset.Formats.FOUR_DIGITS)", b((UtcOffsetFormat) UtcOffsetFormatKt.c.getValue())));
    }
}
