package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.StartStopTokens;
import androidx.work.impl.WorkLauncher;
import androidx.work.impl.WorkLauncherImpl;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.utils.SerialExecutorImpl;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import defpackage.j;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SystemAlarmDispatcher implements ExecutionListener {
    public static final String q = Logger.g("SystemAlarmDispatcher");
    public final Context f;
    public final TaskExecutor g;
    public final WorkTimer h;
    public final Processor i;
    public final WorkManagerImpl j;
    public final CommandHandler k;
    public final ArrayList l;
    public Intent m;
    public SystemAlarmService n;
    public final StartStopTokens o;
    public final WorkLauncher p;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AddRunnable implements Runnable {
        public final SystemAlarmDispatcher f;
        public final Intent g;
        public final int h;

        public AddRunnable(int i, Intent intent, SystemAlarmDispatcher systemAlarmDispatcher) {
            this.f = systemAlarmDispatcher;
            this.g = intent;
            this.h = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f.a(this.g, this.h);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface CommandsCompletedListener {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class DequeueAndCheckForCompletion implements Runnable {
        public final SystemAlarmDispatcher f;

        public DequeueAndCheckForCompletion(SystemAlarmDispatcher systemAlarmDispatcher) {
            this.f = systemAlarmDispatcher;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x009a A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x0015, B:6:0x0019, B:8:0x003f, B:11:0x0045, B:12:0x004c, B:13:0x004d, B:14:0x0057, B:18:0x0061, B:20:0x0069, B:21:0x006b, B:25:0x0075, B:27:0x0082, B:35:0x00a5, B:31:0x0099, B:32:0x009a, B:34:0x00a2, B:39:0x00a9, B:22:0x006c, B:23:0x0072, B:15:0x0058, B:16:0x005e), top: B:42:0x0015, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00a2 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x0015, B:6:0x0019, B:8:0x003f, B:11:0x0045, B:12:0x004c, B:13:0x004d, B:14:0x0057, B:18:0x0061, B:20:0x0069, B:21:0x006b, B:25:0x0075, B:27:0x0082, B:35:0x00a5, B:31:0x0099, B:32:0x009a, B:34:0x00a2, B:39:0x00a9, B:22:0x006c, B:23:0x0072, B:15:0x0058, B:16:0x005e), top: B:42:0x0015, inners: #1, #2 }] */
        @Override // java.lang.Runnable
        public final void run() {
            boolean zIsEmpty;
            boolean zIsEmpty2;
            SystemAlarmDispatcher systemAlarmDispatcher = this.f;
            Logger loggerE = Logger.e();
            String str = SystemAlarmDispatcher.q;
            loggerE.a(str, "Checking if commands are complete.");
            SystemAlarmDispatcher.c();
            synchronized (systemAlarmDispatcher.l) {
                try {
                    if (systemAlarmDispatcher.m != null) {
                        Logger.e().a(str, "Removing command " + systemAlarmDispatcher.m);
                        if (!((Intent) systemAlarmDispatcher.l.remove(0)).equals(systemAlarmDispatcher.m)) {
                            throw new IllegalStateException("Dequeue-d command is not the first.");
                        }
                        systemAlarmDispatcher.m = null;
                    }
                    SerialExecutorImpl serialExecutorImplC = systemAlarmDispatcher.g.c();
                    CommandHandler commandHandler = systemAlarmDispatcher.k;
                    synchronized (commandHandler.h) {
                        zIsEmpty = commandHandler.g.isEmpty();
                    }
                    if (zIsEmpty && systemAlarmDispatcher.l.isEmpty()) {
                        synchronized (serialExecutorImplC.i) {
                            zIsEmpty2 = serialExecutorImplC.f.isEmpty();
                        }
                        if (zIsEmpty2) {
                            Logger.e().a(str, "No more commands & intents.");
                            SystemAlarmService systemAlarmService = systemAlarmDispatcher.n;
                            if (systemAlarmService != null) {
                                systemAlarmService.h = true;
                                Logger.e().a(SystemAlarmService.i, "All commands completed in dispatcher");
                                WakeLocks.a();
                                systemAlarmService.stopSelf();
                            }
                        } else if (!systemAlarmDispatcher.l.isEmpty()) {
                            systemAlarmDispatcher.d();
                        }
                    } else if (!systemAlarmDispatcher.l.isEmpty()) {
                        systemAlarmDispatcher.d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public SystemAlarmDispatcher(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.f = applicationContext;
        StartStopTokens startStopTokensA = StartStopTokens.Companion.a(true);
        this.o = startStopTokensA;
        WorkManagerImpl workManagerImplC = WorkManagerImpl.c(systemAlarmService);
        this.j = workManagerImplC;
        this.k = new CommandHandler(applicationContext, workManagerImplC.b.d, startStopTokensA);
        this.h = new WorkTimer(workManagerImplC.b.g);
        Processor processor = workManagerImplC.f;
        this.i = processor;
        TaskExecutor taskExecutor = workManagerImplC.d;
        this.g = taskExecutor;
        this.p = new WorkLauncherImpl(processor, taskExecutor);
        processor.a(this);
        this.l = new ArrayList();
        this.m = null;
    }

    public static void c() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        j.m("Needs to be invoked on the main thread.");
    }

    public final void a(Intent intent, int i) {
        Logger loggerE = Logger.e();
        String str = q;
        loggerE.a(str, "Adding command " + intent + " (" + i + ")");
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            Logger.e().h(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            c();
            synchronized (this.l) {
                try {
                    ArrayList arrayList = this.l;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) obj).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.l) {
            try {
                boolean zIsEmpty = this.l.isEmpty();
                this.l.add(intent);
                if (zIsEmpty) {
                    d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void b(WorkGenerationalId workGenerationalId, boolean z) {
        Executor executorB = this.g.b();
        String str = CommandHandler.k;
        Intent intent = new Intent(this.f, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        CommandHandler.d(intent, workGenerationalId);
        executorB.execute(new AddRunnable(0, intent, this));
    }

    public final void d() {
        c();
        PowerManager.WakeLock wakeLockB = WakeLocks.b(this.f, "ProcessCommand");
        try {
            wakeLockB.acquire();
            this.j.d.d(new Runnable() { // from class: androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.1
                @Override // java.lang.Runnable
                public final void run() {
                    Executor executorB;
                    DequeueAndCheckForCompletion dequeueAndCheckForCompletion;
                    synchronized (SystemAlarmDispatcher.this.l) {
                        SystemAlarmDispatcher systemAlarmDispatcher = SystemAlarmDispatcher.this;
                        systemAlarmDispatcher.m = (Intent) systemAlarmDispatcher.l.get(0);
                    }
                    Intent intent = SystemAlarmDispatcher.this.m;
                    if (intent != null) {
                        String action = intent.getAction();
                        int intExtra = SystemAlarmDispatcher.this.m.getIntExtra("KEY_START_ID", 0);
                        Logger loggerE = Logger.e();
                        String str = SystemAlarmDispatcher.q;
                        loggerE.a(str, "Processing command " + SystemAlarmDispatcher.this.m + ", " + intExtra);
                        PowerManager.WakeLock wakeLockB2 = WakeLocks.b(SystemAlarmDispatcher.this.f, action + " (" + intExtra + ")");
                        try {
                            Logger.e().a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockB2);
                            wakeLockB2.acquire();
                            SystemAlarmDispatcher systemAlarmDispatcher2 = SystemAlarmDispatcher.this;
                            systemAlarmDispatcher2.k.a(intExtra, systemAlarmDispatcher2.m, systemAlarmDispatcher2);
                            Logger.e().a(str, "Releasing operation wake lock (" + action + ") " + wakeLockB2);
                            wakeLockB2.release();
                            executorB = SystemAlarmDispatcher.this.g.b();
                            dequeueAndCheckForCompletion = new DequeueAndCheckForCompletion(SystemAlarmDispatcher.this);
                        } catch (Throwable th) {
                            try {
                                Logger loggerE2 = Logger.e();
                                String str2 = SystemAlarmDispatcher.q;
                                loggerE2.d(str2, "Unexpected error in onHandleIntent", th);
                                Logger.e().a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockB2);
                                wakeLockB2.release();
                                executorB = SystemAlarmDispatcher.this.g.b();
                                dequeueAndCheckForCompletion = new DequeueAndCheckForCompletion(SystemAlarmDispatcher.this);
                            } catch (Throwable th2) {
                                Logger.e().a(SystemAlarmDispatcher.q, "Releasing operation wake lock (" + action + ") " + wakeLockB2);
                                wakeLockB2.release();
                                SystemAlarmDispatcher.this.g.b().execute(new DequeueAndCheckForCompletion(SystemAlarmDispatcher.this));
                                throw th2;
                            }
                        }
                        executorB.execute(dequeueAndCheckForCompletion);
                    }
                }
            });
        } finally {
            wakeLockB.release();
        }
    }
}
