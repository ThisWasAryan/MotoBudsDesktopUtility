package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ClipScrollableContainerKt {
    public static final Modifier a;
    public static final Modifier b;

    static {
        ClipScrollableContainerKt$HorizontalScrollableClipModifier$1 clipScrollableContainerKt$HorizontalScrollableClipModifier$1 = new ClipScrollableContainerKt$HorizontalScrollableClipModifier$1();
        Modifier.Companion companion = Modifier.Companion.f;
        a = ClipKt.a(companion, clipScrollableContainerKt$HorizontalScrollableClipModifier$1);
        b = ClipKt.a(companion, new ClipScrollableContainerKt$VerticalScrollableClipModifier$1());
    }

    public static final Modifier a(Modifier modifier, Orientation orientation) {
        return modifier.K(orientation == Orientation.f ? b : a);
    }
}
