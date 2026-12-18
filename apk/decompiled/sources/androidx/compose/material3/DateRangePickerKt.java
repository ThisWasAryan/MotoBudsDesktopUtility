package androidx.compose.material3;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListScope$items$1;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.IntOffsetKt;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DateRangePickerKt {
    public static final PaddingValuesImpl a = PaddingKt.b(24.0f, 20.0f, 0.0f, 8.0f, 4);

    public static final void a(LazyListState lazyListState, final Long l, final Long l2, final Function2 function2, final Function1 function1, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Long l3;
        Long l4;
        Function2 function3;
        SelectableDates selectableDates2;
        Object dateRangePickerKt$VerticalMonthsList$2$1;
        final LazyListState lazyListState2 = lazyListState;
        ComposerImpl composerImplO = composer.o(1257365001);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(lazyListState2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            l3 = l;
            i2 |= composerImplO.I(l3) ? 32 : 16;
        } else {
            l3 = l;
        }
        if ((i & 384) == 0) {
            l4 = l2;
            i2 |= composerImplO.I(l4) ? 256 : 128;
        } else {
            l4 = l2;
        }
        if ((i & 3072) == 0) {
            function3 = function2;
            i2 |= composerImplO.k(function3) ? 2048 : 1024;
        } else {
            function3 = function2;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.k(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(calendarModel) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImplO.k(intRange) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= (16777216 & i) == 0 ? composerImplO.I(datePickerFormatter) : composerImplO.k(datePickerFormatter) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            selectableDates2 = selectableDates;
            i2 |= composerImplO.I(selectableDates2) ? 67108864 : 33554432;
        } else {
            selectableDates2 = selectableDates;
        }
        if ((805306368 & i) == 0) {
            i2 |= composerImplO.I(datePickerColors) ? 536870912 : 268435456;
        }
        int i3 = i2;
        if ((i3 & 306783379) == 306783378 && composerImplO.r()) {
            composerImplO.v();
        } else {
            final CalendarDate calendarDateH = calendarModel.h();
            composerImplO.e(1454981403);
            boolean zI = composerImplO.I(intRange);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF == composer$Companion$Empty$1) {
                objF = calendarModel.e(intRange.f, 1);
                composerImplO.C(objF);
            }
            final CalendarMonth calendarMonth = (CalendarMonth) objF;
            composerImplO.T(false);
            final Long l5 = l3;
            final Long l6 = l4;
            final Function2 function4 = function3;
            final SelectableDates selectableDates3 = selectableDates2;
            TextKt.a(TypographyKt.a(MaterialTheme.b(composerImplO), TypographyKeyTokens.f), ComposableLambdaKt.b(composerImplO, 1090773432, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1

                /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                    public static final AnonymousClass1 g = new AnonymousClass1(1);

                    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class C00471 extends Lambda implements Function0<Float> {
                        public static final C00471 g = new C00471(0);

                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Object invoke() {
                            return Float.valueOf(0.0f);
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$1$2, reason: invalid class name */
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
                        SemanticsPropertiesKt.t((SemanticsPropertyReceiver) obj, new ScrollAxisRange(C00471.g, AnonymousClass2.g, false));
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
                        composer2.e(773894976);
                        composer2.e(-492369756);
                        Object objF2 = composer2.f();
                        Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
                        if (objF2 == composer$Companion$Empty$2) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composer2));
                            composer2.C(compositionScopedCoroutineScopeCanceller);
                            objF2 = compositionScopedCoroutineScopeCanceller;
                        }
                        composer2.G();
                        final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF2).f;
                        composer2.G();
                        String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_picker_scroll_to_previous_month, composer2);
                        String strA2 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_picker_scroll_to_next_month, composer2);
                        composer2.e(1645720805);
                        final Long l7 = l5;
                        boolean zI2 = composer2.I(l7);
                        final Long l8 = l6;
                        boolean zI3 = zI2 | composer2.I(l8);
                        final Function2 function5 = function4;
                        boolean zI4 = zI3 | composer2.I(function5);
                        Object objF3 = composer2.f();
                        if (zI4 || objF3 == composer$Companion$Empty$2) {
                            objF3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$onDateSelectionChange$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj3) {
                                    long jLongValue = ((Number) obj3).longValue();
                                    PaddingValuesImpl paddingValuesImpl = DateRangePickerKt.a;
                                    Long l9 = l7;
                                    Long l10 = l8;
                                    Function2 function6 = function5;
                                    if (!(l9 == null && l10 == null) && ((l9 == null || l10 == null) && l9 != null && jLongValue >= l9.longValue())) {
                                        function6.invoke(l9, Long.valueOf(jLongValue));
                                    } else {
                                        function6.invoke(Long.valueOf(jLongValue), null);
                                    }
                                    return Unit.a;
                                }
                            };
                            composer2.C(objF3);
                        }
                        final Function1 function6 = (Function1) objF3;
                        composer2.G();
                        PaddingValuesImpl paddingValuesImpl = DateRangePickerKt.a;
                        final LazyListState lazyListState3 = lazyListState2;
                        final List listH = CollectionsKt.H(new CustomAccessibilityAction(strA, new Function0<Boolean>() { // from class: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1

                            /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1$1", f = "DateRangePicker.kt", l = {1064}, m = "invokeSuspend")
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
                                    if (i == 0) {
                                        ResultKt.b(obj);
                                        LazyListState lazyListState = this.k;
                                        int iH = lazyListState.h() - 1;
                                        this.j = 1;
                                        if (LazyListState.l(lazyListState, iH, this) == coroutineSingletons) {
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
                                boolean z;
                                LazyListState lazyListState4 = lazyListState3;
                                if (lazyListState4.c()) {
                                    BuildersKt.c(contextScope, null, null, new AnonymousClass1(lazyListState4, null), 3);
                                    z = true;
                                } else {
                                    z = false;
                                }
                                return Boolean.valueOf(z);
                            }
                        }), new CustomAccessibilityAction(strA2, new Function0<Boolean>() { // from class: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1

                            /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1$1", f = "DateRangePicker.kt", l = {1074}, m = "invokeSuspend")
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
                                    if (i == 0) {
                                        ResultKt.b(obj);
                                        LazyListState lazyListState = this.k;
                                        int iH = lazyListState.h() + 1;
                                        this.j = 1;
                                        if (LazyListState.l(lazyListState, iH, this) == coroutineSingletons) {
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
                                boolean z;
                                LazyListState lazyListState4 = lazyListState3;
                                if (lazyListState4.a()) {
                                    BuildersKt.c(contextScope, null, null, new AnonymousClass1(lazyListState4, null), 3);
                                    z = true;
                                } else {
                                    z = false;
                                }
                                return Boolean.valueOf(z);
                            }
                        }));
                        Modifier modifierB = SemanticsModifierKt.b(Modifier.Companion.f, false, AnonymousClass1.g);
                        composer2.e(1645721776);
                        boolean zK = composer2.k(intRange) | composer2.k(calendarModel) | composer2.I(calendarMonth) | composer2.k(datePickerFormatter) | composer2.k(listH) | composer2.I(datePickerColors) | composer2.I(l7) | composer2.I(l8) | composer2.I(function6) | composer2.I(calendarDateH) | composer2.I(selectableDates3);
                        Object objF4 = composer2.f();
                        if (zK || objF4 == composer$Companion$Empty$2) {
                            final IntRange intRange2 = intRange;
                            final CalendarModel calendarModel2 = calendarModel;
                            final CalendarMonth calendarMonth2 = calendarMonth;
                            final Long l9 = l5;
                            final Long l10 = l6;
                            final CalendarDate calendarDate = calendarDateH;
                            final DatePickerFormatter datePickerFormatter2 = datePickerFormatter;
                            final SelectableDates selectableDates4 = selectableDates3;
                            final DatePickerColors datePickerColors2 = datePickerColors;
                            Function1<LazyListScope, Unit> function7 = new Function1<LazyListScope, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj3) {
                                    float f = DatePickerKt.a;
                                    IntRange intRange3 = intRange2;
                                    int i4 = ((intRange3.g - intRange3.f) + 1) * 12;
                                    final DatePickerColors datePickerColors3 = datePickerColors2;
                                    final List list = listH;
                                    final CalendarModel calendarModel3 = calendarModel2;
                                    final CalendarMonth calendarMonth3 = calendarMonth2;
                                    final Long l11 = l9;
                                    final Long l12 = l10;
                                    final Function1 function8 = function6;
                                    final CalendarDate calendarDate2 = calendarDate;
                                    final DatePickerFormatter datePickerFormatter3 = datePickerFormatter2;
                                    final SelectableDates selectableDates5 = selectableDates4;
                                    ((LazyListScope) obj3).b(i4, LazyListScope$items$1.g, new ComposableLambdaImpl(-1413501381, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(4);
                                        }

                                        /* JADX WARN: Code duplicated, block: B:64:0x017c  */
                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object k(Object obj4, Object obj5, Object obj6, Object obj7) {
                                            int i5;
                                            SelectedRangeInfo selectedRangeInfo;
                                            Object selectedRangeInfo2;
                                            LazyItemScope lazyItemScope = (LazyItemScope) obj4;
                                            int iIntValue = ((Number) obj5).intValue();
                                            Composer composer3 = (Composer) obj6;
                                            int iIntValue2 = ((Number) obj7).intValue();
                                            if ((iIntValue2 & 6) == 0) {
                                                i5 = (composer3.I(lazyItemScope) ? 4 : 2) | iIntValue2;
                                            } else {
                                                i5 = iIntValue2;
                                            }
                                            if ((iIntValue2 & 48) == 0) {
                                                i5 |= composer3.h(iIntValue) ? 32 : 16;
                                            }
                                            if ((i5 & 147) == 146 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                CalendarMonth calendarMonth4 = calendarMonth3;
                                                CalendarModel calendarModel4 = calendarModel3;
                                                final CalendarMonth calendarMonthK = calendarModel4.k(calendarMonth4, iIntValue);
                                                Modifier modifierA = lazyItemScope.a();
                                                composer3.e(-483455358);
                                                MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer3);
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
                                                Updater.a(composer3, measurePolicyA, ComposeUiNode.Companion.g);
                                                Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                                Function2 function9 = ComposeUiNode.Companion.j;
                                                if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                                    e3.t(p, composer3, p, function9);
                                                }
                                                l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                                TextStyle textStyleA = TypographyKt.a(MaterialTheme.b(composer3), TypographyKeyTokens.l);
                                                final DatePickerFormatter datePickerFormatter4 = datePickerFormatter3;
                                                final List list2 = list;
                                                final DatePickerColors datePickerColors4 = datePickerColors3;
                                                TextKt.a(textStyleA, ComposableLambdaKt.b(composer3, 1622100276, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1

                                                    /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1$1, reason: invalid class name */
                                                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                                    final class AnonymousClass1 extends Lambda implements Function0<Unit> {
                                                        public static final AnonymousClass1 g = new AnonymousClass1(0);

                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final /* bridge */ /* synthetic */ Object invoke() {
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
                                                            String strB = datePickerFormatter4.b(Long.valueOf(calendarMonthK.e), ActualAndroid_androidKt.a(composer4));
                                                            if (strB == null) {
                                                                strB = "-";
                                                            }
                                                            Modifier modifierC = ClickableKt.c(7, PaddingKt.e(Modifier.Companion.f, DateRangePickerKt.a), AnonymousClass1.g, false);
                                                            composer4.e(413139989);
                                                            final List list3 = list2;
                                                            boolean zK2 = composer4.k(list3);
                                                            Object objF5 = composer4.f();
                                                            if (zK2 || objF5 == Composer.Companion.a) {
                                                                objF5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1$2$1
                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    {
                                                                        super(1);
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object i(Object obj10) {
                                                                        KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
                                                                        SemanticsPropertyKey semanticsPropertyKey = SemanticsActions.u;
                                                                        KProperty kProperty = SemanticsPropertiesKt.a[21];
                                                                        semanticsPropertyKey.getClass();
                                                                        ((SemanticsPropertyReceiver) obj10).b(semanticsPropertyKey, list3);
                                                                        return Unit.a;
                                                                    }
                                                                };
                                                                composer4.C(objF5);
                                                            }
                                                            composer4.G();
                                                            Modifier modifierB2 = SemanticsModifierKt.b(modifierC, false, (Function1) objF5);
                                                            datePickerColors4.getClass();
                                                            TextKt.b(strB, modifierB2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, 0, 0, 131064);
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), composer3, 48);
                                                composer3.e(-1455463505);
                                                Long l13 = l11;
                                                Long l14 = l12;
                                                if (l13 == null || l14 == null) {
                                                    l13 = l13;
                                                    selectedRangeInfo = null;
                                                } else {
                                                    composer3.e(-1455463352);
                                                    boolean zI5 = composer3.I(l13) | composer3.I(l14);
                                                    Object objF5 = composer3.f();
                                                    if (zI5 || objF5 == Composer.Companion.a) {
                                                        CalendarDate calendarDateB = calendarModel4.b(l13.longValue());
                                                        CalendarDate calendarDateB2 = calendarModel4.b(l14.longValue());
                                                        long j = calendarDateB.i;
                                                        long j2 = calendarMonthK.f;
                                                        int i6 = calendarMonthK.d;
                                                        if (j <= j2) {
                                                            long j3 = calendarDateB2.i;
                                                            long j4 = calendarMonthK.e;
                                                            if (j3 < j4) {
                                                                selectedRangeInfo2 = null;
                                                            } else {
                                                                boolean z = j >= j4;
                                                                boolean z2 = j3 <= j2;
                                                                int i7 = z ? (calendarDateB.h + i6) - 1 : i6;
                                                                int i8 = (i6 + (z2 ? calendarDateB2.h : calendarMonthK.c)) - 1;
                                                                selectedRangeInfo2 = new SelectedRangeInfo(IntOffsetKt.a(i7 % 7, i7 / 7), IntOffsetKt.a(i8 % 7, i8 / 7), z, z2);
                                                            }
                                                        } else {
                                                            selectedRangeInfo2 = null;
                                                        }
                                                        composer3.C(selectedRangeInfo2);
                                                    } else {
                                                        selectedRangeInfo2 = objF5;
                                                    }
                                                    composer3.G();
                                                    selectedRangeInfo = (SelectedRangeInfo) selectedRangeInfo2;
                                                }
                                                composer3.G();
                                                DatePickerKt.d(calendarMonthK, function8, calendarDate2.i, l13, l14, selectedRangeInfo, datePickerFormatter4, selectableDates5, datePickerColors4, composer3, 0);
                                                e3.v(composer3);
                                            }
                                            return Unit.a;
                                        }
                                    }, true));
                                    return Unit.a;
                                }
                            };
                            composer2.C(function7);
                            objF4 = function7;
                        }
                        composer2.G();
                        LazyDslKt.a(modifierB, lazyListState2, null, false, null, null, null, false, (Function1) objF4, composer2, 0, 252);
                    }
                    return Unit.a;
                }
            }), composerImplO, 48);
            composerImplO.e(1454985957);
            boolean zK = ((i3 & 14) == 4) | ((i3 & 57344) == 16384) | composerImplO.k(calendarModel) | composerImplO.k(intRange);
            Object objF2 = composerImplO.f();
            if (zK || objF2 == composer$Companion$Empty$1) {
                lazyListState2 = lazyListState;
                dateRangePickerKt$VerticalMonthsList$2$1 = new DateRangePickerKt$VerticalMonthsList$2$1(lazyListState2, function1, calendarModel, intRange, null);
                composerImplO.C(dateRangePickerKt$VerticalMonthsList$2$1);
            } else {
                dateRangePickerKt$VerticalMonthsList$2$1 = objF2;
                lazyListState2 = lazyListState;
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, lazyListState2, (Function2) dateRangePickerKt$VerticalMonthsList$2$1);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DateRangePickerKt.a(lazyListState2, l, l2, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final Long l, final Long l2, final long j, final Function2 function2, final Function1 function1, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Function2 function3;
        Function1 function4;
        SelectableDates selectableDates2;
        ComposerImpl composerImplO = composer.o(-787063721);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(l) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.I(l2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.i(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function3 = function2;
            i2 |= composerImplO.k(function3) ? 2048 : 1024;
        } else {
            function3 = function2;
        }
        if ((i & 24576) == 0) {
            function4 = function1;
            i2 |= composerImplO.k(function4) ? 16384 : 8192;
        } else {
            function4 = function1;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(calendarModel) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImplO.k(intRange) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= (16777216 & i) == 0 ? composerImplO.I(datePickerFormatter) : composerImplO.k(datePickerFormatter) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            selectableDates2 = selectableDates;
            i2 |= composerImplO.I(selectableDates2) ? 67108864 : 33554432;
        } else {
            selectableDates2 = selectableDates;
        }
        if ((805306368 & i) == 0) {
            i2 |= composerImplO.I(datePickerColors) ? 536870912 : 268435456;
        }
        if ((306783379 & i2) == 306783378 && composerImplO.r()) {
            composerImplO.v();
        } else {
            CalendarMonth calendarMonthF = calendarModel.f(j);
            LazyListState lazyListStateA = LazyListStateKt.a((((calendarMonthF.a - intRange.f) * 12) + calendarMonthF.b) - 1, 2, composerImplO);
            float f = DatePickerKt.a;
            Modifier modifierH = PaddingKt.h(Modifier.Companion.f, 12.0f, 0.0f, 2);
            composerImplO.e(-483455358);
            MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composerImplO);
            composerImplO.e(-1323940314);
            int i3 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierH);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function5 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i3))) {
                l.v(i3, composerImplO, i3, function5);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            DatePickerKt.f(datePickerColors, calendarModel, composerImplO, ((i2 >> 27) & 14) | ((i2 >> 12) & 112));
            a(lazyListStateA, l, l2, function3, function4, calendarModel, intRange, datePickerFormatter, selectableDates2, datePickerColors, composerImplO, ((i2 << 3) & 1008) | (i2 & 7168) | (57344 & i2) | (458752 & i2) | (3670016 & i2) | (29360128 & i2) | (234881024 & i2) | (i2 & 1879048192));
            l.z(composerImplO, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DateRangePickerKt.b(l, l2, j, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
