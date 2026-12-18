package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 implements Flow<Object> {
    public final /* synthetic */ Iterable f;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3", f = "Builders.kt", l = {114}, m = "collect", v = 1)
    public final class AnonymousClass1 extends ContinuationImpl {
        public /* synthetic */ Object i;
        public int j;
        public FlowCollector l;
        public Iterator m;
        public int n;
        public int o;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.i = obj;
            this.j |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3.this.b(null, this);
        }
    }

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3(ArrayList arrayList) {
        this.f = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public final Object b(FlowCollector flowCollector, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        int i;
        Iterator it;
        int i2;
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
        if (i4 == 0) {
            ResultKt.b(obj);
            i = 0;
            it = this.f.iterator();
            i2 = 0;
        } else {
            if (i4 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = anonymousClass1.o;
            int i5 = anonymousClass1.n;
            it = anonymousClass1.m;
            FlowCollector flowCollector2 = anonymousClass1.l;
            ResultKt.b(obj);
            i = i5;
            flowCollector = flowCollector2;
        }
        while (it.hasNext()) {
            Object next = it.next();
            anonymousClass1.l = flowCollector;
            anonymousClass1.m = it;
            anonymousClass1.n = i;
            anonymousClass1.o = i2;
            anonymousClass1.j = 1;
            if (flowCollector.emit(next, anonymousClass1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.a;
    }
}
