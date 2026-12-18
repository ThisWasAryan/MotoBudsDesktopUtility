package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonWriter;
import defpackage.e3;
import defpackage.y5;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class JsonTreeWriter extends JsonWriter {
    public static final JsonPrimitive r;
    public String q;

    static {
        new Writer() { // from class: com.google.gson.internal.bind.JsonTreeWriter.1
            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                throw new AssertionError();
            }

            @Override // java.io.Writer, java.io.Flushable
            public final void flush() {
                throw new AssertionError();
            }

            @Override // java.io.Writer
            public final void write(char[] cArr, int i, int i2) {
                throw new AssertionError();
            }
        };
        r = new JsonPrimitive("closed");
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void H(double d) {
        if (this.j || !(Double.isNaN(d) || Double.isInfinite(d))) {
            g0(new JsonPrimitive(Double.valueOf(d)));
        } else {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d);
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void M(long j) {
        g0(new JsonPrimitive(Long.valueOf(j)));
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void O(Boolean bool) {
        if (bool == null) {
            g0(JsonNull.f);
        } else {
            g0(new JsonPrimitive(bool));
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void R(Number number) {
        if (number == null) {
            g0(JsonNull.f);
            return;
        }
        if (!this.j) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                y5.p(number, "JSON forbids NaN and infinities: ");
                return;
            }
        }
        g0(new JsonPrimitive(number));
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void T(String str) {
        if (str == null) {
            g0(JsonNull.f);
        } else {
            g0(new JsonPrimitive(str));
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void a0(boolean z) {
        g0(new JsonPrimitive(Boolean.valueOf(z)));
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void c() {
        g0(new JsonArray());
        throw null;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void d() {
        g0(new JsonObject());
        throw null;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void f() {
        throw null;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void g() {
        throw null;
    }

    public final void g0(JsonElement jsonElement) {
        this.q.getClass();
        if (!(jsonElement instanceof JsonNull) || this.m) {
            JsonObject jsonObject = (JsonObject) ((JsonElement) e3.d(null, 1));
            jsonObject.f.put(this.q, jsonElement);
        }
        this.q = null;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void i(String str) {
        Objects.requireNonNull(str, "name == null");
        throw null;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter s() {
        g0(JsonNull.f);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public final void flush() {
    }
}
