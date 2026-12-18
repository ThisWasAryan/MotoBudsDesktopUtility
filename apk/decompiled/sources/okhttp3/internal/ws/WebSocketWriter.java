package okhttp3.internal.ws;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.DeflaterSink;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/ws/WebSocketWriter;", "Ljava/io/Closeable;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WebSocketWriter implements Closeable {
    public final BufferedSink f;
    public final Random g;
    public final boolean h;
    public final boolean i;
    public final long j;
    public final Buffer k;
    public final Buffer l;
    public boolean m;
    public MessageDeflater n;
    public final byte[] o;
    public final Buffer.UnsafeCursor p;

    public WebSocketWriter(BufferedSink bufferedSink, Random random, boolean z, boolean z2, long j) {
        bufferedSink.getClass();
        this.f = bufferedSink;
        this.g = random;
        this.h = z;
        this.i = z2;
        this.j = j;
        this.k = new Buffer();
        this.l = bufferedSink.getG();
        this.o = new byte[4];
        this.p = new Buffer.UnsafeCursor();
    }

    public final void a(int i, ByteString byteString) {
        if (this.m) {
            y5.j("closed");
            return;
        }
        int iD = byteString.d();
        if (iD > 125) {
            j.x("Payload size must be less than or equal to 125");
            return;
        }
        Buffer buffer = this.l;
        buffer.l0(i | 128);
        buffer.l0(iD | 128);
        byte[] bArr = this.o;
        bArr.getClass();
        this.g.nextBytes(bArr);
        buffer.write(bArr, 0, bArr.length);
        if (iD > 0) {
            long j = buffer.g;
            buffer.g0(byteString);
            Buffer.UnsafeCursor unsafeCursor = this.p;
            unsafeCursor.getClass();
            buffer.F(unsafeCursor);
            unsafeCursor.c(j);
            WebSocketProtocol.b(unsafeCursor, bArr);
            unsafeCursor.close();
        }
        this.f.flush();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0138  */
    public final void c(int i, ByteString byteString) throws IOException {
        byte[] bArr;
        if (this.m) {
            y5.j("closed");
            return;
        }
        Buffer buffer = this.k;
        buffer.g0(byteString);
        int i2 = i | 128;
        if (this.h && byteString.f.length >= this.j) {
            MessageDeflater messageDeflater = this.n;
            if (messageDeflater == null) {
                messageDeflater = new MessageDeflater(this.i);
                this.n = messageDeflater;
            }
            DeflaterSink deflaterSink = messageDeflater.i;
            Buffer buffer2 = messageDeflater.g;
            if (buffer2.g != 0) {
                j.x("Failed requirement.");
                return;
            }
            if (messageDeflater.f) {
                messageDeflater.h.reset();
            }
            deflaterSink.X0(buffer, buffer.g);
            deflaterSink.flush();
            ByteString byteString2 = MessageDeflaterKt.a;
            if (buffer2.s(byteString2.d(), buffer2.g - ((long) byteString2.f.length), byteString2)) {
                long j = buffer2.g - 4;
                Buffer.UnsafeCursor unsafeCursor = new Buffer.UnsafeCursor();
                buffer2.F(unsafeCursor);
                try {
                    unsafeCursor.a(j);
                    unsafeCursor.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.a(unsafeCursor, th);
                        throw th2;
                    }
                }
            } else {
                buffer2.l0(0);
            }
            buffer.X0(buffer2, buffer2.g);
            i2 = i | 192;
        }
        long j2 = buffer.g;
        Buffer buffer3 = this.l;
        buffer3.l0(i2);
        if (j2 > 125) {
            if (j2 <= 65535) {
                buffer3.l0(254);
                buffer3.x0((int) j2);
            } else {
                buffer3.l0(255);
                Segment segmentB0 = buffer3.b0(8);
                byte[] bArr2 = segmentB0.a;
                int i3 = segmentB0.c;
                bArr2[i3] = (byte) ((j2 >>> 56) & 255);
                bArr2[i3 + 1] = (byte) ((j2 >>> 48) & 255);
                bArr2[i3 + 2] = (byte) ((j2 >>> 40) & 255);
                bArr2[i3 + 3] = (byte) ((j2 >>> 32) & 255);
                bArr2[i3 + 4] = (byte) ((j2 >>> 24) & 255);
                bArr2[i3 + 5] = (byte) ((j2 >>> 16) & 255);
                bArr2[i3 + 6] = (byte) ((j2 >>> 8) & 255);
                bArr2[i3 + 7] = (byte) (j2 & 255);
                segmentB0.c = i3 + 8;
                buffer3.g += 8;
            }
            bArr = this.o;
            bArr.getClass();
            this.g.nextBytes(bArr);
            buffer3.write(bArr, 0, bArr.length);
            if (j2 > r7) {
                Buffer.UnsafeCursor unsafeCursor2 = this.p;
                unsafeCursor2.getClass();
                buffer.F(unsafeCursor2);
                unsafeCursor2.c(0L);
                WebSocketProtocol.b(unsafeCursor2, bArr);
                unsafeCursor2.close();
            }
            buffer3.X0(buffer, j2);
            this.f.flush();
        }
        buffer3.l0(((int) j2) | 128);
        bArr = this.o;
        bArr.getClass();
        this.g.nextBytes(bArr);
        buffer3.write(bArr, 0, bArr.length);
        if (j2 > r7) {
            Buffer.UnsafeCursor unsafeCursor3 = this.p;
            unsafeCursor3.getClass();
            buffer.F(unsafeCursor3);
            unsafeCursor3.c(0L);
            WebSocketProtocol.b(unsafeCursor3, bArr);
            unsafeCursor3.close();
        }
        buffer3.X0(buffer, j2);
        this.f.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        MessageDeflater messageDeflater = this.n;
        if (messageDeflater != null) {
            _UtilCommonKt.b(messageDeflater);
        }
        _UtilCommonKt.b(this.f);
    }
}
