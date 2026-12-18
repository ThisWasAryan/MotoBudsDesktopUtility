package com.motorola.budslib.kmp.bluetooth.gatt;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import defpackage.k0;
import defpackage.y5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/ConnectionStateMachine;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ConnectionStateMachine {
    public final k0 a;
    public ConnectionState b = ConnectionState.Disconnected.a;

    public ConnectionStateMachine(k0 k0Var) {
        this.a = k0Var;
    }

    public final BudsBluetoothTransport.State a() {
        ConnectionState connectionState = this.b;
        if (connectionState.equals(ConnectionState.Disconnected.a)) {
            return BudsBluetoothTransport.State.f;
        }
        if (connectionState.equals(ConnectionState.Connecting.a)) {
            return BudsBluetoothTransport.State.g;
        }
        if (connectionState.equals(ConnectionState.Connected.a)) {
            return BudsBluetoothTransport.State.h;
        }
        y5.d();
        return null;
    }

    public final synchronized void b(ConnectionState connectionState, int i) {
        if (!this.b.equals(connectionState)) {
            BudsLogger.a("AndroidBudsGattTransport", "State transition: " + this.b + " -> " + connectionState + " with status: " + i);
            this.b = connectionState;
            this.a.invoke(a(), Integer.valueOf(i));
        }
    }
}
