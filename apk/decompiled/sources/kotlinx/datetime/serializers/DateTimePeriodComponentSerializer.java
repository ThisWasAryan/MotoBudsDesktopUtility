package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.DateTimePeriod;
import kotlinx.datetime.DateTimePeriodKt;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/serializers/DateTimePeriodComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/DateTimePeriod;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DateTimePeriodComponentSerializer implements KSerializer<DateTimePeriod> {
    public static final SerialDescriptorImpl a = SerialDescriptorsKt.b("kotlinx.datetime.DateTimePeriod", new SerialDescriptor[0], DateTimePeriodComponentSerializer$descriptor$1.g);

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptorImpl);
        int iM = 0;
        int iM2 = 0;
        int iM3 = 0;
        int iM4 = 0;
        int iM5 = 0;
        int iM6 = 0;
        long jI = 0;
        while (true) {
            int iV = compositeDecoderC.v(serialDescriptorImpl);
            switch (iV) {
                case -1:
                    DateTimePeriod dateTimePeriodA = DateTimePeriodKt.a(iM, iM2, iM3, iM4, iM5, iM6, jI);
                    compositeDecoderC.b(serialDescriptorImpl);
                    return dateTimePeriodA;
                case 0:
                    iM = compositeDecoderC.m(serialDescriptorImpl, 0);
                    break;
                case 1:
                    iM2 = compositeDecoderC.m(serialDescriptorImpl, 1);
                    break;
                case 2:
                    iM3 = compositeDecoderC.m(serialDescriptorImpl, 2);
                    break;
                case 3:
                    iM4 = compositeDecoderC.m(serialDescriptorImpl, 3);
                    break;
                case 4:
                    iM5 = compositeDecoderC.m(serialDescriptorImpl, 4);
                    break;
                case 5:
                    iM6 = compositeDecoderC.m(serialDescriptorImpl, 5);
                    break;
                case 6:
                    jI = compositeDecoderC.i(serialDescriptorImpl, 6);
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
        DateTimePeriod dateTimePeriod = (DateTimePeriod) obj;
        dateTimePeriod.getClass();
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptorImpl);
        if (dateTimePeriod.i() != 0) {
            compositeEncoderC.n(0, dateTimePeriod.i(), serialDescriptorImpl);
        }
        if (dateTimePeriod.d() != 0) {
            compositeEncoderC.n(1, dateTimePeriod.d(), serialDescriptorImpl);
        }
        if (dateTimePeriod.getB() != 0) {
            compositeEncoderC.n(2, dateTimePeriod.getB(), serialDescriptorImpl);
        }
        if (dateTimePeriod.b() != 0) {
            compositeEncoderC.n(3, dateTimePeriod.b(), serialDescriptorImpl);
        }
        if (dateTimePeriod.c() != 0) {
            compositeEncoderC.n(4, dateTimePeriod.c(), serialDescriptorImpl);
        }
        if (dateTimePeriod.f() != 0) {
            compositeEncoderC.n(5, dateTimePeriod.f(), serialDescriptorImpl);
        }
        if (dateTimePeriod.e() != 0) {
            compositeEncoderC.D(serialDescriptorImpl, 6, dateTimePeriod.e());
        }
        compositeEncoderC.b(serialDescriptorImpl);
    }
}
