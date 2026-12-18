package io.ktor.serialization.kotlinx.json;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.serialization.ContentConverter;
import io.ktor.serialization.JsonConvertException;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/serialization/kotlinx/json/ExperimentalJsonConverter;", "Lio/ktor/serialization/ContentConverter;", "ktor-serialization-kotlinx-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ExperimentalJsonConverter implements ContentConverter {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.serialization.ContentConverter
    public final Object a(Charset charset, TypeInfo typeInfo, ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ExperimentalJsonConverter$deserialize$1 experimentalJsonConverter$deserialize$1;
        if (continuationImpl instanceof ExperimentalJsonConverter$deserialize$1) {
            experimentalJsonConverter$deserialize$1 = (ExperimentalJsonConverter$deserialize$1) continuationImpl;
            int i = experimentalJsonConverter$deserialize$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                experimentalJsonConverter$deserialize$1.k = i - Integer.MIN_VALUE;
            } else {
                experimentalJsonConverter$deserialize$1 = new ExperimentalJsonConverter$deserialize$1(this, continuationImpl);
            }
        } else {
            experimentalJsonConverter$deserialize$1 = new ExperimentalJsonConverter$deserialize$1(this, continuationImpl);
        }
        Object obj = experimentalJsonConverter$deserialize$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = experimentalJsonConverter$deserialize$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        try {
            throw null;
        } catch (Throwable th) {
            throw new JsonConvertException("Illegal input: " + th.getMessage(), th);
        }
    }
}
