package com.motorola.motobuds.features;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/motorola/motobuds/features/OverrideConditions;", "", "channelId", "", "<init>", "(Ljava/lang/Integer;)V", "getChannelId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/motorola/motobuds/features/OverrideConditions;", "equals", "", "other", "hashCode", "toString", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class OverrideConditions {
    public static final int $stable = 0;

    @SerializedName("channel_id")
    @Nullable
    private final Integer channelId;

    public /* synthetic */ OverrideConditions(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num);
    }

    public static /* synthetic */ OverrideConditions copy$default(OverrideConditions overrideConditions, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = overrideConditions.channelId;
        }
        return overrideConditions.copy(num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getChannelId() {
        return this.channelId;
    }

    @NotNull
    public final OverrideConditions copy(@Nullable Integer channelId) {
        return new OverrideConditions(channelId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OverrideConditions) && Intrinsics.a(this.channelId, ((OverrideConditions) other).channelId);
    }

    @Nullable
    public final Integer getChannelId() {
        return this.channelId;
    }

    public int hashCode() {
        Integer num = this.channelId;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    @NotNull
    public String toString() {
        return "OverrideConditions(channelId=" + this.channelId + ")";
    }

    public OverrideConditions(@Nullable Integer num) {
        this.channelId = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OverrideConditions() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
