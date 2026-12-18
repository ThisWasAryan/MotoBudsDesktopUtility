package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.buds.core.metrics.UserFeedbackAction[], still in use, count: 1, list:
  (r0v1 com.motorola.buds.core.metrics.UserFeedbackAction[]) from 0x0022: INVOKE (r0v1 com.motorola.buds.core.metrics.UserFeedbackAction[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:35)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/metrics/UserFeedbackAction;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class UserFeedbackAction {
    ODF(0),
    PS(1),
    /* JADX INFO: Fake field, exist only in values array */
    LE_STORE(2);

    public static final /* synthetic */ EnumEntries j;
    public final int f;

    static {
        j = EnumEntriesKt.a(userFeedbackActionArr);
    }

    public UserFeedbackAction(int i2) {
        super(str, i);
        this.f = i2;
    }

    public static UserFeedbackAction valueOf(String str) {
        return (UserFeedbackAction) Enum.valueOf(UserFeedbackAction.class, str);
    }

    public static UserFeedbackAction[] values() {
        return (UserFeedbackAction[]) i.clone();
    }
}
