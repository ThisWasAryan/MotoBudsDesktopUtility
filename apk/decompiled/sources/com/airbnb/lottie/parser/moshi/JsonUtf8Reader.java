package com.airbnb.lottie.parser.moshi;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.h9;
import defpackage.j;
import java.io.EOFException;
import kotlin.text.Charsets;
import okio.Buffer;
import okio.ByteString;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class JsonUtf8Reader extends JsonReader {
    public static final ByteString q;
    public static final ByteString r;
    public static final ByteString s;
    public final RealBufferedSource k;
    public final Buffer l;
    public int m;
    public long n;
    public int o;
    public String p;

    static {
        ByteString byteString = ByteString.i;
        q = ByteString.Companion.b("'\\");
        r = ByteString.Companion.b("\"\\");
        s = ByteString.Companion.b("{}[]:, \n\t\r\f/\\;#=");
        ByteString.Companion.b("\n\r");
        ByteString.Companion.b("*/");
    }

    public JsonUtf8Reader(RealBufferedSource realBufferedSource) {
        this.g = new int[32];
        this.h = new String[32];
        this.i = new int[32];
        this.m = 0;
        this.k = realBufferedSource;
        this.l = realBufferedSource.g;
        M(6);
    }

    public final String E0() {
        long jA = this.k.a(s);
        Buffer buffer = this.l;
        if (jA == -1) {
            return buffer.R();
        }
        buffer.getClass();
        return buffer.O(jA, Charsets.a);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final String F() throws JsonEncodingException, EOFException {
        String strO;
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 == 10) {
            strO = E0();
        } else if (iG0 == 9) {
            strO = x0(r);
        } else if (iG0 == 8) {
            strO = x0(q);
        } else if (iG0 == 11) {
            strO = this.p;
            this.p = null;
        } else if (iG0 == 16) {
            strO = Long.toString(this.n);
        } else {
            if (iG0 != 17) {
                StringBuilder sb = new StringBuilder("Expected a string but was ");
                sb.append(H());
                a.a(w(), sb);
                return null;
            }
            long j = this.o;
            Buffer buffer = this.l;
            buffer.getClass();
            strO = buffer.O(j, Charsets.a);
        }
        this.m = 0;
        int[] iArr = this.i;
        int i = this.f - 1;
        iArr[i] = iArr[i] + 1;
        return strO;
    }

    public final char G0() throws JsonEncodingException, EOFException {
        int i;
        RealBufferedSource realBufferedSource = this.k;
        if (!realBufferedSource.t(1L)) {
            a0("Unterminated escape sequence");
            throw null;
        }
        Buffer buffer = this.l;
        byte b = buffer.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            a0("Invalid escape sequence: \\" + ((char) b));
            throw null;
        }
        if (!realBufferedSource.t(4L)) {
            throw new EOFException("Unterminated escape sequence at path ".concat(w()));
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bF = buffer.f(i2);
            char c2 = (char) (c << 4);
            if (bF >= 48 && bF <= 57) {
                i = bF - 48;
            } else if (bF >= 97 && bF <= 102) {
                i = bF - 87;
            } else {
                if (bF < 65 || bF > 70) {
                    a0("\\u".concat(buffer.O(4L, Charsets.a)));
                    throw null;
                }
                i = bF - 55;
            }
            c = (char) (i + c2);
        }
        buffer.skip(4L);
        return c;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final JsonReader.Token H() throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        switch (iG0) {
            case 1:
                return JsonReader.Token.h;
            case 2:
                return JsonReader.Token.i;
            case 3:
                return JsonReader.Token.f;
            case 4:
                return JsonReader.Token.g;
            case 5:
            case 6:
                return JsonReader.Token.m;
            case 7:
                return JsonReader.Token.n;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.k;
            case 12:
            case 13:
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                return JsonReader.Token.j;
            case 16:
            case 17:
                return JsonReader.Token.l;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                return JsonReader.Token.o;
            default:
                h9.q();
                return null;
        }
    }

    public final void K0(ByteString byteString) throws JsonEncodingException, EOFException {
        while (true) {
            long jA = this.k.a(byteString);
            if (jA == -1) {
                a0("Unterminated string");
                throw null;
            }
            Buffer buffer = this.l;
            if (buffer.f(jA) != 92) {
                buffer.skip(jA + 1);
                return;
            } else {
                buffer.skip(jA + 1);
                G0();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final int O(JsonReader.Options options) throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 < 12 || iG0 > 15) {
            return -1;
        }
        if (iG0 == 15) {
            return l0(this.p, options);
        }
        int iU1 = this.k.U1(options.b);
        if (iU1 != -1) {
            this.m = 0;
            this.h[this.f - 1] = options.a[iU1];
            return iU1;
        }
        String str = this.h[this.f - 1];
        String strS = s();
        int iL0 = l0(strS, options);
        if (iL0 == -1) {
            this.m = 15;
            this.p = strS;
            this.h[this.f - 1] = str;
        }
        return iL0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void R() throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 == 14) {
            long jA = this.k.a(s);
            Buffer buffer = this.l;
            if (jA == -1) {
                jA = buffer.g;
            }
            buffer.skip(jA);
        } else if (iG0 == 13) {
            K0(r);
        } else if (iG0 == 12) {
            K0(q);
        } else if (iG0 != 15) {
            StringBuilder sb = new StringBuilder("Expected a name but was ");
            sb.append(H());
            a.a(w(), sb);
            return;
        }
        this.m = 0;
        this.h[this.f - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void T() throws JsonEncodingException, EOFException {
        int i = 0;
        do {
            int iG0 = this.m;
            if (iG0 == 0) {
                iG0 = g0();
            }
            if (iG0 == 3) {
                M(1);
            } else {
                if (iG0 == 1) {
                    M(3);
                } else if (iG0 == 4) {
                    i--;
                    if (i < 0) {
                        StringBuilder sb = new StringBuilder("Expected a value but was ");
                        sb.append(H());
                        a.a(w(), sb);
                        return;
                    }
                    this.f--;
                } else if (iG0 == 2) {
                    i--;
                    if (i < 0) {
                        StringBuilder sb2 = new StringBuilder("Expected a value but was ");
                        sb2.append(H());
                        a.a(w(), sb2);
                        return;
                    }
                    this.f--;
                } else {
                    Buffer buffer = this.l;
                    if (iG0 == 14 || iG0 == 10) {
                        long jA = this.k.a(s);
                        if (jA == -1) {
                            jA = buffer.g;
                        }
                        buffer.skip(jA);
                    } else if (iG0 == 9 || iG0 == 13) {
                        K0(r);
                    } else if (iG0 == 8 || iG0 == 12) {
                        K0(q);
                    } else if (iG0 == 17) {
                        buffer.skip(this.o);
                    } else if (iG0 == 18) {
                        StringBuilder sb3 = new StringBuilder("Expected a value but was ");
                        sb3.append(H());
                        a.a(w(), sb3);
                        return;
                    }
                }
                this.m = 0;
            }
            i++;
            this.m = 0;
        } while (i != 0);
        int[] iArr = this.i;
        int i2 = this.f - 1;
        iArr[i2] = iArr[i2] + 1;
        this.h[i2] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void a() throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 == 3) {
            M(1);
            this.i[this.f - 1] = 0;
            this.m = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb.append(H());
            a.a(w(), sb);
        }
    }

    public final void b0() throws JsonEncodingException {
        a0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void c() throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 == 1) {
            M(3);
            this.m = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb.append(H());
            a.a(w(), sb);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws EOFException {
        this.m = 0;
        this.g[0] = 8;
        this.f = 1;
        this.l.a();
        this.k.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void d() throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 != 4) {
            StringBuilder sb = new StringBuilder("Expected END_ARRAY but was ");
            sb.append(H());
            a.a(w(), sb);
        } else {
            int i = this.f;
            this.f = i - 1;
            int[] iArr = this.i;
            int i2 = i - 2;
            iArr[i2] = iArr[i2] + 1;
            this.m = 0;
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void e() throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 != 2) {
            StringBuilder sb = new StringBuilder("Expected END_OBJECT but was ");
            sb.append(H());
            a.a(w(), sb);
            return;
        }
        int i = this.f;
        int i2 = i - 1;
        this.f = i2;
        this.h[i2] = null;
        int[] iArr = this.i;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.m = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final boolean f() throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        return (iG0 == 2 || iG0 == 4 || iG0 == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final boolean g() throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 == 5) {
            this.m = 0;
            int[] iArr = this.i;
            int i = this.f - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iG0 != 6) {
            StringBuilder sb = new StringBuilder("Expected a boolean but was ");
            sb.append(H());
            a.a(w(), sb);
            return false;
        }
        this.m = 0;
        int[] iArr2 = this.i;
        int i2 = this.f - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:167:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:172:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:175:0x0207  */
    /* JADX WARN: Code duplicated, block: B:177:0x020d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0120  */
    /* JADX WARN: Code duplicated, block: B:92:0x0132  */
    /* JADX WARN: Code duplicated, block: B:94:0x013b  */
    public final int g0() throws JsonEncodingException, EOFException {
        int i;
        String str;
        String str2;
        long j;
        char cF;
        int i2;
        int i3;
        int i4;
        int i5;
        byte bF;
        int i6;
        int[] iArr = this.g;
        int i7 = this.f - 1;
        int i8 = iArr[i7];
        int i9 = 0;
        Buffer buffer = this.l;
        if (i8 == 1) {
            iArr[i7] = 2;
        } else if (i8 == 2) {
            int iR0 = r0(true);
            buffer.readByte();
            if (iR0 != 44) {
                if (iR0 == 59) {
                    b0();
                    throw null;
                }
                if (iR0 == 93) {
                    this.m = 4;
                    return 4;
                }
                a0("Unterminated array");
                throw null;
            }
        } else {
            if (i8 == 3 || i8 == 5) {
                iArr[i7] = 4;
                if (i8 == 5) {
                    int iR1 = r0(true);
                    buffer.readByte();
                    if (iR1 != 44) {
                        if (iR1 == 59) {
                            b0();
                            throw null;
                        }
                        if (iR1 == 125) {
                            this.m = 2;
                            return 2;
                        }
                        a0("Unterminated object");
                        throw null;
                    }
                }
                int iR2 = r0(true);
                if (iR2 == 34) {
                    buffer.readByte();
                    this.m = 13;
                    return 13;
                }
                if (iR2 == 39) {
                    buffer.readByte();
                    b0();
                    throw null;
                }
                if (iR2 != 125) {
                    b0();
                    throw null;
                }
                if (i8 == 5) {
                    a0("Expected name");
                    throw null;
                }
                buffer.readByte();
                this.m = 2;
                return 2;
            }
            if (i8 == 4) {
                iArr[i7] = 5;
                int iR3 = r0(true);
                buffer.readByte();
                if (iR3 != 58) {
                    if (iR3 != 61) {
                        a0("Expected ':'");
                        throw null;
                    }
                    b0();
                    throw null;
                }
            } else if (i8 == 6) {
                iArr[i7] = 7;
            } else {
                if (i8 == 7) {
                    if (r0(false) == -1) {
                        this.m = 18;
                        return 18;
                    }
                    b0();
                    throw null;
                }
                if (i8 == 8) {
                    j.m("JsonReader is closed");
                    return 0;
                }
            }
        }
        int iR4 = r0(true);
        if (iR4 == 34) {
            buffer.readByte();
            this.m = 9;
            return 9;
        }
        if (iR4 == 39) {
            b0();
            throw null;
        }
        if (iR4 != 44 && iR4 != 59) {
            if (iR4 == 91) {
                buffer.readByte();
                this.m = 3;
                return 3;
            }
            if (iR4 != 93) {
                if (iR4 == 123) {
                    buffer.readByte();
                    this.m = 1;
                    return 1;
                }
                byte bF2 = buffer.f(0L);
                RealBufferedSource realBufferedSource = this.k;
                if (bF2 == 116 || bF2 == 84) {
                    i = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (bF2 != 102 && bF2 != 70) {
                        if (bF2 == 110 || bF2 == 78) {
                            i = 7;
                            str2 = "null";
                            str = "NULL";
                        } else {
                            j = 0;
                            i = 0;
                            i9 = 0;
                        }
                        if (i != 0) {
                            return i;
                        }
                        int i10 = 1;
                        i2 = i9;
                        i3 = i2;
                        int i11 = i3;
                        long j2 = j;
                        while (true) {
                            i4 = i3 + 1;
                            if (realBufferedSource.t(i4)) {
                                bF = buffer.f(i3);
                                if (bF != 43) {
                                    if (bF != 69 || bF == 101) {
                                        i6 = 6;
                                        if (i2 != 2 || i2 == 4) {
                                            i2 = 5;
                                            i3 = i4;
                                        } else {
                                            i5 = i9;
                                        }
                                    } else if (bF == 45) {
                                        i6 = 6;
                                        if (i2 == 0) {
                                            i2 = 1;
                                            i11 = 1;
                                        } else {
                                            if (i2 != 5) {
                                                i5 = i9;
                                            }
                                            i2 = i6;
                                        }
                                        i3 = i4;
                                    } else if (bF != 46) {
                                        if (bF >= 48 && bF <= 57) {
                                            if (i2 == 1 || i2 == 0) {
                                                i6 = 6;
                                                j2 = -(bF - 48);
                                                i2 = 2;
                                            } else {
                                                if (i2 == 2) {
                                                    if (j2 != j) {
                                                        long j3 = (10 * j2) - ((long) (bF - 48));
                                                        i10 &= (j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2)) ? 1 : i9;
                                                        j2 = j3;
                                                    }
                                                } else if (i2 == 3) {
                                                    i2 = 4;
                                                } else {
                                                    i6 = 6;
                                                    if (i2 == 5 || i2 == 6) {
                                                        i2 = 7;
                                                    }
                                                }
                                                i6 = 6;
                                                i3 = i4;
                                            }
                                            i3 = i4;
                                        } else if (!n0(bF)) {
                                        }
                                        i5 = i9;
                                    } else {
                                        i6 = 6;
                                        if (i2 == 2) {
                                            i2 = 3;
                                            i3 = i4;
                                        } else {
                                            i5 = i9;
                                        }
                                    }
                                    if (i5 != 0) {
                                        return i5;
                                    }
                                    if (n0(buffer.f(j))) {
                                        b0();
                                        throw null;
                                    }
                                    a0("Expected value");
                                    throw null;
                                }
                                i6 = 6;
                                if (i2 != 5) {
                                    i5 = i9;
                                    if (i5 != 0) {
                                        return i5;
                                    }
                                    if (n0(buffer.f(j))) {
                                        a0("Expected value");
                                        throw null;
                                    }
                                    b0();
                                    throw null;
                                }
                                i2 = i6;
                                i3 = i4;
                            }
                            if (i2 != 2 && i10 != 0 && ((j2 != Long.MIN_VALUE || i11 != 0) && (j2 != j || i11 == 0))) {
                                if (i11 == 0) {
                                    j2 = -j2;
                                }
                                this.n = j2;
                                buffer.skip(i3);
                                i5 = 16;
                                this.m = 16;
                            } else if (i2 != 2 || i2 == 4 || i2 == 7) {
                                this.o = i3;
                                i5 = 17;
                                this.m = 17;
                            } else {
                                i5 = i9;
                            }
                            if (i5 != 0) {
                                return i5;
                            }
                            if (n0(buffer.f(j))) {
                                a0("Expected value");
                                throw null;
                            }
                            b0();
                            throw null;
                        }
                    }
                    i = 6;
                    str2 = "false";
                    str = "FALSE";
                }
                int length = str2.length();
                j = 0;
                int i12 = 1;
                while (true) {
                    if (i12 >= length) {
                        if (!realBufferedSource.t(length + 1) || !n0(buffer.f(length))) {
                            buffer.skip(length);
                            this.m = i;
                            break;
                        }
                    } else {
                        int i13 = i12 + 1;
                        if (realBufferedSource.t(i13) && ((cF = buffer.f(i12)) == str2.charAt(i12) || cF == str.charAt(i12))) {
                            i12 = i13;
                        }
                    }
                    i = i9;
                    break;
                }
                if (i != 0) {
                    return i;
                }
                int i14 = 1;
                i2 = i9;
                i3 = i2;
                int i15 = i3;
                long j4 = j;
                while (true) {
                    i4 = i3 + 1;
                    if (realBufferedSource.t(i4)) {
                        bF = buffer.f(i3);
                        if (bF != 43) {
                            if (bF != 69) {
                                i6 = 6;
                                if (i2 != 2) {
                                }
                                i2 = 5;
                                i3 = i4;
                            } else {
                                i6 = 6;
                                if (i2 != 2) {
                                }
                                i2 = 5;
                                i3 = i4;
                            }
                            if (i5 != 0) {
                                return i5;
                            }
                            if (n0(buffer.f(j))) {
                                a0("Expected value");
                                throw null;
                            }
                            b0();
                            throw null;
                        }
                        i6 = 6;
                        if (i2 != 5) {
                            i5 = i9;
                            if (i5 != 0) {
                                return i5;
                            }
                            if (n0(buffer.f(j))) {
                                a0("Expected value");
                                throw null;
                            }
                            b0();
                            throw null;
                        }
                        i2 = i6;
                        i3 = i4;
                    }
                    if (i2 != 2) {
                        if (i2 != 2) {
                        }
                        this.o = i3;
                        i5 = 17;
                        this.m = 17;
                    } else {
                        if (i2 != 2) {
                        }
                        this.o = i3;
                        i5 = 17;
                        this.m = 17;
                    }
                    if (i5 != 0) {
                        return i5;
                    }
                    if (n0(buffer.f(j))) {
                        a0("Expected value");
                        throw null;
                    }
                    b0();
                    throw null;
                }
            }
            if (i8 == 1) {
                buffer.readByte();
                this.m = 4;
                return 4;
            }
        }
        if (i8 == 1 || i8 == 2) {
            b0();
            throw null;
        }
        a0("Unexpected value");
        throw null;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final double i() throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 == 16) {
            this.m = 0;
            int[] iArr = this.i;
            int i = this.f - 1;
            iArr[i] = iArr[i] + 1;
            return this.n;
        }
        if (iG0 == 17) {
            long j = this.o;
            Buffer buffer = this.l;
            buffer.getClass();
            this.p = buffer.O(j, Charsets.a);
        } else if (iG0 == 9) {
            this.p = x0(r);
        } else if (iG0 == 8) {
            this.p = x0(q);
        } else if (iG0 == 10) {
            this.p = E0();
        } else if (iG0 != 11) {
            StringBuilder sb = new StringBuilder("Expected a double but was ");
            sb.append(H());
            a.a(w(), sb);
            return 0.0d;
        }
        this.m = 11;
        try {
            double d = Double.parseDouble(this.p);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + w());
            }
            this.p = null;
            this.m = 0;
            int[] iArr2 = this.i;
            int i2 = this.f - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.p + " at path " + w());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final int k() throws JsonEncodingException, EOFException {
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 == 16) {
            long j = this.n;
            int i = (int) j;
            if (j == i) {
                this.m = 0;
                int[] iArr = this.i;
                int i2 = this.f - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new JsonDataException("Expected an int but was " + this.n + " at path " + w());
        }
        if (iG0 == 17) {
            long j2 = this.o;
            Buffer buffer = this.l;
            buffer.getClass();
            this.p = buffer.O(j2, Charsets.a);
        } else if (iG0 == 9 || iG0 == 8) {
            String strX0 = iG0 == 9 ? x0(r) : x0(q);
            this.p = strX0;
            try {
                int i3 = Integer.parseInt(strX0);
                this.m = 0;
                int[] iArr2 = this.i;
                int i4 = this.f - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iG0 != 11) {
            StringBuilder sb = new StringBuilder("Expected an int but was ");
            sb.append(H());
            a.a(w(), sb);
            return 0;
        }
        this.m = 11;
        try {
            double d = Double.parseDouble(this.p);
            int i5 = (int) d;
            if (i5 == d) {
                this.p = null;
                this.m = 0;
                int[] iArr3 = this.i;
                int i6 = this.f - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new JsonDataException("Expected an int but was " + this.p + " at path " + w());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.p + " at path " + w());
        }
    }

    public final int l0(String str, JsonReader.Options options) {
        int length = options.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(options.a[i])) {
                this.m = 0;
                this.h[this.f - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final boolean n0(int i) throws JsonEncodingException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        b0();
        throw null;
    }

    public final int r0(boolean z) throws JsonEncodingException, EOFException {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            RealBufferedSource realBufferedSource = this.k;
            if (!realBufferedSource.t(i2)) {
                if (z) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j = i;
            Buffer buffer = this.l;
            byte bF = buffer.f(j);
            if (bF != 10 && bF != 32 && bF != 13 && bF != 9) {
                buffer.skip(j);
                if (bF == 47) {
                    if (realBufferedSource.t(2L)) {
                        b0();
                        throw null;
                    }
                } else if (bF == 35) {
                    b0();
                    throw null;
                }
                return bF;
            }
            i = i2;
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final String s() throws JsonEncodingException, EOFException {
        String strX0;
        int iG0 = this.m;
        if (iG0 == 0) {
            iG0 = g0();
        }
        if (iG0 == 14) {
            strX0 = E0();
        } else if (iG0 == 13) {
            strX0 = x0(r);
        } else if (iG0 == 12) {
            strX0 = x0(q);
        } else {
            if (iG0 != 15) {
                StringBuilder sb = new StringBuilder("Expected a name but was ");
                sb.append(H());
                a.a(w(), sb);
                return null;
            }
            strX0 = this.p;
        }
        this.m = 0;
        this.h[this.f - 1] = strX0;
        return strX0;
    }

    public final String toString() {
        return "JsonReader(" + this.k + ")";
    }

    public final String x0(ByteString byteString) throws JsonEncodingException, EOFException {
        StringBuilder sb = null;
        while (true) {
            long jA = this.k.a(byteString);
            if (jA == -1) {
                a0("Unterminated string");
                throw null;
            }
            Buffer buffer = this.l;
            if (buffer.f(jA) != 92) {
                if (sb == null) {
                    String strO = buffer.O(jA, Charsets.a);
                    buffer.readByte();
                    return strO;
                }
                sb.append(buffer.O(jA, Charsets.a));
                buffer.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(buffer.O(jA, Charsets.a));
            buffer.readByte();
            sb.append(G0());
        }
    }
}
