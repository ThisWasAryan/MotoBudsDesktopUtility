package com.motorola.budslib.kmp.protocol;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/protocol/Pdu;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class Pdu {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Pdu.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals((byte[]) null, (byte[]) null);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return l.k("Pdu(opCode=0, type=0, result=0, length=0, seqNum=0, payload=", Arrays.toString((byte[]) null), ")");
    }
}
