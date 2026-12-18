package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EffectsKt {
    public static final DisposableEffectScope a = new DisposableEffectScope();

    public static final void a(Object obj, Object obj2, Function1 function1, Composer composer) {
        composer.e(1429097729);
        composer.e(511388516);
        boolean zI = composer.I(obj) | composer.I(obj2);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            composer.C(new DisposableEffectImpl(function1));
        }
        composer.G();
        composer.G();
    }

    public static final void b(Object obj, Function1 function1, Composer composer) {
        composer.e(-1371986847);
        composer.e(1157296644);
        boolean zI = composer.I(obj);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            composer.C(new DisposableEffectImpl(function1));
        }
        composer.G();
        composer.G();
    }

    public static final void c(Composer composer, Object obj, Function2 function2) {
        composer.e(1179185413);
        CoroutineContext coroutineContextY = composer.y();
        composer.e(1157296644);
        boolean zI = composer.I(obj);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            composer.C(new LaunchedEffectImpl(coroutineContextY, function2));
        }
        composer.G();
        composer.G();
    }

    public static final void d(Object obj, Object obj2, Function2 function2, Composer composer) {
        composer.e(590241125);
        CoroutineContext coroutineContextY = composer.y();
        composer.e(511388516);
        boolean zI = composer.I(obj) | composer.I(obj2);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            composer.C(new LaunchedEffectImpl(coroutineContextY, function2));
        }
        composer.G();
        composer.G();
    }

    public static final ContextScope e(Composer composer) {
        CoroutineContext coroutineContextY = composer.y();
        return CoroutineScopeKt.a(coroutineContextY.G(new JobImpl((Job) coroutineContextY.F(Job.Key.f))).G(EmptyCoroutineContext.f));
    }
}
