package kotlinx.serialization.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/serialization/internal/KeyValueSerializer;", "K", "V", "R", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/internal/MapEntrySerializer;", "Lkotlinx/serialization/internal/PairSerializer;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@PublishedApi
@SourceDebugExtension
public abstract class KeyValueSerializer<K, V, R> implements KSerializer<R> {
    public final KSerializer a;
    public final KSerializer b;

    public KeyValueSerializer(KSerializer kSerializer, KSerializer kSerializer2) {
        this.a = kSerializer;
        this.b = kSerializer2;
    }

    public abstract Object a(Object obj);

    public abstract Object b(Object obj);

    public abstract Object c(Object obj, Object obj2);

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor b = getB();
        CompositeDecoder compositeDecoderC = decoder.c(b);
        Object obj = TuplesKt.a;
        Object objN = obj;
        Object objN2 = objN;
        while (true) {
            int iV = compositeDecoderC.v(getB());
            if (iV == -1) {
                if (objN == obj) {
                    throw new SerializationException("Element 'key' is missing");
                }
                if (objN2 == obj) {
                    throw new SerializationException("Element 'value' is missing");
                }
                Object objC = c(objN, objN2);
                compositeDecoderC.b(b);
                return objC;
            }
            if (iV == 0) {
                objN = compositeDecoderC.n(getB(), 0, this.a, null);
            } else {
                if (iV != 1) {
                    throw new SerializationException(wa.e(iV, "Invalid index: "));
                }
                objN2 = compositeDecoderC.n(getB(), 1, this.b, null);
            }
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        CompositeEncoder compositeEncoderC = encoder.c(getB());
        compositeEncoderC.y(getB(), 0, this.a, a(obj));
        compositeEncoderC.y(getB(), 1, this.b, b(obj));
        compositeEncoderC.b(getB());
    }
}
