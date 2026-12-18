package com.motorola.motobuds.player;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/player/AppMediaPlayer;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AppMediaPlayer {
    public final Context a;
    public final CoroutineScope b;
    public final CoroutineDispatcher c;
    public MediaPlayer d;
    public AudioFocusRequest e;
    public final AudioManager f;

    public AppMediaPlayer(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        coroutineScope.getClass();
        this.a = context;
        this.b = coroutineScope;
        this.c = coroutineDispatcher;
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        this.f = (AudioManager) systemService;
    }

    public final void a() {
        if (this.d == null) {
            return;
        }
        AudioFocusRequest.Builder builder = new AudioFocusRequest.Builder(4);
        AudioAttributes.Builder builder2 = new AudioAttributes.Builder();
        builder2.setUsage(1);
        builder2.setContentType(2);
        builder.setAudioAttributes(builder2.build());
        AudioFocusRequest audioFocusRequestBuild = builder.build();
        this.f.requestAudioFocus(audioFocusRequestBuild);
        this.e = audioFocusRequestBuild;
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    public final void b() {
        MediaPlayer mediaPlayer = this.d;
        this.d = null;
        BuildersKt.c(this.b, this.c, null, new AppMediaPlayer$release$1(mediaPlayer, null), 2);
        AudioFocusRequest audioFocusRequest = this.e;
        if (audioFocusRequest != null) {
            this.f.abandonAudioFocusRequest(audioFocusRequest);
        }
    }
}
