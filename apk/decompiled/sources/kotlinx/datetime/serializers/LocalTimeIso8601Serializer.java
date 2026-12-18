package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.time.format.DateTimeParseException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.format.LocalTimeFormat;
import kotlinx.datetime.format.LocalTimeFormatKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PrimitiveSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/serializers/LocalTimeIso8601Serializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/LocalTime;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class LocalTimeIso8601Serializer implements KSerializer<LocalTime> {
    public static final LocalTimeIso8601Serializer a = new LocalTimeIso8601Serializer();
    public static final PrimitiveSerialDescriptor b = SerialDescriptorsKt.a("kotlinx.datetime.LocalTime");

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        LocalTime.Companion companion = LocalTime.INSTANCE;
        String strO = decoder.o();
        Lazy lazy = LocalTimeFormatKt.a;
        LocalTimeFormat localTimeFormat = (LocalTimeFormat) lazy.getValue();
        companion.getClass();
        strO.getClass();
        localTimeFormat.getClass();
        if (localTimeFormat != ((LocalTimeFormat) lazy.getValue())) {
            return (LocalTime) localTimeFormat.parse(strO);
        }
        try {
            return new LocalTime(java.time.LocalTime.parse(strO));
        } catch (DateTimeParseException e) {
            throw new DateTimeFormatException(e);
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        LocalTime localTime = (LocalTime) obj;
        localTime.getClass();
        encoder.F(localTime.toString());
    }
}
