package com.google.firebase.messaging;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.cloudmessaging.zzab;
import com.google.android.gms.cloudmessaging.zzv;
import com.google.android.gms.cloudmessaging.zzy;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Subscriber;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.internal.DataCollectionConfigStorage;
import defpackage.e1;
import defpackage.n4;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {
    public static Store k;
    public static Provider l = new n4(1);
    public static ScheduledThreadPoolExecutor m;
    public final FirebaseApp a;
    public final FirebaseInstanceIdInternal b;
    public final Context c;
    public final GmsRpc d;
    public final RequestDeduplicator e;
    public final AutoInit f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final Metadata i;
    public boolean j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AutoInit {
        public final Subscriber a;
        public boolean b;
        public Boolean c;

        public AutoInit(Subscriber subscriber) {
            this.a = subscriber;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.google.firebase.messaging.e] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final synchronized boolean a() {
            boolean z;
            boolean zBooleanValue;
            try {
                synchronized (this) {
                    try {
                        if (!this.b) {
                            Boolean boolB = b();
                            this.c = boolB;
                            if (boolB == null) {
                                this.a.a(new EventHandler() { // from class: com.google.firebase.messaging.e
                                    @Override // com.google.firebase.events.EventHandler
                                    public final void a() {
                                        FirebaseMessaging.AutoInit autoInit = this.a;
                                        if (autoInit.a()) {
                                            FirebaseMessaging.this.g();
                                        }
                                    }
                                });
                            }
                            this.b = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return zBooleanValue;
            } catch (Throwable th2) {
                throw th2;
            }
            Boolean bool = this.c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                FirebaseApp firebaseApp = FirebaseMessaging.this.a;
                firebaseApp.a();
                DataCollectionConfigStorage dataCollectionConfigStorage = (DataCollectionConfigStorage) firebaseApp.g.get();
                synchronized (dataCollectionConfigStorage) {
                    z = dataCollectionConfigStorage.b;
                }
                zBooleanValue = z;
            }
            return zBooleanValue;
        }

        public final Boolean b() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            FirebaseApp firebaseApp = FirebaseMessaging.this.a;
            firebaseApp.a();
            Context context = firebaseApp.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    public FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi, Provider provider3, Subscriber subscriber) {
        firebaseApp.a();
        Context context = firebaseApp.a;
        final Metadata metadata = new Metadata(context);
        final GmsRpc gmsRpc = new GmsRpc(firebaseApp, metadata, provider, provider2, firebaseInstallationsApi);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new NamedThreadFactory("Firebase-Messaging-Task"));
        final int i = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("Firebase-Messaging-File-Io"));
        final int i2 = 0;
        this.j = false;
        l = provider3;
        this.a = firebaseApp;
        this.b = firebaseInstanceIdInternal;
        this.f = new AutoInit(subscriber);
        firebaseApp.a();
        final Context context2 = firebaseApp.a;
        this.c = context2;
        FcmLifecycleCallbacks fcmLifecycleCallbacks = new FcmLifecycleCallbacks();
        this.i = metadata;
        this.d = gmsRpc;
        this.e = new RequestDeduplicator(executorServiceNewSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        firebaseApp.a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(fcmLifecycleCallbacks);
        } else {
            Log.w("FirebaseMessaging", "Context " + context + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.c();
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: com.google.firebase.messaging.b
            public final /* synthetic */ FirebaseMessaging g;

            {
                this.g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task taskD;
                int i3 = i2;
                FirebaseMessaging firebaseMessaging = this.g;
                switch (i3) {
                    case 0:
                        if (firebaseMessaging.f.a()) {
                            firebaseMessaging.g();
                        }
                        break;
                    default:
                        final Context context3 = firebaseMessaging.c;
                        ProxyNotificationInitializer.a(context3);
                        GmsRpc gmsRpc2 = firebaseMessaging.d;
                        final boolean zF = firebaseMessaging.f();
                        SharedPreferences sharedPreferencesA = ProxyNotificationPreferences.a(context3);
                        int i4 = 0;
                        if (!sharedPreferencesA.contains("proxy_retention") || sharedPreferencesA.getBoolean("proxy_retention", false) != zF) {
                            Rpc rpc = gmsRpc2.c;
                            if (rpc.c.a() >= 241100000) {
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("proxy_retention", zF);
                                taskD = zzv.a(rpc.b).b(4, bundle);
                            } else {
                                taskD = Tasks.d(new IOException("SERVICE_NOT_AVAILABLE"));
                            }
                            taskD.e(new e1(i4), new OnSuccessListener() { // from class: com.google.firebase.messaging.g
                                @Override // com.google.android.gms.tasks.OnSuccessListener
                                public final void d(Object obj) {
                                    SharedPreferences.Editor editorEdit = ProxyNotificationPreferences.a(context3).edit();
                                    editorEdit.putBoolean("proxy_retention", zF);
                                    editorEdit.apply();
                                }
                            });
                        }
                        if (firebaseMessaging.f()) {
                            firebaseMessaging.e();
                        }
                        break;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("Firebase-Messaging-Topics-Io"));
        Tasks.c(scheduledThreadPoolExecutor2, new Callable() { // from class: com.google.firebase.messaging.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                TopicsStore topicsStore;
                Context context3 = context2;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
                FirebaseMessaging firebaseMessaging = this;
                Metadata metadata2 = metadata;
                GmsRpc gmsRpc2 = gmsRpc;
                synchronized (TopicsStore.class) {
                    try {
                        WeakReference weakReference = TopicsStore.b;
                        TopicsStore topicsStore2 = weakReference != null ? (TopicsStore) weakReference.get() : null;
                        if (topicsStore2 == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            topicsStore = new TopicsStore();
                            synchronized (topicsStore) {
                                topicsStore.a = SharedPreferencesQueue.a(sharedPreferences, scheduledThreadPoolExecutor3);
                            }
                            TopicsStore.b = new WeakReference(topicsStore);
                        } else {
                            topicsStore = topicsStore2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new TopicsSubscriber(firebaseMessaging, metadata2, topicsStore, gmsRpc2, context3, scheduledThreadPoolExecutor3);
            }
        }).e(scheduledThreadPoolExecutor, new c(i2, this));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: com.google.firebase.messaging.b
            public final /* synthetic */ FirebaseMessaging g;

            {
                this.g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task taskD;
                int i3 = i;
                FirebaseMessaging firebaseMessaging = this.g;
                switch (i3) {
                    case 0:
                        if (firebaseMessaging.f.a()) {
                            firebaseMessaging.g();
                        }
                        break;
                    default:
                        final Context context3 = firebaseMessaging.c;
                        ProxyNotificationInitializer.a(context3);
                        GmsRpc gmsRpc2 = firebaseMessaging.d;
                        final boolean zF = firebaseMessaging.f();
                        SharedPreferences sharedPreferencesA = ProxyNotificationPreferences.a(context3);
                        int i4 = 0;
                        if (!sharedPreferencesA.contains("proxy_retention") || sharedPreferencesA.getBoolean("proxy_retention", false) != zF) {
                            Rpc rpc = gmsRpc2.c;
                            if (rpc.c.a() >= 241100000) {
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("proxy_retention", zF);
                                taskD = zzv.a(rpc.b).b(4, bundle);
                            } else {
                                taskD = Tasks.d(new IOException("SERVICE_NOT_AVAILABLE"));
                            }
                            taskD.e(new e1(i4), new OnSuccessListener() { // from class: com.google.firebase.messaging.g
                                @Override // com.google.android.gms.tasks.OnSuccessListener
                                public final void d(Object obj) {
                                    SharedPreferences.Editor editorEdit = ProxyNotificationPreferences.a(context3).edit();
                                    editorEdit.putBoolean("proxy_retention", zF);
                                    editorEdit.apply();
                                }
                            });
                        }
                        if (firebaseMessaging.f()) {
                            firebaseMessaging.e();
                        }
                        break;
                }
            }
        });
    }

    public static void b(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (m == null) {
                    m = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
                }
                m.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized Store c(Context context) {
        try {
            if (k == null) {
                k = new Store(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return k;
    }

    @NonNull
    @Keep
    public static synchronized FirebaseMessaging getInstance(@NonNull FirebaseApp firebaseApp) {
        FirebaseMessaging firebaseMessaging;
        firebaseApp.a();
        firebaseMessaging = (FirebaseMessaging) firebaseApp.d.a(FirebaseMessaging.class);
        Preconditions.g(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public final String a() throws IOException {
        Task taskG;
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.b;
        if (firebaseInstanceIdInternal != null) {
            try {
                return (String) Tasks.a(firebaseInstanceIdInternal.b());
            } catch (InterruptedException | ExecutionException e) {
                throw new IOException(e);
            }
        }
        final Store.Token tokenD = d();
        if (!i(tokenD)) {
            return tokenD.a;
        }
        final String strB = Metadata.b(this.a);
        final RequestDeduplicator requestDeduplicator = this.e;
        synchronized (requestDeduplicator) {
            taskG = (Task) requestDeduplicator.b.get(strB);
            if (taskG == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + strB);
                }
                GmsRpc gmsRpc = this.d;
                taskG = gmsRpc.a(gmsRpc.c(Metadata.b(gmsRpc.a), "*", new Bundle())).n(this.h, new SuccessContinuation() { // from class: com.google.firebase.messaging.d
                    @Override // com.google.android.gms.tasks.SuccessContinuation
                    public final Task a(Object obj) {
                        FirebaseMessaging firebaseMessaging = this.a;
                        String str = strB;
                        Store.Token token = tokenD;
                        String str2 = (String) obj;
                        Store storeC = FirebaseMessaging.c(firebaseMessaging.c);
                        FirebaseApp firebaseApp = firebaseMessaging.a;
                        firebaseApp.a();
                        String strC = "[DEFAULT]".equals(firebaseApp.b) ? "" : firebaseApp.c();
                        String strA = firebaseMessaging.i.a();
                        synchronized (storeC) {
                            String strA2 = Store.Token.a(System.currentTimeMillis(), str2, strA);
                            if (strA2 != null) {
                                SharedPreferences.Editor editorEdit = storeC.a.edit();
                                editorEdit.putString(strC + "|T|" + str + "|*", strA2);
                                editorEdit.commit();
                            }
                        }
                        if (token == null || !str2.equals(token.a)) {
                            FirebaseApp firebaseApp2 = firebaseMessaging.a;
                            firebaseApp2.a();
                            if ("[DEFAULT]".equals(firebaseApp2.b)) {
                                if (Log.isLoggable("FirebaseMessaging", 3)) {
                                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                                    firebaseApp2.a();
                                    sb.append(firebaseApp2.b);
                                    Log.d("FirebaseMessaging", sb.toString());
                                }
                                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                                intent.putExtra("token", str2);
                                new FcmBroadcastProcessor(firebaseMessaging.c).b(intent);
                            }
                        }
                        return Tasks.e(str2);
                    }
                }).g(requestDeduplicator.a, new Continuation() { // from class: com.google.firebase.messaging.h
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object c(Task task) {
                        RequestDeduplicator requestDeduplicator2 = requestDeduplicator;
                        String str = strB;
                        synchronized (requestDeduplicator2) {
                            requestDeduplicator2.b.remove(str);
                        }
                        return task;
                    }
                });
                requestDeduplicator.b.put(strB, taskG);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + strB);
            }
        }
        try {
            return (String) Tasks.a(taskG);
        } catch (InterruptedException | ExecutionException e2) {
            throw new IOException(e2);
        }
    }

    public final Store.Token d() {
        Store.Token tokenB;
        Store storeC = c(this.c);
        FirebaseApp firebaseApp = this.a;
        firebaseApp.a();
        String strC = "[DEFAULT]".equals(firebaseApp.b) ? "" : firebaseApp.c();
        String strB = Metadata.b(this.a);
        synchronized (storeC) {
            tokenB = Store.Token.b(storeC.a.getString(strC + "|T|" + strB + "|*", null));
        }
        return tokenB;
    }

    public final void e() {
        Rpc rpc = this.d.c;
        (rpc.c.a() >= 241100000 ? zzv.a(rpc.b).c(5, Bundle.EMPTY).f(zzy.f, zzab.f) : Tasks.d(new IOException("SERVICE_NOT_AVAILABLE"))).e(this.g, new defpackage.f(6, this));
    }

    public final boolean f() {
        Context context = this.c;
        ProxyNotificationInitializer.a(context);
        if (Binder.getCallingUid() != context.getApplicationInfo().uid) {
            Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
            return false;
        }
        if ("com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "GMS core is set for proxying");
            }
            FirebaseApp firebaseApp = this.a;
            firebaseApp.a();
            if (firebaseApp.d.a(AnalyticsConnector.class) != null) {
                return true;
            }
            if (MessagingAnalytics.a() && l != null) {
                return true;
            }
        }
        return false;
    }

    public final void g() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.b;
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.a();
        } else if (i(d())) {
            synchronized (this) {
                if (!this.j) {
                    h(0L);
                }
            }
        }
    }

    public final synchronized void h(long j) {
        b(new SyncTask(this, Math.min(Math.max(30L, 2 * j), 28800L)), j);
        this.j = true;
    }

    public final boolean i(Store.Token token) {
        if (token != null) {
            return System.currentTimeMillis() > token.c + 604800000 || !this.i.a().equals(token.b);
        }
        return true;
    }
}
