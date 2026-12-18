package androidx.compose.ui.graphics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002*\n\u0010\u0001\"\u00020\u00002\u00020\u0000¨\u0006\u0002"}, d2 = {"Landroid/graphics/Shader;", "Shader", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidShader_androidKt {
    public static final void a(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList2 == null) {
            if (arrayList.size() >= 2) {
                return;
            }
            j.x("colors must have length of at least 2 if colorStops is omitted.");
        } else {
            if (arrayList.size() == arrayList2.size()) {
                return;
            }
            j.x("colors and colorStops arguments must have equal length.");
        }
    }
}
