package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.HeadersBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class HttpCacheLegacyKt$selectResponseToUpdate$lookup$2 extends FunctionReferenceImpl implements Function1<String, List<? extends String>> {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        String str = (String) obj;
        str.getClass();
        return ((HeadersBuilder) this.g).b(str);
    }
}
