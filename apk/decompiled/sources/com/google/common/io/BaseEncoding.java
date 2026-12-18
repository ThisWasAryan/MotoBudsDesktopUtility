package com.google.common.io;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.math.IntMath;
import defpackage.j;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class BaseEncoding {
    public static final BaseEncoding a;

    /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends ByteSink {
    }

    /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 extends ByteSource {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Alphabet {
        public final String a;
        public final char[] b;
        public final int c;
        public final int d;
        public final int e;
        public final byte[] f;

        public Alphabet(String str, char[] cArr) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            int i = 0;
            while (true) {
                if (i >= cArr.length) {
                    this.a = str;
                    this.b = cArr;
                    try {
                        int length = cArr.length;
                        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
                        int iB = IntMath.b(length);
                        this.c = iB;
                        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iB);
                        int i2 = 1 << (3 - iNumberOfTrailingZeros);
                        this.d = i2;
                        this.e = iB >> iNumberOfTrailingZeros;
                        this.f = bArr;
                        boolean[] zArr = new boolean[i2];
                        for (int i3 = 0; i3 < this.e; i3++) {
                            int i4 = this.c;
                            RoundingMode roundingMode2 = RoundingMode.CEILING;
                            zArr[IntMath.a(i3 * 8, i4)] = true;
                        }
                        return;
                    } catch (ArithmeticException e) {
                        throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
                    }
                }
                char c = cArr[i];
                if (!(c < 128)) {
                    j.x(Strings.b("Non-ASCII character: %s", Character.valueOf(c)));
                    throw null;
                }
                if (!(bArr[c] == -1)) {
                    j.x(Strings.b("Duplicate character: %s", Character.valueOf(c)));
                    throw null;
                }
                bArr[c] = (byte) i;
                i++;
            }
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Alphabet) && Arrays.equals(this.b, ((Alphabet) obj).b);
        }

        public final int hashCode() {
            return Arrays.hashCode(this.b) + 1237;
        }

        public final String toString() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Base16Encoding extends StandardBaseEncoding {
        public final char[] d;

        public Base16Encoding() {
            Alphabet alphabet = new Alphabet("base16()", "0123456789ABCDEF".toCharArray());
            super(alphabet, (Character) null);
            this.d = new char[512];
            char[] cArr = alphabet.b;
            Preconditions.d(cArr.length == 16);
            for (int i = 0; i < 256; i++) {
                char[] cArr2 = this.d;
                cArr2[i] = cArr[i >>> 4];
                cArr2[i | 256] = cArr[i & 15];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Base64Encoding extends StandardBaseEncoding {
        public Base64Encoding(String str, String str2) {
            Alphabet alphabet = new Alphabet(str, str2.toCharArray());
            super(alphabet, (Character) '=');
            Preconditions.d(alphabet.b.length == 64);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class DecodingException extends IOException {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SeparatedBaseEncoding extends BaseEncoding {
        public final String toString() {
            return "null.withSeparator(\"null\", 0)";
        }
    }

    static {
        new Base64Encoding("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new Base64Encoding("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new StandardBaseEncoding("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new StandardBaseEncoding("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        a = new Base16Encoding();
    }

    /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.io.Reader
        public final int read() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass4 implements Appendable {
        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence, int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.lang.Appendable
        public final Appendable append(char c) {
            throw null;
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass5 extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
            throw null;
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.io.Writer
        public final void write(int i) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class StandardBaseEncoding extends BaseEncoding {
        public final Alphabet b;
        public final Character c;

        /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$StandardBaseEncoding$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends OutputStream {
            public int f;

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                if (this.f <= 0) {
                    throw null;
                }
                throw null;
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public final void flush() {
                throw null;
            }

            @Override // java.io.OutputStream
            public final void write(int i) {
                this.f += 8;
                throw null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0017  */
        public StandardBaseEncoding(Alphabet alphabet, Character ch) {
            boolean z;
            this.b = alphabet;
            if (ch != null) {
                char cCharValue = ch.charValue();
                byte[] bArr = alphabet.f;
                if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            Preconditions.e(z, "Padding character %s was already in alphabet", ch);
            this.c = ch;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof StandardBaseEncoding) {
                StandardBaseEncoding standardBaseEncoding = (StandardBaseEncoding) obj;
                if (this.b.equals(standardBaseEncoding.b) && Objects.equals(this.c, standardBaseEncoding.c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hashCode(this.c) ^ this.b.hashCode();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BaseEncoding.");
            Alphabet alphabet = this.b;
            sb.append(alphabet);
            if (8 % alphabet.c != 0) {
                Character ch = this.c;
                if (ch == null) {
                    sb.append(".omitPadding()");
                } else {
                    sb.append(".withPadChar('");
                    sb.append(ch);
                    sb.append("')");
                }
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$StandardBaseEncoding$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass2 extends InputStream {
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                throw null;
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) {
                int i3 = i2 + i;
                Preconditions.j(i, i3, bArr.length);
                if (i >= i3) {
                    return 0;
                }
                throw null;
            }

            @Override // java.io.InputStream
            public final int read() {
                throw null;
            }
        }

        public StandardBaseEncoding(String str, String str2) {
            this(new Alphabet(str, str2.toCharArray()), (Character) '=');
        }
    }
}
