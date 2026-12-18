package com.google.android.gms.common.images;

import com.google.android.gms.common.internal.Asserts;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zab implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Asserts.a("LoadImageRunnable must be executed on the main thread");
        Object obj = ImageManager.a;
        throw null;
    }
}
