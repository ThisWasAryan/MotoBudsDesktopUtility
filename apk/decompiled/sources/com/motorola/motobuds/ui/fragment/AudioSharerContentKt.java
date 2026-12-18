package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.ClickableTextKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.audioshare.AudioShareBudBeacon;
import com.motorola.motobuds.ui.ComposeUtilsKt;
import com.motorola.motobuds.ui.fragment.AudioSharerContentKt;
import com.motorola.motobuds.viewmodel.AudioShareViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import defpackage.k;
import defpackage.k1;
import defpackage.l;
import defpackage.l1;
import defpackage.q1;
import defpackage.r1;
import defpackage.u0;
import defpackage.w1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002¨\u0006\u0005²\u0006\u0012\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0004\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002"}, d2 = {"", "Lcom/motorola/motobuds/audioshare/AudioShareBudBeacon;", "scannedDevices", "", "isAnyConnecting", "MotoBuds_rowRelease"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AudioSharerContentKt {
    public static final void a(final boolean z, final BudsDetailedInfoViewModel budsDetailedInfoViewModel, final AudioShareViewModel audioShareViewModel, final Function1 function1, final Function0 function0, Composer composer, final int i) {
        budsDetailedInfoViewModel.getClass();
        audioShareViewModel.getClass();
        function1.getClass();
        function0.getClass();
        ComposerImpl composerImplO = composer.o(1024655449);
        int i2 = i | (composerImplO.c(z) ? 4 : 2) | (composerImplO.k(budsDetailedInfoViewModel) ? 32 : 16) | (composerImplO.k(audioShareViewModel) ? 256 : 128) | (composerImplO.k(function1) ? 2048 : 1024) | (composerImplO.k(function0) ? 16384 : 8192);
        if ((i2 & 9363) == 9362 && composerImplO.r()) {
            composerImplO.v();
        } else {
            boolean zE = audioShareViewModel.j.e();
            MutableState mutableStateA = SnapshotStateKt.a(audioShareViewModel.q, composerImplO);
            Object[] objArr = new Object[0];
            composerImplO.e(1849434622);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF == composer$Companion$Empty$1) {
                objF = new defpackage.g(4);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            MutableState mutableState = (MutableState) RememberSaveableKt.b(objArr, null, (Function0) objF, composerImplO, 6);
            List list = (List) mutableStateA.getF();
            composerImplO.e(-1633490746);
            boolean zI = composerImplO.I(mutableStateA) | composerImplO.I(mutableState);
            Object objF2 = composerImplO.f();
            if (zI || objF2 == composer$Companion$Empty$1) {
                objF2 = new AudioSharerContentKt$AudioSharerContent$1$1(mutableStateA, mutableState, null);
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, list, (Function2) objF2);
            composerImplO.e(-1633490746);
            boolean zK = composerImplO.k(audioShareViewModel) | composerImplO.k(budsDetailedInfoViewModel);
            Object objF3 = composerImplO.f();
            if (zK || objF3 == composer$Companion$Empty$1) {
                objF3 = new AudioSharerContentKt$AudioSharerContent$2$1(audioShareViewModel, budsDetailedInfoViewModel, null);
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, Unit.a, (Function2) objF3);
            composerImplO.e(-1633490746);
            boolean zK2 = composerImplO.k(audioShareViewModel) | composerImplO.k(budsDetailedInfoViewModel);
            Object objF4 = composerImplO.f();
            if (zK2 || objF4 == composer$Companion$Empty$1) {
                objF4 = new q1(audioShareViewModel, 2, budsDetailedInfoViewModel);
                composerImplO.C(objF4);
            }
            Function1 function2 = (Function1) objF4;
            composerImplO.T(false);
            List list2 = (List) mutableStateA.getF();
            boolean zBooleanValue = ((Boolean) mutableState.getF()).booleanValue();
            composerImplO.e(5004770);
            boolean z2 = (i2 & 7168) == 2048;
            Object objF5 = composerImplO.f();
            if (z2 || objF5 == composer$Companion$Empty$1) {
                objF5 = new w1(0, function1);
                composerImplO.C(objF5);
            }
            composerImplO.T(false);
            b(zE, z, function2, list2, zBooleanValue, (Function1) objF5, function0, composerImplO, ((i2 << 6) & 3670016) | ((i2 << 3) & 112));
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2(z, budsDetailedInfoViewModel, audioShareViewModel, function1, function0, i) { // from class: x1
                public final /* synthetic */ boolean f;
                public final /* synthetic */ BudsDetailedInfoViewModel g;
                public final /* synthetic */ AudioShareViewModel h;
                public final /* synthetic */ Function1 i;
                public final /* synthetic */ Function0 j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iA = RecomposeScopeImplKt.a(1);
                    AudioSharerContentKt.a(this.f, this.g, this.h, this.i, this.j, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final boolean z, final boolean z2, final Function1 function1, final List list, final boolean z3, final Function1 function2, final Function0 function0, Composer composer, final int i) {
        int i2;
        boolean z4;
        String strA;
        boolean z5;
        final boolean z6;
        boolean z7;
        Function2 function3;
        function1.getClass();
        list.getClass();
        function2.getClass();
        function0.getClass();
        ComposerImpl composerImplO = composer.o(-924480673);
        if ((i & 6) == 0) {
            i2 = (composerImplO.c(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.c(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.k(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.k(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.c(z3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(function2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImplO.k(function0) ? 1048576 : 524288;
        }
        if ((599187 & i2) == 599186 && composerImplO.r()) {
            composerImplO.v();
        } else {
            Object[] objArr = new Object[0];
            SaverKt$Saver$1 saverKt$Saver$1 = ScrollState.i;
            composerImplO.e(1849434622);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF == composer$Companion$Empty$1) {
                objF = new defpackage.g(5);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            ScrollState scrollState = (ScrollState) RememberSaveableKt.b(objArr, saverKt$Saver$1, (Function0) objF, composerImplO, 4);
            Modifier modifierA = BackgroundKt.a(SizeKt.c, MaterialTheme.a(composerImplO).p, RectangleShapeKt.a);
            composerImplO.e(-483455358);
            Arrangement$Top$1 arrangement$Top$1 = Arrangement.c;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.k;
            MeasurePolicy measurePolicyA = ColumnKt.a(arrangement$Top$1, horizontal, composerImplO);
            composerImplO.e(-1323940314);
            int i3 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function4 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
            composerImplO.q();
            int i4 = i2;
            if (composerImplO.O) {
                composerImplO.t(function4);
            } else {
                composerImplO.A();
            }
            Function2 function5 = ComposeUiNode.Companion.g;
            Updater.a(composerImplO, measurePolicyA, function5);
            Function2 function6 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO, function6);
            Function2 function7 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i3))) {
                l.v(i3, composerImplO, i3, function7);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.a;
            Modifier modifierC = ScrollKt.c(columnScopeInstance.b(true), scrollState);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA2 = ColumnKt.a(arrangement$Top$1, horizontal, composerImplO);
            composerImplO.e(-1323940314);
            int i5 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierC);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function4);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA2, function5);
            Updater.a(composerImplO, persistentCompositionLocalMapO2, function6);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                l.v(i5, composerImplO, i5, function7);
            }
            l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
            FillElement fillElement = SizeKt.a;
            Modifier modifierA2 = AspectRatioKt.a(fillElement);
            composerImplO.e(733328855);
            BiasAlignment biasAlignment = Alignment.Companion.a;
            MeasurePolicy measurePolicyC = BoxKt.c(biasAlignment, false, composerImplO);
            composerImplO.e(-1323940314);
            int i6 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierA2);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function4);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC, function5);
            Updater.a(composerImplO, persistentCompositionLocalMapO3, function6);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i6))) {
                l.v(i6, composerImplO, i6, function7);
            }
            l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
            BiasAlignment biasAlignment2 = Alignment.Companion.g;
            BiasAlignment biasAlignment3 = Alignment.Companion.d;
            Modifier.Companion companion = Modifier.Companion.f;
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.a;
            if (z && z2) {
                composerImplO.e(966945398);
                if (list.isEmpty()) {
                    composerImplO.e(966965145);
                    Modifier modifierC2 = boxScopeInstance.c(SizeKt.k(companion, 250.0f), biasAlignment3);
                    composerImplO.e(1849434622);
                    Object objF2 = composerImplO.f();
                    if (objF2 == composer$Companion$Empty$1) {
                        objF2 = new k(13);
                        composerImplO.C(objF2);
                    }
                    composerImplO.T(false);
                    AndroidView_androidKt.a((Function1) objF2, modifierC2, null, composerImplO, 6, 4);
                    AnnotatedString annotatedStringA = ComposeUtilsKt.a(R.string.no_moto_buds_found_help, composerImplO);
                    Modifier modifierJ = PaddingKt.j(boxScopeInstance.c(companion, biasAlignment2), 0.0f, 16.0f, 0.0f, 0.0f, 13);
                    TextStyle textStyleB = AudioJoinerContentKt.b(composerImplO);
                    composerImplO.e(-1633490746);
                    boolean zI = composerImplO.I(annotatedStringA) | ((i4 & 3670016) == 1048576);
                    Object objF3 = composerImplO.f();
                    if (zI || objF3 == composer$Companion$Empty$1) {
                        objF3 = new k1(annotatedStringA, function0, 1);
                        composerImplO.C(objF3);
                    }
                    composerImplO.T(false);
                    ClickableTextKt.a(annotatedStringA, modifierJ, textStyleB, false, 0, 0, null, (Function1) objF3, composerImplO, 0);
                    composerImplO.T(false);
                    z5 = false;
                } else {
                    composerImplO.e(969022522);
                    Modifier modifierC3 = boxScopeInstance.c(SizeKt.k(companion, 225.0f), biasAlignment3);
                    composerImplO.e(1849434622);
                    Object objF4 = composerImplO.f();
                    if (objF4 == composer$Companion$Empty$1) {
                        objF4 = new k(12);
                        composerImplO.C(objF4);
                    }
                    composerImplO.T(false);
                    AndroidView_androidKt.a((Function1) objF4, modifierC3, null, composerImplO, 6, 4);
                    Modifier modifierG = PaddingKt.g(boxScopeInstance.c(fillElement, biasAlignment2), 20.0f, 20.0f);
                    Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(12.0f);
                    composerImplO.e(-1746271574);
                    boolean zK = composerImplO.k(list) | ((i4 & 57344) == 16384) | ((i4 & 458752) == 131072);
                    Object objF5 = composerImplO.f();
                    if (zK || objF5 == composer$Companion$Empty$1) {
                        objF5 = new l1(list, z3, function2);
                        composerImplO.C(objF5);
                    }
                    z5 = false;
                    composerImplO.T(false);
                    LazyDslKt.b(modifierG, null, null, false, spacedAlignedG, null, null, false, (Function1) objF5, composerImplO, 24576, 238);
                    composerImplO.T(false);
                }
                composerImplO.T(z5);
            } else {
                composerImplO.e(970945173);
                ImageKt.a(PainterResources_androidKt.a(R.drawable.img_no_devices_found, composerImplO), null, boxScopeInstance.c(SizeKt.k(companion, 225.0f), biasAlignment3), ContentScale.Companion.b, 0.0f, null, composerImplO, 24624, 104);
                if (z) {
                    composerImplO.e(1139714856);
                    strA = StringResources_androidKt.a(R.string.audio_share_scanning_text, composerImplO);
                    z4 = false;
                } else {
                    z4 = false;
                    composerImplO.e(971483612);
                    strA = StringResources_androidKt.a(R.string.audio_share_server_not_available, composerImplO);
                }
                composerImplO.T(z4);
                TextKt.b(strA, PaddingKt.j(boxScopeInstance.c(companion, biasAlignment2), 48.0f, 16.0f, 48.0f, 0.0f, 8), 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, AudioJoinerContentKt.b(composerImplO), composerImplO, 0, 0, 65020);
                z5 = false;
                composerImplO.T(false);
            }
            l.z(composerImplO, z5, true, z5, z5);
            l.z(composerImplO, z5, true, z5, z5);
            Modifier modifierI = PaddingKt.i(columnScopeInstance.a(companion, Alignment.Companion.l), 20.0f, 20.0f, 20.0f, 12.0f);
            ButtonColors buttonColorsA = ButtonDefaults.a(MaterialTheme.a(composerImplO).q, MaterialTheme.a(composerImplO).p, composerImplO, 12);
            RoundedCornerShape roundedCornerShapeA = RoundedCornerShapeKt.a();
            composerImplO.e(-1633490746);
            boolean z8 = ((i4 & 112) == 32) | ((i4 & 896) == 256);
            Object objF6 = composerImplO.f();
            if (z8 || objF6 == composer$Companion$Empty$1) {
                z6 = z2;
                z7 = false;
                objF6 = new r1(0, function1, z6);
                composerImplO.C(objF6);
            } else {
                z6 = z2;
                z7 = false;
            }
            composerImplO.T(z7);
            ButtonKt.a((Function0) objF6, modifierI, z, roundedCornerShapeA, buttonColorsA, null, null, null, null, ComposableLambdaKt.b(composerImplO, 331502789, new Function3() { // from class: s1
                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    int i7;
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((RowScope) obj).getClass();
                    if ((iIntValue & 17) == 16 && composer2.r()) {
                        composer2.v();
                    } else {
                        composer2.e(693286680);
                        MeasurePolicy measurePolicyA3 = RowKt.a(Arrangement.e, Alignment.Companion.i, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function8 = ComposeUiNode.Companion.b;
                        Modifier.Companion companion2 = Modifier.Companion.f;
                        ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(companion2);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function8);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyA3, ComposeUiNode.Companion.g);
                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function9 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function9);
                        }
                        l.w(0, composableLambdaImplC4, new SkippableUpdater(composer2), composer2, 2058660585);
                        boolean z9 = z6;
                        IconKt.a(PainterResources_androidKt.a(z9 ? R.drawable.pause_icon : R.drawable.play_icon, composer2), null, PaddingKt.j(SizeKt.k(companion2, 18.0f), 0.0f, 0.0f, 6.0f, 0.0f, 11), MaterialTheme.a(composer2).p, composer2, 432);
                        if (z9) {
                            composer2.e(-1676559701);
                            i7 = R.string.stop_sharing;
                        } else {
                            composer2.e(-1676558164);
                            i7 = R.string.start_sharing;
                        }
                        String strA2 = StringResources_androidKt.a(i7, composer2);
                        composer2.G();
                        TextKt.b(strA2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.b(composer2).m, composer2, 0, 0, 65534);
                        e3.v(composer2);
                    }
                    return Unit.a;
                }
            }), composerImplO, ((i4 << 6) & 896) | 805306368, 480);
            Modifier modifierI2 = PaddingKt.i(fillElement, 24.0f, 0.0f, 24.0f, 24.0f);
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC2 = BoxKt.c(biasAlignment, false, composerImplO);
            composerImplO.e(-1323940314);
            int i7 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(modifierI2);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function4);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC2, function5);
            Updater.a(composerImplO, persistentCompositionLocalMapO4, function6);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i7))) {
                function3 = function7;
                l.v(i7, composerImplO, i7, function3);
            } else {
                function3 = function7;
            }
            l.y(composerImplO, composableLambdaImplC4, composerImplO, 0, 2058660585);
            Modifier modifierC4 = boxScopeInstance.c(companion, Alignment.Companion.c);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA3 = ColumnKt.a(arrangement$Top$1, horizontal, composerImplO);
            composerImplO.e(-1323940314);
            int i8 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO5 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC5 = LayoutKt.c(modifierC4);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function4);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA3, function5);
            Updater.a(composerImplO, persistentCompositionLocalMapO5, function6);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i8))) {
                l.v(i8, composerImplO, i8, function3);
            }
            l.y(composerImplO, composableLambdaImplC5, composerImplO, 0, 2058660585);
            ImageKt.a(PainterResources_androidKt.a(R.drawable.info_icon, composerImplO), null, null, null, 0.0f, null, composerImplO, 48, 124);
            TextKt.b(StringResources_androidKt.a(R.string.audio_sharer_footer_message, composerImplO), PaddingKt.j(companion, 0.0f, 16.0f, 0.0f, 0.0f, 13), 0L, 0L, null, null, null, 0L, null, new TextAlign(5), 0L, 0, false, 0, 0, null, AudioJoinerContentKt.b(composerImplO), composerImplO, 48, 0, 65020);
            l.z(composerImplO, false, true, false, false);
            l.z(composerImplO, false, true, false, false);
            l.z(composerImplO, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2() { // from class: t1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    AudioSharerContentKt.b(z, z2, function1, list, z3, function2, function0, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:56:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x014e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:67:0x0185  */
    /* JADX WARN: Code duplicated, block: B:70:0x0199  */
    /* JADX WARN: Code duplicated, block: B:71:0x019b  */
    /* JADX WARN: Code duplicated, block: B:74:0x01aa  */
    public static final void c(final AudioShareBudBeacon audioShareBudBeacon, final boolean z, final Function1 function1, Composer composer, final int i) {
        boolean z2;
        int i2;
        boolean z3;
        final float f;
        audioShareBudBeacon.getClass();
        Byte b = audioShareBudBeacon.g;
        function1.getClass();
        ComposerImpl composerImplO = composer.o(1289544767);
        int i3 = (composerImplO.k(audioShareBudBeacon) ? 4 : 2) | i | (composerImplO.c(z) ? 32 : 16) | (composerImplO.k(function1) ? 256 : 128);
        if ((i3 & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
        } else {
            boolean z4 = b != null && b.byteValue() == -14;
            boolean z5 = b == null;
            boolean z6 = (z4 || z5 || z) ? false : true;
            composerImplO.e(-1633490746);
            boolean zK = ((i3 & 896) == 256) | composerImplO.k(audioShareBudBeacon);
            Object objF = composerImplO.f();
            if (zK || objF == Composer.Companion.a) {
                objF = new u0(function1, 2, audioShareBudBeacon);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            Modifier.Companion companion = Modifier.Companion.f;
            Modifier modifierC = ClickableKt.c(6, companion, (Function0) objF, z6);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.l, composerImplO);
            composerImplO.e(-1323940314);
            int i4 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierC);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Function2 function2 = ComposeUiNode.Companion.g;
            Updater.a(composerImplO, measurePolicyA, function2);
            Function2 function3 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO, function3);
            Function2 function4 = ComposeUiNode.Companion.j;
            if (composerImplO.O) {
                z2 = z5;
            } else {
                z2 = z5;
                if (!Intrinsics.a(composerImplO.f(), Integer.valueOf(i4))) {
                }
                l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
                Modifier modifierK = SizeKt.k(companion, 72.0f);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composerImplO);
                composerImplO.e(-1323940314);
                i2 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierK);
                composerImplO.q();
                final boolean z7 = z4;
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC, function2);
                Updater.a(composerImplO, persistentCompositionLocalMapO2, function3);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i2))) {
                    l.v(i2, composerImplO, i2, function4);
                }
                l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
                if (audioShareBudBeacon.i) {
                    composerImplO.e(-82014432);
                    z3 = true;
                    ProgressIndicatorKt.a(SizeKt.k(companion, 72.0f), MaterialTheme.a(composerImplO).a, 0.0f, 0L, 0, composerImplO, 6, 28);
                    composerImplO = composerImplO;
                    composerImplO.T(false);
                } else {
                    z3 = true;
                    composerImplO.e(-81830881);
                    composerImplO.T(false);
                }
                if (z2) {
                    f = 0.5f;
                } else {
                    f = 1.0f;
                }
                CardKt.a(SizeKt.k(companion, 48.0f), RoundedCornerShapeKt.b(24.0f), CardDefaults.a(Color.b(z2 ? 0.5f : 1.0f, MaterialTheme.a(composerImplO).q), composerImplO), null, null, ComposableLambdaKt.b(composerImplO, 1200739217, new Function3() { // from class: u1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        Composer composer2 = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((ColumnScope) obj).getClass();
                        if ((iIntValue & 17) == 16 && composer2.r()) {
                            composer2.v();
                        } else {
                            FillElement fillElement = SizeKt.c;
                            composer2.e(733328855);
                            MeasurePolicy measurePolicyC2 = BoxKt.c(Alignment.Companion.d, false, composer2);
                            composer2.e(-1323940314);
                            int p = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                            ComposeUiNode.b.getClass();
                            Function0 function5 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(fillElement);
                            if (composer2.s() == null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer2.q();
                            if (composer2.getO()) {
                                composer2.t(function5);
                            } else {
                                composer2.A();
                            }
                            Updater.a(composer2, measurePolicyC2, ComposeUiNode.Companion.g);
                            Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                            Function2 function6 = ComposeUiNode.Companion.j;
                            if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                e3.t(p, composer2, p, function6);
                            }
                            l.w(0, composableLambdaImplC3, new SkippableUpdater(composer2), composer2, 2058660585);
                            boolean z8 = z7;
                            ImageKt.a(PainterResources_androidKt.a(z8 ? R.drawable.tick_blue : R.drawable.right_bud_icon_invert, composer2), null, PaddingKt.f(SizeKt.k(Modifier.Companion.f, 48.0f), z8 ? 0.0f : 4.0f), ContentScale.Companion.b, f, null, composer2, 24624, 72);
                            e3.v(composer2);
                        }
                        return Unit.a;
                    }
                }), composerImplO, 196614, 24);
                l.z(composerImplO, false, z3, false, false);
                ComposerImpl composerImpl = composerImplO;
                TextKt.b(audioShareBudBeacon.f.g, PaddingKt.j(companion, 0.0f, 6.0f, 0.0f, 12.0f, 5), MaterialTheme.a(composerImplO).q, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 1, 0, null, MaterialTheme.b(composerImplO).o, composerImpl, 48, 3072, 56824);
                composerImplO = composerImpl;
                l.z(composerImplO, false, z3, false, false);
            }
            l.v(i4, composerImplO, i4, function4);
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            Modifier modifierK2 = SizeKt.k(companion, 72.0f);
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC2 = BoxKt.c(Alignment.Companion.d, false, composerImplO);
            composerImplO.e(-1323940314);
            i2 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierK2);
            composerImplO.q();
            final boolean z8 = z4;
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC2, function2);
            Updater.a(composerImplO, persistentCompositionLocalMapO3, function3);
            if (composerImplO.O) {
                l.v(i2, composerImplO, i2, function4);
            } else {
                l.v(i2, composerImplO, i2, function4);
            }
            l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
            if (audioShareBudBeacon.i) {
                composerImplO.e(-82014432);
                z3 = true;
                ProgressIndicatorKt.a(SizeKt.k(companion, 72.0f), MaterialTheme.a(composerImplO).a, 0.0f, 0L, 0, composerImplO, 6, 28);
                composerImplO = composerImplO;
                composerImplO.T(false);
            } else {
                z3 = true;
                composerImplO.e(-81830881);
                composerImplO.T(false);
            }
            if (z2) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            CardKt.a(SizeKt.k(companion, 48.0f), RoundedCornerShapeKt.b(24.0f), CardDefaults.a(Color.b(z2 ? 0.5f : 1.0f, MaterialTheme.a(composerImplO).q), composerImplO), null, null, ComposableLambdaKt.b(composerImplO, 1200739217, new Function3() { // from class: u1
                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((ColumnScope) obj).getClass();
                    if ((iIntValue & 17) == 16 && composer2.r()) {
                        composer2.v();
                    } else {
                        FillElement fillElement = SizeKt.c;
                        composer2.e(733328855);
                        MeasurePolicy measurePolicyC3 = BoxKt.c(Alignment.Companion.d, false, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function5 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(fillElement);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function5);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyC3, ComposeUiNode.Companion.g);
                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function6 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function6);
                        }
                        l.w(0, composableLambdaImplC4, new SkippableUpdater(composer2), composer2, 2058660585);
                        boolean z9 = z8;
                        ImageKt.a(PainterResources_androidKt.a(z9 ? R.drawable.tick_blue : R.drawable.right_bud_icon_invert, composer2), null, PaddingKt.f(SizeKt.k(Modifier.Companion.f, 48.0f), z9 ? 0.0f : 4.0f), ContentScale.Companion.b, f, null, composer2, 24624, 72);
                        e3.v(composer2);
                    }
                    return Unit.a;
                }
            }), composerImplO, 196614, 24);
            l.z(composerImplO, false, z3, false, false);
            ComposerImpl composerImpl2 = composerImplO;
            TextKt.b(audioShareBudBeacon.f.g, PaddingKt.j(companion, 0.0f, 6.0f, 0.0f, 12.0f, 5), MaterialTheme.a(composerImplO).q, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 1, 0, null, MaterialTheme.b(composerImplO).o, composerImpl2, 48, 3072, 56824);
            composerImplO = composerImpl2;
            l.z(composerImplO, false, z3, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2(z, function1, i) { // from class: v1
                public final /* synthetic */ boolean g;
                public final /* synthetic */ Function1 h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iA = RecomposeScopeImplKt.a(1);
                    AudioSharerContentKt.c(this.f, this.g, this.h, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
