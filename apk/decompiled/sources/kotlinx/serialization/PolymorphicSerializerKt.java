package kotlinx.serialization;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.AbstractPolymorphicSerializerKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class PolymorphicSerializerKt {
    public static final DeserializationStrategy a(AbstractPolymorphicSerializer abstractPolymorphicSerializer, CompositeDecoder compositeDecoder, String str) {
        abstractPolymorphicSerializer.getClass();
        DeserializationStrategy deserializationStrategyA = abstractPolymorphicSerializer.a(compositeDecoder, str);
        if (deserializationStrategyA != null) {
            return deserializationStrategyA;
        }
        AbstractPolymorphicSerializerKt.a(str, abstractPolymorphicSerializer.getA());
        throw null;
    }

    public static final SerializationStrategy b(AbstractPolymorphicSerializer abstractPolymorphicSerializer, Encoder encoder, Object obj) {
        abstractPolymorphicSerializer.getClass();
        obj.getClass();
        SerializationStrategy serializationStrategyB = abstractPolymorphicSerializer.b(encoder, obj);
        if (serializationStrategyB != null) {
            return serializationStrategyB;
        }
        ClassReference classReferenceA = Reflection.a(obj.getClass());
        KClass a = abstractPolymorphicSerializer.getA();
        a.getClass();
        String strJ = classReferenceA.j();
        if (strJ == null) {
            strJ = String.valueOf(classReferenceA);
        }
        AbstractPolymorphicSerializerKt.a(strJ, a);
        throw null;
    }
}
