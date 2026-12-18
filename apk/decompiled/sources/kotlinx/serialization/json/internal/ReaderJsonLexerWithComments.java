package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/ReaderJsonLexerWithComments;", "Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ReaderJsonLexerWithComments extends ReaderJsonLexer {
    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public final boolean c() {
        n();
        int iY = y();
        ArrayAsSequence arrayAsSequence = this.h;
        if (iY >= arrayAsSequence.g || iY == -1) {
            return false;
        }
        return AbstractJsonLexer.t(arrayAsSequence.f[iY]);
    }

    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public final byte f() {
        n();
        int iY = y();
        ArrayAsSequence arrayAsSequence = this.h;
        if (iY >= arrayAsSequence.g || iY == -1) {
            return (byte) 10;
        }
        this.b = iY + 1;
        return AbstractJsonLexerKt.a(arrayAsSequence.f[iY]);
    }

    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public final void h(char c) {
        n();
        int iY = y();
        ArrayAsSequence arrayAsSequence = this.h;
        if (iY >= arrayAsSequence.g || iY == -1) {
            this.b = -1;
            C(c);
            throw null;
        }
        char c2 = arrayAsSequence.f[iY];
        this.b = iY + 1;
        if (c2 == c) {
            return;
        }
        C(c);
        throw null;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final byte v() {
        n();
        int iY = y();
        ArrayAsSequence arrayAsSequence = this.h;
        if (iY >= arrayAsSequence.g || iY == -1) {
            return (byte) 10;
        }
        this.b = iY;
        return AbstractJsonLexerKt.a(arrayAsSequence.f[iY]);
    }

    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public final int y() {
        int i;
        Pair pair;
        int iX = this.b;
        while (true) {
            iX = x(iX);
            if (iX == -1) {
                break;
            }
            ArrayAsSequence arrayAsSequence = this.h;
            char[] cArr = arrayAsSequence.f;
            char c = cArr[iX];
            if (c == ' ' || c == '\n' || c == '\r' || c == '\t') {
                iX++;
            } else {
                if (c != '/' || (i = iX + 1) >= arrayAsSequence.g) {
                    break;
                }
                int iX2 = iX + 2;
                char c2 = cArr[i];
                if (c2 == '*') {
                    boolean z = false;
                    while (true) {
                        if (iX != -1) {
                            int iZ = StringsKt.z(arrayAsSequence, "*/", iX2, false, 4);
                            if (iZ != -1) {
                                pair = new Pair(Integer.valueOf(iZ + 2), Boolean.TRUE);
                                break;
                            }
                            int i2 = arrayAsSequence.g;
                            int i3 = i2 - 1;
                            if (arrayAsSequence.f[i3] != '*') {
                                iX2 = x(i2);
                            } else {
                                if (i2 - i3 > this.g) {
                                    iX2 = i3;
                                } else {
                                    this.b = i3;
                                    n();
                                    iX2 = (this.b != 0 || arrayAsSequence.g == 0) ? -1 : 0;
                                }
                                if (!z) {
                                    z = true;
                                }
                            }
                            iX = iX2;
                        }
                        this.b = arrayAsSequence.g;
                        AbstractJsonLexer.q(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6);
                        throw null;
                    }
                }
                if (c2 == '/') {
                    while (true) {
                        if (iX != -1) {
                            int iY = StringsKt.y(arrayAsSequence, '\n', iX2, 4);
                            if (iY != -1) {
                                pair = new Pair(Integer.valueOf(iY + 1), Boolean.TRUE);
                                break;
                            }
                            iX2 = x(arrayAsSequence.g);
                            iX = iX2;
                        } else {
                            pair = new Pair(-1, Boolean.TRUE);
                            break;
                        }
                    }
                } else {
                    pair = new Pair(Integer.valueOf(iX), Boolean.FALSE);
                }
                iX = ((Number) pair.f).intValue();
                if (!((Boolean) pair.g).booleanValue()) {
                    break;
                }
            }
        }
        this.b = iX;
        return iX;
    }
}
