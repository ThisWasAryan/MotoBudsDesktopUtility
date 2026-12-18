package com.motorola.otalib.cdsservice.requestdataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0017\u0016BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rB_\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/motorola/otalib/cdsservice/requestdataobjects/CheckRequest;", "", "", "id", "", "contentTimestamp", "Lkotlinx/serialization/json/JsonObject;", "deviceInfo", "extraInfo", "identityInfo", "triggeredBy", "idType", "<init>", "(Ljava/lang/String;JLkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;JLkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "J", "Lkotlinx/serialization/json/JsonObject;", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class CheckRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private final long contentTimestamp;

    @Nullable
    private final JsonObject deviceInfo;

    @Nullable
    private final JsonObject extraInfo;

    @NotNull
    private final String id;

    @NotNull
    private final String idType;

    @Nullable
    private final JsonObject identityInfo;

    @NotNull
    private final String triggeredBy;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/requestdataobjects/CheckRequest$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/requestdataobjects/CheckRequest;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<CheckRequest> serializer() {
            return CheckRequest$$serializer.a;
        }
    }

    public /* synthetic */ CheckRequest(int i, String str, long j, JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (127 != (i & 127)) {
            PluginExceptionsKt.a(i, 127, CheckRequest$$serializer.a.getB());
            throw null;
        }
        this.id = str;
        this.contentTimestamp = j;
        this.deviceInfo = jsonObject;
        this.extraInfo = jsonObject2;
        this.identityInfo = jsonObject3;
        this.triggeredBy = str2;
        this.idType = str3;
    }

    public static final /* synthetic */ void a(CheckRequest checkRequest, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, checkRequest.id);
        compositeEncoder.D(serialDescriptor, 1, checkRequest.contentTimestamp);
        JsonObjectSerializer jsonObjectSerializer = JsonObjectSerializer.a;
        compositeEncoder.l(serialDescriptor, 2, jsonObjectSerializer, checkRequest.deviceInfo);
        compositeEncoder.l(serialDescriptor, 3, jsonObjectSerializer, checkRequest.extraInfo);
        compositeEncoder.l(serialDescriptor, 4, jsonObjectSerializer, checkRequest.identityInfo);
        compositeEncoder.t(serialDescriptor, 5, checkRequest.triggeredBy);
        compositeEncoder.t(serialDescriptor, 6, checkRequest.idType);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CheckRequest(id=");
        sb.append(this.id);
        sb.append(", contentTimestamp=");
        sb.append(this.contentTimestamp);
        sb.append(", deviceInfo=");
        sb.append(this.deviceInfo);
        sb.append(", extraInfo=");
        sb.append(this.extraInfo);
        sb.append(", identityInfo=");
        sb.append(this.identityInfo);
        sb.append(", triggeredBy=");
        sb.append(this.triggeredBy);
        sb.append(", idType=");
        return l.o(sb, this.idType, ')');
    }

    public CheckRequest(@NotNull String str, long j, @Nullable JsonObject jsonObject, @Nullable JsonObject jsonObject2, @Nullable JsonObject jsonObject3, @NotNull String str2, @NotNull String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.id = str;
        this.contentTimestamp = j;
        this.deviceInfo = jsonObject;
        this.extraInfo = jsonObject2;
        this.identityInfo = jsonObject3;
        this.triggeredBy = str2;
        this.idType = str3;
    }
}
