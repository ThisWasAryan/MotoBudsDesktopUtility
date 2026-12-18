package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import defpackage.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "Landroidx/compose/ui/unit/Density;", "PointerEventHandlerCoroutine", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SuspendingPointerInputModifierNodeImpl extends Modifier.Node implements SuspendingPointerInputModifierNode, PointerInputScope, Density {
    public Function2 s;
    public Job t;
    public PointerEvent x;
    public PointerEvent u = SuspendingPointerInputFilterKt.a;
    public final MutableVector v = new MutableVector(new PointerEventHandlerCoroutine[16]);
    public final MutableVector w = new MutableVector(new PointerEventHandlerCoroutine[16]);
    public long y = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine;", "R", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/coroutines/Continuation;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class PointerEventHandlerCoroutine<R> implements AwaitPointerEventScope, Density, Continuation<R> {
        public final CancellableContinuationImpl f;
        public final /* synthetic */ SuspendingPointerInputModifierNodeImpl g;
        public CancellableContinuationImpl h;
        public PointerEventPass i = PointerEventPass.g;

        public PointerEventHandlerCoroutine(CancellableContinuationImpl cancellableContinuationImpl) {
            this.f = cancellableContinuationImpl;
            this.g = SuspendingPointerInputModifierNodeImpl.this;
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* JADX INFO: renamed from: B0 */
        public final float getG() {
            return this.g.getG();
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final Object G(PointerEventPass pointerEventPass, Continuation continuation) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
            cancellableContinuationImpl.r();
            this.i = pointerEventPass;
            this.h = cancellableContinuationImpl;
            Object objQ = cancellableContinuationImpl.q();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            return objQ;
        }

        @Override // androidx.compose.ui.unit.Density
        public final float G0(float f) {
            return this.g.getF() * f;
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final PointerEvent J() {
            return SuspendingPointerInputModifierNodeImpl.this.u;
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final long S0() {
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = SuspendingPointerInputModifierNodeImpl.this;
            long jW = suspendingPointerInputModifierNodeImpl.w(DelegatableNodeKt.e(suspendingPointerInputModifierNodeImpl).A.c());
            long j = suspendingPointerInputModifierNodeImpl.y;
            return SizeKt.a(Math.max(0.0f, Size.d(jW) - ((int) (j >> 32))) / 2.0f, Math.max(0.0f, Size.b(jW) - ((int) (j & 4294967295L))) / 2.0f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final int U0(long j) {
            return this.g.U0(j);
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final long a() {
            return SuspendingPointerInputModifierNodeImpl.this.y;
        }

        @Override // androidx.compose.ui.unit.Density
        public final int b1(float f) {
            return this.g.b1(f);
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public final long d(float f) {
            return this.g.d(f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long f(long j) {
            return this.g.f(j);
        }

        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public final CoroutineContext getJ() {
            return EmptyCoroutineContext.f;
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: getDensity */
        public final float getF() {
            return this.g.getF();
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final ViewConfiguration getViewConfiguration() {
            return DelegatableNodeKt.e(SuspendingPointerInputModifierNodeImpl.this).A;
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public final float h(long j) {
            return this.g.h(j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long l(float f) {
            return this.g.l(f);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final Object l0(long j, Function2 function2, Continuation continuation) throws Throwable {
            SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1;
            if (continuation instanceof SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1) {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 = (SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1) continuation;
                int i = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.k;
                if ((i & Integer.MIN_VALUE) != 0) {
                    suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.k = i - Integer.MIN_VALUE;
                } else {
                    suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1(this, (BaseContinuationImpl) continuation);
                }
            } else {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1(this, (BaseContinuationImpl) continuation);
            }
            Object obj = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.i;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i2 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.k;
            try {
                if (i2 == 0) {
                    ResultKt.b(obj);
                    suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.k = 1;
                    Object objM0 = m0(j, function2, suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1);
                    return objM0 == coroutineSingletons ? coroutineSingletons : objM0;
                }
                if (i2 == 1) {
                    ResultKt.b(obj);
                    return obj;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            } catch (PointerEventTimeoutCancellationException unused) {
                return null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final Object m0(long j, Function2 function2, BaseContinuationImpl baseContinuationImpl) throws Throwable {
            SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1;
            Throwable th;
            Job job;
            CancellableContinuationImpl cancellableContinuationImpl;
            if (baseContinuationImpl instanceof SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1) {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 = (SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1) baseContinuationImpl;
                int i = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.l;
                if ((i & Integer.MIN_VALUE) != 0) {
                    suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.l = i - Integer.MIN_VALUE;
                } else {
                    suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1(this, baseContinuationImpl);
                }
            } else {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1(this, baseContinuationImpl);
            }
            Object objInvoke = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.j;
            Object obj = CoroutineSingletons.f;
            int i2 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.l;
            if (i2 != 0) {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                job = (Job) suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.i;
                try {
                    ResultKt.b(objInvoke);
                    job.i(CancelTimeoutCancellationException.f);
                    return objInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    job.i(CancelTimeoutCancellationException.f);
                    throw th;
                }
            }
            ResultKt.b(objInvoke);
            if (j <= 0 && (cancellableContinuationImpl = this.h) != null) {
                cancellableContinuationImpl.resumeWith(new Result.Failure(new PointerEventTimeoutCancellationException(j)));
            }
            Job jobC = BuildersKt.c(SuspendingPointerInputModifierNodeImpl.this.B1(), null, null, new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1(j, this, null), 3);
            try {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.i = jobC;
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.l = 1;
                objInvoke = function2.invoke(this, suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1);
                if (objInvoke == obj) {
                    return obj;
                }
                job = jobC;
                job.i(CancelTimeoutCancellationException.f);
                return objInvoke;
            } catch (Throwable th3) {
                th = th3;
                job = jobC;
                job.i(CancelTimeoutCancellationException.f);
                throw th;
            }
        }

        @Override // androidx.compose.ui.unit.Density
        public final float n(int i) {
            return this.g.n(i);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float o(float f) {
            return f / this.g.getF();
        }

        @Override // androidx.compose.ui.unit.Density
        public final float p1(long j) {
            return this.g.p1(j);
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = SuspendingPointerInputModifierNodeImpl.this;
            synchronized (suspendingPointerInputModifierNodeImpl.v) {
                suspendingPointerInputModifierNodeImpl.v.o(this);
            }
            this.f.resumeWith(obj);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long w(long j) {
            return this.g.w(j);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[PointerEventPass.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SuspendingPointerInputModifierNodeImpl(Function2 function2) {
        this.s = function2;
    }

    @Override // androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode
    public final void A1() {
        Job job = this.t;
        if (job != null) {
            job.i(new PointerInputResetException("Pointer input was reset"));
            this.t = null;
        }
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: B0 */
    public final float getG() {
        return DelegatableNodeKt.e(this).y.getG();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        A1();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    public final void N1(PointerEvent pointerEvent, PointerEventPass pointerEventPass) {
        MutableVector mutableVector;
        int i;
        Object[] objArr;
        int i2;
        PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
        CancellableContinuationImpl cancellableContinuationImpl;
        CancellableContinuationImpl cancellableContinuationImpl2;
        synchronized (this.v) {
            MutableVector mutableVector2 = this.w;
            mutableVector2.d(mutableVector2.h, this.v);
        }
        try {
            int iOrdinal = pointerEventPass.ordinal();
            if (iOrdinal == 0) {
                mutableVector = this.w;
                i = mutableVector.h;
                if (i > 0) {
                    objArr = mutableVector.f;
                    i2 = 0;
                    do {
                        pointerEventHandlerCoroutine = (PointerEventHandlerCoroutine) objArr[i2];
                        if (pointerEventPass == pointerEventHandlerCoroutine.i && (cancellableContinuationImpl = pointerEventHandlerCoroutine.h) != null) {
                            pointerEventHandlerCoroutine.h = null;
                            cancellableContinuationImpl.resumeWith(pointerEvent);
                        }
                        i2++;
                    } while (i2 < i);
                }
            } else if (iOrdinal == 1) {
                MutableVector mutableVector3 = this.w;
                int i3 = mutableVector3.h;
                if (i3 > 0) {
                    int i4 = i3 - 1;
                    Object[] objArr2 = mutableVector3.f;
                    do {
                        PointerEventHandlerCoroutine pointerEventHandlerCoroutine2 = (PointerEventHandlerCoroutine) objArr2[i4];
                        if (pointerEventPass == pointerEventHandlerCoroutine2.i && (cancellableContinuationImpl2 = pointerEventHandlerCoroutine2.h) != null) {
                            pointerEventHandlerCoroutine2.h = null;
                            cancellableContinuationImpl2.resumeWith(pointerEvent);
                        }
                        i4--;
                    } while (i4 >= 0);
                }
            } else if (iOrdinal == 2) {
                mutableVector = this.w;
                i = mutableVector.h;
                if (i > 0) {
                    objArr = mutableVector.f;
                    i2 = 0;
                    do {
                        pointerEventHandlerCoroutine = (PointerEventHandlerCoroutine) objArr[i2];
                        if (pointerEventPass == pointerEventHandlerCoroutine.i) {
                            pointerEventHandlerCoroutine.h = null;
                            cancellableContinuationImpl.resumeWith(pointerEvent);
                        }
                        i2++;
                    } while (i2 < i);
                }
            }
        } finally {
            this.w.h();
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getY() {
        return this.y;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    public final Object f0(Function2 function2, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        final PointerEventHandlerCoroutine pointerEventHandlerCoroutine = new PointerEventHandlerCoroutine(cancellableContinuationImpl);
        synchronized (this.v) {
            this.v.c(pointerEventHandlerCoroutine);
            new SafeContinuation(IntrinsicsKt.b(IntrinsicsKt.a(pointerEventHandlerCoroutine, pointerEventHandlerCoroutine, function2)), CoroutineSingletons.f).resumeWith(Unit.a);
        }
        cancellableContinuationImpl.t(new Function1<Throwable, Unit>() { // from class: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$awaitPointerEventScope$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) throws DispatchException {
                Throwable th = (Throwable) obj;
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
                CancellableContinuationImpl cancellableContinuationImpl2 = pointerEventHandlerCoroutine2.h;
                if (cancellableContinuationImpl2 != null) {
                    cancellableContinuationImpl2.b(th);
                }
                pointerEventHandlerCoroutine2.h = null;
                return Unit.a;
            }
        });
        return cancellableContinuationImpl.q();
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: getDensity */
    public final float getF() {
        return DelegatableNodeKt.e(this).y.getF();
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    public final ViewConfiguration getViewConfiguration() {
        return DelegatableNodeKt.e(this).A;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void k0(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        this.y = j;
        if (pointerEventPass == PointerEventPass.f) {
            this.u = pointerEvent;
        }
        if (this.t == null) {
            this.t = BuildersKt.c(B1(), null, CoroutineStart.i, new SuspendingPointerInputModifierNodeImpl$onPointerEvent$1(this, null), 1);
        }
        N1(pointerEvent, pointerEventPass);
        List list = pointerEvent.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!PointerEventKt.c((PointerInputChange) list.get(i))) {
                this.x = pointerEvent;
            }
        }
        pointerEvent = null;
        this.x = pointerEvent;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void n0() {
        PointerEvent pointerEvent = this.x;
        if (pointerEvent == null) {
            return;
        }
        List list = pointerEvent.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((PointerInputChange) list.get(i)).d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    PointerInputChange pointerInputChange = (PointerInputChange) list.get(i2);
                    long j = pointerInputChange.a;
                    long j2 = pointerInputChange.c;
                    long j3 = pointerInputChange.b;
                    float f = pointerInputChange.e;
                    boolean z = pointerInputChange.d;
                    arrayList.add(new PointerInputChange(j, j3, j2, false, f, j3, j2, z, z, 1, Offset.b));
                }
                PointerEvent pointerEvent2 = new PointerEvent(arrayList, null);
                this.u = pointerEvent2;
                N1(pointerEvent2, PointerEventPass.f);
                N1(pointerEvent2, PointerEventPass.g);
                N1(pointerEvent2, PointerEventPass.h);
                this.x = null;
                return;
            }
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void n1() {
        A1();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void y0() {
        A1();
    }
}
