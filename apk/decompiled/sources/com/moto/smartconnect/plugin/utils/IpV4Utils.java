package com.moto.smartconnect.plugin.utils;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class IpV4Utils {
    public static final int[] a = {a("1.0.0.1"), a("126.255.255.254")};
    public static final int[] b = {a("128.0.0.1"), a("191.255.255.254")};
    public static final int[] c = {a("192.168.0.0"), a("192.168.255.255")};
    public static final int d = a("255.0.0.0");
    public static final int e = a("255.255.0.0");
    public static final int f = a("255.255.255.0");

    public static int a(String str) {
        byte[] bArr;
        try {
            String[] strArrSplit = str.split("\\.");
            int length = strArrSplit.length;
            bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) (Integer.parseInt(strArrSplit[i]) & 255);
            }
        } catch (Exception unused) {
            bArr = new byte[4];
        }
        return (bArr[3] & 255) | ((bArr[2] << 8) & 65280) | ((bArr[1] << 16) & 16711680) | ((bArr[0] << 24) & (-16777216));
    }
}
