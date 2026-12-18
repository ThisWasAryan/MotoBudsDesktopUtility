package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.h9;
import defpackage.i1;
import defpackage.j;
import defpackage.u3;
import defpackage.wa;
import defpackage.y5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectClause1Impl;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;
import kotlinx.coroutines.selects.TrySelectDetailedResult;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0010\u0011R\u000b\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004R\u000b\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004R\u000b\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004R\u000b\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004R\u0017\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b8\u0002X\u0082\u0004R\u0017\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b8\u0002X\u0082\u0004R\u0017\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b8\u0002X\u0082\u0004R\u0013\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b8\u0002X\u0082\u0004R\u0013\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b8\u0002X\u0082\u0004¨\u0006\u0012"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel;", "E", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/atomicfu/AtomicLong;", "sendersAndCloseStatus", "receivers", "bufferEnd", "completedExpandBuffersAndPauseFlag", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/channels/ChannelSegment;", "sendSegment", "receiveSegment", "bufferEndSegment", "", "_closeCause", "closeHandler", "SendBroadcast", "BufferedChannelIterator", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class BufferedChannel<E> implements Channel<E> {
    public static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater j = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater k = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater l = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater n = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater p = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final int f;
    public final Function1 g;
    public final i1 h;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;", "Lkotlinx/coroutines/channels/ChannelIterator;", "Lkotlinx/coroutines/Waiter;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class BufferedChannelIterator implements ChannelIterator<E>, Waiter {
        public Object f = BufferedChannelKt.p;
        public CancellableContinuationImpl g;

        public BufferedChannelIterator() {
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public final Object a(Continuation continuation) throws Throwable {
            ChannelSegment channelSegment;
            Boolean bool;
            ChannelSegment channelSegment2;
            Object obj = this.f;
            boolean z = true;
            if (obj == BufferedChannelKt.p || obj == BufferedChannelKt.l) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = BufferedChannel.n;
                BufferedChannel bufferedChannel = BufferedChannel.this;
                ChannelSegment channelSegment3 = (ChannelSegment) atomicReferenceFieldUpdater.get(bufferedChannel);
                while (!bufferedChannel.E()) {
                    long andIncrement = BufferedChannel.j.getAndIncrement(bufferedChannel);
                    long j = BufferedChannelKt.b;
                    long j2 = andIncrement / j;
                    int i = (int) (andIncrement % j);
                    if (channelSegment3.h != j2) {
                        ChannelSegment channelSegmentX = bufferedChannel.x(j2, channelSegment3);
                        if (channelSegmentX == null) {
                            continue;
                        } else {
                            channelSegment = channelSegmentX;
                        }
                    } else {
                        channelSegment = channelSegment3;
                    }
                    Object objQ = bufferedChannel.Q(channelSegment, i, andIncrement, null);
                    Symbol symbol = BufferedChannelKt.m;
                    u3 u3Var = null;
                    if (objQ == symbol) {
                        j.m("unreachable");
                        return null;
                    }
                    Symbol symbol2 = BufferedChannelKt.o;
                    if (objQ == symbol2) {
                        if (andIncrement < bufferedChannel.B()) {
                            channelSegment.a();
                        }
                        channelSegment3 = channelSegment;
                    } else {
                        if (objQ == BufferedChannelKt.n) {
                            CancellableContinuationImpl cancellableContinuationImplB = CancellableContinuationKt.b(IntrinsicsKt.b(continuation));
                            try {
                                this.g = cancellableContinuationImplB;
                                Object objQ2 = bufferedChannel.Q(channelSegment, i, andIncrement, this);
                                Function1 function1 = bufferedChannel.g;
                                if (objQ2 != symbol) {
                                    if (objQ2 == symbol2) {
                                        if (andIncrement < bufferedChannel.B()) {
                                            channelSegment.a();
                                        }
                                        ChannelSegment channelSegment4 = (ChannelSegment) BufferedChannel.n.get(bufferedChannel);
                                        while (true) {
                                            if (bufferedChannel.E()) {
                                                CancellableContinuationImpl cancellableContinuationImpl = this.g;
                                                cancellableContinuationImpl.getClass();
                                                this.g = null;
                                                this.f = BufferedChannelKt.l;
                                                Throwable thY = bufferedChannel.y();
                                                if (thY != null) {
                                                    cancellableContinuationImpl.resumeWith(new Result.Failure(thY));
                                                    break;
                                                }
                                                cancellableContinuationImpl.resumeWith(Boolean.FALSE);
                                                break;
                                            }
                                            long andIncrement2 = BufferedChannel.j.getAndIncrement(bufferedChannel);
                                            long j3 = BufferedChannelKt.b;
                                            long j4 = andIncrement2 / j3;
                                            int i2 = (int) (andIncrement2 % j3);
                                            if (channelSegment4.h != j4) {
                                                ChannelSegment channelSegmentX2 = bufferedChannel.x(j4, channelSegment4);
                                                if (channelSegmentX2 != null) {
                                                    channelSegment2 = channelSegmentX2;
                                                }
                                            } else {
                                                channelSegment2 = channelSegment4;
                                            }
                                            Object objQ3 = bufferedChannel.Q(channelSegment2, i2, andIncrement2, this);
                                            ChannelSegment channelSegment5 = channelSegment2;
                                            if (objQ3 == BufferedChannelKt.m) {
                                                c(channelSegment5, i2);
                                                break;
                                            }
                                            if (objQ3 == BufferedChannelKt.o) {
                                                if (andIncrement2 < bufferedChannel.B()) {
                                                    channelSegment5.a();
                                                }
                                                channelSegment4 = channelSegment5;
                                            } else {
                                                if (objQ3 == BufferedChannelKt.n) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                channelSegment5.a();
                                                this.f = objQ3;
                                                this.g = null;
                                                bool = Boolean.TRUE;
                                                if (function1 != null) {
                                                    u3Var = new u3(objQ3, function1);
                                                }
                                            }
                                        }
                                    } else {
                                        channelSegment.a();
                                        this.f = objQ2;
                                        this.g = null;
                                        bool = Boolean.TRUE;
                                        if (function1 != null) {
                                            u3Var = new u3(objQ2, function1);
                                        }
                                    }
                                    cancellableContinuationImplB.p(bool, u3Var);
                                    break;
                                }
                                c(channelSegment, i);
                                Object objQ4 = cancellableContinuationImplB.q();
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                return objQ4;
                            } catch (Throwable th) {
                                cancellableContinuationImplB.A();
                                throw th;
                            }
                        }
                        channelSegment.a();
                        this.f = objQ;
                    }
                }
                this.f = BufferedChannelKt.l;
                Throwable thY2 = bufferedChannel.y();
                if (thY2 != null) {
                    int i3 = StackTraceRecoveryKt.a;
                    throw thY2;
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }

        @Override // kotlinx.coroutines.Waiter
        public final void c(Segment segment, int i) {
            CancellableContinuationImpl cancellableContinuationImpl = this.g;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.c(segment, i);
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public final Object next() throws Throwable {
            Object obj = this.f;
            Symbol symbol = BufferedChannelKt.p;
            if (obj == symbol) {
                j.m("`hasNext()` has not been invoked");
                return null;
            }
            this.f = symbol;
            if (obj != BufferedChannelKt.l) {
                return obj;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = BufferedChannel.i;
            Throwable thZ = BufferedChannel.this.z();
            int i = StackTraceRecoveryKt.a;
            throw thZ;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$SendBroadcast;", "Lkotlinx/coroutines/Waiter;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class SendBroadcast implements Waiter {
        public final /* synthetic */ CancellableContinuationImpl f;
        public final CancellableContinuationImpl g;

        public SendBroadcast(CancellableContinuationImpl cancellableContinuationImpl) {
            this.f = cancellableContinuationImpl;
            this.g = cancellableContinuationImpl;
        }

        @Override // kotlinx.coroutines.Waiter
        public final void c(Segment segment, int i) {
            this.f.c(segment, i);
        }
    }

    public BufferedChannel(int i2, Function1 function1) {
        long j2;
        this.f = i2;
        this.g = function1;
        if (i2 < 0) {
            j.v(e3.j("Invalid channel capacity: ", i2, ", should be >=0"));
            throw null;
        }
        ChannelSegment channelSegment = BufferedChannelKt.a;
        if (i2 != 0) {
            j2 = i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE;
        } else {
            j2 = 0;
        }
        this.bufferEnd$volatile = j2;
        this.completedExpandBuffersAndPauseFlag$volatile = k.get(this);
        ChannelSegment channelSegment2 = new ChannelSegment(0L, null, this, 3);
        this.sendSegment$volatile = channelSegment2;
        this.receiveSegment$volatile = channelSegment2;
        if (G()) {
            channelSegment2 = BufferedChannelKt.a;
            channelSegment2.getClass();
        }
        this.bufferEndSegment$volatile = channelSegment2;
        this.h = function1 != null ? new i1(1, this) : null;
        this._closeCause$volatile = BufferedChannelKt.s;
    }

    public static void C(BufferedChannel bufferedChannel) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = l;
        if ((atomicLongFieldUpdater.addAndGet(bufferedChannel, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(bufferedChannel) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object J(BufferedChannel bufferedChannel, ContinuationImpl continuationImpl) throws DispatchException {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        ChannelSegment channelSegment;
        if (continuationImpl instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) continuationImpl;
            int i2 = bufferedChannel$receiveCatching$1.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatching$1.k = i2 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, continuationImpl);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = bufferedChannel$receiveCatching$2.k;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.b(obj);
                return ((ChannelResult) obj).a;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        ChannelSegment channelSegment2 = (ChannelSegment) n.get(bufferedChannel);
        while (!bufferedChannel.E()) {
            long andIncrement = j.getAndIncrement(bufferedChannel);
            long j2 = BufferedChannelKt.b;
            long j3 = andIncrement / j2;
            int i4 = (int) (andIncrement % j2);
            if (channelSegment2.h != j3) {
                ChannelSegment channelSegmentX = bufferedChannel.x(j3, channelSegment2);
                if (channelSegmentX == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentX;
                }
            } else {
                channelSegment = channelSegment2;
            }
            BufferedChannel bufferedChannel2 = bufferedChannel;
            Object objQ = bufferedChannel2.Q(channelSegment, i4, andIncrement, null);
            if (objQ == BufferedChannelKt.m) {
                j.m("unexpected");
                return null;
            }
            if (objQ != BufferedChannelKt.o) {
                if (objQ != BufferedChannelKt.n) {
                    channelSegment.a();
                    return objQ;
                }
                bufferedChannel$receiveCatching$2.k = 1;
                Object objK = bufferedChannel2.K(channelSegment, i4, andIncrement, bufferedChannel$receiveCatching$2);
                return objK == coroutineSingletons ? coroutineSingletons : objK;
            }
            if (andIncrement < bufferedChannel2.B()) {
                channelSegment.a();
            }
            bufferedChannel = bufferedChannel2;
            channelSegment2 = channelSegment;
        }
        return new ChannelResult.Closed(bufferedChannel.y());
    }

    public static final ChannelSegment a(BufferedChannel bufferedChannel, long j2, ChannelSegment channelSegment) {
        Object objA;
        BufferedChannel bufferedChannel2;
        ChannelSegment channelSegment2 = BufferedChannelKt.a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.n;
        loop0: while (true) {
            objA = ConcurrentLinkedListKt.a(channelSegment, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!SegmentOrClosed.b(objA)) {
                Segment segmentA = SegmentOrClosed.a(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(bufferedChannel);
                    if (segment.h >= segmentA.h) {
                        break loop0;
                    }
                    if (!segmentA.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(bufferedChannel, segment, segmentA)) {
                            if (!segment.f()) {
                                break loop0;
                            }
                            segment.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(bufferedChannel) == segment);
                    if (segmentA.f()) {
                        segmentA.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zB = SegmentOrClosed.b(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater = j;
        if (zB) {
            bufferedChannel.v();
            if (channelSegment.h * ((long) BufferedChannelKt.b) < atomicLongFieldUpdater.get(bufferedChannel)) {
                channelSegment.a();
                return null;
            }
        } else {
            ChannelSegment channelSegment3 = (ChannelSegment) SegmentOrClosed.a(objA);
            long j3 = channelSegment3.h;
            if (j3 <= j2) {
                return channelSegment3;
            }
            long j4 = ((long) BufferedChannelKt.b) * j3;
            while (true) {
                long j5 = i.get(bufferedChannel);
                long j6 = 1152921504606846975L & j5;
                if (j6 >= j4) {
                    bufferedChannel2 = bufferedChannel;
                    break;
                }
                bufferedChannel2 = bufferedChannel;
                if (i.compareAndSet(bufferedChannel2, j5, (((long) ((int) (j5 >> 60))) << 60) + j6)) {
                    break;
                }
                bufferedChannel = bufferedChannel2;
            }
            if (j3 * ((long) BufferedChannelKt.b) < atomicLongFieldUpdater.get(bufferedChannel2)) {
                channelSegment3.a();
            }
        }
        return null;
    }

    public static final void b(BufferedChannel bufferedChannel, Object obj, CancellableContinuationImpl cancellableContinuationImpl) {
        Function1 function1 = bufferedChannel.g;
        if (function1 != null) {
            OnUndeliveredElementKt.a(function1, obj, cancellableContinuationImpl.j);
        }
        cancellableContinuationImpl.resumeWith(new Result.Failure(bufferedChannel.A()));
    }

    public static final void c(BufferedChannel bufferedChannel, SelectInstance selectInstance) {
        ChannelSegment channelSegment;
        bufferedChannel.getClass();
        ChannelSegment channelSegment2 = (ChannelSegment) n.get(bufferedChannel);
        while (!bufferedChannel.E()) {
            long andIncrement = j.getAndIncrement(bufferedChannel);
            long j2 = BufferedChannelKt.b;
            long j3 = andIncrement / j2;
            int i2 = (int) (andIncrement % j2);
            if (channelSegment2.h != j3) {
                ChannelSegment channelSegmentX = bufferedChannel.x(j3, channelSegment2);
                if (channelSegmentX == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentX;
                }
            } else {
                channelSegment = channelSegment2;
            }
            Object objQ = bufferedChannel.Q(channelSegment, i2, andIncrement, selectInstance);
            channelSegment2 = channelSegment;
            if (objQ == BufferedChannelKt.m) {
                Waiter waiter = selectInstance instanceof Waiter ? (Waiter) selectInstance : null;
                if (waiter != null) {
                    waiter.c(channelSegment2, i2);
                    return;
                }
                return;
            }
            if (objQ != BufferedChannelKt.o) {
                if (objQ == BufferedChannelKt.n) {
                    j.m("unexpected");
                    return;
                } else {
                    channelSegment2.a();
                    selectInstance.e(objQ);
                    return;
                }
            }
            if (andIncrement < bufferedChannel.B()) {
                channelSegment2.a();
            }
            bufferedChannel = bufferedChannel;
            selectInstance = selectInstance;
        }
        selectInstance.e(BufferedChannelKt.l);
    }

    public static final int d(BufferedChannel bufferedChannel, ChannelSegment channelSegment, int i2, Object obj, long j2, Object obj2, boolean z) {
        channelSegment.n(i2, obj);
        if (z) {
            return bufferedChannel.R(channelSegment, i2, obj, j2, obj2, z);
        }
        Object objL = channelSegment.l(i2);
        if (objL == null) {
            if (bufferedChannel.g(j2)) {
                if (channelSegment.k(null, i2, BufferedChannelKt.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (channelSegment.k(null, i2, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof Waiter) {
            channelSegment.n(i2, null);
            if (bufferedChannel.O(objL, obj)) {
                channelSegment.o(i2, BufferedChannelKt.i);
                return 0;
            }
            Symbol symbol = BufferedChannelKt.k;
            if (channelSegment.k.getAndSet((i2 * 2) + 1, symbol) == symbol) {
                return 5;
            }
            channelSegment.m(i2, true);
            return 5;
        }
        return bufferedChannel.R(channelSegment, i2, obj, j2, obj2, z);
    }

    public final Throwable A() {
        Throwable thY = y();
        return thY == null ? new ClosedSendChannelException("Channel was closed") : thY;
    }

    public final long B() {
        return i.get(this) & 1152921504606846975L;
    }

    public final boolean D(long j2, boolean z) {
        boolean z2;
        boolean z3;
        BufferedChannel<E> bufferedChannel = this;
        int i2 = (int) (j2 >> 60);
        if (i2 != 0) {
            boolean z4 = true;
            if (i2 != 1) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = j;
                if (i2 == 2) {
                    z2 = true;
                    bufferedChannel.p(j2 & 1152921504606846975L);
                    if (z) {
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n;
                            ChannelSegment channelSegmentX = (ChannelSegment) atomicReferenceFieldUpdater.get(bufferedChannel);
                            long j3 = atomicLongFieldUpdater.get(bufferedChannel);
                            if (bufferedChannel.B() <= j3) {
                                break;
                            }
                            long j4 = BufferedChannelKt.b;
                            long j5 = j3 / j4;
                            if (channelSegmentX.h != j5 && (channelSegmentX = bufferedChannel.x(j5, channelSegmentX)) == null) {
                                if (((ChannelSegment) atomicReferenceFieldUpdater.get(bufferedChannel)).h < j5) {
                                    break;
                                }
                            } else {
                                channelSegmentX.a();
                                int i3 = (int) (j3 % j4);
                                while (true) {
                                    Object objL = channelSegmentX.l(i3);
                                    if (objL != null && objL != BufferedChannelKt.e) {
                                        if (objL != BufferedChannelKt.d && (objL == BufferedChannelKt.j || objL == BufferedChannelKt.l || objL == BufferedChannelKt.i || objL == BufferedChannelKt.h || (objL != BufferedChannelKt.g && (objL == BufferedChannelKt.f || j3 != atomicLongFieldUpdater.get(bufferedChannel))))) {
                                            break;
                                            break;
                                            break;
                                            break;
                                            break;
                                            break;
                                        }
                                    } else {
                                        if (channelSegmentX.k(objL, i3, BufferedChannelKt.h)) {
                                            bufferedChannel.w();
                                            break;
                                        }
                                        bufferedChannel = this;
                                    }
                                }
                                j.compareAndSet(bufferedChannel, j3, 1 + j3);
                                bufferedChannel = this;
                            }
                        }
                    }
                } else {
                    if (i2 != 3) {
                        h9.g(wa.e(i2, "unexpected close status: "));
                        return false;
                    }
                    ChannelSegment channelSegmentP = bufferedChannel.p(j2 & 1152921504606846975L);
                    UndeliveredElementException undeliveredElementExceptionB = null;
                    Object objA = null;
                    loop0: while (true) {
                        AtomicReferenceArray atomicReferenceArray = channelSegmentP.k;
                        int i4 = BufferedChannelKt.b - (z4 ? 1 : 0);
                        while (true) {
                            if (-1 < i4) {
                                long j6 = (channelSegmentP.h * ((long) BufferedChannelKt.b)) + ((long) i4);
                                while (true) {
                                    Object objL2 = channelSegmentP.l(i4);
                                    if (objL2 != BufferedChannelKt.i) {
                                        Symbol symbol = BufferedChannelKt.d;
                                        Function1 function1 = bufferedChannel.g;
                                        if (objL2 == symbol) {
                                            if (j6 >= atomicLongFieldUpdater.get(bufferedChannel)) {
                                                if (channelSegmentP.k(objL2, i4, BufferedChannelKt.l)) {
                                                    if (function1 != null) {
                                                        undeliveredElementExceptionB = OnUndeliveredElementKt.b(function1, atomicReferenceArray.get(i4 * 2), undeliveredElementExceptionB);
                                                    }
                                                    channelSegmentP.n(i4, null);
                                                    channelSegmentP.i();
                                                    z3 = z4 ? 1 : 0;
                                                    i4--;
                                                    z4 = z3;
                                                }
                                            }
                                        } else if (objL2 == BufferedChannelKt.e || objL2 == null) {
                                            z3 = z4 ? 1 : 0;
                                            if (channelSegmentP.k(objL2, i4, BufferedChannelKt.l)) {
                                                channelSegmentP.i();
                                                i4--;
                                                z4 = z3;
                                            }
                                            z4 = z3;
                                        } else if (!(objL2 instanceof Waiter) && !(objL2 instanceof WaiterEB)) {
                                            Symbol symbol2 = BufferedChannelKt.g;
                                            if (objL2 != symbol2 && objL2 != BufferedChannelKt.f) {
                                                if (objL2 != symbol2) {
                                                    z3 = z4 ? 1 : 0;
                                                    i4--;
                                                    z4 = z3;
                                                }
                                            }
                                        } else if (j6 >= atomicLongFieldUpdater.get(bufferedChannel)) {
                                            Waiter waiter = objL2 instanceof WaiterEB ? ((WaiterEB) objL2).a : (Waiter) objL2;
                                            z3 = z4 ? 1 : 0;
                                            if (channelSegmentP.k(objL2, i4, BufferedChannelKt.l)) {
                                                if (function1 != null) {
                                                    undeliveredElementExceptionB = OnUndeliveredElementKt.b(function1, atomicReferenceArray.get(i4 * 2), undeliveredElementExceptionB);
                                                }
                                                objA = InlineList.a(objA, waiter);
                                                channelSegmentP.n(i4, null);
                                                channelSegmentP.i();
                                                i4--;
                                                z4 = z3;
                                            }
                                            z4 = z3;
                                        }
                                    }
                                    z2 = z4 ? 1 : 0;
                                    break loop0;
                                }
                            }
                            z2 = z4;
                            channelSegmentP = (ChannelSegment) ((ConcurrentLinkedListNode) ConcurrentLinkedListNode.g.get(channelSegmentP));
                            if (channelSegmentP == null) {
                                break;
                            }
                            z4 = z2 ? 1 : 0;
                        }
                    }
                    if (objA != null) {
                        if (objA instanceof ArrayList) {
                            ArrayList arrayList = (ArrayList) objA;
                            for (int size = arrayList.size() - 1; -1 < size; size--) {
                                bufferedChannel.M((Waiter) arrayList.get(size), false);
                            }
                        } else {
                            bufferedChannel.M((Waiter) objA, false);
                        }
                    }
                    if (undeliveredElementExceptionB != null) {
                        throw undeliveredElementExceptionB;
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final boolean E() {
        return D(i.get(this), true);
    }

    public boolean F() {
        return false;
    }

    public final boolean G() {
        long j2 = k.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void H(long j2, ChannelSegment channelSegment) {
        ChannelSegment channelSegment2;
        ChannelSegment channelSegment3;
        while (channelSegment.h < j2 && (channelSegment3 = (ChannelSegment) channelSegment.b()) != null) {
            channelSegment = channelSegment3;
        }
        while (true) {
            if (!channelSegment.c() || (channelSegment2 = (ChannelSegment) channelSegment.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o;
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.h >= channelSegment.h) {
                        return;
                    }
                    if (!channelSegment.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, segment, channelSegment)) {
                            if (segment.f()) {
                                segment.e();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == segment);
                    if (channelSegment.f()) {
                        channelSegment.e();
                    }
                }
            } else {
                channelSegment = channelSegment2;
            }
        }
    }

    public final Object I(Object obj, Continuation continuation) {
        UndeliveredElementException undeliveredElementExceptionB;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        Function1 function1 = this.g;
        if (function1 == null || (undeliveredElementExceptionB = OnUndeliveredElementKt.b(function1, obj, null)) == null) {
            cancellableContinuationImpl.resumeWith(new Result.Failure(A()));
        } else {
            ExceptionsKt.a(undeliveredElementExceptionB, A());
            cancellableContinuationImpl.resumeWith(new Result.Failure(undeliveredElementExceptionB));
        }
        Object objQ = cancellableContinuationImpl.q();
        return objQ == CoroutineSingletons.f ? objQ : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object K(ChannelSegment channelSegment, int i2, long j2, ContinuationImpl continuationImpl) throws DispatchException {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        ChannelResult channelResult;
        ChannelSegment channelSegment2;
        if (continuationImpl instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) continuationImpl;
            int i3 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.k = i3 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
        }
        Object objQ = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i4 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.k;
        KFunction kFunctionF = null;
        if (i4 == 0) {
            ResultKt.b(objQ);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.k = 1;
            CancellableContinuationImpl cancellableContinuationImplB = CancellableContinuationKt.b(IntrinsicsKt.b(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                ReceiveCatching receiveCatching = new ReceiveCatching(cancellableContinuationImplB);
                Object objQ2 = Q(channelSegment, i2, j2, receiveCatching);
                if (objQ2 == BufferedChannelKt.m) {
                    receiveCatching.c(channelSegment, i2);
                } else {
                    Symbol symbol = BufferedChannelKt.o;
                    Function1 function1 = this.g;
                    if (objQ2 == symbol) {
                        if (j2 < B()) {
                            channelSegment.a();
                        }
                        ChannelSegment channelSegment3 = (ChannelSegment) n.get(this);
                        while (true) {
                            if (E()) {
                                cancellableContinuationImplB.resumeWith(new ChannelResult(new ChannelResult.Closed(y())));
                            } else {
                                long andIncrement = j.getAndIncrement(this);
                                long j3 = BufferedChannelKt.b;
                                long j4 = andIncrement / j3;
                                int i5 = (int) (andIncrement % j3);
                                if (channelSegment3.h != j4) {
                                    ChannelSegment channelSegmentX = x(j4, channelSegment3);
                                    if (channelSegmentX != null) {
                                        channelSegment2 = channelSegmentX;
                                    }
                                } else {
                                    channelSegment2 = channelSegment3;
                                }
                                Object objQ3 = Q(channelSegment2, i5, andIncrement, receiveCatching);
                                ChannelSegment channelSegment4 = channelSegment2;
                                if (objQ3 == BufferedChannelKt.m) {
                                    receiveCatching.c(channelSegment4, i5);
                                } else if (objQ3 == BufferedChannelKt.o) {
                                    if (andIncrement < B()) {
                                        channelSegment4.a();
                                    }
                                    channelSegment3 = channelSegment4;
                                } else {
                                    if (objQ3 == BufferedChannelKt.n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    channelSegment4.a();
                                    channelResult = new ChannelResult(objQ3);
                                    if (function1 != null) {
                                        kFunctionF = f();
                                    }
                                }
                            }
                        }
                    } else {
                        channelSegment.a();
                        channelResult = new ChannelResult(objQ2);
                        if (function1 != null) {
                            kFunctionF = f();
                        }
                    }
                    cancellableContinuationImplB.p(channelResult, (Function3) kFunctionF);
                }
                objQ = cancellableContinuationImplB.q();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f;
                if (objQ == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Throwable th) {
                cancellableContinuationImplB.A();
                throw th;
            }
        } else {
            if (i4 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objQ);
        }
        return ((ChannelResult) objQ).a;
    }

    public void L(SelectInstance selectInstance, Object obj) {
        ChannelSegment channelSegment;
        ChannelSegment channelSegment2 = (ChannelSegment) m.get(this);
        while (true) {
            long andIncrement = i.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zD = this.D(andIncrement, false);
            int i2 = BufferedChannelKt.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = channelSegment2.h;
            Function1 function1 = this.g;
            if (j5 != j4) {
                ChannelSegment channelSegmentA = a(this, j4, channelSegment2);
                if (channelSegmentA != null) {
                    channelSegment = channelSegmentA;
                } else if (zD) {
                    if (function1 != null) {
                        OnUndeliveredElementKt.a(function1, obj, selectInstance.getF());
                    }
                    selectInstance.e(BufferedChannelKt.l);
                    return;
                }
            } else {
                channelSegment = channelSegment2;
            }
            BufferedChannel<E> bufferedChannel = this;
            SelectInstance selectInstance2 = selectInstance;
            Object obj2 = obj;
            int iD = d(bufferedChannel, channelSegment, i3, obj2, j2, selectInstance2, zD);
            channelSegment2 = channelSegment;
            Unit unit = Unit.a;
            if (iD == 0) {
                channelSegment2.a();
                selectInstance2.e(unit);
                return;
            }
            if (iD == 1) {
                selectInstance2.e(unit);
                return;
            }
            if (iD == 2) {
                if (zD) {
                    channelSegment2.i();
                    if (function1 != null) {
                        OnUndeliveredElementKt.a(function1, obj2, selectInstance2.getF());
                    }
                    selectInstance2.e(BufferedChannelKt.l);
                    return;
                }
                Waiter waiter = selectInstance2 instanceof Waiter ? (Waiter) selectInstance2 : null;
                if (waiter != null) {
                    waiter.c(channelSegment2, i3 + i2);
                    return;
                }
                return;
            }
            if (iD == 3) {
                j.m("unexpected");
                return;
            }
            if (iD == 4) {
                if (j2 < j.get(bufferedChannel)) {
                    channelSegment2.a();
                }
                if (function1 != null) {
                    OnUndeliveredElementKt.a(function1, obj2, selectInstance2.getF());
                }
                selectInstance2.e(BufferedChannelKt.l);
                return;
            }
            if (iD == 5) {
                channelSegment2.a();
            }
            this = bufferedChannel;
            obj = obj2;
            selectInstance = selectInstance2;
        }
    }

    public final void M(Waiter waiter, boolean z) {
        if (waiter instanceof SendBroadcast) {
            ((SendBroadcast) waiter).g.resumeWith(Boolean.FALSE);
            return;
        }
        if (waiter instanceof CancellableContinuation) {
            ((Continuation) waiter).resumeWith(new Result.Failure(z ? z() : A()));
            return;
        }
        if (waiter instanceof ReceiveCatching) {
            ((ReceiveCatching) waiter).f.resumeWith(new ChannelResult(new ChannelResult.Closed(y())));
            return;
        }
        if (!(waiter instanceof BufferedChannelIterator)) {
            if (waiter instanceof SelectInstance) {
                ((SelectInstance) waiter).b(this, BufferedChannelKt.l);
                return;
            } else {
                j.B(waiter, "Unexpected waiter: ");
                return;
            }
        }
        BufferedChannelIterator bufferedChannelIterator = (BufferedChannelIterator) waiter;
        CancellableContinuationImpl cancellableContinuationImpl = bufferedChannelIterator.g;
        cancellableContinuationImpl.getClass();
        bufferedChannelIterator.g = null;
        bufferedChannelIterator.f = BufferedChannelKt.l;
        Throwable thY = BufferedChannel.this.y();
        if (thY == null) {
            cancellableContinuationImpl.resumeWith(Boolean.FALSE);
        } else {
            cancellableContinuationImpl.resumeWith(new Result.Failure(thY));
        }
    }

    public Object N(Continuation continuation) {
        ChannelSegment channelSegmentA;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        if (this.g != null) {
            j.m("the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`");
            return null;
        }
        SendBroadcast sendBroadcast = new SendBroadcast(cancellableContinuationImpl);
        ChannelSegment channelSegment = (ChannelSegment) m.get(this);
        while (true) {
            long andIncrement = i.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zD = this.D(andIncrement, false);
            int i2 = BufferedChannelKt.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (channelSegment.h != j4) {
                channelSegmentA = a(this, j4, channelSegment);
                if (channelSegmentA == null) {
                    if (zD) {
                        cancellableContinuationImpl.resumeWith(Boolean.FALSE);
                        break;
                    }
                }
            } else {
                channelSegmentA = channelSegment;
            }
            BufferedChannel<E> bufferedChannel = this;
            int iD = d(bufferedChannel, channelSegmentA, i3, null, j2, sendBroadcast, zD);
            if (iD == 0) {
                channelSegmentA.a();
            } else if (iD != 1) {
                if (iD == 2) {
                    if (!zD) {
                        sendBroadcast.c(channelSegmentA, i3 + i2);
                        break;
                    }
                    channelSegmentA.i();
                } else {
                    if (iD == 3) {
                        j.m("unexpected");
                        return null;
                    }
                    if (iD != 4) {
                        if (iD == 5) {
                            channelSegmentA.a();
                        }
                        this = bufferedChannel;
                        channelSegment = channelSegmentA;
                    } else if (j2 < j.get(bufferedChannel)) {
                        channelSegmentA.a();
                    }
                }
                cancellableContinuationImpl.resumeWith(Boolean.FALSE);
                break;
            }
            cancellableContinuationImpl.resumeWith(Boolean.TRUE);
            break;
        }
        Object objQ = cancellableContinuationImpl.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        return objQ;
    }

    public final boolean O(Object obj, Object obj2) {
        if (obj instanceof SelectInstance) {
            return ((SelectInstance) obj).b(this, obj2);
        }
        boolean z = obj instanceof ReceiveCatching;
        Function1 function1 = this.g;
        if (z) {
            return BufferedChannelKt.a(((ReceiveCatching) obj).f, new ChannelResult(obj2), (Function3) (function1 != null ? f() : null));
        }
        if (!(obj instanceof BufferedChannelIterator)) {
            if (obj instanceof CancellableContinuation) {
                return BufferedChannelKt.a((CancellableContinuation) obj, obj2, (Function3) (function1 != null ? e() : null));
            }
            j.B(obj, "Unexpected receiver type: ");
            return false;
        }
        BufferedChannelIterator bufferedChannelIterator = (BufferedChannelIterator) obj;
        CancellableContinuationImpl cancellableContinuationImpl = bufferedChannelIterator.g;
        cancellableContinuationImpl.getClass();
        bufferedChannelIterator.g = null;
        bufferedChannelIterator.f = obj2;
        Boolean bool = Boolean.TRUE;
        Function1 function2 = BufferedChannel.this.g;
        return BufferedChannelKt.a(cancellableContinuationImpl, bool, function2 != null ? new u3(obj2, function2) : null);
    }

    public final boolean P(Object obj, ChannelSegment channelSegment, int i2) {
        TrySelectDetailedResult trySelectDetailedResult;
        boolean z = obj instanceof CancellableContinuation;
        Unit unit = Unit.a;
        if (z) {
            return BufferedChannelKt.a((CancellableContinuation) obj, unit, null);
        }
        if (!(obj instanceof SelectInstance)) {
            if (obj instanceof SendBroadcast) {
                return BufferedChannelKt.a(((SendBroadcast) obj).g, Boolean.TRUE, null);
            }
            j.B(obj, "Unexpected waiter: ");
            return false;
        }
        int iL = ((SelectImplementation) obj).l(this, unit);
        Function3 function3 = SelectKt.a;
        if (iL == 0) {
            trySelectDetailedResult = TrySelectDetailedResult.f;
        } else if (iL == 1) {
            trySelectDetailedResult = TrySelectDetailedResult.g;
        } else if (iL == 2) {
            trySelectDetailedResult = TrySelectDetailedResult.h;
        } else {
            if (iL != 3) {
                h9.d(iL, "Unexpected internal result: ");
                return false;
            }
            trySelectDetailedResult = TrySelectDetailedResult.i;
        }
        if (trySelectDetailedResult == TrySelectDetailedResult.g) {
            channelSegment.n(i2, null);
        }
        return trySelectDetailedResult == TrySelectDetailedResult.f;
    }

    public final Object Q(ChannelSegment channelSegment, int i2, long j2, Object obj) {
        Object objL = channelSegment.l(i2);
        AtomicReferenceArray atomicReferenceArray = channelSegment.k;
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        if (objL == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return BufferedChannelKt.n;
                }
                if (channelSegment.k(objL, i2, obj)) {
                    w();
                    return BufferedChannelKt.m;
                }
            }
        } else if (objL == BufferedChannelKt.d && channelSegment.k(objL, i2, BufferedChannelKt.i)) {
            w();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            channelSegment.n(i2, null);
            return obj2;
        }
        while (true) {
            Object objL2 = channelSegment.l(i2);
            if (objL2 == null || objL2 == BufferedChannelKt.e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (channelSegment.k(objL2, i2, BufferedChannelKt.h)) {
                        w();
                        return BufferedChannelKt.o;
                    }
                } else {
                    if (obj == null) {
                        return BufferedChannelKt.n;
                    }
                    if (channelSegment.k(objL2, i2, obj)) {
                        w();
                        return BufferedChannelKt.m;
                    }
                }
            } else if (objL2 != BufferedChannelKt.d) {
                Symbol symbol = BufferedChannelKt.j;
                if (objL2 == symbol) {
                    return BufferedChannelKt.o;
                }
                if (objL2 == BufferedChannelKt.h) {
                    return BufferedChannelKt.o;
                }
                if (objL2 == BufferedChannelKt.l) {
                    w();
                    return BufferedChannelKt.o;
                }
                if (objL2 != BufferedChannelKt.g && channelSegment.k(objL2, i2, BufferedChannelKt.f)) {
                    boolean z = objL2 instanceof WaiterEB;
                    if (z) {
                        objL2 = ((WaiterEB) objL2).a;
                    }
                    if (P(objL2, channelSegment, i2)) {
                        channelSegment.o(i2, BufferedChannelKt.i);
                        w();
                        Object obj3 = atomicReferenceArray.get(i2 * 2);
                        channelSegment.n(i2, null);
                        return obj3;
                    }
                    channelSegment.o(i2, symbol);
                    channelSegment.i();
                    if (z) {
                        w();
                    }
                    return BufferedChannelKt.o;
                }
            } else if (channelSegment.k(objL2, i2, BufferedChannelKt.i)) {
                w();
                Object obj4 = atomicReferenceArray.get(i2 * 2);
                channelSegment.n(i2, null);
                return obj4;
            }
        }
    }

    public final int R(ChannelSegment channelSegment, int i2, Object obj, long j2, Object obj2, boolean z) {
        while (true) {
            Object objL = channelSegment.l(i2);
            if (objL == null) {
                if (!g(j2) || z) {
                    if (z) {
                        if (channelSegment.k(null, i2, BufferedChannelKt.j)) {
                            channelSegment.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (channelSegment.k(null, i2, obj2)) {
                            return 2;
                        }
                    }
                } else if (channelSegment.k(null, i2, BufferedChannelKt.d)) {
                    break;
                }
            } else {
                if (objL != BufferedChannelKt.e) {
                    Symbol symbol = BufferedChannelKt.k;
                    if (objL == symbol) {
                        channelSegment.n(i2, null);
                        return 5;
                    }
                    if (objL == BufferedChannelKt.h) {
                        channelSegment.n(i2, null);
                        return 5;
                    }
                    if (objL == BufferedChannelKt.l) {
                        channelSegment.n(i2, null);
                        v();
                        return 4;
                    }
                    channelSegment.n(i2, null);
                    if (objL instanceof WaiterEB) {
                        objL = ((WaiterEB) objL).a;
                    }
                    if (O(objL, obj)) {
                        channelSegment.o(i2, BufferedChannelKt.i);
                        return 0;
                    }
                    if (channelSegment.k.getAndSet((i2 * 2) + 1, symbol) != symbol) {
                        channelSegment.m(i2, true);
                    }
                    return 5;
                }
                if (channelSegment.k(objL, i2, BufferedChannelKt.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void S(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        BufferedChannel<E> bufferedChannel = this;
        if (bufferedChannel.G()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = k;
            if (atomicLongFieldUpdater.get(bufferedChannel) > j2) {
                break;
            } else {
                bufferedChannel = this;
            }
        }
        int i2 = BufferedChannelKt.c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = l;
            if (i3 < i2) {
                long j3 = atomicLongFieldUpdater.get(bufferedChannel);
                if (j3 == (4611686018427387903L & atomicLongFieldUpdater2.get(bufferedChannel)) && j3 == atomicLongFieldUpdater.get(bufferedChannel)) {
                    return;
                } else {
                    i3++;
                }
            } else {
                while (true) {
                    long j4 = atomicLongFieldUpdater2.get(bufferedChannel);
                    if (atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j4, (j4 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        bufferedChannel = this;
                    }
                }
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(bufferedChannel);
                    long j6 = atomicLongFieldUpdater2.get(bufferedChannel);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(bufferedChannel)) {
                        break;
                    }
                    if (z) {
                        bufferedChannel = this;
                    } else {
                        bufferedChannel = this;
                        atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j6, 4611686018427387904L + j7);
                    }
                }
                while (true) {
                    long j8 = atomicLongFieldUpdater2.get(bufferedChannel);
                    if (atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j8, j8 & 4611686018427387903L)) {
                        return;
                    } else {
                        bufferedChannel = this;
                    }
                }
            }
        }
    }

    public final KFunction e() {
        return new BufferedChannel$bindCancellationFun$2(3, this, BufferedChannel.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    public final KFunction f() {
        return new BufferedChannel$bindCancellationFunResult$1(3, this, BufferedChannel.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    public final boolean g(long j2) {
        return j2 < k.get(this) || j2 < j.get(this) + ((long) this.f);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final SelectClause1 h() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.n;
        TypeIntrinsics.c(3, bufferedChannel$onReceive$1);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.n;
        TypeIntrinsics.c(3, bufferedChannel$onReceive$2);
        return new SelectClause1Impl(this, bufferedChannel$onReceive$1, bufferedChannel$onReceive$2, this.h);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void i(CancellationException cancellationException) {
        k(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final ChannelIterator iterator() {
        return new BufferedChannelIterator();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final SelectClause1 j() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.n;
        TypeIntrinsics.c(3, bufferedChannel$onReceiveCatching$1);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.n;
        TypeIntrinsics.c(3, bufferedChannel$onReceiveCatching$2);
        return new SelectClause1Impl(this, bufferedChannel$onReceiveCatching$1, bufferedChannel$onReceiveCatching$2, this.h);
    }

    public void k(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m(cancellationException, true);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object l() {
        ChannelSegment channelSegment;
        AtomicLongFieldUpdater atomicLongFieldUpdater = j;
        long j2 = atomicLongFieldUpdater.get(this);
        long j3 = i.get(this);
        if (D(j3, true)) {
            return new ChannelResult.Closed(y());
        }
        long j4 = j3 & 1152921504606846975L;
        ChannelResult.Failed failed = ChannelResult.b;
        if (j2 >= j4) {
            return failed;
        }
        Object obj = BufferedChannelKt.k;
        ChannelSegment channelSegment2 = (ChannelSegment) n.get(this);
        while (!this.E()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = BufferedChannelKt.b;
            long j6 = andIncrement / j5;
            int i2 = (int) (andIncrement % j5);
            if (channelSegment2.h != j6) {
                ChannelSegment channelSegmentX = this.x(j6, channelSegment2);
                if (channelSegmentX == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentX;
                }
            } else {
                channelSegment = channelSegment2;
            }
            BufferedChannel<E> bufferedChannel = this;
            Object objQ = bufferedChannel.Q(channelSegment, i2, andIncrement, obj);
            channelSegment2 = channelSegment;
            if (objQ == BufferedChannelKt.m) {
                Waiter waiter = obj instanceof Waiter ? (Waiter) obj : null;
                if (waiter != null) {
                    waiter.c(channelSegment2, i2);
                }
                bufferedChannel.S(andIncrement);
                channelSegment2.i();
                return failed;
            }
            if (objQ != BufferedChannelKt.o) {
                if (objQ != BufferedChannelKt.n) {
                    channelSegment2.a();
                    return objQ;
                }
                j.m("unexpected");
                return null;
            }
            if (andIncrement < bufferedChannel.B()) {
                channelSegment2.a();
            }
            this = bufferedChannel;
        }
        return new ChannelResult.Closed(this.y());
    }

    public final boolean m(Throwable th, boolean z) {
        BufferedChannel<E> bufferedChannel;
        boolean z2;
        long j2;
        long j3;
        Object obj;
        long j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        if (!z) {
            bufferedChannel = this;
            break;
        }
        while (true) {
            long j5 = atomicLongFieldUpdater.get(this);
            if (((int) (j5 >> 60)) != 0) {
                bufferedChannel = this;
                break;
            }
            ChannelSegment channelSegment = BufferedChannelKt.a;
            bufferedChannel = this;
            if (atomicLongFieldUpdater.compareAndSet(bufferedChannel, j5, (j5 & 1152921504606846975L) + 1152921504606846976L)) {
                break;
            }
            this = bufferedChannel;
        }
        Symbol symbol = BufferedChannelKt.s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
            if (atomicReferenceFieldUpdater.compareAndSet(bufferedChannel, symbol, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(bufferedChannel) != symbol) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j4 = atomicLongFieldUpdater.get(bufferedChannel);
            } while (!atomicLongFieldUpdater.compareAndSet(bufferedChannel, j4, 3458764513820540928L + (j4 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(bufferedChannel);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = (j2 & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = (j2 & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(bufferedChannel, j2, j3));
        }
        bufferedChannel.v();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = q;
                obj = atomicReferenceFieldUpdater2.get(bufferedChannel);
                Symbol symbol2 = obj == null ? BufferedChannelKt.q : BufferedChannelKt.r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(bufferedChannel, obj, symbol2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(bufferedChannel) == obj);
            }
            if (obj != null) {
                TypeIntrinsics.c(1, obj);
                ((Function1) obj).i(bufferedChannel.y());
                return z2;
            }
        }
        return z2;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object n(Continuation continuation) throws Throwable {
        ChannelSegment channelSegment;
        Throwable th;
        ChannelSegment channelSegment2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n;
        ChannelSegment channelSegment3 = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
        while (!this.E()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = j;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = BufferedChannelKt.b;
            long j3 = andIncrement / j2;
            int i2 = (int) (andIncrement % j2);
            if (channelSegment3.h != j3) {
                ChannelSegment channelSegmentX = this.x(j3, channelSegment3);
                if (channelSegmentX == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentX;
                }
            } else {
                channelSegment = channelSegment3;
            }
            BufferedChannel<E> bufferedChannel = this;
            Object objQ = bufferedChannel.Q(channelSegment, i2, andIncrement, null);
            Symbol symbol = BufferedChannelKt.m;
            KFunction kFunctionE = null;
            if (objQ == symbol) {
                j.m("unexpected");
                return null;
            }
            Symbol symbol2 = BufferedChannelKt.o;
            if (objQ == symbol2) {
                if (andIncrement < bufferedChannel.B()) {
                    channelSegment.a();
                }
                this = bufferedChannel;
                channelSegment3 = channelSegment;
            } else {
                if (objQ != BufferedChannelKt.n) {
                    channelSegment.a();
                    return objQ;
                }
                CancellableContinuationImpl cancellableContinuationImplB = CancellableContinuationKt.b(IntrinsicsKt.b(continuation));
                try {
                    Object objQ2 = bufferedChannel.Q(channelSegment, i2, andIncrement, cancellableContinuationImplB);
                    if (objQ2 == symbol) {
                        cancellableContinuationImplB.c(channelSegment, i2);
                    } else {
                        Function1 function1 = bufferedChannel.g;
                        if (objQ2 == symbol2) {
                            if (andIncrement < bufferedChannel.B()) {
                                channelSegment.a();
                            }
                            ChannelSegment channelSegment4 = (ChannelSegment) atomicReferenceFieldUpdater.get(bufferedChannel);
                            while (true) {
                                if (bufferedChannel.E()) {
                                    cancellableContinuationImplB.resumeWith(new Result.Failure(bufferedChannel.z()));
                                } else {
                                    CancellableContinuationImpl cancellableContinuationImpl = cancellableContinuationImplB;
                                    try {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(bufferedChannel);
                                        long j4 = BufferedChannelKt.b;
                                        long j5 = andIncrement2 / j4;
                                        int i3 = (int) (andIncrement2 % j4);
                                        if (channelSegment4.h != j5) {
                                            try {
                                                ChannelSegment channelSegmentX2 = bufferedChannel.x(j5, channelSegment4);
                                                if (channelSegmentX2 == null) {
                                                    cancellableContinuationImplB = cancellableContinuationImpl;
                                                } else {
                                                    channelSegment2 = channelSegmentX2;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                cancellableContinuationImplB = cancellableContinuationImpl;
                                                cancellableContinuationImplB.A();
                                                throw th;
                                            }
                                        } else {
                                            channelSegment2 = channelSegment4;
                                        }
                                        BufferedChannel<E> bufferedChannel2 = bufferedChannel;
                                        objQ2 = bufferedChannel2.Q(channelSegment2, i3, andIncrement2, cancellableContinuationImpl);
                                        bufferedChannel = bufferedChannel2;
                                        ChannelSegment channelSegment5 = channelSegment2;
                                        cancellableContinuationImplB = cancellableContinuationImpl;
                                        if (objQ2 == BufferedChannelKt.m) {
                                            cancellableContinuationImplB.c(channelSegment5, i3);
                                        } else {
                                            if (objQ2 != BufferedChannelKt.o) {
                                                if (objQ2 == BufferedChannelKt.n) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                channelSegment5.a();
                                                if (function1 == null) {
                                                    break;
                                                }
                                                kFunctionE = bufferedChannel.e();
                                                break;
                                            }
                                            if (andIncrement2 < bufferedChannel.B()) {
                                                channelSegment5.a();
                                            }
                                            channelSegment4 = channelSegment5;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cancellableContinuationImplB = cancellableContinuationImpl;
                                        th = th;
                                        cancellableContinuationImplB.A();
                                        throw th;
                                    }
                                }
                            }
                        } else {
                            channelSegment.a();
                            if (function1 != null) {
                                kFunctionE = bufferedChannel.e();
                            }
                        }
                        cancellableContinuationImplB.p(objQ2, (Function3) kFunctionE);
                    }
                    Object objQ3 = cancellableContinuationImplB.q();
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                    return objQ3;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thZ = this.z();
        int i4 = StackTraceRecoveryKt.a;
        throw thZ;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean o(Throwable th) {
        return m(th, false);
    }

    public final ChannelSegment p(long j2) {
        Object objA;
        long j3;
        Object obj = o.get(this);
        ChannelSegment channelSegment = (ChannelSegment) m.get(this);
        if (channelSegment.h > ((ChannelSegment) obj).h) {
            obj = channelSegment;
        }
        ChannelSegment channelSegment2 = (ChannelSegment) n.get(this);
        if (channelSegment2.h > ((ChannelSegment) obj).h) {
            obj = channelSegment2;
        }
        ConcurrentLinkedListNode concurrentLinkedListNode = (ConcurrentLinkedListNode) obj;
        loop0: while (true) {
            concurrentLinkedListNode.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ConcurrentLinkedListNode.f;
            Object obj2 = atomicReferenceFieldUpdater.get(concurrentLinkedListNode);
            objA = null;
            Symbol symbol = ConcurrentLinkedListKt.a;
            if (obj2 == symbol) {
                break;
            }
            ConcurrentLinkedListNode concurrentLinkedListNode2 = (ConcurrentLinkedListNode) obj2;
            if (concurrentLinkedListNode2 == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(concurrentLinkedListNode, null, symbol)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(concurrentLinkedListNode) == null);
            } else {
                concurrentLinkedListNode = concurrentLinkedListNode2;
            }
        }
        ChannelSegment channelSegment3 = (ChannelSegment) concurrentLinkedListNode;
        if (F()) {
            ChannelSegment channelSegment4 = channelSegment3;
            loop2: while (true) {
                int i2 = BufferedChannelKt.b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (channelSegment4.h * ((long) BufferedChannelKt.b)) + ((long) i2);
                        if (j3 >= j.get(this)) {
                            while (true) {
                                Object objL = channelSegment4.l(i2);
                                if (objL != null && objL != BufferedChannelKt.e) {
                                    if (objL != BufferedChannelKt.d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (channelSegment4.k(objL, i2, BufferedChannelKt.l)) {
                                    channelSegment4.i();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        channelSegment4 = (ChannelSegment) ((ConcurrentLinkedListNode) ConcurrentLinkedListNode.g.get(channelSegment4));
                        if (channelSegment4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                s(j3);
            }
        }
        loop5: for (ChannelSegment channelSegment5 = channelSegment3; channelSegment5 != null; channelSegment5 = (ChannelSegment) ((ConcurrentLinkedListNode) ConcurrentLinkedListNode.g.get(channelSegment5))) {
            for (int i3 = BufferedChannelKt.b - 1; -1 < i3; i3--) {
                if ((channelSegment5.h * ((long) BufferedChannelKt.b)) + ((long) i3) < j2) {
                    break loop5;
                }
                while (true) {
                    Object objL2 = channelSegment5.l(i3);
                    if (objL2 != null && objL2 != BufferedChannelKt.e) {
                        if (!(objL2 instanceof WaiterEB)) {
                            if (!(objL2 instanceof Waiter)) {
                                break;
                            }
                            if (channelSegment5.k(objL2, i3, BufferedChannelKt.l)) {
                                objA = InlineList.a(objA, objL2);
                                channelSegment5.m(i3, true);
                                break;
                            }
                        } else {
                            if (channelSegment5.k(objL2, i3, BufferedChannelKt.l)) {
                                objA = InlineList.a(objA, ((WaiterEB) objL2).a);
                                channelSegment5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (channelSegment5.k(objL2, i3, BufferedChannelKt.l)) {
                            channelSegment5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objA != null) {
            if (!(objA instanceof ArrayList)) {
                M((Waiter) objA, true);
                return channelSegment3;
            }
            ArrayList arrayList = (ArrayList) objA;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                M((Waiter) arrayList.get(size), true);
            }
        }
        return channelSegment3;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object q(ContinuationImpl continuationImpl) {
        return J(this, continuationImpl);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final void r(Function1 function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = q;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, function1)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            Symbol symbol = BufferedChannelKt.q;
            if (obj != symbol) {
                if (obj == BufferedChannelKt.r) {
                    j.m("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    j.B(obj, "Another handler is already registered: ");
                    return;
                }
            }
            Symbol symbol2 = BufferedChannelKt.r;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, symbol, symbol2)) {
                    function1.i(y());
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == symbol);
        }
    }

    public final void s(long j2) {
        UndeliveredElementException undeliveredElementExceptionB;
        ChannelSegment channelSegment = (ChannelSegment) n.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = j;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.f) + j3, k.get(this))) {
                return;
            }
            this = this;
            if (atomicLongFieldUpdater.compareAndSet(this, j3, 1 + j3)) {
                long j4 = BufferedChannelKt.b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (channelSegment.h != j5) {
                    ChannelSegment channelSegmentX = this.x(j5, channelSegment);
                    if (channelSegmentX != null) {
                        channelSegment = channelSegmentX;
                    }
                }
                ChannelSegment channelSegment2 = channelSegment;
                Object objQ = this.Q(channelSegment2, i2, j3, null);
                if (objQ != BufferedChannelKt.o) {
                    channelSegment2.a();
                    Function1 function1 = this.g;
                    if (function1 != null && (undeliveredElementExceptionB = OnUndeliveredElementKt.b(function1, objQ, null)) != null) {
                        throw undeliveredElementExceptionB;
                    }
                } else if (j3 < this.B()) {
                    channelSegment2.a();
                }
                channelSegment = channelSegment2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x007e A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x006b, please report this as an issue */
    @Override // kotlinx.coroutines.channels.SendChannel
    public Object t(Object obj) {
        int iD;
        Unit unit;
        Waiter waiter;
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean z = false;
        long j3 = 1152921504606846975L;
        boolean z2 = D(j2, false) ? false : !g(j2 & 1152921504606846975L);
        ChannelResult.Failed failed = ChannelResult.b;
        if (z2) {
            return failed;
        }
        Object obj2 = BufferedChannelKt.j;
        ChannelSegment channelSegment = (ChannelSegment) m.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = andIncrement & j3;
            boolean zD = D(andIncrement, z);
            int i2 = BufferedChannelKt.b;
            long j5 = i2;
            long j6 = j4 / j5;
            int i3 = (int) (j4 % j5);
            if (channelSegment.h == j6) {
                iD = d(this, channelSegment, i3, obj, j4, obj2, zD);
                unit = Unit.a;
                if (iD != 0) {
                    channelSegment.a();
                    return unit;
                }
                if (iD != 1) {
                    return unit;
                }
                if (iD != 2) {
                    if (zD) {
                        channelSegment.i();
                        return new ChannelResult.Closed(A());
                    }
                    waiter = obj2 instanceof Waiter ? (Waiter) obj2 : null;
                    if (waiter != null) {
                        waiter.c(channelSegment, i3 + i2);
                    }
                    channelSegment.i();
                    return failed;
                }
                if (iD != 3) {
                    j.m("unexpected");
                    return null;
                }
                if (iD != 4) {
                    if (j4 < j.get(this)) {
                        channelSegment.a();
                    }
                    return new ChannelResult.Closed(A());
                }
                if (iD == 5) {
                    channelSegment.a();
                }
                z = false;
            } else {
                ChannelSegment channelSegmentA = a(this, j6, channelSegment);
                if (channelSegmentA != null) {
                    channelSegment = channelSegmentA;
                    iD = d(this, channelSegment, i3, obj, j4, obj2, zD);
                    unit = Unit.a;
                    if (iD != 0) {
                        channelSegment.a();
                        return unit;
                    }
                    if (iD != 1) {
                        return unit;
                    }
                    if (iD != 2) {
                        if (zD) {
                            channelSegment.i();
                            return new ChannelResult.Closed(A());
                        }
                        if (obj2 instanceof Waiter) {
                        }
                        if (waiter != null) {
                            waiter.c(channelSegment, i3 + i2);
                        }
                        channelSegment.i();
                        return failed;
                    }
                    if (iD != 3) {
                        j.m("unexpected");
                        return null;
                    }
                    if (iD != 4) {
                        if (j4 < j.get(this)) {
                            channelSegment.a();
                        }
                        return new ChannelResult.Closed(A());
                    }
                    if (iD == 5) {
                        channelSegment.a();
                    }
                    z = false;
                } else {
                    if (zD) {
                        return new ChannelResult.Closed(A());
                    }
                    z = false;
                }
            }
            j3 = 1152921504606846975L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (i.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f + ',');
        sb.append("data=[");
        int i3 = 0;
        List listH = CollectionsKt.H(n.get(this), m.get(this), o.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (((ChannelSegment) obj) != BufferedChannelKt.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            y5.n();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((ChannelSegment) next).h;
            do {
                Object next2 = it.next();
                long j3 = ((ChannelSegment) next2).h;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        ChannelSegment channelSegment = (ChannelSegment) next;
        long j4 = j.get(this);
        long jB = B();
        loop2: while (true) {
            int i4 = BufferedChannelKt.b;
            for (int i5 = i3; i5 < i4; i5++) {
                long j5 = (channelSegment.h * ((long) BufferedChannelKt.b)) + ((long) i5);
                if (j5 >= jB && j5 >= j4) {
                    break loop2;
                }
                Object objL = channelSegment.l(i5);
                Object obj2 = channelSegment.k.get(i5 * 2);
                if (objL instanceof CancellableContinuation) {
                    string = (jB > j5 || j5 >= j4) ? (j4 > j5 || j5 >= jB) ? "cont" : "send" : "receive";
                } else if (objL instanceof SelectInstance) {
                    string = (jB > j5 || j5 >= j4) ? (j4 > j5 || j5 >= jB) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof ReceiveCatching) {
                    string = "receiveCatching";
                } else if (objL instanceof SendBroadcast) {
                    string = "sendBroadcast";
                } else if (objL instanceof WaiterEB) {
                    string = "EB(" + objL + ')';
                } else if (Intrinsics.a(objL, BufferedChannelKt.f) || Intrinsics.a(objL, BufferedChannelKt.g)) {
                    string = "resuming_sender";
                } else {
                    if (objL != null && !objL.equals(BufferedChannelKt.e) && !objL.equals(BufferedChannelKt.i) && !objL.equals(BufferedChannelKt.h) && !objL.equals(BufferedChannelKt.k) && !objL.equals(BufferedChannelKt.j) && !objL.equals(BufferedChannelKt.l)) {
                        string = objL.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            channelSegment = (ChannelSegment) channelSegment.b();
            if (channelSegment == null) {
                break;
            }
            i3 = 0;
        }
        if (StringsKt.C(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:85:0x014c  */
    /* JADX WARN: Code duplicated, block: B:87:0x014f A[RETURN] */
    @Override // kotlinx.coroutines.channels.SendChannel
    public Object u(Object obj, Continuation continuation) throws DispatchException {
        Unit unit;
        Object objQ;
        CoroutineSingletons coroutineSingletons;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        ChannelSegment channelSegment = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = i;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zD = D(andIncrement, false);
            int i2 = BufferedChannelKt.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = channelSegment.h;
            unit = Unit.a;
            if (j5 != j4) {
                ChannelSegment channelSegmentA = a(this, j4, channelSegment);
                if (channelSegmentA != null) {
                    channelSegment = channelSegmentA;
                } else if (zD) {
                    Object objI = I(obj, continuation);
                    if (objI == CoroutineSingletons.f) {
                        return objI;
                    }
                }
            }
            int iD = d(this, channelSegment, i3, obj, j2, null, zD);
            if (iD == 0) {
                channelSegment.a();
                return unit;
            }
            if (iD != 1) {
                if (iD == 2) {
                    if (!zD) {
                        break;
                    }
                    channelSegment.i();
                    Object objI2 = I(obj, continuation);
                    if (objI2 == CoroutineSingletons.f) {
                        return objI2;
                    }
                } else {
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = j;
                    if (iD == 3) {
                        CancellableContinuationImpl cancellableContinuationImplB = CancellableContinuationKt.b(IntrinsicsKt.b(continuation));
                        try {
                            int iD2 = d(this, channelSegment, i3, obj, j2, cancellableContinuationImplB, false);
                            if (iD2 != 0) {
                                if (iD2 != 1) {
                                    if (iD2 != 2) {
                                        if (iD2 != 4) {
                                            String str = "unexpected";
                                            if (iD2 != 5) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            channelSegment.a();
                                            ChannelSegment channelSegment2 = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
                                            while (true) {
                                                long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                                long j6 = andIncrement2 & 1152921504606846975L;
                                                boolean zD2 = D(andIncrement2, false);
                                                int i4 = BufferedChannelKt.b;
                                                str = str;
                                                long j7 = i4;
                                                atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                                long j8 = j6 / j7;
                                                int i5 = (int) (j6 % j7);
                                                if (channelSegment2.h != j8) {
                                                    ChannelSegment channelSegmentA2 = a(this, j8, channelSegment2);
                                                    if (channelSegmentA2 != null) {
                                                        channelSegment2 = channelSegmentA2;
                                                    } else if (zD2) {
                                                    }
                                                }
                                                int iD3 = d(this, channelSegment2, i5, obj, j6, cancellableContinuationImplB, zD2);
                                                if (iD3 == 0) {
                                                    channelSegment2.a();
                                                } else if (iD3 != 1) {
                                                    if (iD3 == 2) {
                                                        if (!zD2) {
                                                            cancellableContinuationImplB.c(channelSegment2, i5 + i4);
                                                            break;
                                                        }
                                                        channelSegment2.i();
                                                    } else {
                                                        if (iD3 == 3) {
                                                            throw new IllegalStateException(str);
                                                        }
                                                        if (iD3 != 4) {
                                                            if (iD3 == 5) {
                                                                channelSegment2.a();
                                                            }
                                                        } else if (j6 < atomicLongFieldUpdater2.get(this)) {
                                                            channelSegment2.a();
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (j2 < atomicLongFieldUpdater2.get(this)) {
                                            channelSegment.a();
                                        }
                                        b(this, obj, cancellableContinuationImplB);
                                        break;
                                    } else {
                                        cancellableContinuationImplB.c(channelSegment, i3 + i2);
                                    }
                                }
                                objQ = cancellableContinuationImplB.q();
                                coroutineSingletons = CoroutineSingletons.f;
                                if (objQ != coroutineSingletons) {
                                    objQ = unit;
                                }
                                if (objQ == coroutineSingletons) {
                                    return objQ;
                                }
                            } else {
                                channelSegment.a();
                            }
                            cancellableContinuationImplB.resumeWith(unit);
                            objQ = cancellableContinuationImplB.q();
                            coroutineSingletons = CoroutineSingletons.f;
                            if (objQ != coroutineSingletons) {
                                objQ = unit;
                            }
                            if (objQ == coroutineSingletons) {
                                return objQ;
                            }
                        } catch (Throwable th) {
                            cancellableContinuationImplB.A();
                            throw th;
                        }
                    } else if (iD == 4) {
                        if (j2 < atomicLongFieldUpdater2.get(this)) {
                            channelSegment.a();
                        }
                        Object objI3 = I(obj, continuation);
                        if (objI3 == CoroutineSingletons.f) {
                            return objI3;
                        }
                    } else if (iD == 5) {
                        channelSegment.a();
                    }
                }
            } else {
                break;
            }
        }
        return unit;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean v() {
        return D(i.get(this), false);
    }

    public final void w() {
        Object objA;
        if (G()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o;
        ChannelSegment channelSegment = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = k.getAndIncrement(this);
            long j2 = andIncrement / ((long) BufferedChannelKt.b);
            if (B() <= andIncrement) {
                if (channelSegment.h < j2 && channelSegment.b() != null) {
                    H(j2, channelSegment);
                }
                C(this);
                return;
            }
            if (channelSegment.h != j2) {
                BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.n;
                while (true) {
                    objA = ConcurrentLinkedListKt.a(channelSegment, j2, bufferedChannelKt$createSegmentFunction$1);
                    if (!SegmentOrClosed.b(objA)) {
                        Segment segmentA = SegmentOrClosed.a(objA);
                        while (true) {
                            Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                            if (segment.h >= segmentA.h) {
                                break;
                            }
                            if (!segmentA.j()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, segment, segmentA)) {
                                    if (!segment.f()) {
                                        break;
                                    }
                                    segment.e();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == segment);
                            if (segmentA.f()) {
                                segmentA.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                ChannelSegment channelSegment2 = null;
                if (SegmentOrClosed.b(objA)) {
                    v();
                    H(j2, channelSegment);
                    C(this);
                } else {
                    ChannelSegment channelSegment3 = (ChannelSegment) SegmentOrClosed.a(objA);
                    long j3 = channelSegment3.h;
                    if (j3 > j2) {
                        long j4 = j3 * ((long) BufferedChannelKt.b);
                        if (k.compareAndSet(this, 1 + andIncrement, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = l;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            C(this);
                        }
                    } else {
                        channelSegment2 = channelSegment3;
                    }
                }
                if (channelSegment2 == null) {
                    continue;
                } else {
                    channelSegment = channelSegment2;
                }
            }
            int i2 = (int) (andIncrement % ((long) BufferedChannelKt.b));
            Object objL = channelSegment.l(i2);
            boolean z = objL instanceof Waiter;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = j;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !channelSegment.k(objL, i2, BufferedChannelKt.g)) {
                while (true) {
                    Object objL2 = channelSegment.l(i2);
                    if (objL2 instanceof Waiter) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (channelSegment.k(objL2, i2, new WaiterEB((Waiter) objL2))) {
                                C(this);
                                return;
                            }
                        } else if (channelSegment.k(objL2, i2, BufferedChannelKt.g)) {
                            if (!P(objL2, channelSegment, i2)) {
                                channelSegment.o(i2, BufferedChannelKt.j);
                                channelSegment.i();
                                break;
                            } else {
                                channelSegment.o(i2, BufferedChannelKt.d);
                                C(this);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == BufferedChannelKt.j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (channelSegment.k(objL2, i2, BufferedChannelKt.e)) {
                                C(this);
                                return;
                            }
                        } else if (objL2 == BufferedChannelKt.d || objL2 == BufferedChannelKt.h || objL2 == BufferedChannelKt.i || objL2 == BufferedChannelKt.k || objL2 == BufferedChannelKt.l) {
                            C(this);
                            return;
                        } else if (objL2 != BufferedChannelKt.f) {
                            j.B(objL2, "Unexpected cell state: ");
                            return;
                        }
                    }
                }
                C(this);
            } else if (P(objL, channelSegment, i2)) {
                channelSegment.o(i2, BufferedChannelKt.d);
                C(this);
                return;
            } else {
                channelSegment.o(i2, BufferedChannelKt.j);
                channelSegment.i();
                C(this);
            }
        }
    }

    public final ChannelSegment x(long j2, ChannelSegment channelSegment) {
        Object objA;
        BufferedChannel<E> bufferedChannel;
        ChannelSegment channelSegment2 = BufferedChannelKt.a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.n;
        loop0: while (true) {
            objA = ConcurrentLinkedListKt.a(channelSegment, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!SegmentOrClosed.b(objA)) {
                Segment segmentA = SegmentOrClosed.a(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n;
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.h >= segmentA.h) {
                        break loop0;
                    }
                    if (!segmentA.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, segment, segmentA)) {
                            if (!segment.f()) {
                                break loop0;
                            }
                            segment.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == segment);
                    if (segmentA.f()) {
                        segmentA.e();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.b(objA)) {
            v();
            if (channelSegment.h * ((long) BufferedChannelKt.b) < B()) {
                channelSegment.a();
                return null;
            }
        } else {
            ChannelSegment channelSegment3 = (ChannelSegment) SegmentOrClosed.a(objA);
            long j3 = channelSegment3.h;
            if (!G() && j2 <= k.get(this) / ((long) BufferedChannelKt.b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = o;
                    Segment segment2 = (Segment) atomicReferenceFieldUpdater2.get(this);
                    if (segment2.h >= j3 || !channelSegment3.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, segment2, channelSegment3)) {
                            if (!segment2.f()) {
                                break loop3;
                            }
                            segment2.e();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == segment2);
                    if (channelSegment3.f()) {
                        channelSegment3.e();
                    }
                }
            }
            if (j3 <= j2) {
                return channelSegment3;
            }
            long j4 = j3 * ((long) BufferedChannelKt.b);
            while (true) {
                long j5 = j.get(this);
                if (j5 >= j4) {
                    bufferedChannel = this;
                    break;
                }
                bufferedChannel = this;
                if (j.compareAndSet(bufferedChannel, j5, j4)) {
                    break;
                }
                this = bufferedChannel;
            }
            if (j3 * ((long) BufferedChannelKt.b) < bufferedChannel.B()) {
                channelSegment3.a();
            }
        }
        return null;
    }

    public final Throwable y() {
        return (Throwable) p.get(this);
    }

    public final Throwable z() {
        Throwable thY = y();
        return thY == null ? new ClosedReceiveChannelException("Channel was closed") : thY;
    }
}
