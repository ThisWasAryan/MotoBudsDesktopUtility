package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.node.UiApplier;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class VectorComposeKt {
    public static final void a(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        ComposerImpl composerImplO = composer.o(-213417674);
        composerImplO.I(str);
        composerImplO.g(f);
        composerImplO.g(f2);
        composerImplO.g(f3);
        composerImplO.g(f4);
        composerImplO.g(f5);
        composerImplO.g(f6);
        composerImplO.g(f7);
        composerImplO.n0();
        if ((i & 1) != 0 && !composerImplO.Z()) {
            composerImplO.v();
        }
        composerImplO.U();
        composerImplO.e(-548224868);
        UiApplier uiApplier = composerImplO.a;
        ComposablesKt.b();
        throw null;
    }

    public static final void b(List list, int i, String str, Brush brush, float f, Brush brush2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7, Composer composer, int i4) {
        ComposerImpl composerImplO = composer.o(-1478270750);
        composerImplO.e(1886828752);
        UiApplier uiApplier = composerImplO.a;
        ComposablesKt.b();
        throw null;
    }
}
