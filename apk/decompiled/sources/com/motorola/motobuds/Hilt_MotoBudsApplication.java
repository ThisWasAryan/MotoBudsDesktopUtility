package com.motorola.motobuds;

import android.app.Application;
import com.motorola.motobuds.di.AppModule;
import com.motorola.motobuds.di.DatabaseModule;
import dagger.hilt.android.internal.managers.ApplicationComponentManager;
import dagger.hilt.android.internal.managers.ComponentSupplier;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.internal.GeneratedComponentManagerHolder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_MotoBudsApplication extends Application implements GeneratedComponentManagerHolder {
    public boolean f = false;
    public final ApplicationComponentManager g = new ApplicationComponentManager(new ComponentSupplier() { // from class: com.motorola.motobuds.Hilt_MotoBudsApplication.1
        @Override // dagger.hilt.android.internal.managers.ComponentSupplier
        public final Object get() {
            DaggerMotoBudsApplication_HiltComponents_SingletonC.Builder builder = new DaggerMotoBudsApplication_HiltComponents_SingletonC.Builder();
            ApplicationContextModule applicationContextModule = new ApplicationContextModule(Hilt_MotoBudsApplication.this);
            if (builder.a == null) {
                builder.a = new AppModule();
            }
            if (builder.b == null) {
                builder.b = new DatabaseModule();
            }
            return new DaggerMotoBudsApplication_HiltComponents_SingletonC.SingletonCImpl(builder.a, applicationContextModule, builder.b);
        }
    });

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        return this.g.d();
    }

    @Override // android.app.Application
    public void onCreate() {
        if (!this.f) {
            this.f = true;
            ((MotoBudsApplication_GeneratedInjector) this.g.d()).n((MotoBudsApplication) this);
        }
        super.onCreate();
    }
}
