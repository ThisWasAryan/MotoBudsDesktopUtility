package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DateRangePickerDefaults$DateRangePickerTitle$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ DateRangePickerDefaults g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Modifier i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateRangePickerDefaults$DateRangePickerTitle$1(DateRangePickerDefaults dateRangePickerDefaults, int i, Modifier modifier, int i2) {
        super(2);
        this.g = dateRangePickerDefaults;
        this.h = i;
        this.i = modifier;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl;
        Modifier modifier;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(433);
        ComposerImpl composerImplO = ((Composer) obj).o(-1412719908);
        int i = this.h;
        int i2 = ((composerImplO.h(i) ? 4 : 2) | iA) & 19;
        Modifier modifier2 = this.i;
        if (i2 == 18 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
            modifier = modifier2;
        } else if (i == 0) {
            composerImplO.e(585816325);
            modifier = modifier2;
            TextKt.b(Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_picker_title, composerImplO), modifier, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImplO, 48, 0, 131068);
            composerImpl = composerImplO;
            composerImpl.T(false);
        } else {
            composerImpl = composerImplO;
            modifier = modifier2;
            if (i == 1) {
                composerImpl.e(585816481);
                TextKt.b(Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_input_title, composerImpl), modifier, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImpl, 48, 0, 131068);
                composerImpl = composerImpl;
                composerImpl.T(false);
            } else {
                composerImpl.e(585816611);
                composerImpl.T(false);
            }
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new DateRangePickerDefaults$DateRangePickerTitle$1(this.g, i, modifier, iA);
        }
        return Unit.a;
    }
}
