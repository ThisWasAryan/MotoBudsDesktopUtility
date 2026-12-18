package androidx.appfunctions.internal;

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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.appfunctions.internal.AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1", f = "AppSearchAppFunctionReader.kt", l = {105}, m = "invokeSuspend", v = 1)
final class AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: androidx.appfunctions.internal.AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass1<T> implements FlowCollector {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object a(Continuation continuation) {
            AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1 appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1;
            if (continuation instanceof AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1) {
                appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1 = (AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1) continuation;
                int i = appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1.l;
                if ((i & Integer.MIN_VALUE) != 0) {
                    appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1.l = i - Integer.MIN_VALUE;
                } else {
                    appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1 = new AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1(this, continuation);
                }
            } else {
                appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1 = new AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1(this, continuation);
            }
            Object obj = appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1.j;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i2 = appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1.l;
            if (i2 == 0) {
                ResultKt.b(obj);
                throw null;
            }
            if (i2 == 1) {
                ProducerScope producerScope = appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1.i;
                ResultKt.b(obj);
                appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1.i = null;
                appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1.l = 2;
                if (producerScope.u(obj, appSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(continuation);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        throw null;
    }
}
