package com.motorola.otalib.main;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.platform.OtaContext;
import com.motorola.otalib.platform.PlatformActualsKt;
import defpackage.aa;
import defpackage.j;
import defpackage.p9;
import java.io.File;
import java.security.MessageDigest;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/otalib/main/PublicUtilityMethods;", "", "TRIGGER_BY", "OtaState", "STATUS_CODE", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PublicUtilityMethods {

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.otalib.main.PublicUtilityMethods$OtaState[], still in use, count: 1, list:
  (r0v1 com.motorola.otalib.main.PublicUtilityMethods$OtaState[]) from 0x0082: INVOKE (r0v1 com.motorola.otalib.main.PublicUtilityMethods$OtaState[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:131)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/motorola/otalib/main/PublicUtilityMethods$OtaState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "UpdateAvailable", "WaitingForDLPermission", "UserApprovedDL", "QueueForDownload", "FetchingDLDetails", "Downloading", "Querying", "WaitingForInstallPermission", "Installing", "Rebooting", "Result", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @Serializable
    public static final class OtaState {
        IDLE,
        UpdateAvailable,
        WaitingForDLPermission,
        UserApprovedDL,
        QueueForDownload,
        FetchingDLDetails,
        Downloading,
        Querying,
        WaitingForInstallPermission,
        Installing,
        Rebooting,
        Result;

        private static final /* synthetic */ EnumEntries $ENTRIES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion();

        @NotNull
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.a(LazyThreadSafetyMode.f, new p9(10));

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/main/PublicUtilityMethods$OtaState$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/main/PublicUtilityMethods$OtaState;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
            @NotNull
            public final KSerializer<OtaState> serializer() {
                return (KSerializer) OtaState.$cachedSerializer$delegate.getValue();
            }
        }

        static {
            $ENTRIES = EnumEntriesKt.a(new OtaState[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11});
        }

        private OtaState() {
            super(str, i);
        }

        public static OtaState valueOf(String str) {
            return (OtaState) Enum.valueOf(OtaState.class, str);
        }

        public static OtaState[] values() {
            return (OtaState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.otalib.main.PublicUtilityMethods$STATUS_CODE[], still in use, count: 1, list:
  (r0v1 com.motorola.otalib.main.PublicUtilityMethods$STATUS_CODE[]) from 0x0098: INVOKE (r0v1 com.motorola.otalib.main.PublicUtilityMethods$STATUS_CODE[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:153)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0087\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/motorola/otalib/main/PublicUtilityMethods$STATUS_CODE;", "", "<init>", "(Ljava/lang/String;I)V", "ERROR_LOW_BATTERY", "ERROR_DEVICE_OUT_OF_RANGE", "ERROR_DEVICE_DISCONNECTED", "ERROR_CORRUPT_FIRMWARE", "ERROR_CASE_CLOSED", "ERROR_USER_CANCELLED", "ERROR_VERSION_MISMATCH", "ERROR_INSTALL_TIME_OUT", "ERROR_FILE_TRANSFER_FAILED", "ERROR_OTHER_FIRMWARE_FAILURE", "ERROR_MODEM_UPDATE_FAILURE", "ERROR_BOOTED_FROM_SRC", "SUCCESS", "ERROR", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @Serializable
    public static final class STATUS_CODE {
        ERROR_LOW_BATTERY,
        ERROR_DEVICE_OUT_OF_RANGE,
        ERROR_DEVICE_DISCONNECTED,
        ERROR_CORRUPT_FIRMWARE,
        ERROR_CASE_CLOSED,
        ERROR_USER_CANCELLED,
        ERROR_VERSION_MISMATCH,
        ERROR_INSTALL_TIME_OUT,
        ERROR_FILE_TRANSFER_FAILED,
        ERROR_OTHER_FIRMWARE_FAILURE,
        ERROR_MODEM_UPDATE_FAILURE,
        ERROR_BOOTED_FROM_SRC,
        SUCCESS,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion();

        @NotNull
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.a(LazyThreadSafetyMode.f, new p9(11));

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/main/PublicUtilityMethods$STATUS_CODE$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/main/PublicUtilityMethods$STATUS_CODE;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
            @NotNull
            public final KSerializer<STATUS_CODE> serializer() {
                return (KSerializer) STATUS_CODE.$cachedSerializer$delegate.getValue();
            }
        }

        static {
            $ENTRIES = EnumEntriesKt.a(new STATUS_CODE[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13});
        }

        private STATUS_CODE() {
            super(str, i);
        }

        public static STATUS_CODE valueOf(String str) {
            return (STATUS_CODE) Enum.valueOf(STATUS_CODE.class, str);
        }

        public static STATUS_CODE[] values() {
            return (STATUS_CODE[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.otalib.main.PublicUtilityMethods$TRIGGER_BY[], still in use, count: 1, list:
  (r0v1 com.motorola.otalib.main.PublicUtilityMethods$TRIGGER_BY[]) from 0x0042: INVOKE (r0v1 com.motorola.otalib.main.PublicUtilityMethods$TRIGGER_BY[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:67)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/motorola/otalib/main/PublicUtilityMethods$TRIGGER_BY;", "", "<init>", "(Ljava/lang/String;I)V", "user", "pairing", "setup", "polling", "notification", "other", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @Serializable
    public static final class TRIGGER_BY {
        user,
        pairing,
        setup,
        polling,
        notification,
        other;

        private static final /* synthetic */ EnumEntries $ENTRIES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion();

        @NotNull
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.a(LazyThreadSafetyMode.f, new p9(12));

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/main/PublicUtilityMethods$TRIGGER_BY$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/main/PublicUtilityMethods$TRIGGER_BY;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
            @NotNull
            public final KSerializer<TRIGGER_BY> serializer() {
                return (KSerializer) TRIGGER_BY.$cachedSerializer$delegate.getValue();
            }
        }

        static {
            $ENTRIES = EnumEntriesKt.a(new TRIGGER_BY[]{r0, r1, r2, r3, r4, r5});
        }

        private TRIGGER_BY() {
            super(str, i);
        }

        public static TRIGGER_BY valueOf(String str) {
            return (TRIGGER_BY) Enum.valueOf(TRIGGER_BY.class, str);
        }

        public static TRIGGER_BY[] values() {
            return (TRIGGER_BY[]) $VALUES.clone();
        }
    }

    public static String a(String str) {
        str.getClass();
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-1").digest(StringsKt.s(str));
            bArrDigest.getClass();
            return ArraysKt.J(bArrDigest, "", new aa(26), 30);
        } catch (Exception unused) {
            return str;
        }
    }

    public static String b(Object obj, String str, String str2) {
        Context context;
        File filesDir;
        String absolutePath;
        str.getClass();
        str2.getClass();
        if (obj instanceof OtaContext) {
            context = ((OtaContext) obj).a;
        } else {
            context = obj instanceof Context ? (Context) obj : PlatformActualsKt.a;
        }
        if (context == null || (filesDir = context.getFilesDir()) == null || (absolutePath = filesDir.getAbsolutePath()) == null) {
            j.m("Application files directory not available. Was OtaLibService.init(context) called?");
            return null;
        }
        return absolutePath + "/ota/" + StringsKt.M(str, " ", "_") + "_" + str2 + ".zip";
    }
}
