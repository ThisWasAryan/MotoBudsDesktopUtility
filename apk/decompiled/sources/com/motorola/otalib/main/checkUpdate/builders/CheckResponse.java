package com.motorola.otalib.main.checkUpdate.builders;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.t3;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-Bo\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013Bq\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0012\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b,\u0010\u001a¨\u0006/"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/builders/CheckResponse;", "", "", "proceed", "", "trackingId", "contextKey", "", "contentTimestamp", "pollAfterSeconds", "", "smartUpdateBitmap", "", "Lcom/motorola/otalib/main/checkUpdate/builders/ContentResource;", "contentResources", "Lkotlinx/serialization/json/JsonObject;", "content", "uploadFailureLogs", "<init>", "(ZLjava/lang/String;Ljava/lang/String;JJILjava/util/List;Lkotlinx/serialization/json/JsonObject;Z)V", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZLjava/lang/String;Ljava/lang/String;JJILjava/util/List;Lkotlinx/serialization/json/JsonObject;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Z", "f", "()Z", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "getContextKey", "J", "e", "()J", "getPollAfterSeconds", "I", "getSmartUpdateBitmap", "()I", "Ljava/util/List;", "d", "()Ljava/util/List;", "Lkotlinx/serialization/json/JsonObject;", "c", "()Lkotlinx/serialization/json/JsonObject;", "h", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class CheckResponse {

    @Nullable
    private final JsonObject content;

    @Nullable
    private final List<ContentResource> contentResources;
    private final long contentTimestamp;

    @Nullable
    private final String contextKey;
    private final long pollAfterSeconds;
    private final boolean proceed;
    private final int smartUpdateBitmap;

    @Nullable
    private final String trackingId;
    private final boolean uploadFailureLogs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, LazyKt.a(LazyThreadSafetyMode.f, new t3(7)), null, null};

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/builders/CheckResponse$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/main/checkUpdate/builders/CheckResponse;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<CheckResponse> serializer() {
            return CheckResponse$$serializer.a;
        }
    }

    public /* synthetic */ CheckResponse(int i, boolean z, String str, String str2, long j, long j2, int i2, List list, JsonObject jsonObject, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.proceed = false;
        } else {
            this.proceed = z;
        }
        if ((i & 2) == 0) {
            this.trackingId = "unknown";
        } else {
            this.trackingId = str;
        }
        if ((i & 4) == 0) {
            this.contextKey = null;
        } else {
            this.contextKey = str2;
        }
        if ((i & 8) == 0) {
            this.contentTimestamp = 0L;
        } else {
            this.contentTimestamp = j;
        }
        if ((i & 16) == 0) {
            this.pollAfterSeconds = 0L;
        } else {
            this.pollAfterSeconds = j2;
        }
        if ((i & 32) == 0) {
            this.smartUpdateBitmap = -1;
        } else {
            this.smartUpdateBitmap = i2;
        }
        if ((i & 64) == 0) {
            this.contentResources = null;
        } else {
            this.contentResources = list;
        }
        if ((i & 128) == 0) {
            this.content = null;
        } else {
            this.content = jsonObject;
        }
        if ((i & 256) == 0) {
            this.uploadFailureLogs = false;
        } else {
            this.uploadFailureLogs = z2;
        }
    }

    public static CheckResponse b(CheckResponse checkResponse, JsonObject jsonObject) {
        return new CheckResponse(checkResponse.proceed, checkResponse.trackingId, checkResponse.contextKey, checkResponse.contentTimestamp, checkResponse.pollAfterSeconds, checkResponse.smartUpdateBitmap, checkResponse.contentResources, jsonObject, checkResponse.uploadFailureLogs);
    }

    public static final /* synthetic */ void i(CheckResponse checkResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (compositeEncoder.E(serialDescriptor) || checkResponse.proceed) {
            compositeEncoder.s(serialDescriptor, 0, checkResponse.proceed);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkResponse.trackingId, "unknown")) {
            compositeEncoder.l(serialDescriptor, 1, StringSerializer.a, checkResponse.trackingId);
        }
        if (compositeEncoder.E(serialDescriptor) || checkResponse.contextKey != null) {
            compositeEncoder.l(serialDescriptor, 2, StringSerializer.a, checkResponse.contextKey);
        }
        if (compositeEncoder.E(serialDescriptor) || checkResponse.contentTimestamp != 0) {
            compositeEncoder.D(serialDescriptor, 3, checkResponse.contentTimestamp);
        }
        if (compositeEncoder.E(serialDescriptor) || checkResponse.pollAfterSeconds != 0) {
            compositeEncoder.D(serialDescriptor, 4, checkResponse.pollAfterSeconds);
        }
        if (compositeEncoder.E(serialDescriptor) || checkResponse.smartUpdateBitmap != -1) {
            compositeEncoder.n(5, checkResponse.smartUpdateBitmap, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || checkResponse.contentResources != null) {
            compositeEncoder.l(serialDescriptor, 6, (SerializationStrategy) lazyArr[6].getValue(), checkResponse.contentResources);
        }
        if (compositeEncoder.E(serialDescriptor) || checkResponse.content != null) {
            compositeEncoder.l(serialDescriptor, 7, JsonObjectSerializer.a, checkResponse.content);
        }
        if (compositeEncoder.E(serialDescriptor) || checkResponse.uploadFailureLogs) {
            compositeEncoder.s(serialDescriptor, 8, checkResponse.uploadFailureLogs);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final JsonObject getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getContentResources() {
        return this.contentResources;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getContentTimestamp() {
        return this.contentTimestamp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckResponse)) {
            return false;
        }
        CheckResponse checkResponse = (CheckResponse) obj;
        return this.proceed == checkResponse.proceed && Intrinsics.a(this.trackingId, checkResponse.trackingId) && Intrinsics.a(this.contextKey, checkResponse.contextKey) && this.contentTimestamp == checkResponse.contentTimestamp && this.pollAfterSeconds == checkResponse.pollAfterSeconds && this.smartUpdateBitmap == checkResponse.smartUpdateBitmap && Intrinsics.a(this.contentResources, checkResponse.contentResources) && Intrinsics.a(this.content, checkResponse.content) && this.uploadFailureLogs == checkResponse.uploadFailureLogs;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getProceed() {
        return this.proceed;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getUploadFailureLogs() {
        return this.uploadFailureLogs;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.proceed) * 31;
        String str = this.trackingId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contextKey;
        int iA = l.a(this.smartUpdateBitmap, l.b(l.b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.contentTimestamp), 31, this.pollAfterSeconds), 31);
        List<ContentResource> list = this.contentResources;
        int iHashCode3 = (iA + (list == null ? 0 : list.hashCode())) * 31;
        JsonObject jsonObject = this.content;
        return Boolean.hashCode(this.uploadFailureLogs) + ((iHashCode3 + (jsonObject != null ? jsonObject.f.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CheckResponse(proceed=" + this.proceed + ", trackingId=" + this.trackingId + ", contextKey=" + this.contextKey + ", contentTimestamp=" + this.contentTimestamp + ", pollAfterSeconds=" + this.pollAfterSeconds + ", smartUpdateBitmap=" + this.smartUpdateBitmap + ", contentResources=" + this.contentResources + ", content=" + this.content + ", uploadFailureLogs=" + this.uploadFailureLogs + ")";
    }

    public CheckResponse() {
        this(false, (String) null, (String) null, 0L, 0L, 0, (List) null, (JsonObject) null, false, 511, (DefaultConstructorMarker) null);
    }

    public CheckResponse(boolean z, @Nullable String str, @Nullable String str2, long j, long j2, int i, @Nullable List<ContentResource> list, @Nullable JsonObject jsonObject, boolean z2) {
        this.proceed = z;
        this.trackingId = str;
        this.contextKey = str2;
        this.contentTimestamp = j;
        this.pollAfterSeconds = j2;
        this.smartUpdateBitmap = i;
        this.contentResources = list;
        this.content = jsonObject;
        this.uploadFailureLogs = z2;
    }

    public /* synthetic */ CheckResponse(boolean z, String str, String str2, long j, long j2, int i, List list, JsonObject jsonObject, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "unknown" : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? 0L : j, (i2 & 16) == 0 ? j2 : 0L, (i2 & 32) != 0 ? -1 : i, (i2 & 64) != 0 ? null : list, (i2 & 128) == 0 ? jsonObject : null, (i2 & 256) != 0 ? false : z2);
    }
}
