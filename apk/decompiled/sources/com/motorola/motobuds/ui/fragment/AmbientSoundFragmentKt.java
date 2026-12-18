package com.motorola.motobuds.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.icu.util.TimeUnit;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider;
import androidx.compose.foundation.gestures.snapping.SnapPositionInLayout;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$SpaceBetween$1;
import androidx.compose.foundation.layout.Arrangement$Start$1;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheet_androidKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.RectangleShapeKt$RectangleShape$1;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnitKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AmbientSoundConstants;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.service.AmbientSoundService;
import com.motorola.motobuds.ui.fragment.AmbientSoundFragmentKt;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import defpackage.d0;
import defpackage.e3;
import defpackage.h0;
import defpackage.l;
import defpackage.w;
import defpackage.x;
import defpackage.yb;
import defpackage.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n¨\u0006\u0013²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u000f\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"", "serviceIsPlaying", "", "", "serviceActiveSoundIds", "", "masterVolume", "", "serviceTimerMinutes", "", "serviceTimerSecondsRemaining", "isCustomTimerActive", "localActiveSoundIds", "localTimerMinutes", "showCustomTimerBottomSheet", "localSelectedIndex", "selectedHour", "selectedMinute", "selectedSecond", "MotoBuds_rowRelease"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AmbientSoundFragmentKt {
    /* JADX WARN: Code duplicated, block: B:146:0x031c A[Catch: Exception -> 0x032b, TryCatch #0 {Exception -> 0x032b, blocks: (B:144:0x0318, B:146:0x031c, B:149:0x0322), top: B:219:0x0318 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x031f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0322 A[Catch: Exception -> 0x032b, TRY_LEAVE, TryCatch #0 {Exception -> 0x032b, blocks: (B:144:0x0318, B:146:0x031c, B:149:0x0322), top: B:219:0x0318 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0329  */
    /* JADX WARN: Code duplicated, block: B:153:0x032b  */
    /* JADX WARN: Code duplicated, block: B:156:0x032f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x0338  */
    /* JADX WARN: Code duplicated, block: B:163:0x0385  */
    /* JADX WARN: Code duplicated, block: B:164:0x0389  */
    /* JADX WARN: Code duplicated, block: B:167:0x039c  */
    /* JADX WARN: Code duplicated, block: B:169:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:172:0x03da  */
    /* JADX WARN: Code duplicated, block: B:173:0x03de  */
    /* JADX WARN: Code duplicated, block: B:176:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:180:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:183:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:184:0x0502  */
    /* JADX WARN: Code duplicated, block: B:187:0x050b  */
    /* JADX WARN: Code duplicated, block: B:189:0x051d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0550  */
    /* JADX WARN: Code duplicated, block: B:193:0x0552  */
    /* JADX WARN: Code duplicated, block: B:196:0x055d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:197:0x055f  */
    /* JADX WARN: Code duplicated, block: B:200:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:202:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:203:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:207:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:210:0x05e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:213:0x060a  */
    public static final void a(final AmbientSoundService ambientSoundService, final MotoBudsPreferencesManager motoBudsPreferencesManager, final String str, final long j, Composer composer, final int i) {
        Object objA;
        Object objA2;
        MutableIntState mutableIntState;
        boolean z;
        float f;
        int i2;
        Function0 function0;
        Function2 function2;
        int i3;
        final int i4;
        int i5;
        boolean z2;
        String strA;
        int i6;
        boolean z3;
        boolean z4;
        Object objF;
        ComposerImpl composerImpl;
        Object objF2;
        boolean z5;
        boolean z6;
        Object objF3;
        Activity activity;
        ComposerImpl composerImplO = composer.o(1770103007);
        int i7 = i | (composerImplO.k(ambientSoundService) ? 4 : 2) | (composerImplO.k(motoBudsPreferencesManager) ? 32 : 16) | (composerImplO.I(str) ? 256 : 128) | (composerImplO.i(j) ? 2048 : 1024);
        if ((i7 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
        } else {
            ScrollState scrollStateB = ScrollKt.b(composerImplO);
            composerImplO.e(5004770);
            boolean zI = composerImplO.I(ambientSoundService);
            Object objF4 = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF4 == composer$Companion$Empty$1) {
                if (ambientSoundService == null || (objA = ambientSoundService.w) == null) {
                    objA = StateFlowKt.a(Boolean.FALSE);
                }
                objF4 = objA;
                composerImplO.C(objF4);
            }
            composerImplO.T(false);
            MutableState mutableStateA = SnapshotStateKt.a((StateFlow) objF4, composerImplO);
            composerImplO.e(5004770);
            boolean zI2 = composerImplO.I(ambientSoundService);
            Object objF5 = composerImplO.f();
            if (zI2 || objF5 == composer$Companion$Empty$1) {
                if (ambientSoundService == null || (objF5 = ambientSoundService.y) == null) {
                    objF5 = StateFlowKt.a(SetsKt.d("rain"));
                }
                composerImplO.C(objF5);
            }
            composerImplO.T(false);
            MutableState mutableStateA2 = SnapshotStateKt.a((StateFlow) objF5, composerImplO);
            composerImplO.e(5004770);
            boolean zI3 = composerImplO.I(ambientSoundService);
            Object objF6 = composerImplO.f();
            if (zI3 || objF6 == composer$Companion$Empty$1) {
                if (ambientSoundService == null || (objF6 = ambientSoundService.A) == null) {
                    objF6 = StateFlowKt.a(Float.valueOf(0.5f));
                }
                composerImplO.C(objF6);
            }
            composerImplO.T(false);
            final MutableState mutableStateA3 = SnapshotStateKt.a((StateFlow) objF6, composerImplO);
            composerImplO.e(5004770);
            boolean zI4 = composerImplO.I(ambientSoundService);
            Object objF7 = composerImplO.f();
            if (zI4 || objF7 == composer$Companion$Empty$1) {
                if (ambientSoundService == null || (objA2 = ambientSoundService.C) == null) {
                    objA2 = StateFlowKt.a(0);
                }
                objF7 = objA2;
                composerImplO.C(objF7);
            }
            composerImplO.T(false);
            MutableState mutableStateA4 = SnapshotStateKt.a((StateFlow) objF7, composerImplO);
            composerImplO.e(5004770);
            boolean zI5 = composerImplO.I(ambientSoundService);
            Object objF8 = composerImplO.f();
            if (zI5 || objF8 == composer$Companion$Empty$1) {
                if (ambientSoundService == null || (objF8 = ambientSoundService.E) == null) {
                    objF8 = StateFlowKt.a(0L);
                }
                composerImplO.C(objF8);
            }
            composerImplO.T(false);
            MutableState mutableStateA5 = SnapshotStateKt.a((StateFlow) objF8, composerImplO);
            composerImplO.e(5004770);
            boolean zI6 = composerImplO.I(ambientSoundService);
            Object objF9 = composerImplO.f();
            if (zI6 || objF9 == composer$Companion$Empty$1) {
                if (ambientSoundService == null || (objF9 = ambientSoundService.G) == null) {
                    objF9 = StateFlowKt.a(Boolean.FALSE);
                }
                composerImplO.C(objF9);
            }
            composerImplO.T(false);
            SnapshotStateKt.a((StateFlow) objF9, composerImplO);
            composerImplO.e(1849434622);
            Object objF10 = composerImplO.f();
            if (objF10 == composer$Companion$Empty$1) {
                String string = motoBudsPreferencesManager.f().getString("last_active_sound_ids", "rain");
                List listN = StringsKt.N(string != null ? string : "rain", new String[]{","}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listN) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                objF10 = SnapshotStateKt.e(CollectionsKt.o0(arrayList), StructuralEqualityPolicy.a);
                composerImplO.C(objF10);
            }
            final MutableState mutableState = (MutableState) objF10;
            composerImplO.T(false);
            composerImplO.e(1849434622);
            Object objF11 = composerImplO.f();
            if (objF11 == composer$Companion$Empty$1) {
                objF11 = SnapshotIntStateKt.a(motoBudsPreferencesManager.f().getInt("ambient_sound_timer_duration", 0));
                composerImplO.C(objF11);
            }
            MutableIntState mutableIntState2 = (MutableIntState) objF11;
            composerImplO.T(false);
            composerImplO.e(1849434622);
            Object objF12 = composerImplO.f();
            if (objF12 == composer$Companion$Empty$1) {
                objF12 = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
                composerImplO.C(objF12);
            }
            final MutableState mutableState2 = (MutableState) objF12;
            composerImplO.T(false);
            Set set = (Set) mutableStateA2.getF();
            composerImplO.e(-1633490746);
            boolean zI7 = composerImplO.I(mutableStateA2);
            Object objF13 = composerImplO.f();
            if (zI7 || objF13 == composer$Companion$Empty$1) {
                objF13 = new AmbientSoundFragmentKt$AmbientSoundScreen$1$1(mutableStateA2, mutableState, null);
                composerImplO.C(objF13);
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, set, (Function2) objF13);
            Integer numValueOf = Integer.valueOf(((Number) mutableStateA4.getF()).intValue());
            composerImplO.e(-1633490746);
            boolean zI8 = composerImplO.I(mutableStateA4);
            Object objF14 = composerImplO.f();
            if (zI8 || objF14 == composer$Companion$Empty$1) {
                objF14 = new AmbientSoundFragmentKt$AmbientSoundScreen$2$1(mutableStateA4, mutableIntState2, null);
                composerImplO.C(objF14);
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, numValueOf, (Function2) objF14);
            boolean zBooleanValue = ((Boolean) mutableStateA.getF()).booleanValue();
            Set set2 = zBooleanValue ? (Set) mutableStateA2.getF() : (Set) mutableState.getF();
            int iIntValue = zBooleanValue ? ((Number) mutableStateA4.getF()).intValue() : mutableIntState2.f();
            long jLongValue = zBooleanValue ? ((Number) mutableStateA5.getF()).longValue() : ((long) mutableIntState2.f()) * 60;
            composerImplO.e(1849434622);
            Object objF15 = composerImplO.f();
            if (objF15 == composer$Companion$Empty$1) {
                objF15 = AmbientSoundConstants.b;
                composerImplO.C(objF15);
            }
            EnumEntries enumEntries = (EnumEntries) objF15;
            composerImplO.T(false);
            Context context = (Context) composerImplO.w(AndroidCompositionLocals_androidKt.b);
            Configuration configuration = (Configuration) composerImplO.w(AndroidCompositionLocals_androidKt.a);
            Set set3 = Utils.a;
            boolean zM = Utils.m(context);
            boolean zA = DisplayUtil.a(context);
            boolean z7 = (zM && !zA) || Utils.v(context) || zA;
            WindowStateManager.WindowState windowState = (WindowStateManager.WindowState) SnapshotStateKt.a(ParkerPostureRepository.d, composerImplO).getF();
            try {
                if (windowState != null) {
                    mutableIntState = mutableIntState2;
                    z = true;
                    if (!windowState.m) {
                    }
                    boolean z8 = (windowState == null && windowState.o == z) || (zA && DisplayUtil.b(context));
                    boolean zO = Utils.o(context);
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        activity = null;
                    }
                    if (activity != null) {
                        boolean z9 = Utils.y(activity);
                        if (z7 || !z8 || z9 || zO) {
                            f = 20.0f;
                        } else {
                            f = 64.0f;
                        }
                        Modifier modifierC = ScrollKt.c(SizeKt.c, scrollStateB);
                        long jA = ColorResources_androidKt.a(R.color.dynamic_surface, composerImplO);
                        RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$1 = RectangleShapeKt.a;
                        Modifier modifierG = PaddingKt.g(BackgroundKt.a(modifierC, jA, rectangleShapeKt$RectangleShape$1), f, 16.0f);
                        composerImplO.e(-483455358);
                        Arrangement$Top$1 arrangement$Top$1 = Arrangement.c;
                        MeasurePolicy measurePolicyA = ColumnKt.a(arrangement$Top$1, Alignment.Companion.l, composerImplO);
                        composerImplO.e(-1323940314);
                        i2 = composerImplO.P;
                        PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
                        ComposeUiNode.b.getClass();
                        function0 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierG);
                        composerImplO.q();
                        Set set4 = set2;
                        if (composerImplO.O) {
                            composerImplO.t(function0);
                        } else {
                            composerImplO.A();
                        }
                        Function2 function3 = ComposeUiNode.Companion.g;
                        Updater.a(composerImplO, measurePolicyA, function3);
                        Function2 function4 = ComposeUiNode.Companion.f;
                        Updater.a(composerImplO, persistentCompositionLocalMapO, function4);
                        function2 = ComposeUiNode.Companion.j;
                        if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i2))) {
                            l.v(i2, composerImplO, i2, function2);
                        }
                        l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
                        FillElement fillElement = SizeKt.a;
                        composerImplO.e(-483455358);
                        MeasurePolicy measurePolicyA2 = ColumnKt.a(arrangement$Top$1, Alignment.Companion.k, composerImplO);
                        composerImplO.e(-1323940314);
                        i3 = composerImplO.P;
                        PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                        ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(fillElement);
                        composerImplO.q();
                        if (composerImplO.O) {
                            composerImplO.t(function0);
                        } else {
                            composerImplO.A();
                        }
                        Updater.a(composerImplO, measurePolicyA2, function3);
                        Updater.a(composerImplO, persistentCompositionLocalMapO2, function4);
                        if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i3))) {
                            l.v(i3, composerImplO, i3, function2);
                        }
                        l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
                        String strA2 = StringResources_androidKt.a(R.string.ambient_sound_desc, composerImplO);
                        TextStyle textStyleA = TextStyle.a(MaterialTheme.b(composerImplO).k, MaterialTheme.a(composerImplO).s, 0L, null, null, 0L, TextUnitKt.b(20), null, 16646142);
                        Modifier.Companion companion = Modifier.Companion.f;
                        TextKt.b(strA2, PaddingKt.j(companion, 0.0f, 0.0f, 0.0f, 16.0f, 7), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleA, composerImplO, 48, 0, 65532);
                        l.z(composerImplO, false, true, false, false);
                        final long j2 = jLongValue;
                        BoxWithConstraintsKt.a(BackgroundKt.a(ClipKt.a(SizeKt.c(PaddingKt.j(fillElement, 0.0f, 0.0f, 0.0f, 24.0f, 7), 108.0f), RoundedCornerShapeKt.b(59.0f)), ColorResources_androidKt.a(R.color.dynamic_border, composerImplO), rectangleShapeKt$RectangleShape$1), null, ComposableLambdaKt.b(composerImplO, -106741613, new w(enumEntries, set4, j, ambientSoundService, motoBudsPreferencesManager, mutableState)), composerImplO, 3072);
                        i4 = iIntValue;
                        final MutableIntState mutableIntState3 = mutableIntState;
                        b(ComposableLambdaKt.b(composerImplO, 1233341936, new Function3() { // from class: com.motorola.motobuds.ui.fragment.a
                            /* JADX WARN: Code duplicated, block: B:192:0x08f5  */
                            /* JADX WARN: Code duplicated, block: B:194:0x08fe  */
                            /* JADX WARN: Code duplicated, block: B:195:0x0902  */
                            /* JADX WARN: Code duplicated, block: B:202:0x092a  */
                            /* JADX WARN: Code duplicated, block: B:205:0x0947  */
                            /* JADX WARN: Code duplicated, block: B:207:0x0959  */
                            /* JADX WARN: Code duplicated, block: B:260:0x09e8 A[SYNTHETIC] */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // kotlin.jvm.functions.Function3
                            public final Object g(Object obj2, Object obj3, Object obj4) throws XmlPullParserException, IOException {
                                Function0 function1;
                                Function2 function5;
                                boolean z10;
                                long j3;
                                long j4;
                                Function2 function6;
                                Function0 function7;
                                Function2 function8;
                                Function2 function9;
                                long j5;
                                boolean z11;
                                long jA2;
                                long j6;
                                Composer$Companion$Empty$1 composer$Companion$Empty$2;
                                MutableIntState mutableIntState4;
                                MeasurePolicy measurePolicyC;
                                int p;
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ;
                                Function0 function10;
                                ComposableLambdaImpl composableLambdaImplC3;
                                Function2 function11;
                                long j7;
                                Composer composer2 = (Composer) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((ColumnScope) obj2).getClass();
                                if ((iIntValue2 & 17) == 16 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    FillElement fillElement2 = SizeKt.a;
                                    composer2.e(-483455358);
                                    Arrangement$Top$1 arrangement$Top$2 = Arrangement.c;
                                    BiasAlignment.Horizontal horizontal = Alignment.Companion.k;
                                    MeasurePolicy measurePolicyA3 = ColumnKt.a(arrangement$Top$2, horizontal, composer2);
                                    composer2.e(-1323940314);
                                    int p2 = composer2.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer2.z();
                                    ComposeUiNode.b.getClass();
                                    Function0 function12 = ComposeUiNode.Companion.b;
                                    ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(fillElement2);
                                    if (composer2.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer2.q();
                                    if (composer2.getO()) {
                                        composer2.t(function12);
                                    } else {
                                        composer2.A();
                                    }
                                    Function2 function13 = ComposeUiNode.Companion.g;
                                    Updater.a(composer2, measurePolicyA3, function13);
                                    Function2 function14 = ComposeUiNode.Companion.f;
                                    Updater.a(composer2, persistentCompositionLocalMapZ2, function14);
                                    Function2 function15 = ComposeUiNode.Companion.j;
                                    if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p2))) {
                                        e3.t(p2, composer2, p2, function15);
                                    }
                                    e3.w(composer2, composableLambdaImplC4, composer2, 0, 2058660585);
                                    Modifier modifierI = PaddingKt.i(fillElement2, 0.0f, 8.0f, 4.0f, 8.0f);
                                    composer2.e(693286680);
                                    Arrangement$SpaceBetween$1 arrangement$SpaceBetween$1 = Arrangement.g;
                                    BiasAlignment.Vertical vertical = Alignment.Companion.i;
                                    MeasurePolicy measurePolicyA4 = RowKt.a(arrangement$SpaceBetween$1, vertical, composer2);
                                    composer2.e(-1323940314);
                                    int p3 = composer2.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ3 = composer2.z();
                                    ComposableLambdaImpl composableLambdaImplC5 = LayoutKt.c(modifierI);
                                    if (composer2.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer2.q();
                                    if (composer2.getO()) {
                                        composer2.t(function12);
                                    } else {
                                        composer2.A();
                                    }
                                    Updater.a(composer2, measurePolicyA4, function13);
                                    Updater.a(composer2, persistentCompositionLocalMapZ3, function14);
                                    if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p3))) {
                                        e3.t(p3, composer2, p3, function15);
                                    }
                                    e3.w(composer2, composableLambdaImplC5, composer2, 0, 2058660585);
                                    String strA3 = StringResources_androidKt.a(R.string.ambient_sound_volume, composer2);
                                    long jB = TextUnitKt.b(14);
                                    long jB2 = TextUnitKt.b(20);
                                    FontWeight fontWeight = FontWeight.m;
                                    TextStyle textStyle = new TextStyle(MaterialTheme.a(composer2).s, jB, fontWeight, null, TextUnitKt.a(0.1d), 0, jB2, 16646008);
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.a;
                                    Modifier.Companion companion2 = Modifier.Companion.f;
                                    TextKt.b(strA3, rowScopeInstance.a(companion2, 1.0f), 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, textStyle, composer2, 0, 3120, 55292);
                                    Set set5 = Utils.a;
                                    State state = mutableStateA3;
                                    TextKt.b(Utils.f(Integer.valueOf((int) (((Number) state.getF()).floatValue() * 100.0f))), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composer2).s, TextUnitKt.b(14), FontWeight.j, null, TextUnitKt.a(0.25d), 2, TextUnitKt.b(20), 16613240), composer2, 0, 0, 65534);
                                    e3.v(composer2);
                                    Modifier modifierJ = PaddingKt.j(fillElement2, 4.0f, 0.0f, 4.0f, 12.0f, 2);
                                    composer2.e(693286680);
                                    Arrangement$Start$1 arrangement$Start$1 = Arrangement.a;
                                    MeasurePolicy measurePolicyA5 = RowKt.a(arrangement$Start$1, vertical, composer2);
                                    composer2.e(-1323940314);
                                    int p4 = composer2.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ4 = composer2.z();
                                    ComposableLambdaImpl composableLambdaImplC6 = LayoutKt.c(modifierJ);
                                    if (composer2.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer2.q();
                                    if (composer2.getO()) {
                                        function1 = function12;
                                        composer2.t(function1);
                                    } else {
                                        function1 = function12;
                                        composer2.A();
                                    }
                                    Updater.a(composer2, measurePolicyA5, function13);
                                    Updater.a(composer2, persistentCompositionLocalMapZ4, function14);
                                    if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p4))) {
                                        function5 = function15;
                                        e3.t(p4, composer2, p4, function5);
                                    } else {
                                        function5 = function15;
                                    }
                                    e3.w(composer2, composableLambdaImplC6, composer2, 0, 2058660585);
                                    Painter painterA = PainterResources_androidKt.a(R.drawable.ic_volume_no_bars, composer2);
                                    String strA4 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_mute, composer2);
                                    Modifier modifierK = SizeKt.k(companion2, 20.0f);
                                    composer2.e(5004770);
                                    final AmbientSoundService ambientSoundService2 = ambientSoundService;
                                    boolean zK = composer2.k(ambientSoundService2);
                                    Object objF16 = composer2.f();
                                    Composer$Companion$Empty$1 composer$Companion$Empty$3 = Composer.Companion.a;
                                    if (zK || objF16 == composer$Companion$Empty$3) {
                                        z10 = false;
                                        final Object[] objArr = null == true ? 1 : 0;
                                        objF16 = new Function0() { // from class: j0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                int i8 = objArr;
                                                Unit unit = Unit.a;
                                                AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                                switch (i8) {
                                                    case 0:
                                                        if (ambientSoundService3 != null) {
                                                            ambientSoundService3.h(0.0f);
                                                        }
                                                        break;
                                                    default:
                                                        if (ambientSoundService3 != null) {
                                                            ambientSoundService3.h(1.0f);
                                                        }
                                                        break;
                                                }
                                                return unit;
                                            }
                                        };
                                        composer2.C(objF16);
                                    } else {
                                        z10 = false;
                                    }
                                    composer2.G();
                                    Function2 function16 = function5;
                                    IconKt.a(painterA, strA4, ClickableKt.c(7, modifierK, (Function0) objF16, z10), ColorResources_androidKt.a(R.color.ambient_icon_color, composer2), composer2, 0);
                                    SpacerKt.a(composer2, SizeKt.n(companion2, 12.0f));
                                    float fFloatValue = ((Number) state.getF()).floatValue();
                                    composer2.e(5004770);
                                    boolean zK2 = composer2.k(ambientSoundService2);
                                    Object objF17 = composer2.f();
                                    if (zK2 || objF17 == composer$Companion$Empty$3) {
                                        objF17 = new defpackage.c(2, ambientSoundService2);
                                        composer2.C(objF17);
                                    }
                                    Function1 function17 = (Function1) objF17;
                                    composer2.G();
                                    Modifier modifierA = rowScopeInstance.a(companion2, 1.0f);
                                    long j8 = MaterialTheme.a(composer2).H;
                                    composer2.e(885588574);
                                    long j9 = Color.g;
                                    SliderColors sliderColorsF = SliderDefaults.f(MaterialTheme.a(composer2));
                                    long j10 = j;
                                    if (j10 != j9) {
                                        j3 = j10;
                                        j4 = j3;
                                    } else {
                                        j3 = j10;
                                        j4 = sliderColorsF.a;
                                    }
                                    long j11 = j10 != j9 ? j3 : sliderColorsF.b;
                                    long j12 = j9 != j9 ? j9 : sliderColorsF.c;
                                    if (j8 == j9) {
                                        j8 = sliderColorsF.d;
                                    }
                                    SliderColors sliderColors = new SliderColors(j4, j11, j12, j8, r1 != 0 ? j9 : sliderColorsF.e, r1 != 0 ? j9 : sliderColorsF.f, r1 != 0 ? j9 : sliderColorsF.g, r1 != 0 ? j9 : sliderColorsF.h, r1 != 0 ? j9 : sliderColorsF.i, j9 != j9 ? j9 : sliderColorsF.j);
                                    composer2.G();
                                    Function0 function18 = function1;
                                    long j13 = j3;
                                    SliderKt.c(fFloatValue, function17, modifierA, false, null, sliderColors, null, composer2, 0);
                                    SpacerKt.a(composer2, SizeKt.n(companion2, 12.0f));
                                    Painter painterA2 = PainterResources_androidKt.a(R.drawable.ic_volume_bars, composer2);
                                    String strA5 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_max, composer2);
                                    Modifier modifierK2 = SizeKt.k(companion2, 20.0f);
                                    composer2.e(5004770);
                                    boolean zK3 = composer2.k(ambientSoundService2);
                                    Object objF18 = composer2.f();
                                    final int i8 = 1;
                                    if (zK3 || objF18 == composer$Companion$Empty$3) {
                                        objF18 = new Function0() { // from class: j0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                int i9 = i8;
                                                Unit unit = Unit.a;
                                                AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                                switch (i9) {
                                                    case 0:
                                                        if (ambientSoundService3 != null) {
                                                            ambientSoundService3.h(0.0f);
                                                        }
                                                        break;
                                                    default:
                                                        if (ambientSoundService3 != null) {
                                                            ambientSoundService3.h(1.0f);
                                                        }
                                                        break;
                                                }
                                                return unit;
                                            }
                                        };
                                        composer2.C(objF18);
                                    }
                                    composer2.G();
                                    IconKt.a(painterA2, strA5, ClickableKt.c(7, modifierK2, (Function0) objF18, false), ColorResources_androidKt.a(R.color.ambient_icon_color, composer2), composer2, 0);
                                    composer2.G();
                                    composer2.H();
                                    composer2.G();
                                    composer2.G();
                                    composer2.G();
                                    composer2.H();
                                    composer2.G();
                                    composer2.G();
                                    DividerKt.a(PaddingKt.g(fillElement2, 12.0f, 12.0f), 1.0f, MaterialTheme.a(composer2).H, composer2, 48, 0);
                                    composer2.e(-483455358);
                                    MeasurePolicy measurePolicyA6 = ColumnKt.a(arrangement$Top$2, horizontal, composer2);
                                    composer2.e(-1323940314);
                                    int p5 = composer2.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ5 = composer2.z();
                                    ComposableLambdaImpl composableLambdaImplC7 = LayoutKt.c(fillElement2);
                                    if (composer2.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer2.q();
                                    if (composer2.getO()) {
                                        composer2.t(function18);
                                    } else {
                                        composer2.A();
                                    }
                                    Updater.a(composer2, measurePolicyA6, function13);
                                    Updater.a(composer2, persistentCompositionLocalMapZ5, function14);
                                    if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p5))) {
                                        function6 = function16;
                                        e3.t(p5, composer2, p5, function6);
                                    } else {
                                        function6 = function16;
                                    }
                                    e3.w(composer2, composableLambdaImplC7, composer2, 0, 2058660585);
                                    Modifier modifierI2 = PaddingKt.i(fillElement2, 0.0f, 8.0f, 0.0f, 8.0f);
                                    composer2.e(693286680);
                                    MeasurePolicy measurePolicyA7 = RowKt.a(arrangement$Start$1, vertical, composer2);
                                    composer2.e(-1323940314);
                                    int p6 = composer2.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ6 = composer2.z();
                                    ComposableLambdaImpl composableLambdaImplC8 = LayoutKt.c(modifierI2);
                                    if (composer2.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer2.q();
                                    if (composer2.getO()) {
                                        composer2.t(function18);
                                    } else {
                                        composer2.A();
                                    }
                                    Updater.a(composer2, measurePolicyA7, function13);
                                    Updater.a(composer2, persistentCompositionLocalMapZ6, function14);
                                    if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p6))) {
                                        e3.t(p6, composer2, p6, function6);
                                    }
                                    e3.w(composer2, composableLambdaImplC8, composer2, 0, 2058660585);
                                    Function2 function19 = function6;
                                    AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                    Composer$Companion$Empty$1 composer$Companion$Empty$4 = composer$Companion$Empty$3;
                                    RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                                    TextKt.b(StringResources_androidKt.a(R.string.ambient_sound_timer, composer2), rowScopeInstance.a(companion2, 1.0f), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composer2).s, TextUnitKt.b(14), fontWeight, null, TextUnitKt.a(0.1d), 0, TextUnitKt.b(20), 16646008), composer2, 0, 0, 65532);
                                    composer2.G();
                                    composer2.H();
                                    composer2.G();
                                    composer2.G();
                                    Modifier modifierH = PaddingKt.h(fillElement2, 0.0f, 12.0f, 1);
                                    composer2.e(693286680);
                                    MeasurePolicy measurePolicyA8 = RowKt.a(Arrangement.e, vertical, composer2);
                                    composer2.e(-1323940314);
                                    int p7 = composer2.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ7 = composer2.z();
                                    ComposableLambdaImpl composableLambdaImplC9 = LayoutKt.c(modifierH);
                                    if (composer2.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer2.q();
                                    if (composer2.getO()) {
                                        function7 = function18;
                                        composer2.t(function7);
                                    } else {
                                        function7 = function18;
                                        composer2.A();
                                    }
                                    Updater.a(composer2, measurePolicyA8, function13);
                                    Updater.a(composer2, persistentCompositionLocalMapZ7, function14);
                                    if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p7))) {
                                        function8 = function19;
                                        e3.t(p7, composer2, p7, function8);
                                    } else {
                                        function8 = function19;
                                    }
                                    e3.w(composer2, composableLambdaImplC9, composer2, 0, 2058660585);
                                    IconKt.a(PainterResources_androidKt.a(R.drawable.ic_timer, composer2), StringResources_androidKt.a(R.string.ambient_sound_accessibility_timer, composer2), SizeKt.k(companion2, 24.0f), MaterialTheme.a(composer2).q, composer2, 384);
                                    SpacerKt.a(composer2, SizeKt.n(companion2, 12.0f));
                                    Function0 function20 = function7;
                                    Function2 function21 = function8;
                                    Modifier.Companion companion3 = companion2;
                                    TextKt.b(Utils.d(j2), null, 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer2).g, MaterialTheme.a(composer2).q, 0L, fontWeight, null, 0L, 0L, null, 16777210), composer2, 0, 0, 65022);
                                    Composer composer3 = composer2;
                                    composer3.G();
                                    composer3.H();
                                    composer3.G();
                                    composer3.G();
                                    Modifier modifierA2 = ClipKt.a(SizeKt.c(fillElement2, 58.0f), RoundedCornerShapeKt.b(16.0f));
                                    long jA3 = ColorResources_androidKt.a(R.color.bg_ambient_timer_container, composer3);
                                    RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$2 = RectangleShapeKt.a;
                                    Modifier modifierA3 = BackgroundKt.a(modifierA2, jA3, rectangleShapeKt$RectangleShape$2);
                                    float f2 = 10.0f;
                                    Modifier modifierF = PaddingKt.f(modifierA3, 10.0f);
                                    int i9 = 733328855;
                                    composer3.e(733328855);
                                    MeasurePolicy measurePolicyC2 = BoxKt.c(Alignment.Companion.a, false, composer3);
                                    composer3.e(-1323940314);
                                    int p8 = composer3.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ8 = composer3.z();
                                    ComposableLambdaImpl composableLambdaImplC10 = LayoutKt.c(modifierF);
                                    if (composer3.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        composer3.t(function20);
                                    } else {
                                        composer3.A();
                                    }
                                    Updater.a(composer3, measurePolicyC2, function13);
                                    Updater.a(composer3, persistentCompositionLocalMapZ8, function14);
                                    if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p8))) {
                                        function9 = function21;
                                        e3.t(p8, composer3, p8, function9);
                                    } else {
                                        function9 = function21;
                                    }
                                    Integer num = 0;
                                    e3.w(composer3, composableLambdaImplC10, composer3, null, 2058660585);
                                    Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(10.0f);
                                    composer3.e(693286680);
                                    MeasurePolicy measurePolicyA9 = RowKt.a(spacedAlignedG, vertical, composer3);
                                    composer3.e(-1323940314);
                                    int p9 = composer3.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ9 = composer3.z();
                                    ComposableLambdaImpl composableLambdaImplC11 = LayoutKt.c(fillElement2);
                                    if (composer3.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        composer3.t(function20);
                                    } else {
                                        composer3.A();
                                    }
                                    Updater.a(composer3, measurePolicyA9, function13);
                                    Updater.a(composer3, persistentCompositionLocalMapZ9, function14);
                                    if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p9))) {
                                        e3.t(p9, composer3, p9, function9);
                                    }
                                    composableLambdaImplC11.g(new SkippableUpdater(composer3), composer3, null);
                                    composer3.e(2058660585);
                                    List listH = CollectionsKt.H(new TimerPreset(0, R.string.ambient_sound_preset_off), new TimerPreset(15, R.string.ambient_sound_preset_15), new TimerPreset(30, R.string.ambient_sound_preset_30), new TimerPreset(45, R.string.ambient_sound_preset_45), new TimerPreset(60, R.string.ambient_sound_preset_60), new TimerPreset(90, R.string.ambient_sound_preset_90));
                                    a aVar = this;
                                    MutableIntState mutableIntState5 = mutableIntState3;
                                    boolean z12 = mutableIntState5.f() > 0 && !AmbientSoundConstants.a.contains(Integer.valueOf(mutableIntState5.f()));
                                    composer3.e(-1827296549);
                                    Iterator it = listH.iterator();
                                    while (it.hasNext()) {
                                        final TimerPreset timerPreset = (TimerPreset) it.next();
                                        RowScopeInstance rowScopeInstance3 = rowScopeInstance2;
                                        Modifier.Companion companion4 = companion3;
                                        float f3 = f2;
                                        boolean z13 = !z12 && timerPreset.a == mutableIntState5.f();
                                        Modifier modifierA4 = ClipKt.a(SizeKt.c(PaddingKt.h(rowScopeInstance3.a(companion4, timerPreset.a == 0 ? 1.5f : 1.0f), 2.0f, 0.0f, 2), 38.0f), RoundedCornerShapeKt.b(f3));
                                        if (z13) {
                                            j6 = j13;
                                        } else {
                                            int i10 = Color.h;
                                            j6 = Color.f;
                                        }
                                        Modifier modifierA5 = BackgroundKt.a(modifierA4, j6, rectangleShapeKt$RectangleShape$2);
                                        composer3.e(-1224400529);
                                        boolean zI9 = composer3.I(timerPreset);
                                        final MotoBudsPreferencesManager motoBudsPreferencesManager2 = motoBudsPreferencesManager;
                                        final AmbientSoundService ambientSoundService4 = ambientSoundService3;
                                        boolean zK4 = zI9 | composer3.k(motoBudsPreferencesManager2) | composer3.k(ambientSoundService4);
                                        final String str2 = str;
                                        boolean zI10 = zK4 | composer3.I(str2);
                                        Object objF19 = composer3.f();
                                        if (zI10) {
                                            composer$Companion$Empty$2 = composer$Companion$Empty$4;
                                        } else {
                                            composer$Companion$Empty$2 = composer$Companion$Empty$4;
                                            if (objF19 != composer$Companion$Empty$2) {
                                                mutableIntState4 = mutableIntState5;
                                                ambientSoundService3 = ambientSoundService4;
                                            }
                                            composer3.G();
                                            Modifier modifierC2 = ClickableKt.c(7, modifierA5, (Function0) objF19, false);
                                            composer3.e(i9);
                                            measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer3);
                                            composer3.e(-1323940314);
                                            p = composer3.getP();
                                            persistentCompositionLocalMapZ = composer3.z();
                                            ComposeUiNode.b.getClass();
                                            function10 = ComposeUiNode.Companion.b;
                                            composableLambdaImplC3 = LayoutKt.c(modifierC2);
                                            if (composer3.s() != null) {
                                                ComposablesKt.b();
                                                throw null;
                                            }
                                            composer3.q();
                                            if (composer3.getO()) {
                                                composer3.t(function10);
                                            } else {
                                                composer3.A();
                                            }
                                            Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                            Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                            function11 = ComposeUiNode.Companion.j;
                                            if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                                e3.t(p, composer3, p, function11);
                                            }
                                            e3.w(composer3, composableLambdaImplC3, composer3, num, 2058660585);
                                            String strA6 = StringResources_androidKt.a(timerPreset.b, composer3);
                                            TextStyle textStyle2 = MaterialTheme.b(composer3).o;
                                            FontWeight fontWeight2 = FontWeight.m;
                                            long jB3 = TextUnitKt.b(12);
                                            if (z13) {
                                                composer3.e(-1334305116);
                                                j7 = MaterialTheme.a(composer3).n;
                                            } else {
                                                composer3.e(-1334303766);
                                                j7 = MaterialTheme.a(composer3).s;
                                            }
                                            composer3.G();
                                            Composer composer4 = composer3;
                                            TextKt.b(strA6, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, TextStyle.a(textStyle2, j7, jB3, fontWeight2, null, 0L, 0L, null, 16777208), composer4, 0, 3504, 51198);
                                            composer3 = composer4;
                                            e3.v(composer3);
                                            rowScopeInstance2 = rowScopeInstance3;
                                            companion3 = companion4;
                                            mutableIntState5 = mutableIntState4;
                                            rectangleShapeKt$RectangleShape$2 = rectangleShapeKt$RectangleShape$2;
                                            f2 = f3;
                                            it = it;
                                            num = num;
                                            composer$Companion$Empty$4 = composer$Companion$Empty$2;
                                            i9 = 733328855;
                                            aVar = this;
                                        }
                                        final MutableIntState mutableIntState6 = mutableIntState5;
                                        objF19 = new Function0() { // from class: com.motorola.motobuds.ui.fragment.c
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                int i11 = timerPreset.a;
                                                mutableIntState6.m(i11);
                                                motoBudsPreferencesManager2.t(i11);
                                                AmbientSoundService ambientSoundService5 = ambientSoundService4;
                                                if (ambientSoundService5 != null) {
                                                    ambientSoundService5.B.setValue(Integer.valueOf(i11));
                                                    ambientSoundService5.D.setValue(Long.valueOf(((long) i11) * 60));
                                                    ambientSoundService5.F.setValue(Boolean.valueOf(!AmbientSoundConstants.a.contains(Integer.valueOf(i11))));
                                                    ambientSoundService5.c().t(i11);
                                                    if (((Boolean) ambientSoundService5.v.getValue()).booleanValue()) {
                                                        ambientSoundService5.k();
                                                    } else {
                                                        ambientSoundService5.i(str2);
                                                    }
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        ambientSoundService3 = ambientSoundService4;
                                        mutableIntState4 = mutableIntState6;
                                        composer3.C(objF19);
                                        composer3.G();
                                        Modifier modifierC3 = ClickableKt.c(7, modifierA5, (Function0) objF19, false);
                                        composer3.e(i9);
                                        measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer3);
                                        composer3.e(-1323940314);
                                        p = composer3.getP();
                                        persistentCompositionLocalMapZ = composer3.z();
                                        ComposeUiNode.b.getClass();
                                        function10 = ComposeUiNode.Companion.b;
                                        composableLambdaImplC3 = LayoutKt.c(modifierC3);
                                        if (composer3.s() != null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer3.q();
                                        if (composer3.getO()) {
                                            composer3.t(function10);
                                        } else {
                                            composer3.A();
                                        }
                                        Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        function11 = ComposeUiNode.Companion.j;
                                        if (composer3.getO()) {
                                            e3.t(p, composer3, p, function11);
                                        } else {
                                            e3.t(p, composer3, p, function11);
                                        }
                                        e3.w(composer3, composableLambdaImplC3, composer3, num, 2058660585);
                                        String strA7 = StringResources_androidKt.a(timerPreset.b, composer3);
                                        TextStyle textStyle3 = MaterialTheme.b(composer3).o;
                                        FontWeight fontWeight3 = FontWeight.m;
                                        long jB4 = TextUnitKt.b(12);
                                        if (z13) {
                                            composer3.e(-1334305116);
                                            j7 = MaterialTheme.a(composer3).n;
                                        } else {
                                            composer3.e(-1334303766);
                                            j7 = MaterialTheme.a(composer3).s;
                                        }
                                        composer3.G();
                                        Composer composer5 = composer3;
                                        TextKt.b(strA7, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, TextStyle.a(textStyle3, j7, jB4, fontWeight3, null, 0L, 0L, null, 16777208), composer5, 0, 3504, 51198);
                                        composer3 = composer5;
                                        e3.v(composer3);
                                        rowScopeInstance2 = rowScopeInstance3;
                                        companion3 = companion4;
                                        mutableIntState5 = mutableIntState4;
                                        rectangleShapeKt$RectangleShape$2 = rectangleShapeKt$RectangleShape$2;
                                        f2 = f3;
                                        it = it;
                                        num = num;
                                        composer$Companion$Empty$4 = composer$Companion$Empty$2;
                                        i9 = 733328855;
                                        aVar = this;
                                    }
                                    RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$3 = rectangleShapeKt$RectangleShape$2;
                                    Integer num2 = num;
                                    Composer$Companion$Empty$1 composer$Companion$Empty$5 = composer$Companion$Empty$4;
                                    Modifier.Companion companion5 = companion3;
                                    composer3.G();
                                    Modifier modifierA6 = ClipKt.a(SizeKt.c(rowScopeInstance2.a(companion5, 1.0f), 38.0f), RoundedCornerShapeKt.b(f2));
                                    if (z12) {
                                        j5 = j13;
                                    } else {
                                        int i11 = Color.h;
                                        j5 = Color.f;
                                    }
                                    Modifier modifierA7 = BackgroundKt.a(modifierA6, j5, rectangleShapeKt$RectangleShape$3);
                                    composer3.e(5004770);
                                    Object objF20 = composer3.f();
                                    if (objF20 == composer$Companion$Empty$5) {
                                        z11 = false;
                                        objF20 = new x(mutableState2, 0);
                                        composer3.C(objF20);
                                    } else {
                                        z11 = false;
                                    }
                                    composer3.G();
                                    Modifier modifierC4 = ClickableKt.c(7, modifierA7, (Function0) objF20, z11);
                                    composer3.e(733328855);
                                    MeasurePolicy measurePolicyC3 = BoxKt.c(Alignment.Companion.e, z11, composer3);
                                    composer3.e(-1323940314);
                                    int p10 = composer3.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ10 = composer3.z();
                                    ComposeUiNode.b.getClass();
                                    Function0 function22 = ComposeUiNode.Companion.b;
                                    ComposableLambdaImpl composableLambdaImplC12 = LayoutKt.c(modifierC4);
                                    if (composer3.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        composer3.t(function22);
                                    } else {
                                        composer3.A();
                                    }
                                    Updater.a(composer3, measurePolicyC3, ComposeUiNode.Companion.g);
                                    Updater.a(composer3, persistentCompositionLocalMapZ10, ComposeUiNode.Companion.f);
                                    Function2 function23 = ComposeUiNode.Companion.j;
                                    if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p10))) {
                                        e3.t(p10, composer3, p10, function23);
                                    }
                                    e3.w(composer3, composableLambdaImplC12, composer3, num2, 2058660585);
                                    Painter painterA3 = PainterResources_androidKt.a(R.drawable.arrow, composer3);
                                    String strA8 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_more_timers, composer3);
                                    Modifier modifierK3 = SizeKt.k(PaddingKt.j(companion5, 0.0f, 0.0f, 5.0f, 0.0f, 11), 16.0f);
                                    if (z12) {
                                        composer3.e(-1260645609);
                                        jA2 = MaterialTheme.a(composer3).n;
                                    } else {
                                        composer3.e(-1260644288);
                                        jA2 = ColorResources_androidKt.a(R.color.dynamic_outline_variant, composer3);
                                    }
                                    composer3.G();
                                    IconKt.a(painterA3, strA8, modifierK3, jA2, composer3, 384);
                                    composer3.G();
                                    composer3.H();
                                    composer3.G();
                                    composer3.G();
                                    composer3.G();
                                    composer3.H();
                                    composer3.G();
                                    composer3.G();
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
                        }), composerImplO, 6);
                        SpacerKt.a(composerImplO, SizeKt.c(companion, 10.0f));
                        if (zBooleanValue) {
                            i5 = R.drawable.ic_pause;
                        } else {
                            i5 = R.drawable.ic_play;
                        }
                        Painter painterA = PainterResources_androidKt.a(i5, composerImplO);
                        if (zBooleanValue) {
                            composerImplO.e(-1537677688);
                            strA = StringResources_androidKt.a(R.string.ambient_sound_accessibility_pause, composerImplO);
                            z2 = false;
                        } else {
                            z2 = false;
                            composerImplO.e(-1537675481);
                            strA = StringResources_androidKt.a(R.string.ambient_sound_accessibility_play, composerImplO);
                        }
                        composerImplO.T(z2);
                        long j3 = Color.g;
                        Modifier modifierA = ClipKt.a(companion, RoundedCornerShapeKt.b(32.0f));
                        composerImplO.e(-1224400529);
                        boolean zK = composerImplO.k(ambientSoundService) | composerImplO.h(i4);
                        i6 = i7 & 896;
                        if (i6 == 256) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zK | z3;
                        objF = composerImplO.f();
                        if (z4 || objF == composer$Companion$Empty$1) {
                            objF = new Function0() { // from class: g0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    AmbientSoundService ambientSoundService2 = ambientSoundService;
                                    if (ambientSoundService2 != null) {
                                        Set set5 = (Set) mutableState.getF();
                                        set5.getClass();
                                        if (((Boolean) ambientSoundService2.v.getValue()).booleanValue()) {
                                            ambientSoundService2.f();
                                        } else {
                                            ambientSoundService2.x.setValue(set5);
                                            MutableStateFlow mutableStateFlow = ambientSoundService2.B;
                                            int i8 = i4;
                                            mutableStateFlow.setValue(Integer.valueOf(i8));
                                            ambientSoundService2.D.setValue(Long.valueOf(((long) i8) * 60));
                                            ambientSoundService2.i(str);
                                        }
                                    }
                                    return Unit.a;
                                }
                            };
                            composerImplO.C(objF);
                        }
                        composerImplO.T(false);
                        composerImpl = composerImplO;
                        IconKt.a(painterA, strA, ClickableKt.c(7, modifierA, (Function0) objF, false), j3, composerImpl, 3072);
                        SpacerKt.a(composerImpl, SizeKt.c(companion, 48.0f));
                        composerImpl.T(false);
                        composerImpl.T(true);
                        composerImpl.T(false);
                        composerImpl.T(false);
                        if (((Boolean) mutableState2.getF()).booleanValue()) {
                            composerImpl.e(-449507942);
                            composerImpl.e(5004770);
                            objF2 = composerImpl.f();
                            if (objF2 == composer$Companion$Empty$1) {
                                z5 = true;
                                objF2 = new x(mutableState2, 1);
                                composerImpl.C(objF2);
                            } else {
                                z5 = true;
                            }
                            Function0 function1 = (Function0) objF2;
                            composerImpl.T(false);
                            composerImpl.e(-1224400529);
                            boolean zK2 = composerImpl.k(motoBudsPreferencesManager) | composerImpl.k(ambientSoundService);
                            if (i6 != 256) {
                                z5 = false;
                            }
                            z6 = zK2 | z5;
                            objF3 = composerImpl.f();
                            if (z6 || objF3 == composer$Companion$Empty$1) {
                                h0 h0Var = new h0(motoBudsPreferencesManager, ambientSoundService, str, mutableIntState, mutableState2, 0);
                                composerImpl.C(h0Var);
                                objF3 = h0Var;
                            }
                            composerImpl.T(false);
                            c(j, function1, (Function1) objF3, composerImpl, ((i7 >> 9) & 14) | 48);
                            composerImpl = composerImpl;
                            composerImpl.T(false);
                        } else {
                            composerImpl.e(-449007261);
                            composerImpl.T(false);
                        }
                    }
                    if (z7) {
                        f = 20.0f;
                    } else {
                        f = 20.0f;
                    }
                    Modifier modifierC2 = ScrollKt.c(SizeKt.c, scrollStateB);
                    long jA2 = ColorResources_androidKt.a(R.color.dynamic_surface, composerImplO);
                    RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$2 = RectangleShapeKt.a;
                    Modifier modifierG2 = PaddingKt.g(BackgroundKt.a(modifierC2, jA2, rectangleShapeKt$RectangleShape$2), f, 16.0f);
                    composerImplO.e(-483455358);
                    Arrangement$Top$1 arrangement$Top$2 = Arrangement.c;
                    MeasurePolicy measurePolicyA3 = ColumnKt.a(arrangement$Top$2, Alignment.Companion.l, composerImplO);
                    composerImplO.e(-1323940314);
                    i2 = composerImplO.P;
                    PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
                    ComposeUiNode.b.getClass();
                    function0 = ComposeUiNode.Companion.b;
                    ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierG2);
                    composerImplO.q();
                    Set set5 = set2;
                    if (composerImplO.O) {
                        composerImplO.t(function0);
                    } else {
                        composerImplO.A();
                    }
                    Function2 function5 = ComposeUiNode.Companion.g;
                    Updater.a(composerImplO, measurePolicyA3, function5);
                    Function2 function6 = ComposeUiNode.Companion.f;
                    Updater.a(composerImplO, persistentCompositionLocalMapO3, function6);
                    function2 = ComposeUiNode.Companion.j;
                    if (composerImplO.O) {
                        l.v(i2, composerImplO, i2, function2);
                    } else {
                        l.v(i2, composerImplO, i2, function2);
                    }
                    l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
                    FillElement fillElement2 = SizeKt.a;
                    composerImplO.e(-483455358);
                    MeasurePolicy measurePolicyA4 = ColumnKt.a(arrangement$Top$2, Alignment.Companion.k, composerImplO);
                    composerImplO.e(-1323940314);
                    i3 = composerImplO.P;
                    PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
                    ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(fillElement2);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function0);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicyA4, function5);
                    Updater.a(composerImplO, persistentCompositionLocalMapO4, function6);
                    if (composerImplO.O) {
                        l.v(i3, composerImplO, i3, function2);
                    } else {
                        l.v(i3, composerImplO, i3, function2);
                    }
                    l.y(composerImplO, composableLambdaImplC4, composerImplO, 0, 2058660585);
                    String strA3 = StringResources_androidKt.a(R.string.ambient_sound_desc, composerImplO);
                    TextStyle textStyleA2 = TextStyle.a(MaterialTheme.b(composerImplO).k, MaterialTheme.a(composerImplO).s, 0L, null, null, 0L, TextUnitKt.b(20), null, 16646142);
                    Modifier.Companion companion2 = Modifier.Companion.f;
                    TextKt.b(strA3, PaddingKt.j(companion2, 0.0f, 0.0f, 0.0f, 16.0f, 7), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleA2, composerImplO, 48, 0, 65532);
                    l.z(composerImplO, false, true, false, false);
                    final long j4 = jLongValue;
                    BoxWithConstraintsKt.a(BackgroundKt.a(ClipKt.a(SizeKt.c(PaddingKt.j(fillElement2, 0.0f, 0.0f, 0.0f, 24.0f, 7), 108.0f), RoundedCornerShapeKt.b(59.0f)), ColorResources_androidKt.a(R.color.dynamic_border, composerImplO), rectangleShapeKt$RectangleShape$2), null, ComposableLambdaKt.b(composerImplO, -106741613, new w(enumEntries, set5, j, ambientSoundService, motoBudsPreferencesManager, mutableState)), composerImplO, 3072);
                    i4 = iIntValue;
                    final MutableIntState mutableIntState4 = mutableIntState;
                    b(ComposableLambdaKt.b(composerImplO, 1233341936, new Function3() { // from class: com.motorola.motobuds.ui.fragment.a
                        /* JADX WARN: Code duplicated, block: B:192:0x08f5  */
                        /* JADX WARN: Code duplicated, block: B:194:0x08fe  */
                        /* JADX WARN: Code duplicated, block: B:195:0x0902  */
                        /* JADX WARN: Code duplicated, block: B:202:0x092a  */
                        /* JADX WARN: Code duplicated, block: B:205:0x0947  */
                        /* JADX WARN: Code duplicated, block: B:207:0x0959  */
                        /* JADX WARN: Code duplicated, block: B:260:0x09e8 A[SYNTHETIC] */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function3
                        public final Object g(Object obj2, Object obj3, Object obj4) throws XmlPullParserException, IOException {
                            Function0 function7;
                            Function2 function8;
                            boolean z10;
                            long j5;
                            long j6;
                            Function2 function9;
                            Function0 function10;
                            Function2 function11;
                            Function2 function12;
                            long j7;
                            boolean z11;
                            long jA3;
                            long j8;
                            Composer$Companion$Empty$1 composer$Companion$Empty$2;
                            MutableIntState mutableIntState5;
                            MeasurePolicy measurePolicyC;
                            int p;
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ;
                            Function0 function13;
                            ComposableLambdaImpl composableLambdaImplC5;
                            Function2 function14;
                            long j9;
                            Composer composer2 = (Composer) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            ((ColumnScope) obj2).getClass();
                            if ((iIntValue2 & 17) == 16 && composer2.r()) {
                                composer2.v();
                            } else {
                                FillElement fillElement3 = SizeKt.a;
                                composer2.e(-483455358);
                                Arrangement$Top$1 arrangement$Top$3 = Arrangement.c;
                                BiasAlignment.Horizontal horizontal = Alignment.Companion.k;
                                MeasurePolicy measurePolicyA5 = ColumnKt.a(arrangement$Top$3, horizontal, composer2);
                                composer2.e(-1323940314);
                                int p2 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer2.z();
                                ComposeUiNode.b.getClass();
                                Function0 function15 = ComposeUiNode.Companion.b;
                                ComposableLambdaImpl composableLambdaImplC6 = LayoutKt.c(fillElement3);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function15);
                                } else {
                                    composer2.A();
                                }
                                Function2 function16 = ComposeUiNode.Companion.g;
                                Updater.a(composer2, measurePolicyA5, function16);
                                Function2 function17 = ComposeUiNode.Companion.f;
                                Updater.a(composer2, persistentCompositionLocalMapZ2, function17);
                                Function2 function18 = ComposeUiNode.Companion.j;
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p2))) {
                                    e3.t(p2, composer2, p2, function18);
                                }
                                e3.w(composer2, composableLambdaImplC6, composer2, 0, 2058660585);
                                Modifier modifierI = PaddingKt.i(fillElement3, 0.0f, 8.0f, 4.0f, 8.0f);
                                composer2.e(693286680);
                                Arrangement$SpaceBetween$1 arrangement$SpaceBetween$1 = Arrangement.g;
                                BiasAlignment.Vertical vertical = Alignment.Companion.i;
                                MeasurePolicy measurePolicyA6 = RowKt.a(arrangement$SpaceBetween$1, vertical, composer2);
                                composer2.e(-1323940314);
                                int p3 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ3 = composer2.z();
                                ComposableLambdaImpl composableLambdaImplC7 = LayoutKt.c(modifierI);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function15);
                                } else {
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA6, function16);
                                Updater.a(composer2, persistentCompositionLocalMapZ3, function17);
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p3))) {
                                    e3.t(p3, composer2, p3, function18);
                                }
                                e3.w(composer2, composableLambdaImplC7, composer2, 0, 2058660585);
                                String strA4 = StringResources_androidKt.a(R.string.ambient_sound_volume, composer2);
                                long jB = TextUnitKt.b(14);
                                long jB2 = TextUnitKt.b(20);
                                FontWeight fontWeight = FontWeight.m;
                                TextStyle textStyle = new TextStyle(MaterialTheme.a(composer2).s, jB, fontWeight, null, TextUnitKt.a(0.1d), 0, jB2, 16646008);
                                RowScopeInstance rowScopeInstance = RowScopeInstance.a;
                                Modifier.Companion companion3 = Modifier.Companion.f;
                                TextKt.b(strA4, rowScopeInstance.a(companion3, 1.0f), 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, textStyle, composer2, 0, 3120, 55292);
                                Set set6 = Utils.a;
                                State state = mutableStateA3;
                                TextKt.b(Utils.f(Integer.valueOf((int) (((Number) state.getF()).floatValue() * 100.0f))), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composer2).s, TextUnitKt.b(14), FontWeight.j, null, TextUnitKt.a(0.25d), 2, TextUnitKt.b(20), 16613240), composer2, 0, 0, 65534);
                                e3.v(composer2);
                                Modifier modifierJ = PaddingKt.j(fillElement3, 4.0f, 0.0f, 4.0f, 12.0f, 2);
                                composer2.e(693286680);
                                Arrangement$Start$1 arrangement$Start$1 = Arrangement.a;
                                MeasurePolicy measurePolicyA7 = RowKt.a(arrangement$Start$1, vertical, composer2);
                                composer2.e(-1323940314);
                                int p4 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ4 = composer2.z();
                                ComposableLambdaImpl composableLambdaImplC8 = LayoutKt.c(modifierJ);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    function7 = function15;
                                    composer2.t(function7);
                                } else {
                                    function7 = function15;
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA7, function16);
                                Updater.a(composer2, persistentCompositionLocalMapZ4, function17);
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p4))) {
                                    function8 = function18;
                                    e3.t(p4, composer2, p4, function8);
                                } else {
                                    function8 = function18;
                                }
                                e3.w(composer2, composableLambdaImplC8, composer2, 0, 2058660585);
                                Painter painterA2 = PainterResources_androidKt.a(R.drawable.ic_volume_no_bars, composer2);
                                String strA5 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_mute, composer2);
                                Modifier modifierK = SizeKt.k(companion3, 20.0f);
                                composer2.e(5004770);
                                final AmbientSoundService ambientSoundService2 = ambientSoundService;
                                boolean zK3 = composer2.k(ambientSoundService2);
                                Object objF16 = composer2.f();
                                Composer$Companion$Empty$1 composer$Companion$Empty$3 = Composer.Companion.a;
                                if (zK3 || objF16 == composer$Companion$Empty$3) {
                                    z10 = false;
                                    final int objArr = null == true ? 1 : 0;
                                    objF16 = new Function0() { // from class: j0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i9 = objArr;
                                            Unit unit = Unit.a;
                                            AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                            switch (i9) {
                                                case 0:
                                                    if (ambientSoundService3 != null) {
                                                        ambientSoundService3.h(0.0f);
                                                    }
                                                    break;
                                                default:
                                                    if (ambientSoundService3 != null) {
                                                        ambientSoundService3.h(1.0f);
                                                    }
                                                    break;
                                            }
                                            return unit;
                                        }
                                    };
                                    composer2.C(objF16);
                                } else {
                                    z10 = false;
                                }
                                composer2.G();
                                Function2 function19 = function8;
                                IconKt.a(painterA2, strA5, ClickableKt.c(7, modifierK, (Function0) objF16, z10), ColorResources_androidKt.a(R.color.ambient_icon_color, composer2), composer2, 0);
                                SpacerKt.a(composer2, SizeKt.n(companion3, 12.0f));
                                float fFloatValue = ((Number) state.getF()).floatValue();
                                composer2.e(5004770);
                                boolean zK4 = composer2.k(ambientSoundService2);
                                Object objF17 = composer2.f();
                                if (zK4 || objF17 == composer$Companion$Empty$3) {
                                    objF17 = new defpackage.c(2, ambientSoundService2);
                                    composer2.C(objF17);
                                }
                                Function1 function110 = (Function1) objF17;
                                composer2.G();
                                Modifier modifierA2 = rowScopeInstance.a(companion3, 1.0f);
                                long j10 = MaterialTheme.a(composer2).H;
                                composer2.e(885588574);
                                long j11 = Color.g;
                                SliderColors sliderColorsF = SliderDefaults.f(MaterialTheme.a(composer2));
                                long j12 = j;
                                if (j12 != j11) {
                                    j5 = j12;
                                    j6 = j5;
                                } else {
                                    j5 = j12;
                                    j6 = sliderColorsF.a;
                                }
                                long j13 = j12 != j11 ? j5 : sliderColorsF.b;
                                long j14 = j11 != j11 ? j11 : sliderColorsF.c;
                                if (j10 == j11) {
                                    j10 = sliderColorsF.d;
                                }
                                SliderColors sliderColors = new SliderColors(j6, j13, j14, j10, r1 != 0 ? j11 : sliderColorsF.e, r1 != 0 ? j11 : sliderColorsF.f, r1 != 0 ? j11 : sliderColorsF.g, r1 != 0 ? j11 : sliderColorsF.h, r1 != 0 ? j11 : sliderColorsF.i, j11 != j11 ? j11 : sliderColorsF.j);
                                composer2.G();
                                Function0 function111 = function7;
                                long j15 = j5;
                                SliderKt.c(fFloatValue, function110, modifierA2, false, null, sliderColors, null, composer2, 0);
                                SpacerKt.a(composer2, SizeKt.n(companion3, 12.0f));
                                Painter painterA3 = PainterResources_androidKt.a(R.drawable.ic_volume_bars, composer2);
                                String strA6 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_max, composer2);
                                Modifier modifierK2 = SizeKt.k(companion3, 20.0f);
                                composer2.e(5004770);
                                boolean zK5 = composer2.k(ambientSoundService2);
                                Object objF18 = composer2.f();
                                final int i8 = 1;
                                if (zK5 || objF18 == composer$Companion$Empty$3) {
                                    objF18 = new Function0() { // from class: j0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i9 = i8;
                                            Unit unit = Unit.a;
                                            AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                            switch (i9) {
                                                case 0:
                                                    if (ambientSoundService3 != null) {
                                                        ambientSoundService3.h(0.0f);
                                                    }
                                                    break;
                                                default:
                                                    if (ambientSoundService3 != null) {
                                                        ambientSoundService3.h(1.0f);
                                                    }
                                                    break;
                                            }
                                            return unit;
                                        }
                                    };
                                    composer2.C(objF18);
                                }
                                composer2.G();
                                IconKt.a(painterA3, strA6, ClickableKt.c(7, modifierK2, (Function0) objF18, false), ColorResources_androidKt.a(R.color.ambient_icon_color, composer2), composer2, 0);
                                composer2.G();
                                composer2.H();
                                composer2.G();
                                composer2.G();
                                composer2.G();
                                composer2.H();
                                composer2.G();
                                composer2.G();
                                DividerKt.a(PaddingKt.g(fillElement3, 12.0f, 12.0f), 1.0f, MaterialTheme.a(composer2).H, composer2, 48, 0);
                                composer2.e(-483455358);
                                MeasurePolicy measurePolicyA8 = ColumnKt.a(arrangement$Top$3, horizontal, composer2);
                                composer2.e(-1323940314);
                                int p5 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ5 = composer2.z();
                                ComposableLambdaImpl composableLambdaImplC9 = LayoutKt.c(fillElement3);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function111);
                                } else {
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA8, function16);
                                Updater.a(composer2, persistentCompositionLocalMapZ5, function17);
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p5))) {
                                    function9 = function19;
                                    e3.t(p5, composer2, p5, function9);
                                } else {
                                    function9 = function19;
                                }
                                e3.w(composer2, composableLambdaImplC9, composer2, 0, 2058660585);
                                Modifier modifierI2 = PaddingKt.i(fillElement3, 0.0f, 8.0f, 0.0f, 8.0f);
                                composer2.e(693286680);
                                MeasurePolicy measurePolicyA9 = RowKt.a(arrangement$Start$1, vertical, composer2);
                                composer2.e(-1323940314);
                                int p6 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ6 = composer2.z();
                                ComposableLambdaImpl composableLambdaImplC10 = LayoutKt.c(modifierI2);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function111);
                                } else {
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA9, function16);
                                Updater.a(composer2, persistentCompositionLocalMapZ6, function17);
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p6))) {
                                    e3.t(p6, composer2, p6, function9);
                                }
                                e3.w(composer2, composableLambdaImplC10, composer2, 0, 2058660585);
                                Function2 function112 = function9;
                                AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                Composer$Companion$Empty$1 composer$Companion$Empty$4 = composer$Companion$Empty$3;
                                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                                TextKt.b(StringResources_androidKt.a(R.string.ambient_sound_timer, composer2), rowScopeInstance.a(companion3, 1.0f), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composer2).s, TextUnitKt.b(14), fontWeight, null, TextUnitKt.a(0.1d), 0, TextUnitKt.b(20), 16646008), composer2, 0, 0, 65532);
                                composer2.G();
                                composer2.H();
                                composer2.G();
                                composer2.G();
                                Modifier modifierH = PaddingKt.h(fillElement3, 0.0f, 12.0f, 1);
                                composer2.e(693286680);
                                MeasurePolicy measurePolicyA10 = RowKt.a(Arrangement.e, vertical, composer2);
                                composer2.e(-1323940314);
                                int p7 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ7 = composer2.z();
                                ComposableLambdaImpl composableLambdaImplC11 = LayoutKt.c(modifierH);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    function10 = function111;
                                    composer2.t(function10);
                                } else {
                                    function10 = function111;
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA10, function16);
                                Updater.a(composer2, persistentCompositionLocalMapZ7, function17);
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p7))) {
                                    function11 = function112;
                                    e3.t(p7, composer2, p7, function11);
                                } else {
                                    function11 = function112;
                                }
                                e3.w(composer2, composableLambdaImplC11, composer2, 0, 2058660585);
                                IconKt.a(PainterResources_androidKt.a(R.drawable.ic_timer, composer2), StringResources_androidKt.a(R.string.ambient_sound_accessibility_timer, composer2), SizeKt.k(companion3, 24.0f), MaterialTheme.a(composer2).q, composer2, 384);
                                SpacerKt.a(composer2, SizeKt.n(companion3, 12.0f));
                                Function0 function20 = function10;
                                Function2 function21 = function11;
                                Modifier.Companion companion4 = companion3;
                                TextKt.b(Utils.d(j4), null, 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer2).g, MaterialTheme.a(composer2).q, 0L, fontWeight, null, 0L, 0L, null, 16777210), composer2, 0, 0, 65022);
                                Composer composer3 = composer2;
                                composer3.G();
                                composer3.H();
                                composer3.G();
                                composer3.G();
                                Modifier modifierA3 = ClipKt.a(SizeKt.c(fillElement3, 58.0f), RoundedCornerShapeKt.b(16.0f));
                                long jA4 = ColorResources_androidKt.a(R.color.bg_ambient_timer_container, composer3);
                                RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$3 = RectangleShapeKt.a;
                                Modifier modifierA4 = BackgroundKt.a(modifierA3, jA4, rectangleShapeKt$RectangleShape$3);
                                float f2 = 10.0f;
                                Modifier modifierF = PaddingKt.f(modifierA4, 10.0f);
                                int i9 = 733328855;
                                composer3.e(733328855);
                                MeasurePolicy measurePolicyC2 = BoxKt.c(Alignment.Companion.a, false, composer3);
                                composer3.e(-1323940314);
                                int p8 = composer3.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ8 = composer3.z();
                                ComposableLambdaImpl composableLambdaImplC12 = LayoutKt.c(modifierF);
                                if (composer3.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer3.q();
                                if (composer3.getO()) {
                                    composer3.t(function20);
                                } else {
                                    composer3.A();
                                }
                                Updater.a(composer3, measurePolicyC2, function16);
                                Updater.a(composer3, persistentCompositionLocalMapZ8, function17);
                                if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p8))) {
                                    function12 = function21;
                                    e3.t(p8, composer3, p8, function12);
                                } else {
                                    function12 = function21;
                                }
                                Integer num = 0;
                                e3.w(composer3, composableLambdaImplC12, composer3, null, 2058660585);
                                Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(10.0f);
                                composer3.e(693286680);
                                MeasurePolicy measurePolicyA11 = RowKt.a(spacedAlignedG, vertical, composer3);
                                composer3.e(-1323940314);
                                int p9 = composer3.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ9 = composer3.z();
                                ComposableLambdaImpl composableLambdaImplC13 = LayoutKt.c(fillElement3);
                                if (composer3.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer3.q();
                                if (composer3.getO()) {
                                    composer3.t(function20);
                                } else {
                                    composer3.A();
                                }
                                Updater.a(composer3, measurePolicyA11, function16);
                                Updater.a(composer3, persistentCompositionLocalMapZ9, function17);
                                if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p9))) {
                                    e3.t(p9, composer3, p9, function12);
                                }
                                composableLambdaImplC13.g(new SkippableUpdater(composer3), composer3, null);
                                composer3.e(2058660585);
                                List listH = CollectionsKt.H(new TimerPreset(0, R.string.ambient_sound_preset_off), new TimerPreset(15, R.string.ambient_sound_preset_15), new TimerPreset(30, R.string.ambient_sound_preset_30), new TimerPreset(45, R.string.ambient_sound_preset_45), new TimerPreset(60, R.string.ambient_sound_preset_60), new TimerPreset(90, R.string.ambient_sound_preset_90));
                                a aVar = this;
                                MutableIntState mutableIntState6 = mutableIntState4;
                                boolean z12 = mutableIntState6.f() > 0 && !AmbientSoundConstants.a.contains(Integer.valueOf(mutableIntState6.f()));
                                composer3.e(-1827296549);
                                Iterator it = listH.iterator();
                                while (it.hasNext()) {
                                    final TimerPreset timerPreset = (TimerPreset) it.next();
                                    RowScopeInstance rowScopeInstance3 = rowScopeInstance2;
                                    Modifier.Companion companion5 = companion4;
                                    float f3 = f2;
                                    boolean z13 = !z12 && timerPreset.a == mutableIntState6.f();
                                    Modifier modifierA5 = ClipKt.a(SizeKt.c(PaddingKt.h(rowScopeInstance3.a(companion5, timerPreset.a == 0 ? 1.5f : 1.0f), 2.0f, 0.0f, 2), 38.0f), RoundedCornerShapeKt.b(f3));
                                    if (z13) {
                                        j8 = j15;
                                    } else {
                                        int i10 = Color.h;
                                        j8 = Color.f;
                                    }
                                    Modifier modifierA6 = BackgroundKt.a(modifierA5, j8, rectangleShapeKt$RectangleShape$3);
                                    composer3.e(-1224400529);
                                    boolean zI9 = composer3.I(timerPreset);
                                    final MotoBudsPreferencesManager motoBudsPreferencesManager2 = motoBudsPreferencesManager;
                                    final AmbientSoundService ambientSoundService4 = ambientSoundService3;
                                    boolean zK6 = zI9 | composer3.k(motoBudsPreferencesManager2) | composer3.k(ambientSoundService4);
                                    final String str2 = str;
                                    boolean zI10 = zK6 | composer3.I(str2);
                                    Object objF19 = composer3.f();
                                    if (zI10) {
                                        composer$Companion$Empty$2 = composer$Companion$Empty$4;
                                    } else {
                                        composer$Companion$Empty$2 = composer$Companion$Empty$4;
                                        if (objF19 != composer$Companion$Empty$2) {
                                            mutableIntState5 = mutableIntState6;
                                            ambientSoundService3 = ambientSoundService4;
                                        }
                                        composer3.G();
                                        Modifier modifierC3 = ClickableKt.c(7, modifierA6, (Function0) objF19, false);
                                        composer3.e(i9);
                                        measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer3);
                                        composer3.e(-1323940314);
                                        p = composer3.getP();
                                        persistentCompositionLocalMapZ = composer3.z();
                                        ComposeUiNode.b.getClass();
                                        function13 = ComposeUiNode.Companion.b;
                                        composableLambdaImplC5 = LayoutKt.c(modifierC3);
                                        if (composer3.s() != null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer3.q();
                                        if (composer3.getO()) {
                                            composer3.t(function13);
                                        } else {
                                            composer3.A();
                                        }
                                        Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        function14 = ComposeUiNode.Companion.j;
                                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                            e3.t(p, composer3, p, function14);
                                        }
                                        e3.w(composer3, composableLambdaImplC5, composer3, num, 2058660585);
                                        String strA7 = StringResources_androidKt.a(timerPreset.b, composer3);
                                        TextStyle textStyle3 = MaterialTheme.b(composer3).o;
                                        FontWeight fontWeight3 = FontWeight.m;
                                        long jB4 = TextUnitKt.b(12);
                                        if (z13) {
                                            composer3.e(-1334305116);
                                            j9 = MaterialTheme.a(composer3).n;
                                        } else {
                                            composer3.e(-1334303766);
                                            j9 = MaterialTheme.a(composer3).s;
                                        }
                                        composer3.G();
                                        Composer composer5 = composer3;
                                        TextKt.b(strA7, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, TextStyle.a(textStyle3, j9, jB4, fontWeight3, null, 0L, 0L, null, 16777208), composer5, 0, 3504, 51198);
                                        composer3 = composer5;
                                        e3.v(composer3);
                                        rowScopeInstance2 = rowScopeInstance3;
                                        companion4 = companion5;
                                        mutableIntState6 = mutableIntState5;
                                        rectangleShapeKt$RectangleShape$3 = rectangleShapeKt$RectangleShape$3;
                                        f2 = f3;
                                        it = it;
                                        num = num;
                                        composer$Companion$Empty$4 = composer$Companion$Empty$2;
                                        i9 = 733328855;
                                        aVar = this;
                                    }
                                    final MutableIntState mutableIntState7 = mutableIntState6;
                                    objF19 = new Function0() { // from class: com.motorola.motobuds.ui.fragment.c
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i11 = timerPreset.a;
                                            mutableIntState7.m(i11);
                                            motoBudsPreferencesManager2.t(i11);
                                            AmbientSoundService ambientSoundService5 = ambientSoundService4;
                                            if (ambientSoundService5 != null) {
                                                ambientSoundService5.B.setValue(Integer.valueOf(i11));
                                                ambientSoundService5.D.setValue(Long.valueOf(((long) i11) * 60));
                                                ambientSoundService5.F.setValue(Boolean.valueOf(!AmbientSoundConstants.a.contains(Integer.valueOf(i11))));
                                                ambientSoundService5.c().t(i11);
                                                if (((Boolean) ambientSoundService5.v.getValue()).booleanValue()) {
                                                    ambientSoundService5.k();
                                                } else {
                                                    ambientSoundService5.i(str2);
                                                }
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    ambientSoundService3 = ambientSoundService4;
                                    mutableIntState5 = mutableIntState7;
                                    composer3.C(objF19);
                                    composer3.G();
                                    Modifier modifierC4 = ClickableKt.c(7, modifierA6, (Function0) objF19, false);
                                    composer3.e(i9);
                                    measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer3);
                                    composer3.e(-1323940314);
                                    p = composer3.getP();
                                    persistentCompositionLocalMapZ = composer3.z();
                                    ComposeUiNode.b.getClass();
                                    function13 = ComposeUiNode.Companion.b;
                                    composableLambdaImplC5 = LayoutKt.c(modifierC4);
                                    if (composer3.s() != null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        composer3.t(function13);
                                    } else {
                                        composer3.A();
                                    }
                                    Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                    Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                    function14 = ComposeUiNode.Companion.j;
                                    if (composer3.getO()) {
                                        e3.t(p, composer3, p, function14);
                                    } else {
                                        e3.t(p, composer3, p, function14);
                                    }
                                    e3.w(composer3, composableLambdaImplC5, composer3, num, 2058660585);
                                    String strA8 = StringResources_androidKt.a(timerPreset.b, composer3);
                                    TextStyle textStyle4 = MaterialTheme.b(composer3).o;
                                    FontWeight fontWeight4 = FontWeight.m;
                                    long jB5 = TextUnitKt.b(12);
                                    if (z13) {
                                        composer3.e(-1334305116);
                                        j9 = MaterialTheme.a(composer3).n;
                                    } else {
                                        composer3.e(-1334303766);
                                        j9 = MaterialTheme.a(composer3).s;
                                    }
                                    composer3.G();
                                    Composer composer6 = composer3;
                                    TextKt.b(strA8, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, TextStyle.a(textStyle4, j9, jB5, fontWeight4, null, 0L, 0L, null, 16777208), composer6, 0, 3504, 51198);
                                    composer3 = composer6;
                                    e3.v(composer3);
                                    rowScopeInstance2 = rowScopeInstance3;
                                    companion4 = companion5;
                                    mutableIntState6 = mutableIntState5;
                                    rectangleShapeKt$RectangleShape$3 = rectangleShapeKt$RectangleShape$3;
                                    f2 = f3;
                                    it = it;
                                    num = num;
                                    composer$Companion$Empty$4 = composer$Companion$Empty$2;
                                    i9 = 733328855;
                                    aVar = this;
                                }
                                RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$4 = rectangleShapeKt$RectangleShape$3;
                                Integer num2 = num;
                                Composer$Companion$Empty$1 composer$Companion$Empty$5 = composer$Companion$Empty$4;
                                Modifier.Companion companion6 = companion4;
                                composer3.G();
                                Modifier modifierA7 = ClipKt.a(SizeKt.c(rowScopeInstance2.a(companion6, 1.0f), 38.0f), RoundedCornerShapeKt.b(f2));
                                if (z12) {
                                    j7 = j15;
                                } else {
                                    int i11 = Color.h;
                                    j7 = Color.f;
                                }
                                Modifier modifierA8 = BackgroundKt.a(modifierA7, j7, rectangleShapeKt$RectangleShape$4);
                                composer3.e(5004770);
                                Object objF20 = composer3.f();
                                if (objF20 == composer$Companion$Empty$5) {
                                    z11 = false;
                                    objF20 = new x(mutableState2, 0);
                                    composer3.C(objF20);
                                } else {
                                    z11 = false;
                                }
                                composer3.G();
                                Modifier modifierC5 = ClickableKt.c(7, modifierA8, (Function0) objF20, z11);
                                composer3.e(733328855);
                                MeasurePolicy measurePolicyC3 = BoxKt.c(Alignment.Companion.e, z11, composer3);
                                composer3.e(-1323940314);
                                int p10 = composer3.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ10 = composer3.z();
                                ComposeUiNode.b.getClass();
                                Function0 function22 = ComposeUiNode.Companion.b;
                                ComposableLambdaImpl composableLambdaImplC14 = LayoutKt.c(modifierC5);
                                if (composer3.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer3.q();
                                if (composer3.getO()) {
                                    composer3.t(function22);
                                } else {
                                    composer3.A();
                                }
                                Updater.a(composer3, measurePolicyC3, ComposeUiNode.Companion.g);
                                Updater.a(composer3, persistentCompositionLocalMapZ10, ComposeUiNode.Companion.f);
                                Function2 function23 = ComposeUiNode.Companion.j;
                                if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p10))) {
                                    e3.t(p10, composer3, p10, function23);
                                }
                                e3.w(composer3, composableLambdaImplC14, composer3, num2, 2058660585);
                                Painter painterA4 = PainterResources_androidKt.a(R.drawable.arrow, composer3);
                                String strA9 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_more_timers, composer3);
                                Modifier modifierK3 = SizeKt.k(PaddingKt.j(companion6, 0.0f, 0.0f, 5.0f, 0.0f, 11), 16.0f);
                                if (z12) {
                                    composer3.e(-1260645609);
                                    jA3 = MaterialTheme.a(composer3).n;
                                } else {
                                    composer3.e(-1260644288);
                                    jA3 = ColorResources_androidKt.a(R.color.dynamic_outline_variant, composer3);
                                }
                                composer3.G();
                                IconKt.a(painterA4, strA9, modifierK3, jA3, composer3, 384);
                                composer3.G();
                                composer3.H();
                                composer3.G();
                                composer3.G();
                                composer3.G();
                                composer3.H();
                                composer3.G();
                                composer3.G();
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
                    }), composerImplO, 6);
                    SpacerKt.a(composerImplO, SizeKt.c(companion2, 10.0f));
                    if (zBooleanValue) {
                        i5 = R.drawable.ic_pause;
                    } else {
                        i5 = R.drawable.ic_play;
                    }
                    Painter painterA2 = PainterResources_androidKt.a(i5, composerImplO);
                    if (zBooleanValue) {
                        composerImplO.e(-1537677688);
                        strA = StringResources_androidKt.a(R.string.ambient_sound_accessibility_pause, composerImplO);
                        z2 = false;
                    } else {
                        z2 = false;
                        composerImplO.e(-1537675481);
                        strA = StringResources_androidKt.a(R.string.ambient_sound_accessibility_play, composerImplO);
                    }
                    composerImplO.T(z2);
                    long j5 = Color.g;
                    Modifier modifierA2 = ClipKt.a(companion2, RoundedCornerShapeKt.b(32.0f));
                    composerImplO.e(-1224400529);
                    boolean zK3 = composerImplO.k(ambientSoundService) | composerImplO.h(i4);
                    i6 = i7 & 896;
                    if (i6 == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zK3 | z3;
                    objF = composerImplO.f();
                    if (z4) {
                        objF = new Function0() { // from class: g0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                AmbientSoundService ambientSoundService2 = ambientSoundService;
                                if (ambientSoundService2 != null) {
                                    Set set6 = (Set) mutableState.getF();
                                    set6.getClass();
                                    if (((Boolean) ambientSoundService2.v.getValue()).booleanValue()) {
                                        ambientSoundService2.f();
                                    } else {
                                        ambientSoundService2.x.setValue(set6);
                                        MutableStateFlow mutableStateFlow = ambientSoundService2.B;
                                        int i8 = i4;
                                        mutableStateFlow.setValue(Integer.valueOf(i8));
                                        ambientSoundService2.D.setValue(Long.valueOf(((long) i8) * 60));
                                        ambientSoundService2.i(str);
                                    }
                                }
                                return Unit.a;
                            }
                        };
                        composerImplO.C(objF);
                    } else {
                        objF = new Function0() { // from class: g0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                AmbientSoundService ambientSoundService2 = ambientSoundService;
                                if (ambientSoundService2 != null) {
                                    Set set6 = (Set) mutableState.getF();
                                    set6.getClass();
                                    if (((Boolean) ambientSoundService2.v.getValue()).booleanValue()) {
                                        ambientSoundService2.f();
                                    } else {
                                        ambientSoundService2.x.setValue(set6);
                                        MutableStateFlow mutableStateFlow = ambientSoundService2.B;
                                        int i8 = i4;
                                        mutableStateFlow.setValue(Integer.valueOf(i8));
                                        ambientSoundService2.D.setValue(Long.valueOf(((long) i8) * 60));
                                        ambientSoundService2.i(str);
                                    }
                                }
                                return Unit.a;
                            }
                        };
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    composerImpl = composerImplO;
                    IconKt.a(painterA2, strA, ClickableKt.c(7, modifierA2, (Function0) objF, false), j5, composerImpl, 3072);
                    SpacerKt.a(composerImpl, SizeKt.c(companion2, 48.0f));
                    composerImpl.T(false);
                    composerImpl.T(true);
                    composerImpl.T(false);
                    composerImpl.T(false);
                    if (((Boolean) mutableState2.getF()).booleanValue()) {
                        composerImpl.e(-449507942);
                        composerImpl.e(5004770);
                        objF2 = composerImpl.f();
                        if (objF2 == composer$Companion$Empty$1) {
                            z5 = true;
                            objF2 = new x(mutableState2, 1);
                            composerImpl.C(objF2);
                        } else {
                            z5 = true;
                        }
                        Function0 function7 = (Function0) objF2;
                        composerImpl.T(false);
                        composerImpl.e(-1224400529);
                        boolean zK4 = composerImpl.k(motoBudsPreferencesManager) | composerImpl.k(ambientSoundService);
                        if (i6 != 256) {
                            z5 = false;
                        }
                        z6 = zK4 | z5;
                        objF3 = composerImpl.f();
                        if (z6) {
                            h0 h0Var2 = new h0(motoBudsPreferencesManager, ambientSoundService, str, mutableIntState, mutableState2, 0);
                            composerImpl.C(h0Var2);
                            objF3 = h0Var2;
                        } else {
                            h0 h0Var3 = new h0(motoBudsPreferencesManager, ambientSoundService, str, mutableIntState, mutableState2, 0);
                            composerImpl.C(h0Var3);
                            objF3 = h0Var3;
                        }
                        composerImpl.T(false);
                        c(j, function7, (Function1) objF3, composerImpl, ((i7 >> 9) & 14) | 48);
                        composerImpl = composerImpl;
                        composerImpl.T(false);
                    } else {
                        composerImpl.e(-449007261);
                        composerImpl.T(false);
                    }
                } else {
                    mutableIntState = mutableIntState2;
                    z = true;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                if (activity != null) {
                    if (Utils.y(activity)) {
                    }
                    if (z7) {
                        f = 20.0f;
                    } else {
                        f = 20.0f;
                    }
                    Modifier modifierC3 = ScrollKt.c(SizeKt.c, scrollStateB);
                    long jA3 = ColorResources_androidKt.a(R.color.dynamic_surface, composerImplO);
                    RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$3 = RectangleShapeKt.a;
                    Modifier modifierG3 = PaddingKt.g(BackgroundKt.a(modifierC3, jA3, rectangleShapeKt$RectangleShape$3), f, 16.0f);
                    composerImplO.e(-483455358);
                    Arrangement$Top$1 arrangement$Top$3 = Arrangement.c;
                    MeasurePolicy measurePolicyA5 = ColumnKt.a(arrangement$Top$3, Alignment.Companion.l, composerImplO);
                    composerImplO.e(-1323940314);
                    i2 = composerImplO.P;
                    PersistentCompositionLocalMap persistentCompositionLocalMapO5 = composerImplO.O();
                    ComposeUiNode.b.getClass();
                    function0 = ComposeUiNode.Companion.b;
                    ComposableLambdaImpl composableLambdaImplC5 = LayoutKt.c(modifierG3);
                    composerImplO.q();
                    Set set6 = set2;
                    if (composerImplO.O) {
                        composerImplO.t(function0);
                    } else {
                        composerImplO.A();
                    }
                    Function2 function8 = ComposeUiNode.Companion.g;
                    Updater.a(composerImplO, measurePolicyA5, function8);
                    Function2 function9 = ComposeUiNode.Companion.f;
                    Updater.a(composerImplO, persistentCompositionLocalMapO5, function9);
                    function2 = ComposeUiNode.Companion.j;
                    if (composerImplO.O) {
                        l.v(i2, composerImplO, i2, function2);
                    } else {
                        l.v(i2, composerImplO, i2, function2);
                    }
                    l.y(composerImplO, composableLambdaImplC5, composerImplO, 0, 2058660585);
                    FillElement fillElement3 = SizeKt.a;
                    composerImplO.e(-483455358);
                    MeasurePolicy measurePolicyA6 = ColumnKt.a(arrangement$Top$3, Alignment.Companion.k, composerImplO);
                    composerImplO.e(-1323940314);
                    i3 = composerImplO.P;
                    PersistentCompositionLocalMap persistentCompositionLocalMapO6 = composerImplO.O();
                    ComposableLambdaImpl composableLambdaImplC6 = LayoutKt.c(fillElement3);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function0);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicyA6, function8);
                    Updater.a(composerImplO, persistentCompositionLocalMapO6, function9);
                    if (composerImplO.O) {
                        l.v(i3, composerImplO, i3, function2);
                    } else {
                        l.v(i3, composerImplO, i3, function2);
                    }
                    l.y(composerImplO, composableLambdaImplC6, composerImplO, 0, 2058660585);
                    String strA4 = StringResources_androidKt.a(R.string.ambient_sound_desc, composerImplO);
                    TextStyle textStyleA3 = TextStyle.a(MaterialTheme.b(composerImplO).k, MaterialTheme.a(composerImplO).s, 0L, null, null, 0L, TextUnitKt.b(20), null, 16646142);
                    Modifier.Companion companion3 = Modifier.Companion.f;
                    TextKt.b(strA4, PaddingKt.j(companion3, 0.0f, 0.0f, 0.0f, 16.0f, 7), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleA3, composerImplO, 48, 0, 65532);
                    l.z(composerImplO, false, true, false, false);
                    final long j6 = jLongValue;
                    BoxWithConstraintsKt.a(BackgroundKt.a(ClipKt.a(SizeKt.c(PaddingKt.j(fillElement3, 0.0f, 0.0f, 0.0f, 24.0f, 7), 108.0f), RoundedCornerShapeKt.b(59.0f)), ColorResources_androidKt.a(R.color.dynamic_border, composerImplO), rectangleShapeKt$RectangleShape$3), null, ComposableLambdaKt.b(composerImplO, -106741613, new w(enumEntries, set6, j, ambientSoundService, motoBudsPreferencesManager, mutableState)), composerImplO, 3072);
                    i4 = iIntValue;
                    final MutableIntState mutableIntState5 = mutableIntState;
                    b(ComposableLambdaKt.b(composerImplO, 1233341936, new Function3() { // from class: com.motorola.motobuds.ui.fragment.a
                        /* JADX WARN: Code duplicated, block: B:192:0x08f5  */
                        /* JADX WARN: Code duplicated, block: B:194:0x08fe  */
                        /* JADX WARN: Code duplicated, block: B:195:0x0902  */
                        /* JADX WARN: Code duplicated, block: B:202:0x092a  */
                        /* JADX WARN: Code duplicated, block: B:205:0x0947  */
                        /* JADX WARN: Code duplicated, block: B:207:0x0959  */
                        /* JADX WARN: Code duplicated, block: B:260:0x09e8 A[SYNTHETIC] */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function3
                        public final Object g(Object obj2, Object obj3, Object obj4) throws XmlPullParserException, IOException {
                            Function0 function10;
                            Function2 function11;
                            boolean z10;
                            long j7;
                            long j8;
                            Function2 function12;
                            Function0 function13;
                            Function2 function14;
                            Function2 function15;
                            long j9;
                            boolean z11;
                            long jA4;
                            long j10;
                            Composer$Companion$Empty$1 composer$Companion$Empty$2;
                            MutableIntState mutableIntState6;
                            MeasurePolicy measurePolicyC;
                            int p;
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ;
                            Function0 function16;
                            ComposableLambdaImpl composableLambdaImplC7;
                            Function2 function17;
                            long j11;
                            Composer composer2 = (Composer) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            ((ColumnScope) obj2).getClass();
                            if ((iIntValue2 & 17) == 16 && composer2.r()) {
                                composer2.v();
                            } else {
                                FillElement fillElement4 = SizeKt.a;
                                composer2.e(-483455358);
                                Arrangement$Top$1 arrangement$Top$4 = Arrangement.c;
                                BiasAlignment.Horizontal horizontal = Alignment.Companion.k;
                                MeasurePolicy measurePolicyA7 = ColumnKt.a(arrangement$Top$4, horizontal, composer2);
                                composer2.e(-1323940314);
                                int p2 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer2.z();
                                ComposeUiNode.b.getClass();
                                Function0 function18 = ComposeUiNode.Companion.b;
                                ComposableLambdaImpl composableLambdaImplC8 = LayoutKt.c(fillElement4);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function18);
                                } else {
                                    composer2.A();
                                }
                                Function2 function19 = ComposeUiNode.Companion.g;
                                Updater.a(composer2, measurePolicyA7, function19);
                                Function2 function110 = ComposeUiNode.Companion.f;
                                Updater.a(composer2, persistentCompositionLocalMapZ2, function110);
                                Function2 function111 = ComposeUiNode.Companion.j;
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p2))) {
                                    e3.t(p2, composer2, p2, function111);
                                }
                                e3.w(composer2, composableLambdaImplC8, composer2, 0, 2058660585);
                                Modifier modifierI = PaddingKt.i(fillElement4, 0.0f, 8.0f, 4.0f, 8.0f);
                                composer2.e(693286680);
                                Arrangement$SpaceBetween$1 arrangement$SpaceBetween$1 = Arrangement.g;
                                BiasAlignment.Vertical vertical = Alignment.Companion.i;
                                MeasurePolicy measurePolicyA8 = RowKt.a(arrangement$SpaceBetween$1, vertical, composer2);
                                composer2.e(-1323940314);
                                int p3 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ3 = composer2.z();
                                ComposableLambdaImpl composableLambdaImplC9 = LayoutKt.c(modifierI);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function18);
                                } else {
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA8, function19);
                                Updater.a(composer2, persistentCompositionLocalMapZ3, function110);
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p3))) {
                                    e3.t(p3, composer2, p3, function111);
                                }
                                e3.w(composer2, composableLambdaImplC9, composer2, 0, 2058660585);
                                String strA5 = StringResources_androidKt.a(R.string.ambient_sound_volume, composer2);
                                long jB = TextUnitKt.b(14);
                                long jB2 = TextUnitKt.b(20);
                                FontWeight fontWeight = FontWeight.m;
                                TextStyle textStyle = new TextStyle(MaterialTheme.a(composer2).s, jB, fontWeight, null, TextUnitKt.a(0.1d), 0, jB2, 16646008);
                                RowScopeInstance rowScopeInstance = RowScopeInstance.a;
                                Modifier.Companion companion4 = Modifier.Companion.f;
                                TextKt.b(strA5, rowScopeInstance.a(companion4, 1.0f), 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, textStyle, composer2, 0, 3120, 55292);
                                Set set7 = Utils.a;
                                State state = mutableStateA3;
                                TextKt.b(Utils.f(Integer.valueOf((int) (((Number) state.getF()).floatValue() * 100.0f))), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composer2).s, TextUnitKt.b(14), FontWeight.j, null, TextUnitKt.a(0.25d), 2, TextUnitKt.b(20), 16613240), composer2, 0, 0, 65534);
                                e3.v(composer2);
                                Modifier modifierJ = PaddingKt.j(fillElement4, 4.0f, 0.0f, 4.0f, 12.0f, 2);
                                composer2.e(693286680);
                                Arrangement$Start$1 arrangement$Start$1 = Arrangement.a;
                                MeasurePolicy measurePolicyA9 = RowKt.a(arrangement$Start$1, vertical, composer2);
                                composer2.e(-1323940314);
                                int p4 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ4 = composer2.z();
                                ComposableLambdaImpl composableLambdaImplC10 = LayoutKt.c(modifierJ);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    function10 = function18;
                                    composer2.t(function10);
                                } else {
                                    function10 = function18;
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA9, function19);
                                Updater.a(composer2, persistentCompositionLocalMapZ4, function110);
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p4))) {
                                    function11 = function111;
                                    e3.t(p4, composer2, p4, function11);
                                } else {
                                    function11 = function111;
                                }
                                e3.w(composer2, composableLambdaImplC10, composer2, 0, 2058660585);
                                Painter painterA3 = PainterResources_androidKt.a(R.drawable.ic_volume_no_bars, composer2);
                                String strA6 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_mute, composer2);
                                Modifier modifierK = SizeKt.k(companion4, 20.0f);
                                composer2.e(5004770);
                                final AmbientSoundService ambientSoundService2 = ambientSoundService;
                                boolean zK5 = composer2.k(ambientSoundService2);
                                Object objF16 = composer2.f();
                                Composer$Companion$Empty$1 composer$Companion$Empty$3 = Composer.Companion.a;
                                if (zK5 || objF16 == composer$Companion$Empty$3) {
                                    z10 = false;
                                    final int objArr = null == true ? 1 : 0;
                                    objF16 = new Function0() { // from class: j0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i9 = objArr;
                                            Unit unit = Unit.a;
                                            AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                            switch (i9) {
                                                case 0:
                                                    if (ambientSoundService3 != null) {
                                                        ambientSoundService3.h(0.0f);
                                                    }
                                                    break;
                                                default:
                                                    if (ambientSoundService3 != null) {
                                                        ambientSoundService3.h(1.0f);
                                                    }
                                                    break;
                                            }
                                            return unit;
                                        }
                                    };
                                    composer2.C(objF16);
                                } else {
                                    z10 = false;
                                }
                                composer2.G();
                                Function2 function112 = function11;
                                IconKt.a(painterA3, strA6, ClickableKt.c(7, modifierK, (Function0) objF16, z10), ColorResources_androidKt.a(R.color.ambient_icon_color, composer2), composer2, 0);
                                SpacerKt.a(composer2, SizeKt.n(companion4, 12.0f));
                                float fFloatValue = ((Number) state.getF()).floatValue();
                                composer2.e(5004770);
                                boolean zK6 = composer2.k(ambientSoundService2);
                                Object objF17 = composer2.f();
                                if (zK6 || objF17 == composer$Companion$Empty$3) {
                                    objF17 = new defpackage.c(2, ambientSoundService2);
                                    composer2.C(objF17);
                                }
                                Function1 function113 = (Function1) objF17;
                                composer2.G();
                                Modifier modifierA3 = rowScopeInstance.a(companion4, 1.0f);
                                long j12 = MaterialTheme.a(composer2).H;
                                composer2.e(885588574);
                                long j13 = Color.g;
                                SliderColors sliderColorsF = SliderDefaults.f(MaterialTheme.a(composer2));
                                long j14 = j;
                                if (j14 != j13) {
                                    j7 = j14;
                                    j8 = j7;
                                } else {
                                    j7 = j14;
                                    j8 = sliderColorsF.a;
                                }
                                long j15 = j14 != j13 ? j7 : sliderColorsF.b;
                                long j16 = j13 != j13 ? j13 : sliderColorsF.c;
                                if (j12 == j13) {
                                    j12 = sliderColorsF.d;
                                }
                                SliderColors sliderColors = new SliderColors(j8, j15, j16, j12, r1 != 0 ? j13 : sliderColorsF.e, r1 != 0 ? j13 : sliderColorsF.f, r1 != 0 ? j13 : sliderColorsF.g, r1 != 0 ? j13 : sliderColorsF.h, r1 != 0 ? j13 : sliderColorsF.i, j13 != j13 ? j13 : sliderColorsF.j);
                                composer2.G();
                                Function0 function114 = function10;
                                long j17 = j7;
                                SliderKt.c(fFloatValue, function113, modifierA3, false, null, sliderColors, null, composer2, 0);
                                SpacerKt.a(composer2, SizeKt.n(companion4, 12.0f));
                                Painter painterA4 = PainterResources_androidKt.a(R.drawable.ic_volume_bars, composer2);
                                String strA7 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_max, composer2);
                                Modifier modifierK2 = SizeKt.k(companion4, 20.0f);
                                composer2.e(5004770);
                                boolean zK7 = composer2.k(ambientSoundService2);
                                Object objF18 = composer2.f();
                                final int i8 = 1;
                                if (zK7 || objF18 == composer$Companion$Empty$3) {
                                    objF18 = new Function0() { // from class: j0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i9 = i8;
                                            Unit unit = Unit.a;
                                            AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                            switch (i9) {
                                                case 0:
                                                    if (ambientSoundService3 != null) {
                                                        ambientSoundService3.h(0.0f);
                                                    }
                                                    break;
                                                default:
                                                    if (ambientSoundService3 != null) {
                                                        ambientSoundService3.h(1.0f);
                                                    }
                                                    break;
                                            }
                                            return unit;
                                        }
                                    };
                                    composer2.C(objF18);
                                }
                                composer2.G();
                                IconKt.a(painterA4, strA7, ClickableKt.c(7, modifierK2, (Function0) objF18, false), ColorResources_androidKt.a(R.color.ambient_icon_color, composer2), composer2, 0);
                                composer2.G();
                                composer2.H();
                                composer2.G();
                                composer2.G();
                                composer2.G();
                                composer2.H();
                                composer2.G();
                                composer2.G();
                                DividerKt.a(PaddingKt.g(fillElement4, 12.0f, 12.0f), 1.0f, MaterialTheme.a(composer2).H, composer2, 48, 0);
                                composer2.e(-483455358);
                                MeasurePolicy measurePolicyA10 = ColumnKt.a(arrangement$Top$4, horizontal, composer2);
                                composer2.e(-1323940314);
                                int p5 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ5 = composer2.z();
                                ComposableLambdaImpl composableLambdaImplC11 = LayoutKt.c(fillElement4);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function114);
                                } else {
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA10, function19);
                                Updater.a(composer2, persistentCompositionLocalMapZ5, function110);
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p5))) {
                                    function12 = function112;
                                    e3.t(p5, composer2, p5, function12);
                                } else {
                                    function12 = function112;
                                }
                                e3.w(composer2, composableLambdaImplC11, composer2, 0, 2058660585);
                                Modifier modifierI2 = PaddingKt.i(fillElement4, 0.0f, 8.0f, 0.0f, 8.0f);
                                composer2.e(693286680);
                                MeasurePolicy measurePolicyA11 = RowKt.a(arrangement$Start$1, vertical, composer2);
                                composer2.e(-1323940314);
                                int p6 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ6 = composer2.z();
                                ComposableLambdaImpl composableLambdaImplC12 = LayoutKt.c(modifierI2);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function114);
                                } else {
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA11, function19);
                                Updater.a(composer2, persistentCompositionLocalMapZ6, function110);
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p6))) {
                                    e3.t(p6, composer2, p6, function12);
                                }
                                e3.w(composer2, composableLambdaImplC12, composer2, 0, 2058660585);
                                Function2 function115 = function12;
                                AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                Composer$Companion$Empty$1 composer$Companion$Empty$4 = composer$Companion$Empty$3;
                                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                                TextKt.b(StringResources_androidKt.a(R.string.ambient_sound_timer, composer2), rowScopeInstance.a(companion4, 1.0f), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composer2).s, TextUnitKt.b(14), fontWeight, null, TextUnitKt.a(0.1d), 0, TextUnitKt.b(20), 16646008), composer2, 0, 0, 65532);
                                composer2.G();
                                composer2.H();
                                composer2.G();
                                composer2.G();
                                Modifier modifierH = PaddingKt.h(fillElement4, 0.0f, 12.0f, 1);
                                composer2.e(693286680);
                                MeasurePolicy measurePolicyA12 = RowKt.a(Arrangement.e, vertical, composer2);
                                composer2.e(-1323940314);
                                int p7 = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ7 = composer2.z();
                                ComposableLambdaImpl composableLambdaImplC13 = LayoutKt.c(modifierH);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    function13 = function114;
                                    composer2.t(function13);
                                } else {
                                    function13 = function114;
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA12, function19);
                                Updater.a(composer2, persistentCompositionLocalMapZ7, function110);
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p7))) {
                                    function14 = function115;
                                    e3.t(p7, composer2, p7, function14);
                                } else {
                                    function14 = function115;
                                }
                                e3.w(composer2, composableLambdaImplC13, composer2, 0, 2058660585);
                                IconKt.a(PainterResources_androidKt.a(R.drawable.ic_timer, composer2), StringResources_androidKt.a(R.string.ambient_sound_accessibility_timer, composer2), SizeKt.k(companion4, 24.0f), MaterialTheme.a(composer2).q, composer2, 384);
                                SpacerKt.a(composer2, SizeKt.n(companion4, 12.0f));
                                Function0 function20 = function13;
                                Function2 function21 = function14;
                                Modifier.Companion companion5 = companion4;
                                TextKt.b(Utils.d(j6), null, 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer2).g, MaterialTheme.a(composer2).q, 0L, fontWeight, null, 0L, 0L, null, 16777210), composer2, 0, 0, 65022);
                                Composer composer3 = composer2;
                                composer3.G();
                                composer3.H();
                                composer3.G();
                                composer3.G();
                                Modifier modifierA4 = ClipKt.a(SizeKt.c(fillElement4, 58.0f), RoundedCornerShapeKt.b(16.0f));
                                long jA5 = ColorResources_androidKt.a(R.color.bg_ambient_timer_container, composer3);
                                RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$4 = RectangleShapeKt.a;
                                Modifier modifierA5 = BackgroundKt.a(modifierA4, jA5, rectangleShapeKt$RectangleShape$4);
                                float f2 = 10.0f;
                                Modifier modifierF = PaddingKt.f(modifierA5, 10.0f);
                                int i9 = 733328855;
                                composer3.e(733328855);
                                MeasurePolicy measurePolicyC2 = BoxKt.c(Alignment.Companion.a, false, composer3);
                                composer3.e(-1323940314);
                                int p8 = composer3.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ8 = composer3.z();
                                ComposableLambdaImpl composableLambdaImplC14 = LayoutKt.c(modifierF);
                                if (composer3.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer3.q();
                                if (composer3.getO()) {
                                    composer3.t(function20);
                                } else {
                                    composer3.A();
                                }
                                Updater.a(composer3, measurePolicyC2, function19);
                                Updater.a(composer3, persistentCompositionLocalMapZ8, function110);
                                if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p8))) {
                                    function15 = function21;
                                    e3.t(p8, composer3, p8, function15);
                                } else {
                                    function15 = function21;
                                }
                                Integer num = 0;
                                e3.w(composer3, composableLambdaImplC14, composer3, null, 2058660585);
                                Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(10.0f);
                                composer3.e(693286680);
                                MeasurePolicy measurePolicyA13 = RowKt.a(spacedAlignedG, vertical, composer3);
                                composer3.e(-1323940314);
                                int p9 = composer3.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ9 = composer3.z();
                                ComposableLambdaImpl composableLambdaImplC15 = LayoutKt.c(fillElement4);
                                if (composer3.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer3.q();
                                if (composer3.getO()) {
                                    composer3.t(function20);
                                } else {
                                    composer3.A();
                                }
                                Updater.a(composer3, measurePolicyA13, function19);
                                Updater.a(composer3, persistentCompositionLocalMapZ9, function110);
                                if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p9))) {
                                    e3.t(p9, composer3, p9, function15);
                                }
                                composableLambdaImplC15.g(new SkippableUpdater(composer3), composer3, null);
                                composer3.e(2058660585);
                                List listH = CollectionsKt.H(new TimerPreset(0, R.string.ambient_sound_preset_off), new TimerPreset(15, R.string.ambient_sound_preset_15), new TimerPreset(30, R.string.ambient_sound_preset_30), new TimerPreset(45, R.string.ambient_sound_preset_45), new TimerPreset(60, R.string.ambient_sound_preset_60), new TimerPreset(90, R.string.ambient_sound_preset_90));
                                a aVar = this;
                                MutableIntState mutableIntState7 = mutableIntState5;
                                boolean z12 = mutableIntState7.f() > 0 && !AmbientSoundConstants.a.contains(Integer.valueOf(mutableIntState7.f()));
                                composer3.e(-1827296549);
                                Iterator it = listH.iterator();
                                while (it.hasNext()) {
                                    final TimerPreset timerPreset = (TimerPreset) it.next();
                                    RowScopeInstance rowScopeInstance3 = rowScopeInstance2;
                                    Modifier.Companion companion6 = companion5;
                                    float f3 = f2;
                                    boolean z13 = !z12 && timerPreset.a == mutableIntState7.f();
                                    Modifier modifierA6 = ClipKt.a(SizeKt.c(PaddingKt.h(rowScopeInstance3.a(companion6, timerPreset.a == 0 ? 1.5f : 1.0f), 2.0f, 0.0f, 2), 38.0f), RoundedCornerShapeKt.b(f3));
                                    if (z13) {
                                        j10 = j17;
                                    } else {
                                        int i10 = Color.h;
                                        j10 = Color.f;
                                    }
                                    Modifier modifierA7 = BackgroundKt.a(modifierA6, j10, rectangleShapeKt$RectangleShape$4);
                                    composer3.e(-1224400529);
                                    boolean zI9 = composer3.I(timerPreset);
                                    final MotoBudsPreferencesManager motoBudsPreferencesManager2 = motoBudsPreferencesManager;
                                    final AmbientSoundService ambientSoundService4 = ambientSoundService3;
                                    boolean zK8 = zI9 | composer3.k(motoBudsPreferencesManager2) | composer3.k(ambientSoundService4);
                                    final String str2 = str;
                                    boolean zI10 = zK8 | composer3.I(str2);
                                    Object objF19 = composer3.f();
                                    if (zI10) {
                                        composer$Companion$Empty$2 = composer$Companion$Empty$4;
                                    } else {
                                        composer$Companion$Empty$2 = composer$Companion$Empty$4;
                                        if (objF19 != composer$Companion$Empty$2) {
                                            mutableIntState6 = mutableIntState7;
                                            ambientSoundService3 = ambientSoundService4;
                                        }
                                        composer3.G();
                                        Modifier modifierC4 = ClickableKt.c(7, modifierA7, (Function0) objF19, false);
                                        composer3.e(i9);
                                        measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer3);
                                        composer3.e(-1323940314);
                                        p = composer3.getP();
                                        persistentCompositionLocalMapZ = composer3.z();
                                        ComposeUiNode.b.getClass();
                                        function16 = ComposeUiNode.Companion.b;
                                        composableLambdaImplC7 = LayoutKt.c(modifierC4);
                                        if (composer3.s() != null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer3.q();
                                        if (composer3.getO()) {
                                            composer3.t(function16);
                                        } else {
                                            composer3.A();
                                        }
                                        Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        function17 = ComposeUiNode.Companion.j;
                                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                            e3.t(p, composer3, p, function17);
                                        }
                                        e3.w(composer3, composableLambdaImplC7, composer3, num, 2058660585);
                                        String strA8 = StringResources_androidKt.a(timerPreset.b, composer3);
                                        TextStyle textStyle4 = MaterialTheme.b(composer3).o;
                                        FontWeight fontWeight4 = FontWeight.m;
                                        long jB5 = TextUnitKt.b(12);
                                        if (z13) {
                                            composer3.e(-1334305116);
                                            j11 = MaterialTheme.a(composer3).n;
                                        } else {
                                            composer3.e(-1334303766);
                                            j11 = MaterialTheme.a(composer3).s;
                                        }
                                        composer3.G();
                                        Composer composer6 = composer3;
                                        TextKt.b(strA8, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, TextStyle.a(textStyle4, j11, jB5, fontWeight4, null, 0L, 0L, null, 16777208), composer6, 0, 3504, 51198);
                                        composer3 = composer6;
                                        e3.v(composer3);
                                        rowScopeInstance2 = rowScopeInstance3;
                                        companion5 = companion6;
                                        mutableIntState7 = mutableIntState6;
                                        rectangleShapeKt$RectangleShape$4 = rectangleShapeKt$RectangleShape$4;
                                        f2 = f3;
                                        it = it;
                                        num = num;
                                        composer$Companion$Empty$4 = composer$Companion$Empty$2;
                                        i9 = 733328855;
                                        aVar = this;
                                    }
                                    final MutableIntState mutableIntState8 = mutableIntState7;
                                    objF19 = new Function0() { // from class: com.motorola.motobuds.ui.fragment.c
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i11 = timerPreset.a;
                                            mutableIntState8.m(i11);
                                            motoBudsPreferencesManager2.t(i11);
                                            AmbientSoundService ambientSoundService5 = ambientSoundService4;
                                            if (ambientSoundService5 != null) {
                                                ambientSoundService5.B.setValue(Integer.valueOf(i11));
                                                ambientSoundService5.D.setValue(Long.valueOf(((long) i11) * 60));
                                                ambientSoundService5.F.setValue(Boolean.valueOf(!AmbientSoundConstants.a.contains(Integer.valueOf(i11))));
                                                ambientSoundService5.c().t(i11);
                                                if (((Boolean) ambientSoundService5.v.getValue()).booleanValue()) {
                                                    ambientSoundService5.k();
                                                } else {
                                                    ambientSoundService5.i(str2);
                                                }
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    ambientSoundService3 = ambientSoundService4;
                                    mutableIntState6 = mutableIntState8;
                                    composer3.C(objF19);
                                    composer3.G();
                                    Modifier modifierC5 = ClickableKt.c(7, modifierA7, (Function0) objF19, false);
                                    composer3.e(i9);
                                    measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer3);
                                    composer3.e(-1323940314);
                                    p = composer3.getP();
                                    persistentCompositionLocalMapZ = composer3.z();
                                    ComposeUiNode.b.getClass();
                                    function16 = ComposeUiNode.Companion.b;
                                    composableLambdaImplC7 = LayoutKt.c(modifierC5);
                                    if (composer3.s() != null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        composer3.t(function16);
                                    } else {
                                        composer3.A();
                                    }
                                    Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                    Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                    function17 = ComposeUiNode.Companion.j;
                                    if (composer3.getO()) {
                                        e3.t(p, composer3, p, function17);
                                    } else {
                                        e3.t(p, composer3, p, function17);
                                    }
                                    e3.w(composer3, composableLambdaImplC7, composer3, num, 2058660585);
                                    String strA9 = StringResources_androidKt.a(timerPreset.b, composer3);
                                    TextStyle textStyle5 = MaterialTheme.b(composer3).o;
                                    FontWeight fontWeight5 = FontWeight.m;
                                    long jB6 = TextUnitKt.b(12);
                                    if (z13) {
                                        composer3.e(-1334305116);
                                        j11 = MaterialTheme.a(composer3).n;
                                    } else {
                                        composer3.e(-1334303766);
                                        j11 = MaterialTheme.a(composer3).s;
                                    }
                                    composer3.G();
                                    Composer composer7 = composer3;
                                    TextKt.b(strA9, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, TextStyle.a(textStyle5, j11, jB6, fontWeight5, null, 0L, 0L, null, 16777208), composer7, 0, 3504, 51198);
                                    composer3 = composer7;
                                    e3.v(composer3);
                                    rowScopeInstance2 = rowScopeInstance3;
                                    companion5 = companion6;
                                    mutableIntState7 = mutableIntState6;
                                    rectangleShapeKt$RectangleShape$4 = rectangleShapeKt$RectangleShape$4;
                                    f2 = f3;
                                    it = it;
                                    num = num;
                                    composer$Companion$Empty$4 = composer$Companion$Empty$2;
                                    i9 = 733328855;
                                    aVar = this;
                                }
                                RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$5 = rectangleShapeKt$RectangleShape$4;
                                Integer num2 = num;
                                Composer$Companion$Empty$1 composer$Companion$Empty$5 = composer$Companion$Empty$4;
                                Modifier.Companion companion7 = companion5;
                                composer3.G();
                                Modifier modifierA8 = ClipKt.a(SizeKt.c(rowScopeInstance2.a(companion7, 1.0f), 38.0f), RoundedCornerShapeKt.b(f2));
                                if (z12) {
                                    j9 = j17;
                                } else {
                                    int i11 = Color.h;
                                    j9 = Color.f;
                                }
                                Modifier modifierA9 = BackgroundKt.a(modifierA8, j9, rectangleShapeKt$RectangleShape$5);
                                composer3.e(5004770);
                                Object objF20 = composer3.f();
                                if (objF20 == composer$Companion$Empty$5) {
                                    z11 = false;
                                    objF20 = new x(mutableState2, 0);
                                    composer3.C(objF20);
                                } else {
                                    z11 = false;
                                }
                                composer3.G();
                                Modifier modifierC6 = ClickableKt.c(7, modifierA9, (Function0) objF20, z11);
                                composer3.e(733328855);
                                MeasurePolicy measurePolicyC3 = BoxKt.c(Alignment.Companion.e, z11, composer3);
                                composer3.e(-1323940314);
                                int p10 = composer3.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ10 = composer3.z();
                                ComposeUiNode.b.getClass();
                                Function0 function22 = ComposeUiNode.Companion.b;
                                ComposableLambdaImpl composableLambdaImplC16 = LayoutKt.c(modifierC6);
                                if (composer3.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer3.q();
                                if (composer3.getO()) {
                                    composer3.t(function22);
                                } else {
                                    composer3.A();
                                }
                                Updater.a(composer3, measurePolicyC3, ComposeUiNode.Companion.g);
                                Updater.a(composer3, persistentCompositionLocalMapZ10, ComposeUiNode.Companion.f);
                                Function2 function23 = ComposeUiNode.Companion.j;
                                if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p10))) {
                                    e3.t(p10, composer3, p10, function23);
                                }
                                e3.w(composer3, composableLambdaImplC16, composer3, num2, 2058660585);
                                Painter painterA5 = PainterResources_androidKt.a(R.drawable.arrow, composer3);
                                String strA10 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_more_timers, composer3);
                                Modifier modifierK3 = SizeKt.k(PaddingKt.j(companion7, 0.0f, 0.0f, 5.0f, 0.0f, 11), 16.0f);
                                if (z12) {
                                    composer3.e(-1260645609);
                                    jA4 = MaterialTheme.a(composer3).n;
                                } else {
                                    composer3.e(-1260644288);
                                    jA4 = ColorResources_androidKt.a(R.color.dynamic_outline_variant, composer3);
                                }
                                composer3.G();
                                IconKt.a(painterA5, strA10, modifierK3, jA4, composer3, 384);
                                composer3.G();
                                composer3.H();
                                composer3.G();
                                composer3.G();
                                composer3.G();
                                composer3.H();
                                composer3.G();
                                composer3.G();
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
                    }), composerImplO, 6);
                    SpacerKt.a(composerImplO, SizeKt.c(companion3, 10.0f));
                    if (zBooleanValue) {
                        i5 = R.drawable.ic_pause;
                    } else {
                        i5 = R.drawable.ic_play;
                    }
                    Painter painterA3 = PainterResources_androidKt.a(i5, composerImplO);
                    if (zBooleanValue) {
                        composerImplO.e(-1537677688);
                        strA = StringResources_androidKt.a(R.string.ambient_sound_accessibility_pause, composerImplO);
                        z2 = false;
                    } else {
                        z2 = false;
                        composerImplO.e(-1537675481);
                        strA = StringResources_androidKt.a(R.string.ambient_sound_accessibility_play, composerImplO);
                    }
                    composerImplO.T(z2);
                    long j7 = Color.g;
                    Modifier modifierA3 = ClipKt.a(companion3, RoundedCornerShapeKt.b(32.0f));
                    composerImplO.e(-1224400529);
                    boolean zK5 = composerImplO.k(ambientSoundService) | composerImplO.h(i4);
                    i6 = i7 & 896;
                    if (i6 == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zK5 | z3;
                    objF = composerImplO.f();
                    if (z4) {
                        objF = new Function0() { // from class: g0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                AmbientSoundService ambientSoundService2 = ambientSoundService;
                                if (ambientSoundService2 != null) {
                                    Set set7 = (Set) mutableState.getF();
                                    set7.getClass();
                                    if (((Boolean) ambientSoundService2.v.getValue()).booleanValue()) {
                                        ambientSoundService2.f();
                                    } else {
                                        ambientSoundService2.x.setValue(set7);
                                        MutableStateFlow mutableStateFlow = ambientSoundService2.B;
                                        int i8 = i4;
                                        mutableStateFlow.setValue(Integer.valueOf(i8));
                                        ambientSoundService2.D.setValue(Long.valueOf(((long) i8) * 60));
                                        ambientSoundService2.i(str);
                                    }
                                }
                                return Unit.a;
                            }
                        };
                        composerImplO.C(objF);
                    } else {
                        objF = new Function0() { // from class: g0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                AmbientSoundService ambientSoundService2 = ambientSoundService;
                                if (ambientSoundService2 != null) {
                                    Set set7 = (Set) mutableState.getF();
                                    set7.getClass();
                                    if (((Boolean) ambientSoundService2.v.getValue()).booleanValue()) {
                                        ambientSoundService2.f();
                                    } else {
                                        ambientSoundService2.x.setValue(set7);
                                        MutableStateFlow mutableStateFlow = ambientSoundService2.B;
                                        int i8 = i4;
                                        mutableStateFlow.setValue(Integer.valueOf(i8));
                                        ambientSoundService2.D.setValue(Long.valueOf(((long) i8) * 60));
                                        ambientSoundService2.i(str);
                                    }
                                }
                                return Unit.a;
                            }
                        };
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    composerImpl = composerImplO;
                    IconKt.a(painterA3, strA, ClickableKt.c(7, modifierA3, (Function0) objF, false), j7, composerImpl, 3072);
                    SpacerKt.a(composerImpl, SizeKt.c(companion3, 48.0f));
                    composerImpl.T(false);
                    composerImpl.T(true);
                    composerImpl.T(false);
                    composerImpl.T(false);
                    if (((Boolean) mutableState2.getF()).booleanValue()) {
                        composerImpl.e(-449507942);
                        composerImpl.e(5004770);
                        objF2 = composerImpl.f();
                        if (objF2 == composer$Companion$Empty$1) {
                            z5 = true;
                            objF2 = new x(mutableState2, 1);
                            composerImpl.C(objF2);
                        } else {
                            z5 = true;
                        }
                        Function0 function10 = (Function0) objF2;
                        composerImpl.T(false);
                        composerImpl.e(-1224400529);
                        boolean zK6 = composerImpl.k(motoBudsPreferencesManager) | composerImpl.k(ambientSoundService);
                        if (i6 != 256) {
                            z5 = false;
                        }
                        z6 = zK6 | z5;
                        objF3 = composerImpl.f();
                        if (z6) {
                            h0 h0Var4 = new h0(motoBudsPreferencesManager, ambientSoundService, str, mutableIntState, mutableState2, 0);
                            composerImpl.C(h0Var4);
                            objF3 = h0Var4;
                        } else {
                            h0 h0Var5 = new h0(motoBudsPreferencesManager, ambientSoundService, str, mutableIntState, mutableState2, 0);
                            composerImpl.C(h0Var5);
                            objF3 = h0Var5;
                        }
                        composerImpl.T(false);
                        c(j, function10, (Function1) objF3, composerImpl, ((i7 >> 9) & 14) | 48);
                        composerImpl = composerImpl;
                        composerImpl.T(false);
                    } else {
                        composerImpl.e(-449007261);
                        composerImpl.T(false);
                    }
                }
            } catch (Exception unused) {
            }
            int i8 = configuration.orientation;
            if (windowState == null) {
            }
            boolean zO2 = Utils.o(context);
            if (z7) {
                f = 20.0f;
            } else {
                f = 20.0f;
            }
            Modifier modifierC4 = ScrollKt.c(SizeKt.c, scrollStateB);
            long jA4 = ColorResources_androidKt.a(R.color.dynamic_surface, composerImplO);
            RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$4 = RectangleShapeKt.a;
            Modifier modifierG4 = PaddingKt.g(BackgroundKt.a(modifierC4, jA4, rectangleShapeKt$RectangleShape$4), f, 16.0f);
            composerImplO.e(-483455358);
            Arrangement$Top$1 arrangement$Top$4 = Arrangement.c;
            MeasurePolicy measurePolicyA7 = ColumnKt.a(arrangement$Top$4, Alignment.Companion.l, composerImplO);
            composerImplO.e(-1323940314);
            i2 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO7 = composerImplO.O();
            ComposeUiNode.b.getClass();
            function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC7 = LayoutKt.c(modifierG4);
            composerImplO.q();
            Set set7 = set2;
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Function2 function11 = ComposeUiNode.Companion.g;
            Updater.a(composerImplO, measurePolicyA7, function11);
            Function2 function12 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO7, function12);
            function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O) {
                l.v(i2, composerImplO, i2, function2);
            } else {
                l.v(i2, composerImplO, i2, function2);
            }
            l.y(composerImplO, composableLambdaImplC7, composerImplO, 0, 2058660585);
            FillElement fillElement4 = SizeKt.a;
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA8 = ColumnKt.a(arrangement$Top$4, Alignment.Companion.k, composerImplO);
            composerImplO.e(-1323940314);
            i3 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO8 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC8 = LayoutKt.c(fillElement4);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA8, function11);
            Updater.a(composerImplO, persistentCompositionLocalMapO8, function12);
            if (composerImplO.O) {
                l.v(i3, composerImplO, i3, function2);
            } else {
                l.v(i3, composerImplO, i3, function2);
            }
            l.y(composerImplO, composableLambdaImplC8, composerImplO, 0, 2058660585);
            String strA5 = StringResources_androidKt.a(R.string.ambient_sound_desc, composerImplO);
            TextStyle textStyleA4 = TextStyle.a(MaterialTheme.b(composerImplO).k, MaterialTheme.a(composerImplO).s, 0L, null, null, 0L, TextUnitKt.b(20), null, 16646142);
            Modifier.Companion companion4 = Modifier.Companion.f;
            TextKt.b(strA5, PaddingKt.j(companion4, 0.0f, 0.0f, 0.0f, 16.0f, 7), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleA4, composerImplO, 48, 0, 65532);
            l.z(composerImplO, false, true, false, false);
            final long j8 = jLongValue;
            BoxWithConstraintsKt.a(BackgroundKt.a(ClipKt.a(SizeKt.c(PaddingKt.j(fillElement4, 0.0f, 0.0f, 0.0f, 24.0f, 7), 108.0f), RoundedCornerShapeKt.b(59.0f)), ColorResources_androidKt.a(R.color.dynamic_border, composerImplO), rectangleShapeKt$RectangleShape$4), null, ComposableLambdaKt.b(composerImplO, -106741613, new w(enumEntries, set7, j, ambientSoundService, motoBudsPreferencesManager, mutableState)), composerImplO, 3072);
            i4 = iIntValue;
            final MutableIntState mutableIntState6 = mutableIntState;
            b(ComposableLambdaKt.b(composerImplO, 1233341936, new Function3() { // from class: com.motorola.motobuds.ui.fragment.a
                /* JADX WARN: Code duplicated, block: B:192:0x08f5  */
                /* JADX WARN: Code duplicated, block: B:194:0x08fe  */
                /* JADX WARN: Code duplicated, block: B:195:0x0902  */
                /* JADX WARN: Code duplicated, block: B:202:0x092a  */
                /* JADX WARN: Code duplicated, block: B:205:0x0947  */
                /* JADX WARN: Code duplicated, block: B:207:0x0959  */
                /* JADX WARN: Code duplicated, block: B:260:0x09e8 A[SYNTHETIC] */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj2, Object obj3, Object obj4) throws XmlPullParserException, IOException {
                    Function0 function13;
                    Function2 function14;
                    boolean z10;
                    long j9;
                    long j10;
                    Function2 function15;
                    Function0 function16;
                    Function2 function17;
                    Function2 function18;
                    long j11;
                    boolean z11;
                    long jA5;
                    long j12;
                    Composer$Companion$Empty$1 composer$Companion$Empty$2;
                    MutableIntState mutableIntState7;
                    MeasurePolicy measurePolicyC;
                    int p;
                    PersistentCompositionLocalMap persistentCompositionLocalMapZ;
                    Function0 function19;
                    ComposableLambdaImpl composableLambdaImplC9;
                    Function2 function110;
                    long j13;
                    Composer composer2 = (Composer) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((ColumnScope) obj2).getClass();
                    if ((iIntValue2 & 17) == 16 && composer2.r()) {
                        composer2.v();
                    } else {
                        FillElement fillElement5 = SizeKt.a;
                        composer2.e(-483455358);
                        Arrangement$Top$1 arrangement$Top$5 = Arrangement.c;
                        BiasAlignment.Horizontal horizontal = Alignment.Companion.k;
                        MeasurePolicy measurePolicyA9 = ColumnKt.a(arrangement$Top$5, horizontal, composer2);
                        composer2.e(-1323940314);
                        int p2 = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function111 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC10 = LayoutKt.c(fillElement5);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function111);
                        } else {
                            composer2.A();
                        }
                        Function2 function112 = ComposeUiNode.Companion.g;
                        Updater.a(composer2, measurePolicyA9, function112);
                        Function2 function113 = ComposeUiNode.Companion.f;
                        Updater.a(composer2, persistentCompositionLocalMapZ2, function113);
                        Function2 function114 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p2))) {
                            e3.t(p2, composer2, p2, function114);
                        }
                        e3.w(composer2, composableLambdaImplC10, composer2, 0, 2058660585);
                        Modifier modifierI = PaddingKt.i(fillElement5, 0.0f, 8.0f, 4.0f, 8.0f);
                        composer2.e(693286680);
                        Arrangement$SpaceBetween$1 arrangement$SpaceBetween$1 = Arrangement.g;
                        BiasAlignment.Vertical vertical = Alignment.Companion.i;
                        MeasurePolicy measurePolicyA10 = RowKt.a(arrangement$SpaceBetween$1, vertical, composer2);
                        composer2.e(-1323940314);
                        int p3 = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ3 = composer2.z();
                        ComposableLambdaImpl composableLambdaImplC11 = LayoutKt.c(modifierI);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function111);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyA10, function112);
                        Updater.a(composer2, persistentCompositionLocalMapZ3, function113);
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p3))) {
                            e3.t(p3, composer2, p3, function114);
                        }
                        e3.w(composer2, composableLambdaImplC11, composer2, 0, 2058660585);
                        String strA6 = StringResources_androidKt.a(R.string.ambient_sound_volume, composer2);
                        long jB = TextUnitKt.b(14);
                        long jB2 = TextUnitKt.b(20);
                        FontWeight fontWeight = FontWeight.m;
                        TextStyle textStyle = new TextStyle(MaterialTheme.a(composer2).s, jB, fontWeight, null, TextUnitKt.a(0.1d), 0, jB2, 16646008);
                        RowScopeInstance rowScopeInstance = RowScopeInstance.a;
                        Modifier.Companion companion5 = Modifier.Companion.f;
                        TextKt.b(strA6, rowScopeInstance.a(companion5, 1.0f), 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, textStyle, composer2, 0, 3120, 55292);
                        Set set8 = Utils.a;
                        State state = mutableStateA3;
                        TextKt.b(Utils.f(Integer.valueOf((int) (((Number) state.getF()).floatValue() * 100.0f))), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composer2).s, TextUnitKt.b(14), FontWeight.j, null, TextUnitKt.a(0.25d), 2, TextUnitKt.b(20), 16613240), composer2, 0, 0, 65534);
                        e3.v(composer2);
                        Modifier modifierJ = PaddingKt.j(fillElement5, 4.0f, 0.0f, 4.0f, 12.0f, 2);
                        composer2.e(693286680);
                        Arrangement$Start$1 arrangement$Start$1 = Arrangement.a;
                        MeasurePolicy measurePolicyA11 = RowKt.a(arrangement$Start$1, vertical, composer2);
                        composer2.e(-1323940314);
                        int p4 = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ4 = composer2.z();
                        ComposableLambdaImpl composableLambdaImplC12 = LayoutKt.c(modifierJ);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            function13 = function111;
                            composer2.t(function13);
                        } else {
                            function13 = function111;
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyA11, function112);
                        Updater.a(composer2, persistentCompositionLocalMapZ4, function113);
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p4))) {
                            function14 = function114;
                            e3.t(p4, composer2, p4, function14);
                        } else {
                            function14 = function114;
                        }
                        e3.w(composer2, composableLambdaImplC12, composer2, 0, 2058660585);
                        Painter painterA4 = PainterResources_androidKt.a(R.drawable.ic_volume_no_bars, composer2);
                        String strA7 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_mute, composer2);
                        Modifier modifierK = SizeKt.k(companion5, 20.0f);
                        composer2.e(5004770);
                        final AmbientSoundService ambientSoundService2 = ambientSoundService;
                        boolean zK7 = composer2.k(ambientSoundService2);
                        Object objF16 = composer2.f();
                        Composer$Companion$Empty$1 composer$Companion$Empty$3 = Composer.Companion.a;
                        if (zK7 || objF16 == composer$Companion$Empty$3) {
                            z10 = false;
                            final int objArr = null == true ? 1 : 0;
                            objF16 = new Function0() { // from class: j0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i9 = objArr;
                                    Unit unit = Unit.a;
                                    AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                    switch (i9) {
                                        case 0:
                                            if (ambientSoundService3 != null) {
                                                ambientSoundService3.h(0.0f);
                                            }
                                            break;
                                        default:
                                            if (ambientSoundService3 != null) {
                                                ambientSoundService3.h(1.0f);
                                            }
                                            break;
                                    }
                                    return unit;
                                }
                            };
                            composer2.C(objF16);
                        } else {
                            z10 = false;
                        }
                        composer2.G();
                        Function2 function115 = function14;
                        IconKt.a(painterA4, strA7, ClickableKt.c(7, modifierK, (Function0) objF16, z10), ColorResources_androidKt.a(R.color.ambient_icon_color, composer2), composer2, 0);
                        SpacerKt.a(composer2, SizeKt.n(companion5, 12.0f));
                        float fFloatValue = ((Number) state.getF()).floatValue();
                        composer2.e(5004770);
                        boolean zK8 = composer2.k(ambientSoundService2);
                        Object objF17 = composer2.f();
                        if (zK8 || objF17 == composer$Companion$Empty$3) {
                            objF17 = new defpackage.c(2, ambientSoundService2);
                            composer2.C(objF17);
                        }
                        Function1 function116 = (Function1) objF17;
                        composer2.G();
                        Modifier modifierA4 = rowScopeInstance.a(companion5, 1.0f);
                        long j14 = MaterialTheme.a(composer2).H;
                        composer2.e(885588574);
                        long j15 = Color.g;
                        SliderColors sliderColorsF = SliderDefaults.f(MaterialTheme.a(composer2));
                        long j16 = j;
                        if (j16 != j15) {
                            j9 = j16;
                            j10 = j9;
                        } else {
                            j9 = j16;
                            j10 = sliderColorsF.a;
                        }
                        long j17 = j16 != j15 ? j9 : sliderColorsF.b;
                        long j18 = j15 != j15 ? j15 : sliderColorsF.c;
                        if (j14 == j15) {
                            j14 = sliderColorsF.d;
                        }
                        SliderColors sliderColors = new SliderColors(j10, j17, j18, j14, r1 != 0 ? j15 : sliderColorsF.e, r1 != 0 ? j15 : sliderColorsF.f, r1 != 0 ? j15 : sliderColorsF.g, r1 != 0 ? j15 : sliderColorsF.h, r1 != 0 ? j15 : sliderColorsF.i, j15 != j15 ? j15 : sliderColorsF.j);
                        composer2.G();
                        Function0 function117 = function13;
                        long j19 = j9;
                        SliderKt.c(fFloatValue, function116, modifierA4, false, null, sliderColors, null, composer2, 0);
                        SpacerKt.a(composer2, SizeKt.n(companion5, 12.0f));
                        Painter painterA5 = PainterResources_androidKt.a(R.drawable.ic_volume_bars, composer2);
                        String strA8 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_max, composer2);
                        Modifier modifierK2 = SizeKt.k(companion5, 20.0f);
                        composer2.e(5004770);
                        boolean zK9 = composer2.k(ambientSoundService2);
                        Object objF18 = composer2.f();
                        final int i9 = 1;
                        if (zK9 || objF18 == composer$Companion$Empty$3) {
                            objF18 = new Function0() { // from class: j0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i10 = i9;
                                    Unit unit = Unit.a;
                                    AmbientSoundService ambientSoundService3 = ambientSoundService2;
                                    switch (i10) {
                                        case 0:
                                            if (ambientSoundService3 != null) {
                                                ambientSoundService3.h(0.0f);
                                            }
                                            break;
                                        default:
                                            if (ambientSoundService3 != null) {
                                                ambientSoundService3.h(1.0f);
                                            }
                                            break;
                                    }
                                    return unit;
                                }
                            };
                            composer2.C(objF18);
                        }
                        composer2.G();
                        IconKt.a(painterA5, strA8, ClickableKt.c(7, modifierK2, (Function0) objF18, false), ColorResources_androidKt.a(R.color.ambient_icon_color, composer2), composer2, 0);
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                        DividerKt.a(PaddingKt.g(fillElement5, 12.0f, 12.0f), 1.0f, MaterialTheme.a(composer2).H, composer2, 48, 0);
                        composer2.e(-483455358);
                        MeasurePolicy measurePolicyA12 = ColumnKt.a(arrangement$Top$5, horizontal, composer2);
                        composer2.e(-1323940314);
                        int p5 = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ5 = composer2.z();
                        ComposableLambdaImpl composableLambdaImplC13 = LayoutKt.c(fillElement5);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function117);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyA12, function112);
                        Updater.a(composer2, persistentCompositionLocalMapZ5, function113);
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p5))) {
                            function15 = function115;
                            e3.t(p5, composer2, p5, function15);
                        } else {
                            function15 = function115;
                        }
                        e3.w(composer2, composableLambdaImplC13, composer2, 0, 2058660585);
                        Modifier modifierI2 = PaddingKt.i(fillElement5, 0.0f, 8.0f, 0.0f, 8.0f);
                        composer2.e(693286680);
                        MeasurePolicy measurePolicyA13 = RowKt.a(arrangement$Start$1, vertical, composer2);
                        composer2.e(-1323940314);
                        int p6 = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ6 = composer2.z();
                        ComposableLambdaImpl composableLambdaImplC14 = LayoutKt.c(modifierI2);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function117);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyA13, function112);
                        Updater.a(composer2, persistentCompositionLocalMapZ6, function113);
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p6))) {
                            e3.t(p6, composer2, p6, function15);
                        }
                        e3.w(composer2, composableLambdaImplC14, composer2, 0, 2058660585);
                        Function2 function118 = function15;
                        AmbientSoundService ambientSoundService3 = ambientSoundService2;
                        Composer$Companion$Empty$1 composer$Companion$Empty$4 = composer$Companion$Empty$3;
                        RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                        TextKt.b(StringResources_androidKt.a(R.string.ambient_sound_timer, composer2), rowScopeInstance.a(companion5, 1.0f), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(MaterialTheme.a(composer2).s, TextUnitKt.b(14), fontWeight, null, TextUnitKt.a(0.1d), 0, TextUnitKt.b(20), 16646008), composer2, 0, 0, 65532);
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                        Modifier modifierH = PaddingKt.h(fillElement5, 0.0f, 12.0f, 1);
                        composer2.e(693286680);
                        MeasurePolicy measurePolicyA14 = RowKt.a(Arrangement.e, vertical, composer2);
                        composer2.e(-1323940314);
                        int p7 = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ7 = composer2.z();
                        ComposableLambdaImpl composableLambdaImplC15 = LayoutKt.c(modifierH);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            function16 = function117;
                            composer2.t(function16);
                        } else {
                            function16 = function117;
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyA14, function112);
                        Updater.a(composer2, persistentCompositionLocalMapZ7, function113);
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p7))) {
                            function17 = function118;
                            e3.t(p7, composer2, p7, function17);
                        } else {
                            function17 = function118;
                        }
                        e3.w(composer2, composableLambdaImplC15, composer2, 0, 2058660585);
                        IconKt.a(PainterResources_androidKt.a(R.drawable.ic_timer, composer2), StringResources_androidKt.a(R.string.ambient_sound_accessibility_timer, composer2), SizeKt.k(companion5, 24.0f), MaterialTheme.a(composer2).q, composer2, 384);
                        SpacerKt.a(composer2, SizeKt.n(companion5, 12.0f));
                        Function0 function20 = function16;
                        Function2 function21 = function17;
                        Modifier.Companion companion6 = companion5;
                        TextKt.b(Utils.d(j8), null, 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer2).g, MaterialTheme.a(composer2).q, 0L, fontWeight, null, 0L, 0L, null, 16777210), composer2, 0, 0, 65022);
                        Composer composer3 = composer2;
                        composer3.G();
                        composer3.H();
                        composer3.G();
                        composer3.G();
                        Modifier modifierA5 = ClipKt.a(SizeKt.c(fillElement5, 58.0f), RoundedCornerShapeKt.b(16.0f));
                        long jA6 = ColorResources_androidKt.a(R.color.bg_ambient_timer_container, composer3);
                        RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$5 = RectangleShapeKt.a;
                        Modifier modifierA6 = BackgroundKt.a(modifierA5, jA6, rectangleShapeKt$RectangleShape$5);
                        float f2 = 10.0f;
                        Modifier modifierF = PaddingKt.f(modifierA6, 10.0f);
                        int i10 = 733328855;
                        composer3.e(733328855);
                        MeasurePolicy measurePolicyC2 = BoxKt.c(Alignment.Companion.a, false, composer3);
                        composer3.e(-1323940314);
                        int p8 = composer3.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ8 = composer3.z();
                        ComposableLambdaImpl composableLambdaImplC16 = LayoutKt.c(modifierF);
                        if (composer3.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer3.q();
                        if (composer3.getO()) {
                            composer3.t(function20);
                        } else {
                            composer3.A();
                        }
                        Updater.a(composer3, measurePolicyC2, function112);
                        Updater.a(composer3, persistentCompositionLocalMapZ8, function113);
                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p8))) {
                            function18 = function21;
                            e3.t(p8, composer3, p8, function18);
                        } else {
                            function18 = function21;
                        }
                        Integer num = 0;
                        e3.w(composer3, composableLambdaImplC16, composer3, null, 2058660585);
                        Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(10.0f);
                        composer3.e(693286680);
                        MeasurePolicy measurePolicyA15 = RowKt.a(spacedAlignedG, vertical, composer3);
                        composer3.e(-1323940314);
                        int p9 = composer3.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ9 = composer3.z();
                        ComposableLambdaImpl composableLambdaImplC17 = LayoutKt.c(fillElement5);
                        if (composer3.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer3.q();
                        if (composer3.getO()) {
                            composer3.t(function20);
                        } else {
                            composer3.A();
                        }
                        Updater.a(composer3, measurePolicyA15, function112);
                        Updater.a(composer3, persistentCompositionLocalMapZ9, function113);
                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p9))) {
                            e3.t(p9, composer3, p9, function18);
                        }
                        composableLambdaImplC17.g(new SkippableUpdater(composer3), composer3, null);
                        composer3.e(2058660585);
                        List listH = CollectionsKt.H(new TimerPreset(0, R.string.ambient_sound_preset_off), new TimerPreset(15, R.string.ambient_sound_preset_15), new TimerPreset(30, R.string.ambient_sound_preset_30), new TimerPreset(45, R.string.ambient_sound_preset_45), new TimerPreset(60, R.string.ambient_sound_preset_60), new TimerPreset(90, R.string.ambient_sound_preset_90));
                        a aVar = this;
                        MutableIntState mutableIntState8 = mutableIntState6;
                        boolean z12 = mutableIntState8.f() > 0 && !AmbientSoundConstants.a.contains(Integer.valueOf(mutableIntState8.f()));
                        composer3.e(-1827296549);
                        Iterator it = listH.iterator();
                        while (it.hasNext()) {
                            final TimerPreset timerPreset = (TimerPreset) it.next();
                            RowScopeInstance rowScopeInstance3 = rowScopeInstance2;
                            Modifier.Companion companion7 = companion6;
                            float f3 = f2;
                            boolean z13 = !z12 && timerPreset.a == mutableIntState8.f();
                            Modifier modifierA7 = ClipKt.a(SizeKt.c(PaddingKt.h(rowScopeInstance3.a(companion7, timerPreset.a == 0 ? 1.5f : 1.0f), 2.0f, 0.0f, 2), 38.0f), RoundedCornerShapeKt.b(f3));
                            if (z13) {
                                j12 = j19;
                            } else {
                                int i11 = Color.h;
                                j12 = Color.f;
                            }
                            Modifier modifierA8 = BackgroundKt.a(modifierA7, j12, rectangleShapeKt$RectangleShape$5);
                            composer3.e(-1224400529);
                            boolean zI9 = composer3.I(timerPreset);
                            final MotoBudsPreferencesManager motoBudsPreferencesManager2 = motoBudsPreferencesManager;
                            final AmbientSoundService ambientSoundService4 = ambientSoundService3;
                            boolean zK10 = zI9 | composer3.k(motoBudsPreferencesManager2) | composer3.k(ambientSoundService4);
                            final String str2 = str;
                            boolean zI10 = zK10 | composer3.I(str2);
                            Object objF19 = composer3.f();
                            if (zI10) {
                                composer$Companion$Empty$2 = composer$Companion$Empty$4;
                            } else {
                                composer$Companion$Empty$2 = composer$Companion$Empty$4;
                                if (objF19 != composer$Companion$Empty$2) {
                                    mutableIntState7 = mutableIntState8;
                                    ambientSoundService3 = ambientSoundService4;
                                }
                                composer3.G();
                                Modifier modifierC5 = ClickableKt.c(7, modifierA8, (Function0) objF19, false);
                                composer3.e(i10);
                                measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer3);
                                composer3.e(-1323940314);
                                p = composer3.getP();
                                persistentCompositionLocalMapZ = composer3.z();
                                ComposeUiNode.b.getClass();
                                function19 = ComposeUiNode.Companion.b;
                                composableLambdaImplC9 = LayoutKt.c(modifierC5);
                                if (composer3.s() != null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer3.q();
                                if (composer3.getO()) {
                                    composer3.t(function19);
                                } else {
                                    composer3.A();
                                }
                                Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                function110 = ComposeUiNode.Companion.j;
                                if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                    e3.t(p, composer3, p, function110);
                                }
                                e3.w(composer3, composableLambdaImplC9, composer3, num, 2058660585);
                                String strA9 = StringResources_androidKt.a(timerPreset.b, composer3);
                                TextStyle textStyle5 = MaterialTheme.b(composer3).o;
                                FontWeight fontWeight5 = FontWeight.m;
                                long jB6 = TextUnitKt.b(12);
                                if (z13) {
                                    composer3.e(-1334305116);
                                    j13 = MaterialTheme.a(composer3).n;
                                } else {
                                    composer3.e(-1334303766);
                                    j13 = MaterialTheme.a(composer3).s;
                                }
                                composer3.G();
                                Composer composer7 = composer3;
                                TextKt.b(strA9, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, TextStyle.a(textStyle5, j13, jB6, fontWeight5, null, 0L, 0L, null, 16777208), composer7, 0, 3504, 51198);
                                composer3 = composer7;
                                e3.v(composer3);
                                rowScopeInstance2 = rowScopeInstance3;
                                companion6 = companion7;
                                mutableIntState8 = mutableIntState7;
                                rectangleShapeKt$RectangleShape$5 = rectangleShapeKt$RectangleShape$5;
                                f2 = f3;
                                it = it;
                                num = num;
                                composer$Companion$Empty$4 = composer$Companion$Empty$2;
                                i10 = 733328855;
                                aVar = this;
                            }
                            final MutableIntState mutableIntState9 = mutableIntState8;
                            objF19 = new Function0() { // from class: com.motorola.motobuds.ui.fragment.c
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i12 = timerPreset.a;
                                    mutableIntState9.m(i12);
                                    motoBudsPreferencesManager2.t(i12);
                                    AmbientSoundService ambientSoundService5 = ambientSoundService4;
                                    if (ambientSoundService5 != null) {
                                        ambientSoundService5.B.setValue(Integer.valueOf(i12));
                                        ambientSoundService5.D.setValue(Long.valueOf(((long) i12) * 60));
                                        ambientSoundService5.F.setValue(Boolean.valueOf(!AmbientSoundConstants.a.contains(Integer.valueOf(i12))));
                                        ambientSoundService5.c().t(i12);
                                        if (((Boolean) ambientSoundService5.v.getValue()).booleanValue()) {
                                            ambientSoundService5.k();
                                        } else {
                                            ambientSoundService5.i(str2);
                                        }
                                    }
                                    return Unit.a;
                                }
                            };
                            ambientSoundService3 = ambientSoundService4;
                            mutableIntState7 = mutableIntState9;
                            composer3.C(objF19);
                            composer3.G();
                            Modifier modifierC6 = ClickableKt.c(7, modifierA8, (Function0) objF19, false);
                            composer3.e(i10);
                            measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer3);
                            composer3.e(-1323940314);
                            p = composer3.getP();
                            persistentCompositionLocalMapZ = composer3.z();
                            ComposeUiNode.b.getClass();
                            function19 = ComposeUiNode.Companion.b;
                            composableLambdaImplC9 = LayoutKt.c(modifierC6);
                            if (composer3.s() != null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer3.q();
                            if (composer3.getO()) {
                                composer3.t(function19);
                            } else {
                                composer3.A();
                            }
                            Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                            Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                            function110 = ComposeUiNode.Companion.j;
                            if (composer3.getO()) {
                                e3.t(p, composer3, p, function110);
                            } else {
                                e3.t(p, composer3, p, function110);
                            }
                            e3.w(composer3, composableLambdaImplC9, composer3, num, 2058660585);
                            String strA10 = StringResources_androidKt.a(timerPreset.b, composer3);
                            TextStyle textStyle6 = MaterialTheme.b(composer3).o;
                            FontWeight fontWeight6 = FontWeight.m;
                            long jB7 = TextUnitKt.b(12);
                            if (z13) {
                                composer3.e(-1334305116);
                                j13 = MaterialTheme.a(composer3).n;
                            } else {
                                composer3.e(-1334303766);
                                j13 = MaterialTheme.a(composer3).s;
                            }
                            composer3.G();
                            Composer composer8 = composer3;
                            TextKt.b(strA10, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, TextStyle.a(textStyle6, j13, jB7, fontWeight6, null, 0L, 0L, null, 16777208), composer8, 0, 3504, 51198);
                            composer3 = composer8;
                            e3.v(composer3);
                            rowScopeInstance2 = rowScopeInstance3;
                            companion6 = companion7;
                            mutableIntState8 = mutableIntState7;
                            rectangleShapeKt$RectangleShape$5 = rectangleShapeKt$RectangleShape$5;
                            f2 = f3;
                            it = it;
                            num = num;
                            composer$Companion$Empty$4 = composer$Companion$Empty$2;
                            i10 = 733328855;
                            aVar = this;
                        }
                        RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$6 = rectangleShapeKt$RectangleShape$5;
                        Integer num2 = num;
                        Composer$Companion$Empty$1 composer$Companion$Empty$5 = composer$Companion$Empty$4;
                        Modifier.Companion companion8 = companion6;
                        composer3.G();
                        Modifier modifierA9 = ClipKt.a(SizeKt.c(rowScopeInstance2.a(companion8, 1.0f), 38.0f), RoundedCornerShapeKt.b(f2));
                        if (z12) {
                            j11 = j19;
                        } else {
                            int i12 = Color.h;
                            j11 = Color.f;
                        }
                        Modifier modifierA10 = BackgroundKt.a(modifierA9, j11, rectangleShapeKt$RectangleShape$6);
                        composer3.e(5004770);
                        Object objF20 = composer3.f();
                        if (objF20 == composer$Companion$Empty$5) {
                            z11 = false;
                            objF20 = new x(mutableState2, 0);
                            composer3.C(objF20);
                        } else {
                            z11 = false;
                        }
                        composer3.G();
                        Modifier modifierC7 = ClickableKt.c(7, modifierA10, (Function0) objF20, z11);
                        composer3.e(733328855);
                        MeasurePolicy measurePolicyC3 = BoxKt.c(Alignment.Companion.e, z11, composer3);
                        composer3.e(-1323940314);
                        int p10 = composer3.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ10 = composer3.z();
                        ComposeUiNode.b.getClass();
                        Function0 function22 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC18 = LayoutKt.c(modifierC7);
                        if (composer3.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer3.q();
                        if (composer3.getO()) {
                            composer3.t(function22);
                        } else {
                            composer3.A();
                        }
                        Updater.a(composer3, measurePolicyC3, ComposeUiNode.Companion.g);
                        Updater.a(composer3, persistentCompositionLocalMapZ10, ComposeUiNode.Companion.f);
                        Function2 function23 = ComposeUiNode.Companion.j;
                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p10))) {
                            e3.t(p10, composer3, p10, function23);
                        }
                        e3.w(composer3, composableLambdaImplC18, composer3, num2, 2058660585);
                        Painter painterA6 = PainterResources_androidKt.a(R.drawable.arrow, composer3);
                        String strA11 = StringResources_androidKt.a(R.string.ambient_sound_accessibility_more_timers, composer3);
                        Modifier modifierK3 = SizeKt.k(PaddingKt.j(companion8, 0.0f, 0.0f, 5.0f, 0.0f, 11), 16.0f);
                        if (z12) {
                            composer3.e(-1260645609);
                            jA5 = MaterialTheme.a(composer3).n;
                        } else {
                            composer3.e(-1260644288);
                            jA5 = ColorResources_androidKt.a(R.color.dynamic_outline_variant, composer3);
                        }
                        composer3.G();
                        IconKt.a(painterA6, strA11, modifierK3, jA5, composer3, 384);
                        composer3.G();
                        composer3.H();
                        composer3.G();
                        composer3.G();
                        composer3.G();
                        composer3.H();
                        composer3.G();
                        composer3.G();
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
            }), composerImplO, 6);
            SpacerKt.a(composerImplO, SizeKt.c(companion4, 10.0f));
            if (zBooleanValue) {
                i5 = R.drawable.ic_pause;
            } else {
                i5 = R.drawable.ic_play;
            }
            Painter painterA4 = PainterResources_androidKt.a(i5, composerImplO);
            if (zBooleanValue) {
                composerImplO.e(-1537677688);
                strA = StringResources_androidKt.a(R.string.ambient_sound_accessibility_pause, composerImplO);
                z2 = false;
            } else {
                z2 = false;
                composerImplO.e(-1537675481);
                strA = StringResources_androidKt.a(R.string.ambient_sound_accessibility_play, composerImplO);
            }
            composerImplO.T(z2);
            long j9 = Color.g;
            Modifier modifierA4 = ClipKt.a(companion4, RoundedCornerShapeKt.b(32.0f));
            composerImplO.e(-1224400529);
            boolean zK7 = composerImplO.k(ambientSoundService) | composerImplO.h(i4);
            i6 = i7 & 896;
            if (i6 == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zK7 | z3;
            objF = composerImplO.f();
            if (z4) {
                objF = new Function0() { // from class: g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        AmbientSoundService ambientSoundService2 = ambientSoundService;
                        if (ambientSoundService2 != null) {
                            Set set8 = (Set) mutableState.getF();
                            set8.getClass();
                            if (((Boolean) ambientSoundService2.v.getValue()).booleanValue()) {
                                ambientSoundService2.f();
                            } else {
                                ambientSoundService2.x.setValue(set8);
                                MutableStateFlow mutableStateFlow = ambientSoundService2.B;
                                int i9 = i4;
                                mutableStateFlow.setValue(Integer.valueOf(i9));
                                ambientSoundService2.D.setValue(Long.valueOf(((long) i9) * 60));
                                ambientSoundService2.i(str);
                            }
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            } else {
                objF = new Function0() { // from class: g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        AmbientSoundService ambientSoundService2 = ambientSoundService;
                        if (ambientSoundService2 != null) {
                            Set set8 = (Set) mutableState.getF();
                            set8.getClass();
                            if (((Boolean) ambientSoundService2.v.getValue()).booleanValue()) {
                                ambientSoundService2.f();
                            } else {
                                ambientSoundService2.x.setValue(set8);
                                MutableStateFlow mutableStateFlow = ambientSoundService2.B;
                                int i9 = i4;
                                mutableStateFlow.setValue(Integer.valueOf(i9));
                                ambientSoundService2.D.setValue(Long.valueOf(((long) i9) * 60));
                                ambientSoundService2.i(str);
                            }
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            composerImpl = composerImplO;
            IconKt.a(painterA4, strA, ClickableKt.c(7, modifierA4, (Function0) objF, false), j9, composerImpl, 3072);
            SpacerKt.a(composerImpl, SizeKt.c(companion4, 48.0f));
            composerImpl.T(false);
            composerImpl.T(true);
            composerImpl.T(false);
            composerImpl.T(false);
            if (((Boolean) mutableState2.getF()).booleanValue()) {
                composerImpl.e(-449507942);
                composerImpl.e(5004770);
                objF2 = composerImpl.f();
                if (objF2 == composer$Companion$Empty$1) {
                    z5 = true;
                    objF2 = new x(mutableState2, 1);
                    composerImpl.C(objF2);
                } else {
                    z5 = true;
                }
                Function0 function13 = (Function0) objF2;
                composerImpl.T(false);
                composerImpl.e(-1224400529);
                boolean zK8 = composerImpl.k(motoBudsPreferencesManager) | composerImpl.k(ambientSoundService);
                if (i6 != 256) {
                    z5 = false;
                }
                z6 = zK8 | z5;
                objF3 = composerImpl.f();
                if (z6) {
                    h0 h0Var6 = new h0(motoBudsPreferencesManager, ambientSoundService, str, mutableIntState, mutableState2, 0);
                    composerImpl.C(h0Var6);
                    objF3 = h0Var6;
                } else {
                    h0 h0Var7 = new h0(motoBudsPreferencesManager, ambientSoundService, str, mutableIntState, mutableState2, 0);
                    composerImpl.C(h0Var7);
                    objF3 = h0Var7;
                }
                composerImpl.T(false);
                c(j, function13, (Function1) objF3, composerImpl, ((i7 >> 9) & 14) | 48);
                composerImpl = composerImpl;
                composerImpl.T(false);
            } else {
                composerImpl.e(-449007261);
                composerImpl.T(false);
            }
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2(motoBudsPreferencesManager, str, j, i) { // from class: i0
                public final /* synthetic */ MotoBudsPreferencesManager g;
                public final /* synthetic */ String h;
                public final /* synthetic */ long i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iA = RecomposeScopeImplKt.a(1);
                    AmbientSoundFragmentKt.a(this.f, this.g, this.h, this.i, (Composer) obj2, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        ComposerImpl composerImplO = composer.o(-1495517106);
        if ((i & 3) == 2 && composerImplO.r()) {
            composerImplO.v();
        } else {
            Modifier modifierF = PaddingKt.f(BackgroundKt.a(ClipKt.a(SizeKt.a, RoundedCornerShapeKt.b(18.0f)), ColorResources_androidKt.a(R.color.dynamic_surface_container, composerImplO), RectangleShapeKt.a), 16.0f);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.l, composerImplO);
            composerImplO.e(-1323940314);
            int i2 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierF);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i2))) {
                l.v(i2, composerImplO, i2, function2);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            composableLambdaImpl.g(ColumnScopeInstance.a, composerImplO, 54);
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new z(i, composableLambdaImpl);
        }
    }

    public static final void c(final long j, final Function0 function0, final Function1 function1, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImpl;
        ComposerImpl composerImplO = composer.o(1562914374);
        if ((i & 6) == 0) {
            i2 = (composerImplO.i(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.k(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.k(function1) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
        } else {
            composerImplO.e(1849434622);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF == composer$Companion$Empty$1) {
                objF = SnapshotIntStateKt.a(0);
                composerImplO.C(objF);
            }
            MutableIntState mutableIntState = (MutableIntState) objF;
            composerImplO.T(false);
            composerImplO.e(1849434622);
            Object objF2 = composerImplO.f();
            if (objF2 == composer$Companion$Empty$1) {
                objF2 = SnapshotIntStateKt.a(10);
                composerImplO.C(objF2);
            }
            MutableIntState mutableIntState2 = (MutableIntState) objF2;
            composerImplO.T(false);
            composerImplO.e(1849434622);
            Object objF3 = composerImplO.f();
            if (objF3 == composer$Companion$Empty$1) {
                objF3 = SnapshotIntStateKt.a(0);
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            composerImpl = composerImplO;
            ModalBottomSheet_androidKt.a(function0, null, ModalBottomSheet_androidKt.d(6, 2, composerImplO), 0.0f, RoundedCornerShapeKt.c(), MaterialTheme.a(composerImplO).p, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.b(composerImplO, 79995081, new w(j, mutableIntState, mutableIntState2, (MutableIntState) objF3, function0, function1)), composerImpl, (i2 >> 3) & 14);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2() { // from class: y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    AmbientSoundFragmentKt.c(j, function0, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(final int i, final List list, final TimeUnit timeUnit, final long j, Function1 function1, Modifier modifier, Composer composer, final int i2) {
        boolean z;
        Function1 function2;
        final Modifier modifier2;
        ComposerImpl composerImplO = composer.o(492247813);
        int i3 = i2 | (composerImplO.h(i) ? 4 : 2) | (composerImplO.k(list) ? 32 : 16) | (composerImplO.k(timeUnit) ? 256 : 128) | (composerImplO.i(j) ? 2048 : 1024) | 196608;
        if ((74899 & i3) == 74898 && composerImplO.r()) {
            composerImplO.v();
            function2 = function1;
            modifier2 = modifier;
        } else {
            int iIndexOf = list.indexOf(Integer.valueOf(i));
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            final LazyListState lazyListStateA = LazyListStateKt.a(iIndexOf, 2, composerImplO);
            composerImplO.e(1148456277);
            composerImplO.e(1157296644);
            boolean zI = composerImplO.I(lazyListStateA);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF == composer$Companion$Empty$1) {
                final yb ybVar = SnapPositionInLayout.Companion.a;
                objF = new SnapLayoutInfoProvider() { // from class: androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1
                    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
                    public final float a(float f) {
                        float fC = (c() * ((float) Math.floor(Math.abs(Math.abs(DecayAnimationSpecKt.a(DecayAnimationSpecKt.c(new SplineBasedFloatDecayAnimationSpec(lazyListStateA.h)), f))) / c()))) - c();
                        if (fC < 0.0f) {
                            fC = 0.0f;
                        }
                        return fC == 0.0f ? fC : Math.signum(f) * fC;
                    }

                    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
                    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
                    public final float b(float f) {
                        LazyListState lazyListState = lazyListStateA;
                        List g = lazyListState.j().getG();
                        int size = g.size();
                        float f2 = Float.POSITIVE_INFINITY;
                        float f3 = Float.NEGATIVE_INFINITY;
                        for (int i4 = 0; i4 < size; i4++) {
                            LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) g.get(i4);
                            LazyListLayoutInfo lazyListLayoutInfoJ = lazyListState.j();
                            float o = lazyListItemInfo.getO() - ybVar.e((int) (lazyListLayoutInfoJ.getK() == Orientation.f ? lazyListLayoutInfoJ.f() & 4294967295L : lazyListLayoutInfoJ.f() >> 32), lazyListItemInfo.getP(), lazyListState.j().j(), lazyListState.j().getL());
                            if (o <= 0.0f && o > f3) {
                                f3 = o;
                            }
                            if (o >= 0.0f && o < f2) {
                                f2 = o;
                            }
                        }
                        char c = Math.abs(f) >= lazyListState.h.G0(400.0f) ? f > 0.0f ? (char) 1 : (char) 2 : (char) 0;
                        if (c == 0) {
                            if (Math.abs(f2) <= Math.abs(f3)) {
                                f3 = f2;
                            }
                        } else if (c == 1) {
                            f3 = f2;
                        } else if (c != 2) {
                            f3 = 0.0f;
                        }
                        if (f3 == Float.POSITIVE_INFINITY || f3 == Float.NEGATIVE_INFINITY) {
                            return 0.0f;
                        }
                        return f3;
                    }

                    public final float c() {
                        LazyListLayoutInfo lazyListLayoutInfoJ = lazyListStateA.j();
                        if (lazyListLayoutInfoJ.getG().isEmpty()) {
                            return 0.0f;
                        }
                        List g = lazyListLayoutInfoJ.getG();
                        int size = g.size();
                        int p = 0;
                        for (int i4 = 0; i4 < size; i4++) {
                            p += ((LazyListItemInfo) g.get(i4)).getP();
                        }
                        return p / lazyListLayoutInfoJ.getG().size();
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            SnapLayoutInfoProvider snapLayoutInfoProvider = (SnapLayoutInfoProvider) objF;
            composerImplO.e(-473984552);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.e;
            Density density = (Density) composerImplO.w(staticProvidableCompositionLocal);
            DecayAnimationSpec decayAnimationSpecA = SplineBasedFloatDecayAnimationSpec_androidKt.a(composerImplO);
            composerImplO.e(1618982084);
            boolean zI2 = composerImplO.I(density) | composerImplO.I(snapLayoutInfoProvider) | composerImplO.I(decayAnimationSpecA);
            Object objF2 = composerImplO.f();
            if (zI2 || objF2 == composer$Companion$Empty$1) {
                objF2 = new SnapFlingBehavior(snapLayoutInfoProvider, AnimationSpecKt.d(0, 0, EasingKt.c, 3), decayAnimationSpecA, AnimationSpecKt.c(5, null));
                composerImplO.C(objF2);
                z = false;
            } else {
                z = false;
            }
            composerImplO.T(z);
            SnapFlingBehavior snapFlingBehavior = (SnapFlingBehavior) objF2;
            composerImplO.T(z);
            composerImplO.T(z);
            composerImplO.e(773894976);
            composerImplO.e(-492369756);
            Object objF3 = composerImplO.f();
            if (objF3 == composer$Companion$Empty$1) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                composerImplO.C(compositionScopedCoroutineScopeCanceller);
                objF3 = compositionScopedCoroutineScopeCanceller;
            }
            composerImplO.T(false);
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF3).f;
            composerImplO.T(false);
            Density density2 = (Density) composerImplO.w(staticProvidableCompositionLocal);
            composerImplO.e(1849434622);
            Object objF4 = composerImplO.f();
            if (objF4 == composer$Companion$Empty$1) {
                objF4 = Float.valueOf(density2.G0(40.0f));
                composerImplO.C(objF4);
            }
            float fFloatValue = ((Number) objF4).floatValue();
            composerImplO.T(false);
            composerImplO.e(1849434622);
            Object objF5 = composerImplO.f();
            if (objF5 == composer$Companion$Empty$1) {
                objF5 = Float.valueOf(fFloatValue / 2.0f);
                composerImplO.C(objF5);
            }
            final float fFloatValue2 = ((Number) objF5).floatValue();
            composerImplO.T(false);
            composerImplO.e(5004770);
            boolean zI3 = composerImplO.I(lazyListStateA);
            Object objF6 = composerImplO.f();
            if (zI3 || objF6 == composer$Companion$Empty$1) {
                objF6 = SnapshotStateKt.d(new Function0() { // from class: c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LazyListState lazyListState = lazyListStateA;
                        int iH = lazyListState.h();
                        float fI = lazyListState.i();
                        float f = fFloatValue2;
                        List list2 = list;
                        if (fI > f) {
                            iH++;
                        }
                        return Integer.valueOf(RangesKt.d(iH, CollectionsKt.z(list2)));
                    }
                });
                composerImplO.C(objF6);
            }
            State state = (State) objF6;
            composerImplO.T(false);
            Integer numValueOf = Integer.valueOf(((Number) state.getF()).intValue());
            composerImplO.e(-1746271574);
            boolean zK = composerImplO.k(list) | composerImplO.I(state);
            Object objF7 = composerImplO.f();
            if (zK || objF7 == composer$Companion$Empty$1) {
                function2 = function1;
                objF7 = new AmbientSoundFragmentKt$WheelPicker$1$1(list, function2, state, null);
                composerImplO.C(objF7);
            } else {
                function2 = function1;
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, numValueOf, (Function2) objF7);
            Modifier.Companion companion = Modifier.Companion.f;
            Modifier modifierN = SizeKt.n(SizeKt.c(companion, 120.0f), 75.0f);
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composerImplO);
            composerImplO.e(-1323940314);
            int i4 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierN);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function3 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i4))) {
                l.v(i4, composerImplO, i4, function3);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            PaddingValuesImpl paddingValuesImplA = PaddingKt.a(1, 0.0f);
            FillElement fillElement = SizeKt.c;
            composerImplO.e(-1224400529);
            boolean zK2 = ((i3 & 7168) == 2048) | composerImplO.k(list) | composerImplO.I(state) | composerImplO.k(contextScope) | composerImplO.I(lazyListStateA) | composerImplO.k(timeUnit);
            Object objF8 = composerImplO.f();
            if (zK2 || objF8 == composer$Companion$Empty$1) {
                d0 d0Var = new d0(list, contextScope, lazyListStateA, state, timeUnit, j);
                lazyListStateA = lazyListStateA;
                composerImplO.C(d0Var);
                objF8 = d0Var;
            }
            composerImplO.T(false);
            LazyDslKt.a(fillElement, lazyListStateA, paddingValuesImplA, false, null, Alignment.Companion.l, snapFlingBehavior, false, (Function1) objF8, composerImplO, 196998, 152);
            l.z(composerImplO, false, true, false, false);
            modifier2 = companion;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            final Function1 function4 = function2;
            recomposeScopeImplV.d = new Function2(i, list, timeUnit, j, function4, modifier2, i2) { // from class: e0
                public final /* synthetic */ int f;
                public final /* synthetic */ List g;
                public final /* synthetic */ TimeUnit h;
                public final /* synthetic */ long i;
                public final /* synthetic */ Function1 j;
                public final /* synthetic */ Modifier k;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iA = RecomposeScopeImplKt.a(24577);
                    AmbientSoundFragmentKt.d(this.f, this.g, this.h, this.i, this.j, this.k, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
