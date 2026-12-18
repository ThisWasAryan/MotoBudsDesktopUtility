package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/channels/BroadcastChannelImpl;", "E", "Lkotlinx/coroutines/channels/BufferedChannel;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "SubscriberBuffered", "SubscriberConflated", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BroadcastChannelImpl<E> extends BufferedChannel<E> implements BroadcastChannel<E> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberBuffered;", "Lkotlinx/coroutines/channels/BufferedChannel;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class SubscriberBuffered extends BufferedChannel<E> {
        @Override // kotlinx.coroutines.channels.BufferedChannel
        public final void k(CancellationException cancellationException) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberConflated;", "Lkotlinx/coroutines/channels/ConflatedBufferedChannel;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public final class SubscriberConflated extends ConflatedBufferedChannel<E> {
        @Override // kotlinx.coroutines.channels.BufferedChannel
        public final void k(CancellationException cancellationException) {
            throw null;
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final void L(SelectInstance selectInstance, Object obj) {
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final void k(CancellationException cancellationException) {
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final boolean o(Throwable th) {
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final Object t(Object obj) {
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final String toString() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final Object u(Object obj, Continuation continuation) {
        BroadcastChannelImpl$send$1 broadcastChannelImpl$send$1;
        if (continuation instanceof BroadcastChannelImpl$send$1) {
            broadcastChannelImpl$send$1 = (BroadcastChannelImpl$send$1) continuation;
            int i = broadcastChannelImpl$send$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                broadcastChannelImpl$send$1.l = i - Integer.MIN_VALUE;
            } else {
                broadcastChannelImpl$send$1 = new BroadcastChannelImpl$send$1(this, continuation);
            }
        } else {
            broadcastChannelImpl$send$1 = new BroadcastChannelImpl$send$1(this, continuation);
        }
        Object objN = broadcastChannelImpl$send$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = broadcastChannelImpl$send$1.l;
        if (i2 == 0) {
            ResultKt.b(objN);
            throw null;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Iterator it = broadcastChannelImpl$send$1.i;
        ResultKt.b(objN);
        while (((Boolean) objN).booleanValue()) {
            if (!it.hasNext()) {
                return Unit.a;
            }
            BufferedChannel bufferedChannel = (BufferedChannel) it.next();
            broadcastChannelImpl$send$1.i = it;
            broadcastChannelImpl$send$1.l = 1;
            objN = bufferedChannel.N(broadcastChannelImpl$send$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final boolean v() {
        throw null;
    }
}
