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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\b\u0081\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0017\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/motorola/metrics/models/AuthResponseV2;", "", "", "success", "Z", "d", "()Z", "Lcom/motorola/metrics/models/TokenString;", "data", "Lcom/motorola/metrics/models/TokenString;", "a", "()Lcom/motorola/metrics/models/TokenString;", "Lcom/motorola/metrics/models/Error;", "error", "Lcom/motorola/metrics/models/Error;", "b", "()Lcom/motorola/metrics/models/Error;", "", "serverTs", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class AuthResponseV2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @Nullable
    private final TokenString data;

    @Nullable
    private final Error error;

    @Nullable
    private final Long serverTs;
    private final boolean success;

    public /* synthetic */ AuthResponseV2(int i, boolean z, TokenString tokenString, Error error, Long l) {
        this.success = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.data = null;
        } else {
            this.data = tokenString;
        }
        if ((i & 4) == 0) {
            this.error = null;
        } else {
            this.error = error;
        }
        if ((i & 8) == 0) {
            this.serverTs = null;
        } else {
            this.serverTs = l;
        }
    }

    public static final /* synthetic */ void e(AuthResponseV2 authResponseV2, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || authResponseV2.success) {
            compositeEncoder.s(serialDescriptor, 0, authResponseV2.success);
        }
        if (compositeEncoder.E(serialDescriptor) || authResponseV2.data != null) {
            compositeEncoder.l(serialDescriptor, 1, TokenString$$serializer.INSTANCE, authResponseV2.data);
        }
        if (compositeEncoder.E(serialDescriptor) || authResponseV2.error != null) {
            compositeEncoder.l(serialDescriptor, 2, Error$$serializer.INSTANCE, authResponseV2.error);
        }
        if (!compositeEncoder.E(serialDescriptor) && authResponseV2.serverTs == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 3, LongSerializer.a, authResponseV2.serverTs);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TokenString getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Error getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getServerTs() {
        return this.serverTs;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthResponseV2)) {
            return false;
        }
        AuthResponseV2 authResponseV2 = (AuthResponseV2) obj;
        return this.success == authResponseV2.success && Intrinsics.a(this.data, authResponseV2.data) && Intrinsics.a(this.error, authResponseV2.error) && Intrinsics.a(this.serverTs, authResponseV2.serverTs);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        TokenString tokenString = this.data;
        int iHashCode2 = (iHashCode + (tokenString == null ? 0 : tokenString.hashCode())) * 31;
        Error error = this.error;
        int iHashCode3 = (iHashCode2 + (error == null ? 0 : error.hashCode())) * 31;
        Long l = this.serverTs;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "AuthResponseV2(success=" + this.success + ", data=" + this.data + ", error=" + this.error + ", serverTs=" + this.serverTs + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/AuthResponseV2$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/AuthResponseV2;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<AuthResponseV2> serializer() {
            return AuthResponseV2$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public AuthResponseV2() {
        this.success = false;
        this.data = null;
        this.error = null;
        this.serverTs = null;
    }
}
