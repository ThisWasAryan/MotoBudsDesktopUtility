package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class VectorPainter extends Painter {
    public final ParcelableSnapshotMutableState f = SnapshotStateKt.e(new Size(Size.b), StructuralEqualityPolicy.a);
    public final ParcelableSnapshotMutableState g = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
    public final VectorComponent h;
    public final ParcelableSnapshotMutableIntState i;
    public float j;
    public ColorFilter k;
    public int l;

    public VectorPainter(GroupComponent groupComponent) {
        VectorComponent vectorComponent = new VectorComponent(groupComponent);
        vectorComponent.f = new Function0<Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                VectorPainter vectorPainter = this.g;
                int i = vectorPainter.l;
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = vectorPainter.i;
                if (i == parcelableSnapshotMutableIntState.f()) {
                    parcelableSnapshotMutableIntState.m(parcelableSnapshotMutableIntState.f() + 1);
                }
                return Unit.a;
            }
        };
        this.h = vectorComponent;
        this.i = SnapshotIntStateKt.a(0);
        this.j = 1.0f;
        this.l = -1;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean a(float f) {
        this.j = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean b(ColorFilter colorFilter) {
        this.k = colorFilter;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final long c() {
        return ((Size) this.f.getF()).a;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void d(DrawScope drawScope) {
        ColorFilter colorFilter = this.k;
        VectorComponent vectorComponent = this.h;
        if (colorFilter == null) {
            colorFilter = (ColorFilter) vectorComponent.g.getF();
        }
        if (((Boolean) this.g.getF()).booleanValue() && drawScope.getLayoutDirection() == LayoutDirection.g) {
            long jH1 = drawScope.h1();
            CanvasDrawScope$drawContext$1 g = drawScope.getG();
            long jB = g.b();
            g.a().i();
            g.a.d(-1.0f, 1.0f, jH1);
            vectorComponent.e(drawScope, this.j, colorFilter);
            g.a().r();
            g.f(jB);
        } else {
            vectorComponent.e(drawScope, this.j, colorFilter);
        }
        this.l = this.i.f();
    }
}
