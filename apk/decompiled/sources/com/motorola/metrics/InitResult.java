package com.motorola.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.models.MetricError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/metrics/InitResult;", "", "<init>", "()V", "Success", "OnWait", "Lcom/motorola/metrics/InitResult$OnWait;", "Lcom/motorola/metrics/InitResult$Success;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class InitResult {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/motorola/metrics/InitResult$OnWait;", "Lcom/motorola/metrics/InitResult;", "reason", "Lcom/motorola/metrics/models/MetricError;", "<init>", "(Lcom/motorola/metrics/models/MetricError;)V", "getReason", "()Lcom/motorola/metrics/models/MetricError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class OnWait extends InitResult {

        @NotNull
        private final MetricError reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnWait(@NotNull MetricError metricError) {
            super(null);
            metricError.getClass();
            this.reason = metricError;
        }

        public static /* synthetic */ OnWait copy$default(OnWait onWait, MetricError metricError, int i, Object obj) {
            if ((i & 1) != 0) {
                metricError = onWait.reason;
            }
            return onWait.copy(metricError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MetricError getReason() {
            return this.reason;
        }

        @NotNull
        public final OnWait copy(@NotNull MetricError reason) {
            reason.getClass();
            return new OnWait(reason);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnWait) && this.reason == ((OnWait) other).reason;
        }

        @NotNull
        public final MetricError getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnWait(reason=" + this.reason + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/motorola/metrics/InitResult$Success;", "Lcom/motorola/metrics/InitResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class Success extends InitResult {

        @NotNull
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Success);
        }

        public int hashCode() {
            return 515588415;
        }

        @NotNull
        public String toString() {
            return "Success";
        }
    }

    public /* synthetic */ InitResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private InitResult() {
    }
}
