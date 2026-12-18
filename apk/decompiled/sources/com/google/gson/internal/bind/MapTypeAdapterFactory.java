package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import defpackage.e3;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class MapTypeAdapterFactory implements TypeAdapterFactory {
    public final ConstructorConstructor f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {
        public final TypeAdapter a;
        public final TypeAdapter b;
        public final ObjectConstructor c;

        public Adapter(MapTypeAdapterFactory mapTypeAdapterFactory, Gson gson, Type type, TypeAdapter typeAdapter, Type type2, TypeAdapter typeAdapter2, ObjectConstructor objectConstructor) {
            this.a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter2, type2);
            this.c = objectConstructor;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenX0 = jsonReader.x0();
            if (jsonTokenX0 == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            Map map = (Map) this.c.a();
            JsonToken jsonToken = JsonToken.f;
            TypeAdapter typeAdapter = this.b;
            TypeAdapter typeAdapter2 = this.a;
            if (jsonTokenX0 != jsonToken) {
                jsonReader.c();
                while (jsonReader.F()) {
                    JsonReaderInternalAccess.a.a(jsonReader);
                    Object objB = ((TypeAdapterRuntimeTypeWrapper) typeAdapter2).b.b(jsonReader);
                    if (map.put(objB, ((TypeAdapterRuntimeTypeWrapper) typeAdapter).b.b(jsonReader)) != null) {
                        throw new JsonSyntaxException(e3.h(objB, "duplicate key: "));
                    }
                }
                jsonReader.g();
                return map;
            }
            jsonReader.a();
            while (jsonReader.F()) {
                jsonReader.a();
                Object objB2 = ((TypeAdapterRuntimeTypeWrapper) typeAdapter2).b.b(jsonReader);
                if (map.put(objB2, ((TypeAdapterRuntimeTypeWrapper) typeAdapter).b.b(jsonReader)) != null) {
                    throw new JsonSyntaxException(e3.h(objB2, "duplicate key: "));
                }
                jsonReader.f();
            }
            jsonReader.f();
            return map;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Map map = (Map) obj;
            if (map == null) {
                jsonWriter.s();
                return;
            }
            jsonWriter.d();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                jsonWriter.i(String.valueOf(entry.getKey()));
                this.b.c(jsonWriter, entry.getValue());
            }
            jsonWriter.g();
        }
    }

    public MapTypeAdapterFactory(ConstructorConstructor constructorConstructor) {
        this.f = constructorConstructor;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final TypeAdapter a(Gson gson, TypeToken typeToken) {
        Type[] actualTypeArguments;
        Type type = typeToken.b;
        Class cls = typeToken.a;
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            if (type instanceof WildcardType) {
                type = ((WildcardType) type).getUpperBounds()[0];
            }
            C$Gson$Preconditions.a(Map.class.isAssignableFrom(cls));
            Type typeF = C$Gson$Types.f(type, cls, C$Gson$Types.d(type, cls, Map.class), new HashMap());
            actualTypeArguments = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        return new Adapter(this, gson, actualTypeArguments[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? TypeAdapters.c : gson.d(new TypeToken(type2)), actualTypeArguments[1], gson.d(new TypeToken(actualTypeArguments[1])), this.f.b(typeToken));
    }
}
