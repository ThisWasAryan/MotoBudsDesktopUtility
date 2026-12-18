package com.motorola.otalib.main.checkUpdate;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.platform.AndroidKeyValueStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B7\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rR\u001c\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u0012\u0004\b\u000f\u0010\u0003R\u001c\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\b\u0010\u000e\u0012\u0004\b\u0010\u0010\u0003R(\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u0011\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/DevicePollingInfo;", "", "<init>", "()V", "", "seen0", "", "mSerialNumber", "mContextKey", "", "mLastPollingInfo", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "getMSerialNumber$annotations", "getMContextKey$annotations", "J", "getMLastPollingInfo", "()J", "setMLastPollingInfo", "(J)V", "getMLastPollingInfo$annotations", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
@SourceDebugExtension
public final class DevicePollingInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final String DEVICE_POLLING_PREFIX = "otalib.device.polling.";

    @NotNull
    private String mContextKey;
    private long mLastPollingInfo;

    @NotNull
    private String mSerialNumber;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/DevicePollingInfo$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/main/checkUpdate/DevicePollingInfo;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "DEVICE_POLLING_PREFIX", "Ljava/lang/String;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static DevicePollingInfo a(AndroidKeyValueStorage androidKeyValueStorage, String str, String str2) {
            DevicePollingInfo devicePollingInfo;
            str.getClass();
            str2.getClass();
            String strB = androidKeyValueStorage.b(DevicePollingInfo.DEVICE_POLLING_PREFIX + str + str2);
            try {
                Json.Default r0 = Json.d;
                r0.getClass();
                devicePollingInfo = (DevicePollingInfo) r0.a(DevicePollingInfo.INSTANCE.serializer(), strB);
            } catch (Exception unused) {
                devicePollingInfo = null;
            }
            if (devicePollingInfo != null) {
                return devicePollingInfo;
            }
            DevicePollingInfo devicePollingInfo2 = new DevicePollingInfo();
            devicePollingInfo2.d(str);
            devicePollingInfo2.b(str2);
            return devicePollingInfo2;
        }

        @NotNull
        public final KSerializer<DevicePollingInfo> serializer() {
            return DevicePollingInfo$$serializer.a;
        }
    }

    public /* synthetic */ DevicePollingInfo(int i, String str, String str2, long j, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.mSerialNumber = "";
        } else {
            this.mSerialNumber = str;
        }
        if ((i & 2) == 0) {
            this.mContextKey = "";
        } else {
            this.mContextKey = str2;
        }
        if ((i & 4) == 0) {
            this.mLastPollingInfo = 0L;
        } else {
            this.mLastPollingInfo = j;
        }
    }

    public static final /* synthetic */ void e(DevicePollingInfo devicePollingInfo, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(devicePollingInfo.mSerialNumber, "")) {
            compositeEncoder.t(serialDescriptor, 0, devicePollingInfo.mSerialNumber);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(devicePollingInfo.mContextKey, "")) {
            compositeEncoder.t(serialDescriptor, 1, devicePollingInfo.mContextKey);
        }
        if (!compositeEncoder.E(serialDescriptor) && devicePollingInfo.mLastPollingInfo == 0) {
            return;
        }
        compositeEncoder.D(serialDescriptor, 2, devicePollingInfo.mLastPollingInfo);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getMLastPollingInfo() {
        return this.mLastPollingInfo;
    }

    public final void b(String str) {
        if (str == null) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        this.mContextKey = str;
    }

    public final void c(long j) {
        this.mLastPollingInfo = j;
    }

    public final void d(String str) {
        if (str == null) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        this.mSerialNumber = str;
    }

    public final String toString() {
        Json.Default r0 = Json.d;
        r0.getClass();
        return r0.b(INSTANCE.serializer(), this);
    }

    public DevicePollingInfo() {
        this.mSerialNumber = "";
        this.mContextKey = "";
    }
}
