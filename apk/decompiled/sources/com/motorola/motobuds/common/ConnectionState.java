package com.motorola.motobuds.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/ConnectionState;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ConnectionState {
    public static final ConnectionState f;
    public static final ConnectionState g;
    public static final ConnectionState h;
    public static final /* synthetic */ ConnectionState[] i;
    public static final /* synthetic */ EnumEntries j;

    static {
        ConnectionState connectionState = new ConnectionState("CONNECTED", 0);
        f = connectionState;
        ConnectionState connectionState2 = new ConnectionState("CONNECTING", 1);
        g = connectionState2;
        ConnectionState connectionState3 = new ConnectionState("DISCONNECTING", 2);
        ConnectionState connectionState4 = new ConnectionState("DISCONNECTED", 3);
        h = connectionState4;
        ConnectionState[] connectionStateArr = {connectionState, connectionState2, connectionState3, connectionState4};
        i = connectionStateArr;
        j = EnumEntriesKt.a(connectionStateArr);
    }

    public static ConnectionState valueOf(String str) {
        return (ConnectionState) Enum.valueOf(ConnectionState.class, str);
    }

    public static ConnectionState[] values() {
        return (ConnectionState[]) i.clone();
    }
}
