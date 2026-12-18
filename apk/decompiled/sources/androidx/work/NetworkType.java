package androidx.work;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/NetworkType;", "", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class NetworkType {
    public static final NetworkType f;
    public static final NetworkType g;
    public static final NetworkType h;
    public static final NetworkType i;
    public static final NetworkType j;
    public static final NetworkType k;
    public static final /* synthetic */ NetworkType[] l;

    static {
        NetworkType networkType = new NetworkType("NOT_REQUIRED", 0);
        f = networkType;
        NetworkType networkType2 = new NetworkType("CONNECTED", 1);
        g = networkType2;
        NetworkType networkType3 = new NetworkType("UNMETERED", 2);
        h = networkType3;
        NetworkType networkType4 = new NetworkType("NOT_ROAMING", 3);
        i = networkType4;
        NetworkType networkType5 = new NetworkType("METERED", 4);
        j = networkType5;
        NetworkType networkType6 = new NetworkType("TEMPORARILY_UNMETERED", 5);
        k = networkType6;
        l = new NetworkType[]{networkType, networkType2, networkType3, networkType4, networkType5, networkType6};
    }

    public static NetworkType valueOf(String str) {
        return (NetworkType) Enum.valueOf(NetworkType.class, str);
    }

    public static NetworkType[] values() {
        return (NetworkType[]) l.clone();
    }
}
