package com.motorola.motobuds.moto.ai;

import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.QuantumUtils;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.d8;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAICheckService;", "Landroid/app/Service;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
public final class MotoAICheckService extends Hilt_MotoAICheckService {
    public static final String m;
    public MotoBudsPreferencesManager i;
    public MotoAiSdkManager j;
    public final ContextScope k;
    public Job l;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAICheckService$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "TIMEOUT_MS", "J", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        m = Logger.Companion.a();
    }

    public MotoAICheckService() {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        JobImpl jobImplA = JobKt.a();
        defaultIoScheduler.getClass();
        this.k = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.d(m, "onDestroy");
        Job job = this.l;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        CoroutineScopeKt.b(this.k, null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Log.i(m, "onStartCommand : checking moto ai support ");
        if (QuantumUtils.c(this).a) {
            MotoBudsPreferencesManager motoBudsPreferencesManager = this.i;
            if (motoBudsPreferencesManager != null) {
                motoBudsPreferencesManager.C();
                return 2;
            }
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        this.l = BuildersKt.c(this.k, null, null, new MotoAICheckService$startTimeout$1(this, i2, null), 3);
        MotoAiSdkManager motoAiSdkManager = this.j;
        if (motoAiSdkManager != null) {
            motoAiSdkManager.b(null, new d8(7, this));
            return 2;
        }
        Intrinsics.f("motoAiSdkManager");
        throw null;
    }
}
