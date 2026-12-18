package kotlinx.serialization.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.y5;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Platform_commonKt {
    public static final SerialDescriptor[] a = new SerialDescriptor[0];

    public static final Set a(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (serialDescriptor instanceof CachedNames) {
            return ((CachedNames) serialDescriptor).getC();
        }
        HashSet hashSet = new HashSet(serialDescriptor.getC());
        int c = serialDescriptor.getC();
        for (int i = 0; i < c; i++) {
            hashSet.add(serialDescriptor.g(i));
        }
        return hashSet;
    }

    public static final SerialDescriptor[] b(List list) {
        SerialDescriptor[] serialDescriptorArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (serialDescriptorArr = (SerialDescriptor[]) list.toArray(new SerialDescriptor[0])) == null) ? a : serialDescriptorArr;
    }

    public static final KClass c(KType kType) {
        KClassifier f = kType.getF();
        if (f instanceof KClass) {
            return (KClass) f;
        }
        if (!(f instanceof KTypeParameter)) {
            y5.p(f, "Only KClass supported as classifier, got ");
            return null;
        }
        throw new IllegalArgumentException("Captured type parameter " + f + " from generic non-reified function. Such functionality cannot be supported because " + f + " is erased, either specify serializer explicitly or make calling function inline with reified " + f + '.');
    }

    public static final void d(KClass kClass) {
        kClass.getClass();
        String strJ = kClass.j();
        if (strJ == null) {
            strJ = "<local class name not available>";
        }
        throw new SerializationException(l.k("Serializer for class '", strJ, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }
}
