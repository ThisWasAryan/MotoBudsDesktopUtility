package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.LocalTime;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/serializers/LocalTimeComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/LocalTime;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LocalTimeComponentSerializer implements KSerializer<LocalTime> {
    public static final SerialDescriptorImpl a = SerialDescriptorsKt.b("kotlinx.datetime.LocalTime", new SerialDescriptor[0], LocalTimeComponentSerializer$descriptor$1.g);

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptorImpl);
        String str = serialDescriptorImpl.a;
        Short shValueOf = null;
        Short shValueOf2 = null;
        short sU = 0;
        int iM = 0;
        while (true) {
            int iV = compositeDecoderC.v(serialDescriptorImpl);
            if (iV == -1) {
                if (shValueOf == null) {
                    throw new MissingFieldException("hour", str);
                }
                if (shValueOf2 == null) {
                    throw new MissingFieldException("minute", str);
                }
                LocalTime localTime = new LocalTime(shValueOf.shortValue(), shValueOf2.shortValue(), sU, iM);
                compositeDecoderC.b(serialDescriptorImpl);
                return localTime;
            }
            if (iV == 0) {
                shValueOf = Short.valueOf(compositeDecoderC.u(serialDescriptorImpl, 0));
            } else if (iV == 1) {
                shValueOf2 = Short.valueOf(compositeDecoderC.u(serialDescriptorImpl, 1));
            } else if (iV == 2) {
                sU = compositeDecoderC.u(serialDescriptorImpl, 2);
            } else {
                if (iV != 3) {
                    throw new SerializationException(wa.e(iV, "Unexpected index: "));
                }
                iM = compositeDecoderC.m(serialDescriptorImpl, 3);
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
        LocalTime localTime = (LocalTime) obj;
        localTime.getClass();
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptorImpl);
        java.time.LocalTime localTime2 = localTime.f;
        compositeEncoderC.A(serialDescriptorImpl, 0, (short) localTime2.getHour());
        compositeEncoderC.A(serialDescriptorImpl, 1, (short) localTime2.getMinute());
        if (localTime2.getSecond() != 0 || localTime2.getNano() != 0) {
            compositeEncoderC.A(serialDescriptorImpl, 2, (short) localTime2.getSecond());
            if (localTime2.getNano() != 0) {
                compositeEncoderC.n(3, localTime2.getNano(), serialDescriptorImpl);
            }
        }
        compositeEncoderC.b(serialDescriptorImpl);
    }
}
