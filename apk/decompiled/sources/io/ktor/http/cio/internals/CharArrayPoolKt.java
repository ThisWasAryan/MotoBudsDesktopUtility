package io.ktor.http.cio.internals;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http-cio"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CharArrayPoolKt {
    public static final ObjectPool a;

    static {
        String property = System.getProperty("ktor.internal.cio.disable.chararray.pooling");
        a = property != null ? Boolean.parseBoolean(property) : false ? new CharArrayPoolKt$CharArrayPool$1() : new CharArrayPoolKt$CharArrayPool$2(4096);
    }
}
