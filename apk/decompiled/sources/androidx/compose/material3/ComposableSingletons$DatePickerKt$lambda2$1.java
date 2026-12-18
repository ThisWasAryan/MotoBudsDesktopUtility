package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material.icons.filled.DateRangeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.material3.ComposableSingletons$DatePickerKt$lambda-2$1, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ComposableSingletons$DatePickerKt$lambda2$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    public static final ComposableSingletons$DatePickerKt$lambda2$1 g = new ComposableSingletons$DatePickerKt$lambda2$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && composer.r()) {
            composer.v();
        } else {
            ImageVector imageVectorD = DateRangeKt.a;
            if (imageVectorD == null) {
                ImageVector.Builder builder = new ImageVector.Builder("Filled.DateRange", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = VectorKt.a;
                SolidColor solidColor = new SolidColor(Color.b);
                PathBuilder pathBuilder = new PathBuilder();
                pathBuilder.f(9.0f, 11.0f);
                pathBuilder.d(7.0f, 11.0f);
                pathBuilder.g(2.0f);
                pathBuilder.c(2.0f);
                pathBuilder.g(-2.0f);
                pathBuilder.a();
                pathBuilder.f(13.0f, 11.0f);
                pathBuilder.c(-2.0f);
                pathBuilder.g(2.0f);
                pathBuilder.c(2.0f);
                pathBuilder.g(-2.0f);
                pathBuilder.a();
                pathBuilder.f(17.0f, 11.0f);
                pathBuilder.c(-2.0f);
                pathBuilder.g(2.0f);
                pathBuilder.c(2.0f);
                pathBuilder.g(-2.0f);
                pathBuilder.a();
                pathBuilder.f(19.0f, 4.0f);
                pathBuilder.c(-1.0f);
                pathBuilder.d(18.0f, 2.0f);
                pathBuilder.c(-2.0f);
                pathBuilder.g(2.0f);
                pathBuilder.d(8.0f, 4.0f);
                pathBuilder.d(8.0f, 2.0f);
                pathBuilder.d(6.0f, 2.0f);
                pathBuilder.g(2.0f);
                pathBuilder.d(5.0f, 4.0f);
                pathBuilder.b(-1.11f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                pathBuilder.d(3.0f, 20.0f);
                pathBuilder.b(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                pathBuilder.c(14.0f);
                pathBuilder.b(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                pathBuilder.d(21.0f, 6.0f);
                pathBuilder.b(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                pathBuilder.a();
                pathBuilder.f(19.0f, 20.0f);
                pathBuilder.d(5.0f, 20.0f);
                pathBuilder.d(5.0f, 9.0f);
                pathBuilder.c(14.0f);
                pathBuilder.g(11.0f);
                pathBuilder.a();
                builder.b(1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0, 0, 2, solidColor, null, "", pathBuilder.a);
                imageVectorD = builder.d();
                DateRangeKt.a = imageVectorD;
            }
            IconKt.b(imageVectorD, Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_switch_to_calendar_mode, composer), null, 0L, composer, 0, 12);
        }
        return Unit.a;
    }
}
