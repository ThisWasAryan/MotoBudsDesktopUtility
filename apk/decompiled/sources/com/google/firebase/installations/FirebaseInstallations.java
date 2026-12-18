package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.gms.tasks.zzw;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.internal.FidListener;
import com.google.firebase.installations.internal.FidListenerHandle;
import com.google.firebase.installations.local.IidStore;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import com.google.firebase.installations.remote.FirebaseInstallationServiceClient;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.installations.time.SystemClock;
import defpackage.g6;
import defpackage.k4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallations implements FirebaseInstallationsApi {
    public static final Object m = new Object();
    public final FirebaseApp a;
    public final FirebaseInstallationServiceClient b;
    public final PersistedInstallation c;
    public final Utils d;
    public final Lazy e;
    public final RandomFidGenerator f;
    public final Object g;
    public final ExecutorService h;
    public final Executor i;
    public String j;
    public final HashSet k;
    public final ArrayList l;

    /* JADX INFO: renamed from: com.google.firebase.installations.FirebaseInstallations$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 implements FidListenerHandle {
    }

    /* JADX INFO: renamed from: com.google.firebase.installations.FirebaseInstallations$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            b = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            a = iArr2;
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[1] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        new ThreadFactory() { // from class: com.google.firebase.installations.FirebaseInstallations.1
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.a.getAndIncrement())));
            }
        };
    }

    public FirebaseInstallations(FirebaseApp firebaseApp, Provider provider, ExecutorService executorService, Executor executor) {
        firebaseApp.a();
        FirebaseInstallationServiceClient firebaseInstallationServiceClient = new FirebaseInstallationServiceClient(firebaseApp.a, provider);
        PersistedInstallation persistedInstallation = new PersistedInstallation(firebaseApp);
        if (SystemClock.a == null) {
            SystemClock.a = new SystemClock();
        }
        SystemClock systemClock = SystemClock.a;
        if (Utils.c == null) {
            Utils.c = new Utils(systemClock);
        }
        Utils utils = Utils.c;
        Lazy lazy = new Lazy(new k4(2, firebaseApp));
        RandomFidGenerator randomFidGenerator = new RandomFidGenerator();
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = firebaseApp;
        this.b = firebaseInstallationServiceClient;
        this.c = persistedInstallation;
        this.d = utils;
        this.e = lazy;
        this.f = randomFidGenerator;
        this.h = executorService;
        this.i = executor;
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    public final Task a() {
        d();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        GetAuthTokenListener getAuthTokenListener = new GetAuthTokenListener(this.d, taskCompletionSource);
        synchronized (this.g) {
            this.l.add(getAuthTokenListener);
        }
        zzw zzwVar = taskCompletionSource.a;
        this.h.execute(new g6(this, 1));
        return zzwVar;
    }

    public final void b() {
        PersistedInstallationEntry persistedInstallationEntryC;
        synchronized (m) {
            try {
                FirebaseApp firebaseApp = this.a;
                firebaseApp.a();
                CrossProcessLock crossProcessLockA = CrossProcessLock.a(firebaseApp.a);
                try {
                    persistedInstallationEntryC = this.c.c();
                    if (persistedInstallationEntryC.f() == PersistedInstallation.RegistrationStatus.g || persistedInstallationEntryC.f() == PersistedInstallation.RegistrationStatus.f) {
                        String strE = e(persistedInstallationEntryC);
                        PersistedInstallation persistedInstallation = this.c;
                        PersistedInstallationEntry.Builder builderH = persistedInstallationEntryC.h();
                        builderH.d(strE);
                        builderH.f(PersistedInstallation.RegistrationStatus.h);
                        persistedInstallationEntryC = builderH.a();
                        persistedInstallation.b(persistedInstallationEntryC);
                    }
                    if (crossProcessLockA != null) {
                        crossProcessLockA.b();
                    }
                } catch (Throwable th) {
                    if (crossProcessLockA != null) {
                        crossProcessLockA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        h(persistedInstallationEntryC);
        this.i.execute(new Runnable() { // from class: com.google.firebase.installations.a
            @Override // java.lang.Runnable
            public final void run() {
                PersistedInstallationEntry persistedInstallationEntryC2;
                PersistedInstallationEntry persistedInstallationEntryF;
                FirebaseInstallations firebaseInstallations = this.f;
                Object obj = FirebaseInstallations.m;
                synchronized (obj) {
                    try {
                        FirebaseApp firebaseApp2 = firebaseInstallations.a;
                        firebaseApp2.a();
                        CrossProcessLock crossProcessLockA2 = CrossProcessLock.a(firebaseApp2.a);
                        try {
                            persistedInstallationEntryC2 = firebaseInstallations.c.c();
                            if (crossProcessLockA2 != null) {
                                crossProcessLockA2.b();
                            }
                        } catch (Throwable th3) {
                            if (crossProcessLockA2 != null) {
                                crossProcessLockA2.b();
                            }
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                try {
                    if (persistedInstallationEntryC2.f() == PersistedInstallation.RegistrationStatus.j) {
                        persistedInstallationEntryF = firebaseInstallations.f(persistedInstallationEntryC2);
                    } else {
                        if (persistedInstallationEntryC2.f() == PersistedInstallation.RegistrationStatus.h) {
                            persistedInstallationEntryF = firebaseInstallations.f(persistedInstallationEntryC2);
                        } else if (!firebaseInstallations.d.a(persistedInstallationEntryC2)) {
                            return;
                        } else {
                            persistedInstallationEntryF = firebaseInstallations.c(persistedInstallationEntryC2);
                        }
                    }
                    synchronized (obj) {
                        try {
                            FirebaseApp firebaseApp3 = firebaseInstallations.a;
                            firebaseApp3.a();
                            CrossProcessLock crossProcessLockA3 = CrossProcessLock.a(firebaseApp3.a);
                            try {
                                firebaseInstallations.c.b(persistedInstallationEntryF);
                                if (crossProcessLockA3 != null) {
                                    crossProcessLockA3.b();
                                }
                            } catch (Throwable th5) {
                                if (crossProcessLockA3 != null) {
                                    crossProcessLockA3.b();
                                }
                                throw th5;
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    synchronized (firebaseInstallations) {
                        if (firebaseInstallations.k.size() != 0 && !TextUtils.equals(persistedInstallationEntryC2.c(), persistedInstallationEntryF.c())) {
                            Iterator it = firebaseInstallations.k.iterator();
                            while (it.hasNext()) {
                                ((FidListener) it.next()).a();
                            }
                        }
                    }
                    if (persistedInstallationEntryF.f() == PersistedInstallation.RegistrationStatus.i) {
                        String strC = persistedInstallationEntryF.c();
                        synchronized (firebaseInstallations) {
                            firebaseInstallations.j = strC;
                        }
                    }
                    if (persistedInstallationEntryF.f() == PersistedInstallation.RegistrationStatus.j) {
                        firebaseInstallations.g(new FirebaseInstallationsException());
                    } else if (persistedInstallationEntryF.f() == PersistedInstallation.RegistrationStatus.g || persistedInstallationEntryF.f() == PersistedInstallation.RegistrationStatus.f) {
                        firebaseInstallations.g(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                    } else {
                        firebaseInstallations.h(persistedInstallationEntryF);
                    }
                } catch (FirebaseInstallationsException e) {
                    firebaseInstallations.g(e);
                }
            }
        });
    }

    public final PersistedInstallationEntry c(PersistedInstallationEntry persistedInstallationEntry) throws FirebaseInstallationsException {
        FirebaseInstallationServiceClient firebaseInstallationServiceClient = this.b;
        FirebaseApp firebaseApp = this.a;
        firebaseApp.a();
        String str = firebaseApp.c.a;
        String strC = persistedInstallationEntry.c();
        FirebaseApp firebaseApp2 = this.a;
        firebaseApp2.a();
        TokenResult tokenResultB = firebaseInstallationServiceClient.b(str, strC, firebaseApp2.c.g, persistedInstallationEntry.e());
        int iOrdinal = tokenResultB.b().ordinal();
        if (iOrdinal == 0) {
            String strC2 = tokenResultB.c();
            long jD = tokenResultB.d();
            long jA = this.d.a.a() / 1000;
            PersistedInstallationEntry.Builder builderH = persistedInstallationEntry.h();
            builderH.b(strC2);
            builderH.c(jD);
            builderH.g(jA);
            return builderH.a();
        }
        if (iOrdinal == 1) {
            return persistedInstallationEntry.i();
        }
        if (iOrdinal != 2) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
        }
        synchronized (this) {
            this.j = null;
        }
        PersistedInstallationEntry.Builder builderH2 = persistedInstallationEntry.h();
        builderH2.f(PersistedInstallation.RegistrationStatus.g);
        return builderH2.a();
    }

    public final void d() {
        FirebaseApp firebaseApp = this.a;
        firebaseApp.a();
        Preconditions.d(firebaseApp.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        firebaseApp.a();
        Preconditions.d(firebaseApp.c.g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        firebaseApp.a();
        Preconditions.d(firebaseApp.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        firebaseApp.a();
        String str = firebaseApp.c.b;
        Pattern pattern = Utils.b;
        Preconditions.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        firebaseApp.a();
        Preconditions.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", Utils.b.matcher(firebaseApp.c.a).matches());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040 A[Catch: all -> 0x0042, DONT_GENERATE, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:10:0x0031, B:11:0x0033, B:15:0x0040, B:19:0x0044, B:20:0x0048, B:28:0x005c, B:12:0x0034, B:13:0x003d), top: B:33:0x0031, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0044 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:10:0x0031, B:11:0x0033, B:15:0x0040, B:19:0x0044, B:20:0x0048, B:28:0x005c, B:12:0x0034, B:13:0x003d), top: B:33:0x0031, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    public final String e(PersistedInstallationEntry persistedInstallationEntry) {
        IidStore iidStore;
        String string;
        FirebaseApp firebaseApp = this.a;
        firebaseApp.a();
        if (!firebaseApp.b.equals("CHIME_ANDROID_SDK")) {
            FirebaseApp firebaseApp2 = this.a;
            firebaseApp2.a();
            if ("[DEFAULT]".equals(firebaseApp2.b)) {
                if (persistedInstallationEntry.f() == PersistedInstallation.RegistrationStatus.f) {
                    iidStore = (IidStore) this.e.get();
                    synchronized (iidStore.a) {
                        try {
                            synchronized (iidStore.a) {
                                string = iidStore.a.getString("|S|id", null);
                            }
                            if (string != null) {
                                string = iidStore.a();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    this.f.getClass();
                    return RandomFidGenerator.a();
                }
            }
        } else if (persistedInstallationEntry.f() == PersistedInstallation.RegistrationStatus.f) {
            iidStore = (IidStore) this.e.get();
            synchronized (iidStore.a) {
                synchronized (iidStore.a) {
                    string = iidStore.a.getString("|S|id", null);
                    if (string != null) {
                        string = iidStore.a();
                    }
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    this.f.getClass();
                    return RandomFidGenerator.a();
                }
            }
        }
        this.f.getClass();
        return RandomFidGenerator.a();
    }

    public final PersistedInstallationEntry f(PersistedInstallationEntry persistedInstallationEntry) throws FirebaseInstallationsException {
        String string = null;
        if (persistedInstallationEntry.c() != null && persistedInstallationEntry.c().length() == 11) {
            IidStore iidStore = (IidStore) this.e.get();
            synchronized (iidStore.a) {
                try {
                    String[] strArr = IidStore.c;
                    int i = 0;
                    while (true) {
                        if (i >= 4) {
                            break;
                        }
                        String str = strArr[i];
                        String string2 = iidStore.a.getString("|T|" + iidStore.b + "|" + str, null);
                        if (string2 != null && !string2.isEmpty()) {
                            if (string2.startsWith("{")) {
                                try {
                                    string = new JSONObject(string2).getString("token");
                                } catch (JSONException unused) {
                                }
                            } else {
                                string = string2;
                            }
                            break;
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String str2 = string;
        FirebaseInstallationServiceClient firebaseInstallationServiceClient = this.b;
        FirebaseApp firebaseApp = this.a;
        firebaseApp.a();
        String str3 = firebaseApp.c.a;
        String strC = persistedInstallationEntry.c();
        FirebaseApp firebaseApp2 = this.a;
        firebaseApp2.a();
        String str4 = firebaseApp2.c.g;
        FirebaseApp firebaseApp3 = this.a;
        firebaseApp3.a();
        InstallationResponse installationResponseA = firebaseInstallationServiceClient.a(str3, strC, str4, firebaseApp3.c.b, str2);
        int iOrdinal = installationResponseA.d().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return persistedInstallationEntry.i();
            }
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
        }
        String strB = installationResponseA.b();
        String strC2 = installationResponseA.c();
        long jA = this.d.a.a() / 1000;
        String strC3 = installationResponseA.a().c();
        long jD = installationResponseA.a().d();
        PersistedInstallationEntry.Builder builderH = persistedInstallationEntry.h();
        builderH.d(strB);
        builderH.f(PersistedInstallation.RegistrationStatus.i);
        builderH.b(strC3);
        builderH.e(strC2);
        builderH.c(jD);
        builderH.g(jA);
        return builderH.a();
    }

    public final void g(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((StateListener) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    public final Task getId() {
        String str;
        d();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return Tasks.e(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        GetIdListener getIdListener = new GetIdListener(taskCompletionSource);
        synchronized (this.g) {
            this.l.add(getIdListener);
        }
        zzw zzwVar = taskCompletionSource.a;
        this.h.execute(new g6(this, 0));
        return zzwVar;
    }

    public final void h(PersistedInstallationEntry persistedInstallationEntry) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((StateListener) it.next()).b(persistedInstallationEntry)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
