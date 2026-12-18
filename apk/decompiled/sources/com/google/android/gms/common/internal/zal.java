package com.google.android.gms.common.internal;

import android.util.SparseIntArray;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zal {
    public final SparseIntArray a = new SparseIntArray();
    public final GoogleApiAvailabilityLight b;

    public zal(GoogleApiAvailability googleApiAvailability) {
        Preconditions.f(googleApiAvailability);
        this.b = googleApiAvailability;
    }
}
