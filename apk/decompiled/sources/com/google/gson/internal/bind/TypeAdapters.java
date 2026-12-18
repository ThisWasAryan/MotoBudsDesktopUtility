package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import defpackage.y5;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class TypeAdapters {
    public static final TypeAdapterFactory A;
    public static final TypeAdapterFactory B;
    public static final TypeAdapterFactory a = new AnonymousClass31(Class.class, new AnonymousClass1().a());
    public static final TypeAdapterFactory b = new AnonymousClass31(BitSet.class, new AnonymousClass2().a());
    public static final TypeAdapter c;
    public static final TypeAdapterFactory d;
    public static final TypeAdapterFactory e;
    public static final TypeAdapterFactory f;
    public static final TypeAdapterFactory g;
    public static final TypeAdapterFactory h;
    public static final TypeAdapterFactory i;
    public static final TypeAdapterFactory j;
    public static final TypeAdapter k;
    public static final TypeAdapterFactory l;
    public static final TypeAdapter m;
    public static final TypeAdapter n;
    public static final TypeAdapter o;
    public static final TypeAdapterFactory p;
    public static final TypeAdapterFactory q;
    public static final TypeAdapterFactory r;
    public static final TypeAdapterFactory s;
    public static final TypeAdapterFactory t;
    public static final TypeAdapterFactory u;
    public static final TypeAdapterFactory v;
    public static final TypeAdapterFactory w;
    public static final TypeAdapterFactory x;
    public static final TypeAdapterFactory y;
    public static final TypeAdapter z;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends TypeAdapter<Class> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$10, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass10 extends TypeAdapter<AtomicIntegerArray> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            ArrayList arrayList = new ArrayList();
            jsonReader.a();
            while (jsonReader.F()) {
                try {
                    arrayList.add(Integer.valueOf(jsonReader.R()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            jsonReader.f();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
            jsonWriter.c();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                jsonWriter.M(atomicIntegerArray.get(i));
            }
            jsonWriter.f();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$11, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass11 extends TypeAdapter<Number> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            try {
                return Long.valueOf(jsonReader.T());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Number number = (Number) obj;
            if (number == null) {
                jsonWriter.s();
            } else {
                jsonWriter.M(number.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$12, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass12 extends TypeAdapter<Number> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() != JsonToken.n) {
                return Float.valueOf((float) jsonReader.O());
            }
            jsonReader.g0();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Number numberValueOf = (Number) obj;
            if (numberValueOf == null) {
                jsonWriter.s();
                return;
            }
            if (!(numberValueOf instanceof Float)) {
                numberValueOf = Float.valueOf(numberValueOf.floatValue());
            }
            jsonWriter.R(numberValueOf);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$13, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass13 extends TypeAdapter<Number> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() != JsonToken.n) {
                return Double.valueOf(jsonReader.O());
            }
            jsonReader.g0();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Number number = (Number) obj;
            if (number == null) {
                jsonWriter.s();
            } else {
                jsonWriter.H(number.doubleValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$14, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass14 extends TypeAdapter<Character> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            String strN0 = jsonReader.n0();
            if (strN0.length() == 1) {
                return Character.valueOf(strN0.charAt(0));
            }
            StringBuilder sbS = l.s("Expecting character, got: ", strN0, "; at ");
            sbS.append(jsonReader.s());
            throw new JsonSyntaxException(sbS.toString());
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Character ch = (Character) obj;
            jsonWriter.T(ch == null ? null : String.valueOf(ch));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$15, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass15 extends TypeAdapter<String> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenX0 = jsonReader.x0();
            if (jsonTokenX0 != JsonToken.n) {
                return jsonTokenX0 == JsonToken.m ? Boolean.toString(jsonReader.M()) : jsonReader.n0();
            }
            jsonReader.g0();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            jsonWriter.T((String) obj);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$16, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass16 extends TypeAdapter<BigDecimal> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            String strN0 = jsonReader.n0();
            try {
                return new BigDecimal(strN0);
            } catch (NumberFormatException e) {
                j.s(l.s("Failed parsing '", strN0, "' as BigDecimal; at path "), jsonReader.s(), e);
                return null;
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            jsonWriter.R((BigDecimal) obj);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$17, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass17 extends TypeAdapter<BigInteger> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            String strN0 = jsonReader.n0();
            try {
                return new BigInteger(strN0);
            } catch (NumberFormatException e) {
                j.s(l.s("Failed parsing '", strN0, "' as BigInteger; at path "), jsonReader.s(), e);
                return null;
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            jsonWriter.R((BigInteger) obj);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$18, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass18 extends TypeAdapter<LazilyParsedNumber> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() != JsonToken.n) {
                return new LazilyParsedNumber(jsonReader.n0());
            }
            jsonReader.g0();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            jsonWriter.R((LazilyParsedNumber) obj);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$19, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass19 extends TypeAdapter<StringBuilder> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() != JsonToken.n) {
                return new StringBuilder(jsonReader.n0());
            }
            jsonReader.g0();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            StringBuilder sb = (StringBuilder) obj;
            jsonWriter.T(sb == null ? null : sb.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 extends TypeAdapter<BitSet> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            boolean zM;
            BitSet bitSet = new BitSet();
            jsonReader.a();
            JsonToken jsonTokenX0 = jsonReader.x0();
            int i = 0;
            while (jsonTokenX0 != JsonToken.g) {
                int iOrdinal = jsonTokenX0.ordinal();
                if (iOrdinal == 5 || iOrdinal == 6) {
                    int iR = jsonReader.R();
                    if (iR == 0) {
                        zM = false;
                    } else {
                        if (iR != 1) {
                            StringBuilder sbP = e3.p("Invalid bitset value ", iR, ", expected 0 or 1; at path ");
                            sbP.append(jsonReader.s());
                            throw new JsonSyntaxException(sbP.toString());
                        }
                        zM = true;
                    }
                } else {
                    if (iOrdinal != 7) {
                        StringBuilder sb = new StringBuilder("Invalid bitset value type: ");
                        sb.append(jsonTokenX0);
                        String strW = jsonReader.w();
                        sb.append("; at path ");
                        sb.append(strW);
                        throw new JsonSyntaxException(sb.toString());
                    }
                    zM = jsonReader.M();
                }
                if (zM) {
                    bitSet.set(i);
                }
                i++;
                jsonTokenX0 = jsonReader.x0();
            }
            jsonReader.f();
            return bitSet;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            BitSet bitSet = (BitSet) obj;
            jsonWriter.c();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                jsonWriter.M(bitSet.get(i) ? 1L : 0L);
            }
            jsonWriter.f();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$20, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass20 extends TypeAdapter<StringBuffer> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() != JsonToken.n) {
                return new StringBuffer(jsonReader.n0());
            }
            jsonReader.g0();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            StringBuffer stringBuffer = (StringBuffer) obj;
            jsonWriter.T(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$21, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass21 extends TypeAdapter<URL> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            String strN0 = jsonReader.n0();
            if ("null".equals(strN0)) {
                return null;
            }
            return new URL(strN0);
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            URL url = (URL) obj;
            jsonWriter.T(url == null ? null : url.toExternalForm());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$22, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass22 extends TypeAdapter<URI> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            try {
                String strN0 = jsonReader.n0();
                if ("null".equals(strN0)) {
                    return null;
                }
                return new URI(strN0);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            URI uri = (URI) obj;
            jsonWriter.T(uri == null ? null : uri.toASCIIString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$23, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass23 extends TypeAdapter<InetAddress> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() != JsonToken.n) {
                return InetAddress.getByName(jsonReader.n0());
            }
            jsonReader.g0();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            InetAddress inetAddress = (InetAddress) obj;
            jsonWriter.T(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$24, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass24 extends TypeAdapter<UUID> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            String strN0 = jsonReader.n0();
            try {
                return UUID.fromString(strN0);
            } catch (IllegalArgumentException e) {
                j.s(l.s("Failed parsing '", strN0, "' as UUID; at path "), jsonReader.s(), e);
                return null;
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            UUID uuid = (UUID) obj;
            jsonWriter.T(uuid == null ? null : uuid.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$25, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass25 extends TypeAdapter<Currency> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            String strN0 = jsonReader.n0();
            try {
                return Currency.getInstance(strN0);
            } catch (IllegalArgumentException e) {
                j.s(l.s("Failed parsing '", strN0, "' as Currency; at path "), jsonReader.s(), e);
                return null;
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            jsonWriter.T(((Currency) obj).getCurrencyCode());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$26, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass26 extends TypeAdapter<Calendar> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            jsonReader.c();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (jsonReader.x0() != JsonToken.i) {
                String strA0 = jsonReader.a0();
                int iR = jsonReader.R();
                if ("year".equals(strA0)) {
                    i = iR;
                } else if ("month".equals(strA0)) {
                    i2 = iR;
                } else if ("dayOfMonth".equals(strA0)) {
                    i3 = iR;
                } else if ("hourOfDay".equals(strA0)) {
                    i4 = iR;
                } else if ("minute".equals(strA0)) {
                    i5 = iR;
                } else if ("second".equals(strA0)) {
                    i6 = iR;
                }
            }
            jsonReader.g();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Calendar calendar = (Calendar) obj;
            if (calendar == null) {
                jsonWriter.s();
                return;
            }
            jsonWriter.d();
            jsonWriter.i("year");
            jsonWriter.M(calendar.get(1));
            jsonWriter.i("month");
            jsonWriter.M(calendar.get(2));
            jsonWriter.i("dayOfMonth");
            jsonWriter.M(calendar.get(5));
            jsonWriter.i("hourOfDay");
            jsonWriter.M(calendar.get(11));
            jsonWriter.i("minute");
            jsonWriter.M(calendar.get(12));
            jsonWriter.i("second");
            jsonWriter.M(calendar.get(13));
            jsonWriter.g();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$27, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass27 extends TypeAdapter<Locale> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.n0(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Locale locale = (Locale) obj;
            jsonWriter.T(locale == null ? null : locale.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$28, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass28 extends TypeAdapter<JsonElement> {
        public static JsonElement d(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
            int iOrdinal = jsonToken.ordinal();
            if (iOrdinal == 5) {
                return new JsonPrimitive(jsonReader.n0());
            }
            if (iOrdinal == 6) {
                return new JsonPrimitive(new LazilyParsedNumber(jsonReader.n0()));
            }
            if (iOrdinal == 7) {
                return new JsonPrimitive(Boolean.valueOf(jsonReader.M()));
            }
            if (iOrdinal == 8) {
                jsonReader.g0();
                return JsonNull.f;
            }
            j.k(jsonToken, "Unexpected token: ");
            return null;
        }

        public static void e(JsonWriter jsonWriter, JsonElement jsonElement) throws IOException {
            if (jsonElement == null || (jsonElement instanceof JsonNull)) {
                jsonWriter.s();
                return;
            }
            if (jsonElement instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
                Serializable serializable = jsonPrimitive.f;
                if (serializable instanceof Number) {
                    jsonWriter.R(jsonPrimitive.c());
                    return;
                } else if (serializable instanceof Boolean) {
                    jsonWriter.a0(jsonPrimitive.b());
                    return;
                } else {
                    jsonWriter.T(jsonPrimitive.e());
                    return;
                }
            }
            boolean z = jsonElement instanceof JsonArray;
            if (z) {
                jsonWriter.c();
                if (!z) {
                    j.k(jsonElement, "Not a JSON Array: ");
                    return;
                }
                ArrayList arrayList = ((JsonArray) jsonElement).f;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    e(jsonWriter, (JsonElement) obj);
                }
                jsonWriter.f();
                return;
            }
            boolean z2 = jsonElement instanceof JsonObject;
            if (!z2) {
                y5.r(jsonElement.getClass(), "Couldn't write ");
                return;
            }
            jsonWriter.d();
            if (!z2) {
                j.k(jsonElement, "Not a JSON Object: ");
                return;
            }
            for (Map.Entry entry : ((JsonObject) jsonElement).f.entrySet()) {
                jsonWriter.i((String) entry.getKey());
                e(jsonWriter, (JsonElement) entry.getValue());
            }
            jsonWriter.g();
        }

        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            JsonElement jsonArray;
            JsonElement jsonArray2;
            if (jsonReader instanceof JsonTreeReader) {
                JsonTreeReader jsonTreeReader = (JsonTreeReader) jsonReader;
                JsonToken jsonTokenX0 = jsonTreeReader.x0();
                if (jsonTokenX0 == JsonToken.j || jsonTokenX0 == JsonToken.g || jsonTokenX0 == JsonToken.i || jsonTokenX0 == JsonToken.o) {
                    h9.v(jsonTokenX0, " when reading a JsonElement.", "Unexpected ");
                    return null;
                }
                JsonElement jsonElement = (JsonElement) jsonTreeReader.t1();
                jsonTreeReader.T0();
                return jsonElement;
            }
            JsonToken jsonTokenX1 = jsonReader.x0();
            int iOrdinal = jsonTokenX1.ordinal();
            if (iOrdinal == 0) {
                jsonReader.a();
                jsonArray = new JsonArray();
            } else if (iOrdinal != 2) {
                jsonArray = null;
            } else {
                jsonReader.c();
                jsonArray = new JsonObject();
            }
            if (jsonArray == null) {
                return d(jsonReader, jsonTokenX1);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (jsonReader.F()) {
                    String strA0 = jsonArray instanceof JsonObject ? jsonReader.a0() : null;
                    JsonToken jsonTokenX2 = jsonReader.x0();
                    int iOrdinal2 = jsonTokenX2.ordinal();
                    if (iOrdinal2 == 0) {
                        jsonReader.a();
                        jsonArray2 = new JsonArray();
                    } else if (iOrdinal2 != 2) {
                        jsonArray2 = null;
                    } else {
                        jsonReader.c();
                        jsonArray2 = new JsonObject();
                    }
                    boolean z = jsonArray2 != null;
                    if (jsonArray2 == null) {
                        jsonArray2 = d(jsonReader, jsonTokenX2);
                    }
                    if (jsonArray instanceof JsonArray) {
                        ((JsonArray) jsonArray).f.add(jsonArray2);
                    } else {
                        ((JsonObject) jsonArray).f.put(strA0, jsonArray2);
                    }
                    if (z) {
                        arrayDeque.addLast(jsonArray);
                        jsonArray = jsonArray2;
                    }
                } else {
                    if (jsonArray instanceof JsonArray) {
                        jsonReader.f();
                    } else {
                        jsonReader.g();
                    }
                    if (arrayDeque.isEmpty()) {
                        return jsonArray;
                    }
                    jsonArray = (JsonElement) arrayDeque.removeLast();
                }
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final /* bridge */ /* synthetic */ void c(JsonWriter jsonWriter, Object obj) throws IOException {
            e(jsonWriter, (JsonElement) obj);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$29, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass29 implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public final TypeAdapter a(Gson gson, TypeToken typeToken) {
            Class superclass = typeToken.a;
            if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                return null;
            }
            if (!superclass.isEnum()) {
                superclass = superclass.getSuperclass();
            }
            return new EnumTypeAdapter(superclass);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass3 extends TypeAdapter<Boolean> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenX0 = jsonReader.x0();
            if (jsonTokenX0 != JsonToken.n) {
                return jsonTokenX0 == JsonToken.k ? Boolean.valueOf(Boolean.parseBoolean(jsonReader.n0())) : Boolean.valueOf(jsonReader.M());
            }
            jsonReader.g0();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            jsonWriter.O((Boolean) obj);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$30, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass30 implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public final TypeAdapter a(Gson gson, TypeToken typeToken) {
            typeToken.equals(null);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$31, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass31 implements TypeAdapterFactory {
        public final /* synthetic */ Class f;
        public final /* synthetic */ TypeAdapter g;

        public AnonymousClass31(Class cls, TypeAdapter typeAdapter) {
            this.f = cls;
            this.g = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public final TypeAdapter a(Gson gson, TypeToken typeToken) {
            if (typeToken.a == this.f) {
                return this.g;
            }
            return null;
        }

        public final String toString() {
            return "Factory[type=" + this.f.getName() + ",adapter=" + this.g + "]";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$32, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass32 implements TypeAdapterFactory {
        public final /* synthetic */ Class f;
        public final /* synthetic */ Class g;
        public final /* synthetic */ TypeAdapter h;

        public AnonymousClass32(Class cls, Class cls2, TypeAdapter typeAdapter) {
            this.f = cls;
            this.g = cls2;
            this.h = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public final TypeAdapter a(Gson gson, TypeToken typeToken) {
            Class cls = typeToken.a;
            if (cls == this.f || cls == this.g) {
                return this.h;
            }
            return null;
        }

        public final String toString() {
            return "Factory[type=" + this.g.getName() + "+" + this.f.getName() + ",adapter=" + this.h + "]";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$35, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass35 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[6] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[5] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[7] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[2] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[8] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass4 extends TypeAdapter<Boolean> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() != JsonToken.n) {
                return Boolean.valueOf(jsonReader.n0());
            }
            jsonReader.g0();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Boolean bool = (Boolean) obj;
            jsonWriter.T(bool == null ? "null" : bool.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass5 extends TypeAdapter<Number> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            try {
                int iR = jsonReader.R();
                if (iR <= 255 && iR >= -128) {
                    return Byte.valueOf((byte) iR);
                }
                StringBuilder sbP = e3.p("Lossy conversion from ", iR, " to byte; at path ");
                sbP.append(jsonReader.s());
                throw new JsonSyntaxException(sbP.toString());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Number number = (Number) obj;
            if (number == null) {
                jsonWriter.s();
            } else {
                jsonWriter.M(number.byteValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass6 extends TypeAdapter<Number> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            try {
                int iR = jsonReader.R();
                if (iR <= 65535 && iR >= -32768) {
                    return Short.valueOf((short) iR);
                }
                StringBuilder sbP = e3.p("Lossy conversion from ", iR, " to short; at path ");
                sbP.append(jsonReader.s());
                throw new JsonSyntaxException(sbP.toString());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Number number = (Number) obj;
            if (number == null) {
                jsonWriter.s();
            } else {
                jsonWriter.M(number.shortValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass7 extends TypeAdapter<Number> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            try {
                return Integer.valueOf(jsonReader.R());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Number number = (Number) obj;
            if (number == null) {
                jsonWriter.s();
            } else {
                jsonWriter.M(number.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass8 extends TypeAdapter<AtomicInteger> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) {
            try {
                return new AtomicInteger(jsonReader.R());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            jsonWriter.M(((AtomicInteger) obj).get());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass9 extends TypeAdapter<AtomicBoolean> {
        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) {
            return new AtomicBoolean(jsonReader.M());
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            jsonWriter.a0(((AtomicBoolean) obj).get());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {
        public final HashMap a = new HashMap();
        public final HashMap b = new HashMap();
        public final HashMap c = new HashMap();

        public EnumTypeAdapter(final Class cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new PrivilegedAction<Field[]>() { // from class: com.google.gson.internal.bind.TypeAdapters.EnumTypeAdapter.1
                    @Override // java.security.PrivilegedAction
                    public final Field[] run() {
                        Field[] declaredFields = cls.getDeclaredFields();
                        ArrayList arrayList = new ArrayList(declaredFields.length);
                        for (Field field2 : declaredFields) {
                            if (field2.isEnumConstant()) {
                                arrayList.add(field2);
                            }
                        }
                        Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                        AccessibleObject.setAccessible(fieldArr, true);
                        return fieldArr;
                    }
                })) {
                    Enum r5 = (Enum) field.get(null);
                    String strName = r5.name();
                    String string = r5.toString();
                    SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                    if (serializedName != null) {
                        strName = serializedName.value();
                        for (String str : serializedName.alternate()) {
                            this.a.put(str, r5);
                        }
                    }
                    this.a.put(strName, r5);
                    this.b.put(string, r5);
                    this.c.put(r5, strName);
                }
            } catch (IllegalAccessException e) {
                j.i(e);
                throw null;
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.x0() == JsonToken.n) {
                jsonReader.g0();
                return null;
            }
            String strN0 = jsonReader.n0();
            Enum r0 = (Enum) this.a.get(strN0);
            return r0 == null ? (Enum) this.b.get(strN0) : r0;
        }

        @Override // com.google.gson.TypeAdapter
        public final void c(JsonWriter jsonWriter, Object obj) throws IOException {
            Enum r2 = (Enum) obj;
            jsonWriter.T(r2 == null ? null : (String) this.c.get(r2));
        }
    }

    static {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        c = new AnonymousClass4();
        d = new AnonymousClass32(Boolean.TYPE, Boolean.class, anonymousClass3);
        e = new AnonymousClass32(Byte.TYPE, Byte.class, new AnonymousClass5());
        f = new AnonymousClass32(Short.TYPE, Short.class, new AnonymousClass6());
        g = new AnonymousClass32(Integer.TYPE, Integer.class, new AnonymousClass7());
        h = new AnonymousClass31(AtomicInteger.class, new AnonymousClass8().a());
        i = new AnonymousClass31(AtomicBoolean.class, new AnonymousClass9().a());
        j = new AnonymousClass31(AtomicIntegerArray.class, new AnonymousClass10().a());
        k = new AnonymousClass11();
        l = new AnonymousClass32(Character.TYPE, Character.class, new AnonymousClass14());
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        m = new AnonymousClass16();
        n = new AnonymousClass17();
        o = new AnonymousClass18();
        p = new AnonymousClass31(String.class, anonymousClass15);
        q = new AnonymousClass31(StringBuilder.class, new AnonymousClass19());
        r = new AnonymousClass31(StringBuffer.class, new AnonymousClass20());
        s = new AnonymousClass31(URL.class, new AnonymousClass21());
        t = new AnonymousClass31(URI.class, new AnonymousClass22());
        final AnonymousClass23 anonymousClass23 = new AnonymousClass23();
        final Class<InetAddress> cls = InetAddress.class;
        u = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            @Override // com.google.gson.TypeAdapterFactory
            public final TypeAdapter a(Gson gson, TypeToken typeToken) {
                final Class<?> cls2 = typeToken.a;
                if (cls.isAssignableFrom(cls2)) {
                    return new TypeAdapter<Object>() { // from class: com.google.gson.internal.bind.TypeAdapters.34.1
                        @Override // com.google.gson.TypeAdapter
                        public final Object b(JsonReader jsonReader) {
                            Object objB = anonymousClass23.b(jsonReader);
                            if (objB != null) {
                                Class cls3 = cls2;
                                if (!cls3.isInstance(objB)) {
                                    throw new JsonSyntaxException("Expected a " + cls3.getName() + " but was " + objB.getClass().getName() + "; at path " + jsonReader.s());
                                }
                            }
                            return objB;
                        }

                        @Override // com.google.gson.TypeAdapter
                        public final void c(JsonWriter jsonWriter, Object obj) {
                            anonymousClass23.c(jsonWriter, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + anonymousClass23 + "]";
            }
        };
        v = new AnonymousClass31(UUID.class, new AnonymousClass24());
        w = new AnonymousClass31(Currency.class, new AnonymousClass25().a());
        final AnonymousClass26 anonymousClass26 = new AnonymousClass26();
        x = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            @Override // com.google.gson.TypeAdapterFactory
            public final TypeAdapter a(Gson gson, TypeToken typeToken) {
                Class cls2 = typeToken.a;
                if (cls2 == Calendar.class || cls2 == GregorianCalendar.class) {
                    return anonymousClass26;
                }
                return null;
            }

            public final String toString() {
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + anonymousClass26 + "]";
            }
        };
        y = new AnonymousClass31(Locale.class, new AnonymousClass27());
        final AnonymousClass28 anonymousClass28 = new AnonymousClass28();
        z = anonymousClass28;
        final Class<JsonElement> cls2 = JsonElement.class;
        A = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            @Override // com.google.gson.TypeAdapterFactory
            public final TypeAdapter a(Gson gson, TypeToken typeToken) {
                final Class cls3 = typeToken.a;
                if (cls2.isAssignableFrom(cls3)) {
                    return new TypeAdapter<Object>() { // from class: com.google.gson.internal.bind.TypeAdapters.34.1
                        @Override // com.google.gson.TypeAdapter
                        public final Object b(JsonReader jsonReader) {
                            Object objB = anonymousClass28.b(jsonReader);
                            if (objB != null) {
                                Class cls4 = cls3;
                                if (!cls4.isInstance(objB)) {
                                    throw new JsonSyntaxException("Expected a " + cls4.getName() + " but was " + objB.getClass().getName() + "; at path " + jsonReader.s());
                                }
                            }
                            return objB;
                        }

                        @Override // com.google.gson.TypeAdapter
                        public final void c(JsonWriter jsonWriter, Object obj) {
                            anonymousClass28.c(jsonWriter, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls2.getName() + ",adapter=" + anonymousClass28 + "]";
            }
        };
        B = new AnonymousClass29();
    }

    public static TypeAdapterFactory a(Class cls, TypeAdapter typeAdapter) {
        return new AnonymousClass31(cls, typeAdapter);
    }

    public static TypeAdapterFactory b(Class cls, Class cls2, TypeAdapter typeAdapter) {
        return new AnonymousClass32(cls, cls2, typeAdapter);
    }
}
