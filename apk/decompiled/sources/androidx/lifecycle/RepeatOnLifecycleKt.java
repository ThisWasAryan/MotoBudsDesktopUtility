package androidx.lifecycle;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"lifecycle-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class RepeatOnLifecycleKt {
    public static final Object a(Lifecycle lifecycle, Function2 function2, Continuation continuation) {
        Object objC;
        Lifecycle.State state = Lifecycle.State.f;
        Lifecycle.State state2 = Lifecycle.State.f;
        return (lifecycle.getD() != Lifecycle.State.f && (objC = CoroutineScopeKt.c(new RepeatOnLifecycleKt$repeatOnLifecycle$3(lifecycle, function2, null), continuation)) == CoroutineSingletons.f) ? objC : Unit.a;
    }

    public static final Object b(LifecycleOwner lifecycleOwner, Function2 function2, Continuation continuation) {
        Lifecycle.State state = Lifecycle.State.f;
        Object objA = a(lifecycleOwner.getK(), function2, continuation);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }
}
