package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.UtcOffset;
import kotlinx.datetime.internal.format.AppendableFormatStructure;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/format/DateTimeComponents;", "", "Companion", "Formats", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DateTimeComponents {
    public static final Companion b;
    public static final /* synthetic */ KProperty[] c;
    public final DateTimeComponentsContents a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/format/DateTimeComponents$Companion;", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/format/DateTimeComponents$Formats;", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Formats {
        public static final DateTimeComponentsFormat a;
        public static final DateTimeComponentsFormat b;

        static {
            DateTimeComponents.b.getClass();
            DateTimeComponentsFormat.Builder builder = new DateTimeComponentsFormat.Builder(new AppendableFormatStructure());
            DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1.g.i(builder);
            a = new DateTimeComponentsFormat(AbstractDateTimeFormatBuilder.DefaultImpls.c(builder));
            DateTimeComponentsFormat.Builder builder2 = new DateTimeComponentsFormat.Builder(new AppendableFormatStructure());
            DateTimeComponents$Formats$RFC_1123$1.g.i(builder2);
            b = new DateTimeComponentsFormat(AbstractDateTimeFormatBuilder.DefaultImpls.c(builder2));
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DateTimeComponents.class, "monthNumber", "getMonthNumber()Ljava/lang/Integer;", 0);
        Reflection.a.getClass();
        c = new KProperty[]{mutablePropertyReference1Impl, new MutablePropertyReference1Impl(DateTimeComponents.class, "dayOfMonth", "getDayOfMonth()Ljava/lang/Integer;", 0), new MutablePropertyReference1Impl(DateTimeComponents.class, "hour", "getHour()Ljava/lang/Integer;", 0), new MutablePropertyReference1Impl(DateTimeComponents.class, "hourOfAmPm", "getHourOfAmPm()Ljava/lang/Integer;", 0), new MutablePropertyReference1Impl(DateTimeComponents.class, "minute", "getMinute()Ljava/lang/Integer;", 0), new MutablePropertyReference1Impl(DateTimeComponents.class, "second", "getSecond()Ljava/lang/Integer;", 0), new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetHours", "getOffsetHours()Ljava/lang/Integer;", 0), new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetMinutesOfHour", "getOffsetMinutesOfHour()Ljava/lang/Integer;", 0), new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetSecondsOfMinute", "getOffsetSecondsOfMinute()Ljava/lang/Integer;", 0)};
        b = new Companion();
    }

    public DateTimeComponents(DateTimeComponentsContents dateTimeComponentsContents) {
        dateTimeComponentsContents.getClass();
        this.a = dateTimeComponentsContents;
    }

    public final Instant a() {
        int i;
        DateTimeComponentsContents dateTimeComponentsContents = this.a;
        UtcOffset utcOffsetA = dateTimeComponentsContents.c.a();
        IncompleteLocalTime incompleteLocalTime = dateTimeComponentsContents.b;
        LocalTime localTimeE = incompleteLocalTime.e();
        IncompleteLocalDate incompleteLocalDateCopy = dateTimeComponentsContents.a.copy();
        Integer num = incompleteLocalDateCopy.a;
        LocalDateFormatKt.b(num, "year");
        incompleteLocalDateCopy.a = Integer.valueOf(num.intValue() % 10000);
        try {
            Integer num2 = dateTimeComponentsContents.a.a;
            num2.getClass();
            long jMultiplyExact = Math.multiplyExact(num2.intValue() / 10000, 315569520000L);
            long epochDay = incompleteLocalDateCopy.b().f.toEpochDay();
            if (epochDay > 2147483647L) {
                i = Integer.MAX_VALUE;
            } else {
                i = epochDay < -2147483648L ? Integer.MIN_VALUE : (int) epochDay;
            }
            long jAddExact = Math.addExact(jMultiplyExact, ((((long) i) * 86400) + ((long) localTimeE.f.toSecondOfDay())) - ((long) utcOffsetA.a.getTotalSeconds()));
            Instant.INSTANCE.getClass();
            if (jAddExact < Instant.g.f.getEpochSecond() || jAddExact > Instant.h.f.getEpochSecond()) {
                throw new DateTimeFormatException("The parsed date is outside the range representable by Instant");
            }
            Integer num3 = incompleteLocalTime.f;
            return Instant.Companion.a(jAddExact, num3 != null ? num3.intValue() : 0);
        } catch (ArithmeticException e) {
            throw new DateTimeFormatException("The parsed date is outside the range representable by Instant", e);
        }
    }
}
