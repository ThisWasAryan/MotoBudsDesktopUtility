package com.motorola.budslib.kmp.bluetooth.gatt;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionState;", "", "Disconnected", "Connecting", "Connected", "Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionState$Connected;", "Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionState$Connecting;", "Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionState$Disconnected;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface ConnectionState {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionState$Connected;", "Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionState;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Connected implements ConnectionState {
        public static final Connected a = new Connected();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionState$Connecting;", "Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionState;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Connecting implements ConnectionState {
        public static final Connecting a = new Connecting();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionState$Disconnected;", "Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionState;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Disconnected implements ConnectionState {
        public static final Disconnected a = new Disconnected();
    }
}
