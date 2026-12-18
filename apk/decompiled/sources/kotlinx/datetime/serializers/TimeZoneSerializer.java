package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.datetime.TimeZone;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PrimitiveSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/serializers/TimeZoneSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/TimeZone;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class TimeZoneSerializer implements KSerializer<TimeZone> {
    public static final TimeZoneSerializer a = new TimeZoneSerializer();
    public static final PrimitiveSerialDescriptor b = SerialDescriptorsKt.a("kotlinx.datetime.TimeZone");

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        TimeZone.Companion companion = TimeZone.INSTANCE;
        String strO = decoder.o();
        companion.getClass();
        return TimeZone.Companion.a(strO);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        TimeZone timeZone = (TimeZone) obj;
        timeZone.getClass();
        String id = timeZone.a.getId();
        id.getClass();
        encoder.F(id);
    }
}
