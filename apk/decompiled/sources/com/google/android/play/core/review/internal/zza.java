package com.google.android.play.core.review.internal;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class zza implements IInterface {
    public final IBinder k;

    public zza(IBinder iBinder) {
        this.k = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.k;
    }
}
