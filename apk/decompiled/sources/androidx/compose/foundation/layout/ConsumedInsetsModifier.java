package androidx.compose.foundation.layout;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalReadScope;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/layout/ConsumedInsetsModifier;", "Landroidx/compose/ui/modifier/ModifierLocalConsumer;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ConsumedInsetsModifier implements ModifierLocalConsumer {
    public final Function1 f;
    public WindowInsets g;

    public ConsumedInsetsModifier(Function1 function1) {
        this.f = function1;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalConsumer
    public final void b0(ModifierLocalReadScope modifierLocalReadScope) {
        WindowInsets windowInsets = (WindowInsets) modifierLocalReadScope.k(WindowInsetsPaddingKt.a);
        if (Intrinsics.a(windowInsets, this.g)) {
            return;
        }
        this.g = windowInsets;
        this.f.i(windowInsets);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConsumedInsetsModifier) {
            return Intrinsics.a(((ConsumedInsetsModifier) obj).f, this.f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }
}
