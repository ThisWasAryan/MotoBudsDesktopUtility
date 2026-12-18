package com.motorola.otalib.downloadservice.dataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 32\u00020\u0001:\u000243B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016B\u0097\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0015\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b'\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b(\u0010\u001dR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b)\u0010#R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b*\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b+\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b,\u0010#R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b-\u0010\u001dR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b.\u0010 R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0014\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b2\u0010&¨\u00065"}, d2 = {"Lcom/motorola/otalib/downloadservice/dataobjects/DownloadRequest;", "", "", "contentResource", "", "wifiOnly", "", "timeout", "", "size", "fileName", "hostName", "port", "disallowedNetworks", "backOffValues", "maxRetryCount", "upgradeSourceType", "allowOnRoaming", "", "maxDLSpeed", "startingOffset", "<init>", "(Ljava/lang/String;ZIJLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZFJ)V", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;ZIJLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZFJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "getContentResource", "()Ljava/lang/String;", "Z", "getWifiOnly", "()Z", "I", "getTimeout", "()I", "J", "getSize", "()J", "getFileName", "getHostName", "getPort", "getDisallowedNetworks", "getBackOffValues", "getMaxRetryCount", "getUpgradeSourceType", "getAllowOnRoaming", "F", "getMaxDLSpeed", "()F", "getStartingOffset", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class DownloadRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private final boolean allowOnRoaming;

    @Nullable
    private final String backOffValues;

    @NotNull
    private final String contentResource;

    @Nullable
    private final String disallowedNetworks;

    @NotNull
    private final String fileName;

    @Nullable
    private final String hostName;
    private final float maxDLSpeed;
    private final int maxRetryCount;
    private final int port;
    private final long size;
    private final long startingOffset;
    private final int timeout;

    @NotNull
    private final String upgradeSourceType;
    private final boolean wifiOnly;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/downloadservice/dataobjects/DownloadRequest$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/downloadservice/dataobjects/DownloadRequest;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<DownloadRequest> serializer() {
            return DownloadRequest$$serializer.a;
        }
    }

    public /* synthetic */ DownloadRequest(int i, String str, boolean z, int i2, long j, String str2, String str3, int i3, String str4, String str5, int i4, String str6, boolean z2, float f, long j2, SerializationConstructorMarker serializationConstructorMarker) {
        if (16383 != (i & 16383)) {
            PluginExceptionsKt.a(i, 16383, DownloadRequest$$serializer.a.getDescriptor());
            throw null;
        }
        this.contentResource = str;
        this.wifiOnly = z;
        this.timeout = i2;
        this.size = j;
        this.fileName = str2;
        this.hostName = str3;
        this.port = i3;
        this.disallowedNetworks = str4;
        this.backOffValues = str5;
        this.maxRetryCount = i4;
        this.upgradeSourceType = str6;
        this.allowOnRoaming = z2;
        this.maxDLSpeed = f;
        this.startingOffset = j2;
    }

    public static final /* synthetic */ void a(DownloadRequest downloadRequest, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, downloadRequest.contentResource);
        compositeEncoder.s(serialDescriptor, 1, downloadRequest.wifiOnly);
        compositeEncoder.n(2, downloadRequest.timeout, serialDescriptor);
        compositeEncoder.D(serialDescriptor, 3, downloadRequest.size);
        compositeEncoder.t(serialDescriptor, 4, downloadRequest.fileName);
        StringSerializer stringSerializer = StringSerializer.a;
        compositeEncoder.l(serialDescriptor, 5, stringSerializer, downloadRequest.hostName);
        compositeEncoder.n(6, downloadRequest.port, serialDescriptor);
        compositeEncoder.l(serialDescriptor, 7, stringSerializer, downloadRequest.disallowedNetworks);
        compositeEncoder.l(serialDescriptor, 8, stringSerializer, downloadRequest.backOffValues);
        compositeEncoder.n(9, downloadRequest.maxRetryCount, serialDescriptor);
        compositeEncoder.t(serialDescriptor, 10, downloadRequest.upgradeSourceType);
        compositeEncoder.s(serialDescriptor, 11, downloadRequest.allowOnRoaming);
        compositeEncoder.m(serialDescriptor, 12, downloadRequest.maxDLSpeed);
        compositeEncoder.D(serialDescriptor, 13, downloadRequest.startingOffset);
    }

    public DownloadRequest(@NotNull String str, boolean z, int i, long j, @NotNull String str2, @Nullable String str3, int i2, @Nullable String str4, @Nullable String str5, int i3, @NotNull String str6, boolean z2, float f, long j2) {
        str.getClass();
        str2.getClass();
        str6.getClass();
        this.contentResource = str;
        this.wifiOnly = z;
        this.timeout = i;
        this.size = j;
        this.fileName = str2;
        this.hostName = str3;
        this.port = i2;
        this.disallowedNetworks = str4;
        this.backOffValues = str5;
        this.maxRetryCount = i3;
        this.upgradeSourceType = str6;
        this.allowOnRoaming = z2;
        this.maxDLSpeed = f;
        this.startingOffset = j2;
    }
}
