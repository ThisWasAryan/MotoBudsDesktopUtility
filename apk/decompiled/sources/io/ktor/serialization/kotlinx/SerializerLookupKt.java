package io.ktor.serialization.kotlinx;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.xb;
import io.ktor.util.reflect.TypeInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-serialization-kotlinx"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SerializerLookupKt {
    public static final KSerializer a(Collection collection, SerializersModule serializersModule) {
        Collection collection2 = collection;
        ArrayList arrayListU = CollectionsKt.u(collection2);
        ArrayList arrayList = new ArrayList(CollectionsKt.o(arrayListU, 10));
        int size = arrayListU.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListU.get(i2);
            i2++;
            arrayList.add(b(obj, serializersModule));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (hashSet.add(((KSerializer) obj2).getB().getA())) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() > 1) {
            StringBuilder sb = new StringBuilder("Serializing collections of different element types is not yet supported. Selected serializers: ");
            ArrayList arrayList3 = new ArrayList(CollectionsKt.o(arrayList2, 10));
            int size3 = arrayList2.size();
            while (i < size3) {
                Object obj3 = arrayList2.get(i);
                i++;
                arrayList3.add(((KSerializer) obj3).getB().getA());
            }
            sb.append(arrayList3);
            throw new IllegalStateException(sb.toString().toString());
        }
        KSerializer kSerializer = (KSerializer) CollectionsKt.X(arrayList2);
        if (kSerializer == null) {
            kSerializer = StringSerializer.a;
        }
        if (!kSerializer.getB().c() && (!(collection2 instanceof Collection) || !collection2.isEmpty())) {
            Iterator it = collection2.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    return BuiltinSerializersKt.a(kSerializer);
                }
            }
        }
        return kSerializer;
    }

    public static final KSerializer b(Object obj, SerializersModule serializersModule) {
        serializersModule.getClass();
        if (obj == null) {
            return BuiltinSerializersKt.a(StringSerializer.a);
        }
        if (obj instanceof List) {
            return new ArrayListSerializer(a((Collection) obj, serializersModule));
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            Object obj2 = objArr.length == 0 ? null : objArr[0];
            return obj2 != null ? b(obj2, serializersModule) : new ArrayListSerializer(StringSerializer.a);
        }
        if (obj instanceof Set) {
            return new LinkedHashSetSerializer(a((Collection) obj, serializersModule));
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            return new LinkedHashMapSerializer(a(map.keySet(), serializersModule), a(map.values(), serializersModule));
        }
        KSerializer kSerializerB = serializersModule.b(Reflection.a(obj.getClass()), EmptyList.f);
        return kSerializerB == null ? SerializersKt.b(Reflection.a(obj.getClass())) : kSerializerB;
    }

    public static final KSerializer c(SerializersModule serializersModule, TypeInfo typeInfo) {
        serializersModule.getClass();
        typeInfo.getClass();
        KClass kClass = typeInfo.a;
        KType kType = typeInfo.b;
        if (kType != null) {
            KSerializer kSerializer = null;
            if (!kType.getG().isEmpty()) {
                KSerializer kSerializerD = SerializersKt.d(serializersModule, kType);
                if (kSerializerD == null) {
                    List g = kType.getG();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = g.iterator();
                    while (it.hasNext()) {
                        try {
                            KType kType2 = ((KTypeProjection) it.next()).b;
                            if (kType2 == null || SerializersKt.d(serializersModule, kType2) != null) {
                                kType2 = null;
                            }
                            if (kType2 != null) {
                                arrayList.add(kType2);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        String strD = CollectionsKt.D(arrayList, null, null, null, new xb(9), 31);
                        Pair pair = arrayList.size() == 1 ? new Pair("", "is") : new Pair("s", "are");
                        String str = (String) pair.f;
                        String str2 = (String) pair.g;
                        throw new SerializationException("Serializer for type argument" + str + ' ' + strD + ' ' + str2 + " not found for '" + kClass.j() + "'. Ensure that the listed type" + str + ' ' + str2 + " marked as '@Serializable'.");
                    }
                } else {
                    kSerializer = kSerializerD;
                }
            }
            if (kSerializer != null) {
                return kSerializer;
            }
        }
        KSerializer kSerializerB = serializersModule.b(kClass, EmptyList.f);
        if (kSerializerB == null) {
            kSerializerB = SerializersKt.b(kClass);
            if (kType != null && kType.h()) {
                kSerializerB = BuiltinSerializersKt.a(kSerializerB);
            }
        } else if (kType != null && kType.h()) {
            kSerializerB = BuiltinSerializersKt.a(kSerializerB);
        }
        return kSerializerB;
    }
}
