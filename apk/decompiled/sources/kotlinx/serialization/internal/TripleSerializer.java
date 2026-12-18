package kotlinx.serialization.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.d8;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Triple;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00050\u0004¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/internal/TripleSerializer;", "A", "B", "C", "Lkotlinx/serialization/KSerializer;", "Lkotlin/Triple;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@PublishedApi
public final class TripleSerializer<A, B, C> implements KSerializer<Triple<? extends A, ? extends B, ? extends C>> {
    public final KSerializer a;
    public final KSerializer b;
    public final KSerializer c;
    public final SerialDescriptorImpl d = SerialDescriptorsKt.b("kotlin.Triple", new SerialDescriptor[0], new d8(26, this));

    public TripleSerializer(KSerializer kSerializer, KSerializer kSerializer2, KSerializer kSerializer3) {
        this.a = kSerializer;
        this.b = kSerializer2;
        this.c = kSerializer3;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptorImpl serialDescriptorImpl = this.d;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptorImpl);
        Object obj = TuplesKt.a;
        Object objN = obj;
        Object objN2 = objN;
        Object objN3 = objN2;
        while (true) {
            int iV = compositeDecoderC.v(serialDescriptorImpl);
            if (iV == -1) {
                compositeDecoderC.b(serialDescriptorImpl);
                if (objN == obj) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objN2 == obj) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objN3 != obj) {
                    return new Triple(objN, objN2, objN3);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iV == 0) {
                objN = compositeDecoderC.n(serialDescriptorImpl, 0, this.a, null);
            } else if (iV == 1) {
                objN2 = compositeDecoderC.n(serialDescriptorImpl, 1, this.b, null);
            } else {
                if (iV != 2) {
                    throw new SerializationException(wa.e(iV, "Unexpected index "));
                }
                objN3 = compositeDecoderC.n(serialDescriptorImpl, 2, this.c, null);
            }
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return this.d;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        Triple triple = (Triple) obj;
        triple.getClass();
        SerialDescriptorImpl serialDescriptorImpl = this.d;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptorImpl);
        compositeEncoderC.y(serialDescriptorImpl, 0, this.a, triple.f);
        compositeEncoderC.y(serialDescriptorImpl, 1, this.b, triple.g);
        compositeEncoderC.y(serialDescriptorImpl, 2, this.c, triple.h);
        compositeEncoderC.b(serialDescriptorImpl);
    }
}
