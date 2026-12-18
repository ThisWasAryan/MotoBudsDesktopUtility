package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/metrics/CATEGORY;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CATEGORY {
    public static final /* synthetic */ CATEGORY[] f;
    public static final /* synthetic */ EnumEntries g;

    /* JADX INFO: Fake field, exist only in values array */
    CATEGORY EF5;

    static {
        CATEGORY[] categoryArr = {new CATEGORY("BUDS", 0), new CATEGORY("DEVICE", 1)};
        f = categoryArr;
        g = EnumEntriesKt.a(categoryArr);
    }

    public static CATEGORY valueOf(String str) {
        return (CATEGORY) Enum.valueOf(CATEGORY.class, str);
    }

    public static CATEGORY[] values() {
        return (CATEGORY[]) f.clone();
    }
}
