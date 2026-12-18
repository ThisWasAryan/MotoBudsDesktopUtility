package com.google.gson.stream;

import defpackage.j;
import defpackage.y5;
import defpackage.yb;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class JsonWriter implements Closeable, Flushable {
    public static final Pattern n = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] o = new String[128];
    public static final String[] p;
    public final Writer f;
    public int[] g;
    public int h;
    public final String i;
    public boolean j;
    public boolean k;
    public String l;
    public boolean m;

    static {
        for (int i = 0; i <= 31; i++) {
            o[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = o;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        p = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        int[] iArr = new int[32];
        this.g = iArr;
        this.h = 0;
        if (iArr.length == 0) {
            this.g = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.g;
        int i = this.h;
        this.h = i + 1;
        iArr2[i] = 6;
        this.i = ":";
        this.m = true;
        Objects.requireNonNull(writer, "out == null");
        this.f = writer;
    }

    public final int F() {
        int i = this.h;
        if (i != 0) {
            return this.g[i - 1];
        }
        j.m("JsonWriter is closed.");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void G(String str) throws IOException {
        String str2;
        String[] strArr = this.k ? p : o;
        Writer writer = this.f;
        writer.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        writer.write(str, i, i2 - i);
                    }
                    writer.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    writer.write(str, i, i2 - i);
                }
                writer.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
        writer.write(34);
    }

    public void H(double d) throws IOException {
        b0();
        if (this.j || !(Double.isNaN(d) || Double.isInfinite(d))) {
            a();
            this.f.append((CharSequence) Double.toString(d));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
    }

    public void M(long j) throws IOException {
        b0();
        a();
        this.f.write(Long.toString(j));
    }

    public void O(Boolean bool) throws IOException {
        if (bool == null) {
            s();
            return;
        }
        b0();
        a();
        this.f.write(bool.booleanValue() ? "true" : "false");
    }

    public void R(Number number) throws IOException {
        if (number == null) {
            s();
            return;
        }
        b0();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !n.matcher(string).matches()) {
                j.p("String created by ", cls, " is not a valid JSON number: ", string);
                return;
            }
        } else if (!this.j) {
            j.x("Numeric values must be finite, but was ".concat(string));
            return;
        }
        a();
        this.f.append((CharSequence) string);
    }

    public void T(String str) throws IOException {
        if (str == null) {
            s();
            return;
        }
        b0();
        a();
        G(str);
    }

    public final void a() throws IOException {
        int iF = F();
        if (iF == 1) {
            this.g[this.h - 1] = 2;
            k();
            return;
        }
        Writer writer = this.f;
        if (iF == 2) {
            writer.append(',');
            k();
            return;
        }
        if (iF == 4) {
            writer.append((CharSequence) this.i);
            this.g[this.h - 1] = 5;
            return;
        }
        if (iF != 6) {
            if (iF != 7) {
                j.m("Nesting problem.");
                return;
            } else if (!this.j) {
                j.m("JSON must have only one top-level value.");
                return;
            }
        }
        this.g[this.h - 1] = 7;
    }

    public void a0(boolean z) throws IOException {
        b0();
        a();
        this.f.write(z ? "true" : "false");
    }

    public final void b0() throws IOException {
        if (this.l != null) {
            int iF = F();
            if (iF == 5) {
                this.f.write(44);
            } else if (iF != 3) {
                j.m("Nesting problem.");
                return;
            }
            k();
            this.g[this.h - 1] = 4;
            G(this.l);
            this.l = null;
        }
    }

    public void c() throws IOException {
        b0();
        a();
        int i = this.h;
        int[] iArr = this.g;
        if (i == iArr.length) {
            this.g = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.g;
        int i2 = this.h;
        this.h = i2 + 1;
        iArr2[i2] = 1;
        this.f.write(91);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f.close();
        int i = this.h;
        if (i > 1 || (i == 1 && this.g[i - 1] != 7)) {
            y5.j("Incomplete document");
        } else {
            this.h = 0;
        }
    }

    public void d() throws IOException {
        b0();
        a();
        int i = this.h;
        int[] iArr = this.g;
        if (i == iArr.length) {
            this.g = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.g;
        int i2 = this.h;
        this.h = i2 + 1;
        iArr2[i2] = 3;
        this.f.write(123);
    }

    public final void e(int i, int i2, char c) throws IOException {
        int iF = F();
        if (iF != i2 && iF != i) {
            j.m("Nesting problem.");
            return;
        }
        if (this.l != null) {
            yb.j(this.l, "Dangling name: ");
            return;
        }
        this.h--;
        if (iF == i2) {
            k();
        }
        this.f.write(c);
    }

    public void f() throws IOException {
        e(1, 2, ']');
    }

    public void flush() throws IOException {
        if (this.h != 0) {
            this.f.flush();
        } else {
            j.m("JsonWriter is closed.");
        }
    }

    public void g() throws IOException {
        e(3, 5, '}');
    }

    public void i(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.l != null) {
            throw new IllegalStateException();
        }
        if (this.h != 0) {
            this.l = str;
        } else {
            j.m("JsonWriter is closed.");
        }
    }

    public JsonWriter s() throws IOException {
        if (this.l != null) {
            if (!this.m) {
                this.l = null;
                return this;
            }
            b0();
        }
        a();
        this.f.write("null");
        return this;
    }

    public final void k() {
    }
}
