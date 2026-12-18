package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0081\b\u0018\u0000 \t2\u00020\u0001:\u0002\n\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/motorola/metrics/models/UploadBatchMetrics;", "", "Lcom/motorola/metrics/models/BatchConfig;", "PRC", "Lcom/motorola/metrics/models/BatchConfig;", "a", "()Lcom/motorola/metrics/models/BatchConfig;", "ROW", "b", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class UploadBatchMetrics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @Nullable
    private final BatchConfig PRC;

    @Nullable
    private final BatchConfig ROW;

    public /* synthetic */ UploadBatchMetrics(int i, BatchConfig batchConfig, BatchConfig batchConfig2) {
        if ((i & 1) == 0) {
            this.PRC = null;
        } else {
            this.PRC = batchConfig;
        }
        if ((i & 2) == 0) {
            this.ROW = null;
        } else {
            this.ROW = batchConfig2;
        }
    }

    public static final /* synthetic */ void c(UploadBatchMetrics uploadBatchMetrics, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || uploadBatchMetrics.PRC != null) {
            compositeEncoder.l(serialDescriptor, 0, BatchConfig$$serializer.INSTANCE, uploadBatchMetrics.PRC);
        }
        if (!compositeEncoder.E(serialDescriptor) && uploadBatchMetrics.ROW == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 1, BatchConfig$$serializer.INSTANCE, uploadBatchMetrics.ROW);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final BatchConfig getPRC() {
        return this.PRC;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final BatchConfig getROW() {
        return this.ROW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadBatchMetrics)) {
            return false;
        }
        UploadBatchMetrics uploadBatchMetrics = (UploadBatchMetrics) obj;
        return Intrinsics.a(this.PRC, uploadBatchMetrics.PRC) && Intrinsics.a(this.ROW, uploadBatchMetrics.ROW);
    }

    public final int hashCode() {
        BatchConfig batchConfig = this.PRC;
        int iHashCode = (batchConfig == null ? 0 : batchConfig.hashCode()) * 31;
        BatchConfig batchConfig2 = this.ROW;
        return iHashCode + (batchConfig2 != null ? batchConfig2.hashCode() : 0);
    }

    public final String toString() {
        return "UploadBatchMetrics(PRC=" + this.PRC + ", ROW=" + this.ROW + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/UploadBatchMetrics$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/UploadBatchMetrics;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<UploadBatchMetrics> serializer() {
            return UploadBatchMetrics$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public UploadBatchMetrics() {
        this.PRC = null;
        this.ROW = null;
    }
}
