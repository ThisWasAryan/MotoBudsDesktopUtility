package androidx.compose.ui.semantics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "Landroidx/compose/ui/semantics/Role;", "parentValue", "<anonymous parameter 1>", "invoke-qtA-w6s", "(Landroidx/compose/ui/semantics/Role;I)Landroidx/compose/ui/semantics/Role;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SemanticsProperties$Role$1 extends Lambda implements Function2<Role, Role, Role> {
    public static final SemanticsProperties$Role$1 g = new SemanticsProperties$Role$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Role role = (Role) obj;
        int i = ((Role) obj2).a;
        return role;
    }
}
