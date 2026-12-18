package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;
import defpackage.l;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class SipHashFunction extends AbstractHashFunction implements Serializable {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SipHasher extends AbstractStreamingHasher {
    }

    public final boolean equals(Object obj) {
        return (obj instanceof SipHashFunction) && 0 == 0 && 0 == 0;
    }

    public final int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ 0) ^ 0)) ^ 0) ^ 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hashing.sipHash");
        sb.append(0);
        sb.append("");
        sb.append(0);
        sb.append("(");
        sb.append(0L);
        sb.append(", ");
        return l.i(0L, ")", sb);
    }
}
