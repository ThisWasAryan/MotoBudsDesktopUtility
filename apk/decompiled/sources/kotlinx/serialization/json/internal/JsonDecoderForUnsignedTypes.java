package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.UStringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class JsonDecoderForUnsignedTypes extends AbstractDecoder {
    public final AbstractJsonLexer a;
    public final SerializersModule b;

    public JsonDecoderForUnsignedTypes(AbstractJsonLexer abstractJsonLexer, Json json) {
        json.getClass();
        this.a = abstractJsonLexer;
        this.b = json.b;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final byte A() {
        AbstractJsonLexer abstractJsonLexer = this.a;
        String strL = abstractJsonLexer.l();
        try {
            return UStringsKt.b(strL);
        } catch (IllegalArgumentException unused) {
            AbstractJsonLexer.q(abstractJsonLexer, wa.c('\'', "Failed to parse type 'UByte' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final short B() {
        AbstractJsonLexer abstractJsonLexer = this.a;
        String strL = abstractJsonLexer.l();
        try {
            return UStringsKt.g(strL);
        } catch (IllegalArgumentException unused) {
            AbstractJsonLexer.q(abstractJsonLexer, wa.c('\'', "Failed to parse type 'UShort' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: a, reason: from getter */
    public final SerializersModule getB() {
        return this.b;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final int l() {
        AbstractJsonLexer abstractJsonLexer = this.a;
        String strL = abstractJsonLexer.l();
        try {
            return UStringsKt.c(strL);
        } catch (IllegalArgumentException unused) {
            AbstractJsonLexer.q(abstractJsonLexer, wa.c('\'', "Failed to parse type 'UInt' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final long p() {
        AbstractJsonLexer abstractJsonLexer = this.a;
        String strL = abstractJsonLexer.l();
        try {
            return UStringsKt.e(strL);
        } catch (IllegalArgumentException unused) {
            AbstractJsonLexer.q(abstractJsonLexer, wa.c('\'', "Failed to parse type 'ULong' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int v(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        throw new IllegalStateException("unsupported");
    }
}
