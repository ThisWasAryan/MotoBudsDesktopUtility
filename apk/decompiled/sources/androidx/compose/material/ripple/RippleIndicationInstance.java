package androidx.compose.material.ripple;

import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material/ripple/RippleIndicationInstance;", "Landroidx/compose/foundation/IndicationInstance;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class RippleIndicationInstance implements IndicationInstance {
    public final StateLayer f;

    public RippleIndicationInstance(boolean z, MutableState mutableState) {
        this.f = new StateLayer(z, mutableState);
    }

    public abstract void e(PressInteraction.Press press, CoroutineScope coroutineScope);

    public final void f(LayoutNodeDrawScope layoutNodeDrawScope, float f, long j) {
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.f;
        StateLayer stateLayer = this.f;
        boolean z = stateLayer.a;
        float fA = Float.isNaN(f) ? RippleAnimationKt.a(layoutNodeDrawScope, z, canvasDrawScope.t()) : layoutNodeDrawScope.G0(f);
        float fFloatValue = ((Number) stateLayer.c.d()).floatValue();
        if (fFloatValue > 0.0f) {
            long jB = Color.b(fFloatValue, j);
            if (!z) {
                DrawScope.I0(layoutNodeDrawScope, jB, fA, 0L, null, 0, 124);
                return;
            }
            float fD = Size.d(canvasDrawScope.t());
            float fB = Size.b(canvasDrawScope.t());
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.g;
            long jB2 = canvasDrawScope$drawContext$1.b();
            canvasDrawScope$drawContext$1.a().i();
            canvasDrawScope$drawContext$1.a.a(0.0f, 0.0f, fD, fB, 1);
            DrawScope.I0(layoutNodeDrawScope, jB, fA, 0L, null, 0, 124);
            canvasDrawScope$drawContext$1.a().r();
            canvasDrawScope$drawContext$1.f(jB2);
        }
    }

    public abstract void g(PressInteraction.Press press);
}
