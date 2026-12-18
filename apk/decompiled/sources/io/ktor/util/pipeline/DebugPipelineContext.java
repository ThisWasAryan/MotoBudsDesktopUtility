package io.ktor.util.pipeline;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.KtorDsl;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@KtorDsl
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/util/pipeline/DebugPipelineContext;", "", "TSubject", "TContext", "Lio/ktor/util/pipeline/PipelineContext;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DebugPipelineContext<TSubject, TContext> extends PipelineContext<TSubject, TContext> {
    public final List g;
    public final CoroutineContext h;
    public Object i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugPipelineContext(Object obj, List list, Object obj2, CoroutineContext coroutineContext) {
        super(obj);
        obj.getClass();
        list.getClass();
        obj2.getClass();
        this.g = list;
        this.h = coroutineContext;
        this.i = obj2;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object a(Object obj, ContinuationImpl continuationImpl) {
        this.j = 0;
        obj.getClass();
        this.i = obj;
        return e(continuationImpl);
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final void b() {
        this.j = -1;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getI() {
        return this.i;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object e(Continuation continuation) {
        int i = this.j;
        if (i < 0) {
            return this.i;
        }
        if (i < this.g.size()) {
            return h(continuation);
        }
        this.j = -1;
        return this.i;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object f(Object obj, Continuation continuation) {
        obj.getClass();
        this.i = obj;
        return e(continuation);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getH() {
        return this.h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Continuation continuation) {
        DebugPipelineContext$proceedLoop$1 debugPipelineContext$proceedLoop$1;
        Function3 function3;
        Object obj;
        if (continuation instanceof DebugPipelineContext$proceedLoop$1) {
            debugPipelineContext$proceedLoop$1 = (DebugPipelineContext$proceedLoop$1) continuation;
            int i = debugPipelineContext$proceedLoop$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                debugPipelineContext$proceedLoop$1.k = i - Integer.MIN_VALUE;
            } else {
                debugPipelineContext$proceedLoop$1 = new DebugPipelineContext$proceedLoop$1(this, continuation);
            }
        } else {
            debugPipelineContext$proceedLoop$1 = new DebugPipelineContext$proceedLoop$1(this, continuation);
        }
        Object obj2 = debugPipelineContext$proceedLoop$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = debugPipelineContext$proceedLoop$1.k;
        if (i2 != 0 && i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj2);
        do {
            int i3 = this.j;
            if (i3 != -1) {
                List list = this.g;
                if (i3 >= list.size()) {
                    this.j = -1;
                } else {
                    function3 = (Function3) list.get(i3);
                    this.j = i3 + 1;
                    obj = this.i;
                    debugPipelineContext$proceedLoop$1.k = 1;
                }
            }
            return this.i;
        } while (function3.g(this, obj, debugPipelineContext$proceedLoop$1) != coroutineSingletons);
        return coroutineSingletons;
    }
}
