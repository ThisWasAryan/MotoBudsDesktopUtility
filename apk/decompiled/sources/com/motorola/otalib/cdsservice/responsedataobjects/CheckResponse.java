package com.motorola.otalib.cdsservice.responsedataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bBm\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013B\u007f\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u000e\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0012\u0010\u0019R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/motorola/otalib/cdsservice/responsedataobjects/CheckResponse;", "Lcom/motorola/otalib/cdsservice/responsedataobjects/Response;", "", "proceed", "", "context", "contextKey", "", "contentTimestamp", "reportingTags", "trackingId", "pollAfterSeconds", "Lkotlinx/serialization/json/JsonObject;", "content", "", "smartUpdateBitmap", "settings", "isUploadFailureLogsEnabled", "<init>", "(ZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JLkotlinx/serialization/json/JsonObject;ILkotlinx/serialization/json/JsonObject;Z)V", "seen0", "contextTimeStamp", "mSettings", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JILkotlinx/serialization/json/JsonObject;ZLkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Lkotlinx/serialization/json/JsonObject;", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class CheckResponse extends Response {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private JsonObject mSettings;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/responsedataobjects/CheckResponse$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/responsedataobjects/CheckResponse;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<CheckResponse> serializer() {
            return CheckResponse$$serializer.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CheckResponse(int i, boolean z, String str, String str2, long j, String str3, String str4, long j2, int i2, JsonObject jsonObject, boolean z2, JsonObject jsonObject2, SerializationConstructorMarker serializationConstructorMarker) {
        super(i, z, str, str2, j, str3, str4, j2, i2, jsonObject, z2, serializationConstructorMarker);
        if (1023 != (i & 1023)) {
            PluginExceptionsKt.a(i, 1023, CheckResponse$$serializer.a.getB());
            throw null;
        }
        if ((i & 1024) == 0) {
            this.mSettings = null;
        } else {
            this.mSettings = jsonObject2;
        }
    }

    public static final /* synthetic */ void f(CheckResponse checkResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Response.e(checkResponse, compositeEncoder, serialDescriptor);
        if (!compositeEncoder.E(serialDescriptor) && checkResponse.mSettings == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 10, JsonObjectSerializer.a, checkResponse.mSettings);
    }

    public CheckResponse(boolean z, @Nullable String str, @Nullable String str2, long j, @Nullable String str3, @Nullable String str4, long j2, @Nullable JsonObject jsonObject, int i, @Nullable JsonObject jsonObject2, boolean z2) {
        super(z, str, str2, j, str3, str4, j2, i, jsonObject, z2);
        this.mSettings = jsonObject2;
    }
}
