package kotlin.time;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DurationKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[DurationUnit.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                DurationUnit durationUnit = DurationUnit.NANOSECONDS;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                DurationUnit durationUnit3 = DurationUnit.NANOSECONDS;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                DurationUnit durationUnit4 = DurationUnit.NANOSECONDS;
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                DurationUnit durationUnit5 = DurationUnit.NANOSECONDS;
                iArr[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                DurationUnit durationUnit6 = DurationUnit.NANOSECONDS;
                iArr[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final long a(long j, long j2) {
        if (j != 4611686018427387903L && j != -4611686018427387903L) {
            return (j2 == 4611686018427387903L || j2 == -4611686018427387903L) ? j2 : RangesKt.e(j + j2, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j2 || j2 >= 4611686018427387903L) && (j2 ^ j) < 0) {
            return 9223372036854759646L;
        }
        return j;
    }

    public static final long b(long j) {
        long j2 = (j << 1) + 1;
        Duration.g.getClass();
        int i = DurationJvmKt.a;
        return j2;
    }

    public static final long c(long j) {
        Duration.Companion companion = Duration.g;
        long j2 = j << 1;
        int i = DurationJvmKt.a;
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0195 A[LOOP:7: B:105:0x0193->B:106:0x0195, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:135:0x021b  */
    /* JADX WARN: Code duplicated, block: B:137:0x021f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0223  */
    /* JADX WARN: Code duplicated, block: B:141:0x0227  */
    /* JADX WARN: Code duplicated, block: B:142:0x0229  */
    /* JADX WARN: Code duplicated, block: B:143:0x022c  */
    /* JADX WARN: Code duplicated, block: B:144:0x022f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0232  */
    /* JADX WARN: Code duplicated, block: B:147:0x0236  */
    /* JADX WARN: Code duplicated, block: B:148:0x0238  */
    /* JADX WARN: Code duplicated, block: B:155:0x0249 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x024b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x0259  */
    /* JADX WARN: Code duplicated, block: B:195:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x020f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0282 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0253 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0155 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x018e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    /* JADX WARN: Code duplicated, block: B:81:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:0x012b  */
    /* JADX WARN: Code duplicated, block: B:89:0x013b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0143  */
    /* JADX WARN: Code duplicated, block: B:96:0x015c A[LOOP:5: B:95:0x015a->B:96:0x015c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0172  */
    public static long d(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        int i5;
        int i6;
        int i7;
        long j2;
        char cCharAt;
        DurationUnit durationUnit;
        long jA;
        int i8;
        int iMin;
        int i9;
        int i10;
        int i11;
        int iMin2;
        int i12;
        int i13;
        double d;
        long jC;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        char cCharAt5;
        int i14;
        int i15;
        char cCharAt6;
        if (str.length() == 0) {
            j.x("The string is empty");
            return 0L;
        }
        char cCharAt7 = str.charAt(0);
        int i16 = 1;
        char c = '-';
        char c2 = '+';
        if (cCharAt7 != '+') {
            i2 = cCharAt7 != '-' ? 0 : 1;
            i = i2;
        } else {
            i = 0;
            i2 = 1;
        }
        if (str.length() <= i2) {
            j.x("No components");
            return 0L;
        }
        if (str.charAt(i2) != 'P') {
            j.x("");
            return 0L;
        }
        int i17 = i2 + 1;
        if (i17 == str.length()) {
            j.x("");
            return 0L;
        }
        int i18 = 0;
        DurationUnit durationUnit2 = null;
        long j3 = 0;
        long j4 = 0;
        while (i17 < str.length()) {
            char cCharAt8 = str.charAt(i17);
            if (cCharAt8 != 'T') {
                LongParser longParser = LongParser.c;
                int i19 = i16;
                char cCharAt9 = str.charAt(i17);
                if (cCharAt9 != c2) {
                    if (cCharAt9 != c) {
                        i3 = i17;
                    } else {
                        i3 = i17 + 1;
                        i4 = -1;
                    }
                    while (i3 < str.length() && str.charAt(i3) == '0') {
                        i3++;
                    }
                    j = 0;
                    while (true) {
                        if (i3 < str.length()) {
                            cCharAt5 = str.charAt(i3);
                            i5 = i17;
                            if ('0' > cCharAt5 && cCharAt5 < ':') {
                                i14 = cCharAt5 - '0';
                                i15 = i;
                                long j5 = longParser.a;
                                if (j > j5 || (j == j5 && i14 > longParser.b)) {
                                    i6 = i15;
                                    while (i3 < str.length() && '0' <= (cCharAt6 = str.charAt(i3)) && cCharAt6 < ':') {
                                        i3++;
                                    }
                                    if (i3 != str.length()) {
                                        if (i3 != i5 + ((cCharAt8 == '+' || cCharAt8 == '-') ? i19 : 0)) {
                                            j = 4611686018427387903L;
                                        }
                                    }
                                    j.x("");
                                    return 0L;
                                }
                                j = (j << 3) + (j << i19) + ((long) i14);
                                i3++;
                                i17 = i5;
                                longParser = longParser;
                                i = i15;
                            }
                            j2 = j;
                            if (str.charAt(i3) == '.') {
                                i8 = i3 + 1;
                                iMin = Math.min(i3 + 7, str.length());
                                i10 = 0;
                                for (i9 = i8; i9 < iMin; i9++) {
                                    cCharAt4 = str.charAt(i9);
                                    if ('0' <= cCharAt4 || cCharAt4 >= ':') {
                                        for (i11 = 0; i11 < 6 - (i9 - i8); i11++) {
                                            i10 = (i10 << 1) + (i10 << 3);
                                        }
                                        iMin2 = Math.min(i9 + 9, str.length());
                                        i3 = i9;
                                        i12 = 0;
                                        while (i3 < iMin2) {
                                            cCharAt3 = str.charAt(i3);
                                            int i20 = iMin2;
                                            if ('0' <= cCharAt3 || cCharAt3 >= ':') {
                                                for (i13 = 0; i13 < 9 - (i3 - i9); i13++) {
                                                    i12 = (i12 << 1) + (i12 << 3);
                                                }
                                                while (i3 < str.length() && '0' <= (cCharAt2 = str.charAt(i3)) && cCharAt2 < ':') {
                                                    i3++;
                                                }
                                                if (i3 != i8 || i3 == str.length() || str.charAt(i3) != 'S') {
                                                    j.x("");
                                                    return 0L;
                                                }
                                                long j6 = (((long) i10) * 1000000000) + ((long) i12);
                                                long j7 = i4;
                                                DurationUnit durationUnit3 = DurationUnit.SECONDS;
                                                double d2 = j6;
                                                switch (durationUnit3) {
                                                    case DurationUnit.NANOSECONDS:
                                                        d = 1.0E-15d;
                                                        jC = MathKt.c(d2 * d);
                                                        break;
                                                    case DurationUnit.MICROSECONDS:
                                                        d = 1.0E-12d;
                                                        jC = MathKt.c(d2 * d);
                                                        break;
                                                    case DurationUnit.MILLISECONDS:
                                                        d = 1.0E-9d;
                                                        jC = MathKt.c(d2 * d);
                                                        break;
                                                    case DurationUnit.SECONDS:
                                                        d = 1.0E-6d;
                                                        jC = MathKt.c(d2 * d);
                                                        break;
                                                    case DurationUnit.MINUTES:
                                                        d = 6.0E-5d;
                                                        jC = MathKt.c(d2 * d);
                                                        break;
                                                    case DurationUnit.HOURS:
                                                        d = 0.0036d;
                                                        jC = MathKt.c(d2 * d);
                                                        break;
                                                    case DurationUnit.DAYS:
                                                        d = 0.0864d;
                                                        jC = MathKt.c(d2 * d);
                                                        break;
                                                    default:
                                                        j.B(durationUnit3, "Unknown unit: ");
                                                        jC = 0;
                                                        break;
                                                }
                                                j4 = jC * j7;
                                            } else {
                                                i12 = (cCharAt3 - '0') + (i12 << 3) + (i12 << 1);
                                                i3++;
                                                iMin2 = i20;
                                            }
                                        }
                                        while (i13 < 9 - (i3 - i9)) {
                                            i12 = (i12 << 1) + (i12 << 3);
                                        }
                                        while (i3 < str.length()) {
                                            i3++;
                                        }
                                        if (i3 != i8) {
                                        }
                                        j.x("");
                                        return 0L;
                                    }
                                    i10 = (cCharAt4 - '0') + (i10 << 3) + (i10 << 1);
                                }
                                while (i11 < 6 - (i9 - i8)) {
                                    i10 = (i10 << 1) + (i10 << 3);
                                }
                                iMin2 = Math.min(i9 + 9, str.length());
                                i3 = i9;
                                i12 = 0;
                                while (i3 < iMin2) {
                                    cCharAt3 = str.charAt(i3);
                                    int i21 = iMin2;
                                    if ('0' <= cCharAt3) {
                                    }
                                    while (i13 < 9 - (i3 - i9)) {
                                        i12 = (i12 << 1) + (i12 << 3);
                                    }
                                    while (i3 < str.length()) {
                                        i3++;
                                    }
                                    if (i3 != i8) {
                                    }
                                    j.x("");
                                    return 0L;
                                }
                                while (i13 < 9 - (i3 - i9)) {
                                    i12 = (i12 << 1) + (i12 << 3);
                                }
                                while (i3 < str.length()) {
                                    i3++;
                                }
                                if (i3 != i8) {
                                }
                                j.x("");
                                return 0L;
                            }
                            cCharAt = str.charAt(i3);
                            if (cCharAt == 'D') {
                                durationUnit = DurationUnit.DAYS;
                            } else if (cCharAt == 'H') {
                                durationUnit = DurationUnit.HOURS;
                            } else if (cCharAt == 'M') {
                                durationUnit = DurationUnit.MINUTES;
                            } else if (cCharAt != 'S') {
                                durationUnit = null;
                            } else {
                                durationUnit = DurationUnit.SECONDS;
                            }
                            if (durationUnit == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i3));
                            }
                            if (durationUnit2 == null && durationUnit2.compareTo(durationUnit) <= 0) {
                                j.x("Unexpected order of duration components");
                                return 0L;
                            }
                            if (durationUnit == DurationUnit.DAYS) {
                                if (i18 != 0) {
                                    j.x("");
                                    return 0L;
                                }
                                jA = ((long) i4) * DurationUnitKt__DurationUnitKt.a(j2, durationUnit);
                            } else {
                                if (i18 == 0) {
                                    j.x("");
                                    return 0L;
                                }
                                jA = a(j3, ((long) i4) * DurationUnitKt__DurationUnitKt.a(j2, durationUnit));
                                if (jA == 9223372036854759646L) {
                                    j.x("");
                                    return 0L;
                                }
                            }
                            j3 = jA;
                            i17 = i3 + 1;
                            durationUnit2 = durationUnit;
                            i16 = i19;
                            i = i6;
                            c = '-';
                            c2 = '+';
                        } else {
                            i5 = i17;
                        }
                        i6 = i;
                        if (i3 == str.length()) {
                            if (cCharAt8 != '+' || cCharAt8 == '-') {
                                i7 = i19;
                            } else {
                                i7 = 0;
                            }
                            if (i3 == i5 + i7) {
                            }
                            j2 = j;
                            if (str.charAt(i3) == '.') {
                                i8 = i3 + 1;
                                iMin = Math.min(i3 + 7, str.length());
                                i10 = 0;
                                while (i9 < iMin) {
                                    cCharAt4 = str.charAt(i9);
                                    if ('0' <= cCharAt4) {
                                    }
                                    while (i11 < 6 - (i9 - i8)) {
                                        i10 = (i10 << 1) + (i10 << 3);
                                    }
                                    iMin2 = Math.min(i9 + 9, str.length());
                                    i3 = i9;
                                    i12 = 0;
                                    while (i3 < iMin2) {
                                        cCharAt3 = str.charAt(i3);
                                        int i22 = iMin2;
                                        if ('0' <= cCharAt3) {
                                        }
                                        while (i13 < 9 - (i3 - i9)) {
                                            i12 = (i12 << 1) + (i12 << 3);
                                        }
                                        while (i3 < str.length()) {
                                            i3++;
                                        }
                                        if (i3 != i8) {
                                        }
                                        j.x("");
                                        return 0L;
                                    }
                                    while (i13 < 9 - (i3 - i9)) {
                                        i12 = (i12 << 1) + (i12 << 3);
                                    }
                                    while (i3 < str.length()) {
                                        i3++;
                                    }
                                    if (i3 != i8) {
                                    }
                                    j.x("");
                                    return 0L;
                                }
                                while (i11 < 6 - (i9 - i8)) {
                                    i10 = (i10 << 1) + (i10 << 3);
                                }
                                iMin2 = Math.min(i9 + 9, str.length());
                                i3 = i9;
                                i12 = 0;
                                while (i3 < iMin2) {
                                    cCharAt3 = str.charAt(i3);
                                    int i23 = iMin2;
                                    if ('0' <= cCharAt3) {
                                    }
                                    while (i13 < 9 - (i3 - i9)) {
                                        i12 = (i12 << 1) + (i12 << 3);
                                    }
                                    while (i3 < str.length()) {
                                        i3++;
                                    }
                                    if (i3 != i8) {
                                    }
                                    j.x("");
                                    return 0L;
                                }
                                while (i13 < 9 - (i3 - i9)) {
                                    i12 = (i12 << 1) + (i12 << 3);
                                }
                                while (i3 < str.length()) {
                                    i3++;
                                }
                                if (i3 != i8) {
                                }
                                j.x("");
                                return 0L;
                            }
                            cCharAt = str.charAt(i3);
                            if (cCharAt == 'D') {
                                durationUnit = DurationUnit.DAYS;
                            } else if (cCharAt == 'H') {
                                durationUnit = DurationUnit.HOURS;
                            } else if (cCharAt == 'M') {
                                durationUnit = DurationUnit.MINUTES;
                            } else if (cCharAt != 'S') {
                                durationUnit = null;
                            } else {
                                durationUnit = DurationUnit.SECONDS;
                            }
                            if (durationUnit == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i3));
                            }
                            if (durationUnit2 == null) {
                            }
                            if (durationUnit == DurationUnit.DAYS) {
                                if (i18 != 0) {
                                    j.x("");
                                    return 0L;
                                }
                                jA = ((long) i4) * DurationUnitKt__DurationUnitKt.a(j2, durationUnit);
                            } else {
                                if (i18 == 0) {
                                    j.x("");
                                    return 0L;
                                }
                                jA = a(j3, ((long) i4) * DurationUnitKt__DurationUnitKt.a(j2, durationUnit));
                                if (jA == 9223372036854759646L) {
                                    j.x("");
                                    return 0L;
                                }
                            }
                            j3 = jA;
                            i17 = i3 + 1;
                            durationUnit2 = durationUnit;
                            i16 = i19;
                            i = i6;
                            c = '-';
                            c2 = '+';
                        }
                        j.x("");
                        return 0L;
                    }
                }
                i3 = i17 + 1;
                i4 = i19;
                while (i3 < str.length()) {
                    i3++;
                }
                j = 0;
                while (true) {
                    if (i3 < str.length()) {
                        cCharAt5 = str.charAt(i3);
                        i5 = i17;
                        if ('0' > cCharAt5) {
                        }
                    } else {
                        i5 = i17;
                    }
                    i6 = i;
                    if (i3 == str.length()) {
                        if (cCharAt8 != '+') {
                            i7 = i19;
                        } else {
                            i7 = i19;
                        }
                        if (i3 == i5 + i7) {
                        }
                        j2 = j;
                        if (str.charAt(i3) == '.') {
                            i8 = i3 + 1;
                            iMin = Math.min(i3 + 7, str.length());
                            i10 = 0;
                            while (i9 < iMin) {
                                cCharAt4 = str.charAt(i9);
                                if ('0' <= cCharAt4) {
                                }
                                while (i11 < 6 - (i9 - i8)) {
                                    i10 = (i10 << 1) + (i10 << 3);
                                }
                                iMin2 = Math.min(i9 + 9, str.length());
                                i3 = i9;
                                i12 = 0;
                                while (i3 < iMin2) {
                                    cCharAt3 = str.charAt(i3);
                                    int i24 = iMin2;
                                    if ('0' <= cCharAt3) {
                                    }
                                    while (i13 < 9 - (i3 - i9)) {
                                        i12 = (i12 << 1) + (i12 << 3);
                                    }
                                    while (i3 < str.length()) {
                                        i3++;
                                    }
                                    if (i3 != i8) {
                                    }
                                    j.x("");
                                    return 0L;
                                }
                                while (i13 < 9 - (i3 - i9)) {
                                    i12 = (i12 << 1) + (i12 << 3);
                                }
                                while (i3 < str.length()) {
                                    i3++;
                                }
                                if (i3 != i8) {
                                }
                                j.x("");
                                return 0L;
                            }
                            while (i11 < 6 - (i9 - i8)) {
                                i10 = (i10 << 1) + (i10 << 3);
                            }
                            iMin2 = Math.min(i9 + 9, str.length());
                            i3 = i9;
                            i12 = 0;
                            while (i3 < iMin2) {
                                cCharAt3 = str.charAt(i3);
                                int i25 = iMin2;
                                if ('0' <= cCharAt3) {
                                }
                                while (i13 < 9 - (i3 - i9)) {
                                    i12 = (i12 << 1) + (i12 << 3);
                                }
                                while (i3 < str.length()) {
                                    i3++;
                                }
                                if (i3 != i8) {
                                }
                                j.x("");
                                return 0L;
                            }
                            while (i13 < 9 - (i3 - i9)) {
                                i12 = (i12 << 1) + (i12 << 3);
                            }
                            while (i3 < str.length()) {
                                i3++;
                            }
                            if (i3 != i8) {
                            }
                            j.x("");
                            return 0L;
                        }
                        cCharAt = str.charAt(i3);
                        if (cCharAt == 'D') {
                            durationUnit = DurationUnit.DAYS;
                        } else if (cCharAt == 'H') {
                            durationUnit = DurationUnit.HOURS;
                        } else if (cCharAt == 'M') {
                            durationUnit = DurationUnit.MINUTES;
                        } else if (cCharAt != 'S') {
                            durationUnit = null;
                        } else {
                            durationUnit = DurationUnit.SECONDS;
                        }
                        if (durationUnit == null) {
                            throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i3));
                        }
                        if (durationUnit2 == null) {
                        }
                        if (durationUnit == DurationUnit.DAYS) {
                            if (i18 != 0) {
                                j.x("");
                                return 0L;
                            }
                            jA = ((long) i4) * DurationUnitKt__DurationUnitKt.a(j2, durationUnit);
                        } else {
                            if (i18 == 0) {
                                j.x("");
                                return 0L;
                            }
                            jA = a(j3, ((long) i4) * DurationUnitKt__DurationUnitKt.a(j2, durationUnit));
                            if (jA == 9223372036854759646L) {
                                j.x("");
                                return 0L;
                            }
                        }
                        j3 = jA;
                        i17 = i3 + 1;
                        durationUnit2 = durationUnit;
                        i16 = i19;
                        i = i6;
                        c = '-';
                        c2 = '+';
                    }
                    j.x("");
                    return 0L;
                    j = (j << 3) + (j << i19) + ((long) i14);
                    i3++;
                    i17 = i5;
                    longParser = longParser;
                    i = i15;
                }
            } else {
                if (i18 != 0 || (i17 = i17 + 1) == str.length()) {
                    j.x("");
                    return 0L;
                }
                i18 = i16;
            }
        }
        int i26 = i;
        long jH = Duration.h(f(j3, DurationUnit.MILLISECONDS), f(j4, DurationUnit.NANOSECONDS));
        return (i26 == 0 || jH == Duration.j) ? jH : Duration.k(jH);
    }

    public static final long e(int i, DurationUnit durationUnit) {
        if (durationUnit.compareTo(DurationUnit.SECONDS) > 0) {
            return f(i, durationUnit);
        }
        long j = i;
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        return c(TimeUnit.NANOSECONDS.convert(j, durationUnit.f));
    }

    public static final long f(long j, DurationUnit durationUnit) {
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        TimeUnit timeUnit = durationUnit.f;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-jConvert) <= j && j <= jConvert) {
            return c(timeUnit2.convert(j, timeUnit));
        }
        if (durationUnit.compareTo(DurationUnit.MILLISECONDS) < 0) {
            return b(RangesKt.e(TimeUnit.MILLISECONDS.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long jSignum = Long.signum(j);
        if (j < -9223372036854775807L) {
            j = -9223372036854775807L;
        }
        return b(jSignum * DurationUnitKt__DurationUnitKt.a(Math.abs(j), durationUnit));
    }
}
