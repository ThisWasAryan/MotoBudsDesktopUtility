package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class AppBarKt$BottomAppBar$7 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Modifier g;
    public final /* synthetic */ long h;
    public final /* synthetic */ long i;
    public final /* synthetic */ float j;
    public final /* synthetic */ PaddingValues k;
    public final /* synthetic */ WindowInsets l;
    public final /* synthetic */ ComposableLambdaImpl m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$BottomAppBar$7(Modifier modifier, long j, long j2, float f, PaddingValues paddingValues, WindowInsets windowInsets, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.g = modifier;
        this.h = j;
        this.i = j2;
        this.j = f;
        this.k = paddingValues;
        this.l = windowInsets;
        this.m = composableLambdaImpl;
        this.n = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        ComposerImpl composerImpl;
        long j;
        long j2;
        float f;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.n | 1);
        float f2 = AppBarKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(422438773);
        int i2 = iA & 6;
        Modifier modifier = this.g;
        if (i2 == 0) {
            i = (composerImplO.I(modifier) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        long j3 = this.h;
        if (i3 == 0) {
            i |= composerImplO.i(j3) ? 32 : 16;
        }
        int i4 = iA & 384;
        long j4 = this.i;
        if (i4 == 0) {
            i |= composerImplO.i(j4) ? 256 : 128;
        }
        int i5 = iA & 3072;
        float f3 = this.j;
        if (i5 == 0) {
            i |= composerImplO.g(f3) ? 2048 : 1024;
        }
        int i6 = iA & 24576;
        final PaddingValues paddingValues = this.k;
        if (i6 == 0) {
            i |= composerImplO.I(paddingValues) ? 16384 : 8192;
        }
        int i7 = 196608 & iA;
        final WindowInsets windowInsets = this.l;
        if (i7 == 0) {
            i |= composerImplO.I(windowInsets) ? 131072 : 65536;
        }
        if ((1572864 & iA) == 0) {
            i |= composerImplO.I(null) ? 1048576 : 524288;
        }
        int i8 = iA & 12582912;
        final ComposableLambdaImpl composableLambdaImpl = this.m;
        if (i8 == 0) {
            i |= composerImplO.k(composableLambdaImpl) ? 8388608 : 4194304;
        }
        if ((4793491 & i) == 4793490 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
            j = j3;
            j2 = j4;
            f = f3;
        } else {
            composerImplO.n0();
            if ((iA & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            composerImplO.e(1291864525);
            composerImplO.T(false);
            Shape shapeA = ShapesKt.a(ShapeKeyTokens.h, composerImplO);
            composerImplO.e(1291865671);
            boolean z = (3670016 & i) == 1048576;
            Object objF = composerImplO.f();
            if (z || objF == Composer.Companion.a) {
                objF = new AppBarKt$BottomAppBar$5$1(3);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            int i9 = i << 3;
            composerImpl = composerImplO;
            j = j3;
            j2 = j4;
            f = f3;
            SurfaceKt.a(LayoutModifierKt.a(modifier, (Function3) objF).K(Modifier.Companion.f), shapeA, j, j2, f, 0.0f, null, ComposableLambdaKt.b(composerImplO, 1243053520, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Composer composer = (Composer) obj3;
                    if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                        composer.v();
                    } else {
                        Modifier modifierE = PaddingKt.e(SizeKt.c(WindowInsetsPaddingKt.b(SizeKt.a, windowInsets), 80.0f), paddingValues);
                        composer.e(693286680);
                        MeasurePolicy measurePolicyA = RowKt.a(Arrangement.a, Alignment.Companion.i, composer);
                        composer.e(-1323940314);
                        int p = composer.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
                        ComposeUiNode.b.getClass();
                        Function0 function0 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
                        if (composer.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer.q();
                        if (composer.getO()) {
                            composer.t(function0);
                        } else {
                            composer.A();
                        }
                        Updater.a(composer, measurePolicyA, ComposeUiNode.Companion.g);
                        Updater.a(composer, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function2 = ComposeUiNode.Companion.j;
                        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                            e3.t(p, composer, p, function2);
                        }
                        l.w(0, composableLambdaImplC, new SkippableUpdater(composer), composer, 2058660585);
                        composableLambdaImpl.g(RowScopeInstance.a, composer, 6);
                        composer.G();
                        composer.H();
                        composer.G();
                        composer.G();
                    }
                    return Unit.a;
                }
            }), composerImpl, (i9 & 896) | 12582912 | (i9 & 7168) | (i9 & 57344), 96);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new AppBarKt$BottomAppBar$7(modifier, j, j2, f, paddingValues, windowInsets, composableLambdaImpl, iA);
        }
        return Unit.a;
    }
}
