package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.datetime.internal.format.AppendableFormatStructure;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlinx/datetime/format/LocalDateTimeFormat;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class LocalDateTimeFormatKt$ISO_DATETIME$2 extends Lambda implements Function0<LocalDateTimeFormat> {
    public static final LocalDateTimeFormatKt$ISO_DATETIME$2 g = new LocalDateTimeFormatKt$ISO_DATETIME$2(0);

    /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTime, Unit> {
        public static final AnonymousClass1 g = new AnonymousClass1(1);

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        final class C01471 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTime, Unit> {
            public static final C01471 g = new C01471(1);

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                DateTimeFormatBuilder.WithDateTime withDateTime = (DateTimeFormatBuilder.WithDateTime) obj;
                withDateTime.getClass();
                DateTimeFormatBuilderKt.b(withDateTime, 't');
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        final class AnonymousClass2 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTime, Unit> {
            public static final AnonymousClass2 g = new AnonymousClass2(1);

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                DateTimeFormatBuilder.WithDateTime withDateTime = (DateTimeFormatBuilder.WithDateTime) obj;
                withDateTime.getClass();
                DateTimeFormatBuilderKt.b(withDateTime, 'T');
                return Unit.a;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            DateTimeFormatBuilder.WithDateTime withDateTime = (DateTimeFormatBuilder.WithDateTime) obj;
            withDateTime.getClass();
            withDateTime.s(LocalDateFormatKt.a());
            DateTimeFormatBuilderKt.a(withDateTime, new Function1[]{C01471.g}, AnonymousClass2.g);
            withDateTime.d((LocalTimeFormat) LocalTimeFormatKt.a.getValue());
            return Unit.a;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LocalDateTimeFormat.Builder builder = new LocalDateTimeFormat.Builder(new AppendableFormatStructure());
        AnonymousClass1.g.i(builder);
        return new LocalDateTimeFormat(AbstractDateTimeFormatBuilder.DefaultImpls.c(builder));
    }
}
