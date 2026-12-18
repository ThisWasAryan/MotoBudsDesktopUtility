package com.lenovo.quantum.sdk.windows;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.QTCallback;
import com.lenovo.quantum.sdk.QuantumClient;
import com.lenovo.quantum.sdk.apibridge.dataV1.InputData;
import com.lenovo.quantum.sdk.connection.ConnectionStatus;
import com.lenovo.quantum.sdk.logging.Logger;
import defpackage.j;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b&\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/lenovo/quantum/sdk/windows/NamedPipeClient;", "Lcom/lenovo/quantum/sdk/QuantumClient;", "<init>", "()V", "Lcom/lenovo/quantum/sdk/windows/NamedPipeConnection;", "createConnection", "()Lcom/lenovo/quantum/sdk/windows/NamedPipeConnection;", "Lcom/lenovo/quantum/sdk/QTCallback;", "callback", "", "platformContext", "", "configuration", "", "connectService", "(Lcom/lenovo/quantum/sdk/QTCallback;Ljava/lang/Object;Ljava/lang/String;)V", "disconnectFromService", "(Ljava/lang/Object;)V", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;", "input", "", "sendCommand", "(Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jobId", "abort", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class NamedPipeClient extends QuantumClient {
    public static final long JOB_ID_TIMEOUT = 10000;
    public NamedPipeConnection client;
    public Job heartbeatJob;
    public long nextRequestId;
    public Job receiveJob;
    public Function1 receiveTransport;
    public Function2 sendTransport;
    public final CoroutineScope scope = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c((JobSupport) SupervisorKt.b(), Dispatchers.a));
    public final Mutex writeLock = new MutexImpl();
    public final LinkedHashMap requestIdToJobId = new LinkedHashMap();
    public final Mutex connectionMutex = new MutexImpl();

    /* JADX INFO: renamed from: com.lenovo.quantum.sdk.windows.NamedPipeClient$abort$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public long J$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Mutex L$3;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NamedPipeClient.abort$suspendImpl(NamedPipeClient.this, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.lenovo.quantum.sdk.windows.NamedPipeClient$connectService$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class C01681 extends SuspendLambda implements Function2 {
        public final /* synthetic */ QTCallback $callback;
        public final /* synthetic */ Object $platformContext;
        public int I$0;
        public Mutex L$0;
        public NamedPipeClient L$1;
        public QTCallback L$2;
        public Object L$3;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01681(QTCallback qTCallback, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$callback = qTCallback;
            this.$platformContext = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NamedPipeClient.this.new C01681(this.$callback, this.$platformContext, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C01681) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00d6 A[Catch: all -> 0x001e, Exception -> 0x0021, TryCatch #2 {all -> 0x001e, blocks: (B:7:0x0019, B:35:0x00a9, B:37:0x00d6, B:38:0x00db, B:43:0x00f3, B:45:0x00ff, B:46:0x0112), top: B:55:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:45:0x00ff A[Catch: all -> 0x001e, TryCatch #2 {all -> 0x001e, blocks: (B:7:0x0019, B:35:0x00a9, B:37:0x00d6, B:38:0x00db, B:43:0x00f3, B:45:0x00ff, B:46:0x0112), top: B:55:0x000b }] */
        /* JADX WARN: Instruction removed from duplicated block: B:45:0x00ff, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r11v10 */
        /* JADX WARN: Type inference failed for: r11v11, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r11v12 */
        /* JADX WARN: Type inference failed for: r11v14, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v16 */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v18 */
        /* JADX WARN: Type inference failed for: r11v5 */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v9 */
        /* JADX WARN: Type inference failed for: r12v2 */
        /* JADX WARN: Type inference failed for: r12v23 */
        /* JADX WARN: Type inference failed for: r12v24 */
        /* JADX WARN: Type inference failed for: r12v3, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r12v6, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r1v1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r12;
            Throwable th;
            QTCallback qTCallback;
            int i;
            Object obj2;
            NamedPipeClient namedPipeClient;
            QTCallback qTCallback2;
            Exception e;
            ?? r11;
            ?? r13;
            Object obj3;
            NamedPipeClient namedPipeClient2;
            Logger logger;
            String tag;
            ?? r14;
            Logger logger2;
            String tag2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i2 = this.label;
            Unit unit = Unit.a;
            try {
                try {
                    if (i2 == 0) {
                        ResultKt.b(obj);
                        Mutex mutex = NamedPipeClient.this.connectionMutex;
                        NamedPipeClient namedPipeClient3 = NamedPipeClient.this;
                        qTCallback = this.$callback;
                        Object obj4 = this.$platformContext;
                        this.L$0 = mutex;
                        this.L$1 = namedPipeClient3;
                        this.L$2 = qTCallback;
                        this.L$3 = obj4;
                        i = 0;
                        this.I$0 = 0;
                        this.label = 1;
                        if (mutex.a(this) != coroutineSingletons) {
                            obj2 = obj4;
                            namedPipeClient = namedPipeClient3;
                            r12 = mutex;
                        }
                        return coroutineSingletons;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj3 = this.L$3;
                        qTCallback2 = this.L$2;
                        namedPipeClient2 = this.L$1;
                        r13 = this.L$0;
                        try {
                            ResultKt.b(obj);
                            r13 = r13;
                            Pair pair = (Pair) obj;
                            Function2 function2 = (Function2) pair.f;
                            Function1 function1 = (Function1) pair.g;
                            namedPipeClient2.sendTransport = function2;
                            namedPipeClient2.receiveTransport = function1;
                            namedPipeClient2.receiveJob = BuildersKt.c(namedPipeClient2.scope, null, null, new NamedPipeClient$connectService$1$1$2(namedPipeClient2, qTCallback2, obj3, null), 3);
                            logger2 = Logger.INSTANCE;
                            tag2 = logger2.getTag();
                            if (logger2.getDEBUG()) {
                                logger2.d(tag2, "Connected via named pipe...");
                            }
                            namedPipeClient2.heartbeatJob = BuildersKt.c(namedPipeClient2.scope, null, null, new NamedPipeClient$connectService$1$1$4(namedPipeClient2, null), 3);
                            r14 = r13;
                        } catch (Exception e2) {
                            e = e2;
                            obj2 = obj3;
                            namedPipeClient = namedPipeClient2;
                            r11 = r13;
                            logger = Logger.INSTANCE;
                            tag = logger.getTag();
                            if (logger.getDEBUG()) {
                                logger.d(tag, "Error connecting via named pipe: " + e.getMessage());
                            }
                            qTCallback2.onConnectionStatus(ConnectionStatus.ERROR);
                            namedPipeClient.disconnectFromService(obj2);
                            r14 = r11;
                        }
                        r14.d(null);
                        return unit;
                    }
                    int i3 = this.I$0;
                    obj2 = this.L$3;
                    qTCallback = this.L$2;
                    namedPipeClient = this.L$1;
                    Mutex mutex2 = this.L$0;
                    ResultKt.b(obj);
                    r12 = mutex2;
                    i = i3;
                    if (namedPipeClient.client != null) {
                        Logger logger3 = Logger.INSTANCE;
                        String tag3 = logger3.getTag();
                        if (logger3.getDEBUG()) {
                            logger3.d(tag3, "Client already connected");
                        }
                        r12.d(null);
                        return unit;
                    }
                    try {
                        namedPipeClient.setCallback(qTCallback2);
                        namedPipeClient.client = namedPipeClient.createConnection();
                        NamedPipeConnection namedPipeConnection = namedPipeClient.client;
                        namedPipeConnection.getClass();
                        this.L$0 = r12;
                        this.L$1 = namedPipeClient;
                        this.L$2 = qTCallback2;
                        this.L$3 = obj2;
                        this.I$0 = i;
                        this.label = 2;
                        Object objConnect = namedPipeConnection.connect(this);
                        if (objConnect != coroutineSingletons) {
                            ?? r1 = r12;
                            obj = objConnect;
                            r13 = r1;
                            obj3 = obj2;
                            namedPipeClient2 = namedPipeClient;
                            Pair pair2 = (Pair) obj;
                            Function2 function3 = (Function2) pair2.f;
                            Function1 function4 = (Function1) pair2.g;
                            namedPipeClient2.sendTransport = function3;
                            namedPipeClient2.receiveTransport = function4;
                            namedPipeClient2.receiveJob = BuildersKt.c(namedPipeClient2.scope, null, null, new NamedPipeClient$connectService$1$1$2(namedPipeClient2, qTCallback2, obj3, null), 3);
                            logger2 = Logger.INSTANCE;
                            tag2 = logger2.getTag();
                            if (logger2.getDEBUG()) {
                                logger2.d(tag2, "Connected via named pipe...");
                            }
                            namedPipeClient2.heartbeatJob = BuildersKt.c(namedPipeClient2.scope, null, null, new NamedPipeClient$connectService$1$1$4(namedPipeClient2, null), 3);
                            r14 = r13;
                            r14.d(null);
                            return unit;
                        }
                        return coroutineSingletons;
                    } catch (Exception e3) {
                        ?? r10 = r12;
                        e = e3;
                        r11 = r10;
                        logger = Logger.INSTANCE;
                        tag = logger.getTag();
                        if (logger.getDEBUG()) {
                            logger.d(tag, "Error connecting via named pipe: " + e.getMessage());
                        }
                        qTCallback2.onConnectionStatus(ConnectionStatus.ERROR);
                        namedPipeClient.disconnectFromService(obj2);
                        r14 = r11;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r12.d(null);
                    throw th;
                }
                qTCallback2 = qTCallback;
            } catch (Throwable th3) {
                r12 = this;
                th = th3;
            }
        }
    }

    /* JADX INFO: renamed from: com.lenovo.quantum.sdk.windows.NamedPipeClient$sendCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class C01691 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public long J$0;
        public NamedPipeClient L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Mutex L$4;
        public Object L$5;
        public Object L$6;
        public int label;
        public /* synthetic */ Object result;

        public C01691(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NamedPipeClient.sendCommand$suspendImpl(NamedPipeClient.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object abort$suspendImpl(NamedPipeClient namedPipeClient, long j, Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        int i;
        byte[] bArr;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = namedPipeClient.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = namedPipeClient.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = anonymousClass1.label;
        try {
            if (i3 == 0) {
                ResultKt.b(obj);
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.c(jsonObjectBuilder, "type", "abort");
                JsonElementBuildersKt.b(jsonObjectBuilder, "jobId", new Long(j));
                byte[] bArrS = StringsKt.s(Json.d.b(JsonObject.INSTANCE.serializer(), jsonObjectBuilder.a()));
                mutex = namedPipeClient.writeLock;
                anonymousClass1.L$0 = namedPipeClient;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = bArrS;
                anonymousClass1.L$3 = mutex;
                anonymousClass1.J$0 = j;
                i = 0;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                if (mutex.a(anonymousClass1) != coroutineSingletons) {
                    bArr = bArrS;
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = anonymousClass1.L$3;
                try {
                    ResultKt.b(obj);
                    Unit unit = Unit.a;
                    mutex2.d(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    mutex = mutex2;
                    mutex.d(null);
                    throw th;
                }
            }
            int i4 = anonymousClass1.I$0;
            j = anonymousClass1.J$0;
            mutex = anonymousClass1.L$3;
            bArr = (byte[]) anonymousClass1.L$2;
            NamedPipeClient namedPipeClient2 = (NamedPipeClient) anonymousClass1.L$0;
            ResultKt.b(obj);
            i = i4;
            namedPipeClient = namedPipeClient2;
            Function2 function2 = namedPipeClient.sendTransport;
            if (function2 == null) {
                Intrinsics.f("sendTransport");
                throw null;
            }
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = mutex;
            anonymousClass1.J$0 = j;
            anonymousClass1.I$0 = i;
            anonymousClass1.label = 2;
            if (function2.invoke(bArr, anonymousClass1) != coroutineSingletons) {
                mutex2 = mutex;
                Unit unit2 = Unit.a;
                mutex2.d(null);
                return unit2;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            th = th3;
            mutex.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object access$heartbeat(NamedPipeClient namedPipeClient, Continuation continuation) throws Throwable {
        NamedPipeClient$heartbeat$1 namedPipeClient$heartbeat$1;
        byte[] bArrS;
        Mutex mutex;
        int i;
        Mutex mutex2;
        namedPipeClient.getClass();
        if (continuation instanceof NamedPipeClient$heartbeat$1) {
            namedPipeClient$heartbeat$1 = (NamedPipeClient$heartbeat$1) continuation;
            int i2 = namedPipeClient$heartbeat$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                namedPipeClient$heartbeat$1.label = i2 - Integer.MIN_VALUE;
            } else {
                namedPipeClient$heartbeat$1 = new NamedPipeClient$heartbeat$1(namedPipeClient, continuation);
            }
        } else {
            namedPipeClient$heartbeat$1 = new NamedPipeClient$heartbeat$1(namedPipeClient, continuation);
        }
        Object obj = namedPipeClient$heartbeat$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = namedPipeClient$heartbeat$1.label;
        try {
            if (i3 == 0) {
                ResultKt.b(obj);
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.c(jsonObjectBuilder, "type", "heartbeat");
                bArrS = StringsKt.s(Json.d.b(JsonObject.INSTANCE.serializer(), jsonObjectBuilder.a()));
                mutex = namedPipeClient.writeLock;
                namedPipeClient$heartbeat$1.L$0 = null;
                namedPipeClient$heartbeat$1.L$1 = bArrS;
                namedPipeClient$heartbeat$1.L$2 = mutex;
                i = 0;
                namedPipeClient$heartbeat$1.I$0 = 0;
                namedPipeClient$heartbeat$1.label = 1;
                if (mutex.a(namedPipeClient$heartbeat$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = namedPipeClient$heartbeat$1.L$2;
                try {
                    ResultKt.b(obj);
                    Unit unit = Unit.a;
                    mutex2.d(null);
                    return unit;
                } catch (Throwable th) {
                    mutex = mutex2;
                    th = th;
                    mutex.d(null);
                    throw th;
                }
            }
            i = namedPipeClient$heartbeat$1.I$0;
            Mutex mutex3 = namedPipeClient$heartbeat$1.L$2;
            bArrS = (byte[]) namedPipeClient$heartbeat$1.L$1;
            ResultKt.b(obj);
            mutex = mutex3;
            Function2 function2 = namedPipeClient.sendTransport;
            if (function2 == null) {
                Intrinsics.f("sendTransport");
                throw null;
            }
            namedPipeClient$heartbeat$1.L$0 = null;
            namedPipeClient$heartbeat$1.L$1 = null;
            namedPipeClient$heartbeat$1.L$2 = mutex;
            namedPipeClient$heartbeat$1.I$0 = i;
            namedPipeClient$heartbeat$1.label = 2;
            if (function2.invoke(bArrS, namedPipeClient$heartbeat$1) != coroutineSingletons) {
                mutex2 = mutex;
                Unit unit2 = Unit.a;
                mutex2.d(null);
                return unit2;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutex.d(null);
            throw th;
        }
    }

    public static final Object access$pollForReceive(NamedPipeClient namedPipeClient, QTCallback qTCallback, Continuation continuation) throws Throwable {
        namedPipeClient.getClass();
        Object objF = BuildersKt.f(Dispatchers.a, new NamedPipeClient$pollForReceive$2(namedPipeClient, qTCallback, null), continuation);
        return objF == CoroutineSingletons.f ? objF : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0176  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [kotlinx.coroutines.sync.Mutex] */
    public static Object sendCommand$suspendImpl(NamedPipeClient namedPipeClient, InputData inputData, Continuation continuation) throws Throwable {
        C01691 c01691;
        String strB;
        CompletableDeferred completableDeferredA;
        Mutex mutex;
        NamedPipeClient namedPipeClient2;
        int i;
        Mutex mutex2;
        int i2;
        CompletableDeferred completableDeferred;
        int i3;
        long j;
        NamedPipeClient namedPipeClient3;
        NamedPipeClient namedPipeClient4;
        long j2;
        NamedPipeClient namedPipeClient5;
        long j3;
        long jLongValue;
        if (continuation instanceof C01691) {
            c01691 = (C01691) continuation;
            int i4 = c01691.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c01691.label = i4 - Integer.MIN_VALUE;
            } else {
                c01691 = namedPipeClient.new C01691(continuation);
            }
        } else {
            c01691 = namedPipeClient.new C01691(continuation);
        }
        Object objB = c01691.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i5 = c01691.label;
        Mutex mutex3 = null;
        ?? r10 = 1;
        try {
            try {
                if (i5 == 0) {
                    ResultKt.b(objB);
                    if (namedPipeClient.sendTransport == null) {
                        Logger logger = Logger.INSTANCE;
                        logger.e(logger.getTag(), "Not connected, cannot sendCommand");
                        return new Long(-1L);
                    }
                    strB = Json.d.b(InputData.INSTANCE.serializer(), inputData);
                    completableDeferredA = CompletableDeferredKt.a(null);
                    mutex = namedPipeClient.writeLock;
                    c01691.L$0 = namedPipeClient;
                    c01691.L$1 = null;
                    c01691.L$2 = strB;
                    c01691.L$3 = completableDeferredA;
                    c01691.L$4 = mutex;
                    c01691.I$0 = 0;
                    c01691.label = 1;
                    if (mutex.a(c01691) != coroutineSingletons) {
                        namedPipeClient2 = namedPipeClient;
                        i = 0;
                    }
                    return coroutineSingletons;
                }
                if (i5 == 1) {
                    i = c01691.I$0;
                    mutex = c01691.L$4;
                    CompletableDeferred completableDeferred2 = (CompletableDeferred) c01691.L$3;
                    strB = (String) c01691.L$2;
                    namedPipeClient2 = c01691.L$0;
                    ResultKt.b(objB);
                    completableDeferredA = completableDeferred2;
                } else {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j3 = c01691.J$0;
                        mutex3 = c01691.L$4;
                        namedPipeClient5 = c01691.L$0;
                        try {
                            ResultKt.b(objB);
                            jLongValue = ((Number) objB).longValue();
                        } catch (TimeoutCancellationException unused) {
                            namedPipeClient4 = namedPipeClient5;
                            j2 = j3;
                            Logger logger2 = Logger.INSTANCE;
                            logger2.e(logger2.getTag(), "Timed out waiting for job id");
                            namedPipeClient4.requestIdToJobId.remove(new Long(j2));
                            jLongValue = -1;
                        }
                        Long l = new Long(jLongValue);
                        mutex3.d(null);
                        return l;
                    }
                    long j4 = c01691.J$0;
                    i3 = c01691.I$1;
                    i2 = c01691.I$0;
                    mutex2 = c01691.L$4;
                    CompletableDeferred completableDeferred3 = (CompletableDeferred) c01691.L$3;
                    namedPipeClient2 = c01691.L$0;
                    ResultKt.b(objB);
                    j = j4;
                    completableDeferred = completableDeferred3;
                    mutex3 = mutex2;
                    namedPipeClient3 = namedPipeClient2;
                    try {
                        NamedPipeClient$sendCommand$3$1 namedPipeClient$sendCommand$3$1 = new NamedPipeClient$sendCommand$3$1(completableDeferred, namedPipeClient3, j, null);
                        namedPipeClient4 = namedPipeClient3;
                        j2 = j;
                        try {
                            c01691.L$0 = namedPipeClient4;
                            c01691.L$1 = null;
                            c01691.L$2 = null;
                            c01691.L$3 = null;
                            c01691.L$4 = mutex3;
                            c01691.L$5 = null;
                            c01691.L$6 = null;
                            c01691.I$0 = i2;
                            c01691.I$1 = i3;
                            c01691.J$0 = j2;
                            c01691.label = 3;
                            objB = TimeoutKt.b(JOB_ID_TIMEOUT, namedPipeClient$sendCommand$3$1, c01691);
                            if (objB != coroutineSingletons) {
                                namedPipeClient5 = namedPipeClient4;
                                j3 = j2;
                                jLongValue = ((Number) objB).longValue();
                                Long l2 = new Long(jLongValue);
                                mutex3.d(null);
                                return l2;
                            }
                            return coroutineSingletons;
                        } catch (TimeoutCancellationException unused2) {
                            Logger logger3 = Logger.INSTANCE;
                            logger3.e(logger3.getTag(), "Timed out waiting for job id");
                            namedPipeClient4.requestIdToJobId.remove(new Long(j2));
                            jLongValue = -1;
                        }
                    } catch (TimeoutCancellationException unused3) {
                        namedPipeClient4 = namedPipeClient3;
                        j2 = j;
                    }
                }
                mutex2 = mutex;
                long j5 = namedPipeClient2.nextRequestId;
                namedPipeClient2.nextRequestId = j5 + 1;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.c(jsonObjectBuilder, "type", "command");
                JsonElementBuildersKt.b(jsonObjectBuilder, "requestId", new Long(j5));
                JsonElementBuildersKt.c(jsonObjectBuilder, "data", strB);
                byte[] bArrS = StringsKt.s(Json.d.b(JsonObject.INSTANCE.serializer(), jsonObjectBuilder.a()));
                namedPipeClient2.requestIdToJobId.put(new Long(j5), completableDeferredA);
                Function2 function2 = namedPipeClient2.sendTransport;
                if (function2 == null) {
                    Intrinsics.f("sendTransport");
                    throw null;
                }
                c01691.L$0 = namedPipeClient2;
                c01691.L$1 = null;
                c01691.L$2 = null;
                c01691.L$3 = completableDeferredA;
                c01691.L$4 = mutex2;
                c01691.L$5 = null;
                c01691.L$6 = null;
                c01691.I$0 = i;
                c01691.I$1 = 0;
                c01691.J$0 = j5;
                c01691.label = 2;
                if (function2.invoke(bArrS, c01691) != coroutineSingletons) {
                    i2 = i;
                    completableDeferred = completableDeferredA;
                    i3 = 0;
                    j = j5;
                    mutex3 = mutex2;
                    namedPipeClient3 = namedPipeClient2;
                    NamedPipeClient$sendCommand$3$1 namedPipeClient$sendCommand$3$2 = new NamedPipeClient$sendCommand$3$1(completableDeferred, namedPipeClient3, j, null);
                    namedPipeClient4 = namedPipeClient3;
                    j2 = j;
                    c01691.L$0 = namedPipeClient4;
                    c01691.L$1 = null;
                    c01691.L$2 = null;
                    c01691.L$3 = null;
                    c01691.L$4 = mutex3;
                    c01691.L$5 = null;
                    c01691.L$6 = null;
                    c01691.I$0 = i2;
                    c01691.I$1 = i3;
                    c01691.J$0 = j2;
                    c01691.label = 3;
                    objB = TimeoutKt.b(JOB_ID_TIMEOUT, namedPipeClient$sendCommand$3$2, c01691);
                    if (objB != coroutineSingletons) {
                        namedPipeClient5 = namedPipeClient4;
                        j3 = j2;
                        jLongValue = ((Number) objB).longValue();
                        Long l3 = new Long(jLongValue);
                        mutex3.d(null);
                        return l3;
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                th = th;
                r10.d(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            r10 = mutex3;
            r10.d(null);
            throw th;
        }
    }

    @Override // com.lenovo.quantum.sdk.QuantumClient
    @Nullable
    public Object abort(long j, @NotNull Continuation<? super Unit> continuation) {
        return abort$suspendImpl(this, j, continuation);
    }

    @Override // com.lenovo.quantum.sdk.QuantumClient
    public void connectService(@NotNull QTCallback callback, @Nullable Object platformContext, @Nullable String configuration) {
        callback.getClass();
        BuildersKt.c(this.scope, null, null, new C01681(callback, platformContext, null), 3);
    }

    @NotNull
    public abstract NamedPipeConnection createConnection();

    @Override // com.lenovo.quantum.sdk.QuantumClient
    public void disconnectFromService(@Nullable Object platformContext) {
        Logger logger = Logger.INSTANCE;
        String tag = logger.getTag();
        if (logger.getDEBUG()) {
            NamedPipeConnection namedPipeConnection = this.client;
            logger.d(tag, "Disconnecting named pipe client (" + (namedPipeConnection != null ? namedPipeConnection.getSid() : null) + ")...");
        }
        NamedPipeConnection namedPipeConnection2 = this.client;
        if (namedPipeConnection2 != null) {
            namedPipeConnection2.close();
        }
        this.client = null;
        QTCallback callback = getCallback();
        if (callback != null) {
            callback.onConnectionStatus(ConnectionStatus.DISCONNECTED);
        }
        setCallback(null);
        Job job = this.receiveJob;
        if (job != null) {
            job.i(null);
        }
        this.receiveJob = null;
        Job job2 = this.heartbeatJob;
        if (job2 != null) {
            job2.i(null);
        }
        this.heartbeatJob = null;
    }

    @Override // com.lenovo.quantum.sdk.QuantumClient
    @Nullable
    public Object sendCommand(@NotNull InputData inputData, @NotNull Continuation<? super Long> continuation) {
        return sendCommand$suspendImpl(this, inputData, continuation);
    }
}
