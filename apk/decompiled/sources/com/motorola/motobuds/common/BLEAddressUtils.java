package com.motorola.motobuds.common;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class BLEAddressUtils {
    public static String a(String str) {
        if (str == null || str.length() < 2) {
            return str;
        }
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        if (bytes.length < 2) {
            return str;
        }
        byte b = (byte) (bytes[0] & 255);
        byte b2 = (byte) ((bytes[1] & 255) + 1);
        if (b > 255 || b2 > 255) {
            b = (byte) (b % 256);
            b2 = (byte) (b2 % 256);
        }
        byte[] bArr = new byte[bytes.length];
        bArr[0] = b;
        bArr[1] = b2;
        System.arraycopy(bytes, 2, bArr, 2, bytes.length - 2);
        return new String(bArr, charset);
    }
}
