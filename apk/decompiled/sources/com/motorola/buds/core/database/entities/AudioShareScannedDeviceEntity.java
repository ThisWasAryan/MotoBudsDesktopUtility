package com.motorola.buds.core.database.entities;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import defpackage.l;
import defpackage.wa;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Entity
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010!\u001a\u00020\"H\u0096\u0080\u0004J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003Ju\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Lcom/motorola/buds/core/database/entities/AudioShareScannedDeviceEntity;", "", "macAddress", "", "name", "modelId", "colorId", "lastSeen", "", "broadcastId", "isEncrypted", "", "sourceAddress", "broadcastName", "broadcastCode", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;[B)V", "getMacAddress", "()Ljava/lang/String;", "getName", "getModelId", "getColorId", "getLastSeen", "()J", "getBroadcastId", "()Z", "getSourceAddress", "getBroadcastName", "getBroadcastCode", "()[B", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "toString", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AudioShareScannedDeviceEntity {

    @ColumnInfo
    @Nullable
    private final byte[] broadcastCode;

    @ColumnInfo
    @Nullable
    private final String broadcastId;

    @ColumnInfo
    @Nullable
    private final String broadcastName;

    @ColumnInfo
    @NotNull
    private final String colorId;

    @ColumnInfo
    private final boolean isEncrypted;

    @ColumnInfo
    private final long lastSeen;

    @PrimaryKey
    @ColumnInfo
    @NotNull
    private final String macAddress;

    @ColumnInfo
    @NotNull
    private final String modelId;

    @ColumnInfo
    @NotNull
    private final String name;

    @ColumnInfo
    @Nullable
    private final String sourceAddress;

    public AudioShareScannedDeviceEntity(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @Nullable String str5, boolean z, @Nullable String str6, @Nullable String str7, @Nullable byte[] bArr) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.macAddress = str;
        this.name = str2;
        this.modelId = str3;
        this.colorId = str4;
        this.lastSeen = j;
        this.broadcastId = str5;
        this.isEncrypted = z;
        this.sourceAddress = str6;
        this.broadcastName = str7;
        this.broadcastCode = bArr;
    }

    public static /* synthetic */ AudioShareScannedDeviceEntity copy$default(AudioShareScannedDeviceEntity audioShareScannedDeviceEntity, String str, String str2, String str3, String str4, long j, String str5, boolean z, String str6, String str7, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = audioShareScannedDeviceEntity.macAddress;
        }
        if ((i & 2) != 0) {
            str2 = audioShareScannedDeviceEntity.name;
        }
        if ((i & 4) != 0) {
            str3 = audioShareScannedDeviceEntity.modelId;
        }
        if ((i & 8) != 0) {
            str4 = audioShareScannedDeviceEntity.colorId;
        }
        if ((i & 16) != 0) {
            j = audioShareScannedDeviceEntity.lastSeen;
        }
        if ((i & 32) != 0) {
            str5 = audioShareScannedDeviceEntity.broadcastId;
        }
        if ((i & 64) != 0) {
            z = audioShareScannedDeviceEntity.isEncrypted;
        }
        if ((i & 128) != 0) {
            str6 = audioShareScannedDeviceEntity.sourceAddress;
        }
        if ((i & 256) != 0) {
            str7 = audioShareScannedDeviceEntity.broadcastName;
        }
        if ((i & 512) != 0) {
            bArr = audioShareScannedDeviceEntity.broadcastCode;
        }
        byte[] bArr2 = bArr;
        String str8 = str6;
        String str9 = str5;
        long j2 = j;
        String str10 = str3;
        String str11 = str4;
        return audioShareScannedDeviceEntity.copy(str, str2, str10, str11, j2, str9, z, str8, str7, bArr2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMacAddress() {
        return this.macAddress;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final byte[] getBroadcastCode() {
        return this.broadcastCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getColorId() {
        return this.colorId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getLastSeen() {
        return this.lastSeen;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBroadcastId() {
        return this.broadcastId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsEncrypted() {
        return this.isEncrypted;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSourceAddress() {
        return this.sourceAddress;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBroadcastName() {
        return this.broadcastName;
    }

    @NotNull
    public final AudioShareScannedDeviceEntity copy(@NotNull String macAddress, @NotNull String name, @NotNull String modelId, @NotNull String colorId, long lastSeen, @Nullable String broadcastId, boolean isEncrypted, @Nullable String sourceAddress, @Nullable String broadcastName, @Nullable byte[] broadcastCode) {
        macAddress.getClass();
        name.getClass();
        modelId.getClass();
        colorId.getClass();
        return new AudioShareScannedDeviceEntity(macAddress, name, modelId, colorId, lastSeen, broadcastId, isEncrypted, sourceAddress, broadcastName, broadcastCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || AudioShareScannedDeviceEntity.class != other.getClass()) {
            return false;
        }
        AudioShareScannedDeviceEntity audioShareScannedDeviceEntity = (AudioShareScannedDeviceEntity) other;
        if (!Intrinsics.a(this.macAddress, audioShareScannedDeviceEntity.macAddress) || !Intrinsics.a(this.name, audioShareScannedDeviceEntity.name) || !Intrinsics.a(this.modelId, audioShareScannedDeviceEntity.modelId) || !Intrinsics.a(this.colorId, audioShareScannedDeviceEntity.colorId) || this.lastSeen != audioShareScannedDeviceEntity.lastSeen || !Intrinsics.a(this.broadcastId, audioShareScannedDeviceEntity.broadcastId) || this.isEncrypted != audioShareScannedDeviceEntity.isEncrypted || !Intrinsics.a(this.sourceAddress, audioShareScannedDeviceEntity.sourceAddress) || !Intrinsics.a(this.broadcastName, audioShareScannedDeviceEntity.broadcastName)) {
            return false;
        }
        byte[] bArr = this.broadcastCode;
        byte[] bArr2 = audioShareScannedDeviceEntity.broadcastCode;
        if (bArr != null) {
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (bArr2 != null) {
            return false;
        }
        return true;
    }

    @Nullable
    public final byte[] getBroadcastCode() {
        return this.broadcastCode;
    }

    @Nullable
    public final String getBroadcastId() {
        return this.broadcastId;
    }

    @Nullable
    public final String getBroadcastName() {
        return this.broadcastName;
    }

    @NotNull
    public final String getColorId() {
        return this.colorId;
    }

    public final long getLastSeen() {
        return this.lastSeen;
    }

    @NotNull
    public final String getMacAddress() {
        return this.macAddress;
    }

    @NotNull
    public final String getModelId() {
        return this.modelId;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSourceAddress() {
        return this.sourceAddress;
    }

    public int hashCode() {
        int iB = l.b(l.e(this.colorId, l.e(this.modelId, l.e(this.name, this.macAddress.hashCode() * 31, 31), 31), 31), 31, this.lastSeen);
        String str = this.broadcastId;
        int iC = l.c((iB + (str != null ? str.hashCode() : 0)) * 31, 31, this.isEncrypted);
        String str2 = this.sourceAddress;
        int iHashCode = (iC + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.broadcastName;
        int iHashCode2 = (iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31;
        byte[] bArr = this.broadcastCode;
        return iHashCode2 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final boolean isEncrypted() {
        return this.isEncrypted;
    }

    @NotNull
    public String toString() {
        String str = this.macAddress;
        String str2 = this.name;
        String str3 = this.modelId;
        String str4 = this.colorId;
        long j = this.lastSeen;
        String str5 = this.broadcastId;
        boolean z = this.isEncrypted;
        String str6 = this.sourceAddress;
        String str7 = this.broadcastName;
        String string = Arrays.toString(this.broadcastCode);
        StringBuilder sbT = l.t("AudioShareScannedDeviceEntity(macAddress=", str, ", name=", str2, ", modelId=");
        wa.o(sbT, str3, ", colorId=", str4, ", lastSeen=");
        sbT.append(j);
        sbT.append(", broadcastId=");
        sbT.append(str5);
        sbT.append(", isEncrypted=");
        sbT.append(z);
        sbT.append(", sourceAddress=");
        sbT.append(str6);
        wa.o(sbT, ", broadcastName=", str7, ", broadcastCode=", string);
        sbT.append(")");
        return sbT.toString();
    }
}
