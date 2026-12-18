package com.motorola.budslib.kmp.sdk.constant.infos;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/AccountKeyInfo;", "Lcom/motorola/budslib/kmp/sdk/constant/infos/BudsInfo;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AccountKeyInfo extends BudsInfo {
    public byte[] a;

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final int a() {
        return 10;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void b(BudsInfo budsInfo) {
        budsInfo.getClass();
        if (budsInfo instanceof AccountKeyInfo) {
            this.a = ((AccountKeyInfo) budsInfo).a;
        } else {
            super.b(budsInfo);
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void c(Object obj) {
        obj.getClass();
        this.a = obj instanceof byte[] ? (byte[]) obj : null;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final Object d() {
        byte[] bArr = this.a;
        return bArr == null ? new byte[0] : bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountKeyInfo)) {
            return false;
        }
        byte[] bArr = this.a;
        if (bArr != null) {
            byte[] bArr2 = ((AccountKeyInfo) obj).a;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (((AccountKeyInfo) obj).a != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        byte[] bArr = this.a;
        if (bArr != null) {
            return Arrays.hashCode(bArr);
        }
        return 0;
    }

    public final String toString() {
        return l.k("AccountKeyInfo(hashedAccountKey=", Arrays.toString(this.a), ")");
    }
}
