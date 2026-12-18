package com.google.android.gms.common.api;

import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class BooleanResult implements Result {
    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof BooleanResult) {
            throw null;
        }
        return false;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return null;
    }

    public final int hashCode() {
        throw null;
    }
}
