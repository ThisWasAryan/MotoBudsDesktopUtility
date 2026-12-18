package com.motorola.motobuds.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.ListenableWorker;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.common.GestureNodBackgroundWorker$doWork$2$listener$1$onReady$1", f = "GestureNodBackgroundWorker.kt", l = {68}, m = "invokeSuspend", v = 2)
final class GestureNodBackgroundWorker$doWork$2$listener$1$onReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ CancellableContinuationImpl k;
    public final /* synthetic */ String l;
    public final /* synthetic */ GestureNodBackgroundWorker$doWork$2$listener$1 m;
    public final /* synthetic */ GestureNodBackgroundWorker n;
    public final /* synthetic */ String o;

    /* JADX INFO: renamed from: com.motorola.motobuds.common.GestureNodBackgroundWorker$doWork$2$listener$1$onReady$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.common.GestureNodBackgroundWorker$doWork$2$listener$1$onReady$1$1", f = "GestureNodBackgroundWorker.kt", l = {69}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ GestureNodBackgroundWorker k;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GestureNodBackgroundWorker gestureNodBackgroundWorker, String str, Continuation continuation) {
            super(2, continuation);
            this.k = gestureNodBackgroundWorker;
            this.l = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, this.l, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                this.j = 1;
                if (GestureNodBackgroundWorker.c(this.k, this.l, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureNodBackgroundWorker$doWork$2$listener$1$onReady$1(CancellableContinuationImpl cancellableContinuationImpl, String str, GestureNodBackgroundWorker$doWork$2$listener$1 gestureNodBackgroundWorker$doWork$2$listener$1, GestureNodBackgroundWorker gestureNodBackgroundWorker, String str2, Continuation continuation) {
        super(2, continuation);
        this.k = cancellableContinuationImpl;
        this.l = str;
        this.m = gestureNodBackgroundWorker$doWork$2$listener$1;
        this.n = gestureNodBackgroundWorker;
        this.o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureNodBackgroundWorker$doWork$2$listener$1$onReady$1(this.k, this.l, this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GestureNodBackgroundWorker$doWork$2$listener$1$onReady$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GestureNodBackgroundWorker$doWork$2$listener$1 gestureNodBackgroundWorker$doWork$2$listener$1 = this.m.a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        String str = this.l;
        CancellableContinuationImpl cancellableContinuationImpl = this.k;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                DefaultScheduler defaultScheduler = Dispatchers.a;
                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.n, this.o, null);
                this.j = 1;
                if (BuildersKt.f(defaultIoScheduler, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            if (cancellableContinuationImpl.v()) {
                cancellableContinuationImpl.resumeWith(ListenableWorker.Result.a());
            }
        } catch (Exception unused) {
            if (cancellableContinuationImpl.v()) {
                cancellableContinuationImpl.resumeWith(new ListenableWorker.Result.Failure());
            }
        } finally {
            BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
            BudsStateListenerClient.c(str, gestureNodBackgroundWorker$doWork$2$listener$1);
        }
        return Unit.a;
    }
}
