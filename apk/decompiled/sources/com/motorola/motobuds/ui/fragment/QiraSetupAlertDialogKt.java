package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.font.FontListFontFamily;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.fragment.ComposableSingletons$QiraSetupAlertDialogKt;
import com.motorola.motobuds.ui.fragment.QiraSetupAlertDialogKt;
import com.motorola.motobuds.ui.theme.TypeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"MotoBuds_rowRelease"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class QiraSetupAlertDialogKt {
    public static final void a(final Function0 function0, final Function0 function1, final Function0 function2, final int i, Composer composer, final int i2) {
        int i3;
        function0.getClass();
        function1.getClass();
        ComposerImpl composerImplO = composer.o(-565235900);
        if ((i2 & 48) == 0) {
            i3 = (composerImplO.k(function1) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImplO.k(function2) ? 256 : 128;
        }
        if (((i3 | 1024) & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.n0();
            if ((i2 & 1) == 0 || composerImplO.Z()) {
                i = R.drawable.qira_setup_dialog_banner;
            } else {
                composerImplO.v();
            }
            composerImplO.U();
            AndroidDialog_androidKt.a(function0, new DialogProperties(true, true, false), ComposableLambdaKt.b(composerImplO, -1252712691, new Function2() { // from class: rb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    long j;
                    Composer composer2 = (Composer) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        float fA = PrimitiveResources_androidKt.a(R.dimen.corner_radius_24dp, composer2);
                        boolean zA = DarkThemeKt.a(composer2);
                        Modifier modifierA = ClipKt.a(SizeKt.p(SizeKt.n(Modifier.Companion.f, PrimitiveResources_androidKt.a(R.dimen.qira_card_size, composer2))), RoundedCornerShapeKt.b(fA));
                        RoundedCornerShape roundedCornerShapeB = RoundedCornerShapeKt.b(fA);
                        if (zA) {
                            composer2.e(-1266037004);
                            j = MaterialTheme.a(composer2).p;
                            composer2.G();
                        } else {
                            composer2.e(-1266036398);
                            composer2.G();
                            j = Color.c;
                        }
                        CardColors cardColorsA = CardDefaults.a(j, composer2);
                        CardElevation cardElevationB = CardDefaults.b(62, composer2);
                        final int i4 = i;
                        final Function0 function3 = function1;
                        final Function0 function4 = function2;
                        CardKt.a(modifierA, roundedCornerShapeB, cardColorsA, cardElevationB, null, ComposableLambdaKt.b(composer2, 1061842395, new Function3() { // from class: tb
                            @Override // kotlin.jvm.functions.Function3
                            public final Object g(Object obj3, Object obj4, Object obj5) {
                                Function0 function5;
                                Function2 function6;
                                Composer composer3 = (Composer) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((ColumnScope) obj3).getClass();
                                if ((iIntValue & 17) == 16 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    FillElement fillElement = SizeKt.a;
                                    Modifier modifierC = ScrollKt.c(fillElement, ScrollKt.b(composer3));
                                    composer3.e(-483455358);
                                    Arrangement$Top$1 arrangement$Top$1 = Arrangement.c;
                                    BiasAlignment.Horizontal horizontal = Alignment.Companion.k;
                                    MeasurePolicy measurePolicyA = ColumnKt.a(arrangement$Top$1, horizontal, composer3);
                                    composer3.e(-1323940314);
                                    int p = composer3.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                    ComposeUiNode.b.getClass();
                                    Function0 function7 = ComposeUiNode.Companion.b;
                                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierC);
                                    if (composer3.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        composer3.t(function7);
                                    } else {
                                        composer3.A();
                                    }
                                    Function2 function8 = ComposeUiNode.Companion.g;
                                    Updater.a(composer3, measurePolicyA, function8);
                                    Function2 function9 = ComposeUiNode.Companion.f;
                                    Updater.a(composer3, persistentCompositionLocalMapZ, function9);
                                    Function2 function10 = ComposeUiNode.Companion.j;
                                    if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                        e3.t(p, composer3, p, function10);
                                    }
                                    e3.w(composer3, composableLambdaImplC, composer3, 0, 2058660585);
                                    ImageKt.a(PainterResources_androidKt.a(i4, composer3), null, SizeKt.c(fillElement, 200.0f), ContentScale.Companion.a, 0.0f, null, composer3, 25008, 104);
                                    Modifier modifierJ = PaddingKt.j(PaddingKt.h(fillElement, 20.0f, 0.0f, 2), 0.0f, 16.0f, 0.0f, 0.0f, 13);
                                    composer3.e(-483455358);
                                    MeasurePolicy measurePolicyA2 = ColumnKt.a(arrangement$Top$1, horizontal, composer3);
                                    composer3.e(-1323940314);
                                    int p2 = composer3.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer3.z();
                                    ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierJ);
                                    if (composer3.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        function5 = function7;
                                        composer3.t(function5);
                                    } else {
                                        function5 = function7;
                                        composer3.A();
                                    }
                                    Updater.a(composer3, measurePolicyA2, function8);
                                    Updater.a(composer3, persistentCompositionLocalMapZ2, function9);
                                    if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p2))) {
                                        function6 = function10;
                                        e3.t(p2, composer3, p2, function6);
                                    } else {
                                        function6 = function10;
                                    }
                                    e3.w(composer3, composableLambdaImplC2, composer3, 0, 2058660585);
                                    String strA = StringResources_androidKt.a(R.string.qira_dialog_title, composer3);
                                    FontListFontFamily fontListFontFamily = TypeKt.b;
                                    Function2 function11 = function6;
                                    Function0 function12 = function5;
                                    TextKt.b(strA, fillElement, MaterialTheme.a(composer3).q, TextUnitKt.b(22), null, null, fontListFontFamily, 0L, null, new TextAlign(5), TextUnitKt.b(28), 0, false, 0, 0, null, null, composer3, 1575984, 6, 129456);
                                    SpacerKt.a(composer3, SizeKt.c(Modifier.Companion.f, 8.0f));
                                    String strA2 = StringResources_androidKt.a(R.string.qira_dialog_body, composer3);
                                    FontListFontFamily fontListFontFamily2 = TypeKt.a;
                                    long jB = TextUnitKt.b(14);
                                    long jB2 = TextUnitKt.b(20);
                                    TextKt.b(strA2, fillElement, MaterialTheme.a(composer3).s, jB, null, null, fontListFontFamily2, TextUnitKt.a(0.25d), null, new TextAlign(5), jB2, 0, false, 0, 0, null, null, composer3, 14158896, 6, 129328);
                                    e3.v(composer3);
                                    Modifier modifierI = PaddingKt.i(fillElement, 16.0f, 20.0f, 16.0f, 16.0f);
                                    Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(8.0f);
                                    composer3.e(-483455358);
                                    MeasurePolicy measurePolicyA3 = ColumnKt.a(spacedAlignedG, Alignment.Companion.l, composer3);
                                    composer3.e(-1323940314);
                                    int p3 = composer3.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ3 = composer3.z();
                                    ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierI);
                                    if (composer3.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        composer3.t(function12);
                                    } else {
                                        composer3.A();
                                    }
                                    Updater.a(composer3, measurePolicyA3, function8);
                                    Updater.a(composer3, persistentCompositionLocalMapZ3, function9);
                                    if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p3))) {
                                        e3.t(p3, composer3, p3, function11);
                                    }
                                    e3.w(composer3, composableLambdaImplC3, composer3, 0, 2058660585);
                                    Modifier modifierC2 = SizeKt.c(fillElement, PrimitiveResources_androidKt.a(R.dimen.size_48dp, composer3));
                                    RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.a;
                                    ButtonKt.a(function3, modifierC2, false, roundedCornerShape, ButtonDefaults.a(ColorResources_androidKt.a(R.color.qira_primary, composer3), Color.c, composer3, 12), null, null, null, null, ComposableSingletons$QiraSetupAlertDialogKt.a, composer3, 805306368, 484);
                                    ButtonKt.c(function4, SizeKt.c(fillElement, PrimitiveResources_androidKt.a(R.dimen.size_48dp, composer3)), false, roundedCornerShape, ButtonDefaults.c(0L, MaterialTheme.a(composer3).q, composer3, 13), null, null, ComposableSingletons$QiraSetupAlertDialogKt.b, composer3, 805306368, 484);
                                    composer3.G();
                                    composer3.H();
                                    composer3.G();
                                    composer3.G();
                                    composer3.G();
                                    composer3.H();
                                    composer3.G();
                                    composer3.G();
                                }
                                return Unit.a;
                            }
                        }), composer2, 196608, 16);
                    }
                    return Unit.a;
                }
            }), composerImplO, 438);
        }
        final int i4 = i;
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2() { // from class: sb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    QiraSetupAlertDialogKt.a(function0, function1, function2, i4, (Composer) obj, RecomposeScopeImplKt.a(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }
}
