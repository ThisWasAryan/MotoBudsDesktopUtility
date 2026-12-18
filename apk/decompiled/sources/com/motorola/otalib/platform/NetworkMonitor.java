package com.motorola.otalib.platform;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/platform/NetworkMonitor;", "", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class NetworkMonitor {
    public final ConnectivityManager a;
    public final MutableStateFlow b;
    public final StateFlow c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/otalib/platform/NetworkMonitor$Companion;", "", "", "SOFTBANK_APN_NAME", "Ljava/lang/String;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public NetworkMonitor(Context context) {
        Object systemService = context.getSystemService("connectivity");
        systemService.getClass();
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        this.a = connectivityManager;
        Object systemService2 = context.getSystemService("phone");
        systemService2.getClass();
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(Boolean.valueOf(networkCapabilities != null ? networkCapabilities.hasCapability(12) : false));
        this.b = mutableStateFlowA;
        this.c = mutableStateFlowA;
    }
}
