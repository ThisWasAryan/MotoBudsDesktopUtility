package kotlinx.serialization;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.HashMapSerializer;
import kotlinx.serialization.internal.HashSetSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.MapEntrySerializer;
import kotlinx.serialization.internal.PairSerializer;
import kotlinx.serialization.internal.PlatformKt;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.internal.PrimitivesKt;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.TripleSerializer;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlinx/serialization/SerializersKt__SerializersJvmKt", "kotlinx/serialization/SerializersKt__SerializersKt"}, k = 4, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SerializersKt {
    public static final KSerializer a(KClass kClass, ArrayList arrayList, Function0 function0) {
        KSerializer arrayListSerializer;
        KSerializer referenceArraySerializer;
        kClass.getClass();
        if (kClass.equals(Reflection.a(Collection.class)) || kClass.equals(Reflection.a(List.class)) || kClass.equals(Reflection.a(List.class)) || kClass.equals(Reflection.a(ArrayList.class))) {
            arrayListSerializer = new ArrayListSerializer((KSerializer) arrayList.get(0));
        } else if (kClass.equals(Reflection.a(HashSet.class))) {
            arrayListSerializer = new HashSetSerializer((KSerializer) arrayList.get(0));
        } else if (kClass.equals(Reflection.a(Set.class)) || kClass.equals(Reflection.a(Set.class)) || kClass.equals(Reflection.a(LinkedHashSet.class))) {
            arrayListSerializer = new LinkedHashSetSerializer((KSerializer) arrayList.get(0));
        } else if (kClass.equals(Reflection.a(HashMap.class))) {
            arrayListSerializer = new HashMapSerializer((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1));
        } else if (kClass.equals(Reflection.a(Map.class)) || kClass.equals(Reflection.a(Map.class)) || kClass.equals(Reflection.a(LinkedHashMap.class))) {
            arrayListSerializer = new LinkedHashMapSerializer((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1));
        } else {
            if (kClass.equals(Reflection.a(Map.Entry.class))) {
                KSerializer kSerializer = (KSerializer) arrayList.get(0);
                KSerializer kSerializer2 = (KSerializer) arrayList.get(1);
                kSerializer.getClass();
                kSerializer2.getClass();
                referenceArraySerializer = new MapEntrySerializer(kSerializer, kSerializer2);
            } else if (kClass.equals(Reflection.a(Pair.class))) {
                KSerializer kSerializer3 = (KSerializer) arrayList.get(0);
                KSerializer kSerializer4 = (KSerializer) arrayList.get(1);
                kSerializer3.getClass();
                kSerializer4.getClass();
                referenceArraySerializer = new PairSerializer(kSerializer3, kSerializer4);
            } else if (kClass.equals(Reflection.a(Triple.class))) {
                KSerializer kSerializer5 = (KSerializer) arrayList.get(0);
                KSerializer kSerializer6 = (KSerializer) arrayList.get(1);
                KSerializer kSerializer7 = (KSerializer) arrayList.get(2);
                kSerializer5.getClass();
                kSerializer6.getClass();
                kSerializer7.getClass();
                arrayListSerializer = new TripleSerializer(kSerializer5, kSerializer6, kSerializer7);
            } else if (JvmClassMappingKt.a(kClass).isArray()) {
                Object objInvoke = function0.invoke();
                objInvoke.getClass();
                KSerializer kSerializer8 = (KSerializer) arrayList.get(0);
                kSerializer8.getClass();
                referenceArraySerializer = new ReferenceArraySerializer((KClass) objInvoke, kSerializer8);
            } else {
                arrayListSerializer = null;
            }
            arrayListSerializer = referenceArraySerializer;
        }
        if (arrayListSerializer != null) {
            return arrayListSerializer;
        }
        KSerializer[] kSerializerArr = (KSerializer[]) arrayList.toArray(new KSerializer[0]);
        return PlatformKt.a(kClass, (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
    }

    public static final KSerializer b(KClass kClass) {
        kClass.getClass();
        KSerializer kSerializerC = c(kClass);
        if (kSerializerC != null) {
            return kSerializerC;
        }
        Platform_commonKt.d(kClass);
        throw null;
    }

    public static final KSerializer c(KClass kClass) {
        kClass.getClass();
        KSerializer kSerializerA = PlatformKt.a(kClass, new KSerializer[0]);
        return kSerializerA == null ? (KSerializer) PrimitivesKt.a.get(kClass) : kSerializerA;
    }

    public static final KSerializer d(SerializersModule serializersModule, KType kType) {
        serializersModule.getClass();
        kType.getClass();
        return SerializersKt__SerializersKt.a(serializersModule, kType, false);
    }

    public static final ArrayList e(SerializersModule serializersModule, List list, boolean z) {
        serializersModule.getClass();
        list.getClass();
        if (!z) {
            ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                KSerializer kSerializerD = d(serializersModule, (KType) it.next());
                if (kSerializerD == null) {
                    return null;
                }
                arrayList.add(kSerializerD);
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            KType kType = (KType) it2.next();
            kType.getClass();
            KSerializer kSerializerA = SerializersKt__SerializersKt.a(serializersModule, kType, true);
            if (kSerializerA == null) {
                Platform_commonKt.d(Platform_commonKt.c(kType));
                throw null;
            }
            arrayList2.add(kSerializerA);
        }
        return arrayList2;
    }
}
