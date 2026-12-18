package com.motorola.otalib.cdsservice.responsedataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.platform.OTALogger;
import defpackage.l;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0017\u0018\u0000 +2\u00020\u0001:\u0002,+Bc\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012Bu\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0014\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b$\u0010!R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0010\u0010\u001a¨\u0006-"}, d2 = {"Lcom/motorola/otalib/cdsservice/responsedataobjects/Response;", "", "", "proceed", "", "context", "contextKey", "", "contentTimestamp", "reportingTags", "trackingId", "pollAfterSeconds", "", "smartUpdateBitmap", "Lkotlinx/serialization/json/JsonObject;", "content", "isUploadFailureLogsEnabled", "<init>", "(ZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JILkotlinx/serialization/json/JsonObject;Z)V", "seen0", "contextTimeStamp", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JILkotlinx/serialization/json/JsonObject;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Z", "c", "()Z", "Ljava/lang/String;", "getContext", "()Ljava/lang/String;", "getContextKey", "J", "b", "()J", "getReportingTags", "d", "getPollAfterSeconds", "I", "getSmartUpdateBitmap", "()I", "Lkotlinx/serialization/json/JsonObject;", "a", "()Lkotlinx/serialization/json/JsonObject;", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public class Response {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private final JsonObject content;

    @Nullable
    private final String context;

    @Nullable
    private final String contextKey;
    private final long contextTimeStamp;
    private final boolean isUploadFailureLogsEnabled;
    private final long pollAfterSeconds;
    private final boolean proceed;

    @Nullable
    private final String reportingTags;
    private final int smartUpdateBitmap;

    @Nullable
    private final String trackingId;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/responsedataobjects/Response$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/responsedataobjects/Response;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<Response> serializer() {
            return Response$$serializer.a;
        }
    }

    public /* synthetic */ Response(int i, boolean z, String str, String str2, long j, String str3, String str4, long j2, int i2, JsonObject jsonObject, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1023 != (i & 1023)) {
            PluginExceptionsKt.a(i, 1023, Response$$serializer.a.getB());
            throw null;
        }
        this.proceed = z;
        this.context = str;
        this.contextKey = str2;
        this.contextTimeStamp = j;
        this.reportingTags = str3;
        this.trackingId = str4;
        this.pollAfterSeconds = j2;
        this.smartUpdateBitmap = i2;
        this.content = jsonObject;
        this.isUploadFailureLogsEnabled = z2;
    }

    public static final /* synthetic */ void e(Response response, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.s(serialDescriptor, 0, response.proceed);
        StringSerializer stringSerializer = StringSerializer.a;
        compositeEncoder.l(serialDescriptor, 1, stringSerializer, response.context);
        compositeEncoder.l(serialDescriptor, 2, stringSerializer, response.contextKey);
        compositeEncoder.D(serialDescriptor, 3, response.contextTimeStamp);
        compositeEncoder.l(serialDescriptor, 4, stringSerializer, response.reportingTags);
        compositeEncoder.l(serialDescriptor, 5, stringSerializer, response.trackingId);
        compositeEncoder.D(serialDescriptor, 6, response.pollAfterSeconds);
        compositeEncoder.n(7, response.smartUpdateBitmap, serialDescriptor);
        compositeEncoder.l(serialDescriptor, 8, JsonObjectSerializer.a, response.content);
        compositeEncoder.s(serialDescriptor, 9, response.isUploadFailureLogsEnabled);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final JsonObject getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getContextTimeStamp() {
        return this.contextTimeStamp;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getProceed() {
        return this.proceed;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    public Response(boolean z, @Nullable String str, @Nullable String str2, long j, @Nullable String str3, @Nullable String str4, long j2, int i, @Nullable JsonObject jsonObject, boolean z2) {
        OTALogger.f(com.motorola.otalib.cdsservice.utils.OTALogger.b("Response"), l.j("Initializing Response object for trackingId: ", str4));
        this.proceed = z;
        this.context = str;
        this.contextKey = str2;
        this.contextTimeStamp = j;
        this.reportingTags = str3;
        this.trackingId = str4;
        this.pollAfterSeconds = j2;
        this.smartUpdateBitmap = i;
        this.content = jsonObject;
        this.isUploadFailureLogsEnabled = z2;
    }
}
