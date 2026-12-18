package androidx.work.impl.constraints;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.impl.constraints.controllers.ConstraintController;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroidx/work/impl/constraints/controllers/ConstraintController;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class WorkConstraintsTracker$areAllConstraintsMet$1 extends Lambda implements Function1<ConstraintController, CharSequence> {
    public static final WorkConstraintsTracker$areAllConstraintsMet$1 g = new WorkConstraintsTracker$areAllConstraintsMet$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        ConstraintController constraintController = (ConstraintController) obj;
        constraintController.getClass();
        return constraintController.getClass().getSimpleName();
    }
}
