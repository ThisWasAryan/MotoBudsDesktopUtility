package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1 implements Flow<Object> {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {113, 121}, m = "collect", v = 1)
    public final class AnonymousClass1 extends ContinuationImpl {
        public /* synthetic */ Object i;
        public int j;
        public FlowCollector l;
        public Ref.BooleanRef m;
        public SafeCollector n;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.i = obj;
            this.j |= Integer.MIN_VALUE;
            FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1.this.b(null, this);
            return Unit.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public final Object b(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        SafeCollector safeCollector;
        Throwable th;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.j = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = anonymousClass1.j;
        if (i2 == 0) {
            ResultKt.b(obj);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.f = true;
            anonymousClass1.l = flowCollector;
            anonymousClass1.m = booleanRef;
            anonymousClass1.j = 1;
            throw null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            safeCollector = anonymousClass1.n;
            try {
                ResultKt.b(obj);
                safeCollector.h();
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                safeCollector.h();
                throw th;
            }
        }
        Ref.BooleanRef booleanRef2 = anonymousClass1.m;
        FlowCollector flowCollector2 = anonymousClass1.l;
        ResultKt.b(obj);
        if (booleanRef2.f) {
            SafeCollector safeCollector2 = new SafeCollector(flowCollector2, anonymousClass1.getJ());
            try {
                anonymousClass1.l = null;
                anonymousClass1.m = null;
                anonymousClass1.n = safeCollector2;
                anonymousClass1.j = 2;
                throw null;
            } catch (Throwable th3) {
                safeCollector = safeCollector2;
                th = th3;
                safeCollector.h();
                throw th;
            }
        }
        return Unit.a;
    }
}
