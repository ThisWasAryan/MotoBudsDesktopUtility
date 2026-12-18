package kotlin;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: kotlin.DeepRecursiveKt, reason: from Kotlin metadata */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*r\b\u0002\u0010\u0005\"5\b\u0001\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000¢\u0006\u0002\b\u000425\b\u0001\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000¢\u0006\u0002\b\u0004¨\u0006\u0006"}, d2 = {"Lkotlin/Function3;", "Lkotlin/DeepRecursiveScope;", "", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "DeepRecursiveFunctionBlock", "kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class Function3 {
    public static final CoroutineSingletons a = CoroutineSingletons.f;

    public static final Object a(DeepRecursiveFunction deepRecursiveFunction) {
        Object objG;
        kotlin.jvm.functions.Function3 function3 = deepRecursiveFunction.a;
        DeepRecursiveScopeImpl deepRecursiveScopeImpl = new DeepRecursiveScopeImpl();
        deepRecursiveScopeImpl.f = function3;
        deepRecursiveScopeImpl.g = Unit.a;
        deepRecursiveScopeImpl.h = deepRecursiveScopeImpl;
        CoroutineSingletons coroutineSingletons = a;
        deepRecursiveScopeImpl.i = coroutineSingletons;
        while (true) {
            Object obj = deepRecursiveScopeImpl.i;
            Continuation continuation = deepRecursiveScopeImpl.h;
            if (continuation == null) {
                ResultKt.b(obj);
                return obj;
            }
            if (Intrinsics.a(coroutineSingletons, obj)) {
                try {
                    kotlin.jvm.functions.Function3 function4 = deepRecursiveScopeImpl.f;
                    Unit unit = deepRecursiveScopeImpl.g;
                    if (function4 == null) {
                        function4.getClass();
                        CoroutineContext j = continuation.getJ();
                        Object intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1 = j == EmptyCoroutineContext.f ? new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1(continuation) : new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2(continuation, j);
                        TypeIntrinsics.c(3, function4);
                        objG = function4.g(deepRecursiveScopeImpl, unit, intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1);
                    } else {
                        TypeIntrinsics.c(3, function4);
                        objG = function4.g(deepRecursiveScopeImpl, unit, continuation);
                    }
                    if (objG != CoroutineSingletons.f) {
                        continuation.resumeWith(objG);
                    }
                } catch (Throwable th) {
                    continuation.resumeWith(new Result.Failure(th));
                }
            } else {
                deepRecursiveScopeImpl.i = coroutineSingletons;
                continuation.resumeWith(obj);
            }
        }
    }
}
