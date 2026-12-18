package com.motorola.otalib.cdsservice.requestdataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001e\u001dB\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0014B¥\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/motorola/otalib/cdsservice/requestdataobjects/StateRequest;", "", "", "id", "deviceToken", "", "contentTimestamp", "Lkotlinx/serialization/json/JsonObject;", "deviceInfo", "extraInfo", "identityInfo", "reason", "info", "logs", "idType", "status", "reportingTags", "upgradeSource", "stats", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;JLkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "J", "Lkotlinx/serialization/json/JsonObject;", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class StateRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private final long contentTimestamp;

    @Nullable
    private final JsonObject deviceInfo;

    @Nullable
    private final String deviceToken;

    @Nullable
    private final JsonObject extraInfo;

    @NotNull
    private final String id;

    @NotNull
    private final String idType;

    @Nullable
    private final JsonObject identityInfo;

    @Nullable
    private final String info;

    @Nullable
    private final String logs;

    @Nullable
    private final String reason;

    @Nullable
    private final String reportingTags;

    @Nullable
    private final JsonObject stats;

    @NotNull
    private final String status;

    @Nullable
    private final String upgradeSource;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/requestdataobjects/StateRequest$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/requestdataobjects/StateRequest;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<StateRequest> serializer() {
            return StateRequest$$serializer.a;
        }
    }

    public /* synthetic */ StateRequest(int i, String str, String str2, long j, JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, String str3, String str4, String str5, String str6, String str7, String str8, String str9, JsonObject jsonObject4, SerializationConstructorMarker serializationConstructorMarker) {
        if (16383 != (i & 16383)) {
            PluginExceptionsKt.a(i, 16383, StateRequest$$serializer.a.getB());
            throw null;
        }
        this.id = str;
        this.deviceToken = str2;
        this.contentTimestamp = j;
        this.deviceInfo = jsonObject;
        this.extraInfo = jsonObject2;
        this.identityInfo = jsonObject3;
        this.reason = str3;
        this.info = str4;
        this.logs = str5;
        this.idType = str6;
        this.status = str7;
        this.reportingTags = str8;
        this.upgradeSource = str9;
        this.stats = jsonObject4;
    }

    public static final /* synthetic */ void a(StateRequest stateRequest, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, stateRequest.id);
        StringSerializer stringSerializer = StringSerializer.a;
        compositeEncoder.l(serialDescriptor, 1, stringSerializer, stateRequest.deviceToken);
        compositeEncoder.D(serialDescriptor, 2, stateRequest.contentTimestamp);
        JsonObjectSerializer jsonObjectSerializer = JsonObjectSerializer.a;
        compositeEncoder.l(serialDescriptor, 3, jsonObjectSerializer, stateRequest.deviceInfo);
        compositeEncoder.l(serialDescriptor, 4, jsonObjectSerializer, stateRequest.extraInfo);
        compositeEncoder.l(serialDescriptor, 5, jsonObjectSerializer, stateRequest.identityInfo);
        compositeEncoder.l(serialDescriptor, 6, stringSerializer, stateRequest.reason);
        compositeEncoder.l(serialDescriptor, 7, stringSerializer, stateRequest.info);
        compositeEncoder.l(serialDescriptor, 8, stringSerializer, stateRequest.logs);
        compositeEncoder.t(serialDescriptor, 9, stateRequest.idType);
        compositeEncoder.t(serialDescriptor, 10, stateRequest.status);
        compositeEncoder.l(serialDescriptor, 11, stringSerializer, stateRequest.reportingTags);
        compositeEncoder.l(serialDescriptor, 12, stringSerializer, stateRequest.upgradeSource);
        compositeEncoder.l(serialDescriptor, 13, jsonObjectSerializer, stateRequest.stats);
    }

    public StateRequest(@NotNull String str, @Nullable String str2, long j, @Nullable JsonObject jsonObject, @Nullable JsonObject jsonObject2, @Nullable JsonObject jsonObject3, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull String str6, @NotNull String str7, @Nullable String str8, @Nullable String str9, @Nullable JsonObject jsonObject4) {
        str.getClass();
        str6.getClass();
        str7.getClass();
        this.id = str;
        this.deviceToken = str2;
        this.contentTimestamp = j;
        this.deviceInfo = jsonObject;
        this.extraInfo = jsonObject2;
        this.identityInfo = jsonObject3;
        this.reason = str3;
        this.info = str4;
        this.logs = str5;
        this.idType = str6;
        this.status = str7;
        this.reportingTags = str8;
        this.upgradeSource = str9;
        this.stats = jsonObject4;
    }
}
