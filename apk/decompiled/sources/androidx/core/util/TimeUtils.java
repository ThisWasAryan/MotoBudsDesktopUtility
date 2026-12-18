package androidx.core.util;

import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class TimeUtils {
    public static final Object a = new Object();
    public static char[] b = new char[24];

    public static int a(long j) {
        char c;
        int i;
        int i2;
        int i3;
        if (b.length < 0) {
            b = new char[0];
        }
        char[] cArr = b;
        if (j == 0) {
            cArr[0] = '0';
            return 1;
        }
        if (j > 0) {
            c = '+';
        } else {
            j = -j;
            c = '-';
        }
        int i4 = (int) (j % 1000);
        int iFloor = (int) Math.floor(j / 1000);
        if (iFloor > 86400) {
            i = iFloor / 86400;
            iFloor -= 86400 * i;
        } else {
            i = 0;
        }
        if (iFloor > 3600) {
            i2 = iFloor / 3600;
            iFloor -= i2 * 3600;
        } else {
            i2 = 0;
        }
        if (iFloor > 60) {
            int i5 = iFloor / 60;
            iFloor -= i5 * 60;
            i3 = i5;
        } else {
            i3 = 0;
        }
        cArr[0] = c;
        int iB = b(cArr, i, 'd', 1, false, 0);
        int iB2 = b(cArr, i2, 'h', iB, iB != 1, 0);
        int iB3 = b(cArr, i3, 'm', iB2, iB2 != 1, 0);
        int iB4 = b(cArr, i4, 'm', b(cArr, iFloor, 's', iB3, iB3 != 1, 0), true, 0);
        cArr[iB4] = 's';
        return iB4 + 1;
    }

    public static int b(char[] cArr, int i, char c, int i2, boolean z, int i3) {
        int i4;
        if (!z && i <= 0) {
            return i2;
        }
        if ((!z || i3 < 3) && i <= 99) {
            i4 = i2;
        } else {
            int i5 = i / 100;
            cArr[i2] = (char) (i5 + 48);
            i4 = i2 + 1;
            i -= i5 * 100;
        }
        if ((z && i3 >= 2) || i > 9 || i2 != i4) {
            int i6 = i / 10;
            cArr[i4] = (char) (i6 + 48);
            i4++;
            i -= i6 * 10;
        }
        cArr[i4] = (char) (i + 48);
        cArr[i4 + 1] = c;
        return i4 + 2;
    }
}
