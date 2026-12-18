package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PrimitiveSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DateTimePeriodComponentSerializer$descriptor$1 extends Lambda implements Function1<ClassSerialDescriptorBuilder, Unit> {
    public static final DateTimePeriodComponentSerializer$descriptor$1 g = new DateTimePeriodComponentSerializer$descriptor$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = (ClassSerialDescriptorBuilder) obj;
        classSerialDescriptorBuilder.getClass();
        IntSerializer intSerializer = IntSerializer.a;
        PrimitiveSerialDescriptor primitiveSerialDescriptor = IntSerializer.b;
        classSerialDescriptorBuilder.a("years", primitiveSerialDescriptor, true);
        classSerialDescriptorBuilder.a("months", primitiveSerialDescriptor, true);
        classSerialDescriptorBuilder.a("days", primitiveSerialDescriptor, true);
        classSerialDescriptorBuilder.a("hours", primitiveSerialDescriptor, true);
        classSerialDescriptorBuilder.a("minutes", primitiveSerialDescriptor, true);
        classSerialDescriptorBuilder.a("seconds", primitiveSerialDescriptor, true);
        LongSerializer longSerializer = LongSerializer.a;
        classSerialDescriptorBuilder.a("nanoseconds", LongSerializer.b, true);
        return Unit.a;
    }
}
