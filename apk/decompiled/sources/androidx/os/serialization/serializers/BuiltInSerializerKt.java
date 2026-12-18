package androidx.os.serialization.serializers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class BuiltInSerializerKt {
    public static final String a(String str, Decoder decoder) {
        decoder.getClass();
        return "Cannot deserialize " + str + " with '" + Reflection.a(decoder.getClass()).j() + "'. This serializer can only be used with SavedStateDecoder. Use 'decodeFromSavedState' instead.";
    }

    public static final String b(String str, Encoder encoder) {
        encoder.getClass();
        return "Cannot serialize " + str + " with '" + Reflection.a(encoder.getClass()).j() + "'. This serializer can only be used with SavedStateEncoder. Use 'encodeToSavedState' instead.";
    }
}
