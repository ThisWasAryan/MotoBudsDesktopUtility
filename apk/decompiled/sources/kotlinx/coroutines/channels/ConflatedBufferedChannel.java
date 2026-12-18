package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/channels/ConflatedBufferedChannel;", "E", "Lkotlinx/coroutines/channels/BufferedChannel;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class ConflatedBufferedChannel<E> extends BufferedChannel<E> {
    public final BufferOverflow r;

    public ConflatedBufferedChannel(int i, BufferOverflow bufferOverflow, Function1 function1) {
        super(i, function1);
        this.r = bufferOverflow;
        if (bufferOverflow == BufferOverflow.f) {
            h9.j(Reflection.a(BufferedChannel.class).j(), " instead", "This implementation does not support suspension for senders, use ");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        j.v(e3.j("Buffered channel capacity must be at least 1, but ", i, " was specified"));
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final boolean F() {
        return this.r == BufferOverflow.g;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final void L(SelectInstance selectInstance, Object obj) {
        Object objT = T(obj, false);
        if (!(objT instanceof ChannelResult.Failed)) {
            selectInstance.e(Unit.a);
        } else if (objT instanceof ChannelResult.Closed) {
            selectInstance.e(BufferedChannelKt.l);
        } else {
            j.m("unreachable");
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final Object N(Continuation continuation) {
        Object objT = T(null, true);
        if (objT instanceof ChannelResult.Failed) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    public final Object T(Object obj, boolean z) {
        Function1 function1;
        UndeliveredElementException undeliveredElementExceptionB;
        BufferOverflow bufferOverflow = this.r;
        BufferOverflow bufferOverflow2 = BufferOverflow.h;
        Unit unit = Unit.a;
        Waiter waiter = null;
        if (bufferOverflow == bufferOverflow2) {
            Object objT = super.t(obj);
            if (!(objT instanceof ChannelResult.Failed) || (objT instanceof ChannelResult.Closed)) {
                return objT;
            }
            if (z && (function1 = this.g) != null && (undeliveredElementExceptionB = OnUndeliveredElementKt.b(function1, obj, null)) != null) {
                throw undeliveredElementExceptionB;
            }
        } else {
            Object obj2 = obj;
            Object obj3 = BufferedChannelKt.d;
            ChannelSegment channelSegment = (ChannelSegment) BufferedChannel.m.get(this);
            while (true) {
                long andIncrement = BufferedChannel.i.getAndIncrement(this);
                long j = 1152921504606846975L & andIncrement;
                boolean zD = D(andIncrement, false);
                int i = BufferedChannelKt.b;
                long j2 = i;
                long j3 = j / j2;
                Waiter waiter2 = waiter;
                int i2 = (int) (j % j2);
                if (channelSegment.h != j3) {
                    ChannelSegment channelSegmentA = BufferedChannel.a(this, j3, channelSegment);
                    if (channelSegmentA != null) {
                        channelSegment = channelSegmentA;
                    } else if (zD) {
                        return new ChannelResult.Closed(A());
                    }
                    waiter = waiter2;
                }
                int iD = BufferedChannel.d(this, channelSegment, i2, obj2, j, obj3, zD);
                if (iD == 0) {
                    channelSegment.a();
                    return unit;
                }
                if (iD != 1) {
                    if (iD == 2) {
                        if (!zD) {
                            Waiter waiter3 = obj3 instanceof Waiter ? (Waiter) obj3 : waiter2;
                            if (waiter3 != null) {
                                waiter3.c(channelSegment, i2 + i);
                            }
                            s((channelSegment.h * j2) + ((long) i2));
                            break;
                        }
                        channelSegment.i();
                        return new ChannelResult.Closed(A());
                    }
                    if (iD == 3) {
                        j.m("unexpected");
                        return waiter2;
                    }
                    if (iD == 4) {
                        if (j < BufferedChannel.j.get(this)) {
                            channelSegment.a();
                        }
                        return new ChannelResult.Closed(A());
                    }
                    if (iD == 5) {
                        channelSegment.a();
                    }
                    obj2 = obj;
                    waiter = waiter2;
                } else {
                    break;
                }
            }
        }
        return unit;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final Object t(Object obj) {
        return T(obj, false);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final Object u(Object obj, Continuation continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionB;
        if (!(T(obj, true) instanceof ChannelResult.Closed)) {
            return Unit.a;
        }
        Function1 function1 = this.g;
        if (function1 == null || (undeliveredElementExceptionB = OnUndeliveredElementKt.b(function1, obj, null)) == null) {
            throw A();
        }
        ExceptionsKt.a(undeliveredElementExceptionB, A());
        throw undeliveredElementExceptionB;
    }
}
