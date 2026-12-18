package okhttp3.internal.ws;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.InflaterSource;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/ws/WebSocketReader;", "Ljava/io/Closeable;", "FrameCallback", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WebSocketReader implements Closeable {
    public final BufferedSource f;
    public final FrameCallback g;
    public final boolean h;
    public final boolean i;
    public boolean j;
    public int k;
    public long l;
    public boolean m;
    public boolean n;
    public boolean o;
    public final Buffer p;
    public final Buffer q;
    public MessageInflater r;
    public final byte[] s;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lokhttp3/internal/ws/WebSocketReader$FrameCallback;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public interface FrameCallback {
        void c(ByteString byteString);

        void d(String str);

        void e(ByteString byteString);

        void g(ByteString byteString);

        void h(int i, String str);
    }

    public WebSocketReader(BufferedSource bufferedSource, FrameCallback frameCallback, boolean z, boolean z2) {
        bufferedSource.getClass();
        this.f = bufferedSource;
        this.g = frameCallback;
        this.h = z;
        this.i = z2;
        this.p = new Buffer();
        this.q = new Buffer();
        this.s = null;
    }

    public final void a() throws IOException {
        d();
        if (this.n) {
            c();
            return;
        }
        int i = this.k;
        if (i != 1 && i != 2) {
            TimeZone timeZone = _UtilJvmKt.a;
            String hexString = Integer.toHexString(i);
            hexString.getClass();
            throw new ProtocolException("Unknown opcode: ".concat(hexString));
        }
        while (!this.j) {
            long j = this.l;
            Buffer buffer = this.q;
            if (j > 0) {
                this.f.m0(buffer, j);
            }
            if (this.m) {
                if (this.o) {
                    MessageInflater messageInflater = this.r;
                    if (messageInflater == null) {
                        messageInflater = new MessageInflater(this.i);
                        this.r = messageInflater;
                    }
                    Buffer buffer2 = messageInflater.g;
                    if (buffer2.g != 0) {
                        j.x("Failed requirement.");
                        return;
                    }
                    Inflater inflater = messageInflater.h;
                    if (inflater == null) {
                        inflater = new Inflater(true);
                        messageInflater.h = inflater;
                    }
                    InflaterSource inflaterSource = messageInflater.i;
                    if (inflaterSource == null) {
                        inflaterSource = new InflaterSource(new RealBufferedSource(buffer2), inflater);
                        messageInflater.i = inflaterSource;
                    }
                    if (messageInflater.f) {
                        inflater.reset();
                    }
                    buffer2.Y0(buffer);
                    buffer2.m3writeInt(65535);
                    long bytesRead = inflater.getBytesRead() + buffer2.g;
                    do {
                        inflaterSource.a(buffer, Long.MAX_VALUE);
                        if (inflater.getBytesRead() >= bytesRead) {
                            break;
                        }
                    } while (!inflater.finished());
                    if (inflater.getBytesRead() < bytesRead) {
                        buffer2.a();
                        inflaterSource.close();
                        messageInflater.i = null;
                        messageInflater.h = null;
                    }
                }
                FrameCallback frameCallback = this.g;
                if (i == 1) {
                    frameCallback.d(buffer.R());
                    return;
                } else {
                    frameCallback.c(buffer.I(buffer.g));
                    return;
                }
            }
            while (!this.j) {
                d();
                if (!this.n) {
                    break;
                } else {
                    c();
                }
            }
            if (this.k != 0) {
                int i2 = this.k;
                TimeZone timeZone2 = _UtilJvmKt.a;
                String hexString2 = Integer.toHexString(i2);
                hexString2.getClass();
                throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
            }
        }
        y5.j("closed");
    }

    public final void c() throws ProtocolException, EOFException {
        short s;
        String strR;
        long j = this.l;
        Buffer buffer = this.p;
        if (j > 0) {
            this.f.m0(buffer, j);
        }
        int i = this.k;
        FrameCallback frameCallback = this.g;
        switch (i) {
            case 8:
                long j2 = buffer.g;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j2 != 0) {
                    s = buffer.readShort();
                    strR = buffer.R();
                    String strA = WebSocketProtocol.a(s);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    s = 1005;
                    strR = "";
                }
                frameCallback.h(s, strR);
                this.j = true;
                return;
            case 9:
                frameCallback.e(buffer.I(buffer.g));
                return;
            case 10:
                frameCallback.g(buffer.I(buffer.g));
                return;
            default:
                int i2 = this.k;
                TimeZone timeZone = _UtilJvmKt.a;
                String hexString = Integer.toHexString(i2);
                hexString.getClass();
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        MessageInflater messageInflater = this.r;
        if (messageInflater != null) {
            _UtilCommonKt.b(messageInflater);
        }
        _UtilCommonKt.b(this.f);
    }

    public final void d() throws IOException {
        boolean z;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (this.j) {
            y5.j("closed");
            return;
        }
        BufferedSource bufferedSource = this.f;
        long c = bufferedSource.getG().getC();
        bufferedSource.getG().b();
        try {
            byte b = bufferedSource.readByte();
            byte[] bArr = _UtilCommonKt.a;
            bufferedSource.getG().g(c, timeUnit);
            int i = b & 15;
            this.k = i;
            boolean z2 = (b & 128) != 0;
            this.m = z2;
            boolean z3 = (b & 8) != 0;
            this.n = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (b & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.h) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.o = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((b & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((b & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte b2 = bufferedSource.readByte();
            boolean z5 = (b2 & 128) != 0;
            if (z5) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = b2 & 127;
            this.l = j;
            if (j == 126) {
                this.l = bufferedSource.readShort() & 65535;
            } else if (j == 127) {
                long j2 = bufferedSource.readLong();
                this.l = j2;
                if (j2 < 0) {
                    long j3 = this.l;
                    TimeZone timeZone = _UtilJvmKt.a;
                    String hexString = Long.toHexString(j3);
                    hexString.getClass();
                    throw new ProtocolException("Frame length 0x" + hexString + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.n && this.l > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                byte[] bArr2 = this.s;
                bArr2.getClass();
                bufferedSource.readFully(bArr2);
            }
        } catch (Throwable th) {
            bufferedSource.getG().g(c, timeUnit);
            throw th;
        }
    }
}
