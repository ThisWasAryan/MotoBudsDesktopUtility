package com.motorola.buds.core.database.entities;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Entity
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000f¨\u0006!"}, d2 = {"Lcom/motorola/buds/core/database/entities/BudsUsageEntity;", "", "brEdrAddress", "", "connectedAt", "", "<init>", "(Ljava/lang/String;J)V", "getBrEdrAddress", "()Ljava/lang/String;", "setBrEdrAddress", "(Ljava/lang/String;)V", "getConnectedAt", "()J", "setConnectedAt", "(J)V", "id", "", "getId", "()I", "setId", "(I)V", "disconnectedAt", "getDisconnectedAt", "setDisconnectedAt", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class BudsUsageEntity {

    @ColumnInfo
    @NotNull
    private String brEdrAddress;

    @ColumnInfo
    private long connectedAt;

    @ColumnInfo
    private long disconnectedAt;

    @PrimaryKey
    @ColumnInfo
    private int id;

    public BudsUsageEntity(@NotNull String str, long j) {
        str.getClass();
        this.brEdrAddress = str;
        this.connectedAt = j;
    }

    public static /* synthetic */ BudsUsageEntity copy$default(BudsUsageEntity budsUsageEntity, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = budsUsageEntity.brEdrAddress;
        }
        if ((i & 2) != 0) {
            j = budsUsageEntity.connectedAt;
        }
        return budsUsageEntity.copy(str, j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrEdrAddress() {
        return this.brEdrAddress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getConnectedAt() {
        return this.connectedAt;
    }

    @NotNull
    public final BudsUsageEntity copy(@NotNull String brEdrAddress, long connectedAt) {
        brEdrAddress.getClass();
        return new BudsUsageEntity(brEdrAddress, connectedAt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudsUsageEntity)) {
            return false;
        }
        BudsUsageEntity budsUsageEntity = (BudsUsageEntity) other;
        return Intrinsics.a(this.brEdrAddress, budsUsageEntity.brEdrAddress) && this.connectedAt == budsUsageEntity.connectedAt;
    }

    @NotNull
    public final String getBrEdrAddress() {
        return this.brEdrAddress;
    }

    public final long getConnectedAt() {
        return this.connectedAt;
    }

    public final long getDisconnectedAt() {
        return this.disconnectedAt;
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        return Long.hashCode(this.connectedAt) + (this.brEdrAddress.hashCode() * 31);
    }

    public final void setBrEdrAddress(@NotNull String str) {
        str.getClass();
        this.brEdrAddress = str;
    }

    public final void setConnectedAt(long j) {
        this.connectedAt = j;
    }

    public final void setDisconnectedAt(long j) {
        this.disconnectedAt = j;
    }

    public final void setId(int i) {
        this.id = i;
    }

    @NotNull
    public String toString() {
        return "BudsUsageEntity(brEdrAddress=" + this.brEdrAddress + ", connectedAt=" + this.connectedAt + ")";
    }
}
