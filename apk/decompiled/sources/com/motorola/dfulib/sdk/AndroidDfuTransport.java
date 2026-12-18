package com.motorola.dfulib.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import com.motorola.dfulib.server.OtaDfuManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/dfulib/sdk/AndroidDfuTransport;", "Lcom/motorola/dfulib/sdk/DfuTransport;", "Lcom/motorola/budslib/kmp/bluetooth/BudsBluetoothTransport$Listener;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AndroidDfuTransport implements DfuTransport, BudsBluetoothTransport.Listener {
    public final BudsBluetoothTransport a;
    public OtaDfuManager b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[BudsBluetoothTransport.State.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BudsBluetoothTransport.State state = BudsBluetoothTransport.State.f;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public AndroidDfuTransport(BudsBluetoothTransport budsBluetoothTransport) {
        this.a = budsBluetoothTransport;
        budsBluetoothTransport.d(this);
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport.Listener
    public final void a() {
        OtaDfuManager otaDfuManager = this.b;
        if (otaDfuManager != null) {
            otaDfuManager.h(666);
        }
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport.Listener
    public final void b(String str, byte[] bArr) {
        OtaDfuManager otaDfuManager;
        bArr.getClass();
        if ((str == null || str.equals("77777777-7777-7777-7777-777777777777") || str.equals("66666666-6666-6666-6666-666666666666")) && (otaDfuManager = this.b) != null) {
            otaDfuManager.g(bArr);
        }
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport.Listener
    public final void c(BudsBluetoothTransport.State state, int i) {
        int i2;
        OtaDfuManager otaDfuManager;
        state.getClass();
        int iOrdinal = state.ordinal();
        if (iOrdinal != 0) {
            i2 = iOrdinal != 2 ? -1 : 666;
        } else {
            i2 = 444;
        }
        if (i2 == -1 || (otaDfuManager = this.b) == null) {
            return;
        }
        otaDfuManager.h(i2);
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport.Listener
    public final void d(int i, String str) {
        OtaDfuManager otaDfuManager = this.b;
        if (otaDfuManager != null) {
            otaDfuManager.n(i == 0);
        }
    }

    public final int e() {
        return this.a.e() ? 661 : 512;
    }
}
