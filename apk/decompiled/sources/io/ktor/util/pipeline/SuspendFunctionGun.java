package io.ktor.util.pipeline;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/util/pipeline/SuspendFunctionGun;", "", "TSubject", "TContext", "Lio/ktor/util/pipeline/PipelineContext;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SuspendFunctionGun<TSubject, TContext> extends PipelineContext<TSubject, TContext> {
    public final List g;
    public final SuspendFunctionGun$continuation$1 h;
    public Object i;
    public final Continuation[] j;
    public int k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuspendFunctionGun(Object obj, Object obj2, List list) {
        super(obj2);
        obj.getClass();
        obj2.getClass();
        list.getClass();
        this.g = list;
        this.h = new SuspendFunctionGun$continuation$1(this);
        this.i = obj;
        this.j = new Continuation[list.size()];
        this.k = -1;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object a(Object obj, ContinuationImpl continuationImpl) {
        this.l = 0;
        if (this.g.size() == 0) {
            return obj;
        }
        obj.getClass();
        this.i = obj;
        if (this.k < 0) {
            return e(continuationImpl);
        }
        j.m("Already started");
        return null;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final void b() {
        this.l = this.g.size();
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getI() {
        return this.i;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object e(Continuation continuation) {
        Object obj;
        if (this.l == this.g.size()) {
            obj = this.i;
        } else {
            continuation.getClass();
            int i = this.k + 1;
            this.k = i;
            Continuation[] continuationArr = this.j;
            continuationArr[i] = continuation;
            if (h(true)) {
                int i2 = this.k;
                if (i2 < 0) {
                    j.m("No more continuations to resume");
                    return null;
                }
                this.k = i2 - 1;
                continuationArr[i2] = null;
                obj = this.i;
            } else {
                obj = CoroutineSingletons.f;
            }
        }
        if (obj == CoroutineSingletons.f) {
            continuation.getClass();
        }
        return obj;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object f(Object obj, Continuation continuation) {
        obj.getClass();
        this.i = obj;
        return e(continuation);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getG() {
        return this.h.getJ();
    }

    public final boolean h(boolean z) {
        Function3 function3;
        Object obj;
        SuspendFunctionGun$continuation$1 suspendFunctionGun$continuation$1;
        do {
            int i = this.l;
            List list = this.g;
            if (i == list.size()) {
                if (z) {
                    return true;
                }
                i(this.i);
                return false;
            }
            this.l = i + 1;
            function3 = (Function3) list.get(i);
            try {
                obj = this.i;
                suspendFunctionGun$continuation$1 = this.h;
                function3.getClass();
                obj.getClass();
                suspendFunctionGun$continuation$1.getClass();
                TypeIntrinsics.c(3, function3);
            } catch (Throwable th) {
                i(new Result.Failure(th));
                return false;
            }
        } while (function3.g(this, obj, suspendFunctionGun$continuation$1) != CoroutineSingletons.f);
        return false;
    }

    public final void i(Object obj) {
        int i = this.k;
        if (i < 0) {
            j.m("No more continuations to resume");
            return;
        }
        Continuation[] continuationArr = this.j;
        Continuation continuationB = continuationArr[i];
        continuationB.getClass();
        int i2 = this.k;
        this.k = i2 - 1;
        continuationArr[i2] = null;
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) continuationB.getJ().F(ContinuationInterceptor.Key.f);
        if (!(continuationInterceptor instanceof CoroutineDispatcher) || ((CoroutineDispatcher) continuationInterceptor).E0(continuationB.getJ())) {
            continuationB = IntrinsicsKt.b(continuationB);
        }
        Throwable thA = Result.a(obj);
        if (thA == null) {
            continuationB.resumeWith(obj);
        } else {
            try {
                thA.getCause();
            } catch (Throwable unused) {
            }
            continuationB.resumeWith(new Result.Failure(thA));
        }
    }
}
