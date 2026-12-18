package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowKt;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u0001\u0007¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/flow/SharedFlowImpl;", "T", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlowSlot;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/CancellableFlow;", "Lkotlinx/coroutines/flow/internal/FusibleFlow;", "Emitter", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class SharedFlowImpl<T> extends AbstractSharedFlow<SharedFlowSlot> implements MutableSharedFlow<T>, CancellableFlow<T>, FusibleFlow<T> {
    public final int j;
    public final int k;
    public final BufferOverflow l;
    public Object[] m;
    public long n;
    public long o;
    public int p;
    public int q;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/flow/SharedFlowImpl$Emitter;", "Lkotlinx/coroutines/DisposableHandle;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Emitter implements DisposableHandle {
        public final SharedFlowImpl f;
        public final long g;
        public final Object h;
        public final CancellableContinuationImpl i;

        public Emitter(SharedFlowImpl sharedFlowImpl, long j, Object obj, CancellableContinuationImpl cancellableContinuationImpl) {
            this.f = sharedFlowImpl;
            this.g = j;
            this.h = obj;
            this.i = cancellableContinuationImpl;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void b() {
            SharedFlowImpl sharedFlowImpl = this.f;
            synchronized (sharedFlowImpl) {
                if (this.g >= sharedFlowImpl.r()) {
                    Object[] objArr = sharedFlowImpl.m;
                    objArr.getClass();
                    long j = this.g;
                    if (objArr[((int) j) & (objArr.length - 1)] == this) {
                        SharedFlowKt.c(objArr, j, SharedFlowKt.a);
                        sharedFlowImpl.m();
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BufferOverflow bufferOverflow = BufferOverflow.f;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                BufferOverflow bufferOverflow2 = BufferOverflow.f;
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SharedFlowImpl(int i, int i2, BufferOverflow bufferOverflow) {
        this.j = i;
        this.k = i2;
        this.l = bufferOverflow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static void n(SharedFlowImpl sharedFlowImpl, FlowCollector flowCollector, Continuation continuation) {
        SharedFlowImpl$collect$1 sharedFlowImpl$collect$1;
        SharedFlowImpl sharedFlowImpl2;
        Throwable th;
        SharedFlowSlot sharedFlowSlot;
        FlowCollector flowCollector2;
        Job job;
        if (continuation instanceof SharedFlowImpl$collect$1) {
            sharedFlowImpl$collect$1 = (SharedFlowImpl$collect$1) continuation;
            int i = sharedFlowImpl$collect$1.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                sharedFlowImpl$collect$1.o = i - Integer.MIN_VALUE;
            } else {
                sharedFlowImpl$collect$1 = new SharedFlowImpl$collect$1(sharedFlowImpl, continuation);
            }
        } else {
            sharedFlowImpl$collect$1 = new SharedFlowImpl$collect$1(sharedFlowImpl, continuation);
        }
        Object obj = sharedFlowImpl$collect$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = sharedFlowImpl$collect$1.o;
        if (i2 != 0) {
            if (i2 == 1) {
                sharedFlowSlot = sharedFlowImpl$collect$1.k;
                FlowCollector flowCollector3 = sharedFlowImpl$collect$1.j;
                SharedFlowImpl sharedFlowImpl3 = sharedFlowImpl$collect$1.i;
                try {
                    ResultKt.b(obj);
                    flowCollector2 = flowCollector3;
                    sharedFlowImpl = sharedFlowImpl3;
                    try {
                        job = (Job) sharedFlowImpl$collect$1.getH().F(Job.Key.f);
                    } catch (Throwable th2) {
                        sharedFlowImpl2 = sharedFlowImpl;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sharedFlowImpl2 = sharedFlowImpl3;
                }
            } else {
                if (i2 != 2 && i2 != 3) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return;
                }
                Job job2 = sharedFlowImpl$collect$1.l;
                sharedFlowSlot = sharedFlowImpl$collect$1.k;
                FlowCollector flowCollector4 = sharedFlowImpl$collect$1.j;
                sharedFlowImpl2 = sharedFlowImpl$collect$1.i;
                try {
                    ResultKt.b(obj);
                    flowCollector2 = flowCollector4;
                    job = job2;
                    sharedFlowImpl = sharedFlowImpl2;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            sharedFlowImpl2.j(sharedFlowSlot);
            throw th;
        }
        ResultKt.b(obj);
        SharedFlowSlot sharedFlowSlot2 = (SharedFlowSlot) sharedFlowImpl.g();
        try {
            if (flowCollector instanceof SubscribedFlowCollector) {
                sharedFlowImpl$collect$1.i = sharedFlowImpl;
                sharedFlowImpl$collect$1.j = flowCollector;
                sharedFlowImpl$collect$1.k = sharedFlowSlot2;
                sharedFlowImpl$collect$1.o = 1;
                throw null;
            }
            flowCollector2 = flowCollector;
            sharedFlowSlot = sharedFlowSlot2;
            job = (Job) sharedFlowImpl$collect$1.getH().F(Job.Key.f);
        } catch (Throwable th5) {
            sharedFlowImpl2 = sharedFlowImpl;
            th = th5;
            sharedFlowSlot = sharedFlowSlot2;
        }
        while (true) {
            Object objW = sharedFlowImpl.w(sharedFlowSlot);
            if (objW == SharedFlowKt.a) {
                sharedFlowImpl$collect$1.i = sharedFlowImpl;
                sharedFlowImpl$collect$1.j = flowCollector2;
                sharedFlowImpl$collect$1.k = sharedFlowSlot;
                sharedFlowImpl$collect$1.l = job;
                sharedFlowImpl$collect$1.o = 2;
                if (sharedFlowImpl.l(sharedFlowSlot, sharedFlowImpl$collect$1) == coroutineSingletons) {
                    return;
                }
            } else {
                if (job != null && !job.a()) {
                    throw job.R();
                }
                sharedFlowImpl$collect$1.i = sharedFlowImpl;
                sharedFlowImpl$collect$1.j = flowCollector2;
                sharedFlowImpl$collect$1.k = sharedFlowSlot;
                sharedFlowImpl$collect$1.l = job;
                sharedFlowImpl$collect$1.o = 3;
                if (flowCollector2.emit(objW, sharedFlowImpl$collect$1) == coroutineSingletons) {
                    return;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.flow.SharedFlow
    public final List a() {
        synchronized (this) {
            int iR = (int) ((r() + ((long) this.p)) - this.n);
            if (iR == 0) {
                return EmptyList.f;
            }
            ArrayList arrayList = new ArrayList(iR);
            Object[] objArr = this.m;
            objArr.getClass();
            for (int i = 0; i < iR; i++) {
                arrayList.add(objArr[((int) (this.n + ((long) i))) & (objArr.length - 1)]);
            }
            return arrayList;
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object b(FlowCollector flowCollector, Continuation continuation) {
        n(this, flowCollector, continuation);
        return CoroutineSingletons.f;
    }

    @Override // kotlinx.coroutines.flow.internal.FusibleFlow
    public final Flow e(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return SharedFlowKt.d(this, coroutineContext, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow, kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        SharedFlowImpl<T> sharedFlowImpl;
        Throwable th;
        Continuation[] continuationArrQ;
        Emitter emitter;
        if (f(obj)) {
            return Unit.a;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        Continuation[] continuationArrQ2 = AbstractSharedFlowKt.a;
        synchronized (this) {
            try {
                if (u(obj)) {
                    try {
                        cancellableContinuationImpl.resumeWith(Unit.a);
                        continuationArrQ = q(continuationArrQ2);
                        emitter = null;
                        sharedFlowImpl = this;
                    } catch (Throwable th2) {
                        th = th2;
                        sharedFlowImpl = this;
                        throw th;
                    }
                } else {
                    try {
                        sharedFlowImpl = this;
                        try {
                            Emitter emitter2 = new Emitter(sharedFlowImpl, r() + ((long) (this.p + this.q)), obj, cancellableContinuationImpl);
                            sharedFlowImpl.p(emitter2);
                            sharedFlowImpl.q++;
                            if (sharedFlowImpl.k == 0) {
                                continuationArrQ2 = sharedFlowImpl.q(continuationArrQ2);
                            }
                            continuationArrQ = continuationArrQ2;
                            emitter = emitter2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        sharedFlowImpl = this;
                        th = th4;
                        throw th;
                    }
                }
                if (emitter != null) {
                    CancellableContinuationKt.a(cancellableContinuationImpl, emitter);
                }
                for (Continuation continuation2 : continuationArrQ) {
                    if (continuation2 != null) {
                        continuation2.resumeWith(Unit.a);
                    }
                }
                Object objQ = cancellableContinuationImpl.q();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                if (objQ != coroutineSingletons) {
                    objQ = Unit.a;
                }
                return objQ == coroutineSingletons ? objQ : Unit.a;
            } catch (Throwable th5) {
                th = th5;
                sharedFlowImpl = this;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow
    public final boolean f(Object obj) {
        int i;
        boolean z;
        Continuation[] continuationArrQ = AbstractSharedFlowKt.a;
        synchronized (this) {
            if (u(obj)) {
                continuationArrQ = q(continuationArrQ);
                z = true;
            } else {
                z = false;
            }
        }
        for (Continuation continuation : continuationArrQ) {
            if (continuation != null) {
                continuation.resumeWith(Unit.a);
            }
        }
        return z;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    public final AbstractSharedFlowSlot h() {
        SharedFlowSlot sharedFlowSlot = new SharedFlowSlot();
        sharedFlowSlot.a = -1L;
        return sharedFlowSlot;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    public final AbstractSharedFlowSlot[] i() {
        return new SharedFlowSlot[2];
    }

    public final Object l(SharedFlowSlot sharedFlowSlot, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        synchronized (this) {
            try {
                if (v(sharedFlowSlot) < 0) {
                    sharedFlowSlot.b = cancellableContinuationImpl;
                } else {
                    cancellableContinuationImpl.resumeWith(Unit.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objQ = cancellableContinuationImpl.q();
        return objQ == CoroutineSingletons.f ? objQ : Unit.a;
    }

    public final void m() {
        if (this.k != 0 || this.q > 1) {
            Object[] objArr = this.m;
            objArr.getClass();
            while (this.q > 0) {
                long jR = r();
                int i = this.p;
                int i2 = this.q;
                if (objArr[((int) ((jR + ((long) (i + i2))) - 1)) & (objArr.length - 1)] != SharedFlowKt.a) {
                    return;
                }
                this.q = i2 - 1;
                SharedFlowKt.c(objArr, r() + ((long) (this.p + this.q)), null);
            }
        }
    }

    public final void o() {
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        Object[] objArr = this.m;
        objArr.getClass();
        SharedFlowKt.c(objArr, r(), null);
        this.p--;
        long jR = r() + 1;
        if (this.n < jR) {
            this.n = jR;
        }
        if (this.o < jR) {
            if (this.g != 0 && (abstractSharedFlowSlotArr = this.f) != null) {
                for (AbstractSharedFlowSlot abstractSharedFlowSlot : abstractSharedFlowSlotArr) {
                    if (abstractSharedFlowSlot != null) {
                        SharedFlowSlot sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot;
                        long j = sharedFlowSlot.a;
                        if (0 <= j && j < jR) {
                            sharedFlowSlot.a = jR;
                        }
                    }
                }
            }
            this.o = jR;
        }
    }

    public final void p(Object obj) {
        int i = this.p + this.q;
        Object[] objArrS = this.m;
        if (objArrS == null) {
            objArrS = s(0, 2, null);
        } else if (i >= objArrS.length) {
            objArrS = s(i, objArrS.length * 2, objArrS);
        }
        SharedFlowKt.c(objArrS, r() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Continuation[] q(Continuation[] continuationArr) {
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        SharedFlowSlot sharedFlowSlot;
        CancellableContinuationImpl cancellableContinuationImpl;
        int length = continuationArr.length;
        if (this.g != 0 && (abstractSharedFlowSlotArr = this.f) != null) {
            int length2 = abstractSharedFlowSlotArr.length;
            int i = 0;
            continuationArr = continuationArr;
            while (i < length2) {
                AbstractSharedFlowSlot abstractSharedFlowSlot = abstractSharedFlowSlotArr[i];
                if (abstractSharedFlowSlot != null && (cancellableContinuationImpl = (sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot).b) != null && v(sharedFlowSlot) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        continuationArr = Arrays.copyOf((Object[]) continuationArr, Math.max(2, continuationArr.length * 2));
                    }
                    ((Continuation[]) continuationArr)[length] = cancellableContinuationImpl;
                    sharedFlowSlot.b = null;
                    length++;
                }
                i++;
                continuationArr = continuationArr;
            }
        }
        return (Continuation[]) continuationArr;
    }

    public final long r() {
        return Math.min(this.o, this.n);
    }

    public final Object[] s(int i, int i2, Object[] objArr) {
        if (i2 <= 0) {
            j.m("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.m = objArr2;
        if (objArr != null) {
            long jR = r();
            for (int i3 = 0; i3 < i; i3++) {
                long j = ((long) i3) + jR;
                SharedFlowKt.c(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    public final void t() throws Throwable {
        SharedFlowImpl<T> sharedFlowImpl;
        synchronized (this) {
            try {
                sharedFlowImpl = this;
                try {
                    sharedFlowImpl.x(r() + ((long) this.p), this.o, r() + ((long) this.p), r() + ((long) this.p) + ((long) this.q));
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                sharedFlowImpl = this;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    public final boolean u(Object obj) {
        int i;
        long jR;
        long j;
        int i2 = this.g;
        int i3 = this.j;
        if (i2 != 0) {
            int i4 = this.p;
            int i5 = this.k;
            if (i4 < i5 || this.o > this.n) {
                p(obj);
                i = this.p + 1;
                this.p = i;
                if (i > i5) {
                    o();
                }
                jR = r() + ((long) this.p);
                j = this.n;
                if (((int) (jR - j)) > i3) {
                    x(1 + j, this.o, r() + ((long) this.p), r() + ((long) this.p) + ((long) this.q));
                }
            } else {
                int iOrdinal = this.l.ordinal();
                if (iOrdinal == 0) {
                    return false;
                }
                if (iOrdinal == 1) {
                    p(obj);
                    i = this.p + 1;
                    this.p = i;
                    if (i > i5) {
                        o();
                    }
                    jR = r() + ((long) this.p);
                    j = this.n;
                    if (((int) (jR - j)) > i3) {
                        x(1 + j, this.o, r() + ((long) this.p), r() + ((long) this.p) + ((long) this.q));
                    }
                } else if (iOrdinal != 2) {
                    y5.d();
                    return false;
                }
            }
        } else if (i3 != 0) {
            p(obj);
            int i6 = this.p + 1;
            this.p = i6;
            if (i6 > i3) {
                o();
            }
            this.o = r() + ((long) this.p);
            return true;
        }
        return true;
    }

    public final long v(SharedFlowSlot sharedFlowSlot) {
        long j = sharedFlowSlot.a;
        if (j >= r() + ((long) this.p) && (this.k > 0 || j > r() || this.q == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object w(SharedFlowSlot sharedFlowSlot) {
        Object obj;
        Continuation[] continuationArrY = AbstractSharedFlowKt.a;
        synchronized (this) {
            try {
                long jV = v(sharedFlowSlot);
                if (jV < 0) {
                    obj = SharedFlowKt.a;
                } else {
                    long j = sharedFlowSlot.a;
                    Object[] objArr = this.m;
                    objArr.getClass();
                    Object obj2 = objArr[((int) jV) & (objArr.length - 1)];
                    if (obj2 instanceof Emitter) {
                        obj2 = ((Emitter) obj2).h;
                    }
                    sharedFlowSlot.a = jV + 1;
                    Object obj3 = obj2;
                    continuationArrY = y(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrY) {
            if (continuation != null) {
                continuation.resumeWith(Unit.a);
            }
        }
        return obj;
    }

    public final void x(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jR = r(); jR < jMin; jR++) {
            Object[] objArr = this.m;
            objArr.getClass();
            SharedFlowKt.c(objArr, jR, null);
        }
        this.n = j;
        this.o = j2;
        this.p = (int) (j3 - jMin);
        this.q = (int) (j4 - j3);
    }

    public final Continuation[] y(long j) {
        int i;
        long j2;
        long j3;
        Continuation[] continuationArr;
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        long j4 = this.o;
        Continuation[] continuationArr2 = AbstractSharedFlowKt.a;
        if (j <= j4) {
            long jR = r();
            long j5 = ((long) this.p) + jR;
            int i2 = this.k;
            if (i2 == 0 && this.q > 0) {
                j5++;
            }
            int i3 = 0;
            if (this.g != 0 && (abstractSharedFlowSlotArr = this.f) != null) {
                for (AbstractSharedFlowSlot abstractSharedFlowSlot : abstractSharedFlowSlotArr) {
                    if (abstractSharedFlowSlot != null) {
                        long j6 = ((SharedFlowSlot) abstractSharedFlowSlot).a;
                        if (0 <= j6 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.o) {
                long jR2 = r() + ((long) this.p);
                int i4 = this.g;
                int iMin = this.q;
                if (i4 > 0) {
                    iMin = Math.min(iMin, i2 - ((int) (jR2 - j5)));
                }
                long j7 = ((long) this.q) + jR2;
                Symbol symbol = SharedFlowKt.a;
                if (iMin > 0) {
                    Continuation[] continuationArr3 = new Continuation[iMin];
                    j3 = 1;
                    Object[] objArr = this.m;
                    objArr.getClass();
                    int i5 = i2;
                    long j8 = jR2;
                    while (true) {
                        if (jR2 >= j7) {
                            j2 = j5;
                            i = i5;
                            break;
                        }
                        j2 = j5;
                        Object obj = objArr[((int) jR2) & (objArr.length - 1)];
                        if (obj != symbol) {
                            obj.getClass();
                            Emitter emitter = (Emitter) obj;
                            int i6 = i3 + 1;
                            i = i5;
                            continuationArr3[i3] = emitter.i;
                            SharedFlowKt.c(objArr, jR2, symbol);
                            SharedFlowKt.c(objArr, j8, emitter.h);
                            j8++;
                            if (i6 >= iMin) {
                                break;
                            }
                            i3 = i6;
                        } else {
                            i = i5;
                        }
                        jR2++;
                        j5 = j2;
                        i5 = i;
                    }
                    jR2 = j8;
                    continuationArr = continuationArr3;
                } else {
                    i = i2;
                    j2 = j5;
                    j3 = 1;
                    continuationArr = continuationArr2;
                }
                long jMax = Math.max(this.n, Math.max(jR, jR2 - ((long) this.j)));
                if (i == 0 && jMax < j7) {
                    Object[] objArr2 = this.m;
                    objArr2.getClass();
                    if (Intrinsics.a(objArr2[((int) jMax) & (objArr2.length - 1)], symbol)) {
                        jR2 += j3;
                        jMax += j3;
                    }
                }
                long j9 = jR2;
                x(jMax, this.g == 0 ? j9 : j2, j9, j7);
                m();
                return continuationArr.length == 0 ? continuationArr : q(continuationArr);
            }
        }
        return continuationArr2;
    }
}
