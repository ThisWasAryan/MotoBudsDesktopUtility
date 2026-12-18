package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import defpackage.h9;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class EncodedPayload {
    public final Encoding a;
    public final byte[] b;

    public EncodedPayload(Encoding encoding, byte[] bArr) {
        if (encoding == null) {
            h9.l("encoding is null");
            throw null;
        }
        if (bArr == null) {
            h9.l("bytes is null");
            throw null;
        }
        this.a = encoding;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncodedPayload)) {
            return false;
        }
        EncodedPayload encodedPayload = (EncodedPayload) obj;
        if (this.a.equals(encodedPayload.a)) {
            return Arrays.equals(this.b, encodedPayload.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
