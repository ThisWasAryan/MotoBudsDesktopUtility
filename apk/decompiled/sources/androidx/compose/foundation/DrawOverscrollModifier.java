package androidx.compose.foundation;

import android.widget.EdgeEffect;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.InspectorValueInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/DrawOverscrollModifier;", "Landroidx/compose/ui/draw/DrawModifier;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DrawOverscrollModifier extends InspectorValueInfo implements DrawModifier {
    public final AndroidEdgeEffectOverscrollEffect g;

    public DrawOverscrollModifier(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, Function1 function1) {
        super(function1);
        this.g = androidEdgeEffectOverscrollEffect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DrawOverscrollModifier) {
            return this.g == ((DrawOverscrollModifier) obj).g;
        }
        return false;
    }

    public final int hashCode() {
        return this.g.hashCode();
    }

    @Override // androidx.compose.ui.draw.DrawModifier
    public final void r(LayoutNodeDrawScope layoutNodeDrawScope) {
        boolean zG;
        layoutNodeDrawScope.v1();
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = this.g;
        OverscrollConfiguration overscrollConfiguration = androidEdgeEffectOverscrollEffect.a;
        EdgeEffect edgeEffect = androidEdgeEffectOverscrollEffect.d;
        EdgeEffect edgeEffect2 = androidEdgeEffectOverscrollEffect.f;
        EdgeEffect edgeEffect3 = androidEdgeEffectOverscrollEffect.c;
        EdgeEffect edgeEffect4 = androidEdgeEffectOverscrollEffect.e;
        EdgeEffect edgeEffect5 = androidEdgeEffectOverscrollEffect.i;
        EdgeEffect edgeEffect6 = androidEdgeEffectOverscrollEffect.k;
        EdgeEffect edgeEffect7 = androidEdgeEffectOverscrollEffect.h;
        EdgeEffect edgeEffect8 = androidEdgeEffectOverscrollEffect.j;
        if (Size.e(androidEdgeEffectOverscrollEffect.p)) {
            return;
        }
        Canvas canvasA = layoutNodeDrawScope.f.g.a();
        androidEdgeEffectOverscrollEffect.l = androidEdgeEffectOverscrollEffect.m.f();
        android.graphics.Canvas canvasA2 = AndroidCanvas_androidKt.a(canvasA);
        Api31Impl api31Impl = Api31Impl.a;
        if (api31Impl.b(edgeEffect8) != 0.0f) {
            androidEdgeEffectOverscrollEffect.h(layoutNodeDrawScope, edgeEffect8, canvasA2);
            edgeEffect8.finish();
        }
        if (edgeEffect4.isFinished()) {
            zG = false;
        } else {
            zG = androidEdgeEffectOverscrollEffect.g(layoutNodeDrawScope, edgeEffect4, canvasA2);
            api31Impl.c(edgeEffect8, api31Impl.b(edgeEffect4), 0.0f);
        }
        if (api31Impl.b(edgeEffect7) != 0.0f) {
            androidEdgeEffectOverscrollEffect.f(layoutNodeDrawScope, edgeEffect7, canvasA2);
            edgeEffect7.finish();
        }
        if (!edgeEffect3.isFinished()) {
            int iSave = canvasA2.save();
            canvasA2.translate(0.0f, layoutNodeDrawScope.G0(overscrollConfiguration.b.b));
            boolean zDraw = edgeEffect3.draw(canvasA2);
            canvasA2.restoreToCount(iSave);
            zG = zDraw || zG;
            api31Impl.c(edgeEffect7, api31Impl.b(edgeEffect3), 0.0f);
        }
        if (api31Impl.b(edgeEffect6) != 0.0f) {
            androidEdgeEffectOverscrollEffect.g(layoutNodeDrawScope, edgeEffect6, canvasA2);
            edgeEffect6.finish();
        }
        if (!edgeEffect2.isFinished()) {
            zG = androidEdgeEffectOverscrollEffect.h(layoutNodeDrawScope, edgeEffect2, canvasA2) || zG;
            api31Impl.c(edgeEffect6, api31Impl.b(edgeEffect2), 0.0f);
        }
        if (api31Impl.b(edgeEffect5) != 0.0f) {
            int iSave2 = canvasA2.save();
            canvasA2.translate(0.0f, layoutNodeDrawScope.G0(overscrollConfiguration.b.b));
            edgeEffect5.draw(canvasA2);
            canvasA2.restoreToCount(iSave2);
            edgeEffect5.finish();
        }
        if (!edgeEffect.isFinished()) {
            boolean z = androidEdgeEffectOverscrollEffect.f(layoutNodeDrawScope, edgeEffect, canvasA2) || zG;
            api31Impl.c(edgeEffect5, api31Impl.b(edgeEffect), 0.0f);
            zG = z;
        }
        if (zG) {
            androidEdgeEffectOverscrollEffect.i();
        }
    }

    public final String toString() {
        return "DrawOverscrollModifier(overscrollEffect=" + this.g + ')';
    }
}
