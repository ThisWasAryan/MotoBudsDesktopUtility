package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/main/CheckForUpgradeTriggeredBy;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class CheckForUpgradeTriggeredBy {
    public static final /* synthetic */ CheckForUpgradeTriggeredBy[] f;
    public static final /* synthetic */ EnumEntries g;

    /* JADX INFO: Fake field, exist only in values array */
    CheckForUpgradeTriggeredBy EF5;

    static {
        CheckForUpgradeTriggeredBy[] checkForUpgradeTriggeredByArr = {new CheckForUpgradeTriggeredBy("user", 0), new CheckForUpgradeTriggeredBy("setup", 1), new CheckForUpgradeTriggeredBy("polling", 2), new CheckForUpgradeTriggeredBy("notification", 3), new CheckForUpgradeTriggeredBy("other", 4)};
        f = checkForUpgradeTriggeredByArr;
        g = EnumEntriesKt.a(checkForUpgradeTriggeredByArr);
    }

    public static CheckForUpgradeTriggeredBy valueOf(String str) {
        return (CheckForUpgradeTriggeredBy) Enum.valueOf(CheckForUpgradeTriggeredBy.class, str);
    }

    public static CheckForUpgradeTriggeredBy[] values() {
        return (CheckForUpgradeTriggeredBy[]) f.clone();
    }
}
