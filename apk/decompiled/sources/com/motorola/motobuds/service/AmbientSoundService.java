package com.motorola.motobuds.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AmbientSoundPreset;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.interfaces.BudConnectionStateListener;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/motorola/motobuds/service/AmbientSoundService;", "Landroid/app/Service;", "<init>", "()V", "Companion", "LocalBinder", "LoopingMediaPlayer", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class AmbientSoundService extends Hilt_AmbientSoundService {
    public static final String J;
    public final StateFlow A;
    public final MutableStateFlow B;
    public final StateFlow C;
    public final MutableStateFlow D;
    public final StateFlow E;
    public final MutableStateFlow F;
    public final StateFlow G;
    public final MutableStateFlow H;
    public final AmbientSoundService$noisyReceiver$1 I;
    public final LocalBinder i = new LocalBinder(this);
    public final ContextScope j;
    public Job k;
    public Job l;
    public AudioManager m;
    public a n;
    public boolean o;
    public MotoBudsPreferencesManager p;
    public MotoBudsConnectivityManager q;
    public BudsFeatureManager r;
    public final AmbientSoundService$mBudConnectionStateListener$1 s;
    public String t;
    public final ConcurrentHashMap u;
    public final MutableStateFlow v;
    public final StateFlow w;
    public final MutableStateFlow x;
    public final StateFlow y;
    public final MutableStateFlow z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/motorola/motobuds/service/AmbientSoundService$Companion;", "", "", "NOTIFICATION_ID", "I", "", "CHANNEL_ID", "Ljava/lang/String;", "TAG", "ACTION_STOP", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/service/AmbientSoundService$LocalBinder;", "Landroid/os/Binder;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class LocalBinder extends Binder {
        public final WeakReference k;

        public LocalBinder(AmbientSoundService ambientSoundService) {
            this.k = new WeakReference(ambientSoundService);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/service/AmbientSoundService$LoopingMediaPlayer;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class LoopingMediaPlayer {
        public final AmbientSoundService a;
        public final int b;
        public MediaPlayer d;
        public MediaPlayer e;
        public volatile boolean g;
        public final b h;
        public final Object c = new Object();
        public float f = 1.0f;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v2, types: [android.media.MediaPlayer$OnCompletionListener, com.motorola.motobuds.service.b] */
        public LoopingMediaPlayer(AmbientSoundService ambientSoundService, int i) throws Exception {
            this.a = ambientSoundService;
            this.b = i;
            ?? r2 = new MediaPlayer.OnCompletionListener() { // from class: com.motorola.motobuds.service.b
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    AmbientSoundService.LoopingMediaPlayer loopingMediaPlayer = this.a;
                    synchronized (loopingMediaPlayer.c) {
                        MediaPlayer mediaPlayer2 = loopingMediaPlayer.d;
                        loopingMediaPlayer.d = loopingMediaPlayer.e;
                        loopingMediaPlayer.e = mediaPlayer2;
                        if (mediaPlayer2 != null) {
                            try {
                                mediaPlayer2.reset();
                                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = loopingMediaPlayer.a.getResources().openRawResourceFd(loopingMediaPlayer.b);
                                if (assetFileDescriptorOpenRawResourceFd != null) {
                                    try {
                                        mediaPlayer2.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                                        mediaPlayer2.prepare();
                                        float f = loopingMediaPlayer.f;
                                        mediaPlayer2.setVolume(f, f);
                                        assetFileDescriptorOpenRawResourceFd.close();
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            CloseableKt.a(assetFileDescriptorOpenRawResourceFd, th);
                                            throw th2;
                                        }
                                    }
                                }
                                MediaPlayer mediaPlayer3 = loopingMediaPlayer.d;
                                if (mediaPlayer3 != null) {
                                    mediaPlayer3.setNextMediaPlayer(mediaPlayer2);
                                }
                                MediaPlayer mediaPlayer4 = loopingMediaPlayer.d;
                                if (mediaPlayer4 != null) {
                                    mediaPlayer4.setOnCompletionListener(loopingMediaPlayer.h);
                                }
                            } catch (Exception e) {
                                Log.e(AmbientSoundService.J, "Failed to re-prepare nextPlayer for looping.", e);
                            }
                        }
                    }
                }
            };
            this.h = r2;
            try {
                MediaPlayer mediaPlayerCreate = MediaPlayer.create(ambientSoundService, i);
                if (mediaPlayerCreate == null) {
                    throw new IllegalStateException("Failed to create currentPlayer for resId " + i);
                }
                this.d = mediaPlayerCreate;
                MediaPlayer mediaPlayerCreate2 = MediaPlayer.create(ambientSoundService, i);
                if (mediaPlayerCreate2 == null) {
                    throw new IllegalStateException("Failed to create nextPlayer for resId " + i);
                }
                this.e = mediaPlayerCreate2;
                MediaPlayer mediaPlayer = this.d;
                if (mediaPlayer != null) {
                    mediaPlayer.setNextMediaPlayer(mediaPlayerCreate2);
                }
                MediaPlayer mediaPlayer2 = this.d;
                if (mediaPlayer2 != 0) {
                    mediaPlayer2.setOnCompletionListener(r2);
                }
            } catch (Exception e) {
                MediaPlayer mediaPlayer3 = this.d;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.release();
                }
                MediaPlayer mediaPlayer4 = this.e;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.release();
                }
                throw e;
            }
        }

        public final void a() {
            synchronized (this.c) {
                try {
                    MediaPlayer mediaPlayer = this.d;
                    if (mediaPlayer != null) {
                        mediaPlayer.release();
                    }
                    MediaPlayer mediaPlayer2 = this.e;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.release();
                    }
                    this.d = null;
                    this.e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b(float f, float f2) {
            synchronized (this.c) {
                try {
                    this.f = f;
                    MediaPlayer mediaPlayer = this.d;
                    if (mediaPlayer != null) {
                        mediaPlayer.setVolume(f, f2);
                    }
                    MediaPlayer mediaPlayer2 = this.e;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.setVolume(f, f2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() {
            MediaPlayer mediaPlayer;
            MediaPlayer mediaPlayer2;
            synchronized (this.c) {
                try {
                    try {
                        MediaPlayer mediaPlayer3 = this.d;
                        if (mediaPlayer3 != null && mediaPlayer3.isPlaying() && (mediaPlayer2 = this.d) != null) {
                            mediaPlayer2.stop();
                        }
                        MediaPlayer mediaPlayer4 = this.e;
                        if (mediaPlayer4 != null && mediaPlayer4.isPlaying() && (mediaPlayer = this.e) != null) {
                            mediaPlayer.stop();
                        }
                    } catch (IllegalStateException e) {
                        Log.w(AmbientSoundService.J, "Error stopping media player", e);
                    }
                    this.g = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static {
        boolean z = Logger.a;
        J = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.motorola.motobuds.service.AmbientSoundService$mBudConnectionStateListener$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.motorola.motobuds.service.AmbientSoundService$noisyReceiver$1] */
    public AmbientSoundService() {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        MainCoroutineDispatcher mainCoroutineDispatcher = MainDispatcherLoader.a;
        JobImpl jobImplA = JobKt.a();
        mainCoroutineDispatcher.getClass();
        this.j = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(mainCoroutineDispatcher, jobImplA));
        this.s = new BudConnectionStateListener() { // from class: com.motorola.motobuds.service.AmbientSoundService$mBudConnectionStateListener$1
            @Override // com.motorola.motobuds.interfaces.BudConnectionStateListener
            public final void a(String str, boolean z) {
                str.getClass();
                Log.d(AmbientSoundService.J, "onLeAudioStateChanged: state=" + z + ", device=" + str);
                AmbientSoundService.a(this.a, z, str);
            }

            @Override // com.motorola.motobuds.interfaces.BudConnectionStateListener
            public final void b(String str, boolean z) {
                str.getClass();
                Log.d(AmbientSoundService.J, "onBTProfileConnectionStateChanged: state=" + z + ", device=" + str);
                AmbientSoundService.a(this.a, z, str);
            }
        };
        this.u = new ConcurrentHashMap();
        Boolean bool = Boolean.FALSE;
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(bool);
        this.v = mutableStateFlowA;
        this.w = mutableStateFlowA;
        MutableStateFlow mutableStateFlowA2 = StateFlowKt.a(SetsKt.d("rain"));
        this.x = mutableStateFlowA2;
        this.y = mutableStateFlowA2;
        MutableStateFlow mutableStateFlowA3 = StateFlowKt.a(Float.valueOf(0.5f));
        this.z = mutableStateFlowA3;
        this.A = mutableStateFlowA3;
        MutableStateFlow mutableStateFlowA4 = StateFlowKt.a(0);
        this.B = mutableStateFlowA4;
        this.C = mutableStateFlowA4;
        MutableStateFlow mutableStateFlowA5 = StateFlowKt.a(0L);
        this.D = mutableStateFlowA5;
        this.E = mutableStateFlowA5;
        MutableStateFlow mutableStateFlowA6 = StateFlowKt.a(bool);
        this.F = mutableStateFlowA6;
        this.G = mutableStateFlowA6;
        this.H = StateFlowKt.a(bool);
        this.I = new BroadcastReceiver() { // from class: com.motorola.motobuds.service.AmbientSoundService$noisyReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                context.getClass();
                intent.getClass();
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    Log.d(AmbientSoundService.J, "Audio becoming noisy - pausing ambient sound playback.");
                    this.a.f();
                }
            }
        };
    }

    public static final void a(AmbientSoundService ambientSoundService, boolean z, String str) {
        if (z) {
            return;
        }
        MotoBudsConnectivityManager motoBudsConnectivityManager = ambientSoundService.q;
        if (motoBudsConnectivityManager == null) {
            Intrinsics.f("mMotoBudsConnectivityManager");
            throw null;
        }
        if (ambientSoundService.e(motoBudsConnectivityManager.i().b(str))) {
            if (Intrinsics.a(str, ambientSoundService.t) || ambientSoundService.t == null) {
                Log.d(J, "Active session bud disconnected - pausing ambient sound playback.");
                ambientSoundService.f();
            }
        }
    }

    public final Notification b() {
        String string;
        String string2;
        String str = this.t;
        if (str == null) {
            str = "";
        }
        Intent intent = new Intent(this, (Class<?>) BudsDetailedInfoActivity.class);
        intent.putExtra("mac_address", str);
        intent.setFlags(603979776);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
        MutableStateFlow mutableStateFlow = this.D;
        if (((Number) mutableStateFlow.getValue()).longValue() > 0) {
            string = Utils.d(((Number) mutableStateFlow.getValue()).longValue());
            string2 = getString(R.string.ambient_sound_notification_content);
            string2.getClass();
        } else {
            string = getString(R.string.ambient_sound_title);
            string.getClass();
            string2 = getString(R.string.ambient_sound_notification_content);
            string2.getClass();
        }
        Intent intent2 = new Intent(this, (Class<?>) AmbientSoundService.class);
        intent2.setAction("com.motorola.motobuds.action.STOP_AMBIENT_SOUND");
        PendingIntent service = PendingIntent.getService(this, 1, intent2, 201326592);
        RemoteViews remoteViews = new RemoteViews(getPackageName(), R.layout.notification_ambient_sound);
        remoteViews.setTextViewText(R.id.notification_title, string);
        remoteViews.setTextViewText(R.id.notification_text, string2);
        remoteViews.setOnClickPendingIntent(R.id.notification_button_stop, service);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "AmbientSoundChannel_v4");
        builder.v.icon = R.drawable.ic_sound_master;
        builder.q = ContextCompat.c(this, R.color.button_dialog_outlined_normal_state_text_colour);
        builder.s = remoteViews;
        builder.e(new NotificationCompat.DecoratedCustomViewStyle());
        builder.g = activity;
        builder.c(2, true);
        Notification notificationA = builder.a();
        notificationA.getClass();
        return notificationA;
    }

    public final MotoBudsPreferencesManager c() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.p;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    public final boolean e(BluetoothDevice bluetoothDevice) {
        BudsFeatureManager budsFeatureManager = this.r;
        if (budsFeatureManager == null) {
            Intrinsics.f("mBudsFeatureManager");
            throw null;
        }
        BudsFeature budsFeature = BudsFeature.ACTIVE_NOISE_CANCELLATION;
        bluetoothDevice.getClass();
        if (ContextCompat.a(budsFeatureManager.a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return false;
        }
        return budsFeatureManager.b.e(bluetoothDevice, 129);
    }

    public final void f() {
        this.t = null;
        this.o = false;
        Boolean bool = Boolean.FALSE;
        this.v.setValue(bool);
        this.F.setValue(bool);
        g();
        Job job = this.k;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        Job job2 = this.l;
        if (job2 != null) {
            ((JobSupport) job2).i(null);
        }
        this.B.setValue(0);
        this.D.setValue(0L);
        stopForeground(1);
        stopSelf();
    }

    public final void g() {
        Collection<LoopingMediaPlayer> collectionValues = this.u.values();
        collectionValues.getClass();
        for (LoopingMediaPlayer loopingMediaPlayer : collectionValues) {
            try {
                if (loopingMediaPlayer.g) {
                    loopingMediaPlayer.c();
                }
                loopingMediaPlayer.a();
            } catch (Exception e) {
                Log.w(J, "Error stopping media player during release", e);
            }
        }
        this.u.clear();
    }

    public final void h(float f) {
        this.z.setValue(Float.valueOf(f));
        Collection collectionValues = this.u.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((LoopingMediaPlayer) it.next()).b(f, f);
        }
        c().f().edit().putFloat("ambient_sound_master_vol", f).apply();
    }

    public final void i(String str) {
        startForegroundService(new Intent(this, (Class<?>) AmbientSoundService.class));
        this.t = str;
        this.v.setValue(Boolean.TRUE);
        this.H.setValue(Boolean.FALSE);
        g();
        Iterator it = ((Iterable) this.x.getValue()).iterator();
        while (it.hasNext()) {
            j((String) it.next(), true);
        }
        Job job = this.l;
        Object obj = null;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        this.l = BuildersKt.c(this.j, null, null, new AmbientSoundService$performFadeIn$1(this, null), 3);
        if (((Number) this.B.getValue()).intValue() > 0) {
            k();
        }
        startForeground(2026, b());
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.q;
        if (motoBudsConnectivityManager == null) {
            Intrinsics.f("mMotoBudsConnectivityManager");
            throw null;
        }
        Log.d(MotoBudsConnectivityManager.z, "getConnectedDevices: ");
        ArrayList arrayList = new ArrayList(motoBudsConnectivityManager.l);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (e((BluetoothDevice) obj2)) {
                obj = obj2;
                break;
            }
        }
        BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
        if (bluetoothDevice != null) {
            MetricsManager metricsManagerA = BudsCore.Companion.a().a();
            String address = bluetoothDevice.getAddress();
            address.getClass();
            metricsManagerA.l(address, Attributes.P0, 1);
        }
    }

    public final void j(String str, boolean z) {
        Object next;
        Log.d(J, "startSingleTrack: soundId=" + str);
        l(str);
        AmbientSoundPreset.j.getClass();
        str.getClass();
        Iterator it = ((AbstractList) AmbientSoundPreset.m).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((AmbientSoundPreset) next).f.equals(str));
        AmbientSoundPreset ambientSoundPreset = (AmbientSoundPreset) next;
        if (ambientSoundPreset == null) {
            Log.e(J, "Invalid soundId: ".concat(str));
            return;
        }
        try {
            LoopingMediaPlayer loopingMediaPlayer = new LoopingMediaPlayer(this, ambientSoundPreset.i);
            float fFloatValue = z ? 0.0f : ((Number) this.z.getValue()).floatValue();
            loopingMediaPlayer.b(fFloatValue, fFloatValue);
            synchronized (loopingMediaPlayer.c) {
                try {
                    MediaPlayer mediaPlayer = loopingMediaPlayer.d;
                    if (mediaPlayer != null) {
                        mediaPlayer.start();
                    }
                    loopingMediaPlayer.g = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.u.put(str, loopingMediaPlayer);
            Log.d(J, "Successfully started player for " + str + ", volume=" + fFloatValue);
        } catch (Exception e) {
            Log.e(J, "Failed to create media player for sound ".concat(str), e);
        }
    }

    public final void k() {
        Job job = this.k;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        this.H.setValue(Boolean.FALSE);
        this.k = BuildersKt.c(this.j, null, null, new AmbientSoundService$startTimerCountdown$1(this, null), 3);
    }

    public final void l(String str) {
        LoopingMediaPlayer loopingMediaPlayer = (LoopingMediaPlayer) this.u.remove(str);
        if (loopingMediaPlayer != null) {
            if (loopingMediaPlayer.g) {
                loopingMediaPlayer.c();
            }
            loopingMediaPlayer.a();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.media.AudioManager$OnModeChangedListener, com.motorola.motobuds.service.a] */
    @Override // com.motorola.motobuds.service.Hilt_AmbientSoundService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            NotificationChannel notificationChannel = new NotificationChannel("AmbientSoundChannel_v4", getString(R.string.ambient_sound_title), 4);
            notificationChannel.setDescription(getString(R.string.ambient_sound_title));
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            Object systemService = getSystemService("notification");
            systemService.getClass();
            ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        } catch (Exception e) {
            Log.w(J, "Failed to create notification channel", e);
        }
        Object systemService2 = getSystemService("audio");
        systemService2.getClass();
        this.m = (AudioManager) systemService2;
        String string = c().f().getString("last_active_sound_ids", "rain");
        List listN = StringsKt.N(string != null ? string : "rain", new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        this.x.setValue(CollectionsKt.o0(arrayList));
        this.z.setValue(Float.valueOf(c().f().getFloat("ambient_sound_master_vol", 0.5f)));
        int i = c().f().getInt("ambient_sound_timer_duration", 0);
        this.B.setValue(Integer.valueOf(i));
        this.D.setValue(Long.valueOf(((long) i) * 60));
        registerReceiver(this.I, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        ?? r0 = new AudioManager.OnModeChangedListener() { // from class: com.motorola.motobuds.service.a
            @Override // android.media.AudioManager.OnModeChangedListener
            public final void onModeChanged(int i2) {
                AmbientSoundService ambientSoundService = this.a;
                MutableStateFlow mutableStateFlow = ambientSoundService.v;
                String str = AmbientSoundService.J;
                e3.y("Audio mode changed: ", i2, str);
                if (i2 != 0) {
                    if (i2 == 1 || i2 == 2 || i2 == 3) {
                        Log.d(str, "In-call/ringtone mode detected - suspending ambient sound playback.");
                        if (((Boolean) mutableStateFlow.getValue()).booleanValue()) {
                            ambientSoundService.o = true;
                            mutableStateFlow.setValue(Boolean.FALSE);
                            ambientSoundService.g();
                            Job job = ambientSoundService.k;
                            if (job != null) {
                                ((JobSupport) job).i(null);
                            }
                            Job job2 = ambientSoundService.l;
                            if (job2 != null) {
                                ((JobSupport) job2).i(null);
                            }
                            Object systemService3 = ambientSoundService.getSystemService("notification");
                            systemService3.getClass();
                            ((NotificationManager) systemService3).notify(2026, ambientSoundService.b());
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (ambientSoundService.o) {
                    Log.d(str, "Call ended (MODE_NORMAL) - resuming ambient sound playback.");
                    if (ambientSoundService.o) {
                        ambientSoundService.o = false;
                        mutableStateFlow.setValue(Boolean.TRUE);
                        ambientSoundService.H.setValue(Boolean.FALSE);
                        ambientSoundService.g();
                        Iterator it = ((Iterable) ambientSoundService.x.getValue()).iterator();
                        while (it.hasNext()) {
                            ambientSoundService.j((String) it.next(), true);
                        }
                        Job job3 = ambientSoundService.l;
                        if (job3 != null) {
                            ((JobSupport) job3).i(null);
                        }
                        ambientSoundService.l = BuildersKt.c(ambientSoundService.j, null, null, new AmbientSoundService$performFadeIn$1(ambientSoundService, null), 3);
                        if (((Number) ambientSoundService.B.getValue()).intValue() > 0) {
                            ambientSoundService.k();
                        }
                        Object systemService4 = ambientSoundService.getSystemService("notification");
                        systemService4.getClass();
                        ((NotificationManager) systemService4).notify(2026, ambientSoundService.b());
                    }
                }
            }
        };
        this.n = r0;
        AudioManager audioManager = this.m;
        if (audioManager == 0) {
            Intrinsics.f("mAudioManager");
            throw null;
        }
        audioManager.addOnModeChangedListener(ContextCompat.f(this), r0);
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.q;
        if (motoBudsConnectivityManager == null) {
            Intrinsics.f("mMotoBudsConnectivityManager");
            throw null;
        }
        motoBudsConnectivityManager.c(this.s);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        CoroutineScopeKt.b(this.j, null);
        g();
        Job job = this.k;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        Job job2 = this.l;
        if (job2 != null) {
            ((JobSupport) job2).i(null);
        }
        try {
            unregisterReceiver(this.I);
        } catch (Exception unused) {
        }
        a aVar = this.n;
        if (aVar != null) {
            AudioManager audioManager = this.m;
            if (audioManager == null) {
                Intrinsics.f("mAudioManager");
                throw null;
            }
            audioManager.removeOnModeChangedListener(aVar);
            this.n = null;
        }
        try {
            MotoBudsConnectivityManager motoBudsConnectivityManager = this.q;
            if (motoBudsConnectivityManager == null) {
                Intrinsics.f("mMotoBudsConnectivityManager");
                throw null;
            }
            AmbientSoundService$mBudConnectionStateListener$1 ambientSoundService$mBudConnectionStateListener$1 = this.s;
            ambientSoundService$mBudConnectionStateListener$1.getClass();
            motoBudsConnectivityManager.w.remove(ambientSoundService$mBudConnectionStateListener$1);
            super.onDestroy();
        } catch (Exception unused2) {
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null || !Intrinsics.a(intent.getAction(), "com.motorola.motobuds.action.STOP_AMBIENT_SOUND")) {
            return 2;
        }
        f();
        return 2;
    }
}
