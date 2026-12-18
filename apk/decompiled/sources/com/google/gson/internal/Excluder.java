package com.google.gson.internal;

import com.google.gson.ExclusionStrategy;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import defpackage.j;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class Excluder implements TypeAdapterFactory, Cloneable {
    public static final Excluder h;
    public List f;
    public List g;

    static {
        Excluder excluder = new Excluder();
        List list = Collections.EMPTY_LIST;
        excluder.f = list;
        excluder.g = list;
        h = excluder;
    }

    public static boolean c(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || (cls.getModifiers() & 8) != 0) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final TypeAdapter a(final Gson gson, final TypeToken typeToken) {
        Class cls = typeToken.a;
        boolean zC = c(cls);
        final boolean z = zC || b(cls, true);
        final boolean z2 = zC || b(cls, false);
        if (z || z2) {
            return new TypeAdapter<Object>() { // from class: com.google.gson.internal.Excluder.1
                public TypeAdapter a;

                @Override // com.google.gson.TypeAdapter
                public final Object b(JsonReader jsonReader) throws IOException {
                    if (z2) {
                        jsonReader.T0();
                        return null;
                    }
                    TypeAdapter typeAdapterE = this.a;
                    if (typeAdapterE == null) {
                        typeAdapterE = gson.e(Excluder.this, typeToken);
                        this.a = typeAdapterE;
                    }
                    return typeAdapterE.b(jsonReader);
                }

                @Override // com.google.gson.TypeAdapter
                public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
                    if (z) {
                        jsonWriter.s();
                        return;
                    }
                    TypeAdapter typeAdapterE = this.a;
                    if (typeAdapterE == null) {
                        typeAdapterE = gson.e(Excluder.this, typeToken);
                        this.a = typeAdapterE;
                    }
                    typeAdapterE.c(jsonWriter, obj);
                }
            };
        }
        return null;
    }

    public final boolean b(Class cls, boolean z) {
        Iterator it = (z ? this.f : this.g).iterator();
        while (it.hasNext()) {
            if (((ExclusionStrategy) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    public final Object clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            j.i(e);
            return null;
        }
    }
}
