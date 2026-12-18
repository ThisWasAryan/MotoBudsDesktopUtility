package io.ktor.http.cio.internals;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.pool.DefaultPool;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"io/ktor/http/cio/internals/CharArrayPoolKt$CharArrayPool$2", "Lio/ktor/utils/io/pool/DefaultPool;", "", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CharArrayPoolKt$CharArrayPool$2 extends DefaultPool<char[]> {
    @Override // io.ktor.utils.io.pool.DefaultPool
    public final Object c() {
        return new char[2048];
    }
}
