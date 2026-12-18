package com.motorola.otalib.cdsservice.webdataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.td;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002&%B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\u000bBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0002\u0010\u0012R(\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u0013\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR6\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u001f\u0012\u0004\b$\u0010\u0003\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/motorola/otalib/cdsservice/webdataobjects/WebResponse;", "", "<init>", "()V", "", "statusCode", "Lkotlinx/serialization/json/JsonObject;", JsonConstants.KEY_RESPONSE, "", "", "headers", "(ILkotlinx/serialization/json/JsonObject;Ljava/util/Map;)V", "seen0", "mStatusCode", "mPayload", "mHeaders", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IILkotlinx/serialization/json/JsonObject;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "I", "getMStatusCode", "()I", "setMStatusCode", "(I)V", "getMStatusCode$annotations", "Lkotlinx/serialization/json/JsonObject;", "getMPayload", "()Lkotlinx/serialization/json/JsonObject;", "setMPayload", "(Lkotlinx/serialization/json/JsonObject;)V", "getMPayload$annotations", "Ljava/util/Map;", "getMHeaders", "()Ljava/util/Map;", "setMHeaders", "(Ljava/util/Map;)V", "getMHeaders$annotations", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class WebResponse {

    @Nullable
    private Map<String, String> mHeaders;

    @Nullable
    private JsonObject mPayload;
    private int mStatusCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.a(LazyThreadSafetyMode.f, new td(3))};

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/webdataobjects/WebResponse$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/webdataobjects/WebResponse;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<WebResponse> serializer() {
            return WebResponse$$serializer.a;
        }
    }

    public /* synthetic */ WebResponse(int i, int i2, JsonObject jsonObject, Map map, SerializationConstructorMarker serializationConstructorMarker) {
        this.mStatusCode = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.mPayload = null;
        } else {
            this.mPayload = jsonObject;
        }
        if ((i & 4) == 0) {
            this.mHeaders = null;
        } else {
            this.mHeaders = map;
        }
    }

    public static final /* synthetic */ void b(WebResponse webResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (compositeEncoder.E(serialDescriptor) || webResponse.mStatusCode != 0) {
            compositeEncoder.n(0, webResponse.mStatusCode, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || webResponse.mPayload != null) {
            compositeEncoder.l(serialDescriptor, 1, JsonObjectSerializer.a, webResponse.mPayload);
        }
        if (!compositeEncoder.E(serialDescriptor) && webResponse.mHeaders == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 2, (SerializationStrategy) lazyArr[2].getValue(), webResponse.mHeaders);
    }

    public WebResponse() {
    }

    public WebResponse(int i, @Nullable JsonObject jsonObject, @Nullable Map<String, String> map) {
        this.mStatusCode = i;
        this.mPayload = jsonObject;
        this.mHeaders = map;
    }
}
