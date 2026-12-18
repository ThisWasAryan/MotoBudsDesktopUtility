package com.motorola.dfulib.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.protocol.Crc32;
import defpackage.j;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/dfulib/sdk/ArrayUtil;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ArrayUtil {
    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        bArr2.getClass();
        bArr3.getClass();
        byte[] bArr5 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length];
        ArraysKt.q(bArr, bArr5, 0, 0, 0, 12);
        int length = bArr.length;
        ArraysKt.q(bArr2, bArr5, length, 0, 0, 12);
        int length2 = length + bArr2.length;
        ArraysKt.q(bArr3, bArr5, length2, 0, 0, 12);
        ArraysKt.q(bArr4, bArr5, length2 + bArr3.length, 0, 0, 12);
        return bArr5;
    }

    public static int b(byte[] bArr) {
        if (bArr.length >= 4) {
            return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
        }
        j.x("ByteArray must have at least 4 bytes from offset.");
        return 0;
    }

    public static long c(int i, byte[] bArr) {
        if (bArr == null) {
            return 0L;
        }
        if (i != bArr.length) {
            bArr = ArraysKt.r(bArr, 0, i);
        }
        long[] jArr = Crc32.a;
        long j = 4294967295L;
        for (byte b : bArr) {
            j = (j >> 8) ^ Crc32.a[(int) ((((long) b) ^ j) & 255)];
        }
        return j ^ 4294967295L;
    }

    public static byte[] d(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255)};
    }

    public static String e(byte[] bArr) {
        bArr.getClass();
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(StringsKt.F(2, UStringsKt.a(b)));
            sb.append(",");
        }
        return sb.toString();
    }
}
