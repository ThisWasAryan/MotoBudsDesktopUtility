package androidx.compose.material3;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DateRangePickerKt$SwitchableDateEntryContent$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Long g;
    public final /* synthetic */ Long h;
    public final /* synthetic */ long i;
    public final /* synthetic */ int j;
    public final /* synthetic */ Function2 k;
    public final /* synthetic */ Function1 l;
    public final /* synthetic */ CalendarModel m;
    public final /* synthetic */ IntRange n;
    public final /* synthetic */ DatePickerFormatter o;
    public final /* synthetic */ SelectableDates p;
    public final /* synthetic */ DatePickerColors q;
    public final /* synthetic */ int r;
    public final /* synthetic */ int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateRangePickerKt$SwitchableDateEntryContent$3(Long l, Long l2, long j, int i, Function2 function2, Function1 function1, CalendarModel calendarModel, IntRange intRange, DatePickerFormatter datePickerFormatter, SelectableDates selectableDates, DatePickerColors datePickerColors, int i2, int i3) {
        super(2);
        this.g = l;
        this.h = l2;
        this.i = j;
        this.j = i;
        this.k = function2;
        this.l = function1;
        this.m = calendarModel;
        this.n = intRange;
        this.o = datePickerFormatter;
        this.p = selectableDates;
        this.q = datePickerColors;
        this.r = i2;
        this.s = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        final Long l;
        final Long l2;
        final Function2 function2;
        final long j;
        final Function1 function1;
        final CalendarModel calendarModel;
        final IntRange intRange;
        DatePickerFormatter datePickerFormatter;
        SelectableDates selectableDates;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.r | 1);
        int iA2 = RecomposeScopeImplKt.a(this.s);
        PaddingValuesImpl paddingValuesImpl = DateRangePickerKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(-532789335);
        int i3 = iA & 6;
        Long l3 = this.g;
        if (i3 == 0) {
            i = (composerImplO.I(l3) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i4 = iA & 48;
        Long l4 = this.h;
        if (i4 == 0) {
            i |= composerImplO.I(l4) ? 32 : 16;
        }
        int i5 = iA & 384;
        long j2 = this.i;
        if (i5 == 0) {
            i |= composerImplO.i(j2) ? 256 : 128;
        }
        int i6 = iA & 3072;
        int i7 = this.j;
        if (i6 == 0) {
            i |= composerImplO.h(i7) ? 2048 : 1024;
        }
        int i8 = iA & 24576;
        Function2 function3 = this.k;
        if (i8 == 0) {
            i |= composerImplO.k(function3) ? 16384 : 8192;
        }
        int i9 = 196608 & iA;
        Function1 function4 = this.l;
        if (i9 == 0) {
            i |= composerImplO.k(function4) ? 131072 : 65536;
        }
        int i10 = 1572864 & iA;
        CalendarModel calendarModel2 = this.m;
        if (i10 == 0) {
            i |= composerImplO.k(calendarModel2) ? 1048576 : 524288;
        }
        int i11 = 12582912 & iA;
        IntRange intRange2 = this.n;
        if (i11 == 0) {
            i |= composerImplO.k(intRange2) ? 8388608 : 4194304;
        }
        int i12 = 100663296 & iA;
        final DatePickerFormatter datePickerFormatter2 = this.o;
        if (i12 == 0) {
            i |= (134217728 & iA) == 0 ? composerImplO.I(datePickerFormatter2) : composerImplO.k(datePickerFormatter2) ? 67108864 : 33554432;
        }
        int i13 = 805306368 & iA;
        final SelectableDates selectableDates2 = this.p;
        if (i13 == 0) {
            i |= composerImplO.I(selectableDates2) ? 536870912 : 268435456;
        }
        int i14 = iA2 & 6;
        final DatePickerColors datePickerColors = this.q;
        if (i14 == 0) {
            i2 = iA2 | (composerImplO.I(datePickerColors) ? 4 : 2);
        } else {
            i2 = iA2;
        }
        int i15 = i;
        if ((i & 306783379) == 306783378 && (i2 & 3) == 2 && composerImplO.r()) {
            composerImplO.v();
            l = l3;
            l2 = l4;
            function2 = function3;
            j = j2;
            function1 = function4;
            calendarModel = calendarModel2;
            intRange = intRange2;
            datePickerFormatter = datePickerFormatter2;
            selectableDates = selectableDates2;
        } else {
            l = l3;
            l2 = l4;
            function2 = function3;
            j = j2;
            function1 = function4;
            calendarModel = calendarModel2;
            intRange = intRange2;
            datePickerFormatter = datePickerFormatter2;
            selectableDates = selectableDates2;
            CrossfadeKt.b(new DisplayMode(i7), SemanticsModifierKt.b(Modifier.Companion.f, false, DateRangePickerKt$SwitchableDateEntryContent$1.g), AnimationSpecKt.c(7, null), null, ComposableLambdaKt.b(composerImplO, -1026642619, new Function3<DisplayMode, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj3, Object obj4, Object obj5) {
                    int i16 = ((DisplayMode) obj3).a;
                    Composer composer = (Composer) obj4;
                    int iIntValue = ((Number) obj5).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= composer.h(i16) ? 4 : 2;
                    }
                    if ((iIntValue & 19) == 18 && composer.r()) {
                        composer.v();
                    } else if (i16 == 0) {
                        composer.e(-1168744807);
                        DateRangePickerKt.b(l, l2, j, function2, function1, calendarModel, intRange, datePickerFormatter2, selectableDates2, datePickerColors, composer, 0);
                        composer.G();
                    } else if (i16 == 1) {
                        composer.e(-1168744198);
                        DateRangeInputKt.a(l, l2, function2, calendarModel, intRange, datePickerFormatter2, selectableDates2, datePickerColors, composer, 0);
                        composer.G();
                    } else {
                        composer.e(-1168743741);
                        composer.G();
                    }
                    return Unit.a;
                }
            }), composerImplO, ((i15 >> 9) & 14) | 24960, 8);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new DateRangePickerKt$SwitchableDateEntryContent$3(l, l2, j, i7, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, iA, iA2);
        }
        return Unit.a;
    }
}
