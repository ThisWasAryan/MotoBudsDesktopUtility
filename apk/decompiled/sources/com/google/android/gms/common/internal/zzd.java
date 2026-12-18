package com.google.android.gms.common.internal;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class zzd extends zzac {
    public BaseGmsClient k;
    public final int l;

    public zzd(BaseGmsClient baseGmsClient, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
        this.k = baseGmsClient;
        this.l = i;
    }
}
