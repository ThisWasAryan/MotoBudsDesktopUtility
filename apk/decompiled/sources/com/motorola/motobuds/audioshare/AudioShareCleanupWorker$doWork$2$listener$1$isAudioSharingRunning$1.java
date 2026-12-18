package com.motorola.motobuds.audioshare;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.ListenableWorker;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.audioshare.AudioShareCleanupWorker$doWork$2$listener$1$isAudioSharingRunning$1", f = "AudioShareCleanupWorker.kt", l = {71}, m = "invokeSuspend", v = 2)
final class AudioShareCleanupWorker$doWork$2$listener$1$isAudioSharingRunning$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ AudioShareClient l;
    public final /* synthetic */ CancellableContinuationImpl m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioShareCleanupWorker$doWork$2$listener$1$isAudioSharingRunning$1(boolean z, AudioShareClient audioShareClient, CancellableContinuationImpl cancellableContinuationImpl, Continuation continuation) {
        super(2, continuation);
        this.k = z;
        this.l = audioShareClient;
        this.m = cancellableContinuationImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioShareCleanupWorker$doWork$2$listener$1$isAudioSharingRunning$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioShareCleanupWorker$doWork$2$listener$1$isAudioSharingRunning$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        CancellableContinuationImpl cancellableContinuationImpl = this.m;
        AudioShareClient audioShareClient = this.l;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                if (this.k) {
                    Log.w("AudioShareCleanupWorker", "Stopping AudioShare after bind");
                    audioShareClient.h("AudioShareCleanupWorker");
                    this.j = 1;
                    if (DelayKt.b(400L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            AudioShareCleanupWorker.c(cancellableContinuationImpl, ListenableWorker.Result.a());
        } catch (Exception unused) {
            AudioShareCleanupWorker.c(cancellableContinuationImpl, new ListenableWorker.Result.Failure());
        } finally {
            audioShareClient.g(null);
            audioShareClient.i();
        }
        return Unit.a;
    }
}
