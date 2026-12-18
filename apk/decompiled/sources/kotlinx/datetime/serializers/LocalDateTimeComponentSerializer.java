package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/serializers/LocalDateTimeComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/LocalDateTime;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LocalDateTimeComponentSerializer implements KSerializer<LocalDateTime> {
    public static final SerialDescriptorImpl a = SerialDescriptorsKt.b("kotlinx.datetime.LocalDateTime", new SerialDescriptor[0], LocalDateTimeComponentSerializer$descriptor$1.g);

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptorImpl);
        String str = serialDescriptorImpl.a;
        Integer numValueOf = null;
        Short shValueOf = null;
        Short shValueOf2 = null;
        Short shValueOf3 = null;
        Short shValueOf4 = null;
        short sU = 0;
        int iM = 0;
        while (true) {
            int iV = compositeDecoderC.v(serialDescriptorImpl);
            switch (iV) {
                case -1:
                    if (numValueOf == null) {
                        throw new MissingFieldException("year", str);
                    }
                    if (shValueOf == null) {
                        throw new MissingFieldException("month", str);
                    }
                    if (shValueOf2 == null) {
                        throw new MissingFieldException("day", str);
                    }
                    if (shValueOf3 == null) {
                        throw new MissingFieldException("hour", str);
                    }
                    if (shValueOf4 == null) {
                        throw new MissingFieldException("minute", str);
                    }
                    LocalDateTime localDateTime = new LocalDateTime(numValueOf.intValue(), shValueOf.shortValue(), shValueOf2.shortValue(), shValueOf3.shortValue(), shValueOf4.shortValue(), sU, iM);
                    compositeDecoderC.b(serialDescriptorImpl);
                    return localDateTime;
                case 0:
                    numValueOf = Integer.valueOf(compositeDecoderC.m(serialDescriptorImpl, 0));
                    break;
                case 1:
                    shValueOf = Short.valueOf(compositeDecoderC.u(serialDescriptorImpl, 1));
                    break;
                case 2:
                    shValueOf2 = Short.valueOf(compositeDecoderC.u(serialDescriptorImpl, 2));
                    break;
                case 3:
                    shValueOf3 = Short.valueOf(compositeDecoderC.u(serialDescriptorImpl, 3));
                    break;
                case 4:
                    shValueOf4 = Short.valueOf(compositeDecoderC.u(serialDescriptorImpl, 4));
                    break;
                case 5:
                    sU = compositeDecoderC.u(serialDescriptorImpl, 5);
                    break;
                case 6:
                    iM = compositeDecoderC.m(serialDescriptorImpl, 6);
                    break;
                default:
                    throw new SerializationException(wa.e(iV, "Unexpected index: "));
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
        LocalDateTime localDateTime = (LocalDateTime) obj;
        localDateTime.getClass();
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptorImpl);
        java.time.LocalDateTime localDateTime2 = localDateTime.f;
        compositeEncoderC.n(0, localDateTime2.getYear(), serialDescriptorImpl);
        compositeEncoderC.A(serialDescriptorImpl, 1, (short) localDateTime2.getMonthValue());
        compositeEncoderC.A(serialDescriptorImpl, 2, (short) localDateTime2.getDayOfMonth());
        compositeEncoderC.A(serialDescriptorImpl, 3, (short) localDateTime2.getHour());
        compositeEncoderC.A(serialDescriptorImpl, 4, (short) localDateTime2.getMinute());
        if (localDateTime2.getSecond() != 0 || localDateTime2.getNano() != 0) {
            compositeEncoderC.A(serialDescriptorImpl, 5, (short) localDateTime2.getSecond());
            if (localDateTime2.getNano() != 0) {
                compositeEncoderC.n(6, localDateTime2.getNano(), serialDescriptorImpl);
            }
        }
        compositeEncoderC.b(serialDescriptorImpl);
    }
}
