package com.motorola.otalib.common.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/common/utils/NetworkUtils;", "", "networkType", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NetworkUtils {
    public static final Map a = MapsKt.g(new Pair("20404", CollectionsKt.H("BA01270000000000", "BAE0000000000000")), new Pair("311480", CollectionsKt.H("", "BAE2000000000000", "BA01270000000000", "BAE0000000000000")), new Pair("310590", CollectionsKt.G("BA01270000000000")), new Pair("310591", CollectionsKt.G("BA01270000000000")), new Pair("310592", CollectionsKt.G("BA01270000000000")), new Pair("310593", CollectionsKt.G("BA01270000000000")), new Pair("310594", CollectionsKt.G("BA01270000000000")), new Pair("310595", CollectionsKt.G("BA01270000000000")), new Pair("310596", CollectionsKt.G("BA01270000000000")), new Pair("310597", CollectionsKt.G("BA01270000000000")), new Pair("310598", CollectionsKt.G("BA01270000000000")), new Pair("310599", CollectionsKt.G("BA01270000000000")));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/utils/NetworkUtils$networkType;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class networkType {
        public static final /* synthetic */ networkType[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        networkType EF5;

        static {
            networkType[] networktypeArr = {new networkType("WIFI", 0), new networkType("CELLULAR", 1), new networkType("CELL3G", 2), new networkType("CELL4G", 3), new networkType("CELL5G", 4), new networkType("ROAMING", 5), new networkType("UNKNOWN", 6)};
            f = networktypeArr;
            g = EnumEntriesKt.a(networktypeArr);
        }

        public static networkType valueOf(String str) {
            return (networkType) Enum.valueOf(networkType.class, str);
        }

        public static networkType[] values() {
            return (networkType[]) f.clone();
        }
    }
}
