package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.c;
import defpackage.j;
import defpackage.y5;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.sse.ServerSentEvent;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.LineEnding;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/DefaultClientSSESession;", "Lio/ktor/client/plugins/sse/SSESession;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DefaultClientSSESession implements SSESession {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(DefaultClientSSESession.class, "closed");

    @NotNull
    private volatile /* synthetic */ int closed;
    public ByteReadChannel f;
    public final CoroutineContext g;
    public String h;
    public long i;
    public final boolean j;
    public final boolean k;
    public boolean l;
    public final BodyBuffer m;
    public final HttpRequestBuilder n;
    public final HttpClient o;
    public final CoroutineContext p;
    public final FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 q;

    /* JADX WARN: Code duplicated, block: B:11:0x0050  */
    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0057  */
    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0061  */
    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0071  */
    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c4  */
    public DefaultClientSSESession(SSEClientContent sSEClientContent, ByteReadChannel byteReadChannel) {
        long jI;
        SSEBufferPolicy sSEBufferPolicy;
        BodyBuffer lines;
        byteReadChannel.getClass();
        CoroutineContext coroutineContextG = sSEClientContent.f.G(JobKt.a()).G(new CoroutineName("DefaultClientSSESession"));
        coroutineContextG.getClass();
        this.f = byteReadChannel;
        this.g = coroutineContextG;
        long j = sSEClientContent.b;
        if ((((int) j) & 1) == 1) {
            jI = Duration.e(j) ? jI : j >> 1;
            this.i = jI;
            this.j = sSEClientContent.c;
            this.k = sSEClientContent.d;
            this.l = false;
            sSEBufferPolicy = sSEClientContent.e;
            sSEBufferPolicy.getClass();
            if (sSEBufferPolicy instanceof SSEBufferPolicy.Off) {
                lines = BodyBuffer.Empty.a;
            } else if (sSEBufferPolicy instanceof SSEBufferPolicy.LastEvent) {
                lines = new BodyBuffer.Events(1);
            } else if (sSEBufferPolicy instanceof SSEBufferPolicy.LastEvents) {
                lines = new BodyBuffer.Events(0);
            } else if (sSEBufferPolicy instanceof SSEBufferPolicy.LastLines) {
                lines = new BodyBuffer.Lines(0);
            } else {
                if (sSEBufferPolicy instanceof SSEBufferPolicy.All) {
                    y5.d();
                    throw null;
                }
                lines = new BodyBuffer.Lines(Integer.MAX_VALUE);
            }
            this.m = lines;
            HttpRequestBuilder httpRequestBuilder = sSEClientContent.g;
            this.n = httpRequestBuilder;
            this.o = (HttpClient) httpRequestBuilder.f.d(SSEKt.c);
            this.p = sSEClientContent.f;
            this.closed = 0;
            this.q = new FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(new FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1(FlowKt.r(new DefaultClientSSESession$_incoming$1(this, null)), new DefaultClientSSESession$_incoming$2(3, null)), new DefaultClientSSESession$_incoming$3(this, null));
            JobKt.g(coroutineContextG).L0(new c(16, this));
        }
        Duration.Companion companion = Duration.g;
        jI = Duration.i(j, DurationUnit.MILLISECONDS);
        this.i = jI;
        this.j = sSEClientContent.c;
        this.k = sSEClientContent.d;
        this.l = false;
        sSEBufferPolicy = sSEClientContent.e;
        sSEBufferPolicy.getClass();
        if (sSEBufferPolicy instanceof SSEBufferPolicy.Off) {
            lines = BodyBuffer.Empty.a;
        } else if (sSEBufferPolicy instanceof SSEBufferPolicy.LastEvent) {
            lines = new BodyBuffer.Events(1);
        } else if (sSEBufferPolicy instanceof SSEBufferPolicy.LastEvents) {
            lines = new BodyBuffer.Events(0);
        } else if (sSEBufferPolicy instanceof SSEBufferPolicy.LastLines) {
            lines = new BodyBuffer.Lines(0);
        } else {
            if (sSEBufferPolicy instanceof SSEBufferPolicy.All) {
                y5.d();
                throw null;
            }
            lines = new BodyBuffer.Lines(Integer.MAX_VALUE);
        }
        this.m = lines;
        HttpRequestBuilder httpRequestBuilder2 = sSEClientContent.g;
        this.n = httpRequestBuilder2;
        this.o = (HttpClient) httpRequestBuilder2.f.d(SSEKt.c);
        this.p = sSEClientContent.f;
        this.closed = 0;
        this.q = new FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(new FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1(FlowKt.r(new DefaultClientSSESession$_incoming$1(this, null)), new DefaultClientSSESession$_incoming$2(3, null)), new DefaultClientSSESession$_incoming$3(this, null));
        JobKt.g(coroutineContextG).L0(new c(16, this));
    }

    public static final HttpRequestBuilder a(DefaultClientSSESession defaultClientSSESession) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.e(defaultClientSSESession.n);
        AttributeKey attributeKey = BuildersKt.a;
        Attributes attributes = httpRequestBuilder.f;
        attributes.b(attributeKey);
        attributes.g(SSEKt.d, Boolean.TRUE);
        String str = defaultClientSSESession.h;
        if (str != null) {
            httpRequestBuilder.c.d("Last-Event-ID", str);
        }
        return httpRequestBuilder;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(DefaultClientSSESession defaultClientSSESession, ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) throws Throwable {
        DefaultClientSSESession$tryParseEvent$1 defaultClientSSESession$tryParseEvent$1;
        if (continuationImpl instanceof DefaultClientSSESession$tryParseEvent$1) {
            defaultClientSSESession$tryParseEvent$1 = (DefaultClientSSESession$tryParseEvent$1) continuationImpl;
            int i = defaultClientSSESession$tryParseEvent$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultClientSSESession$tryParseEvent$1.k = i - Integer.MIN_VALUE;
            } else {
                defaultClientSSESession$tryParseEvent$1 = new DefaultClientSSESession$tryParseEvent$1(defaultClientSSESession, continuationImpl);
            }
        } else {
            defaultClientSSESession$tryParseEvent$1 = new DefaultClientSSESession$tryParseEvent$1(defaultClientSSESession, continuationImpl);
        }
        Object objD = defaultClientSSESession$tryParseEvent$1.i;
        Object obj = CoroutineSingletons.f;
        int i2 = defaultClientSSESession$tryParseEvent$1.k;
        try {
            if (i2 == 0) {
                ResultKt.b(objD);
                defaultClientSSESession$tryParseEvent$1.k = 1;
                objD = defaultClientSSESession.d(byteReadChannel, defaultClientSSESession$tryParseEvent$1);
                if (objD == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(objD);
            }
            return (ServerSentEvent) objD;
        } catch (IOException e) {
            e = e;
            while (true) {
                if ((e != null ? e.getCause() : null) == null) {
                    break;
                }
                e = e.getCause();
            }
            if (e instanceof SocketTimeoutException) {
                throw e;
            }
            return null;
        }
    }

    @Override // io.ktor.client.plugins.sse.SSESession
    public final Flow c() {
        return this.q;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:41:0x0108  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:46:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Code duplicated, block: B:54:0x014a  */
    /* JADX WARN: Code duplicated, block: B:56:0x015c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00db -> B:30:0x00df). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x01f0 -> B:91:0x01f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(io.ktor.utils.io.ByteReadChannel r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.DefaultClientSSESession.d(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) throws IOException {
        DefaultClientSSESession$readLineWithSave$1 defaultClientSSESession$readLineWithSave$1;
        if (continuationImpl instanceof DefaultClientSSESession$readLineWithSave$1) {
            defaultClientSSESession$readLineWithSave$1 = (DefaultClientSSESession$readLineWithSave$1) continuationImpl;
            int i = defaultClientSSESession$readLineWithSave$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultClientSSESession$readLineWithSave$1.k = i - Integer.MIN_VALUE;
            } else {
                defaultClientSSESession$readLineWithSave$1 = new DefaultClientSSESession$readLineWithSave$1(this, continuationImpl);
            }
        } else {
            defaultClientSSESession$readLineWithSave$1 = new DefaultClientSSESession$readLineWithSave$1(this, continuationImpl);
        }
        Object objQ = defaultClientSSESession$readLineWithSave$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = defaultClientSSESession$readLineWithSave$1.k;
        if (i2 == 0) {
            ResultKt.b(objQ);
            LineEnding lineEnding = LineEnding.g;
            defaultClientSSESession$readLineWithSave$1.k = 1;
            objQ = ByteReadChannelOperationsKt.q(byteReadChannel, lineEnding, defaultClientSSESession$readLineWithSave$1);
            if (objQ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objQ);
        }
        String str = (String) objQ;
        if (str == null) {
            return null;
        }
        this.m.a(str);
        return str;
    }

    @Override // io.ktor.client.plugins.sse.SSESession
    public final byte[] f1() {
        return this.m.c();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getG() {
        return this.g;
    }
}
