package com.lenovo.quantum.sdk.connection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/lenovo/quantum/sdk/connection/ConnectionStatus;", "", "UNKNOWN", "CONNECTED", "DISCONNECTED", "ERROR", "DIED", "NOT_AVAILABLE", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class ConnectionStatus {
    public static final ConnectionStatus CONNECTED;
    public static final ConnectionStatus DIED;
    public static final ConnectionStatus DISCONNECTED;
    public static final ConnectionStatus ERROR;
    public static final ConnectionStatus NOT_AVAILABLE;
    public static final ConnectionStatus UNKNOWN;
    public static final /* synthetic */ ConnectionStatus[] f;
    public static final /* synthetic */ EnumEntries g;

    static {
        ConnectionStatus connectionStatus = new ConnectionStatus("UNKNOWN", 0);
        UNKNOWN = connectionStatus;
        ConnectionStatus connectionStatus2 = new ConnectionStatus("CONNECTED", 1);
        CONNECTED = connectionStatus2;
        ConnectionStatus connectionStatus3 = new ConnectionStatus("DISCONNECTED", 2);
        DISCONNECTED = connectionStatus3;
        ConnectionStatus connectionStatus4 = new ConnectionStatus("ERROR", 3);
        ERROR = connectionStatus4;
        ConnectionStatus connectionStatus5 = new ConnectionStatus("DIED", 4);
        DIED = connectionStatus5;
        ConnectionStatus connectionStatus6 = new ConnectionStatus("NOT_AVAILABLE", 5);
        NOT_AVAILABLE = connectionStatus6;
        ConnectionStatus[] connectionStatusArr = {connectionStatus, connectionStatus2, connectionStatus3, connectionStatus4, connectionStatus5, connectionStatus6};
        f = connectionStatusArr;
        g = EnumEntriesKt.a(connectionStatusArr);
    }

    @NotNull
    public static EnumEntries<ConnectionStatus> getEntries() {
        return g;
    }

    public static ConnectionStatus valueOf(String str) {
        return (ConnectionStatus) Enum.valueOf(ConnectionStatus.class, str);
    }

    public static ConnectionStatus[] values() {
        return (ConnectionStatus[]) f.clone();
    }
}
