package kotlinx.datetime.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.internal.LongSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class TimeBasedDateTimeUnitSerializer$descriptor$2 extends Lambda implements Function0<SerialDescriptor> {
    public static final TimeBasedDateTimeUnitSerializer$descriptor$2 g = new TimeBasedDateTimeUnitSerializer$descriptor$2(0);

    /* JADX INFO: renamed from: kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer$descriptor$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    final class AnonymousClass1 extends Lambda implements Function1<ClassSerialDescriptorBuilder, Unit> {
        public static final AnonymousClass1 g = new AnonymousClass1(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            ClassSerialDescriptorBuilder classSerialDescriptorBuilder = (ClassSerialDescriptorBuilder) obj;
            classSerialDescriptorBuilder.getClass();
            LongSerializer longSerializer = LongSerializer.a;
            classSerialDescriptorBuilder.a("nanoseconds", LongSerializer.b, false);
            return Unit.a;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return SerialDescriptorsKt.b("kotlinx.datetime.TimeBased", new SerialDescriptor[0], AnonymousClass1.g);
    }
}
