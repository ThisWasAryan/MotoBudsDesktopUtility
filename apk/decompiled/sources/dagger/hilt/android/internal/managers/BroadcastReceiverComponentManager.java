package dagger.hilt.android.internal.managers;

import android.content.ComponentCallbacks2;
import android.content.Context;
import dagger.hilt.android.internal.Contexts;
import dagger.hilt.internal.GeneratedComponentManager;
import defpackage.y5;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class BroadcastReceiverComponentManager {
    public static Object a(Context context) {
        ComponentCallbacks2 componentCallbacks2A = Contexts.a(context.getApplicationContext());
        boolean z = componentCallbacks2A instanceof GeneratedComponentManager;
        Class<?> cls = componentCallbacks2A.getClass();
        if (z) {
            return ((GeneratedComponentManager) componentCallbacks2A).d();
        }
        y5.p(cls, "Hilt BroadcastReceiver must be attached to an @HiltAndroidApp Application. Found: ");
        return null;
    }
}
