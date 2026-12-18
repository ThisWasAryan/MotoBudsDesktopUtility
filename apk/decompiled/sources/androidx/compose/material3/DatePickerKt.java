package androidx.compose.material3;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$SpaceEvenly$1;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListScope$items$1;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.filled.ArrowDropDownKt;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002¨\u0006\u0002²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "yearPickerVisible", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DatePickerKt {
    public static final float a = 16.0f;

    public static final void a(final Function2 function2, final long j, final long j2, final float f, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(-996037719);
        int i3 = i & 6;
        Modifier modifierB = Modifier.Companion.f;
        if (i3 == 0) {
            i2 = (composerImplO.I(modifierB) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.k(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.i(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.i(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.g(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImplO.r()) {
            composerImplO.v();
        } else {
            if (function2 != null) {
                modifierB = SizeKt.b(modifierB, f, 1);
            }
            Modifier modifierK = SizeKt.a.K(modifierB);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.g, Alignment.Companion.k, composerImplO);
            composerImplO.e(-1323940314);
            int i4 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierK);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function3 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i4))) {
                l.v(i4, composerImplO, i4, function3);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            composerImplO.e(1127544336);
            if (function2 != null) {
                ProvideContentColorTextStyleKt.a(j, TypographyKt.a(MaterialTheme.b(composerImplO), TypographyKeyTokens.i), ComposableLambdaKt.b(composerImplO, 1936268514, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerHeader$1$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            composer2.e(733328855);
                            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.f, false, composer2);
                            composer2.e(-1323940314);
                            int p = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                            ComposeUiNode.b.getClass();
                            Function0 function1 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(Modifier.Companion.f);
                            if (composer2.s() == null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer2.q();
                            if (composer2.getO()) {
                                composer2.t(function1);
                            } else {
                                composer2.A();
                            }
                            Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                            Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                            Function2 function4 = ComposeUiNode.Companion.j;
                            if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                e3.t(p, composer2, p, function4);
                            }
                            e3.w(composer2, composableLambdaImplC2, composer2, 0, 2058660585);
                            function2.invoke(composer2, 0);
                            composer2.G();
                            composer2.H();
                            composer2.G();
                            composer2.G();
                        }
                        return Unit.a;
                    }
                }), composerImplO, ((i2 >> 6) & 14) | 384);
            }
            composerImplO.T(false);
            CompositionLocalKt.a(ContentColorKt.a.b(new Color(j2)), composableLambdaImpl, composerImplO, (i2 >> 12) & 112);
            l.z(composerImplO, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerHeader$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DatePickerKt.a(function2, j, j2, f, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final boolean z, final Function0 function0, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final String str, final DatePickerColors datePickerColors, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        boolean z6;
        State stateJ;
        boolean z7;
        State stateA;
        ComposerImpl composerImplO = composer.o(-1434777861);
        int i2 = i | (composerImplO.c(z) ? 32 : 16) | (composerImplO.k(function0) ? 256 : 128) | (composerImplO.c(z2) ? 2048 : 1024) | (composerImplO.c(z3) ? 16384 : 8192) | (composerImplO.c(z4) ? 131072 : 65536) | (composerImplO.c(z5) ? 1048576 : 524288) | (composerImplO.I(str) ? 8388608 : 4194304) | (composerImplO.I(datePickerColors) ? 67108864 : 33554432);
        if ((306783379 & i2) == 306783378 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(1664739143);
            boolean z8 = (29360128 & i2) == 8388608;
            Object objF = composerImplO.f();
            if (z8 || objF == Composer.Companion.a) {
                objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Day$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                        AnnotatedString annotatedString = new AnnotatedString(6, str, null);
                        KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
                        semanticsPropertyReceiver.b(SemanticsProperties.u, CollectionsKt.G(annotatedString));
                        SemanticsPropertiesKt.q(semanticsPropertyReceiver, 0);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            Modifier modifierB = SemanticsModifierKt.b(Modifier.Companion.f, true, (Function1) objF);
            Shape shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
            int i3 = i2 >> 3;
            datePickerColors.getClass();
            composerImplO.e(-1240482658);
            long j = z ? 0L : Color.f;
            if (z2) {
                composerImplO.e(1577421952);
                z6 = false;
                stateJ = SingleValueAnimationKt.a(j, AnimationSpecKt.d(100, 0, null, 6), composerImplO, 0);
                composerImplO.T(false);
            } else {
                z6 = false;
                composerImplO.e(1577422116);
                stateJ = SnapshotStateKt.j(new Color(j), composerImplO);
                composerImplO.T(false);
            }
            composerImplO.T(z6);
            long j2 = ((Color) stateJ.getF()).a;
            composerImplO.e(-1233694918);
            if (z5) {
                composerImplO.e(379022200);
                MutableState mutableStateJ = SnapshotStateKt.j(new Color(0L), composerImplO);
                composerImplO.T(false);
                stateA = mutableStateJ;
                z7 = false;
            } else {
                z7 = false;
                composerImplO.e(379022258);
                stateA = SingleValueAnimationKt.a(0L, AnimationSpecKt.d(100, 0, null, 6), composerImplO, 0);
                composerImplO.T(false);
            }
            composerImplO.T(z7);
            SurfaceKt.b(z, function0, modifierB, z3, shapeA, j2, ((Color) stateA.getF()).a, 0.0f, 0.0f, (!z4 || z) ? null : BorderStrokeKt.a(1.0f, 0L), null, ComposableLambdaKt.b(composerImplO, -2031780827, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Day$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        Modifier modifierH = SizeKt.h(Modifier.Companion.f, 40.0f, 40.0f);
                        composer2.e(733328855);
                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function1 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierH);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function1);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function2 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function2);
                        }
                        e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                        composableLambdaImpl.invoke(composer2, 0);
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                    }
                    return Unit.a;
                }
            }), composerImplO, i3 & 7294, 1408);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(z, function0, z2, z3, z4, z5, str, datePickerColors, composableLambdaImpl, i) { // from class: androidx.compose.material3.DatePickerKt$Day$3
                public final /* synthetic */ boolean g;
                public final /* synthetic */ Function0 h;
                public final /* synthetic */ boolean i;
                public final /* synthetic */ boolean j;
                public final /* synthetic */ boolean k;
                public final /* synthetic */ boolean l;
                public final /* synthetic */ String m;
                public final /* synthetic */ DatePickerColors n;
                public final /* synthetic */ ComposableLambdaImpl o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(805306375);
                    DatePickerKt.b(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(LazyListState lazyListState, final Long l, final Function1 function1, final Function1 function2, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Long l2;
        Object datePickerKt$HorizontalMonthsList$2$1;
        final LazyListState lazyListState2 = lazyListState;
        ComposerImpl composerImplO = composer.o(-1994757941);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(lazyListState2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            l2 = l;
            i2 |= composerImplO.I(l2) ? 32 : 16;
        } else {
            l2 = l;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.k(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.k(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.k(calendarModel) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= (2097152 & i) == 0 ? composerImplO.I(datePickerFormatter) : composerImplO.k(datePickerFormatter) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImplO.I(selectableDates) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerImplO.I(datePickerColors) ? 67108864 : 33554432;
        }
        if ((38347923 & i2) == 38347922 && composerImplO.r()) {
            composerImplO.v();
        } else {
            final CalendarDate calendarDateH = calendarModel.h();
            composerImplO.e(1346192500);
            boolean zI = composerImplO.I(intRange);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF == composer$Companion$Empty$1) {
                objF = calendarModel.e(intRange.f, 1);
                composerImplO.C(objF);
            }
            final CalendarMonth calendarMonth = (CalendarMonth) objF;
            composerImplO.T(false);
            int i3 = i2;
            final Long l3 = l2;
            TextKt.a(TypographyKt.a(MaterialTheme.b(composerImplO), TypographyKeyTokens.f), ComposableLambdaKt.b(composerImplO, 1504086906, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1

                /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                    public static final AnonymousClass1 g = new AnonymousClass1(1);

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class C00441 extends Lambda implements Function0<Float> {
                        public static final C00441 g = new C00441(0);

                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Object invoke() {
                            return Float.valueOf(0.0f);
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass2 extends Lambda implements Function0<Float> {
                        public static final AnonymousClass2 g = new AnonymousClass2(0);

                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Object invoke() {
                            return Float.valueOf(0.0f);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        SemanticsPropertiesKt.l((SemanticsPropertyReceiver) obj, new ScrollAxisRange(C00441.g, AnonymousClass2.g, false));
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        Modifier modifierB = SemanticsModifierKt.b(Modifier.Companion.f, false, AnonymousClass1.g);
                        int i4 = DatePickerDefaults.a;
                        composer2.e(-2036003494);
                        DecayAnimationSpec decayAnimationSpecB = DecayAnimationSpecKt.b();
                        Density density = (Density) composer2.w(CompositionLocalsKt.e);
                        composer2.e(-1872611444);
                        boolean zI2 = composer2.I(density);
                        Object objF2 = composer2.f();
                        Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
                        LazyListState lazyListState3 = lazyListState2;
                        if (zI2 || objF2 == composer$Companion$Empty$2) {
                            objF2 = new SnapFlingBehavior(lazyListState3, decayAnimationSpecB, AnimationSpecKt.c(5, null), density);
                            composer2.C(objF2);
                        }
                        SnapFlingBehavior snapFlingBehavior = (SnapFlingBehavior) objF2;
                        composer2.G();
                        composer2.G();
                        composer2.e(1286688325);
                        boolean zK = composer2.k(intRange) | composer2.k(calendarModel) | composer2.I(calendarMonth) | composer2.I(function1) | composer2.I(calendarDateH) | composer2.I(l3) | composer2.k(datePickerFormatter) | composer2.I(selectableDates) | composer2.I(datePickerColors);
                        Object objF3 = composer2.f();
                        if (zK || objF3 == composer$Companion$Empty$2) {
                            final IntRange intRange2 = intRange;
                            final CalendarModel calendarModel2 = calendarModel;
                            final CalendarMonth calendarMonth2 = calendarMonth;
                            final Function1 function3 = function1;
                            final CalendarDate calendarDate = calendarDateH;
                            final Long l4 = l3;
                            final DatePickerFormatter datePickerFormatter2 = datePickerFormatter;
                            final SelectableDates selectableDates2 = selectableDates;
                            final DatePickerColors datePickerColors2 = datePickerColors;
                            Function1<LazyListScope, Unit> function4 = new Function1<LazyListScope, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj3) {
                                    float f = DatePickerKt.a;
                                    IntRange intRange3 = intRange2;
                                    int i5 = ((intRange3.g - intRange3.f) + 1) * 12;
                                    final SelectableDates selectableDates3 = selectableDates2;
                                    final DatePickerColors datePickerColors3 = datePickerColors2;
                                    final CalendarModel calendarModel3 = calendarModel2;
                                    final CalendarMonth calendarMonth3 = calendarMonth2;
                                    final Function1 function5 = function3;
                                    final CalendarDate calendarDate2 = calendarDate;
                                    final Long l5 = l4;
                                    final DatePickerFormatter datePickerFormatter3 = datePickerFormatter2;
                                    ((LazyListScope) obj3).b(i5, LazyListScope$items$1.g, new ComposableLambdaImpl(1137566309, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1$2$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(4);
                                        }

                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object k(Object obj4, Object obj5, Object obj6, Object obj7) {
                                            int i6;
                                            LazyItemScope lazyItemScope = (LazyItemScope) obj4;
                                            int iIntValue = ((Number) obj5).intValue();
                                            Composer composer3 = (Composer) obj6;
                                            int iIntValue2 = ((Number) obj7).intValue();
                                            if ((iIntValue2 & 6) == 0) {
                                                i6 = (composer3.I(lazyItemScope) ? 4 : 2) | iIntValue2;
                                            } else {
                                                i6 = iIntValue2;
                                            }
                                            if ((iIntValue2 & 48) == 0) {
                                                i6 |= composer3.h(iIntValue) ? 32 : 16;
                                            }
                                            if ((i6 & 147) == 146 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                CalendarMonth calendarMonthK = calendarModel3.k(calendarMonth3, iIntValue);
                                                Modifier modifierA = lazyItemScope.a();
                                                composer3.e(733328855);
                                                MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer3);
                                                composer3.e(-1323940314);
                                                int p = composer3.getP();
                                                PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                                ComposeUiNode.b.getClass();
                                                Function0 function0 = ComposeUiNode.Companion.b;
                                                ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                                                if (composer3.s() == null) {
                                                    ComposablesKt.b();
                                                    throw null;
                                                }
                                                composer3.q();
                                                if (composer3.getO()) {
                                                    composer3.t(function0);
                                                } else {
                                                    composer3.A();
                                                }
                                                Updater.a(composer3, measurePolicyC, ComposeUiNode.Companion.g);
                                                Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                                Function2 function6 = ComposeUiNode.Companion.j;
                                                if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                                    e3.t(p, composer3, p, function6);
                                                }
                                                l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                                DatePickerKt.d(calendarMonthK, function5, calendarDate2.i, l5, null, null, datePickerFormatter3, selectableDates3, datePickerColors3, composer3, 221184);
                                                e3.v(composer3);
                                            }
                                            return Unit.a;
                                        }
                                    }, true));
                                    return Unit.a;
                                }
                            };
                            composer2.C(function4);
                            objF3 = function4;
                        }
                        composer2.G();
                        LazyDslKt.b(modifierB, lazyListState3, null, false, null, null, snapFlingBehavior, false, (Function1) objF3, composer2, 0, 188);
                    }
                    return Unit.a;
                }
            }), composerImplO, 48);
            composerImplO.e(1346194369);
            boolean zK = ((i3 & 14) == 4) | ((i3 & 7168) == 2048) | composerImplO.k(calendarModel) | composerImplO.k(intRange);
            Object objF2 = composerImplO.f();
            if (zK || objF2 == composer$Companion$Empty$1) {
                lazyListState2 = lazyListState;
                datePickerKt$HorizontalMonthsList$2$1 = new DatePickerKt$HorizontalMonthsList$2$1(lazyListState2, function2, calendarModel, intRange, null);
                composerImplO.C(datePickerKt$HorizontalMonthsList$2$1);
            } else {
                datePickerKt$HorizontalMonthsList$2$1 = objF2;
                lazyListState2 = lazyListState;
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, lazyListState2, (Function2) datePickerKt$HorizontalMonthsList$2$1);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DatePickerKt.c(lazyListState2, l, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0285  */
    public static final void d(final CalendarMonth calendarMonth, final Function1 function1, final long j, final Long l, final Long l2, final SelectedRangeInfo selectedRangeInfo, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        boolean z;
        Modifier modifierD;
        ComposerImpl composerImpl;
        ComposerImpl composerImpl2;
        Modifier.Companion companion;
        boolean z2;
        boolean zBooleanValue;
        boolean z3;
        boolean z4;
        boolean z5;
        CalendarMonth calendarMonth2 = calendarMonth;
        DatePickerFormatter datePickerFormatter2 = datePickerFormatter;
        final DatePickerColors datePickerColors2 = datePickerColors;
        Integer num = 0;
        ComposerImpl composerImplO = composer.o(-1912870997);
        int i2 = (composerImplO.I(calendarMonth2) ? 4 : 2) | i | (composerImplO.k(function1) ? 32 : 16) | (composerImplO.i(j) ? 256 : 128) | (composerImplO.I(l) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i2 |= composerImplO.I(l2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.I(selectedRangeInfo) ? 131072 : 65536;
        }
        int i3 = i2 | (composerImplO.I(datePickerFormatter2) ? 1048576 : 524288) | (composerImplO.I(selectableDates) ? 8388608 : 4194304) | (composerImplO.I(datePickerColors2) ? 67108864 : 33554432);
        if ((i3 & 38347923) == 38347922 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
        } else {
            composerImplO.e(-2019459922);
            Modifier.Companion companion2 = Modifier.Companion.f;
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (selectedRangeInfo != null) {
                composerImplO.e(-2019459855);
                boolean z6 = ((i3 & 458752) == 131072) | ((i3 & 234881024) == 67108864);
                Object objF = composerImplO.f();
                if (z6 || objF == composer$Companion$Empty$1) {
                    objF = new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$rangeSelectionDrawModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
                            datePickerColors2.getClass();
                            PaddingValuesImpl paddingValuesImpl = DateRangePickerKt.a;
                            float f = DatePickerKt.a;
                            float fG0 = contentDrawScope.G0(48.0f);
                            float fG1 = contentDrawScope.G0(48.0f);
                            float fG2 = contentDrawScope.G0(40.0f);
                            float f2 = (fG1 - fG2) / 2.0f;
                            float fD = (Size.d(contentDrawScope.t()) - (7.0f * fG0)) / 7.0f;
                            SelectedRangeInfo selectedRangeInfo2 = selectedRangeInfo;
                            long j2 = selectedRangeInfo2.a;
                            int i4 = IntOffset.c;
                            int i5 = (int) (j2 >> 32);
                            int i6 = (int) (j2 & 4294967295L);
                            long j3 = selectedRangeInfo2.b;
                            int i7 = (int) (j3 >> 32);
                            int i8 = (int) (j3 & 4294967295L);
                            float f3 = fG0 + fD;
                            float f4 = fD / 2.0f;
                            float fD2 = (i5 * f3) + (selectedRangeInfo2.c ? fG0 / 2.0f : 0.0f) + f4;
                            float f5 = (i6 * fG1) + f2;
                            float f6 = i7 * f3;
                            if (selectedRangeInfo2.d) {
                                fG0 /= 2.0f;
                            }
                            float fD3 = f6 + fG0 + f4;
                            float f7 = (i8 * fG1) + f2;
                            boolean z7 = contentDrawScope.getLayoutDirection() == LayoutDirection.g;
                            if (z7) {
                                fD2 = Size.d(contentDrawScope.t()) - fD2;
                                fD3 = Size.d(contentDrawScope.t()) - fD3;
                            }
                            float fD4 = fD3;
                            DrawScope.H(contentDrawScope, 0L, OffsetKt.a(fD2, f5), androidx.compose.ui.geometry.SizeKt.a(i6 == i8 ? fD4 - fD2 : z7 ? -fD2 : Size.d(contentDrawScope.t()) - fD2, fG2), 0.0f, null, 120);
                            if (i6 != i8) {
                                for (int i9 = (i8 - i6) - 1; i9 > 0; i9--) {
                                    DrawScope.H(contentDrawScope, 0L, OffsetKt.a(0.0f, (i9 * fG1) + f5), androidx.compose.ui.geometry.SizeKt.a(Size.d(contentDrawScope.t()), fG2), 0.0f, null, 120);
                                }
                                long jA = OffsetKt.a(contentDrawScope.getLayoutDirection() != LayoutDirection.f ? Size.d(contentDrawScope.t()) : 0.0f, f7);
                                if (z7) {
                                    fD4 -= Size.d(contentDrawScope.t());
                                }
                                DrawScope.H(contentDrawScope, 0L, jA, androidx.compose.ui.geometry.SizeKt.a(fD4, fG2), 0.0f, null, 120);
                            }
                            contentDrawScope.v1();
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF);
                }
                z = false;
                composerImplO.T(false);
                modifierD = DrawModifierKt.d(companion2, (Function1) objF);
            } else {
                z = false;
                modifierD = companion2;
            }
            composerImplO.T(z);
            Locale localeA = ActualAndroid_androidKt.a(composerImplO);
            Modifier modifierK = SizeKt.f(companion2, 288.0f).K(modifierD);
            composerImplO.e(-483455358);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.k;
            Arrangement$SpaceEvenly$1 arrangement$SpaceEvenly$1 = Arrangement.f;
            MeasurePolicy measurePolicyA = ColumnKt.a(arrangement$SpaceEvenly$1, horizontal, composerImplO);
            composerImplO.e(-1323940314);
            int i4 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierK);
            composerImplO.q();
            Modifier.Companion companion3 = companion2;
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i4))) {
                l.v(i4, composerImplO, i4, function2);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, num, 2058660585);
            composerImplO.e(-2019459388);
            int i5 = 0;
            int i6 = 0;
            while (i5 < 6) {
                FillElement fillElement = SizeKt.a;
                composerImplO.e(693286680);
                MeasurePolicy measurePolicyA2 = RowKt.a(arrangement$SpaceEvenly$1, Alignment.Companion.i, composerImplO);
                composerImplO.e(-1323940314);
                int i7 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                ComposeUiNode.b.getClass();
                int i8 = i5;
                Function0 function3 = ComposeUiNode.Companion.b;
                ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(fillElement);
                composerImplO.q();
                int i9 = i6;
                if (composerImplO.O) {
                    composerImplO.t(function3);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyA2, ComposeUiNode.Companion.g);
                Updater.a(composerImplO, persistentCompositionLocalMapO2, ComposeUiNode.Companion.f);
                Function2 function4 = ComposeUiNode.Companion.j;
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i7))) {
                    l.v(i7, composerImplO, i7, function4);
                }
                l.y(composerImplO, composableLambdaImplC2, composerImplO, num, 2058660585);
                composerImplO.e(-713628297);
                int i10 = i9;
                int i11 = 0;
                while (i11 < 7) {
                    int i12 = calendarMonth2.d;
                    if (i10 < i12 || i10 >= i12 + calendarMonth2.c) {
                        i10 = i10;
                        num = num;
                        composerImpl2 = composerImplO;
                        companion = companion3;
                        composerImpl2.e(-1111235936);
                        SpacerKt.a(composerImpl2, SizeKt.h(companion, 48.0f, 48.0f));
                        composerImpl2.T(false);
                    } else {
                        composerImplO.e(-1111235573);
                        final int i13 = i10 - calendarMonth2.d;
                        final long j2 = (((long) i13) * 86400000) + calendarMonth2.e;
                        boolean z7 = j2 == j;
                        boolean z8 = l != null && j2 == l.longValue();
                        boolean z9 = l2 != null && j2 == l2.longValue();
                        composerImplO.e(-1111235085);
                        if (selectedRangeInfo != null) {
                            composerImplO.e(-1111235023);
                            boolean zI = ((i3 & 458752) == 131072) | composerImplO.i(j2);
                            Object objF2 = composerImplO.f();
                            if (zI || objF2 == composer$Companion$Empty$1) {
                                if (j2 < (l != null ? l.longValue() : Long.MAX_VALUE)) {
                                    z5 = false;
                                } else {
                                    if (j2 <= (l2 != null ? l2.longValue() : Long.MIN_VALUE)) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                objF2 = SnapshotStateKt.e(Boolean.valueOf(z5), StructuralEqualityPolicy.a);
                                composerImplO.C(objF2);
                            }
                            z2 = false;
                            composerImplO.T(false);
                            zBooleanValue = ((Boolean) ((MutableState) objF2).getF()).booleanValue();
                        } else {
                            z2 = false;
                            zBooleanValue = false;
                        }
                        composerImplO.T(z2);
                        boolean z10 = selectedRangeInfo != null;
                        composerImplO.e(502032503);
                        StringBuilder sb = new StringBuilder();
                        boolean z11 = z10;
                        composerImplO.e(-852185051);
                        if (!z11) {
                            z3 = false;
                        } else if (z8) {
                            composerImplO.e(-852184961);
                            sb.append(Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_picker_start_headline, composerImplO));
                            z3 = false;
                            composerImplO.T(false);
                        } else {
                            z3 = false;
                            if (z9) {
                                composerImplO.e(-852184821);
                                sb.append(Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_picker_end_headline, composerImplO));
                                z3 = false;
                                composerImplO.T(false);
                            } else if (zBooleanValue) {
                                composerImplO.e(-852184683);
                                sb.append(Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_picker_day_in_range, composerImplO));
                                z3 = false;
                                composerImplO.T(false);
                            } else {
                                composerImplO.e(-852184582);
                                composerImplO.T(false);
                            }
                        }
                        composerImplO.T(z3);
                        if (z7) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_today_description, composerImplO));
                        }
                        String string = sb.length() == 0 ? null : sb.toString();
                        composerImplO.T(false);
                        boolean z12 = z7;
                        String strA = datePickerFormatter2.a(Long.valueOf(j2), localeA, true);
                        if (strA == null) {
                            strA = "";
                        }
                        boolean z13 = z8 || z9;
                        composerImplO.e(-1111233694);
                        boolean zI2 = ((i3 & 112) == 32) | composerImplO.i(j2);
                        Object objF3 = composerImplO.f();
                        if (zI2 || objF3 == composer$Companion$Empty$1) {
                            objF3 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    function1.i(Long.valueOf(j2));
                                    return Unit.a;
                                }
                            };
                            composerImplO.C(objF3);
                        }
                        Function0 function5 = (Function0) objF3;
                        composerImplO.T(false);
                        composerImplO.e(-1111233319);
                        boolean zI3 = composerImplO.i(j2);
                        Object objF4 = composerImplO.f();
                        if (zI3 || objF4 == composer$Companion$Empty$1) {
                            selectableDates.getClass();
                            z4 = true;
                            objF4 = true;
                            composerImplO.C(objF4);
                        } else {
                            z4 = true;
                        }
                        boolean zBooleanValue2 = ((Boolean) objF4).booleanValue();
                        composerImplO.T(false);
                        if (string != null) {
                            strA = e3.l(string, ", ", strA);
                        }
                        ComposerImpl composerImpl3 = composerImplO;
                        companion = companion3;
                        b(z13, function5, z8, zBooleanValue2, z12, zBooleanValue, strA, datePickerColors2, ComposableLambdaKt.b(composerImplO, -2095706591, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$1$1$3

                            /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$Month$1$1$3$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                public static final AnonymousClass1 g = new AnonymousClass1(1);

                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Composer composer2 = (Composer) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    TextKt.b(ActualJvm_jvmKt.a(i13 + 1, 7), SemanticsModifierKt.a(Modifier.Companion.f, AnonymousClass1.g), 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 130556);
                                }
                                return Unit.a;
                            }
                        }), composerImpl3, 805306374 | (i3 & 234881024));
                        composerImpl2 = composerImpl3;
                        composerImpl2.T(false);
                    }
                    datePickerFormatter2 = datePickerFormatter;
                    companion3 = companion;
                    arrangement$SpaceEvenly$1 = arrangement$SpaceEvenly$1;
                    composer$Companion$Empty$1 = composer$Companion$Empty$1;
                    composerImplO = composerImpl2;
                    i10++;
                    i11++;
                    num = num;
                    localeA = localeA;
                    calendarMonth2 = calendarMonth;
                    datePickerColors2 = datePickerColors;
                }
                ComposerImpl composerImpl4 = composerImplO;
                l.z(composerImpl4, false, false, true, false);
                composerImpl4.T(false);
                datePickerFormatter2 = datePickerFormatter;
                datePickerColors2 = datePickerColors;
                i5 = i8 + 1;
                localeA = localeA;
                i6 = i10;
                calendarMonth2 = calendarMonth;
            }
            composerImpl = composerImplO;
            l.z(composerImpl, false, false, true, false);
            composerImpl.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DatePickerKt.d(calendarMonth, function1, j, l, l2, selectedRangeInfo, datePickerFormatter, selectableDates, datePickerColors, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void e(final Modifier modifier, final boolean z, final boolean z2, final boolean z3, final String str, final Function0 function0, final Function0 function1, final Function0 function2, DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Function0 function3;
        Function0 function4;
        DatePickerColors datePickerColors2;
        ComposerImpl composerImplO = composer.o(-773929258);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.c(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.c(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.c(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.I(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(function0) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            function3 = function1;
            i2 |= composerImplO.k(function3) ? 1048576 : 524288;
        } else {
            function3 = function1;
        }
        if ((12582912 & i) == 0) {
            function4 = function2;
            i2 |= composerImplO.k(function4) ? 8388608 : 4194304;
        } else {
            function4 = function2;
        }
        if ((100663296 & i) == 0) {
            datePickerColors2 = datePickerColors;
            i2 |= composerImplO.I(datePickerColors2) ? 67108864 : 33554432;
        } else {
            datePickerColors2 = datePickerColors;
        }
        if ((i2 & 38347923) == 38347922 && composerImplO.r()) {
            composerImplO.v();
        } else {
            Modifier modifierF = SizeKt.f(modifier.K(SizeKt.a), 56.0f);
            Arrangement.Horizontal horizontal = z3 ? Arrangement.a : Arrangement.g;
            composerImplO.e(693286680);
            MeasurePolicy measurePolicyA = RowKt.a(horizontal, Alignment.Companion.i, composerImplO);
            composerImplO.e(-1323940314);
            int i3 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function5 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierF);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function5);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function6 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i3))) {
                l.v(i3, composerImplO, i3, function6);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = ContentColorKt.a;
            datePickerColors2.getClass();
            final Function0 function7 = function3;
            final Function0 function8 = function4;
            CompositionLocalKt.a(dynamicProvidableCompositionLocal.b(new Color(0L)), ComposableLambdaKt.b(composerImplO, -962805198, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        final String str2 = str;
                        DatePickerKt.j(function8, z3, null, ComposableLambdaKt.b(composer2, 1377272806, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                Composer composer3 = (Composer) obj3;
                                if ((((Number) obj4).intValue() & 3) == 2 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    composer3.e(1090374478);
                                    final String str3 = str2;
                                    boolean zI = composer3.I(str3);
                                    Object objF = composer3.f();
                                    if (zI || objF == Composer.Companion.a) {
                                        objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj5) {
                                                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj5;
                                                SemanticsPropertiesKt.m(semanticsPropertyReceiver, 0);
                                                SemanticsPropertiesKt.k(semanticsPropertyReceiver, str3);
                                                return Unit.a;
                                            }
                                        };
                                        composer3.C(objF);
                                    }
                                    composer3.G();
                                    TextKt.b(str3, SemanticsModifierKt.b(Modifier.Companion.f, false, (Function1) objF), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                                }
                                return Unit.a;
                            }
                        }), composer2, 3072);
                        if (!z3) {
                            composer2.e(693286680);
                            MeasurePolicy measurePolicyA2 = RowKt.a(Arrangement.a, Alignment.Companion.h, composer2);
                            composer2.e(-1323940314);
                            int p = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                            ComposeUiNode.b.getClass();
                            Function0 function9 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(Modifier.Companion.f);
                            if (composer2.s() == null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer2.q();
                            if (composer2.getO()) {
                                composer2.t(function9);
                            } else {
                                composer2.A();
                            }
                            Updater.a(composer2, measurePolicyA2, ComposeUiNode.Companion.g);
                            Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                            Function2 function10 = ComposeUiNode.Companion.j;
                            if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                e3.t(p, composer2, p, function10);
                            }
                            l.w(0, composableLambdaImplC2, new SkippableUpdater(composer2), composer2, 2058660585);
                            IconButtonKt.a(function7, null, z2, null, null, ComposableSingletons$DatePickerKt.c, composer2, 196608, 26);
                            IconButtonKt.a(function0, null, z, null, null, ComposableSingletons$DatePickerKt.d, composer2, 196608, 26);
                            e3.v(composer2);
                        }
                    }
                    return Unit.a;
                }
            }), composerImplO, 48);
            l.z(composerImplO, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            final DatePickerColors datePickerColors3 = datePickerColors2;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DatePickerKt.e(modifier, z, z2, z3, str, function0, function1, function2, datePickerColors3, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(final DatePickerColors datePickerColors, final CalendarModel calendarModel, Composer composer, final int i) {
        ComposerImpl composerImpl;
        boolean z = false;
        ComposerImpl composerImplO = composer.o(-1849465391);
        int i2 = (i & 6) == 0 ? (composerImplO.I(datePickerColors) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerImplO.k(calendarModel) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
        } else {
            int b = calendarModel.getB();
            List listI = calendarModel.i();
            ArrayList arrayList = new ArrayList();
            int i3 = b - 1;
            ArrayList arrayList2 = (ArrayList) listI;
            int size = arrayList2.size();
            for (int i4 = i3; i4 < size; i4++) {
                arrayList.add(arrayList2.get(i4));
            }
            for (int i5 = 0; i5 < i3; i5++) {
                arrayList.add(arrayList2.get(i5));
            }
            TextStyle textStyleA = TypographyKt.a(MaterialTheme.b(composerImplO), TypographyKeyTokens.f);
            Modifier.Companion companion = Modifier.Companion.f;
            float f = 48.0f;
            Modifier modifierK = SizeKt.b(companion, 48.0f, 1).K(SizeKt.a);
            composerImplO.e(693286680);
            MeasurePolicy measurePolicyA = RowKt.a(Arrangement.f, Alignment.Companion.i, composerImplO);
            int i6 = -1323940314;
            composerImplO.e(-1323940314);
            int i7 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierK);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i7))) {
                l.v(i7, composerImplO, i7, function2);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            composerImplO.e(-971954356);
            int size2 = arrayList.size();
            int i8 = 0;
            while (i8 < size2) {
                final Pair pair = (Pair) arrayList.get(i8);
                composerImplO.e(784223355);
                boolean zI = composerImplO.I(pair);
                Object objF = composerImplO.f();
                if (zI || objF == Composer.Companion.a) {
                    objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$WeekDays$1$1$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            SemanticsPropertiesKt.k((SemanticsPropertyReceiver) obj, (String) pair.f);
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF);
                }
                composerImplO.T(z);
                Modifier modifierL = SizeKt.l(SemanticsModifierKt.a(companion, (Function1) objF), f, f);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, z, composerImplO);
                composerImplO.e(i6);
                int i9 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                ComposeUiNode.b.getClass();
                Function0 function1 = ComposeUiNode.Companion.b;
                ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierL);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function1);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC, ComposeUiNode.Companion.g);
                Updater.a(composerImplO, persistentCompositionLocalMapO2, ComposeUiNode.Companion.f);
                Function2 function3 = ComposeUiNode.Companion.j;
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i9))) {
                    l.v(i9, composerImplO, i9, function3);
                }
                l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
                String str = (String) pair.g;
                Modifier modifierQ = SizeKt.q(companion, null, 3);
                datePickerColors.getClass();
                ComposerImpl composerImpl2 = composerImplO;
                TextKt.b(str, modifierQ, 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, textStyleA, composerImpl2, 48, 0, 65016);
                composerImpl2.T(false);
                composerImpl2.T(true);
                composerImpl2.T(false);
                composerImpl2.T(false);
                i8++;
                composerImplO = composerImpl2;
                z = false;
                size2 = size2;
                f = 48.0f;
                i6 = -1323940314;
                arrayList = arrayList;
                companion = companion;
            }
            boolean z2 = z;
            composerImpl = composerImplO;
            l.z(composerImpl, z2, z2, true, z2);
            composerImpl.T(z2);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$WeekDays$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    DatePickerKt.f(datePickerColors, calendarModel, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0209  */
    /* JADX WARN: Code duplicated, block: B:106:0x022b  */
    /* JADX WARN: Code duplicated, block: B:109:0x027f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0283  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02df  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:129:0x0303  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e3  */
    public static final void g(final Long l, final long j, final Function1 function1, final Function1 function2, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Function2 function3;
        String strB;
        boolean zK;
        Object objF;
        boolean zK2;
        Object objF2;
        boolean zI;
        Object objF3;
        int i3;
        Function2 function4;
        int i4;
        ComposerImpl composerImplO = composer.o(-434467002);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(l) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.i(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.k(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.k(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.k(calendarModel) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= (2097152 & i) == 0 ? composerImplO.I(datePickerFormatter) : composerImplO.k(datePickerFormatter) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImplO.I(selectableDates) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= composerImplO.I(datePickerColors) ? 67108864 : 33554432;
        }
        if ((i2 & 38347923) == 38347922 && composerImplO.r()) {
            composerImplO.v();
        } else {
            final CalendarMonth calendarMonthF = calendarModel.f(j);
            final LazyListState lazyListStateA = LazyListStateKt.a((((calendarMonthF.a - intRange.f) * 12) + calendarMonthF.b) - 1, 2, composerImplO);
            composerImplO.e(773894976);
            composerImplO.e(-492369756);
            Object objF4 = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF4 == composer$Companion$Empty$1) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                composerImplO.C(compositionScopedCoroutineScopeCanceller);
                objF4 = compositionScopedCoroutineScopeCanceller;
            }
            composerImplO.T(false);
            final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF4).f;
            composerImplO.T(false);
            final MutableState mutableState = (MutableState) RememberSaveableKt.b(new Object[0], null, DatePickerKt$DatePickerContent$yearPickerVisible$2.g, composerImplO, 6);
            Locale localeA = ActualAndroid_androidKt.a(composerImplO);
            composerImplO.e(-483455358);
            Arrangement$Top$1 arrangement$Top$1 = Arrangement.c;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.k;
            MeasurePolicy measurePolicyA = ColumnKt.a(arrangement$Top$1, horizontal, composerImplO);
            composerImplO.e(-1323940314);
            int i5 = composerImplO.P;
            int i6 = i2;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            Modifier.Companion companion = Modifier.Companion.f;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(companion);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Function2 function5 = ComposeUiNode.Companion.g;
            Updater.a(composerImplO, measurePolicyA, function5);
            Function2 function6 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO, function6);
            Function2 function7 = ComposeUiNode.Companion.j;
            if (composerImplO.O) {
                function3 = function5;
            } else {
                function3 = function5;
                if (!Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                }
                l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
                Modifier modifierH = PaddingKt.h(companion, 12.0f, 0.0f, 2);
                boolean zA = lazyListStateA.a();
                boolean zC = lazyListStateA.c();
                boolean zBooleanValue = ((Boolean) mutableState.getF()).booleanValue();
                strB = datePickerFormatter.b(Long.valueOf(j), localeA);
                if (strB == null) {
                    strB = "-";
                }
                String str = strB;
                composerImplO.e(-269656881);
                zK = composerImplO.k(contextScope) | composerImplO.I(lazyListStateA);
                objF = composerImplO.f();
                if (zK || objF == composer$Companion$Empty$1) {
                    objF = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1

                        /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1", f = "DatePicker.kt", l = {1498}, m = "invokeSuspend")
                        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public int j;
                            public final /* synthetic */ LazyListState k;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(LazyListState lazyListState, Continuation continuation) {
                                super(2, continuation);
                                this.k = lazyListState;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new AnonymousClass1(this.k, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i = this.j;
                                try {
                                    if (i == 0) {
                                        ResultKt.b(obj);
                                        LazyListState lazyListState = this.k;
                                        int iH = lazyListState.h() + 1;
                                        this.j = 1;
                                        if (LazyListState.f(lazyListState, iH, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj);
                                    }
                                } catch (IllegalArgumentException unused) {
                                }
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            BuildersKt.c(contextScope, null, null, new AnonymousClass1(lazyListStateA, null), 3);
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF);
                }
                Function0 function8 = (Function0) objF;
                composerImplO.T(false);
                composerImplO.e(-269656336);
                zK2 = composerImplO.k(contextScope) | composerImplO.I(lazyListStateA);
                objF2 = composerImplO.f();
                if (zK2 || objF2 == composer$Companion$Empty$1) {
                    objF2 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1

                        /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1", f = "DatePicker.kt", l = {1510}, m = "invokeSuspend")
                        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public int j;
                            public final /* synthetic */ LazyListState k;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(LazyListState lazyListState, Continuation continuation) {
                                super(2, continuation);
                                this.k = lazyListState;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new AnonymousClass1(this.k, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i = this.j;
                                try {
                                    if (i == 0) {
                                        ResultKt.b(obj);
                                        LazyListState lazyListState = this.k;
                                        int iH = lazyListState.h() - 1;
                                        this.j = 1;
                                        if (LazyListState.f(lazyListState, iH, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj);
                                    }
                                } catch (IllegalArgumentException unused) {
                                }
                                return Unit.a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            BuildersKt.c(contextScope, null, null, new AnonymousClass1(lazyListStateA, null), 3);
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF2);
                }
                Function0 function9 = (Function0) objF2;
                composerImplO.T(false);
                composerImplO.e(-269655774);
                zI = composerImplO.I(mutableState);
                objF3 = composerImplO.f();
                if (zI || objF3 == composer$Companion$Empty$1) {
                    objF3 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$3$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float f = DatePickerKt.a;
                            MutableState mutableState2 = mutableState;
                            mutableState2.setValue(Boolean.valueOf(!((Boolean) mutableState2.getF()).booleanValue()));
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF3);
                }
                composerImplO.T(false);
                int i7 = i6 & 234881024;
                Function2 function10 = function3;
                e(modifierH, zA, zC, zBooleanValue, str, function8, function9, (Function0) objF3, datePickerColors, composerImplO, i7 | 6);
                composerImplO = composerImplO;
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composerImplO);
                composerImplO.e(-1323940314);
                i3 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(companion);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC, function10);
                Updater.a(composerImplO, persistentCompositionLocalMapO2, function6);
                if (composerImplO.O && Intrinsics.a(composerImplO.f(), Integer.valueOf(i3))) {
                    function4 = function7;
                } else {
                    function4 = function7;
                    l.v(i3, composerImplO, i3, function4);
                }
                l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
                Modifier modifierH2 = PaddingKt.h(companion, 12.0f, 0.0f, 2);
                composerImplO.e(-483455358);
                MeasurePolicy measurePolicyA2 = ColumnKt.a(arrangement$Top$1, horizontal, composerImplO);
                composerImplO.e(-1323940314);
                i4 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierH2);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyA2, function10);
                Updater.a(composerImplO, persistentCompositionLocalMapO3, function6);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i4))) {
                    l.v(i4, composerImplO, i4, function4);
                }
                l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
                f(datePickerColors, calendarModel, composerImplO, ((i6 >> 24) & 14) | ((i6 >> 9) & 112));
                c(lazyListStateA, l, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composerImplO, (i6 & 29360128) | ((i6 << 3) & 112) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | (3670016 & i6) | i7);
                l.z(composerImplO, false, true, false, false);
                AnimatedVisibilityKt.b(((Boolean) mutableState.getF()).booleanValue(), ClipKt.b(companion), EnterExitTransitionKt.c(null, 15).b(EnterExitTransitionKt.d(null, 1)), EnterExitTransitionKt.i(null, 15).b(EnterExitTransitionKt.e(null, 3)), null, ComposableLambdaKt.b(composerImplO, 1193716082, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        Composer composer2 = (Composer) obj2;
                        ((Number) obj3).intValue();
                        final String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_year_picker_pane_title, composer2);
                        composer2.e(1247395025);
                        boolean zI2 = composer2.I(strA);
                        Object objF5 = composer2.f();
                        Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
                        if (zI2 || objF5 == composer$Companion$Empty$2) {
                            objF5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj4) {
                                    SemanticsPropertiesKt.n((SemanticsPropertyReceiver) obj4, strA);
                                    return Unit.a;
                                }
                            };
                            composer2.C(objF5);
                        }
                        composer2.G();
                        Modifier.Companion companion2 = Modifier.Companion.f;
                        Modifier modifierB = SemanticsModifierKt.b(companion2, false, (Function1) objF5);
                        composer2.e(-483455358);
                        MeasurePolicy measurePolicyA3 = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function11 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(modifierB);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function11);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyA3, ComposeUiNode.Companion.g);
                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function12 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function12);
                        }
                        l.w(0, composableLambdaImplC4, new SkippableUpdater(composer2), composer2, 2058660585);
                        float f = DatePickerKt.a;
                        Modifier modifierH3 = PaddingKt.h(SizeKt.f(companion2, 335.0f), 12.0f, 0.0f, 2);
                        composer2.e(-1036317591);
                        final MutableState mutableState2 = mutableState;
                        boolean zI3 = composer2.I(mutableState2);
                        final ContextScope contextScope2 = contextScope;
                        boolean zK3 = zI3 | composer2.k(contextScope2);
                        final LazyListState lazyListState = lazyListStateA;
                        boolean zI4 = zK3 | composer2.I(lazyListState);
                        final IntRange intRange2 = intRange;
                        boolean zK4 = zI4 | composer2.k(intRange2);
                        final CalendarMonth calendarMonth = calendarMonthF;
                        boolean zI5 = zK4 | composer2.I(calendarMonth);
                        Object objF6 = composer2.f();
                        if (zI5 || objF6 == composer$Companion$Empty$2) {
                            Function1<Integer, Unit> function13 = new Function1<Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1

                                /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1", f = "DatePicker.kt", l = {1568}, m = "invokeSuspend")
                                final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    public int j;
                                    public final /* synthetic */ LazyListState k;
                                    public final /* synthetic */ int l;
                                    public final /* synthetic */ IntRange m;
                                    public final /* synthetic */ CalendarMonth n;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass1(LazyListState lazyListState, int i, IntRange intRange, CalendarMonth calendarMonth, Continuation continuation) {
                                        super(2, continuation);
                                        this.k = lazyListState;
                                        this.l = i;
                                        this.m = intRange;
                                        this.n = calendarMonth;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new AnonymousClass1(this.k, this.l, this.m, this.n, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                        int i = this.j;
                                        if (i == 0) {
                                            ResultKt.b(obj);
                                            int i2 = (((this.l - this.m.f) * 12) + this.n.b) - 1;
                                            this.j = 1;
                                            if (LazyListState.l(this.k, i2, this) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                        } else {
                                            if (i != 1) {
                                                j.m("call to 'resume' before 'invoke' with coroutine");
                                                return null;
                                            }
                                            ResultKt.b(obj);
                                        }
                                        return Unit.a;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj4) {
                                    int iIntValue = ((Number) obj4).intValue();
                                    float f2 = DatePickerKt.a;
                                    MutableState mutableState3 = mutableState2;
                                    mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getF()).booleanValue()));
                                    BuildersKt.c(contextScope2, null, null, new AnonymousClass1(lazyListState, iIntValue, intRange2, calendarMonth, null), 3);
                                    return Unit.a;
                                }
                            };
                            composer2.C(function13);
                            objF6 = function13;
                        }
                        composer2.G();
                        long j2 = j;
                        SelectableDates selectableDates2 = selectableDates;
                        CalendarModel calendarModel2 = calendarModel;
                        DatePickerColors datePickerColors2 = datePickerColors;
                        DatePickerKt.i(modifierH3, j2, (Function1) objF6, selectableDates2, calendarModel2, intRange2, datePickerColors2, composer2, 6);
                        datePickerColors2.getClass();
                        DividerKt.a(null, 0.0f, 0L, composer2, 0, 3);
                        e3.v(composer2);
                        return Unit.a;
                    }
                }), composerImplO, 200112, 16);
                l.z(composerImplO, false, true, false, false);
                l.z(composerImplO, false, true, false, false);
            }
            l.v(i5, composerImplO, i5, function7);
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            Modifier modifierH3 = PaddingKt.h(companion, 12.0f, 0.0f, 2);
            boolean zA2 = lazyListStateA.a();
            boolean zC2 = lazyListStateA.c();
            boolean zBooleanValue2 = ((Boolean) mutableState.getF()).booleanValue();
            strB = datePickerFormatter.b(Long.valueOf(j), localeA);
            if (strB == null) {
                strB = "-";
            }
            String str2 = strB;
            composerImplO.e(-269656881);
            zK = composerImplO.k(contextScope) | composerImplO.I(lazyListStateA);
            objF = composerImplO.f();
            if (zK) {
                objF = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1", f = "DatePicker.kt", l = {1498}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ LazyListState k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(LazyListState lazyListState, Continuation continuation) {
                            super(2, continuation);
                            this.k = lazyListState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.k, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            try {
                                if (i == 0) {
                                    ResultKt.b(obj);
                                    LazyListState lazyListState = this.k;
                                    int iH = lazyListState.h() + 1;
                                    this.j = 1;
                                    if (LazyListState.f(lazyListState, iH, this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        BuildersKt.c(contextScope, null, null, new AnonymousClass1(lazyListStateA, null), 3);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            } else {
                objF = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1", f = "DatePicker.kt", l = {1498}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ LazyListState k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(LazyListState lazyListState, Continuation continuation) {
                            super(2, continuation);
                            this.k = lazyListState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.k, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            try {
                                if (i == 0) {
                                    ResultKt.b(obj);
                                    LazyListState lazyListState = this.k;
                                    int iH = lazyListState.h() + 1;
                                    this.j = 1;
                                    if (LazyListState.f(lazyListState, iH, this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        BuildersKt.c(contextScope, null, null, new AnonymousClass1(lazyListStateA, null), 3);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            Function0 function11 = (Function0) objF;
            composerImplO.T(false);
            composerImplO.e(-269656336);
            zK2 = composerImplO.k(contextScope) | composerImplO.I(lazyListStateA);
            objF2 = composerImplO.f();
            if (zK2) {
                objF2 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1", f = "DatePicker.kt", l = {1510}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ LazyListState k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(LazyListState lazyListState, Continuation continuation) {
                            super(2, continuation);
                            this.k = lazyListState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.k, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            try {
                                if (i == 0) {
                                    ResultKt.b(obj);
                                    LazyListState lazyListState = this.k;
                                    int iH = lazyListState.h() - 1;
                                    this.j = 1;
                                    if (LazyListState.f(lazyListState, iH, this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        BuildersKt.c(contextScope, null, null, new AnonymousClass1(lazyListStateA, null), 3);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            } else {
                objF2 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1", f = "DatePicker.kt", l = {1510}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ LazyListState k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(LazyListState lazyListState, Continuation continuation) {
                            super(2, continuation);
                            this.k = lazyListState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.k, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            try {
                                if (i == 0) {
                                    ResultKt.b(obj);
                                    LazyListState lazyListState = this.k;
                                    int iH = lazyListState.h() - 1;
                                    this.j = 1;
                                    if (LazyListState.f(lazyListState, iH, this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        BuildersKt.c(contextScope, null, null, new AnonymousClass1(lazyListStateA, null), 3);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            }
            Function0 function12 = (Function0) objF2;
            composerImplO.T(false);
            composerImplO.e(-269655774);
            zI = composerImplO.I(mutableState);
            objF3 = composerImplO.f();
            if (zI) {
                objF3 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$3$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float f = DatePickerKt.a;
                        MutableState mutableState2 = mutableState;
                        mutableState2.setValue(Boolean.valueOf(!((Boolean) mutableState2.getF()).booleanValue()));
                        return Unit.a;
                    }
                };
                composerImplO.C(objF3);
            } else {
                objF3 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$3$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float f = DatePickerKt.a;
                        MutableState mutableState2 = mutableState;
                        mutableState2.setValue(Boolean.valueOf(!((Boolean) mutableState2.getF()).booleanValue()));
                        return Unit.a;
                    }
                };
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            int i8 = i6 & 234881024;
            Function2 function13 = function3;
            e(modifierH3, zA2, zC2, zBooleanValue2, str2, function11, function12, (Function0) objF3, datePickerColors, composerImplO, i8 | 6);
            composerImplO = composerImplO;
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC2 = BoxKt.c(Alignment.Companion.a, false, composerImplO);
            composerImplO.e(-1323940314);
            i3 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(companion);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC2, function13);
            Updater.a(composerImplO, persistentCompositionLocalMapO4, function6);
            if (composerImplO.O) {
                function4 = function7;
                l.v(i3, composerImplO, i3, function4);
            } else {
                function4 = function7;
                l.v(i3, composerImplO, i3, function4);
            }
            l.y(composerImplO, composableLambdaImplC4, composerImplO, 0, 2058660585);
            Modifier modifierH4 = PaddingKt.h(companion, 12.0f, 0.0f, 2);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA3 = ColumnKt.a(arrangement$Top$1, horizontal, composerImplO);
            composerImplO.e(-1323940314);
            i4 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO5 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC5 = LayoutKt.c(modifierH4);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA3, function13);
            Updater.a(composerImplO, persistentCompositionLocalMapO5, function6);
            if (composerImplO.O) {
                l.v(i4, composerImplO, i4, function4);
            } else {
                l.v(i4, composerImplO, i4, function4);
            }
            l.y(composerImplO, composableLambdaImplC5, composerImplO, 0, 2058660585);
            f(datePickerColors, calendarModel, composerImplO, ((i6 >> 24) & 14) | ((i6 >> 9) & 112));
            c(lazyListStateA, l, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composerImplO, (i6 & 29360128) | ((i6 << 3) & 112) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | (3670016 & i6) | i8);
            l.z(composerImplO, false, true, false, false);
            AnimatedVisibilityKt.b(((Boolean) mutableState.getF()).booleanValue(), ClipKt.b(companion), EnterExitTransitionKt.c(null, 15).b(EnterExitTransitionKt.d(null, 1)), EnterExitTransitionKt.i(null, 15).b(EnterExitTransitionKt.e(null, 3)), null, ComposableLambdaKt.b(composerImplO, 1193716082, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    Composer composer2 = (Composer) obj2;
                    ((Number) obj3).intValue();
                    final String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_year_picker_pane_title, composer2);
                    composer2.e(1247395025);
                    boolean zI2 = composer2.I(strA);
                    Object objF5 = composer2.f();
                    Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
                    if (zI2 || objF5 == composer$Companion$Empty$2) {
                        objF5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj4) {
                                SemanticsPropertiesKt.n((SemanticsPropertyReceiver) obj4, strA);
                                return Unit.a;
                            }
                        };
                        composer2.C(objF5);
                    }
                    composer2.G();
                    Modifier.Companion companion2 = Modifier.Companion.f;
                    Modifier modifierB = SemanticsModifierKt.b(companion2, false, (Function1) objF5);
                    composer2.e(-483455358);
                    MeasurePolicy measurePolicyA4 = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer2);
                    composer2.e(-1323940314);
                    int p = composer2.getP();
                    PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                    ComposeUiNode.b.getClass();
                    Function0 function14 = ComposeUiNode.Companion.b;
                    ComposableLambdaImpl composableLambdaImplC6 = LayoutKt.c(modifierB);
                    if (composer2.s() == null) {
                        ComposablesKt.b();
                        throw null;
                    }
                    composer2.q();
                    if (composer2.getO()) {
                        composer2.t(function14);
                    } else {
                        composer2.A();
                    }
                    Updater.a(composer2, measurePolicyA4, ComposeUiNode.Companion.g);
                    Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                    Function2 function15 = ComposeUiNode.Companion.j;
                    if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                        e3.t(p, composer2, p, function15);
                    }
                    l.w(0, composableLambdaImplC6, new SkippableUpdater(composer2), composer2, 2058660585);
                    float f = DatePickerKt.a;
                    Modifier modifierH5 = PaddingKt.h(SizeKt.f(companion2, 335.0f), 12.0f, 0.0f, 2);
                    composer2.e(-1036317591);
                    final MutableState mutableState2 = mutableState;
                    boolean zI3 = composer2.I(mutableState2);
                    final ContextScope contextScope2 = contextScope;
                    boolean zK3 = zI3 | composer2.k(contextScope2);
                    final LazyListState lazyListState = lazyListStateA;
                    boolean zI4 = zK3 | composer2.I(lazyListState);
                    final IntRange intRange2 = intRange;
                    boolean zK4 = zI4 | composer2.k(intRange2);
                    final CalendarMonth calendarMonth = calendarMonthF;
                    boolean zI5 = zK4 | composer2.I(calendarMonth);
                    Object objF6 = composer2.f();
                    if (zI5 || objF6 == composer$Companion$Empty$2) {
                        Function1<Integer, Unit> function16 = new Function1<Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1

                            /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1", f = "DatePicker.kt", l = {1568}, m = "invokeSuspend")
                            final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                public int j;
                                public final /* synthetic */ LazyListState k;
                                public final /* synthetic */ int l;
                                public final /* synthetic */ IntRange m;
                                public final /* synthetic */ CalendarMonth n;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(LazyListState lazyListState, int i, IntRange intRange, CalendarMonth calendarMonth, Continuation continuation) {
                                    super(2, continuation);
                                    this.k = lazyListState;
                                    this.l = i;
                                    this.m = intRange;
                                    this.n = calendarMonth;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new AnonymousClass1(this.k, this.l, this.m, this.n, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i = this.j;
                                    if (i == 0) {
                                        ResultKt.b(obj);
                                        int i2 = (((this.l - this.m.f) * 12) + this.n.b) - 1;
                                        this.j = 1;
                                        if (LazyListState.l(this.k, i2, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj);
                                    }
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj4) {
                                int iIntValue = ((Number) obj4).intValue();
                                float f2 = DatePickerKt.a;
                                MutableState mutableState3 = mutableState2;
                                mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getF()).booleanValue()));
                                BuildersKt.c(contextScope2, null, null, new AnonymousClass1(lazyListState, iIntValue, intRange2, calendarMonth, null), 3);
                                return Unit.a;
                            }
                        };
                        composer2.C(function16);
                        objF6 = function16;
                    }
                    composer2.G();
                    long j2 = j;
                    SelectableDates selectableDates2 = selectableDates;
                    CalendarModel calendarModel2 = calendarModel;
                    DatePickerColors datePickerColors2 = datePickerColors;
                    DatePickerKt.i(modifierH5, j2, (Function1) objF6, selectableDates2, calendarModel2, intRange2, datePickerColors2, composer2, 6);
                    datePickerColors2.getClass();
                    DividerKt.a(null, 0.0f, 0L, composer2, 0, 3);
                    e3.v(composer2);
                    return Unit.a;
                }
            }), composerImplO, 200112, 16);
            l.z(composerImplO, false, true, false, false);
            l.z(composerImplO, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DatePickerKt.g(l, j, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void h(final Modifier modifier, final boolean z, final boolean z2, final Function0 function0, final boolean z3, final String str, final DatePickerColors datePickerColors, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        Function0 function1;
        Object obj;
        Object objA;
        ComposerImpl composerImpl;
        ComposerImpl composerImplO = composer.o(238547184);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.c(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.c(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function1 = function0;
            i2 |= composerImplO.k(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.c(z3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.I(str) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            obj = datePickerColors;
            i2 |= composerImplO.I(obj) ? 1048576 : 524288;
        } else {
            obj = datePickerColors;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 8388608 : 4194304;
        }
        if ((4793491 & i2) == 4793490 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
        } else {
            composerImplO.e(84263149);
            boolean z4 = ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (z4 || objF == composer$Companion$Empty$1) {
                if (!z2 || z) {
                    objA = null;
                } else {
                    obj.getClass();
                    objA = BorderStrokeKt.a(1.0f, 0L);
                }
                composerImplO.C(objA);
            } else {
                objA = objF;
            }
            BorderStroke borderStroke = (BorderStroke) objA;
            composerImplO.T(false);
            composerImplO.e(84263865);
            boolean z5 = (458752 & i2) == 131072;
            Object objF2 = composerImplO.f();
            if (z5 || objF2 == composer$Companion$Empty$1) {
                objF2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Year$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj2;
                        AnnotatedString annotatedString = new AnnotatedString(6, str, null);
                        KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
                        semanticsPropertyReceiver.b(SemanticsProperties.u, CollectionsKt.G(annotatedString));
                        SemanticsPropertiesKt.q(semanticsPropertyReceiver, 0);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            Modifier modifierB = SemanticsModifierKt.b(modifier, true, (Function1) objF2);
            Shape shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
            int i3 = i2 >> 3;
            int i4 = i3 & 14;
            obj.getClass();
            composerImplO.e(-1306331107);
            State stateA = SingleValueAnimationKt.a(z ? 0L : Color.f, AnimationSpecKt.d(100, 0, null, 6), composerImplO, 0);
            composerImplO.T(false);
            long j = ((Color) stateA.getF()).a;
            composerImplO.e(874111097);
            State stateA2 = SingleValueAnimationKt.a(0L, AnimationSpecKt.d(100, 0, null, 6), composerImplO, 0);
            composerImplO.T(false);
            int i5 = i4 | ((i2 >> 6) & 112) | (i3 & 7168);
            composerImpl = composerImplO;
            SurfaceKt.b(z, function1, modifierB, z3, shapeA, j, ((Color) stateA2.getF()).a, 0.0f, 0.0f, borderStroke, null, ComposableLambdaKt.b(composerImplO, -1573188346, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Year$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Composer composer2 = (Composer) obj2;
                    if ((((Number) obj3).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        FillElement fillElement = SizeKt.a;
                        composer2.e(733328855);
                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function2 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(fillElement);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function2);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function3 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function3);
                        }
                        e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                        composableLambdaImpl.invoke(composer2, 0);
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                    }
                    return Unit.a;
                }
            }), composerImpl, i5, 1408);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Year$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    DatePickerKt.h(modifier, z, z2, function0, z3, str, datePickerColors, composableLambdaImpl, (Composer) obj2, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void i(final Modifier modifier, final long j, final Function1 function1, final SelectableDates selectableDates, final CalendarModel calendarModel, final IntRange intRange, final DatePickerColors datePickerColors, Composer composer, final int i) {
        Modifier modifier2;
        int i2;
        ComposerImpl composerImplO = composer.o(-1286899812);
        if ((i & 6) == 0) {
            modifier2 = modifier;
            i2 = (composerImplO.I(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.i(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.k(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.I(selectableDates) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.k(calendarModel) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImplO.I(datePickerColors) ? 1048576 : 524288;
        }
        if ((i2 & 599187) == 599186 && composerImplO.r()) {
            composerImplO.v();
        } else {
            final Modifier modifier3 = modifier2;
            TextKt.a(TypographyKt.a(MaterialTheme.b(composerImplO), TypographyKeyTokens.f), ComposableLambdaKt.b(composerImplO, 1301915789, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1

                /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$YearPicker$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                    public static final AnonymousClass1 g = new AnonymousClass1(1);

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$YearPicker$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class C00451 extends Lambda implements Function0<Float> {
                        public static final C00451 g = new C00451(0);

                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Object invoke() {
                            return Float.valueOf(0.0f);
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$YearPicker$1$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass2 extends Lambda implements Function0<Float> {
                        public static final AnonymousClass2 g = new AnonymousClass2(0);

                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Object invoke() {
                            return Float.valueOf(0.0f);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        SemanticsPropertiesKt.t((SemanticsPropertyReceiver) obj, new ScrollAxisRange(C00451.g, AnonymousClass2.g, false));
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        CalendarModel calendarModel2 = calendarModel;
                        final int i3 = calendarModel2.g(calendarModel2.h()).a;
                        final int i4 = calendarModel2.f(j).a;
                        IntRange intRange2 = intRange;
                        final LazyGridState lazyGridStateA = LazyGridStateKt.a(Math.max(0, (i4 - intRange2.f) - 3), 2, composer2);
                        ColorScheme colorSchemeA = MaterialTheme.a(composer2);
                        DatePickerColors datePickerColors2 = datePickerColors;
                        datePickerColors2.getClass();
                        float f = ((Dp) composer2.w(SurfaceKt.a)).f;
                        boolean zBooleanValue = ((Boolean) composer2.w(ColorSchemeKt.b)).booleanValue();
                        long jF = 0;
                        if (Color.c(0L, colorSchemeA.p) && zBooleanValue) {
                            jF = ColorSchemeKt.f(colorSchemeA, f);
                        }
                        composer2.e(773894976);
                        composer2.e(-492369756);
                        Object objF = composer2.f();
                        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                        if (objF == composer$Companion$Empty$1) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composer2));
                            composer2.C(compositionScopedCoroutineScopeCanceller);
                            objF = compositionScopedCoroutineScopeCanceller;
                        }
                        composer2.G();
                        final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF).f;
                        composer2.G();
                        final String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_scroll_to_earlier_years, composer2);
                        final String strA2 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_scroll_to_later_years, composer2);
                        GridCells.Fixed fixed = new GridCells.Fixed();
                        Modifier modifierB = SemanticsModifierKt.b(BackgroundKt.a(modifier3, jF, RectangleShapeKt.a), false, AnonymousClass1.g);
                        Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(DatePickerKt.a);
                        composer2.e(-969328877);
                        boolean zK = composer2.k(intRange2) | composer2.I(lazyGridStateA) | composer2.k(contextScope) | composer2.I(strA) | composer2.I(strA2) | composer2.h(i4) | composer2.h(i3) | composer2.I(function1) | composer2.I(selectableDates) | composer2.I(datePickerColors2);
                        Object objF2 = composer2.f();
                        if (zK || objF2 == composer$Companion$Empty$1) {
                            final IntRange intRange3 = intRange;
                            final Function1 function2 = function1;
                            final SelectableDates selectableDates2 = selectableDates;
                            final DatePickerColors datePickerColors3 = datePickerColors;
                            Function1<LazyGridScope, Unit> function3 = new Function1<LazyGridScope, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj3) {
                                    int size;
                                    LazyGridScope lazyGridScope = (LazyGridScope) obj3;
                                    Iterable iterable = intRange3;
                                    iterable.getClass();
                                    if (iterable instanceof Collection) {
                                        size = ((Collection) iterable).size();
                                    } else {
                                        IntProgressionIterator it = iterable.iterator();
                                        int i5 = 0;
                                        while (it.h) {
                                            it.next();
                                            i5++;
                                            if (i5 < 0) {
                                                CollectionsKt.d0();
                                                throw null;
                                            }
                                        }
                                        size = i5;
                                    }
                                    final SelectableDates selectableDates3 = selectableDates2;
                                    final DatePickerColors datePickerColors4 = datePickerColors3;
                                    final IntRange intRange4 = intRange3;
                                    final LazyGridState lazyGridState = lazyGridStateA;
                                    final ContextScope contextScope2 = contextScope;
                                    final String str = strA;
                                    final String str2 = strA2;
                                    final int i6 = i4;
                                    final int i7 = i3;
                                    final Function1 function4 = function2;
                                    lazyGridScope.c(size, new ComposableLambdaImpl(1040623618, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(4);
                                        }

                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object k(Object obj4, Object obj5, Object obj6, Object obj7) {
                                            final int iIntValue = ((Number) obj5).intValue();
                                            Composer composer3 = (Composer) obj6;
                                            int iIntValue2 = ((Number) obj7).intValue();
                                            if ((iIntValue2 & 48) == 0) {
                                                iIntValue2 |= composer3.h(iIntValue) ? 32 : 16;
                                            }
                                            if ((iIntValue2 & 145) == 144 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                final int i8 = iIntValue + intRange4.f;
                                                final String strA3 = ActualJvm_jvmKt.a(i8, 7);
                                                Modifier modifierH = SizeKt.h(Modifier.Companion.f, 72.0f, 36.0f);
                                                composer3.e(-1669466775);
                                                boolean zI = composer3.I(lazyGridState);
                                                boolean z = (iIntValue2 & 112) == 32;
                                                final ContextScope contextScope3 = contextScope2;
                                                boolean zK2 = z | zI | composer3.k(contextScope3) | composer3.I(str) | composer3.I(str2);
                                                Object objF3 = composer3.f();
                                                Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
                                                if (zK2 || objF3 == composer$Companion$Empty$2) {
                                                    final LazyGridState lazyGridState2 = lazyGridState;
                                                    final String str3 = str;
                                                    final String str4 = str2;
                                                    objF3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$1$1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object i(Object obj8) {
                                                            Object objH;
                                                            LazyGridItemInfo lazyGridItemInfo;
                                                            SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj8;
                                                            final LazyGridState lazyGridState3 = lazyGridState2;
                                                            int iG = lazyGridState3.g();
                                                            int i9 = iIntValue;
                                                            if (iG == i9 || ((lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.F(lazyGridState3.h().getF())) != null && lazyGridItemInfo.getA() == i9)) {
                                                                float f2 = DatePickerKt.a;
                                                                final ContextScope contextScope4 = contextScope3;
                                                                objH = CollectionsKt.H(new CustomAccessibilityAction(str3, new Function0<Boolean>() { // from class: androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1

                                                                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1$1, reason: invalid class name */
                                                                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                                                    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1$1", f = "DatePicker.kt", l = {2228}, m = "invokeSuspend")
                                                                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                                        public int j;
                                                                        public final /* synthetic */ LazyGridState k;

                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        public AnonymousClass1(LazyGridState lazyGridState, Continuation continuation) {
                                                                            super(2, continuation);
                                                                            this.k = lazyGridState;
                                                                        }

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Continuation create(Object obj, Continuation continuation) {
                                                                            return new AnonymousClass1(this.k, continuation);
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function2
                                                                        public final Object invoke(Object obj, Object obj2) {
                                                                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                                                        }

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Object invokeSuspend(Object obj) {
                                                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                                            int i = this.j;
                                                                            if (i == 0) {
                                                                                ResultKt.b(obj);
                                                                                LazyGridState lazyGridState = this.k;
                                                                                int iG = lazyGridState.g() - 3;
                                                                                this.j = 1;
                                                                                if (LazyGridState.j(lazyGridState, iG, this) == coroutineSingletons) {
                                                                                    return coroutineSingletons;
                                                                                }
                                                                            } else {
                                                                                if (i != 1) {
                                                                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                                                                    return null;
                                                                                }
                                                                                ResultKt.b(obj);
                                                                            }
                                                                            return Unit.a;
                                                                        }
                                                                    }

                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    {
                                                                        super(0);
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        boolean z2;
                                                                        LazyGridState lazyGridState4 = lazyGridState3;
                                                                        if (lazyGridState4.c()) {
                                                                            BuildersKt.c(contextScope4, null, null, new AnonymousClass1(lazyGridState4, null), 3);
                                                                            z2 = true;
                                                                        } else {
                                                                            z2 = false;
                                                                        }
                                                                        return Boolean.valueOf(z2);
                                                                    }
                                                                }), new CustomAccessibilityAction(str4, new Function0<Boolean>() { // from class: androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1

                                                                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1$1, reason: invalid class name */
                                                                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                                                    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1$1", f = "DatePicker.kt", l = {2238}, m = "invokeSuspend")
                                                                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                                        public int j;
                                                                        public final /* synthetic */ LazyGridState k;

                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        public AnonymousClass1(LazyGridState lazyGridState, Continuation continuation) {
                                                                            super(2, continuation);
                                                                            this.k = lazyGridState;
                                                                        }

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Continuation create(Object obj, Continuation continuation) {
                                                                            return new AnonymousClass1(this.k, continuation);
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function2
                                                                        public final Object invoke(Object obj, Object obj2) {
                                                                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                                                        }

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Object invokeSuspend(Object obj) {
                                                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                                            int i = this.j;
                                                                            if (i == 0) {
                                                                                ResultKt.b(obj);
                                                                                LazyGridState lazyGridState = this.k;
                                                                                int iG = lazyGridState.g() + 3;
                                                                                this.j = 1;
                                                                                if (LazyGridState.j(lazyGridState, iG, this) == coroutineSingletons) {
                                                                                    return coroutineSingletons;
                                                                                }
                                                                            } else {
                                                                                if (i != 1) {
                                                                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                                                                    return null;
                                                                                }
                                                                                ResultKt.b(obj);
                                                                            }
                                                                            return Unit.a;
                                                                        }
                                                                    }

                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    {
                                                                        super(0);
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        boolean z2;
                                                                        LazyGridState lazyGridState4 = lazyGridState3;
                                                                        if (lazyGridState4.a()) {
                                                                            BuildersKt.c(contextScope4, null, null, new AnonymousClass1(lazyGridState4, null), 3);
                                                                            z2 = true;
                                                                        } else {
                                                                            z2 = false;
                                                                        }
                                                                        return Boolean.valueOf(z2);
                                                                    }
                                                                }));
                                                            } else {
                                                                objH = EmptyList.f;
                                                            }
                                                            KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
                                                            SemanticsPropertyKey semanticsPropertyKey = SemanticsActions.u;
                                                            KProperty kProperty = SemanticsPropertiesKt.a[21];
                                                            semanticsPropertyKey.getClass();
                                                            semanticsPropertyReceiver.b(semanticsPropertyKey, objH);
                                                            return Unit.a;
                                                        }
                                                    };
                                                    composer3.C(objF3);
                                                }
                                                composer3.G();
                                                Modifier modifierB2 = SemanticsModifierKt.b(modifierH, false, (Function1) objF3);
                                                boolean z2 = i8 == i6;
                                                boolean z3 = i8 == i7;
                                                composer3.e(-1669465643);
                                                final Function1 function5 = function4;
                                                boolean zI2 = composer3.I(function5) | composer3.h(i8);
                                                Object objF4 = composer3.f();
                                                if (zI2 || objF4 == composer$Companion$Empty$2) {
                                                    objF4 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$2$1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(0);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            function5.i(Integer.valueOf(i8));
                                                            return Unit.a;
                                                        }
                                                    };
                                                    composer3.C(objF4);
                                                }
                                                composer3.G();
                                                selectableDates3.getClass();
                                                DatePickerKt.h(modifierB2, z2, z3, (Function0) objF4, true, String.format(Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_navigate_to_year_description, composer3), Arrays.copyOf(new Object[]{strA3}, 1)), datePickerColors4, ComposableLambdaKt.b(composer3, 882189459, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3

                                                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$3$1, reason: invalid class name and collision with other inner class name */
                                                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                                    final class C00461 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                                                        public static final C00461 g = new C00461(1);

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final /* bridge */ /* synthetic */ Object i(Object obj) {
                                                            return Unit.a;
                                                        }
                                                    }

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj8, Object obj9) {
                                                        Composer composer4 = (Composer) obj8;
                                                        if ((((Number) obj9).intValue() & 3) == 2 && composer4.r()) {
                                                            composer4.v();
                                                        } else {
                                                            TextKt.b(strA3, SemanticsModifierKt.a(Modifier.Companion.f, C00461.g), 0L, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, null, composer4, 0, 0, 130556);
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), composer3, 12582912);
                                            }
                                            return Unit.a;
                                        }
                                    }, true));
                                    return Unit.a;
                                }
                            };
                            composer2.C(function3);
                            objF2 = function3;
                        }
                        composer2.G();
                        LazyGridDslKt.a(fixed, modifierB, lazyGridStateA, null, spacedAlignedG, Arrangement.f, null, false, (Function1) objF2, composer2, 1769472);
                    }
                    return Unit.a;
                }
            }), composerImplO, 48);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DatePickerKt.i(modifier, j, function1, selectableDates, calendarModel, intRange, datePickerColors, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void j(final Function0 function0, final boolean z, Modifier modifier, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        final Modifier modifier2;
        ComposerImpl composerImplO = composer.o(409654418);
        if ((i & 6) == 0) {
            i2 = (composerImplO.k(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.c(z) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= composerImplO.k(composableLambdaImpl) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = Modifier.Companion.f;
            ButtonKt.c(function0, companion, false, RoundedCornerShapeKt.a, ButtonDefaults.c(0L, ((Color) composerImplO.w(ContentColorKt.a)).a, composerImplO, 13), null, null, ComposableLambdaKt.b(composerImplO, 1899012021, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    String strA;
                    Composer composer2 = (Composer) obj2;
                    if ((((Number) obj3).intValue() & 17) == 16 && composer2.r()) {
                        composer2.v();
                    } else {
                        composableLambdaImpl.invoke(composer2, 0);
                        float f = ButtonDefaults.e;
                        Modifier modifierB = Modifier.Companion.f;
                        SpacerKt.a(composer2, SizeKt.k(modifierB, f));
                        ImageVector imageVectorD = ArrowDropDownKt.a;
                        if (imageVectorD == null) {
                            ImageVector.Builder builder = new ImageVector.Builder("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i4 = VectorKt.a;
                            SolidColor solidColor = new SolidColor(Color.b);
                            PathBuilder pathBuilder = new PathBuilder();
                            pathBuilder.f(7.0f, 10.0f);
                            pathBuilder.e(5.0f, 5.0f);
                            pathBuilder.e(5.0f, -5.0f);
                            pathBuilder.a();
                            builder.b(1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0, 0, 2, solidColor, null, "", pathBuilder.a);
                            imageVectorD = builder.d();
                            ArrowDropDownKt.a = imageVectorD;
                        }
                        ImageVector imageVector = imageVectorD;
                        boolean z2 = z;
                        if (z2) {
                            composer2.e(1071201785);
                            strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_switch_to_day_selection, composer2);
                            composer2.G();
                        } else {
                            composer2.e(1071201872);
                            strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_switch_to_year_selection, composer2);
                            composer2.G();
                        }
                        String str = strA;
                        float f2 = z2 ? 180.0f : 0.0f;
                        if (f2 != 0.0f) {
                            modifierB = GraphicsLayerModifierKt.b(modifierB, 0.0f, 0.0f, 0.0f, 0.0f, f2, null, false, 130815);
                        }
                        IconKt.b(imageVector, str, modifierB, 0L, composer2, 0, 8);
                    }
                    return Unit.a;
                }
            }), composerImplO, (i3 & 14) | 807075840 | ((i3 >> 3) & 112), 388);
            composerImplO = composerImplO;
            modifier2 = companion;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DatePickerKt.j(function0, z, modifier2, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
