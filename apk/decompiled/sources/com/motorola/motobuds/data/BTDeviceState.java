package com.motorola.motobuds.data;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/BTDeviceState;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BTDeviceState {
    public static final BTDeviceState f;
    public static final BTDeviceState g;
    public static final /* synthetic */ BTDeviceState[] h;
    public static final /* synthetic */ EnumEntries i;

    static {
        BTDeviceState bTDeviceState = new BTDeviceState("CONNECTED", 0);
        f = bTDeviceState;
        BTDeviceState bTDeviceState2 = new BTDeviceState("DISCONNECTED", 1);
        g = bTDeviceState2;
        BTDeviceState[] bTDeviceStateArr = {bTDeviceState, bTDeviceState2};
        h = bTDeviceStateArr;
        i = EnumEntriesKt.a(bTDeviceStateArr);
    }

    public static BTDeviceState valueOf(String str) {
        return (BTDeviceState) Enum.valueOf(BTDeviceState.class, str);
    }

    public static BTDeviceState[] values() {
        return (BTDeviceState[]) h.clone();
    }
}
