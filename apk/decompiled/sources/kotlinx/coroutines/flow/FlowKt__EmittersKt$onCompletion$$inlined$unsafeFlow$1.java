package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 implements Flow<Object> {
    public final /* synthetic */ Flow f;
    public final /* synthetic */ Function3 g;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {113, 120, 127}, m = "collect", v = 1)
    public final class AnonymousClass1 extends ContinuationImpl {
        public /* synthetic */ Object i;
        public int j;
        public FlowCollector l;
        public Serializable m;
        public int n;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.i = obj;
            this.j |= Integer.MIN_VALUE;
            return FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.this.b(null, this);
        }
    }

    public FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(Flow flow, Function3 function3) {
        this.f = flow;
        this.g = function3;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public final Object b(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        int i;
        int i2;
        ThrowingCollector throwingCollector;
        SafeCollector safeCollector;
        SafeCollector safeCollector2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.j = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i4 = anonymousClass1.j;
        Function3 function3 = this.g;
        if (i4 == 0) {
            ResultKt.b(obj);
            i = 0;
            try {
                Flow flow = this.f;
                anonymousClass1.l = flowCollector;
                anonymousClass1.n = 0;
                anonymousClass1.j = 1;
                if (flow.b(flowCollector, anonymousClass1) != coroutineSingletons) {
                    i2 = 0;
                    safeCollector = new SafeCollector(flowCollector, anonymousClass1.getJ());
                    anonymousClass1.l = null;
                    anonymousClass1.m = safeCollector;
                    anonymousClass1.n = i2;
                    anonymousClass1.j = 3;
                    if (function3.g(safeCollector, null, anonymousClass1) != coroutineSingletons) {
                        safeCollector2 = safeCollector;
                        safeCollector2.h();
                        return Unit.a;
                    }
                }
            } catch (Throwable th) {
                th = th;
                throwingCollector = new ThrowingCollector(th);
                anonymousClass1.l = null;
                anonymousClass1.m = th;
                anonymousClass1.n = i;
                anonymousClass1.j = 2;
                if (FlowKt__EmittersKt.a(throwingCollector, function3, th, anonymousClass1) == coroutineSingletons) {
                    throw th;
                }
            }
            return coroutineSingletons;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                Throwable th2 = (Throwable) anonymousClass1.m;
                ResultKt.b(obj);
                throw th2;
            }
            if (i4 != 3) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            safeCollector2 = (SafeCollector) anonymousClass1.m;
            try {
                ResultKt.b(obj);
                safeCollector2.h();
                return Unit.a;
            } catch (Throwable th3) {
                th = th3;
                safeCollector2.h();
                throw th;
            }
        }
        i2 = anonymousClass1.n;
        flowCollector = anonymousClass1.l;
        try {
            ResultKt.b(obj);
            safeCollector = new SafeCollector(flowCollector, anonymousClass1.getJ());
            try {
                anonymousClass1.l = null;
                anonymousClass1.m = safeCollector;
                anonymousClass1.n = i2;
                anonymousClass1.j = 3;
                if (function3.g(safeCollector, null, anonymousClass1) != coroutineSingletons) {
                    safeCollector2 = safeCollector;
                    safeCollector2.h();
                    return Unit.a;
                }
            } catch (Throwable th4) {
                th = th4;
                safeCollector2 = safeCollector;
                safeCollector2.h();
                throw th;
            }
        } catch (Throwable th5) {
            i = i2;
            th = th5;
            throwingCollector = new ThrowingCollector(th);
            anonymousClass1.l = null;
            anonymousClass1.m = th;
            anonymousClass1.n = i;
            anonymousClass1.j = 2;
            if (FlowKt__EmittersKt.a(throwingCollector, function3, th, anonymousClass1) == coroutineSingletons) {
                throw th;
            }
        }
        return coroutineSingletons;
    }
}
