package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexElement;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TimePickerKt$ToggleItem$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Shape h;
    public final /* synthetic */ Function0 i;
    public final /* synthetic */ TimePickerColors j;
    public final /* synthetic */ ComposableLambdaImpl k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$ToggleItem$2(boolean z, Shape shape, Function0 function0, TimePickerColors timePickerColors, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.g = z;
        this.h = shape;
        this.i = function0;
        this.j = timePickerColors;
        this.k = composableLambdaImpl;
        this.l = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        ComposerImpl composerImpl;
        ComposableLambdaImpl composableLambdaImpl;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.l | 1);
        List list = TimePickerKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(-1937408098);
        int i2 = iA & 6;
        final boolean z = this.g;
        if (i2 == 0) {
            i = (composerImplO.c(z) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        Shape shape = this.h;
        if (i3 == 0) {
            i |= composerImplO.I(shape) ? 32 : 16;
        }
        int i4 = iA & 384;
        Function0 function0 = this.i;
        if (i4 == 0) {
            i |= composerImplO.k(function0) ? 256 : 128;
        }
        int i5 = iA & 3072;
        TimePickerColors timePickerColors = this.j;
        if (i5 == 0) {
            i |= composerImplO.I(timePickerColors) ? 2048 : 1024;
        }
        int i6 = iA & 24576;
        ComposableLambdaImpl composableLambdaImpl2 = this.k;
        if (i6 == 0) {
            i |= composerImplO.k(composableLambdaImpl2) ? 16384 : 8192;
        }
        if ((i & 9363) == 9362 && composerImplO.r()) {
            composerImplO.v();
            composableLambdaImpl = composableLambdaImpl2;
            composerImpl = composerImplO;
        } else {
            if (z) {
                timePickerColors.getClass();
            } else {
                timePickerColors.getClass();
            }
            Modifier modifierK = new ZIndexElement(z ? 0.0f : 1.0f).K(SizeKt.c);
            composerImplO.e(526522672);
            boolean z2 = (i & 14) == 4;
            Object objF = composerImplO.f();
            if (z2 || objF == Composer.Companion.a) {
                objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ToggleItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        SemanticsPropertiesKt.r((SemanticsPropertyReceiver) obj3, z);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            composerImpl = composerImplO;
            composableLambdaImpl = composableLambdaImpl2;
            ButtonKt.c(function0, SemanticsModifierKt.b(modifierK, false, (Function1) objF), false, shape, ButtonDefaults.c(0L, 0L, composerImplO, 12), new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f), null, composableLambdaImpl, composerImpl, ((i >> 6) & 14) | 12582912 | ((i << 6) & 7168) | ((i << 15) & 1879048192), 356);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new TimePickerKt$ToggleItem$2(z, shape, function0, timePickerColors, composableLambdaImpl, iA);
        }
        return Unit.a;
    }
}
