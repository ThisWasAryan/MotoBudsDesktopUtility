package com.google.gson.internal.bind;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.ReflectionAccessFilterHelper;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import defpackage.h9;
import defpackage.l;
import defpackage.yb;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {
    public final ConstructorConstructor f;
    public final Excluder g;
    public final List h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Adapter<T, A> extends TypeAdapter<T> {
        public final LinkedHashMap a;

        public Adapter(LinkedHashMap linkedHashMap) {
            this.a = linkedHashMap;
        }

        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            Object objD = d();
            try {
                jsonReader.c();
                while (jsonReader.F()) {
                    BoundField boundField = (BoundField) this.a.get(jsonReader.a0());
                    if (boundField == null || !boundField.e) {
                        jsonReader.T0();
                    } else {
                        f(objD, jsonReader, boundField);
                    }
                }
                jsonReader.g();
                return e(objD);
            } catch (IllegalAccessException e) {
                ReflectionHelper.RecordHelper recordHelper = ReflectionHelper.a;
                h9.o("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
                return null;
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            if (obj == null) {
                jsonWriter.s();
                return;
            }
            jsonWriter.d();
            try {
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((BoundField) it.next()).c(jsonWriter, obj);
                }
                jsonWriter.g();
            } catch (IllegalAccessException e) {
                ReflectionHelper.RecordHelper recordHelper = ReflectionHelper.a;
                h9.o("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            }
        }

        public abstract Object d();

        public abstract Object e(Object obj);

        public abstract void f(Object obj, JsonReader jsonReader, BoundField boundField);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class BoundField {
        public final String a;
        public final Field b;
        public final String c;
        public final boolean d;
        public final boolean e;

        public BoundField(String str, Field field, boolean z, boolean z2) {
            this.a = str;
            this.b = field;
            this.c = field.getName();
            this.d = z;
            this.e = z2;
        }

        public abstract void a(JsonReader jsonReader, int i, Object[] objArr);

        public abstract void b(JsonReader jsonReader, Object obj);

        public abstract void c(JsonWriter jsonWriter, Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class RecordAdapter<T> extends Adapter<T, Object[]> {
        public static final HashMap e;
        public final Constructor b;
        public final Object[] c;
        public final HashMap d;

        static {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            e = map;
        }

        public RecordAdapter(Class cls, LinkedHashMap linkedHashMap, boolean z) {
            super(linkedHashMap);
            this.d = new HashMap();
            Constructor constructorF = ReflectionHelper.f(cls);
            this.b = constructorF;
            if (z) {
                ReflectiveTypeAdapterFactory.b(null, constructorF);
            } else {
                ReflectionHelper.i(constructorF);
            }
            String[] strArrG = ReflectionHelper.g(cls);
            for (int i = 0; i < strArrG.length; i++) {
                this.d.put(strArrG[i], Integer.valueOf(i));
            }
            Class<?>[] parameterTypes = this.b.getParameterTypes();
            this.c = new Object[parameterTypes.length];
            for (int i2 = 0; i2 < parameterTypes.length; i2++) {
                this.c[i2] = e.get(parameterTypes[i2]);
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object d() {
            return (Object[]) this.c.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object e(Object obj) {
            Object[] objArr = (Object[]) obj;
            Constructor constructor = this.b;
            try {
                return constructor.newInstance(objArr);
            } catch (IllegalAccessException e2) {
                ReflectionHelper.RecordHelper recordHelper = ReflectionHelper.a;
                h9.o("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
                return null;
            } catch (IllegalArgumentException | InstantiationException e3) {
                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.b(constructor) + "' with args " + Arrays.toString(objArr), e3);
            } catch (InvocationTargetException e4) {
                h9.o("Failed to invoke constructor '" + ReflectionHelper.b(constructor) + "' with args " + Arrays.toString(objArr), e4.getCause());
                return null;
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void f(Object obj, JsonReader jsonReader, BoundField boundField) {
            Object[] objArr = (Object[]) obj;
            String str = boundField.c;
            Integer num = (Integer) this.d.get(str);
            if (num != null) {
                boundField.a(jsonReader, num.intValue(), objArr);
            } else {
                yb.n("Could not find the index in the constructor '", ReflectionHelper.b(this.b), "' for field with name '", str, "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
            }
        }
    }

    public ReflectiveTypeAdapterFactory(ConstructorConstructor constructorConstructor, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory) {
        List list = Collections.EMPTY_LIST;
        this.f = constructorConstructor;
        this.g = excluder;
        this.h = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!ReflectionAccessFilterHelper.a(obj, accessibleObject)) {
            throw new JsonIOException(ReflectionHelper.d(accessibleObject, true).concat(" is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final TypeAdapter a(Gson gson, TypeToken typeToken) {
        Class cls = typeToken.a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        List list = Collections.EMPTY_LIST;
        ReflectionAccessFilter.FilterResult filterResultB = ReflectionAccessFilterHelper.b(cls);
        if (filterResultB != ReflectionAccessFilter.FilterResult.i) {
            boolean z = filterResultB == ReflectionAccessFilter.FilterResult.h;
            return ReflectionHelper.h(cls) ? new RecordAdapter(cls, c(gson, typeToken, cls, z, true), z) : new FieldReflectionAdapter(this.f.b(typeToken), c(gson, typeToken, cls, z, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + cls + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:56:0x0118  */
    /* JADX WARN: Code duplicated, block: B:58:0x0120  */
    /* JADX WARN: Code duplicated, block: B:61:0x012e  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x0155  */
    /* JADX WARN: Code duplicated, block: B:74:0x0165  */
    /* JADX WARN: Code duplicated, block: B:75:0x016c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0171  */
    /* JADX WARN: Code duplicated, block: B:79:0x0174  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ec A[SYNTHETIC] */
    public final LinkedHashMap c(final Gson gson, TypeToken typeToken, Class cls, boolean z, boolean z2) {
        final Method methodE;
        TypeToken typeToken2;
        boolean z3;
        Type typeF;
        SerializedName serializedName;
        String strValue;
        String[] strArrAlternate;
        List listSingletonList;
        int size;
        BoundField boundField;
        int i;
        boolean z4;
        int i2;
        Field field;
        BoundField boundField2;
        TypeToken typeToken3;
        boolean z5;
        boolean z6;
        Field[] fieldArr;
        int i3;
        final TypeToken typeToken4;
        Class cls2;
        final boolean z7;
        int modifiers;
        final boolean z8;
        JsonAdapter jsonAdapter;
        TypeAdapter typeAdapterD;
        final boolean z9;
        BoundField boundField3;
        Class cls3 = cls;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls3.isInterface()) {
            TypeToken typeToken5 = typeToken;
            boolean z10 = z;
            Class cls4 = cls3;
            while (cls4 != Object.class) {
                Field[] declaredFields = cls4.getDeclaredFields();
                boolean z11 = true;
                boolean z12 = false;
                if (cls4 != cls3 && declaredFields.length > 0) {
                    List list = Collections.EMPTY_LIST;
                    ReflectionAccessFilter.FilterResult filterResultB = ReflectionAccessFilterHelper.b(cls4);
                    if (filterResultB == ReflectionAccessFilter.FilterResult.i) {
                        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + cls4 + " (supertype of " + cls3 + "). Register a TypeAdapter for this type or adjust the access filter.");
                    }
                    z10 = filterResultB == ReflectionAccessFilter.FilterResult.h;
                }
                int length = declaredFields.length;
                int i4 = 0;
                while (i4 < length) {
                    Field field2 = declaredFields[i4];
                    boolean zD = this.d(field2, z11);
                    boolean zD2 = this.d(field2, z12);
                    if (zD || zD2) {
                        if (z2) {
                            if (Modifier.isStatic(field2.getModifiers())) {
                                zD2 = z12;
                            } else {
                                z11 = z11;
                                methodE = ReflectionHelper.e(cls4, field2);
                                if (!z10) {
                                    ReflectionHelper.i(methodE);
                                }
                                if (methodE.getAnnotation(SerializedName.class) != null && field2.getAnnotation(SerializedName.class) == null) {
                                    throw new JsonIOException(l.k("@SerializedName on ", ReflectionHelper.d(methodE, z12), " is not supported"));
                                }
                            }
                            if (!z10 && methodE == null) {
                                ReflectionHelper.i(field2);
                            }
                            typeToken2 = typeToken5;
                            z3 = z10;
                            typeF = C$Gson$Types.f(typeToken5.b, cls4, field2.getGenericType(), new HashMap());
                            serializedName = (SerializedName) field2.getAnnotation(SerializedName.class);
                            if (serializedName == null) {
                                listSingletonList = Collections.singletonList(FieldNamingPolicy.f.a(field2));
                            } else {
                                strValue = serializedName.value();
                                strArrAlternate = serializedName.alternate();
                                if (strArrAlternate.length == 0) {
                                    listSingletonList = Collections.singletonList(strValue);
                                } else {
                                    ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
                                    arrayList.add(strValue);
                                    Collections.addAll(arrayList, strArrAlternate);
                                    listSingletonList = arrayList;
                                }
                                size = listSingletonList.size();
                                boundField = null;
                                i = 0;
                                while (i < size) {
                                    String str = (String) listSingletonList.get(i);
                                    if (i != 0) {
                                        zD = false;
                                    }
                                    List list2 = listSingletonList;
                                    typeToken4 = new TypeToken(typeF);
                                    Type type = typeF;
                                    cls2 = typeToken4.a;
                                    if (cls2 == null && cls2.isPrimitive()) {
                                        z7 = z11;
                                    } else {
                                        z7 = false;
                                    }
                                    modifiers = field2.getModifiers();
                                    if (Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) {
                                        z8 = false;
                                    } else {
                                        z8 = z11;
                                    }
                                    int i5 = length;
                                    jsonAdapter = (JsonAdapter) field2.getAnnotation(JsonAdapter.class);
                                    int i6 = size;
                                    if (jsonAdapter != null) {
                                        typeAdapterD = JsonAdapterAnnotationTypeAdapterFactory.b(this.f, gson, typeToken4, jsonAdapter);
                                    } else {
                                        typeAdapterD = null;
                                    }
                                    int i7 = i4;
                                    if (typeAdapterD != null) {
                                        z9 = z11;
                                    } else {
                                        z9 = false;
                                    }
                                    if (typeAdapterD == null) {
                                        typeAdapterD = gson.d(typeToken4);
                                    }
                                    TypeToken typeToken6 = typeToken2;
                                    boundField3 = boundField;
                                    boolean z13 = z11;
                                    Field[] fieldArr2 = declaredFields;
                                    boolean z14 = zD;
                                    int i8 = i;
                                    final boolean z15 = z3;
                                    Field field3 = field2;
                                    final TypeAdapter typeAdapter = typeAdapterD;
                                    boundField = (BoundField) linkedHashMap.put(str, new BoundField(str, field3, z14, zD2) { // from class: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.1
                                        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                        public final void a(JsonReader jsonReader, int i9, Object[] objArr) {
                                            Object objB = typeAdapter.b(jsonReader);
                                            if (objB != null || !z7) {
                                                objArr[i9] = objB;
                                                return;
                                            }
                                            throw new JsonParseException("null is not allowed as value for record component '" + this.c + "' of primitive type; at path " + jsonReader.w());
                                        }

                                        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                        public final void b(JsonReader jsonReader, Object obj) throws IllegalAccessException {
                                            Object objB = typeAdapter.b(jsonReader);
                                            if (objB == null && z7) {
                                                return;
                                            }
                                            boolean z16 = z15;
                                            Field field4 = this.b;
                                            if (z16) {
                                                ReflectiveTypeAdapterFactory.b(obj, field4);
                                            } else if (z8) {
                                                throw new JsonIOException("Cannot set value of 'static final' ".concat(ReflectionHelper.d(field4, false)));
                                            }
                                            field4.set(obj, objB);
                                        }

                                        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                        public final void c(JsonWriter jsonWriter, Object obj) throws IllegalAccessException {
                                            Object objInvoke;
                                            if (this.d) {
                                                boolean z16 = z15;
                                                Field field4 = this.b;
                                                Method method = methodE;
                                                if (z16) {
                                                    if (method == null) {
                                                        ReflectiveTypeAdapterFactory.b(obj, field4);
                                                    } else {
                                                        ReflectiveTypeAdapterFactory.b(obj, method);
                                                    }
                                                }
                                                if (method != null) {
                                                    try {
                                                        objInvoke = method.invoke(obj, null);
                                                    } catch (InvocationTargetException e) {
                                                        throw new JsonIOException(l.k("Accessor ", ReflectionHelper.d(method, false), " threw exception"), e.getCause());
                                                    }
                                                } else {
                                                    objInvoke = field4.get(obj);
                                                }
                                                if (objInvoke == obj) {
                                                    return;
                                                }
                                                jsonWriter.i(this.a);
                                                boolean z17 = z9;
                                                TypeAdapter typeAdapterRuntimeTypeWrapper = typeAdapter;
                                                if (!z17) {
                                                    typeAdapterRuntimeTypeWrapper = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapterRuntimeTypeWrapper, typeToken4.b);
                                                }
                                                typeAdapterRuntimeTypeWrapper.c(jsonWriter, objInvoke);
                                            }
                                        }
                                    });
                                    if (boundField3 == null) {
                                        boundField = boundField3;
                                    }
                                    gson = gson;
                                    field2 = field3;
                                    zD = z14;
                                    zD2 = zD2;
                                    methodE = methodE;
                                    declaredFields = fieldArr2;
                                    i4 = i7;
                                    listSingletonList = list2;
                                    typeF = type;
                                    z11 = z13;
                                    length = i5;
                                    size = i6;
                                    z3 = z15;
                                    typeToken2 = typeToken6;
                                    i = i8 + 1;
                                    this = this;
                                }
                                z4 = z11;
                                i2 = length;
                                field = field2;
                                boundField2 = boundField;
                                typeToken3 = typeToken2;
                                z5 = z3;
                                z6 = false;
                                fieldArr = declaredFields;
                                i3 = i4;
                                if (boundField2 == null) {
                                    throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + boundField2.a + "'; conflict is caused by fields " + ReflectionHelper.c(boundField2.b) + " and " + ReflectionHelper.c(field));
                                }
                            }
                            size = listSingletonList.size();
                            boundField = null;
                            i = 0;
                            while (i < size) {
                                String str2 = (String) listSingletonList.get(i);
                                if (i != 0) {
                                    zD = false;
                                }
                                List list3 = listSingletonList;
                                typeToken4 = new TypeToken(typeF);
                                Type type2 = typeF;
                                cls2 = typeToken4.a;
                                if (cls2 == null) {
                                    z7 = false;
                                } else {
                                    z7 = false;
                                }
                                modifiers = field2.getModifiers();
                                if (Modifier.isStatic(modifiers)) {
                                    z8 = false;
                                } else {
                                    z8 = false;
                                }
                                int i9 = length;
                                jsonAdapter = (JsonAdapter) field2.getAnnotation(JsonAdapter.class);
                                int i10 = size;
                                if (jsonAdapter != null) {
                                    typeAdapterD = JsonAdapterAnnotationTypeAdapterFactory.b(this.f, gson, typeToken4, jsonAdapter);
                                } else {
                                    typeAdapterD = null;
                                }
                                int i11 = i4;
                                if (typeAdapterD != null) {
                                    z9 = z11;
                                } else {
                                    z9 = false;
                                }
                                if (typeAdapterD == null) {
                                    typeAdapterD = gson.d(typeToken4);
                                }
                                TypeToken typeToken7 = typeToken2;
                                boundField3 = boundField;
                                boolean z16 = z11;
                                Field[] fieldArr3 = declaredFields;
                                boolean z17 = zD;
                                int i12 = i;
                                final boolean z18 = z3;
                                Field field4 = field2;
                                final TypeAdapter typeAdapter2 = typeAdapterD;
                                boundField = (BoundField) linkedHashMap.put(str2, new BoundField(str2, field4, z17, zD2) { // from class: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.1
                                    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                    public final void a(JsonReader jsonReader, int i13, Object[] objArr) {
                                        Object objB = typeAdapter2.b(jsonReader);
                                        if (objB != null || !z7) {
                                            objArr[i13] = objB;
                                            return;
                                        }
                                        throw new JsonParseException("null is not allowed as value for record component '" + this.c + "' of primitive type; at path " + jsonReader.w());
                                    }

                                    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                    public final void b(JsonReader jsonReader, Object obj) throws IllegalAccessException {
                                        Object objB = typeAdapter2.b(jsonReader);
                                        if (objB == null && z7) {
                                            return;
                                        }
                                        boolean z19 = z18;
                                        Field field5 = this.b;
                                        if (z19) {
                                            ReflectiveTypeAdapterFactory.b(obj, field5);
                                        } else if (z8) {
                                            throw new JsonIOException("Cannot set value of 'static final' ".concat(ReflectionHelper.d(field5, false)));
                                        }
                                        field5.set(obj, objB);
                                    }

                                    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                    public final void c(JsonWriter jsonWriter, Object obj) throws IllegalAccessException {
                                        Object objInvoke;
                                        if (this.d) {
                                            boolean z19 = z18;
                                            Field field5 = this.b;
                                            Method method = methodE;
                                            if (z19) {
                                                if (method == null) {
                                                    ReflectiveTypeAdapterFactory.b(obj, field5);
                                                } else {
                                                    ReflectiveTypeAdapterFactory.b(obj, method);
                                                }
                                            }
                                            if (method != null) {
                                                try {
                                                    objInvoke = method.invoke(obj, null);
                                                } catch (InvocationTargetException e) {
                                                    throw new JsonIOException(l.k("Accessor ", ReflectionHelper.d(method, false), " threw exception"), e.getCause());
                                                }
                                            } else {
                                                objInvoke = field5.get(obj);
                                            }
                                            if (objInvoke == obj) {
                                                return;
                                            }
                                            jsonWriter.i(this.a);
                                            boolean z110 = z9;
                                            TypeAdapter typeAdapterRuntimeTypeWrapper = typeAdapter2;
                                            if (!z110) {
                                                typeAdapterRuntimeTypeWrapper = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapterRuntimeTypeWrapper, typeToken4.b);
                                            }
                                            typeAdapterRuntimeTypeWrapper.c(jsonWriter, objInvoke);
                                        }
                                    }
                                });
                                if (boundField3 == null) {
                                    boundField = boundField3;
                                }
                                gson = gson;
                                field2 = field4;
                                zD = z17;
                                zD2 = zD2;
                                methodE = methodE;
                                declaredFields = fieldArr3;
                                i4 = i11;
                                listSingletonList = list3;
                                typeF = type2;
                                z11 = z16;
                                length = i9;
                                size = i10;
                                z3 = z18;
                                typeToken2 = typeToken7;
                                i = i12 + 1;
                                this = this;
                            }
                            z4 = z11;
                            i2 = length;
                            field = field2;
                            boundField2 = boundField;
                            typeToken3 = typeToken2;
                            z5 = z3;
                            z6 = false;
                            fieldArr = declaredFields;
                            i3 = i4;
                            if (boundField2 == null) {
                                throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + boundField2.a + "'; conflict is caused by fields " + ReflectionHelper.c(boundField2.b) + " and " + ReflectionHelper.c(field));
                            }
                        }
                        methodE = null;
                        if (!z10) {
                            ReflectionHelper.i(field2);
                        }
                        typeToken2 = typeToken5;
                        z3 = z10;
                        typeF = C$Gson$Types.f(typeToken5.b, cls4, field2.getGenericType(), new HashMap());
                        serializedName = (SerializedName) field2.getAnnotation(SerializedName.class);
                        if (serializedName == null) {
                            listSingletonList = Collections.singletonList(FieldNamingPolicy.f.a(field2));
                        } else {
                            strValue = serializedName.value();
                            strArrAlternate = serializedName.alternate();
                            if (strArrAlternate.length == 0) {
                                listSingletonList = Collections.singletonList(strValue);
                            } else {
                                ArrayList arrayList2 = new ArrayList(strArrAlternate.length + 1);
                                arrayList2.add(strValue);
                                Collections.addAll(arrayList2, strArrAlternate);
                                listSingletonList = arrayList2;
                            }
                            size = listSingletonList.size();
                            boundField = null;
                            i = 0;
                            while (i < size) {
                                String str3 = (String) listSingletonList.get(i);
                                if (i != 0) {
                                    zD = false;
                                }
                                List list4 = listSingletonList;
                                typeToken4 = new TypeToken(typeF);
                                Type type3 = typeF;
                                cls2 = typeToken4.a;
                                if (cls2 == null) {
                                    z7 = false;
                                } else {
                                    z7 = false;
                                }
                                modifiers = field2.getModifiers();
                                if (Modifier.isStatic(modifiers)) {
                                    z8 = false;
                                } else {
                                    z8 = false;
                                }
                                int i13 = length;
                                jsonAdapter = (JsonAdapter) field2.getAnnotation(JsonAdapter.class);
                                int i14 = size;
                                if (jsonAdapter != null) {
                                    typeAdapterD = JsonAdapterAnnotationTypeAdapterFactory.b(this.f, gson, typeToken4, jsonAdapter);
                                } else {
                                    typeAdapterD = null;
                                }
                                int i15 = i4;
                                if (typeAdapterD != null) {
                                    z9 = z11;
                                } else {
                                    z9 = false;
                                }
                                if (typeAdapterD == null) {
                                    typeAdapterD = gson.d(typeToken4);
                                }
                                TypeToken typeToken8 = typeToken2;
                                boundField3 = boundField;
                                boolean z19 = z11;
                                Field[] fieldArr4 = declaredFields;
                                boolean z110 = zD;
                                int i16 = i;
                                final boolean z111 = z3;
                                Field field5 = field2;
                                final TypeAdapter typeAdapter3 = typeAdapterD;
                                boundField = (BoundField) linkedHashMap.put(str3, new BoundField(str3, field5, z110, zD2) { // from class: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.1
                                    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                    public final void a(JsonReader jsonReader, int i17, Object[] objArr) {
                                        Object objB = typeAdapter3.b(jsonReader);
                                        if (objB != null || !z7) {
                                            objArr[i17] = objB;
                                            return;
                                        }
                                        throw new JsonParseException("null is not allowed as value for record component '" + this.c + "' of primitive type; at path " + jsonReader.w());
                                    }

                                    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                    public final void b(JsonReader jsonReader, Object obj) throws IllegalAccessException {
                                        Object objB = typeAdapter3.b(jsonReader);
                                        if (objB == null && z7) {
                                            return;
                                        }
                                        boolean z112 = z111;
                                        Field field6 = this.b;
                                        if (z112) {
                                            ReflectiveTypeAdapterFactory.b(obj, field6);
                                        } else if (z8) {
                                            throw new JsonIOException("Cannot set value of 'static final' ".concat(ReflectionHelper.d(field6, false)));
                                        }
                                        field6.set(obj, objB);
                                    }

                                    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                    public final void c(JsonWriter jsonWriter, Object obj) throws IllegalAccessException {
                                        Object objInvoke;
                                        if (this.d) {
                                            boolean z112 = z111;
                                            Field field6 = this.b;
                                            Method method = methodE;
                                            if (z112) {
                                                if (method == null) {
                                                    ReflectiveTypeAdapterFactory.b(obj, field6);
                                                } else {
                                                    ReflectiveTypeAdapterFactory.b(obj, method);
                                                }
                                            }
                                            if (method != null) {
                                                try {
                                                    objInvoke = method.invoke(obj, null);
                                                } catch (InvocationTargetException e) {
                                                    throw new JsonIOException(l.k("Accessor ", ReflectionHelper.d(method, false), " threw exception"), e.getCause());
                                                }
                                            } else {
                                                objInvoke = field6.get(obj);
                                            }
                                            if (objInvoke == obj) {
                                                return;
                                            }
                                            jsonWriter.i(this.a);
                                            boolean z113 = z9;
                                            TypeAdapter typeAdapterRuntimeTypeWrapper = typeAdapter3;
                                            if (!z113) {
                                                typeAdapterRuntimeTypeWrapper = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapterRuntimeTypeWrapper, typeToken4.b);
                                            }
                                            typeAdapterRuntimeTypeWrapper.c(jsonWriter, objInvoke);
                                        }
                                    }
                                });
                                if (boundField3 == null) {
                                    boundField = boundField3;
                                }
                                gson = gson;
                                field2 = field5;
                                zD = z110;
                                zD2 = zD2;
                                methodE = methodE;
                                declaredFields = fieldArr4;
                                i4 = i15;
                                listSingletonList = list4;
                                typeF = type3;
                                z11 = z19;
                                length = i13;
                                size = i14;
                                z3 = z111;
                                typeToken2 = typeToken8;
                                i = i16 + 1;
                                this = this;
                            }
                            z4 = z11;
                            i2 = length;
                            field = field2;
                            boundField2 = boundField;
                            typeToken3 = typeToken2;
                            z5 = z3;
                            z6 = false;
                            fieldArr = declaredFields;
                            i3 = i4;
                            if (boundField2 == null) {
                                throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + boundField2.a + "'; conflict is caused by fields " + ReflectionHelper.c(boundField2.b) + " and " + ReflectionHelper.c(field));
                            }
                        }
                        size = listSingletonList.size();
                        boundField = null;
                        i = 0;
                        while (i < size) {
                            String str4 = (String) listSingletonList.get(i);
                            if (i != 0) {
                                zD = false;
                            }
                            List list5 = listSingletonList;
                            typeToken4 = new TypeToken(typeF);
                            Type type4 = typeF;
                            cls2 = typeToken4.a;
                            if (cls2 == null) {
                                z7 = false;
                            } else {
                                z7 = false;
                            }
                            modifiers = field2.getModifiers();
                            if (Modifier.isStatic(modifiers)) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            int i17 = length;
                            jsonAdapter = (JsonAdapter) field2.getAnnotation(JsonAdapter.class);
                            int i18 = size;
                            if (jsonAdapter != null) {
                                typeAdapterD = JsonAdapterAnnotationTypeAdapterFactory.b(this.f, gson, typeToken4, jsonAdapter);
                            } else {
                                typeAdapterD = null;
                            }
                            int i19 = i4;
                            if (typeAdapterD != null) {
                                z9 = z11;
                            } else {
                                z9 = false;
                            }
                            if (typeAdapterD == null) {
                                typeAdapterD = gson.d(typeToken4);
                            }
                            TypeToken typeToken9 = typeToken2;
                            boundField3 = boundField;
                            boolean z112 = z11;
                            Field[] fieldArr5 = declaredFields;
                            boolean z113 = zD;
                            int i110 = i;
                            final boolean z114 = z3;
                            Field field6 = field2;
                            final TypeAdapter typeAdapter4 = typeAdapterD;
                            boundField = (BoundField) linkedHashMap.put(str4, new BoundField(str4, field6, z113, zD2) { // from class: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.1
                                @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                public final void a(JsonReader jsonReader, int i111, Object[] objArr) {
                                    Object objB = typeAdapter4.b(jsonReader);
                                    if (objB != null || !z7) {
                                        objArr[i111] = objB;
                                        return;
                                    }
                                    throw new JsonParseException("null is not allowed as value for record component '" + this.c + "' of primitive type; at path " + jsonReader.w());
                                }

                                @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                public final void b(JsonReader jsonReader, Object obj) throws IllegalAccessException {
                                    Object objB = typeAdapter4.b(jsonReader);
                                    if (objB == null && z7) {
                                        return;
                                    }
                                    boolean z115 = z114;
                                    Field field7 = this.b;
                                    if (z115) {
                                        ReflectiveTypeAdapterFactory.b(obj, field7);
                                    } else if (z8) {
                                        throw new JsonIOException("Cannot set value of 'static final' ".concat(ReflectionHelper.d(field7, false)));
                                    }
                                    field7.set(obj, objB);
                                }

                                @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
                                public final void c(JsonWriter jsonWriter, Object obj) throws IllegalAccessException {
                                    Object objInvoke;
                                    if (this.d) {
                                        boolean z115 = z114;
                                        Field field7 = this.b;
                                        Method method = methodE;
                                        if (z115) {
                                            if (method == null) {
                                                ReflectiveTypeAdapterFactory.b(obj, field7);
                                            } else {
                                                ReflectiveTypeAdapterFactory.b(obj, method);
                                            }
                                        }
                                        if (method != null) {
                                            try {
                                                objInvoke = method.invoke(obj, null);
                                            } catch (InvocationTargetException e) {
                                                throw new JsonIOException(l.k("Accessor ", ReflectionHelper.d(method, false), " threw exception"), e.getCause());
                                            }
                                        } else {
                                            objInvoke = field7.get(obj);
                                        }
                                        if (objInvoke == obj) {
                                            return;
                                        }
                                        jsonWriter.i(this.a);
                                        boolean z116 = z9;
                                        TypeAdapter typeAdapterRuntimeTypeWrapper = typeAdapter4;
                                        if (!z116) {
                                            typeAdapterRuntimeTypeWrapper = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapterRuntimeTypeWrapper, typeToken4.b);
                                        }
                                        typeAdapterRuntimeTypeWrapper.c(jsonWriter, objInvoke);
                                    }
                                }
                            });
                            if (boundField3 == null) {
                                boundField = boundField3;
                            }
                            gson = gson;
                            field2 = field6;
                            zD = z113;
                            zD2 = zD2;
                            methodE = methodE;
                            declaredFields = fieldArr5;
                            i4 = i19;
                            listSingletonList = list5;
                            typeF = type4;
                            z11 = z112;
                            length = i17;
                            size = i18;
                            z3 = z114;
                            typeToken2 = typeToken9;
                            i = i110 + 1;
                            this = this;
                        }
                        z4 = z11;
                        i2 = length;
                        field = field2;
                        boundField2 = boundField;
                        typeToken3 = typeToken2;
                        z5 = z3;
                        z6 = false;
                        fieldArr = declaredFields;
                        i3 = i4;
                        if (boundField2 == null) {
                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + boundField2.a + "'; conflict is caused by fields " + ReflectionHelper.c(boundField2.b) + " and " + ReflectionHelper.c(field));
                        }
                    } else {
                        typeToken3 = typeToken5;
                        cls4 = cls4;
                        fieldArr = declaredFields;
                        z4 = z11;
                        z6 = z12;
                        i2 = length;
                        i3 = i4;
                        z5 = z10;
                    }
                    i4 = i3 + 1;
                    this = this;
                    gson = gson;
                    z10 = z5;
                    typeToken5 = typeToken3;
                    declaredFields = fieldArr;
                    cls4 = cls4;
                    z11 = z4;
                    length = i2;
                    z12 = z6;
                }
                Class cls5 = cls4;
                typeToken5 = new TypeToken(C$Gson$Types.f(typeToken5.b, cls5, cls5.getGenericSuperclass(), new HashMap()));
                cls4 = typeToken5.a;
                cls3 = cls;
                z10 = z10;
            }
        }
        return linkedHashMap;
    }

    public final boolean d(Field field, boolean z) {
        Class<?> type = field.getType();
        Excluder excluder = this.g;
        excluder.getClass();
        if (Excluder.c(type) || excluder.b(type, z) || (136 & field.getModifiers()) != 0 || field.isSynthetic() || Excluder.c(field.getType())) {
            return false;
        }
        List list = z ? excluder.f : excluder.g;
        if (list.isEmpty()) {
            return true;
        }
        new FieldAttributes(field);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ExclusionStrategy) it.next()).b()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class FieldReflectionAdapter<T> extends Adapter<T, T> {
        public final ObjectConstructor b;

        public FieldReflectionAdapter(ObjectConstructor objectConstructor, LinkedHashMap linkedHashMap) {
            super(linkedHashMap);
            this.b = objectConstructor;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object d() {
            return this.b.a();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void f(Object obj, JsonReader jsonReader, BoundField boundField) {
            boundField.b(jsonReader, obj);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object e(Object obj) {
            return obj;
        }
    }
}
