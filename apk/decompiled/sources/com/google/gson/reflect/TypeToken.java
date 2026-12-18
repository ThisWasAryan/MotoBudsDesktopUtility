package com.google.gson.reflect;

import com.google.gson.internal.C$Gson$Types;
import defpackage.j;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class TypeToken<T> {
    public final Class a;
    public final Type b;
    public final int c;

    public TypeToken() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == TypeToken.class) {
                Type typeA = C$Gson$Types.a(parameterizedType.getActualTypeArguments()[0]);
                this.b = typeA;
                this.a = C$Gson$Types.e(typeA);
                this.c = typeA.hashCode();
                return;
            }
        } else if (genericSuperclass == TypeToken.class) {
            j.m("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
            throw null;
        }
        j.m("Must only create direct subclasses of TypeToken");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return C$Gson$Types.c(this.b, ((TypeToken) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return C$Gson$Types.g(this.b);
    }

    public TypeToken(Type type) {
        Objects.requireNonNull(type);
        Type typeA = C$Gson$Types.a(type);
        this.b = typeA;
        this.a = C$Gson$Types.e(typeA);
        this.c = typeA.hashCode();
    }
}
