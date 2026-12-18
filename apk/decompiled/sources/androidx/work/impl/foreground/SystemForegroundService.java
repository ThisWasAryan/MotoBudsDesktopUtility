package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleService;
import androidx.work.Logger;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.WorkerWrapper;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;
import androidx.work.impl.utils.CancelWorkRunnable;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SystemForegroundService extends LifecycleService implements SystemForegroundDispatcher.Callback {
    public static final String j = Logger.g("SystemFgService");
    public boolean g;
    public SystemForegroundDispatcher h;
    public NotificationManager i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api29Impl {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api31Impl {
    }

    public final void c(int i) {
        this.i.cancel(i);
    }

    public final void d() {
        this.i = (NotificationManager) getApplicationContext().getSystemService("notification");
        SystemForegroundDispatcher systemForegroundDispatcher = new SystemForegroundDispatcher(getApplicationContext());
        this.h = systemForegroundDispatcher;
        if (systemForegroundDispatcher.n != null) {
            Logger.e().c(SystemForegroundDispatcher.o, "A callback already exists.");
        } else {
            systemForegroundDispatcher.n = this;
        }
    }

    public final void e(int i, int i2, Notification notification) {
        String str = j;
        try {
            startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException e) {
            Logger.e().i(str, "Unable to start foreground service", e);
        } catch (SecurityException e2) {
            Logger.e().i(str, "Unable to start foreground service", e2);
        }
    }

    public final void f() {
        this.g = true;
        Logger.e().a(j, "Shutting down.");
        stopForeground(true);
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        d();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.h.c();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.g) {
            Logger.e().f(j, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.h.c();
            d();
            this.g = false;
        }
        if (intent == null) {
            return 3;
        }
        final SystemForegroundDispatcher systemForegroundDispatcher = this.h;
        systemForegroundDispatcher.getClass();
        String str = SystemForegroundDispatcher.o;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            Logger.e().f(str, "Started foreground service " + intent);
            final String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            systemForegroundDispatcher.g.d(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundDispatcher.1
                public final /* synthetic */ String f;

                public AnonymousClass1() {
                    str = stringExtra;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    WorkSpec workSpec;
                    Processor processor = SystemForegroundDispatcher.this.f.f;
                    String str2 = str;
                    synchronized (processor.k) {
                        try {
                            WorkerWrapper workerWrapperC = processor.c(str2);
                            workSpec = workerWrapperC != null ? workerWrapperC.a : null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (workSpec == null || !workSpec.hasConstraints()) {
                        return;
                    }
                    synchronized (SystemForegroundDispatcher.this.h) {
                        SystemForegroundDispatcher.this.k.put(WorkSpecKt.a(workSpec), workSpec);
                        SystemForegroundDispatcher systemForegroundDispatcher2 = SystemForegroundDispatcher.this;
                        SystemForegroundDispatcher.this.l.put(WorkSpecKt.a(workSpec), WorkConstraintsTrackerKt.a(systemForegroundDispatcher2.m, workSpec, systemForegroundDispatcher2.g.a(), SystemForegroundDispatcher.this));
                    }
                }
            });
            systemForegroundDispatcher.a(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            systemForegroundDispatcher.a(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            Logger.e().f(str, "Stopping foreground service");
            SystemForegroundService systemForegroundService = systemForegroundDispatcher.n;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.f();
            return 3;
        }
        Logger.e().f(str, "Stopping foreground work for " + intent);
        String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra2 == null || TextUtils.isEmpty(stringExtra2)) {
            return 3;
        }
        WorkManagerImpl workManagerImpl = systemForegroundDispatcher.f;
        UUID uuidFromString = UUID.fromString(stringExtra2);
        workManagerImpl.getClass();
        CancelWorkRunnable.b(workManagerImpl, uuidFromString);
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.h.e(2048);
    }

    public final void onTimeout(int i, int i2) {
        this.h.e(i2);
    }
}
