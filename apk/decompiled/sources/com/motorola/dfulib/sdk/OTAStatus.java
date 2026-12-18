package com.motorola.dfulib.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/dfulib/sdk/OTAStatus;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class OTAStatus {
    public static final OTAStatus f;
    public static final OTAStatus g;
    public static final OTAStatus h;
    public static final OTAStatus i;
    public static final OTAStatus j;
    public static final OTAStatus k;
    public static final OTAStatus l;
    public static final OTAStatus m;
    public static final OTAStatus n;
    public static final OTAStatus o;
    public static final /* synthetic */ OTAStatus[] p;
    public static final /* synthetic */ EnumEntries q;

    static {
        OTAStatus oTAStatus = new OTAStatus("STATUS_UNKNOWN", 0);
        f = oTAStatus;
        OTAStatus oTAStatus2 = new OTAStatus("STATUS_STARTED", 1);
        g = oTAStatus2;
        OTAStatus oTAStatus3 = new OTAStatus("STATUS_UPDATING", 2);
        h = oTAStatus3;
        OTAStatus oTAStatus4 = new OTAStatus("STATUS_PAUSED", 3);
        i = oTAStatus4;
        OTAStatus oTAStatus5 = new OTAStatus("STATUS_CANCELED", 4);
        j = oTAStatus5;
        OTAStatus oTAStatus6 = new OTAStatus("STATUS_VERIFYING", 5);
        k = oTAStatus6;
        OTAStatus oTAStatus7 = new OTAStatus("STATUS_VERIFIED", 6);
        l = oTAStatus7;
        OTAStatus oTAStatus8 = new OTAStatus("STATUS_FAILED", 7);
        m = oTAStatus8;
        OTAStatus oTAStatus9 = new OTAStatus("STATUS_SUCCEED", 8);
        n = oTAStatus9;
        OTAStatus oTAStatus10 = new OTAStatus("STATUS_REBOOT", 9);
        OTAStatus oTAStatus11 = new OTAStatus("STATUS_STOPPED", 10);
        o = oTAStatus11;
        OTAStatus[] oTAStatusArr = {oTAStatus, oTAStatus2, oTAStatus3, oTAStatus4, oTAStatus5, oTAStatus6, oTAStatus7, oTAStatus8, oTAStatus9, oTAStatus10, oTAStatus11};
        p = oTAStatusArr;
        q = EnumEntriesKt.a(oTAStatusArr);
    }

    public static OTAStatus valueOf(String str) {
        return (OTAStatus) Enum.valueOf(OTAStatus.class, str);
    }

    public static OTAStatus[] values() {
        return (OTAStatus[]) p.clone();
    }
}
