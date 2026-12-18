package com.google.gson.stream;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.bind.JsonTreeReader;
import defpackage.h9;
import defpackage.j;
import defpackage.wa;
import defpackage.y5;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class JsonReader implements Closeable {
    public final Reader f;
    public long n;
    public int o;
    public String p;
    public int[] q;
    public String[] s;
    public int[] t;
    public boolean g = false;
    public final char[] h = new char[1024];
    public int i = 0;
    public int j = 0;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int r = 1;

    /* JADX INFO: renamed from: com.google.gson.stream.JsonReader$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends JsonReaderInternalAccess {
        @Override // com.google.gson.internal.JsonReaderInternalAccess
        public final void a(JsonReader jsonReader) throws IOException {
            if (jsonReader instanceof JsonTreeReader) {
                JsonTreeReader jsonTreeReader = (JsonTreeReader) jsonReader;
                jsonTreeReader.f1(JsonToken.j);
                Map.Entry entry = (Map.Entry) ((Iterator) jsonTreeReader.t1()).next();
                jsonTreeReader.A1(entry.getValue());
                jsonTreeReader.A1(new JsonPrimitive((String) entry.getKey()));
                return;
            }
            int iE = jsonReader.m;
            if (iE == 0) {
                iE = jsonReader.e();
            }
            if (iE == 13) {
                jsonReader.m = 9;
                return;
            }
            if (iE == 12) {
                jsonReader.m = 8;
            } else {
                if (iE == 14) {
                    jsonReader.m = 10;
                    return;
                }
                StringBuilder sb = new StringBuilder("Expected a name but was ");
                sb.append(jsonReader.x0());
                y5.i(jsonReader.H(), sb);
            }
        }
    }

    static {
        JsonReaderInternalAccess.a = new AnonymousClass1();
    }

    public JsonReader(Reader reader) {
        int[] iArr = new int[32];
        this.q = iArr;
        iArr[0] = 6;
        this.s = new String[32];
        this.t = new int[32];
        this.f = reader;
    }

    public final void E0(int i) {
        int i2 = this.r;
        int[] iArr = this.q;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.q = Arrays.copyOf(iArr, i3);
            this.t = Arrays.copyOf(this.t, i3);
            this.s = (String[]) Arrays.copyOf(this.s, i3);
        }
        int[] iArr2 = this.q;
        int i4 = this.r;
        this.r = i4 + 1;
        iArr2[i4] = i;
    }

    public boolean F() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        return (iE == 2 || iE == 4 || iE == 17) ? false : true;
    }

    public final boolean G(char c) throws MalformedJsonException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        d();
        return false;
    }

    public final char G0() throws MalformedJsonException {
        int i;
        if (this.i == this.j && !i(1)) {
            b1("Unterminated escape sequence");
            throw null;
        }
        int i2 = this.i;
        int i3 = i2 + 1;
        this.i = i3;
        char[] cArr = this.h;
        char c = cArr[i2];
        if (c == '\n') {
            this.k++;
            this.l = i3;
            return c;
        }
        if (c == '\"' || c == '\'' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            b1("Invalid escape sequence");
            throw null;
        }
        if (i2 + 5 > this.j && !i(4)) {
            b1("Unterminated escape sequence");
            throw null;
        }
        int i4 = this.i;
        int i5 = i4 + 4;
        char c2 = 0;
        while (i4 < i5) {
            char c3 = cArr[i4];
            char c4 = (char) (c2 << 4);
            if (c3 >= '0' && c3 <= '9') {
                i = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i = c3 - 'W';
            } else {
                if (c3 < 'A' || c3 > 'F') {
                    throw new NumberFormatException("\\u".concat(new String(cArr, this.i, 4)));
                }
                i = c3 - '7';
            }
            c2 = (char) (i + c4);
            i4++;
        }
        this.i += 4;
        return c2;
    }

    final String H() {
        StringBuilder sbH = wa.h(this.k + 1, (this.i - this.l) + 1, " at line ", " column ", " path ");
        sbH.append(w());
        return sbH.toString();
    }

    public final void K0(char c) throws MalformedJsonException {
        do {
            int i = this.i;
            int i2 = this.j;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.h[i];
                if (c2 == c) {
                    this.i = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.i = i3;
                    G0();
                    i = this.i;
                    i2 = this.j;
                } else {
                    if (c2 == '\n') {
                        this.k++;
                        this.l = i3;
                    }
                    i = i3;
                }
            }
            this.i = i;
        } while (i(1));
        b1("Unterminated string");
        throw null;
    }

    public final void L0() {
        char c;
        do {
            if (this.i >= this.j && !i(1)) {
                return;
            }
            int i = this.i;
            int i2 = i + 1;
            this.i = i2;
            c = this.h[i];
            if (c == '\n') {
                this.k++;
                this.l = i2;
                return;
            }
        } while (c != '\r');
    }

    public boolean M() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 5) {
            this.m = 0;
            int[] iArr = this.t;
            int i = this.r - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iE != 6) {
            StringBuilder sb = new StringBuilder("Expected a boolean but was ");
            sb.append(x0());
            y5.i(H(), sb);
            return false;
        }
        this.m = 0;
        int[] iArr2 = this.t;
        int i2 = this.r - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public double O() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 15) {
            this.m = 0;
            int[] iArr = this.t;
            int i = this.r - 1;
            iArr[i] = iArr[i] + 1;
            return this.n;
        }
        if (iE == 16) {
            this.p = new String(this.h, this.i, this.o);
            this.i += this.o;
        } else if (iE == 8 || iE == 9) {
            this.p = l0(iE == 8 ? '\'' : '\"');
        } else if (iE == 10) {
            this.p = r0();
        } else if (iE != 11) {
            StringBuilder sb = new StringBuilder("Expected a double but was ");
            sb.append(x0());
            y5.i(H(), sb);
            return 0.0d;
        }
        this.m = 11;
        double d = Double.parseDouble(this.p);
        if (!this.g && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d + H());
        }
        this.p = null;
        this.m = 0;
        int[] iArr2 = this.t;
        int i2 = this.r - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public final void Q0() throws MalformedJsonException {
        do {
            int i = 0;
            while (true) {
                int i2 = this.i + i;
                if (i2 < this.j) {
                    char c = this.h[i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        d();
                    }
                    this.i += i;
                    return;
                }
                this.i = i2;
            }
        } while (i(1));
    }

    public int R() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 15) {
            long j = this.n;
            int i = (int) j;
            if (j == i) {
                this.m = 0;
                int[] iArr = this.t;
                int i2 = this.r - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new NumberFormatException("Expected an int but was " + this.n + H());
        }
        if (iE == 16) {
            this.p = new String(this.h, this.i, this.o);
            this.i += this.o;
        } else {
            if (iE != 8 && iE != 9 && iE != 10) {
                StringBuilder sb = new StringBuilder("Expected an int but was ");
                sb.append(x0());
                y5.i(H(), sb);
                return 0;
            }
            if (iE == 10) {
                this.p = r0();
            } else {
                this.p = l0(iE == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.p);
                this.m = 0;
                int[] iArr2 = this.t;
                int i4 = this.r - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.m = 11;
        double d = Double.parseDouble(this.p);
        int i5 = (int) d;
        if (i5 == d) {
            this.p = null;
            this.m = 0;
            int[] iArr3 = this.t;
            int i6 = this.r - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        }
        throw new NumberFormatException("Expected an int but was " + this.p + H());
    }

    public long T() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 15) {
            this.m = 0;
            int[] iArr = this.t;
            int i = this.r - 1;
            iArr[i] = iArr[i] + 1;
            return this.n;
        }
        if (iE == 16) {
            this.p = new String(this.h, this.i, this.o);
            this.i += this.o;
        } else {
            if (iE != 8 && iE != 9 && iE != 10) {
                StringBuilder sb = new StringBuilder("Expected a long but was ");
                sb.append(x0());
                y5.i(H(), sb);
                return 0L;
            }
            if (iE == 10) {
                this.p = r0();
            } else {
                this.p = l0(iE == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.p);
                this.m = 0;
                int[] iArr2 = this.t;
                int i2 = this.r - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.m = 11;
        double d = Double.parseDouble(this.p);
        long j2 = (long) d;
        if (j2 == d) {
            this.p = null;
            this.m = 0;
            int[] iArr3 = this.t;
            int i3 = this.r - 1;
            iArr3[i3] = iArr3[i3] + 1;
            return j2;
        }
        throw new NumberFormatException("Expected a long but was " + this.p + H());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void T0() throws IOException {
        int i = 0;
        do {
            int iE = this.m;
            if (iE == 0) {
                iE = e();
            }
            switch (iE) {
                case 1:
                    E0(3);
                    i++;
                    this.m = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.s[this.r - 1] = null;
                    }
                    this.r--;
                    i--;
                    this.m = 0;
                    break;
                case 3:
                    E0(1);
                    i++;
                    this.m = 0;
                    break;
                case 4:
                    this.r--;
                    i--;
                    this.m = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                default:
                    this.m = 0;
                    break;
                case 8:
                    K0('\'');
                    this.m = 0;
                    break;
                case 9:
                    K0('\"');
                    this.m = 0;
                    break;
                case 10:
                    Q0();
                    this.m = 0;
                    break;
                case 12:
                    K0('\'');
                    if (i == 0) {
                        this.s[this.r - 1] = "<skipped>";
                    }
                    this.m = 0;
                    break;
                case 13:
                    K0('\"');
                    if (i == 0) {
                        this.s[this.r - 1] = "<skipped>";
                    }
                    this.m = 0;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    Q0();
                    if (i == 0) {
                        this.s[this.r - 1] = "<skipped>";
                    }
                    this.m = 0;
                    break;
                case 16:
                    this.i += this.o;
                    this.m = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.t;
        int i2 = this.r - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    public void a() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 3) {
            E0(1);
            this.t[this.r - 1] = 0;
            this.m = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb.append(x0());
            y5.i(H(), sb);
        }
    }

    public String a0() throws IOException {
        String strL0;
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 14) {
            strL0 = r0();
        } else if (iE == 12) {
            strL0 = l0('\'');
        } else {
            if (iE != 13) {
                StringBuilder sb = new StringBuilder("Expected a name but was ");
                sb.append(x0());
                y5.i(H(), sb);
                return null;
            }
            strL0 = l0('\"');
        }
        this.m = 0;
        this.s[this.r - 1] = strL0;
        return strL0;
    }

    public final int b0(boolean z) throws IOException {
        int i = this.i;
        int i2 = this.j;
        while (true) {
            if (i == i2) {
                this.i = i;
                if (!i(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(H()));
                    }
                    return -1;
                }
                i = this.i;
                i2 = this.j;
            }
            int i3 = i + 1;
            char[] cArr = this.h;
            char c = cArr[i];
            if (c == '\n') {
                this.k++;
                this.l = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.i = i3;
                    if (i3 == i2) {
                        this.i = i;
                        boolean zI = i(2);
                        this.i++;
                        if (!zI) {
                        }
                        return c;
                    }
                    d();
                    int i4 = this.i;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.i = i4 + 1;
                        while (true) {
                            if (this.i + 2 > this.j && !i(2)) {
                                b1("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.i;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    int i7 = this.i;
                                    if (i6 >= 2) {
                                        i = i7 + 2;
                                        i2 = this.j;
                                        break;
                                    }
                                    if (cArr[i7 + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.k++;
                                this.l = i5 + 1;
                            }
                            this.i++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.i = i4 + 1;
                        L0();
                        i = this.i;
                        i2 = this.j;
                    }
                } else {
                    if (c != '#') {
                        this.i = i3;
                        return c;
                    }
                    this.i = i3;
                    d();
                    L0();
                    i = this.i;
                    i2 = this.j;
                }
            }
            i = i3;
        }
    }

    public final void b1(String str) throws MalformedJsonException {
        throw new MalformedJsonException(str.concat(H()));
    }

    public void c() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 1) {
            E0(3);
            this.m = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb.append(x0());
            y5.i(H(), sb);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.m = 0;
        this.q[0] = 8;
        this.r = 1;
        this.f.close();
    }

    public final void d() throws MalformedJsonException {
        if (this.g) {
            return;
        }
        b1("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x017b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x017c  */
    /* JADX WARN: Code duplicated, block: B:119:0x018d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0193  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a4 A[PHI: r1 r10
  0x01a4: PHI (r1v56 int) = (r1v55 int), (r1v72 int) binds: [B:118:0x018b, B:126:0x01a0] A[DONT_GENERATE, DONT_INLINE]
  0x01a4: PHI (r10v11 int) = (r10v10 int), (r10v12 int) binds: [B:118:0x018b, B:126:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:129:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:172:0x021e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0220  */
    /* JADX WARN: Code duplicated, block: B:186:0x0243 A[DONT_INVERT, PHI: r8
  0x0243: PHI (r8v20 char) = (r8v19 char), (r8v21 char) binds: [B:171:0x021c, B:177:0x0229] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:187:0x0245  */
    /* JADX WARN: Code duplicated, block: B:200:0x0261  */
    /* JADX WARN: Code duplicated, block: B:202:0x0264  */
    /* JADX WARN: Code duplicated, block: B:205:0x0269 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x0275 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:210:0x0276  */
    /* JADX WARN: Code duplicated, block: B:212:0x0280  */
    /* JADX WARN: Code duplicated, block: B:214:0x0288  */
    /* JADX WARN: Code duplicated, block: B:276:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x019b A[SYNTHETIC] */
    public final int e() throws IOException {
        int iB0;
        int i;
        String str;
        String str2;
        int i2;
        int i3;
        char c;
        int i4;
        int i5;
        boolean z;
        int i6;
        char c2;
        char c3;
        int i7;
        char c4;
        int[] iArr = this.q;
        boolean z2 = true;
        int i8 = this.r - 1;
        int i9 = iArr[i8];
        char[] cArr = this.h;
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int iB1 = b0(true);
            if (iB1 != 44) {
                if (iB1 != 59) {
                    if (iB1 == 93) {
                        this.m = 4;
                        return 4;
                    }
                    b1("Unterminated array");
                    throw null;
                }
                d();
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5 && (iB0 = b0(true)) != 44) {
                    if (iB0 != 59) {
                        if (iB0 == 125) {
                            this.m = 2;
                            return 2;
                        }
                        b1("Unterminated object");
                        throw null;
                    }
                    d();
                }
                int iB2 = b0(true);
                if (iB2 == 34) {
                    this.m = 13;
                    return 13;
                }
                if (iB2 == 39) {
                    d();
                    this.m = 12;
                    return 12;
                }
                if (iB2 == 125) {
                    if (i9 != 5) {
                        this.m = 2;
                        return 2;
                    }
                    b1("Expected name");
                    throw null;
                }
                d();
                this.i--;
                if (G((char) iB2)) {
                    this.m = 14;
                    return 14;
                }
                b1("Expected name");
                throw null;
            }
            if (i9 == 4) {
                iArr[i8] = 5;
                int iB3 = b0(true);
                if (iB3 != 58) {
                    if (iB3 != 61) {
                        b1("Expected ':'");
                        throw null;
                    }
                    d();
                    if (this.i < this.j || i(1)) {
                        int i10 = this.i;
                        if (cArr[i10] == '>') {
                            this.i = i10 + 1;
                        }
                    }
                }
            } else if (i9 == 6) {
                if (this.g) {
                    b0(true);
                    int i11 = this.i;
                    this.i = i11 - 1;
                    if (i11 + 4 <= this.j || i(5)) {
                        int i12 = this.i;
                        if (cArr[i12] == ')' && cArr[i12 + 1] == ']' && cArr[i12 + 2] == '}' && cArr[i12 + 3] == '\'' && cArr[i12 + 4] == '\n') {
                            this.i = i12 + 5;
                        }
                    }
                }
                this.q[this.r - 1] = 7;
            } else if (i9 == 7) {
                if (b0(false) == -1) {
                    this.m = 17;
                    return 17;
                }
                d();
                this.i--;
            } else if (i9 == 8) {
                j.m("JsonReader is closed");
                return 0;
            }
        }
        int iB4 = b0(true);
        if (iB4 == 34) {
            this.m = 9;
            return 9;
        }
        if (iB4 == 39) {
            d();
            this.m = 8;
            return 8;
        }
        if (iB4 == 44 || iB4 == 59) {
            i = 1;
        } else {
            if (iB4 == 91) {
                this.m = 3;
                return 3;
            }
            if (iB4 != 93) {
                if (iB4 == 123) {
                    this.m = 1;
                    return 1;
                }
                int i13 = this.i - 1;
                this.i = i13;
                char c5 = cArr[i13];
                if (c5 == 't' || c5 == 'T') {
                    str = "true";
                    str2 = "TRUE";
                    i2 = 5;
                } else {
                    if (c5 != 'f' && c5 != 'F') {
                        if (c5 != 'n' && c5 != 'N') {
                            i3 = 0;
                            break;
                        }
                        str = "null";
                        str2 = "NULL";
                        i2 = 7;
                        if (i3 != 0) {
                            return i3;
                        }
                        i4 = this.i;
                        i5 = this.j;
                        z = true;
                        i6 = 0;
                        long j = 0;
                        boolean z3 = false;
                        c2 = 0;
                        while (true) {
                            if (i4 + i6 != i5) {
                                c3 = cArr[i4 + i6];
                                if (c3 != '+') {
                                    if (c3 != 'E' || c3 == 'e') {
                                        if (c2 != 2 || c2 == 4) {
                                            c2 = 5;
                                            i6++;
                                            z2 = true;
                                        }
                                    } else if (c3 == '-') {
                                        if (c2 == 0) {
                                            z3 = true;
                                            c2 = 1;
                                        } else {
                                            if (c2 != 5) {
                                            }
                                            c2 = 6;
                                        }
                                        i6++;
                                        z2 = true;
                                    } else if (c3 != '.') {
                                        if (c3 >= '0' && c3 <= '9') {
                                            if (c2 == z2 || c2 == 0) {
                                                j = -(c3 - '0');
                                                c2 = 2;
                                            } else if (c2 != 2) {
                                                long j2 = j;
                                                if (c2 == 3) {
                                                    j = j2;
                                                    c2 = 4;
                                                } else if (c2 == 5 || c2 == 6) {
                                                    j = j2;
                                                    c2 = 7;
                                                } else {
                                                    j = j2;
                                                }
                                            } else if (j != 0) {
                                                long j3 = j;
                                                long j4 = (10 * j) - ((long) (c3 - '0'));
                                                z &= j3 > -922337203685477580L || (j3 == -922337203685477580L && j4 < j3);
                                                j = j4;
                                            }
                                            i6++;
                                            z2 = true;
                                        } else if (!G(c3)) {
                                            c4 = 2;
                                            if (c2 != 2) {
                                                if (c2 != c4 || c2 == 4 || c2 == 7) {
                                                    this.o = i6;
                                                    i7 = 16;
                                                    this.m = 16;
                                                }
                                            } else if (z || ((j == Long.MIN_VALUE && !z3) || (j == 0 && z3))) {
                                                c4 = 2;
                                                if (c2 != c4) {
                                                }
                                                this.o = i6;
                                                i7 = 16;
                                                this.m = 16;
                                            } else {
                                                long j5 = j;
                                                if (!z3) {
                                                    j5 = -j5;
                                                }
                                                this.n = j5;
                                                this.i += i6;
                                                i7 = 15;
                                                this.m = 15;
                                            }
                                        }
                                    } else if (c2 == 2) {
                                        c2 = 3;
                                        i6++;
                                        z2 = true;
                                    }
                                    if (i7 != 0) {
                                        return i7;
                                    }
                                    if (G(cArr[this.i])) {
                                        b1("Expected value");
                                        throw null;
                                    }
                                    d();
                                    this.m = 10;
                                    return 10;
                                }
                                if (c2 != 5) {
                                }
                                c2 = 6;
                                i6++;
                                z2 = true;
                            } else if (i6 != cArr.length) {
                                if (!i(i6 + 1)) {
                                    i4 = this.i;
                                    i5 = this.j;
                                    c3 = cArr[i4 + i6];
                                    if (c3 != '+') {
                                        if (c3 != 'E') {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i6++;
                                            z2 = true;
                                        } else {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i6++;
                                            z2 = true;
                                        }
                                        if (i7 != 0) {
                                            return i7;
                                        }
                                        if (G(cArr[this.i])) {
                                            b1("Expected value");
                                            throw null;
                                        }
                                        d();
                                        this.m = 10;
                                        return 10;
                                    }
                                    if (c2 != 5) {
                                    }
                                    c2 = 6;
                                    i6++;
                                    z2 = true;
                                }
                                c4 = 2;
                                if (c2 != 2) {
                                    if (c2 != c4) {
                                    }
                                    this.o = i6;
                                    i7 = 16;
                                    this.m = 16;
                                } else {
                                    if (z) {
                                    }
                                    c4 = 2;
                                    if (c2 != c4) {
                                    }
                                    this.o = i6;
                                    i7 = 16;
                                    this.m = 16;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (G(cArr[this.i])) {
                                    b1("Expected value");
                                    throw null;
                                }
                                d();
                                this.m = 10;
                                return 10;
                            }
                            i7 = 0;
                            if (i7 != 0) {
                                return i7;
                            }
                            if (G(cArr[this.i])) {
                                b1("Expected value");
                                throw null;
                            }
                            d();
                            this.m = 10;
                            return 10;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    i2 = 6;
                }
                int length = str.length();
                int i14 = 1;
                while (true) {
                    int i15 = this.i;
                    int i16 = this.j;
                    if (i14 >= length) {
                        if ((i15 + length >= i16 && !i(length + 1)) || !G(cArr[this.i + length])) {
                            this.i += length;
                            this.m = i2;
                            i3 = i2;
                            break;
                        }
                        break;
                    }
                    if ((i15 + i14 < i16 || i(i14 + 1)) && ((c = cArr[this.i + i14]) == str.charAt(i14) || c == str2.charAt(i14))) {
                        i14++;
                    }
                    i3 = 0;
                    break;
                }
                if (i3 != 0) {
                    return i3;
                }
                i4 = this.i;
                i5 = this.j;
                z = true;
                i6 = 0;
                long j6 = 0;
                boolean z4 = false;
                c2 = 0;
                while (true) {
                    if (i4 + i6 != i5) {
                        c3 = cArr[i4 + i6];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i6++;
                                z2 = true;
                            } else {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i6++;
                                z2 = true;
                            }
                            if (i7 != 0) {
                                return i7;
                            }
                            if (G(cArr[this.i])) {
                                b1("Expected value");
                                throw null;
                            }
                            d();
                            this.m = 10;
                            return 10;
                        }
                        if (c2 != 5) {
                        }
                        c2 = 6;
                        i6++;
                        z2 = true;
                    } else if (i6 != cArr.length) {
                        if (!i(i6 + 1)) {
                            i4 = this.i;
                            i5 = this.j;
                            c3 = cArr[i4 + i6];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i6++;
                                    z2 = true;
                                } else {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i6++;
                                    z2 = true;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (G(cArr[this.i])) {
                                    b1("Expected value");
                                    throw null;
                                }
                                d();
                                this.m = 10;
                                return 10;
                            }
                            if (c2 != 5) {
                            }
                            c2 = 6;
                            i6++;
                            z2 = true;
                        }
                        c4 = 2;
                        if (c2 != 2) {
                            if (c2 != c4) {
                            }
                            this.o = i6;
                            i7 = 16;
                            this.m = 16;
                        } else {
                            if (z) {
                            }
                            c4 = 2;
                            if (c2 != c4) {
                            }
                            this.o = i6;
                            i7 = 16;
                            this.m = 16;
                        }
                        if (i7 != 0) {
                            return i7;
                        }
                        if (G(cArr[this.i])) {
                            b1("Expected value");
                            throw null;
                        }
                        d();
                        this.m = 10;
                        return 10;
                    }
                    i7 = 0;
                    if (i7 != 0) {
                        return i7;
                    }
                    if (G(cArr[this.i])) {
                        b1("Expected value");
                        throw null;
                    }
                    d();
                    this.m = 10;
                    return 10;
                }
            }
            i = 1;
            if (i9 == 1) {
                this.m = 4;
                return 4;
            }
        }
        if (i9 != i && i9 != 2) {
            b1("Unexpected value");
            throw null;
        }
        d();
        this.i -= i;
        this.m = 7;
        return 7;
    }

    public void f() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE != 4) {
            StringBuilder sb = new StringBuilder("Expected END_ARRAY but was ");
            sb.append(x0());
            y5.i(H(), sb);
        } else {
            int i = this.r;
            this.r = i - 1;
            int[] iArr = this.t;
            int i2 = i - 2;
            iArr[i2] = iArr[i2] + 1;
            this.m = 0;
        }
    }

    public void g() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE != 2) {
            StringBuilder sb = new StringBuilder("Expected END_OBJECT but was ");
            sb.append(x0());
            y5.i(H(), sb);
            return;
        }
        int i = this.r;
        int i2 = i - 1;
        this.r = i2;
        this.s[i2] = null;
        int[] iArr = this.t;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.m = 0;
    }

    public void g0() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE != 7) {
            StringBuilder sb = new StringBuilder("Expected null but was ");
            sb.append(x0());
            y5.i(H(), sb);
        } else {
            this.m = 0;
            int[] iArr = this.t;
            int i = this.r - 1;
            iArr[i] = iArr[i] + 1;
        }
    }

    public final boolean i(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.l;
        int i5 = this.i;
        this.l = i4 - i5;
        int i6 = this.j;
        char[] cArr = this.h;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.j = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.j = 0;
        }
        this.i = 0;
        do {
            int i8 = this.j;
            int i9 = this.f.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.j + i9;
            this.j = i2;
            if (this.k == 0 && (i3 = this.l) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.i++;
                this.l = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final String k(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.r;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.q[i];
            if (i3 == 1 || i3 == 2) {
                int i4 = this.t[i];
                if (z && i4 > 0 && i == i2 - 1) {
                    i4--;
                }
                sb.append('[');
                sb.append(i4);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.s[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public final String l0(char c) throws MalformedJsonException {
        int i;
        char[] cArr;
        StringBuilder sb = null;
        do {
            int i2 = this.i;
            int i3 = this.j;
            while (true) {
                int i4 = i3;
                i = i2;
                while (true) {
                    cArr = this.h;
                    if (i2 < i4) {
                        int i5 = i2 + 1;
                        char c2 = cArr[i2];
                        if (c2 == c) {
                            this.i = i5;
                            int i6 = (i5 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i6);
                            }
                            sb.append(cArr, i, i6);
                            return sb.toString();
                        }
                        if (c2 == '\\') {
                            this.i = i5;
                            int i7 = i5 - i;
                            int i8 = i7 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i7 * 2, 16));
                            }
                            sb.append(cArr, i, i8);
                            sb.append(G0());
                            i2 = this.i;
                            i3 = this.j;
                        } else {
                            if (c2 == '\n') {
                                this.k++;
                                this.l = i5;
                            }
                            i2 = i5;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i2 - i) * 2, 16));
            }
            sb.append(cArr, i, i2 - i);
            this.i = i2;
        } while (i(1));
        b1("Unterminated string");
        throw null;
    }

    public String n0() throws IOException {
        String str;
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 10) {
            str = r0();
        } else if (iE == 8) {
            str = l0('\'');
        } else if (iE == 9) {
            str = l0('\"');
        } else if (iE == 11) {
            str = this.p;
            this.p = null;
        } else if (iE == 15) {
            str = Long.toString(this.n);
        } else {
            if (iE != 16) {
                StringBuilder sb = new StringBuilder("Expected a string but was ");
                sb.append(x0());
                y5.i(H(), sb);
                return null;
            }
            str = new String(this.h, this.i, this.o);
            this.i += this.o;
        }
        this.m = 0;
        int[] iArr = this.t;
        int i = this.r - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    public final String r0() throws MalformedJsonException {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.i + i2;
                int i4 = this.j;
                char[] cArr = this.h;
                if (i3 < i4) {
                    char c = cArr[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        d();
                    }
                    i = i2;
                } else if (i2 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.i, i2);
                    this.i += i2;
                    if (!i(1)) {
                    }
                } else if (!i(i2 + 1)) {
                    i = i2;
                }
                int i5 = this.i;
                if (sb == null) {
                    string = new String(cArr, i5, i);
                } else {
                    sb.append(cArr, i5, i);
                    string = sb.toString();
                }
                this.i += i;
                return string;
            }
        }
    }

    public String s() {
        return k(true);
    }

    public String toString() {
        return getClass().getSimpleName().concat(H());
    }

    public String w() {
        return k(false);
    }

    public JsonToken x0() throws IOException {
        int iE = this.m;
        if (iE == 0) {
            iE = e();
        }
        switch (iE) {
            case 1:
                return JsonToken.h;
            case 2:
                return JsonToken.i;
            case 3:
                return JsonToken.f;
            case 4:
                return JsonToken.g;
            case 5:
            case 6:
                return JsonToken.m;
            case 7:
                return JsonToken.n;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.k;
            case 12:
            case 13:
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                return JsonToken.j;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
            case 16:
                return JsonToken.l;
            case 17:
                return JsonToken.o;
            default:
                h9.q();
                return null;
        }
    }
}
