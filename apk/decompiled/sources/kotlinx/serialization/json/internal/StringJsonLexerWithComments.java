package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/StringJsonLexerWithComments;", "Lkotlinx/serialization/json/internal/StringJsonLexer;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class StringJsonLexerWithComments extends StringJsonLexer {
    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public final boolean c() {
        int iY = y();
        String str = this.f;
        if (iY >= str.length() || iY == -1) {
            return false;
        }
        return AbstractJsonLexer.t(str.charAt(iY));
    }

    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public final byte f() {
        int iY = y();
        String str = this.f;
        if (iY >= str.length() || iY == -1) {
            return (byte) 10;
        }
        this.b = iY + 1;
        return AbstractJsonLexerKt.a(str.charAt(iY));
    }

    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public final void h(char c) {
        int iY = y();
        String str = this.f;
        if (iY >= str.length() || iY == -1) {
            this.b = -1;
            C(c);
            throw null;
        }
        char cCharAt = str.charAt(iY);
        this.b = iY + 1;
        if (cCharAt == c) {
            return;
        }
        C(c);
        throw null;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final byte v() {
        int iY = y();
        String str = this.f;
        if (iY >= str.length() || iY == -1) {
            return (byte) 10;
        }
        this.b = iY;
        return AbstractJsonLexerKt.a(str.charAt(iY));
    }

    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public final int y() {
        int i;
        int iY = this.b;
        if (iY == -1) {
            return iY;
        }
        while (true) {
            String str = this.f;
            if (iY >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(iY);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i = iY + 1) >= str.length()) {
                    break;
                }
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == '*') {
                    int iZ = StringsKt.z(str, "*/", iY + 2, false, 4);
                    if (iZ == -1) {
                        this.b = str.length();
                        AbstractJsonLexer.q(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6);
                        throw null;
                    }
                    iY = iZ + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iY = StringsKt.y(str, '\n', iY + 2, 4);
                    if (iY == -1) {
                        iY = str.length();
                    }
                }
            }
            iY++;
        }
        this.b = iY;
        return iY;
    }
}
