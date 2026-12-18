package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.CreationContextFactory_Factory;
import com.google.android.datatransport.runtime.backends.MetadataBackendRegistry_Factory;
import com.google.android.datatransport.runtime.dagger.internal.DoubleCheck;
import com.google.android.datatransport.runtime.dagger.internal.InstanceFactory;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler_Factory;
import com.google.android.datatransport.runtime.scheduling.SchedulingConfigModule_ConfigFactory;
import com.google.android.datatransport.runtime.scheduling.SchedulingModule_WorkSchedulerFactory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_PackageNameFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager_Factory;
import com.google.android.datatransport.runtime.time.TimeModule_EventClockFactory;
import com.google.android.datatransport.runtime.time.TimeModule_UptimeClockFactory;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class DaggerTransportRuntimeComponent extends TransportRuntimeComponent {
    public Provider f;
    public InstanceFactory g;
    public Provider h;
    public SchemaManager_Factory i;
    public Provider j;
    public Provider k;
    public SchedulingModule_WorkSchedulerFactory l;
    public DefaultScheduler_Factory m;
    public Uploader_Factory n;
    public WorkInitializer_Factory o;
    public Provider p;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder implements TransportRuntimeComponent.Builder {
        public Context a;

        public final DaggerTransportRuntimeComponent a() {
            Context context = this.a;
            if (context == null) {
                throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
            }
            DaggerTransportRuntimeComponent daggerTransportRuntimeComponent = new DaggerTransportRuntimeComponent();
            daggerTransportRuntimeComponent.f = DoubleCheck.a(ExecutionModule_ExecutorFactory.InstanceHolder.a);
            InstanceFactory instanceFactory = new InstanceFactory(context);
            daggerTransportRuntimeComponent.g = instanceFactory;
            daggerTransportRuntimeComponent.h = DoubleCheck.a(new MetadataBackendRegistry_Factory(daggerTransportRuntimeComponent.g, new CreationContextFactory_Factory(instanceFactory, TimeModule_EventClockFactory.a(), TimeModule_UptimeClockFactory.a())));
            daggerTransportRuntimeComponent.i = new SchemaManager_Factory(daggerTransportRuntimeComponent.g);
            daggerTransportRuntimeComponent.j = DoubleCheck.a(new EventStoreModule_PackageNameFactory(daggerTransportRuntimeComponent.g));
            daggerTransportRuntimeComponent.k = DoubleCheck.a(new SQLiteEventStore_Factory(TimeModule_EventClockFactory.a(), TimeModule_UptimeClockFactory.a(), daggerTransportRuntimeComponent.i, daggerTransportRuntimeComponent.j));
            SchedulingModule_WorkSchedulerFactory schedulingModule_WorkSchedulerFactory = new SchedulingModule_WorkSchedulerFactory(daggerTransportRuntimeComponent.g, daggerTransportRuntimeComponent.k, new SchedulingConfigModule_ConfigFactory(), TimeModule_UptimeClockFactory.a());
            daggerTransportRuntimeComponent.l = schedulingModule_WorkSchedulerFactory;
            Provider provider = daggerTransportRuntimeComponent.f;
            Provider provider2 = daggerTransportRuntimeComponent.h;
            Provider provider3 = daggerTransportRuntimeComponent.k;
            daggerTransportRuntimeComponent.m = new DefaultScheduler_Factory(provider, provider2, schedulingModule_WorkSchedulerFactory, provider3, provider3);
            InstanceFactory instanceFactory2 = daggerTransportRuntimeComponent.g;
            TimeModule_EventClockFactory timeModule_EventClockFactoryA = TimeModule_EventClockFactory.a();
            TimeModule_UptimeClockFactory timeModule_UptimeClockFactoryA = TimeModule_UptimeClockFactory.a();
            Provider provider4 = daggerTransportRuntimeComponent.k;
            daggerTransportRuntimeComponent.n = new Uploader_Factory(instanceFactory2, provider2, provider3, schedulingModule_WorkSchedulerFactory, provider, provider3, timeModule_EventClockFactoryA, timeModule_UptimeClockFactoryA, provider4);
            daggerTransportRuntimeComponent.o = new WorkInitializer_Factory(daggerTransportRuntimeComponent.f, provider4, daggerTransportRuntimeComponent.l, provider4);
            daggerTransportRuntimeComponent.p = DoubleCheck.a(new TransportRuntime_Factory(TimeModule_EventClockFactory.a(), TimeModule_UptimeClockFactory.a(), daggerTransportRuntimeComponent.m, daggerTransportRuntimeComponent.n, daggerTransportRuntimeComponent.o));
            return daggerTransportRuntimeComponent;
        }
    }

    @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
    public final EventStore a() {
        return (EventStore) this.k.get();
    }

    @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
    public final TransportRuntime c() {
        return (TransportRuntime) this.p.get();
    }
}
