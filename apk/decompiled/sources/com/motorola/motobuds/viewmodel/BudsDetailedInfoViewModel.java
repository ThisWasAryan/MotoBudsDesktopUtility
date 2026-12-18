package com.motorola.motobuds.viewmodel;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.databinding.Observable;
import androidx.databinding.ObservableField;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.google.gson.Gson;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BatteryDetails;
import com.motorola.buds.core.database.entities.FirmwareEntity;
import com.motorola.buds.core.database.entities.HardwareDetails;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareStateCallback;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.BudsSession;
import com.motorola.budslib.kmp.api.AndroidBudsClient;
import com.motorola.budslib.kmp.models.BudsState;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.proxy.BudsProxy;
import com.motorola.budslib.kmp.sdk.BudsConfigListener;
import com.motorola.budslib.kmp.sdk.BudsStateListener;
import com.motorola.budslib.kmp.sdk.ConfigInfoManager;
import com.motorola.budslib.kmp.sdk.constant.EqualiserBandUnit;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.UserSetEqualiserUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AutoVolumeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BassEnhancementConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BoostVoiceStronglyConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CaseRecordingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ConversationAwarenessConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CrystalTalkConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DangerDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EarCanalConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FindDeviceConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FitConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.GameModeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.HiResConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InCaseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeAudioConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeakageCompensationConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.MaxVolumeProtectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.configs.VolumeBoostConfig;
import com.motorola.budslib.kmp.sdk.constant.infos.BatteryInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChannelIdInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChargeStatus;
import com.motorola.budslib.kmp.sdk.constant.infos.NameInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.budslib.kmp.server.utils.PduParser;
import com.motorola.budslib.kmp.utils.CommonFlow;
import com.motorola.motobuds.BudsListenManager;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.clients.BudsConfigListenerClient;
import com.motorola.motobuds.clients.BudsInitConnectListener;
import com.motorola.motobuds.clients.BudsInitConnectListenerClient;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.BudType;
import com.motorola.motobuds.common.CodecUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.CodecConfigInfo;
import com.motorola.motobuds.data.CodecStatusInfo;
import com.motorola.motobuds.data.EQUpdateEvent;
import com.motorola.motobuds.data.model.BudSide;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.event.EQEventBus;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.DeviceVariation;
import com.motorola.motobuds.metrics.BudsStats;
import com.motorola.motobuds.odf.ODFManager;
import com.motorola.motobuds.reflect.SystemProperties;
import com.motorola.motobuds.repository.GestureRepositoryImpl;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.widget.WidgetUtil;
import dagger.hilt.android.lifecycle.HiltViewModel;
import defpackage.c;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import defpackage.y5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.AbstractPlatformRandom;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel;", "Landroidx/lifecycle/ViewModel;", "Companion", "AncState", "HiResState", "FirmwareCheckState", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SuppressLint({"MissingPermission"})
@SourceDebugExtension
public final class BudsDetailedInfoViewModel extends ViewModel {
    public static final String D1;
    public final MutableLiveData A;
    public final SharedFlowImpl A0;
    public final BudsDetailedInfoViewModel$mBudsInitConnectListener$1 A1;
    public final MutableLiveData B;
    public final SharedFlowImpl B0;
    public final BudsDetailedInfoViewModel$mBudsStateListener$1 B1;
    public final MutableLiveData C;
    public final LinkedHashMap C0;
    public final BudsDetailedInfoViewModel$mBudsConfigListener$1 C1;
    public final MutableLiveData D;
    public final SharedFlowImpl D0;
    public final MutableLiveData E;
    public final MutableLiveData E0;
    public final MutableLiveData F;
    public final MutableLiveData F0;
    public final MutableLiveData G;
    public final SharedFlowImpl G0;
    public final MutableLiveData H;
    public final MutableLiveData H0;
    public final MutableLiveData I;
    public final MutableLiveData I0;
    public final MutableLiveData J;
    public final MutableLiveData J0;
    public final MutableLiveData K;
    public final MutableLiveData K0;
    public final MutableLiveData L;
    public final MutableLiveData L0;
    public final MutableLiveData M;
    public final MutableLiveData M0;
    public final MutableLiveData N;
    public boolean N0;
    public final MutableLiveData O;
    public boolean O0;
    public final MutableLiveData P;
    public int P0;
    public final MutableLiveData Q;
    public boolean Q0;
    public final MutableLiveData R;
    public boolean R0;
    public final MutableLiveData S;
    public FirmwareDevice S0;
    public final MutableLiveData T;
    public boolean T0;
    public final MutableLiveData U;
    public int U0;
    public final MutableLiveData V;
    public int V0;
    public final MutableLiveData W;
    public boolean W0;
    public final MutableLiveData X;
    public boolean X0;
    public final MutableLiveData Y;
    public boolean Y0;
    public final MutableLiveData Z;
    public boolean Z0;
    public final MutableLiveData a0;
    public boolean a1;
    public final MutableLiveData b0;
    public boolean b1;
    public final MutableLiveData c0;
    public Boolean c1;
    public final MutableLiveData d0;
    public FirmwareUpgradeData d1;
    public final MutableLiveData e0;
    public HardwareDetails e1;
    public final MutableLiveData f0;
    public int f1;
    public final Context g;
    public final MutableLiveData g0;
    public final SharedFlow g1;
    public final EQEventBus h;
    public final MutableLiveData h0;
    public final Gson h1;
    public final GestureRepositoryImpl i;
    public final MutableLiveData i0;
    public final MutableLiveData i1;
    public final BudsFeatureManager j;
    public final SharedFlowImpl j0;
    public final SharedFlowImpl j1;
    public final MutableLiveData k;
    public final MutableLiveData k0;
    public final SharedFlowImpl k1;
    public BudsDatabaseManager l;
    public final SharedFlowImpl l0;
    public final MediatorLiveData l1;
    public MotoBudsPreferencesManager m;
    public final MutableLiveData m0;
    public BluetoothDevice m1;
    public DeviceClientImpl n;
    public final MutableLiveData n0;
    public final ObservableField n1;
    public BluetoothUtils o;
    public final MutableLiveData o0;
    public final MutableLiveData o1;
    public ODFManager p;
    public final MutableLiveData p0;
    public final ObservableField p1;
    public BudsListenManager q;
    public final MutableLiveData q0;
    public final MutableStateFlow q1;
    public BudsStats r;
    public final MutableLiveData r0;
    public final StateFlow r1;
    public MotoBudsConnectivityManager s;
    public final MutableLiveData s0;
    public final BudsDetailedInfoViewModel$mOobFirmwareCallback$1 s1;
    public FirmwareController t;
    public final MutableLiveData t0;
    public final MediatorLiveData t1;
    public final MutableLiveData u;
    public final MutableLiveData u0;
    public int u1;
    public final MutableLiveData v;
    public final MutableLiveData v0;
    public final SharedFlowImpl v1;
    public final MutableLiveData w;
    public final MutableLiveData w0;
    public final MutableStateFlow w1;
    public final MutableLiveData x;
    public final MutableLiveData x0;
    public final StateFlow x1;
    public final MutableLiveData y;
    public final MutableLiveData y0;
    public final MutableStateFlow y1;
    public final MutableLiveData z;
    public final MutableLiveData z0;
    public final StateFlow z1;

    /* JADX INFO: renamed from: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$3", f = "BudsDetailedInfoViewModel.kt", l = {718}, m = "invokeSuspend", v = 2)
    final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        /* JADX INFO: renamed from: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$3$1", f = "BudsDetailedInfoViewModel.kt", l = {}, m = "invokeSuspend", v = 2)
        final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends Integer, ? extends Integer>, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object j;
            public final /* synthetic */ BudsDetailedInfoViewModel k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, Continuation continuation) {
                super(2, continuation);
                this.k = budsDetailedInfoViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.k, continuation);
                anonymousClass1.j = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((Pair) obj, (Continuation) obj2);
                Unit unit = Unit.a;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AncState ancState;
                Pair pair = (Pair) this.j;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                ResultKt.b(obj);
                int iIntValue = ((Number) pair.f).intValue();
                int iIntValue2 = ((Number) pair.g).intValue();
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.k;
                int i = budsDetailedInfoViewModel.u1 + 1;
                budsDetailedInfoViewModel.u1 = i;
                MutableLiveData mutableLiveData = budsDetailedInfoViewModel.k;
                DeviceClientImpl deviceClientImplE = budsDetailedInfoViewModel.E();
                String address = budsDetailedInfoViewModel.B().getAddress();
                address.getClass();
                deviceClientImplE.B(address, iIntValue, iIntValue2);
                int i2 = budsDetailedInfoViewModel.u1;
                if (i != i2) {
                    e3.s(i, i2, "Ignoring stale ANC response: req=", ", latest=", BudsDetailedInfoViewModel.D1);
                } else {
                    AncState ancState2 = (AncState) mutableLiveData.d();
                    if (ancState2 == null || ancState2.b != iIntValue2 || (ancState = (AncState) mutableLiveData.d()) == null || ancState.a != iIntValue) {
                        mutableLiveData.k(new AncState(iIntValue, iIntValue2));
                    }
                }
                return Unit.a;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BudsDetailedInfoViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = BudsDetailedInfoViewModel.this;
                Flow flowI = FlowKt.i(budsDetailedInfoViewModel.v1, 200L);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(budsDetailedInfoViewModel, null);
                this.j = 1;
                if (FlowKt.g(flowI, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$AncState;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class AncState {
        public final int a;
        public final int b;

        public AncState(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AncState)) {
                return false;
            }
            AncState ancState = (AncState) obj;
            return this.a == ancState.a && this.b == ancState.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
        }

        public final String toString() {
            return wa.d(this.a, this.b, "AncState(mode=", ", type=", ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "ANC_USER_INPUT_DEBOUNCE_MS", "J", "", "LEFT_EAR_NOT_FIT", "I", "RIGHT_EAR_NOT_FIT", "BOTH_EAR_NOT_FIT", "BUDS_BASE_INACTIVE", "BUDS_BASE_ACTIVE", "BUDS_BASE_ERROR", "DEFAULT_OWN_VOICE_PROGRESS", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$FirmwareCheckState;", "", "Idle", "Checking", "Finished", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$FirmwareCheckState$Checking;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$FirmwareCheckState$Finished;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$FirmwareCheckState$Idle;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static abstract class FirmwareCheckState {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$FirmwareCheckState$Checking;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$FirmwareCheckState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Checking extends FirmwareCheckState {
            public static final Checking a = new Checking();
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$FirmwareCheckState$Finished;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$FirmwareCheckState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* data */ class Finished extends FirmwareCheckState {
            public final boolean a;
            public final String b;

            public Finished(String str, boolean z) {
                this.a = z;
                this.b = str;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Finished)) {
                    return false;
                }
                Finished finished = (Finished) obj;
                return this.a == finished.a && this.b.equals(finished.b);
            }

            public final int hashCode() {
                return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
            }

            public final String toString() {
                return "Finished(isUpdateAvailable=" + this.a + ", macAddress=" + this.b + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$FirmwareCheckState$Idle;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$FirmwareCheckState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Idle extends FirmwareCheckState {
            public static final Idle a = new Idle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState;", "", "Idle", "Enabling", "Disabling", "Failed", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState$Disabling;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState$Enabling;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState$Failed;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState$Idle;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static abstract class HiResState {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState$Disabling;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Disabling extends HiResState {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState$Enabling;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Enabling extends HiResState {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState$Failed;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Failed extends HiResState {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState$Idle;", "Lcom/motorola/motobuds/viewmodel/BudsDetailedInfoViewModel$HiResState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Idle extends HiResState {
        }
    }

    static {
        boolean z = Logger.a;
        D1 = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r12v13, types: [com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsInitConnectListener$1] */
    /* JADX WARN: Type inference failed for: r12v14, types: [com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsStateListener$1] */
    /* JADX WARN: Type inference failed for: r12v15, types: [com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1] */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mOobFirmwareCallback$1] */
    public BudsDetailedInfoViewModel(Context context, EQEventBus eQEventBus, GestureRepositoryImpl gestureRepositoryImpl, BudsFeatureManager budsFeatureManager) {
        eQEventBus.getClass();
        budsFeatureManager.getClass();
        this.g = context;
        this.h = eQEventBus;
        this.i = gestureRepositoryImpl;
        this.j = budsFeatureManager;
        this.k = new MutableLiveData();
        this.u = new MutableLiveData();
        Boolean bool = Boolean.FALSE;
        this.v = new MutableLiveData(bool);
        MutableLiveData mutableLiveData = new MutableLiveData(bool);
        this.w = mutableLiveData;
        Boolean bool2 = Boolean.TRUE;
        this.x = new MutableLiveData(bool2);
        this.y = new MutableLiveData(3);
        this.z = new MutableLiveData(bool2);
        this.A = new MutableLiveData(bool);
        this.B = new MutableLiveData(bool);
        this.C = new MutableLiveData();
        this.D = new MutableLiveData();
        this.E = new MutableLiveData();
        this.F = new MutableLiveData();
        this.G = new MutableLiveData();
        this.H = new MutableLiveData();
        this.I = new MutableLiveData();
        this.J = new MutableLiveData();
        this.K = new MutableLiveData();
        this.L = new MutableLiveData();
        this.M = new MutableLiveData();
        this.N = new MutableLiveData();
        this.O = new MutableLiveData(bool);
        this.P = new MutableLiveData(bool);
        this.Q = new MutableLiveData(bool);
        this.R = new MutableLiveData(bool);
        this.S = new MutableLiveData(bool);
        this.T = new MutableLiveData(bool);
        this.U = new MutableLiveData(bool);
        this.V = new MutableLiveData(bool);
        this.W = new MutableLiveData(bool);
        this.X = new MutableLiveData(bool);
        this.Y = new MutableLiveData(bool);
        this.Z = new MutableLiveData(bool);
        this.a0 = new MutableLiveData(bool);
        this.b0 = new MutableLiveData(bool);
        this.c0 = new MutableLiveData(bool);
        MutableLiveData mutableLiveData2 = new MutableLiveData(bool);
        this.d0 = mutableLiveData2;
        this.e0 = new MutableLiveData(bool);
        this.f0 = new MutableLiveData(bool);
        new MutableLiveData();
        this.g0 = new MutableLiveData();
        this.h0 = new MutableLiveData(bool);
        this.i0 = new MutableLiveData(bool);
        final int i = 1;
        final int i2 = 0;
        this.j0 = SharedFlowKt.b(0, 6);
        this.k0 = new MutableLiveData();
        new MutableLiveData();
        BufferOverflow bufferOverflow = BufferOverflow.g;
        SharedFlowImpl sharedFlowImplA = SharedFlowKt.a(1, 1, bufferOverflow);
        this.l0 = sharedFlowImplA;
        this.m0 = new MutableLiveData(0);
        this.n0 = new MutableLiveData();
        this.o0 = new MutableLiveData();
        this.p0 = new MutableLiveData(1);
        this.q0 = new MutableLiveData(1);
        this.r0 = new MutableLiveData();
        this.s0 = new MutableLiveData(0);
        this.t0 = new MutableLiveData();
        Set set = Utils.a;
        this.u0 = new MutableLiveData(Integer.valueOf(Utils.t() ? 0 : 8));
        new MutableLiveData();
        this.v0 = new MutableLiveData(bool);
        this.w0 = new MutableLiveData(bool);
        this.x0 = new MutableLiveData(bool);
        this.y0 = new MutableLiveData(bool);
        MutableLiveData mutableLiveData3 = new MutableLiveData(null);
        this.z0 = mutableLiveData3;
        this.A0 = SharedFlowKt.b(0, 7);
        this.B0 = SharedFlowKt.b(0, 7);
        this.C0 = new LinkedHashMap();
        this.D0 = SharedFlowKt.b(0, 7);
        this.E0 = new MutableLiveData();
        this.F0 = new MutableLiveData(bool);
        new MutableLiveData(bool);
        this.G0 = SharedFlowKt.b(0, 7);
        this.H0 = new MutableLiveData(bool2);
        this.I0 = new MutableLiveData(bool);
        this.J0 = new MutableLiveData(bool);
        this.K0 = new MutableLiveData(1);
        this.L0 = new MutableLiveData(0);
        final int i3 = 2;
        this.M0 = new MutableLiveData(2);
        this.P0 = -1;
        new MutableLiveData();
        this.f1 = -1;
        this.g1 = FlowKt.b(sharedFlowImplA);
        this.h1 = new Gson();
        this.i1 = new MutableLiveData(new HashMap());
        SharedFlowImpl sharedFlowImplB = SharedFlowKt.b(0, 7);
        this.j1 = sharedFlowImplB;
        this.k1 = sharedFlowImplB;
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.l(mutableLiveData3, new BudsDetailedInfoViewModel$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: s3
            public final /* synthetic */ BudsDetailedInfoViewModel g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:12:0x003a  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                BluetoothAdapter adapter;
                int i4 = i2;
                Unit unit = Unit.a;
                MediatorLiveData mediatorLiveData2 = mediatorLiveData;
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.g;
                switch (i4) {
                    case 0:
                        DangerDetectionConfig dangerDetectionConfig = (DangerDetectionConfig) obj;
                        boolean zF = budsDetailedInfoViewModel.j.f(String.valueOf(budsDetailedInfoViewModel.n1.g), BudsFeature.DANGER_DETECTION, null);
                        if (dangerDetectionConfig == null) {
                            mediatorLiveData2.k(Boolean.valueOf(zF));
                        } else {
                            mediatorLiveData2.k(Boolean.valueOf(zF && dangerDetectionConfig.b == 1));
                        }
                        return unit;
                    case 1:
                        mediatorLiveData2.k(Boolean.valueOf(budsDetailedInfoViewModel.j.f(String.valueOf(budsDetailedInfoViewModel.n1.g), BudsFeature.AUDIO_SHARING, null) && ((Boolean) obj).booleanValue()));
                        return unit;
                    default:
                        Boolean bool3 = (Boolean) obj;
                        boolean zF2 = budsDetailedInfoViewModel.j.f(String.valueOf(budsDetailedInfoViewModel.n1.g), BudsFeature.LE_AUDIO, null);
                        BluetoothUtils bluetoothUtils = budsDetailedInfoViewModel.o;
                        if (bluetoothUtils == null) {
                            Intrinsics.f("mBluetoothUtils");
                            throw null;
                        }
                        if (Build.VERSION.SDK_INT < 33 || (adapter = bluetoothUtils.e.getAdapter()) == null || adapter.isLeAudioSupported() != 10) {
                            String str = SystemProperties.a;
                            if (SystemProperties.Companion.a("ro.bluetooth.leaudio_offload.supported", "false").equals("true") || SystemProperties.Companion.a("ro.bluetooth.leaudio_supported", "false").equals("true") || SystemProperties.Companion.a("bluetooth.profile.bap.unicast.client.enabled", "false").equals("true")) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = true;
                        }
                        boolean z2 = zF2 && z;
                        Log.d("LeAudioSupportCheck", "isSupportedByModel: " + zF2 + ", isSupportedFromBuds: " + bool3 + ", isLeAudioSupportedByPhone: " + z + ", FINAL: " + z2);
                        mediatorLiveData2.k(Boolean.valueOf(z2));
                        return unit;
                }
            }
        }));
        this.l1 = mediatorLiveData;
        ObservableField observableField = new ObservableField("");
        this.n1 = observableField;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this.o1 = mutableLiveData4;
        this.p1 = new ObservableField("");
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(FirmwareCheckState.Idle.a);
        this.q1 = mutableStateFlowA;
        this.r1 = FlowKt.c(mutableStateFlowA);
        this.s1 = new FirmwareStateCallback() { // from class: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mOobFirmwareCallback$1
            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void a(FirmwareDevice firmwareDevice, int i4) {
                firmwareDevice.getClass();
                String str = firmwareDevice.a.a;
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.a;
                if (!Intrinsics.a(str, budsDetailedInfoViewModel.B().getAddress())) {
                    budsDetailedInfoViewModel.D().q(this);
                } else {
                    budsDetailedInfoViewModel.q1.setValue(new BudsDetailedInfoViewModel.FirmwareCheckState.Finished(e3.g(budsDetailedInfoViewModel), false));
                    budsDetailedInfoViewModel.D().q(this);
                }
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void e(FirmwareDevice firmwareDevice, FirmwareUpgradeData firmwareUpgradeData, boolean z) {
                firmwareDevice.getClass();
                String str = firmwareDevice.a.a;
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.a;
                if (!Intrinsics.a(str, budsDetailedInfoViewModel.B().getAddress())) {
                    budsDetailedInfoViewModel.D().q(this);
                    return;
                }
                budsDetailedInfoViewModel.d1 = firmwareUpgradeData;
                budsDetailedInfoViewModel.q1.setValue(new BudsDetailedInfoViewModel.FirmwareCheckState.Finished(e3.g(budsDetailedInfoViewModel), z));
                budsDetailedInfoViewModel.D().q(this);
            }
        };
        final MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        mediatorLiveData2.l(mutableLiveData, new BudsDetailedInfoViewModel$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: s3
            public final /* synthetic */ BudsDetailedInfoViewModel g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:12:0x003a  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                BluetoothAdapter adapter;
                int i4 = i;
                Unit unit = Unit.a;
                MediatorLiveData mediatorLiveData3 = mediatorLiveData2;
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.g;
                switch (i4) {
                    case 0:
                        DangerDetectionConfig dangerDetectionConfig = (DangerDetectionConfig) obj;
                        boolean zF = budsDetailedInfoViewModel.j.f(String.valueOf(budsDetailedInfoViewModel.n1.g), BudsFeature.DANGER_DETECTION, null);
                        if (dangerDetectionConfig == null) {
                            mediatorLiveData3.k(Boolean.valueOf(zF));
                        } else {
                            mediatorLiveData3.k(Boolean.valueOf(zF && dangerDetectionConfig.b == 1));
                        }
                        return unit;
                    case 1:
                        mediatorLiveData3.k(Boolean.valueOf(budsDetailedInfoViewModel.j.f(String.valueOf(budsDetailedInfoViewModel.n1.g), BudsFeature.AUDIO_SHARING, null) && ((Boolean) obj).booleanValue()));
                        return unit;
                    default:
                        Boolean bool3 = (Boolean) obj;
                        boolean zF2 = budsDetailedInfoViewModel.j.f(String.valueOf(budsDetailedInfoViewModel.n1.g), BudsFeature.LE_AUDIO, null);
                        BluetoothUtils bluetoothUtils = budsDetailedInfoViewModel.o;
                        if (bluetoothUtils == null) {
                            Intrinsics.f("mBluetoothUtils");
                            throw null;
                        }
                        if (Build.VERSION.SDK_INT < 33 || (adapter = bluetoothUtils.e.getAdapter()) == null || adapter.isLeAudioSupported() != 10) {
                            String str = SystemProperties.a;
                            if (SystemProperties.Companion.a("ro.bluetooth.leaudio_offload.supported", "false").equals("true") || SystemProperties.Companion.a("ro.bluetooth.leaudio_supported", "false").equals("true") || SystemProperties.Companion.a("bluetooth.profile.bap.unicast.client.enabled", "false").equals("true")) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = true;
                        }
                        boolean z2 = zF2 && z;
                        Log.d("LeAudioSupportCheck", "isSupportedByModel: " + zF2 + ", isSupportedFromBuds: " + bool3 + ", isLeAudioSupportedByPhone: " + z + ", FINAL: " + z2);
                        mediatorLiveData3.k(Boolean.valueOf(z2));
                        return unit;
                }
            }
        }));
        this.t1 = mediatorLiveData2;
        final MediatorLiveData mediatorLiveData3 = new MediatorLiveData();
        mediatorLiveData3.l(mutableLiveData2, new BudsDetailedInfoViewModel$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: s3
            public final /* synthetic */ BudsDetailedInfoViewModel g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:12:0x003a  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                BluetoothAdapter adapter;
                int i4 = i3;
                Unit unit = Unit.a;
                MediatorLiveData mediatorLiveData4 = mediatorLiveData3;
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.g;
                switch (i4) {
                    case 0:
                        DangerDetectionConfig dangerDetectionConfig = (DangerDetectionConfig) obj;
                        boolean zF = budsDetailedInfoViewModel.j.f(String.valueOf(budsDetailedInfoViewModel.n1.g), BudsFeature.DANGER_DETECTION, null);
                        if (dangerDetectionConfig == null) {
                            mediatorLiveData4.k(Boolean.valueOf(zF));
                        } else {
                            mediatorLiveData4.k(Boolean.valueOf(zF && dangerDetectionConfig.b == 1));
                        }
                        return unit;
                    case 1:
                        mediatorLiveData4.k(Boolean.valueOf(budsDetailedInfoViewModel.j.f(String.valueOf(budsDetailedInfoViewModel.n1.g), BudsFeature.AUDIO_SHARING, null) && ((Boolean) obj).booleanValue()));
                        return unit;
                    default:
                        Boolean bool3 = (Boolean) obj;
                        boolean zF2 = budsDetailedInfoViewModel.j.f(String.valueOf(budsDetailedInfoViewModel.n1.g), BudsFeature.LE_AUDIO, null);
                        BluetoothUtils bluetoothUtils = budsDetailedInfoViewModel.o;
                        if (bluetoothUtils == null) {
                            Intrinsics.f("mBluetoothUtils");
                            throw null;
                        }
                        if (Build.VERSION.SDK_INT < 33 || (adapter = bluetoothUtils.e.getAdapter()) == null || adapter.isLeAudioSupported() != 10) {
                            String str = SystemProperties.a;
                            if (SystemProperties.Companion.a("ro.bluetooth.leaudio_offload.supported", "false").equals("true") || SystemProperties.Companion.a("ro.bluetooth.leaudio_supported", "false").equals("true") || SystemProperties.Companion.a("bluetooth.profile.bap.unicast.client.enabled", "false").equals("true")) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = true;
                        }
                        boolean z2 = zF2 && z;
                        Log.d("LeAudioSupportCheck", "isSupportedByModel: " + zF2 + ", isSupportedFromBuds: " + bool3 + ", isLeAudioSupportedByPhone: " + z + ", FINAL: " + z2);
                        mediatorLiveData4.k(Boolean.valueOf(z2));
                        return unit;
                }
            }
        }));
        this.v1 = SharedFlowKt.a(0, 1, bufferOverflow);
        MutableStateFlow mutableStateFlowA2 = StateFlowKt.a(bool);
        this.w1 = mutableStateFlowA2;
        this.x1 = mutableStateFlowA2;
        MutableStateFlow mutableStateFlowA3 = StateFlowKt.a(bool);
        this.y1 = mutableStateFlowA3;
        this.z1 = mutableStateFlowA3;
        observableField.a(new Observable.OnPropertyChangedCallback() { // from class: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel.1
            @Override // androidx.databinding.Observable.OnPropertyChangedCallback
            public final void e(int i4, Observable observable) {
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = BudsDetailedInfoViewModel.this;
                String str = (String) budsDetailedInfoViewModel.n1.g;
                if (str != null) {
                    budsDetailedInfoViewModel.o1.i(str);
                }
            }
        });
        String str = (String) observableField.g;
        if (str != null) {
            mutableLiveData4.k(str);
        }
        BuildersKt.c(ViewModelKt.a(this), null, null, new AnonymousClass3(null), 3);
        this.A1 = new BudsInitConnectListener() { // from class: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsInitConnectListener$1
            @Override // com.motorola.motobuds.clients.BudsInitConnectListener
            public final void a(BluetoothDevice bluetoothDevice) {
                String address = bluetoothDevice.getAddress();
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.a;
                if (Intrinsics.a(address, budsDetailedInfoViewModel.B().getAddress())) {
                    budsDetailedInfoViewModel.A();
                }
            }
        };
        this.B1 = new BudsStateListener() { // from class: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsStateListener$1
            @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
            public final void b(CommonBluetoothDevice commonBluetoothDevice, BudsInfo budsInfo) {
                int i4;
                final BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.a;
                MutableLiveData mutableLiveData5 = budsDetailedInfoViewModel.J;
                commonBluetoothDevice.getClass();
                budsInfo.getClass();
                String str2 = commonBluetoothDevice.a;
                String str3 = BudsDetailedInfoViewModel.D1;
                Log.d(str3, "onInfoChanged, type " + budsInfo.a() + ". DeviceAddress: " + str2 + ", name: " + commonBluetoothDevice.b);
                int iA = budsInfo.a();
                if (iA != 1) {
                    if (iA == 2) {
                        if (budsInfo instanceof BatteryInfo) {
                            BatteryInfo batteryInfo = (BatteryInfo) budsInfo;
                            int i5 = batteryInfo.c;
                            int i6 = batteryInfo.a;
                            int i7 = batteryInfo.b;
                            StringBuilder sbH = wa.h(i5, i6, "Battery case=", ", left=", ", right=");
                            sbH.append(i7);
                            Log.d(str3, sbH.toString());
                            BudsDetailedInfoViewModel.s(budsDetailedInfoViewModel, new BatteryDetails(batteryInfo.a, batteryInfo.b, batteryInfo.c));
                            budsDetailedInfoViewModel.N.i(Boolean.TRUE);
                            CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(budsDetailedInfoViewModel);
                            DefaultScheduler defaultScheduler = Dispatchers.a;
                            BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$1(commonBluetoothDevice, budsInfo, budsDetailedInfoViewModel, null), 2);
                            return;
                        }
                        return;
                    }
                    if (iA == 3) {
                        if (budsInfo instanceof PrimaryEarbud) {
                            PrimaryEarbud primaryEarbud = (PrimaryEarbud) budsInfo;
                            Log.d(str3, "primary buds changed from " + primaryEarbud.c + " to " + primaryEarbud.b);
                            if (Intrinsics.a(mutableLiveData5.d(), Boolean.TRUE)) {
                                budsDetailedInfoViewModel.O0 = true;
                                budsDetailedInfoViewModel.N0 = false;
                                budsDetailedInfoViewModel.P0 = 3;
                                mutableLiveData5.i(Boolean.FALSE);
                            }
                            budsDetailedInfoViewModel.E().c(str2);
                            new Timer().schedule(new TimerTask() { // from class: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$$inlined$schedule$1
                                @Override // java.util.TimerTask, java.lang.Runnable
                                public final void run() {
                                    budsDetailedInfoViewModel.H();
                                }
                            }, 2000L);
                            return;
                        }
                        return;
                    }
                    if (iA == 4) {
                        if (!(budsInfo instanceof ChargeStatus) || str2 == null) {
                            Log.e(str3, "unable to get charging status");
                            return;
                        }
                        ChargeStatus chargeStatus = (ChargeStatus) budsInfo;
                        e3.y("chargeInfo : ", chargeStatus.a, str3);
                        budsDetailedInfoViewModel.C.i(Boolean.valueOf(chargeStatus.a == 1));
                        e3.y("left bud chargeInfo : ", chargeStatus.b, str3);
                        budsDetailedInfoViewModel.D.i(Boolean.valueOf(chargeStatus.b == 1));
                        e3.y("right bud chargeInfo : ", chargeStatus.c, str3);
                        budsDetailedInfoViewModel.E.i(Boolean.valueOf(chargeStatus.c == 1));
                        return;
                    }
                    if (iA == 6) {
                        if (!(budsInfo instanceof NameInfo) || str2 == null) {
                            return;
                        }
                        CloseableCoroutineScope closeableCoroutineScopeA2 = ViewModelKt.a(budsDetailedInfoViewModel);
                        DefaultScheduler defaultScheduler2 = Dispatchers.a;
                        BuildersKt.c(closeableCoroutineScopeA2, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsStateListener$1$onInfoChanged$2(commonBluetoothDevice, budsInfo, budsDetailedInfoViewModel, null), 2);
                        return;
                    }
                    if (iA == 8) {
                        if (!(budsInfo instanceof ChannelIdInfo) || str2 == null || (i4 = ((ChannelIdInfo) budsInfo).a) == -1) {
                            return;
                        }
                        budsDetailedInfoViewModel.Z.i(Boolean.valueOf(i4 == 1));
                        return;
                    }
                    if (iA != 10) {
                        return;
                    }
                    DeviceClientImpl deviceClientImplE = budsDetailedInfoViewModel.E();
                    String address = budsDetailedInfoViewModel.B().getAddress();
                    address.getClass();
                    BudsInfo budsInfoK = deviceClientImplE.k(10, address);
                    HashMap map = (HashMap) budsDetailedInfoViewModel.i1.d();
                    if (map != null) {
                        map.put(budsDetailedInfoViewModel.B().getAddress(), budsInfoK);
                    }
                }
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
            public final void g(CommonBluetoothDevice commonBluetoothDevice) {
                commonBluetoothDevice.getClass();
                String str2 = commonBluetoothDevice.a;
                if (str2 == null) {
                    str2 = "";
                }
                Log.i(BudsDetailedInfoViewModel.D1, "onReady");
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.a;
                if (budsDetailedInfoViewModel.E().n(str2) == 2 && str2.equals(budsDetailedInfoViewModel.B().getAddress())) {
                    WidgetUtil.j(budsDetailedInfoViewModel.g, commonBluetoothDevice);
                    budsDetailedInfoViewModel.A();
                }
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
            public final void j(CommonBluetoothDevice commonBluetoothDevice, int i4, int i5) {
                commonBluetoothDevice.getClass();
                String str2 = commonBluetoothDevice.a;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = BudsDetailedInfoViewModel.D1;
                Log.i(str3, "onConnectStateChanged, state : " + i4 + ", reason : " + i5);
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.a;
                if (i4 == 0) {
                    budsDetailedInfoViewModel.f0.i(Boolean.TRUE);
                    budsDetailedInfoViewModel.I.i(Boolean.FALSE);
                }
                if (i4 != 2 || !budsDetailedInfoViewModel.B().getAddress().equals(str2)) {
                    budsDetailedInfoViewModel.t0.i(Boolean.FALSE);
                    return;
                }
                Log.d(str3, "spp state " + str2 + " " + i4);
            }
        };
        this.C1 = new BudsConfigListener() { // from class: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1
            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void a(CommonBluetoothDevice commonBluetoothDevice, ToggleUnit toggleUnit) {
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.a;
                MutableLiveData mutableLiveData5 = budsDetailedInfoViewModel.m0;
                commonBluetoothDevice.getClass();
                String str2 = BudsDetailedInfoViewModel.D1;
                int i4 = toggleUnit.a;
                int i5 = toggleUnit.b;
                int i6 = toggleUnit.c;
                StringBuilder sbH = wa.h(i4, i5, "onToggleUnitChanged: unit=", ", index=", ", config=");
                sbH.append(i6);
                Log.d(str2, sbH.toString());
                if (i4 == 254 || i4 == 253) {
                    Log.d(str2, "onToggleUnitChanged: Reset gesture payload received, triggering resetGestures LiveData");
                    Integer num = (Integer) mutableLiveData5.d();
                    if (num != null && num.intValue() == 0) {
                        mutableLiveData5.i(1);
                        return;
                    } else {
                        mutableLiveData5.i(0);
                        return;
                    }
                }
                String str3 = commonBluetoothDevice.a;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = (String) budsDetailedInfoViewModel.n1.g;
                String str5 = str4 != null ? str4 : "";
                if (i5 == 3) {
                    budsDetailedInfoViewModel.i.a(str5, str3);
                }
                budsDetailedInfoViewModel.n0.i(toggleUnit);
            }

            /* JADX WARN: Code duplicated, block: B:48:0x01b7  */
            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void c(CommonBluetoothDevice commonBluetoothDevice, int i4, EqualiserConfig equaliserConfig) {
                int iD;
                Float[] fArr;
                commonBluetoothDevice.getClass();
                Log.d(BudsDetailedInfoViewModel.D1, "onEqualiserConfigChanged");
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.a;
                LinkedHashMap linkedHashMap = budsDetailedInfoViewModel.C0;
                String str2 = commonBluetoothDevice.a;
                Float[] fArr2 = (Float[]) linkedHashMap.get(String.valueOf(str2));
                budsDetailedInfoViewModel.E();
                if (i4 == 0) {
                    Log.d("DeviceClientImpl", "EQ present state: ".concat(equaliserConfig.b ? "present" : "not present"));
                } else if (i4 == 1) {
                    Log.d("DeviceClientImpl", "EQ available sets: " + equaliserConfig.f);
                } else if (i4 == 2) {
                    e3.y("EQ set: ", equaliserConfig.e, "DeviceClientImpl");
                } else if (i4 == 3) {
                    e3.y("EQ available bands: ", equaliserConfig.d, "DeviceClientImpl");
                } else if (i4 == 4) {
                    for (UserSetEqualiserUnit userSetEqualiserUnit : equaliserConfig.g) {
                        Log.d("DeviceClientImpl", "EQ user set[num:" + userSetEqualiserUnit.a + "] [leftGain: " + userSetEqualiserUnit.b + "] [rightGain: " + userSetEqualiserUnit.c + "] [num of bands: " + userSetEqualiserUnit.d + "]");
                        ArrayList arrayList = userSetEqualiserUnit.e;
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            EqualiserBandUnit equaliserBandUnit = (EqualiserBandUnit) obj;
                            Log.d("DeviceClientImpl", "EQ band unit: [type: " + equaliserBandUnit.a + "] [freq: " + equaliserBandUnit.c + "] [gain: " + equaliserBandUnit.b + "] [Q: " + equaliserBandUnit.d + "]");
                        }
                    }
                }
                EqualiserConfig equaliserConfigQ = budsDetailedInfoViewModel.E().q(String.valueOf(str2));
                Integer numValueOf = equaliserConfigQ != null ? Integer.valueOf(equaliserConfigQ.e) : null;
                if (equaliserConfigQ == null) {
                    iD = 0;
                    fArr = null;
                } else {
                    List<UserSetEqualiserUnit> list = equaliserConfigQ.g;
                    ArrayList arrayList2 = list != null ? new ArrayList(list.size()) : null;
                    if (list != null) {
                        arrayList2 = new ArrayList(list.size());
                        boolean z = Logger.a;
                        Log.d(Logger.Companion.a(), "User set equaliser unit list size " + list.size());
                        for (UserSetEqualiserUnit userSetEqualiserUnit2 : list) {
                            if (!userSetEqualiserUnit2.e.isEmpty()) {
                                ArrayList arrayList3 = userSetEqualiserUnit2.e;
                                int size2 = arrayList3.size();
                                int i6 = 0;
                                while (i6 < size2) {
                                    Object obj2 = arrayList3.get(i6);
                                    i6++;
                                    EqualiserBandUnit equaliserBandUnit2 = (EqualiserBandUnit) obj2;
                                    boolean z2 = Logger.a;
                                    Log.d(Logger.Companion.a(), "User set equaliser unit band frequency: " + equaliserBandUnit2.c + ", gain: " + equaliserBandUnit2.b);
                                    arrayList2.add(Float.valueOf(equaliserBandUnit2.b));
                                }
                            }
                        }
                    } else {
                        boolean z3 = Logger.a;
                        Log.e(Logger.Companion.a(), "User set equaliser unit list null");
                    }
                    if (arrayList2 != null) {
                        iD = 0;
                        fArr = (Float[]) arrayList2.toArray(new Float[0]);
                    } else {
                        iD = 0;
                        fArr = null;
                    }
                }
                if (Arrays.equals(fArr, fArr2)) {
                    budsDetailedInfoViewModel.U0 = budsDetailedInfoViewModel.V0;
                } else {
                    IntRange intRange = new IntRange(iD, 100, 1);
                    AbstractPlatformRandom abstractPlatformRandom = Random.f;
                    try {
                        AbstractPlatformRandom abstractPlatformRandom2 = Random.f;
                        if (intRange.isEmpty()) {
                            y5.p(intRange, "Cannot get random in empty range: ");
                        } else {
                            int i7 = intRange.g;
                            int i8 = intRange.f;
                            if (i7 < Integer.MAX_VALUE) {
                                iD = Random.f.f(i8, i7 + 1);
                            } else if (i8 > Integer.MIN_VALUE) {
                                iD = Random.f.f(i8 - 1, i7) + 1;
                            } else {
                                iD = Random.f.d();
                            }
                        }
                        budsDetailedInfoViewModel.U0 = iD;
                        budsDetailedInfoViewModel.V0 = iD;
                        if (fArr != null) {
                            linkedHashMap.put(String.valueOf(str2), Arrays.copyOf(fArr, fArr.length));
                        }
                    } catch (IllegalArgumentException e) {
                        j.z(e.getMessage());
                        return;
                    }
                }
                if (numValueOf != null) {
                    EQEventBus eQEventBus2 = budsDetailedInfoViewModel.h;
                    String strValueOf = String.valueOf(str2);
                    int iIntValue = numValueOf.intValue();
                    int i9 = budsDetailedInfoViewModel.U0;
                    eQEventBus2.getClass();
                    String str3 = EQEventBus.c;
                    StringBuilder sbQ = e3.q("Emitting: ", iIntValue, strValueOf, ", ", ", ");
                    sbQ.append(i9);
                    Log.d(str3, sbQ.toString());
                    eQEventBus2.a.setValue(new EQUpdateEvent(strValueOf, iIntValue, i9));
                }
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void d(CommonBluetoothDevice commonBluetoothDevice, int i4, int i5, int i6) {
                commonBluetoothDevice.getClass();
                String str2 = BudsDetailedInfoViewModel.D1;
                StringBuilder sbH = wa.h(i4, i5, "onToggleConfigsChanged ", " ", " ");
                sbH.append(i6);
                Log.d(str2, sbH.toString());
                if (i6 != 0) {
                    i4 = -1;
                }
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.a;
                budsDetailedInfoViewModel.o0.i(Integer.valueOf(i4));
                BuildersKt.c(ViewModelKt.a(budsDetailedInfoViewModel), null, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onGestureTutorialResult$1(budsDetailedInfoViewModel, i4, null), 3);
            }

            /* JADX WARN: Code duplicated, block: B:74:0x0113  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void e(CommonBluetoothDevice commonBluetoothDevice, BudsConfig budsConfig) {
                AdaptationStatusConfig adaptationStatusConfig;
                Integer num;
                int i4 = 2;
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.a;
                MutableLiveData mutableLiveData5 = budsDetailedInfoViewModel.J;
                MutableLiveData mutableLiveData6 = budsDetailedInfoViewModel.q0;
                MutableLiveData mutableLiveData7 = budsDetailedInfoViewModel.p0;
                commonBluetoothDevice.getClass();
                budsConfig.getClass();
                String str2 = commonBluetoothDevice.a;
                String str3 = str2 == null ? "" : str2;
                String str4 = BudsDetailedInfoViewModel.D1;
                Log.d(str4, "onConfigChanged type " + budsConfig.getE() + ". DeviceAddress: " + str2 + ", name: " + commonBluetoothDevice.b);
                int e = budsConfig.getE();
                boolean z = false;
                if (e == 0) {
                    BudsConfig budsConfigM = budsDetailedInfoViewModel.E().m(0, str3);
                    Integer numValueOf = budsConfigM != null ? Integer.valueOf(budsConfigM.getC()) : null;
                    Log.d(str4, "config: " + numValueOf);
                    if (numValueOf != null) {
                        budsDetailedInfoViewModel.l0.f(Boolean.valueOf(numValueOf.intValue() == 1));
                        return;
                    }
                    return;
                }
                if (e == 1) {
                    NoiseConfig noiseConfigE = budsDetailedInfoViewModel.E().e(str3);
                    if (noiseConfigE != null) {
                        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(budsDetailedInfoViewModel);
                        DefaultScheduler defaultScheduler = Dispatchers.a;
                        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$1$1(budsDetailedInfoViewModel, noiseConfigE, str3, null), 2);
                        return;
                    }
                    return;
                }
                if (e == 2) {
                    BudsConfig budsConfigM2 = budsDetailedInfoViewModel.E().m(2, str3);
                    if (budsConfigM2 != null) {
                        adaptationStatusConfig = new AdaptationStatusConfig();
                        adaptationStatusConfig.b(budsConfigM2.g());
                    } else {
                        adaptationStatusConfig = null;
                    }
                    if (adaptationStatusConfig != null) {
                        CloseableCoroutineScope closeableCoroutineScopeA2 = ViewModelKt.a(budsDetailedInfoViewModel);
                        DefaultScheduler defaultScheduler2 = Dispatchers.a;
                        BuildersKt.c(closeableCoroutineScopeA2, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$2$1(budsDetailedInfoViewModel, str3, adaptationStatusConfig, null), 2);
                        return;
                    }
                    return;
                }
                if (e == 4) {
                    budsDetailedInfoViewModel.O0 = true;
                    FitConfig fitConfig = budsConfig instanceof FitConfig ? (FitConfig) budsConfig : null;
                    if (fitConfig == null) {
                        return;
                    }
                    Log.d(str4, "fit config : " + fitConfig);
                    Object[] objArr = fitConfig.c == 1;
                    Object[] objArr2 = fitConfig.d == 1;
                    if (objArr == true && objArr2 == true) {
                        budsDetailedInfoViewModel.N0 = true;
                        mutableLiveData6.i(2);
                        mutableLiveData7.i(2);
                    } else {
                        budsDetailedInfoViewModel.N0 = false;
                        if (objArr != true && objArr2 != true) {
                            mutableLiveData6.i(3);
                            mutableLiveData7.i(3);
                            i4 = 3;
                        } else if (objArr == true) {
                            mutableLiveData6.i(2);
                            mutableLiveData7.i(3);
                        } else {
                            mutableLiveData6.i(3);
                            mutableLiveData7.i(2);
                            i4 = 1;
                        }
                        budsDetailedInfoViewModel.P0 = i4;
                    }
                    mutableLiveData5.i(Boolean.FALSE);
                    return;
                }
                if (e == 5) {
                    InEarDetectionConfig inEarDetectionConfigV = budsDetailedInfoViewModel.E().v(str3);
                    if (inEarDetectionConfigV != null) {
                        CloseableCoroutineScope closeableCoroutineScopeA3 = ViewModelKt.a(budsDetailedInfoViewModel);
                        DefaultScheduler defaultScheduler3 = Dispatchers.a;
                        BuildersKt.c(closeableCoroutineScopeA3, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$3$1(budsDetailedInfoViewModel, str3, inEarDetectionConfigV, null), 2);
                        return;
                    }
                    return;
                }
                if (e == 6) {
                    InEarStatusConfig inEarStatusConfigW = budsConfig instanceof InEarStatusConfig ? (InEarStatusConfig) budsConfig : null;
                    if (inEarStatusConfigW == null) {
                        inEarStatusConfigW = budsDetailedInfoViewModel.E().w(str3);
                    }
                    if (inEarStatusConfigW != null) {
                        e3.s(inEarStatusConfigW.b, inEarStatusConfigW.c, "Config: in-ear left : ", " in-ear right : ", str4);
                        budsDetailedInfoViewModel.j0.f(inEarStatusConfigW);
                        boolean z2 = inEarStatusConfigW.b == 1 && inEarStatusConfigW.c == 1;
                        budsDetailedInfoViewModel.h0.i(Boolean.valueOf(z2));
                        if (!z2 && Intrinsics.a(mutableLiveData5.d(), Boolean.TRUE)) {
                            budsDetailedInfoViewModel.E().D(str3, 3, 0);
                            budsDetailedInfoViewModel.O0 = true;
                            budsDetailedInfoViewModel.N0 = false;
                            budsDetailedInfoViewModel.P0 = 3;
                            mutableLiveData5.i(Boolean.FALSE);
                        }
                        if (z2 || (num = (Integer) budsDetailedInfoViewModel.y.d()) == null || num.intValue() != 1) {
                            return;
                        }
                        CloseableCoroutineScope closeableCoroutineScopeA4 = ViewModelKt.a(budsDetailedInfoViewModel);
                        DefaultScheduler defaultScheduler4 = Dispatchers.a;
                        BuildersKt.c(closeableCoroutineScopeA4, MainDispatcherLoader.a, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$4$1(budsDetailedInfoViewModel, null), 2);
                        return;
                    }
                    return;
                }
                if (e == 7) {
                    if (budsConfig instanceof FindDeviceConfig) {
                        FindDeviceConfig findDeviceConfig = (FindDeviceConfig) budsConfig;
                        budsDetailedInfoViewModel.K.i(Boolean.valueOf(findDeviceConfig.b == 1));
                        budsDetailedInfoViewModel.L.i(Boolean.valueOf(findDeviceConfig.c == 1));
                        return;
                    }
                    return;
                }
                if (e == 13) {
                    DualConnectionConfig dualConnectionConfigS = budsDetailedInfoViewModel.E().s(str3);
                    CloseableCoroutineScope closeableCoroutineScopeA5 = ViewModelKt.a(budsDetailedInfoViewModel);
                    DefaultScheduler defaultScheduler5 = Dispatchers.a;
                    BuildersKt.c(closeableCoroutineScopeA5, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$9$1(budsDetailedInfoViewModel, str3, dualConnectionConfigS, null), 2);
                    return;
                }
                if (e == 25) {
                    BudsConfig budsConfigM3 = budsDetailedInfoViewModel.E().m(25, str3);
                    AutoVolumeConfig autoVolumeConfig = budsConfigM3 instanceof AutoVolumeConfig ? (AutoVolumeConfig) budsConfigM3 : null;
                    if (autoVolumeConfig != null) {
                        CloseableCoroutineScope closeableCoroutineScopeA6 = ViewModelKt.a(budsDetailedInfoViewModel);
                        DefaultScheduler defaultScheduler6 = Dispatchers.a;
                        BuildersKt.c(closeableCoroutineScopeA6, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$14$1(budsDetailedInfoViewModel, str3, autoVolumeConfig, null), 2);
                        return;
                    }
                    return;
                }
                if (e == 27) {
                    BudsConfig budsConfigM4 = budsDetailedInfoViewModel.E().m(27, str3);
                    CaseRecordingConfig caseRecordingConfig = budsConfigM4 instanceof CaseRecordingConfig ? (CaseRecordingConfig) budsConfigM4 : null;
                    if (caseRecordingConfig != null) {
                        CloseableCoroutineScope closeableCoroutineScopeA7 = ViewModelKt.a(budsDetailedInfoViewModel);
                        DefaultScheduler defaultScheduler7 = Dispatchers.a;
                        BuildersKt.c(closeableCoroutineScopeA7, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$20$1(budsDetailedInfoViewModel, str3, caseRecordingConfig, null), 2);
                        return;
                    }
                    return;
                }
                if (e == 30) {
                    BudsConfig budsConfigM5 = budsDetailedInfoViewModel.E().m(30, str3);
                    BassEnhancementConfig bassEnhancementConfig = budsConfigM5 instanceof BassEnhancementConfig ? (BassEnhancementConfig) budsConfigM5 : null;
                    if (bassEnhancementConfig != null) {
                        CloseableCoroutineScope closeableCoroutineScopeA8 = ViewModelKt.a(budsDetailedInfoViewModel);
                        DefaultScheduler defaultScheduler8 = Dispatchers.a;
                        BuildersKt.c(closeableCoroutineScopeA8, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$15$1(budsDetailedInfoViewModel, str3, bassEnhancementConfig, null), 2);
                        return;
                    }
                    return;
                }
                if (e == 36) {
                    if (budsConfig instanceof AudioSharingConfig) {
                        AudioSharingConfig audioSharingConfig = (AudioSharingConfig) budsConfig;
                        e3.y("share config support changed: ", audioSharingConfig.b, str4);
                        e3.y("share config state changed: ", audioSharingConfig.c, str4);
                        budsDetailedInfoViewModel.w.i(Boolean.valueOf(audioSharingConfig.b == 1));
                        MutableLiveData mutableLiveData8 = budsDetailedInfoViewModel.v;
                        int i5 = audioSharingConfig.c;
                        mutableLiveData8.i(Boolean.valueOf(i5 == 0 || i5 == 1));
                        return;
                    }
                    return;
                }
                if (e == 37) {
                    DangerDetectionConfig dangerDetectionConfigR = budsDetailedInfoViewModel.E().r(str3);
                    if (dangerDetectionConfigR != null) {
                        CloseableCoroutineScope closeableCoroutineScopeA9 = ViewModelKt.a(budsDetailedInfoViewModel);
                        DefaultScheduler defaultScheduler9 = Dispatchers.a;
                        BuildersKt.c(closeableCoroutineScopeA9, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$21$1(budsDetailedInfoViewModel, dangerDetectionConfigR, str3, null), 2);
                        return;
                    }
                    return;
                }
                switch (e) {
                    case 9:
                        BudsConfig budsConfigM6 = budsDetailedInfoViewModel.E().m(9, str3);
                        LeAudioConfig leAudioConfig = budsConfigM6 instanceof LeAudioConfig ? (LeAudioConfig) budsConfigM6 : null;
                        if (leAudioConfig != null) {
                            budsDetailedInfoViewModel.d0.i(Boolean.valueOf(leAudioConfig.b == 1));
                            CloseableCoroutineScope closeableCoroutineScopeA10 = ViewModelKt.a(budsDetailedInfoViewModel);
                            DefaultScheduler defaultScheduler10 = Dispatchers.a;
                            BuildersKt.c(closeableCoroutineScopeA10, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$8$1(budsDetailedInfoViewModel, str3, leAudioConfig, null), 2);
                        }
                        break;
                    case 10:
                        BudsConfig budsConfigM7 = budsDetailedInfoViewModel.E().m(10, str3);
                        HiResConfig hiResConfig = budsConfigM7 instanceof HiResConfig ? (HiResConfig) budsConfigM7 : null;
                        Log.d(str4, "hi-res config : support " + (hiResConfig != null ? Integer.valueOf(hiResConfig.b) : null) + " state " + (hiResConfig != null ? Integer.valueOf(hiResConfig.c) : null));
                        if (hiResConfig != null) {
                            BudsDetailedInfoViewModel.p(budsDetailedInfoViewModel, hiResConfig.b);
                            budsDetailedInfoViewModel.O.i(Boolean.valueOf(hiResConfig.c == 1));
                            CloseableCoroutineScope closeableCoroutineScopeA11 = ViewModelKt.a(budsDetailedInfoViewModel);
                            DefaultScheduler defaultScheduler11 = Dispatchers.a;
                            BuildersKt.c(closeableCoroutineScopeA11, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$6$1(budsDetailedInfoViewModel, str3, hiResConfig, null), 2);
                        }
                        break;
                    case 11:
                        BudsConfig budsConfigM8 = budsDetailedInfoViewModel.E().m(11, str3);
                        GameModeConfig gameModeConfig = budsConfigM8 instanceof GameModeConfig ? (GameModeConfig) budsConfigM8 : null;
                        if (gameModeConfig != null) {
                            CloseableCoroutineScope closeableCoroutineScopeA12 = ViewModelKt.a(budsDetailedInfoViewModel);
                            DefaultScheduler defaultScheduler12 = Dispatchers.a;
                            BuildersKt.c(closeableCoroutineScopeA12, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$7$1(budsDetailedInfoViewModel, str3, gameModeConfig, null), 2);
                        }
                        break;
                    default:
                        switch (e) {
                            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                                Ref.IntRef intRef = new Ref.IntRef();
                                intRef.f = 4;
                                BudsConfig budsConfigM9 = budsDetailedInfoViewModel.E().m(19, str3);
                                EarCanalConfig earCanalConfig = budsConfigM9 instanceof EarCanalConfig ? (EarCanalConfig) budsConfigM9 : null;
                                Log.d(str4, "BT device: " + str2 + ", result: " + (earCanalConfig != null ? Integer.valueOf(earCanalConfig.c) : null));
                                if (earCanalConfig != null && earCanalConfig.c == 1) {
                                    intRef.f = 7;
                                    CloseableCoroutineScope closeableCoroutineScopeA13 = ViewModelKt.a(budsDetailedInfoViewModel);
                                    DefaultScheduler defaultScheduler13 = Dispatchers.a;
                                    BuildersKt.c(closeableCoroutineScopeA13, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$10$1(budsDetailedInfoViewModel, str3, null), 2);
                                }
                                CloseableCoroutineScope closeableCoroutineScopeA14 = ViewModelKt.a(budsDetailedInfoViewModel);
                                DefaultScheduler defaultScheduler14 = Dispatchers.a;
                                BuildersKt.c(closeableCoroutineScopeA14, MainDispatcherLoader.a, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$11(budsDetailedInfoViewModel, intRef, null), 2);
                                break;
                            case 20:
                                InCaseConfig inCaseConfigJ = budsDetailedInfoViewModel.E().j(str3);
                                if (inCaseConfigJ != null) {
                                    e3.s(inCaseConfigJ.b, inCaseConfigJ.c, "in-case info : ", ",", str4);
                                    if (inCaseConfigJ.b == 1 && inCaseConfigJ.c == 1) {
                                        z = true;
                                    }
                                    budsDetailedInfoViewModel.k0.i(inCaseConfigJ);
                                    budsDetailedInfoViewModel.i0.i(Boolean.valueOf(z));
                                    if (inCaseConfigJ.b == 1 || inCaseConfigJ.c == 1) {
                                        BudsDetailedInfoViewModel.s(budsDetailedInfoViewModel, budsDetailedInfoViewModel.E().h(str3));
                                    }
                                }
                                break;
                            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                                BudsConfig budsConfigM10 = budsDetailedInfoViewModel.E().m(21, str3);
                                VolumeBoostConfig volumeBoostConfig = budsConfigM10 instanceof VolumeBoostConfig ? (VolumeBoostConfig) budsConfigM10 : null;
                                if (volumeBoostConfig != null) {
                                    CloseableCoroutineScope closeableCoroutineScopeA15 = ViewModelKt.a(budsDetailedInfoViewModel);
                                    DefaultScheduler defaultScheduler15 = Dispatchers.a;
                                    BuildersKt.c(closeableCoroutineScopeA15, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$12$1(budsDetailedInfoViewModel, str3, volumeBoostConfig, null), 2);
                                }
                                break;
                            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                                CrystalTalkConfig crystalTalkConfigP = budsDetailedInfoViewModel.E().p(str3);
                                if (crystalTalkConfigP != null) {
                                    CloseableCoroutineScope closeableCoroutineScopeA16 = ViewModelKt.a(budsDetailedInfoViewModel);
                                    DefaultScheduler defaultScheduler16 = Dispatchers.a;
                                    BuildersKt.c(closeableCoroutineScopeA16, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$13$1(budsDetailedInfoViewModel, str3, crystalTalkConfigP, null), 2);
                                }
                                break;
                            default:
                                switch (e) {
                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                        BudsConfig budsConfigM11 = budsDetailedInfoViewModel.E().m(39, str3);
                                        MaxVolumeProtectionConfig maxVolumeProtectionConfig = budsConfigM11 instanceof MaxVolumeProtectionConfig ? (MaxVolumeProtectionConfig) budsConfigM11 : null;
                                        if (maxVolumeProtectionConfig != null) {
                                            budsDetailedInfoViewModel.U.i(Boolean.valueOf(maxVolumeProtectionConfig.b == 1));
                                            budsDetailedInfoViewModel.H0.i(Boolean.valueOf(maxVolumeProtectionConfig.c == 1));
                                        }
                                        break;
                                    case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                                        BudsConfig budsConfigM12 = budsDetailedInfoViewModel.E().m(40, str3);
                                        BoostVoiceStronglyConfig boostVoiceStronglyConfig = budsConfigM12 instanceof BoostVoiceStronglyConfig ? (BoostVoiceStronglyConfig) budsConfigM12 : null;
                                        if (boostVoiceStronglyConfig != null) {
                                            budsDetailedInfoViewModel.V.i(Boolean.valueOf(boostVoiceStronglyConfig.b == 1));
                                            budsDetailedInfoViewModel.I0.i(Boolean.valueOf(boostVoiceStronglyConfig.c == 1));
                                        }
                                        break;
                                    case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                                        ConversationAwarenessConfig conversationAwarenessConfigO = budsDetailedInfoViewModel.E().o(str3);
                                        if (conversationAwarenessConfigO != null) {
                                            budsDetailedInfoViewModel.W.i(Boolean.valueOf(conversationAwarenessConfigO.b == 1));
                                            budsDetailedInfoViewModel.J0.i(Boolean.valueOf(conversationAwarenessConfigO.c == 1));
                                            MutableLiveData mutableLiveData9 = budsDetailedInfoViewModel.K0;
                                            int i6 = conversationAwarenessConfigO.d;
                                            mutableLiveData9.i(Integer.valueOf((i6 < 6 || i6 > 20) ? 0 : i6 - 6));
                                            MutableLiveData mutableLiveData10 = budsDetailedInfoViewModel.L0;
                                            int i7 = conversationAwarenessConfigO.e;
                                            if (i7 == 15) {
                                                i4 = 0;
                                            } else if (i7 == 30) {
                                                i4 = 1;
                                            } else if (i7 != 45) {
                                                if (i7 != 60) {
                                                    i4 = 0;
                                                } else {
                                                    i4 = 3;
                                                }
                                            }
                                            mutableLiveData10.i(Integer.valueOf(i4));
                                        }
                                        break;
                                    case 42:
                                        BudsConfig budsConfigM13 = budsDetailedInfoViewModel.E().m(42, str3);
                                        LeakageCompensationConfig leakageCompensationConfig = budsConfigM13 instanceof LeakageCompensationConfig ? (LeakageCompensationConfig) budsConfigM13 : null;
                                        if (leakageCompensationConfig != null) {
                                            budsDetailedInfoViewModel.X.i(Boolean.valueOf(leakageCompensationConfig.b == 1));
                                            budsDetailedInfoViewModel.T.i(Boolean.valueOf(leakageCompensationConfig.c == 1));
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void f(CommonBluetoothDevice commonBluetoothDevice, AudioSharingConfig audioSharingConfig) {
                commonBluetoothDevice.getClass();
                String str2 = BudsDetailedInfoViewModel.D1;
                Log.d(str2, "onAudioSharingStateChanged " + Integer.valueOf(audioSharingConfig.c));
                e3.s(audioSharingConfig.c, audioSharingConfig.b, "share config state changed: ", " support changed: ", str2);
                this.a.M0.i(Integer.valueOf(audioSharingConfig.c));
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void h(CommonBluetoothDevice commonBluetoothDevice, ToggleConfigs toggleConfigs) {
                commonBluetoothDevice.getClass();
                Log.d(BudsDetailedInfoViewModel.D1, "onToggleConfigsChanged");
                MutableLiveData mutableLiveData5 = this.a.m0;
                Integer num = (Integer) mutableLiveData5.d();
                if (num != null && num.intValue() == 0) {
                    mutableLiveData5.i(1);
                } else {
                    mutableLiveData5.i(0);
                }
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void i(CommonBluetoothDevice commonBluetoothDevice, DualConnectionConfig dualConnectionConfig) {
                commonBluetoothDevice.getClass();
                Log.d(BudsDetailedInfoViewModel.D1, "onDualConnectionConfigChanged");
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object o(BudsDetailedInfoViewModel budsDetailedInfoViewModel, String str, ContinuationImpl continuationImpl) {
        BudsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1 budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1;
        ScanBudsEntity scanBudsEntity;
        FirmwareEntity firmwareEntity;
        Float fC0;
        float fFloatValue;
        MotoBudsModel motoBudsModelD;
        budsDetailedInfoViewModel.getClass();
        if (continuationImpl instanceof BudsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1) {
            budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1 = (BudsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1) continuationImpl;
            int i = budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.m = i - Integer.MIN_VALUE;
            } else {
                budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1 = new BudsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1(budsDetailedInfoViewModel, continuationImpl);
            }
        } else {
            budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1 = new BudsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1(budsDetailedInfoViewModel, continuationImpl);
        }
        Object objC = budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.m;
        if (i2 == 0) {
            ResultKt.b(objC);
            if (budsDetailedInfoViewModel.S0 == null) {
                BudsDatabaseManager budsDatabaseManagerC = budsDetailedInfoViewModel.C();
                budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.i = str;
                budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.m = 1;
                objC = budsDatabaseManagerC.c(str, budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1);
                if (objC != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return Unit.a;
        }
        if (i2 == 1) {
            str = budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.i;
            ResultKt.b(objC);
        } else {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            scanBudsEntity = budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.j;
            ResultKt.b(objC);
        }
        firmwareEntity = (FirmwareEntity) objC;
        if (firmwareEntity != null && !StringsKt.B(firmwareEntity.getCurrentVersionCode()) && scanBudsEntity != null) {
            fC0 = StringsKt.c0(firmwareEntity.getCurrentVersionCode());
            if (fC0 != null) {
                fFloatValue = fC0.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue != 0.0f && (motoBudsModelD = budsDetailedInfoViewModel.j.d(scanBudsEntity.getModelId(), scanBudsEntity.getColourCode())) != null) {
                FirmwareDevice firmwareDeviceW = budsDetailedInfoViewModel.w(motoBudsModelD, fFloatValue);
                budsDetailedInfoViewModel.S0 = firmwareDeviceW;
                Log.d(D1, "ensureCachedFirmwareDeviceLoaded: Loaded cachedFirmwareDevice: " + firmwareDeviceW);
            }
        }
        return Unit.a;
        ScanBudsEntity scanBudsEntity2 = (ScanBudsEntity) objC;
        BudsDatabaseManager budsDatabaseManagerC2 = budsDetailedInfoViewModel.C();
        budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.i = null;
        budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.j = scanBudsEntity2;
        budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1.m = 2;
        Object objB = budsDatabaseManagerC2.b(str, budsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1);
        if (objB != coroutineSingletons) {
            objC = objB;
            scanBudsEntity = scanBudsEntity2;
            firmwareEntity = (FirmwareEntity) objC;
            if (firmwareEntity != null) {
                fC0 = StringsKt.c0(firmwareEntity.getCurrentVersionCode());
                if (fC0 != null) {
                    fFloatValue = fC0.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue != 0.0f) {
                    FirmwareDevice firmwareDeviceW2 = budsDetailedInfoViewModel.w(motoBudsModelD, fFloatValue);
                    budsDetailedInfoViewModel.S0 = firmwareDeviceW2;
                    Log.d(D1, "ensureCachedFirmwareDeviceLoaded: Loaded cachedFirmwareDevice: " + firmwareDeviceW2);
                }
            }
            return Unit.a;
        }
        return coroutineSingletons;
    }

    public static final void p(BudsDetailedInfoViewModel budsDetailedInfoViewModel, int i) {
        MutableLiveData mutableLiveData = budsDetailedInfoViewModel.s0;
        BudsFeatureManager budsFeatureManager = budsDetailedInfoViewModel.j;
        Log.d(D1, "evaluateAndPostHiResSupport -1:");
        if (i != 1) {
            mutableLiveData.i(0);
            return;
        }
        String str = (String) budsDetailedInfoViewModel.n1.g;
        if (str == null) {
            return;
        }
        if (!budsFeatureManager.f(str, BudsFeature.HI_RES, null)) {
            mutableLiveData.i(0);
            return;
        }
        budsFeatureManager.getClass();
        List listB = budsFeatureManager.b.b(str);
        if (!listB.isEmpty()) {
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                if (((DeviceVariation) it.next()).isHiResCodecCheckRequired()) {
                    Map map = CodecUtils.a;
                    Context context = budsDetailedInfoViewModel.g;
                    final BluetoothDevice bluetoothDeviceB = budsDetailedInfoViewModel.B();
                    final c cVar = new c(9, budsDetailedInfoViewModel);
                    context.getClass();
                    Object systemService = context.getSystemService("bluetooth");
                    systemService.getClass();
                    final BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
                    if (ContextCompat.a(context, "android.permission.BLUETOOTH_CONNECT") == 0) {
                        adapter.getProfileProxy(context, new BluetoothProfile.ServiceListener() { // from class: com.motorola.motobuds.common.CodecUtils$getCodecDetails$profileListener$1
                            /* JADX WARN: Code duplicated, block: B:39:0x00bb A[Catch: Exception -> 0x00df, TryCatch #1 {Exception -> 0x00df, blocks: (B:37:0x00a9, B:39:0x00bb, B:42:0x00c1, B:43:0x00ca, B:45:0x00d0, B:47:0x00da), top: B:65:0x00a9 }] */
                            /* JADX WARN: Code duplicated, block: B:40:0x00be  */
                            /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[Catch: Exception -> 0x00df, TryCatch #1 {Exception -> 0x00df, blocks: (B:37:0x00a9, B:39:0x00bb, B:42:0x00c1, B:43:0x00ca, B:45:0x00d0, B:47:0x00da), top: B:65:0x00a9 }] */
                            /* JADX WARN: Code duplicated, block: B:45:0x00d0 A[Catch: Exception -> 0x00df, TryCatch #1 {Exception -> 0x00df, blocks: (B:37:0x00a9, B:39:0x00bb, B:42:0x00c1, B:43:0x00ca, B:45:0x00d0, B:47:0x00da), top: B:65:0x00a9 }] */
                            /* JADX WARN: Code duplicated, block: B:54:0x00ee A[Catch: Exception -> 0x010f, TRY_LEAVE, TryCatch #0 {Exception -> 0x010f, blocks: (B:51:0x00e4, B:52:0x00e8, B:54:0x00ee), top: B:63:0x00e4 }] */
                            /* JADX WARN: Code duplicated, block: B:79:0x00da A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:81:0x00ca A[SYNTHETIC] */
                            /* JADX WARN: Instruction removed from duplicated block: B:54:0x00ee, please report this as an issue */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v0 */
                            /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable, java.util.List] */
                            /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
                            @Override // android.bluetooth.BluetoothProfile.ServiceListener
                            public final void onServiceConnected(int i2, BluetoothProfile bluetoothProfile) throws IOException {
                                ?? arrayList;
                                List list;
                                CodecStatusInfo codecStatusInfo;
                                Object objInvoke;
                                List list2;
                                ArrayList arrayList2;
                                Iterator it2;
                                CodecConfigInfo codecConfigInfoA;
                                CodecStatusInfo codecStatusInfo2 = null;
                                if (i2 == 2 && (bluetoothProfile instanceof BluetoothA2dp)) {
                                    try {
                                        Object objInvoke2 = bluetoothProfile.getClass().getDeclaredMethod("getCodecStatus", BluetoothDevice.class).invoke(bluetoothProfile, bluetoothDeviceB);
                                        if (objInvoke2 != null) {
                                            Map map2 = CodecUtils.a;
                                            CodecConfigInfo codecConfigInfoA2 = CodecUtils.a(objInvoke2.getClass().getDeclaredMethod("getCodecConfig", null).invoke(objInvoke2, null));
                                            Object objInvoke3 = objInvoke2.getClass().getDeclaredMethod("getCodecsLocalCapabilities", null).invoke(objInvoke2, null);
                                            List list3 = objInvoke3 instanceof List ? (List) objInvoke3 : null;
                                            List list4 = EmptyList.f;
                                            if (list3 != null) {
                                                arrayList = new ArrayList();
                                                Iterator it3 = list3.iterator();
                                                while (it3.hasNext()) {
                                                    CodecConfigInfo codecConfigInfoA3 = CodecUtils.a(it3.next());
                                                    if (codecConfigInfoA3 != null) {
                                                        arrayList.add(codecConfigInfoA3);
                                                    }
                                                }
                                            } else {
                                                arrayList = list4;
                                            }
                                            Object objInvoke4 = objInvoke2.getClass().getDeclaredMethod("getCodecsSelectableCapabilities", null).invoke(objInvoke2, null);
                                            List list5 = objInvoke4 instanceof List ? (List) objInvoke4 : null;
                                            try {
                                                try {
                                                    if (list5 != null) {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        Iterator it4 = list5.iterator();
                                                        while (true) {
                                                            list = arrayList3;
                                                            if (!it4.hasNext()) {
                                                                break;
                                                            }
                                                            CodecConfigInfo codecConfigInfoA4 = CodecUtils.a(it4.next());
                                                            if (codecConfigInfoA4 != null) {
                                                                arrayList3.add(codecConfigInfoA4);
                                                            }
                                                        }
                                                        objInvoke = objInvoke2.getClass().getDeclaredMethod("getCodecsRemoteCapabilities", null).invoke(objInvoke2, null);
                                                        if (objInvoke instanceof List) {
                                                            list2 = (List) objInvoke;
                                                        } else {
                                                            list2 = null;
                                                        }
                                                        if (list2 != null) {
                                                            arrayList2 = new ArrayList();
                                                            it2 = list2.iterator();
                                                            while (it2.hasNext()) {
                                                                codecConfigInfoA = CodecUtils.a(it2.next());
                                                                if (codecConfigInfoA != null) {
                                                                    arrayList2.add(codecConfigInfoA);
                                                                }
                                                            }
                                                            list4 = arrayList2;
                                                        }
                                                        codecStatusInfo = new CodecStatusInfo(codecConfigInfoA2, arrayList, list, list4);
                                                        for (CodecConfigInfo codecConfigInfo : arrayList) {
                                                            boolean z = Logger.a;
                                                            Log.d(Logger.Companion.a(), "Local: " + codecConfigInfo);
                                                        }
                                                        codecStatusInfo2 = codecStatusInfo;
                                                    } else {
                                                        list = list4;
                                                    }
                                                    objInvoke = objInvoke2.getClass().getDeclaredMethod("getCodecsRemoteCapabilities", null).invoke(objInvoke2, null);
                                                    if (objInvoke instanceof List) {
                                                        list2 = (List) objInvoke;
                                                    } else {
                                                        list2 = null;
                                                    }
                                                    if (list2 != null) {
                                                        arrayList2 = new ArrayList();
                                                        it2 = list2.iterator();
                                                        while (it2.hasNext()) {
                                                            codecConfigInfoA = CodecUtils.a(it2.next());
                                                            if (codecConfigInfoA != null) {
                                                                arrayList2.add(codecConfigInfoA);
                                                            }
                                                        }
                                                        list4 = arrayList2;
                                                    }
                                                } catch (Exception unused) {
                                                }
                                                while (r1.hasNext()) {
                                                    boolean z2 = Logger.a;
                                                    Log.d(Logger.Companion.a(), "Local: " + codecConfigInfo);
                                                }
                                                codecStatusInfo2 = codecStatusInfo;
                                            } catch (Exception e) {
                                                codecStatusInfo2 = codecStatusInfo;
                                                e = e;
                                                boolean z3 = Logger.a;
                                                Log.e(Logger.Companion.a(), "Reflection failed: ", e);
                                            }
                                            codecStatusInfo = new CodecStatusInfo(codecConfigInfoA2, arrayList, list, list4);
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                    }
                                }
                                cVar.i(codecStatusInfo2);
                                adapter.closeProfileProxy(i2, bluetoothProfile);
                            }

                            @Override // android.bluetooth.BluetoothProfile.ServiceListener
                            public final void onServiceDisconnected(int i2) {
                            }
                        }, 2);
                        return;
                    }
                    return;
                }
            }
        }
        mutableLiveData.i(1);
    }

    public static final void s(BudsDetailedInfoViewModel budsDetailedInfoViewModel, BatteryDetails batteryDetails) {
        budsDetailedInfoViewModel.F.i(Integer.valueOf(batteryDetails.c));
        budsDetailedInfoViewModel.G.i(Integer.valueOf(batteryDetails.a));
        budsDetailedInfoViewModel.H.i(Integer.valueOf(batteryDetails.b));
    }

    public final void A() {
        CommonFlow commonFlow;
        BudsState budsState;
        String address = B().getAddress();
        DeviceClientImpl deviceClientImplE = E();
        address.getClass();
        int iN = deviceClientImplE.n(address);
        String str = D1;
        if (iN == 2) {
            BudsSession budsSessionB = AndroidBudsClient.c.a(E().a).b(address);
            if (!((budsSessionB == null || (commonFlow = budsSessionB.i) == null || (budsState = (BudsState) commonFlow.getValue()) == null) ? false : budsState.I)) {
                Log.d(str, "fetchBudsValues skipped because proxy is not ready yet for ".concat(address));
                this.I.i(Boolean.FALSE);
                return;
            } else {
                CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
                DefaultScheduler defaultScheduler = Dispatchers.a;
                BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$fetchBudsValues$1(this, null), 2);
                return;
            }
        }
        if (this.o == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        if (!BluetoothUtils.h(B())) {
            Log.d(str, "fetchBudsValues: BT is not connected SPP Not connected");
            if (this.Q0) {
                Log.d(str, "fetchBudsValues: BT is not connected, but launched from notification. Loading from DB.");
                CloseableCoroutineScope closeableCoroutineScopeA2 = ViewModelKt.a(this);
                DefaultScheduler defaultScheduler2 = Dispatchers.a;
                BuildersKt.c(closeableCoroutineScopeA2, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$fetchBudsValues$3(this, address, null), 2);
                return;
            }
            return;
        }
        Log.d(str, "fetchBudsValues: BT connected SPP Not connected");
        if (this.Q0) {
            Log.d(str, "fetchBudsValues: BT connected, SPP not connected, but launched from notification. Loading from DB.");
            CloseableCoroutineScope closeableCoroutineScopeA3 = ViewModelKt.a(this);
            DefaultScheduler defaultScheduler3 = Dispatchers.a;
            BuildersKt.c(closeableCoroutineScopeA3, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$fetchBudsValues$2(this, address, null), 2);
            return;
        }
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.s;
        if (motoBudsConnectivityManager != null) {
            motoBudsConnectivityManager.h(B(), true);
        } else {
            Intrinsics.f("mMotoBudsConnectivityManager");
            throw null;
        }
    }

    public final BluetoothDevice B() {
        BluetoothDevice bluetoothDevice = this.m1;
        if (bluetoothDevice != null) {
            return bluetoothDevice;
        }
        Intrinsics.f("bluetoothDevice");
        throw null;
    }

    public final BudsDatabaseManager C() {
        BudsDatabaseManager budsDatabaseManager = this.l;
        if (budsDatabaseManager != null) {
            return budsDatabaseManager;
        }
        Intrinsics.f("mBudsDatabaseManager");
        throw null;
    }

    public final FirmwareController D() {
        FirmwareController firmwareController = this.t;
        if (firmwareController != null) {
            return firmwareController;
        }
        Intrinsics.f("mFirmwareController");
        throw null;
    }

    public final DeviceClientImpl E() {
        DeviceClientImpl deviceClientImpl = this.n;
        if (deviceClientImpl != null) {
            return deviceClientImpl;
        }
        Intrinsics.f("mTwsBudsManager");
        throw null;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final ObservableField getN1() {
        return this.n1;
    }

    public final int G() {
        return E().x(B().getAddress());
    }

    public final void H() {
        BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
        BudsStateListenerClient.a(e3.g(this), this.B1);
        BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
        BudsConfigListenerClient.b(e3.g(this), this.C1);
        BudsInitConnectListenerClient budsInitConnectListenerClient = BudsInitConnectListenerClient.a;
        String strG = e3.g(this);
        BudsDetailedInfoViewModel$mBudsInitConnectListener$1 budsDetailedInfoViewModel$mBudsInitConnectListener$1 = this.A1;
        budsDetailedInfoViewModel$mBudsInitConnectListener$1.getClass();
        ConcurrentHashMap concurrentHashMap = BudsInitConnectListenerClient.b;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) concurrentHashMap.get(strG);
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "onInitConnect Listener. First add for macAddress: ".concat(strG));
            concurrentHashMap.put(strG, new CopyOnWriteArrayList(CollectionsKt.j(budsDetailedInfoViewModel$mBudsInitConnectListener$1)));
        } else if (!copyOnWriteArrayList.contains(budsDetailedInfoViewModel$mBudsInitConnectListener$1)) {
            boolean z2 = Logger.a;
            Log.d(Logger.Companion.a(), "onInitConnect Listener. Subsequent add for macAddress: ".concat(strG));
            copyOnWriteArrayList.add(budsDetailedInfoViewModel$mBudsInitConnectListener$1);
            concurrentHashMap.put(strG, copyOnWriteArrayList);
        }
        DeviceClientImpl deviceClientImplE = E();
        String address = B().getAddress();
        address.getClass();
        if (deviceClientImplE.n(address) != 2) {
            DeviceClientImpl deviceClientImplE2 = E();
            String address2 = B().getAddress();
            address2.getClass();
            if (deviceClientImplE2.n(address2) != 1) {
                MotoBudsConnectivityManager motoBudsConnectivityManager = this.s;
                if (motoBudsConnectivityManager == null) {
                    Intrinsics.f("mMotoBudsConnectivityManager");
                    throw null;
                }
                motoBudsConnectivityManager.h(B(), true);
            }
        }
        ODFManager oDFManager = this.p;
        if (oDFManager == null) {
            Intrinsics.f("mODFManager");
            throw null;
        }
        String strValueOf = String.valueOf(this.n1.g);
        String strValueOf2 = String.valueOf(this.p1.g);
        oDFManager.b = strValueOf;
        oDFManager.c = strValueOf2;
    }

    public final boolean I(BudsFeature budsFeature) {
        String str = (String) this.n1.g;
        if (str == null) {
            return false;
        }
        return this.j.f(str, budsFeature, null);
    }

    public final boolean J() {
        String str = (String) this.n1.g;
        if (str == null) {
            str = "";
        }
        return this.j.b(str) == BudType.OWS;
    }

    public final void K() {
        DeviceClientImpl deviceClientImplE = E();
        String address = B().getAddress();
        address.getClass();
        AudioSharingConfig audioSharingConfigF = deviceClientImplE.f(address);
        DeviceClientImpl deviceClientImplE2 = E();
        String strG = e3.g(this);
        if (audioSharingConfigF != null) {
            AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(deviceClientImplE2.a);
            Log.i("AndroidBudsClient", "joinAudioSharing proxy called for device: ".concat(strG));
            synchronized (androidBudsClientA.b) {
                BudsSession budsSessionB = androidBudsClientA.a.b(strG);
                if (budsSessionB != null) {
                    BudsLogger.a(budsSessionB.b, "joinAudioSharing requested");
                    BudsProxy budsProxy = budsSessionB.d;
                    budsProxy.getClass();
                    budsProxy.m(2560, PduParser.a(2, audioSharingConfigF));
                    ConfigInfoManager configInfoManager = budsProxy.y;
                    if (configInfoManager != null) {
                        configInfoManager.d(audioSharingConfigF);
                    }
                }
            }
        }
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$joinAudioSharing$1(this, null), 2);
    }

    public final void L(boolean z) {
        String str = D1;
        e3.A("value is ", str, z);
        MutableLiveData mutableLiveData = this.y0;
        if (z) {
            if (e3.c(this, E(), 27, 1) == 0) {
                Log.d(str, "CaseRecording Toggle turned on successfully");
                mutableLiveData.i(Boolean.TRUE);
                return;
            } else {
                Log.d(str, "failed to set CaseRecording Toggle");
                mutableLiveData.i(Boolean.FALSE);
                return;
            }
        }
        if (e3.c(this, E(), 27, 0) == 0) {
            Log.d(str, "CaseRecording Toggle turned off successfully");
            mutableLiveData.i(Boolean.FALSE);
        } else {
            Log.d(str, "failed to set CaseRecording Toggle");
            mutableLiveData.i(Boolean.TRUE);
        }
    }

    public final void M(boolean z) {
        String str = D1;
        e3.A("on DangerDetection value is ", str, z);
        MutableLiveData mutableLiveData = this.z0;
        DangerDetectionConfig dangerDetectionConfigR = (DangerDetectionConfig) mutableLiveData.d();
        if (dangerDetectionConfigR == null) {
            DeviceClientImpl deviceClientImplE = E();
            String address = B().getAddress();
            address.getClass();
            dangerDetectionConfigR = deviceClientImplE.r(address);
        }
        boolean z2 = e3.c(this, E(), 37, z ? 1 : 0) == 0;
        Log.d(str, "onDangerDetection toggle " + z + " result " + z2);
        if (dangerDetectionConfigR != null) {
            if (z2) {
                mutableLiveData.i(new DangerDetectionConfig(dangerDetectionConfigR.b, z ? 1 : 0));
            } else {
                mutableLiveData.i(dangerDetectionConfigR);
            }
        }
    }

    public final int N(boolean z) {
        String str = D1;
        e3.A("value is ", str, z);
        if (z) {
            if (e3.c(this, E(), 10, 1) == 0) {
                Log.d(str, "onHiResToggled turned on successfully");
                return 0;
            }
            Log.d(str, "failed to set onHiResToggled");
            return 1;
        }
        if (e3.c(this, E(), 10, 0) == 0) {
            Log.d(str, "onHiResToggled turned off successfully");
            return 0;
        }
        Log.d(str, "failed to set onHiResToggled");
        return 1;
    }

    public final int O(boolean z) {
        String str = D1;
        e3.A("value is ", str, z);
        MutableLiveData mutableLiveData = this.P;
        if (z) {
            if (e3.c(this, E(), 11, 1) == 0) {
                Log.d(str, "onLowLatencyToggled turned on successfully");
                mutableLiveData.i(Boolean.TRUE);
                return 0;
            }
            Log.d(str, "failed to set onLowLatencyToggled");
            mutableLiveData.i(Boolean.FALSE);
            return 1;
        }
        if (e3.c(this, E(), 11, 0) == 0) {
            Log.d(str, "onLowLatencyToggled turned off successfully");
            mutableLiveData.i(Boolean.FALSE);
            return 0;
        }
        Log.d(str, "failed to set onLowLatencyToggled");
        mutableLiveData.i(Boolean.TRUE);
        return 1;
    }

    public final void P(View view) {
        BuildersKt.c(ViewModelKt.a(this), null, null, new BudsDetailedInfoViewModel$onMenuClicked$1(this, view, null), 3);
    }

    public final void Q(String str) {
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$preloadBudsImage$1(this, str, null), 2);
    }

    public final void R(Attributes attributes, int i) {
        if (this.m1 != null) {
            String address = B().getAddress();
            MetricsManager metricsManagerA = BudsCore.Companion.a().a();
            address.getClass();
            metricsManagerA.l(address, attributes, i);
        }
    }

    public final void S(int i) {
        DeviceClientImpl deviceClientImplE = E();
        String address = B().getAddress();
        address.getClass();
        deviceClientImplE.D(address, 2, i);
        this.x.k(Boolean.valueOf(i == 1));
    }

    public final void T(String str) {
        str.getClass();
        BluetoothUtils bluetoothUtils = this.o;
        if (bluetoothUtils == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        this.m1 = bluetoothUtils.b(str);
        BluetoothUtils bluetoothUtils2 = this.o;
        if (bluetoothUtils2 == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        ScanBudsEntity scanBudsEntityF = bluetoothUtils2.f(B());
        this.p1.e(scanBudsEntityF.getColourCode());
        this.n1.e(scanBudsEntityF.getModelId());
        Log.d(D1, "setBluetoothDevice: " + B().getAddress());
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$setBluetoothDevice$1(this, str, null), 2);
    }

    public final void U(boolean z) {
        BuildersKt.c(ViewModelKt.a(this), null, null, new BudsDetailedInfoViewModel$setCdmPermissionStatus$1(this, z, null), 3);
    }

    public final void V(int i) {
        Integer num = 3;
        String str = D1;
        e3.y("setEarCanalTestState ", i, str);
        MutableLiveData mutableLiveData = this.z;
        MutableLiveData mutableLiveData2 = this.y;
        if (i == 0) {
            mutableLiveData2.k(Intrinsics.a(mutableLiveData.d(), Boolean.TRUE) ? 2 : 3);
            E();
            B().getAddress().getClass();
            Log.d(str, "Action: " + i + ", Result: null");
            MotoBudsPreferencesManager motoBudsPreferencesManager = this.m;
            if (motoBudsPreferencesManager == null) {
                Intrinsics.f("mMotoBudsPreferencesManager");
                throw null;
            }
            if (motoBudsPreferencesManager.f().getBoolean("test_fail_flag", false)) {
                return;
            }
            mutableLiveData2.k(4);
            return;
        }
        if (i == 1) {
            mutableLiveData2.k(1);
            E();
            B().getAddress().getClass();
            Log.d(str, "Action: " + i + ", Result: null");
            mutableLiveData2.k(4);
            return;
        }
        if (i == 2) {
            mutableLiveData.i(Boolean.TRUE);
            mutableLiveData2.k(2);
            S(1);
        } else if (i == 4) {
            mutableLiveData2.k(4);
        } else if (i == 6) {
            mutableLiveData2.k(num);
        } else {
            if (i != 7) {
                return;
            }
            mutableLiveData2.k(7);
        }
    }

    public final void W(boolean z) {
        BuildersKt.c(ViewModelKt.a(this), null, null, new BudsDetailedInfoViewModel$setIotServicePermissionStatus$1(this, z, null), 3);
    }

    public final void X(String str) {
        BuildersKt.c(ViewModelKt.a(this), null, null, new BudsDetailedInfoViewModel$setLongTapSelectedOption$1(this, str, null), 3);
    }

    public final void Y() {
        this.q0.i(1);
        this.p0.i(1);
        Log.d(D1, "startFitTest");
        this.J.k(Boolean.TRUE);
        DeviceClientImpl deviceClientImplE = E();
        String address = B().getAddress();
        address.getClass();
        deviceClientImplE.D(address, 3, 1);
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$startFitTest$1(this, null), 2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void Z(String str) {
        str.getClass();
        DeviceClientImpl deviceClientImplE = E();
        String strG = e3.g(this);
        AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(deviceClientImplE.a);
        Log.i("AndroidBudsClient", "setName proxy called for device: " + strG + ", name: " + str);
        synchronized (androidBudsClientA.b) {
            BudsSession budsSessionB = androidBudsClientA.a.b(strG);
            if (budsSessionB != null) {
                BudsLogger.d(budsSessionB.b, "Executing setName for: ".concat(str));
                BudsProxy budsProxy = budsSessionB.d;
                budsProxy.getClass();
                byte[] bArrS = StringsKt.s(str);
                if (!budsProxy.i) {
                    Log.w("BudsProxy", "fetch info before ready - allowed for prototype");
                }
                budsProxy.q(7, bArrS);
                NameInfo nameInfo = new NameInfo();
                nameInfo.a = str;
                budsProxy.v(nameInfo);
            }
        }
        Log.d(D1, "buds renamed successfully");
        this.u.i(str);
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$updateBudsName$1(this, str, null), 2);
    }

    public final void a0(boolean z) {
        String str = D1;
        e3.A("value is ", str, z);
        MutableLiveData mutableLiveData = this.e0;
        if (z) {
            if (e3.c(this, E(), 13, 1) == 0) {
                Log.d(str, "updateDualConnection turned on successfully");
                mutableLiveData.i(Boolean.TRUE);
                return;
            } else {
                Log.d(str, "failed to set updateDualConnection");
                mutableLiveData.i(Boolean.FALSE);
                return;
            }
        }
        if (e3.c(this, E(), 13, 0) == 0) {
            Log.d(str, "updateDualConnection turned off successfully");
            mutableLiveData.i(Boolean.FALSE);
        } else {
            Log.d(str, "failed to set updateDualConnection");
            mutableLiveData.i(Boolean.TRUE);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void n() {
        WidgetUtil.b = null;
    }

    public final void t(int i, int i2) {
        e3.s(i, i2, "ANC intent: mode=", ", type=", D1);
        this.v1.f(new Pair(Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public final void u() {
        MutableStateFlow mutableStateFlow = this.q1;
        if (mutableStateFlow.getValue() instanceof FirmwareCheckState.Idle) {
            FirmwareDevice firmwareDevice = this.S0;
            if (firmwareDevice == null) {
                mutableStateFlow.setValue(new FirmwareCheckState.Finished(e3.g(this), false));
                return;
            }
            mutableStateFlow.setValue(FirmwareCheckState.Checking.a);
            D().d(this.s1);
            D().f(firmwareDevice, true);
            BuildersKt.c(ViewModelKt.a(this), null, null, new BudsDetailedInfoViewModel$checkOobFirmwareUpdate$1(this, null), 3);
        }
    }

    public final void v(Integer num, byte[] bArr, String str) {
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$connectAudioSharing$1(this, num, str, bArr, null), 2);
    }

    public final FirmwareDevice w(MotoBudsModel motoBudsModel, float f) {
        CommonBluetoothDevice commonBluetoothDevice = new CommonBluetoothDevice(e3.g(this), B().getName(), 0, (List) null, B().getAddress(), 56);
        String str = motoBudsModel.f;
        String str2 = motoBudsModel.g;
        String strName = motoBudsModel.name();
        String strValueOf = String.valueOf(this.p1.g);
        DeviceClientImpl deviceClientImplE = E();
        String address = B().getAddress();
        address.getClass();
        return new FirmwareDevice(commonBluetoothDevice, str, str2, strName, strValueOf, deviceClientImplE.l(address), f);
    }

    public final void x() {
        this.M0.k(2);
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$disconnectAllAudioSharing$1(this, null), 2);
    }

    public final void y() {
        this.M0.k(2);
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new BudsDetailedInfoViewModel$disconnectAudioSharing$1(this, null), 2);
    }

    public final void z(Context context) {
        String str;
        String address = B().getAddress();
        if (address == null || (str = (String) this.n1.g) == null) {
            return;
        }
        GestureType.BothLongTap bothLongTap = GestureType.BothLongTap.b;
        BudsFeatureManager budsFeatureManager = this.j;
        if (budsFeatureManager.h(str, bothLongTap) || budsFeatureManager.f(str, BudsFeature.LIVE_TRANSLATION, null) || budsFeatureManager.f(str, BudsFeature.AUDIO_SHARING, null)) {
            PrimaryEarbud primaryEarbudY = E().y(address);
            int i = primaryEarbudY != null ? primaryEarbudY.a : 0;
            BudSide.g.getClass();
            BudSide budSideA = BudSide.Companion.a(i);
            ToggleConfigs toggleConfigsA = E().A(address);
            Integer numValueOf = budSideA == BudSide.LEFT ? Integer.valueOf(toggleConfigsA.b[6]) : Integer.valueOf(toggleConfigsA.c[6]);
            if (numValueOf.intValue() == -1 || numValueOf.intValue() == 0) {
                return;
            }
            Log.d(D1, "enforceDefaultBothTapGesture: current config: " + numValueOf);
            boolean zI = budsFeatureManager.i(str);
            boolean zF = budsFeatureManager.f(str, BudsFeature.AUDIO_SHARING, null);
            GestureRepositoryImpl gestureRepositoryImpl = this.i;
            if (zI && !zF) {
                if (numValueOf.intValue() != 18) {
                    gestureRepositoryImpl.h(address, budSideA, 6, 18);
                }
            } else {
                if (zI || !zF || numValueOf.intValue() == 17) {
                    return;
                }
                gestureRepositoryImpl.h(address, budSideA, 6, 17);
            }
        }
    }
}
