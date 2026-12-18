package com.motorola.buds.core.database.entities;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Entity
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b/\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0001=BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\t\u00107\u001a\u00020\u000fHÆ\u0003Jm\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0014\u00109\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010;\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010<\u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'R\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006>"}, d2 = {"Lcom/motorola/buds/core/database/entities/FirmwareEntity;", "", "address", "", "modelId", "colorId", "currentVersion", "", "currentVersionCode", "newVersion", "newVersionCode", "lastUpdated", "", "lastChecked", "forceOTA", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;JJZ)V", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "getModelId", "setModelId", "getColorId", "setColorId", "getCurrentVersion", "()I", "setCurrentVersion", "(I)V", "getCurrentVersionCode", "setCurrentVersionCode", "getNewVersion", "setNewVersion", "getNewVersionCode", "setNewVersionCode", "getLastUpdated", "()J", "setLastUpdated", "(J)V", "getLastChecked", "setLastChecked", "getForceOTA", "()Z", "setForceOTA", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class FirmwareEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @ColumnInfo
    @NotNull
    private String address;

    @ColumnInfo
    @NotNull
    private String colorId;

    @ColumnInfo
    private int currentVersion;

    @ColumnInfo
    @NotNull
    private String currentVersionCode;

    @ColumnInfo
    private boolean forceOTA;

    @ColumnInfo
    private long lastChecked;

    @ColumnInfo
    private long lastUpdated;

    @ColumnInfo
    @NotNull
    private String modelId;

    @ColumnInfo
    private int newVersion;

    @ColumnInfo
    @NotNull
    private String newVersionCode;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/entities/FirmwareEntity$Companion;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static FirmwareEntity a() {
            return new FirmwareEntity("", "", "", -1, "", 0, "", 0L, 0L, false);
        }
    }

    public FirmwareEntity(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, @NotNull String str4, int i2, @NotNull String str5, long j, long j2, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.address = str;
        this.modelId = str2;
        this.colorId = str3;
        this.currentVersion = i;
        this.currentVersionCode = str4;
        this.newVersion = i2;
        this.newVersionCode = str5;
        this.lastUpdated = j;
        this.lastChecked = j2;
        this.forceOTA = z;
    }

    public static /* synthetic */ FirmwareEntity copy$default(FirmwareEntity firmwareEntity, String str, String str2, String str3, int i, String str4, int i2, String str5, long j, long j2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = firmwareEntity.address;
        }
        if ((i3 & 2) != 0) {
            str2 = firmwareEntity.modelId;
        }
        if ((i3 & 4) != 0) {
            str3 = firmwareEntity.colorId;
        }
        if ((i3 & 8) != 0) {
            i = firmwareEntity.currentVersion;
        }
        if ((i3 & 16) != 0) {
            str4 = firmwareEntity.currentVersionCode;
        }
        if ((i3 & 32) != 0) {
            i2 = firmwareEntity.newVersion;
        }
        if ((i3 & 64) != 0) {
            str5 = firmwareEntity.newVersionCode;
        }
        if ((i3 & 128) != 0) {
            j = firmwareEntity.lastUpdated;
        }
        if ((i3 & 256) != 0) {
            j2 = firmwareEntity.lastChecked;
        }
        if ((i3 & 512) != 0) {
            z = firmwareEntity.forceOTA;
        }
        boolean z2 = z;
        long j3 = j2;
        long j4 = j;
        int i4 = i2;
        String str6 = str5;
        String str7 = str4;
        String str8 = str3;
        return firmwareEntity.copy(str, str2, str8, i, str7, i4, str6, j4, j3, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getForceOTA() {
        return this.forceOTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColorId() {
        return this.colorId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCurrentVersion() {
        return this.currentVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCurrentVersionCode() {
        return this.currentVersionCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getNewVersion() {
        return this.newVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNewVersionCode() {
        return this.newVersionCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLastUpdated() {
        return this.lastUpdated;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getLastChecked() {
        return this.lastChecked;
    }

    @NotNull
    public final FirmwareEntity copy(@NotNull String address, @NotNull String modelId, @NotNull String colorId, int currentVersion, @NotNull String currentVersionCode, int newVersion, @NotNull String newVersionCode, long lastUpdated, long lastChecked, boolean forceOTA) {
        address.getClass();
        modelId.getClass();
        colorId.getClass();
        currentVersionCode.getClass();
        newVersionCode.getClass();
        return new FirmwareEntity(address, modelId, colorId, currentVersion, currentVersionCode, newVersion, newVersionCode, lastUpdated, lastChecked, forceOTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirmwareEntity)) {
            return false;
        }
        FirmwareEntity firmwareEntity = (FirmwareEntity) other;
        return Intrinsics.a(this.address, firmwareEntity.address) && Intrinsics.a(this.modelId, firmwareEntity.modelId) && Intrinsics.a(this.colorId, firmwareEntity.colorId) && this.currentVersion == firmwareEntity.currentVersion && Intrinsics.a(this.currentVersionCode, firmwareEntity.currentVersionCode) && this.newVersion == firmwareEntity.newVersion && Intrinsics.a(this.newVersionCode, firmwareEntity.newVersionCode) && this.lastUpdated == firmwareEntity.lastUpdated && this.lastChecked == firmwareEntity.lastChecked && this.forceOTA == firmwareEntity.forceOTA;
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final String getColorId() {
        return this.colorId;
    }

    public final int getCurrentVersion() {
        return this.currentVersion;
    }

    @NotNull
    public final String getCurrentVersionCode() {
        return this.currentVersionCode;
    }

    public final boolean getForceOTA() {
        return this.forceOTA;
    }

    public final long getLastChecked() {
        return this.lastChecked;
    }

    public final long getLastUpdated() {
        return this.lastUpdated;
    }

    @NotNull
    public final String getModelId() {
        return this.modelId;
    }

    public final int getNewVersion() {
        return this.newVersion;
    }

    @NotNull
    public final String getNewVersionCode() {
        return this.newVersionCode;
    }

    public int hashCode() {
        return Boolean.hashCode(this.forceOTA) + l.b(l.b(l.e(this.newVersionCode, l.a(this.newVersion, l.e(this.currentVersionCode, l.a(this.currentVersion, l.e(this.colorId, l.e(this.modelId, this.address.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.lastUpdated), 31, this.lastChecked);
    }

    public final void setAddress(@NotNull String str) {
        str.getClass();
        this.address = str;
    }

    public final void setColorId(@NotNull String str) {
        str.getClass();
        this.colorId = str;
    }

    public final void setCurrentVersion(int i) {
        this.currentVersion = i;
    }

    public final void setCurrentVersionCode(@NotNull String str) {
        str.getClass();
        this.currentVersionCode = str;
    }

    public final void setForceOTA(boolean z) {
        this.forceOTA = z;
    }

    public final void setLastChecked(long j) {
        this.lastChecked = j;
    }

    public final void setLastUpdated(long j) {
        this.lastUpdated = j;
    }

    public final void setModelId(@NotNull String str) {
        str.getClass();
        this.modelId = str;
    }

    public final void setNewVersion(int i) {
        this.newVersion = i;
    }

    public final void setNewVersionCode(@NotNull String str) {
        str.getClass();
        this.newVersionCode = str;
    }

    @NotNull
    public String toString() {
        String str = this.address;
        String str2 = this.modelId;
        String str3 = this.colorId;
        int i = this.currentVersion;
        String str4 = this.currentVersionCode;
        int i2 = this.newVersion;
        String str5 = this.newVersionCode;
        long j = this.lastUpdated;
        long j2 = this.lastChecked;
        boolean z = this.forceOTA;
        StringBuilder sbT = l.t("FirmwareEntity(address=", str, ", modelId=", str2, ", colorId=");
        e3.B(sbT, str3, ", currentVersion=", i, ", currentVersionCode=");
        e3.B(sbT, str4, ", newVersion=", i2, ", newVersionCode=");
        sbT.append(str5);
        sbT.append(", lastUpdated=");
        sbT.append(j);
        sbT.append(", lastChecked=");
        sbT.append(j2);
        sbT.append(", forceOTA=");
        sbT.append(z);
        sbT.append(")");
        return sbT.toString();
    }
}
