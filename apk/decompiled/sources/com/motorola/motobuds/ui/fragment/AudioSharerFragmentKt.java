package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TabPosition;
import androidx.compose.material3.TabRowDefaults;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontListFontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.TextUnitKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.fragment.AudioSharerFragmentKt;
import com.motorola.motobuds.ui.theme.ColorKt;
import defpackage.l;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"MotoBuds_rowRelease"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AudioSharerFragmentKt {
    public static final void a(final int i, final boolean z, final Function1 function1, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i2) {
        int i3;
        function1.getClass();
        ComposerImpl composerImplO = composer.o(-397030208);
        if ((i2 & 6) == 0) {
            i3 = (composerImplO.h(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImplO.c(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImplO.k(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerImplO.k(composableLambdaImpl) ? 2048 : 1024;
        }
        int i4 = i3;
        if ((i4 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
        } else {
            final long j = DarkThemeKt.a(composerImplO) ? ColorKt.e0 : ColorKt.A;
            final long j2 = DarkThemeKt.a(composerImplO) ? ColorKt.a0 : ColorKt.D;
            Modifier modifierA = BackgroundKt.a(SizeKt.c, MaterialTheme.a(composerImplO).p, RectangleShapeKt.a);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composerImplO);
            composerImplO.e(-1323940314);
            int i5 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                l.v(i5, composerImplO, i5, function2);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            Modifier.Companion companion = Modifier.Companion.f;
            if (z) {
                composerImplO.e(-10979654);
                final List listH = CollectionsKt.H(StringResources_androidKt.a(R.string.audio_share_title, composerImplO), StringResources_androidKt.a(R.string.audio_join_title, composerImplO));
                SpacerKt.a(composerImplO, SizeKt.c(companion, 30.0f));
                final long j3 = j2;
                TabRowKt.a(i, SizeKt.a, 0L, 0L, ComposableLambdaKt.b(composerImplO, -1176392905, new Function3() { // from class: h2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        List list = (List) obj;
                        ((Integer) obj3).getClass();
                        list.getClass();
                        Modifier modifierA2 = ClipKt.a(PaddingKt.h(TabRowDefaults.b((TabPosition) list.get(i)), 24.0f, 0.0f, 2), RoundedCornerShapeKt.a);
                        TabRowDefaults.a.a(modifierA2, 3.0f, j2, (Composer) obj2, 48, 0);
                        return Unit.a;
                    }
                }), ComposableSingletons$AudioSharerFragmentKt.a, ComposableLambdaKt.b(composerImplO, -1132414665, new Function2() { // from class: i2
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r2v5 */
                    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r2v8 */
                    /* JADX WARN: Type inference failed for: r6v4 */
                    /* JADX WARN: Type inference failed for: r6v5 */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        int i6 = 3;
                        if ((((Integer) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            ?? r2 = 0;
                            final int i7 = 0;
                            for (Object obj3 : listH) {
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    CollectionsKt.e0();
                                    throw null;
                                }
                                String str = (String) obj3;
                                long j4 = i == i7 ? j3 : j;
                                Modifier modifierB = SizeKt.b(Modifier.Companion.f, 48.0f, 1);
                                composer2.e(-1633490746);
                                final Function1 function3 = function1;
                                boolean zI = composer2.I(function3) | composer2.h(i7);
                                Object objF = composer2.f();
                                if (zI || objF == Composer.Companion.a) {
                                    objF = new Function0() { // from class: k2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            function3.i(Integer.valueOf(i7));
                                            return Unit.a;
                                        }
                                    };
                                    composer2.C(objF);
                                }
                                composer2.G();
                                Modifier modifierC = ClickableKt.c(7, modifierB, (Function0) objF, r2);
                                composer2.e(733328855);
                                MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, r2, composer2);
                                composer2.e(-1323940314);
                                int p = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                                ComposeUiNode.b.getClass();
                                Function0 function4 = ComposeUiNode.Companion.b;
                                ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierC);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function4);
                                } else {
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                                Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                Function2 function5 = ComposeUiNode.Companion.j;
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                    e3.t(p, composer2, p, function5);
                                }
                                l.w(r2, composableLambdaImplC2, new SkippableUpdater(composer2), composer2, 2058660585);
                                Modifier modifierG = PaddingKt.g(SizeKt.a, 4.0f, 14.0f);
                                Font[] fontArr = new Font[1];
                                fontArr[r2] = FontKt.a(R.font.rookery_new_regular, null, 14);
                                List listAsList = Arrays.asList(fontArr);
                                listAsList.getClass();
                                Composer composer3 = composer2;
                                TextKt.b(str, modifierG, 0L, 0L, null, null, null, 0L, null, new TextAlign(i6), 0L, 0, false, 0, 0, null, new TextStyle(j4, TextUnitKt.b(20), FontWeight.m, new FontListFontFamily(listAsList), 0L, 0, 0L, 16777176), composer3, 48, 0, 65020);
                                e3.v(composer3);
                                composer2 = composer3;
                                i7 = i8;
                                r2 = r2 == true ? 1 : 0;
                                i6 = i6;
                            }
                        }
                        return Unit.a;
                    }
                }), composerImplO, (i4 & 14) | 1794096);
                composerImplO.T(false);
            } else {
                composerImplO.e(-9097737);
                SpacerKt.a(composerImplO, SizeKt.c(companion, 78.0f));
                composerImplO.T(false);
            }
            composableLambdaImpl.invoke(composerImplO, Integer.valueOf((i4 >> 9) & 14));
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2() { // from class: j2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AudioSharerFragmentKt.a(i, z, function1, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }
}
