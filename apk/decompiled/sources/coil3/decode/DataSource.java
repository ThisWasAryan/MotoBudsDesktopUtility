package coil3.decode;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/decode/DataSource;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class DataSource {
    public static final DataSource f;
    public static final DataSource g;
    public static final DataSource h;
    public static final DataSource i;
    public static final /* synthetic */ DataSource[] j;
    public static final /* synthetic */ EnumEntries k;

    static {
        DataSource dataSource = new DataSource("MEMORY_CACHE", 0);
        f = dataSource;
        DataSource dataSource2 = new DataSource("MEMORY", 1);
        g = dataSource2;
        DataSource dataSource3 = new DataSource("DISK", 2);
        h = dataSource3;
        DataSource dataSource4 = new DataSource("NETWORK", 3);
        i = dataSource4;
        DataSource[] dataSourceArr = {dataSource, dataSource2, dataSource3, dataSource4};
        j = dataSourceArr;
        k = EnumEntriesKt.a(dataSourceArr);
    }

    public static DataSource valueOf(String str) {
        return (DataSource) Enum.valueOf(DataSource.class, str);
    }

    public static DataSource[] values() {
        return (DataSource[]) j.clone();
    }
}
