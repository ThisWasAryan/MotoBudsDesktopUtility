package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonConfiguration;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class ReaderJsonLexer extends AbstractJsonLexer {
    public final InternalJsonReader f;
    public int g;
    public final ArrayAsSequence h;

    public ReaderJsonLexer(InternalJsonReader internalJsonReader, char[] cArr, JsonConfiguration jsonConfiguration) {
        super(jsonConfiguration);
        this.f = internalJsonReader;
        this.g = 128;
        this.h = new ArrayAsSequence(cArr);
        D(0);
    }

    public final void D(int i) {
        ArrayAsSequence arrayAsSequence = this.h;
        char[] cArr = arrayAsSequence.f;
        if (i != 0) {
            int i2 = this.b;
            ArraysKt.n(cArr, cArr, 0, i2, i2 + i);
        }
        int i3 = arrayAsSequence.g;
        while (i != i3) {
            int iA = this.f.a(cArr, i, i3 - i);
            if (iA == -1) {
                arrayAsSequence.g = Math.min(arrayAsSequence.f.length, i);
                this.g = -1;
                break;
            }
            i += iA;
        }
        this.b = 0;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final void b(int i, int i2) {
        this.e.append(this.h.f, i, i2 - i);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public boolean c() {
        n();
        int i = this.b;
        while (true) {
            int iX = x(i);
            if (iX == -1) {
                this.b = iX;
                return false;
            }
            char c = this.h.f[iX];
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                this.b = iX;
                return AbstractJsonLexer.t(c);
            }
            i = iX + 1;
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final String e() {
        h('\"');
        int i = this.b;
        ArrayAsSequence arrayAsSequence = this.h;
        int i2 = arrayAsSequence.g;
        char[] cArr = arrayAsSequence.f;
        int i3 = i;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (cArr[i3] == '\"') {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            int iX = x(i);
            int i4 = this.b;
            if (iX != -1) {
                return k(i4, iX, arrayAsSequence);
            }
            int i5 = i4 > 0 ? i4 - 1 : i4;
            AbstractJsonLexer.q(this, l.k("Expected quotation mark '\"', but had '", (i4 == arrayAsSequence.g || i5 < 0) ? "EOF" : String.valueOf(arrayAsSequence.f[i5]), "' instead"), i5, null, 4);
            throw null;
        }
        for (int i6 = i; i6 < i3; i6++) {
            if (cArr[i6] == '\\') {
                return k(this.b, i6, arrayAsSequence);
            }
        }
        this.b = i3 + 1;
        return StringsKt.l(cArr, i, Math.min(i3, arrayAsSequence.g));
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public byte f() {
        n();
        int i = this.b;
        while (true) {
            int iX = x(i);
            if (iX == -1) {
                this.b = iX;
                return (byte) 10;
            }
            int i2 = iX + 1;
            byte bA = AbstractJsonLexerKt.a(this.h.f[iX]);
            if (bA != 3) {
                this.b = i2;
                return bA;
            }
            i = i2;
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public void h(char c) {
        n();
        int i = this.b;
        while (true) {
            int iX = x(i);
            if (iX == -1) {
                this.b = iX;
                C(c);
                throw null;
            }
            int i2 = iX + 1;
            char c2 = this.h.f[iX];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.b = i2;
                if (c2 == c) {
                    return;
                }
                C(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final void n() {
        int i = this.h.g - this.b;
        if (i > this.g) {
            return;
        }
        D(i);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final CharSequence s() {
        return this.h;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final String u(String str, boolean z) {
        str.getClass();
        return null;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final int x(int i) {
        ArrayAsSequence arrayAsSequence = this.h;
        if (i < arrayAsSequence.g) {
            return i;
        }
        this.b = i;
        n();
        return (this.b != 0 || arrayAsSequence.length() == 0) ? -1 : 0;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public int y() {
        int iX;
        char c;
        int i = this.b;
        while (true) {
            iX = x(i);
            if (iX == -1 || !((c = this.h.f[iX]) == ' ' || c == '\n' || c == '\r' || c == '\t')) {
                break;
            }
            i = iX + 1;
        }
        this.b = iX;
        return iX;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final String z(int i, int i2) {
        ArrayAsSequence arrayAsSequence = this.h;
        return StringsKt.l(arrayAsSequence.f, i, Math.min(i2, arrayAsSequence.g));
    }
}
