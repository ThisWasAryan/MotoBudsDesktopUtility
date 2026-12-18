package com.motorola.motobuds.data;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/GestureOffSettings;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class GestureOffSettings {
    public final int a;
    public int b;
    public int c;

    public GestureOffSettings(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GestureOffSettings)) {
            return false;
        }
        GestureOffSettings gestureOffSettings = (GestureOffSettings) obj;
        return this.a == gestureOffSettings.a && this.b == gestureOffSettings.b && this.c == gestureOffSettings.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return this.a + "|" + this.b + "|" + this.c;
    }
}
