package com.motorola.budslib.kmp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Arrays;
import kotlin.Metadata;
import okio.Base64;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/BudsSecurity;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsSecurity {
    public static AndroidCryptoKit a;

    public static byte[] a(String str) {
        int i;
        char cCharAt;
        ByteString byteString = ByteString.i;
        str.getClass();
        byte[] bArr = Base64.a;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArrCopyOf = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i3 >= length) {
                int i7 = i4 % 4;
                if (i7 != 1) {
                    if (i7 == 2) {
                        bArrCopyOf[i6] = (byte) ((i5 << 12) >> 16);
                        i6++;
                    } else if (i7 == 3) {
                        int i8 = i5 << 6;
                        int i9 = i6 + 1;
                        bArrCopyOf[i6] = (byte) (i8 >> 16);
                        i6 += 2;
                        bArrCopyOf[i9] = (byte) (i8 >> 8);
                    }
                    if (i6 == i2) {
                        break;
                    }
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                    break;
                }
            } else {
                char cCharAt2 = str.charAt(i3);
                if ('A' <= cCharAt2 && cCharAt2 < '[') {
                    i = cCharAt2 - 'A';
                } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                    i = cCharAt2 - 'G';
                } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                    i = cCharAt2 + 4;
                } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                    i = 62;
                } else {
                    if (cCharAt2 == '/' || cCharAt2 == '_') {
                        i = 63;
                    } else if (cCharAt2 == '\n' || cCharAt2 == '\r' || cCharAt2 == ' ' || cCharAt2 == '\t') {
                    }
                    i3++;
                }
                i5 = (i5 << 6) | i;
                i4++;
                if (i4 % 4 == 0) {
                    bArrCopyOf[i6] = (byte) (i5 >> 16);
                    int i10 = i6 + 2;
                    bArrCopyOf[i6 + 1] = (byte) (i5 >> 8);
                    i6 += 3;
                    bArrCopyOf[i10] = (byte) i5;
                }
                i3++;
            }
            bArrCopyOf = null;
            break;
        }
        ByteString byteString2 = bArrCopyOf != null ? new ByteString(bArrCopyOf) : null;
        return byteString2 != null ? byteString2.t() : new byte[0];
    }
}
