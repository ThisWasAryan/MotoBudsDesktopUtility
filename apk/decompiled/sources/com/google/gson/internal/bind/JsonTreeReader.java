package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import defpackage.h9;
import defpackage.j;
import defpackage.y5;
import java.io.Reader;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class JsonTreeReader extends JsonReader {
    public static final Object y;
    public Object[] u;
    public int v;
    public String[] w;
    public int[] x;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.JsonTreeReader$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[4] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[9] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        new Reader() { // from class: com.google.gson.internal.bind.JsonTreeReader.1
            @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                throw new AssertionError();
            }

            @Override // java.io.Reader
            public final int read(char[] cArr, int i, int i2) {
                throw new AssertionError();
            }
        };
        y = new Object();
    }

    public final void A1(Object obj) {
        int i = this.v;
        Object[] objArr = this.u;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.u = Arrays.copyOf(objArr, i2);
            this.x = Arrays.copyOf(this.x, i2);
            this.w = (String[]) Arrays.copyOf(this.w, i2);
        }
        Object[] objArr2 = this.u;
        int i3 = this.v;
        this.v = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // com.google.gson.stream.JsonReader
    public final boolean F() {
        JsonToken jsonTokenX0 = x0();
        return (jsonTokenX0 == JsonToken.i || jsonTokenX0 == JsonToken.g || jsonTokenX0 == JsonToken.o) ? false : true;
    }

    @Override // com.google.gson.stream.JsonReader
    public final boolean M() {
        f1(JsonToken.m);
        boolean zB = ((JsonPrimitive) x1()).b();
        int i = this.v;
        if (i > 0) {
            int[] iArr = this.x;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zB;
    }

    @Override // com.google.gson.stream.JsonReader
    public final double O() throws MalformedJsonException {
        JsonToken jsonTokenX0 = x0();
        JsonToken jsonToken = JsonToken.l;
        if (jsonTokenX0 != jsonToken && jsonTokenX0 != JsonToken.k) {
            StringBuilder sb = new StringBuilder("Expected ");
            sb.append(jsonToken);
            sb.append(" but was ");
            sb.append(jsonTokenX0);
            y5.i(l1(), sb);
            return 0.0d;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) t1();
        double dDoubleValue = jsonPrimitive.f instanceof Number ? jsonPrimitive.c().doubleValue() : Double.parseDouble(jsonPrimitive.e());
        if (!this.g && (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dDoubleValue);
        }
        x1();
        int i = this.v;
        if (i > 0) {
            int[] iArr = this.x;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dDoubleValue;
    }

    @Override // com.google.gson.stream.JsonReader
    public final int R() {
        JsonToken jsonTokenX0 = x0();
        JsonToken jsonToken = JsonToken.l;
        if (jsonTokenX0 != jsonToken && jsonTokenX0 != JsonToken.k) {
            StringBuilder sb = new StringBuilder("Expected ");
            sb.append(jsonToken);
            sb.append(" but was ");
            sb.append(jsonTokenX0);
            y5.i(l1(), sb);
            return 0;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) t1();
        int iIntValue = jsonPrimitive.f instanceof Number ? jsonPrimitive.c().intValue() : Integer.parseInt(jsonPrimitive.e());
        x1();
        int i = this.v;
        if (i > 0) {
            int[] iArr = this.x;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iIntValue;
    }

    @Override // com.google.gson.stream.JsonReader
    public final long T() {
        JsonToken jsonTokenX0 = x0();
        JsonToken jsonToken = JsonToken.l;
        if (jsonTokenX0 != jsonToken && jsonTokenX0 != JsonToken.k) {
            StringBuilder sb = new StringBuilder("Expected ");
            sb.append(jsonToken);
            sb.append(" but was ");
            sb.append(jsonTokenX0);
            y5.i(l1(), sb);
            return 0L;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) t1();
        long jLongValue = jsonPrimitive.f instanceof Number ? jsonPrimitive.c().longValue() : Long.parseLong(jsonPrimitive.e());
        x1();
        int i = this.v;
        if (i > 0) {
            int[] iArr = this.x;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jLongValue;
    }

    @Override // com.google.gson.stream.JsonReader
    public final void T0() {
        int iOrdinal = x0().ordinal();
        if (iOrdinal == 1) {
            f();
            return;
        }
        if (iOrdinal != 9) {
            if (iOrdinal == 3) {
                g();
                return;
            }
            if (iOrdinal == 4) {
                n1(true);
                return;
            }
            x1();
            int i = this.v;
            if (i > 0) {
                int[] iArr = this.x;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public final void a() {
        f1(JsonToken.f);
        A1(((JsonArray) t1()).f.iterator());
        this.x[this.v - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    public final String a0() {
        return n1(false);
    }

    @Override // com.google.gson.stream.JsonReader
    public final void c() {
        f1(JsonToken.h);
        A1(((JsonObject) t1()).f.entrySet().iterator());
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.u = new Object[]{y};
        this.v = 1;
    }

    @Override // com.google.gson.stream.JsonReader
    public final void f() {
        f1(JsonToken.g);
        x1();
        x1();
        int i = this.v;
        if (i > 0) {
            int[] iArr = this.x;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public final void f1(JsonToken jsonToken) {
        if (x0() == jsonToken) {
            return;
        }
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(jsonToken);
        sb.append(" but was ");
        sb.append(x0());
        y5.i(l1(), sb);
    }

    @Override // com.google.gson.stream.JsonReader
    public final void g() {
        f1(JsonToken.i);
        this.w[this.v - 1] = null;
        x1();
        x1();
        int i = this.v;
        if (i > 0) {
            int[] iArr = this.x;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public final void g0() {
        f1(JsonToken.n);
        x1();
        int i = this.v;
        if (i > 0) {
            int[] iArr = this.x;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public final String i1(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.v;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.u;
            Object obj = objArr[i];
            if (obj instanceof JsonArray) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    int i3 = this.x[i];
                    if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                        i3--;
                    }
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                }
            } else if ((obj instanceof JsonObject) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append('.');
                String str = this.w[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public final String l1() {
        return " at path ".concat(i1(false));
    }

    @Override // com.google.gson.stream.JsonReader
    public final String n0() {
        JsonToken jsonTokenX0 = x0();
        JsonToken jsonToken = JsonToken.k;
        if (jsonTokenX0 != jsonToken && jsonTokenX0 != JsonToken.l) {
            StringBuilder sb = new StringBuilder("Expected ");
            sb.append(jsonToken);
            sb.append(" but was ");
            sb.append(jsonTokenX0);
            y5.i(l1(), sb);
            return null;
        }
        String strE = ((JsonPrimitive) x1()).e();
        int i = this.v;
        if (i > 0) {
            int[] iArr = this.x;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return strE;
    }

    public final String n1(boolean z) {
        f1(JsonToken.j);
        Map.Entry entry = (Map.Entry) ((Iterator) t1()).next();
        String str = (String) entry.getKey();
        this.w[this.v - 1] = z ? "<skipped>" : str;
        A1(entry.getValue());
        return str;
    }

    @Override // com.google.gson.stream.JsonReader
    public final String s() {
        return i1(true);
    }

    public final Object t1() {
        return this.u[this.v - 1];
    }

    @Override // com.google.gson.stream.JsonReader
    public final String toString() {
        return "JsonTreeReader".concat(l1());
    }

    @Override // com.google.gson.stream.JsonReader
    public final String w() {
        return i1(false);
    }

    @Override // com.google.gson.stream.JsonReader
    public final JsonToken x0() {
        if (this.v == 0) {
            return JsonToken.o;
        }
        Object objT1 = t1();
        if (objT1 instanceof Iterator) {
            boolean z = this.u[this.v - 2] instanceof JsonObject;
            Iterator it = (Iterator) objT1;
            if (!it.hasNext()) {
                return z ? JsonToken.i : JsonToken.g;
            }
            if (z) {
                return JsonToken.j;
            }
            A1(it.next());
            return x0();
        }
        if (objT1 instanceof JsonObject) {
            return JsonToken.h;
        }
        if (objT1 instanceof JsonArray) {
            return JsonToken.f;
        }
        if (objT1 instanceof JsonPrimitive) {
            Serializable serializable = ((JsonPrimitive) objT1).f;
            if (serializable instanceof String) {
                return JsonToken.k;
            }
            if (serializable instanceof Boolean) {
                return JsonToken.m;
            }
            if (serializable instanceof Number) {
                return JsonToken.l;
            }
            h9.q();
            return null;
        }
        if (objT1 instanceof JsonNull) {
            return JsonToken.n;
        }
        if (objT1 == y) {
            j.m("JsonReader is closed");
            return null;
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + objT1.getClass().getName() + " is not supported");
    }

    public final Object x1() {
        Object[] objArr = this.u;
        int i = this.v - 1;
        this.v = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }
}
