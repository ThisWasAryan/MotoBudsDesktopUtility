package com.motorola.motobuds.viewmodel;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.motorola.bluetooth.services.IMotoBluetoothManager;
import com.motorola.bluetooth.services.compat.BroadcastMetadataCompat;
import com.motorola.buds.core.database.entities.AudioShareScannedDeviceEntity;
import com.motorola.motobuds.audioshare.AudioShareBudBeacon;
import com.motorola.motobuds.audioshare.AudioShareClient;
import com.motorola.motobuds.audioshare.AudioShareRepository;
import com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.metrics.BudsStats;
import dagger.hilt.android.lifecycle.HiltViewModel;
import defpackage.e3;
import defpackage.j;
import defpackage.t9;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/viewmodel/AudioShareViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/motorola/motobuds/audioshare/AudioShareClient$Listener;", "Lcom/motorola/motobuds/audioshare/MotoBudsAudioShareBLEScanner$MotoBudsAudioShareBLEScannerInterface;", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AudioShareViewModel extends ViewModel implements AudioShareClient.Listener, MotoBudsAudioShareBLEScanner.MotoBudsAudioShareBLEScannerInterface {
    public static final String z;
    public final Context g;
    public final MotoBudsAudioShareBLEScanner h;
    public final AudioShareRepository i;
    public final AudioShareClient j;
    public String k;
    public final MutableLiveData l;
    public final MutableLiveData m;
    public volatile boolean n;
    public volatile int o;
    public final MutableStateFlow p;
    public final StateFlow q;
    public final MutableStateFlow r;
    public final MutableStateFlow s;
    public final StateFlow t;
    public final SharedFlowImpl u;
    public final SharedFlow v;
    public boolean w;
    public BluetoothUtils x;
    public BudsStats y;

    /* JADX INFO: renamed from: com.motorola.motobuds.viewmodel.AudioShareViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.viewmodel.AudioShareViewModel$1", f = "AudioShareViewModel.kt", l = {100}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioShareViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                final AudioShareViewModel audioShareViewModel = AudioShareViewModel.this;
                Flow<List<AudioShareScannedDeviceEntity>> recentDevices = audioShareViewModel.i.a.getRecentDevices();
                FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.viewmodel.AudioShareViewModel.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        audioShareViewModel.r.setValue((List) obj2);
                        return Unit.a;
                    }
                };
                this.j = 1;
                if (recentDevices.b(flowCollector, this) == coroutineSingletons) {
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
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/motorola/motobuds/viewmodel/AudioShareViewModel$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "AUDIO_SHARE_JOIN_BEACON", "B", "AUDIO_SHARE_FINISH_BEACON", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z2 = Logger.a;
        z = Logger.Companion.a();
    }

    public AudioShareViewModel(Context context, MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner, AudioShareRepository audioShareRepository) {
        motoBudsAudioShareBLEScanner.getClass();
        audioShareRepository.getClass();
        this.g = context;
        this.h = motoBudsAudioShareBLEScanner;
        this.i = audioShareRepository;
        AudioShareClient audioShareClientA = AudioShareClient.n.a(context);
        this.j = audioShareClientA;
        this.k = "";
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.TRUE);
        this.l = mutableLiveData;
        this.m = mutableLiveData;
        EmptyList emptyList = EmptyList.f;
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(emptyList);
        this.p = mutableStateFlowA;
        this.q = FlowKt.c(mutableStateFlowA);
        this.r = StateFlowKt.a(emptyList);
        MutableStateFlow mutableStateFlowA2 = StateFlowKt.a(Boolean.FALSE);
        this.s = mutableStateFlowA2;
        this.t = FlowKt.c(mutableStateFlowA2);
        BufferOverflow bufferOverflow = BufferOverflow.f;
        SharedFlowImpl sharedFlowImplB = SharedFlowKt.b(0, 2);
        this.u = sharedFlowImplB;
        this.v = FlowKt.b(sharedFlowImplB);
        audioShareClientA.g(this);
        Log.d(MotoBudsAudioShareBLEScanner.n, "registerCallBack: ");
        motoBudsAudioShareBLEScanner.c().post(new t9(motoBudsAudioShareBLEScanner, this, 0));
        BuildersKt.c(ViewModelKt.a(this), null, null, new AnonymousClass1(null), 3);
    }

    @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
    public final void b(int i, BroadcastMetadataCompat broadcastMetadataCompat) {
        String str = z;
        Log.d(str, "Metadata id=" + i + " meta=" + broadcastMetadataCompat);
        if (!this.w || broadcastMetadataCompat == null) {
            return;
        }
        Log.d(str, "Received deferred metadata. Starting scan and emitting event.");
        this.w = false;
        this.h.e(i);
        BuildersKt.c(ViewModelKt.a(this), null, null, new AudioShareViewModel$onAudioSharingMetadataChanged$1(this, broadcastMetadataCompat, null), 3);
    }

    @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
    public final void c() {
        o();
    }

    @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
    public final void e() {
        o();
        this.j.f(null);
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new AudioShareViewModel$clearAudioShareState$1(this, null), 2);
    }

    @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
    public final void f(boolean z2) {
        String str = z;
        e3.A("on isAudioShareRunning ", str, z2);
        this.s.setValue(Boolean.valueOf(z2));
        MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner = this.h;
        if (!z2) {
            this.w = false;
            this.p.setValue(EmptyList.f);
            motoBudsAudioShareBLEScanner.f();
            return;
        }
        BroadcastMetadataCompat broadcastMetadataCompatC = this.j.c();
        if (broadcastMetadataCompatC != null) {
            BuildersKt.c(ViewModelKt.a(this), null, null, new AudioShareViewModel$isAudioSharingRunning$1(this, broadcastMetadataCompatC, null), 3);
            motoBudsAudioShareBLEScanner.e(broadcastMetadataCompatC.getBroadcastId());
        } else {
            Log.d(str, "Audio sharing is running but metadata is null. Waiting for metadata update.");
            this.w = true;
        }
    }

    @Override // com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner.MotoBudsAudioShareBLEScannerInterface
    public final void g(ArrayList arrayList) {
        Object obj;
        AudioShareClient audioShareClient = this.j;
        AudioShareBudBeacon audioShareBudBeacon = audioShareClient.h;
        if (audioShareBudBeacon != null) {
            if (arrayList.isEmpty() || arrayList.isEmpty()) {
                Log.d(z, "Tracked device missing. Clearing broadcast code.");
                audioShareClient.k(true);
                audioShareClient.f(null);
                break;
            }
            int size = arrayList.size();
            int i = 0;
            do {
                if (i >= size) {
                    Log.d(z, "Tracked device missing. Clearing broadcast code.");
                    audioShareClient.k(true);
                    audioShareClient.f(null);
                    break;
                }
                obj = arrayList.get(i);
                i++;
            } while (!Intrinsics.a(((AudioShareBudBeacon) obj).f.h, audioShareBudBeacon.f.h));
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (!Intrinsics.a(((AudioShareBudBeacon) obj2).f.f.getAddress(), this.k)) {
                arrayList2.add(obj2);
            }
        }
        List<AudioShareScannedDeviceEntity> list = (List) this.r.getValue();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(arrayList2);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.o(arrayList2, 10));
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            arrayList4.add(((AudioShareBudBeacon) obj3).f.h);
        }
        Set setO0 = CollectionsKt.o0(arrayList4);
        Object systemService = this.g.getSystemService("bluetooth");
        systemService.getClass();
        for (AudioShareScannedDeviceEntity audioShareScannedDeviceEntity : list) {
            if (!setO0.contains(audioShareScannedDeviceEntity.getMacAddress())) {
                BluetoothUtils bluetoothUtils = this.x;
                if (bluetoothUtils == null) {
                    Intrinsics.f("mBluetoothUtils");
                    throw null;
                }
                BluetoothDevice bluetoothDeviceB = bluetoothUtils.b(audioShareScannedDeviceEntity.getMacAddress());
                String name = audioShareScannedDeviceEntity.getName();
                if (name == null) {
                    name = "";
                }
                arrayList3.add(new AudioShareBudBeacon(new BTDeviceDetails(bluetoothDeviceB, name, audioShareScannedDeviceEntity.getMacAddress(), audioShareScannedDeviceEntity.getModelId(), audioShareScannedDeviceEntity.getColorId(), null, 32, null), null, new byte[0], false, new Pair((byte) 0, new byte[0])));
            }
        }
        this.p.setValue(arrayList3);
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new AudioShareViewModel$onDevicesScanned$3(arrayList2, this, null), 2);
    }

    @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
    public final void h(int i) {
        AudioShareClient audioShareClient = this.j;
        String str = "onAudioSharingStarted " + i + " " + audioShareClient.c();
        String str2 = z;
        Log.d(str2, str);
        this.s.setValue(Boolean.TRUE);
        BroadcastMetadataCompat broadcastMetadataCompatC = audioShareClient.c();
        if (broadcastMetadataCompatC != null) {
            this.h.e(i);
            BuildersKt.c(ViewModelKt.a(this), null, null, new AudioShareViewModel$onAudioSharingStarted$1(this, broadcastMetadataCompatC, null), 3);
        } else {
            Log.d(str2, "Audio sharing started but metadata is null. Waiting for metadata update.");
            this.w = true;
        }
    }

    @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
    public final void i() {
        this.s.setValue(Boolean.TRUE);
        BroadcastMetadataCompat broadcastMetadataCompatC = this.j.c();
        if (broadcastMetadataCompatC != null) {
            this.h.e(broadcastMetadataCompatC.getBroadcastId());
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void n() {
        this.j.g(null);
        MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner = this.h;
        motoBudsAudioShareBLEScanner.f();
        Log.d(MotoBudsAudioShareBLEScanner.n, "unregisterCallback: ");
        motoBudsAudioShareBLEScanner.c().post(new t9(motoBudsAudioShareBLEScanner, this, 1));
    }

    public final void o() {
        this.s.setValue(Boolean.FALSE);
        this.w = false;
        this.p.setValue(EmptyList.f);
        this.h.f();
    }

    public final void p(String str, boolean z2) {
        BroadcastMetadataCompat broadcastMetadataCompatC;
        this.k = str;
        AudioShareClient audioShareClient = this.j;
        if (z2) {
            audioShareClient.b();
            return;
        }
        this.s.setValue(Boolean.valueOf(audioShareClient.d()));
        if (!audioShareClient.d() || (broadcastMetadataCompatC = audioShareClient.c()) == null) {
            return;
        }
        BuildersKt.c(ViewModelKt.a(this), null, null, new AudioShareViewModel$initialize$1$1(this, broadcastMetadataCompatC, null), 3);
        this.h.e(broadcastMetadataCompatC.getBroadcastId());
    }

    public final void q() {
        this.s.setValue(Boolean.TRUE);
        AudioShareClient audioShareClient = this.j;
        if (!audioShareClient.d()) {
            audioShareClient.g = "MotoMusicShare".concat(String.format("%03d", Arrays.copyOf(new Object[]{Integer.valueOf(new Random().nextInt(1000))}, 1)));
            String str = audioShareClient.i;
            SecureRandom secureRandom = new SecureRandom();
            int i = audioShareClient.j;
            StringBuilder sb = new StringBuilder(i);
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(str.charAt(secureRandom.nextInt(str.length())));
            }
            String string = sb.toString();
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = string.getBytes(charset);
            bytes.getClass();
            String str2 = audioShareClient.g;
            if (str2 != null) {
                IMotoBluetoothManager iMotoBluetoothManager = audioShareClient.d;
                if (iMotoBluetoothManager == null) {
                    Log.w("AudioShareClient", "startAudioSharing: service not connected, binding");
                    audioShareClient.e.set(false);
                    audioShareClient.f.set(false);
                    audioShareClient.b();
                } else {
                    try {
                        iMotoBluetoothManager.p(str2, bytes);
                    } catch (RemoteException e) {
                        Log.e("AudioShareClient", "startAudioSharing failed", e);
                    }
                }
            }
        }
        audioShareClient.f(null);
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new AudioShareViewModel$startAudioShare$1(this, null), 2);
    }

    public final void r() {
        AudioShareClient audioShareClient = this.j;
        audioShareClient.f(null);
        o();
        audioShareClient.h(z + " stopAudioShare()");
    }
}
