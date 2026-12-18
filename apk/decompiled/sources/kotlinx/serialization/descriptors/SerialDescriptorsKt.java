package kotlinx.serialization.descriptors;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.MapBuilderValues;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PrimitiveSerialDescriptor;
import kotlinx.serialization.internal.PrimitivesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SerialDescriptorsKt {
    public static final PrimitiveSerialDescriptor a(String str) {
        if (StringsKt.B(str)) {
            j.x("Blank serial names are prohibited");
            return null;
        }
        Object it = ((MapBuilderValues) PrimitivesKt.a.values()).iterator();
        while (((MapBuilder.Itr) it).hasNext()) {
            KSerializer kSerializer = (KSerializer) ((MapBuilder.ValuesItr) it).next();
            if (str.equals(kSerializer.getB().getC())) {
                StringBuilder sbS = l.s("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbS.append(Reflection.a(kSerializer.getClass()).j());
                sbS.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                j.x(StringsKt.i0(sbS.toString()));
                return null;
            }
        }
        return new PrimitiveSerialDescriptor(str, PrimitiveKind.STRING.a);
    }

    public static final SerialDescriptorImpl b(String str, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        if (StringsKt.B(str)) {
            j.x("Blank serial names are prohibited");
            return null;
        }
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = new ClassSerialDescriptorBuilder(str);
        function1.i(classSerialDescriptorBuilder);
        return new SerialDescriptorImpl(str, StructureKind.CLASS.a, classSerialDescriptorBuilder.b.size(), ArraysKt.V(serialDescriptorArr), classSerialDescriptorBuilder);
    }

    public static SerialDescriptorImpl c(String str, SerialDescriptor[] serialDescriptorArr) {
        if (StringsKt.B(str)) {
            j.x("Blank serial names are prohibited");
            return null;
        }
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = new ClassSerialDescriptorBuilder(str);
        return new SerialDescriptorImpl(str, StructureKind.CLASS.a, classSerialDescriptorBuilder.b.size(), ArraysKt.V(serialDescriptorArr), classSerialDescriptorBuilder);
    }

    public static final SerialDescriptorImpl d(String str, SerialKind serialKind, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        if (StringsKt.B(str)) {
            j.x("Blank serial names are prohibited");
            return null;
        }
        if (serialKind.equals(StructureKind.CLASS.a)) {
            j.x("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = new ClassSerialDescriptorBuilder(str);
        function1.i(classSerialDescriptorBuilder);
        return new SerialDescriptorImpl(str, serialKind, classSerialDescriptorBuilder.b.size(), ArraysKt.V(serialDescriptorArr), classSerialDescriptorBuilder);
    }

    public static SerialDescriptorImpl e(String str, SerialKind serialKind, SerialDescriptor[] serialDescriptorArr) {
        if (StringsKt.B(str)) {
            j.x("Blank serial names are prohibited");
            return null;
        }
        if (serialKind.equals(StructureKind.CLASS.a)) {
            j.x("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = new ClassSerialDescriptorBuilder(str);
        return new SerialDescriptorImpl(str, serialKind, classSerialDescriptorBuilder.b.size(), ArraysKt.V(serialDescriptorArr), classSerialDescriptorBuilder);
    }
}
