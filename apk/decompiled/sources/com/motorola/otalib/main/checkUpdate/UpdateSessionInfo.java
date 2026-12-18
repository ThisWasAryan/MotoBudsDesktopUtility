package com.motorola.otalib.main.checkUpdate;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.platform.IKeyValueStorage;
import defpackage.xb;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b2\b\u0007\u0018\u0000 G2\u00020\u0001:\u0002GHB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0085\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0002\u0010\u0019R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001f\u001a\u0004\b)\u0010!\"\u0004\b*\u0010#R$\u0010\r\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001f\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R\"\u0010\u000e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R(\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010/\u0012\u0004\b4\u0010\u0003\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\u001f\u0012\u0004\b7\u0010\u0003\u001a\u0004\b5\u0010!\"\u0004\b6\u0010#R(\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u00108\u0012\u0004\b=\u0010\u0003\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010\u0015\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010>\u001a\u0004\bC\u0010@\"\u0004\bD\u0010BR\"\u0010\u0016\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010>\u001a\u0004\bE\u0010@\"\u0004\bF\u0010B¨\u0006I"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/UpdateSessionInfo;", "", "<init>", "()V", "", "seen0", "Lcom/motorola/otalib/main/checkUpdate/CheckRequestObj;", "checkRequestObj", "", "reportingTag", "", "contentTimeSTamp", "trackingId", "serviceControlResponse", "lastHealthCheck", "mStatusCode", "mStatusMessage", "", "mProgressPercentage", "", "keepPackage", "userAllowedOverMeteredNetwork", "uploadFailureLogsEnabled", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILcom/motorola/otalib/main/checkUpdate/CheckRequestObj;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JILjava/lang/String;DZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Lcom/motorola/otalib/main/checkUpdate/CheckRequestObj;", "b", "()Lcom/motorola/otalib/main/checkUpdate/CheckRequestObj;", "m", "(Lcom/motorola/otalib/main/checkUpdate/CheckRequestObj;)V", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "r", "(Ljava/lang/String;)V", "J", "c", "()J", "n", "(J)V", "i", "v", "g", "s", "d", "p", "I", "getMStatusCode", "()I", "setMStatusCode", "(I)V", "getMStatusCode$annotations", "getMStatusMessage", "setMStatusMessage", "getMStatusMessage$annotations", "D", "getMProgressPercentage", "()D", "setMProgressPercentage", "(D)V", "getMProgressPercentage$annotations", "Z", "getKeepPackage", "()Z", "o", "(Z)V", "k", "setUserAllowedOverMeteredNetwork", "j", "w", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
@SourceDebugExtension
public final class UpdateSessionInfo {

    @NotNull
    private static final String PAUSED_BY_USER_PREFIX = "otalib.download.pausedByUser.";

    @Nullable
    private CheckRequestObj checkRequestObj;
    private long contentTimeSTamp;
    private boolean keepPackage;
    private long lastHealthCheck;
    private double mProgressPercentage;
    private int mStatusCode;

    @Nullable
    private String mStatusMessage;

    @Nullable
    private String reportingTag;

    @Nullable
    private String serviceControlResponse;

    @Nullable
    private String trackingId;
    private boolean uploadFailureLogsEnabled;
    private boolean userAllowedOverMeteredNetwork;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final Json jsonConfig = JsonKt.a(new xb(17));

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/UpdateSessionInfo$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/main/checkUpdate/UpdateSessionInfo;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "PAUSED_BY_USER_PREFIX", "Ljava/lang/String;", "Lkotlinx/serialization/json/Json;", "jsonConfig", "Lkotlinx/serialization/json/Json;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static void a(IKeyValueStorage iKeyValueStorage, String str) {
            iKeyValueStorage.getClass();
            iKeyValueStorage.remove("otalib.session.".concat(str));
            iKeyValueStorage.remove(UpdateSessionInfo.PAUSED_BY_USER_PREFIX.concat(str));
        }

        public static UpdateSessionInfo b(IKeyValueStorage iKeyValueStorage, String str) {
            iKeyValueStorage.getClass();
            str.getClass();
            String strB = iKeyValueStorage.b("otalib.session.".concat(str));
            if (strB.length() == 0) {
                return new UpdateSessionInfo();
            }
            try {
                Json json = UpdateSessionInfo.jsonConfig;
                json.getClass();
                return (UpdateSessionInfo) json.a(UpdateSessionInfo.INSTANCE.serializer(), strB);
            } catch (Exception unused) {
                return new UpdateSessionInfo();
            }
        }

        public static void c(IKeyValueStorage iKeyValueStorage, String str, UpdateSessionInfo updateSessionInfo, boolean z) {
            iKeyValueStorage.getClass();
            str.getClass();
            updateSessionInfo.getClass();
            if (!z) {
                iKeyValueStorage.remove("otalib.session.".concat(str));
                return;
            }
            try {
                String strConcat = "otalib.session.".concat(str);
                Json json = UpdateSessionInfo.jsonConfig;
                json.getClass();
                iKeyValueStorage.a(strConcat, json.b(UpdateSessionInfo.INSTANCE.serializer(), updateSessionInfo));
            } catch (Exception unused) {
            }
        }

        @NotNull
        public final KSerializer<UpdateSessionInfo> serializer() {
            return UpdateSessionInfo$$serializer.a;
        }
    }

    public /* synthetic */ UpdateSessionInfo(int i, CheckRequestObj checkRequestObj, String str, long j, String str2, String str3, long j2, int i2, String str4, double d, boolean z, boolean z2, boolean z3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.checkRequestObj = null;
        } else {
            this.checkRequestObj = checkRequestObj;
        }
        if ((i & 2) == 0) {
            this.reportingTag = null;
        } else {
            this.reportingTag = str;
        }
        if ((i & 4) == 0) {
            this.contentTimeSTamp = 0L;
        } else {
            this.contentTimeSTamp = j;
        }
        if ((i & 8) == 0) {
            this.trackingId = null;
        } else {
            this.trackingId = str2;
        }
        if ((i & 16) == 0) {
            this.serviceControlResponse = null;
        } else {
            this.serviceControlResponse = str3;
        }
        if ((i & 32) == 0) {
            this.lastHealthCheck = 0L;
        } else {
            this.lastHealthCheck = j2;
        }
        if ((i & 64) == 0) {
            this.mStatusCode = 0;
        } else {
            this.mStatusCode = i2;
        }
        if ((i & 128) == 0) {
            this.mStatusMessage = null;
        } else {
            this.mStatusMessage = str4;
        }
        this.mProgressPercentage = (i & 256) == 0 ? 0.0d : d;
        if ((i & 512) == 0) {
            this.keepPackage = false;
        } else {
            this.keepPackage = z;
        }
        if ((i & 1024) == 0) {
            this.userAllowedOverMeteredNetwork = false;
        } else {
            this.userAllowedOverMeteredNetwork = z2;
        }
        if ((i & 2048) == 0) {
            this.uploadFailureLogsEnabled = false;
        } else {
            this.uploadFailureLogsEnabled = z3;
        }
    }

    public static final /* synthetic */ void x(UpdateSessionInfo updateSessionInfo, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.checkRequestObj != null) {
            compositeEncoder.l(serialDescriptor, 0, CheckRequestObj$$serializer.a, updateSessionInfo.checkRequestObj);
        }
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.reportingTag != null) {
            compositeEncoder.l(serialDescriptor, 1, StringSerializer.a, updateSessionInfo.reportingTag);
        }
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.contentTimeSTamp != 0) {
            compositeEncoder.D(serialDescriptor, 2, updateSessionInfo.contentTimeSTamp);
        }
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.trackingId != null) {
            compositeEncoder.l(serialDescriptor, 3, StringSerializer.a, updateSessionInfo.trackingId);
        }
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.serviceControlResponse != null) {
            compositeEncoder.l(serialDescriptor, 4, StringSerializer.a, updateSessionInfo.serviceControlResponse);
        }
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.lastHealthCheck != 0) {
            compositeEncoder.D(serialDescriptor, 5, updateSessionInfo.lastHealthCheck);
        }
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.mStatusCode != 0) {
            compositeEncoder.n(6, updateSessionInfo.mStatusCode, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.mStatusMessage != null) {
            compositeEncoder.l(serialDescriptor, 7, StringSerializer.a, updateSessionInfo.mStatusMessage);
        }
        if (compositeEncoder.E(serialDescriptor) || Double.compare(updateSessionInfo.mProgressPercentage, 0.0d) != 0) {
            compositeEncoder.B(serialDescriptor, 8, updateSessionInfo.mProgressPercentage);
        }
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.keepPackage) {
            compositeEncoder.s(serialDescriptor, 9, updateSessionInfo.keepPackage);
        }
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.userAllowedOverMeteredNetwork) {
            compositeEncoder.s(serialDescriptor, 10, updateSessionInfo.userAllowedOverMeteredNetwork);
        }
        if (compositeEncoder.E(serialDescriptor) || updateSessionInfo.uploadFailureLogsEnabled) {
            compositeEncoder.s(serialDescriptor, 11, updateSessionInfo.uploadFailureLogsEnabled);
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CheckRequestObj getCheckRequestObj() {
        return this.checkRequestObj;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getContentTimeSTamp() {
        return this.contentTimeSTamp;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getLastHealthCheck() {
        return this.lastHealthCheck;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final double getMProgressPercentage() {
        return this.mProgressPercentage;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getReportingTag() {
        return this.reportingTag;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getServiceControlResponse() {
        return this.serviceControlResponse;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getMStatusCode() {
        return this.mStatusCode;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getUploadFailureLogsEnabled() {
        return this.uploadFailureLogsEnabled;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getUserAllowedOverMeteredNetwork() {
        return this.userAllowedOverMeteredNetwork;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getKeepPackage() {
        return this.keepPackage;
    }

    public final void m(CheckRequestObj checkRequestObj) {
        this.checkRequestObj = checkRequestObj;
    }

    public final void n(long j) {
        this.contentTimeSTamp = j;
    }

    public final void o(boolean z) {
        this.keepPackage = z;
    }

    public final void p(long j) {
        this.lastHealthCheck = j;
    }

    public final void q(double d) {
        this.mProgressPercentage = d;
    }

    public final void r(String str) {
        this.reportingTag = str;
    }

    public final void s(String str) {
        this.serviceControlResponse = str;
    }

    public final void t(int i) {
        this.mStatusCode = i;
    }

    public final String toString() {
        try {
            Json json = jsonConfig;
            json.getClass();
            return json.b(INSTANCE.serializer(), this);
        } catch (Exception unused) {
            return "{}";
        }
    }

    public final void u(String str) {
        this.mStatusMessage = str;
    }

    public final void v(String str) {
        this.trackingId = str;
    }

    public final void w(boolean z) {
        this.uploadFailureLogsEnabled = z;
    }

    public UpdateSessionInfo() {
    }
}
