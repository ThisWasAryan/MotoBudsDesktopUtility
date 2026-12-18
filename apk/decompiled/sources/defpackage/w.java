package defpackage;

import android.icu.util.MeasureUnit;
import android.icu.util.TimeUnit;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.TextUnitKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AmbientSoundPreset;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.service.AmbientSoundService;
import com.motorola.motobuds.ui.fragment.AmbientSoundFragmentKt;
import com.motorola.motobuds.ui.fragment.ComposableSingletons$AmbientSoundFragmentKt;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements Function3 {
    public final /* synthetic */ int f = 1;
    public final /* synthetic */ long g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ w(long j, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableIntState mutableIntState3, Function0 function0, Function1 function1) {
        this.g = j;
        this.h = mutableIntState;
        this.i = mutableIntState2;
        this.j = mutableIntState3;
        this.k = function0;
        this.l = function1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0170  */
    /* JADX WARN: Code duplicated, block: B:29:0x0179  */
    /* JADX WARN: Code duplicated, block: B:30:0x017d  */
    /* JADX WARN: Code duplicated, block: B:37:0x019f  */
    /* JADX WARN: Code duplicated, block: B:40:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x020d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0218  */
    /* JADX WARN: Code duplicated, block: B:47:0x0253  */
    /* JADX WARN: Code duplicated, block: B:48:0x025f  */
    /* JADX WARN: Code duplicated, block: B:51:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x035f  */
    /* JADX WARN: Code duplicated, block: B:66:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x03b4  */
    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
        final MotoBudsPreferencesManager motoBudsPreferencesManager;
        final AmbientSoundService ambientSoundService;
        long j;
        long j2;
        MutableIntState mutableIntState;
        Modifier.Companion companion;
        MeasurePolicy measurePolicyA;
        int p;
        PersistentCompositionLocalMap persistentCompositionLocalMapZ;
        ComposableLambdaImpl composableLambdaImplC;
        Object objF;
        long j3;
        final int i;
        Object objF2;
        final MutableIntState mutableIntState2;
        Object objF3;
        final MutableIntState mutableIntState3;
        MeasurePolicy measurePolicyA2;
        int p2;
        PersistentCompositionLocalMap persistentCompositionLocalMapZ2;
        ComposableLambdaImpl composableLambdaImplC2;
        boolean zI;
        Object objF4;
        w wVar = this;
        int i2 = wVar.f;
        Unit unit = Unit.a;
        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
        BiasAlignment.Vertical vertical = Alignment.Companion.i;
        Arrangement$Center$1 arrangement$Center$1 = Arrangement.e;
        Object obj4 = wVar.l;
        Object obj5 = wVar.k;
        Object obj6 = wVar.j;
        Object obj7 = wVar.i;
        Object obj8 = wVar.h;
        final int i3 = 0;
        switch (i2) {
            case 0:
                EnumEntries<AmbientSoundPreset> enumEntries = (EnumEntries) obj8;
                Set set = (Set) obj7;
                AmbientSoundService ambientSoundService2 = (AmbientSoundService) obj6;
                MotoBudsPreferencesManager motoBudsPreferencesManager2 = (MotoBudsPreferencesManager) obj5;
                final MutableState mutableState = (MutableState) obj4;
                BoxWithConstraintsScope boxWithConstraintsScope = (BoxWithConstraintsScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                boxWithConstraintsScope.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.I(boxWithConstraintsScope) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && composer.r()) {
                    composer.v();
                } else if (enumEntries.isEmpty()) {
                    composer.e(-1659155633);
                    composer.G();
                } else {
                    composer.e(-1663412863);
                    float fA = boxWithConstraintsScope.a();
                    int size = enumEntries.size();
                    float f = size;
                    float f2 = (size - 1) * 4.0f;
                    float f3 = (Float.compare(fA, ((64.0f * f) + 36.0f) + f2) <= 0 || !Constraints.e(boxWithConstraintsScope.getB())) ? 64.0f : ((fA - 36.0f) - f2) / f;
                    Modifier.Companion companion2 = Modifier.Companion.f;
                    Modifier modifierA = ScrollKt.a(PaddingKt.g(companion2, 18.0f, 10.0f).K(SizeKt.a), ScrollKt.b(composer));
                    Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(4.0f);
                    composer.e(693286680);
                    MeasurePolicy measurePolicyA3 = RowKt.a(spacedAlignedG, vertical, composer);
                    composer.e(-1323940314);
                    int p3 = composer.getP();
                    PersistentCompositionLocalMap persistentCompositionLocalMapZ3 = composer.z();
                    ComposeUiNode.b.getClass();
                    Function0 function0 = ComposeUiNode.Companion.b;
                    ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierA);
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
                    Updater.a(composer, measurePolicyA3, ComposeUiNode.Companion.g);
                    Updater.a(composer, persistentCompositionLocalMapZ3, ComposeUiNode.Companion.f);
                    Function2 function2 = ComposeUiNode.Companion.j;
                    if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p3))) {
                        e3.t(p3, composer, p3, function2);
                    }
                    e3.w(composer, composableLambdaImplC3, composer, 0, 2058660585);
                    composer.e(-196525559);
                    for (final AmbientSoundPreset ambientSoundPreset : enumEntries) {
                        String str = ambientSoundPreset.f;
                        int i4 = ambientSoundPreset.g;
                        boolean zContains = set.contains(str);
                        Modifier modifierA2 = BackgroundKt.a(ClipKt.a(SizeKt.c(SizeKt.n(companion2, f3), 88.0f), RoundedCornerShapeKt.b(150.0f)), zContains ? wVar.g : Color.f, RectangleShapeKt.a);
                        composer.e(-1224400529);
                        boolean zK = composer.k(ambientSoundService2) | composer.h(ambientSoundPreset.ordinal()) | composer.k(motoBudsPreferencesManager2);
                        Object objF5 = composer.f();
                        if (zK || objF5 == composer$Companion$Empty$1) {
                            final int i5 = 0;
                            motoBudsPreferencesManager = motoBudsPreferencesManager2;
                            ambientSoundService = ambientSoundService2;
                            objF5 = new Function0() { // from class: a0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i6 = i5;
                                    Unit unit2 = Unit.a;
                                    MutableState mutableState2 = mutableState;
                                    Object obj9 = motoBudsPreferencesManager;
                                    Object obj10 = ambientSoundPreset;
                                    Object obj11 = ambientSoundService;
                                    switch (i6) {
                                        case 0:
                                            AmbientSoundService ambientSoundService3 = (AmbientSoundService) obj11;
                                            String str2 = ((AmbientSoundPreset) obj10).f;
                                            MotoBudsPreferencesManager motoBudsPreferencesManager3 = (MotoBudsPreferencesManager) obj9;
                                            boolean z = true;
                                            if (ambientSoundService3 == null) {
                                                LinkedHashSet linkedHashSetN0 = CollectionsKt.n0((Set) mutableState2.getF());
                                                if (!linkedHashSetN0.contains(str2)) {
                                                    linkedHashSetN0.add(str2);
                                                } else if (linkedHashSetN0.size() > 1) {
                                                    linkedHashSetN0.remove(str2);
                                                }
                                                mutableState2.setValue(linkedHashSetN0);
                                                motoBudsPreferencesManager3.f().edit().putString("last_active_sound_ids", CollectionsKt.D(linkedHashSetN0, ",", null, null, null, 62)).apply();
                                            } else {
                                                MutableStateFlow mutableStateFlow = ambientSoundService3.x;
                                                LinkedHashSet linkedHashSetN1 = CollectionsKt.n0((Iterable) mutableStateFlow.getValue());
                                                if (!linkedHashSetN1.contains(str2)) {
                                                    linkedHashSetN1.add(str2);
                                                } else if (linkedHashSetN1.size() > 1) {
                                                    linkedHashSetN1.remove(str2);
                                                    z = false;
                                                }
                                                mutableStateFlow.setValue(linkedHashSetN1);
                                                ambientSoundService3.c().f().edit().putString("last_active_sound_ids", CollectionsKt.D(linkedHashSetN1, ",", null, null, null, 62)).apply();
                                                if (((Boolean) ambientSoundService3.v.getValue()).booleanValue()) {
                                                    if (!z) {
                                                        ambientSoundService3.l(str2);
                                                    } else {
                                                        ambientSoundService3.j(str2, false);
                                                    }
                                                }
                                            }
                                            break;
                                        default:
                                            ((Function1) obj11).i(Long.valueOf((((long) ((MutableIntState) obj9).f()) * 60) + (((long) ((MutableIntState) obj10).f()) * 3600) + ((long) ((MutableIntState) mutableState2).f())));
                                            break;
                                    }
                                    return unit2;
                                }
                            };
                            composer.C(objF5);
                        } else {
                            motoBudsPreferencesManager = motoBudsPreferencesManager2;
                            ambientSoundService = ambientSoundService2;
                        }
                        composer.G();
                        Modifier modifierG = PaddingKt.g(ClickableKt.c(7, modifierA2, (Function0) objF5, false), 4.0f, 10.0f);
                        composer.e(-483455358);
                        MeasurePolicy measurePolicyA4 = ColumnKt.a(arrangement$Center$1, Alignment.Companion.l, composer);
                        composer.e(-1323940314);
                        int p4 = composer.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ4 = composer.z();
                        ComposeUiNode.b.getClass();
                        Function0 function1 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(modifierG);
                        if (composer.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer.q();
                        if (composer.getO()) {
                            composer.t(function1);
                        } else {
                            composer.A();
                        }
                        Updater.a(composer, measurePolicyA4, ComposeUiNode.Companion.g);
                        Updater.a(composer, persistentCompositionLocalMapZ4, ComposeUiNode.Companion.f);
                        Function2 function3 = ComposeUiNode.Companion.j;
                        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p4))) {
                            e3.t(p4, composer, p4, function3);
                        }
                        e3.w(composer, composableLambdaImplC4, composer, 0, 2058660585);
                        Painter painterA = PainterResources_androidKt.a(ambientSoundPreset.h, composer);
                        String strA = StringResources_androidKt.a(i4, composer);
                        Modifier.Companion companion3 = companion2;
                        Modifier modifierK = SizeKt.k(companion3, 24.0f);
                        if (zContains != 0) {
                            composer.e(-154949986);
                            j = MaterialTheme.a(composer).b;
                        } else {
                            composer.e(-154948667);
                            j = MaterialTheme.a(composer).s;
                        }
                        composer.G();
                        Composer composer2 = composer;
                        IconKt.a(painterA, strA, modifierK, j, composer2, 384);
                        SpacerKt.a(composer2, SizeKt.c(companion3, 6.0f));
                        String strA2 = StringResources_androidKt.a(i4, composer2);
                        TextStyle textStyle = MaterialTheme.b(composer2).o;
                        FontWeight fontWeight = zContains != 0 ? FontWeight.l : FontWeight.k;
                        if (zContains) {
                            composer2.e(-154932418);
                            j2 = MaterialTheme.a(composer2).b;
                        } else {
                            composer2.e(-154931099);
                            j2 = MaterialTheme.a(composer2).s;
                        }
                        composer2.G();
                        TextKt.b(strA2, null, 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 2, false, 1, 0, null, TextStyle.a(textStyle, j2, TextUnitKt.b(11), fontWeight, null, 0L, 0L, null, 16777208), composer2, 0, 3120, 54782);
                        e3.v(composer2);
                        composer = composer2;
                        companion2 = companion3;
                        f3 = f3;
                        ambientSoundService2 = ambientSoundService;
                        motoBudsPreferencesManager2 = motoBudsPreferencesManager;
                        wVar = this;
                    }
                    Composer composer3 = composer;
                    composer3.G();
                    composer3.G();
                    composer3.H();
                    composer3.G();
                    composer3.G();
                    composer3.G();
                }
                return unit;
            default:
                final MutableIntState mutableIntState4 = (MutableIntState) obj8;
                MutableIntState mutableIntState5 = (MutableIntState) obj7;
                MutableIntState mutableIntState6 = (MutableIntState) obj6;
                Function0 function4 = (Function0) obj5;
                final Function1 function5 = (Function1) obj4;
                Composer composer4 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ColumnScope) obj).getClass();
                if ((iIntValue2 & 17) == 16 && composer4.r()) {
                    composer4.v();
                    return unit;
                }
                FillElement fillElement = SizeKt.a;
                Modifier modifierJ = PaddingKt.j(PaddingKt.h(fillElement, 24.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 36.0f, 7);
                composer4.e(-483455358);
                MeasurePolicy measurePolicyA5 = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer4);
                composer4.e(-1323940314);
                int p5 = composer4.getP();
                PersistentCompositionLocalMap persistentCompositionLocalMapZ5 = composer4.z();
                ComposeUiNode.b.getClass();
                Function0 function6 = ComposeUiNode.Companion.b;
                ComposableLambdaImpl composableLambdaImplC5 = LayoutKt.c(modifierJ);
                if (composer4.s() == null) {
                    ComposablesKt.b();
                    throw null;
                }
                composer4.q();
                if (composer4.getO()) {
                    composer4.t(function6);
                } else {
                    composer4.A();
                }
                Function2 function7 = ComposeUiNode.Companion.g;
                Updater.a(composer4, measurePolicyA5, function7);
                Function2 function8 = ComposeUiNode.Companion.f;
                Updater.a(composer4, persistentCompositionLocalMapZ5, function8);
                Function2 function9 = ComposeUiNode.Companion.j;
                if (!composer4.getO()) {
                    mutableIntState = mutableIntState5;
                    if (!Intrinsics.a(composer4.f(), Integer.valueOf(p5))) {
                    }
                    e3.w(composer4, composableLambdaImplC5, composer4, 0, 2058660585);
                    String strA3 = StringResources_androidKt.a(R.string.ambient_sound_set_timer, composer4);
                    TextStyle textStyleA = TextStyle.a(MaterialTheme.b(composer4).e, MaterialTheme.a(composer4).q, 0L, FontWeight.m, null, 0L, 0L, null, 16777210);
                    companion = Modifier.Companion.f;
                    TextKt.b(strA3, PaddingKt.j(companion, 0.0f, 0.0f, 0.0f, 16.0f, 7), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleA, composer4, 48, 0, 65532);
                    Modifier modifierH = PaddingKt.h(fillElement, 0.0f, 12.0f, 1);
                    composer4.e(693286680);
                    measurePolicyA = RowKt.a(arrangement$Center$1, vertical, composer4);
                    composer4.e(-1323940314);
                    p = composer4.getP();
                    persistentCompositionLocalMapZ = composer4.z();
                    composableLambdaImplC = LayoutKt.c(modifierH);
                    if (composer4.s() != null) {
                        ComposablesKt.b();
                        throw null;
                    }
                    composer4.q();
                    if (composer4.getO()) {
                        composer4.t(function6);
                    } else {
                        composer4.A();
                    }
                    Updater.a(composer4, measurePolicyA, function7);
                    Updater.a(composer4, persistentCompositionLocalMapZ, function8);
                    if (composer4.getO() || !Intrinsics.a(composer4.f(), Integer.valueOf(p))) {
                        e3.t(p, composer4, p, function9);
                    }
                    e3.w(composer4, composableLambdaImplC, composer4, 0, 2058660585);
                    int iF = mutableIntState4.f();
                    List listK0 = CollectionsKt.k0(new IntRange(0, 23, 1));
                    TimeUnit timeUnit = MeasureUnit.HOUR;
                    timeUnit.getClass();
                    composer4.e(5004770);
                    objF = composer4.f();
                    if (objF == composer$Companion$Empty$1) {
                        objF = new Function1() { // from class: b0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj9) {
                                int i6 = i3;
                                Unit unit2 = Unit.a;
                                MutableIntState mutableIntState7 = mutableIntState4;
                                int iIntValue3 = ((Integer) obj9).intValue();
                                switch (i6) {
                                    case 0:
                                        mutableIntState7.m(iIntValue3);
                                        break;
                                    case 1:
                                        mutableIntState7.m(iIntValue3);
                                        break;
                                    default:
                                        mutableIntState7.m(iIntValue3);
                                        break;
                                }
                                return unit2;
                            }
                        };
                        composer4.C(objF);
                    }
                    Function1 function10 = (Function1) objF;
                    composer4.G();
                    j3 = wVar.g;
                    AmbientSoundFragmentKt.d(iF, listK0, timeUnit, j3, function10, null, composer4, 24576);
                    SpacerKt.a(composer4, SizeKt.n(companion, 16.0f));
                    int iF2 = mutableIntState.f();
                    i = 1;
                    List listK1 = CollectionsKt.k0(new IntRange(0, 59, 1));
                    TimeUnit timeUnit2 = MeasureUnit.MINUTE;
                    timeUnit2.getClass();
                    composer4.e(5004770);
                    objF2 = composer4.f();
                    if (objF2 == composer$Companion$Empty$1) {
                        mutableIntState2 = mutableIntState;
                        objF2 = new Function1() { // from class: b0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj9) {
                                int i6 = i;
                                Unit unit2 = Unit.a;
                                MutableIntState mutableIntState7 = mutableIntState2;
                                int iIntValue3 = ((Integer) obj9).intValue();
                                switch (i6) {
                                    case 0:
                                        mutableIntState7.m(iIntValue3);
                                        break;
                                    case 1:
                                        mutableIntState7.m(iIntValue3);
                                        break;
                                    default:
                                        mutableIntState7.m(iIntValue3);
                                        break;
                                }
                                return unit2;
                            }
                        };
                        composer4.C(objF2);
                    } else {
                        mutableIntState2 = mutableIntState;
                    }
                    composer4.G();
                    AmbientSoundFragmentKt.d(iF2, listK1, timeUnit2, j3, (Function1) objF2, null, composer4, 24576);
                    SpacerKt.a(composer4, SizeKt.n(companion, 16.0f));
                    int iF3 = mutableIntState6.f();
                    List listK2 = CollectionsKt.k0(new IntRange(0, 59, 1));
                    TimeUnit timeUnit3 = MeasureUnit.SECOND;
                    timeUnit3.getClass();
                    composer4.e(5004770);
                    objF3 = composer4.f();
                    if (objF3 == composer$Companion$Empty$1) {
                        mutableIntState3 = mutableIntState6;
                        final int i6 = 2;
                        objF3 = new Function1() { // from class: b0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj9) {
                                int i7 = i6;
                                Unit unit2 = Unit.a;
                                MutableIntState mutableIntState7 = mutableIntState3;
                                int iIntValue3 = ((Integer) obj9).intValue();
                                switch (i7) {
                                    case 0:
                                        mutableIntState7.m(iIntValue3);
                                        break;
                                    case 1:
                                        mutableIntState7.m(iIntValue3);
                                        break;
                                    default:
                                        mutableIntState7.m(iIntValue3);
                                        break;
                                }
                                return unit2;
                            }
                        };
                        composer4.C(objF3);
                    } else {
                        mutableIntState3 = mutableIntState6;
                    }
                    composer4.G();
                    AmbientSoundFragmentKt.d(iF3, listK2, timeUnit3, j3, (Function1) objF3, null, composer4, 24576);
                    composer4.G();
                    composer4.H();
                    composer4.G();
                    composer4.G();
                    SpacerKt.a(composer4, SizeKt.c(companion, 24.0f));
                    composer4.e(693286680);
                    measurePolicyA2 = RowKt.a(Arrangement.g, vertical, composer4);
                    composer4.e(-1323940314);
                    p2 = composer4.getP();
                    persistentCompositionLocalMapZ2 = composer4.z();
                    composableLambdaImplC2 = LayoutKt.c(fillElement);
                    if (composer4.s() != null) {
                        ComposablesKt.b();
                        throw null;
                    }
                    composer4.q();
                    if (composer4.getO()) {
                        composer4.t(function6);
                    } else {
                        composer4.A();
                    }
                    Updater.a(composer4, measurePolicyA2, function7);
                    Updater.a(composer4, persistentCompositionLocalMapZ2, function8);
                    if (composer4.getO() || !Intrinsics.a(composer4.f(), Integer.valueOf(p2))) {
                        e3.t(p2, composer4, p2, function9);
                    }
                    composableLambdaImplC2.g(new SkippableUpdater(composer4), composer4, 0);
                    composer4.e(2058660585);
                    RoundedCornerShape roundedCornerShapeA = RoundedCornerShapeKt.a();
                    BorderStroke borderStrokeA = BorderStrokeKt.a(1.0f, MaterialTheme.a(composer4).H);
                    ButtonColors buttonColorsB = ButtonDefaults.b(MaterialTheme.a(composer4).p, 0L, composer4, 14);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.a;
                    ButtonKt.b(function4, SizeKt.c(rowScopeInstance.a(companion, 1.0f), 48.0f), false, roundedCornerShapeA, buttonColorsB, borderStrokeA, null, null, ComposableSingletons$AmbientSoundFragmentKt.a, composer4, 805306368);
                    SpacerKt.a(composer4, SizeKt.n(companion, 12.0f));
                    RoundedCornerShape roundedCornerShapeA2 = RoundedCornerShapeKt.a();
                    ButtonColors buttonColorsA = ButtonDefaults.a(j3, 0L, composer4, 14);
                    Modifier modifierC = SizeKt.c(rowScopeInstance.a(companion, 1.0f), 48.0f);
                    composer4.e(-1224400529);
                    zI = composer4.I(function5);
                    objF4 = composer4.f();
                    if (zI || objF4 == composer$Companion$Empty$1) {
                        final int i7 = 1;
                        final MutableIntState mutableIntState7 = mutableIntState3;
                        final MutableIntState mutableIntState8 = mutableIntState2;
                        objF4 = new Function0() { // from class: a0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i8 = i7;
                                Unit unit2 = Unit.a;
                                MutableState mutableState2 = mutableIntState7;
                                Object obj9 = mutableIntState8;
                                Object obj10 = mutableIntState4;
                                Object obj11 = function5;
                                switch (i8) {
                                    case 0:
                                        AmbientSoundService ambientSoundService3 = (AmbientSoundService) obj11;
                                        String str2 = ((AmbientSoundPreset) obj10).f;
                                        MotoBudsPreferencesManager motoBudsPreferencesManager3 = (MotoBudsPreferencesManager) obj9;
                                        boolean z = true;
                                        if (ambientSoundService3 == null) {
                                            LinkedHashSet linkedHashSetN0 = CollectionsKt.n0((Set) mutableState2.getF());
                                            if (!linkedHashSetN0.contains(str2)) {
                                                linkedHashSetN0.add(str2);
                                            } else if (linkedHashSetN0.size() > 1) {
                                                linkedHashSetN0.remove(str2);
                                            }
                                            mutableState2.setValue(linkedHashSetN0);
                                            motoBudsPreferencesManager3.f().edit().putString("last_active_sound_ids", CollectionsKt.D(linkedHashSetN0, ",", null, null, null, 62)).apply();
                                        } else {
                                            MutableStateFlow mutableStateFlow = ambientSoundService3.x;
                                            LinkedHashSet linkedHashSetN1 = CollectionsKt.n0((Iterable) mutableStateFlow.getValue());
                                            if (!linkedHashSetN1.contains(str2)) {
                                                linkedHashSetN1.add(str2);
                                            } else if (linkedHashSetN1.size() > 1) {
                                                linkedHashSetN1.remove(str2);
                                                z = false;
                                            }
                                            mutableStateFlow.setValue(linkedHashSetN1);
                                            ambientSoundService3.c().f().edit().putString("last_active_sound_ids", CollectionsKt.D(linkedHashSetN1, ",", null, null, null, 62)).apply();
                                            if (((Boolean) ambientSoundService3.v.getValue()).booleanValue()) {
                                                if (!z) {
                                                    ambientSoundService3.l(str2);
                                                } else {
                                                    ambientSoundService3.j(str2, false);
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        ((Function1) obj11).i(Long.valueOf((((long) ((MutableIntState) obj9).f()) * 60) + (((long) ((MutableIntState) obj10).f()) * 3600) + ((long) ((MutableIntState) mutableState2).f())));
                                        break;
                                }
                                return unit2;
                            }
                        };
                        composer4.C(objF4);
                    }
                    composer4.G();
                    ButtonKt.a((Function0) objF4, modifierC, false, roundedCornerShapeA2, buttonColorsA, null, null, null, null, ComposableSingletons$AmbientSoundFragmentKt.b, composer4, 805306368, 484);
                    composer4.G();
                    composer4.H();
                    composer4.G();
                    composer4.G();
                    composer4.G();
                    composer4.H();
                    composer4.G();
                    composer4.G();
                    return unit;
                }
                mutableIntState = mutableIntState5;
                e3.t(p5, composer4, p5, function9);
                e3.w(composer4, composableLambdaImplC5, composer4, 0, 2058660585);
                String strA4 = StringResources_androidKt.a(R.string.ambient_sound_set_timer, composer4);
                TextStyle textStyleA2 = TextStyle.a(MaterialTheme.b(composer4).e, MaterialTheme.a(composer4).q, 0L, FontWeight.m, null, 0L, 0L, null, 16777210);
                companion = Modifier.Companion.f;
                TextKt.b(strA4, PaddingKt.j(companion, 0.0f, 0.0f, 0.0f, 16.0f, 7), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleA2, composer4, 48, 0, 65532);
                Modifier modifierH2 = PaddingKt.h(fillElement, 0.0f, 12.0f, 1);
                composer4.e(693286680);
                measurePolicyA = RowKt.a(arrangement$Center$1, vertical, composer4);
                composer4.e(-1323940314);
                p = composer4.getP();
                persistentCompositionLocalMapZ = composer4.z();
                composableLambdaImplC = LayoutKt.c(modifierH2);
                if (composer4.s() != null) {
                    ComposablesKt.b();
                    throw null;
                }
                composer4.q();
                if (composer4.getO()) {
                    composer4.t(function6);
                } else {
                    composer4.A();
                }
                Updater.a(composer4, measurePolicyA, function7);
                Updater.a(composer4, persistentCompositionLocalMapZ, function8);
                if (composer4.getO()) {
                    e3.t(p, composer4, p, function9);
                } else {
                    e3.t(p, composer4, p, function9);
                }
                e3.w(composer4, composableLambdaImplC, composer4, 0, 2058660585);
                int iF4 = mutableIntState4.f();
                List listK3 = CollectionsKt.k0(new IntRange(0, 23, 1));
                TimeUnit timeUnit4 = MeasureUnit.HOUR;
                timeUnit4.getClass();
                composer4.e(5004770);
                objF = composer4.f();
                if (objF == composer$Companion$Empty$1) {
                    objF = new Function1() { // from class: b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj9) {
                            int i8 = i3;
                            Unit unit2 = Unit.a;
                            MutableIntState mutableIntState9 = mutableIntState4;
                            int iIntValue3 = ((Integer) obj9).intValue();
                            switch (i8) {
                                case 0:
                                    mutableIntState9.m(iIntValue3);
                                    break;
                                case 1:
                                    mutableIntState9.m(iIntValue3);
                                    break;
                                default:
                                    mutableIntState9.m(iIntValue3);
                                    break;
                            }
                            return unit2;
                        }
                    };
                    composer4.C(objF);
                }
                Function1 function11 = (Function1) objF;
                composer4.G();
                j3 = wVar.g;
                AmbientSoundFragmentKt.d(iF4, listK3, timeUnit4, j3, function11, null, composer4, 24576);
                SpacerKt.a(composer4, SizeKt.n(companion, 16.0f));
                int iF5 = mutableIntState.f();
                i = 1;
                List listK4 = CollectionsKt.k0(new IntRange(0, 59, 1));
                TimeUnit timeUnit5 = MeasureUnit.MINUTE;
                timeUnit5.getClass();
                composer4.e(5004770);
                objF2 = composer4.f();
                if (objF2 == composer$Companion$Empty$1) {
                    mutableIntState2 = mutableIntState;
                    objF2 = new Function1() { // from class: b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj9) {
                            int i8 = i;
                            Unit unit2 = Unit.a;
                            MutableIntState mutableIntState9 = mutableIntState2;
                            int iIntValue3 = ((Integer) obj9).intValue();
                            switch (i8) {
                                case 0:
                                    mutableIntState9.m(iIntValue3);
                                    break;
                                case 1:
                                    mutableIntState9.m(iIntValue3);
                                    break;
                                default:
                                    mutableIntState9.m(iIntValue3);
                                    break;
                            }
                            return unit2;
                        }
                    };
                    composer4.C(objF2);
                } else {
                    mutableIntState2 = mutableIntState;
                }
                composer4.G();
                AmbientSoundFragmentKt.d(iF5, listK4, timeUnit5, j3, (Function1) objF2, null, composer4, 24576);
                SpacerKt.a(composer4, SizeKt.n(companion, 16.0f));
                int iF6 = mutableIntState6.f();
                List listK5 = CollectionsKt.k0(new IntRange(0, 59, 1));
                TimeUnit timeUnit6 = MeasureUnit.SECOND;
                timeUnit6.getClass();
                composer4.e(5004770);
                objF3 = composer4.f();
                if (objF3 == composer$Companion$Empty$1) {
                    mutableIntState3 = mutableIntState6;
                    final int i8 = 2;
                    objF3 = new Function1() { // from class: b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj9) {
                            int i9 = i8;
                            Unit unit2 = Unit.a;
                            MutableIntState mutableIntState9 = mutableIntState3;
                            int iIntValue3 = ((Integer) obj9).intValue();
                            switch (i9) {
                                case 0:
                                    mutableIntState9.m(iIntValue3);
                                    break;
                                case 1:
                                    mutableIntState9.m(iIntValue3);
                                    break;
                                default:
                                    mutableIntState9.m(iIntValue3);
                                    break;
                            }
                            return unit2;
                        }
                    };
                    composer4.C(objF3);
                } else {
                    mutableIntState3 = mutableIntState6;
                }
                composer4.G();
                AmbientSoundFragmentKt.d(iF6, listK5, timeUnit6, j3, (Function1) objF3, null, composer4, 24576);
                composer4.G();
                composer4.H();
                composer4.G();
                composer4.G();
                SpacerKt.a(composer4, SizeKt.c(companion, 24.0f));
                composer4.e(693286680);
                measurePolicyA2 = RowKt.a(Arrangement.g, vertical, composer4);
                composer4.e(-1323940314);
                p2 = composer4.getP();
                persistentCompositionLocalMapZ2 = composer4.z();
                composableLambdaImplC2 = LayoutKt.c(fillElement);
                if (composer4.s() != null) {
                    ComposablesKt.b();
                    throw null;
                }
                composer4.q();
                if (composer4.getO()) {
                    composer4.t(function6);
                } else {
                    composer4.A();
                }
                Updater.a(composer4, measurePolicyA2, function7);
                Updater.a(composer4, persistentCompositionLocalMapZ2, function8);
                if (composer4.getO()) {
                    e3.t(p2, composer4, p2, function9);
                } else {
                    e3.t(p2, composer4, p2, function9);
                }
                composableLambdaImplC2.g(new SkippableUpdater(composer4), composer4, 0);
                composer4.e(2058660585);
                RoundedCornerShape roundedCornerShapeA3 = RoundedCornerShapeKt.a();
                BorderStroke borderStrokeA2 = BorderStrokeKt.a(1.0f, MaterialTheme.a(composer4).H);
                ButtonColors buttonColorsB2 = ButtonDefaults.b(MaterialTheme.a(composer4).p, 0L, composer4, 14);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.a;
                ButtonKt.b(function4, SizeKt.c(rowScopeInstance2.a(companion, 1.0f), 48.0f), false, roundedCornerShapeA3, buttonColorsB2, borderStrokeA2, null, null, ComposableSingletons$AmbientSoundFragmentKt.a, composer4, 805306368);
                SpacerKt.a(composer4, SizeKt.n(companion, 12.0f));
                RoundedCornerShape roundedCornerShapeA4 = RoundedCornerShapeKt.a();
                ButtonColors buttonColorsA2 = ButtonDefaults.a(j3, 0L, composer4, 14);
                Modifier modifierC2 = SizeKt.c(rowScopeInstance2.a(companion, 1.0f), 48.0f);
                composer4.e(-1224400529);
                zI = composer4.I(function5);
                objF4 = composer4.f();
                if (zI) {
                    final int i9 = 1;
                    final MutableState mutableIntState9 = mutableIntState3;
                    final Object mutableIntState10 = mutableIntState2;
                    objF4 = new Function0() { // from class: a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i10 = i9;
                            Unit unit2 = Unit.a;
                            MutableState mutableState2 = mutableIntState9;
                            Object obj9 = mutableIntState10;
                            Object obj10 = mutableIntState4;
                            Object obj11 = function5;
                            switch (i10) {
                                case 0:
                                    AmbientSoundService ambientSoundService3 = (AmbientSoundService) obj11;
                                    String str2 = ((AmbientSoundPreset) obj10).f;
                                    MotoBudsPreferencesManager motoBudsPreferencesManager3 = (MotoBudsPreferencesManager) obj9;
                                    boolean z = true;
                                    if (ambientSoundService3 == null) {
                                        LinkedHashSet linkedHashSetN0 = CollectionsKt.n0((Set) mutableState2.getF());
                                        if (!linkedHashSetN0.contains(str2)) {
                                            linkedHashSetN0.add(str2);
                                        } else if (linkedHashSetN0.size() > 1) {
                                            linkedHashSetN0.remove(str2);
                                        }
                                        mutableState2.setValue(linkedHashSetN0);
                                        motoBudsPreferencesManager3.f().edit().putString("last_active_sound_ids", CollectionsKt.D(linkedHashSetN0, ",", null, null, null, 62)).apply();
                                    } else {
                                        MutableStateFlow mutableStateFlow = ambientSoundService3.x;
                                        LinkedHashSet linkedHashSetN1 = CollectionsKt.n0((Iterable) mutableStateFlow.getValue());
                                        if (!linkedHashSetN1.contains(str2)) {
                                            linkedHashSetN1.add(str2);
                                        } else if (linkedHashSetN1.size() > 1) {
                                            linkedHashSetN1.remove(str2);
                                            z = false;
                                        }
                                        mutableStateFlow.setValue(linkedHashSetN1);
                                        ambientSoundService3.c().f().edit().putString("last_active_sound_ids", CollectionsKt.D(linkedHashSetN1, ",", null, null, null, 62)).apply();
                                        if (((Boolean) ambientSoundService3.v.getValue()).booleanValue()) {
                                            if (!z) {
                                                ambientSoundService3.l(str2);
                                            } else {
                                                ambientSoundService3.j(str2, false);
                                            }
                                        }
                                    }
                                    break;
                                default:
                                    ((Function1) obj11).i(Long.valueOf((((long) ((MutableIntState) obj9).f()) * 60) + (((long) ((MutableIntState) obj10).f()) * 3600) + ((long) ((MutableIntState) mutableState2).f())));
                                    break;
                            }
                            return unit2;
                        }
                    };
                    composer4.C(objF4);
                } else {
                    final int i10 = 1;
                    final MutableState mutableIntState11 = mutableIntState3;
                    final Object mutableIntState12 = mutableIntState2;
                    objF4 = new Function0() { // from class: a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i11 = i10;
                            Unit unit2 = Unit.a;
                            MutableState mutableState2 = mutableIntState11;
                            Object obj9 = mutableIntState12;
                            Object obj10 = mutableIntState4;
                            Object obj11 = function5;
                            switch (i11) {
                                case 0:
                                    AmbientSoundService ambientSoundService3 = (AmbientSoundService) obj11;
                                    String str2 = ((AmbientSoundPreset) obj10).f;
                                    MotoBudsPreferencesManager motoBudsPreferencesManager3 = (MotoBudsPreferencesManager) obj9;
                                    boolean z = true;
                                    if (ambientSoundService3 == null) {
                                        LinkedHashSet linkedHashSetN0 = CollectionsKt.n0((Set) mutableState2.getF());
                                        if (!linkedHashSetN0.contains(str2)) {
                                            linkedHashSetN0.add(str2);
                                        } else if (linkedHashSetN0.size() > 1) {
                                            linkedHashSetN0.remove(str2);
                                        }
                                        mutableState2.setValue(linkedHashSetN0);
                                        motoBudsPreferencesManager3.f().edit().putString("last_active_sound_ids", CollectionsKt.D(linkedHashSetN0, ",", null, null, null, 62)).apply();
                                    } else {
                                        MutableStateFlow mutableStateFlow = ambientSoundService3.x;
                                        LinkedHashSet linkedHashSetN1 = CollectionsKt.n0((Iterable) mutableStateFlow.getValue());
                                        if (!linkedHashSetN1.contains(str2)) {
                                            linkedHashSetN1.add(str2);
                                        } else if (linkedHashSetN1.size() > 1) {
                                            linkedHashSetN1.remove(str2);
                                            z = false;
                                        }
                                        mutableStateFlow.setValue(linkedHashSetN1);
                                        ambientSoundService3.c().f().edit().putString("last_active_sound_ids", CollectionsKt.D(linkedHashSetN1, ",", null, null, null, 62)).apply();
                                        if (((Boolean) ambientSoundService3.v.getValue()).booleanValue()) {
                                            if (!z) {
                                                ambientSoundService3.l(str2);
                                            } else {
                                                ambientSoundService3.j(str2, false);
                                            }
                                        }
                                    }
                                    break;
                                default:
                                    ((Function1) obj11).i(Long.valueOf((((long) ((MutableIntState) obj9).f()) * 60) + (((long) ((MutableIntState) obj10).f()) * 3600) + ((long) ((MutableIntState) mutableState2).f())));
                                    break;
                            }
                            return unit2;
                        }
                    };
                    composer4.C(objF4);
                }
                composer4.G();
                ButtonKt.a((Function0) objF4, modifierC2, false, roundedCornerShapeA4, buttonColorsA2, null, null, null, null, ComposableSingletons$AmbientSoundFragmentKt.b, composer4, 805306368, 484);
                composer4.G();
                composer4.H();
                composer4.G();
                composer4.G();
                composer4.G();
                composer4.H();
                composer4.G();
                composer4.G();
                return unit;
        }
    }

    public /* synthetic */ w(EnumEntries enumEntries, Set set, long j, AmbientSoundService ambientSoundService, MotoBudsPreferencesManager motoBudsPreferencesManager, MutableState mutableState) {
        this.h = enumEntries;
        this.i = set;
        this.g = j;
        this.j = ambientSoundService;
        this.k = motoBudsPreferencesManager;
        this.l = mutableState;
    }
}
