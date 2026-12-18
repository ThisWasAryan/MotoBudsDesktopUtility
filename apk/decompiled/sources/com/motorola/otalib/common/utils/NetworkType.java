package com.motorola.otalib.common.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/common/utils/NetworkType;", "", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class NetworkType {
    public static final /* synthetic */ NetworkType[] f;
    public static final /* synthetic */ EnumEntries g;

    /* JADX INFO: Fake field, exist only in values array */
    NetworkType EF5;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/utils/NetworkType$Companion;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        NetworkType[] networkTypeArr = {new NetworkType("UNKNOWN", 0), new NetworkType("GPRS", 1), new NetworkType("EDGE", 2), new NetworkType("UMTS", 3), new NetworkType("CDMA", 4), new NetworkType("EVDO_0", 5), new NetworkType("EVDO_A", 6), new NetworkType("EVDO_B", 7), new NetworkType("OnexRTT", 8), new NetworkType("HSDPA", 9), new NetworkType("HSPA", 10), new NetworkType("IDEN", 11), new NetworkType("LTE", 12), new NetworkType("EHRPD", 13), new NetworkType("HSPAPLUS", 14), new NetworkType("NR", 15)};
        f = networkTypeArr;
        g = EnumEntriesKt.a(networkTypeArr);
    }

    public static NetworkType valueOf(String str) {
        return (NetworkType) Enum.valueOf(NetworkType.class, str);
    }

    public static NetworkType[] values() {
        return (NetworkType[]) f.clone();
    }
}
