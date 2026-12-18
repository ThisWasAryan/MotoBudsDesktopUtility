package com.google.gson.internal;

import com.google.gson.InstanceCreator;
import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import defpackage.h9;
import defpackage.j;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class ConstructorConstructor {
    public final Map a;
    public final List b;

    /* JADX INFO: renamed from: com.google.gson.internal.ConstructorConstructor$10, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass10 implements ObjectConstructor<Object> {
        @Override // com.google.gson.internal.ObjectConstructor
        public final Object a() {
            return new TreeSet();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.ConstructorConstructor$11, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass11 implements ObjectConstructor<Object> {
        @Override // com.google.gson.internal.ObjectConstructor
        public final Object a() {
            return new LinkedHashSet();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.ConstructorConstructor$12, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass12 implements ObjectConstructor<Object> {
        @Override // com.google.gson.internal.ObjectConstructor
        public final Object a() {
            return new ArrayDeque();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.ConstructorConstructor$13, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass13 implements ObjectConstructor<Object> {
        @Override // com.google.gson.internal.ObjectConstructor
        public final Object a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.ConstructorConstructor$14, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass14 implements ObjectConstructor<Object> {
        @Override // com.google.gson.internal.ObjectConstructor
        public final Object a() {
            return new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.ConstructorConstructor$15, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass15 implements ObjectConstructor<Object> {
        @Override // com.google.gson.internal.ObjectConstructor
        public final Object a() {
            return new ConcurrentHashMap();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.ConstructorConstructor$16, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass16 implements ObjectConstructor<Object> {
        @Override // com.google.gson.internal.ObjectConstructor
        public final Object a() {
            return new TreeMap();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.ConstructorConstructor$17, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass17 implements ObjectConstructor<Object> {
        @Override // com.google.gson.internal.ObjectConstructor
        public final Object a() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.ConstructorConstructor$18, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass18 implements ObjectConstructor<Object> {
        @Override // com.google.gson.internal.ObjectConstructor
        public final Object a() {
            return new LinkedTreeMap(true);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.ConstructorConstructor$20, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass20 implements ObjectConstructor<Object> {
        @Override // com.google.gson.internal.ObjectConstructor
        public final Object a() {
            throw new JsonIOException(null);
        }
    }

    public ConstructorConstructor() {
        Map map = Collections.EMPTY_MAP;
        List list = Collections.EMPTY_LIST;
        this.a = map;
        this.b = list;
    }

    public static String a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
    public final ObjectConstructor b(TypeToken typeToken) {
        ObjectConstructor<Object> objectConstructor;
        ObjectConstructor<Object> objectConstructor2;
        final String str;
        final Type type = typeToken.b;
        final Class cls = typeToken.a;
        Map map = Collections.EMPTY_MAP;
        final InstanceCreator instanceCreator = (InstanceCreator) map.get(type);
        if (instanceCreator != null) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.1
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return instanceCreator.a();
                }
            };
        }
        final InstanceCreator instanceCreator2 = (InstanceCreator) map.get(cls);
        if (instanceCreator2 != null) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.2
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return instanceCreator2.a();
                }
            };
        }
        ObjectConstructor anonymousClass18 = null;
        if (EnumSet.class.isAssignableFrom(cls)) {
            objectConstructor = new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.5
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    Type type2 = type;
                    if (!(type2 instanceof ParameterizedType)) {
                        j.y(type2, "Invalid EnumSet type: ");
                        return null;
                    }
                    Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                    if (type3 instanceof Class) {
                        return EnumSet.noneOf((Class) type3);
                    }
                    j.y(type2, "Invalid EnumSet type: ");
                    return null;
                }
            };
        } else {
            objectConstructor = cls == EnumMap.class ? new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.6
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    Type type2 = type;
                    if (!(type2 instanceof ParameterizedType)) {
                        j.y(type2, "Invalid EnumMap type: ");
                        return null;
                    }
                    Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                    if (type3 instanceof Class) {
                        return new EnumMap((Class) type3);
                    }
                    j.y(type2, "Invalid EnumMap type: ");
                    return null;
                }
            } : null;
        }
        if (objectConstructor != null) {
            return objectConstructor;
        }
        List list = Collections.EMPTY_LIST;
        ReflectionAccessFilter.FilterResult filterResultB = ReflectionAccessFilterHelper.b(cls);
        boolean zIsAbstract = Modifier.isAbstract(cls.getModifiers());
        ReflectionAccessFilter.FilterResult filterResult = ReflectionAccessFilter.FilterResult.f;
        if (zIsAbstract) {
            objectConstructor2 = null;
        } else {
            try {
                final Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                if (filterResultB != filterResult && (!ReflectionAccessFilterHelper.AccessChecker.a.a(null, declaredConstructor) || (filterResultB == ReflectionAccessFilter.FilterResult.i && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                    final String str2 = "Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.";
                    objectConstructor2 = new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.7
                        @Override // com.google.gson.internal.ObjectConstructor
                        public final Object a() {
                            throw new JsonIOException(str2);
                        }
                    };
                } else if (filterResultB == filterResult) {
                    ReflectionHelper.RecordHelper recordHelper = ReflectionHelper.a;
                    try {
                        declaredConstructor.setAccessible(true);
                        str = null;
                    } catch (Exception e) {
                        str = "Failed making constructor '" + ReflectionHelper.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage();
                    }
                    if (str != null) {
                        objectConstructor2 = new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.8
                            @Override // com.google.gson.internal.ObjectConstructor
                            public final Object a() {
                                throw new JsonIOException(str);
                            }
                        };
                    } else {
                        objectConstructor2 = new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.9
                            @Override // com.google.gson.internal.ObjectConstructor
                            public final Object a() {
                                Constructor constructor = declaredConstructor;
                                try {
                                    return constructor.newInstance(null);
                                } catch (IllegalAccessException e2) {
                                    ReflectionHelper.RecordHelper recordHelper2 = ReflectionHelper.a;
                                    h9.o("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
                                    return null;
                                } catch (InstantiationException e3) {
                                    throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.b(constructor) + "' with no args", e3);
                                } catch (InvocationTargetException e4) {
                                    h9.o("Failed to invoke constructor '" + ReflectionHelper.b(constructor) + "' with no args", e4.getCause());
                                    return null;
                                }
                            }
                        };
                    }
                } else {
                    objectConstructor2 = new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.9
                        @Override // com.google.gson.internal.ObjectConstructor
                        public final Object a() {
                            Constructor constructor = declaredConstructor;
                            try {
                                return constructor.newInstance(null);
                            } catch (IllegalAccessException e2) {
                                ReflectionHelper.RecordHelper recordHelper2 = ReflectionHelper.a;
                                h9.o("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
                                return null;
                            } catch (InstantiationException e3) {
                                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.b(constructor) + "' with no args", e3);
                            } catch (InvocationTargetException e4) {
                                h9.o("Failed to invoke constructor '" + ReflectionHelper.b(constructor) + "' with no args", e4.getCause());
                                return null;
                            }
                        }
                    };
                }
            } catch (NoSuchMethodException unused) {
                objectConstructor2 = null;
            }
        }
        if (objectConstructor2 != null) {
            return objectConstructor2;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                anonymousClass18 = new AnonymousClass10();
            } else if (Set.class.isAssignableFrom(cls)) {
                anonymousClass18 = new AnonymousClass11();
            } else {
                anonymousClass18 = Queue.class.isAssignableFrom(cls) ? new AnonymousClass12() : new AnonymousClass13();
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                anonymousClass18 = new AnonymousClass14();
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                anonymousClass18 = new AnonymousClass15();
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                anonymousClass18 = new AnonymousClass16();
            } else {
                anonymousClass18 = (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(new TypeToken(((ParameterizedType) type).getActualTypeArguments()[0]).a)) ? new AnonymousClass18() : new AnonymousClass17();
            }
        }
        if (anonymousClass18 != null) {
            return anonymousClass18;
        }
        final String strA = a(cls);
        if (strA != null) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.3
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    throw new JsonIOException(strA);
                }
            };
        }
        if (filterResultB == filterResult) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.19
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    Class cls2 = cls;
                    try {
                        return UnsafeAllocator.a.a(cls2);
                    } catch (Exception e2) {
                        throw new RuntimeException("Unable to create instance of " + cls2 + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e2);
                    }
                }
            };
        }
        final String str3 = "Unable to create instance of " + cls + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.";
        return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.4
            @Override // com.google.gson.internal.ObjectConstructor
            public final Object a() {
                throw new JsonIOException(str3);
            }
        };
    }

    public final String toString() {
        return this.a.toString();
    }
}
