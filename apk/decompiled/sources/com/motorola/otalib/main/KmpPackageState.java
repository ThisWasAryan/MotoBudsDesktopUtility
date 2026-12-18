package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/main/KmpPackageState;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class KmpPackageState {
    public static final /* synthetic */ KmpPackageState[] f;
    public static final /* synthetic */ EnumEntries g;

    /* JADX INFO: Fake field, exist only in values array */
    KmpPackageState EF5;

    static {
        KmpPackageState[] kmpPackageStateArr = {new KmpPackageState("IDLE", 0), new KmpPackageState("Notified", 1), new KmpPackageState("RequestPermission", 2), new KmpPackageState("QueueForDownload", 3), new KmpPackageState("GettingDescriptor", 4), new KmpPackageState("FetchingDLDetails", 5), new KmpPackageState("GettingPackage", 6), new KmpPackageState("VerifyPayloadMetadata", 7), new KmpPackageState("VerifyAllocateSpace", 8), new KmpPackageState("ABApplyingPatch", 9), new KmpPackageState("Querying", 10), new KmpPackageState("QueryingInstall", 11), new KmpPackageState("Upgrading", 12), new KmpPackageState("MergePending", 13), new KmpPackageState("MergeRestart", 14), new KmpPackageState("Result", 15)};
        f = kmpPackageStateArr;
        g = EnumEntriesKt.a(kmpPackageStateArr);
    }

    public static KmpPackageState valueOf(String str) {
        return (KmpPackageState) Enum.valueOf(KmpPackageState.class, str);
    }

    public static KmpPackageState[] values() {
        return (KmpPackageState[]) f.clone();
    }
}
