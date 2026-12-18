package com.motorola.motobuds.leaudio;

import android.app.Service;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_LeaRepairingService extends Service implements GeneratedComponentManagerHolder {
    public volatile ServiceComponentManager f;
    public final Object g = new Object();
    public boolean h = false;

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        if (this.f == null) {
            synchronized (this.g) {
                try {
                    if (this.f == null) {
                        this.f = new ServiceComponentManager(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f.d();
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.h) {
            this.h = true;
            ((LeaRepairingService_GeneratedInjector) d()).d((LeaRepairingService) this);
        }
        super.onCreate();
    }
}
