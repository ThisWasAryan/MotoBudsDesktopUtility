package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ComposablesKt {
    public static final int a(Composer composer) {
        return composer.getP();
    }

    public static final void b() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final CompositionContext c(Composer composer) {
        composer.e(-1165786124);
        CompositionContext compositionContextE = composer.E();
        composer.G();
        return compositionContextE;
    }
}
