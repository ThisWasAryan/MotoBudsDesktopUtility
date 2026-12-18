package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.internal.ChannelFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 5, mv = {2, 2, 0}, xi = WindowInsetsSides.e, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
final /* synthetic */ class FlowKt__ShareKt {
    public static final SharingConfig a(Flow flow) {
        ChannelFlow channelFlow;
        Flow flowJ;
        Channel.e.getClass();
        Channel.Factory factory = Channel.Factory.a;
        if (!(flow instanceof ChannelFlow) || (flowJ = (channelFlow = (ChannelFlow) flow).j()) == null) {
            BufferOverflow bufferOverflow = BufferOverflow.f;
            return new SharingConfig(flow, EmptyCoroutineContext.f);
        }
        int i = channelFlow.g;
        if (i == -3 || i == -2 || i == 0) {
            BufferOverflow bufferOverflow2 = BufferOverflow.f;
        }
        return new SharingConfig(flowJ, channelFlow.f);
    }
}
