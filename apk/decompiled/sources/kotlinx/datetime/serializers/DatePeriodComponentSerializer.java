package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.DatePeriod;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/serializers/DatePeriodComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/DatePeriod;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DatePeriodComponentSerializer implements KSerializer<DatePeriod> {
    public static final SerialDescriptorImpl a = SerialDescriptorsKt.b("kotlinx.datetime.DatePeriod", new SerialDescriptor[0], DatePeriodComponentSerializer$descriptor$1.g);

    public static void a(long j, String str) {
        if (j == 0) {
            return;
        }
        throw new SerializationException("DatePeriod should have non-date components be zero, but got " + j + " in '" + str + '\'');
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptorImpl);
        int iM = 0;
        int iM2 = 0;
        int iM3 = 0;
        while (true) {
            int iV = compositeDecoderC.v(serialDescriptorImpl);
            switch (iV) {
                case -1:
                    DatePeriod datePeriod = new DatePeriod(DateTimePeriodKt.b(iM, iM2), iM3);
                    compositeDecoderC.b(serialDescriptorImpl);
                    return datePeriod;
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
                    a(compositeDecoderC.m(serialDescriptorImpl, 3), "hours");
                    break;
                case 4:
                    a(compositeDecoderC.m(serialDescriptorImpl, 4), "minutes");
                    break;
                case 5:
                    a(compositeDecoderC.m(serialDescriptorImpl, 5), "seconds");
                    break;
                case 6:
                    a(compositeDecoderC.i(serialDescriptorImpl, 6), "nanoseconds");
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
        DatePeriod datePeriod = (DatePeriod) obj;
        datePeriod.getClass();
        SerialDescriptorImpl serialDescriptorImpl = a;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptorImpl);
        if (datePeriod.i() != 0) {
            compositeEncoderC.n(0, datePeriod.i(), DateTimePeriodComponentSerializer.a);
        }
        if (datePeriod.d() != 0) {
            compositeEncoderC.n(1, datePeriod.d(), DateTimePeriodComponentSerializer.a);
        }
        int i = datePeriod.b;
        if (i != 0) {
            compositeEncoderC.n(2, i, DateTimePeriodComponentSerializer.a);
        }
        compositeEncoderC.b(serialDescriptorImpl);
    }
}
