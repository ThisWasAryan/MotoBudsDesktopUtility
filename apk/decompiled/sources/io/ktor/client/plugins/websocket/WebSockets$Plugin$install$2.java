package io.ktor.client.plugins.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.DefaultWebSocketSessionImpl;
import io.ktor.websocket.DefaultWebSocketSessionKt;
import io.ktor.websocket.WebSocketChannelsConfig;
import io.ktor.websocket.WebSocketExtension;
import io.ktor.websocket.WebSocketExtensionHeader;
import io.ktor.websocket.WebSocketSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<destruct>"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.websocket.WebSockets$Plugin$install$2", f = "WebSockets.kt", l = {270}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class WebSockets$Plugin$install$2 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ PipelineContext k;
    public /* synthetic */ HttpResponseContainer l;
    public final /* synthetic */ WebSockets m;
    public final /* synthetic */ boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSockets$Plugin$install$2(WebSockets webSockets, Continuation continuation, boolean z) {
        super(3, continuation);
        this.m = webSockets;
        this.n = z;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        WebSockets$Plugin$install$2 webSockets$Plugin$install$2 = new WebSockets$Plugin$install$2(this.m, (Continuation) obj3, this.n);
        webSockets$Plugin$install$2.k = (PipelineContext) obj;
        webSockets$Plugin$install$2.l = (HttpResponseContainer) obj2;
        return webSockets$Plugin$install$2.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v6, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v9, types: [io.ktor.websocket.WebSocketExtension] */
    /* JADX WARN: Type inference failed for: r8v4, types: [io.ktor.websocket.DefaultWebSocketSession] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object delegatingClientWebSocketSession;
        DefaultWebSocketSession defaultWebSocketSession;
        PipelineContext pipelineContext = this.k;
        HttpResponseContainer httpResponseContainer = this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        Unit unit = Unit.a;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        TypeInfo typeInfo = httpResponseContainer.a;
        Object obj2 = httpResponseContainer.b;
        Object obj3 = pipelineContext.f;
        HttpResponse httpResponseE = ((HttpClientCall) obj3).e();
        HttpStatusCode h = httpResponseE.getH();
        OutgoingContent i2 = httpResponseE.getF().d().getI();
        if (i2 instanceof WebSocketContent) {
            HttpStatusCode httpStatusCode = HttpStatusCode.h;
            if (!Intrinsics.a(h, httpStatusCode)) {
                throw new WebSocketException("Handshake exception, expected status code " + httpStatusCode.f + " but was " + h.f, null);
            }
            if (!(obj2 instanceof WebSocketSession)) {
                throw new WebSocketException("Handshake exception, expected `WebSocketSession` content but was " + Reflection.a(obj2.getClass()), null);
            }
            Logger logger = WebSocketsKt.c;
            if (LoggerJvmKt.a(logger)) {
                logger.j("Receive websocket session from " + ((HttpClientCall) obj3).d().getG() + ": " + obj2);
            }
            WebSockets webSockets = this.m;
            long j = webSockets.a;
            if (j != 2147483647L) {
                ((WebSocketSession) obj2).A1(j);
            }
            if (typeInfo.a.equals(Reflection.a(DefaultClientWebSocketSession.class))) {
                WebSocketSession webSocketSession = (WebSocketSession) obj2;
                boolean z = webSocketSession instanceof DefaultWebSocketSession;
                if (z) {
                    defaultWebSocketSession = (DefaultWebSocketSession) webSocketSession;
                } else {
                    WebSocketChannelsConfig webSocketChannelsConfig = webSockets.c;
                    Logger logger2 = DefaultWebSocketSessionKt.a;
                    webSocketChannelsConfig.getClass();
                    if (z) {
                        j.x("Cannot wrap other DefaultWebSocketSession");
                        return null;
                    }
                    DefaultWebSocketSessionImpl defaultWebSocketSessionImpl = new DefaultWebSocketSessionImpl(webSocketSession, 0L, webSocketChannelsConfig.a, webSocketChannelsConfig.b);
                    defaultWebSocketSessionImpl.A1(webSockets.a);
                    defaultWebSocketSession = defaultWebSocketSessionImpl;
                }
                HttpClientCall httpClientCall = (HttpClientCall) obj3;
                DefaultClientWebSocketSession defaultClientWebSocketSession = new DefaultClientWebSocketSession(httpClientCall, defaultWebSocketSession);
                boolean z2 = this.n;
                ?? arrayList = EmptyList.f;
                ?? r10 = arrayList;
                if (z2) {
                    String strC = httpClientCall.e().getL().c("Sec-WebSocket-Extensions");
                    if (strC != null) {
                        int i3 = 6;
                        List listN = StringsKt.N(strC, new String[]{","}, 6);
                        arrayList = new ArrayList(CollectionsKt.o(listN, 10));
                        Iterator it = listN.iterator();
                        while (it.hasNext()) {
                            List listN2 = StringsKt.N((String) it.next(), new String[]{";"}, i3);
                            String string = StringsKt.f0((String) CollectionsKt.w(listN2)).toString();
                            List listS = CollectionsKt.s(listN2);
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.o(listS, 10));
                            Iterator it2 = listS.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(StringsKt.f0((String) it2.next()).toString());
                            }
                            arrayList.add(new WebSocketExtensionHeader(string, arrayList2));
                            i3 = 6;
                        }
                    }
                    List list = (List) httpClientCall.getAttributes().d(WebSocketsKt.a);
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((WebSocketExtension) it3.next()).a(arrayList);
                    }
                    r10 = arrayList3;
                }
                defaultClientWebSocketSession.f.T0(r10);
                delegatingClientWebSocketSession = defaultClientWebSocketSession;
            } else {
                delegatingClientWebSocketSession = new DelegatingClientWebSocketSession((HttpClientCall) obj3, (WebSocketSession) obj2);
            }
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(typeInfo, delegatingClientWebSocketSession);
            this.k = null;
            this.l = null;
            this.j = 1;
            if (pipelineContext.f(httpResponseContainer2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            Logger logger3 = WebSocketsKt.c;
            if (LoggerJvmKt.a(logger3)) {
                logger3.j("Skipping non-websocket response from " + ((HttpClientCall) obj3).d().getG() + ": " + i2);
                return unit;
            }
        }
        return unit;
    }
}
