package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.time.format.DateTimeFormatter;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.datetime.UtcOffset;
import kotlinx.datetime.UtcOffsetJvmKt;
import kotlinx.datetime.format.UtcOffsetFormat;
import kotlinx.datetime.format.UtcOffsetFormatKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PrimitiveSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/serializers/UtcOffsetSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/UtcOffset;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class UtcOffsetSerializer implements KSerializer<UtcOffset> {
    public static final UtcOffsetSerializer a = new UtcOffsetSerializer();
    public static final PrimitiveSerialDescriptor b = SerialDescriptorsKt.a("kotlinx.datetime.UtcOffset");

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        UtcOffset.Companion companion = UtcOffset.INSTANCE;
        String strO = decoder.o();
        Lazy lazy = UtcOffsetFormatKt.a;
        UtcOffsetFormat utcOffsetFormat = (UtcOffsetFormat) lazy.getValue();
        companion.getClass();
        strO.getClass();
        utcOffsetFormat.getClass();
        if (utcOffsetFormat == ((UtcOffsetFormat) lazy.getValue())) {
            DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) UtcOffsetJvmKt.a.getValue();
            dateTimeFormatter.getClass();
            return UtcOffsetJvmKt.a(strO, dateTimeFormatter);
        }
        if (utcOffsetFormat == ((UtcOffsetFormat) UtcOffsetFormatKt.b.getValue())) {
            DateTimeFormatter dateTimeFormatter2 = (DateTimeFormatter) UtcOffsetJvmKt.b.getValue();
            dateTimeFormatter2.getClass();
            return UtcOffsetJvmKt.a(strO, dateTimeFormatter2);
        }
        if (utcOffsetFormat != ((UtcOffsetFormat) UtcOffsetFormatKt.c.getValue())) {
            return (UtcOffset) utcOffsetFormat.parse(strO);
        }
        DateTimeFormatter dateTimeFormatter3 = (DateTimeFormatter) UtcOffsetJvmKt.c.getValue();
        dateTimeFormatter3.getClass();
        return UtcOffsetJvmKt.a(strO, dateTimeFormatter3);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        UtcOffset utcOffset = (UtcOffset) obj;
        utcOffset.getClass();
        encoder.F(utcOffset.toString());
    }
}
