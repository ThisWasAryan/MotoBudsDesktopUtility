package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \f2\u00020\u0001:\u0002\r\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/motorola/metrics/models/ActivationSentStatus;", "", "Lcom/motorola/metrics/models/ActivationConfig;", "config", "Lcom/motorola/metrics/models/ActivationConfig;", "a", "()Lcom/motorola/metrics/models/ActivationConfig;", "", "sent", "Z", "b", "()Z", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class ActivationSentStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private final ActivationConfig config;
    private final boolean sent;

    public /* synthetic */ ActivationSentStatus(int i, ActivationConfig activationConfig, boolean z) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.a(i, 3, ActivationSentStatus$$serializer.INSTANCE.getB());
            throw null;
        }
        this.config = activationConfig;
        this.sent = z;
    }

    public static final /* synthetic */ void c(ActivationSentStatus activationSentStatus, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.y(serialDescriptor, 0, ActivationConfig$$serializer.INSTANCE, activationSentStatus.config);
        compositeEncoder.s(serialDescriptor, 1, activationSentStatus.sent);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActivationConfig getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getSent() {
        return this.sent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivationSentStatus)) {
            return false;
        }
        ActivationSentStatus activationSentStatus = (ActivationSentStatus) obj;
        return Intrinsics.a(this.config, activationSentStatus.config) && this.sent == activationSentStatus.sent;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.sent) + (this.config.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivationSentStatus(config=");
        sb.append(this.config);
        sb.append(", sent=");
        return l.q(sb, this.sent, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/ActivationSentStatus$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/ActivationSentStatus;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<ActivationSentStatus> serializer() {
            return ActivationSentStatus$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public ActivationSentStatus(ActivationConfig activationConfig, boolean z) {
        activationConfig.getClass();
        this.config = activationConfig;
        this.sent = z;
    }
}
