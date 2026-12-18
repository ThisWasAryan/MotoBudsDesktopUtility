package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.ContextAwareKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WriteModeKt {
    public static final SerialDescriptor a(SerialDescriptor serialDescriptor, SerializersModule serializersModule) {
        SerialDescriptor serialDescriptorA;
        KSerializer kSerializerB;
        serialDescriptor.getClass();
        serializersModule.getClass();
        if (!Intrinsics.a(serialDescriptor.getB(), SerialKind.CONTEXTUAL.a)) {
            return serialDescriptor.getL() ? a(serialDescriptor.j(0), serializersModule) : serialDescriptor;
        }
        KClass kClassA = ContextAwareKt.a(serialDescriptor);
        SerialDescriptor b = null;
        if (kClassA != null && (kSerializerB = serializersModule.b(kClassA, EmptyList.f)) != null) {
            b = kSerializerB.getB();
        }
        return (b == null || (serialDescriptorA = a(b, serializersModule)) == null) ? serialDescriptor : serialDescriptorA;
    }

    public static final WriteMode b(SerialDescriptor serialDescriptor, Json json) {
        json.getClass();
        serialDescriptor.getClass();
        SerialKind b = serialDescriptor.getB();
        if (b instanceof PolymorphicKind) {
            return WriteMode.POLY_OBJ;
        }
        if (Intrinsics.a(b, StructureKind.LIST.a)) {
            return WriteMode.LIST;
        }
        if (!Intrinsics.a(b, StructureKind.MAP.a)) {
            return WriteMode.OBJ;
        }
        SerialDescriptor serialDescriptorA = a(serialDescriptor.j(0), json.b);
        SerialKind b2 = serialDescriptorA.getB();
        if ((b2 instanceof PrimitiveKind) || Intrinsics.a(b2, SerialKind.ENUM.a)) {
            return WriteMode.MAP;
        }
        if (json.a.d) {
            return WriteMode.LIST;
        }
        throw JsonExceptionsKt.b(serialDescriptorA);
    }
}
