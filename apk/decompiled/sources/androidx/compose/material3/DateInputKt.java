package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0002²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "text", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DateInputKt {
    public static final PaddingValuesImpl a = PaddingKt.b(24.0f, 10.0f, 24.0f, 0.0f, 8);
    public static final float b = 16.0f;

    public static final void a(final Long l, final Function1 function1, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(643325609);
        int i2 = i | (composerImplO.I(l) ? 4 : 2) | (composerImplO.k(function1) ? 32 : 16) | (composerImplO.k(calendarModel) ? 256 : 128) | (composerImplO.k(intRange) ? 2048 : 1024) | (composerImplO.I(datePickerFormatter) ? 16384 : 8192) | (composerImplO.I(selectableDates) ? 131072 : 65536) | (composerImplO.I(datePickerColors) ? 1048576 : 524288);
        if ((599187 & i2) == 599186 && composerImplO.r()) {
            composerImplO.v();
        } else {
            Locale localeA = ActualAndroid_androidKt.a(composerImplO);
            composerImplO.e(-356766397);
            boolean zI = composerImplO.I(localeA);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF == composer$Companion$Empty$1) {
                objF = calendarModel.c(localeA);
                composerImplO.C(objF);
            }
            DateInputFormat dateInputFormat = (DateInputFormat) objF;
            composerImplO.T(false);
            String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_invalid_for_pattern, composerImplO);
            String strA2 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_invalid_year_range, composerImplO);
            String strA3 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_invalid_not_allowed, composerImplO);
            composerImplO.e(-356766049);
            boolean zI2 = ((57344 & i2) == 16384) | composerImplO.I(dateInputFormat);
            Object objF2 = composerImplO.f();
            if (zI2 || objF2 == composer$Companion$Empty$1) {
                objF2 = new DateInputValidator(intRange, selectableDates, dateInputFormat, datePickerFormatter, strA, strA2, strA3, "");
                composerImplO.C(objF2);
            }
            DateInputValidator dateInputValidator = (DateInputValidator) objF2;
            composerImplO.T(false);
            final String upperCase = dateInputFormat.a.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            final String strA4 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_label, composerImplO);
            Modifier modifierE = PaddingKt.e(SizeKt.a, a);
            dateInputValidator.h = l;
            int i3 = i2 << 3;
            b(modifierE, l, function1, calendarModel, ComposableLambdaKt.b(composerImplO, -1819015125, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$2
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
                        composer2.e(-694340528);
                        final String str = strA4;
                        boolean zI3 = composer2.I(str);
                        final String str2 = upperCase;
                        boolean zI4 = zI3 | composer2.I(str2);
                        Object objF3 = composer2.f();
                        if (zI4 || objF3 == Composer.Companion.a) {
                            objF3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$2$1$1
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
                            composer2.C(objF3);
                        }
                        composer2.G();
                        TextKt.b(strA4, SemanticsModifierKt.b(Modifier.Companion.f, false, (Function1) objF3), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131068);
                    }
                    return Unit.a;
                }
            }), ComposableLambdaKt.b(composerImplO, -564233108, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$3

                /* JADX INFO: renamed from: androidx.compose.material3.DateInputKt$DateInputContent$3$1, reason: invalid class name */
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
            }), 0, dateInputValidator, dateInputFormat, localeA, datePickerColors, composerImplO, (i3 & 7168) | (i3 & 112) | 1794054 | (i3 & 896), (i2 >> 18) & 14);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(l, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, i) { // from class: androidx.compose.material3.DateInputKt$DateInputContent$4
                public final /* synthetic */ Long g;
                public final /* synthetic */ Function1 h;
                public final /* synthetic */ CalendarModel i;
                public final /* synthetic */ IntRange j;
                public final /* synthetic */ DatePickerFormatter k;
                public final /* synthetic */ SelectableDates l;
                public final /* synthetic */ DatePickerColors m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(1);
                    DateInputKt.a(this.g, this.h, this.i, this.j, this.k, this.l, this.m, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final Modifier modifier, final Long l, final Function1 function1, final CalendarModel calendarModel, final ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, final int i, final DateInputValidator dateInputValidator, final DateInputFormat dateInputFormat, final Locale locale, final DatePickerColors datePickerColors, Composer composer, final int i2, final int i3) {
        int i4;
        Function1 function2;
        ComposableLambdaImpl composableLambdaImpl3;
        int i5;
        int i6;
        final DateInputFormat dateInputFormat2;
        ComposerImpl composerImpl;
        ComposerImpl composerImplO = composer.o(-857008589);
        if ((i2 & 6) == 0) {
            i4 = (composerImplO.I(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImplO.I(l) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function2 = function1;
            i4 |= composerImplO.k(function2) ? 256 : 128;
        } else {
            function2 = function1;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerImplO.k(calendarModel) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerImplO.k(composableLambdaImpl) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            composableLambdaImpl3 = composableLambdaImpl2;
            i4 |= composerImplO.k(composableLambdaImpl3) ? 131072 : 65536;
        } else {
            composableLambdaImpl3 = composableLambdaImpl2;
        }
        if ((1572864 & i2) == 0) {
            i5 = i;
            i4 |= composerImplO.h(i5) ? 1048576 : 524288;
        } else {
            i5 = i;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= composerImplO.I(dateInputValidator) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= composerImplO.I(dateInputFormat) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= composerImplO.k(locale) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i6 = i3 | (composerImplO.I(datePickerColors) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i4 & 306783379) == 306783378 && (i6 & 3) == 2 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
            dateInputFormat2 = dateInputFormat;
        } else {
            final MutableState mutableState = (MutableState) RememberSaveableKt.b(new Object[0], null, DateInputKt$DateInputTextField$errorText$1.g, composerImplO, 6);
            Object[] objArr = new Object[0];
            SaverKt$Saver$1 saverKt$Saver$1 = TextFieldValue.d;
            composerImplO.e(1947288557);
            int i7 = 234881024 & i4;
            boolean zK = ((i4 & 112) == 32) | composerImplO.k(calendarModel) | (i7 == 67108864) | composerImplO.k(locale);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zK || objF == composer$Companion$Empty$1) {
                objF = new Function0<MutableState<TextFieldValue>>() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$text$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String strA;
                        Long l2 = l;
                        if (l2 != null) {
                            strA = calendarModel.a(l2.longValue(), dateInputFormat.c, locale);
                            if (strA == null) {
                                strA = "";
                            }
                        } else {
                            strA = "";
                        }
                        return SnapshotStateKt.e(new TextFieldValue(TextRangeKt.a(0, 0), 4, strA), StructuralEqualityPolicy.a);
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            final MutableState mutableStateA = RememberSaveableKt.a(objArr, saverKt$Saver$1, (Function0) objF, composerImplO);
            TextFieldValue textFieldValue = (TextFieldValue) mutableStateA.getF();
            composerImplO.e(1947289016);
            boolean zI = (i7 == 67108864) | composerImplO.I(mutableStateA) | composerImplO.I(mutableState) | ((i4 & 896) == 256) | composerImplO.k(calendarModel) | ((29360128 & i4) == 8388608) | ((3670016 & i4) == 1048576) | composerImplO.k(locale);
            Object objF2 = composerImplO.f();
            if (zI || objF2 == composer$Companion$Empty$1) {
                final Function1 function3 = function2;
                dateInputFormat2 = dateInputFormat;
                final int i8 = i5;
                Function1<TextFieldValue, Unit> function4 = new Function1<TextFieldValue, Unit>(mutableState, function3, calendarModel, dateInputValidator, i8, locale, mutableStateA) { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$1$1
                    public final /* synthetic */ MutableState h;
                    public final /* synthetic */ Function1 i;
                    public final /* synthetic */ CalendarModel j;
                    public final /* synthetic */ DateInputValidator k;
                    public final /* synthetic */ int l;
                    public final /* synthetic */ MutableState m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.m = mutableStateA;
                    }

                    /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
                    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
                    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
                    /* JADX WARN: Code duplicated, block: B:35:0x00d1  */
                    /* JADX WARN: Code duplicated, block: B:38:0x00d7  */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        Long l2;
                        long jLongValue;
                        TextFieldValue textFieldValue2 = (TextFieldValue) obj;
                        AnnotatedString annotatedString = textFieldValue2.a;
                        String str = annotatedString.f;
                        String str2 = annotatedString.f;
                        int length = str.length();
                        String str3 = this.g.c;
                        if (length <= str3.length()) {
                            for (int i9 = 0; i9 < str2.length(); i9++) {
                                if (Character.isDigit(str2.charAt(i9))) {
                                }
                            }
                            PaddingValuesImpl paddingValuesImpl = DateInputKt.a;
                            this.m.setValue(textFieldValue2);
                            String string = StringsKt.f0(str2).toString();
                            int length2 = string.length();
                            Function1 function5 = this.i;
                            String str4 = "";
                            Long lValueOf = null;
                            MutableState mutableState2 = this.h;
                            if (length2 != 0 && string.length() >= str3.length()) {
                                CalendarDate calendarDateJ = this.j.j(string, str3);
                                DateInputValidator dateInputValidator2 = this.k;
                                IntRange intRange = dateInputValidator2.a;
                                if (calendarDateJ == null) {
                                    String str5 = dateInputValidator2.e;
                                    String upperCase = dateInputValidator2.c.a.toUpperCase(Locale.ROOT);
                                    upperCase.getClass();
                                    str4 = String.format(str5, Arrays.copyOf(new Object[]{upperCase}, 1));
                                } else {
                                    int i10 = calendarDateJ.f;
                                    long j = calendarDateJ.i;
                                    if (intRange.g(i10)) {
                                        dateInputValidator2.b.getClass();
                                        int i11 = this.l;
                                        if (i11 == 1) {
                                            Long l3 = dateInputValidator2.i;
                                            if (j >= (l3 != null ? l3.longValue() : Long.MAX_VALUE)) {
                                                str4 = dateInputValidator2.g;
                                            } else if (i11 == 2) {
                                                l2 = dateInputValidator2.h;
                                                if (l2 != null) {
                                                    jLongValue = l2.longValue();
                                                } else {
                                                    jLongValue = Long.MIN_VALUE;
                                                }
                                                if (j < jLongValue) {
                                                    str4 = dateInputValidator2.g;
                                                }
                                            }
                                        } else if (i11 == 2) {
                                            l2 = dateInputValidator2.h;
                                            if (l2 != null) {
                                                jLongValue = l2.longValue();
                                            } else {
                                                jLongValue = Long.MIN_VALUE;
                                            }
                                            if (j < jLongValue) {
                                                str4 = dateInputValidator2.g;
                                            }
                                        }
                                    } else {
                                        str4 = String.format(dateInputValidator2.f, Arrays.copyOf(new Object[]{ActualJvm_jvmKt.a(intRange.f, 7), ActualJvm_jvmKt.a(intRange.g, 7)}, 2));
                                    }
                                }
                                mutableState2.setValue(str4);
                                if (((CharSequence) mutableState2.getF()).length() == 0 && calendarDateJ != null) {
                                    lValueOf = Long.valueOf(calendarDateJ.i);
                                }
                                function5.i(lValueOf);
                            } else {
                                mutableState2.setValue("");
                                function5.i(null);
                            }
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(function4);
                objF2 = function4;
            } else {
                dateInputFormat2 = dateInputFormat;
            }
            Function1 function5 = (Function1) objF2;
            composerImplO.T(false);
            Modifier modifierJ = PaddingKt.j(modifier, 0.0f, 0.0f, 0.0f, !StringsKt.B((CharSequence) mutableState.getF()) ? 0.0f : b, 7);
            composerImplO.e(1947290848);
            boolean zI2 = composerImplO.I(mutableState);
            Object objF3 = composerImplO.f();
            if (zI2 || objF3 == composer$Companion$Empty$1) {
                objF3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                        MutableState mutableState2 = mutableState;
                        if (!StringsKt.B((CharSequence) mutableState2.getF())) {
                            String str = (String) mutableState2.getF();
                            KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
                            semanticsPropertyReceiver.b(SemanticsProperties.D, str);
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            Modifier modifierB = SemanticsModifierKt.b(modifierJ, false, (Function1) objF3);
            ComposableLambdaImpl composableLambdaImplB = ComposableLambdaKt.b(composerImplO, -591991974, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        MutableState mutableState2 = mutableState;
                        if (!StringsKt.B((CharSequence) mutableState2.getF())) {
                            TextKt.b((String) mutableState2.getF(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        }
                    }
                    return Unit.a;
                }
            });
            boolean z = !StringsKt.B((CharSequence) mutableState.getF());
            DateVisualTransformation dateVisualTransformation = new DateVisualTransformation(dateInputFormat2);
            KeyboardOptions keyboardOptions = new KeyboardOptions(false, 0, 3, 7, 17);
            datePickerColors.getClass();
            composerImpl = composerImplO;
            OutlinedTextFieldKt.a(textFieldValue, function5, modifierB, false, false, null, composableLambdaImpl, composableLambdaImpl3, null, null, composableLambdaImplB, z, dateVisualTransformation, keyboardOptions, null, true, 0, 0, null, null, null, composerImpl, (i4 << 6) & 33030144, 12779904, 0, 4001592);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            final DateInputFormat dateInputFormat3 = dateInputFormat2;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i2 | 1);
                    int iA2 = RecomposeScopeImplKt.a(i3);
                    DateInputKt.b(modifier, l, function1, calendarModel, composableLambdaImpl, composableLambdaImpl2, i, dateInputValidator, dateInputFormat3, locale, datePickerColors, (Composer) obj, iA, iA2);
                    return Unit.a;
                }
            };
        }
    }
}
