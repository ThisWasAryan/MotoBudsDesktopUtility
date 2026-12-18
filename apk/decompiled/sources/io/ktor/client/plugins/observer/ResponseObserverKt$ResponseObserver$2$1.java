package io.ktor.client.plugins.observer;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import defpackage.w3;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.ByteChannelsKt;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.slf4j.MDCContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/observer/AfterReceiveHook$Context;", JsonConstants.KEY_RESPONSE, "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1", f = "ResponseObserver.kt", l = {69, 69, 72, 82, 87}, m = "invokeSuspend", v = 1)
public final class ResponseObserverKt$ResponseObserver$2$1 extends SuspendLambda implements Function3<AfterReceiveHook.Context, HttpResponse, Continuation<? super Unit>, Object> {
    public HttpResponse j;
    public HttpResponse k;
    public HttpClient l;
    public int m;
    public /* synthetic */ AfterReceiveHook.Context n;
    public /* synthetic */ HttpResponse o;
    public final /* synthetic */ Function1 p;
    public final /* synthetic */ ClientPluginBuilder q;
    public final /* synthetic */ Function2 r;

    /* JADX INFO: renamed from: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$1", f = "ResponseObserver.kt", l = {70}, m = "invokeSuspend", v = 1)
    @SourceDebugExtension
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        public int j;
        public /* synthetic */ Object k;
        public final /* synthetic */ Function2 l;
        public final /* synthetic */ HttpResponse m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HttpResponse httpResponse, Continuation continuation, Function2 function2) {
            super(2, continuation);
            this.l = function2;
            this.m = httpResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.m, continuation, this.l);
            anonymousClass1.k = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object failure;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    Function2 function2 = this.l;
                    HttpResponse httpResponse = this.m;
                    this.k = null;
                    this.j = 1;
                    if (function2.invoke(httpResponse, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.b(obj);
                }
                failure = Unit.a;
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
            return new Result(failure);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$2", f = "ResponseObserver.kt", l = {83, 84}, m = "invokeSuspend", v = 1)
    @SourceDebugExtension
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ Object k;
        public final /* synthetic */ Function2 l;
        public final /* synthetic */ HttpResponse m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(HttpResponse httpResponse, Continuation continuation, Function2 function2) {
            super(2, continuation);
            this.l = function2;
            this.m = httpResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.m, continuation, this.l);
            anonymousClass2.k = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
        
            if (r8.invoke(r3, r7) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        
            if (r8 == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.k
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                int r2 = r7.j
                io.ktor.client.statement.HttpResponse r3 = r7.m
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L23
                if (r2 == r5) goto L1d
                if (r2 != r4) goto L17
                kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L58
                goto L4c
            L17:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j.m(r7)
                return r6
            L1d:
                kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L21
                goto L38
            L21:
                r8 = move-exception
                goto L33
            L23:
                kotlin.ResultKt.b(r8)
                kotlin.jvm.functions.Function2 r8 = r7.l
                r7.k = r0     // Catch: java.lang.Throwable -> L21
                r7.j = r5     // Catch: java.lang.Throwable -> L21
                java.lang.Object r8 = r8.invoke(r3, r7)     // Catch: java.lang.Throwable -> L21
                if (r8 != r1) goto L38
                goto L4b
            L33:
                kotlin.Result$Failure r0 = new kotlin.Result$Failure
                r0.<init>(r8)
            L38:
                io.ktor.utils.io.ByteReadChannel r8 = r3.getL()     // Catch: java.lang.Throwable -> L58
                r7.k = r6     // Catch: java.lang.Throwable -> L58
                r7.j = r4     // Catch: java.lang.Throwable -> L58
                r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                java.lang.Object r8 = io.ktor.utils.io.ByteReadChannelOperationsKt.d(r8, r2, r7)     // Catch: java.lang.Throwable -> L58
                if (r8 != r1) goto L4c
            L4b:
                return r1
            L4c:
                java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> L58
                long r7 = r8.longValue()     // Catch: java.lang.Throwable -> L58
                java.lang.Long r0 = new java.lang.Long     // Catch: java.lang.Throwable -> L58
                r0.<init>(r7)     // Catch: java.lang.Throwable -> L58
                goto L5e
            L58:
                r7 = move-exception
                kotlin.Result$Failure r8 = new kotlin.Result$Failure
                r8.<init>(r7)
            L5e:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseObserverKt$ResponseObserver$2$1(Function1 function1, ClientPluginBuilder clientPluginBuilder, Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.p = function1;
        this.q = clientPluginBuilder;
        this.r = function2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        ClientPluginBuilder clientPluginBuilder = this.q;
        Function2 function2 = this.r;
        ResponseObserverKt$ResponseObserver$2$1 responseObserverKt$ResponseObserver$2$1 = new ResponseObserverKt$ResponseObserver$2$1(this.p, clientPluginBuilder, function2, (Continuation) obj3);
        responseObserverKt$ResponseObserver$2$1.n = (AfterReceiveHook.Context) obj;
        responseObserverKt$ResponseObserver$2$1.o = (HttpResponse) obj2;
        return responseObserverKt$ResponseObserver$2$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0114 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpResponse httpResponse;
        HttpResponse httpResponse2;
        HttpClient httpClient;
        AnonymousClass1 anonymousClass1;
        AfterReceiveHook.Context context = this.n;
        HttpResponse httpResponse3 = this.o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.m;
        Function2 function2 = this.r;
        Unit unit = Unit.a;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                anonymousClass1 = new AnonymousClass1(httpResponse3, null, function2);
                this.n = context;
                this.o = httpResponse3;
                this.m = 2;
                if (BuildersKt.f((CoroutineContext) obj, anonymousClass1, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i != 2) {
                if (i == 3) {
                    ResultKt.b(obj);
                    return unit;
                }
                if (i != 4) {
                    if (i == 5) {
                        ResultKt.b(obj);
                        return unit;
                    }
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                httpClient = this.l;
                httpResponse2 = this.k;
                httpResponse = this.j;
                ResultKt.b(obj);
                BuildersKt.c(httpClient, (CoroutineContext) obj, null, new AnonymousClass2(httpResponse2, null, function2), 2);
                this.n = null;
                this.o = null;
                this.j = null;
                this.k = null;
                this.l = null;
                this.m = 5;
                if (context.a.f(httpResponse, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return unit;
            }
            ResultKt.b(obj);
            this.n = null;
            this.o = null;
            this.m = 3;
            if (context.a.f(httpResponse3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return unit;
        }
        ResultKt.b(obj);
        Function1 function1 = this.p;
        if (function1 == null || ((Boolean) function1.i(httpResponse3.getF())).booleanValue()) {
            boolean zB = DoubleReceivePluginKt.b(httpResponse3);
            Object obj2 = EmptyCoroutineContext.f;
            MDCContext.Key key = MDCContext.h;
            if (zB) {
                this.n = context;
                this.o = httpResponse3;
                this.m = 1;
                obj = (MDCContext) getJ().F(key);
                if (obj == null) {
                    obj = obj2;
                }
                if (obj != coroutineSingletons) {
                    anonymousClass1 = new AnonymousClass1(httpResponse3, null, function2);
                    this.n = context;
                    this.o = httpResponse3;
                    this.m = 2;
                    if (BuildersKt.f((CoroutineContext) obj, anonymousClass1, this) != coroutineSingletons) {
                        this.n = null;
                        this.o = null;
                        this.m = 3;
                        if (context.a.f(httpResponse3, this) == coroutineSingletons) {
                        }
                    }
                }
            } else {
                Pair pairB = ByteChannelsKt.b(httpResponse3.getL(), httpResponse3);
                ByteReadChannel byteReadChannel = (ByteReadChannel) pairB.f;
                ByteReadChannel byteReadChannel2 = (ByteReadChannel) pairB.g;
                HttpClientCall httpClientCallK0 = httpResponse3.getF();
                HttpResponse httpResponseE = io.ktor.client.call.DelegatedCallKt.a(httpClientCallK0, httpClientCallK0.e().getL(), new w3(byteReadChannel2, 2)).e();
                HttpClientCall httpClientCallK1 = httpResponse3.getF();
                HttpResponse httpResponseE2 = io.ktor.client.call.DelegatedCallKt.a(httpClientCallK1, httpClientCallK1.e().getL(), new w3(byteReadChannel, 2)).e();
                HttpClient httpClient2 = this.q.a;
                this.n = context;
                this.o = null;
                this.j = httpResponseE;
                this.k = httpResponseE2;
                this.l = httpClient2;
                this.m = 4;
                MDCContext mDCContext = (MDCContext) getJ().F(key);
                if (mDCContext != null) {
                    obj2 = mDCContext;
                }
                if (obj2 != coroutineSingletons) {
                    httpResponse = httpResponseE;
                    obj = obj2;
                    httpResponse2 = httpResponseE2;
                    httpClient = httpClient2;
                    BuildersKt.c(httpClient, (CoroutineContext) obj, null, new AnonymousClass2(httpResponse2, null, function2), 2);
                    this.n = null;
                    this.o = null;
                    this.j = null;
                    this.k = null;
                    this.l = null;
                    this.m = 5;
                    if (context.a.f(httpResponse, this) == coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        }
        return unit;
    }
}
