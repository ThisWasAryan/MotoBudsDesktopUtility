package com.motorola.buds.core.analytics;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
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
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.analytics.FirmwareAnalyticsController$onDeviceReady$1", f = "FirmwareAnalyticsController.kt", l = {55, 406}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class FirmwareAnalyticsController$onDeviceReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public MutexImpl j;
    public FirmwareAnalyticsController k;
    public String l;
    public CommonBluetoothDevice m;
    public FirmwareAnalyticsDeviceClient n;
    public int o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ FirmwareAnalyticsController q;
    public final /* synthetic */ CommonBluetoothDevice r;
    public final /* synthetic */ String s;
    public final /* synthetic */ FirmwareAnalyticsDeviceClient t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareAnalyticsController$onDeviceReady$1(boolean z, FirmwareAnalyticsController firmwareAnalyticsController, CommonBluetoothDevice commonBluetoothDevice, String str, FirmwareAnalyticsDeviceClient firmwareAnalyticsDeviceClient, Continuation continuation) {
        super(2, continuation);
        this.p = z;
        this.q = firmwareAnalyticsController;
        this.r = commonBluetoothDevice;
        this.s = str;
        this.t = firmwareAnalyticsDeviceClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareAnalyticsController$onDeviceReady$1(this.p, this.q, this.r, this.s, this.t, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareAnalyticsController$onDeviceReady$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0075 A[Catch: all -> 0x0088, TRY_LEAVE, TryCatch #0 {all -> 0x0088, blocks: (B:24:0x006d, B:26:0x0075, B:31:0x008a), top: B:39:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008a A[Catch: all -> 0x0088, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0088, blocks: (B:24:0x006d, B:26:0x0075, B:31:0x008a), top: B:39:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x0075, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommonBluetoothDevice commonBluetoothDevice;
        MutexImpl mutexImpl;
        FirmwareAnalyticsDeviceClient firmwareAnalyticsDeviceClient;
        String str;
        FirmwareAnalyticsController firmwareAnalyticsController;
        Job job;
        FirmwareAnalyticsController firmwareAnalyticsController2 = this.q;
        ContextScope contextScope = firmwareAnalyticsController2.c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.o;
        String str2 = this.s;
        Unit unit = Unit.a;
        if (i == 0) {
            ResultKt.b(obj);
            if (!this.p) {
                Log.i("FirmwareAnalyticsController", "Skipping firmware analytics: user consent not granted");
                return unit;
            }
            this.o = 1;
            obj = FirmwareAnalyticsController.d(firmwareAnalyticsController2, str2, this);
            if (obj != coroutineSingletons) {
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
            firmwareAnalyticsDeviceClient = this.n;
            commonBluetoothDevice = this.m;
            str = this.l;
            firmwareAnalyticsController = this.k;
            mutexImpl = this.j;
            ResultKt.b(obj);
        }
        try {
            if (firmwareAnalyticsController.e.containsKey(str)) {
                BudsLogger.a("FirmwareAnalyticsController", "Firmware analytics already active for " + str);
                mutexImpl.d(null);
                return unit;
            }
            FirmwareAnalyticsController.CheckpointSession checkpointSession = new FirmwareAnalyticsController.CheckpointSession(commonBluetoothDevice, firmwareAnalyticsDeviceClient);
            firmwareAnalyticsController.e.put(str, checkpointSession);
            mutexImpl.d(null);
            checkpointSession.h = BuildersKt.c(contextScope, null, null, new FirmwareAnalyticsController$observeCheckpointEvents$1(checkpointSession, firmwareAnalyticsController2, str2, null), 3);
            job = checkpointSession.i;
            if (job != null) {
                ((JobSupport) job).i(null);
            }
            checkpointSession.i = BuildersKt.c(contextScope, null, null, new FirmwareAnalyticsController$scheduleCheckpointTimeRetry$1(checkpointSession, firmwareAnalyticsController2, str2, null), 3);
            return unit;
        } catch (Throwable th) {
            mutexImpl.d(null);
            throw th;
        }
        if (!((Boolean) obj).booleanValue()) {
            return unit;
        }
        MutexImpl mutexImpl2 = firmwareAnalyticsController2.d;
        this.j = mutexImpl2;
        this.k = firmwareAnalyticsController2;
        this.l = str2;
        commonBluetoothDevice = this.r;
        this.m = commonBluetoothDevice;
        FirmwareAnalyticsDeviceClient firmwareAnalyticsDeviceClient2 = this.t;
        this.n = firmwareAnalyticsDeviceClient2;
        this.o = 2;
        if (mutexImpl2.a(this) != coroutineSingletons) {
            mutexImpl = mutexImpl2;
            firmwareAnalyticsDeviceClient = firmwareAnalyticsDeviceClient2;
            str = str2;
            firmwareAnalyticsController = firmwareAnalyticsController2;
            if (firmwareAnalyticsController.e.containsKey(str)) {
                BudsLogger.a("FirmwareAnalyticsController", "Firmware analytics already active for " + str);
                mutexImpl.d(null);
                return unit;
            }
            FirmwareAnalyticsController.CheckpointSession checkpointSession2 = new FirmwareAnalyticsController.CheckpointSession(commonBluetoothDevice, firmwareAnalyticsDeviceClient);
            firmwareAnalyticsController.e.put(str, checkpointSession2);
            mutexImpl.d(null);
            checkpointSession2.h = BuildersKt.c(contextScope, null, null, new FirmwareAnalyticsController$observeCheckpointEvents$1(checkpointSession2, firmwareAnalyticsController2, str2, null), 3);
            job = checkpointSession2.i;
            if (job != null) {
                ((JobSupport) job).i(null);
            }
            checkpointSession2.i = BuildersKt.c(contextScope, null, null, new FirmwareAnalyticsController$scheduleCheckpointTimeRetry$1(checkpointSession2, firmwareAnalyticsController2, str2, null), 3);
            return unit;
        }
        return coroutineSingletons;
    }
}
