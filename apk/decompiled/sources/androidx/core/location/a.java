package androidx.core.location;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ LocationManagerCompat.PreRGnssStatusTransport g;
    public final /* synthetic */ Executor h;

    public /* synthetic */ a(LocationManagerCompat.PreRGnssStatusTransport preRGnssStatusTransport, Executor executor, int i) {
        this.f = 0;
        this.g = preRGnssStatusTransport;
        this.h = executor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                LocationManagerCompat.PreRGnssStatusTransport preRGnssStatusTransport = this.g;
                if (preRGnssStatusTransport.b == this.h) {
                    preRGnssStatusTransport.a.getClass();
                    break;
                }
                break;
            case 1:
                LocationManagerCompat.PreRGnssStatusTransport preRGnssStatusTransport2 = this.g;
                if (preRGnssStatusTransport2.b == this.h) {
                    preRGnssStatusTransport2.a.getClass();
                    break;
                }
                break;
            default:
                LocationManagerCompat.PreRGnssStatusTransport preRGnssStatusTransport3 = this.g;
                if (preRGnssStatusTransport3.b == this.h) {
                    preRGnssStatusTransport3.a.getClass();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a(LocationManagerCompat.PreRGnssStatusTransport preRGnssStatusTransport, Executor executor, int i, byte b) {
        this.f = i;
        this.g = preRGnssStatusTransport;
        this.h = executor;
    }
}
