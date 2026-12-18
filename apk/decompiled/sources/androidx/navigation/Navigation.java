package androidx.navigation;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.aa;
import defpackage.h9;
import kotlin.Metadata;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/Navigation;", "", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class Navigation {
    public static final NavController a(View view) {
        view.getClass();
        NavController navController = (NavController) SequencesKt.d(SequencesKt.c(new TransformingSequence(SequencesKt.f(view, new aa(10)), new aa(11))));
        if (navController != null) {
            return navController;
        }
        h9.v(view, " does not have a NavController set", "View ");
        return null;
    }
}
