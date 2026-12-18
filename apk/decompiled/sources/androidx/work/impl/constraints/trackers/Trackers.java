package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/impl/constraints/trackers/Trackers;", "", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class Trackers {
    public final Context a;
    public final ConstraintTracker b;
    public final BatteryNotLowTracker c;
    public final ConstraintTracker d;
    public final ConstraintTracker e;

    public Trackers(Context context, WorkManagerTaskExecutor workManagerTaskExecutor) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        BatteryChargingTracker batteryChargingTracker = new BatteryChargingTracker(applicationContext, workManagerTaskExecutor);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        BatteryNotLowTracker batteryNotLowTracker = new BatteryNotLowTracker(applicationContext2, workManagerTaskExecutor);
        Context applicationContext3 = context.getApplicationContext();
        applicationContext3.getClass();
        String str = NetworkStateTrackerKt.a;
        NetworkStateTracker24 networkStateTracker24 = new NetworkStateTracker24(applicationContext3, workManagerTaskExecutor);
        Context applicationContext4 = context.getApplicationContext();
        applicationContext4.getClass();
        StorageNotLowTracker storageNotLowTracker = new StorageNotLowTracker(applicationContext4, workManagerTaskExecutor);
        this.a = context;
        this.b = batteryChargingTracker;
        this.c = batteryNotLowTracker;
        this.d = networkStateTracker24;
        this.e = storageNotLowTracker;
    }
}
