package com.motorola.otalib.common.Environment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.metaData.MetaData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/otalib/common/Environment/ApplicationEnv;", "", "PackageState", "Database", "Utilities", "Services", "FotaServices", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public interface ApplicationEnv {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/Environment/ApplicationEnv$Companion;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/otalib/common/Environment/ApplicationEnv$Database;", "", "Descriptor", "Status", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public interface Database {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/Environment/ApplicationEnv$Database$Descriptor;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
        public interface Descriptor {
            String a();

            MetaData b();

            PackageState getState();

            String getStatus();
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/Environment/ApplicationEnv$Database$Status;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
        public interface Status {
            String a();

            int getId();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/Environment/ApplicationEnv$FotaServices;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public interface FotaServices {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/Environment/ApplicationEnv$PackageState;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class PackageState {
        public static final PackageState f;
        public static final PackageState g;
        public static final PackageState h;
        public static final PackageState i;
        public static final PackageState j;
        public static final PackageState k;
        public static final PackageState l;
        public static final PackageState m;
        public static final PackageState n;
        public static final PackageState o;
        public static final /* synthetic */ PackageState[] p;
        public static final /* synthetic */ EnumEntries q;

        static {
            PackageState packageState = new PackageState("IDLE", 0);
            f = packageState;
            PackageState packageState2 = new PackageState("Notified", 1);
            g = packageState2;
            PackageState packageState3 = new PackageState("RequestPermission", 2);
            h = packageState3;
            PackageState packageState4 = new PackageState("QueueForDownload", 3);
            i = packageState4;
            PackageState packageState5 = new PackageState("GettingDescriptor", 4);
            j = packageState5;
            PackageState packageState6 = new PackageState("FetchingDLDetails", 5);
            PackageState packageState7 = new PackageState("GettingPackage", 6);
            k = packageState7;
            PackageState packageState8 = new PackageState("VerifyPayloadMetadata", 7);
            PackageState packageState9 = new PackageState("VerifyAllocateSpace", 8);
            PackageState packageState10 = new PackageState("ABApplyingPatch", 9);
            l = packageState10;
            PackageState packageState11 = new PackageState("Querying", 10);
            m = packageState11;
            PackageState packageState12 = new PackageState("QueryingInstall", 11);
            PackageState packageState13 = new PackageState("Upgrading", 12);
            n = packageState13;
            PackageState packageState14 = new PackageState("MergePending", 13);
            PackageState packageState15 = new PackageState("MergeRestart", 14);
            PackageState packageState16 = new PackageState("Result", 15);
            o = packageState16;
            PackageState[] packageStateArr = {packageState, packageState2, packageState3, packageState4, packageState5, packageState6, packageState7, packageState8, packageState9, packageState10, packageState11, packageState12, packageState13, packageState14, packageState15, packageState16};
            p = packageStateArr;
            q = EnumEntriesKt.a(packageStateArr);
        }

        public static PackageState valueOf(String str) {
            return (PackageState) Enum.valueOf(PackageState.class, str);
        }

        public static PackageState[] values() {
            return (PackageState[]) p.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/Environment/ApplicationEnv$Services;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public interface Services {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/Environment/ApplicationEnv$Utilities;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public interface Utilities {
    }
}
