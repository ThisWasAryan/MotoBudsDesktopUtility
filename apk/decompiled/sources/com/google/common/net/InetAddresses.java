package com.google.common.net;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.CharMatcher;
import defpackage.j;
import defpackage.l;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class InetAddresses {
    public static final CharMatcher a = CharMatcher.j('.');
    public static final CharMatcher b = CharMatcher.j(':');

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class TeredoInfo {
    }

    static {
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0168  */
    /* JADX WARN: Code duplicated, block: B:109:0x015e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    public static InetAddress a(String str) {
        byte[] bArrC;
        String strSubstring;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int i2 = 1;
            if (i < str.length()) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '.') {
                    if (cCharAt != ':') {
                        if (cCharAt != '%') {
                            if (Character.digit(cCharAt, 16) == -1) {
                            }
                        }
                        bArrC = null;
                        break;
                    }
                    if (z) {
                        bArrC = null;
                        break;
                    }
                    z2 = true;
                    if (bArrC == null) {
                        Locale locale = Locale.ROOT;
                        j.x(l.k("'", str, "' is not an IP string literal."));
                        return null;
                    }
                    try {
                        return InetAddress.getByAddress(bArrC);
                    } catch (UnknownHostException e) {
                        j.i(e);
                        return null;
                    }
                }
                z = true;
                i++;
            } else {
                i = -1;
            }
            if (z2) {
                if (z) {
                    int iLastIndexOf = str.lastIndexOf(58) + 1;
                    String strSubstring2 = str.substring(0, iLastIndexOf);
                    byte[] bArrC2 = c(str.substring(iLastIndexOf));
                    strSubstring = bArrC2 == null ? null : strSubstring2 + Integer.toHexString(((bArrC2[0] & 255) << 8) | (bArrC2[1] & 255)) + ":" + Integer.toHexString((bArrC2[3] & 255) | ((bArrC2[2] & 255) << 8));
                    if (strSubstring == null) {
                        bArrC = null;
                        break;
                    }
                } else {
                    strSubstring = str;
                }
                if (i != -1) {
                    strSubstring = strSubstring.substring(0, i);
                }
                int iF = b.f(strSubstring);
                if (iF >= 2 && iF <= 8) {
                    int i3 = iF + 1;
                    int i4 = 8 - i3;
                    int i5 = 0;
                    boolean z3 = false;
                    while (true) {
                        if (i5 < strSubstring.length() - 1) {
                            if (strSubstring.charAt(i5) == ':' && strSubstring.charAt(i5 + 1) == ':') {
                                if (!z3) {
                                    int i6 = i4 + 1;
                                    if (i5 == 0) {
                                        i6 = i4 + 2;
                                    }
                                    if (i5 == strSubstring.length() - 2) {
                                        i6++;
                                    }
                                    i4 = i6;
                                    z3 = true;
                                }
                            }
                            i5++;
                        } else if ((strSubstring.charAt(0) != ':' || strSubstring.charAt(1) == ':') && ((strSubstring.charAt(strSubstring.length() - 1) != ':' || strSubstring.charAt(strSubstring.length() - 2) == ':') && ((!z3 || i4 > 0) && (z3 || i3 == 8)))) {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                            try {
                                if (strSubstring.charAt(0) != ':') {
                                    i2 = 0;
                                }
                                while (i2 < strSubstring.length()) {
                                    int iIndexOf = strSubstring.indexOf(58, i2);
                                    if (iIndexOf == -1) {
                                        iIndexOf = strSubstring.length();
                                    }
                                    if (strSubstring.charAt(i2) == ':') {
                                        for (int i7 = 0; i7 < i4; i7++) {
                                            byteBufferAllocate.putShort((short) 0);
                                        }
                                    } else {
                                        int i8 = iIndexOf - i2;
                                        if (i8 <= 0 || i8 > 4) {
                                            throw new NumberFormatException();
                                        }
                                        int iDigit = 0;
                                        while (i2 < iIndexOf) {
                                            iDigit = (iDigit << 4) | Character.digit(strSubstring.charAt(i2), 16);
                                            i2++;
                                        }
                                        byteBufferAllocate.putShort((short) iDigit);
                                    }
                                    i2 = iIndexOf + 1;
                                }
                                bArrC = byteBufferAllocate.array();
                                break;
                            } catch (NumberFormatException unused) {
                                bArrC = null;
                                break;
                            }
                        }
                        bArrC = null;
                        break;
                    }
                }
                bArrC = null;
                break;
            }
            if (!z || i != -1) {
                bArrC = null;
                break;
            }
            bArrC = c(str);
            if (bArrC == null) {
                return InetAddress.getByAddress(bArrC);
            }
            Locale locale2 = Locale.ROOT;
            j.x(l.k("'", str, "' is not an IP string literal."));
            return null;
        }
    }

    public static byte b(String str, int i, int i2) {
        int i3 = i2 - i;
        if (i3 <= 0 || i3 > 3) {
            throw new NumberFormatException();
        }
        if (i3 > 1 && str.charAt(i) == '0') {
            throw new NumberFormatException();
        }
        int i4 = 0;
        while (i < i2) {
            int i5 = i4 * 10;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException();
            }
            i4 = i5 + iDigit;
            i++;
        }
        if (i4 <= 255) {
            return (byte) i4;
        }
        throw new NumberFormatException();
    }

    public static byte[] c(String str) {
        if (a.f(str) + 1 != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int iIndexOf = str.indexOf(46, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            try {
                bArr[i2] = b(str, i, iIndexOf);
                i = iIndexOf + 1;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return bArr;
    }
}
