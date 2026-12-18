package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0081\b\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000f\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/motorola/metrics/models/BatchConfig;", "", "", "size", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "", "limit", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "waitTime", "c", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class BatchConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @Nullable
    private final Integer limit;

    @Nullable
    private final Long size;

    @Nullable
    private final Long waitTime;

    public /* synthetic */ BatchConfig(int i, Long l, Integer num, Long l2) {
        if ((i & 1) == 0) {
            this.size = null;
        } else {
            this.size = l;
        }
        if ((i & 2) == 0) {
            this.limit = null;
        } else {
            this.limit = num;
        }
        if ((i & 4) == 0) {
            this.waitTime = null;
        } else {
            this.waitTime = l2;
        }
    }

    public static final /* synthetic */ void d(BatchConfig batchConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || batchConfig.size != null) {
            compositeEncoder.l(serialDescriptor, 0, LongSerializer.a, batchConfig.size);
        }
        if (compositeEncoder.E(serialDescriptor) || batchConfig.limit != null) {
            compositeEncoder.l(serialDescriptor, 1, IntSerializer.a, batchConfig.limit);
        }
        if (!compositeEncoder.E(serialDescriptor) && batchConfig.waitTime == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 2, LongSerializer.a, batchConfig.waitTime);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getLimit() {
        return this.limit;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getWaitTime() {
        return this.waitTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatchConfig)) {
            return false;
        }
        BatchConfig batchConfig = (BatchConfig) obj;
        return Intrinsics.a(this.size, batchConfig.size) && Intrinsics.a(this.limit, batchConfig.limit) && Intrinsics.a(this.waitTime, batchConfig.waitTime);
    }

    public final int hashCode() {
        Long l = this.size;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.limit;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.waitTime;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "BatchConfig(size=" + this.size + ", limit=" + this.limit + ", waitTime=" + this.waitTime + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/BatchConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/BatchConfig;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<BatchConfig> serializer() {
            return BatchConfig$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public BatchConfig() {
        this.size = null;
        this.limit = null;
        this.waitTime = null;
    }
}
