package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/material/ripple/AndroidRippleIndicationInstance;", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "Landroidx/compose/runtime/RememberObserver;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidRippleIndicationInstance extends RippleIndicationInstance implements RememberObserver {
    public final boolean g;
    public final float h;
    public final MutableState i;
    public final MutableState j;
    public final ViewGroup k;
    public RippleContainer l;
    public final ParcelableSnapshotMutableState m;
    public final ParcelableSnapshotMutableState n;
    public long o;
    public int p;
    public final Function0 q;

    public AndroidRippleIndicationInstance(boolean z, float f, MutableState mutableState, MutableState mutableState2, ViewGroup viewGroup) {
        super(z, mutableState2);
        this.g = z;
        this.h = f;
        this.i = mutableState;
        this.j = mutableState2;
        this.k = viewGroup;
        this.m = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
        this.n = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);
        this.o = Size.b;
        this.p = -1;
        this.q = new Function0<Unit>() { // from class: androidx.compose.material.ripple.AndroidRippleIndicationInstance$onInvalidateRipple$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.g.n;
                parcelableSnapshotMutableState.setValue(Boolean.valueOf(!((Boolean) parcelableSnapshotMutableState.getF()).booleanValue()));
                return Unit.a;
            }
        };
    }

    @Override // androidx.compose.foundation.IndicationInstance
    public final void a(LayoutNodeDrawScope layoutNodeDrawScope) {
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.f;
        this.o = canvasDrawScope.t();
        float f = this.h;
        this.p = Float.isNaN(f) ? MathKt.b(RippleAnimationKt.a(layoutNodeDrawScope, this.g, canvasDrawScope.t())) : canvasDrawScope.b1(f);
        long j = ((Color) this.i.getF()).a;
        float f2 = ((RippleAlpha) this.j.getF()).d;
        layoutNodeDrawScope.v1();
        f(layoutNodeDrawScope, f, j);
        Canvas canvasA = canvasDrawScope.g.a();
        ((Boolean) this.n.getF()).booleanValue();
        RippleHostView rippleHostView = (RippleHostView) this.m.getF();
        if (rippleHostView != null) {
            rippleHostView.e(canvasDrawScope.t(), this.p, j, f2);
            rippleHostView.draw(AndroidCanvas_androidKt.a(canvasA));
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void b() {
        h();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void c() {
        h();
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public final void e(PressInteraction.Press press, CoroutineScope coroutineScope) {
        RippleContainer rippleContainer = this.l;
        if (rippleContainer == null) {
            ViewGroup viewGroup = this.k;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof RippleContainer) {
                    this.l = (RippleContainer) childAt;
                    break;
                }
            }
            if (this.l == null) {
                RippleContainer rippleContainer2 = new RippleContainer(viewGroup.getContext());
                viewGroup.addView(rippleContainer2);
                this.l = rippleContainer2;
            }
            rippleContainer = this.l;
            rippleContainer.getClass();
        }
        ArrayList arrayList = rippleContainer.g;
        RippleHostMap rippleHostMap = rippleContainer.i;
        LinkedHashMap linkedHashMap = rippleHostMap.a;
        LinkedHashMap linkedHashMap2 = rippleHostMap.a;
        LinkedHashMap linkedHashMap3 = rippleHostMap.b;
        RippleHostView rippleHostView = (RippleHostView) linkedHashMap.get(this);
        if (rippleHostView == null) {
            ArrayList arrayList2 = rippleContainer.h;
            arrayList2.getClass();
            rippleHostView = (RippleHostView) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (rippleHostView == null) {
                if (rippleContainer.j > CollectionsKt.A(arrayList)) {
                    rippleHostView = new RippleHostView(rippleContainer.getContext());
                    rippleContainer.addView(rippleHostView);
                    arrayList.add(rippleHostView);
                } else {
                    rippleHostView = (RippleHostView) arrayList.get(rippleContainer.j);
                    AndroidRippleIndicationInstance androidRippleIndicationInstance = (AndroidRippleIndicationInstance) linkedHashMap3.get(rippleHostView);
                    if (androidRippleIndicationInstance != null) {
                        androidRippleIndicationInstance.m.setValue(null);
                        RippleHostView rippleHostView2 = (RippleHostView) linkedHashMap2.get(androidRippleIndicationInstance);
                        if (rippleHostView2 != null) {
                        }
                        linkedHashMap2.remove(androidRippleIndicationInstance);
                        rippleHostView.c();
                    }
                }
                int i2 = rippleContainer.j;
                if (i2 < rippleContainer.f - 1) {
                    rippleContainer.j = i2 + 1;
                } else {
                    rippleContainer.j = 0;
                }
            }
            linkedHashMap2.put(this, rippleHostView);
            linkedHashMap3.put(rippleHostView, this);
        }
        RippleHostView rippleHostView3 = rippleHostView;
        rippleHostView3.b(press, this.g, this.o, this.p, ((Color) this.i.getF()).a, ((RippleAlpha) this.j.getF()).d, this.q);
        this.m.setValue(rippleHostView3);
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public final void g(PressInteraction.Press press) {
        RippleHostView rippleHostView = (RippleHostView) this.m.getF();
        if (rippleHostView != null) {
            rippleHostView.d();
        }
    }

    public final void h() {
        RippleContainer rippleContainer = this.l;
        if (rippleContainer != null) {
            this.m.setValue(null);
            RippleHostMap rippleHostMap = rippleContainer.i;
            RippleHostView rippleHostView = (RippleHostView) rippleHostMap.a.get(this);
            if (rippleHostView != null) {
                rippleHostView.c();
                LinkedHashMap linkedHashMap = rippleHostMap.a;
                RippleHostView rippleHostView2 = (RippleHostView) linkedHashMap.get(this);
                if (rippleHostView2 != null) {
                }
                linkedHashMap.remove(this);
                rippleContainer.h.add(rippleHostView);
            }
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void d() {
    }
}
