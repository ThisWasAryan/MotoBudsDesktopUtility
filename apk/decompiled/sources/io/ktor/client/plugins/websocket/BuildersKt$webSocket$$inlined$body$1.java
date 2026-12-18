package io.ktor.client.plugins.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.WebSocketSessionKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n¨\u0006\u0003"}, d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;", "io/ktor/client/statement/HttpStatement$body$4$1"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.websocket.BuildersKt$webSocket$$inlined$body$1", f = "builders.kt", l = {253, 264, 266, 266}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
public final class BuildersKt$webSocket$$inlined$body$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public int k;
    public final /* synthetic */ HttpResponse l;
    public final /* synthetic */ Function2 m;
    public DefaultClientWebSocketSession n;
    public Throwable o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildersKt$webSocket$$inlined$body$1(HttpResponse httpResponse, Continuation continuation, Function2 function2) {
        super(2, continuation);
        this.l = httpResponse;
        this.m = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BuildersKt$webSocket$$inlined$body$1(this.l, continuation, this.m);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildersKt$webSocket$$inlined$body$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        TypeReference typeReferenceB;
        DefaultClientWebSocketSession defaultClientWebSocketSession;
        DefaultClientWebSocketSession defaultClientWebSocketSession2;
        Throwable th;
        DefaultClientWebSocketSession defaultClientWebSocketSession3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        int i2 = 0;
        if (i == 0) {
            ResultKt.b(obj);
            HttpClientCall f = this.l.getF();
            ClassReference classReferenceA = Reflection.a(DefaultClientWebSocketSession.class);
            try {
                typeReferenceB = Reflection.b(DefaultClientWebSocketSession.class);
            } catch (Throwable unused) {
                typeReferenceB = null;
            }
            TypeInfo typeInfo = new TypeInfo(classReferenceA, typeReferenceB);
            this.j = 0;
            this.k = 1;
            obj = f.a(typeInfo, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i != 1) {
            if (i == 2) {
                i2 = this.j;
                DefaultClientWebSocketSession defaultClientWebSocketSession4 = this.n;
                try {
                    ResultKt.b(obj);
                    defaultClientWebSocketSession = defaultClientWebSocketSession4;
                    this.n = defaultClientWebSocketSession;
                    this.j = i2;
                    this.k = 3;
                    if (WebSocketSessionKt.b(defaultClientWebSocketSession, this) != coroutineSingletons) {
                        defaultClientWebSocketSession3 = defaultClientWebSocketSession;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    defaultClientWebSocketSession = defaultClientWebSocketSession4;
                    this.n = defaultClientWebSocketSession;
                    this.o = th;
                    this.j = i2;
                    this.k = 4;
                    if (WebSocketSessionKt.b(defaultClientWebSocketSession, this) != coroutineSingletons) {
                        defaultClientWebSocketSession2 = defaultClientWebSocketSession;
                        th = th;
                        defaultClientWebSocketSession2.f.c().i(null);
                        throw th;
                    }
                }
                return coroutineSingletons;
            }
            if (i != 3) {
                if (i != 4) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.o;
                defaultClientWebSocketSession2 = this.n;
                ResultKt.b(obj);
                defaultClientWebSocketSession2.f.c().i(null);
                throw th;
            }
            defaultClientWebSocketSession3 = this.n;
            ResultKt.b(obj);
            defaultClientWebSocketSession3.f.c().i(null);
            return Unit.a;
        }
        ResultKt.b(obj);
        if (obj == null) {
            h9.l("null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession");
            return null;
        }
        defaultClientWebSocketSession = (DefaultClientWebSocketSession) obj;
        try {
            Function2 function2 = this.m;
            this.n = defaultClientWebSocketSession;
            this.j = 0;
            this.k = 2;
            if (function2.invoke(defaultClientWebSocketSession, this) != coroutineSingletons) {
                this.n = defaultClientWebSocketSession;
                this.j = i2;
                this.k = 3;
                if (WebSocketSessionKt.b(defaultClientWebSocketSession, this) != coroutineSingletons) {
                    defaultClientWebSocketSession3 = defaultClientWebSocketSession;
                    defaultClientWebSocketSession3.f.c().i(null);
                    return Unit.a;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            this.n = defaultClientWebSocketSession;
            this.o = th;
            this.j = i2;
            this.k = 4;
            if (WebSocketSessionKt.b(defaultClientWebSocketSession, this) != coroutineSingletons) {
                defaultClientWebSocketSession2 = defaultClientWebSocketSession;
                th = th;
                defaultClientWebSocketSession2.f.c().i(null);
                throw th;
            }
        }
        return coroutineSingletons;
    }
}
