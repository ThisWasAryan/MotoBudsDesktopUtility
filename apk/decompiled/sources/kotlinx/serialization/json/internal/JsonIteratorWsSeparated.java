package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/serialization/json/internal/JsonIteratorWsSeparated;", "T", "", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class JsonIteratorWsSeparated<T> implements Iterator<T>, KMappedMarker {
    public final Json f;
    public final ReaderJsonLexer g;
    public final DeserializationStrategy h;

    public JsonIteratorWsSeparated(Json json, ReaderJsonLexer readerJsonLexer, DeserializationStrategy deserializationStrategy) {
        this.f = json;
        this.g = readerJsonLexer;
        this.h = deserializationStrategy;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.g.v() != 10;
    }

    @Override // java.util.Iterator
    public final Object next() {
        WriteMode writeMode = WriteMode.OBJ;
        DeserializationStrategy deserializationStrategy = this.h;
        return new StreamingJsonDecoder(this.f, writeMode, this.g, deserializationStrategy.getB(), null).z(deserializationStrategy);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
