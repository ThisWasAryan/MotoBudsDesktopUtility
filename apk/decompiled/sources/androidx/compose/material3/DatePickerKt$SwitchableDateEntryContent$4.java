package androidx.compose.material3;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.MotionTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DatePickerKt$SwitchableDateEntryContent$4 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Long g;
    public final /* synthetic */ long h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ Function1 k;
    public final /* synthetic */ CalendarModel l;
    public final /* synthetic */ IntRange m;
    public final /* synthetic */ DatePickerFormatter n;
    public final /* synthetic */ SelectableDates o;
    public final /* synthetic */ DatePickerColors p;
    public final /* synthetic */ int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerKt$SwitchableDateEntryContent$4(Long l, long j, int i, Function1 function1, Function1 function2, CalendarModel calendarModel, IntRange intRange, DatePickerFormatter datePickerFormatter, SelectableDates selectableDates, DatePickerColors datePickerColors, int i2) {
        super(2);
        this.g = l;
        this.h = j;
        this.i = i;
        this.j = function1;
        this.k = function2;
        this.l = calendarModel;
        this.m = intRange;
        this.n = datePickerFormatter;
        this.o = selectableDates;
        this.p = datePickerColors;
        this.q = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        final CalendarModel calendarModel;
        final Long l;
        final long j;
        final DatePickerFormatter datePickerFormatter;
        final Function1 function1;
        final Function1 function2;
        final IntRange intRange;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.q | 1);
        float f = DatePickerKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(-895379221);
        int i2 = iA & 6;
        Long l2 = this.g;
        if (i2 == 0) {
            i = (composerImplO.I(l2) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        long j2 = this.h;
        if (i3 == 0) {
            i |= composerImplO.i(j2) ? 32 : 16;
        }
        int i4 = iA & 384;
        int i5 = this.i;
        if (i4 == 0) {
            i |= composerImplO.h(i5) ? 256 : 128;
        }
        int i6 = iA & 3072;
        Function1 function3 = this.j;
        if (i6 == 0) {
            i |= composerImplO.k(function3) ? 2048 : 1024;
        }
        int i7 = iA & 24576;
        Function1 function4 = this.k;
        if (i7 == 0) {
            i |= composerImplO.k(function4) ? 16384 : 8192;
        }
        int i8 = 196608 & iA;
        CalendarModel calendarModel2 = this.l;
        if (i8 == 0) {
            i |= composerImplO.k(calendarModel2) ? 131072 : 65536;
        }
        int i9 = 1572864 & iA;
        IntRange intRange2 = this.m;
        if (i9 == 0) {
            i |= composerImplO.k(intRange2) ? 1048576 : 524288;
        }
        int i10 = 12582912 & iA;
        DatePickerFormatter datePickerFormatter2 = this.n;
        if (i10 == 0) {
            i |= (16777216 & iA) == 0 ? composerImplO.I(datePickerFormatter2) : composerImplO.k(datePickerFormatter2) ? 8388608 : 4194304;
        }
        int i11 = 100663296 & iA;
        final SelectableDates selectableDates = this.o;
        if (i11 == 0) {
            i |= composerImplO.I(selectableDates) ? 67108864 : 33554432;
        }
        int i12 = 805306368 & iA;
        final DatePickerColors datePickerColors = this.p;
        if (i12 == 0) {
            i |= composerImplO.I(datePickerColors) ? 536870912 : 268435456;
        }
        if ((306783379 & i) == 306783378 && composerImplO.r()) {
            composerImplO.v();
            calendarModel = calendarModel2;
            l = l2;
            j = j2;
            datePickerFormatter = datePickerFormatter2;
            function1 = function3;
            function2 = function4;
            intRange = intRange2;
        } else {
            final int i13 = -((Density) composerImplO.w(CompositionLocalsKt.e)).b1(48.0f);
            calendarModel = calendarModel2;
            DisplayMode displayMode = new DisplayMode(i5);
            int i14 = i;
            Modifier modifierB = SemanticsModifierKt.b(Modifier.Companion.f, false, DatePickerKt$SwitchableDateEntryContent$1.g);
            composerImplO.e(1777156755);
            boolean zH = composerImplO.h(i13);
            Object objF = composerImplO.f();
            if (zH || objF == Composer.Companion.a) {
                objF = new Function1<AnimatedContentTransitionScope<DisplayMode>, ContentTransform>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "height", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<Integer, Integer> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            return Integer.valueOf(((Number) obj).intValue());
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1$4, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "fullHeight", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass4 extends Lambda implements Function1<Integer, Integer> {
                        public static final AnonymousClass4 g = new AnonymousClass4(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            return Integer.valueOf(((Number) obj).intValue());
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1$5, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/ui/unit/IntSize;", "<anonymous parameter 0>", "<anonymous parameter 1>", "invoke-TemP2vQ", "(JJ)Landroidx/compose/animation/core/FiniteAnimationSpec;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass5 extends Lambda implements Function2<IntSize, IntSize, FiniteAnimationSpec<IntSize>> {
                        public static final AnonymousClass5 g = new AnonymousClass5(2);

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            long j = ((IntSize) obj).a;
                            long j2 = ((IntSize) obj2).a;
                            return AnimationSpecKt.d(500, 0, MotionTokens.b, 2);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        ContentTransform contentTransform;
                        AnimatedContentTransitionScope animatedContentTransitionScope = (AnimatedContentTransitionScope) obj3;
                        int i15 = ((DisplayMode) animatedContentTransitionScope.getB()).a;
                        final int i16 = i13;
                        if (i15 == 1) {
                            TwoWayConverter twoWayConverter = EnterExitTransitionKt.a;
                            int i17 = IntOffset.c;
                            Rect rect = VisibilityThresholdsKt.a;
                            contentTransform = new ContentTransform(EnterExitTransitionKt.j(AnimationSpecKt.c(1, new IntOffset(IntOffsetKt.a(1, 1))), AnonymousClass1.g).b(EnterExitTransitionKt.d(AnimationSpecKt.d(100, 100, null, 4), 2)), EnterExitTransitionKt.e(AnimationSpecKt.d(100, 0, null, 6), 2).b(EnterExitTransitionKt.k(new Function1<Integer, Integer>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj4) {
                                    ((Number) obj4).intValue();
                                    return Integer.valueOf(i16);
                                }
                            })));
                        } else {
                            contentTransform = new ContentTransform(EnterExitTransitionKt.j(AnimationSpecKt.d(0, 50, null, 5), new Function1<Integer, Integer>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj4) {
                                    ((Number) obj4).intValue();
                                    return Integer.valueOf(i16);
                                }
                            }).b(EnterExitTransitionKt.d(AnimationSpecKt.d(100, 100, null, 4), 2)), EnterExitTransitionKt.k(AnonymousClass4.g).b(EnterExitTransitionKt.e(AnimationSpecKt.d(100, 0, null, 6), 2)));
                        }
                        return animatedContentTransitionScope.a(contentTransform, AnimatedContentKt.c(AnonymousClass5.g));
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            l = l2;
            j = j2;
            datePickerFormatter = datePickerFormatter2;
            function1 = function3;
            function2 = function4;
            intRange = intRange2;
            AnimatedContentKt.b(displayMode, modifierB, (Function1) objF, null, "DatePickerDisplayModeAnimation", null, ComposableLambdaKt.b(composerImplO, -459778869, new Function4<AnimatedContentScope, DisplayMode, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public final Object k(Object obj3, Object obj4, Object obj5, Object obj6) {
                    int i15 = ((DisplayMode) obj4).a;
                    Composer composer = (Composer) obj5;
                    ((Number) obj6).intValue();
                    if (i15 == 0) {
                        composer.e(-1168710170);
                        DatePickerKt.g(l, j, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer, 0);
                        composer.G();
                    } else if (i15 == 1) {
                        composer.e(-1168709641);
                        DateInputKt.a(l, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer, 0);
                        composer.G();
                    } else {
                        composer.e(-1168709264);
                        composer.G();
                    }
                    return Unit.a;
                }
            }), composerImplO, ((i14 >> 6) & 14) | 1597440);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new DatePickerKt$SwitchableDateEntryContent$4(l, j, i5, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, iA);
        }
        return Unit.a;
    }
}
