package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class DateTimeFormatBuilderKt {
    public static final void a(DateTimeFormatBuilder dateTimeFormatBuilder, Function1[] function1Arr, Function1 function1) {
        dateTimeFormatBuilder.getClass();
        if (!(dateTimeFormatBuilder instanceof AbstractDateTimeFormatBuilder)) {
            j.m("impossible");
            return;
        }
        Function1[] function1Arr2 = (Function1[]) Arrays.copyOf(function1Arr, function1Arr.length);
        TypeIntrinsics.c(1, function1);
        ((AbstractDateTimeFormatBuilder) dateTimeFormatBuilder).q(function1Arr2, function1);
    }

    public static final void b(DateTimeFormatBuilder dateTimeFormatBuilder, char c) {
        dateTimeFormatBuilder.getClass();
        dateTimeFormatBuilder.c(String.valueOf(c));
    }

    public static final void c(DateTimeFormatBuilder dateTimeFormatBuilder, String str, Function1 function1) {
        dateTimeFormatBuilder.getClass();
        if (!(dateTimeFormatBuilder instanceof AbstractDateTimeFormatBuilder)) {
            j.m("impossible");
        } else {
            TypeIntrinsics.c(1, function1);
            ((AbstractDateTimeFormatBuilder) dateTimeFormatBuilder).b(str, function1);
        }
    }
}
