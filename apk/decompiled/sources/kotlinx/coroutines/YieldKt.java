package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class YieldKt {
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object a(Continuation continuation) {
        Object obj;
        CoroutineContext g = continuation.getJ();
        JobKt.f(g);
        Continuation continuationB = IntrinsicsKt.b(continuation);
        DispatchedContinuation dispatchedContinuation = continuationB instanceof DispatchedContinuation ? (DispatchedContinuation) continuationB : null;
        Unit unit = Unit.a;
        if (dispatchedContinuation == null) {
            obj = unit;
        } else {
            CoroutineDispatcher coroutineDispatcher = dispatchedContinuation.i;
            if (DispatchedContinuationKt.c(coroutineDispatcher, g)) {
                dispatchedContinuation.k = unit;
                dispatchedContinuation.h = 1;
                coroutineDispatcher.r0(g, dispatchedContinuation);
            } else {
                YieldContext yieldContext = new YieldContext(YieldContext.h);
                CoroutineContext coroutineContextG = g.G(yieldContext);
                dispatchedContinuation.k = unit;
                dispatchedContinuation.h = 1;
                coroutineDispatcher.r0(coroutineContextG, dispatchedContinuation);
                if (yieldContext.g) {
                    EventLoop eventLoopA = ThreadLocalEventLoop.a();
                    ArrayDeque arrayDeque = eventLoopA.j;
                    if (arrayDeque != null ? arrayDeque.isEmpty() : true) {
                        obj = unit;
                    } else {
                        if (eventLoopA.h >= 4294967296L) {
                            dispatchedContinuation.k = unit;
                            dispatchedContinuation.h = 1;
                            eventLoopA.f1(dispatchedContinuation);
                            obj = CoroutineSingletons.f;
                        } else {
                            eventLoopA.A1(true);
                            try {
                                dispatchedContinuation.run();
                                do {
                                } while (eventLoopA.K1());
                            } catch (Throwable th) {
                                try {
                                    dispatchedContinuation.g(th);
                                } catch (Throwable th2) {
                                    eventLoopA.T0(true);
                                    throw th2;
                                }
                            }
                            eventLoopA.T0(true);
                            obj = unit;
                        }
                    }
                }
            }
            obj = CoroutineSingletons.f;
        }
        return obj == CoroutineSingletons.f ? obj : unit;
    }
}
