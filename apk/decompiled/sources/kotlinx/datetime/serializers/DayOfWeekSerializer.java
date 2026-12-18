package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.time.DayOfWeek;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.EnumSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/serializers/DayOfWeekSerializer;", "Lkotlinx/serialization/KSerializer;", "Ljava/time/DayOfWeek;", "Lkotlinx/datetime/DayOfWeek;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class DayOfWeekSerializer implements KSerializer<DayOfWeek> {
    public final /* synthetic */ EnumSerializer a;

    static {
        new DayOfWeekSerializer();
    }

    public DayOfWeekSerializer() {
        DayOfWeek[] dayOfWeekArrValues = DayOfWeek.values();
        dayOfWeekArrValues.getClass();
        this.a = new EnumSerializer("kotlinx.datetime.DayOfWeek", dayOfWeekArrValues);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        return (DayOfWeek) this.a.deserialize(decoder);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.a.getDescriptor();
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        DayOfWeek dayOfWeek = (DayOfWeek) obj;
        dayOfWeek.getClass();
        this.a.serialize(encoder, dayOfWeek);
    }
}
