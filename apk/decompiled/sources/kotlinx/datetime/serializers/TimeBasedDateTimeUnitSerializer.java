package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/serializers/TimeBasedDateTimeUnitSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/DateTimeUnit$TimeBased;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TimeBasedDateTimeUnitSerializer implements KSerializer<DateTimeUnit.TimeBased> {
    public static final TimeBasedDateTimeUnitSerializer a = new TimeBasedDateTimeUnitSerializer();
    public static final Lazy b = LazyKt.a(LazyThreadSafetyMode.f, TimeBasedDateTimeUnitSerializer$descriptor$2.g);

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor b2 = getB();
        CompositeDecoder compositeDecoderC = decoder.c(b2);
        long jI = 0;
        boolean z = false;
        while (true) {
            TimeBasedDateTimeUnitSerializer timeBasedDateTimeUnitSerializer = a;
            int iV = compositeDecoderC.v(timeBasedDateTimeUnitSerializer.getB());
            if (iV == -1) {
                compositeDecoderC.b(b2);
                if (z) {
                    return new DateTimeUnit.TimeBased(jI);
                }
                throw new MissingFieldException("nanoseconds", getB().getA());
            }
            if (iV != 0) {
                DateTimeUnitSerializersKt.a(iV);
                throw null;
            }
            jI = compositeDecoderC.i(timeBasedDateTimeUnitSerializer.getB(), 0);
            z = true;
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return (SerialDescriptor) b.getValue();
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        DateTimeUnit.TimeBased timeBased = (DateTimeUnit.TimeBased) obj;
        timeBased.getClass();
        SerialDescriptor b2 = getB();
        CompositeEncoder compositeEncoderC = encoder.c(b2);
        compositeEncoderC.D(a.getB(), 0, timeBased.a);
        compositeEncoderC.b(b2);
    }
}
