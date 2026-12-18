package kotlin.time;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.g8;
import defpackage.j;
import defpackage.wa;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/time/Instant;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@WasExperimental
@SourceDebugExtension
public final class Instant implements Comparable<Instant>, Serializable {
    public static final Instant h = new Instant(-31557014167219200L, 0);
    public static final Instant i = new Instant(31556889864403199L, 999999999);
    public final long f;
    public final int g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/time/Instant$Companion;", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static Instant a(long j, int i) {
            long j2 = i;
            long j3 = j2 / 1000000000;
            if ((j2 ^ 1000000000) < 0 && j3 * 1000000000 != j2) {
                j3--;
            }
            long j4 = j + j3;
            if ((j ^ j4) < 0 && (j3 ^ j) >= 0) {
                return j > 0 ? Instant.i : Instant.h;
            }
            if (j4 < -31557014167219200L) {
                return Instant.h;
            }
            if (j4 > 31556889864403199L) {
                return Instant.i;
            }
            long j5 = j2 % 1000000000;
            return new Instant(j4, (int) (j5 + ((((j5 ^ 1000000000) & ((-j5) | j5)) >> 63) & 1000000000)));
        }

        /* JADX WARN: Code duplicated, block: B:195:0x045e A[EDGE_INSN: B:195:0x045e->B:197:0x0486 BREAK  A[LOOP:1: B:54:0x0125->B:58:0x013b]] */
        /* JADX WARN: Code duplicated, block: B:196:0x0474 A[EDGE_INSN: B:196:0x0474->B:197:0x0486 BREAK  A[LOOP:1: B:54:0x0125->B:58:0x013b]] */
        /* JADX WARN: Instruction removed from duplicated block: B:196:0x0474, please report this as an issue */
        public static Instant b(String str) {
            int i;
            InstantParseResult instantParseResultB;
            int i2;
            int i3;
            int i4;
            int i5;
            char cCharAt;
            char cCharAt2;
            str.getClass();
            if (str.length() == 0) {
                instantParseResultB = new InstantParseResult.Failure("An empty string is not a valid Instant", str);
            } else {
                char cCharAt3 = str.charAt(0);
                if (cCharAt3 == '+' || cCharAt3 == '-') {
                    i = 1;
                } else {
                    i = 0;
                    cCharAt3 = ' ';
                }
                int iCharAt = 0;
                int i6 = i;
                while (i6 < str.length() && '0' <= (cCharAt2 = str.charAt(i6)) && cCharAt2 < ':') {
                    iCharAt = (iCharAt * 10) + (str.charAt(i6) - '0');
                    i6++;
                }
                int i7 = i6 - i;
                if (i7 > 10) {
                    instantParseResultB = InstantKt.c("Expected at most 10 digits for the year number, got " + i7 + " digits", str);
                } else if (i7 != 10 || Intrinsics.b(str.charAt(i), 50) < 0) {
                    int i8 = 4;
                    if (i7 < 4) {
                        instantParseResultB = InstantKt.c("The year number must be padded to 4 digits, got " + i7 + " digits", str);
                    } else if (cCharAt3 == '+' && i7 == 4) {
                        instantParseResultB = InstantKt.c("The '+' sign at the start is only valid for year numbers longer than 4 digits", str);
                    } else if (cCharAt3 != ' ' || i7 == 4) {
                        if (cCharAt3 == '-') {
                            iCharAt = -iCharAt;
                        }
                        int i9 = i6 + 16;
                        if (str.length() >= i9) {
                            InstantParseResult.Failure failureB = InstantKt.b(str, "'-'", i6, new g8(2));
                            if (failureB != null) {
                                instantParseResultB = failureB;
                                break;
                            }
                            instantParseResultB = InstantKt.b(str, "'-'", i6 + 3, new g8(3));
                            if (instantParseResultB == null && (instantParseResultB = InstantKt.b(str, "'T' or 't'", i6 + 6, new g8(i8))) == null && (instantParseResultB = InstantKt.b(str, "':'", i6 + 9, new g8(5))) == null && (instantParseResultB = InstantKt.b(str, "':'", i6 + 12, new g8(6))) == null) {
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= 10) {
                                        int iD = InstantKt.d(str, i6 + 1);
                                        int iD2 = InstantKt.d(str, i6 + 4);
                                        int iD3 = InstantKt.d(str, i6 + 7);
                                        int iD4 = InstantKt.d(str, i6 + 10);
                                        int iD5 = InstantKt.d(str, i6 + 13);
                                        int i11 = i6 + 15;
                                        if (str.charAt(i11) == '.') {
                                            i11 = i9;
                                            int iCharAt2 = 0;
                                            while (i11 < str.length() && '0' <= (cCharAt = str.charAt(i11)) && cCharAt < ':') {
                                                iCharAt2 = (iCharAt2 * 10) + (str.charAt(i11) - '0');
                                                i11++;
                                            }
                                            int i12 = i11 - i9;
                                            if (1 > i12 || i12 >= 10) {
                                                instantParseResultB = InstantKt.c("1..9 digits are supported for the fraction of the second, got " + i12 + " digits", str);
                                                break;
                                            }
                                            i2 = iCharAt2 * InstantKt.a[9 - i12];
                                        } else {
                                            i2 = 0;
                                        }
                                        if (i11 < str.length()) {
                                            char cCharAt4 = str.charAt(i11);
                                            if (cCharAt4 != '+' && cCharAt4 != '-') {
                                                if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                                                    instantParseResultB = InstantKt.c("Expected the UTC offset at position " + i11 + ", got '" + cCharAt4 + '\'', str);
                                                    break;
                                                }
                                                int i13 = i11 + 1;
                                                if (str.length() != i13) {
                                                    instantParseResultB = InstantKt.c("Extra text after the instant at position " + i13, str);
                                                    break;
                                                }
                                                i3 = 0;
                                                if (1 <= iD) {
                                                    instantParseResultB = InstantKt.c("Expected a month number in 1..12, got " + iD, str);
                                                    break;
                                                }
                                                instantParseResultB = InstantKt.c("Expected a month number in 1..12, got " + iD, str);
                                                break;
                                            }
                                            int length = str.length() - i11;
                                            if (length <= 9) {
                                                if (length % 3 == 0) {
                                                    for (int i14 = 0; i14 < 2 && (i5 = InstantKt.c[i14] + i11) < str.length(); i14++) {
                                                        if (str.charAt(i5) != ':') {
                                                            StringBuilder sbP = e3.p("Expected ':' at index ", i5, ", got '");
                                                            sbP.append(str.charAt(i5));
                                                            sbP.append('\'');
                                                            instantParseResultB = InstantKt.c(sbP.toString(), str);
                                                            break;
                                                        }
                                                    }
                                                    int i15 = 0;
                                                    while (i15 < 6 && (i4 = InstantKt.d[i15] + i11) < str.length()) {
                                                        char cCharAt5 = str.charAt(i4);
                                                        int i16 = i15;
                                                        if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                                            StringBuilder sbP2 = e3.p("Expected an ASCII digit at index ", i4, ", got '");
                                                            sbP2.append(str.charAt(i4));
                                                            sbP2.append('\'');
                                                            instantParseResultB = InstantKt.c(sbP2.toString(), str);
                                                            break;
                                                        }
                                                        i15 = i16 + 1;
                                                    }
                                                    int iD6 = InstantKt.d(str, i11 + 1);
                                                    int iD7 = length > 3 ? InstantKt.d(str, i11 + 4) : 0;
                                                    int iD8 = length > 6 ? InstantKt.d(str, i11 + 7) : 0;
                                                    if (iD7 <= 59) {
                                                        if (iD8 <= 59) {
                                                            if (iD6 > 17 && (iD6 != 18 || iD7 != 0 || iD8 != 0)) {
                                                                instantParseResultB = InstantKt.c("Expected an offset in -18:00..+18:00, got " + str.subSequence(i11, str.length()).toString(), str);
                                                                break;
                                                            }
                                                            i3 = ((iD7 * 60) + (iD6 * 3600) + iD8) * (cCharAt4 == '-' ? -1 : 1);
                                                            if (1 <= iD && iD < 13) {
                                                                if (1 <= iD2) {
                                                                    int i17 = iCharAt & 3;
                                                                    if (iD2 > (iD != 2 ? (iD == 4 || iD == 6 || iD == 9 || iD == 11) ? 30 : 31 : i17 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0) ? 29 : 28)) {
                                                                        StringBuilder sbH = wa.h(iD, iCharAt, "Expected a valid day-of-month for month ", " of year ", ", got ");
                                                                        sbH.append(iD2);
                                                                        instantParseResultB = InstantKt.c(sbH.toString(), str);
                                                                        break;
                                                                    }
                                                                    if (iD3 <= 23) {
                                                                        if (iD4 <= 59) {
                                                                            if (iD5 <= 59) {
                                                                                long j = iCharAt;
                                                                                long j2 = 365 * j;
                                                                                long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (((iD * 367) - 362) / 12)) + ((long) (iD2 - 1));
                                                                                if (iD > 2) {
                                                                                    j3 = (i17 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                                                }
                                                                                instantParseResultB = new InstantParseResult.Success((((j3 - 719528) * 86400) + ((long) (((iD4 * 60) + (iD3 * 3600)) + iD5))) - ((long) i3), i2);
                                                                                break;
                                                                            }
                                                                            instantParseResultB = InstantKt.c("Expected second-of-minute in 0..59, got " + iD5, str);
                                                                            break;
                                                                        }
                                                                        instantParseResultB = InstantKt.c("Expected minute-of-hour in 0..59, got " + iD4, str);
                                                                        break;
                                                                    }
                                                                    instantParseResultB = InstantKt.c("Expected hour in 0..23, got " + iD3, str);
                                                                    break;
                                                                }
                                                                StringBuilder sbH2 = wa.h(iD, iCharAt, "Expected a valid day-of-month for month ", " of year ", ", got ");
                                                                sbH2.append(iD2);
                                                                instantParseResultB = InstantKt.c(sbH2.toString(), str);
                                                                break;
                                                            }
                                                            instantParseResultB = InstantKt.c("Expected a month number in 1..12, got " + iD, str);
                                                            break;
                                                        }
                                                        instantParseResultB = InstantKt.c("Expected offset-second-of-minute in 0..59, got " + iD8, str);
                                                        break;
                                                    }
                                                    instantParseResultB = InstantKt.c("Expected offset-minute-of-hour in 0..59, got " + iD7, str);
                                                    break;
                                                }
                                                instantParseResultB = InstantKt.c("Invalid UTC offset string \"" + str.subSequence(i11, str.length()).toString() + '\"', str);
                                                break;
                                            }
                                            instantParseResultB = InstantKt.c("The UTC offset string \"" + InstantKt.e(str.subSequence(i11, str.length()).toString(), 16) + "\" is too long", str);
                                            break;
                                        }
                                        instantParseResultB = InstantKt.c("The UTC offset at the end of the string is missing", str);
                                        break;
                                    }
                                    failureB = InstantKt.b(str, "an ASCII digit", InstantKt.b[i10] + i6, new g8(7));
                                    if (failureB != null) {
                                        instantParseResultB = failureB;
                                        break;
                                    }
                                    i10++;
                                }
                            }
                        } else {
                            instantParseResultB = InstantKt.c("The input string is too short", str);
                        }
                    } else {
                        instantParseResultB = InstantKt.c("A '+' or '-' sign is required for year numbers longer than 4 digits", str);
                    }
                } else {
                    instantParseResultB = InstantKt.c("Expected at most 9 digits for the year number or year 1000000000, got " + i7 + " digits", str);
                }
            }
            return instantParseResultB.toInstant();
        }
    }

    public Instant(long j, int i2) {
        this.f = j;
        this.g = i2;
        if (-31557014167219200L > j || j >= 31556889864403200L) {
            j.x("Instant exceeds minimum or maximum instant");
            throw null;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        instant2.getClass();
        int iC = Intrinsics.c(this.f, instant2.f);
        return iC != 0 ? iC : Intrinsics.b(this.g, instant2.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        return this.f == instant.f && this.g == instant.g;
    }

    public final int hashCode() {
        return (this.g * 51) + Long.hashCode(this.f);
    }

    public final String toString() {
        long j;
        int[] iArr;
        int i2;
        StringBuilder sb = new StringBuilder();
        long j2 = this.f;
        long j3 = j2 / 86400;
        if ((j2 ^ 86400) < 0 && j3 * 86400 != j2) {
            j3--;
        }
        long j4 = j2 % 86400;
        int i3 = (int) (j4 + (86400 & (((j4 ^ 86400) & ((-j4) | j4)) >> 63)));
        long j5 = 719468 + j3;
        if (j5 < 0) {
            long j6 = ((j3 + 719469) / 146097) - 1;
            j = j6 * 400;
            j5 += (-j6) * 146097;
        } else {
            j = 0;
        }
        long j7 = ((400 * j5) + 591) / 146097;
        long j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        if (j8 < 0) {
            j7--;
            j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        }
        int i4 = (int) j8;
        int i5 = ((i4 * 5) + 2) / 153;
        int i6 = ((i5 + 2) % 12) + 1;
        int i7 = (i4 - (((i5 * 306) + 5) / 10)) + 1;
        int i8 = (int) (j7 + j + ((long) (i5 / 10)));
        int i9 = i3 / 3600;
        int i10 = i3 - (i9 * 3600);
        int i11 = i10 / 60;
        int i12 = i10 - (i11 * 60);
        int i13 = this.g;
        UnboundLocalDateTime unboundLocalDateTime = new UnboundLocalDateTime(i8, i6, i7, i9, i11, i12, i13);
        int i14 = 0;
        if (Math.abs(i8) < 1000) {
            StringBuilder sb2 = new StringBuilder();
            if (i8 >= 0) {
                sb2.append(i8 + 10000);
                sb2.deleteCharAt(0).getClass();
            } else {
                sb2.append(i8 - 10000);
                sb2.deleteCharAt(1).getClass();
            }
            sb.append((CharSequence) sb2);
        } else {
            if (i8 >= 10000) {
                sb.append('+');
            }
            sb.append(i8);
        }
        sb.append('-');
        InstantKt.a(sb, sb, i6);
        sb.append('-');
        InstantKt.a(sb, sb, i7);
        sb.append('T');
        InstantKt.a(sb, sb, i9);
        sb.append(':');
        InstantKt.a(sb, sb, i11);
        sb.append(':');
        InstantKt.a(sb, sb, i12);
        if (i13 != 0) {
            sb.append('.');
            while (true) {
                int i15 = i14 + 1;
                iArr = InstantKt.a;
                int i16 = iArr[i15];
                i2 = unboundLocalDateTime.g;
                if (i2 % i16 != 0) {
                    break;
                }
                i14 = i15;
            }
            int i17 = i14 - (i14 % 3);
            String strValueOf = String.valueOf((i2 / iArr[i17]) + iArr[9 - i17]);
            strValueOf.getClass();
            sb.append(strValueOf.substring(1));
        }
        sb.append('Z');
        return sb.toString();
    }
}
