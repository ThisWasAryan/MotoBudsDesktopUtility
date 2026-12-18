package com.motorola.motobuds.common;

import android.content.Context;
import android.media.AudioManager;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/DeviceStateTracker;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DeviceStateTracker {
    public final AudioManager a;

    public DeviceStateTracker(Context context) {
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        this.a = (AudioManager) systemService;
    }

    public final boolean a() {
        boolean z = Logger.a;
        String strA = Logger.Companion.a();
        AudioManager audioManager = this.a;
        Log.d(strA, "Audio mode: " + audioManager.getMode());
        return ArraysKt.h(new Integer[]{1, 2, 3}, Integer.valueOf(audioManager.getMode()));
    }

    public final boolean b() {
        boolean zIsMusicActive = this.a.isMusicActive();
        boolean z = Logger.a;
        e3.A("Is music: ", Logger.Companion.a(), zIsMusicActive);
        return zIsMusicActive;
    }
}
