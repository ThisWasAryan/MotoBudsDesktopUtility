package com.motorola.budslib.kmp.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/models/DisconnectReason;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DisconnectReason {
    public static final DisconnectReason f;
    public static final DisconnectReason g;
    public static final DisconnectReason h;
    public static final DisconnectReason i;
    public static final DisconnectReason j;
    public static final DisconnectReason k;
    public static final /* synthetic */ DisconnectReason[] l;
    public static final /* synthetic */ EnumEntries m;

    static {
        DisconnectReason disconnectReason = new DisconnectReason("NONE", 0);
        f = disconnectReason;
        DisconnectReason disconnectReason2 = new DisconnectReason("USER_INITIATED", 1);
        g = disconnectReason2;
        DisconnectReason disconnectReason3 = new DisconnectReason("CONNECTION_LOSS", 2);
        h = disconnectReason3;
        DisconnectReason disconnectReason4 = new DisconnectReason("HANDSHAKE_FAILED", 3);
        i = disconnectReason4;
        DisconnectReason disconnectReason5 = new DisconnectReason("FAILED_TO_ESTABLISH_CONNECTION", 4);
        j = disconnectReason5;
        DisconnectReason disconnectReason6 = new DisconnectReason("UNKNOWN", 5);
        k = disconnectReason6;
        DisconnectReason[] disconnectReasonArr = {disconnectReason, disconnectReason2, disconnectReason3, disconnectReason4, disconnectReason5, disconnectReason6};
        l = disconnectReasonArr;
        m = EnumEntriesKt.a(disconnectReasonArr);
    }

    public static DisconnectReason valueOf(String str) {
        return (DisconnectReason) Enum.valueOf(DisconnectReason.class, str);
    }

    public static DisconnectReason[] values() {
        return (DisconnectReason[]) l.clone();
    }
}
