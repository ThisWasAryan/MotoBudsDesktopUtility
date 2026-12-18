package com.motorola.motobuds.appfunctions;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.metrics.BudsStats;
import java.util.ArrayList;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/appfunctions/TwsBudsInterfaceImpl;", "Lcom/motorola/motobuds/appfunctions/TwsBudsInterface;", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class TwsBudsInterfaceImpl implements TwsBudsInterface {
    public final DeviceClientImpl a;
    public final BluetoothUtils b;
    public final MotoBudsPreferencesManager c;
    public final BudsFeatureManager d;
    public final BudsCore e;
    public final CoroutineScope f;
    public final Context g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/appfunctions/TwsBudsInterfaceImpl$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public TwsBudsInterfaceImpl(DeviceClientImpl deviceClientImpl, BluetoothUtils bluetoothUtils, BudsStats budsStats, MotoBudsPreferencesManager motoBudsPreferencesManager, BudsFeatureManager budsFeatureManager, BudsCore budsCore, CoroutineScope coroutineScope, Context context) {
        deviceClientImpl.getClass();
        bluetoothUtils.getClass();
        budsStats.getClass();
        budsFeatureManager.getClass();
        budsCore.getClass();
        coroutineScope.getClass();
        this.a = deviceClientImpl;
        this.b = bluetoothUtils;
        this.c = motoBudsPreferencesManager;
        this.d = budsFeatureManager;
        this.e = budsCore;
        this.f = coroutineScope;
        this.g = context;
    }

    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final AncConfig a(String str) {
        NoiseConfig noiseConfigE = this.a.e(str);
        if (noiseConfigE == null) {
            return null;
        }
        return new AncConfig(noiseConfigE.b, noiseConfigE.c);
    }

    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final Integer b(String str) {
        EqualiserConfig equaliserConfigQ = this.a.q(str);
        if (equaliserConfigQ == null) {
            return null;
        }
        return Integer.valueOf(equaliserConfigQ.e);
    }

    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final int c(String str) {
        return this.a.n(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final boolean d(String str, String str2) {
        String modelId;
        BudsFeature budsFeature;
        ScanBudsEntity scanBudsEntityG = this.b.g(str);
        DeviceClientImpl deviceClientImpl = this.a;
        if ((scanBudsEntityG != null && (modelId = scanBudsEntityG.getModelId()) != null) || (modelId = deviceClientImpl.u(str).getModelId()) != null) {
            if (!str2.equals("motobuds.eq_preset")) {
                switch (str2.hashCode()) {
                    case -1919030316:
                        if (str2.equals("motobuds.dual_connection_enabled")) {
                            budsFeature = BudsFeature.DUAL_CONNECTION;
                            return this.d.f(modelId, budsFeature, Boolean.valueOf(deviceClientImpl.l(str) == 1));
                        }
                        break;
                    case -1806107761:
                        if (str2.equals("motobuds.volume_boost_enabled")) {
                            budsFeature = BudsFeature.VOLUME_BOOST;
                            return this.d.f(modelId, budsFeature, Boolean.valueOf(deviceClientImpl.l(str) == 1));
                        }
                        break;
                    case -1692247789:
                        if (str2.equals("motobuds.in_ear_detection_enabled")) {
                            budsFeature = BudsFeature.IN_EAR;
                            return this.d.f(modelId, budsFeature, Boolean.valueOf(deviceClientImpl.l(str) == 1));
                        }
                        break;
                    case -1270874522:
                        if (str2.equals("motobuds.crystal_talk_enabled")) {
                            budsFeature = BudsFeature.CRYSTAL_TALK;
                            return this.d.f(modelId, budsFeature, Boolean.valueOf(deviceClientImpl.l(str) == 1));
                        }
                        break;
                    case -272686533:
                        if (str2.equals("motobuds.anc_mode")) {
                            budsFeature = BudsFeature.ACTIVE_NOISE_CANCELLATION;
                            return this.d.f(modelId, budsFeature, Boolean.valueOf(deviceClientImpl.l(str) == 1));
                        }
                        break;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final void e(String str, int i, int i2) {
        this.a.B(str, i, i2);
    }

    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final void f(int i, String str) {
        this.a.F(i, str);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:5:0x000f, B:7:0x0015, B:9:0x001c, B:15:0x0034, B:18:0x003c, B:17:0x0038), top: B:24:0x000f }] */
    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final String g() {
        BluetoothDevice bluetoothDeviceB;
        Object obj;
        BluetoothUtils bluetoothUtils = this.b;
        bluetoothUtils.getClass();
        String strD = BluetoothUtils.d(this.g);
        if (strD != null) {
            try {
                ArrayList arrayListE = bluetoothUtils.e();
                if (arrayListE != null) {
                    int size = arrayListE.size();
                    int i = 0;
                    do {
                        if (i >= size) {
                            obj = null;
                            break;
                        }
                        obj = arrayListE.get(i);
                        i++;
                    } while (!StringsKt.w(((BluetoothDevice) obj).getAddress(), strD, true));
                    bluetoothDeviceB = (BluetoothDevice) obj;
                    if (bluetoothDeviceB == null) {
                        bluetoothDeviceB = bluetoothUtils.b(strD);
                    }
                } else {
                    bluetoothDeviceB = bluetoothUtils.b(strD);
                }
                if (bluetoothUtils.j(bluetoothDeviceB)) {
                    return strD;
                }
            } catch (Exception e) {
                Log.e("TwsBudsInterfaceImpl", "Error checking if active device is Moto Bud: ".concat(strD), e);
                return null;
            }
        }
        return null;
    }

    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final int h(String str, int i, int i2) {
        if (i != 22) {
            return this.a.D(str, i, i2).intValue();
        }
        synchronized (this.c) {
            boolean z = i2 == 1;
            this.c.p();
            this.c.u(str, z);
            try {
                Bundle bundle = new Bundle();
                bundle.putString("address", str);
                bundle.putBoolean("enabled", z);
                this.g.getContentResolver().call(Uri.parse("content://com.motorola.motobuds.crystaltalk.provider"), "crsytalTalkSwitchStatus", (String) null, bundle);
            } catch (Exception e) {
                Log.e("TwsBudsInterfaceImpl", "Error notifying CrystalTalkStatusProvider", e);
            }
        }
        return 0;
    }

    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final int i(int i, String str) {
        boolean zA;
        if (i == 22) {
            synchronized (this.c) {
                this.c.p();
                zA = this.c.a(str);
            }
            return zA ? 1 : 0;
        }
        BudsConfig budsConfigM = this.a.m(i, str);
        Integer numValueOf = budsConfigM == null ? null : Integer.valueOf(budsConfigM.getB());
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final void j(String str, String str2, boolean z) {
        this.e.a().j(str, str2, z);
    }

    @Override // com.motorola.motobuds.appfunctions.TwsBudsInterface
    public final boolean k(String str) {
        InEarStatusConfig inEarStatusConfigW = this.a.w(str);
        return inEarStatusConfigW != null && inEarStatusConfigW.b == 1 && inEarStatusConfigW.c == 1;
    }
}
