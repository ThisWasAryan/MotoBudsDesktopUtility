package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.modules.SerializersModuleCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/JsonSerializersModuleValidator;", "Lkotlinx/serialization/modules/SerializersModuleCollector;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class JsonSerializersModuleValidator implements SerializersModuleCollector {
    public final boolean a;

    public JsonSerializersModuleValidator(JsonConfiguration jsonConfiguration) {
        this.a = jsonConfiguration.k != ClassDiscriminatorMode.f;
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final void b(KClass kClass, KClass kClass2, KSerializer kSerializer) {
        SerialKind b = kSerializer.getB().getB();
        if ((b instanceof PolymorphicKind) || Intrinsics.a(b, SerialKind.CONTEXTUAL.a)) {
            y5.l("Serializer for ", kClass2.j(), " can't be registered as a subclass for polymorphic serialization because its kind ", b, " is not concrete. To work with multiple hierarchies, register it as a base class.");
            return;
        }
        if (this.a) {
            if (Intrinsics.a(b, StructureKind.LIST.a) || Intrinsics.a(b, StructureKind.MAP.a) || (b instanceof PrimitiveKind) || (b instanceof SerialKind.ENUM)) {
                y5.l("Serializer for ", kClass2.j(), " of kind ", b, " cannot be serialized polymorphically with class discriminator.");
            }
        }
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final void e(KClass kClass, Function1 function1) {
        kClass.getClass();
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final void a(KClass kClass, Function1 function1) {
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final void c(KClass kClass, Function1 function1) {
    }
}
