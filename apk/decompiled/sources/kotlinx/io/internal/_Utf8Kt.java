package kotlinx.io.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class _Utf8Kt {
    /* JADX WARN: Code duplicated, block: B:22:0x0044 A[PHI: r6
  0x0044: PHI (r6v32 int) = (r6v4 int), (r6v18 int), (r6v18 int), (r6v20 int), (r6v28 int), (r6v28 int), (r6v33 int), (r6v39 int) binds: [B:91:0x014f, B:61:0x00d0, B:63:0x00d6, B:55:0x00bd, B:38:0x007d, B:40:0x0083, B:30:0x0060, B:21:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x005e A[PHI: r6
  0x005e: PHI (r6v29 int) = (r6v5 int), (r6v18 int), (r6v18 int), (r6v21 int), (r6v28 int), (r6v37 int), (r6v38 int) binds: [B:90:0x0149, B:65:0x00da, B:67:0x00e0, B:54:0x00b8, B:40:0x0083, B:28:0x0058, B:27:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    public static final String a(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = i;
        if (i6 < 0 || i2 > bArr.length || i6 > i2) {
            StringBuilder sb = new StringBuilder("size=");
            wa.n(sb, bArr.length, " beginIndex=", i6, " endIndex=");
            h9.f(i2, sb);
            return null;
        }
        char[] cArr = new char[i2 - i6];
        int i7 = 0;
        while (i6 < i2) {
            byte b = bArr[i6];
            if (b >= 0) {
                int i8 = i7 + 1;
                cArr[i7] = (char) b;
                i6++;
                while (i6 < i2) {
                    byte b2 = bArr[i6];
                    if (b2 < 0) {
                        break;
                    }
                    i6++;
                    cArr[i8] = (char) b2;
                    i8++;
                }
                i7 = i8;
            } else {
                if ((b >> 5) == -2) {
                    int i9 = i6 + 1;
                    if (i2 <= i9) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                    } else {
                        byte b3 = bArr[i9];
                        if ((b3 & 192) == 128) {
                            int i10 = (b << 6) ^ (b3 ^ 3968);
                            if (i10 < 128) {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                            } else {
                                cArr[i7] = (char) i10;
                                i3 = i7 + 1;
                            }
                            i5 = 2;
                            i6 += i5;
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                        }
                    }
                    i5 = 1;
                    i6 += i5;
                } else if ((b >> 4) == -2) {
                    int i11 = i6 + 2;
                    if (i2 <= i11) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                        int i12 = i6 + 1;
                        if (i2 <= i12 || (bArr[i12] & 192) != 128) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                    } else {
                        byte b4 = bArr[i6 + 1];
                        if ((b4 & 192) == 128) {
                            byte b5 = bArr[i11];
                            if ((b5 & 192) == 128) {
                                int i13 = (b << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                                if (i13 < 2048) {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                } else if (55296 > i13 || i13 >= 57344) {
                                    cArr[i7] = (char) i13;
                                    i3 = i7 + 1;
                                } else {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                }
                                i5 = 3;
                            } else {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                i5 = 2;
                            }
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                            i5 = 1;
                        }
                    }
                    i6 += i5;
                } else if ((b >> 3) == -2) {
                    int i14 = i6 + 3;
                    if (i2 <= i14) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                        int i15 = i6 + 1;
                        if (i2 <= i15 || (bArr[i15] & 192) != 128) {
                            i5 = 1;
                        } else {
                            int i16 = i6 + 2;
                            if (i2 <= i16 || (bArr[i16] & 192) != 128) {
                                i5 = 2;
                            } else {
                                i5 = 3;
                            }
                        }
                    } else {
                        byte b6 = bArr[i6 + 1];
                        if ((b6 & 192) == 128) {
                            byte b7 = bArr[i6 + 2];
                            if ((b7 & 192) == 128) {
                                byte b8 = bArr[i14];
                                if ((b8 & 192) == 128) {
                                    int i17 = (b << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                    if (i17 > 1114111) {
                                        i3 = i7 + 1;
                                        cArr[i7] = 65533;
                                    } else if ((55296 > i17 || i17 >= 57344) && i17 >= 65536) {
                                        if (i17 != 65533) {
                                            cArr[i7] = (char) ((i17 >>> 10) + 55232);
                                            i4 = i7 + 2;
                                            cArr[i7 + 1] = (char) ((i17 & 1023) + 56320);
                                        } else {
                                            cArr[i7] = 65533;
                                            i4 = i7 + 1;
                                        }
                                        i3 = i4;
                                    } else {
                                        i3 = i7 + 1;
                                        cArr[i7] = 65533;
                                    }
                                    i5 = 4;
                                } else {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                    i5 = 3;
                                }
                            } else {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                i5 = 2;
                            }
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                            i5 = 1;
                        }
                    }
                    i6 += i5;
                } else {
                    i3 = i7 + 1;
                    cArr[i7] = 65533;
                    i6++;
                }
                i7 = i3;
            }
        }
        return StringsKt.l(cArr, 0, i7);
    }
}
