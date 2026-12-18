package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.y5;
import io.ktor.utils.io.core.StringsKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.io.Buffer;
import kotlinx.io.SourcesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lio/ktor/websocket/Frame;", "", "Binary", "Text", "Close", "Ping", "Pong", "Companion", "Lio/ktor/websocket/Frame$Binary;", "Lio/ktor/websocket/Frame$Close;", "Lio/ktor/websocket/Frame$Ping;", "Lio/ktor/websocket/Frame$Pong;", "Lio/ktor/websocket/Frame$Text;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class Frame {
    public final boolean a;
    public final FrameType b;
    public final byte[] c;
    public final DisposableHandle d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/Frame$Binary;", "Lio/ktor/websocket/Frame;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Binary extends Frame {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Binary(boolean z, byte[] bArr, boolean z2, boolean z3, boolean z4) {
            super(z, FrameType.l, bArr, NonDisposableHandle.f, z2, z3, z4);
            bArr.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/websocket/Frame$Companion;", "", "", "Empty", "[B", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* synthetic */ class WhenMappings {
            static {
                int[] iArr = new int[FrameType.values().length];
                try {
                    iArr[1] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    FrameType.Companion companion = FrameType.h;
                    iArr[0] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    FrameType.Companion companion2 = FrameType.h;
                    iArr[2] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    FrameType.Companion companion3 = FrameType.h;
                    iArr[3] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    FrameType.Companion companion4 = FrameType.h;
                    iArr[4] = 5;
                } catch (NoSuchFieldError unused5) {
                }
            }
        }

        public static Frame a(boolean z, FrameType frameType, byte[] bArr, boolean z2, boolean z3, boolean z4) {
            frameType.getClass();
            int iOrdinal = frameType.ordinal();
            NonDisposableHandle nonDisposableHandle = NonDisposableHandle.f;
            if (iOrdinal == 0) {
                return new Text(z, FrameType.k, bArr, nonDisposableHandle, z2, z3, z4);
            }
            if (iOrdinal == 1) {
                return new Binary(z, bArr, z2, z3, z4);
            }
            if (iOrdinal == 2) {
                return new Close(bArr);
            }
            if (iOrdinal == 3) {
                return new Ping(bArr);
            }
            if (iOrdinal == 4) {
                return new Pong(bArr, nonDisposableHandle);
            }
            y5.d();
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/Frame$Ping;", "Lio/ktor/websocket/Frame;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Ping extends Frame {
        public Ping(byte[] bArr) {
            super(true, FrameType.n, bArr, NonDisposableHandle.f, false, false, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/Frame$Pong;", "Lio/ktor/websocket/Frame;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Pong extends Frame {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Pong(byte[] bArr, DisposableHandle disposableHandle) {
            super(true, FrameType.o, bArr, disposableHandle, false, false, false);
            bArr.getClass();
            disposableHandle.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/Frame$Text;", "Lio/ktor/websocket/Frame;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Text extends Frame {
    }

    public Frame(boolean z, FrameType frameType, byte[] bArr, DisposableHandle disposableHandle, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = frameType;
        this.c = bArr;
        this.d = disposableHandle;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        ByteBuffer.wrap(bArr).getClass();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Frame ");
        sb.append(this.b);
        sb.append(" (fin=");
        sb.append(this.a);
        sb.append(", buffer len = ");
        return l.n(sb, this.c.length, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/Frame$Close;", "Lio/ktor/websocket/Frame;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Close extends Frame {
        public Close(CloseReason closeReason) {
            closeReason.getClass();
            Buffer buffer = new Buffer();
            buffer.P(closeReason.a);
            StringsKt.c(buffer, closeReason.b);
            this(SourcesKt.d(buffer, -1));
        }

        public Close(byte[] bArr) {
            super(true, FrameType.m, bArr, NonDisposableHandle.f, false, false, false);
        }
    }
}
