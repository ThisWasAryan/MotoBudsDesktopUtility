package androidx.compose.foundation.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class SelectableGroupKt$selectableGroup$1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
    public static final SelectableGroupKt$selectableGroup$1 g = new SelectableGroupKt$selectableGroup$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.e;
        Unit unit = Unit.a;
        ((SemanticsPropertyReceiver) obj).b(semanticsPropertyKey, unit);
        return unit;
    }
}
