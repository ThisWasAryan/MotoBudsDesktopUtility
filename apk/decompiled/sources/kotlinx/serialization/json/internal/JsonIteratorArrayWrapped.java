package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/serialization/json/internal/JsonIteratorArrayWrapped;", "T", "", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class JsonIteratorArrayWrapped<T> implements Iterator<T>, KMappedMarker {
    public final Json f;
    public final ReaderJsonLexer g;
    public final DeserializationStrategy h;
    public boolean i = true;
    public boolean j;

    public JsonIteratorArrayWrapped(Json json, ReaderJsonLexer readerJsonLexer, DeserializationStrategy deserializationStrategy) {
        this.f = json;
        this.g = readerJsonLexer;
        this.h = deserializationStrategy;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.j) {
            return false;
        }
        ReaderJsonLexer readerJsonLexer = this.g;
        if (readerJsonLexer.v() == 9) {
            this.j = true;
            readerJsonLexer.g((byte) 9);
            if (readerJsonLexer.v() == 10) {
                return false;
            }
            if (readerJsonLexer.v() != 8) {
                readerJsonLexer.o();
                return false;
            }
            AbstractJsonLexer.q(readerJsonLexer, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6);
            throw null;
        }
        if (readerJsonLexer.v() != 10 || this.j) {
            return true;
        }
        String strB = AbstractJsonLexerKt.b((byte) 9);
        int i = readerJsonLexer.b;
        int i2 = i > 0 ? i - 1 : i;
        ArrayAsSequence arrayAsSequence = readerJsonLexer.h;
        AbstractJsonLexer.q(readerJsonLexer, e3.m("Expected ", strB, ", but had '", (i == arrayAsSequence.g || i2 < 0) ? "EOF" : String.valueOf(arrayAsSequence.f[i2]), "' instead"), i2, null, 4);
        throw null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        boolean z = this.i;
        ReaderJsonLexer readerJsonLexer = this.g;
        if (z) {
            this.i = false;
        } else {
            readerJsonLexer.h(',');
        }
        WriteMode writeMode = WriteMode.OBJ;
        DeserializationStrategy deserializationStrategy = this.h;
        return new StreamingJsonDecoder(this.f, writeMode, readerJsonLexer, deserializationStrategy.getB(), null).z(deserializationStrategy);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
