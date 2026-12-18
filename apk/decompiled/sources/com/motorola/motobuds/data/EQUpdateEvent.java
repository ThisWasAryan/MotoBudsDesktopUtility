package com.motorola.motobuds.data;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/EQUpdateEvent;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class EQUpdateEvent {
    public final String a;
    public final int b;
    public final int c;

    public EQUpdateEvent(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EQUpdateEvent)) {
            return false;
        }
        EQUpdateEvent eQUpdateEvent = (EQUpdateEvent) obj;
        return this.a.equals(eQUpdateEvent.a) && this.b == eQUpdateEvent.b && this.c == eQUpdateEvent.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return wa.g(e3.q("EQUpdateEvent(mac=", this.b, this.a, ", eqState=", ", changeId="), this.c, ")");
    }
}
