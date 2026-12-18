package kotlinx.datetime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.datetime.serializers.DateTimePeriodIso8601Serializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/datetime/DateTimePeriod;", "", "Companion", "Lkotlinx/datetime/DatePeriod;", "Lkotlinx/datetime/DateTimePeriodImpl;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@Serializable(with = DateTimePeriodIso8601Serializer.class)
@SourceDebugExtension
public abstract class DateTimePeriod {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/datetime/DateTimePeriod$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/DateTimePeriod;", "serializer", "()Lkotlinx/serialization/KSerializer;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        /* JADX WARN: Code duplicated, block: B:100:0x0193  */
        /* JADX WARN: Code duplicated, block: B:102:0x0197  */
        /* JADX WARN: Code duplicated, block: B:104:0x019a  */
        /* JADX WARN: Code duplicated, block: B:106:0x019e  */
        /* JADX WARN: Code duplicated, block: B:111:0x01b1  */
        /* JADX WARN: Code duplicated, block: B:113:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:116:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:118:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:120:0x01c8  */
        /* JADX WARN: Code duplicated, block: B:123:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:125:0x01db  */
        /* JADX WARN: Code duplicated, block: B:127:0x01de  */
        /* JADX WARN: Code duplicated, block: B:130:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:132:0x01ed  */
        /* JADX WARN: Code duplicated, block: B:139:0x0200  */
        /* JADX WARN: Code duplicated, block: B:141:0x0207  */
        /* JADX WARN: Code duplicated, block: B:147:0x0217  */
        /* JADX WARN: Code duplicated, block: B:154:0x0228  */
        /* JADX WARN: Code duplicated, block: B:164:0x0242  */
        /* JADX WARN: Code duplicated, block: B:166:0x026e  */
        /* JADX WARN: Code duplicated, block: B:194:0x02ac A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:195:0x018f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:196:0x01ad A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:197:0x01bd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:198:0x01d3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:199:0x01e5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:205:0x0292 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:206:0x028c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:207:0x0286 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:219:0x0162 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x0134  */
        /* JADX WARN: Code duplicated, block: B:93:0x016f  */
        /* JADX WARN: Code duplicated, block: B:95:0x0181  */
        /* JADX WARN: Code duplicated, block: B:97:0x0184  */
        /* JADX WARN: Instruction removed from duplicated block: B:164:0x0242, please report this as an issue */
        public static DateTimePeriod a(String str) {
            int i;
            int i2;
            char cCharAt;
            int i3;
            int i4;
            int i5;
            int i6;
            long j;
            char upperCase;
            int i7;
            int i8;
            int i9;
            char cCharAt2;
            char cCharAt3;
            int i10;
            str.getClass();
            int i11 = 0;
            int i12 = 0;
            char c = 0;
            int iC = 0;
            int iC2 = 0;
            int iC3 = 0;
            int iC4 = 0;
            int i13 = 0;
            int iC5 = 0;
            int iC6 = 0;
            int iC7 = 0;
            int i14 = 1;
            while (i12 < str.length()) {
                if (c == 0) {
                    int i15 = i12 + 1;
                    if (i15 >= str.length() && (str.charAt(i12) == '+' || str.charAt(i12) == '-')) {
                        b(i12, "Unexpected end of string; 'P' designator is required");
                        throw null;
                    }
                    char cCharAt4 = str.charAt(i12);
                    if (cCharAt4 == '+' || cCharAt4 == '-') {
                        if (str.charAt(i12) == '-') {
                            i14 = -1;
                        }
                        if (str.charAt(i15) != 'P') {
                            b(i15, "Expected 'P', got '" + str.charAt(i15) + '\'');
                            throw null;
                        }
                        i12 += 2;
                    } else {
                        if (cCharAt4 != 'P') {
                            b(i12, "Expected '+', '-', 'P', got '" + str.charAt(i12) + '\'');
                            throw null;
                        }
                        i12 = i15;
                    }
                    c = 1;
                } else {
                    char cCharAt5 = str.charAt(i12);
                    if (cCharAt5 == '+' || cCharAt5 == '-') {
                        i = str.charAt(i12) == '-' ? i14 * (-1) : i14;
                        i2 = i12 + 1;
                        if (i2 >= str.length() || '0' > (cCharAt = str.charAt(i2)) || cCharAt >= ':') {
                            b(i2, "A number expected after '" + str.charAt(i2) + '\'');
                            throw null;
                        }
                        i3 = i14;
                        i4 = iC;
                        long jAddExact = 0;
                        while (true) {
                            if (i2 < str.length()) {
                                i5 = iC2;
                                break;
                            }
                            cCharAt3 = str.charAt(i2);
                            i5 = iC2;
                            if ('0' > cCharAt3) {
                                break;
                            }
                            break;
                            break;
                            i2++;
                            iC3 = i10;
                            iC2 = i5;
                        }
                        i6 = iC3;
                        j = jAddExact * ((long) i);
                        if (i2 != str.length()) {
                            b(i2, "Expected a designator after the numerical value");
                            throw null;
                        }
                        upperCase = Character.toUpperCase(str.charAt(i2));
                        i7 = i;
                        if (upperCase == 'Y') {
                            if (upperCase == 'M') {
                                if (c >= 6) {
                                    if (c < '\b') {
                                        b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    c = '\b';
                                    iC6 = c(j, i12, 'M');
                                } else {
                                    if (c < 3) {
                                        b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    c = 3;
                                    iC4 = c(j, i12, 'M');
                                }
                            } else if (upperCase == 'W') {
                                if (upperCase != 'D') {
                                    if (upperCase == 'H') {
                                        if (c < 7) {
                                        }
                                        b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    if (upperCase == 'S') {
                                        if (c < '\t') {
                                        }
                                        b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    if (upperCase != '.') {
                                        b(i2, "Expected a designator after the numerical value");
                                        throw null;
                                    }
                                    i8 = i2 + 1;
                                    if (i8 < str.length()) {
                                        b(i8, "Expected designator 'S' after " + str.charAt(i2));
                                        throw null;
                                    }
                                    i2 = i8;
                                    while (i2 < str.length()) {
                                        i2++;
                                    }
                                    i9 = i2 - i8;
                                    if (i9 <= 9) {
                                        b(i8, "Only the nanosecond fractions of a second are supported");
                                        throw null;
                                    }
                                    String str2 = str.substring(i8, i2) + StringsKt.L(9 - i9, "0");
                                    CharsKt.b(10);
                                    int i16 = Integer.parseInt(str2, 10) * i7;
                                    if (str.charAt(i2) == 'S') {
                                        b(i2, "Expected the 'S' designator after a fraction");
                                        throw null;
                                    }
                                    if (c < '\t') {
                                    }
                                    b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                    throw null;
                                }
                                if (c < 5) {
                                    b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                    throw null;
                                }
                                iC = c(j, i12, 'D');
                                c = 5;
                                iC2 = i5;
                                iC3 = i6;
                            } else {
                                if (c < 4) {
                                    b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                    throw null;
                                }
                                c = 4;
                                iC = i4;
                                iC3 = i6;
                                iC2 = c(j, i12, 'W');
                            }
                            iC = i4;
                            iC2 = i5;
                            iC3 = i6;
                        } else {
                            if (c < 2) {
                                b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                throw null;
                            }
                            iC3 = c(j, i12, 'Y');
                            c = 2;
                            iC = i4;
                            iC2 = i5;
                        }
                        i12 = i2 + 1;
                        i14 = i3;
                    } else if (('0' <= cCharAt5 && cCharAt5 < ':') || cCharAt5 != 'T') {
                        i2 = i12;
                        i = i14;
                        i3 = i14;
                        i4 = iC;
                        long jAddExact2 = 0;
                        while (true) {
                            if (i2 < str.length()) {
                                i5 = iC2;
                                break;
                            }
                            cCharAt3 = str.charAt(i2);
                            i5 = iC2;
                            if ('0' > cCharAt3 || cCharAt3 >= ':') {
                                break;
                            }
                            i10 = iC3;
                            try {
                                jAddExact2 = Math.addExact(Math.multiplyExact(jAddExact2, 10L), str.charAt(i2) - '0');
                                i2++;
                                iC3 = i10;
                                iC2 = i5;
                            } catch (ArithmeticException unused) {
                                b(i12, "The number is too large");
                                throw null;
                            }
                        }
                        i6 = iC3;
                        j = jAddExact2 * ((long) i);
                        if (i2 != str.length()) {
                            b(i2, "Expected a designator after the numerical value");
                            throw null;
                        }
                        upperCase = Character.toUpperCase(str.charAt(i2));
                        i7 = i;
                        if (upperCase == 'Y') {
                            if (upperCase == 'M') {
                                if (c >= 6) {
                                    if (c < '\b') {
                                        b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    c = '\b';
                                    iC6 = c(j, i12, 'M');
                                } else {
                                    if (c < 3) {
                                        b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    c = 3;
                                    iC4 = c(j, i12, 'M');
                                }
                            } else if (upperCase == 'W') {
                                if (upperCase != 'D') {
                                    if (c < 5) {
                                        b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    iC = c(j, i12, 'D');
                                    c = 5;
                                } else if (upperCase == 'H') {
                                    if (c < 7 || c < 6) {
                                        b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    c = 7;
                                    iC5 = c(j, i12, 'H');
                                } else if (upperCase == 'S') {
                                    if (c < '\t' || c < 6) {
                                        b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    c = '\t';
                                    iC7 = c(j, i12, 'S');
                                } else {
                                    if (upperCase != '.' && upperCase != ',') {
                                        b(i2, "Expected a designator after the numerical value");
                                        throw null;
                                    }
                                    i8 = i2 + 1;
                                    if (i8 < str.length()) {
                                        b(i8, "Expected designator 'S' after " + str.charAt(i2));
                                        throw null;
                                    }
                                    i2 = i8;
                                    while (i2 < str.length() && '0' <= (cCharAt2 = str.charAt(i2)) && cCharAt2 < ':') {
                                        i2++;
                                    }
                                    i9 = i2 - i8;
                                    if (i9 <= 9) {
                                        b(i8, "Only the nanosecond fractions of a second are supported");
                                        throw null;
                                    }
                                    String str3 = str.substring(i8, i2) + StringsKt.L(9 - i9, "0");
                                    CharsKt.b(10);
                                    int i17 = Integer.parseInt(str3, 10) * i7;
                                    if (str.charAt(i2) == 'S') {
                                        b(i2, "Expected the 'S' designator after a fraction");
                                        throw null;
                                    }
                                    if (c < '\t' || c < 6) {
                                        b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    c = '\t';
                                    iC7 = c(j, i12, 'S');
                                    i13 = i17;
                                }
                                iC2 = i5;
                                iC3 = i6;
                            } else {
                                if (c < 4) {
                                    b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                    throw null;
                                }
                                c = 4;
                                iC = i4;
                                iC3 = i6;
                                iC2 = c(j, i12, 'W');
                            }
                            iC = i4;
                            iC2 = i5;
                            iC3 = i6;
                        } else {
                            if (c < 2) {
                                b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                throw null;
                            }
                            iC3 = c(j, i12, 'Y');
                            c = 2;
                            iC = i4;
                            iC2 = i5;
                        }
                        i12 = i2 + 1;
                        i14 = i3;
                    } else {
                        if (c >= 6) {
                            b(i12, "Only one 'T' designator is allowed");
                            throw null;
                        }
                        i12++;
                        i11 = 0;
                        c = 6;
                    }
                }
                i11 = 0;
            }
            if (c == 0) {
                b(i12, "Unexpected end of input; 'P' designator is required");
                throw null;
            }
            if (c == 6) {
                b(i12, "Unexpected end of input; at least one time component is required after 'T'");
                throw null;
            }
            long j2 = ((long) iC) + ((long) (iC2 * 7));
            if (-2147483648L <= j2 && j2 <= 2147483647L) {
                return DateTimePeriodKt.a(iC3, iC4, (int) j2, iC5, iC6, iC7, i13);
            }
            b(i11, "The total number of days under 'D' and 'W' designators should fit into an Int");
            throw null;
        }

        public static final void b(int i, String str) {
            throw new DateTimeFormatException("Parse error at char " + i + ": " + str);
        }

        public static final int c(long j, int i, char c) {
            if (j >= -2147483648L && j <= 2147483647L) {
                return (int) j;
            }
            b(i, "Value " + j + " does not fit into an Int, which is required for component '" + c + '\'');
            throw null;
        }

        @NotNull
        public final KSerializer<DateTimePeriod> serializer() {
            return DateTimePeriodIso8601Serializer.a;
        }
    }

    public abstract int a();

    public int b() {
        return (int) (h() / 3600000000000L);
    }

    public int c() {
        return (int) ((h() % 3600000000000L) / 60000000000L);
    }

    public final int d() {
        return g() % 12;
    }

    public int e() {
        return (int) (h() % 1000000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DateTimePeriod)) {
            return false;
        }
        DateTimePeriod dateTimePeriod = (DateTimePeriod) obj;
        return g() == dateTimePeriod.g() && a() == dateTimePeriod.a() && h() == dateTimePeriod.h();
    }

    public int f() {
        return (int) ((h() % 60000000000L) / 1000000000);
    }

    public abstract int g();

    public abstract long h();

    public final int hashCode() {
        return Long.hashCode(h()) + ((a() + (g() * 31)) * 31);
    }

    public final int i() {
        return g() / 12;
    }

    public final String toString() {
        int i;
        Object objValueOf;
        StringBuilder sb = new StringBuilder();
        if (g() > 0 || a() > 0 || h() > 0 || ((g() | a()) == 0 && h() == 0)) {
            i = 1;
        } else {
            sb.append('-');
            i = -1;
        }
        sb.append('P');
        if (i() != 0) {
            sb.append(i() * i);
            sb.append('Y');
        }
        if (d() != 0) {
            sb.append(d() * i);
            sb.append('M');
        }
        if (a() != 0) {
            sb.append(a() * i);
            sb.append('D');
        }
        String str = "";
        String str2 = "T";
        if (b() != 0) {
            sb.append("T");
            sb.append(b() * i);
            sb.append('H');
            str2 = "";
        }
        if (c() != 0) {
            sb.append(str2);
            sb.append(c() * i);
            sb.append('M');
        } else {
            str = str2;
        }
        if ((f() | e()) != 0) {
            sb.append(str);
            if (f() != 0) {
                objValueOf = Integer.valueOf(f() * i);
            } else {
                objValueOf = e() * i < 0 ? "-0" : "0";
            }
            sb.append(objValueOf);
            if (e() != 0) {
                sb.append('.');
                sb.append(StringsKt.F(9, String.valueOf(Math.abs(e()))));
            }
            sb.append('S');
        }
        if (sb.length() == 1) {
            sb.append("0D");
        }
        return sb.toString();
    }
}
