package com.moto.smartconnect.iot.provider;

import android.net.Uri;
import android.text.TextUtils;
import defpackage.yb;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class IotProviderUtils {
    public static String a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !str2.contains(".")) {
            return new Uri.Builder().scheme("android.resource").authority(str).appendPath("drawable").appendEncodedPath(str2).build().toString();
        }
        yb.g();
        return null;
    }
}
