package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.l;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.NamedValueDecoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u0002\u0082\u0001\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "Lkotlinx/serialization/internal/NamedValueDecoder;", "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/json/internal/JsonPrimitiveDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeListDecoder;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
abstract class AbstractJsonTreeDecoder extends NamedValueDecoder implements JsonDecoder {
    public final Json c;
    public final JsonElement d;
    public final String e;
    public final JsonConfiguration f;

    public AbstractJsonTreeDecoder(Json json, JsonElement jsonElement, String str) {
        this.c = json;
        this.d = jsonElement;
        this.e = str;
        this.f = json.a;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final boolean F(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement jsonElementX = X(str);
        if (!(jsonElementX instanceof JsonPrimitive)) {
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of boolean", -1, a0(str), null, this.c.a.l ? e3.n(jsonElementX, -1) : null));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementX;
        try {
            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.a;
            Boolean boolB = StringOpsKt.b(jsonPrimitive.getH());
            if (boolB != null) {
                return boolB.booleanValue();
            }
            b0(jsonPrimitive, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            b0(jsonPrimitive, "boolean", str);
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final byte G(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement jsonElementX = X(str);
        if (!(jsonElementX instanceof JsonPrimitive)) {
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of byte", -1, a0(str), null, this.c.a.l ? e3.n(jsonElementX, -1) : null));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementX;
        try {
            long jH = JsonElementKt.h(jsonPrimitive);
            Byte bValueOf = (-128 > jH || jH > 127) ? null : Byte.valueOf((byte) jH);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            b0(jsonPrimitive, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            b0(jsonPrimitive, "byte", str);
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final char H(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement jsonElementX = X(str);
        if (!(jsonElementX instanceof JsonPrimitive)) {
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of char", -1, a0(str), null, this.c.a.l ? e3.n(jsonElementX, -1) : null));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementX;
        try {
            String h = jsonPrimitive.getH();
            h.getClass();
            int length = h.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return h.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            b0(jsonPrimitive, "char", str);
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final double I(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement jsonElementX = X(str);
        boolean z = jsonElementX instanceof JsonPrimitive;
        Json json = this.c;
        if (!z) {
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of double", -1, a0(str), null, json.a.l ? e3.n(jsonElementX, -1) : null));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementX;
        try {
            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.a;
            double d = Double.parseDouble(jsonPrimitive.getH());
            if (json.a.i || Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            throw new JsonDecodingException(JsonExceptionsKt.c(JsonExceptionsKt.f(Double.valueOf(d), str), -1, null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", json.a.l ? e3.n(Y(), -1) : null));
        } catch (IllegalArgumentException unused) {
            b0(jsonPrimitive, "double", str);
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final int J(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        str.getClass();
        serialDescriptor.getClass();
        JsonElement jsonElementX = X(str);
        String a = serialDescriptor.getA();
        boolean z = jsonElementX instanceof JsonPrimitive;
        Json json = this.c;
        if (z) {
            return JsonNamesMapKt.c(serialDescriptor, json, ((JsonPrimitive) jsonElementX).getH(), "");
        }
        throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of " + a, -1, a0(str), null, json.a.l ? e3.n(jsonElementX, -1) : null));
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final float K(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement jsonElementX = X(str);
        boolean z = jsonElementX instanceof JsonPrimitive;
        Json json = this.c;
        if (!z) {
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of float", -1, a0(str), null, json.a.l ? e3.n(jsonElementX, -1) : null));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementX;
        try {
            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.a;
            float f = Float.parseFloat(jsonPrimitive.getH());
            if (json.a.i || Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            throw new JsonDecodingException(JsonExceptionsKt.c(JsonExceptionsKt.f(Float.valueOf(f), str), -1, null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", json.a.l ? e3.n(Y(), -1) : null));
        } catch (IllegalArgumentException unused) {
            b0(jsonPrimitive, "float", str);
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final Decoder L(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        str.getClass();
        serialDescriptor.getClass();
        if (!StreamingJsonEncoderKt.a(serialDescriptor)) {
            this.a.add(str);
            return this;
        }
        JsonElement jsonElementX = X(str);
        String a = serialDescriptor.getA();
        boolean z = jsonElementX instanceof JsonPrimitive;
        Json json = this.c;
        if (z) {
            return new JsonDecoderForUnsignedTypes(StringJsonLexerKt.a(json, ((JsonPrimitive) jsonElementX).getH()), json);
        }
        throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of " + a, -1, a0(str), null, json.a.l ? e3.n(jsonElementX, -1) : null));
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final int M(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement jsonElementX = X(str);
        if (!(jsonElementX instanceof JsonPrimitive)) {
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of int", -1, a0(str), null, this.c.a.l ? e3.n(jsonElementX, -1) : null));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementX;
        try {
            long jH = JsonElementKt.h(jsonPrimitive);
            Integer numValueOf = (-2147483648L > jH || jH > 2147483647L) ? null : Integer.valueOf((int) jH);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            b0(jsonPrimitive, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            b0(jsonPrimitive, "int", str);
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final long N(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement jsonElementX = X(str);
        if (jsonElementX instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementX;
            try {
                return JsonElementKt.h(jsonPrimitive);
            } catch (IllegalArgumentException unused) {
                b0(jsonPrimitive, "long", str);
                throw null;
            }
        }
        throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of long", -1, a0(str), null, this.c.a.l ? e3.n(jsonElementX, -1) : null));
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final boolean O(Object obj) {
        return X((String) obj) != JsonNull.INSTANCE;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final short P(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement jsonElementX = X(str);
        if (!(jsonElementX instanceof JsonPrimitive)) {
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of short", -1, a0(str), null, this.c.a.l ? e3.n(jsonElementX, -1) : null));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementX;
        try {
            long jH = JsonElementKt.h(jsonPrimitive);
            Short shValueOf = (-32768 > jH || jH > 32767) ? null : Short.valueOf((short) jH);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            b0(jsonPrimitive, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            b0(jsonPrimitive, "short", str);
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final String Q(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement jsonElementX = X(str);
        boolean z = jsonElementX instanceof JsonPrimitive;
        Json json = this.c;
        if (!z) {
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonPrimitive.class).j() + ", but had " + Reflection.a(jsonElementX.getClass()).j() + " as the serialized body of string", -1, a0(str), null, json.a.l ? e3.n(jsonElementX, -1) : null));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementX;
        if (!(jsonPrimitive instanceof JsonLiteral)) {
            throw new JsonDecodingException(JsonExceptionsKt.c(l.k("Expected string value for a non-null key '", str, "', got null literal instead"), -1, a0(str), "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.", json.a.l ? e3.n(Y(), -1) : null));
        }
        JsonLiteral jsonLiteral = (JsonLiteral) jsonPrimitive;
        if (jsonLiteral.f || json.a.c) {
            return jsonLiteral.h;
        }
        throw new JsonDecodingException(JsonExceptionsKt.c(l.k("String literal for value of key '", str, "' should be quoted"), -1, a0(str), "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", json.a.l ? e3.n(Y(), -1) : null));
    }

    public abstract JsonElement X(String str);

    public final JsonElement Y() {
        JsonElement jsonElementX;
        String str = (String) CollectionsKt.F(this.a);
        return (str == null || (jsonElementX = X(str)) == null) ? getD() : jsonElementX;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public JsonElement getD() {
        return this.d;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: a */
    public final SerializersModule getB() {
        return this.c.b;
    }

    public final String a0(String str) {
        str.getClass();
        return W() + '.' + str;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    public final void b0(JsonPrimitive jsonPrimitive, String str, String str2) {
        throw new JsonDecodingException(JsonExceptionsKt.c("Failed to parse literal '" + jsonPrimitive + "' as " + (StringsKt.S(str, "i", false) ? "an " : "a ").concat(str) + " value", -1, a0(str2), null, this.c.a.l ? e3.n(Y(), -1) : null));
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public CompositeDecoder c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        JsonElement jsonElementY = Y();
        SerialKind b = serialDescriptor.getB();
        boolean zA = Intrinsics.a(b, StructureKind.LIST.a);
        Json json = this.c;
        if (zA || (b instanceof PolymorphicKind)) {
            String a = serialDescriptor.getA();
            if (jsonElementY instanceof JsonArray) {
                return new JsonTreeListDecoder(json, (JsonArray) jsonElementY);
            }
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonArray.class).j() + ", but had " + Reflection.a(jsonElementY.getClass()).j() + " as the serialized body of " + a, -1, W(), null, json.a.l ? e3.n(jsonElementY, -1) : null));
        }
        if (!Intrinsics.a(b, StructureKind.MAP.a)) {
            String a2 = serialDescriptor.getA();
            if (jsonElementY instanceof JsonObject) {
                return new JsonTreeDecoder(json, (JsonObject) jsonElementY, this.e, 8);
            }
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonObject.class).j() + ", but had " + Reflection.a(jsonElementY.getClass()).j() + " as the serialized body of " + a2, -1, W(), null, json.a.l ? e3.n(jsonElementY, -1) : null));
        }
        SerialDescriptor serialDescriptorA = WriteModeKt.a(serialDescriptor.j(0), json.b);
        SerialKind b2 = serialDescriptorA.getB();
        if ((b2 instanceof PrimitiveKind) || Intrinsics.a(b2, SerialKind.ENUM.a)) {
            String a3 = serialDescriptor.getA();
            if (jsonElementY instanceof JsonObject) {
                return new JsonTreeMapDecoder(json, (JsonObject) jsonElementY);
            }
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonObject.class).j() + ", but had " + Reflection.a(jsonElementY.getClass()).j() + " as the serialized body of " + a3, -1, W(), null, json.a.l ? e3.n(jsonElementY, -1) : null));
        }
        if (!json.a.d) {
            throw JsonExceptionsKt.b(serialDescriptorA);
        }
        String a4 = serialDescriptor.getA();
        if (jsonElementY instanceof JsonArray) {
            return new JsonTreeListDecoder(json, (JsonArray) jsonElementY);
        }
        throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonArray.class).j() + ", but had " + Reflection.a(jsonElementY.getClass()).j() + " as the serialized body of " + a4, -1, W(), null, json.a.l ? e3.n(jsonElementY, -1) : null));
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Json getC() {
        return this.c;
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public final JsonElement k() {
        return Y();
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public boolean s() {
        return !(Y() instanceof JsonNull);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public final Decoder w(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (CollectionsKt.F(this.a) != null) {
            return L(T(), serialDescriptor);
        }
        return new JsonPrimitiveDecoder(this.c, getD(), this.e).w(serialDescriptor);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x008e  */
    @Override // kotlinx.serialization.encoding.Decoder
    public final Object z(DeserializationStrategy deserializationStrategy) {
        String h;
        deserializationStrategy.getClass();
        if (!(deserializationStrategy instanceof AbstractPolymorphicSerializer)) {
            return deserializationStrategy.deserialize(this);
        }
        Json json = this.c;
        JsonConfiguration jsonConfiguration = json.a;
        AbstractPolymorphicSerializer abstractPolymorphicSerializer = (AbstractPolymorphicSerializer) deserializationStrategy;
        String strC = PolymorphicKt.c(abstractPolymorphicSerializer.getB(), json);
        JsonElement jsonElementY = Y();
        String a = abstractPolymorphicSerializer.getB().getA();
        if (!(jsonElementY instanceof JsonObject)) {
            throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonObject.class).j() + ", but had " + Reflection.a(jsonElementY.getClass()).j() + " as the serialized body of " + a, -1, W(), null, json.a.l ? e3.n(jsonElementY, -1) : null));
        }
        JsonObject jsonObject = (JsonObject) jsonElementY;
        JsonElement jsonElement = (JsonElement) jsonObject.get(strC);
        if (jsonElement != null) {
            JsonPrimitive jsonPrimitiveG = JsonElementKt.g(jsonElement);
            if (jsonPrimitiveG instanceof JsonNull) {
                h = null;
            } else {
                h = jsonPrimitiveG.getH();
            }
        } else {
            h = null;
        }
        try {
            DeserializationStrategy deserializationStrategyA = PolymorphicSerializerKt.a((AbstractPolymorphicSerializer) deserializationStrategy, this, h);
            json.getClass();
            strC.getClass();
            return new JsonTreeDecoder(json, jsonObject, strC, deserializationStrategyA.getB()).z(deserializationStrategyA);
        } catch (SerializationException e) {
            String message = e.getMessage();
            message.getClass();
            throw new JsonDecodingException(JsonExceptionsKt.c(message, -1, null, null, json.a.l ? JsonExceptionsKt.e(jsonObject.toString(), -1).toString() : null));
        }
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final String U(String str, String str2) {
        return str2;
    }
}
