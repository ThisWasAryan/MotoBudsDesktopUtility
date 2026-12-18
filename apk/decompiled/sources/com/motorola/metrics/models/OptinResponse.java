package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0081\b\u0018\u0000 \f2\u00020\u0001:\u0002\r\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/motorola/metrics/models/OptinResponse;", "", "", "success", "Z", "getSuccess", "()Z", "Lcom/motorola/metrics/models/OptinConfigJson;", "data", "Lcom/motorola/metrics/models/OptinConfigJson;", "getData", "()Lcom/motorola/metrics/models/OptinConfigJson;", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class OptinResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @Nullable
    private final OptinConfigJson data;
    private final boolean success;

    public /* synthetic */ OptinResponse(int i, boolean z, OptinConfigJson optinConfigJson) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.a(i, 1, OptinResponse$$serializer.INSTANCE.getB());
            throw null;
        }
        this.success = z;
        if ((i & 2) == 0) {
            this.data = null;
        } else {
            this.data = optinConfigJson;
        }
    }

    public static final /* synthetic */ void a(OptinResponse optinResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.s(serialDescriptor, 0, optinResponse.success);
        if (!compositeEncoder.E(serialDescriptor) && optinResponse.data == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 1, OptinConfigJson$$serializer.INSTANCE, optinResponse.data);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OptinResponse)) {
            return false;
        }
        OptinResponse optinResponse = (OptinResponse) obj;
        return this.success == optinResponse.success && Intrinsics.a(this.data, optinResponse.data);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        OptinConfigJson optinConfigJson = this.data;
        return iHashCode + (optinConfigJson == null ? 0 : optinConfigJson.hashCode());
    }

    public final String toString() {
        return "OptinResponse(success=" + this.success + ", data=" + this.data + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/OptinResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/OptinResponse;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<OptinResponse> serializer() {
            return OptinResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }
}
