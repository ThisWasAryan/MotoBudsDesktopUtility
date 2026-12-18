package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.internal.format.AppendableFormatStructure;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDate;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class LocalDateFormatKt$ISO_DATE$2 extends Lambda implements Function0<DateTimeFormat<LocalDate>> {
    public static final LocalDateFormatKt$ISO_DATE$2 g = new LocalDateFormatKt$ISO_DATE$2(0);

    /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDate, Unit> {
        public static final AnonymousClass1 g = new AnonymousClass1(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            DateTimeFormatBuilder.WithDate withDate = (DateTimeFormatBuilder.WithDate) obj;
            withDate.getClass();
            DateTimeFormatBuilder.WithDate.DefaultImpls.a(withDate);
            DateTimeFormatBuilderKt.b(withDate, '-');
            Padding padding = Padding.f;
            withDate.h();
            DateTimeFormatBuilderKt.b(withDate, '-');
            withDate.p(Padding.g);
            return Unit.a;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LocalDateFormat.Builder builder = new LocalDateFormat.Builder(new AppendableFormatStructure());
        AnonymousClass1.g.i(builder);
        return new LocalDateFormat(AbstractDateTimeFormatBuilder.DefaultImpls.c(builder));
    }
}
