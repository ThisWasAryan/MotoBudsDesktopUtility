package io.ktor.serialization.kotlinx.json;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/serialization/kotlinx/json/JsonArraySymbols;", "", "ktor-serialization-kotlinx-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class JsonArraySymbols {
    public final byte[] a;
    public final byte[] b;
    public final byte[] c;

    public JsonArraySymbols(Charset charset) {
        charset.getClass();
        this.a = StringsKt.b("[", charset);
        this.b = StringsKt.b("]", charset);
        this.c = StringsKt.b(",", charset);
    }
}
