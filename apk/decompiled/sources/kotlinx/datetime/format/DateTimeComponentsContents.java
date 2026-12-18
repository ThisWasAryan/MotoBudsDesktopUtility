package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.DecimalFraction;
import kotlinx.datetime.internal.format.parser.Copyable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\b\u0012\u0004\u0012\u00020\u00000\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/datetime/format/DateTimeComponentsContents;", "Lkotlinx/datetime/format/DateFieldContainer;", "Lkotlinx/datetime/format/TimeFieldContainer;", "Lkotlinx/datetime/format/UtcOffsetFieldContainer;", "Lkotlinx/datetime/format/DateTimeFieldContainer;", "Lkotlinx/datetime/internal/format/parser/Copyable;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class DateTimeComponentsContents implements DateFieldContainer, TimeFieldContainer, UtcOffsetFieldContainer, DateTimeFieldContainer, Copyable<DateTimeComponentsContents> {
    public final IncompleteLocalDate a;
    public final IncompleteLocalTime b;
    public final IncompleteUtcOffset c;
    public String d;

    public DateTimeComponentsContents(IncompleteLocalDate incompleteLocalDate, IncompleteLocalTime incompleteLocalTime, IncompleteUtcOffset incompleteUtcOffset, String str) {
        this.a = incompleteLocalDate;
        this.b = incompleteLocalTime;
        this.c = incompleteUtcOffset;
        this.d = str;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final void A(Integer num) {
        this.c.d = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void a(AmPmMarker amPmMarker) {
        this.b.c = amPmMarker;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    /* JADX INFO: renamed from: b */
    public final AmPmMarker getC() {
        return this.b.c;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    /* JADX INFO: renamed from: c */
    public final Integer getB() {
        return this.c.b;
    }

    @Override // kotlinx.datetime.internal.format.parser.Copyable
    public final Object copy() {
        IncompleteLocalDate incompleteLocalDateCopy = this.a.copy();
        IncompleteLocalTime incompleteLocalTimeCopy = this.b.copy();
        IncompleteUtcOffset incompleteUtcOffset = this.c;
        return new DateTimeComponentsContents(incompleteLocalDateCopy, incompleteLocalTimeCopy, new IncompleteUtcOffset(incompleteUtcOffset.a, incompleteUtcOffset.b, incompleteUtcOffset.c, incompleteUtcOffset.d), this.d);
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void d(Integer num) {
        this.b.b = num;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void e(Integer num) {
        this.a.b = num;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DateTimeComponentsContents)) {
            return false;
        }
        DateTimeComponentsContents dateTimeComponentsContents = (DateTimeComponentsContents) obj;
        return dateTimeComponentsContents.a.equals(this.a) && dateTimeComponentsContents.b.equals(this.b) && dateTimeComponentsContents.c.equals(this.c) && Intrinsics.a(dateTimeComponentsContents.d, this.d);
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    /* JADX INFO: renamed from: f */
    public final Integer getD() {
        return this.c.d;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    /* JADX INFO: renamed from: g */
    public final Integer getD() {
        return this.b.d;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void h(Integer num) {
        this.b.d = num;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ this.b.hashCode()) ^ this.c.hashCode();
        String str = this.d;
        return (str != null ? str.hashCode() : 0) ^ iHashCode;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    /* JADX INFO: renamed from: i */
    public final Integer getA() {
        return this.a.a;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    /* JADX INFO: renamed from: isNegative */
    public final Boolean getA() {
        return this.c.a;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void j(Integer num) {
        this.a.c = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final DecimalFraction k() {
        return this.b.k();
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    /* JADX INFO: renamed from: l */
    public final Integer getB() {
        return this.b.b;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    /* JADX INFO: renamed from: m */
    public final Integer getD() {
        return this.a.d;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void n(Integer num) {
        this.a.a = num;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    /* JADX INFO: renamed from: o */
    public final Integer getC() {
        return this.c.c;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    /* JADX INFO: renamed from: p */
    public final Integer getC() {
        return this.a.c;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    /* JADX INFO: renamed from: q */
    public final Integer getB() {
        return this.a.b;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void r(Integer num) {
        this.b.a = num;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void s(Integer num) {
        this.a.d = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    /* JADX INFO: renamed from: t */
    public final Integer getA() {
        return this.b.a;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final void u(Boolean bool) {
        this.c.a = bool;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void v(DecimalFraction decimalFraction) {
        this.b.v(decimalFraction);
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    /* JADX INFO: renamed from: w */
    public final Integer getE() {
        return this.b.e;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final void x(Integer num) {
        this.c.c = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void y(Integer num) {
        this.b.e = num;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final void z(Integer num) {
        this.c.b = num;
    }
}
