package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.util.MathHelpersKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/material/ripple/CommonRippleIndicationInstance;", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "Landroidx/compose/runtime/RememberObserver;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CommonRippleIndicationInstance extends RippleIndicationInstance implements RememberObserver {
    public final boolean g;
    public final float h;
    public final MutableState i;
    public final MutableState j;
    public final SnapshotStateMap k;

    public CommonRippleIndicationInstance(boolean z, float f, MutableState mutableState, MutableState mutableState2) {
        super(z, mutableState2);
        this.g = z;
        this.h = f;
        this.i = mutableState;
        this.j = mutableState2;
        this.k = new SnapshotStateMap();
    }

    @Override // androidx.compose.foundation.IndicationInstance
    public final void a(LayoutNodeDrawScope layoutNodeDrawScope) {
        CommonRippleIndicationInstance commonRippleIndicationInstance = this;
        LayoutNodeDrawScope layoutNodeDrawScope2 = layoutNodeDrawScope;
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope2.f;
        long j = ((Color) commonRippleIndicationInstance.i.getF()).a;
        layoutNodeDrawScope2.v1();
        commonRippleIndicationInstance.f(layoutNodeDrawScope2, commonRippleIndicationInstance.h, j);
        Iterator it = commonRippleIndicationInstance.k.g.iterator();
        while (it.hasNext()) {
            RippleAnimation rippleAnimation = (RippleAnimation) ((Map.Entry) it.next()).getValue();
            float f = ((RippleAlpha) commonRippleIndicationInstance.j.getF()).d;
            if (f != 0.0f) {
                long jB = Color.b(f, j);
                Animatable animatable = rippleAnimation.i;
                boolean z = rippleAnimation.c;
                float f2 = rippleAnimation.b;
                if (rippleAnimation.d == null) {
                    long jT = canvasDrawScope.t();
                    rippleAnimation.d = Float.valueOf(Math.max(Size.d(jT), Size.b(jT)) * 0.3f);
                }
                if (rippleAnimation.e == null) {
                    rippleAnimation.e = Float.isNaN(f2) ? Float.valueOf(RippleAnimationKt.a(layoutNodeDrawScope2, z, canvasDrawScope.t())) : Float.valueOf(layoutNodeDrawScope2.G0(f2));
                }
                if (rippleAnimation.a == null) {
                    rippleAnimation.a = new Offset(canvasDrawScope.h1());
                }
                if (rippleAnimation.f == null) {
                    rippleAnimation.f = new Offset(OffsetKt.a(Size.d(canvasDrawScope.t()) / 2.0f, Size.b(canvasDrawScope.t()) / 2.0f));
                }
                float fFloatValue = (!((Boolean) rippleAnimation.l.getF()).booleanValue() || ((Boolean) rippleAnimation.k.getF()).booleanValue()) ? ((Number) rippleAnimation.g.d()).floatValue() : 1.0f;
                Float f3 = rippleAnimation.d;
                f3.getClass();
                float fFloatValue2 = f3.floatValue();
                Float f4 = rippleAnimation.e;
                f4.getClass();
                float fA = MathHelpersKt.a(fFloatValue2, f4.floatValue(), ((Number) rippleAnimation.h.d()).floatValue());
                Offset offset = rippleAnimation.a;
                offset.getClass();
                float fD = Offset.d(offset.a);
                Offset offset2 = rippleAnimation.f;
                offset2.getClass();
                float fA2 = MathHelpersKt.a(fD, Offset.d(offset2.a), ((Number) animatable.d()).floatValue());
                Offset offset3 = rippleAnimation.a;
                offset3.getClass();
                float fE = Offset.e(offset3.a);
                Offset offset4 = rippleAnimation.f;
                offset4.getClass();
                long jA = OffsetKt.a(fA2, MathHelpersKt.a(fE, Offset.e(offset4.a), ((Number) animatable.d()).floatValue()));
                long jB2 = Color.b(Color.d(jB) * fFloatValue, jB);
                if (z) {
                    float fD2 = Size.d(canvasDrawScope.t());
                    float fB = Size.b(canvasDrawScope.t());
                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.g;
                    long jB3 = canvasDrawScope$drawContext$1.b();
                    canvasDrawScope$drawContext$1.a().i();
                    canvasDrawScope$drawContext$1.a.a(0.0f, 0.0f, fD2, fB, 1);
                    DrawScope.I0(layoutNodeDrawScope, jB2, fA, jA, null, 0, 120);
                    canvasDrawScope$drawContext$1.a().r();
                    canvasDrawScope$drawContext$1.f(jB3);
                } else {
                    DrawScope.I0(layoutNodeDrawScope, jB2, fA, jA, null, 0, 120);
                }
            }
            layoutNodeDrawScope2 = layoutNodeDrawScope;
            canvasDrawScope = canvasDrawScope;
            j = j;
            commonRippleIndicationInstance = this;
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void b() {
        this.k.clear();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void c() {
        this.k.clear();
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public final void e(PressInteraction.Press press, CoroutineScope coroutineScope) {
        SnapshotStateMap snapshotStateMap = this.k;
        Iterator it = snapshotStateMap.g.iterator();
        while (it.hasNext()) {
            RippleAnimation rippleAnimation = (RippleAnimation) ((Map.Entry) it.next()).getValue();
            rippleAnimation.l.setValue(Boolean.TRUE);
            rippleAnimation.j.b1(Unit.a);
        }
        boolean z = this.g;
        RippleAnimation rippleAnimation2 = new RippleAnimation(z ? new Offset(press.a) : null, this.h, z);
        snapshotStateMap.put(press, rippleAnimation2);
        BuildersKt.c(coroutineScope, null, null, new CommonRippleIndicationInstance$addRipple$2(rippleAnimation2, this, press, null), 3);
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public final void g(PressInteraction.Press press) {
        RippleAnimation rippleAnimation = (RippleAnimation) this.k.get(press);
        if (rippleAnimation != null) {
            rippleAnimation.l.setValue(Boolean.TRUE);
            rippleAnimation.j.b1(Unit.a);
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void d() {
    }
}
