package com.motorola.motobuds.metrics;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.BudsMetricsEntity;
import com.motorola.buds.core.database.entities.FirmwareEntity;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.UserFeedbackAction;
import com.motorola.budslib.kmp.sdk.constant.configs.CrystalTalkConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.SpatialAudioConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.dolby.DolbyUtil;
import com.motorola.motobuds.dolby.contract.State;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.reflect.SystemProperties;
import defpackage.e3;
import defpackage.j;
import java.util.HashMap;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/metrics/BudsStats;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsStats {
    public static final String h;
    public final Context a;
    public final BudsFeatureManager b;
    public BudsDatabaseManager c;
    public DeviceClientImpl d;
    public MotoBudsPreferencesManager e;
    public DolbyUtil f;
    public final ContextScope g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/metrics/BudsStats$Companion;", "", "", "TAG", "Ljava/lang/String;", "PROJECT", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        h = Logger.Companion.a();
    }

    public BudsStats(Context context, BudsFeatureManager budsFeatureManager) {
        budsFeatureManager.getClass();
        this.a = context;
        this.b = budsFeatureManager;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        JobImpl jobImplA = JobKt.a();
        defaultIoScheduler.getClass();
        this.g = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA));
    }

    public static void b(Attributes attributes, String str) {
        Log.d(h, "incrementBudsMetricCount: " + attributes);
        BudsCore.Companion.a().a().i(attributes, str);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0239  */
    /* JADX WARN: Code duplicated, block: B:103:0x0244  */
    /* JADX WARN: Code duplicated, block: B:105:0x024e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0256  */
    /* JADX WARN: Code duplicated, block: B:110:0x025d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0269  */
    /* JADX WARN: Code duplicated, block: B:115:0x0276  */
    /* JADX WARN: Code duplicated, block: B:117:0x027c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0283  */
    /* JADX WARN: Code duplicated, block: B:121:0x0290  */
    /* JADX WARN: Code duplicated, block: B:122:0x0296  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:133:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:137:0x02db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:140:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:142:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:144:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:149:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x010f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0116  */
    /* JADX WARN: Code duplicated, block: B:44:0x0159  */
    /* JADX WARN: Code duplicated, block: B:46:0x016b  */
    /* JADX WARN: Code duplicated, block: B:47:0x016d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0177  */
    /* JADX WARN: Code duplicated, block: B:53:0x018f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0194  */
    /* JADX WARN: Code duplicated, block: B:58:0x0199  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:89:0x0203  */
    /* JADX WARN: Code duplicated, block: B:91:0x020a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0227  */
    /* JADX WARN: Code duplicated, block: B:94:0x022a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0230  */
    /* JADX WARN: Code duplicated, block: B:99:0x0233  */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x020a, please report this as an issue */
    public final Object a(BluetoothDevice bluetoothDevice, ContinuationImpl continuationImpl) {
        BudsStats$getBudsData$1 budsStats$getBudsData$1;
        BluetoothDevice bluetoothDevice2;
        BudsMetricsEntity budsMetricsEntity;
        BudsEntity budsEntity;
        BudsDatabaseManager budsDatabaseManager;
        Object objB;
        BluetoothDevice bluetoothDevice3;
        BudsMetricsEntity budsMetricsEntity2;
        BudsEntity budsEntity2;
        DeviceClientImpl deviceClientImpl;
        ToggleConfigs toggleConfigsA;
        int i;
        BudsDatabaseManager budsDatabaseManager2;
        Object objD;
        BudsMetricsEntity budsMetricsEntity3;
        BluetoothDevice bluetoothDevice4;
        Context context;
        DolbyUtil.STATUS status;
        DolbyUtil dolbyUtil;
        String brEdrAddress;
        DeviceClientImpl deviceClientImpl2;
        SpatialAudioConfig spatialAudioConfigZ;
        int i2;
        boolean z;
        Integer num;
        Integer num2;
        DeviceClientImpl deviceClientImpl3;
        CrystalTalkConfig crystalTalkConfigP;
        MotoBudsPreferencesManager motoBudsPreferencesManager;
        MotoBudsPreferencesManager motoBudsPreferencesManager2;
        String address;
        Integer num3;
        Integer num4;
        String modelId;
        int i3;
        BluetoothDevice bluetoothDevice5 = bluetoothDevice;
        if (continuationImpl instanceof BudsStats$getBudsData$1) {
            budsStats$getBudsData$1 = (BudsStats$getBudsData$1) continuationImpl;
            int i4 = budsStats$getBudsData$1.n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                budsStats$getBudsData$1.n = i4 - Integer.MIN_VALUE;
            } else {
                budsStats$getBudsData$1 = new BudsStats$getBudsData$1(this, continuationImpl);
            }
        } else {
            budsStats$getBudsData$1 = new BudsStats$getBudsData$1(this, continuationImpl);
        }
        Object objP = budsStats$getBudsData$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i5 = budsStats$getBudsData$1.n;
        String str = h;
        if (i5 == 0) {
            ResultKt.b(objP);
            Log.d(str, "getBudsData: " + bluetoothDevice5);
            String address2 = bluetoothDevice5.getAddress();
            address2.getClass();
            budsStats$getBudsData$1.i = bluetoothDevice5;
            budsStats$getBudsData$1.n = 1;
            objP = BudsCore.Companion.a().e.a.a.p(address2, budsStats$getBudsData$1);
            if (objP != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i5 == 1) {
            bluetoothDevice5 = budsStats$getBudsData$1.i;
            ResultKt.b(objP);
        } else {
            if (i5 == 2) {
                budsMetricsEntity = budsStats$getBudsData$1.j;
                bluetoothDevice2 = budsStats$getBudsData$1.i;
                ResultKt.b(objP);
                budsEntity = (BudsEntity) objP;
                budsDatabaseManager = this.c;
                if (budsDatabaseManager != null) {
                    Intrinsics.f("mBudsDatabaseManager");
                    throw null;
                }
                String address3 = bluetoothDevice2.getAddress();
                address3.getClass();
                budsStats$getBudsData$1.i = bluetoothDevice2;
                budsStats$getBudsData$1.j = budsMetricsEntity;
                budsStats$getBudsData$1.k = budsEntity;
                budsStats$getBudsData$1.n = 3;
                objB = budsDatabaseManager.b(address3, budsStats$getBudsData$1);
                if (objB != coroutineSingletons) {
                    bluetoothDevice3 = bluetoothDevice2;
                    budsMetricsEntity2 = budsMetricsEntity;
                    budsEntity2 = budsEntity;
                    objP = objB;
                    Log.d(str, "getBudsData: savedBudsEntity " + budsEntity2);
                    Log.d(str, "getBudsData: savedFirmwareEntity " + ((FirmwareEntity) objP));
                    if (budsEntity2 == null) {
                        return null;
                    }
                    budsMetricsEntity2.updateFromBudsEntity(budsEntity2);
                    deviceClientImpl = this.d;
                    if (deviceClientImpl == null) {
                        Intrinsics.f("mTwsBudsManager");
                        throw null;
                    }
                    String address4 = bluetoothDevice3.getAddress();
                    address4.getClass();
                    toggleConfigsA = deviceClientImpl.A(address4);
                    budsMetricsEntity2.setLeftDoubleTapAction(toggleConfigsA.b[1]);
                    budsMetricsEntity2.setRightDoubleTapAction(toggleConfigsA.c[1]);
                    budsMetricsEntity2.setLeftTripleTapAction(toggleConfigsA.b[r12]);
                    budsMetricsEntity2.setRightTripleTapAction(toggleConfigsA.c[2]);
                    budsMetricsEntity2.setLeftLongTapAction(toggleConfigsA.b[3]);
                    budsMetricsEntity2.setRightLongTapAction(toggleConfigsA.c[3]);
                    if (this.b.f(budsEntity2.getModelId(), BudsFeature.LIVE_TRANSLATION, null)) {
                        if (new Integer(toggleConfigsA.b[6]).intValue() == 18) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        e3.y("getBudsData: live_translation: ", i, str);
                        budsDatabaseManager2 = this.c;
                        if (budsDatabaseManager2 == null) {
                            Intrinsics.f("mBudsDatabaseManager");
                            throw null;
                        }
                        String address5 = bluetoothDevice3.getAddress();
                        address5.getClass();
                        budsStats$getBudsData$1.i = bluetoothDevice3;
                        budsStats$getBudsData$1.j = budsMetricsEntity2;
                        budsStats$getBudsData$1.k = budsEntity2;
                        budsStats$getBudsData$1.n = 4;
                        objD = budsDatabaseManager2.a.d(address5, i, budsStats$getBudsData$1);
                        if (objD != coroutineSingletons) {
                            objD = Unit.a;
                        }
                        if (objD != coroutineSingletons) {
                            budsMetricsEntity3 = budsMetricsEntity2;
                            bluetoothDevice4 = bluetoothDevice3;
                        }
                    }
                    if (this.f != null) {
                        Intrinsics.f("mDolbyUtil");
                        throw null;
                    }
                    context = this.a;
                    if (DolbyUtil.a(context) == null) {
                        status = DolbyUtil.STATUS.f;
                    } else {
                        status = DolbyUtil.STATUS.f;
                    }
                    dolbyUtil = this.f;
                    if (dolbyUtil != null) {
                        Intrinsics.f("mDolbyUtil");
                        throw null;
                    }
                    brEdrAddress = budsMetricsEntity2.getBrEdrAddress();
                    brEdrAddress.getClass();
                    deviceClientImpl2 = dolbyUtil.a;
                    if (deviceClientImpl2 != null) {
                        Intrinsics.f("mTwsBudsManager");
                        throw null;
                    }
                    spatialAudioConfigZ = deviceClientImpl2.z(brEdrAddress);
                    if (spatialAudioConfigZ != null) {
                        Log.d(DolbyUtil.b, "getBudsConfig: SpatialAudio " + spatialAudioConfigZ.b + " ");
                        i2 = spatialAudioConfigZ.b;
                    } else {
                        i2 = -1;
                    }
                    if (i2 == 1) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        num = new Integer(1);
                    } else {
                        num = new Integer(0);
                    }
                    budsMetricsEntity2.setSpatialAudioSupport(num);
                    if (z) {
                        if (State.m(State.a(context))) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                        }
                        num2 = new Integer(i3);
                    } else {
                        num2 = new Integer(-1);
                    }
                    budsMetricsEntity2.setSpatialAudio(num2);
                    deviceClientImpl3 = this.d;
                    if (deviceClientImpl3 != null) {
                        Intrinsics.f("mTwsBudsManager");
                        throw null;
                    }
                    String address6 = bluetoothDevice3.getAddress();
                    address6.getClass();
                    crystalTalkConfigP = deviceClientImpl3.p(address6);
                    if (crystalTalkConfigP != null) {
                        return budsMetricsEntity2;
                    }
                    motoBudsPreferencesManager = this.e;
                    if (motoBudsPreferencesManager != null) {
                        Intrinsics.f("mMotoBudsPreferencesManager");
                        throw null;
                    }
                    motoBudsPreferencesManager.p();
                    motoBudsPreferencesManager2 = this.e;
                    if (motoBudsPreferencesManager2 != null) {
                        Intrinsics.f("mMotoBudsPreferencesManager");
                        throw null;
                    }
                    address = bluetoothDevice3.getAddress();
                    address.getClass();
                    if (motoBudsPreferencesManager2.a(address)) {
                        num3 = new Integer(1);
                    } else {
                        num3 = new Integer(0);
                    }
                    budsMetricsEntity2.setCrystalTalk(num3);
                    if (crystalTalkConfigP.b == 1) {
                        Set set = Utils.a;
                        String str2 = SystemProperties.a;
                        if (Boolean.parseBoolean(SystemProperties.Companion.a("persist.mot_bt.phone_audio_crystal_talk", "false"))) {
                            modelId = budsEntity2.getModelId();
                            MotoBudsModel.Companion companion = MotoBudsModel.i;
                            if (Intrinsics.a(modelId, "XT2441-1")) {
                                num4 = new Integer(1);
                            } else {
                                num4 = new Integer(0);
                            }
                        } else {
                            num4 = new Integer(0);
                        }
                    } else {
                        num4 = new Integer(0);
                    }
                    budsMetricsEntity2.setCrystalTalkSup(num4);
                    return budsMetricsEntity2;
                }
                return coroutineSingletons;
            }
            if (i5 == 3) {
                budsEntity2 = budsStats$getBudsData$1.k;
                budsMetricsEntity2 = budsStats$getBudsData$1.j;
                bluetoothDevice3 = budsStats$getBudsData$1.i;
                ResultKt.b(objP);
                Log.d(str, "getBudsData: savedBudsEntity " + budsEntity2);
                Log.d(str, "getBudsData: savedFirmwareEntity " + ((FirmwareEntity) objP));
                if (budsEntity2 == null) {
                    return null;
                }
                budsMetricsEntity2.updateFromBudsEntity(budsEntity2);
                deviceClientImpl = this.d;
                if (deviceClientImpl == null) {
                    Intrinsics.f("mTwsBudsManager");
                    throw null;
                }
                String address7 = bluetoothDevice3.getAddress();
                address7.getClass();
                toggleConfigsA = deviceClientImpl.A(address7);
                budsMetricsEntity2.setLeftDoubleTapAction(toggleConfigsA.b[1]);
                budsMetricsEntity2.setRightDoubleTapAction(toggleConfigsA.c[1]);
                budsMetricsEntity2.setLeftTripleTapAction(toggleConfigsA.b[r12]);
                budsMetricsEntity2.setRightTripleTapAction(toggleConfigsA.c[2]);
                budsMetricsEntity2.setLeftLongTapAction(toggleConfigsA.b[3]);
                budsMetricsEntity2.setRightLongTapAction(toggleConfigsA.c[3]);
                if (this.b.f(budsEntity2.getModelId(), BudsFeature.LIVE_TRANSLATION, null)) {
                    if (new Integer(toggleConfigsA.b[6]).intValue() == 18) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    e3.y("getBudsData: live_translation: ", i, str);
                    budsDatabaseManager2 = this.c;
                    if (budsDatabaseManager2 == null) {
                        Intrinsics.f("mBudsDatabaseManager");
                        throw null;
                    }
                    String address8 = bluetoothDevice3.getAddress();
                    address8.getClass();
                    budsStats$getBudsData$1.i = bluetoothDevice3;
                    budsStats$getBudsData$1.j = budsMetricsEntity2;
                    budsStats$getBudsData$1.k = budsEntity2;
                    budsStats$getBudsData$1.n = 4;
                    objD = budsDatabaseManager2.a.d(address8, i, budsStats$getBudsData$1);
                    if (objD != coroutineSingletons) {
                        objD = Unit.a;
                    }
                    if (objD != coroutineSingletons) {
                        budsMetricsEntity3 = budsMetricsEntity2;
                        bluetoothDevice4 = bluetoothDevice3;
                    }
                    return coroutineSingletons;
                }
                if (this.f != null) {
                    Intrinsics.f("mDolbyUtil");
                    throw null;
                }
                context = this.a;
                if (DolbyUtil.a(context) == null && DolbyUtil.c(context, DolbyUtil.b(context))) {
                    State.f(context);
                    HashMap map = State.c;
                    if (map == null || map.size() == 0) {
                        State.f(context);
                    }
                    if (!State.m(State.d)) {
                        status = DolbyUtil.STATUS.f;
                    } else if (State.m(State.a(context))) {
                        status = (State.e(context) && State.d(context)) ? DolbyUtil.STATUS.i : DolbyUtil.STATUS.h;
                    } else {
                        status = DolbyUtil.STATUS.g;
                    }
                } else {
                    status = DolbyUtil.STATUS.f;
                }
                dolbyUtil = this.f;
                if (dolbyUtil != null) {
                    Intrinsics.f("mDolbyUtil");
                    throw null;
                }
                brEdrAddress = budsMetricsEntity2.getBrEdrAddress();
                brEdrAddress.getClass();
                deviceClientImpl2 = dolbyUtil.a;
                if (deviceClientImpl2 != null) {
                    Intrinsics.f("mTwsBudsManager");
                    throw null;
                }
                spatialAudioConfigZ = deviceClientImpl2.z(brEdrAddress);
                if (spatialAudioConfigZ != null) {
                    Log.d(DolbyUtil.b, "getBudsConfig: SpatialAudio " + spatialAudioConfigZ.b + " ");
                    i2 = spatialAudioConfigZ.b;
                } else {
                    i2 = -1;
                }
                if (i2 == 1 || status == DolbyUtil.STATUS.f) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    num = new Integer(1);
                } else {
                    num = new Integer(0);
                }
                budsMetricsEntity2.setSpatialAudioSupport(num);
                if (z) {
                    if (State.m(State.a(context)) || !State.h(context)) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                    num2 = new Integer(i3);
                } else {
                    num2 = new Integer(-1);
                }
                budsMetricsEntity2.setSpatialAudio(num2);
                deviceClientImpl3 = this.d;
                if (deviceClientImpl3 != null) {
                    Intrinsics.f("mTwsBudsManager");
                    throw null;
                }
                String address9 = bluetoothDevice3.getAddress();
                address9.getClass();
                crystalTalkConfigP = deviceClientImpl3.p(address9);
                if (crystalTalkConfigP != null) {
                    return budsMetricsEntity2;
                }
                motoBudsPreferencesManager = this.e;
                if (motoBudsPreferencesManager != null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                motoBudsPreferencesManager.p();
                motoBudsPreferencesManager2 = this.e;
                if (motoBudsPreferencesManager2 != null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                address = bluetoothDevice3.getAddress();
                address.getClass();
                if (motoBudsPreferencesManager2.a(address)) {
                    num3 = new Integer(1);
                } else {
                    num3 = new Integer(0);
                }
                budsMetricsEntity2.setCrystalTalk(num3);
                if (crystalTalkConfigP.b == 1) {
                    Set set2 = Utils.a;
                    String str3 = SystemProperties.a;
                    if (Boolean.parseBoolean(SystemProperties.Companion.a("persist.mot_bt.phone_audio_crystal_talk", "false"))) {
                        modelId = budsEntity2.getModelId();
                        MotoBudsModel.Companion companion2 = MotoBudsModel.i;
                        if (Intrinsics.a(modelId, "XT2441-1")) {
                            num4 = new Integer(1);
                        } else {
                            num4 = new Integer(0);
                        }
                    } else {
                        num4 = new Integer(0);
                    }
                } else {
                    num4 = new Integer(0);
                }
                budsMetricsEntity2.setCrystalTalkSup(num4);
                return budsMetricsEntity2;
            }
            if (i5 != 4) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            budsEntity2 = budsStats$getBudsData$1.k;
            budsMetricsEntity3 = budsStats$getBudsData$1.j;
            bluetoothDevice4 = budsStats$getBudsData$1.i;
            ResultKt.b(objP);
        }
        bluetoothDevice3 = bluetoothDevice4;
        budsMetricsEntity2 = budsMetricsEntity3;
        if (this.f != null) {
            Intrinsics.f("mDolbyUtil");
            throw null;
        }
        context = this.a;
        if (DolbyUtil.a(context) == null) {
            status = DolbyUtil.STATUS.f;
        } else {
            status = DolbyUtil.STATUS.f;
        }
        dolbyUtil = this.f;
        if (dolbyUtil != null) {
            Intrinsics.f("mDolbyUtil");
            throw null;
        }
        brEdrAddress = budsMetricsEntity2.getBrEdrAddress();
        brEdrAddress.getClass();
        deviceClientImpl2 = dolbyUtil.a;
        if (deviceClientImpl2 != null) {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
        spatialAudioConfigZ = deviceClientImpl2.z(brEdrAddress);
        if (spatialAudioConfigZ != null) {
            Log.d(DolbyUtil.b, "getBudsConfig: SpatialAudio " + spatialAudioConfigZ.b + " ");
            i2 = spatialAudioConfigZ.b;
        } else {
            i2 = -1;
        }
        if (i2 == 1) {
            z = false;
        } else {
            z = false;
        }
        if (z) {
            num = new Integer(1);
        } else {
            num = new Integer(0);
        }
        budsMetricsEntity2.setSpatialAudioSupport(num);
        if (z) {
            if (State.m(State.a(context))) {
                i3 = 0;
            } else {
                i3 = 0;
            }
            num2 = new Integer(i3);
        } else {
            num2 = new Integer(-1);
        }
        budsMetricsEntity2.setSpatialAudio(num2);
        deviceClientImpl3 = this.d;
        if (deviceClientImpl3 != null) {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
        String address10 = bluetoothDevice3.getAddress();
        address10.getClass();
        crystalTalkConfigP = deviceClientImpl3.p(address10);
        if (crystalTalkConfigP != null) {
            return budsMetricsEntity2;
        }
        motoBudsPreferencesManager = this.e;
        if (motoBudsPreferencesManager != null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        motoBudsPreferencesManager.p();
        motoBudsPreferencesManager2 = this.e;
        if (motoBudsPreferencesManager2 != null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        address = bluetoothDevice3.getAddress();
        address.getClass();
        if (motoBudsPreferencesManager2.a(address)) {
            num3 = new Integer(1);
        } else {
            num3 = new Integer(0);
        }
        budsMetricsEntity2.setCrystalTalk(num3);
        if (crystalTalkConfigP.b == 1) {
            Set set3 = Utils.a;
            String str4 = SystemProperties.a;
            if (Boolean.parseBoolean(SystemProperties.Companion.a("persist.mot_bt.phone_audio_crystal_talk", "false"))) {
                modelId = budsEntity2.getModelId();
                MotoBudsModel.Companion companion3 = MotoBudsModel.i;
                if (Intrinsics.a(modelId, "XT2441-1")) {
                    num4 = new Integer(1);
                } else {
                    num4 = new Integer(0);
                }
            } else {
                num4 = new Integer(0);
            }
        } else {
            num4 = new Integer(0);
        }
        budsMetricsEntity2.setCrystalTalkSup(num4);
        return budsMetricsEntity2;
        BudsMetricsEntity budsMetricsEntityA = (BudsMetricsEntity) objP;
        if (budsMetricsEntityA == null) {
            BudsMetricsEntity.INSTANCE.getClass();
            budsMetricsEntityA = BudsMetricsEntity.Companion.a("");
        }
        BudsDatabaseManager budsDatabaseManager3 = this.c;
        if (budsDatabaseManager3 == null) {
            Intrinsics.f("mBudsDatabaseManager");
            throw null;
        }
        String address11 = bluetoothDevice5.getAddress();
        address11.getClass();
        budsStats$getBudsData$1.i = bluetoothDevice5;
        budsStats$getBudsData$1.j = budsMetricsEntityA;
        budsStats$getBudsData$1.n = 2;
        Object objA = budsDatabaseManager3.a(address11, budsStats$getBudsData$1);
        if (objA != coroutineSingletons) {
            bluetoothDevice2 = bluetoothDevice5;
            budsMetricsEntity = budsMetricsEntityA;
            objP = objA;
            budsEntity = (BudsEntity) objP;
            budsDatabaseManager = this.c;
            if (budsDatabaseManager != null) {
                Intrinsics.f("mBudsDatabaseManager");
                throw null;
            }
            String address12 = bluetoothDevice2.getAddress();
            address12.getClass();
            budsStats$getBudsData$1.i = bluetoothDevice2;
            budsStats$getBudsData$1.j = budsMetricsEntity;
            budsStats$getBudsData$1.k = budsEntity;
            budsStats$getBudsData$1.n = 3;
            objB = budsDatabaseManager.b(address12, budsStats$getBudsData$1);
            if (objB != coroutineSingletons) {
                bluetoothDevice3 = bluetoothDevice2;
                budsMetricsEntity2 = budsMetricsEntity;
                budsEntity2 = budsEntity;
                objP = objB;
                Log.d(str, "getBudsData: savedBudsEntity " + budsEntity2);
                Log.d(str, "getBudsData: savedFirmwareEntity " + ((FirmwareEntity) objP));
                if (budsEntity2 == null) {
                    return null;
                }
                budsMetricsEntity2.updateFromBudsEntity(budsEntity2);
                deviceClientImpl = this.d;
                if (deviceClientImpl == null) {
                    Intrinsics.f("mTwsBudsManager");
                    throw null;
                }
                String address13 = bluetoothDevice3.getAddress();
                address13.getClass();
                toggleConfigsA = deviceClientImpl.A(address13);
                budsMetricsEntity2.setLeftDoubleTapAction(toggleConfigsA.b[1]);
                budsMetricsEntity2.setRightDoubleTapAction(toggleConfigsA.c[1]);
                budsMetricsEntity2.setLeftTripleTapAction(toggleConfigsA.b[r12]);
                budsMetricsEntity2.setRightTripleTapAction(toggleConfigsA.c[2]);
                budsMetricsEntity2.setLeftLongTapAction(toggleConfigsA.b[3]);
                budsMetricsEntity2.setRightLongTapAction(toggleConfigsA.c[3]);
                if (this.b.f(budsEntity2.getModelId(), BudsFeature.LIVE_TRANSLATION, null)) {
                    if (new Integer(toggleConfigsA.b[6]).intValue() == 18) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    e3.y("getBudsData: live_translation: ", i, str);
                    budsDatabaseManager2 = this.c;
                    if (budsDatabaseManager2 == null) {
                        Intrinsics.f("mBudsDatabaseManager");
                        throw null;
                    }
                    String address14 = bluetoothDevice3.getAddress();
                    address14.getClass();
                    budsStats$getBudsData$1.i = bluetoothDevice3;
                    budsStats$getBudsData$1.j = budsMetricsEntity2;
                    budsStats$getBudsData$1.k = budsEntity2;
                    budsStats$getBudsData$1.n = 4;
                    objD = budsDatabaseManager2.a.d(address14, i, budsStats$getBudsData$1);
                    if (objD != coroutineSingletons) {
                        objD = Unit.a;
                    }
                    if (objD != coroutineSingletons) {
                        budsMetricsEntity3 = budsMetricsEntity2;
                        bluetoothDevice4 = bluetoothDevice3;
                        bluetoothDevice3 = bluetoothDevice4;
                        budsMetricsEntity2 = budsMetricsEntity3;
                    }
                }
                if (this.f != null) {
                    Intrinsics.f("mDolbyUtil");
                    throw null;
                }
                context = this.a;
                if (DolbyUtil.a(context) == null) {
                    status = DolbyUtil.STATUS.f;
                } else {
                    status = DolbyUtil.STATUS.f;
                }
                dolbyUtil = this.f;
                if (dolbyUtil != null) {
                    Intrinsics.f("mDolbyUtil");
                    throw null;
                }
                brEdrAddress = budsMetricsEntity2.getBrEdrAddress();
                brEdrAddress.getClass();
                deviceClientImpl2 = dolbyUtil.a;
                if (deviceClientImpl2 != null) {
                    Intrinsics.f("mTwsBudsManager");
                    throw null;
                }
                spatialAudioConfigZ = deviceClientImpl2.z(brEdrAddress);
                if (spatialAudioConfigZ != null) {
                    Log.d(DolbyUtil.b, "getBudsConfig: SpatialAudio " + spatialAudioConfigZ.b + " ");
                    i2 = spatialAudioConfigZ.b;
                } else {
                    i2 = -1;
                }
                if (i2 == 1) {
                    z = false;
                } else {
                    z = false;
                }
                if (z) {
                    num = new Integer(1);
                } else {
                    num = new Integer(0);
                }
                budsMetricsEntity2.setSpatialAudioSupport(num);
                if (z) {
                    if (State.m(State.a(context))) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                    }
                    num2 = new Integer(i3);
                } else {
                    num2 = new Integer(-1);
                }
                budsMetricsEntity2.setSpatialAudio(num2);
                deviceClientImpl3 = this.d;
                if (deviceClientImpl3 != null) {
                    Intrinsics.f("mTwsBudsManager");
                    throw null;
                }
                String address15 = bluetoothDevice3.getAddress();
                address15.getClass();
                crystalTalkConfigP = deviceClientImpl3.p(address15);
                if (crystalTalkConfigP != null) {
                    return budsMetricsEntity2;
                }
                motoBudsPreferencesManager = this.e;
                if (motoBudsPreferencesManager != null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                motoBudsPreferencesManager.p();
                motoBudsPreferencesManager2 = this.e;
                if (motoBudsPreferencesManager2 != null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                address = bluetoothDevice3.getAddress();
                address.getClass();
                if (motoBudsPreferencesManager2.a(address)) {
                    num3 = new Integer(1);
                } else {
                    num3 = new Integer(0);
                }
                budsMetricsEntity2.setCrystalTalk(num3);
                if (crystalTalkConfigP.b == 1) {
                    Set set4 = Utils.a;
                    String str5 = SystemProperties.a;
                    if (Boolean.parseBoolean(SystemProperties.Companion.a("persist.mot_bt.phone_audio_crystal_talk", "false"))) {
                        modelId = budsEntity2.getModelId();
                        MotoBudsModel.Companion companion4 = MotoBudsModel.i;
                        if (Intrinsics.a(modelId, "XT2441-1")) {
                            num4 = new Integer(1);
                        } else {
                            num4 = new Integer(0);
                        }
                    } else {
                        num4 = new Integer(0);
                    }
                } else {
                    num4 = new Integer(0);
                }
                budsMetricsEntity2.setCrystalTalkSup(num4);
                return budsMetricsEntity2;
            }
        }
        return coroutineSingletons;
    }

    public final void c(UserFeedbackAction userFeedbackAction) {
        BuildersKt.c(this.g, null, null, new BudsStats$setUserReviewActionSelection$1(userFeedbackAction, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(BluetoothDevice bluetoothDevice, ContinuationImpl continuationImpl) {
        BudsStats$syncBudsData$1 budsStats$syncBudsData$1;
        if (continuationImpl instanceof BudsStats$syncBudsData$1) {
            budsStats$syncBudsData$1 = (BudsStats$syncBudsData$1) continuationImpl;
            int i = budsStats$syncBudsData$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                budsStats$syncBudsData$1.k = i - Integer.MIN_VALUE;
            } else {
                budsStats$syncBudsData$1 = new BudsStats$syncBudsData$1(this, continuationImpl);
            }
        } else {
            budsStats$syncBudsData$1 = new BudsStats$syncBudsData$1(this, continuationImpl);
        }
        Object objA = budsStats$syncBudsData$1.i;
        Object obj = CoroutineSingletons.f;
        int i2 = budsStats$syncBudsData$1.k;
        String str = h;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(objA);
            Log.d(str, "syncBudsData: " + bluetoothDevice);
            if (bluetoothDevice != null) {
                budsStats$syncBudsData$1.k = 1;
                objA = a(bluetoothDevice, budsStats$syncBudsData$1);
                if (objA != obj) {
                }
                return obj;
            }
            return unit;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.b(objA);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(objA);
        BudsMetricsEntity budsMetricsEntity = (BudsMetricsEntity) objA;
        Log.d(str, "syncBudsData: " + budsMetricsEntity);
        if (budsMetricsEntity != null) {
            BudsDatabaseManager budsDatabaseManager = BudsCore.Companion.a().e;
            budsStats$syncBudsData$1.k = 2;
            if (budsDatabaseManager.f(budsMetricsEntity, budsStats$syncBudsData$1) == obj) {
                return obj;
            }
        }
        return unit;
    }
}
