package com.motorola.motobuds.audioshare;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.l;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/audioshare/AudioShareModel;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AudioShareModel {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AudioShareModel.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return Arrays.equals((byte[]) null, (byte[]) null);
    }

    public final int hashCode() {
        Boolean.hashCode(false);
        throw null;
    }

    public final String toString() {
        return l.k("AudioShareModel(sourceAddress=null, broadcastId=0, broadcastName=null, isEncrypted=false, broadcastCode=", Arrays.toString((byte[]) null), ")");
    }
}
