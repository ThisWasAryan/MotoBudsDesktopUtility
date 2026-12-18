package androidx.compose.ui.graphics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeCoordinator;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final /* data */ class GraphicsLayerElement extends ModifierNodeElement<SimpleGraphicsLayerModifier> {
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final long k;
    public final Shape l;
    public final boolean m;
    public final long n;
    public final long o;

    public GraphicsLayerElement(float f, float f2, float f3, float f4, float f5, long j, Shape shape, boolean z, long j2, long j3) {
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
        this.j = f5;
        this.k = j;
        this.l = shape;
        this.m = z;
        this.n = j2;
        this.o = j3;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        final SimpleGraphicsLayerModifier simpleGraphicsLayerModifier = new SimpleGraphicsLayerModifier();
        simpleGraphicsLayerModifier.s = this.f;
        simpleGraphicsLayerModifier.t = this.g;
        simpleGraphicsLayerModifier.u = this.h;
        simpleGraphicsLayerModifier.v = this.i;
        simpleGraphicsLayerModifier.w = this.j;
        simpleGraphicsLayerModifier.x = 8.0f;
        simpleGraphicsLayerModifier.y = this.k;
        simpleGraphicsLayerModifier.z = this.l;
        simpleGraphicsLayerModifier.A = this.m;
        simpleGraphicsLayerModifier.B = this.n;
        simpleGraphicsLayerModifier.C = this.o;
        simpleGraphicsLayerModifier.D = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$layerBlock$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
                SimpleGraphicsLayerModifier simpleGraphicsLayerModifier2 = simpleGraphicsLayerModifier;
                graphicsLayerScope.R0(simpleGraphicsLayerModifier2.s);
                graphicsLayerScope.d0(simpleGraphicsLayerModifier2.t);
                graphicsLayerScope.q(simpleGraphicsLayerModifier2.u);
                graphicsLayerScope.d1(0.0f);
                graphicsLayerScope.S(0.0f);
                graphicsLayerScope.D(simpleGraphicsLayerModifier2.v);
                graphicsLayerScope.w0();
                graphicsLayerScope.J0();
                graphicsLayerScope.Q(simpleGraphicsLayerModifier2.w);
                graphicsLayerScope.q1(simpleGraphicsLayerModifier2.x);
                graphicsLayerScope.c1(simpleGraphicsLayerModifier2.y);
                graphicsLayerScope.z0(simpleGraphicsLayerModifier2.z);
                graphicsLayerScope.Z0(simpleGraphicsLayerModifier2.A);
                graphicsLayerScope.W0(null);
                graphicsLayerScope.L0(simpleGraphicsLayerModifier2.B);
                graphicsLayerScope.e1(simpleGraphicsLayerModifier2.C);
                graphicsLayerScope.V0();
                return Unit.a;
            }
        };
        return simpleGraphicsLayerModifier;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        SimpleGraphicsLayerModifier simpleGraphicsLayerModifier = (SimpleGraphicsLayerModifier) node;
        simpleGraphicsLayerModifier.s = this.f;
        simpleGraphicsLayerModifier.t = this.g;
        simpleGraphicsLayerModifier.u = this.h;
        simpleGraphicsLayerModifier.v = this.i;
        simpleGraphicsLayerModifier.w = this.j;
        simpleGraphicsLayerModifier.x = 8.0f;
        simpleGraphicsLayerModifier.y = this.k;
        simpleGraphicsLayerModifier.z = this.l;
        simpleGraphicsLayerModifier.A = this.m;
        simpleGraphicsLayerModifier.B = this.n;
        simpleGraphicsLayerModifier.C = this.o;
        NodeCoordinator nodeCoordinator = DelegatableNodeKt.d(simpleGraphicsLayerModifier, 2).o;
        if (nodeCoordinator != null) {
            nodeCoordinator.J1(simpleGraphicsLayerModifier.D, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GraphicsLayerElement) {
            GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
            if (Float.compare(this.f, graphicsLayerElement.f) == 0 && Float.compare(this.g, graphicsLayerElement.g) == 0 && Float.compare(this.h, graphicsLayerElement.h) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.i, graphicsLayerElement.i) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.j, graphicsLayerElement.j) == 0 && Float.compare(8.0f, 8.0f) == 0) {
                long j = graphicsLayerElement.k;
                int i = TransformOrigin.c;
                if (this.k == j && Intrinsics.a(this.l, graphicsLayerElement.l) && this.m == graphicsLayerElement.m && Color.c(this.n, graphicsLayerElement.n) && Color.c(this.o, graphicsLayerElement.o)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        int iB = e3.b(8.0f, e3.b(this.j, e3.b(0.0f, e3.b(0.0f, e3.b(this.i, e3.b(0.0f, e3.b(0.0f, e3.b(this.h, e3.b(this.g, Float.hashCode(this.f) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i = TransformOrigin.c;
        int iC = l.c((this.l.hashCode() + l.b(iB, 31, this.k)) * 31, 961, this.m);
        int i2 = Color.h;
        return Integer.hashCode(0) + l.b(l.b(iC, 31, this.n), 31, this.o);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.f);
        sb.append(", scaleY=");
        sb.append(this.g);
        sb.append(", alpha=");
        sb.append(this.h);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.i);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb.append(this.j);
        sb.append(", cameraDistance=8.0, transformOrigin=");
        sb.append((Object) TransformOrigin.a(this.k));
        sb.append(", shape=");
        sb.append(this.l);
        sb.append(", clip=");
        sb.append(this.m);
        sb.append(", renderEffect=null, ambientShadowColor=");
        wa.k(this.n, ", spotShadowColor=", sb);
        sb.append((Object) Color.i(this.o));
        sb.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb.toString();
    }
}
