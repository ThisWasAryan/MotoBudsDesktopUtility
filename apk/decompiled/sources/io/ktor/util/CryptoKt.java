package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.core.StringsKt;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.io.Buffer;
import kotlinx.io.SourcesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"io/ktor/util/CryptoKt__CryptoJvmKt", "io/ktor/util/CryptoKt__CryptoKt"}, k = 4, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CryptoKt {
    public static final byte[] a() {
        String strSubstring;
        int i = CryptoKt__CryptoKt.a;
        Buffer buffer = new Buffer();
        while (((int) buffer.h) < 16) {
            String str = (String) ChannelResult.b(NonceKt.g.l());
            if (str == null || str.length() < 32) {
                ((JobSupport) NonceKt.h).start();
                strSubstring = (String) BuildersKt.d(EmptyCoroutineContext.f, new CryptoKt__CryptoJvmKt$generateNonceBlocking$1(str, null));
            } else {
                strSubstring = str.substring(0, 32);
            }
            StringsKt.c(buffer, strSubstring);
        }
        return SourcesKt.c(buffer, 16);
    }
}
