package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class HashAccumulator {
    public int a;

    public final void a(Object obj) {
        this.a = (31 * this.a) + (obj == null ? 0 : obj.hashCode());
    }
}
