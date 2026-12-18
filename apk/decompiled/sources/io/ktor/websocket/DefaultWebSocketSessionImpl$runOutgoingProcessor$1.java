package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.util.cio.ChannelIOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1", f = "DefaultWebSocketSession.kt", l = {320, 332, 332, 332, 324, 332, 332, 328, 332, 332}, m = "invokeSuspend", v = 1)
final class DefaultWebSocketSessionImpl$runOutgoingProcessor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Throwable j;
    public Unit k;
    public int l;
    public final /* synthetic */ DefaultWebSocketSessionImpl m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultWebSocketSessionImpl$runOutgoingProcessor$1(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, Continuation continuation) {
        super(2, continuation);
        this.m = defaultWebSocketSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultWebSocketSessionImpl$runOutgoingProcessor$1(this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultWebSocketSessionImpl$runOutgoingProcessor$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x010c A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20 */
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
    public final Object invokeSuspend(Object obj) throws Throwable {
        CloseReason closeReason;
        ?? r9;
        DefaultWebSocketSessionImpl defaultWebSocketSessionImpl = this.m;
        WebSocketSession webSocketSession = defaultWebSocketSessionImpl.f;
        Channel channel = defaultWebSocketSessionImpl.k;
        Object obj2 = CoroutineSingletons.f;
        int i = this.l;
        Unit unit = Unit.a;
        try {
            try {
                switch (i) {
                    case 0:
                        ResultKt.b(obj);
                        this.l = 1;
                        if (DefaultWebSocketSessionImpl.b(defaultWebSocketSessionImpl, this) != obj2) {
                            channel.i(null);
                            this.l = 2;
                            this = WebSocketSessionKt.b(webSocketSession, this);
                            if (this != obj2) {
                                return unit;
                            }
                        }
                        return obj2;
                    case 1:
                        ResultKt.b(obj);
                        channel.i(null);
                        this.l = 2;
                        this = WebSocketSessionKt.b(webSocketSession, this);
                        if (this != obj2) {
                            return obj2;
                        }
                        return unit;
                    case 2:
                        ResultKt.b(obj);
                        return unit;
                    case 3:
                    case 4:
                    case 6:
                    case 7:
                        ResultKt.b(obj);
                        return unit;
                    case 5:
                        ResultKt.b(obj);
                        this = this;
                        channel.i(null);
                        r9.j = null;
                        r9.l = 6;
                        if (WebSocketSessionKt.b(webSocketSession, r9) != obj2) {
                            return obj2;
                        }
                        return unit;
                    case 8:
                        ResultKt.b(obj);
                        channel.i(null);
                        this.j = null;
                        this.k = unit;
                        this.l = 9;
                        if (WebSocketSessionKt.b(webSocketSession, this) == obj2) {
                            return obj2;
                        }
                        return unit;
                    case 9:
                        Unit unit2 = this.k;
                        ResultKt.b(obj);
                        return unit2;
                    case 10:
                        Throwable th = this.j;
                        ResultKt.b(obj);
                        throw th;
                    default:
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (ChannelIOException unused) {
                channel.i(null);
                this.l = 7;
                if (WebSocketSessionKt.b(webSocketSession, this) == obj2) {
                    return obj2;
                }
            } catch (CancellationException unused2) {
                CloseReason.Codes.Companion companion = CloseReason.Codes.g;
                CloseReason closeReason2 = new CloseReason((short) 1000, "");
                this.j = null;
                this.l = 5;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = DefaultWebSocketSessionImpl.n;
                Object objE = defaultWebSocketSessionImpl.e(closeReason2, null, this);
                r9 = this;
                if (objE != obj2) {
                    channel.i(null);
                    r9.j = null;
                    r9.l = 6;
                    if (WebSocketSessionKt.b(webSocketSession, r9) != obj2) {
                        return unit;
                    }
                }
            } catch (ClosedReceiveChannelException unused3) {
                channel.i(null);
                this.l = 4;
                if (WebSocketSessionKt.b(webSocketSession, this) == obj2) {
                    return obj2;
                }
            } catch (ClosedSendChannelException unused4) {
                channel.i(null);
                this.l = 3;
                if (WebSocketSessionKt.b(webSocketSession, this) == obj2) {
                    return obj2;
                }
            } catch (Throwable th2) {
                channel.i(ExceptionsKt.a("Failed to send frame", th2));
                this.j = null;
                this.l = 8;
                if (th2 instanceof CancellationException) {
                    CloseReason.Codes.Companion companion2 = CloseReason.Codes.g;
                    closeReason = new CloseReason((short) 1000, "");
                } else {
                    CloseReason.Codes.Companion companion3 = CloseReason.Codes.g;
                    String string = th2.toString();
                    string.getClass();
                    closeReason = new CloseReason((short) 1011, string);
                }
                Object objA = WebSocketSessionKt.a(webSocketSession, closeReason, this);
                if (objA != CoroutineSingletons.f) {
                    objA = unit;
                }
                if (objA != obj2) {
                }
                return obj2;
            }
        } catch (Throwable th3) {
            channel.i(null);
            this.j = th3;
            this.l = 10;
            if (WebSocketSessionKt.b(webSocketSession, this) != obj2) {
                throw th3;
            }
        }
    }
}
