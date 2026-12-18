package com.airbnb.lottie.parser.moshi;

import defpackage.j;
import defpackage.l;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.ByteString;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class JsonReader implements Closeable {
    public static final String[] j = new String[128];
    public int f;
    public int[] g;
    public String[] h;
    public int[] i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Options {
        public final String[] a;
        public final okio.Options b;

        public Options(String[] strArr, okio.Options options) {
            this.a = strArr;
            this.b = options;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x006b, TryCatch #0 {IOException -> 0x006b, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x005b), top: B:30:0x0000 }] */
        public static Options a(String... strArr) {
            String str;
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i = 0; i < strArr.length; i++) {
                    String str2 = strArr[i];
                    String[] strArr2 = JsonReader.j;
                    buffer.l0(34);
                    int length = str2.length();
                    int i2 = 0;
                    for (int i3 = 0; i3 < length; i3++) {
                        char cCharAt = str2.charAt(i3);
                        if (cCharAt < 128) {
                            str = strArr2[cCharAt];
                            if (str != null) {
                                if (i2 < i3) {
                                    buffer.G0(str2, i2, i3);
                                }
                                buffer.E0(str);
                                i2 = i3 + 1;
                            }
                        } else {
                            if (cCharAt == 8232) {
                                str = "\\u2028";
                            } else if (cCharAt == 8233) {
                                str = "\\u2029";
                            }
                            if (i2 < i3) {
                                buffer.G0(str2, i2, i3);
                            }
                            buffer.E0(str);
                            i2 = i3 + 1;
                        }
                    }
                    if (i2 < length) {
                        buffer.G0(str2, i2, length);
                    }
                    buffer.l0(34);
                    buffer.readByte();
                    byteStringArr[i] = buffer.I(buffer.g);
                }
                return new Options((String[]) strArr.clone(), okio.Options.Companion.b(byteStringArr));
            } catch (IOException e) {
                j.i(e);
                return null;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Token {
        public static final Token f;
        public static final Token g;
        public static final Token h;
        public static final Token i;
        public static final Token j;
        public static final Token k;
        public static final Token l;
        public static final Token m;
        public static final Token n;
        public static final Token o;
        public static final /* synthetic */ Token[] p;

        static {
            Token token = new Token("BEGIN_ARRAY", 0);
            f = token;
            Token token2 = new Token("END_ARRAY", 1);
            g = token2;
            Token token3 = new Token("BEGIN_OBJECT", 2);
            h = token3;
            Token token4 = new Token("END_OBJECT", 3);
            i = token4;
            Token token5 = new Token("NAME", 4);
            j = token5;
            Token token6 = new Token("STRING", 5);
            k = token6;
            Token token7 = new Token("NUMBER", 6);
            l = token7;
            Token token8 = new Token("BOOLEAN", 7);
            m = token8;
            Token token9 = new Token("NULL", 8);
            n = token9;
            Token token10 = new Token("END_DOCUMENT", 9);
            o = token10;
            p = new Token[]{token, token2, token3, token4, token5, token6, token7, token8, token9, token10};
        }

        public static Token valueOf(String str) {
            return (Token) Enum.valueOf(Token.class, str);
        }

        public static Token[] values() {
            return (Token[]) p.clone();
        }
    }

    static {
        for (int i = 0; i <= 31; i++) {
            j[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = j;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public static JsonReader G(RealBufferedSource realBufferedSource) {
        return new JsonUtf8Reader(realBufferedSource);
    }

    public abstract String F();

    public abstract Token H();

    public final void M(int i) {
        int i2 = this.f;
        int[] iArr = this.g;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new JsonDataException("Nesting too deep at ".concat(w()));
            }
            this.g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.h;
            this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.i;
            this.i = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.g;
        int i3 = this.f;
        this.f = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int O(Options options);

    public abstract void R();

    public abstract void T();

    public abstract void a();

    public final void a0(String str) throws JsonEncodingException {
        StringBuilder sbR = l.r(str, " at path ");
        sbR.append(w());
        throw new JsonEncodingException(sbR.toString());
    }

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public abstract boolean f();

    public abstract boolean g();

    public abstract double i();

    public abstract int k();

    public abstract String s();

    public final String w() {
        int i = this.f;
        int[] iArr = this.g;
        String[] strArr = this.h;
        int[] iArr2 = this.i;
        StringBuilder sb = new StringBuilder("$");
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(iArr2[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = strArr[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }
}
