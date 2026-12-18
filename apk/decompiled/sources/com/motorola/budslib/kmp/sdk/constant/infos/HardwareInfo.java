package com.motorola.budslib.kmp.sdk.constant.infos;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/HardwareInfo;", "Lcom/motorola/budslib/kmp/sdk/constant/infos/BudsInfo;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class HardwareInfo extends BudsInfo {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/HardwareInfo$Companion;", "", "", "INDEX_MODEL_ID", "I", "INDEX_LEFT_SERIAL_NUM", "INDEX_RIGHT_SERIAL_NUM", "INDEX_CASE_SERIAL_NUM", "INDEX_FIRMWARE_VERSION", "INDEX_HARDWARE_VERSION", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public /* synthetic */ HardwareInfo(String str, int i, String str2) {
        this((i & 1) != 0 ? "" : str, "", "", "", (i & 16) != 0 ? "" : str2, "");
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final int a() {
        return 1;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void b(BudsInfo budsInfo) {
        budsInfo.getClass();
        if (!(budsInfo instanceof HardwareInfo)) {
            super.b(budsInfo);
            return;
        }
        HardwareInfo hardwareInfo = (HardwareInfo) budsInfo;
        this.a = hardwareInfo.a;
        this.b = hardwareInfo.b;
        this.c = hardwareInfo.c;
        this.d = hardwareInfo.d;
        this.e = hardwareInfo.e;
        this.f = hardwareInfo.f;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void c(Object obj) {
        obj.getClass();
        String[] strArr = obj instanceof String[] ? (String[]) obj : null;
        if (strArr != null && strArr.length >= 6) {
            this.a = strArr[0];
            this.b = strArr[1];
            this.c = strArr[2];
            this.d = strArr[3];
            this.e = strArr[4];
            this.f = strArr[5];
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final Object d() {
        return new String[]{this.a, this.b, this.c, this.d, this.e, this.f};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HardwareInfo)) {
            return false;
        }
        HardwareInfo hardwareInfo = (HardwareInfo) obj;
        return Intrinsics.a(this.a, hardwareInfo.a) && Intrinsics.a(this.b, hardwareInfo.b) && Intrinsics.a(this.c, hardwareInfo.c) && Intrinsics.a(this.d, hardwareInfo.d) && Intrinsics.a(this.e, hardwareInfo.e) && Intrinsics.a(this.f, hardwareInfo.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + l.e(this.e, l.e(this.d, l.e(this.c, l.e(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        String str5 = this.e;
        String str6 = this.f;
        StringBuilder sbT = l.t("HardwareInfo(modelId=", str, ", leftSerialNum=", str2, ", rightSerialNum=");
        wa.o(sbT, str3, ", caseSerialNum=", str4, ", fmVersion=");
        sbT.append(str5);
        sbT.append(", hwVersion=");
        sbT.append(str6);
        sbT.append(")");
        return sbT.toString();
    }

    public HardwareInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
    }
}
