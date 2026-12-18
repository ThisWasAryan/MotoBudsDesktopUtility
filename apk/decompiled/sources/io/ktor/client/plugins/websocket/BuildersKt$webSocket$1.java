package io.ktor.client.plugins.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.statement.DispatcherSwitching_jvmKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.WebSocketSessionKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.websocket.BuildersKt", f = "builders.kt", l = {271, 275, 281, 114, 116, 116, 297, 297}, m = "webSocket", v = 1)
final class BuildersKt$webSocket$1 extends ContinuationImpl {
    public Function2 i;
    public HttpStatement j;
    public HttpResponse k;
    public Object l;
    public Throwable m;
    public DefaultClientWebSocketSession n;
    public Throwable o;
    public int p;
    public int q;
    public int r;
    public int s;
    public /* synthetic */ Object t;
    public int u;

    /* JADX WARN: Code duplicated, block: B:52:0x013a A[Catch: all -> 0x00a7, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00a7, blocks: (B:56:0x015b, B:26:0x00a2, B:52:0x013a, B:73:0x01d4, B:74:0x01db), top: B:95:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x015b A[Catch: all -> 0x00a7, PHI: r0 r2 r5 r6 r7 r8 r15
  0x015b: PHI (r0v12 int) = (r0v9 int), (r0v13 int) binds: [B:54:0x0157, B:22:0x007f] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r2v17 ??) = (r2v32 ??), (r2v33 ??) binds: [B:54:0x0157, B:22:0x007f] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r5v8 int) = (r5v0 int), (r5v12 int) binds: [B:54:0x0157, B:22:0x007f] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r6v6 ??) = (r6v28 ??), (r6v29 ??) binds: [B:54:0x0157, B:22:0x007f] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r7v13 ??) = (r7v45 ??), (r7v16 ??) binds: [B:54:0x0157, B:22:0x007f] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r8v7 ??) = (r8v35 ??), (r8v14 ??) binds: [B:54:0x0157, B:22:0x007f] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r15v15 io.ktor.client.plugins.websocket.DefaultClientWebSocketSession) = 
  (r15v38 io.ktor.client.plugins.websocket.DefaultClientWebSocketSession)
  (r15v18 io.ktor.client.plugins.websocket.DefaultClientWebSocketSession)
 binds: [B:54:0x0157, B:22:0x007f] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00a7, blocks: (B:56:0x015b, B:26:0x00a2, B:52:0x013a, B:73:0x01d4, B:74:0x01db), top: B:95:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x017a  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a2 A[PHI: r0 r14 r15
  0x01a2: PHI (r0v21 int) = (r0v14 int), (r0v2 int) binds: [B:63:0x019f, B:8:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x01a2: PHI (r14v9 ??) = (r14v12 ??), (r14v13 'this' ?? A[IMMUTABLE_TYPE, THIS]) binds: [B:63:0x019f, B:8:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x01a2: PHI (r15v29 ??) = (r15v20 ??), (r15v31 ??) binds: [B:63:0x019f, B:8:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d4 A[Catch: all -> 0x00a7, TRY_ENTER, TryCatch #6 {all -> 0x00a7, blocks: (B:56:0x015b, B:26:0x00a2, B:52:0x013a, B:73:0x01d4, B:74:0x01db), top: B:95:0x00a2 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r14v0, types: [io.ktor.client.plugins.websocket.BuildersKt$webSocket$1, java.lang.Object, kotlin.coroutines.Continuation, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v3, types: [io.ktor.client.plugins.websocket.BuildersKt$webSocket$1, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* JADX WARN: Type inference failed for: r15v4, types: [io.ktor.client.statement.HttpResponse, kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Class, java.lang.Class<io.ktor.client.plugins.websocket.DefaultClientWebSocketSession>] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14, types: [int] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r7v11, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r7v12, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r7v13, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v6, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r8v1, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v4, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r8v5, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r8v6, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r8v7, types: [io.ktor.client.statement.HttpStatement] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r8;
        ?? r7;
        ?? r6;
        ?? r9;
        ?? r15;
        TypeReference typeReferenceB;
        ?? r10;
        Object obj2;
        ?? r2;
        ?? r11;
        ?? r5;
        ?? r12;
        ?? r16;
        ?? r3;
        Function2 function2;
        ?? r13;
        DefaultClientWebSocketSession defaultClientWebSocketSession;
        DefaultClientWebSocketSession defaultClientWebSocketSession2;
        int i;
        Throwable th;
        int i2;
        Object objInvoke;
        ?? r14;
        ?? r17;
        ?? r4;
        Object objB;
        DefaultClientWebSocketSession defaultClientWebSocketSession3;
        ?? r18;
        ?? r19;
        ?? r20;
        ?? r21;
        Object objB2;
        ?? r22;
        DefaultClientWebSocketSession defaultClientWebSocketSession4;
        ?? r23;
        ?? r24;
        ?? r110;
        Object objA;
        ?? r25;
        ?? r26;
        ?? r27;
        DefaultClientWebSocketSession defaultClientWebSocketSession5;
        ?? r111;
        this.t = obj;
        ?? r28 = DefaultClientWebSocketSession.class;
        int i3 = (this.u | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.u = i3;
        ?? r1 = CoroutineSingletons.f;
        ?? r29 = Unit.a;
        int i4 = 0;
        try {
            try {
                try {
                    switch (i3) {
                        case 0:
                            ResultKt.b(obj);
                            HttpClientPluginKt.a(null, WebSockets.d);
                            throw null;
                        case 1:
                            i3 = this.r;
                            r6 = this.q;
                            r9 = this.p;
                            r8 = this.j;
                            Function2 function3 = this.i;
                            ResultKt.b(obj);
                            r15 = (HttpResponse) obj;
                            try {
                                if (!DispatcherSwitching_jvmKt.a) {
                                    HttpClientCall f = r15.getF();
                                    ClassReference classReferenceA = Reflection.a(r28);
                                    try {
                                        typeReferenceB = Reflection.b(r28);
                                    } catch (Throwable unused) {
                                        typeReferenceB = null;
                                    }
                                    TypeInfo typeInfo = new TypeInfo(classReferenceA, typeReferenceB);
                                    this.i = function3;
                                    this.j = r8;
                                    this.k = r15;
                                    this.l = null;
                                    this.m = null;
                                    this.p = r9;
                                    this.q = r6;
                                    this.r = i3;
                                    this.s = 0;
                                    this.u = 3;
                                    Object objA2 = f.a(typeInfo, this);
                                    r1 = r1;
                                    r6 = r6;
                                    r9 = r9;
                                    r8 = r8;
                                    this = this;
                                    r15 = r15;
                                    if (objA2 != r1) {
                                        r10 = r15;
                                        obj2 = objA2;
                                        r2 = r6;
                                        r11 = r9;
                                        r13 = r8;
                                        function2 = function3;
                                        if (obj2 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession");
                                        }
                                        defaultClientWebSocketSession = (DefaultClientWebSocketSession) obj2;
                                        try {
                                            this.i = null;
                                            this.j = r13;
                                            this.k = r10;
                                            this.l = null;
                                            this.m = null;
                                            this.n = defaultClientWebSocketSession;
                                            this.p = r11;
                                            this.q = r2;
                                            this.r = i3;
                                            this.s = 0;
                                            this.u = 4;
                                            objInvoke = function2.invoke(defaultClientWebSocketSession, this);
                                            r1 = r1;
                                            r6 = r11;
                                            r9 = r10;
                                            r8 = r13;
                                            this = this;
                                            r15 = defaultClientWebSocketSession;
                                            r21 = r2;
                                            r20 = r11;
                                            r19 = r10;
                                            r18 = r13;
                                            defaultClientWebSocketSession3 = defaultClientWebSocketSession;
                                            if (objInvoke != r1) {
                                                this.i = null;
                                                this.j = r18;
                                                this.k = r19;
                                                this.l = null;
                                                this.m = null;
                                                this.n = defaultClientWebSocketSession3;
                                                this.p = r20;
                                                this.q = r21;
                                                this.r = i3;
                                                this.s = i4;
                                                this.u = 5;
                                                objB2 = WebSocketSessionKt.b(defaultClientWebSocketSession3, this);
                                                r1 = r1;
                                                r6 = r20;
                                                r9 = r19;
                                                r8 = r18;
                                                this = this;
                                                r15 = defaultClientWebSocketSession3;
                                                if (objB2 != r1) {
                                                    r22 = r20;
                                                    defaultClientWebSocketSession4 = defaultClientWebSocketSession3;
                                                    r27 = r21;
                                                    r26 = r19;
                                                    r25 = r18;
                                                    defaultClientWebSocketSession4.f.c().i(null);
                                                    r16 = r29;
                                                    r3 = r27;
                                                    r5 = r22;
                                                    r24 = defaultClientWebSocketSession4;
                                                    r12 = r26;
                                                    r23 = r25;
                                                    this.i = null;
                                                    this.j = null;
                                                    this.k = null;
                                                    this.l = r16;
                                                    this.m = null;
                                                    this.n = null;
                                                    this.p = r5;
                                                    this.q = r3;
                                                    this.r = i3;
                                                    r110 = 7;
                                                    r15 = 7;
                                                    this.u = 7;
                                                    objA = r23.a(r12, null, this);
                                                    r111 = objA;
                                                    r1 = r1;
                                                    r6 = r24;
                                                    r9 = r12;
                                                    r8 = r23;
                                                    this = objA;
                                                    if (objA != r1) {
                                                        r1 = r29;
                                                        r6 = r24;
                                                        r9 = r12;
                                                        r8 = r23;
                                                        this = r111;
                                                        r15 = r110;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            ?? r112 = r11;
                                            defaultClientWebSocketSession2 = defaultClientWebSocketSession;
                                            i = 0;
                                            th = th2;
                                            i2 = r112 == true ? 1 : 0;
                                            r4 = r2;
                                            r17 = r10;
                                            r14 = r13;
                                            this.i = null;
                                            this.j = r14;
                                            this.k = r17;
                                            this.l = null;
                                            this.m = null;
                                            this.n = defaultClientWebSocketSession2;
                                            this.o = th;
                                            this.p = i2;
                                            this.q = r4;
                                            this.r = i3;
                                            this.s = i;
                                            this.u = 6;
                                            objB = WebSocketSessionKt.b(defaultClientWebSocketSession2, this);
                                            r28 = r4;
                                            r29 = i2;
                                            defaultClientWebSocketSession5 = defaultClientWebSocketSession2;
                                            r7 = r17;
                                            r8 = r14;
                                            if (objB == r1) {
                                            }
                                            defaultClientWebSocketSession5.f.c().i(null);
                                            throw th;
                                        }
                                    }
                                    break;
                                } else {
                                    CoroutineContext.Element elementF = r15.getM().F(ContinuationInterceptor.Key.f);
                                    elementF.getClass();
                                    BuildersKt$webSocket$$inlined$body$1 buildersKt$webSocket$$inlined$body$1 = new BuildersKt$webSocket$$inlined$body$1(r15, null, function3);
                                    this.i = null;
                                    this.j = r8;
                                    this.k = r15;
                                    this.p = r9;
                                    this.q = r6;
                                    this.r = i3;
                                    this.u = 2;
                                    Object objF = kotlinx.coroutines.BuildersKt.f(elementF, buildersKt$webSocket$$inlined$body$1, this);
                                    if (objF == r1) {
                                        r1 = r1;
                                        r6 = r6;
                                        r9 = r9;
                                        r8 = r8;
                                        this = this;
                                        r15 = r15;
                                    } else {
                                        r5 = r9;
                                        r12 = r15;
                                        r16 = objF;
                                        r3 = r6;
                                        r24 = r6;
                                        r23 = r8;
                                        this.i = null;
                                        this.j = null;
                                        this.k = null;
                                        this.l = r16;
                                        this.m = null;
                                        this.n = null;
                                        this.p = r5;
                                        this.q = r3;
                                        this.r = i3;
                                        r110 = 7;
                                        r15 = 7;
                                        this.u = 7;
                                        objA = r23.a(r12, null, this);
                                        r111 = objA;
                                        r1 = r1;
                                        r6 = r24;
                                        r9 = r12;
                                        r8 = r23;
                                        this = objA;
                                        if (objA != r1) {
                                            r1 = r29;
                                            r6 = r24;
                                            r9 = r12;
                                            r8 = r23;
                                            this = r111;
                                            r15 = r110;
                                        }
                                    }
                                }
                                return r1;
                            } catch (Throwable th3) {
                                r29 = r9;
                                r7 = r15;
                                th = th3;
                                r28 = r6;
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    this.i = null;
                                    this.j = null;
                                    this.k = null;
                                    this.l = null;
                                    this.m = th4;
                                    this.n = null;
                                    this.o = null;
                                    this.p = r29;
                                    this.q = r28;
                                    this.r = i3;
                                    this.u = 8;
                                    if (r8.a(r7, th, this) != r1) {
                                        throw th4;
                                    }
                                }
                            }
                            break;
                        case 2:
                            i3 = this.r;
                            int i5 = this.q;
                            int i6 = this.p;
                            HttpResponse httpResponse = this.k;
                            HttpStatement httpStatement = this.j;
                            ResultKt.b(obj);
                            r3 = i5;
                            r5 = i6;
                            r12 = httpResponse;
                            r23 = httpStatement;
                            r16 = obj;
                            this.i = null;
                            this.j = null;
                            this.k = null;
                            this.l = r16;
                            this.m = null;
                            this.n = null;
                            this.p = r5;
                            this.q = r3;
                            this.r = i3;
                            r110 = 7;
                            r15 = 7;
                            this.u = 7;
                            objA = r23.a(r12, null, this);
                            r111 = objA;
                            r1 = r1;
                            r6 = r24;
                            r9 = r12;
                            r8 = r23;
                            this = objA;
                            if (objA != r1) {
                                r1 = r29;
                                r6 = r24;
                                r9 = r12;
                                r8 = r23;
                                this = r111;
                                r15 = r110;
                            }
                            return r1;
                        case 3:
                            i3 = this.r;
                            r28 = this.q;
                            int i7 = this.p;
                            r7 = this.k;
                            r8 = this.j;
                            Function2 function4 = this.i;
                            try {
                                ResultKt.b(obj);
                                r2 = r28;
                                r11 = i7;
                                r10 = r7;
                                r13 = r8;
                                function2 = function4;
                                obj2 = obj;
                                if (obj2 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession");
                                }
                                defaultClientWebSocketSession = (DefaultClientWebSocketSession) obj2;
                                this.i = null;
                                this.j = r13;
                                this.k = r10;
                                this.l = null;
                                this.m = null;
                                this.n = defaultClientWebSocketSession;
                                this.p = r11;
                                this.q = r2;
                                this.r = i3;
                                this.s = 0;
                                this.u = 4;
                                objInvoke = function2.invoke(defaultClientWebSocketSession, this);
                                r1 = r1;
                                r6 = r11;
                                r9 = r10;
                                r8 = r13;
                                this = this;
                                r15 = defaultClientWebSocketSession;
                                r21 = r2;
                                r20 = r11;
                                r19 = r10;
                                r18 = r13;
                                defaultClientWebSocketSession3 = defaultClientWebSocketSession;
                                if (objInvoke != r1) {
                                    this.i = null;
                                    this.j = r18;
                                    this.k = r19;
                                    this.l = null;
                                    this.m = null;
                                    this.n = defaultClientWebSocketSession3;
                                    this.p = r20;
                                    this.q = r21;
                                    this.r = i3;
                                    this.s = i4;
                                    this.u = 5;
                                    objB2 = WebSocketSessionKt.b(defaultClientWebSocketSession3, this);
                                    r1 = r1;
                                    r6 = r20;
                                    r9 = r19;
                                    r8 = r18;
                                    this = this;
                                    r15 = defaultClientWebSocketSession3;
                                    if (objB2 != r1) {
                                        r22 = r20;
                                        defaultClientWebSocketSession4 = defaultClientWebSocketSession3;
                                        r27 = r21;
                                        r26 = r19;
                                        r25 = r18;
                                        defaultClientWebSocketSession4.f.c().i(null);
                                        r16 = r29;
                                        r3 = r27;
                                        r5 = r22;
                                        r24 = defaultClientWebSocketSession4;
                                        r12 = r26;
                                        r23 = r25;
                                        this.i = null;
                                        this.j = null;
                                        this.k = null;
                                        this.l = r16;
                                        this.m = null;
                                        this.n = null;
                                        this.p = r5;
                                        this.q = r3;
                                        this.r = i3;
                                        r110 = 7;
                                        r15 = 7;
                                        this.u = 7;
                                        objA = r23.a(r12, null, this);
                                        r111 = objA;
                                        r1 = r1;
                                        r6 = r24;
                                        r9 = r12;
                                        r8 = r23;
                                        this = objA;
                                        if (objA != r1) {
                                            r1 = r29;
                                            r6 = r24;
                                            r9 = r12;
                                            r8 = r23;
                                            this = r111;
                                            r15 = r110;
                                        }
                                    }
                                }
                                return r1;
                            } catch (Throwable th5) {
                                th = th5;
                                r29 = i7;
                                throw th;
                            }
                        case 4:
                            i4 = this.s;
                            i3 = this.r;
                            int i8 = this.q;
                            int i9 = this.p;
                            DefaultClientWebSocketSession defaultClientWebSocketSession6 = this.n;
                            HttpResponse httpResponse2 = this.k;
                            HttpStatement httpStatement2 = this.j;
                            try {
                                ResultKt.b(obj);
                                defaultClientWebSocketSession3 = defaultClientWebSocketSession6;
                                r19 = httpResponse2;
                                r18 = httpStatement2;
                                r21 = i8;
                                r20 = i9;
                                this.i = null;
                                this.j = r18;
                                this.k = r19;
                                this.l = null;
                                this.m = null;
                                this.n = defaultClientWebSocketSession3;
                                this.p = r20;
                                this.q = r21;
                                this.r = i3;
                                this.s = i4;
                                this.u = 5;
                                objB2 = WebSocketSessionKt.b(defaultClientWebSocketSession3, this);
                                r1 = r1;
                                r6 = r20;
                                r9 = r19;
                                r8 = r18;
                                this = this;
                                r15 = defaultClientWebSocketSession3;
                                if (objB2 != r1) {
                                    r22 = r20;
                                    defaultClientWebSocketSession4 = defaultClientWebSocketSession3;
                                    r27 = r21;
                                    r26 = r19;
                                    r25 = r18;
                                    defaultClientWebSocketSession4.f.c().i(null);
                                    r16 = r29;
                                    r3 = r27;
                                    r5 = r22;
                                    r24 = defaultClientWebSocketSession4;
                                    r12 = r26;
                                    r23 = r25;
                                    this.i = null;
                                    this.j = null;
                                    this.k = null;
                                    this.l = r16;
                                    this.m = null;
                                    this.n = null;
                                    this.p = r5;
                                    this.q = r3;
                                    this.r = i3;
                                    r110 = 7;
                                    r15 = 7;
                                    this.u = 7;
                                    objA = r23.a(r12, null, this);
                                    r111 = objA;
                                    r1 = r1;
                                    r6 = r24;
                                    r9 = r12;
                                    r8 = r23;
                                    this = objA;
                                    if (objA != r1) {
                                        r1 = r29;
                                        r6 = r24;
                                        r9 = r12;
                                        r8 = r23;
                                        this = r111;
                                        r15 = r110;
                                    }
                                }
                                break;
                            } catch (Throwable th6) {
                                th = th6;
                                i = i4;
                                i2 = i9;
                                defaultClientWebSocketSession2 = defaultClientWebSocketSession6;
                                r17 = httpResponse2;
                                r14 = httpStatement2;
                                r4 = i8;
                                this.i = null;
                                this.j = r14;
                                this.k = r17;
                                this.l = null;
                                this.m = null;
                                this.n = defaultClientWebSocketSession2;
                                this.o = th;
                                this.p = i2;
                                this.q = r4;
                                this.r = i3;
                                this.s = i;
                                this.u = 6;
                                objB = WebSocketSessionKt.b(defaultClientWebSocketSession2, this);
                                r28 = r4;
                                r29 = i2;
                                defaultClientWebSocketSession5 = defaultClientWebSocketSession2;
                                r7 = r17;
                                r8 = r14;
                                if (objB == r1) {
                                }
                                defaultClientWebSocketSession5.f.c().i(null);
                                throw th;
                            }
                            return r1;
                        case 5:
                            i3 = this.r;
                            int i10 = this.q;
                            int i11 = this.p;
                            DefaultClientWebSocketSession defaultClientWebSocketSession7 = this.n;
                            HttpResponse httpResponse3 = this.k;
                            HttpStatement httpStatement3 = this.j;
                            ResultKt.b(obj);
                            r27 = i10;
                            r22 = i11;
                            defaultClientWebSocketSession4 = defaultClientWebSocketSession7;
                            r26 = httpResponse3;
                            r25 = httpStatement3;
                            defaultClientWebSocketSession4.f.c().i(null);
                            r16 = r29;
                            r3 = r27;
                            r5 = r22;
                            r24 = defaultClientWebSocketSession4;
                            r12 = r26;
                            r23 = r25;
                            this.i = null;
                            this.j = null;
                            this.k = null;
                            this.l = r16;
                            this.m = null;
                            this.n = null;
                            this.p = r5;
                            this.q = r3;
                            this.r = i3;
                            r110 = 7;
                            r15 = 7;
                            this.u = 7;
                            objA = r23.a(r12, null, this);
                            r111 = objA;
                            r1 = r1;
                            r6 = r24;
                            r9 = r12;
                            r8 = r23;
                            this = objA;
                            if (objA != r1) {
                                r1 = r29;
                                r6 = r24;
                                r9 = r12;
                                r8 = r23;
                                this = r111;
                                r15 = r110;
                            }
                            return r1;
                        case 6:
                            i3 = this.r;
                            int i12 = this.q;
                            int i13 = this.p;
                            th = this.o;
                            DefaultClientWebSocketSession defaultClientWebSocketSession8 = this.n;
                            HttpResponse httpResponse4 = this.k;
                            HttpStatement httpStatement4 = this.j;
                            ResultKt.b(obj);
                            r28 = i12;
                            r29 = i13;
                            defaultClientWebSocketSession5 = defaultClientWebSocketSession8;
                            r7 = httpResponse4;
                            r8 = httpStatement4;
                            defaultClientWebSocketSession5.f.c().i(null);
                            throw th;
                        case 7:
                            ResultKt.b(obj);
                            this = this;
                            r110 = obj;
                            r1 = r29;
                            r6 = r24;
                            r9 = r12;
                            r8 = r23;
                            this = r111;
                            r15 = r110;
                            return r1;
                        case 8:
                            Throwable th7 = this.m;
                            ResultKt.b(obj);
                            throw th7;
                        default:
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (CancellationException e) {
                    throw ExceptionUtilsJvmKt.a(e);
                }
            } catch (Throwable th8) {
                th = th8;
                r29 = 0;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }
}
