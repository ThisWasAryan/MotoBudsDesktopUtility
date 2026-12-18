package com.google.android.gms.common;

import com.google.android.gms.internal.common.zzag;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzz {
    public String a = null;
    public long b = -1;
    public zzag c = zzag.n();
    public zzag d = zzag.n();

    public final void a() {
        if (this.a == null) {
            j.m("packageName must be defined");
            return;
        }
        if (this.b < 0) {
            j.m("minimumStampedVersionNumber must be greater than or equal to 0");
        } else if (this.c.isEmpty() && this.d.isEmpty()) {
            j.m("Either orderedTestCerts or orderedProdCerts must have at least one cert");
        }
    }
}
