package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.wa;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaa extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public zzaa(long j, long j2, int i, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbI = wa.i(j, "Pos: ", ", limit: ");
        sbI.append(j2);
        sbI.append(", len: ");
        sbI.append(i);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbI.toString()), indexOutOfBoundsException);
    }

    public zzaa(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }
}
