package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.l;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b \u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class AbstractJsonLexer {
    public final JsonConfiguration a;
    public int b;
    public final JsonPath c;
    public String d;
    public final StringBuilder e = new StringBuilder();

    public AbstractJsonLexer(JsonConfiguration jsonConfiguration) {
        this.a = jsonConfiguration;
        this.c = new JsonPath(jsonConfiguration);
    }

    public static /* synthetic */ void q(AbstractJsonLexer abstractJsonLexer, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = abstractJsonLexer.b;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        abstractJsonLexer.p(str, i, str2);
        throw null;
    }

    public static boolean t(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    public final boolean A() {
        int iY = y();
        CharSequence charSequenceS = s();
        if (iY >= charSequenceS.length() || iY == -1 || charSequenceS.charAt(iY) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public final boolean B(boolean z) {
        int iX = x(y());
        int length = s().length() - iX;
        if (length >= 4 && iX != -1) {
            for (int i = 0; i < 4; i++) {
                if ("null".charAt(i) == s().charAt(iX + i)) {
                }
            }
            if (length <= 4 || AbstractJsonLexerKt.a(s().charAt(iX + 4)) != 0) {
                if (z) {
                    this.b = iX + 4;
                }
                return true;
            }
        }
        return false;
    }

    public final void C(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String strL = l();
                this.b = i;
                if (Intrinsics.a(strL, "null")) {
                    p("Expected string literal but 'null' literal was found", this.b - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        String strB = AbstractJsonLexerKt.b(AbstractJsonLexerKt.a(c));
        int i2 = this.b;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        q(this, e3.m("Expected ", strB, ", but had '", (i2 == s().length() || i3 < 0) ? "EOF" : String.valueOf(s().charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    public final int a(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            this.e.append((char) (r(charSequence, i + 3) + (r(charSequence, i) << 12) + (r(charSequence, i + 1) << 8) + (r(charSequence, i + 2) << 4)));
            return i2;
        }
        this.b = i;
        n();
        if (this.b + 4 < charSequence.length()) {
            return a(charSequence, this.b);
        }
        q(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void b(int i, int i2) {
        this.e.append(s(), i, i2);
    }

    public abstract boolean c();

    public final void d(int i, String str) {
        if (s().length() - i < str.length()) {
            q(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (s().charAt(i + i2) | ' ')) {
                q(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.b = str.length() + i;
    }

    public abstract String e();

    public abstract byte f();

    public final byte g(byte b) {
        byte bF = f();
        if (bF == b) {
            return bF;
        }
        String strB = AbstractJsonLexerKt.b(b);
        int i = this.b;
        int i2 = i > 0 ? i - 1 : i;
        q(this, e3.m("Expected ", strB, ", but had '", (i == s().length() || i2 < 0) ? "EOF" : String.valueOf(s().charAt(i2)), "' instead"), i2, null, 4);
        throw null;
    }

    public abstract void h(char c);

    public final long i() {
        boolean z;
        boolean z2;
        boolean z3;
        double dPow;
        int iX = x(y());
        if (iX >= s().length() || iX == -1) {
            q(this, "EOF", 0, null, 6);
            throw null;
        }
        if (s().charAt(iX) == '\"') {
            iX++;
            if (iX == s().length()) {
                q(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i = iX;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        long j = 0;
        long j2 = 0;
        while (true) {
            if (i == s().length()) {
                z = z;
                z2 = z5;
                z3 = z6;
                break;
            }
            char cCharAt = s().charAt(i);
            z = z;
            if ((cCharAt != 'e' && cCharAt != 'E') || z5) {
                z2 = z5;
                if (cCharAt == '-' && z2) {
                    if (i == iX) {
                        q(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z5 = z2;
                    z4 = false;
                } else if (cCharAt != '+' || !z2) {
                    z3 = z6;
                    if (cCharAt != '-') {
                        if (AbstractJsonLexerKt.a(cCharAt) != 0) {
                            break;
                        }
                        int i2 = i + 1;
                        int i3 = cCharAt - '0';
                        if (i3 < 0 || i3 >= 10) {
                            q(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                            throw null;
                        }
                        if (z2) {
                            j = (j * 10) + ((long) i3);
                        } else {
                            j2 = (j2 * 10) - ((long) i3);
                            if (j2 > 0) {
                                q(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        i = i2;
                        z5 = z2;
                        z6 = z3;
                    } else {
                        if (i != iX) {
                            q(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z5 = z2;
                        z6 = true;
                    }
                } else {
                    if (i == iX) {
                        q(this, "Unexpected symbol '+' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z5 = z2;
                    z4 = true;
                }
            } else {
                if (i == iX) {
                    q(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                    throw null;
                }
                i++;
                z4 = true;
                z5 = true;
            }
        }
        boolean z7 = i != iX;
        if (iX == i || (z3 && iX == i - 1)) {
            q(this, "Expected numeric literal", i, null, 4);
            throw null;
        }
        if (z) {
            if (!z7) {
                q(this, "EOF", 0, null, 6);
                throw null;
            }
            if (s().charAt(i) != '\"') {
                q(this, "Expected closing quotation mark", i, null, 4);
                throw null;
            }
            i++;
        }
        this.b = i;
        if (z2) {
            double d = j2;
            if (!z4) {
                dPow = Math.pow(10.0d, -j);
            } else {
                if (!z4) {
                    y5.d();
                    return 0L;
                }
                dPow = Math.pow(10.0d, j);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                q(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                q(this, "Can't convert " + d2 + " to Long", 0, null, 6);
                throw null;
            }
            j2 = (long) d2;
        }
        if (z3) {
            return j2;
        }
        if (j2 != Long.MIN_VALUE) {
            return -j2;
        }
        q(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public final String j() {
        String str = this.d;
        if (str == null) {
            return e();
        }
        str.getClass();
        this.d = null;
        return str;
    }

    public final String k(int i, int i2, CharSequence charSequence) {
        String string;
        charSequence.getClass();
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (true) {
            StringBuilder sb = this.e;
            if (cCharAt == '\"') {
                if (z) {
                    b(i, i2);
                    string = sb.toString();
                    sb.setLength(0);
                } else {
                    string = z(i, i2);
                }
                this.b = i2 + 1;
                return string;
            }
            if (cCharAt == '\\') {
                b(i, i2);
                int iX = x(i2 + 1);
                if (iX == -1) {
                    q(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int iA = iX + 1;
                char cCharAt2 = s().charAt(iX);
                if (cCharAt2 == 'u') {
                    iA = a(s(), iA);
                } else {
                    char c = cCharAt2 < 'u' ? CharMappings.a[cCharAt2] : (char) 0;
                    if (c == 0) {
                        q(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    sb.append(c);
                }
                i = x(iA);
                if (i == -1) {
                    q(this, "Unexpected EOF", i, null, 4);
                    throw null;
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    b(i, i2);
                    i = x(i2);
                    if (i == -1) {
                        q(this, "Unexpected EOF", i, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                }
                cCharAt = charSequence.charAt(i2);
            }
            i2 = i;
            z = true;
            cCharAt = charSequence.charAt(i2);
        }
    }

    public final String l() {
        String string;
        String str = this.d;
        if (str != null) {
            str.getClass();
            this.d = null;
            return str;
        }
        int iY = y();
        if (iY >= s().length() || iY == -1) {
            q(this, "EOF", iY, null, 4);
            throw null;
        }
        byte bA = AbstractJsonLexerKt.a(s().charAt(iY));
        if (bA == 1) {
            return j();
        }
        if (bA != 0) {
            q(this, "Expected beginning of the string, but got " + s().charAt(iY), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (true) {
            byte bA2 = AbstractJsonLexerKt.a(s().charAt(iY));
            StringBuilder sb = this.e;
            if (bA2 != 0) {
                int i = this.b;
                if (z) {
                    b(i, iY);
                    string = sb.toString();
                    sb.setLength(0);
                } else {
                    string = z(i, iY);
                }
                this.b = iY;
                return string;
            }
            iY++;
            if (iY >= s().length()) {
                b(this.b, iY);
                int iX = x(iY);
                if (iX == -1) {
                    this.b = iY;
                    b(0, 0);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    return string2;
                }
                iY = iX;
                z = true;
            }
        }
    }

    public final String m() {
        String strL = l();
        if (!Intrinsics.a(strL, "null") || s().charAt(this.b - 1) == '\"') {
            return strL;
        }
        q(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public final void o() {
        if (f() == 10) {
            return;
        }
        q(this, "Expected EOF after parsing, but had " + s().charAt(this.b - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final void p(String str, int i, String str2) {
        String strA = this.c.a();
        CharSequence charSequenceS = s();
        charSequenceS.getClass();
        throw new JsonDecodingException(JsonExceptionsKt.c(str, i, strA, str2, this.a.l ? JsonExceptionsKt.e(charSequenceS, i).toString() : null));
    }

    public final int r(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        q(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public abstract CharSequence s();

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonReader(source='");
        sb.append((Object) s());
        sb.append("', currentPosition=");
        return l.n(sb, this.b, ')');
    }

    public abstract String u(String str, boolean z);

    public byte v() {
        CharSequence charSequenceS = s();
        int i = this.b;
        while (true) {
            int iX = x(i);
            if (iX == -1) {
                this.b = iX;
                return (byte) 10;
            }
            char cCharAt = charSequenceS.charAt(iX);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.b = iX;
                return AbstractJsonLexerKt.a(cCharAt);
            }
            i = iX + 1;
        }
    }

    public final String w(boolean z) {
        String strJ;
        byte bV = v();
        if (z) {
            if (bV != 1 && bV != 0) {
                return null;
            }
            strJ = l();
        } else {
            if (bV != 1) {
                return null;
            }
            strJ = j();
        }
        this.d = strJ;
        return strJ;
    }

    public abstract int x(int i);

    public abstract int y();

    public String z(int i, int i2) {
        return s().subSequence(i, i2).toString();
    }

    public void n() {
    }
}
