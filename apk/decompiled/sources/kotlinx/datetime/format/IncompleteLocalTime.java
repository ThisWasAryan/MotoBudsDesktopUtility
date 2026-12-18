package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.internal.DecimalFraction;
import kotlinx.datetime.internal.format.parser.Copyable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/format/IncompleteLocalTime;", "Lkotlinx/datetime/format/TimeFieldContainer;", "Lkotlinx/datetime/internal/format/parser/Copyable;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class IncompleteLocalTime implements TimeFieldContainer, Copyable<IncompleteLocalTime> {
    public Integer a;
    public Integer b;
    public AmPmMarker c;
    public Integer d;
    public Integer e;
    public Integer f;

    public IncompleteLocalTime(Integer num, Integer num2, AmPmMarker amPmMarker, Integer num3, Integer num4, Integer num5) {
        this.a = num;
        this.b = num2;
        this.c = amPmMarker;
        this.d = num3;
        this.e = num4;
        this.f = num5;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void a(AmPmMarker amPmMarker) {
        this.c = amPmMarker;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    /* JADX INFO: renamed from: b, reason: from getter */
    public final AmPmMarker getC() {
        return this.c;
    }

    @Override // kotlinx.datetime.internal.format.parser.Copyable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final IncompleteLocalTime copy() {
        return new IncompleteLocalTime(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void d(Integer num) {
        this.b = num;
    }

    public final LocalTime e() {
        int iIntValue;
        int iIntValue2;
        Integer num = this.a;
        Integer num2 = this.b;
        Integer numValueOf = null;
        if (num != null) {
            iIntValue = num.intValue();
            if (num2 != null && ((iIntValue + 11) % 12) + 1 != (iIntValue2 = num2.intValue())) {
                j.v(e3.e(iIntValue, iIntValue2, "Inconsistent hour and hour-of-am-pm: hour is ", ", but hour-of-am-pm is "));
                return null;
            }
            AmPmMarker amPmMarker = this.c;
            if (amPmMarker != null) {
                if ((amPmMarker == AmPmMarker.f) != (iIntValue >= 12)) {
                    throw new IllegalArgumentException(("Inconsistent hour and the AM/PM marker: hour is " + iIntValue + ", but the AM/PM marker is " + amPmMarker).toString());
                }
            }
        } else {
            if (num2 != null) {
                int iIntValue3 = num2.intValue();
                AmPmMarker amPmMarker2 = this.c;
                if (amPmMarker2 != null) {
                    if (iIntValue3 == 12) {
                        iIntValue3 = 0;
                    }
                    numValueOf = Integer.valueOf(iIntValue3 + (amPmMarker2 != AmPmMarker.f ? 0 : 12));
                }
            }
            if (numValueOf == null) {
                throw new DateTimeFormatException("Incomplete time: missing hour");
            }
            iIntValue = numValueOf.intValue();
        }
        Integer num3 = this.d;
        LocalDateFormatKt.b(num3, "minute");
        int iIntValue4 = num3.intValue();
        Integer num4 = this.e;
        int iIntValue5 = num4 != null ? num4.intValue() : 0;
        Integer num5 = this.f;
        return new LocalTime(iIntValue, iIntValue4, iIntValue5, num5 != null ? num5.intValue() : 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof IncompleteLocalTime)) {
            return false;
        }
        IncompleteLocalTime incompleteLocalTime = (IncompleteLocalTime) obj;
        return Intrinsics.a(this.a, incompleteLocalTime.a) && Intrinsics.a(this.b, incompleteLocalTime.b) && this.c == incompleteLocalTime.c && Intrinsics.a(this.d, incompleteLocalTime.d) && Intrinsics.a(this.e, incompleteLocalTime.e) && Intrinsics.a(this.f, incompleteLocalTime.f);
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getD() {
        return this.d;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void h(Integer num) {
        this.d = num;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.b;
        int iIntValue2 = ((num2 != null ? num2.intValue() : 0) * 31) + iIntValue;
        AmPmMarker amPmMarker = this.c;
        int iHashCode = ((amPmMarker != null ? amPmMarker.hashCode() : 0) * 31) + iIntValue2;
        Integer num3 = this.d;
        int iIntValue3 = ((num3 != null ? num3.intValue() : 0) * 31) + iHashCode;
        Integer num4 = this.e;
        int iIntValue4 = ((num4 != null ? num4.intValue() : 0) * 31) + iIntValue3;
        Integer num5 = this.f;
        return iIntValue4 + (num5 != null ? num5.intValue() : 0);
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final DecimalFraction k() {
        Integer num = this.f;
        if (num != null) {
            return new DecimalFraction(num.intValue(), 9);
        }
        return null;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    /* JADX INFO: renamed from: l, reason: from getter */
    public final Integer getB() {
        return this.b;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void r(Integer num) {
        this.a = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    /* JADX INFO: renamed from: t, reason: from getter */
    public final Integer getA() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    public final String toString() {
        String strF;
        StringBuilder sb = new StringBuilder();
        Object obj = this.a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(':');
        Object obj2 = this.d;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(':');
        Integer num = this.e;
        sb.append(num != null ? num : "??");
        sb.append('.');
        Integer num2 = this.f;
        if (num2 != null) {
            String strValueOf = String.valueOf(num2.intValue());
            strF = StringsKt.F(9 - strValueOf.length(), strValueOf);
            if (strF == null) {
                strF = "???";
            }
        } else {
            strF = "???";
        }
        sb.append(strF);
        return sb.toString();
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void v(DecimalFraction decimalFraction) {
        this.f = decimalFraction != null ? Integer.valueOf(decimalFraction.a(9)) : null;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    /* JADX INFO: renamed from: w, reason: from getter */
    public final Integer getE() {
        return this.e;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void y(Integer num) {
        this.e = num;
    }

    public /* synthetic */ IncompleteLocalTime() {
        this(null, null, null, null, null, null);
    }
}
