package androidx.core.util;

import androidx.annotation.RestrictTo;
import defpackage.h9;
import defpackage.j;
import defpackage.yb;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class Preconditions {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        j.x(str);
    }

    public static void b(float f, String str) {
        if (Float.isNaN(f)) {
            j.x(str.concat(" must not be NaN"));
        } else if (Float.isInfinite(f)) {
            j.x(str.concat(" must not be infinite"));
        }
    }

    public static void c(String str, int i, int i2, int i3) {
        if (i < i2) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too low)");
        }
        if (i <= i3) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too high)");
    }

    public static void d(int i) {
        if (i >= 0) {
            return;
        }
        yb.g();
    }

    public static void e(int i, String str) {
        if (i >= 0) {
            return;
        }
        j.x(str);
    }

    public static void f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        h9.l(str);
    }
}
