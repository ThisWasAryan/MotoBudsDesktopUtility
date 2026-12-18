package com.motorola.motobuds.audioshare;

import android.content.Context;
import android.media.AudioManager;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Logger;
import defpackage.e3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/audioshare/AudioShareUtils;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AudioShareUtils {
    public static byte[] a(byte[] bArr, byte b) {
        if (bArr.length == 0) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = (byte) (length + 1);
        bArr2[1] = b;
        System.arraycopy(bArr, 0, bArr2, 2, length);
        return bArr2;
    }

    public static int b(Context context) {
        context.getClass();
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            boolean z = Logger.a;
            Log.e(Logger.Companion.a(), "AudioManager is null");
            return -1;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        boolean z2 = Logger.a;
        e3.y("Current media volume: ", streamVolume, Logger.Companion.a());
        return streamVolume;
    }
}
