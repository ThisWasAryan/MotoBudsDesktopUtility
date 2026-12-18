package androidx.compose.material3;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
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
final class NavigationDrawerKt$DrawerSheet$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ WindowInsets g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ Shape i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ float l;
    public final /* synthetic */ Function3 m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$DrawerSheet$2(WindowInsets windowInsets, Modifier modifier, Shape shape, long j, long j2, float f, Function3 function3, int i) {
        super(2);
        this.g = windowInsets;
        this.h = modifier;
        this.i = shape;
        this.j = j;
        this.k = j2;
        this.l = f;
        this.m = function3;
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
        TweenSpec tweenSpec = NavigationDrawerKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(175072821);
        int i2 = iA & 6;
        final WindowInsets windowInsets = this.g;
        if (i2 == 0) {
            i = (composerImplO.I(windowInsets) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        Modifier modifier = this.h;
        if (i3 == 0) {
            i |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i4 = iA & 384;
        Shape shape = this.i;
        if (i4 == 0) {
            i |= composerImplO.I(shape) ? 256 : 128;
        }
        int i5 = iA & 3072;
        long j3 = this.j;
        if (i5 == 0) {
            i |= composerImplO.i(j3) ? 2048 : 1024;
        }
        int i6 = iA & 24576;
        long j4 = this.k;
        if (i6 == 0) {
            i |= composerImplO.i(j4) ? 16384 : 8192;
        }
        int i7 = 196608 & iA;
        float f2 = this.l;
        if (i7 == 0) {
            i |= composerImplO.g(f2) ? 131072 : 65536;
        }
        int i8 = 1572864 & iA;
        final Function3 function3 = this.m;
        if (i8 == 0) {
            i |= composerImplO.k(function3) ? 1048576 : 524288;
        }
        if ((599187 & i) == 599186 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
            j = j3;
            j2 = j4;
            f = f2;
        } else {
            composerImplO.n0();
            if ((iA & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            int i9 = i >> 3;
            composerImpl = composerImplO;
            j = j3;
            j2 = j4;
            f = f2;
            SurfaceKt.a(SizeKt.m(modifier, 240.0f, 0.0f, 360.0f, 10).K(SizeKt.b), shape, j, j2, f, 0.0f, null, ComposableLambdaKt.b(composerImplO, 959363152, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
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
                        TweenSpec tweenSpec2 = NavigationDrawerKt.a;
                        Modifier modifierB = WindowInsetsPaddingKt.b(SizeKt.m(Modifier.Companion.f, 240.0f, 0.0f, 360.0f, 10), windowInsets);
                        composer.e(-483455358);
                        MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer);
                        composer.e(-1323940314);
                        int p = composer.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
                        ComposeUiNode.b.getClass();
                        Function0 function0 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierB);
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
                        function3.g(ColumnScopeInstance.a, composer, 6);
                        composer.G();
                        composer.H();
                        composer.G();
                        composer.G();
                    }
                    return Unit.a;
                }
            }), composerImpl, (i9 & 112) | 12582912 | (i9 & 896) | (i9 & 7168) | (i9 & 57344), 96);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new NavigationDrawerKt$DrawerSheet$2(windowInsets, modifier, shape, j, j2, f, function3, iA);
        }
        return Unit.a;
    }
}
