package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CopyableThrowable;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lio/ktor/utils/io/ByteChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/BufferedByteWriteChannel;", "", "flushBufferSize", "I", "Slot", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ByteChannel implements ByteReadChannel, BufferedByteWriteChannel {
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(ByteChannel.class, Object.class, "suspensionSlot");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(ByteChannel.class, Object.class, "_closedCause");
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(ByteChannel.class, Object.class, "closeHandler");
    public final boolean b;
    private volatile int flushBufferSize;
    public final Buffer c = new Buffer();
    public final Object d = new Object();

    @NotNull
    volatile /* synthetic */ Object suspensionSlot = Slot.Empty.b;
    public final Buffer e = new Buffer();
    public final Buffer f = new Buffer();

    @NotNull
    volatile /* synthetic */ Object _closedCause = null;

    @NotNull
    private volatile /* synthetic */ Object closeHandler = null;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0003\b\t\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot;", "", "Companion", "Empty", "Closed", "Task", "Read", "Write", "Lio/ktor/utils/io/ByteChannel$Slot$Closed;", "Lio/ktor/utils/io/ByteChannel$Slot$Empty;", "Lio/ktor/utils/io/ByteChannel$Slot$Task;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public interface Slot {
        public static final Companion a = Companion.a;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Closed;", "Lio/ktor/utils/io/ByteChannel$Slot;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* data */ class Closed implements Slot {
            public final Throwable b;

            public Closed(Throwable th) {
                this.b = th;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Closed) && Intrinsics.a(this.b, ((Closed) obj).b);
            }

            public final int hashCode() {
                Throwable th = this.b;
                if (th == null) {
                    return 0;
                }
                return th.hashCode();
            }

            public final String toString() {
                return "Closed(cause=" + this.b + ')';
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Companion;", "", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
            public static final /* synthetic */ Companion a = new Companion();
            public static final Closed b = new Closed(null);
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Empty;", "Lio/ktor/utils/io/ByteChannel$Slot;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* data */ class Empty implements Slot {
            public static final Empty b = new Empty();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Empty);
            }

            public final int hashCode() {
                return -231472095;
            }

            public final String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Read;", "Lio/ktor/utils/io/ByteChannel$Slot$Task;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Read implements Task {
            public final CancellableContinuationImpl b;
            public final Throwable c;

            public Read(CancellableContinuationImpl cancellableContinuationImpl) {
                this.b = cancellableContinuationImpl;
                String property = System.getProperty("io.ktor.development");
                if (property == null || !Boolean.parseBoolean(property)) {
                    return;
                }
                int iHashCode = cancellableContinuationImpl.hashCode();
                CharsKt.b(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                Throwable th = new Throwable("ReadTask 0x".concat(string));
                kotlin.ExceptionsKt.b(th);
                this.c = th;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            /* JADX INFO: renamed from: c, reason: from getter */
            public final Throwable getC() {
                return this.c;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public final Continuation d() {
                return this.b;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Task;", "Lio/ktor/utils/io/ByteChannel$Slot;", "Lio/ktor/utils/io/ByteChannel$Slot$Read;", "Lio/ktor/utils/io/ByteChannel$Slot$Write;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public interface Task extends Slot {

            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            public static final class DefaultImpls {
            }

            default void a(Throwable th) {
                Object failure;
                Continuation continuationD = d();
                if (th != null) {
                    failure = new Result.Failure(th);
                } else {
                    Slot.a.getClass();
                    failure = Unit.a;
                }
                continuationD.resumeWith(failure);
            }

            default void b() {
                Continuation continuationD = d();
                Slot.a.getClass();
                continuationD.resumeWith(Unit.a);
            }

            /* JADX INFO: renamed from: c */
            Throwable getC();

            Continuation d();
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ByteChannel$Slot$Write;", "Lio/ktor/utils/io/ByteChannel$Slot$Task;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Write implements Task {
            public final CancellableContinuationImpl b;
            public final Throwable c;

            public Write(CancellableContinuationImpl cancellableContinuationImpl) {
                this.b = cancellableContinuationImpl;
                String property = System.getProperty("io.ktor.development");
                if (property == null || !Boolean.parseBoolean(property)) {
                    return;
                }
                int iHashCode = cancellableContinuationImpl.hashCode();
                CharsKt.b(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                Throwable th = new Throwable("WriteTask 0x".concat(string));
                kotlin.ExceptionsKt.b(th);
                this.c = th;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            /* JADX INFO: renamed from: c, reason: from getter */
            public final Throwable getC() {
                return this.c;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public final Continuation d() {
                return this.b;
            }
        }
    }

    public ByteChannel(boolean z) {
        this.b = z;
    }

    public final void a() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        m();
        do {
            atomicReferenceFieldUpdater = h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, CloseTokenKt.a)) {
                l(null);
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final void b(Throwable th) {
        Throwable thA;
        if (this._closedCause != null) {
            return;
        }
        CloseToken closeToken = new CloseToken(th);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        do {
            thA = null;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, closeToken)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        Throwable th2 = closeToken.a;
        if (th2 != 0) {
            if (th2 instanceof CopyableThrowable) {
                thA = ((CopyableThrowable) th2).a();
            } else {
                thA = th2 instanceof CancellationException ? kotlinx.coroutines.ExceptionsKt.a(((CancellationException) th2).getMessage(), closeToken.a) : new ClosedByteChannelException(th2);
            }
        }
        l(thA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final Throwable c() {
        Throwable th;
        CloseToken closeToken = (CloseToken) this._closedCause;
        if (closeToken == null || (th = closeToken.a) == 0) {
            return null;
        }
        if (th instanceof CopyableThrowable) {
            return ((CopyableThrowable) th).a();
        }
        return th instanceof CancellationException ? kotlinx.coroutines.ExceptionsKt.a(((CancellationException) th).getMessage(), closeToken.a) : new ClosedByteChannelException(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.ByteReadChannel
    /* JADX INFO: renamed from: d */
    public final Buffer getB() throws Throwable {
        Throwable thA;
        CloseToken closeToken = (CloseToken) this._closedCause;
        if (closeToken != null) {
            Throwable th = closeToken.a;
            if (th == 0) {
                thA = null;
            } else if (th instanceof CopyableThrowable) {
                thA = ((CopyableThrowable) th).a();
            } else {
                thA = th instanceof CancellationException ? kotlinx.coroutines.ExceptionsKt.a(((CancellationException) th).getMessage(), closeToken.a) : new ClosedReadChannelException(th);
            }
            if (thA != null) {
                throw thA;
            }
        }
        if (this.e.o()) {
            n();
        }
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[EDGE_INSN: B:41:0x00bf->B:57:0x00fa BREAK  A[LOOP:1: B:52:0x00e8->B:78:?]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:73:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:0: B:28:0x008d->B:75:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0100 -> B:60:0x0103). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x008d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.io.ByteReadChannel
    public final java.lang.Object e(int r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannel.e(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public final boolean f() {
        if (c() == null) {
            return i() && this.flushBufferSize == 0 && this.e.o();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object g(Continuation continuation) throws Throwable {
        ByteChannel$flush$1 byteChannel$flush$1;
        ByteChannel byteChannel;
        int i2;
        Slot slot;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Slot.Empty empty = Slot.Empty.b;
        Unit unit = Unit.a;
        if (continuation instanceof ByteChannel$flush$1) {
            byteChannel$flush$1 = (ByteChannel$flush$1) continuation;
            int i3 = byteChannel$flush$1.m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannel$flush$1.m = i3 - Integer.MIN_VALUE;
            } else {
                byteChannel$flush$1 = new ByteChannel$flush$1(this, continuation);
            }
        } else {
            byteChannel$flush$1 = new ByteChannel$flush$1(this, continuation);
        }
        Object obj = byteChannel$flush$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i4 = byteChannel$flush$1.m;
        if (i4 == 0) {
            ResultKt.b(obj);
            Throwable thC = c();
            if (thC != null) {
                throw thC;
            }
            m();
            if (this.flushBufferSize < 1048576) {
                return unit;
            }
            byteChannel = this;
            i2 = 0;
        } else {
            if (i4 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = byteChannel$flush$1.j;
            byteChannel = byteChannel$flush$1.i;
            ResultKt.b(obj);
        }
        while (this.flushBufferSize >= 1048576) {
            if (this._closedCause != null) {
                return unit;
            }
            byteChannel$flush$1.i = byteChannel;
            byteChannel$flush$1.j = i2;
            byteChannel$flush$1.m = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(byteChannel$flush$1));
            cancellableContinuationImpl.r();
            Slot.Write write = new Slot.Write(cancellableContinuationImpl);
            Slot slot2 = (Slot) byteChannel.suspensionSlot;
            boolean z = slot2 instanceof Slot.Closed;
            if (z) {
                if (slot2 instanceof Slot.Write) {
                    Slot.Task task = (Slot.Task) slot2;
                    task.a(new ConcurrentIOException("write", task.getC()));
                } else if (slot2 instanceof Slot.Task) {
                    ((Slot.Task) slot2).b();
                } else if (z) {
                    write.a(((Slot.Closed) slot2).b);
                } else if (!Intrinsics.a(slot2, empty)) {
                    y5.d();
                    return null;
                }
                if (this.flushBufferSize >= 1048576) {
                    slot = (Slot) byteChannel.suspensionSlot;
                    if (slot instanceof Slot.Write) {
                        atomicReferenceFieldUpdater = g;
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(byteChannel, slot, empty)) {
                                ((Slot.Task) slot).b();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(byteChannel) == slot);
                    }
                } else {
                    slot = (Slot) byteChannel.suspensionSlot;
                    if (slot instanceof Slot.Write) {
                        atomicReferenceFieldUpdater = g;
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(byteChannel, slot, empty)) {
                                ((Slot.Task) slot).b();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(byteChannel) == slot);
                    }
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = g;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(byteChannel, slot2, write)) {
                        if (slot2 instanceof Slot.Write) {
                            Slot.Task task2 = (Slot.Task) slot2;
                            task2.a(new ConcurrentIOException("write", task2.getC()));
                        } else if (slot2 instanceof Slot.Task) {
                            ((Slot.Task) slot2).b();
                        } else if (z) {
                            write.a(((Slot.Closed) slot2).b);
                        } else if (!Intrinsics.a(slot2, empty)) {
                            y5.d();
                            return null;
                        }
                        if (this.flushBufferSize >= 1048576 || this._closedCause != null) {
                            slot = (Slot) byteChannel.suspensionSlot;
                            if (slot instanceof Slot.Write) {
                                atomicReferenceFieldUpdater = g;
                                do {
                                    if (atomicReferenceFieldUpdater.compareAndSet(byteChannel, slot, empty)) {
                                        ((Slot.Task) slot).b();
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(byteChannel) == slot);
                            }
                        }
                    } else if (atomicReferenceFieldUpdater2.get(byteChannel) != slot2) {
                        write.b();
                    }
                }
            }
            Object objQ = cancellableContinuationImpl.q();
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f;
            if (objQ == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object h(Continuation continuation) {
        ByteChannel$flushAndClose$1 byteChannel$flushAndClose$1;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Unit unit;
        if (continuation instanceof ByteChannel$flushAndClose$1) {
            byteChannel$flushAndClose$1 = (ByteChannel$flushAndClose$1) continuation;
            int i2 = byteChannel$flushAndClose$1.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteChannel$flushAndClose$1.k = i2 - Integer.MIN_VALUE;
            } else {
                byteChannel$flushAndClose$1 = new ByteChannel$flushAndClose$1(this, continuation);
            }
        } else {
            byteChannel$flushAndClose$1 = new ByteChannel$flushAndClose$1(this, continuation);
        }
        Object obj = byteChannel$flushAndClose$1.i;
        Object obj2 = CoroutineSingletons.f;
        int i3 = byteChannel$flushAndClose$1.k;
        try {
            if (i3 == 0) {
                ResultKt.b(obj);
                byteChannel$flushAndClose$1.k = 1;
                if (g(byteChannel$flushAndClose$1) == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
        } catch (Throwable th) {
            new Result.Failure(th);
        }
        do {
            atomicReferenceFieldUpdater = h;
            boolean zCompareAndSet = atomicReferenceFieldUpdater.compareAndSet(this, null, CloseTokenKt.a);
            unit = Unit.a;
            if (zCompareAndSet) {
                l(null);
                return unit;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return unit;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final boolean i() {
        return this._closedCause != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Sink j() throws Throwable {
        Throwable thA;
        if (!i()) {
            return this.f;
        }
        CloseToken closeToken = (CloseToken) this._closedCause;
        if (closeToken != null) {
            Throwable th = closeToken.a;
            if (th == 0) {
                thA = null;
            } else if (th instanceof CopyableThrowable) {
                thA = ((CopyableThrowable) th).a();
            } else {
                thA = th instanceof CancellationException ? kotlinx.coroutines.ExceptionsKt.a(((CancellationException) th).getMessage(), closeToken.a) : new ClosedWriteChannelException(th);
            }
            if (thA != null) {
                throw thA;
            }
        }
        throw new ClosedWriteChannelException(null, null);
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    public final void l(Throwable th) {
        Slot.Closed closed;
        if (th != null) {
            closed = new Slot.Closed(th);
        } else {
            Slot.a.getClass();
            closed = Slot.Companion.b;
        }
        Slot slot = (Slot) g.getAndSet(this, closed);
        if (slot instanceof Slot.Task) {
            ((Slot.Task) slot).a(th);
        }
        Function1 function1 = (Function1) i.getAndSet(this, null);
        if (function1 != null) {
            function1.i(th);
        }
    }

    public final void m() {
        if (this.f.o()) {
            return;
        }
        synchronized (this.d) {
            Buffer buffer = this.f;
            int i2 = (int) buffer.h;
            this.c.J0(buffer);
            this.flushBufferSize += i2;
        }
        Slot slot = (Slot) this.suspensionSlot;
        if (slot instanceof Slot.Read) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Slot.Empty empty = Slot.Empty.b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, slot, empty)) {
                if (atomicReferenceFieldUpdater.get(this) != slot) {
                    return;
                }
            }
            ((Slot.Task) slot).b();
        }
    }

    public final void n() {
        synchronized (this.d) {
            this.c.g(this.e);
            this.flushBufferSize = 0;
        }
        Slot slot = (Slot) this.suspensionSlot;
        if (slot instanceof Slot.Write) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Slot.Empty empty = Slot.Empty.b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, slot, empty)) {
                if (atomicReferenceFieldUpdater.get(this) != slot) {
                    return;
                }
            }
            ((Slot.Task) slot).b();
        }
    }

    public final String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }
}
