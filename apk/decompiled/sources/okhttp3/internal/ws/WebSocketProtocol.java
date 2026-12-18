package okhttp3.internal.ws;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/ws/WebSocketProtocol;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WebSocketProtocol {
    public static String a(int i) {
        if (i < 1000 || i >= 5000) {
            return wa.e(i, "Code must be in range [1000,5000): ");
        }
        if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
            return null;
        }
        return e3.j("Code ", i, " is reserved and may not be used.");
    }

    public static void b(Buffer.UnsafeCursor unsafeCursor, byte[] bArr) {
        long j;
        unsafeCursor.getClass();
        bArr.getClass();
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = unsafeCursor.j;
            int i2 = unsafeCursor.k;
            int i3 = unsafeCursor.l;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
            long j2 = unsafeCursor.i;
            Buffer buffer = unsafeCursor.f;
            buffer.getClass();
            if (j2 == buffer.g) {
                j.m("no more bytes");
                return;
            }
            j = unsafeCursor.i;
        } while (unsafeCursor.c(j == -1 ? 0L : j + ((long) (unsafeCursor.l - unsafeCursor.k))) != -1);
    }
}
