package com.motorola.otalib.cdsservice.requestdataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0017\u0018\u0000 /2\u00020\u0001:\u00020/B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B7\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\fBK\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0002\u0010\u0016R(\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u0017\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\u001d\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010#\u0012\u0004\b(\u0010\u0003\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010#\u0012\u0004\b+\u0010\u0003\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R*\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010#\u0012\u0004\b.\u0010\u0003\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'¨\u00061"}, d2 = {"Lcom/motorola/otalib/cdsservice/requestdataobjects/Request;", "", "<init>", "()V", "", "id", "", "contentTimestamp", "Lkotlinx/serialization/json/JsonObject;", "deviceInfo", "extraInfo", "identityInfo", "(Ljava/lang/String;JLkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;)V", "", "seen0", "mId", "mContentTimestamp", "mDeviceInfo", "mExtraInfo", "mIdentityInfo", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;JLkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "getMId", "()Ljava/lang/String;", "setMId", "(Ljava/lang/String;)V", "getMId$annotations", "J", "getMContentTimestamp", "()J", "setMContentTimestamp", "(J)V", "getMContentTimestamp$annotations", "Lkotlinx/serialization/json/JsonObject;", "getMDeviceInfo", "()Lkotlinx/serialization/json/JsonObject;", "setMDeviceInfo", "(Lkotlinx/serialization/json/JsonObject;)V", "getMDeviceInfo$annotations", "getMExtraInfo", "setMExtraInfo", "getMExtraInfo$annotations", "getMIdentityInfo", "setMIdentityInfo", "getMIdentityInfo$annotations", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public class Request {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private long mContentTimestamp;

    @Nullable
    private JsonObject mDeviceInfo;

    @Nullable
    private JsonObject mExtraInfo;

    @NotNull
    private String mId;

    @Nullable
    private JsonObject mIdentityInfo;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/requestdataobjects/Request$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/requestdataobjects/Request;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<Request> serializer() {
            return Request$$serializer.a;
        }
    }

    public /* synthetic */ Request(int i, String str, long j, JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, SerializationConstructorMarker serializationConstructorMarker) {
        this.mId = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.mContentTimestamp = 0L;
        } else {
            this.mContentTimestamp = j;
        }
        if ((i & 4) == 0) {
            this.mDeviceInfo = null;
        } else {
            this.mDeviceInfo = jsonObject;
        }
        if ((i & 8) == 0) {
            this.mExtraInfo = null;
        } else {
            this.mExtraInfo = jsonObject2;
        }
        if ((i & 16) == 0) {
            this.mIdentityInfo = null;
        } else {
            this.mIdentityInfo = jsonObject3;
        }
    }

    public static final /* synthetic */ void a(Request request, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(request.mId, "")) {
            compositeEncoder.t(serialDescriptor, 0, request.mId);
        }
        if (compositeEncoder.E(serialDescriptor) || request.mContentTimestamp != 0) {
            compositeEncoder.D(serialDescriptor, 1, request.mContentTimestamp);
        }
        if (compositeEncoder.E(serialDescriptor) || request.mDeviceInfo != null) {
            compositeEncoder.l(serialDescriptor, 2, JsonObjectSerializer.a, request.mDeviceInfo);
        }
        if (compositeEncoder.E(serialDescriptor) || request.mExtraInfo != null) {
            compositeEncoder.l(serialDescriptor, 3, JsonObjectSerializer.a, request.mExtraInfo);
        }
        if (!compositeEncoder.E(serialDescriptor) && request.mIdentityInfo == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 4, JsonObjectSerializer.a, request.mIdentityInfo);
    }

    public Request() {
        this.mId = "";
    }

    public Request(@NotNull String str, long j, @Nullable JsonObject jsonObject, @Nullable JsonObject jsonObject2, @Nullable JsonObject jsonObject3) {
        str.getClass();
        this.mId = str;
        this.mContentTimestamp = j;
        this.mDeviceInfo = jsonObject;
        this.mExtraInfo = jsonObject2;
        this.mIdentityInfo = jsonObject3;
    }
}
