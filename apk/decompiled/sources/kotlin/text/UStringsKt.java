package kotlin.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@JvmName
public final class UStringsKt {
    public static final String a(byte b) {
        CharsKt.b(16);
        String string = Integer.toString(b & 255, 16);
        string.getClass();
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public static final byte b(String str) {
        UByte uByte;
        str.getClass();
        UInt uIntD = d(str);
        if (uIntD != null) {
            int i = uIntD.f;
            if (Integer.compareUnsigned(i, 255) > 0) {
                uByte = null;
            } else {
                uByte = new UByte((byte) i);
            }
        } else {
            uByte = null;
        }
        if (uByte != null) {
            return uByte.f;
        }
        StringsKt__StringNumberConversionsKt.b(str);
        throw null;
    }

    public static final int c(String str) {
        str.getClass();
        UInt uIntD = d(str);
        if (uIntD != null) {
            return uIntD.f;
        }
        StringsKt__StringNumberConversionsKt.b(str);
        throw null;
    }

    public static final UInt d(String str) {
        int i;
        str.getClass();
        CharsKt.b(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.b(cCharAt, 48) < 0) {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i3 = i2 * 10;
            int i4 = iDigit + i3;
            if (Integer.compareUnsigned(i4, i3) < 0) {
                return null;
            }
            i++;
            i2 = i4;
        }
        return new UInt(i2);
    }

    public static final long e(String str) {
        str.getClass();
        ULong uLongF = f(str);
        if (uLongF != null) {
            return uLongF.f;
        }
        StringsKt__StringNumberConversionsKt.b(str);
        throw null;
    }

    public static final ULong f(String str) {
        str.getClass();
        CharsKt.b(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.b(cCharAt, 48) < 0) {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, 10L);
                if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j2 = j * 10;
            long j3 = (((long) iDigit) & 4294967295L) + j2;
            if (Long.compareUnsigned(j3, j2) < 0) {
                return null;
            }
            i++;
            j = j3;
        }
        return new ULong(j);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public static final short g(String str) {
        UShort uShort;
        str.getClass();
        UInt uIntD = d(str);
        if (uIntD != null) {
            int i = uIntD.f;
            if (Integer.compareUnsigned(i, 65535) > 0) {
                uShort = null;
            } else {
                uShort = new UShort((short) i);
            }
        } else {
            uShort = null;
        }
        if (uShort != null) {
            return uShort.f;
        }
        StringsKt__StringNumberConversionsKt.b(str);
        throw null;
    }
}
