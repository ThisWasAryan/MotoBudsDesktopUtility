package com.motorola.budslib.kmp.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/models/GestureTutorialResult;", "Lcom/motorola/budslib/kmp/models/BudsEvent;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class GestureTutorialResult extends BudsEvent {
    public final int a;
    public final int b;
    public final int c;

    public GestureTutorialResult(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GestureTutorialResult)) {
            return false;
        }
        GestureTutorialResult gestureTutorialResult = (GestureTutorialResult) obj;
        return this.a == gestureTutorialResult.a && this.b == gestureTutorialResult.b && this.c == gestureTutorialResult.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return wa.g(wa.h(this.a, this.b, "GestureTutorialResult(toggleIndex=", ", toggleConfig=", ", result="), this.c, ")");
    }
}
