package com.motorola.buds.core.database.entities;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Entity
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nB9\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u000b\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010¨\u0006'"}, d2 = {"Lcom/motorola/buds/core/database/entities/ScanBudsEntity;", "", "advertisementAddress", "", "deviceName", "modelId", "colourCode", "capability", "publicAddress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getAdvertisementAddress", "()Ljava/lang/String;", "setAdvertisementAddress", "(Ljava/lang/String;)V", "getDeviceName", "setDeviceName", "getModelId", "setModelId", "getColourCode", "setColourCode", "getCapability", "setCapability", "getPublicAddress", "setPublicAddress", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class ScanBudsEntity {

    @PrimaryKey
    @ColumnInfo
    @NotNull
    private String advertisementAddress;

    @ColumnInfo
    @NotNull
    private String capability;

    @ColumnInfo
    @NotNull
    private String colourCode;

    @ColumnInfo
    @NotNull
    private String deviceName;

    @ColumnInfo
    @NotNull
    private String modelId;

    @ColumnInfo
    @NotNull
    private String publicAddress;

    public ScanBudsEntity(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.advertisementAddress = str;
        this.deviceName = str2;
        this.modelId = str3;
        this.colourCode = str4;
        this.capability = str5;
        this.publicAddress = str6;
    }

    public static /* synthetic */ ScanBudsEntity copy$default(ScanBudsEntity scanBudsEntity, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scanBudsEntity.advertisementAddress;
        }
        if ((i & 2) != 0) {
            str2 = scanBudsEntity.deviceName;
        }
        if ((i & 4) != 0) {
            str3 = scanBudsEntity.modelId;
        }
        if ((i & 8) != 0) {
            str4 = scanBudsEntity.colourCode;
        }
        if ((i & 16) != 0) {
            str5 = scanBudsEntity.capability;
        }
        if ((i & 32) != 0) {
            str6 = scanBudsEntity.publicAddress;
        }
        String str7 = str5;
        String str8 = str6;
        return scanBudsEntity.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdvertisementAddress() {
        return this.advertisementAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getColourCode() {
        return this.colourCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCapability() {
        return this.capability;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPublicAddress() {
        return this.publicAddress;
    }

    @NotNull
    public final ScanBudsEntity copy(@NotNull String advertisementAddress, @NotNull String deviceName, @NotNull String modelId, @NotNull String colourCode, @NotNull String capability, @NotNull String publicAddress) {
        advertisementAddress.getClass();
        deviceName.getClass();
        modelId.getClass();
        colourCode.getClass();
        capability.getClass();
        publicAddress.getClass();
        return new ScanBudsEntity(advertisementAddress, deviceName, modelId, colourCode, capability, publicAddress);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanBudsEntity)) {
            return false;
        }
        ScanBudsEntity scanBudsEntity = (ScanBudsEntity) other;
        return Intrinsics.a(this.advertisementAddress, scanBudsEntity.advertisementAddress) && Intrinsics.a(this.deviceName, scanBudsEntity.deviceName) && Intrinsics.a(this.modelId, scanBudsEntity.modelId) && Intrinsics.a(this.colourCode, scanBudsEntity.colourCode) && Intrinsics.a(this.capability, scanBudsEntity.capability) && Intrinsics.a(this.publicAddress, scanBudsEntity.publicAddress);
    }

    @NotNull
    public final String getAdvertisementAddress() {
        return this.advertisementAddress;
    }

    @NotNull
    public final String getCapability() {
        return this.capability;
    }

    @NotNull
    public final String getColourCode() {
        return this.colourCode;
    }

    @NotNull
    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    public final String getModelId() {
        return this.modelId;
    }

    @NotNull
    public final String getPublicAddress() {
        return this.publicAddress;
    }

    public int hashCode() {
        return this.publicAddress.hashCode() + l.e(this.capability, l.e(this.colourCode, l.e(this.modelId, l.e(this.deviceName, this.advertisementAddress.hashCode() * 31, 31), 31), 31), 31);
    }

    public final void setAdvertisementAddress(@NotNull String str) {
        str.getClass();
        this.advertisementAddress = str;
    }

    public final void setCapability(@NotNull String str) {
        str.getClass();
        this.capability = str;
    }

    public final void setColourCode(@NotNull String str) {
        str.getClass();
        this.colourCode = str;
    }

    public final void setDeviceName(@NotNull String str) {
        str.getClass();
        this.deviceName = str;
    }

    public final void setModelId(@NotNull String str) {
        str.getClass();
        this.modelId = str;
    }

    public final void setPublicAddress(@NotNull String str) {
        str.getClass();
        this.publicAddress = str;
    }

    @NotNull
    public String toString() {
        String str = this.advertisementAddress;
        String str2 = this.deviceName;
        String str3 = this.modelId;
        String str4 = this.colourCode;
        String str5 = this.capability;
        String str6 = this.publicAddress;
        StringBuilder sbT = l.t("ScanBudsEntity(advertisementAddress=", str, ", deviceName=", str2, ", modelId=");
        wa.o(sbT, str3, ", colourCode=", str4, ", capability=");
        sbT.append(str5);
        sbT.append(", publicAddress=");
        sbT.append(str6);
        sbT.append(")");
        return sbT.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanBudsEntity(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, @NotNull String str5) {
        this(str, str2, str3, str4, String.valueOf(i), str5);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
    }
}
