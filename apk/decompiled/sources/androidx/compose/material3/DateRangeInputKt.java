package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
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
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import defpackage.l;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DateRangeInputKt {
    public static final void a(final Long l, final Long l2, Function2 function2, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        DateInputFormat dateInputFormat;
        final Function2 function3 = function2;
        ComposerImpl composerImplO = composer.o(-607499086);
        int i2 = i | (composerImplO.I(l) ? 4 : 2) | (composerImplO.I(l2) ? 32 : 16) | (composerImplO.k(function3) ? 256 : 128) | (composerImplO.k(calendarModel) ? 2048 : 1024) | (composerImplO.k(intRange) ? 16384 : 8192) | (composerImplO.I(datePickerFormatter) ? 131072 : 65536) | (composerImplO.I(selectableDates) ? 1048576 : 524288) | (composerImplO.I(datePickerColors) ? 8388608 : 4194304);
        if ((4793491 & i2) == 4793490 && composerImplO.r()) {
            composerImplO.v();
        } else {
            Locale localeA = ActualAndroid_androidKt.a(composerImplO);
            composerImplO.e(1694771901);
            boolean zI = composerImplO.I(localeA);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF == composer$Companion$Empty$1) {
                objF = calendarModel.c(localeA);
                composerImplO.C(objF);
            }
            DateInputFormat dateInputFormat2 = (DateInputFormat) objF;
            composerImplO.T(false);
            String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_invalid_for_pattern, composerImplO);
            String strA2 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_invalid_year_range, composerImplO);
            String strA3 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_invalid_not_allowed, composerImplO);
            String strA4 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_input_invalid_range_input, composerImplO);
            composerImplO.e(1694772328);
            boolean zI2 = composerImplO.I(dateInputFormat2) | ((i2 & 458752) == 131072);
            Object objF2 = composerImplO.f();
            if (zI2 || objF2 == composer$Companion$Empty$1) {
                objF2 = new DateInputValidator(intRange, selectableDates, dateInputFormat2, datePickerFormatter, strA, strA2, strA3, strA4);
                dateInputFormat = dateInputFormat2;
                composerImplO.C(objF2);
            } else {
                dateInputFormat = dateInputFormat2;
            }
            DateInputValidator dateInputValidator = (DateInputValidator) objF2;
            composerImplO.T(false);
            dateInputValidator.h = l;
            dateInputValidator.i = l2;
            PaddingValuesImpl paddingValuesImpl = DateInputKt.a;
            Modifier.Companion companion = Modifier.Companion.f;
            Modifier modifierE = PaddingKt.e(companion, paddingValuesImpl);
            Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(8.0f);
            composerImplO.e(693286680);
            MeasurePolicy measurePolicyA = RowKt.a(spacedAlignedG, Alignment.Companion.h, composerImplO);
            composerImplO.e(-1323940314);
            int i3 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function4 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i3))) {
                l.v(i3, composerImplO, i3, function4);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            final String upperCase = dateInputFormat.a.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            final String strA5 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_picker_start_headline, composerImplO);
            RowScopeInstance rowScopeInstance = RowScopeInstance.a;
            Modifier modifierA = rowScopeInstance.a(companion, 0.5f);
            composerImplO.e(1849029901);
            int i4 = i2 & 896;
            int i5 = i2 & 112;
            boolean z = (i4 == 256) | (i5 == 32);
            Object objF3 = composerImplO.f();
            if (z || objF3 == composer$Companion$Empty$1) {
                objF3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        function3.invoke((Long) obj, l2);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            int i6 = i2 & 7168;
            int i7 = (i2 >> 21) & 14;
            DateInputKt.b(modifierA, l, (Function1) objF3, calendarModel, ComposableLambdaKt.b(composerImplO, 801434508, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2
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
                        composer2.e(-2126787323);
                        final String str = strA5;
                        boolean zI3 = composer2.I(str);
                        final String str2 = upperCase;
                        boolean zI4 = zI3 | composer2.I(str2);
                        Object objF4 = composer2.f();
                        if (zI4 || objF4 == Composer.Companion.a) {
                            objF4 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj3) {
                                    SemanticsPropertiesKt.k((SemanticsPropertyReceiver) obj3, str + ", " + str2);
                                    return Unit.a;
                                }
                            };
                            composer2.C(objF4);
                        }
                        composer2.G();
                        TextKt.b(strA5, SemanticsModifierKt.b(Modifier.Companion.f, false, (Function1) objF4), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131068);
                    }
                    return Unit.a;
                }
            }), ComposableLambdaKt.b(composerImplO, 665407211, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3

                /* JADX INFO: renamed from: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3$1, reason: invalid class name */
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
                        TextKt.b(upperCase, SemanticsModifierKt.a(Modifier.Companion.f, AnonymousClass1.g), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131068);
                    }
                    return Unit.a;
                }
            }), 1, dateInputValidator, dateInputFormat, localeA, datePickerColors, composerImplO, ((i2 << 3) & 112) | 1794048 | i6, i7);
            final String strA6 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_picker_end_headline, composerImplO);
            Modifier modifierA2 = rowScopeInstance.a(companion, 0.5f);
            composerImplO.e(1849030941);
            boolean z2 = (i4 == 256) | ((i2 & 14) == 4);
            Object objF4 = composerImplO.f();
            if (z2 || objF4 == composer$Companion$Empty$1) {
                function3 = function2;
                objF4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        function3.invoke(l, (Long) obj);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF4);
            } else {
                function3 = function2;
            }
            composerImplO.T(false);
            DateInputKt.b(modifierA2, l2, (Function1) objF4, calendarModel, ComposableLambdaKt.b(composerImplO, 911487285, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5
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
                        composer2.e(-2126786279);
                        final String str = strA6;
                        boolean zI3 = composer2.I(str);
                        final String str2 = upperCase;
                        boolean zI4 = zI3 | composer2.I(str2);
                        Object objF5 = composer2.f();
                        if (zI4 || objF5 == Composer.Companion.a) {
                            objF5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj3) {
                                    SemanticsPropertiesKt.k((SemanticsPropertyReceiver) obj3, str + ", " + str2);
                                    return Unit.a;
                                }
                            };
                            composer2.C(objF5);
                        }
                        composer2.G();
                        TextKt.b(strA6, SemanticsModifierKt.b(Modifier.Companion.f, false, (Function1) objF5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131068);
                    }
                    return Unit.a;
                }
            }), ComposableLambdaKt.b(composerImplO, -961726252, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6

                /* JADX INFO: renamed from: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6$1, reason: invalid class name */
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
                        TextKt.b(upperCase, SemanticsModifierKt.a(Modifier.Companion.f, AnonymousClass1.g), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131068);
                    }
                    return Unit.a;
                }
            }), 2, dateInputValidator, dateInputFormat, localeA, datePickerColors, composerImplO, i5 | 1794048 | i6, i7);
            l.z(composerImplO, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            final Function2 function5 = function3;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(l, l2, function5, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, i) { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$3
                public final /* synthetic */ Long g;
                public final /* synthetic */ Long h;
                public final /* synthetic */ Function2 i;
                public final /* synthetic */ CalendarModel j;
                public final /* synthetic */ IntRange k;
                public final /* synthetic */ DatePickerFormatter l;
                public final /* synthetic */ SelectableDates m;
                public final /* synthetic */ DatePickerColors n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(1);
                    DateRangeInputKt.a(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
