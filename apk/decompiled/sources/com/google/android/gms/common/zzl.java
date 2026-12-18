package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzl extends zzj {
    public static final WeakReference n = new WeakReference(null);
    public WeakReference m;

    public zzl(byte[] bArr) {
        super(bArr);
        this.m = n;
    }

    public abstract byte[] K5();

    @Override // com.google.android.gms.common.zzj
    public final byte[] g() {
        byte[] bArrK5;
        synchronized (this) {
            try {
                bArrK5 = (byte[]) this.m.get();
                if (bArrK5 == null) {
                    bArrK5 = K5();
                    this.m = new WeakReference(bArrK5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrK5;
    }
}
