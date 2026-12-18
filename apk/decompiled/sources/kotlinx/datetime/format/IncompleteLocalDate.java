package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import java.time.DayOfWeek;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.DayOfWeekKt;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.internal.format.parser.Copyable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/format/IncompleteLocalDate;", "Lkotlinx/datetime/format/DateFieldContainer;", "Lkotlinx/datetime/internal/format/parser/Copyable;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class IncompleteLocalDate implements DateFieldContainer, Copyable<IncompleteLocalDate> {
    public Integer a;
    public Integer b;
    public Integer c;
    public Integer d;

    public IncompleteLocalDate(Integer num, Integer num2, Integer num3, Integer num4) {
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.d = num4;
    }

    @Override // kotlinx.datetime.internal.format.parser.Copyable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final IncompleteLocalDate copy() {
        return new IncompleteLocalDate(this.a, this.b, this.c, this.d);
    }

    public final LocalDate b() {
        Integer num = this.a;
        LocalDateFormatKt.b(num, "year");
        int iIntValue = num.intValue();
        Integer num2 = this.b;
        LocalDateFormatKt.b(num2, "monthNumber");
        int iIntValue2 = num2.intValue();
        Integer num3 = this.c;
        LocalDateFormatKt.b(num3, "dayOfMonth");
        LocalDate localDate = new LocalDate(iIntValue, iIntValue2, num3.intValue());
        Integer num4 = this.d;
        if (num4 != null) {
            int iIntValue3 = num4.intValue();
            java.time.LocalDate localDate2 = localDate.f;
            DayOfWeek dayOfWeek = localDate2.getDayOfWeek();
            dayOfWeek.getClass();
            if (iIntValue3 != dayOfWeek.ordinal() + 1) {
                StringBuilder sb = new StringBuilder("Can not create a LocalDate from the given input: the day of week is ");
                if (1 > iIntValue3 || iIntValue3 >= 8) {
                    j.v(wa.e(iIntValue3, "Expected ISO day-of-week number in 1..7, got "));
                    return null;
                }
                sb.append((DayOfWeek) DayOfWeekKt.EntriesMappings.a.get(iIntValue3 - 1));
                sb.append(" but the date is ");
                sb.append(localDate);
                sb.append(", which is a ");
                DayOfWeek dayOfWeek2 = localDate2.getDayOfWeek();
                dayOfWeek2.getClass();
                sb.append(dayOfWeek2);
                throw new DateTimeFormatException(sb.toString());
            }
        }
        return localDate;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void e(Integer num) {
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof IncompleteLocalDate)) {
            return false;
        }
        IncompleteLocalDate incompleteLocalDate = (IncompleteLocalDate) obj;
        return Intrinsics.a(this.a, incompleteLocalDate.a) && Intrinsics.a(this.b, incompleteLocalDate.b) && Intrinsics.a(this.c, incompleteLocalDate.c) && Intrinsics.a(this.d, incompleteLocalDate.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.b;
        int iHashCode2 = ((num2 != null ? num2.hashCode() : 0) * 31) + iHashCode;
        Integer num3 = this.c;
        int iHashCode3 = ((num3 != null ? num3.hashCode() : 0) * 31) + iHashCode2;
        Integer num4 = this.d;
        return ((num4 != null ? num4.hashCode() : 0) * 31) + iHashCode3;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Integer getA() {
        return this.a;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void j(Integer num) {
        this.c = num;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    /* JADX INFO: renamed from: m, reason: from getter */
    public final Integer getD() {
        return this.d;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void n(Integer num) {
        this.a = num;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    /* JADX INFO: renamed from: p, reason: from getter */
    public final Integer getC() {
        return this.c;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    /* JADX INFO: renamed from: q, reason: from getter */
    public final Integer getB() {
        return this.b;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void s(Integer num) {
        this.d = num;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Object obj = this.a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append('-');
        Object obj2 = this.b;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append('-');
        Object obj3 = this.c;
        if (obj3 == null) {
            obj3 = "??";
        }
        sb.append(obj3);
        sb.append(" (day of week is ");
        Integer num = this.d;
        sb.append(num != null ? num : "??");
        sb.append(')');
        return sb.toString();
    }
}
