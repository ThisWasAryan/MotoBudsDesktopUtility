package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.DeepRecursiveFunction;
import kotlin.DeepRecursiveScope;
import kotlin.Function3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/JsonTreeReader;", "", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class JsonTreeReader {
    public final AbstractJsonLexer a;
    public final boolean b;
    public int c;

    public JsonTreeReader(JsonConfiguration jsonConfiguration, AbstractJsonLexer abstractJsonLexer) {
        this.a = abstractJsonLexer;
        this.b = jsonConfiguration.c;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:35:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object a(JsonTreeReader jsonTreeReader, DeepRecursiveScope deepRecursiveScope, BaseContinuationImpl baseContinuationImpl) {
        JsonTreeReader$readObject$2 jsonTreeReader$readObject$2;
        LinkedHashMap linkedHashMap;
        DeepRecursiveScope deepRecursiveScope2;
        byte bF;
        JsonTreeReader jsonTreeReader2;
        AbstractJsonLexer abstractJsonLexer;
        AbstractJsonLexer abstractJsonLexer2 = jsonTreeReader.a;
        if (baseContinuationImpl instanceof JsonTreeReader$readObject$2) {
            jsonTreeReader$readObject$2 = (JsonTreeReader$readObject$2) baseContinuationImpl;
            int i = jsonTreeReader$readObject$2.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                jsonTreeReader$readObject$2.p = i - Integer.MIN_VALUE;
            } else {
                jsonTreeReader$readObject$2 = new JsonTreeReader$readObject$2(jsonTreeReader, baseContinuationImpl);
            }
        } else {
            jsonTreeReader$readObject$2 = new JsonTreeReader$readObject$2(jsonTreeReader, baseContinuationImpl);
        }
        Object obj = jsonTreeReader$readObject$2.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = jsonTreeReader$readObject$2.p;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = jsonTreeReader$readObject$2.m;
            String str = jsonTreeReader$readObject$2.l;
            linkedHashMap = jsonTreeReader$readObject$2.k;
            jsonTreeReader2 = jsonTreeReader$readObject$2.j;
            deepRecursiveScope2 = jsonTreeReader$readObject$2.i;
            ResultKt.b(obj);
            linkedHashMap.put(str, (JsonElement) obj);
            bF = jsonTreeReader2.a.f();
            if (bF == 4) {
                i3 = i4;
                jsonTreeReader = jsonTreeReader2;
            } else if (bF != 7) {
                AbstractJsonLexer.q(jsonTreeReader2.a, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
            abstractJsonLexer = jsonTreeReader2.a;
            if (bF == 6) {
                abstractJsonLexer.g((byte) 7);
            } else if (bF == 4) {
                JsonExceptionsKt.d(abstractJsonLexer, "object");
                throw null;
            }
            return new JsonObject(linkedHashMap);
        }
        ResultKt.b(obj);
        byte bG = abstractJsonLexer2.g((byte) 6);
        if (abstractJsonLexer2.v() == 4) {
            AbstractJsonLexer.q(abstractJsonLexer2, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        deepRecursiveScope2 = deepRecursiveScope;
        bF = bG;
        AbstractJsonLexer abstractJsonLexer3 = jsonTreeReader.a;
        if (!abstractJsonLexer3.c()) {
            jsonTreeReader2 = jsonTreeReader;
            abstractJsonLexer = jsonTreeReader2.a;
            if (bF == 6) {
                abstractJsonLexer.g((byte) 7);
            } else if (bF == 4) {
                JsonExceptionsKt.d(abstractJsonLexer, "object");
                throw null;
            }
            return new JsonObject(linkedHashMap);
        }
        String strL = jsonTreeReader.b ? abstractJsonLexer3.l() : abstractJsonLexer3.j();
        abstractJsonLexer3.g((byte) 5);
        jsonTreeReader$readObject$2.i = deepRecursiveScope2;
        jsonTreeReader$readObject$2.j = jsonTreeReader;
        jsonTreeReader$readObject$2.k = linkedHashMap;
        jsonTreeReader$readObject$2.l = strL;
        jsonTreeReader$readObject$2.m = i3;
        jsonTreeReader$readObject$2.p = 1;
        deepRecursiveScope2.a(jsonTreeReader$readObject$2);
        return coroutineSingletons;
    }

    public final JsonElement b() {
        JsonElement jsonObject;
        AbstractJsonLexer abstractJsonLexer = this.a;
        byte bV = abstractJsonLexer.v();
        if (bV == 1) {
            return d(true);
        }
        if (bV == 0) {
            return d(false);
        }
        if (bV != 6) {
            if (bV == 8) {
                return c();
            }
            AbstractJsonLexer.q(abstractJsonLexer, "Cannot read Json element because of unexpected ".concat(AbstractJsonLexerKt.b(bV)), 0, null, 6);
            throw null;
        }
        int i = this.c + 1;
        this.c = i;
        if (i == 200) {
            jsonObject = (JsonElement) Function3.a(new DeepRecursiveFunction(new JsonTreeReader$readDeepRecursive$1(this, null)));
        } else {
            byte bG = abstractJsonLexer.g((byte) 6);
            if (abstractJsonLexer.v() == 4) {
                AbstractJsonLexer.q(abstractJsonLexer, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (abstractJsonLexer.c()) {
                String strL = this.b ? abstractJsonLexer.l() : abstractJsonLexer.j();
                abstractJsonLexer.g((byte) 5);
                linkedHashMap.put(strL, b());
                bG = abstractJsonLexer.f();
                if (bG != 4) {
                    if (bG == 7) {
                        break;
                    }
                    AbstractJsonLexer.q(abstractJsonLexer, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bG == 6) {
                abstractJsonLexer.g((byte) 7);
            } else if (bG == 4) {
                JsonExceptionsKt.d(abstractJsonLexer, "object");
                throw null;
            }
            jsonObject = new JsonObject(linkedHashMap);
        }
        this.c--;
        return jsonObject;
    }

    public final JsonArray c() {
        AbstractJsonLexer abstractJsonLexer = this.a;
        byte bF = abstractJsonLexer.f();
        if (abstractJsonLexer.v() == 4) {
            AbstractJsonLexer.q(abstractJsonLexer, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (abstractJsonLexer.c()) {
            arrayList.add(b());
            bF = abstractJsonLexer.f();
            if (bF != 4) {
                boolean z = bF == 9;
                int i = abstractJsonLexer.b;
                if (!z) {
                    AbstractJsonLexer.q(abstractJsonLexer, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bF == 8) {
            abstractJsonLexer.g((byte) 9);
        } else if (bF == 4) {
            JsonExceptionsKt.d(abstractJsonLexer, "array");
            throw null;
        }
        return new JsonArray(arrayList);
    }

    public final JsonPrimitive d(boolean z) {
        boolean z2 = this.b;
        AbstractJsonLexer abstractJsonLexer = this.a;
        String strL = (z2 || !z) ? abstractJsonLexer.l() : abstractJsonLexer.j();
        return (z || !Intrinsics.a(strL, "null")) ? new JsonLiteral(strL, z, null) : JsonNull.INSTANCE;
    }
}
