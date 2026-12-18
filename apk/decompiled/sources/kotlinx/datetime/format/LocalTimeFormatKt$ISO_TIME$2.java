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
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlinx/datetime/format/LocalTimeFormat;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class LocalTimeFormatKt$ISO_TIME$2 extends Lambda implements Function0<LocalTimeFormat> {
    public static final LocalTimeFormatKt$ISO_TIME$2 g = new LocalTimeFormatKt$ISO_TIME$2(0);

    /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
        public static final AnonymousClass1 g = new AnonymousClass1(1);

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        final class C01481 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
            public static final C01481 g = new C01481(1);

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                ((DateTimeFormatBuilder.WithTime) obj).getClass();
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        final class AnonymousClass2 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
            public static final AnonymousClass2 g = new AnonymousClass2(1);

            /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
            final class C01491 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
                public static final C01491 g = new C01491(1);

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    DateTimeFormatBuilder.WithTime withTime = (DateTimeFormatBuilder.WithTime) obj;
                    withTime.getClass();
                    DateTimeFormatBuilderKt.b(withTime, '.');
                    withTime.l(1, 9);
                    return Unit.a;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                DateTimeFormatBuilder.WithTime withTime = (DateTimeFormatBuilder.WithTime) obj;
                withTime.getClass();
                DateTimeFormatBuilderKt.b(withTime, ':');
                DateTimeFormatBuilder.WithTime.DefaultImpls.c(withTime);
                DateTimeFormatBuilderKt.c(withTime, "", C01491.g);
                return Unit.a;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            DateTimeFormatBuilder.WithTime withTime = (DateTimeFormatBuilder.WithTime) obj;
            withTime.getClass();
            DateTimeFormatBuilder.WithTime.DefaultImpls.a(withTime);
            DateTimeFormatBuilderKt.b(withTime, ':');
            DateTimeFormatBuilder.WithTime.DefaultImpls.b(withTime);
            DateTimeFormatBuilderKt.a(withTime, new Function1[]{C01481.g}, AnonymousClass2.g);
            return Unit.a;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LocalTimeFormat.Builder builder = new LocalTimeFormat.Builder(new AppendableFormatStructure());
        AnonymousClass1.g.i(builder);
        return new LocalTimeFormat(AbstractDateTimeFormatBuilder.DefaultImpls.c(builder));
    }
}
