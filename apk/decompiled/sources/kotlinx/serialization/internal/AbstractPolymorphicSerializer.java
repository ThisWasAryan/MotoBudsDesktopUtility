package kotlinx.serialization.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;", "", "T", "Lkotlinx/serialization/KSerializer;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@InternalSerializationApi
@SourceDebugExtension
public abstract class AbstractPolymorphicSerializer<T> implements KSerializer<T> {
    public DeserializationStrategy a(CompositeDecoder compositeDecoder, String str) {
        return compositeDecoder.getB().d(str, getA());
    }

    public SerializationStrategy b(Encoder encoder, Object obj) {
        obj.getClass();
        return encoder.getE().e(getA(), obj);
    }

    /* JADX INFO: renamed from: c */
    public abstract KClass getA();

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor b = getB();
        CompositeDecoder compositeDecoderC = decoder.c(b);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object objN = null;
        while (true) {
            int iV = compositeDecoderC.v(getB());
            if (iV == -1) {
                if (objN != null) {
                    compositeDecoderC.b(b);
                    return objN;
                }
                h9.w((String) objectRef.f, "Polymorphic value has not been read for class ");
                return null;
            }
            if (iV != 0) {
                Object obj = objectRef.f;
                if (iV != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    String str = (String) obj;
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb.append(str);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(iV);
                    throw new SerializationException(sb.toString());
                }
                if (obj == null) {
                    j.x("Cannot read polymorphic value before its type token");
                    return null;
                }
                objectRef.f = obj;
                objN = compositeDecoderC.n(getB(), iV, PolymorphicSerializerKt.a(this, compositeDecoderC, (String) obj), null);
            } else {
                objectRef.f = compositeDecoderC.r(getB(), iV);
            }
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        obj.getClass();
        SerializationStrategy serializationStrategyB = PolymorphicSerializerKt.b(this, encoder, obj);
        SerialDescriptor b = getB();
        CompositeEncoder compositeEncoderC = encoder.c(b);
        compositeEncoderC.t(getB(), 0, serializationStrategyB.getB().getA());
        compositeEncoderC.y(getB(), 1, serializationStrategyB, obj);
        compositeEncoderC.b(b);
    }
}
