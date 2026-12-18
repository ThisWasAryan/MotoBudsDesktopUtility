package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.encoding.ChunkedDecoder;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.ElementMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/serialization/json/internal/StreamingJsonDecoder;", "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/encoding/ChunkedDecoder;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "DiscriminatorHolder", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class StreamingJsonDecoder extends AbstractDecoder implements JsonDecoder, ChunkedDecoder {
    public final Json a;
    public final WriteMode b;
    public final AbstractJsonLexer c;
    public final SerializersModule d;
    public int e;
    public DiscriminatorHolder f;
    public final JsonConfiguration g;
    public final JsonElementMarker h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;", "", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DiscriminatorHolder {
        public String a;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                WriteMode writeMode = WriteMode.OBJ;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                WriteMode writeMode2 = WriteMode.OBJ;
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                WriteMode writeMode3 = WriteMode.OBJ;
                iArr[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public StreamingJsonDecoder(Json json, WriteMode writeMode, AbstractJsonLexer abstractJsonLexer, SerialDescriptor serialDescriptor, DiscriminatorHolder discriminatorHolder) {
        json.getClass();
        serialDescriptor.getClass();
        this.a = json;
        this.b = writeMode;
        this.c = abstractJsonLexer;
        this.d = json.b;
        this.e = -1;
        this.f = discriminatorHolder;
        JsonConfiguration jsonConfiguration = json.a;
        this.g = jsonConfiguration;
        this.h = jsonConfiguration.e ? null : new JsonElementMarker(serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final byte A() {
        AbstractJsonLexer abstractJsonLexer = this.c;
        long jI = abstractJsonLexer.i();
        byte b = (byte) jI;
        if (jI == b) {
            return b;
        }
        AbstractJsonLexer.q(abstractJsonLexer, "Failed to parse byte for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final short B() {
        AbstractJsonLexer abstractJsonLexer = this.c;
        long jI = abstractJsonLexer.i();
        short s = (short) jI;
        if (jI == s) {
            return s;
        }
        AbstractJsonLexer.q(abstractJsonLexer, "Failed to parse short for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final float C() {
        AbstractJsonLexer abstractJsonLexer = this.c;
        String strL = abstractJsonLexer.l();
        try {
            float f = Float.parseFloat(strL);
            if (this.a.a.i || Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            AbstractJsonLexer.q(abstractJsonLexer, JsonExceptionsKt.f(Float.valueOf(f), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractJsonLexer.q(abstractJsonLexer, wa.c('\'', "Failed to parse type 'float' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final double E() {
        AbstractJsonLexer abstractJsonLexer = this.c;
        String strL = abstractJsonLexer.l();
        try {
            double d = Double.parseDouble(strL);
            if (this.a.a.i || Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            AbstractJsonLexer.q(abstractJsonLexer, JsonExceptionsKt.f(Double.valueOf(d), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractJsonLexer.q(abstractJsonLexer, wa.c('\'', "Failed to parse type 'double' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: a, reason: from getter */
    public final SerializersModule getB() {
        return this.d;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public final void b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        int c = serialDescriptor.getC();
        Json json = this.a;
        if (c == 0 && JsonNamesMapKt.d(serialDescriptor, json)) {
            while (v(serialDescriptor) != -1) {
            }
        }
        AbstractJsonLexer abstractJsonLexer = this.c;
        if (abstractJsonLexer.A()) {
            JsonConfiguration jsonConfiguration = json.a;
            JsonExceptionsKt.d(abstractJsonLexer, "");
            throw null;
        }
        abstractJsonLexer.h(this.b.g);
        JsonPath jsonPath = abstractJsonLexer.c;
        int i = jsonPath.d;
        int[] iArr = jsonPath.c;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            jsonPath.d = i - 1;
        }
        int i2 = jsonPath.d;
        if (i2 != -1) {
            jsonPath.d = i2 - 1;
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final CompositeDecoder c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        Json json = this.a;
        WriteMode writeModeB = WriteModeKt.b(serialDescriptor, json);
        AbstractJsonLexer abstractJsonLexer = this.c;
        JsonPath jsonPath = abstractJsonLexer.c;
        jsonPath.getClass();
        int i = jsonPath.d + 1;
        jsonPath.d = i;
        if (i == jsonPath.b.length) {
            jsonPath.b();
        }
        jsonPath.b[i] = serialDescriptor;
        abstractJsonLexer.h(writeModeB.f);
        if (abstractJsonLexer.v() == 4) {
            AbstractJsonLexer.q(abstractJsonLexer, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = writeModeB.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new StreamingJsonDecoder(this.a, writeModeB, abstractJsonLexer, serialDescriptor, this.f);
        }
        return (this.b == writeModeB && json.a.e) ? this : new StreamingJsonDecoder(this.a, writeModeB, abstractJsonLexer, serialDescriptor, this.f);
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Json getC() {
        return this.a;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final boolean e() {
        boolean z;
        boolean z2;
        AbstractJsonLexer abstractJsonLexer = this.c;
        int iY = abstractJsonLexer.y();
        if (iY == abstractJsonLexer.s().length()) {
            AbstractJsonLexer.q(abstractJsonLexer, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractJsonLexer.s().charAt(iY) == '\"') {
            iY++;
            z = true;
        } else {
            z = false;
        }
        int iX = abstractJsonLexer.x(iY);
        if (iX >= abstractJsonLexer.s().length() || iX == -1) {
            AbstractJsonLexer.q(abstractJsonLexer, "EOF", 0, null, 6);
            throw null;
        }
        int i = iX + 1;
        int iCharAt = abstractJsonLexer.s().charAt(iX) | ' ';
        if (iCharAt == 102) {
            abstractJsonLexer.d(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                AbstractJsonLexer.q(abstractJsonLexer, "Expected valid boolean literal prefix, but had '" + abstractJsonLexer.l() + '\'', 0, null, 6);
                throw null;
            }
            abstractJsonLexer.d(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (abstractJsonLexer.b == abstractJsonLexer.s().length()) {
            AbstractJsonLexer.q(abstractJsonLexer, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractJsonLexer.s().charAt(abstractJsonLexer.b) == '\"') {
            abstractJsonLexer.b++;
            return z2;
        }
        AbstractJsonLexer.q(abstractJsonLexer, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final char g() {
        AbstractJsonLexer abstractJsonLexer = this.c;
        String strL = abstractJsonLexer.l();
        if (strL.length() == 1) {
            return strL.charAt(0);
        }
        AbstractJsonLexer.q(abstractJsonLexer, wa.c('\'', "Expected single char, but got '", strL), 0, null, 6);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final int h(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return JsonNamesMapKt.c(serialDescriptor, this.a, o(), " at path ".concat(this.c.c.a()));
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public final JsonElement k() {
        return new JsonTreeReader(this.a.a, this.c).b();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final int l() {
        AbstractJsonLexer abstractJsonLexer = this.c;
        long jI = abstractJsonLexer.i();
        int i = (int) jI;
        if (jI == i) {
            return i;
        }
        AbstractJsonLexer.q(abstractJsonLexer, "Failed to parse int for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public final Object n(SerialDescriptor serialDescriptor, int i, DeserializationStrategy deserializationStrategy, Object obj) {
        JsonPath jsonPath = this.c.c;
        serialDescriptor.getClass();
        deserializationStrategy.getClass();
        boolean z = this.b == WriteMode.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = jsonPath.c;
            int i2 = jsonPath.d;
            if (iArr[i2] == -2) {
                jsonPath.b[i2] = JsonPath.Tombstone.a;
            }
        }
        Object objZ = z(deserializationStrategy);
        if (z) {
            int[] iArr2 = jsonPath.c;
            int i3 = jsonPath.d;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                jsonPath.d = i4;
                if (i4 == jsonPath.b.length) {
                    jsonPath.b();
                }
            }
            Object[] objArr = jsonPath.b;
            int i5 = jsonPath.d;
            objArr[i5] = jsonPath.a.l ? objZ : JsonPath.RedactedKey.a;
            jsonPath.c[i5] = -2;
        }
        return objZ;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final String o() {
        boolean z = this.g.c;
        AbstractJsonLexer abstractJsonLexer = this.c;
        return z ? abstractJsonLexer.m() : abstractJsonLexer.j();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final long p() {
        return this.c.i();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final boolean s() {
        JsonElementMarker jsonElementMarker = this.h;
        return ((jsonElementMarker != null ? jsonElementMarker.b : false) || this.c.B(true)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int v(SerialDescriptor serialDescriptor) {
        int iB;
        boolean z;
        boolean z2;
        char c;
        String strW;
        AbstractJsonLexer abstractJsonLexer = this.c;
        JsonPath jsonPath = abstractJsonLexer.c;
        serialDescriptor.getClass();
        WriteMode writeMode = this.b;
        int iOrdinal = writeMode.ordinal();
        char c2 = ':';
        int i = 0;
        zA = false;
        boolean zA = false;
        Json json = this.a;
        boolean z3 = true;
        int i2 = -1;
        if (iOrdinal == 0) {
            boolean zA2 = abstractJsonLexer.A();
            while (true) {
                boolean zC = abstractJsonLexer.c();
                JsonElementMarker jsonElementMarker = this.h;
                if (zC) {
                    JsonConfiguration jsonConfiguration = this.g;
                    boolean z4 = jsonConfiguration.c;
                    int i3 = i2;
                    String strM = z4 ? abstractJsonLexer.m() : abstractJsonLexer.e();
                    abstractJsonLexer.h(c2);
                    iB = JsonNamesMapKt.b(serialDescriptor, json, strM);
                    if (iB != -3) {
                        if (jsonConfiguration.g) {
                            boolean zK = serialDescriptor.k(iB);
                            SerialDescriptor serialDescriptorJ = serialDescriptor.j(iB);
                            if (zK && !serialDescriptorJ.c() && abstractJsonLexer.B(z3)) {
                                z = z3;
                            } else {
                                z = z3;
                                if (Intrinsics.a(serialDescriptorJ.getB(), SerialKind.ENUM.a) && ((!serialDescriptorJ.c() || !abstractJsonLexer.B(false)) && (strW = abstractJsonLexer.w(z4)) != null)) {
                                    int iB2 = JsonNamesMapKt.b(serialDescriptorJ, json, strW);
                                    boolean z5 = (json.a.e || !serialDescriptorJ.c()) ? false : z;
                                    if (iB2 == -3 && (zK || z5)) {
                                        abstractJsonLexer.j();
                                    }
                                }
                            }
                            zA2 = abstractJsonLexer.A();
                            z2 = false;
                        }
                        if (jsonElementMarker != null) {
                            ElementMarker elementMarker = jsonElementMarker.a;
                            if (iB < 64) {
                                elementMarker.c |= 1 << iB;
                            } else {
                                int i4 = (iB >>> 6) - 1;
                                long[] jArr = elementMarker.d;
                                jArr[i4] = jArr[i4] | (1 << (iB & 63));
                            }
                        }
                    } else {
                        z = z3;
                        zA2 = false;
                        z2 = z;
                    }
                    if (z2) {
                        if (!JsonNamesMapKt.d(serialDescriptor, json)) {
                            DiscriminatorHolder discriminatorHolder = this.f;
                            if (discriminatorHolder == null || !Intrinsics.a(discriminatorHolder.a, strM)) {
                                int i5 = jsonPath.d;
                                int[] iArr = jsonPath.c;
                                if (iArr[i5] == -2) {
                                    iArr[i5] = i3;
                                    jsonPath.d = i5 - 1;
                                }
                                int i6 = jsonPath.d;
                                if (i6 != i3) {
                                    jsonPath.d = i6 + i3;
                                }
                                abstractJsonLexer.p(wa.c('\'', "Encountered an unknown key '", strM), StringsKt.E(abstractJsonLexer.z(0, abstractJsonLexer.b), 6, strM), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
                                throw null;
                            }
                            discriminatorHolder.a = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bV = abstractJsonLexer.v();
                        if (bV == 8 || bV == 6) {
                            while (true) {
                                byte bV2 = abstractJsonLexer.v();
                                z = z;
                                if (bV2 != z) {
                                    c = 6;
                                    if (bV2 == 8 || bV2 == 6) {
                                        arrayList.add(Byte.valueOf(bV2));
                                    } else if (bV2 == 9) {
                                        if (((Number) CollectionsKt.E(arrayList)).byteValue() != 8) {
                                            AbstractJsonLexer.q(abstractJsonLexer, "found ] instead of }", 0, null, 6);
                                            throw null;
                                        }
                                        CollectionsKt.U(arrayList);
                                    } else if (bV2 == 7) {
                                        if (((Number) CollectionsKt.E(arrayList)).byteValue() != 6) {
                                            AbstractJsonLexer.q(abstractJsonLexer, "found } instead of ]", 0, null, 6);
                                            throw null;
                                        }
                                        CollectionsKt.U(arrayList);
                                    } else if (bV2 == 10) {
                                        AbstractJsonLexer.q(abstractJsonLexer, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    abstractJsonLexer.f();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                } else if (z4) {
                                    abstractJsonLexer.l();
                                } else {
                                    abstractJsonLexer.e();
                                }
                            }
                        } else {
                            abstractJsonLexer.l();
                            z = z;
                            c = 6;
                        }
                        zA2 = abstractJsonLexer.A();
                        z3 = z;
                    } else {
                        z3 = z;
                    }
                    c2 = ':';
                    i2 = -1;
                } else if (!zA2) {
                    if (jsonElementMarker == null) {
                        i2 = -1;
                        break;
                    }
                    ElementMarker elementMarker2 = jsonElementMarker.a;
                    Function2 function2 = elementMarker2.b;
                    SerialDescriptor serialDescriptor2 = elementMarker2.a;
                    int c3 = serialDescriptor2.getC();
                    while (true) {
                        long j = elementMarker2.c;
                        if (j == -1) {
                            if (c3 > 64) {
                                long[] jArr2 = elementMarker2.d;
                                int length = jArr2.length;
                                while (true) {
                                    if (i < length) {
                                        int i7 = i + 1;
                                        int i8 = i7 * 64;
                                        long j2 = jArr2[i];
                                        while (true) {
                                            if (j2 != -1) {
                                                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j2);
                                                j2 |= 1 << iNumberOfTrailingZeros;
                                                iB = iNumberOfTrailingZeros + i8;
                                                if (((Boolean) ((JsonElementMarker$origin$1) function2).invoke(serialDescriptor2, Integer.valueOf(iB))).booleanValue()) {
                                                    jArr2[i] = j2;
                                                }
                                            } else {
                                                jArr2[i] = j2;
                                                i = i7;
                                            }
                                        }
                                    }
                                }
                            }
                            i2 = -1;
                            break;
                        }
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j);
                        elementMarker2.c |= 1 << iNumberOfTrailingZeros2;
                        if (((Boolean) ((JsonElementMarker$origin$1) function2).invoke(serialDescriptor2, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                            i2 = iNumberOfTrailingZeros2;
                            break;
                        }
                    }
                } else {
                    JsonConfiguration jsonConfiguration2 = json.a;
                    JsonExceptionsKt.d(abstractJsonLexer, "object");
                    throw null;
                }
                i2 = iB;
                break;
            }
        } else if (iOrdinal != 2) {
            boolean zA3 = abstractJsonLexer.A();
            if (abstractJsonLexer.c()) {
                int i9 = this.e;
                if (i9 != -1 && !zA3) {
                    AbstractJsonLexer.q(abstractJsonLexer, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i2 = i9 + 1;
                this.e = i2;
            } else if (zA3) {
                JsonConfiguration jsonConfiguration3 = json.a;
                JsonExceptionsKt.d(abstractJsonLexer, "array");
                throw null;
            }
        } else {
            int i10 = this.e;
            Object[] objArr = i10 % 2 != 0;
            if (objArr != true) {
                abstractJsonLexer.h(':');
            } else if (i10 != -1) {
                zA = abstractJsonLexer.A();
            }
            if (abstractJsonLexer.c()) {
                if (objArr != false) {
                    int i11 = this.e;
                    int i12 = abstractJsonLexer.b;
                    if (i11 == -1) {
                        if (zA) {
                            AbstractJsonLexer.q(abstractJsonLexer, "Unexpected leading comma", i12, null, 4);
                            throw null;
                        }
                    } else if (!zA) {
                        AbstractJsonLexer.q(abstractJsonLexer, "Expected comma after the key-value pair", i12, null, 4);
                        throw null;
                    }
                }
                i2 = this.e + 1;
                this.e = i2;
            } else if (zA) {
                JsonConfiguration jsonConfiguration4 = json.a;
                JsonExceptionsKt.d(abstractJsonLexer, "object");
                throw null;
            }
        }
        if (writeMode != WriteMode.MAP) {
            jsonPath.c[jsonPath.d] = i2;
        }
        return i2;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final Decoder w(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return StreamingJsonEncoderKt.a(serialDescriptor) ? new JsonDecoderForUnsignedTypes(this.c, this.a) : this;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0155  */
    /* JADX WARN: Code duplicated, block: B:50:0x0156  */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0156, please report this as an issue */
    @Override // kotlinx.serialization.encoding.Decoder
    public final Object z(DeserializationStrategy deserializationStrategy) {
        String message;
        String strB;
        Json json = this.a;
        AbstractJsonLexer abstractJsonLexer = this.c;
        JsonPath jsonPath = abstractJsonLexer.c;
        deserializationStrategy.getClass();
        try {
            if (!(deserializationStrategy instanceof AbstractPolymorphicSerializer)) {
                return deserializationStrategy.deserialize(this);
            }
            JsonConfiguration jsonConfiguration = json.a;
            String strC = PolymorphicKt.c(((AbstractPolymorphicSerializer) deserializationStrategy).getB(), json);
            String strU = abstractJsonLexer.u(strC, this.g.c);
            if (strU != null) {
                try {
                    DeserializationStrategy deserializationStrategyA = PolymorphicSerializerKt.a((AbstractPolymorphicSerializer) deserializationStrategy, this, strU);
                    DiscriminatorHolder discriminatorHolder = new DiscriminatorHolder();
                    discriminatorHolder.a = strC;
                    this.f = discriminatorHolder;
                    return deserializationStrategyA.deserialize(this);
                } catch (SerializationException e) {
                    String message2 = e.getMessage();
                    message2.getClass();
                    String strJ = StringsKt.J(StringsKt.X(message2, '\n'), ".");
                    String message3 = e.getMessage();
                    message3.getClass();
                    String strSubstring = "";
                    int iY = StringsKt.y(message3, '\n', 0, 6);
                    if (iY != -1) {
                        strSubstring = message3.substring(iY + 1, message3.length());
                    }
                    AbstractJsonLexer.q(abstractJsonLexer, strJ, 0, strSubstring, 2);
                    throw null;
                }
            }
            JsonConfiguration jsonConfiguration2 = json.a;
            String strC2 = PolymorphicKt.c(((AbstractPolymorphicSerializer) deserializationStrategy).getB(), json);
            JsonElement jsonElementK = k();
            String a = ((AbstractPolymorphicSerializer) deserializationStrategy).getB().getA();
            if (!(jsonElementK instanceof JsonObject)) {
                throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonObject.class).j() + ", but had " + Reflection.a(jsonElementK.getClass()).j() + " as the serialized body of " + a, -1, jsonPath.a(), null, json.a.l ? JsonExceptionsKt.e(jsonElementK.toString(), -1).toString() : null));
            }
            JsonObject jsonObject = (JsonObject) jsonElementK;
            JsonElement jsonElement = (JsonElement) jsonObject.get(strC2);
            if (jsonElement != null) {
                JsonPrimitive jsonPrimitiveG = JsonElementKt.g(jsonElement);
                strB = jsonPrimitiveG instanceof JsonNull ? null : jsonPrimitiveG.getH();
            }
            try {
                DeserializationStrategy deserializationStrategyA2 = PolymorphicSerializerKt.a((AbstractPolymorphicSerializer) deserializationStrategy, this, strB);
                json.getClass();
                strC2.getClass();
                return new JsonTreeDecoder(json, jsonObject, strC2, deserializationStrategyA2.getB()).z(deserializationStrategyA2);
            } catch (SerializationException e2) {
                String message4 = e2.getMessage();
                message4.getClass();
                throw new JsonDecodingException(JsonExceptionsKt.c(message4, -1, null, null, json.a.l ? JsonExceptionsKt.e(jsonObject.toString(), -1).toString() : null));
            }
            message = e.getMessage();
            message.getClass();
            if (StringsKt.m(message, "at path", false)) {
                throw e;
            }
            throw new MissingFieldException(e.getMessage() + " at path: " + jsonPath.a(), e, e.f, e.g);
        } catch (MissingFieldException e3) {
            message = e3.getMessage();
            message.getClass();
            if (StringsKt.m(message, "at path", false)) {
                throw e3;
            }
            throw new MissingFieldException(e3.getMessage() + " at path: " + jsonPath.a(), e3, e3.f, e3.g);
        }
    }
}
