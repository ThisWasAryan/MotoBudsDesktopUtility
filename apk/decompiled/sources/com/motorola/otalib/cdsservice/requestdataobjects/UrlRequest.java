package com.motorola.otalib.cdsservice.requestdataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001e\u001dBE\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBY\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\rBO\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\u000eBk\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\t\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/motorola/otalib/cdsservice/requestdataobjects/UrlRequest;", "", "", "serverUrl", "baseUrl", "context", "contextKey", "isSecure", "testUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "state", "trackingId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "mServerUrl", "mBaseUrl", "mContext", "mContextKey", "mState", "mTrackingId", "mIsSecure", "mTestUrl", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
@SourceDebugExtension
public final class UrlRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private String mBaseUrl;

    @Nullable
    private String mContext;

    @Nullable
    private String mContextKey;

    @Nullable
    private String mIsSecure;

    @Nullable
    private String mServerUrl;

    @Nullable
    private String mState;

    @Nullable
    private String mTestUrl;

    @Nullable
    private String mTrackingId;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/requestdataobjects/UrlRequest$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/requestdataobjects/UrlRequest;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<UrlRequest> serializer() {
            return UrlRequest$$serializer.a;
        }
    }

    public /* synthetic */ UrlRequest(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.mServerUrl = null;
        } else {
            this.mServerUrl = str;
        }
        if ((i & 2) == 0) {
            this.mBaseUrl = null;
        } else {
            this.mBaseUrl = str2;
        }
        if ((i & 4) == 0) {
            this.mContext = null;
        } else {
            this.mContext = str3;
        }
        if ((i & 8) == 0) {
            this.mContextKey = null;
        } else {
            this.mContextKey = str4;
        }
        if ((i & 16) == 0) {
            this.mState = null;
        } else {
            this.mState = str5;
        }
        if ((i & 32) == 0) {
            this.mTrackingId = null;
        } else {
            this.mTrackingId = str6;
        }
        if ((i & 64) == 0) {
            this.mIsSecure = null;
        } else {
            this.mIsSecure = str7;
        }
        if ((i & 128) == 0) {
            this.mTestUrl = null;
        } else {
            this.mTestUrl = str8;
        }
    }

    public static final /* synthetic */ void a(UrlRequest urlRequest, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || urlRequest.mServerUrl != null) {
            compositeEncoder.l(serialDescriptor, 0, StringSerializer.a, urlRequest.mServerUrl);
        }
        if (compositeEncoder.E(serialDescriptor) || urlRequest.mBaseUrl != null) {
            compositeEncoder.l(serialDescriptor, 1, StringSerializer.a, urlRequest.mBaseUrl);
        }
        if (compositeEncoder.E(serialDescriptor) || urlRequest.mContext != null) {
            compositeEncoder.l(serialDescriptor, 2, StringSerializer.a, urlRequest.mContext);
        }
        if (compositeEncoder.E(serialDescriptor) || urlRequest.mContextKey != null) {
            compositeEncoder.l(serialDescriptor, 3, StringSerializer.a, urlRequest.mContextKey);
        }
        if (compositeEncoder.E(serialDescriptor) || urlRequest.mState != null) {
            compositeEncoder.l(serialDescriptor, 4, StringSerializer.a, urlRequest.mState);
        }
        if (compositeEncoder.E(serialDescriptor) || urlRequest.mTrackingId != null) {
            compositeEncoder.l(serialDescriptor, 5, StringSerializer.a, urlRequest.mTrackingId);
        }
        if (compositeEncoder.E(serialDescriptor) || urlRequest.mIsSecure != null) {
            compositeEncoder.l(serialDescriptor, 6, StringSerializer.a, urlRequest.mIsSecure);
        }
        if (!compositeEncoder.E(serialDescriptor) && urlRequest.mTestUrl == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 7, StringSerializer.a, urlRequest.mTestUrl);
    }

    public final String toString() {
        String str = this.mTestUrl;
        if (str != null && str.length() != 0) {
            String str2 = this.mTestUrl;
            str2.getClass();
            return str2;
        }
        StringBuilder sb = new StringBuilder(Intrinsics.a(this.mIsSecure, "true") ? "https://" : "http://");
        sb.append(this.mServerUrl);
        sb.append("/");
        sb.append(this.mBaseUrl);
        ArrayList arrayList = new ArrayList();
        String str3 = this.mContext;
        if (str3 != null) {
            arrayList.add("ctx=".concat(str3));
        }
        String str4 = this.mContextKey;
        if (str4 != null) {
            arrayList.add("key=".concat(str4));
        }
        String str5 = this.mState;
        if (str5 != null) {
            arrayList.add("state=".concat(str5));
        }
        String str6 = this.mTrackingId;
        if (str6 != null) {
            arrayList.add("trackingId=".concat(str6));
        }
        if (!arrayList.isEmpty()) {
            sb.append("?");
            sb.append(CollectionsKt.D(arrayList, "&", null, null, null, 62));
        }
        return sb.toString();
    }

    public UrlRequest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.mServerUrl = str;
        this.mBaseUrl = str2;
        this.mContext = str3;
        this.mContextKey = str4;
        this.mIsSecure = str5;
        this.mTestUrl = str6;
    }

    public UrlRequest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.mServerUrl = str;
        this.mBaseUrl = str2;
        this.mContext = str3;
        this.mContextKey = str4;
        this.mState = str5;
        this.mTrackingId = str6;
        this.mIsSecure = str7;
        this.mTestUrl = str8;
    }

    public UrlRequest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.mServerUrl = str;
        this.mBaseUrl = str2;
        this.mContext = str3;
        this.mContextKey = str4;
        this.mTrackingId = str5;
        this.mIsSecure = str6;
        this.mTestUrl = str7;
    }
}
