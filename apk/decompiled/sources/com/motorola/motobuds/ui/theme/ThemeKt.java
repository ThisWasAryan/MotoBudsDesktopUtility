package com.motorola.motobuds.ui.theme;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.WindowInsetsControllerCompat;
import com.motorola.motobuds.ui.theme.ThemeKt;
import defpackage.w4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"MotoBuds_rowRelease"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ThemeKt {
    public static final ColorScheme a;
    public static final ColorScheme b;

    static {
        long j = ColorKt.G;
        long j2 = ColorKt.H;
        long j3 = ColorKt.I;
        long j4 = ColorKt.J;
        long j5 = ColorKt.h0;
        long j6 = ColorKt.K;
        long j7 = ColorKt.L;
        long j8 = ColorKt.M;
        long j9 = ColorKt.N;
        long j10 = ColorKt.O;
        long j11 = ColorKt.P;
        long j12 = ColorKt.Q;
        long j13 = ColorKt.R;
        long j14 = ColorKt.W;
        long j15 = ColorKt.X;
        long j16 = ColorKt.Y;
        long j17 = ColorKt.a0;
        long j18 = ColorKt.b0;
        long j19 = ColorKt.c0;
        long j20 = ColorKt.g0;
        long j21 = ColorKt.f0;
        long j22 = ColorKt.S;
        long j23 = ColorKt.U;
        long j24 = ColorKt.T;
        long j25 = ColorKt.V;
        long j26 = ColorKt.d0;
        long j27 = ColorKt.m0;
        long j28 = ColorKt.i0;
        long j29 = ColorKt.Z;
        long j30 = ColorKt.j0;
        long j31 = ColorKt.l0;
        long j32 = ColorKt.k0;
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.a;
        a = new ColorScheme(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j32, j30, j31, j31, j32, j32);
        long j33 = ColorKt.a;
        long j34 = ColorKt.b;
        long j35 = ColorKt.c;
        long j36 = ColorKt.d;
        long j37 = ColorKt.E;
        long j38 = ColorKt.e;
        long j39 = ColorKt.f;
        long j40 = ColorKt.g;
        long j41 = ColorKt.h;
        long j42 = ColorKt.i;
        long j43 = ColorKt.j;
        long j44 = ColorKt.k;
        long j45 = ColorKt.l;
        long j46 = ColorKt.q;
        long j47 = ColorKt.r;
        long j48 = ColorKt.s;
        long j49 = ColorKt.u;
        long j50 = ColorKt.v;
        long j51 = ColorKt.w;
        long j52 = ColorKt.D;
        long j53 = ColorKt.C;
        long j54 = ColorKt.m;
        long j55 = ColorKt.o;
        long j56 = ColorKt.n;
        long j57 = ColorKt.p;
        long j58 = ColorKt.A;
        long j59 = ColorKt.B;
        long j60 = ColorKt.F;
        long j61 = ColorKt.t;
        long j62 = ColorKt.x;
        long j63 = ColorKt.z;
        long j64 = ColorKt.y;
        b = new ColorScheme(j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j33, j52, j53, j54, j55, j56, j57, j58, j59, j60, j61, j64, j62, j63, j63, j64, j64);
    }

    public static final void a(final boolean z, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        ColorScheme colorScheme;
        ComposableLambdaImpl composableLambdaImpl2;
        ComposerImpl composerImplO = composer.o(-703046282);
        if (((i | 50) & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
            composableLambdaImpl2 = composableLambdaImpl;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                z = DarkThemeKt.a(composerImplO);
            } else {
                composerImplO.v();
            }
            composerImplO.U();
            if (z) {
                composerImplO.e(-1317596411);
                composerImplO.T(false);
                colorScheme = a;
            } else {
                composerImplO.e(-1317595386);
                composerImplO.T(false);
                colorScheme = b;
            }
            final ColorScheme colorScheme2 = colorScheme;
            final View view = (View) composerImplO.w(AndroidCompositionLocals_androidKt.f);
            if (view.isInEditMode()) {
                composerImplO.e(2104882124);
                composerImplO.T(false);
            } else {
                composerImplO.e(2104317056);
                composerImplO.e(-1746271574);
                boolean zK = composerImplO.k(view) | composerImplO.I(colorScheme2) | composerImplO.c(z);
                Object objF = composerImplO.f();
                if (zK || objF == Composer.Companion.a) {
                    objF = new Function0() { // from class: yc
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Activity activity;
                            ColorScheme colorScheme3 = ThemeKt.a;
                            View view2 = view;
                            Context context = view2.getContext();
                            context.getClass();
                            while (true) {
                                if (!(context instanceof ContextWrapper)) {
                                    activity = null;
                                    break;
                                }
                                if (context instanceof Activity) {
                                    activity = (Activity) context;
                                    break;
                                }
                                context = ((ContextWrapper) context).getBaseContext();
                                context.getClass();
                            }
                            Window window = activity != null ? activity.getWindow() : null;
                            if (window != null) {
                                if (activity.getClass().getSimpleName().equals("BudsDetailedInfoActivity")) {
                                    window.setStatusBarColor(0);
                                } else {
                                    window.setStatusBarColor(ColorKt.h(colorScheme2.p));
                                }
                                new WindowInsetsControllerCompat(window, view2).d(!z);
                            }
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                composerImplO.J((Function0) objF);
                composerImplO.T(false);
            }
            composableLambdaImpl2 = composableLambdaImpl;
            MaterialThemeKt.a(colorScheme2, null, TypeKt.c, composableLambdaImpl2, composerImplO, 3456);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new w4(z, composableLambdaImpl2, i);
        }
    }
}
