package com.motorola.budslib.kmp.sdk.constant.configs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/CheckpointActionData;", "", "Action", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CheckpointActionData {
    public int a;
    public Action b;
    public int c;
    public String d;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.motorola.budslib.kmp.sdk.constant.configs.CheckpointActionData$Action[], still in use, count: 1, list:
  (r0v4 com.motorola.budslib.kmp.sdk.constant.configs.CheckpointActionData$Action[]) from 0x017b: INVOKE (r0v4 com.motorola.budslib.kmp.sdk.constant.configs.CheckpointActionData$Action[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:380)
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
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/CheckpointActionData$Action;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Action {
        /* JADX INFO: Fake field, exist only in values array */
        EF1(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF2(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF4(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF4(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF5(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF6(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF7(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF8(true),
        /* JADX INFO: Fake field, exist only in values array */
        EF9(true),
        /* JADX INFO: Fake field, exist only in values array */
        EF10(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF11(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF12(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF13(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF14(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF15(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF1(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF2(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF1(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF2(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF1(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF2(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF1(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF2(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF1(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF2(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF1(true),
        /* JADX INFO: Fake field, exist only in values array */
        EF0(true),
        /* JADX INFO: Fake field, exist only in values array */
        EF1(false),
        g(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF308(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF319(false),
        /* JADX INFO: Fake field, exist only in values array */
        EF330(false);

        public static final /* synthetic */ EnumEntries i;
        public final boolean f;

        static {
            i = EnumEntriesKt.a(actionArr);
        }

        public Action(boolean z) {
            super(str, i);
            this.f = z;
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public static Action[] values() {
            return (Action[]) h.clone();
        }
    }
}
