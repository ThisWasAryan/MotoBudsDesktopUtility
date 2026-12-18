package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleService;
import androidx.work.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SystemAlarmService extends LifecycleService implements SystemAlarmDispatcher.CommandsCompletedListener {
    public static final String i = Logger.g("SystemAlarmService");
    public SystemAlarmDispatcher g;
    public boolean h;

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        SystemAlarmDispatcher systemAlarmDispatcher = new SystemAlarmDispatcher(this);
        this.g = systemAlarmDispatcher;
        if (systemAlarmDispatcher.n != null) {
            Logger.e().c(SystemAlarmDispatcher.q, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            systemAlarmDispatcher.n = this;
        }
        this.h = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.h = true;
        SystemAlarmDispatcher systemAlarmDispatcher = this.g;
        systemAlarmDispatcher.getClass();
        Logger.e().a(SystemAlarmDispatcher.q, "Destroying SystemAlarmDispatcher");
        systemAlarmDispatcher.i.f(systemAlarmDispatcher);
        systemAlarmDispatcher.n = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        if (this.h) {
            Logger.e().f(i, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            SystemAlarmDispatcher systemAlarmDispatcher = this.g;
            systemAlarmDispatcher.getClass();
            Logger loggerE = Logger.e();
            String str = SystemAlarmDispatcher.q;
            loggerE.a(str, "Destroying SystemAlarmDispatcher");
            systemAlarmDispatcher.i.f(systemAlarmDispatcher);
            systemAlarmDispatcher.n = null;
            SystemAlarmDispatcher systemAlarmDispatcher2 = new SystemAlarmDispatcher(this);
            this.g = systemAlarmDispatcher2;
            if (systemAlarmDispatcher2.n != null) {
                Logger.e().c(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                systemAlarmDispatcher2.n = this;
            }
            this.h = false;
        }
        if (intent == null) {
            return 3;
        }
        this.g.a(intent, i3);
        return 3;
    }
}
