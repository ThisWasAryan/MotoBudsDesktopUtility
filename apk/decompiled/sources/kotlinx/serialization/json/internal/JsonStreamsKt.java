package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.y5;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.Sequence;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.DecodeSequenceMode;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class JsonStreamsKt {
    public static final ConstrainedOnceSequence a(Json json, JavaStreamSerialReader javaStreamSerialReader, DeserializationStrategy deserializationStrategy, DecodeSequenceMode decodeSequenceMode) {
        DecodeSequenceMode decodeSequenceMode2;
        final Iterator jsonIteratorWsSeparated;
        json.getClass();
        ReaderJsonLexer readerJsonLexer = new ReaderJsonLexer(javaStreamSerialReader, new char[16384], json.a);
        int iOrdinal = decodeSequenceMode.ordinal();
        if (iOrdinal == 0) {
            decodeSequenceMode2 = DecodeSequenceMode.f;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                y5.d();
                return null;
            }
            if (readerJsonLexer.v() == 8) {
                readerJsonLexer.g((byte) 8);
                decodeSequenceMode2 = DecodeSequenceMode.g;
            } else {
                decodeSequenceMode2 = DecodeSequenceMode.f;
            }
        } else {
            if (readerJsonLexer.v() != 8) {
                String strB = AbstractJsonLexerKt.b((byte) 8);
                int i = readerJsonLexer.b;
                int i2 = i > 0 ? i - 1 : i;
                ArrayAsSequence arrayAsSequence = readerJsonLexer.h;
                AbstractJsonLexer.q(readerJsonLexer, e3.m("Expected ", strB, ", but had '", (i == arrayAsSequence.g || i2 < 0) ? "EOF" : String.valueOf(arrayAsSequence.f[i2]), "' instead"), i2, null, 4);
                throw null;
            }
            readerJsonLexer.g((byte) 8);
            decodeSequenceMode2 = DecodeSequenceMode.g;
        }
        int iOrdinal2 = decodeSequenceMode2.ordinal();
        if (iOrdinal2 == 0) {
            jsonIteratorWsSeparated = new JsonIteratorWsSeparated(json, readerJsonLexer, deserializationStrategy);
        } else {
            if (iOrdinal2 != 1) {
                if (iOrdinal2 != 2) {
                    y5.d();
                    return null;
                }
                j.m("AbstractJsonLexer.determineFormat must be called beforehand.");
                return null;
            }
            jsonIteratorWsSeparated = new JsonIteratorArrayWrapped(json, readerJsonLexer, deserializationStrategy);
        }
        return new ConstrainedOnceSequence(new Sequence<Object>() { // from class: kotlinx.serialization.json.internal.JsonStreamsKt$decodeToSequenceByReader$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            /* JADX INFO: renamed from: iterator, reason: from getter */
            public final Iterator getA() {
                return jsonIteratorWsSeparated;
            }
        });
    }
}
