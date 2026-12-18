package com.google.android.datatransport;

import defpackage.h9;
import defpackage.l;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class Encoding {
    public final String a;

    public Encoding(String str) {
        if (str != null) {
            this.a = str;
        } else {
            h9.l("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Encoding)) {
            return false;
        }
        return this.a.equals(((Encoding) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return l.p(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
