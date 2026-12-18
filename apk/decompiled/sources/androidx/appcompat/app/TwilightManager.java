package androidx.appcompat.app;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class TwilightManager {
    public static TwilightManager d;
    public final Context a;
    public final LocationManager b;
    public final TwilightState c = new TwilightState();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class TwilightState {
        public boolean a;
        public long b;
    }

    public TwilightManager(Context context, LocationManager locationManager) {
        this.a = context;
        this.b = locationManager;
    }
}
