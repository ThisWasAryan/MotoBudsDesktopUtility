package com.motorola.motobuds.audioshare;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import com.motorola.bluetooth.services.IMotoBluetoothManager;
import com.motorola.bluetooth.services.compat.BroadcastMetadataCompat;
import com.motorola.motobuds.audioshare.AudioShareClient;
import com.motorola.motobuds.common.Utils;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.m1;
import defpackage.q;
import defpackage.wa;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/audioshare/AudioShareClient;", "", "Listener", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AudioShareClient {
    public static final Companion n = new Companion();
    public static volatile AudioShareClient o;
    public Listener a = null;
    public final Context b;
    public final Handler c;
    public IMotoBluetoothManager d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public String g;
    public AudioShareBudBeacon h;
    public final String i;
    public final int j;
    public final ContextScope k;
    public final AudioShareClient$mCallback$1 l;
    public final AudioShareClient$connection$1 m;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/motorola/motobuds/audioshare/AudioShareClient$Companion;", "", "", "TAG", "Ljava/lang/String;", "SERVICE_PACKAGE", "SERVICE_CLASS", "Lcom/motorola/motobuds/audioshare/AudioShareClient;", "instance", "Lcom/motorola/motobuds/audioshare/AudioShareClient;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public final AudioShareClient a(Context context) {
            AudioShareClient audioShareClient;
            context.getClass();
            AudioShareClient audioShareClient2 = AudioShareClient.o;
            if (audioShareClient2 != null) {
                return audioShareClient2;
            }
            synchronized (this) {
                audioShareClient = AudioShareClient.o;
                if (audioShareClient == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    audioShareClient = new AudioShareClient(applicationContext);
                    AudioShareClient.o = audioShareClient;
                }
            }
            return audioShareClient;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/audioshare/AudioShareClient$Listener;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public interface Listener {
        void b(int i, BroadcastMetadataCompat broadcastMetadataCompat);

        void c();

        void e();

        void f(boolean z);

        void h(int i);

        void i();
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [com.motorola.motobuds.audioshare.AudioShareClient$connection$1] */
    public AudioShareClient(Context context) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
        this.c = new Handler(Looper.getMainLooper());
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.i = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{};:,<.>/?";
        this.j = 16;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        CompletableJob completableJobB = SupervisorKt.b();
        defaultScheduler.getClass();
        this.k = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultScheduler, completableJobB));
        this.l = new AudioShareClient$mCallback$1(this);
        this.m = new ServiceConnection() { // from class: com.motorola.motobuds.audioshare.AudioShareClient$connection$1
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                iBinder.getClass();
                IMotoBluetoothManager iMotoBluetoothManagerC = IMotoBluetoothManager.Stub.c(iBinder);
                final AudioShareClient audioShareClient = this.a;
                audioShareClient.d = iMotoBluetoothManagerC;
                audioShareClient.f.set(true);
                audioShareClient.e.set(false);
                AudioShareClient.a(audioShareClient, new m1(this, audioShareClient));
                Log.i("AudioShareClient", "Service connected: " + componentName);
                try {
                    iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: n1
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            Log.w("AudioShareClient", "Binder died");
                            AudioShareClient audioShareClient2 = audioShareClient;
                            audioShareClient2.f.set(false);
                            audioShareClient2.d = null;
                            audioShareClient2.c.postDelayed(new m1(audioShareClient2), 500L);
                        }
                    }, 0);
                } catch (RemoteException e) {
                    Log.w("AudioShareClient", "linkToDeath failed", e);
                }
                try {
                    IMotoBluetoothManager iMotoBluetoothManager = audioShareClient.d;
                    if (iMotoBluetoothManager != null) {
                        iMotoBluetoothManager.I0(audioShareClient.l);
                    }
                } catch (RemoteException e2) {
                    Log.e("AudioShareClient", "registerAudioSharingCallback failed", e2);
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                Log.w("AudioShareClient", "Service disconnected: " + componentName);
                AudioShareClient audioShareClient = this.a;
                audioShareClient.f.set(false);
                audioShareClient.d = null;
            }
        };
    }

    public static final void a(AudioShareClient audioShareClient, Runnable runnable) {
        audioShareClient.getClass();
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = audioShareClient.c;
        if (Intrinsics.a(looperMyLooper, handler.getLooper())) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public final void b() {
        AtomicBoolean atomicBoolean = this.f;
        boolean z = atomicBoolean.get();
        AtomicBoolean atomicBoolean2 = this.e;
        Log.d("AudioShareClient", "Started binding to MotoAptx " + z + " " + atomicBoolean2.get());
        ContextScope contextScope = this.k;
        if (!CoroutineScopeKt.d(contextScope)) {
            Log.e("AudioShareClient", "Cannot bind: Provided CoroutineScope is already CANCELLED or inactive!");
        } else {
            if (atomicBoolean.get() || atomicBoolean2.get()) {
                return;
            }
            atomicBoolean2.set(true);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            BuildersKt.c(contextScope, DefaultIoScheduler.h, null, new AudioShareClient$bind$1(this, null), 2);
        }
    }

    public final BroadcastMetadataCompat c() {
        IMotoBluetoothManager iMotoBluetoothManager = this.d;
        if (iMotoBluetoothManager != null && iMotoBluetoothManager != null) {
            try {
                return iMotoBluetoothManager.h2();
            } catch (RemoteException e) {
                Log.e("AudioShareClient", "getAidlVersion failed", e);
            }
        }
        return null;
    }

    public final boolean d() {
        IMotoBluetoothManager iMotoBluetoothManager = this.d;
        if (iMotoBluetoothManager == null) {
            return false;
        }
        try {
            iMotoBluetoothManager.getClass();
            return iMotoBluetoothManager.x5();
        } catch (RemoteException e) {
            Log.e("AudioShareClient", "isAudioSharingStart failed", e);
            return false;
        }
    }

    public final boolean e() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.bluetooth.aptxmode", "com.motorola.bluetooth.services.MotoBluetoothService"));
        PackageManager packageManager = this.b.getPackageManager();
        List<ResolveInfo> listQueryIntentServices = packageManager != null ? packageManager.queryIntentServices(intent, 0) : null;
        return (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) ? false : true;
    }

    public final void f(AudioShareBudBeacon audioShareBudBeacon) {
        Log.d("AudioShareClient", "Value changing from " + this.h + " to " + audioShareBudBeacon);
        this.h = audioShareBudBeacon;
        k(audioShareBudBeacon == null);
    }

    public final void g(Listener listener) {
        this.c.post(new q(this, 1, listener));
    }

    public final void h(String str) {
        if (this.d != null) {
            if (d()) {
                try {
                    IMotoBluetoothManager iMotoBluetoothManager = this.d;
                    if (iMotoBluetoothManager != null) {
                        iMotoBluetoothManager.O1();
                    }
                    Log.d("AudioShareClient", "Stopping AudioShare calledBy ".concat(str));
                    return;
                } catch (RemoteException e) {
                    Log.e("AudioShareClient", "stopAudioSharing failed ".concat(str), e);
                    return;
                }
            }
            return;
        }
        OneTimeWorkRequest.Builder builder = new OneTimeWorkRequest.Builder(AudioShareCleanupWorker.class);
        WorkSpec workSpec = builder.c;
        workSpec.expedited = true;
        workSpec.outOfQuotaPolicy = OutOfQuotaPolicy.f;
        builder.d.add("AudioShareCleanup");
        OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) builder.a();
        Context context = this.b;
        context.getClass();
        WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
        workManagerImplC.getClass();
        workManagerImplC.a("AudioShareCleanup", ExistingWorkPolicy.f, oneTimeWorkRequest);
        Log.w("AudioShareClient", "stopAudioSharing: service not connected calledBy ".concat(str));
    }

    public final void i() {
        AtomicBoolean atomicBoolean = this.e;
        Log.d("AudioShareClient", "calling unbind to MotoAptx");
        AtomicBoolean atomicBoolean2 = this.f;
        if (atomicBoolean2.get()) {
            try {
                IMotoBluetoothManager iMotoBluetoothManager = this.d;
                if (iMotoBluetoothManager != null) {
                    iMotoBluetoothManager.s1(this.l);
                }
            } catch (RemoteException e) {
                Log.w("AudioShareClient", "unregisterAudioSharingCallback failed", e);
            }
            try {
                try {
                    this.b.unbindService(this.m);
                } finally {
                    atomicBoolean2.set(false);
                    this.d = null;
                    atomicBoolean.set(false);
                }
            } catch (Exception e2) {
                Log.w("AudioShareClient", "unbindService error", e2);
            }
        }
    }

    public final void j(byte[] bArr, byte[] bArr2) {
        IMotoBluetoothManager iMotoBluetoothManager;
        if (this.d != null && d()) {
            try {
                BroadcastMetadataCompat broadcastMetadataCompatC = c();
                if (broadcastMetadataCompatC == null || (iMotoBluetoothManager = this.d) == null) {
                    return;
                }
                String broadcastName = broadcastMetadataCompatC.getBroadcastName();
                int audioConfigQualityBits = broadcastMetadataCompatC.getAudioConfigQualityBits() - 1;
                if (audioConfigQualityBits < 0) {
                    audioConfigQualityBits = 0;
                }
                iMotoBluetoothManager.A2(broadcastName, audioConfigQualityBits, bArr, bArr2);
            } catch (RemoteException e) {
                Log.e("AudioShareClient", "updateAudioSharing failed", e);
            }
        }
    }

    public final void k(boolean z) {
        String strF;
        String strF2;
        byte[] broadcastCode;
        AudioShareBudBeacon audioShareBudBeacon = this.h;
        if (this.d != null && d()) {
            Context context = this.b;
            if (z || audioShareBudBeacon == null) {
                if (z) {
                    Log.d("AudioShareClient", "current volume is " + ((int) ((byte) AudioShareUtils.b(context))));
                    if (c() != null) {
                        byte[] bArrA = AudioShareUtils.a(new byte[]{(byte) AudioShareUtils.b(context)}, (byte) -15);
                        byte[] bArr = new byte[16];
                        Arrays.fill(bArr, (byte) 0);
                        j(AudioShareUtils.a(Arrays.copyOf(bArr, 16), (byte) -1), bArrA);
                        return;
                    }
                    return;
                }
                return;
            }
            BroadcastMetadataCompat broadcastMetadataCompatC = c();
            byte[] broadcastCode2 = broadcastMetadataCompatC != null ? broadcastMetadataCompatC.getBroadcastCode() : null;
            if (broadcastCode2 == null || broadcastCode2.length != 16) {
                Integer numValueOf = broadcastCode2 != null ? Integer.valueOf(broadcastCode2.length) : null;
                if (broadcastCode2 != null) {
                    Set set = Utils.a;
                    strF = Utils.F(broadcastCode2);
                } else {
                    strF = null;
                }
                Log.e("AudioShareClient", "Invalid broadcast code: size " + numValueOf + " content " + strF);
                return;
            }
            byte[] bArr2 = audioShareBudBeacon.h;
            if (bArr2.length != 10) {
                int length = bArr2.length;
                Set set2 = Utils.a;
                Log.e("AudioShareClient", "Invalid salt size: " + length + " content:" + Utils.F(bArr2));
                return;
            }
            String str = audioShareBudBeacon.f.h;
            str.getClass();
            String strM = StringsKt.M(str, ":", "");
            if (strM.length() != 12) {
                j.x("Failed requirement.");
                return;
            }
            byte[] bArr3 = new byte[6];
            for (int i = 0; i < 6; i++) {
                int i2 = i * 2;
                String strSubstring = strM.substring(i2, i2 + 2);
                CharsKt.b(16);
                bArr3[i] = (byte) Integer.parseInt(strSubstring, 16);
            }
            if (bArr2.length != 10) {
                j.x("Salt must be 10 bytes");
                return;
            }
            byte[] bArr4 = new byte[16];
            System.arraycopy(bArr2, 0, bArr4, 0, 10);
            System.arraycopy(bArr3, 0, bArr4, 10, 6);
            if (broadcastCode2.length != 16) {
                j.x("K must be 16 bytes");
                return;
            }
            byte[] bArr5 = new byte[16];
            for (int i3 = 0; i3 < 16; i3++) {
                int i4 = i3 % 3;
                if (i4 == 0) {
                    bArr5[i3] = (byte) (broadcastCode2[i3] ^ bArr4[i3]);
                } else if (i4 != 1) {
                    bArr5[i3] = (byte) ((((broadcastCode2[i3] & 255) + (bArr4[i3] & 255)) & 255) ^ 85);
                } else {
                    int i5 = broadcastCode2[i3] & 255;
                    bArr5[i3] = (byte) (((i5 >> 7) | ((i5 << 1) & 255)) ^ (bArr4[i3] & 255));
                }
            }
            byte[] bArrA2 = AudioShareUtils.a(bArr5, (byte) -1);
            byte[] bArrA3 = AudioShareUtils.a(bArr3, (byte) -3);
            if (bArrA2 == null || bArrA3 == null) {
                Log.e("AudioShareClient", "LTV building failed");
                return;
            }
            byte[][] bArr6 = {bArrA2, bArrA3};
            int length2 = 0;
            for (int i6 = 0; i6 < 2; i6++) {
                length2 += bArr6[i6].length;
            }
            byte[] bArr7 = new byte[length2];
            int length3 = 0;
            for (int i7 = 0; i7 < 2; i7++) {
                byte[] bArr8 = bArr6[i7];
                System.arraycopy(bArr8, 0, bArr7, length3, bArr8.length);
                length3 += bArr8.length;
            }
            byte[] bArrA4 = AudioShareUtils.a(new byte[]{(byte) AudioShareUtils.b(context)}, (byte) -15);
            if (bArrA4 == null) {
                Log.e("AudioShareClient", "bapMetadataLtv is null");
                return;
            }
            BroadcastMetadataCompat broadcastMetadataCompatC2 = c();
            if (broadcastMetadataCompatC2 == null || (broadcastCode = broadcastMetadataCompatC2.getBroadcastCode()) == null) {
                strF2 = null;
            } else {
                Set set3 = Utils.a;
                strF2 = Utils.F(broadcastCode);
            }
            Set set4 = Utils.a;
            String strF3 = Utils.F(bArr7);
            String strF4 = Utils.F(bArrA4);
            int iB = AudioShareUtils.b(context);
            String strF5 = Utils.F(bArr2);
            String strF6 = Utils.F(bArr4);
            String strF7 = Utils.F(bArr5);
            BroadcastMetadataCompat broadcastMetadataCompatC3 = c();
            Integer numValueOf2 = broadcastMetadataCompatC3 != null ? Integer.valueOf(broadcastMetadataCompatC3.getBroadcastId()) : null;
            StringBuilder sbT = l.t("broadcastCode=", strF2, "\npbpMetadataLtv=", strF3, "\nbapMetadataLtv=");
            e3.B(sbT, strF4, "\nmediaVolume=", iB, "\naddress=");
            wa.o(sbT, str, "salt ", strF5, " buildSalt16Byte ");
            wa.o(sbT, strF6, " obfuscated code ", strF7, "mBroadcastid= ");
            sbT.append(numValueOf2);
            Log.d("AudioShareClient", sbT.toString());
            j(bArr7, bArrA4);
        }
    }
}
