package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class id implements Runnable {
    public final /* synthetic */ Uploader f;
    public final /* synthetic */ TransportContext g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Runnable i;

    public /* synthetic */ id(Uploader uploader, TransportContext transportContext, int i, Runnable runnable) {
        this.f = uploader;
        this.g = transportContext;
        this.h = i;
        this.i = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final TransportContext transportContext = this.g;
        final int i = this.h;
        Runnable runnable = this.i;
        final Uploader uploader = this.f;
        SynchronizationGuard synchronizationGuard = uploader.f;
        try {
            EventStore eventStore = uploader.c;
            Objects.requireNonNull(eventStore);
            synchronizationGuard.c(new f(17, eventStore));
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) uploader.a.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                synchronizationGuard.c(new SynchronizationGuard.CriticalSection() { // from class: jd
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object l() {
                        uploader.d.a(transportContext, i + 1);
                        return null;
                    }
                });
            } else {
                uploader.a(transportContext, i);
            }
        } catch (SynchronizationException unused) {
            uploader.d.a(transportContext, i + 1);
        } finally {
            runnable.run();
        }
    }
}
