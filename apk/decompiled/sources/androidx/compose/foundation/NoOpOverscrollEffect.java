package androidx.compose.foundation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/NoOpOverscrollEffect;", "Landroidx/compose/foundation/OverscrollEffect;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class NoOpOverscrollEffect implements OverscrollEffect {
    public static final NoOpOverscrollEffect a = new NoOpOverscrollEffect();

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: a */
    public final Modifier getS() {
        return Modifier.Companion.f;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final long b(long j, int i, Function1 function1) {
        return ((Offset) function1.i(new Offset(j))).a;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final Object c(long j, Function2 function2, Continuation continuation) {
        Object objInvoke = function2.invoke(new Velocity(j), continuation);
        return objInvoke == CoroutineSingletons.f ? objInvoke : Unit.a;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean d() {
        return false;
    }
}
