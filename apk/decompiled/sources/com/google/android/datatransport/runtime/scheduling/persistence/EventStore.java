package com.google.android.datatransport.runtime.scheduling.persistence;

import androidx.annotation.WorkerThread;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@WorkerThread
public interface EventStore extends Closeable {
    void B(Iterable iterable);

    void H1(Iterable iterable);

    Iterable V(TransportContext transportContext);

    void c1(long j, TransportContext transportContext);

    PersistedEvent j1(TransportContext transportContext, EventInternal eventInternal);

    Iterable k0();

    int m();

    long o1(TransportContext transportContext);

    boolean y1(TransportContext transportContext);
}
