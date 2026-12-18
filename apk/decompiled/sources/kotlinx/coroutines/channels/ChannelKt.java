package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class ChannelKt {
    public static BufferedChannel a(int i, int i2, BufferOverflow bufferOverflow) {
        BufferedChannel conflatedBufferedChannel;
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.f;
        }
        if (i != -2) {
            if (i != -1) {
                if (i == 0) {
                    conflatedBufferedChannel = bufferOverflow == BufferOverflow.f ? new BufferedChannel(0, null) : new ConflatedBufferedChannel(1, bufferOverflow, null);
                } else {
                    if (i != Integer.MAX_VALUE) {
                        return bufferOverflow == BufferOverflow.f ? new BufferedChannel(i, null) : new ConflatedBufferedChannel(i, bufferOverflow, null);
                    }
                    conflatedBufferedChannel = new BufferedChannel(Integer.MAX_VALUE, null);
                }
            } else {
                if (bufferOverflow != BufferOverflow.f) {
                    j.x("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                    return null;
                }
                conflatedBufferedChannel = new ConflatedBufferedChannel(1, BufferOverflow.g, null);
            }
        } else if (bufferOverflow == BufferOverflow.f) {
            Channel.e.getClass();
            conflatedBufferedChannel = new BufferedChannel(Channel.Factory.b, null);
        } else {
            conflatedBufferedChannel = new ConflatedBufferedChannel(1, bufferOverflow, null);
        }
        return conflatedBufferedChannel;
    }
}
