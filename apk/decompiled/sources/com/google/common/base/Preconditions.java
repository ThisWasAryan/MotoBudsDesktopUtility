package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import defpackage.h9;
import defpackage.j;
import defpackage.wa;
import defpackage.y5;
import defpackage.yb;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Preconditions {
    public static String a(String str, int i, int i2) {
        if (i < 0) {
            return Strings.b("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return Strings.b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        j.x(wa.e(i2, "negative size: "));
        return null;
    }

    public static void b(int i, String str, boolean z) {
        if (z) {
            return;
        }
        j.x(Strings.b(str, Integer.valueOf(i)));
    }

    public static void c(String str, boolean z) {
        if (z) {
            return;
        }
        j.x(str);
    }

    public static void d(boolean z) {
        if (z) {
            return;
        }
        yb.g();
    }

    public static void e(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        j.x(Strings.b(str, obj));
    }

    public static void f(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        j.x(Strings.b(str, obj, obj2));
    }

    public static void g(int i, int i2) {
        String strB;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strB = Strings.b("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    j.x(wa.e(i2, "negative size: "));
                    return;
                }
                strB = Strings.b("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strB);
        }
    }

    public static void h(Object obj, String str) {
        if (obj != null) {
            return;
        }
        h9.l(str);
    }

    public static void i(int i, int i2) {
        if (i < 0 || i > i2) {
            y5.q(a("index", i, i2));
        }
    }

    public static void j(int i, int i2, int i3) {
        String strA;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strA = a("start index", i, i3);
            } else {
                strA = (i2 < 0 || i2 > i3) ? a("end index", i2, i3) : Strings.b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static void k(String str, boolean z) {
        if (z) {
            return;
        }
        j.m(str);
    }

    public static void l(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void m(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        j.m(Strings.b(str, obj));
    }
}
