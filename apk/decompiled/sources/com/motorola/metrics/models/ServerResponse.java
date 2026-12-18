package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0002\u0012\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/motorola/metrics/models/ServerResponse;", "", "", "success", "Z", "c", "()Z", "Lcom/motorola/metrics/models/Error;", "error", "Lcom/motorola/metrics/models/Error;", "a", "()Lcom/motorola/metrics/models/Error;", "", "serverTs", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class ServerResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @Nullable
    private final Error error;

    @Nullable
    private final Long serverTs;
    private final boolean success;

    public /* synthetic */ ServerResponse(int i, boolean z, Error error, Long l) {
        this.success = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.error = null;
        } else {
            this.error = error;
        }
        if ((i & 4) == 0) {
            this.serverTs = null;
        } else {
            this.serverTs = l;
        }
    }

    public static final /* synthetic */ void d(ServerResponse serverResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || serverResponse.success) {
            compositeEncoder.s(serialDescriptor, 0, serverResponse.success);
        }
        if (compositeEncoder.E(serialDescriptor) || serverResponse.error != null) {
            compositeEncoder.l(serialDescriptor, 1, Error$$serializer.INSTANCE, serverResponse.error);
        }
        if (!compositeEncoder.E(serialDescriptor) && serverResponse.serverTs == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 2, LongSerializer.a, serverResponse.serverTs);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Error getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getServerTs() {
        return this.serverTs;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerResponse)) {
            return false;
        }
        ServerResponse serverResponse = (ServerResponse) obj;
        return this.success == serverResponse.success && Intrinsics.a(this.error, serverResponse.error) && Intrinsics.a(this.serverTs, serverResponse.serverTs);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        Error error = this.error;
        int iHashCode2 = (iHashCode + (error == null ? 0 : error.hashCode())) * 31;
        Long l = this.serverTs;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "ServerResponse(success=" + this.success + ", error=" + this.error + ", serverTs=" + this.serverTs + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/ServerResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/ServerResponse;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<ServerResponse> serializer() {
            return ServerResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public ServerResponse() {
        this.success = false;
        this.error = null;
        this.serverTs = null;
    }
}
