package com.motorola.otalib.common.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.main.PublicUtilityMethods;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/otalib/common/utils/UpgradeUtils;", "", "Error", "DownloadStatus", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UpgradeUtils {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/utils/UpgradeUtils$DownloadStatus;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class DownloadStatus {
        public static final /* synthetic */ DownloadStatus[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        DownloadStatus EF5;

        static {
            DownloadStatus[] downloadStatusArr = {new DownloadStatus("SUCCESS", 0), new DownloadStatus("FAIL", 1), new DownloadStatus("RETRIED", 2), new DownloadStatus("SUSPENDED", 3), new DownloadStatus("PROGRESS", 4)};
            f = downloadStatusArr;
            g = EnumEntriesKt.a(downloadStatusArr);
        }

        public static DownloadStatus valueOf(String str) {
            return (DownloadStatus) Enum.valueOf(DownloadStatus.class, str);
        }

        public static DownloadStatus[] values() {
            return (DownloadStatus[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/utils/UpgradeUtils$Error;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Error {
        public static final /* synthetic */ Error[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        Error EF5;

        static {
            Error[] errorArr = {new Error("SUCCESS", 0), new Error("NO_UPDATE", 1), new Error("INVALID_REQUEST", 2), new Error("SERVER_CANCEL", 3), new Error("INVALID_RESPONSE", 4), new Error("NO_NETWORK", 5), new Error("INTERNAL_ERROR", 6)};
            f = errorArr;
            g = EnumEntriesKt.a(errorArr);
        }

        public static Error valueOf(String str) {
            return (Error) Enum.valueOf(Error.class, str);
        }

        public static Error[] values() {
            return (Error[]) f.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ApplicationEnv.PackageState.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ApplicationEnv.PackageState packageState = ApplicationEnv.PackageState.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ApplicationEnv.PackageState packageState2 = ApplicationEnv.PackageState.f;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ApplicationEnv.PackageState packageState3 = ApplicationEnv.PackageState.f;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ApplicationEnv.PackageState packageState4 = ApplicationEnv.PackageState.f;
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ApplicationEnv.PackageState packageState5 = ApplicationEnv.PackageState.f;
                iArr[6] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ApplicationEnv.PackageState packageState6 = ApplicationEnv.PackageState.f;
                iArr[10] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ApplicationEnv.PackageState packageState7 = ApplicationEnv.PackageState.f;
                iArr[9] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ApplicationEnv.PackageState packageState8 = ApplicationEnv.PackageState.f;
                iArr[12] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ApplicationEnv.PackageState packageState9 = ApplicationEnv.PackageState.f;
                iArr[15] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[PublicUtilityMethods.OtaState.values().length];
            try {
                iArr2[PublicUtilityMethods.OtaState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[PublicUtilityMethods.OtaState.UpdateAvailable.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[PublicUtilityMethods.OtaState.WaitingForDLPermission.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[PublicUtilityMethods.OtaState.UserApprovedDL.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[PublicUtilityMethods.OtaState.QueueForDownload.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[PublicUtilityMethods.OtaState.FetchingDLDetails.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[PublicUtilityMethods.OtaState.Downloading.ordinal()] = 7;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[PublicUtilityMethods.OtaState.WaitingForInstallPermission.ordinal()] = 8;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[PublicUtilityMethods.OtaState.Installing.ordinal()] = 9;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[PublicUtilityMethods.OtaState.Rebooting.ordinal()] = 10;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[PublicUtilityMethods.OtaState.Result.ordinal()] = 11;
            } catch (NoSuchFieldError unused21) {
            }
            a = iArr2;
        }
    }

    public static PublicUtilityMethods.OtaState a(ApplicationEnv.PackageState packageState) {
        packageState.getClass();
        int iOrdinal = packageState.ordinal();
        if (iOrdinal == 0) {
            return PublicUtilityMethods.OtaState.IDLE;
        }
        if (iOrdinal == 1) {
            return PublicUtilityMethods.OtaState.UpdateAvailable;
        }
        if (iOrdinal == 2) {
            return PublicUtilityMethods.OtaState.WaitingForDLPermission;
        }
        if (iOrdinal == 3) {
            return PublicUtilityMethods.OtaState.QueueForDownload;
        }
        if (iOrdinal == 4) {
            return PublicUtilityMethods.OtaState.FetchingDLDetails;
        }
        if (iOrdinal == 6) {
            return PublicUtilityMethods.OtaState.Downloading;
        }
        if (iOrdinal == 12) {
            return PublicUtilityMethods.OtaState.Rebooting;
        }
        if (iOrdinal == 15) {
            return PublicUtilityMethods.OtaState.Result;
        }
        if (iOrdinal != 9) {
            return iOrdinal != 10 ? PublicUtilityMethods.OtaState.IDLE : PublicUtilityMethods.OtaState.WaitingForInstallPermission;
        }
        return PublicUtilityMethods.OtaState.Installing;
    }
}
