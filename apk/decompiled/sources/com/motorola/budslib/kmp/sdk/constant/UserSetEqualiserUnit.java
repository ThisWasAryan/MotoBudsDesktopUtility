package com.motorola.budslib.kmp.sdk.constant;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.l;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/UserSetEqualiserUnit;", "", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class UserSetEqualiserUnit {
    public final int a;
    public final float b;
    public final float c;
    public final int d;
    public final ArrayList e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/UserSetEqualiserUnit$Companion;", "", "", "MAX_SUPPORT_BAND", "I", "VIOLIN_MAX_SUPPORT_BAND", "USER_SET_NUM", "", "LEFT_GAIN", "F", "RIGHT_GAIN", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public UserSetEqualiserUnit(int i, float f, float f2, int i2, ArrayList arrayList) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = i2;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserSetEqualiserUnit)) {
            return false;
        }
        UserSetEqualiserUnit userSetEqualiserUnit = (UserSetEqualiserUnit) obj;
        return this.a == userSetEqualiserUnit.a && Float.compare(this.b, userSetEqualiserUnit.b) == 0 && Float.compare(this.c, userSetEqualiserUnit.c) == 0 && this.d == userSetEqualiserUnit.d && this.e.equals(userSetEqualiserUnit.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + l.a(this.d, e3.b(this.c, e3.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "UserSetEqualiserUnit(setNum=" + this.a + ", leftGain=" + this.b + ", rightGain=" + this.c + ", numOfBands=" + this.d + ", equaliserBandUnitList=" + this.e + ")";
    }
}
