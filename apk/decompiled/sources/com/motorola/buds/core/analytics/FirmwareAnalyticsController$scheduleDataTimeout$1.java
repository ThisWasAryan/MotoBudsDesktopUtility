package com.motorola.buds.core.analytics;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.analytics.FirmwareAnalyticsController$scheduleDataTimeout$1", f = "FirmwareAnalyticsController.kt", l = {190, 406}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class FirmwareAnalyticsController$scheduleDataTimeout$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public MutexImpl j;
    public FirmwareAnalyticsController k;
    public String l;
    public Object m;
    public int n;
    public final /* synthetic */ FirmwareAnalyticsController o;
    public final /* synthetic */ String p;
    public final /* synthetic */ FirmwareAnalyticsController.CheckpointSession q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareAnalyticsController$scheduleDataTimeout$1(FirmwareAnalyticsController.CheckpointSession checkpointSession, FirmwareAnalyticsController firmwareAnalyticsController, String str, Continuation continuation) {
        super(2, continuation);
        this.o = firmwareAnalyticsController;
        this.p = str;
        this.q = checkpointSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareAnalyticsController$scheduleDataTimeout$1(this.q, this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareAnalyticsController$scheduleDataTimeout$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[Catch: all -> 0x00a0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:17:0x0052, B:22:0x005e), top: B:28:0x0052 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x005e, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutexImpl mutexImpl;
        FirmwareAnalyticsController.CheckpointSession checkpointSession;
        String str;
        FirmwareAnalyticsController firmwareAnalyticsController;
        boolean zE;
        Unit unit;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.n;
        FirmwareAnalyticsController.CheckpointSession checkpointSession2 = this.q;
        String str2 = this.p;
        FirmwareAnalyticsController firmwareAnalyticsController2 = this.o;
        if (i == 0) {
            ResultKt.b(obj);
            this.n = 1;
            if (DelayKt.b(15000L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            ResultKt.b(obj);
        } else {
            if (i != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            checkpointSession = (FirmwareAnalyticsController.CheckpointSession) this.m;
            str = this.l;
            firmwareAnalyticsController = this.k;
            mutexImpl = this.j;
            ResultKt.b(obj);
        }
        try {
            zE = firmwareAnalyticsController.e(str, checkpointSession);
            unit = Unit.a;
            if (!zE) {
                mutexImpl.d(null);
                return unit;
            }
            Log.i("FirmwareAnalyticsController", "Checkpoint data timeout for " + str + ", receivedPages=" + checkpointSession.e + ", expectedPages=" + checkpointSession.d + ", actions=" + checkpointSession.c.size());
            mutexImpl.d(null);
            BuildersKt.c(firmwareAnalyticsController2.c, null, null, new FirmwareAnalyticsController$consolidateAndSave$1(checkpointSession2, firmwareAnalyticsController2, str2, null), 3);
            return unit;
        } catch (Throwable th) {
            mutexImpl.d(null);
            throw th;
        }
        MutexImpl mutexImpl2 = firmwareAnalyticsController2.d;
        this.j = mutexImpl2;
        this.k = firmwareAnalyticsController2;
        this.l = str2;
        this.m = checkpointSession2;
        this.n = 2;
        if (mutexImpl2.a(this) != coroutineSingletons) {
            mutexImpl = mutexImpl2;
            checkpointSession = checkpointSession2;
            str = str2;
            firmwareAnalyticsController = firmwareAnalyticsController2;
            zE = firmwareAnalyticsController.e(str, checkpointSession);
            unit = Unit.a;
            if (!zE) {
                mutexImpl.d(null);
                return unit;
            }
            Log.i("FirmwareAnalyticsController", "Checkpoint data timeout for " + str + ", receivedPages=" + checkpointSession.e + ", expectedPages=" + checkpointSession.d + ", actions=" + checkpointSession.c.size());
            mutexImpl.d(null);
            BuildersKt.c(firmwareAnalyticsController2.c, null, null, new FirmwareAnalyticsController$consolidateAndSave$1(checkpointSession2, firmwareAnalyticsController2, str2, null), 3);
            return unit;
        }
        return coroutineSingletons;
    }
}
