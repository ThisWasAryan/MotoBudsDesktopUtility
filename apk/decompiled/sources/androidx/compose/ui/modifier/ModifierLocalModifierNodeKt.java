package androidx.compose.ui.modifier;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ModifierLocalModifierNodeKt {
    public static final SingleLocalMap a(Pair pair) {
        Object obj = pair.f;
        ModifierLocal modifierLocal = (ModifierLocal) obj;
        SingleLocalMap singleLocalMap = new SingleLocalMap(modifierLocal);
        ModifierLocal modifierLocal2 = (ModifierLocal) obj;
        Object obj2 = pair.g;
        if (modifierLocal2 == modifierLocal) {
            singleLocalMap.b.setValue(obj2);
            return singleLocalMap;
        }
        j.m("Check failed.");
        return null;
    }
}
