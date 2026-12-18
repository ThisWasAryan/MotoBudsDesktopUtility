package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/material3/TabIndicatorOffsetNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TabIndicatorOffsetNode extends Modifier.Node implements LayoutModifierNode {
    public State s;
    public Animatable t;
    public Dp u;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(final MeasureScope measureScope, Measurable measurable, final long j) {
        if (((List) this.s.getF()).isEmpty()) {
            return measureScope.V(0, 0, EmptyMap.f, TabIndicatorOffsetNode$measure$1.g);
        }
        float f = ((TabPosition) ((List) this.s.getF()).get(0)).c;
        float f2 = ((TabPosition) ((List) this.s.getF()).get(0)).a;
        Dp dp = this.u;
        if (dp != null) {
            Animatable animatable = this.t;
            if (animatable == null) {
                animatable = new Animatable(dp, VectorConvertersKt.c, null, 12);
                this.t = animatable;
            }
            if (!Dp.a(f2, ((Dp) animatable.e.getF()).f)) {
                BuildersKt.c(B1(), null, null, new TabIndicatorOffsetNode$measure$3(animatable, f2, null), 3);
            }
        } else {
            this.u = new Dp(f2);
        }
        Animatable animatable2 = this.t;
        if (animatable2 != null) {
            f2 = ((Dp) animatable2.d()).f;
        }
        final float f3 = f2;
        final Placeable placeableV = measurable.v(j);
        return measureScope.V(placeableV.f, Constraints.h(j), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TabIndicatorOffsetNode$measure$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int iB1 = measureScope.b1(f3);
                int iH = Constraints.h(j);
                Placeable placeable = placeableV;
                Placeable.PlacementScope.d((Placeable.PlacementScope) obj, placeable, iB1, iH - placeable.g);
                return Unit.a;
            }
        });
    }
}
