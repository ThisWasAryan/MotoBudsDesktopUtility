package com.motorola.otalib.cdsservice;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/cdsservice/CdsEndpoints;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CdsEndpoints {
    public static String a(String str) {
        String string;
        String strG0;
        String strM = "";
        if (str != null && (string = StringsKt.f0(str).toString()) != null && (strG0 = StringsKt.g0(string, '\"')) != null) {
            strM = StringsKt.M(strG0, "%22", "");
        }
        return strM.length() == 0 ? "8021f6b7a94a7a80f567528edad8da1cc589bc52" : strM;
    }
}
