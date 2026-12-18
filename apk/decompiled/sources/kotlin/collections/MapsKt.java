package kotlin.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlin/collections/MapsKt__MapWithDefaultKt", "kotlin/collections/MapsKt__MapsJVMKt", "kotlin/collections/MapsKt__MapsKt", "kotlin/collections/MapsKt___MapsJvmKt", "kotlin/collections/MapsKt___MapsKt"}, k = 4, mv = {2, 3, 0}, xi = 49)
public final class MapsKt extends MapsKt___MapsKt {
    public static Object c(Object obj, Map map) {
        map.getClass();
        if (map instanceof MapWithDefault) {
            ((MapWithDefault) map).R();
            throw null;
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap d(Pair... pairArr) {
        HashMap map = new HashMap(e(pairArr.length));
        MapsKt__MapsKt.a(map, pairArr);
        return map;
    }

    public static int e(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map f(Pair pair) {
        pair.getClass();
        Map mapSingletonMap = Collections.singletonMap(pair.f, pair.g);
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static Map g(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return EmptyMap.f;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e(pairArr.length));
        MapsKt__MapsKt.a(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static LinkedHashMap h(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(e(pairArr.length));
        MapsKt__MapsKt.a(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static LinkedHashMap i(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map j(Map map, Pair pair) {
        map.getClass();
        if (map.isEmpty()) {
            return f(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.f, pair.g);
        return linkedHashMap;
    }

    public static void k(Map map, ArrayList arrayList) {
        map.getClass();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            map.put(pair.f, pair.g);
        }
    }

    public static Map l(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return EmptyMap.f;
        }
        if (size == 1) {
            return f((Pair) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e(arrayList.size()));
        k(linkedHashMap, arrayList);
        return linkedHashMap;
    }

    public static Map m(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return EmptyMap.f;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static Map n(TransformingSequence transformingSequence) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TransformingSequence.AnonymousClass1 anonymousClass1 = new TransformingSequence.AnonymousClass1();
        while (anonymousClass1.f.hasNext()) {
            Pair pair = (Pair) anonymousClass1.next();
            linkedHashMap.put(pair.f, pair.g);
        }
        int size = linkedHashMap.size();
        if (size == 0) {
            return EmptyMap.f;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap o(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
