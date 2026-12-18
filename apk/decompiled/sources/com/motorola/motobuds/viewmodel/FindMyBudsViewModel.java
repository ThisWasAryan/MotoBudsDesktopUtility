package com.motorola.motobuds.viewmodel;

import android.bluetooth.BluetoothDevice;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.metrics.BudsStats;
import dagger.hilt.android.lifecycle.HiltViewModel;
import defpackage.e3;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/viewmodel/FindMyBudsViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class FindMyBudsViewModel extends ViewModel {
    public DeviceClientImpl g;
    public BudsStats h;
    public final MutableLiveData i;
    public final MutableLiveData j;
    public BluetoothDevice k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/viewmodel/FindMyBudsViewModel$Companion;", "", "", "FIND_BUD_LEFT", "I", "FIND_BUD_RIGHT", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Inject
    public FindMyBudsViewModel() {
        Boolean bool = Boolean.FALSE;
        this.i = new MutableLiveData(bool);
        this.j = new MutableLiveData(bool);
    }

    public final void o(int i) {
        String address;
        MutableLiveData mutableLiveData = this.i;
        MutableLiveData mutableLiveData2 = this.j;
        if (i == 1) {
            Boolean bool = (Boolean) mutableLiveData.d();
            mutableLiveData.k(Boolean.valueOf(!(bool != null ? bool.booleanValue() : false)));
        } else if (i == 2) {
            Boolean bool2 = (Boolean) mutableLiveData2.d();
            mutableLiveData2.k(Boolean.valueOf(!(bool2 != null ? bool2.booleanValue() : false)));
        }
        Object objD = mutableLiveData.d();
        Boolean bool3 = Boolean.TRUE;
        boolean zA = Intrinsics.a(objD, bool3);
        boolean zA2 = Intrinsics.a(mutableLiveData2.d(), bool3);
        boolean z = Logger.a;
        e3.s(zA ? 1 : 0, zA2 ? 1 : 0, "leftFindState: ", " rightFindState: ", Logger.Companion.a());
        BluetoothDevice bluetoothDevice = this.k;
        if (bluetoothDevice == null || (address = bluetoothDevice.getAddress()) == null) {
            return;
        }
        DeviceClientImpl deviceClientImpl = this.g;
        if (deviceClientImpl == null) {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
        deviceClientImpl.G(address, zA, zA2);
        if (zA || zA2) {
            CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new FindMyBudsViewModel$findMyDevice$1$1(this, address, null), 2);
        }
    }
}
