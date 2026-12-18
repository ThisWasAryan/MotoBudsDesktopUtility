package com.motorola.otalib.platform;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/platform/AndroidNetworkMonitor;", "Lcom/motorola/otalib/platform/INetworkMonitor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class AndroidNetworkMonitor implements INetworkMonitor {
    public final NetworkMonitor a;

    public AndroidNetworkMonitor(Context context) {
        this.a = new NetworkMonitor(context);
    }

    public final boolean a() {
        ConnectivityManager connectivityManager = this.a.a;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            return networkCapabilities.hasCapability(12);
        }
        return false;
    }

    public final boolean b() {
        ConnectivityManager connectivityManager = this.a.a;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        return !(networkCapabilities != null ? networkCapabilities.hasCapability(11) : true);
    }

    public final boolean c() {
        ConnectivityManager connectivityManager = this.a.a;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            return networkCapabilities.hasTransport(1);
        }
        return false;
    }
}
