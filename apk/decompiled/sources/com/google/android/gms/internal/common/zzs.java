package com.google.android.gms.internal.common;

import defpackage.j;
import defpackage.wa;
import defpackage.y5;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@NullMarked
public final class zzs {
    public static void a(int i, int i2) {
        String strA;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strA = zzy.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    j.x(wa.e(i2, "negative size: "));
                    return;
                }
                strA = zzy.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static void b(int i, int i2) {
        if (i < 0 || i > i2) {
            y5.q(d("index", i, i2));
        }
    }

    public static void c(int i, int i2, int i3) {
        String strD;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strD = d("start index", i, i3);
            } else {
                strD = (i2 < 0 || i2 > i3) ? d("end index", i2, i3) : zzy.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strD);
        }
    }

    public static String d(String str, int i, int i2) {
        if (i < 0) {
            return zzy.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return zzy.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        j.x(wa.e(i2, "negative size: "));
        return null;
    }
}
