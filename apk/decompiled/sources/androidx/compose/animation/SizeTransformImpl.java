package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/animation/SizeTransformImpl;", "Landroidx/compose/animation/SizeTransform;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class SizeTransformImpl implements SizeTransform {
    public final Function2 a;

    public SizeTransformImpl(Function2 function2) {
        this.a = function2;
    }

    @Override // androidx.compose.animation.SizeTransform
    public final boolean a() {
        return true;
    }

    @Override // androidx.compose.animation.SizeTransform
    public final FiniteAnimationSpec b(long j, long j2) {
        return (FiniteAnimationSpec) this.a.invoke(new IntSize(j), new IntSize(j2));
    }
}
