package coil3.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ContextsKt {
    public static final Drawable a(Context context, int i) {
        Drawable drawableA = AppCompatResources.a(context, i);
        if (drawableA != null) {
            return drawableA;
        }
        h9.g(wa.e(i, "Invalid resource ID: "));
        return null;
    }
}
