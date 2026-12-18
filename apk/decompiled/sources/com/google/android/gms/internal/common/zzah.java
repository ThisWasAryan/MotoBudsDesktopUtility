package com.google.android.gms.internal.common;

import defpackage.h9;
import defpackage.wa;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@NullMarked
public final class zzah {
    public static void a(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                h9.l(wa.e(i2, "at index "));
                return;
            }
        }
    }
}
