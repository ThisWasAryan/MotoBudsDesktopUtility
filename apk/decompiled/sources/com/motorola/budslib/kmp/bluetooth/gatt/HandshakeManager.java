package com.motorola.budslib.kmp.bluetooth.gatt;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.handshake.MippHandshakeHandler;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import defpackage.l0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/HandshakeManager;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class HandshakeManager {
    public final CommonBluetoothDevice a;
    public final l0 b;
    public final AtomicBoolean c;
    public MippHandshakeHandler d;

    public HandshakeManager(CommonBluetoothDevice commonBluetoothDevice, l0 l0Var) {
        commonBluetoothDevice.getClass();
        this.a = commonBluetoothDevice;
        this.b = l0Var;
        this.c = new AtomicBoolean(false);
    }
}
