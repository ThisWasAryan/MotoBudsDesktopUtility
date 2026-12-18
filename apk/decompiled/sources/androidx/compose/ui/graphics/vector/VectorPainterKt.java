package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class VectorPainterKt {
    public static final void a(final VectorGroup vectorGroup, final Map map, Composer composer, final int i) {
        VectorGroup.AnonymousClass1 anonymousClass1;
        ComposerImpl composerImplO = composer.o(-446179233);
        composerImplO.I(vectorGroup);
        VectorGroup.AnonymousClass1 anonymousClass2 = new VectorGroup.AnonymousClass1(vectorGroup);
        while (anonymousClass2.f.hasNext()) {
            VectorNode vectorNode = (VectorNode) anonymousClass2.next();
            if (vectorNode instanceof VectorPath) {
                composerImplO.e(-326282007);
                VectorPath vectorPath = (VectorPath) vectorNode;
                String str = vectorPath.f;
                ComposerImpl composerImpl = composerImplO;
                anonymousClass1 = anonymousClass2;
                VectorComposeKt.b(vectorPath.g, vectorPath.h, str, vectorPath.i, Float.valueOf(vectorPath.j).floatValue(), vectorPath.k, Float.valueOf(vectorPath.l).floatValue(), Float.valueOf(vectorPath.m).floatValue(), vectorPath.n, vectorPath.o, vectorPath.p, Float.valueOf(vectorPath.q).floatValue(), Float.valueOf(vectorPath.r).floatValue(), Float.valueOf(vectorPath.s).floatValue(), composerImpl, 8);
                composerImplO = composerImpl;
                composerImplO.T(false);
            } else {
                anonymousClass1 = anonymousClass2;
                if (vectorNode instanceof VectorGroup) {
                    composerImplO.e(-326280149);
                    final VectorGroup vectorGroup2 = (VectorGroup) vectorNode;
                    VectorComposeKt.a(vectorGroup2.f, Float.valueOf(vectorGroup2.g).floatValue(), Float.valueOf(vectorGroup2.h).floatValue(), Float.valueOf(vectorGroup2.i).floatValue(), Float.valueOf(vectorGroup2.j).floatValue(), Float.valueOf(vectorGroup2.k).floatValue(), Float.valueOf(vectorGroup2.l).floatValue(), Float.valueOf(vectorGroup2.m).floatValue(), vectorGroup2.n, ComposableLambdaKt.b(composerImplO, 1450046638, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 11) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                VectorPainterKt.a(vectorGroup2, map, composer2, 64);
                            }
                            return Unit.a;
                        }
                    }), composerImplO, 939524096);
                    composerImplO.T(false);
                } else {
                    composerImplO.e(-326278679);
                    composerImplO.T(false);
                }
            }
            anonymousClass2 = anonymousClass1;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(map, i) { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$2
                public final /* synthetic */ Map h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(65);
                    VectorPainterKt.a(this.g, this.h, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(GroupComponent groupComponent, VectorGroup vectorGroup) {
        List list = vectorGroup.o;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            VectorNode vectorNode = (VectorNode) list.get(i);
            if (vectorNode instanceof VectorPath) {
                PathComponent pathComponent = new PathComponent();
                VectorPath vectorPath = (VectorPath) vectorNode;
                pathComponent.d = vectorPath.g;
                pathComponent.n = true;
                pathComponent.c();
                pathComponent.s.h(vectorPath.h);
                pathComponent.c();
                pathComponent.c();
                pathComponent.b = vectorPath.i;
                pathComponent.c();
                pathComponent.c = vectorPath.j;
                pathComponent.c();
                pathComponent.g = vectorPath.k;
                pathComponent.c();
                pathComponent.e = vectorPath.l;
                pathComponent.c();
                pathComponent.f = vectorPath.m;
                pathComponent.o = true;
                pathComponent.c();
                pathComponent.h = vectorPath.n;
                pathComponent.o = true;
                pathComponent.c();
                pathComponent.i = vectorPath.o;
                pathComponent.o = true;
                pathComponent.c();
                pathComponent.j = vectorPath.p;
                pathComponent.o = true;
                pathComponent.c();
                pathComponent.k = vectorPath.q;
                pathComponent.p = true;
                pathComponent.c();
                pathComponent.l = vectorPath.r;
                pathComponent.p = true;
                pathComponent.c();
                pathComponent.m = vectorPath.s;
                pathComponent.p = true;
                pathComponent.c();
                groupComponent.e(i, pathComponent);
            } else if (vectorNode instanceof VectorGroup) {
                GroupComponent groupComponent2 = new GroupComponent();
                VectorGroup vectorGroup2 = (VectorGroup) vectorNode;
                groupComponent2.k = vectorGroup2.f;
                groupComponent2.c();
                groupComponent2.l = vectorGroup2.g;
                groupComponent2.s = true;
                groupComponent2.c();
                groupComponent2.o = vectorGroup2.j;
                groupComponent2.s = true;
                groupComponent2.c();
                groupComponent2.p = vectorGroup2.k;
                groupComponent2.s = true;
                groupComponent2.c();
                groupComponent2.q = vectorGroup2.l;
                groupComponent2.s = true;
                groupComponent2.c();
                groupComponent2.r = vectorGroup2.m;
                groupComponent2.s = true;
                groupComponent2.c();
                groupComponent2.m = vectorGroup2.h;
                groupComponent2.s = true;
                groupComponent2.c();
                groupComponent2.n = vectorGroup2.i;
                groupComponent2.s = true;
                groupComponent2.c();
                groupComponent2.f = vectorGroup2.n;
                groupComponent2.g = true;
                groupComponent2.c();
                b(groupComponent2, vectorGroup2);
                groupComponent.e(i, groupComponent2);
            }
        }
    }

    public static final VectorPainter c(ImageVector imageVector, Composer composer) {
        composer.e(1413834416);
        Density density = (Density) composer.w(CompositionLocalsKt.e);
        Object objValueOf = Integer.valueOf(imageVector.j);
        composer.e(511388516);
        boolean zI = composer.I(objValueOf) | composer.I(density);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            GroupComponent groupComponent = new GroupComponent();
            b(groupComponent, imageVector.f);
            long jA = SizeKt.a(density.G0(imageVector.b), density.G0(imageVector.c));
            float fD = imageVector.d;
            float fB = imageVector.e;
            if (Float.isNaN(fD)) {
                fD = Size.d(jA);
            }
            if (Float.isNaN(fB)) {
                fB = Size.b(jA);
            }
            long jA2 = SizeKt.a(fD, fB);
            VectorPainter vectorPainter = new VectorPainter(groupComponent);
            String str = imageVector.a;
            long j = imageVector.g;
            BlendModeColorFilter blendModeColorFilterA = j != Color.g ? ColorFilter.Companion.a(j, imageVector.h) : null;
            boolean z = imageVector.i;
            vectorPainter.f.setValue(new Size(jA));
            vectorPainter.g.setValue(Boolean.valueOf(z));
            VectorComponent vectorComponent = vectorPainter.h;
            vectorComponent.g.setValue(blendModeColorFilterA);
            vectorComponent.i.setValue(new Size(jA2));
            vectorComponent.c = str;
            composer.C(vectorPainter);
            objF = vectorPainter;
        }
        composer.G();
        VectorPainter vectorPainter2 = (VectorPainter) objF;
        composer.G();
        return vectorPainter2;
    }
}
