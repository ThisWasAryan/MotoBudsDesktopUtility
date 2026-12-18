package com.motorola.motobuds.audioshare;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.bluetooth.services.IAudioSharingCallback;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/audioshare/AudioShareClient$mCallback$1", "Lcom/motorola/bluetooth/services/IAudioSharingCallback$Stub;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AudioShareClient$mCallback$1 extends IAudioSharingCallback.Stub {
    public static final /* synthetic */ int l = 0;
    public final /* synthetic */ AudioShareClient k;

    public AudioShareClient$mCallback$1(AudioShareClient audioShareClient) {
        this.k = audioShareClient;
        attachInterface(this, "com.motorola.bluetooth.services.IAudioSharingCallback");
    }
}
