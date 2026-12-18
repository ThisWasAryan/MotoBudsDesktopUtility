package com.motorola.otalib.cdsservice.webdataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.metaData.builder.MetaDataBuilder;
import defpackage.l;
import defpackage.td;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eBW\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eBi\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\r\u0010\u0019R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR$\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001b¨\u0006 "}, d2 = {"Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequest;", "", "", "url", "", "retries", "httpMethod", "", "queryParams", "Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequestPayload;", "webRequestPayload", "proxyHost", "proxyPort", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequestPayload;Ljava/lang/String;I)V", "seen0", "mUrl", "mRetries", "mHttpMethod", "mQueryParams", "mPayload", "mProxyHost", "mProxyPort", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;ILjava/lang/String;Ljava/util/Map;Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequestPayload;Ljava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "I", "Ljava/util/Map;", "Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequestPayload;", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
@SourceDebugExtension
public final class WebRequest {

    @Nullable
    private String mHttpMethod;

    @Nullable
    private WebRequestPayload mPayload;

    @Nullable
    private String mProxyHost;
    private int mProxyPort;

    @Nullable
    private Map<String, String> mQueryParams;
    private int mRetries;

    @Nullable
    private String mUrl;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.a(LazyThreadSafetyMode.f, new td(0)), null, null, null};

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequest$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequest;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<WebRequest> serializer() {
            return WebRequest$$serializer.a;
        }
    }

    public /* synthetic */ WebRequest(int i, String str, int i2, String str2, Map map, WebRequestPayload webRequestPayload, String str3, int i3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.mUrl = null;
        } else {
            this.mUrl = str;
        }
        if ((i & 2) == 0) {
            this.mRetries = 0;
        } else {
            this.mRetries = i2;
        }
        if ((i & 4) == 0) {
            this.mHttpMethod = null;
        } else {
            this.mHttpMethod = str2;
        }
        if ((i & 8) == 0) {
            this.mQueryParams = null;
        } else {
            this.mQueryParams = map;
        }
        if ((i & 16) == 0) {
            this.mPayload = null;
        } else {
            this.mPayload = webRequestPayload;
        }
        if ((i & 32) == 0) {
            this.mProxyHost = null;
        } else {
            this.mProxyHost = str3;
        }
        if ((i & 64) == 0) {
            this.mProxyPort = -1;
        } else {
            this.mProxyPort = i3;
        }
    }

    public static final /* synthetic */ void b(WebRequest webRequest, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (compositeEncoder.E(serialDescriptor) || webRequest.mUrl != null) {
            compositeEncoder.l(serialDescriptor, 0, StringSerializer.a, webRequest.mUrl);
        }
        if (compositeEncoder.E(serialDescriptor) || webRequest.mRetries != 0) {
            compositeEncoder.n(1, webRequest.mRetries, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || webRequest.mHttpMethod != null) {
            compositeEncoder.l(serialDescriptor, 2, StringSerializer.a, webRequest.mHttpMethod);
        }
        if (compositeEncoder.E(serialDescriptor) || webRequest.mQueryParams != null) {
            compositeEncoder.l(serialDescriptor, 3, (SerializationStrategy) lazyArr[3].getValue(), webRequest.mQueryParams);
        }
        if (compositeEncoder.E(serialDescriptor) || webRequest.mPayload != null) {
            compositeEncoder.l(serialDescriptor, 4, WebRequestPayload$$serializer.a, webRequest.mPayload);
        }
        if (compositeEncoder.E(serialDescriptor) || webRequest.mProxyHost != null) {
            compositeEncoder.l(serialDescriptor, 5, StringSerializer.a, webRequest.mProxyHost);
        }
        if (!compositeEncoder.E(serialDescriptor) && webRequest.mProxyPort == -1) {
            return;
        }
        compositeEncoder.n(6, webRequest.mProxyPort, serialDescriptor);
    }

    public final String toString() {
        try {
            Json json = MetaDataBuilder.a;
            json.getClass();
            return json.b(INSTANCE.serializer(), this);
        } catch (Exception unused) {
            return l.k("WebRequest(url=", this.mUrl, ")");
        }
    }

    public WebRequest(@Nullable String str, int i, @Nullable String str2, @Nullable Map<String, String> map, @Nullable WebRequestPayload webRequestPayload, @Nullable String str3, int i2) {
        this.mUrl = str;
        this.mRetries = i;
        this.mHttpMethod = str2;
        this.mQueryParams = map;
        this.mPayload = webRequestPayload;
        this.mProxyHost = str3;
        this.mProxyPort = i2;
    }
}
