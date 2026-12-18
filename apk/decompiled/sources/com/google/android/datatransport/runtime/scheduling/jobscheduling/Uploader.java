package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.ProtoEncoderDoNotUse;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.firebase.encoders.proto.ProtobufEncoder;
import defpackage.f;
import defpackage.p;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class Uploader {
    public final Context a;
    public final BackendRegistry b;
    public final EventStore c;
    public final WorkScheduler d;
    public final Executor e;
    public final SynchronizationGuard f;
    public final Clock g;
    public final Clock h;
    public final ClientHealthMetricsStore i;

    public Uploader(Context context, BackendRegistry backendRegistry, EventStore eventStore, WorkScheduler workScheduler, Executor executor, SynchronizationGuard synchronizationGuard, Clock clock, Clock clock2, ClientHealthMetricsStore clientHealthMetricsStore) {
        this.a = context;
        this.b = backendRegistry;
        this.c = eventStore;
        this.d = workScheduler;
        this.e = executor;
        this.f = synchronizationGuard;
        this.g = clock;
        this.h = clock2;
        this.i = clientHealthMetricsStore;
    }

    public final void a(final TransportContext transportContext, int i) {
        BackendResponse backendResponseA;
        TransportBackend transportBackendC = this.b.c(transportContext.b());
        BackendResponse.e(0L);
        final long j = 0;
        while (true) {
            final int i2 = 0;
            SynchronizationGuard.CriticalSection criticalSection = new SynchronizationGuard.CriticalSection(this) { // from class: kd
                public final /* synthetic */ Uploader g;

                {
                    this.g = this;
                }

                @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                public final Object l() {
                    int i3 = i2;
                    TransportContext transportContext2 = transportContext;
                    Uploader uploader = this.g;
                    switch (i3) {
                        case 0:
                            return Boolean.valueOf(uploader.c.y1(transportContext2));
                        default:
                            return uploader.c.V(transportContext2);
                    }
                }
            };
            SynchronizationGuard synchronizationGuard = this.f;
            if (!((Boolean) synchronizationGuard.c(criticalSection)).booleanValue()) {
                final Uploader uploader = this;
                final TransportContext transportContext2 = transportContext;
                synchronizationGuard.c(new SynchronizationGuard.CriticalSection() { // from class: md
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object l() {
                        Uploader uploader2 = this.f;
                        uploader2.c.c1(uploader2.g.a() + j, transportContext2);
                        return null;
                    }
                });
                return;
            }
            final int i3 = 1;
            final Iterable iterable = (Iterable) synchronizationGuard.c(new SynchronizationGuard.CriticalSection(this) { // from class: kd
                public final /* synthetic */ Uploader g;

                {
                    this.g = this;
                }

                @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                public final Object l() {
                    int i4 = i3;
                    TransportContext transportContext3 = transportContext;
                    Uploader uploader2 = this.g;
                    switch (i4) {
                        case 0:
                            return Boolean.valueOf(uploader2.c.y1(transportContext3));
                        default:
                            return uploader2.c.V(transportContext3);
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (transportBackendC == null) {
                Logging.a(transportContext, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                backendResponseA = BackendResponse.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PersistedEvent) it.next()).a());
                }
                if (transportContext.c() != null) {
                    ClientHealthMetricsStore clientHealthMetricsStore = this.i;
                    Objects.requireNonNull(clientHealthMetricsStore);
                    ClientMetrics clientMetrics = (ClientMetrics) synchronizationGuard.c(new f(16, clientHealthMetricsStore));
                    EventInternal.Builder builderA = EventInternal.a();
                    builderA.f(this.g.a());
                    builderA.h(this.h.a());
                    builderA.g("GDT_CLIENT_METRICS");
                    Encoding encoding = new Encoding("proto");
                    clientMetrics.getClass();
                    ProtobufEncoder protobufEncoder = ProtoEncoderDoNotUse.a;
                    protobufEncoder.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        protobufEncoder.a(clientMetrics, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    builderA.e(new EncodedPayload(encoding, byteArrayOutputStream.toByteArray()));
                    arrayList.add(transportBackendC.b(builderA.b()));
                }
                BackendRequest.Builder builderA2 = BackendRequest.a();
                builderA2.b(arrayList);
                builderA2.c(transportContext.c());
                backendResponseA = transportBackendC.a(builderA2.a());
            }
            if (backendResponseA.c() == BackendResponse.Status.g) {
                final Uploader uploader2 = this;
                final TransportContext transportContext3 = transportContext;
                synchronizationGuard.c(new SynchronizationGuard.CriticalSection() { // from class: ld
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object l() {
                        Uploader uploader3 = this.f;
                        EventStore eventStore = uploader3.c;
                        eventStore.H1(iterable);
                        eventStore.c1(uploader3.g.a() + j, transportContext3);
                        return null;
                    }
                });
                uploader2.d.b(transportContext3, i + 1, true);
                return;
            }
            Uploader uploader3 = this;
            TransportContext transportContext4 = transportContext;
            synchronizationGuard.c(new p(uploader3, 4, iterable));
            if (backendResponseA.c() == BackendResponse.Status.f) {
                long jMax = Math.max(j, backendResponseA.b());
                if (transportContext4.c() != null) {
                    synchronizationGuard.c(new f(18, uploader3));
                }
                j = jMax;
            } else if (backendResponseA.c() == BackendResponse.Status.i) {
                HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strH = ((PersistedEvent) it2.next()).a().h();
                    if (map.containsKey(strH)) {
                        map.put(strH, Integer.valueOf(((Integer) map.get(strH)).intValue() + 1));
                    } else {
                        map.put(strH, 1);
                    }
                }
                synchronizationGuard.c(new p(uploader3, 5, map));
            }
            this = uploader3;
            transportContext = transportContext4;
        }
    }
}
