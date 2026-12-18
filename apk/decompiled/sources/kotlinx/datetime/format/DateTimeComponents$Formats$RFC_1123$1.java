package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class DateTimeComponents$Formats$RFC_1123$1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
    public static final DateTimeComponents$Formats$RFC_1123$1 g = new DateTimeComponents$Formats$RFC_1123$1(1);

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final AnonymousClass1 g = new AnonymousClass1(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            ((DateTimeFormatBuilder.WithDateTimeComponents) obj).getClass();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass2 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final AnonymousClass2 g = new AnonymousClass2(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents = (DateTimeFormatBuilder.WithDateTimeComponents) obj;
            withDateTimeComponents.getClass();
            withDateTimeComponents.o(DayOfWeekNames.b);
            withDateTimeComponents.c(", ");
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass3 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final AnonymousClass3 g = new AnonymousClass3(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents = (DateTimeFormatBuilder.WithDateTimeComponents) obj;
            withDateTimeComponents.getClass();
            DateTimeFormatBuilderKt.b(withDateTimeComponents, ':');
            DateTimeFormatBuilder.WithTime.DefaultImpls.c(withDateTimeComponents);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass4 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final AnonymousClass4 g = new AnonymousClass4(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents = (DateTimeFormatBuilder.WithDateTimeComponents) obj;
            withDateTimeComponents.getClass();
            withDateTimeComponents.c("UT");
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass5 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final AnonymousClass5 g = new AnonymousClass5(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents = (DateTimeFormatBuilder.WithDateTimeComponents) obj;
            withDateTimeComponents.getClass();
            withDateTimeComponents.c("Z");
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass6 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final AnonymousClass6 g = new AnonymousClass6(1);

        /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
            public static final AnonymousClass1 g = new AnonymousClass1(1);

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents = (DateTimeFormatBuilder.WithDateTimeComponents) obj;
                withDateTimeComponents.getClass();
                withDateTimeComponents.m((UtcOffsetFormat) UtcOffsetFormatKt.c.getValue());
                return Unit.a;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents = (DateTimeFormatBuilder.WithDateTimeComponents) obj;
            withDateTimeComponents.getClass();
            DateTimeFormatBuilderKt.c(withDateTimeComponents, "GMT", AnonymousClass1.g);
            return Unit.a;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents = (DateTimeFormatBuilder.WithDateTimeComponents) obj;
        withDateTimeComponents.getClass();
        DateTimeFormatBuilderKt.a(withDateTimeComponents, new Function1[]{AnonymousClass1.g}, AnonymousClass2.g);
        withDateTimeComponents.p(Padding.f);
        DateTimeFormatBuilderKt.b(withDateTimeComponents, ' ');
        withDateTimeComponents.t(MonthNames.b);
        DateTimeFormatBuilderKt.b(withDateTimeComponents, ' ');
        DateTimeFormatBuilder.WithDate.DefaultImpls.a(withDateTimeComponents);
        DateTimeFormatBuilderKt.b(withDateTimeComponents, ' ');
        DateTimeFormatBuilder.WithTime.DefaultImpls.a(withDateTimeComponents);
        DateTimeFormatBuilderKt.b(withDateTimeComponents, ':');
        DateTimeFormatBuilder.WithTime.DefaultImpls.b(withDateTimeComponents);
        DateTimeFormatBuilderKt.c(withDateTimeComponents, "", AnonymousClass3.g);
        withDateTimeComponents.c(" ");
        DateTimeFormatBuilderKt.a(withDateTimeComponents, new Function1[]{AnonymousClass4.g, AnonymousClass5.g}, AnonymousClass6.g);
        return Unit.a;
    }
}
