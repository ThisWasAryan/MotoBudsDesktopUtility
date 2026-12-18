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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\b\u0081\b\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/motorola/metrics/models/RegisterResponse;", "", "", "success", "Z", "d", "()Z", "Lcom/motorola/metrics/models/RegistrationConfigJson;", "config", "Lcom/motorola/metrics/models/RegistrationConfigJson;", "a", "()Lcom/motorola/metrics/models/RegistrationConfigJson;", "", "last_updated_time", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "serverTs", "c", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class RegisterResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @Nullable
    private final RegistrationConfigJson config;

    @Nullable
    private final Long last_updated_time;

    @Nullable
    private final Long serverTs;
    private final boolean success;

    public /* synthetic */ RegisterResponse(int i, boolean z, RegistrationConfigJson registrationConfigJson, Long l, Long l2) {
        this.success = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.config = null;
        } else {
            this.config = registrationConfigJson;
        }
        if ((i & 4) == 0) {
            this.last_updated_time = null;
        } else {
            this.last_updated_time = l;
        }
        if ((i & 8) == 0) {
            this.serverTs = null;
        } else {
            this.serverTs = l2;
        }
    }

    public static final /* synthetic */ void e(RegisterResponse registerResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || registerResponse.success) {
            compositeEncoder.s(serialDescriptor, 0, registerResponse.success);
        }
        if (compositeEncoder.E(serialDescriptor) || registerResponse.config != null) {
            compositeEncoder.l(serialDescriptor, 1, RegistrationConfigJson$$serializer.INSTANCE, registerResponse.config);
        }
        if (compositeEncoder.E(serialDescriptor) || registerResponse.last_updated_time != null) {
            compositeEncoder.l(serialDescriptor, 2, LongSerializer.a, registerResponse.last_updated_time);
        }
        if (!compositeEncoder.E(serialDescriptor) && registerResponse.serverTs == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 3, LongSerializer.a, registerResponse.serverTs);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RegistrationConfigJson getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getLast_updated_time() {
        return this.last_updated_time;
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
        if (!(obj instanceof RegisterResponse)) {
            return false;
        }
        RegisterResponse registerResponse = (RegisterResponse) obj;
        return this.success == registerResponse.success && Intrinsics.a(this.config, registerResponse.config) && Intrinsics.a(this.last_updated_time, registerResponse.last_updated_time) && Intrinsics.a(this.serverTs, registerResponse.serverTs);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        RegistrationConfigJson registrationConfigJson = this.config;
        int iHashCode2 = (iHashCode + (registrationConfigJson == null ? 0 : registrationConfigJson.hashCode())) * 31;
        Long l = this.last_updated_time;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.serverTs;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "RegisterResponse(success=" + this.success + ", config=" + this.config + ", last_updated_time=" + this.last_updated_time + ", serverTs=" + this.serverTs + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/RegisterResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/RegisterResponse;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<RegisterResponse> serializer() {
            return RegisterResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public RegisterResponse() {
        this.success = false;
        this.config = null;
        this.last_updated_time = null;
        this.serverTs = null;
    }
}
