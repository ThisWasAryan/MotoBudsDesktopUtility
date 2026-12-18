package dagger.hilt.android.internal.managers;

import android.app.Application;
import android.app.Service;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.components.ServiceComponent;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceComponentManager implements GeneratedComponentManager<Object> {
    public final Service f;
    public ServiceComponent g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @EntryPoint
    @InstallIn
    public interface ServiceComponentBuilderEntryPoint {
        ServiceComponentBuilder b();
    }

    public ServiceComponentManager(Service service) {
        this.f = service;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        if (this.g == null) {
            Service service = this.f;
            Application application = service.getApplication();
            Preconditions.a(application instanceof GeneratedComponentManager, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s", application.getClass());
            ServiceComponentBuilder serviceComponentBuilderB = ((ServiceComponentBuilderEntryPoint) EntryPoints.a(application, ServiceComponentBuilderEntryPoint.class)).b();
            serviceComponentBuilderB.a(service);
            this.g = serviceComponentBuilderB.build();
        }
        return this.g;
    }
}
