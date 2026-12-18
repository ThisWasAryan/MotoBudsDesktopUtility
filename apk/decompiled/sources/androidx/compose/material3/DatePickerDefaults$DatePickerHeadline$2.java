package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DatePickerDefaults$DatePickerHeadline$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ DatePickerDefaults g;
    public final /* synthetic */ Long h;
    public final /* synthetic */ int i;
    public final /* synthetic */ DatePickerFormatter j;
    public final /* synthetic */ Modifier k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerDefaults$DatePickerHeadline$2(DatePickerDefaults datePickerDefaults, Long l, int i, DatePickerFormatter datePickerFormatter, Modifier modifier, int i2) {
        super(2);
        this.g = datePickerDefaults;
        this.h = l;
        this.i = i;
        this.j = datePickerFormatter;
        this.k = modifier;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(27649);
        ComposerImpl composerImplO = ((Composer) obj).o(1502835813);
        Long l = this.h;
        int i = (composerImplO.I(l) ? 4 : 2) | iA;
        int i2 = this.i;
        int i3 = i | (composerImplO.h(i2) ? 32 : 16);
        DatePickerFormatter datePickerFormatter = this.j;
        int i4 = (i3 | (composerImplO.I(datePickerFormatter) ? 256 : 128)) & 1171;
        Modifier modifier = this.k;
        if (i4 == 1170 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
        } else {
            Locale localeA = ActualAndroid_androidKt.a(composerImplO);
            String strA = datePickerFormatter.a(l, localeA, false);
            String strA2 = datePickerFormatter.a(l, localeA, true);
            composerImplO.e(729793187);
            String strA3 = "";
            if (strA2 == null) {
                if (i2 == 0) {
                    composerImplO.e(729793403);
                    strA2 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_no_selection_description, composerImplO);
                    composerImplO.T(false);
                } else if (i2 == 1) {
                    composerImplO.e(729793488);
                    strA2 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_no_input_description, composerImplO);
                    composerImplO.T(false);
                } else {
                    composerImplO.e(1148763725);
                    composerImplO.T(false);
                    strA2 = "";
                }
            }
            composerImplO.T(false);
            composerImplO.e(729793596);
            if (strA == null) {
                if (i2 == 0) {
                    composerImplO.e(729793668);
                    strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_headline, composerImplO);
                    composerImplO.T(false);
                } else if (i2 == 1) {
                    composerImplO.e(729793739);
                    strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_headline, composerImplO);
                    composerImplO.T(false);
                } else {
                    composerImplO.e(1148771196);
                    composerImplO.T(false);
                    strA = "";
                }
            }
            composerImplO.T(false);
            if (i2 == 0) {
                composerImplO.e(729793899);
                strA3 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_headline_description, composerImplO);
                composerImplO.T(false);
            } else if (i2 == 1) {
                composerImplO.e(729793981);
                strA3 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_headline_description, composerImplO);
                composerImplO.T(false);
            } else {
                composerImplO.e(1148779039);
                composerImplO.T(false);
            }
            final String str = String.format(strA3, Arrays.copyOf(new Object[]{strA2}, 1));
            composerImplO.e(729794183);
            boolean zI = composerImplO.I(str);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj3;
                        SemanticsPropertiesKt.m(semanticsPropertyReceiver, 0);
                        SemanticsPropertiesKt.k(semanticsPropertyReceiver, str);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            composerImpl = composerImplO;
            TextKt.b(strA, SemanticsModifierKt.b(modifier, false, (Function1) objF), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, composerImpl, 0, 3072, 122876);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new DatePickerDefaults$DatePickerHeadline$2(this.g, l, i2, datePickerFormatter, modifier, iA);
        }
        return Unit.a;
    }
}
