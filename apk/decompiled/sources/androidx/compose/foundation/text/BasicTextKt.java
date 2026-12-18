package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.SelectionController;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import defpackage.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BasicTextKt {
    /* JADX WARN: Code duplicated, block: B:101:0x019d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0314 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:140:0x031e  */
    /* JADX WARN: Code duplicated, block: B:142:0x033b A[PHI: r2 r8 r9
  0x033b: PHI (r2v3 androidx.compose.foundation.text.modifiers.SelectionController) = 
  (r2v2 androidx.compose.foundation.text.modifiers.SelectionController)
  (r2v9 androidx.compose.foundation.text.modifiers.SelectionController)
 binds: [B:94:0x017c, B:157:0x033b] A[DONT_GENERATE, DONT_INLINE]
  0x033b: PHI (r8v5 java.util.Map) = (r8v4 java.util.Map), (r8v9 java.util.Map) binds: [B:94:0x017c, B:157:0x033b] A[DONT_GENERATE, DONT_INLINE]
  0x033b: PHI (r9v5 int) = (r9v4 int), (r9v8 int) binds: [B:94:0x017c, B:157:0x033b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:144:0x039e  */
    /* JADX WARN: Code duplicated, block: B:145:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:148:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:150:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:155:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:157:0x033b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x0103  */
    /* JADX WARN: Code duplicated, block: B:87:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0157  */
    /* JADX WARN: Code duplicated, block: B:92:0x016d  */
    /* JADX WARN: Code duplicated, block: B:95:0x017e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0185  */
    /* JADX WARN: Code duplicated, block: B:99:0x0191  */
    public static final void a(final AnnotatedString annotatedString, final Modifier modifier, final TextStyle textStyle, final Function1 function1, final int i, final boolean z, final int i2, int i3, Map map, Composer composer, final int i4, final int i5) {
        int i6;
        boolean z2;
        int i7;
        int i8;
        Map map2;
        final SelectionRegistrar selectionRegistrar;
        Composer$Companion$Empty$1 composer$Companion$Empty$1;
        boolean z3;
        SelectionController selectionController;
        List list;
        Map map3;
        int i9;
        int i10;
        final Function0 function0;
        Function2 function2;
        final int i11;
        final Map map4;
        int size;
        int i12;
        AnnotatedString.Range range;
        SelectionController selectionController2;
        SelectionController selectionController3;
        Pair pair;
        long j;
        long jLongValue;
        boolean zI;
        Object objF;
        RecomposeScopeImpl recomposeScopeImplV;
        ComposerImpl composerImplO = composer.o(-1064305212);
        if ((i4 & 14) == 0) {
            i6 = (composerImplO.I(annotatedString) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        Modifier modifier2 = modifier;
        if ((i4 & 112) == 0) {
            i6 |= composerImplO.I(modifier2) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i6 |= composerImplO.I(textStyle) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i6 |= composerImplO.k(function1) ? 2048 : 1024;
        }
        if ((57344 & i4) == 0) {
            i6 |= composerImplO.h(i) ? 16384 : 8192;
        }
        if ((458752 & i4) == 0) {
            z2 = z;
            i6 |= composerImplO.c(z2) ? 131072 : 65536;
        } else {
            z2 = z;
        }
        if ((3670016 & i4) == 0) {
            i6 |= composerImplO.h(i2) ? 1048576 : 524288;
        }
        int i13 = i5 & 128;
        if (i13 == 0) {
            if ((29360128 & i4) == 0) {
                i7 = i3;
                i6 |= composerImplO.h(i7) ? 8388608 : 4194304;
            }
            i8 = i5 & 256;
            if (i8 != 0) {
                i6 |= 33554432;
            }
            int i14 = i6 | 268435456;
            if ((i5 & 768) != 768 && (i14 & 1533916891) == 306783378 && composerImplO.r()) {
                composerImplO.v();
                i11 = i7;
                map4 = map;
            } else {
                if (i13 != 0) {
                    i7 = 1;
                }
                if (i8 != 0) {
                    map2 = EmptyMap.f;
                } else {
                    map2 = map;
                }
                HeightInLinesModifierKt.b(i7, i2);
                selectionRegistrar = (SelectionRegistrar) composerImplO.w(SelectionRegistrarKt.a);
                composerImplO.e(959242739);
                composer$Companion$Empty$1 = Composer.Companion.a;
                if (selectionRegistrar != null) {
                    j = ((TextSelectionColors) composerImplO.w(TextSelectionColorsKt.a)).b;
                    BasicTextKt$selectionIdSaver$1 basicTextKt$selectionIdSaver$1 = new BasicTextKt$selectionIdSaver$1(selectionRegistrar);
                    SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.a;
                    jLongValue = ((Number) RememberSaveableKt.b(new Object[]{selectionRegistrar}, new SaverKt$Saver$1(BasicTextKt$selectionIdSaver$2.g, basicTextKt$selectionIdSaver$1), new Function0<Long>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$selectionController$selectableId$2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Long.valueOf(selectionRegistrar.a());
                        }
                    }, composerImplO, 4)).longValue();
                    Long lValueOf = Long.valueOf(jLongValue);
                    Color color = new Color(j);
                    composerImplO.e(1618982084);
                    zI = composerImplO.I(lValueOf) | composerImplO.I(selectionRegistrar) | composerImplO.I(color);
                    objF = composerImplO.f();
                    if (zI || objF == composer$Companion$Empty$1) {
                        objF = new SelectionController(jLongValue, selectionRegistrar, j);
                        composerImplO.C(objF);
                    }
                    z3 = false;
                    composerImplO.T(false);
                    selectionController = (SelectionController) objF;
                } else {
                    z3 = false;
                    selectionController = null;
                }
                composerImplO.T(z3);
                Pair pair2 = AnnotatedStringResolveInlineContentKt.a;
                int length = annotatedString.f.length();
                list = annotatedString.i;
                if (list != null) {
                    size = list.size();
                    i12 = 0;
                    while (true) {
                        if (i12 < size) {
                            range = (AnnotatedString.Range) list.get(i12);
                            if (range.a instanceof String) {
                                selectionController3 = selectionController;
                                if ("androidx.compose.foundation.text.inlineContent".equals(range.d) || !AnnotatedStringKt.c(0, length, range.b, range.c)) {
                                    selectionController2 = selectionController3;
                                } else {
                                    composerImplO.e(959244221);
                                    if (map2 == null || map2.isEmpty()) {
                                        pair = AnnotatedStringResolveInlineContentKt.a;
                                    } else {
                                        List listD = annotatedString.d("androidx.compose.foundation.text.inlineContent", 0, annotatedString.f.length());
                                        ArrayList arrayList = new ArrayList();
                                        ArrayList arrayList2 = new ArrayList();
                                        int size2 = listD.size();
                                        int i15 = 0;
                                        while (i15 < size2) {
                                            AnnotatedString.Range range2 = (AnnotatedString.Range) listD.get(i15);
                                            Object obj = range2.a;
                                            List list2 = listD;
                                            int i16 = range2.c;
                                            int i17 = range2.b;
                                            if (((InlineTextContent) map2.get(obj)) != null) {
                                                arrayList.add(new AnnotatedString.Range(i17, i16, null));
                                                arrayList2.add(new AnnotatedString.Range(i17, i16, null));
                                            }
                                            i15++;
                                            listD = list2;
                                        }
                                        pair = new Pair(arrayList, arrayList2);
                                    }
                                    List list3 = (List) pair.f;
                                    List list4 = (List) pair.g;
                                    composerImplO.e(-492369756);
                                    Object objF2 = composerImplO.f();
                                    if (objF2 == composer$Companion$Empty$1) {
                                        objF2 = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
                                        composerImplO.C(objF2);
                                    }
                                    composerImplO.T(false);
                                    final MutableState mutableState = (MutableState) objF2;
                                    Modifier modifierB = GraphicsLayerModifierKt.b(modifier2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071);
                                    FontFamily.Resolver resolver = (FontFamily.Resolver) composerImplO.w(CompositionLocalsKt.h);
                                    composerImplO.e(-1870483601);
                                    boolean zI2 = composerImplO.I(mutableState);
                                    Object objF3 = composerImplO.f();
                                    if (zI2 || objF3 == composer$Companion$Empty$1) {
                                        objF3 = new Function1<List<? extends Rect>, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$3$1
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj2) {
                                                mutableState.setValue((List) obj2);
                                                return Unit.a;
                                            }
                                        };
                                        composerImplO.C(objF3);
                                    }
                                    composerImplO.T(false);
                                    boolean z4 = z2;
                                    map3 = map2;
                                    i9 = i7;
                                    Composer$Companion$Empty$1 composer$Companion$Empty$2 = composer$Companion$Empty$1;
                                    Modifier modifierC = c(modifierB, annotatedString, textStyle, function1, i, z4, i2, i9, resolver, list3, (Function1) objF3, selectionController3);
                                    composerImplO.e(-1870483406);
                                    boolean zI3 = composerImplO.I(mutableState);
                                    Object objF4 = composerImplO.f();
                                    if (zI3 || objF4 == composer$Companion$Empty$2) {
                                        objF4 = new Function0<List<? extends Rect>>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$4$1
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return (List) mutableState.getF();
                                            }
                                        };
                                        composerImplO.C(objF4);
                                    }
                                    composerImplO.T(false);
                                    TextMeasurePolicy textMeasurePolicy = new TextMeasurePolicy((Function0) objF4);
                                    composerImplO.e(-1323940314);
                                    int i18 = composerImplO.P;
                                    PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
                                    ComposeUiNode.b.getClass();
                                    Function0 function3 = ComposeUiNode.Companion.b;
                                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierC);
                                    composerImplO.q();
                                    if (composerImplO.O) {
                                        composerImplO.t(function3);
                                    } else {
                                        composerImplO.A();
                                    }
                                    Updater.a(composerImplO, textMeasurePolicy, ComposeUiNode.Companion.g);
                                    Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
                                    Function2 function4 = ComposeUiNode.Companion.j;
                                    if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i18))) {
                                        l.v(i18, composerImplO, i18, function4);
                                    }
                                    l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                                    AnnotatedStringResolveInlineContentKt.a(annotatedString, list4, composerImplO, (i14 & 14) | 64);
                                    l.z(composerImplO, false, true, false, false);
                                }
                            } else {
                                list = list;
                                map2 = map2;
                                i7 = i7;
                                composer$Companion$Empty$1 = composer$Companion$Empty$1;
                                selectionController2 = selectionController;
                            }
                            i12++;
                            modifier2 = modifier;
                            i7 = i7;
                            selectionController = selectionController2;
                            composer$Companion$Empty$1 = composer$Companion$Empty$1;
                            list = list;
                            map2 = map2;
                            z2 = z;
                        } else {
                            map3 = map2;
                            i9 = i7;
                            composerImplO.e(959243362);
                            Modifier modifierC2 = c(GraphicsLayerModifierKt.b(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), annotatedString, textStyle, function1, i, z, i2, i9, (FontFamily.Resolver) composerImplO.w(CompositionLocalsKt.h), null, null, selectionController);
                            EmptyMeasurePolicy emptyMeasurePolicy = EmptyMeasurePolicy.a;
                            composerImplO.e(544976794);
                            i10 = composerImplO.P;
                            Modifier modifierC3 = ComposedModifierKt.c(composerImplO, modifierC2);
                            PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                            ComposeUiNode.b.getClass();
                            function0 = ComposeUiNode.Companion.b;
                            composerImplO.e(1405779621);
                            composerImplO.q();
                            if (composerImplO.O) {
                                composerImplO.t(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText-RWo7tUw$$inlined$Layout$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return function0.invoke();
                                    }
                                });
                            } else {
                                composerImplO.A();
                            }
                            Updater.a(composerImplO, emptyMeasurePolicy, ComposeUiNode.Companion.g);
                            Updater.a(composerImplO, persistentCompositionLocalMapO2, ComposeUiNode.Companion.f);
                            Updater.a(composerImplO, modifierC3, ComposeUiNode.Companion.d);
                            function2 = ComposeUiNode.Companion.j;
                            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i10))) {
                                l.v(i10, composerImplO, i10, function2);
                            }
                            l.z(composerImplO, true, false, false, false);
                        }
                    }
                } else {
                    map3 = map2;
                    i9 = i7;
                    composerImplO.e(959243362);
                    Modifier modifierC4 = c(GraphicsLayerModifierKt.b(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), annotatedString, textStyle, function1, i, z, i2, i9, (FontFamily.Resolver) composerImplO.w(CompositionLocalsKt.h), null, null, selectionController);
                    EmptyMeasurePolicy emptyMeasurePolicy2 = EmptyMeasurePolicy.a;
                    composerImplO.e(544976794);
                    i10 = composerImplO.P;
                    Modifier modifierC5 = ComposedModifierKt.c(composerImplO, modifierC4);
                    PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
                    ComposeUiNode.b.getClass();
                    function0 = ComposeUiNode.Companion.b;
                    composerImplO.e(1405779621);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText-RWo7tUw$$inlined$Layout$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return function0.invoke();
                            }
                        });
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, emptyMeasurePolicy2, ComposeUiNode.Companion.g);
                    Updater.a(composerImplO, persistentCompositionLocalMapO3, ComposeUiNode.Companion.f);
                    Updater.a(composerImplO, modifierC5, ComposeUiNode.Companion.d);
                    function2 = ComposeUiNode.Companion.j;
                    if (composerImplO.O) {
                        l.v(i10, composerImplO, i10, function2);
                    } else {
                        l.v(i10, composerImplO, i10, function2);
                    }
                    l.z(composerImplO, true, false, false, false);
                }
                i11 = i9;
                map4 = map3;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Number) obj3).intValue();
                        BasicTextKt.a(annotatedString, modifier, textStyle, function1, i, z, i2, i11, map4, (Composer) obj2, RecomposeScopeImplKt.a(i4 | 1), i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 12582912;
        i7 = i3;
        i8 = i5 & 256;
        if (i8 != 0) {
            i6 |= 33554432;
        }
        int i19 = i6 | 268435456;
        if ((i5 & 768) != 768) {
            if (i13 != 0) {
                i7 = 1;
            }
            if (i8 != 0) {
                map2 = EmptyMap.f;
            } else {
                map2 = map;
            }
            HeightInLinesModifierKt.b(i7, i2);
            selectionRegistrar = (SelectionRegistrar) composerImplO.w(SelectionRegistrarKt.a);
            composerImplO.e(959242739);
            composer$Companion$Empty$1 = Composer.Companion.a;
            if (selectionRegistrar != null) {
                j = ((TextSelectionColors) composerImplO.w(TextSelectionColorsKt.a)).b;
                BasicTextKt$selectionIdSaver$1 basicTextKt$selectionIdSaver$2 = new BasicTextKt$selectionIdSaver$1(selectionRegistrar);
                SaverKt$Saver$1 saverKt$Saver$2 = SaverKt.a;
                jLongValue = ((Number) RememberSaveableKt.b(new Object[]{selectionRegistrar}, new SaverKt$Saver$1(BasicTextKt$selectionIdSaver$2.g, basicTextKt$selectionIdSaver$2), new Function0<Long>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$selectionController$selectableId$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Long.valueOf(selectionRegistrar.a());
                    }
                }, composerImplO, 4)).longValue();
                Long lValueOf2 = Long.valueOf(jLongValue);
                Color color2 = new Color(j);
                composerImplO.e(1618982084);
                zI = composerImplO.I(lValueOf2) | composerImplO.I(selectionRegistrar) | composerImplO.I(color2);
                objF = composerImplO.f();
                if (zI) {
                    objF = new SelectionController(jLongValue, selectionRegistrar, j);
                    composerImplO.C(objF);
                } else {
                    objF = new SelectionController(jLongValue, selectionRegistrar, j);
                    composerImplO.C(objF);
                }
                z3 = false;
                composerImplO.T(false);
                selectionController = (SelectionController) objF;
            } else {
                z3 = false;
                selectionController = null;
            }
            composerImplO.T(z3);
            Pair pair3 = AnnotatedStringResolveInlineContentKt.a;
            int length2 = annotatedString.f.length();
            list = annotatedString.i;
            if (list != null) {
                size = list.size();
                i12 = 0;
                while (true) {
                    if (i12 < size) {
                        range = (AnnotatedString.Range) list.get(i12);
                        if (range.a instanceof String) {
                            selectionController3 = selectionController;
                            if ("androidx.compose.foundation.text.inlineContent".equals(range.d)) {
                            }
                            selectionController2 = selectionController3;
                        } else {
                            list = list;
                            map2 = map2;
                            i7 = i7;
                            composer$Companion$Empty$1 = composer$Companion$Empty$1;
                            selectionController2 = selectionController;
                        }
                        i12++;
                        modifier2 = modifier;
                        i7 = i7;
                        selectionController = selectionController2;
                        composer$Companion$Empty$1 = composer$Companion$Empty$1;
                        list = list;
                        map2 = map2;
                        z2 = z;
                    } else {
                        map3 = map2;
                        i9 = i7;
                        composerImplO.e(959243362);
                        Modifier modifierC6 = c(GraphicsLayerModifierKt.b(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), annotatedString, textStyle, function1, i, z, i2, i9, (FontFamily.Resolver) composerImplO.w(CompositionLocalsKt.h), null, null, selectionController);
                        EmptyMeasurePolicy emptyMeasurePolicy3 = EmptyMeasurePolicy.a;
                        composerImplO.e(544976794);
                        i10 = composerImplO.P;
                        Modifier modifierC7 = ComposedModifierKt.c(composerImplO, modifierC6);
                        PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
                        ComposeUiNode.b.getClass();
                        function0 = ComposeUiNode.Companion.b;
                        composerImplO.e(1405779621);
                        composerImplO.q();
                        if (composerImplO.O) {
                            composerImplO.t(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText-RWo7tUw$$inlined$Layout$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return function0.invoke();
                                }
                            });
                        } else {
                            composerImplO.A();
                        }
                        Updater.a(composerImplO, emptyMeasurePolicy3, ComposeUiNode.Companion.g);
                        Updater.a(composerImplO, persistentCompositionLocalMapO4, ComposeUiNode.Companion.f);
                        Updater.a(composerImplO, modifierC7, ComposeUiNode.Companion.d);
                        function2 = ComposeUiNode.Companion.j;
                        if (composerImplO.O) {
                            l.v(i10, composerImplO, i10, function2);
                        } else {
                            l.v(i10, composerImplO, i10, function2);
                        }
                        l.z(composerImplO, true, false, false, false);
                    }
                }
            } else {
                map3 = map2;
                i9 = i7;
                composerImplO.e(959243362);
                Modifier modifierC8 = c(GraphicsLayerModifierKt.b(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), annotatedString, textStyle, function1, i, z, i2, i9, (FontFamily.Resolver) composerImplO.w(CompositionLocalsKt.h), null, null, selectionController);
                EmptyMeasurePolicy emptyMeasurePolicy4 = EmptyMeasurePolicy.a;
                composerImplO.e(544976794);
                i10 = composerImplO.P;
                Modifier modifierC9 = ComposedModifierKt.c(composerImplO, modifierC8);
                PersistentCompositionLocalMap persistentCompositionLocalMapO5 = composerImplO.O();
                ComposeUiNode.b.getClass();
                function0 = ComposeUiNode.Companion.b;
                composerImplO.e(1405779621);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText-RWo7tUw$$inlined$Layout$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return function0.invoke();
                        }
                    });
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, emptyMeasurePolicy4, ComposeUiNode.Companion.g);
                Updater.a(composerImplO, persistentCompositionLocalMapO5, ComposeUiNode.Companion.f);
                Updater.a(composerImplO, modifierC9, ComposeUiNode.Companion.d);
                function2 = ComposeUiNode.Companion.j;
                if (composerImplO.O) {
                    l.v(i10, composerImplO, i10, function2);
                } else {
                    l.v(i10, composerImplO, i10, function2);
                }
                l.z(composerImplO, true, false, false, false);
            }
            i11 = i9;
            map4 = map3;
        } else {
            if (i13 != 0) {
                i7 = 1;
            }
            if (i8 != 0) {
                map2 = EmptyMap.f;
            } else {
                map2 = map;
            }
            HeightInLinesModifierKt.b(i7, i2);
            selectionRegistrar = (SelectionRegistrar) composerImplO.w(SelectionRegistrarKt.a);
            composerImplO.e(959242739);
            composer$Companion$Empty$1 = Composer.Companion.a;
            if (selectionRegistrar != null) {
                j = ((TextSelectionColors) composerImplO.w(TextSelectionColorsKt.a)).b;
                BasicTextKt$selectionIdSaver$1 basicTextKt$selectionIdSaver$3 = new BasicTextKt$selectionIdSaver$1(selectionRegistrar);
                SaverKt$Saver$1 saverKt$Saver$3 = SaverKt.a;
                jLongValue = ((Number) RememberSaveableKt.b(new Object[]{selectionRegistrar}, new SaverKt$Saver$1(BasicTextKt$selectionIdSaver$2.g, basicTextKt$selectionIdSaver$3), new Function0<Long>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$selectionController$selectableId$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Long.valueOf(selectionRegistrar.a());
                    }
                }, composerImplO, 4)).longValue();
                Long lValueOf3 = Long.valueOf(jLongValue);
                Color color3 = new Color(j);
                composerImplO.e(1618982084);
                zI = composerImplO.I(lValueOf3) | composerImplO.I(selectionRegistrar) | composerImplO.I(color3);
                objF = composerImplO.f();
                if (zI) {
                    objF = new SelectionController(jLongValue, selectionRegistrar, j);
                    composerImplO.C(objF);
                } else {
                    objF = new SelectionController(jLongValue, selectionRegistrar, j);
                    composerImplO.C(objF);
                }
                z3 = false;
                composerImplO.T(false);
                selectionController = (SelectionController) objF;
            } else {
                z3 = false;
                selectionController = null;
            }
            composerImplO.T(z3);
            Pair pair4 = AnnotatedStringResolveInlineContentKt.a;
            int length3 = annotatedString.f.length();
            list = annotatedString.i;
            if (list != null) {
                size = list.size();
                i12 = 0;
                while (true) {
                    if (i12 < size) {
                        range = (AnnotatedString.Range) list.get(i12);
                        if (range.a instanceof String) {
                            selectionController3 = selectionController;
                            if ("androidx.compose.foundation.text.inlineContent".equals(range.d)) {
                            }
                            selectionController2 = selectionController3;
                        } else {
                            list = list;
                            map2 = map2;
                            i7 = i7;
                            composer$Companion$Empty$1 = composer$Companion$Empty$1;
                            selectionController2 = selectionController;
                        }
                        i12++;
                        modifier2 = modifier;
                        i7 = i7;
                        selectionController = selectionController2;
                        composer$Companion$Empty$1 = composer$Companion$Empty$1;
                        list = list;
                        map2 = map2;
                        z2 = z;
                    } else {
                        map3 = map2;
                        i9 = i7;
                        composerImplO.e(959243362);
                        Modifier modifierC10 = c(GraphicsLayerModifierKt.b(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), annotatedString, textStyle, function1, i, z, i2, i9, (FontFamily.Resolver) composerImplO.w(CompositionLocalsKt.h), null, null, selectionController);
                        EmptyMeasurePolicy emptyMeasurePolicy5 = EmptyMeasurePolicy.a;
                        composerImplO.e(544976794);
                        i10 = composerImplO.P;
                        Modifier modifierC11 = ComposedModifierKt.c(composerImplO, modifierC10);
                        PersistentCompositionLocalMap persistentCompositionLocalMapO6 = composerImplO.O();
                        ComposeUiNode.b.getClass();
                        function0 = ComposeUiNode.Companion.b;
                        composerImplO.e(1405779621);
                        composerImplO.q();
                        if (composerImplO.O) {
                            composerImplO.t(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText-RWo7tUw$$inlined$Layout$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return function0.invoke();
                                }
                            });
                        } else {
                            composerImplO.A();
                        }
                        Updater.a(composerImplO, emptyMeasurePolicy5, ComposeUiNode.Companion.g);
                        Updater.a(composerImplO, persistentCompositionLocalMapO6, ComposeUiNode.Companion.f);
                        Updater.a(composerImplO, modifierC11, ComposeUiNode.Companion.d);
                        function2 = ComposeUiNode.Companion.j;
                        if (composerImplO.O) {
                            l.v(i10, composerImplO, i10, function2);
                        } else {
                            l.v(i10, composerImplO, i10, function2);
                        }
                        l.z(composerImplO, true, false, false, false);
                    }
                }
            } else {
                map3 = map2;
                i9 = i7;
                composerImplO.e(959243362);
                Modifier modifierC12 = c(GraphicsLayerModifierKt.b(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), annotatedString, textStyle, function1, i, z, i2, i9, (FontFamily.Resolver) composerImplO.w(CompositionLocalsKt.h), null, null, selectionController);
                EmptyMeasurePolicy emptyMeasurePolicy6 = EmptyMeasurePolicy.a;
                composerImplO.e(544976794);
                i10 = composerImplO.P;
                Modifier modifierC13 = ComposedModifierKt.c(composerImplO, modifierC12);
                PersistentCompositionLocalMap persistentCompositionLocalMapO7 = composerImplO.O();
                ComposeUiNode.b.getClass();
                function0 = ComposeUiNode.Companion.b;
                composerImplO.e(1405779621);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText-RWo7tUw$$inlined$Layout$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return function0.invoke();
                        }
                    });
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, emptyMeasurePolicy6, ComposeUiNode.Companion.g);
                Updater.a(composerImplO, persistentCompositionLocalMapO7, ComposeUiNode.Companion.f);
                Updater.a(composerImplO, modifierC13, ComposeUiNode.Companion.d);
                function2 = ComposeUiNode.Companion.j;
                if (composerImplO.O) {
                    l.v(i10, composerImplO, i10, function2);
                } else {
                    l.v(i10, composerImplO, i10, function2);
                }
                l.z(composerImplO, true, false, false, false);
            }
            i11 = i9;
            map4 = map3;
        }
        recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    BasicTextKt.a(annotatedString, modifier, textStyle, function1, i, z, i2, i11, map4, (Composer) obj2, RecomposeScopeImplKt.a(i4 | 1), i5);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final String str, final Modifier modifier, final TextStyle textStyle, final Function1 function1, final int i, final boolean z, final int i2, final int i3, Composer composer, final int i4) {
        int i5;
        TextStyle textStyle2;
        int i6;
        boolean z2;
        boolean z3;
        SelectionController selectionController;
        boolean z4;
        Modifier modifierC;
        ComposerImpl composerImplO = composer.o(-1186827822);
        if ((i4 & 14) == 0) {
            i5 = (composerImplO.I(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 112) == 0) {
            i5 |= composerImplO.I(modifier) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            textStyle2 = textStyle;
            i5 |= composerImplO.I(textStyle2) ? 256 : 128;
        } else {
            textStyle2 = textStyle;
        }
        if ((i4 & 7168) == 0) {
            i5 |= composerImplO.k(function1) ? 2048 : 1024;
        }
        if ((57344 & i4) == 0) {
            i6 = i;
            i5 |= composerImplO.h(i6) ? 16384 : 8192;
        } else {
            i6 = i;
        }
        if ((458752 & i4) == 0) {
            z2 = z;
            i5 |= composerImplO.c(z2) ? 131072 : 65536;
        } else {
            z2 = z;
        }
        if ((3670016 & i4) == 0) {
            i5 |= composerImplO.h(i2) ? 1048576 : 524288;
        }
        if ((29360128 & i4) == 0) {
            i5 |= composerImplO.h(i3) ? 8388608 : 4194304;
        }
        if (((i5 | 33554432) & 191739611) == 38347922 && composerImplO.r()) {
            composerImplO.v();
        } else {
            HeightInLinesModifierKt.b(i3, i2);
            final SelectionRegistrar selectionRegistrar = (SelectionRegistrar) composerImplO.w(SelectionRegistrarKt.a);
            composerImplO.e(959238528);
            if (selectionRegistrar != null) {
                long j = ((TextSelectionColors) composerImplO.w(TextSelectionColorsKt.a)).b;
                BasicTextKt$selectionIdSaver$1 basicTextKt$selectionIdSaver$1 = new BasicTextKt$selectionIdSaver$1(selectionRegistrar);
                SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.a;
                long jLongValue = ((Number) RememberSaveableKt.b(new Object[]{selectionRegistrar}, new SaverKt$Saver$1(BasicTextKt$selectionIdSaver$2.g, basicTextKt$selectionIdSaver$1), new Function0<Long>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$selectionController$selectableId$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Long.valueOf(selectionRegistrar.a());
                    }
                }, composerImplO, 4)).longValue();
                Long lValueOf = Long.valueOf(jLongValue);
                Color color = new Color(j);
                composerImplO.e(1618982084);
                boolean zI = composerImplO.I(lValueOf) | composerImplO.I(selectionRegistrar) | composerImplO.I(color);
                Object objF = composerImplO.f();
                if (zI || objF == Composer.Companion.a) {
                    SelectionController selectionController2 = new SelectionController(jLongValue, selectionRegistrar, j);
                    composerImplO.C(selectionController2);
                    objF = selectionController2;
                }
                z3 = false;
                composerImplO.T(false);
                selectionController = (SelectionController) objF;
            } else {
                z3 = false;
                selectionController = null;
            }
            composerImplO.T(z3);
            if (selectionController == null && function1 == null) {
                composerImplO.e(959239868);
                modifierC = GraphicsLayerModifierKt.b(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071).K(new TextStringSimpleElement(str, textStyle2, (FontFamily.Resolver) composerImplO.w(CompositionLocalsKt.h), i6, z2, i2, i3));
                composerImplO.T(false);
                z4 = false;
            } else {
                composerImplO.e(959239198);
                z4 = false;
                modifierC = c(GraphicsLayerModifierKt.b(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new AnnotatedString(6, str, null), textStyle, function1, i, z, i2, i3, (FontFamily.Resolver) composerImplO.w(CompositionLocalsKt.h), null, null, selectionController);
                composerImplO.T(false);
            }
            EmptyMeasurePolicy emptyMeasurePolicy = EmptyMeasurePolicy.a;
            composerImplO.e(544976794);
            int i7 = composerImplO.P;
            Modifier modifierC2 = ComposedModifierKt.c(composerImplO, modifierC);
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            final Function0 function0 = ComposeUiNode.Companion.b;
            composerImplO.e(1405779621);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText-VhcvRP8$$inlined$Layout$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return function0.invoke();
                    }
                });
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, emptyMeasurePolicy, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Updater.a(composerImplO, modifierC2, ComposeUiNode.Companion.d);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i7))) {
                l.v(i7, composerImplO, i7, function2);
            }
            composerImplO.T(true);
            composerImplO.T(z4);
            composerImplO.T(z4);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    BasicTextKt.b(str, modifier, textStyle, function1, i, z, i2, i3, (Composer) obj, RecomposeScopeImplKt.a(i4 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final Modifier c(Modifier modifier, AnnotatedString annotatedString, TextStyle textStyle, Function1 function1, int i, boolean z, int i2, int i3, FontFamily.Resolver resolver, List list, Function1 function2, SelectionController selectionController) {
        if (selectionController == null) {
            return modifier.K(Modifier.Companion.f).K(new TextAnnotatedStringElement(annotatedString, textStyle, resolver, function1, i, z, i2, i3, list, function2));
        }
        return modifier.K(selectionController.k).K(new SelectableTextAnnotatedStringElement(annotatedString, textStyle, resolver, function1, i, z, i2, i3, list, function2, selectionController));
    }
}
