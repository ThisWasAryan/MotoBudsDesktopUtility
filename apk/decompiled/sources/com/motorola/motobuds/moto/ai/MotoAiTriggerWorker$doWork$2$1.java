package com.motorola.motobuds.moto.ai;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import com.motorola.motobuds.common.Logger;
import defpackage.e3;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.moto.ai.MotoAiTriggerWorker$doWork$2$1", f = "MotoAiTriggerWorker.kt", l = {50}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class MotoAiTriggerWorker$doWork$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ MotoAiTriggerWorker k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoAiTriggerWorker$doWork$2$1(MotoAiTriggerWorker motoAiTriggerWorker, Continuation continuation) {
        super(2, continuation);
        this.k = motoAiTriggerWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoAiTriggerWorker$doWork$2$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MotoAiTriggerWorker$doWork$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            boolean z = Logger.a;
            e3.z("In doWork() Running on thread: ", Thread.currentThread().getName(), Logger.Companion.a());
            this.j = 1;
            if (DelayKt.b(120000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        MotoAiTriggerWorker motoAiTriggerWorker = this.k;
        CancellableContinuationImpl cancellableContinuationImpl = motoAiTriggerWorker.h;
        if (cancellableContinuationImpl == null) {
            Intrinsics.f("continuation");
            throw null;
        }
        if (cancellableContinuationImpl.v()) {
            boolean z2 = Logger.a;
            Log.e(Logger.Companion.a(), "Worker timed out after 2 minutes");
            CancellableContinuationImpl cancellableContinuationImpl2 = motoAiTriggerWorker.h;
            if (cancellableContinuationImpl2 == null) {
                Intrinsics.f("continuation");
                throw null;
            }
            Pair[] pairArr = {new Pair("error", "MotoAiTriggerWorker timed out after 2 minutes")};
            Data.Builder builder = new Data.Builder();
            Pair pair = pairArr[0];
            builder.b(pair.g, (String) pair.f);
            cancellableContinuationImpl2.resumeWith(new ListenableWorker.Result.Failure(builder.a()));
        }
        return Unit.a;
    }
}
