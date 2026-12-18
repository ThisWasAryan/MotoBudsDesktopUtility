package kotlinx.serialization.json;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.collections.AbstractCollection;
import kotlin.collections.ArrayDeque;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.json.internal.CharArrayPool;
import kotlinx.serialization.json.internal.Composer;
import kotlinx.serialization.json.internal.DescriptorSchemaCache;
import kotlinx.serialization.json.internal.JsonToStringWriter;
import kotlinx.serialization.json.internal.StreamingJsonDecoder;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;
import kotlinx.serialization.json.internal.StringJsonLexer;
import kotlinx.serialization.json.internal.StringJsonLexerKt;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/StringFormat;", "Default", "Lkotlinx/serialization/json/Json$Default;", "Lkotlinx/serialization/json/JsonImpl;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class Json implements StringFormat {
    public static final Default d = new Default(new JsonConfiguration(false, false, false, false, true, "    ", false, "type", false, true, ClassDiscriminatorMode.h, true), SerializersModuleKt.a);
    public final JsonConfiguration a;
    public final SerializersModule b;
    public final DescriptorSchemaCache c = new DescriptorSchemaCache();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/Json$Default;", "Lkotlinx/serialization/json/Json;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Default extends Json {
    }

    public Json(JsonConfiguration jsonConfiguration, SerializersModule serializersModule) {
        this.a = jsonConfiguration;
        this.b = serializersModule;
    }

    @Override // kotlinx.serialization.StringFormat
    public final Object a(DeserializationStrategy deserializationStrategy, String str) {
        deserializationStrategy.getClass();
        str.getClass();
        StringJsonLexer stringJsonLexerA = StringJsonLexerKt.a(this, str);
        Object objZ = new StreamingJsonDecoder(this, WriteMode.OBJ, stringJsonLexerA, deserializationStrategy.getDescriptor(), null).z(deserializationStrategy);
        stringJsonLexerA.o();
        return objZ;
    }

    @Override // kotlinx.serialization.StringFormat
    public final String b(SerializationStrategy serializationStrategy, Object obj) {
        char[] cArr;
        char[] cArr2;
        serializationStrategy.getClass();
        JsonToStringWriter jsonToStringWriter = new JsonToStringWriter();
        CharArrayPool charArrayPool = CharArrayPool.c;
        synchronized (charArrayPool) {
            ArrayDeque arrayDeque = charArrayPool.a;
            cArr = null;
            char[] cArr3 = (char[]) (arrayDeque.isEmpty() ? null : arrayDeque.removeLast());
            if (cArr3 != null) {
                charArrayPool.b -= cArr3.length;
                cArr = cArr3;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        jsonToStringWriter.a = cArr;
        try {
            new StreamingJsonEncoder(new Composer(jsonToStringWriter), this, WriteMode.OBJ, new JsonEncoder[((AbstractCollection) WriteMode.m).getH()]).e(serializationStrategy, obj);
            String string = jsonToStringWriter.toString();
            cArr2 = jsonToStringWriter.a;
            return string;
        } finally {
            charArrayPool = CharArrayPool.c;
            cArr2 = jsonToStringWriter.a;
            charArrayPool.getClass();
            cArr2.getClass();
            charArrayPool.a(cArr2);
        }
    }

    public final JsonElement c(String str) {
        str.getClass();
        return (JsonElement) a(JsonElementSerializer.a, str);
    }
}
