package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.LocalDate;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/serializers/LocalDateComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/LocalDate;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LocalDateComponentSerializer implements KSerializer<LocalDate> {
    public static final SerialDescriptorImpl a = SerialDescriptorsKt.b("kotlinx.datetime.LocalDate", new SerialDescriptor[0], LocalDateComponentSerializer$descriptor$1.g);

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptorImpl);
        String str = serialDescriptorImpl.a;
        Integer numValueOf = null;
        Short shValueOf = null;
        Short shValueOf2 = null;
        while (true) {
            int iV = compositeDecoderC.v(serialDescriptorImpl);
            if (iV == -1) {
                if (numValueOf == null) {
                    throw new MissingFieldException("year", str);
                }
                if (shValueOf == null) {
                    throw new MissingFieldException("month", str);
                }
                if (shValueOf2 == null) {
                    throw new MissingFieldException("day", str);
                }
                LocalDate localDate = new LocalDate(numValueOf.intValue(), shValueOf.shortValue(), shValueOf2.shortValue());
                compositeDecoderC.b(serialDescriptorImpl);
                return localDate;
            }
            if (iV == 0) {
                numValueOf = Integer.valueOf(compositeDecoderC.m(serialDescriptorImpl, 0));
            } else if (iV == 1) {
                shValueOf = Short.valueOf(compositeDecoderC.u(serialDescriptorImpl, 1));
            } else {
                if (iV != 2) {
                    DateTimeUnitSerializersKt.a(iV);
                    throw null;
                }
                shValueOf2 = Short.valueOf(compositeDecoderC.u(serialDescriptorImpl, 2));
            }
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return a;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        LocalDate localDate = (LocalDate) obj;
        localDate.getClass();
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptorImpl);
        java.time.LocalDate localDate2 = localDate.f;
        compositeEncoderC.n(0, localDate2.getYear(), serialDescriptorImpl);
        compositeEncoderC.A(serialDescriptorImpl, 1, (short) localDate2.getMonthValue());
        compositeEncoderC.A(serialDescriptorImpl, 2, (short) localDate2.getDayOfMonth());
        compositeEncoderC.b(serialDescriptorImpl);
    }
}
