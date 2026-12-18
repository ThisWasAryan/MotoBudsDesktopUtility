package com.motorola.motobuds.moto.ai;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.lenovo.quantum.sdk.QuantumClient;
import com.lenovo.quantum.sdk.QuantumClient_androidKt;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.QuantumUtils;
import com.motorola.motobuds.iotsdk.provider.SecurityVerification;
import defpackage.aa;
import defpackage.j;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/moto/ai/QiraOobeManager;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class QiraOobeManager {
    public static final String d;
    public static final Json e;
    public final Context a;
    public final MotoBudsPreferencesManager b;
    public final MutexImpl c = new MutexImpl();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/motorola/motobuds/moto/ai/QiraOobeManager$Companion;", "", "", "TAG", "Ljava/lang/String;", "COMMAND_QT_PREFS", "ACTION_GET_QT_PREFS", "STATUS_COMPLETE", "", "TIMEOUT_QT_PREFS_MS", "J", "Lkotlinx/serialization/json/Json;", "json", "Lkotlinx/serialization/json/Json;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        d = Logger.Companion.a();
        e = JsonKt.a(new aa(28));
    }

    public QiraOobeManager(Context context, MotoBudsPreferencesManager motoBudsPreferencesManager) {
        this.a = context;
        this.b = motoBudsPreferencesManager;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.lenovo.quantum.sdk.QuantumClient] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    public final Object a(String str, String str2, long j, aa aaVar, ContinuationImpl continuationImpl) {
        QiraOobeManager$executeQuantumCall$1 qiraOobeManager$executeQuantumCall$1;
        QuantumClient quantumClient;
        if (continuationImpl instanceof QiraOobeManager$executeQuantumCall$1) {
            qiraOobeManager$executeQuantumCall$1 = (QiraOobeManager$executeQuantumCall$1) continuationImpl;
            int i = qiraOobeManager$executeQuantumCall$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                qiraOobeManager$executeQuantumCall$1.l = i - Integer.MIN_VALUE;
            } else {
                qiraOobeManager$executeQuantumCall$1 = new QiraOobeManager$executeQuantumCall$1(this, continuationImpl);
            }
        } else {
            qiraOobeManager$executeQuantumCall$1 = new QiraOobeManager$executeQuantumCall$1(this, continuationImpl);
        }
        QiraOobeManager$executeQuantumCall$1 qiraOobeManager$executeQuantumCall$2 = qiraOobeManager$executeQuantumCall$1;
        Object objC = qiraOobeManager$executeQuantumCall$2.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ?? r1 = qiraOobeManager$executeQuantumCall$2.l;
        String str3 = d;
        Context context = this.a;
        try {
            if (r1 == 0) {
                ResultKt.b(objC);
                String str4 = QuantumUtils.a;
                Set set = SecurityVerification.a;
                PackageManager packageManager = context.getPackageManager();
                packageManager.getClass();
                if (!SecurityVerification.d(packageManager, "com.lenovo.qiracore", context)) {
                    Log.e(str3, "QiraOobeManager: Signature verification failed for com.lenovo.qiracore");
                    return null;
                }
                quantumClient = QuantumClient_androidKt.getQuantumClient();
                QiraOobeManager$executeQuantumCall$2 qiraOobeManager$executeQuantumCall$3 = new QiraOobeManager$executeQuantumCall$2(quantumClient, this, str, str2, aaVar, null);
                qiraOobeManager$executeQuantumCall$2.i = quantumClient;
                qiraOobeManager$executeQuantumCall$2.l = 1;
                objC = TimeoutKt.c(j, qiraOobeManager$executeQuantumCall$3, qiraOobeManager$executeQuantumCall$2);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (r1 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                quantumClient = qiraOobeManager$executeQuantumCall$2.i;
                ResultKt.b(objC);
            }
            QuantumClient quantumClient2 = quantumClient;
            r1 = objC;
            try {
                quantumClient2.disconnectFromService(context);
                return r1;
            } catch (Exception e2) {
                Log.w(str3, "QiraOobeManager: Error during post-call disconnect: " + e2.getMessage());
                return r1;
            }
        } catch (Throwable th) {
            try {
                r1.disconnectFromService(context);
                throw th;
            } catch (Exception e3) {
                Log.w(str3, "QiraOobeManager: Error during post-call disconnect: " + e3.getMessage());
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:33:0x0088, B:35:0x00a3, B:40:0x00b5, B:43:0x00bc, B:45:0x00c4, B:47:0x00c9, B:50:0x00cf, B:51:0x00d4, B:36:0x00a7, B:38:0x00af, B:52:0x00d5, B:53:0x00da), top: B:59:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:33:0x0088, B:35:0x00a3, B:40:0x00b5, B:43:0x00bc, B:45:0x00c4, B:47:0x00c9, B:50:0x00cf, B:51:0x00d4, B:36:0x00a7, B:38:0x00af, B:52:0x00d5, B:53:0x00da), top: B:59:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00af A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:33:0x0088, B:35:0x00a3, B:40:0x00b5, B:43:0x00bc, B:45:0x00c4, B:47:0x00c9, B:50:0x00cf, B:51:0x00d4, B:36:0x00a7, B:38:0x00af, B:52:0x00d5, B:53:0x00da), top: B:59:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:33:0x0088, B:35:0x00a3, B:40:0x00b5, B:43:0x00bc, B:45:0x00c4, B:47:0x00c9, B:50:0x00cf, B:51:0x00d4, B:36:0x00a7, B:38:0x00af, B:52:0x00d5, B:53:0x00da), top: B:59:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:33:0x0088, B:35:0x00a3, B:40:0x00b5, B:43:0x00bc, B:45:0x00c4, B:47:0x00c9, B:50:0x00cf, B:51:0x00d4, B:36:0x00a7, B:38:0x00af, B:52:0x00d5, B:53:0x00da), top: B:59:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9 A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:33:0x0088, B:35:0x00a3, B:40:0x00b5, B:43:0x00bc, B:45:0x00c4, B:47:0x00c9, B:50:0x00cf, B:51:0x00d4, B:36:0x00a7, B:38:0x00af, B:52:0x00d5, B:53:0x00da), top: B:59:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:33:0x0088, B:35:0x00a3, B:40:0x00b5, B:43:0x00bc, B:45:0x00c4, B:47:0x00c9, B:50:0x00cf, B:51:0x00d4, B:36:0x00a7, B:38:0x00af, B:52:0x00d5, B:53:0x00da), top: B:59:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d5 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:33:0x0088, B:35:0x00a3, B:40:0x00b5, B:43:0x00bc, B:45:0x00c4, B:47:0x00c9, B:50:0x00cf, B:51:0x00d4, B:36:0x00a7, B:38:0x00af, B:52:0x00d5, B:53:0x00da), top: B:59:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        QiraOobeManager$refreshOobeStatus$1 qiraOobeManager$refreshOobeStatus$1;
        Mutex mutex;
        int i;
        Mutex mutex2;
        Boolean bool;
        Boolean bool2;
        if (continuationImpl instanceof QiraOobeManager$refreshOobeStatus$1) {
            qiraOobeManager$refreshOobeStatus$1 = (QiraOobeManager$refreshOobeStatus$1) continuationImpl;
            int i2 = qiraOobeManager$refreshOobeStatus$1.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qiraOobeManager$refreshOobeStatus$1.m = i2 - Integer.MIN_VALUE;
            } else {
                qiraOobeManager$refreshOobeStatus$1 = new QiraOobeManager$refreshOobeStatus$1(this, continuationImpl);
            }
        } else {
            qiraOobeManager$refreshOobeStatus$1 = new QiraOobeManager$refreshOobeStatus$1(this, continuationImpl);
        }
        QiraOobeManager$refreshOobeStatus$1 qiraOobeManager$refreshOobeStatus$2 = qiraOobeManager$refreshOobeStatus$1;
        Object objA = qiraOobeManager$refreshOobeStatus$2.k;
        Object obj = CoroutineSingletons.f;
        int i3 = qiraOobeManager$refreshOobeStatus$2.m;
        Object obj2 = OobeStatus.Complete.a;
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.b;
        try {
            if (i3 == 0) {
                ResultKt.b(objA);
                MutexImpl mutexImpl = this.c;
                qiraOobeManager$refreshOobeStatus$2.i = mutexImpl;
                qiraOobeManager$refreshOobeStatus$2.j = 0;
                qiraOobeManager$refreshOobeStatus$2.m = 1;
                if (mutexImpl.a(qiraOobeManager$refreshOobeStatus$2) != obj) {
                    mutex = mutexImpl;
                    i = 0;
                }
                return obj;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = qiraOobeManager$refreshOobeStatus$2.i;
                try {
                    ResultKt.b(objA);
                    bool = (Boolean) objA;
                    Log.i(d, "QiraOobeManager: refreshOobeStatus remoteValue = " + bool);
                    bool2 = Boolean.TRUE;
                    if (Intrinsics.a(bool, bool2)) {
                        motoBudsPreferencesManager.B(true);
                    } else if (Intrinsics.a(bool, Boolean.FALSE)) {
                        motoBudsPreferencesManager.B(false);
                    } else if (bool != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!Intrinsics.a(bool, bool2)) {
                        if (Intrinsics.a(bool, Boolean.FALSE)) {
                            obj2 = OobeStatus.Incomplete.a;
                        } else {
                            if (bool == null) {
                                throw new NoWhenBranchMatchedException();
                            }
                            obj2 = OobeStatus.Unavailable.a;
                        }
                    }
                    mutex2.d(null);
                    return obj2;
                } catch (Throwable th) {
                    th = th;
                    mutex2.d(null);
                    throw th;
                }
            }
            i = qiraOobeManager$refreshOobeStatus$2.j;
            Mutex mutex3 = qiraOobeManager$refreshOobeStatus$2.i;
            ResultKt.b(objA);
            mutex = mutex3;
            if (motoBudsPreferencesManager.f().getBoolean("qira_oobe_setup_completed", false)) {
                mutex.d(null);
                return obj2;
            }
            qiraOobeManager$refreshOobeStatus$2.i = mutex;
            qiraOobeManager$refreshOobeStatus$2.j = i;
            qiraOobeManager$refreshOobeStatus$2.m = 2;
            objA = a("qt_prefs", "{\"action\":\"get_qt_prefs\"}", 2000L, new aa(this), qiraOobeManager$refreshOobeStatus$2);
            if (objA != obj) {
                mutex2 = mutex;
                bool = (Boolean) objA;
                Log.i(d, "QiraOobeManager: refreshOobeStatus remoteValue = " + bool);
                bool2 = Boolean.TRUE;
                if (Intrinsics.a(bool, bool2)) {
                    motoBudsPreferencesManager.B(true);
                } else if (Intrinsics.a(bool, Boolean.FALSE)) {
                    motoBudsPreferencesManager.B(false);
                } else if (bool != null) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!Intrinsics.a(bool, bool2)) {
                    if (Intrinsics.a(bool, Boolean.FALSE)) {
                        obj2 = OobeStatus.Incomplete.a;
                    } else {
                        if (bool == null) {
                            throw new NoWhenBranchMatchedException();
                        }
                        obj2 = OobeStatus.Unavailable.a;
                    }
                }
                mutex2.d(null);
                return obj2;
            }
            return obj;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.d(null);
            throw th;
        }
    }
}
