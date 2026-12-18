package kotlin.time;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/time/DurationUnitKt")
class DurationUnitKt__DurationUnitKt extends DurationUnitKt__DurationUnitJvmKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[DurationUnit.values().length];
            try {
                iArr[6] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                DurationUnit durationUnit = DurationUnit.NANOSECONDS;
                iArr[5] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
                iArr[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                DurationUnit durationUnit3 = DurationUnit.NANOSECONDS;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                DurationUnit durationUnit4 = DurationUnit.NANOSECONDS;
                iArr[2] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                DurationUnit durationUnit5 = DurationUnit.NANOSECONDS;
                iArr[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                DurationUnit durationUnit6 = DurationUnit.NANOSECONDS;
                iArr[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final long a(long j, DurationUnit durationUnit) {
        long j2;
        int iOrdinal = durationUnit.ordinal();
        if (iOrdinal == 2) {
            j2 = 1;
        } else if (iOrdinal == 3) {
            j2 = 1000;
        } else if (iOrdinal == 4) {
            j2 = 60000;
        } else if (iOrdinal == 5) {
            j2 = 3600000;
        } else {
            if (iOrdinal != 6) {
                j.B(durationUnit, "Wrong unit for millisMultiplier: ");
                return 0L;
            }
            j2 = 86400000;
        }
        if (j == 0) {
            return 0L;
        }
        if (j == 1) {
            if (j2 <= 4611686018427387903L) {
                return j2;
            }
        } else if (j2 != 1) {
            int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j)) - Long.numberOfLeadingZeros(j2);
            if (iNumberOfLeadingZeros < 63) {
                return j * j2;
            }
            if (iNumberOfLeadingZeros <= 63) {
                long j3 = j * j2;
                if (j3 <= 4611686018427387903L) {
                    return j3;
                }
            }
        } else if (j <= 4611686018427387903L) {
            return j;
        }
        return 4611686018427387903L;
    }
}
