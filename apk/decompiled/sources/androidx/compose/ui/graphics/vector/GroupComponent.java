package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "Landroidx/compose/ui/graphics/vector/VNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GroupComponent extends VNode {
    public float[] b;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = Color.g;
    public List f;
    public boolean g;
    public AndroidPath h;
    public Function1 i;
    public final Function1 j;
    public String k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public GroupComponent() {
        int i = VectorKt.a;
        this.f = EmptyList.f;
        this.g = true;
        this.j = new Function1<VNode, Unit>() { // from class: androidx.compose.ui.graphics.vector.GroupComponent$wrappedListener$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                VNode vNode = (VNode) obj;
                GroupComponent groupComponent = this.g;
                groupComponent.g(vNode);
                Function1 function1 = groupComponent.i;
                if (function1 != null) {
                    function1.i(vNode);
                }
                return Unit.a;
            }
        };
        this.k = "";
        this.o = 1.0f;
        this.p = 1.0f;
        this.s = true;
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void a(DrawScope drawScope) {
        if (this.s) {
            float[] fArrA = this.b;
            if (fArrA == null) {
                fArrA = Matrix.a();
                this.b = fArrA;
            } else {
                Matrix.d(fArrA);
            }
            Matrix.f(fArrA, this.q + this.m, this.r + this.n);
            double d = (((double) this.l) * 3.141592653589793d) / 180.0d;
            float fCos = (float) Math.cos(d);
            float fSin = (float) Math.sin(d);
            float f = fArrA[0];
            float f2 = fArrA[4];
            float f3 = (fSin * f2) + (fCos * f);
            float f4 = -fSin;
            float f5 = (f2 * fCos) + (f * f4);
            float f6 = fArrA[1];
            float f7 = fArrA[5];
            float f8 = (fSin * f7) + (fCos * f6);
            float f9 = (f7 * fCos) + (f6 * f4);
            float f10 = fArrA[2];
            float f11 = fArrA[6];
            float f12 = (fSin * f11) + (fCos * f10);
            float f13 = (f11 * fCos) + (f10 * f4);
            float f14 = fArrA[3];
            float f15 = fArrA[7];
            float f16 = (fSin * f15) + (fCos * f14);
            float f17 = (fCos * f15) + (f4 * f14);
            fArrA[0] = f3;
            fArrA[1] = f8;
            fArrA[2] = f12;
            fArrA[3] = f16;
            fArrA[4] = f5;
            fArrA[5] = f9;
            fArrA[6] = f13;
            fArrA[7] = f17;
            float f18 = this.o;
            float f19 = this.p;
            fArrA[0] = f3 * f18;
            fArrA[1] = f8 * f18;
            fArrA[2] = f12 * f18;
            fArrA[3] = f16 * f18;
            fArrA[4] = f5 * f19;
            fArrA[5] = f9 * f19;
            fArrA[6] = f13 * f19;
            fArrA[7] = f17 * f19;
            fArrA[8] = fArrA[8] * 1.0f;
            fArrA[9] = fArrA[9] * 1.0f;
            fArrA[10] = fArrA[10] * 1.0f;
            fArrA[11] = fArrA[11] * 1.0f;
            Matrix.f(fArrA, -this.m, -this.n);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                AndroidPath androidPathA = this.h;
                if (androidPathA == null) {
                    androidPathA = AndroidPath_androidKt.a();
                    this.h = androidPathA;
                }
                PathParserKt.b(this.f, androidPathA);
            }
            this.g = false;
        }
        CanvasDrawScope$drawContext$1 g = drawScope.getG();
        long jB = g.b();
        g.a().i();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = g.a.a;
        float[] fArr = this.b;
        if (fArr != null) {
            canvasDrawScope$drawContext$1.a().l(fArr);
        }
        AndroidPath androidPath = this.h;
        if (!this.f.isEmpty() && androidPath != null) {
            canvasDrawScope$drawContext$1.a().k(androidPath);
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((VNode) arrayList.get(i)).a(drawScope);
        }
        g.a().r();
        g.f(jB);
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Function1 getI() {
        return this.i;
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void d(Function1 function1) {
        this.i = function1;
    }

    public final void e(int i, VNode vNode) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, vNode);
        } else {
            arrayList.add(vNode);
        }
        g(vNode);
        vNode.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.d) {
            long j2 = Color.g;
            if (j != j2) {
                long j3 = this.e;
                if (j3 == j2) {
                    this.e = j;
                    return;
                }
                int i = VectorKt.a;
                if (Color.h(j3) == Color.h(j) && Color.g(j3) == Color.g(j) && Color.e(j3) == Color.e(j)) {
                    return;
                }
                this.d = false;
                this.e = j2;
            }
        }
    }

    public final void g(VNode vNode) {
        if (!(vNode instanceof PathComponent)) {
            if (vNode instanceof GroupComponent) {
                GroupComponent groupComponent = (GroupComponent) vNode;
                if (groupComponent.d && this.d) {
                    f(groupComponent.e);
                    return;
                } else {
                    this.d = false;
                    this.e = Color.g;
                    return;
                }
            }
            return;
        }
        PathComponent pathComponent = (PathComponent) vNode;
        Brush brush = pathComponent.b;
        if (this.d && brush != null) {
            if (brush instanceof SolidColor) {
                f(((SolidColor) brush).a);
            } else {
                this.d = false;
                this.e = Color.g;
            }
        }
        Brush brush2 = pathComponent.g;
        if (this.d && brush2 != null) {
            if (brush2 instanceof SolidColor) {
                f(((SolidColor) brush2).a);
            } else {
                this.d = false;
                this.e = Color.g;
            }
        }
    }

    public final void h(int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                ((VNode) arrayList.get(i)).d(null);
                arrayList.remove(i);
            }
        }
        c();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            VNode vNode = (VNode) arrayList.get(i);
            sb.append("\t");
            sb.append(vNode.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
