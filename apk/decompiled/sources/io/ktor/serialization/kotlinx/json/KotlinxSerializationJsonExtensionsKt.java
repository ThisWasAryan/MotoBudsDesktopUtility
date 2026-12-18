package io.ktor.serialization.kotlinx.json;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-serialization-kotlinx-json"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class KotlinxSerializationJsonExtensionsKt {
    public static final TypeInfo a(TypeInfo typeInfo) {
        typeInfo.getClass();
        KType kType = typeInfo.b;
        kType.getClass();
        KType kType2 = ((KTypeProjection) kType.getG().get(0)).b;
        kType2.getClass();
        KClassifier f = kType2.getF();
        f.getClass();
        return new TypeInfo((KClass) f, kType2);
    }
}
