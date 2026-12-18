package com.motorola.buds.core.database.entities;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/motorola/buds/core/database/entities/HardwareDetails;", "", "", "leftHardwareInfo", "Ljava/lang/String;", "getLeftHardwareInfo", "()Ljava/lang/String;", "setLeftHardwareInfo", "(Ljava/lang/String;)V", "rightHardwareInfo", "getRightHardwareInfo", "setRightHardwareInfo", "leftSerialNum", "c", "setLeftSerialNum", "rightSerialNum", "e", "setRightSerialNum", "modelId", "d", "setModelId", "caseSerialNum", "a", "setCaseSerialNum", "fwVersion", "b", "setFwVersion", "hwVersion", "getHwVersion", "setHwVersion", "colorId", "getColorId", "setColorId", "", "budsColour", "Ljava/lang/Integer;", "getBudsColour", "()Ljava/lang/Integer;", "setBudsColour", "(Ljava/lang/Integer;)V", "Companion", "$serializer", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class HardwareDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private Integer budsColour;

    @Nullable
    private String caseSerialNum;

    @Nullable
    private String colorId;

    @Nullable
    private String fwVersion;

    @Nullable
    private String hwVersion;

    @Nullable
    private String leftHardwareInfo;

    @Nullable
    private String leftSerialNum;

    @Nullable
    private String modelId;

    @Nullable
    private String rightHardwareInfo;

    @Nullable
    private String rightSerialNum;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/buds/core/database/entities/HardwareDetails$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/buds/core/database/entities/HardwareDetails;", "serializer", "()Lkotlinx/serialization/KSerializer;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<HardwareDetails> serializer() {
            return HardwareDetails$$serializer.a;
        }
    }

    public /* synthetic */ HardwareDetails(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num) {
        if ((i & 1) == 0) {
            this.leftHardwareInfo = null;
        } else {
            this.leftHardwareInfo = str;
        }
        if ((i & 2) == 0) {
            this.rightHardwareInfo = null;
        } else {
            this.rightHardwareInfo = str2;
        }
        if ((i & 4) == 0) {
            this.leftSerialNum = null;
        } else {
            this.leftSerialNum = str3;
        }
        if ((i & 8) == 0) {
            this.rightSerialNum = null;
        } else {
            this.rightSerialNum = str4;
        }
        if ((i & 16) == 0) {
            this.modelId = null;
        } else {
            this.modelId = str5;
        }
        if ((i & 32) == 0) {
            this.caseSerialNum = null;
        } else {
            this.caseSerialNum = str6;
        }
        if ((i & 64) == 0) {
            this.fwVersion = null;
        } else {
            this.fwVersion = str7;
        }
        if ((i & 128) == 0) {
            this.hwVersion = null;
        } else {
            this.hwVersion = str8;
        }
        if ((i & 256) == 0) {
            this.colorId = null;
        } else {
            this.colorId = str9;
        }
        if ((i & 512) == 0) {
            this.budsColour = null;
        } else {
            this.budsColour = num;
        }
    }

    public static final /* synthetic */ void g(HardwareDetails hardwareDetails, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || hardwareDetails.leftHardwareInfo != null) {
            compositeEncoder.l(serialDescriptor, 0, StringSerializer.a, hardwareDetails.leftHardwareInfo);
        }
        if (compositeEncoder.E(serialDescriptor) || hardwareDetails.rightHardwareInfo != null) {
            compositeEncoder.l(serialDescriptor, 1, StringSerializer.a, hardwareDetails.rightHardwareInfo);
        }
        if (compositeEncoder.E(serialDescriptor) || hardwareDetails.leftSerialNum != null) {
            compositeEncoder.l(serialDescriptor, 2, StringSerializer.a, hardwareDetails.leftSerialNum);
        }
        if (compositeEncoder.E(serialDescriptor) || hardwareDetails.rightSerialNum != null) {
            compositeEncoder.l(serialDescriptor, 3, StringSerializer.a, hardwareDetails.rightSerialNum);
        }
        if (compositeEncoder.E(serialDescriptor) || hardwareDetails.modelId != null) {
            compositeEncoder.l(serialDescriptor, 4, StringSerializer.a, hardwareDetails.modelId);
        }
        if (compositeEncoder.E(serialDescriptor) || hardwareDetails.caseSerialNum != null) {
            compositeEncoder.l(serialDescriptor, 5, StringSerializer.a, hardwareDetails.caseSerialNum);
        }
        if (compositeEncoder.E(serialDescriptor) || hardwareDetails.fwVersion != null) {
            compositeEncoder.l(serialDescriptor, 6, StringSerializer.a, hardwareDetails.fwVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || hardwareDetails.hwVersion != null) {
            compositeEncoder.l(serialDescriptor, 7, StringSerializer.a, hardwareDetails.hwVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || hardwareDetails.colorId != null) {
            compositeEncoder.l(serialDescriptor, 8, StringSerializer.a, hardwareDetails.colorId);
        }
        if (!compositeEncoder.E(serialDescriptor) && hardwareDetails.budsColour == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 9, IntSerializer.a, hardwareDetails.budsColour);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCaseSerialNum() {
        return this.caseSerialNum;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFwVersion() {
        return this.fwVersion;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLeftSerialNum() {
        return this.leftSerialNum;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getRightSerialNum() {
        return this.rightSerialNum;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HardwareDetails)) {
            return false;
        }
        HardwareDetails hardwareDetails = (HardwareDetails) obj;
        return Intrinsics.a(this.leftHardwareInfo, hardwareDetails.leftHardwareInfo) && Intrinsics.a(this.rightHardwareInfo, hardwareDetails.rightHardwareInfo) && Intrinsics.a(this.leftSerialNum, hardwareDetails.leftSerialNum) && Intrinsics.a(this.rightSerialNum, hardwareDetails.rightSerialNum) && Intrinsics.a(this.modelId, hardwareDetails.modelId) && Intrinsics.a(this.caseSerialNum, hardwareDetails.caseSerialNum) && Intrinsics.a(this.fwVersion, hardwareDetails.fwVersion) && Intrinsics.a(this.hwVersion, hardwareDetails.hwVersion) && Intrinsics.a(this.colorId, hardwareDetails.colorId) && Intrinsics.a(this.budsColour, hardwareDetails.budsColour);
    }

    public final boolean f() {
        String str = this.modelId;
        if (str != null && !StringsKt.B(str)) {
            return false;
        }
        String str2 = this.leftSerialNum;
        if (str2 != null && !StringsKt.B(str2)) {
            return false;
        }
        String str3 = this.rightSerialNum;
        if (str3 != null && !StringsKt.B(str3)) {
            return false;
        }
        String str4 = this.caseSerialNum;
        if (str4 != null && !StringsKt.B(str4)) {
            return false;
        }
        String str5 = this.fwVersion;
        if (str5 != null && !StringsKt.B(str5)) {
            return false;
        }
        String str6 = this.hwVersion;
        return str6 == null || StringsKt.B(str6);
    }

    public final int hashCode() {
        String str = this.leftHardwareInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rightHardwareInfo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.leftSerialNum;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rightSerialNum;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.modelId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.caseSerialNum;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.fwVersion;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.hwVersion;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.colorId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.budsColour;
        return iHashCode9 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        String str = this.leftHardwareInfo;
        String str2 = this.rightHardwareInfo;
        String str3 = this.leftSerialNum;
        String str4 = this.rightSerialNum;
        String str5 = this.modelId;
        String str6 = this.caseSerialNum;
        String str7 = this.fwVersion;
        String str8 = this.hwVersion;
        String str9 = this.colorId;
        Integer num = this.budsColour;
        StringBuilder sbT = l.t("HardwareDetails(leftHardwareInfo=", str, ", rightHardwareInfo=", str2, ", leftSerialNum=");
        wa.o(sbT, str3, ", rightSerialNum=", str4, ", modelId=");
        wa.o(sbT, str5, ", caseSerialNum=", str6, ", fwVersion=");
        wa.o(sbT, str7, ", hwVersion=", str8, ", colorId=");
        sbT.append(str9);
        sbT.append(", budsColour=");
        sbT.append(num);
        sbT.append(")");
        return sbT.toString();
    }

    public HardwareDetails(String str, String str2, String str3, String str4, String str5, Integer num) {
        this.leftHardwareInfo = null;
        this.rightHardwareInfo = null;
        this.leftSerialNum = str2;
        this.rightSerialNum = str3;
        this.modelId = str;
        this.caseSerialNum = str4;
        this.fwVersion = str5;
        this.hwVersion = null;
        this.colorId = null;
        this.budsColour = num;
    }
}
