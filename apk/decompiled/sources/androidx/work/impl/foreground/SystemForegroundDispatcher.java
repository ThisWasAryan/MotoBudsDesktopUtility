package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.work.ForegroundInfo;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.ConstraintsState;
import androidx.work.impl.constraints.OnConstraintsStateChangedListener;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;
import androidx.work.impl.utils.StopWorkRunnable;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import defpackage.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SystemForegroundDispatcher implements OnConstraintsStateChangedListener, ExecutionListener {
    public static final String o = Logger.g("SystemFgDispatcher");
    public final WorkManagerImpl f;
    public final TaskExecutor g;
    public final Object h = new Object();
    public WorkGenerationalId i;
    public final LinkedHashMap j;
    public final HashMap k;
    public final HashMap l;
    public final WorkConstraintsTracker m;
    public SystemForegroundService n;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Callback {
    }

    public SystemForegroundDispatcher(Context context) {
        WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
        this.f = workManagerImplC;
        this.g = workManagerImplC.d;
        this.i = null;
        this.j = new LinkedHashMap();
        this.l = new HashMap();
        this.k = new HashMap();
        this.m = new WorkConstraintsTracker(workManagerImplC.j);
        workManagerImplC.f.a(this);
    }

    public final void a(Intent intent) {
        if (this.n == null) {
            j.m("handleNotify was called on the destroyed dispatcher");
            return;
        }
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        WorkGenerationalId workGenerationalId = new WorkGenerationalId(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        Logger.e().a(o, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            j.x("Notification passed in the intent was null.");
            return;
        }
        ForegroundInfo foregroundInfo = new ForegroundInfo(intExtra, intExtra2, notification);
        LinkedHashMap linkedHashMap = this.j;
        linkedHashMap.put(workGenerationalId, foregroundInfo);
        ForegroundInfo foregroundInfo2 = (ForegroundInfo) linkedHashMap.get(this.i);
        if (foregroundInfo2 == null) {
            this.i = workGenerationalId;
        } else {
            this.n.i.notify(intExtra, notification);
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                i |= ((ForegroundInfo) ((Map.Entry) it.next()).getValue()).b;
            }
            foregroundInfo = new ForegroundInfo(foregroundInfo2.a, i, foregroundInfo2.c);
        }
        this.n.e(foregroundInfo.a, foregroundInfo.b, foregroundInfo.c);
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void b(WorkGenerationalId workGenerationalId, boolean z) {
        Map.Entry entry;
        synchronized (this.h) {
            try {
                Job job = ((WorkSpec) this.k.remove(workGenerationalId)) != null ? (Job) this.l.remove(workGenerationalId) : null;
                if (job != null) {
                    job.i(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ForegroundInfo foregroundInfo = (ForegroundInfo) this.j.remove(workGenerationalId);
        if (workGenerationalId.equals(this.i)) {
            if (this.j.size() > 0) {
                Iterator it = this.j.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.i = (WorkGenerationalId) entry.getKey();
                if (this.n != null) {
                    ForegroundInfo foregroundInfo2 = (ForegroundInfo) entry.getValue();
                    this.n.e(foregroundInfo2.a, foregroundInfo2.b, foregroundInfo2.c);
                    this.n.c(foregroundInfo2.a);
                }
            } else {
                this.i = null;
            }
        }
        SystemForegroundService systemForegroundService = this.n;
        if (foregroundInfo == null || systemForegroundService == null) {
            return;
        }
        Logger.e().a(o, "Removing Notification (id: " + foregroundInfo.a + ", workSpecId: " + workGenerationalId + ", notificationType: " + foregroundInfo.b);
        systemForegroundService.c(foregroundInfo.a);
    }

    public final void c() {
        this.n = null;
        synchronized (this.h) {
            try {
                Iterator it = this.l.values().iterator();
                while (it.hasNext()) {
                    ((Job) it.next()).i(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f.f.f(this);
    }

    @Override // androidx.work.impl.constraints.OnConstraintsStateChangedListener
    public final void d(WorkSpec workSpec, ConstraintsState constraintsState) {
        if (constraintsState instanceof ConstraintsState.ConstraintsNotMet) {
            String str = workSpec.id;
            Logger.e().a(o, "Constraints unmet for WorkSpec " + str);
            WorkGenerationalId workGenerationalIdA = WorkSpecKt.a(workSpec);
            int i = ((ConstraintsState.ConstraintsNotMet) constraintsState).a;
            WorkManagerImpl workManagerImpl = this.f;
            workManagerImpl.d.d(new StopWorkRunnable(workManagerImpl.f, new StartStopToken(workGenerationalIdA), true, i));
        }
    }

    public final void e(int i) {
        Logger.e().f(o, "Foreground service timed out, FGS type: " + i);
        for (Map.Entry entry : this.j.entrySet()) {
            if (((ForegroundInfo) entry.getValue()).b == i) {
                WorkGenerationalId workGenerationalId = (WorkGenerationalId) entry.getKey();
                WorkManagerImpl workManagerImpl = this.f;
                workManagerImpl.d.d(new StopWorkRunnable(workManagerImpl.f, new StartStopToken(workGenerationalId), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.n;
        if (systemForegroundService != null) {
            systemForegroundService.f();
        }
    }
}
