package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.AbstractEncoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.NamedValueEncoder;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u0002\u0082\u0001\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/json/internal/AbstractJsonTreeEncoder;", "Lkotlinx/serialization/internal/NamedValueEncoder;", "Lkotlinx/serialization/json/JsonEncoder;", "Lkotlinx/serialization/json/internal/JsonPrimitiveEncoder;", "Lkotlinx/serialization/json/internal/JsonTreeEncoder;", "Lkotlinx/serialization/json/internal/JsonTreeListEncoder;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
abstract class AbstractJsonTreeEncoder extends NamedValueEncoder implements JsonEncoder {
    public final Json b;
    public final Function1 c;
    public final JsonConfiguration d;
    public String e;
    public String f;

    public AbstractJsonTreeEncoder(Json json, Function1 function1) {
        this.b = json;
        this.c = function1;
        this.d = json.a;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final boolean E(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this.d.a;
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void G(Object obj, boolean z) {
        String str = (String) obj;
        str.getClass();
        Boolean boolValueOf = Boolean.valueOf(z);
        InlineClassDescriptor inlineClassDescriptor = JsonElementKt.a;
        Z(str, new JsonLiteral(boolValueOf, false, null));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void H(Object obj, byte b) {
        String str = (String) obj;
        str.getClass();
        Z(str, JsonElementKt.a(Byte.valueOf(b)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void I(Object obj, char c) {
        String str = (String) obj;
        str.getClass();
        Z(str, JsonElementKt.b(String.valueOf(c)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void J(Object obj, double d) {
        String str = (String) obj;
        str.getClass();
        Z(str, JsonElementKt.a(Double.valueOf(d)));
        if (!this.d.i && Math.abs(d) > Double.MAX_VALUE) {
            throw JsonExceptionsKt.a(Double.valueOf(d), str);
        }
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void K(Object obj, SerialDescriptor serialDescriptor, int i) {
        String str = (String) obj;
        str.getClass();
        serialDescriptor.getClass();
        Z(str, JsonElementKt.b(serialDescriptor.g(i)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void L(Object obj, float f) {
        String str = (String) obj;
        str.getClass();
        Z(str, JsonElementKt.a(Float.valueOf(f)));
        if (!this.d.i && Math.abs(f) > Float.MAX_VALUE) {
            throw JsonExceptionsKt.a(Float.valueOf(f), str);
        }
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final Encoder M(Object obj, final SerialDescriptor serialDescriptor) {
        final String str = (String) obj;
        str.getClass();
        serialDescriptor.getClass();
        if (StreamingJsonEncoderKt.a(serialDescriptor)) {
            return new AbstractEncoder() { // from class: kotlinx.serialization.json.internal.AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder$1
                public final SerializersModule a;

                {
                    this.a = this.b.b.b;
                }

                @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
                public final void C(long j) {
                    I(Long.toUnsignedString(j));
                }

                public final void I(String str2) {
                    str2.getClass();
                    this.b.Z(str, new JsonLiteral(str2, false, null));
                }

                @Override // kotlinx.serialization.encoding.Encoder
                /* JADX INFO: renamed from: a, reason: from getter */
                public final SerializersModule getA() {
                    return this.a;
                }

                @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
                public final void h(short s) {
                    I(String.valueOf(s & 65535));
                }

                @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
                public final void j(byte b) {
                    I(String.valueOf(b & 255));
                }

                @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
                public final void w(int i) {
                    I(Integer.toUnsignedString(i));
                }
            };
        }
        if (serialDescriptor.getL() && serialDescriptor.equals(JsonElementKt.a)) {
            return new AbstractEncoder() { // from class: kotlinx.serialization.json.internal.AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder$1
                @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
                public final void F(String str2) {
                    str2.getClass();
                    this.a.Z(str, new JsonLiteral(str2, false, serialDescriptor));
                }

                @Override // kotlinx.serialization.encoding.Encoder
                /* JADX INFO: renamed from: a */
                public final SerializersModule getA() {
                    return this.a.b.b;
                }
            };
        }
        this.a.add(str);
        return this;
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void N(int i, Object obj) {
        String str = (String) obj;
        str.getClass();
        Z(str, JsonElementKt.a(Integer.valueOf(i)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void O(long j, Object obj) {
        String str = (String) obj;
        str.getClass();
        Z(str, JsonElementKt.a(Long.valueOf(j)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void P(Object obj) {
        String str = (String) obj;
        str.getClass();
        Z(str, JsonNull.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void Q(Object obj, short s) {
        String str = (String) obj;
        str.getClass();
        Z(str, JsonElementKt.a(Short.valueOf(s)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void R(Object obj, String str) {
        String str2 = (String) obj;
        str2.getClass();
        str.getClass();
        Z(str2, JsonElementKt.b(str));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void S(Object obj, Object obj2) {
        String str = (String) obj;
        str.getClass();
        obj2.getClass();
        Z(str, JsonElementKt.b(obj2.toString()));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void T(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        this.c.i(Y());
    }

    @Override // kotlinx.serialization.internal.NamedValueEncoder
    public String X(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        Json json = this.b;
        json.getClass();
        JsonNamesMapKt.e(serialDescriptor, json);
        return serialDescriptor.g(i);
    }

    public abstract JsonElement Y();

    public abstract void Z(String str, JsonElement jsonElement);

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: a */
    public final SerializersModule getA() {
        return this.b.b;
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    public final CompositeEncoder c(SerialDescriptor serialDescriptor) {
        AbstractJsonTreeEncoder jsonTreeListEncoder;
        serialDescriptor.getClass();
        Function1 function1 = CollectionsKt.F(this.a) == null ? this.c : new Function1() { // from class: kotlinx.serialization.json.internal.a
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                JsonElement jsonElement = (JsonElement) obj;
                jsonElement.getClass();
                AbstractJsonTreeEncoder abstractJsonTreeEncoder = this.f;
                abstractJsonTreeEncoder.Z((String) CollectionsKt.E(abstractJsonTreeEncoder.a), jsonElement);
                return Unit.a;
            }
        };
        SerialKind b = serialDescriptor.getB();
        boolean zA = Intrinsics.a(b, StructureKind.LIST.a);
        Json json = this.b;
        if (zA || (b instanceof PolymorphicKind)) {
            jsonTreeListEncoder = new JsonTreeListEncoder(json, function1);
        } else if (Intrinsics.a(b, StructureKind.MAP.a)) {
            SerialDescriptor serialDescriptorA = WriteModeKt.a(serialDescriptor.j(0), json.b);
            SerialKind b2 = serialDescriptorA.getB();
            if ((b2 instanceof PrimitiveKind) || Intrinsics.a(b2, SerialKind.ENUM.a)) {
                function1.getClass();
                JsonTreeMapEncoder jsonTreeMapEncoder = new JsonTreeMapEncoder(json, function1);
                jsonTreeMapEncoder.i = true;
                jsonTreeListEncoder = jsonTreeMapEncoder;
            } else {
                if (!json.a.d) {
                    throw JsonExceptionsKt.b(serialDescriptorA);
                }
                jsonTreeListEncoder = new JsonTreeListEncoder(json, function1);
            }
        } else {
            jsonTreeListEncoder = new JsonTreeEncoder(json, function1);
        }
        String str = this.e;
        if (str != null) {
            if (jsonTreeListEncoder instanceof JsonTreeMapEncoder) {
                JsonTreeMapEncoder jsonTreeMapEncoder2 = (JsonTreeMapEncoder) jsonTreeListEncoder;
                jsonTreeMapEncoder2.Z("key", JsonElementKt.b(str));
                String a = this.f;
                if (a == null) {
                    a = serialDescriptor.getA();
                }
                jsonTreeMapEncoder2.Z("value", JsonElementKt.b(a));
            } else {
                String a2 = this.f;
                if (a2 == null) {
                    a2 = serialDescriptor.getA();
                }
                jsonTreeListEncoder.Z(str, JsonElementKt.b(a2));
            }
            this.e = null;
            this.f = null;
        }
        return jsonTreeListEncoder;
    }

    @Override // kotlinx.serialization.json.JsonEncoder
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Json getB() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    @Override // kotlinx.serialization.encoding.Encoder
    public final void e(SerializationStrategy serializationStrategy, Object obj) {
        String strC;
        SerializationStrategy serializationStrategyB;
        serializationStrategy.getClass();
        Object objF = CollectionsKt.F(this.a);
        Json json = this.b;
        if (objF == null) {
            SerialDescriptor serialDescriptorA = WriteModeKt.a(serializationStrategy.getB(), json.b);
            if ((serialDescriptorA.getB() instanceof PrimitiveKind) || serialDescriptorA.getB() == SerialKind.ENUM.a) {
                new JsonPrimitiveEncoder(json, this.c).e(serializationStrategy, obj);
                return;
            }
        }
        boolean z = serializationStrategy instanceof AbstractPolymorphicSerializer;
        ClassDiscriminatorMode classDiscriminatorMode = json.a.k;
        if (!z) {
            int iOrdinal = classDiscriminatorMode.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    SerialKind b = serializationStrategy.getB().getB();
                    strC = (Intrinsics.a(b, StructureKind.CLASS.a) || Intrinsics.a(b, StructureKind.OBJECT.a)) ? PolymorphicKt.c(serializationStrategy.getB(), json) : null;
                } else if (iOrdinal != 2) {
                    y5.d();
                    return;
                }
            }
        } else if (classDiscriminatorMode != ClassDiscriminatorMode.f) {
        }
        if (z) {
            AbstractPolymorphicSerializer abstractPolymorphicSerializer = (AbstractPolymorphicSerializer) serializationStrategy;
            if (obj == null) {
                h9.j(abstractPolymorphicSerializer.getB(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.", "Value for serializer ");
                return;
            }
            serializationStrategyB = PolymorphicSerializerKt.b(abstractPolymorphicSerializer, this, obj);
        } else {
            serializationStrategyB = serializationStrategy;
        }
        if (strC != null) {
            PolymorphicKt.a(json, serializationStrategy, serializationStrategyB, strC);
            PolymorphicKt.b(serializationStrategyB.getB().getB());
            String a = serializationStrategyB.getB().getA();
            this.e = strC;
            this.f = a;
        }
        serializationStrategyB.serialize(this, obj);
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    public final void f() {
        String str = (String) CollectionsKt.F(this.a);
        if (str == null) {
            this.c.i(JsonNull.INSTANCE);
        } else {
            Z(str, JsonNull.INSTANCE);
        }
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    public final Encoder x(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (CollectionsKt.F(this.a) == null) {
            return new JsonPrimitiveEncoder(this.b, this.c).x(serialDescriptor);
        }
        if (this.e != null) {
            this.f = serialDescriptor.getA();
        }
        return M(V(), serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    public final void r() {
    }

    @Override // kotlinx.serialization.internal.NamedValueEncoder
    public final String W(String str, String str2) {
        return str2;
    }
}
