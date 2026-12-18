package kotlinx.datetime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class DateTimePeriodKt {
    public static final DateTimePeriod a(int i, int i2, int i3, int i4, int i5, int i6, long j) {
        int iB = b(i, i2);
        long j2 = (j / 1000000000) + (((((long) i4) * 60) + ((long) i5)) * 60) + ((long) i6);
        try {
            long j3 = j % 1000000000;
            if (j2 > 0 && j3 < 0) {
                j2--;
                j3 += 1000000000;
            } else if (j2 < 0 && j3 > 0) {
                j2++;
                j3 -= 1000000000;
            }
            long jAddExact = Math.addExact(Math.multiplyExact(j2, 1000000000L), j3);
            return jAddExact != 0 ? new DateTimePeriodImpl(iB, i3, jAddExact) : new DatePeriod(iB, i3);
        } catch (ArithmeticException unused) {
            StringBuilder sbH = wa.h(i4, i5, "The total number of nanoseconds in ", " hours, ", " minutes, ");
            sbH.append(i6);
            sbH.append(" seconds, and ");
            sbH.append(j);
            sbH.append(" nanoseconds overflows a Long");
            throw new IllegalArgumentException(sbH.toString());
        }
    }

    public static final int b(int i, int i2) {
        long j = (((long) i) * 12) + ((long) i2);
        if (-2147483648L <= j && j <= 2147483647L) {
            return (int) j;
        }
        j.x(wa.d(i, i2, "The total number of months in ", " years and ", " months overflows an Int"));
        return 0;
    }
}
