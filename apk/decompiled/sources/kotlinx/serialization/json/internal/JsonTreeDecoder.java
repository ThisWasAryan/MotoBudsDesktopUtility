package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.wa;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
class JsonTreeDecoder extends AbstractJsonTreeDecoder {
    public final JsonObject g;
    public final SerialDescriptor h;
    public int i;
    public boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeDecoder(Json json, JsonObject jsonObject, String str, SerialDescriptor serialDescriptor) {
        super(json, jsonObject, str);
        json.getClass();
        jsonObject.getClass();
        this.g = jsonObject;
        this.h = serialDescriptor;
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public String V(SerialDescriptor serialDescriptor, int i) {
        Object next;
        serialDescriptor.getClass();
        Json json = this.c;
        JsonNamesMapKt.e(serialDescriptor, json);
        String strG = serialDescriptor.g(i);
        if (this.f.j && !getK().f.keySet().contains(strG)) {
            Map mapA = JsonNamesMapKt.a(serialDescriptor, json);
            Iterator it = getK().f.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Integer num = (Integer) mapA.get((String) next);
                if (num != null && num.intValue() == i) {
                    break;
                }
            }
            String str = (String) next;
            if (str != null) {
                return str;
            }
        }
        return strG;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    public JsonElement X(String str) {
        str.getClass();
        return (JsonElement) MapsKt.c(str, getK());
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void b(SerialDescriptor serialDescriptor) {
        Set setC;
        serialDescriptor.getClass();
        Json json = this.c;
        if (JsonNamesMapKt.d(serialDescriptor, json) || (serialDescriptor.getB() instanceof PolymorphicKind)) {
            return;
        }
        JsonNamesMapKt.e(serialDescriptor, json);
        if (this.f.j) {
            Set setA = Platform_commonKt.a(serialDescriptor);
            DescriptorSchemaCache descriptorSchemaCache = json.c;
            descriptorSchemaCache.getClass();
            Map map = (Map) descriptorSchemaCache.a.get(serialDescriptor);
            Object obj = map != null ? map.get(JsonNamesMapKt.a) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                setKeySet = EmptySet.f;
            }
            setC = SetsKt.c(setA, setKeySet);
        } else {
            setC = Platform_commonKt.a(serialDescriptor);
        }
        for (String str : getK().f.keySet()) {
            if (!setC.contains(str) && !Intrinsics.a(str, this.e)) {
                throw new JsonDecodingException(JsonExceptionsKt.c(wa.c('\'', "Encountered an unknown key '", str), -1, W(), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.", json.a.l ? JsonExceptionsKt.e(getK().toString(), -1).toString() : null));
            }
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public final CompositeDecoder c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        SerialDescriptor serialDescriptor2 = this.h;
        if (serialDescriptor != serialDescriptor2) {
            return super.c(serialDescriptor);
        }
        JsonElement jsonElementY = Y();
        String a = serialDescriptor2.getA();
        boolean z = jsonElementY instanceof JsonObject;
        Json json = this.c;
        if (z) {
            return new JsonTreeDecoder(json, (JsonObject) jsonElementY, this.e, serialDescriptor2);
        }
        throw new JsonDecodingException(JsonExceptionsKt.c("Expected " + Reflection.a(JsonObject.class).j() + ", but had " + Reflection.a(jsonElementY.getClass()).j() + " as the serialized body of " + a, -1, W(), null, json.a.l ? e3.n(jsonElementY, -1) : null));
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    /* JADX INFO: renamed from: c0, reason: from getter */
    public JsonObject getD() {
        return this.g;
    }

    public final boolean d0(SerialDescriptor serialDescriptor, int i) {
        boolean z = (this.c.a.e || serialDescriptor.k(i) || !serialDescriptor.j(i).c()) ? false : true;
        this.j = z;
        return z;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public final boolean s() {
        return !this.j && super.s();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public int v(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        while (this.i < serialDescriptor.getC()) {
            int i = this.i;
            this.i = i + 1;
            String strV = V(serialDescriptor, i);
            strV.getClass();
            int i2 = this.i - 1;
            this.j = false;
            if (getK().containsKey(strV) || d0(serialDescriptor, i2)) {
                if (this.f.g) {
                    boolean zK = serialDescriptor.k(i2);
                    SerialDescriptor serialDescriptorJ = serialDescriptor.j(i2);
                    if (!zK || serialDescriptorJ.c() || !(((JsonElement) getK().get(strV)) instanceof JsonNull)) {
                        if (Intrinsics.a(serialDescriptorJ.getB(), SerialKind.ENUM.a) && (!serialDescriptorJ.c() || !(((JsonElement) getK().get(strV)) instanceof JsonNull))) {
                            JsonElement jsonElement = (JsonElement) getK().get(strV);
                            String h = null;
                            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                            if (jsonPrimitive != null) {
                                InlineClassDescriptor inlineClassDescriptor = JsonElementKt.a;
                                if (!(jsonPrimitive instanceof JsonNull)) {
                                    h = jsonPrimitive.getH();
                                }
                            }
                            if (h != null) {
                                Json json = this.c;
                                int iB = JsonNamesMapKt.b(serialDescriptorJ, json, h);
                                boolean z = !json.a.e && serialDescriptorJ.c();
                                if (iB != -3 || ((!zK && !z) || d0(serialDescriptor, i2))) {
                                }
                            }
                        }
                    }
                }
                return i2;
            }
        }
        return -1;
    }

    public /* synthetic */ JsonTreeDecoder(Json json, JsonObject jsonObject, String str, int i) {
        this(json, jsonObject, (i & 4) != 0 ? null : str, (SerialDescriptor) null);
    }
}
