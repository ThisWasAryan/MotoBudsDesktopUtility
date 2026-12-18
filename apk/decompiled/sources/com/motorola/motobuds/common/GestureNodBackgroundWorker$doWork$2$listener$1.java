package com.motorola.motobuds.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.BudsStateListener;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/common/GestureNodBackgroundWorker$doWork$2$listener$1", "Lcom/motorola/budslib/kmp/sdk/BudsStateListener;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class GestureNodBackgroundWorker$doWork$2$listener$1 implements BudsStateListener {
    public final GestureNodBackgroundWorker$doWork$2$listener$1 a = this;
    public final /* synthetic */ GestureNodBackgroundWorker b;
    public final /* synthetic */ CancellableContinuationImpl c;
    public final /* synthetic */ String d;

    public GestureNodBackgroundWorker$doWork$2$listener$1(GestureNodBackgroundWorker gestureNodBackgroundWorker, CancellableContinuationImpl cancellableContinuationImpl, String str) {
        this.b = gestureNodBackgroundWorker;
        this.c = cancellableContinuationImpl;
        this.d = str;
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
    public final void b(CommonBluetoothDevice commonBluetoothDevice, BudsInfo budsInfo) {
        commonBluetoothDevice.getClass();
        budsInfo.getClass();
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
    public final void g(CommonBluetoothDevice commonBluetoothDevice) {
        commonBluetoothDevice.getClass();
        String str = commonBluetoothDevice.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        GestureNodBackgroundWorker gestureNodBackgroundWorker = this.b;
        BuildersKt.c(CoroutineScopeKt.a(gestureNodBackgroundWorker.f), null, null, new GestureNodBackgroundWorker$doWork$2$listener$1$onReady$1(this.c, this.d, this, gestureNodBackgroundWorker, str2, null), 3);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
    public final void j(CommonBluetoothDevice commonBluetoothDevice, int i, int i2) {
        commonBluetoothDevice.getClass();
    }
}
