package com.motorola.motobuds.moto.ai;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.hilt.work.HiltWorker;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.uxcore.sdk.model.AllDeviceEvents;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import defpackage.d8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltWorker
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAiTriggerWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "Lcom/motorola/motobuds/moto/ai/MotoAiSdkManager;", "motoAiSdkManager", "Lcom/motorola/motobuds/common/MotoBudsPreferencesManager;", "motoBudsPreferencesManager", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/motorola/motobuds/moto/ai/MotoAiSdkManager;Lcom/motorola/motobuds/common/MotoBudsPreferencesManager;)V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoAiTriggerWorker extends CoroutineWorker {
    public final MotoAiSdkManager g;
    public CancellableContinuationImpl h;
    public Job i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAiTriggerWorker$Companion;", "", "", "TIMEOUT_DURATION", "J", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @AssistedInject
    public MotoAiTriggerWorker(@Assisted @NotNull Context context, @Assisted @NotNull WorkerParameters workerParameters, @NotNull MotoAiSdkManager motoAiSdkManager, @NotNull MotoBudsPreferencesManager motoBudsPreferencesManager) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        motoAiSdkManager.getClass();
        motoBudsPreferencesManager.getClass();
        this.g = motoAiSdkManager;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object b(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        this.h = cancellableContinuationImpl;
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "In MotoAiTriggerWorker : doWork");
        this.i = BuildersKt.c(CoroutineScopeKt.a(Dispatchers.a), null, null, new MotoAiTriggerWorker$doWork$2$1(this, null), 3);
        Log.d(Logger.Companion.a(), "In processMotoAI :");
        this.g.b(AllDeviceEvents.GESTURE_TRIGGER.getEvent(), new d8(8, this));
        cancellableContinuationImpl.t(new Function1<Throwable, Unit>() { // from class: com.motorola.motobuds.moto.ai.MotoAiTriggerWorker$doWork$2$2
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z2 = Logger.a;
                Log.d(Logger.Companion.a(), "doWork: Coroutine cancelled, cleaning up ");
                Job job = this.f.i;
                if (job != null) {
                    ((JobSupport) job).i(null);
                }
                return Unit.a;
            }
        });
        Object objQ = cancellableContinuationImpl.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        return objQ;
    }
}
