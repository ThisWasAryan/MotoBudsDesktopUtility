package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.ClickableTextKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontListFontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.ComposeUtilsKt;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import defpackage.i1;
import defpackage.j1;
import defpackage.k;
import defpackage.k1;
import defpackage.l;
import defpackage.l1;
import defpackage.u;
import defpackage.u0;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002¨\u0006\u0002²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "joinState", "MotoBuds_rowRelease"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AudioJoinerContentKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v45 */
    public static final void a(BudsDetailedInfoViewModel budsDetailedInfoViewModel, Function0 function0, Composer composer, int i) {
        BiasAlignment.Horizontal horizontal;
        Arrangement$Top$1 arrangement$Top$1;
        Object obj;
        BiasAlignment.Horizontal horizontal2;
        Object obj2;
        int i2;
        boolean z;
        Modifier.Companion companion;
        boolean z2;
        boolean z3;
        ComposerImpl composerImpl;
        Modifier.Companion companion2;
        ComposerImpl composerImpl2;
        ?? r3;
        ComposerImpl composerImpl3;
        BudsDetailedInfoViewModel budsDetailedInfoViewModel2 = budsDetailedInfoViewModel;
        String str = "Moto Buds";
        budsDetailedInfoViewModel2.getClass();
        function0.getClass();
        ComposerImpl composerImplO = composer.o(-947149023);
        int i3 = i | (composerImplO.k(budsDetailedInfoViewModel2) ? 4 : 2) | (composerImplO.k(function0) ? 32 : 16);
        if ((i3 & 19) == 18 && composerImplO.r()) {
            composerImplO.v();
            composerImpl3 = composerImplO;
        } else {
            MutableState mutableStateA = LiveDataAdapterKt.a(budsDetailedInfoViewModel2.M0, composerImplO);
            try {
                String name = budsDetailedInfoViewModel2.B().getName();
                if (name != null) {
                    str = name;
                }
            } catch (SecurityException unused) {
            }
            String str2 = (String) budsDetailedInfoViewModel2.n1.g;
            String str3 = (String) budsDetailedInfoViewModel2.p1.g;
            Object[] objArr = new Object[0];
            SaverKt$Saver$1 saverKt$Saver$1 = ScrollState.i;
            composerImplO.e(1849434622);
            Object objF = composerImplO.f();
            Object obj3 = Composer.Companion.a;
            if (objF == obj3) {
                objF = new defpackage.g(3);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            ScrollState scrollState = (ScrollState) RememberSaveableKt.b(objArr, saverKt$Saver$1, (Function0) objF, composerImplO, 4);
            Modifier modifierA = BackgroundKt.a(SizeKt.c, MaterialTheme.a(composerImplO).p, RectangleShapeKt.a);
            composerImplO.e(-483455358);
            Arrangement$Top$1 arrangement$Top$2 = Arrangement.c;
            BiasAlignment.Horizontal horizontal3 = Alignment.Companion.k;
            MeasurePolicy measurePolicyA = ColumnKt.a(arrangement$Top$2, horizontal3, composerImplO);
            composerImplO.e(-1323940314);
            int p = composerImplO.getP();
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            String str4 = str;
            Function0 function1 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function1);
            } else {
                composerImplO.A();
            }
            Function2 function2 = ComposeUiNode.Companion.g;
            Updater.a(composerImplO, measurePolicyA, function2);
            Function2 function3 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO, function3);
            Function2 function4 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p))) {
                l.v(p, composerImplO, p, function4);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.a;
            Modifier modifierC = ScrollKt.c(columnScopeInstance.b(true), scrollState);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA2 = ColumnKt.a(arrangement$Top$2, horizontal3, composerImplO);
            composerImplO.e(-1323940314);
            int p2 = composerImplO.getP();
            PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierC);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function1);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA2, function2);
            Updater.a(composerImplO, persistentCompositionLocalMapO2, function3);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p2))) {
                l.v(p2, composerImplO, p2, function4);
            }
            l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
            FillElement fillElement = SizeKt.a;
            Modifier modifierH = PaddingKt.h(SizeKt.p(fillElement), 0.0f, 12.0f, 1);
            composerImplO.e(-483455358);
            BiasAlignment.Horizontal horizontal4 = Alignment.Companion.l;
            MeasurePolicy measurePolicyA3 = ColumnKt.a(arrangement$Top$2, horizontal4, composerImplO);
            composerImplO.e(-1323940314);
            int p3 = composerImplO.getP();
            PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierH);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function1);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA3, function2);
            Updater.a(composerImplO, persistentCompositionLocalMapO3, function3);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p3))) {
                l.v(p3, composerImplO, p3, function4);
            }
            l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
            int iIntValue = ((Number) mutableStateA.getF()).intValue();
            BiasAlignment.Vertical vertical = Alignment.Companion.i;
            Arrangement$Center$1 arrangement$Center$1 = Arrangement.e;
            Modifier.Companion companion3 = Modifier.Companion.f;
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    composerImplO.e(1553645795);
                    boolean zA = DarkThemeKt.a(composerImplO);
                    composerImplO.e(-483455358);
                    MeasurePolicy measurePolicyA4 = ColumnKt.a(arrangement$Center$1, horizontal4, composerImplO);
                    composerImplO.e(-1323940314);
                    int p4 = composerImplO.getP();
                    PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
                    ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(fillElement);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function1);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicyA4, function2);
                    Updater.a(composerImplO, persistentCompositionLocalMapO4, function3);
                    if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p4))) {
                        l.v(p4, composerImplO, p4, function4);
                    }
                    l.y(composerImplO, composableLambdaImplC4, composerImplO, 0, 2058660585);
                    composerImplO.e(693286680);
                    MeasurePolicy measurePolicyA5 = RowKt.a(arrangement$Center$1, vertical, composerImplO);
                    composerImplO.e(-1323940314);
                    int p5 = composerImplO.getP();
                    PersistentCompositionLocalMap persistentCompositionLocalMapO5 = composerImplO.O();
                    ComposableLambdaImpl composableLambdaImplC5 = LayoutKt.c(fillElement);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function1);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicyA5, function2);
                    Updater.a(composerImplO, persistentCompositionLocalMapO5, function3);
                    if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p5))) {
                        l.v(p5, composerImplO, p5, function4);
                    }
                    l.y(composerImplO, composableLambdaImplC5, composerImplO, 0, 2058660585);
                    Modifier modifierK = SizeKt.k(companion3, 260.0f);
                    composerImplO.e(1849434622);
                    Object objF2 = composerImplO.f();
                    if (objF2 == obj3) {
                        objF2 = new k(8);
                        composerImplO.C(objF2);
                    }
                    Function1 function5 = (Function1) objF2;
                    composerImplO.T(false);
                    composerImplO.e(-1746271574);
                    boolean zC = composerImplO.c(zA) | composerImplO.I(str2) | composerImplO.I(str3);
                    Object objF3 = composerImplO.f();
                    if (zC || objF3 == obj3) {
                        objF3 = new l1(str2, str3, zA);
                        composerImplO.C(objF3);
                    }
                    composerImplO.T(false);
                    companion2 = companion3;
                    AndroidView_androidKt.a(function5, modifierK, (Function1) objF3, composerImplO, 54, 0);
                    l.z(composerImplO, false, true, false, false);
                    i2 = -1633490746;
                    TextKt.b(StringResources_androidKt.a(R.string.audio_sharing_in_progress, composerImplO), PaddingKt.j(companion2, 0.0f, 16.0f, 0.0f, 0.0f, 13), 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composerImplO).s, TextUnitKt.b(14), null, FontFamilyKt.a(FontKt.a(R.font.rookery_new_regular, null, 14)), 0L, 0, 0L, 16777180), composerImplO, 48, 0, 65020);
                    ComposerImpl composerImpl4 = composerImplO;
                    l.z(composerImpl4, false, true, false, false);
                    composerImpl4.T(false);
                    z3 = true;
                    arrangement$Top$1 = arrangement$Top$2;
                    horizontal = horizontal3;
                    horizontal2 = horizontal4;
                    obj = mutableStateA;
                    z2 = false;
                    obj2 = obj3;
                    composerImpl2 = composerImpl4;
                } else if (iIntValue != 2) {
                    composerImplO.e(1555908547);
                    composerImplO.T(false);
                    z2 = false;
                    obj2 = obj3;
                    horizontal2 = horizontal4;
                    composerImpl = composerImplO;
                    companion = companion3;
                    obj = mutableStateA;
                    horizontal = horizontal3;
                    arrangement$Top$1 = arrangement$Top$2;
                    i2 = -1633490746;
                    z3 = true;
                } else {
                    composerImplO.e(1546547725);
                    composerImplO.e(-483455358);
                    MeasurePolicy measurePolicyA6 = ColumnKt.a(arrangement$Center$1, horizontal4, composerImplO);
                    composerImplO.e(-1323940314);
                    int p6 = composerImplO.getP();
                    PersistentCompositionLocalMap persistentCompositionLocalMapO6 = composerImplO.O();
                    ComposableLambdaImpl composableLambdaImplC6 = LayoutKt.c(fillElement);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function1);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicyA6, function2);
                    Updater.a(composerImplO, persistentCompositionLocalMapO6, function3);
                    if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p6))) {
                        l.v(p6, composerImplO, p6, function4);
                    }
                    l.y(composerImplO, composableLambdaImplC6, composerImplO, 0, 2058660585);
                    Modifier modifierK2 = SizeKt.k(companion3, 225.0f);
                    composerImplO.e(1849434622);
                    Object objF4 = composerImplO.f();
                    if (objF4 == obj3) {
                        objF4 = new k(6);
                        composerImplO.C(objF4);
                    }
                    Function1 function6 = (Function1) objF4;
                    composerImplO.T(false);
                    composerImplO.e(-1633490746);
                    boolean zI = composerImplO.I(str2) | composerImplO.I(str3);
                    Object objF5 = composerImplO.f();
                    if (zI || objF5 == obj3) {
                        r3 = 0;
                        objF5 = new j1(str2, 0, str3, false);
                        composerImplO.C(objF5);
                    } else {
                        r3 = 0;
                    }
                    composerImplO.T(r3);
                    AndroidView_androidKt.a(function6, modifierK2, (Function1) objF5, composerImplO, 54, 0);
                    l.z(composerImplO, r3, true, r3, r3);
                    AnnotatedString annotatedStringA = ComposeUtilsKt.a(R.string.join_audio_gesture_instructions, composerImplO);
                    companion2 = companion3;
                    Modifier modifierJ = PaddingKt.j(companion2, 48.0f, 16.0f, 48.0f, 0.0f, 8);
                    Font[] fontArr = new Font[1];
                    fontArr[r3] = FontKt.a(R.font.rookery_new_regular, null, 14);
                    TextStyle textStyle = new TextStyle(MaterialTheme.a(composerImplO).s, TextUnitKt.b(12), null, FontFamilyKt.a(fontArr), 0L, 3, 0L, 16744412);
                    i2 = -1633490746;
                    composerImplO.e(-1633490746);
                    boolean zI2 = composerImplO.I(annotatedStringA) | ((i3 & 112) == 32);
                    Object objF6 = composerImplO.f();
                    if (zI2 || objF6 == obj3) {
                        z2 = false;
                        objF6 = new k1(annotatedStringA, function0, 0);
                        composerImplO.C(objF6);
                    } else {
                        z2 = false;
                    }
                    composerImplO.T(z2);
                    ClickableTextKt.a(annotatedStringA, modifierJ, textStyle, false, 0, 0, null, (Function1) objF6, composerImplO, 0);
                    ComposerImpl composerImpl5 = composerImplO;
                    composerImpl5.T(z2);
                    obj2 = obj3;
                    obj = mutableStateA;
                    horizontal2 = horizontal4;
                    z3 = true;
                    horizontal = horizontal3;
                    arrangement$Top$1 = arrangement$Top$2;
                    composerImpl2 = composerImpl5;
                }
                companion = companion2;
                composerImpl = composerImpl2;
            } else {
                horizontal = horizontal3;
                arrangement$Top$1 = arrangement$Top$2;
                composerImplO.e(1548964361);
                composerImplO.e(-483455358);
                MeasurePolicy measurePolicyA7 = ColumnKt.a(arrangement$Center$1, horizontal4, composerImplO);
                composerImplO.e(-1323940314);
                int p7 = composerImplO.getP();
                PersistentCompositionLocalMap persistentCompositionLocalMapO7 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC7 = LayoutKt.c(fillElement);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function1);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyA7, function2);
                Updater.a(composerImplO, persistentCompositionLocalMapO7, function3);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p7))) {
                    l.v(p7, composerImplO, p7, function4);
                }
                l.y(composerImplO, composableLambdaImplC7, composerImplO, 0, 2058660585);
                SpacerKt.a(composerImplO, SizeKt.c(companion3, 12.0f));
                String strA = StringResources_androidKt.a(R.string.audio_share_sharing_bud_message, composerImplO);
                FontListFontFamily fontListFontFamilyA = FontFamilyKt.a(FontKt.a(R.font.rookery_new_regular, null, 14));
                long jB = TextUnitKt.b(16);
                FontWeight fontWeight = FontWeight.m;
                obj = mutableStateA;
                horizontal2 = horizontal4;
                TextKt.b(strA, PaddingKt.j(companion3, 0.0f, 12.0f, 0.0f, 16.0f, 5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composerImplO).s, jB, fontWeight, fontListFontFamilyA, 0L, 3, 0L, 16744408), composerImplO, 0, 0, 65532);
                composerImplO.e(693286680);
                MeasurePolicy measurePolicyA8 = RowKt.a(arrangement$Center$1, vertical, composerImplO);
                composerImplO.e(-1323940314);
                int p8 = composerImplO.getP();
                PersistentCompositionLocalMap persistentCompositionLocalMapO8 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC8 = LayoutKt.c(fillElement);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function1);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyA8, function2);
                Updater.a(composerImplO, persistentCompositionLocalMapO8, function3);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(p8))) {
                    l.v(p8, composerImplO, p8, function4);
                }
                l.y(composerImplO, composableLambdaImplC8, composerImplO, 0, 2058660585);
                ImageKt.a(PainterResources_androidKt.a(R.drawable.left_circles, composerImplO), null, SizeKt.k(companion3, 36.0f), null, 0.0f, ColorFilter.Companion.a(MaterialTheme.a(composerImplO).q, 5), composerImplO, 432, 56);
                Modifier modifierK3 = SizeKt.k(PaddingKt.h(companion3, 5.0f, 0.0f, 2), 225.0f);
                composerImplO.e(1849434622);
                Object objF7 = composerImplO.f();
                obj2 = obj3;
                if (objF7 == obj2) {
                    objF7 = new k(7);
                    composerImplO.C(objF7);
                }
                Function1 function7 = (Function1) objF7;
                composerImplO.T(false);
                i2 = -1633490746;
                composerImplO.e(-1633490746);
                boolean zI3 = composerImplO.I(str2) | composerImplO.I(str3);
                Object objF8 = composerImplO.f();
                if (zI3 || objF8 == obj2) {
                    z = false;
                    objF8 = new j1(str2, 1, str3, false);
                    composerImplO.C(objF8);
                } else {
                    z = false;
                }
                composerImplO.T(z);
                AndroidView_androidKt.a(function7, modifierK3, (Function1) objF8, composerImplO, 54, 0);
                ImageKt.a(PainterResources_androidKt.a(R.drawable.right_circles, composerImplO), null, SizeKt.k(companion3, 36.0f), null, 0.0f, ColorFilter.Companion.a(MaterialTheme.a(composerImplO).q, 5), composerImplO, 432, 56);
                l.z(composerImplO, false, true, false, false);
                TextKt.b(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composerImplO).q, TextUnitKt.b(22), fontWeight, FontFamilyKt.a(FontKt.a(R.font.rookery_new_regular, null, 14)), 0L, 0, 0L, 16777176), composerImplO, 0, 0, 65534);
                TextKt.b(StringResources_androidKt.a(R.string.temporarily_visible_to_everyone, composerImplO), PaddingKt.j(companion3, 0.0f, 8.0f, 0.0f, 0.0f, 13), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composerImplO).A, TextUnitKt.b(12), null, FontFamilyKt.a(FontKt.a(R.font.rookery_new_regular, null, 14)), 0L, 0, 0L, 16777180), composerImplO, 48, 0, 65532);
                companion = companion3;
                TextKt.b(StringResources_androidKt.a(R.string.please_wait_for_others_to_allow_your_joining, composerImplO), PaddingKt.j(companion3, 0.0f, 24.0f, 0.0f, 0.0f, 13), 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composerImplO).s, TextUnitKt.b(12), null, FontFamilyKt.a(FontKt.a(R.font.rookery_new_regular, null, 14)), 0L, 0, 0L, 16777180), composerImplO, 48, 0, 65020);
                ComposerImpl composerImpl6 = composerImplO;
                z2 = false;
                z3 = true;
                l.z(composerImpl6, false, true, false, false);
                composerImpl6.T(false);
                composerImpl = composerImpl6;
            }
            composerImpl.T(z2);
            composerImpl.T(z3);
            composerImpl.T(z2);
            composerImpl.G();
            composerImpl.G();
            composerImpl.H();
            composerImpl.G();
            composerImpl.G();
            Modifier modifierI = PaddingKt.i(columnScopeInstance.a(companion, horizontal2), 20.0f, 12.0f, 20.0f, 12.0f);
            ComposerImpl composerImpl7 = composerImpl;
            ButtonColors buttonColorsA = ButtonDefaults.a(MaterialTheme.a(composerImpl).q, MaterialTheme.a(composerImpl).p, composerImpl7, 12);
            RoundedCornerShape roundedCornerShapeA = RoundedCornerShapeKt.a();
            composerImpl7.e(i2);
            Object obj4 = obj;
            boolean zI4 = composerImpl7.I(obj4) | composerImpl7.k(budsDetailedInfoViewModel);
            Object objF9 = composerImpl7.f();
            if (zI4 || objF9 == obj2) {
                objF9 = new u0(budsDetailedInfoViewModel, 1, obj4);
                composerImpl7.C(objF9);
            }
            composerImpl7.G();
            budsDetailedInfoViewModel2 = budsDetailedInfoViewModel;
            ButtonKt.a((Function0) objF9, modifierI, false, roundedCornerShapeA, buttonColorsA, null, null, null, null, ComposableLambdaKt.b(composerImpl7, 1453885179, new i1(0, obj4)), composerImpl7, 805306368, 484);
            FillElement fillElement2 = SizeKt.a;
            companion.K(fillElement2);
            Modifier modifierI2 = PaddingKt.i(fillElement2, 24.0f, 0.0f, 24.0f, 16.0f);
            composerImpl7.e(733328855);
            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composerImpl7);
            composerImpl7.e(-1323940314);
            int iA = ComposablesKt.a(composerImpl7);
            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composerImpl7.z();
            Function0 function0A = ComposeUiNode.Companion.a();
            ComposableLambdaImpl composableLambdaImplC9 = LayoutKt.c(modifierI2);
            composerImpl7.q();
            if (composerImpl7.getO()) {
                composerImpl7.t(function0A);
            } else {
                composerImpl7.A();
            }
            Updater.a(composerImpl7, measurePolicyC, ComposeUiNode.Companion.c());
            Updater.a(composerImpl7, persistentCompositionLocalMapZ, ComposeUiNode.Companion.d());
            Function2 function2B = ComposeUiNode.Companion.b();
            if (composerImpl7.getO() || !Intrinsics.a(composerImpl7.f(), Integer.valueOf(iA))) {
                l.v(iA, composerImpl7, iA, function2B);
            }
            composableLambdaImplC9.g(SkippableUpdater.a(composerImpl7), composerImpl7, 0);
            composerImpl7.e(2058660585);
            Modifier modifierC2 = BoxScopeInstance.a.c(companion, Alignment.Companion.c);
            composerImpl7.e(-483455358);
            MeasurePolicy measurePolicyA9 = ColumnKt.a(arrangement$Top$1, horizontal, composerImpl7);
            composerImpl7.e(-1323940314);
            int iA2 = ComposablesKt.a(composerImpl7);
            PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composerImpl7.z();
            Function0 function0A2 = ComposeUiNode.Companion.a();
            ComposableLambdaImpl composableLambdaImplC10 = LayoutKt.c(modifierC2);
            composerImpl7.q();
            if (composerImpl7.getO()) {
                composerImpl7.t(function0A2);
            } else {
                composerImpl7.A();
            }
            Updater.a(composerImpl7, measurePolicyA9, ComposeUiNode.Companion.c());
            Updater.a(composerImpl7, persistentCompositionLocalMapZ2, ComposeUiNode.Companion.d());
            Function2 function2B2 = ComposeUiNode.Companion.b();
            if (composerImpl7.getO() || !Intrinsics.a(composerImpl7.f(), Integer.valueOf(iA2))) {
                l.v(iA2, composerImpl7, iA2, function2B2);
            }
            composableLambdaImplC10.g(SkippableUpdater.a(composerImpl7), composerImpl7, 0);
            composerImpl7.e(2058660585);
            ImageKt.a(PainterResources_androidKt.a(R.drawable.info_icon, composerImpl7), null, null, null, 0.0f, null, composerImpl7, 48, 124);
            TextKt.b(StringResources_androidKt.a(R.string.audio_sharer_footer_message, composerImpl7), PaddingKt.j(companion, 0.0f, 8.0f, 0.0f, 0.0f, 13), 0L, 0L, null, null, null, 0L, null, new TextAlign(5), 0L, 0, false, 0, 0, null, b(composerImpl7), composerImpl7, 48, 0, 65020);
            ComposerImpl composerImpl8 = composerImpl7;
            composerImpl8.G();
            composerImpl8.H();
            composerImpl8.G();
            composerImpl8.G();
            composerImpl8.G();
            composerImpl8.H();
            composerImpl8.G();
            composerImpl8.G();
            composerImpl8.G();
            composerImpl8.H();
            composerImpl8.G();
            composerImpl8.G();
            composerImpl3 = composerImpl8;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl3.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new u(budsDetailedInfoViewModel2, function0, i);
        }
    }

    public static final TextStyle b(Composer composer) {
        composer.e(218582803);
        List listAsList = Arrays.asList(FontKt.a(R.font.rookery_new_regular, null, 14));
        listAsList.getClass();
        TextStyle textStyle = new TextStyle(MaterialTheme.a(composer).s, TextUnitKt.b(14), null, new FontListFontFamily(listAsList), 0L, 0, 0L, 16777180);
        composer.G();
        return textStyle;
    }
}
