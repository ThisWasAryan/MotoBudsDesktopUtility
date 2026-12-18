package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import defpackage.h9;
import defpackage.j;
import defpackage.yb;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class TransportImpl<T> implements Transport<T> {
    public final TransportContext a;
    public final Encoding b;
    public final h9 c;
    public final TransportRuntime d;

    public TransportImpl(TransportContext transportContext, Encoding encoding, h9 h9Var, TransportRuntime transportRuntime) {
        this.a = transportContext;
        this.b = encoding;
        this.c = h9Var;
        this.d = transportRuntime;
    }

    @Override // com.google.android.datatransport.Transport
    public final void a(Event event) {
        yb ybVar = new yb(11);
        AutoValue_SendRequest.Builder builder = new AutoValue_SendRequest.Builder();
        TransportContext transportContext = this.a;
        if (transportContext == null) {
            h9.l("Null transportContext");
            return;
        }
        builder.a = transportContext;
        builder.c = event;
        builder.b = "FCM_CLIENT_EVENT_LOGGING";
        builder.d = this.c;
        builder.e = this.b;
        String strConcat = builder.e == null ? "".concat(" encoding") : "";
        if (!strConcat.isEmpty()) {
            j.m("Missing required properties:".concat(strConcat));
            return;
        }
        TransportContext transportContext2 = builder.a;
        String str = builder.b;
        Event event2 = builder.c;
        h9 h9Var = builder.d;
        Encoding encoding = builder.e;
        TransportRuntime transportRuntime = this.d;
        Scheduler scheduler = transportRuntime.c;
        Priority priorityC = event2.c();
        transportContext2.getClass();
        TransportContext.Builder builderA = TransportContext.a();
        builderA.b(transportContext2.b());
        builderA.d(priorityC);
        ((AutoValue_TransportContext.Builder) builderA).b = transportContext2.c();
        TransportContext transportContextA = builderA.a();
        AutoValue_EventInternal.Builder builder2 = (AutoValue_EventInternal.Builder) EventInternal.a();
        builder2.d = Long.valueOf(transportRuntime.a.a());
        builder2.e = Long.valueOf(transportRuntime.b.a());
        builder2.g(str);
        builder2.c = new EncodedPayload(encoding, (byte[]) h9Var.apply(event2.b()));
        builder2.b = event2.a();
        scheduler.a(transportContextA, builder2.b(), ybVar);
    }
}
