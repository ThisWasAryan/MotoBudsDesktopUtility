package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.work.Clock;
import androidx.work.Logger;
import androidx.work.impl.constraints.WorkConstraintsTracker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class ConstraintsCommandHandler {
    public static final String d = Logger.g("ConstraintsCmdHandler");
    public final Clock a;
    public final int b;
    public final WorkConstraintsTracker c;

    public ConstraintsCommandHandler(Context context, Clock clock, int i, SystemAlarmDispatcher systemAlarmDispatcher) {
        this.a = clock;
        this.b = i;
        this.c = new WorkConstraintsTracker(systemAlarmDispatcher.j.j);
    }
}
