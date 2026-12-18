package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/logging/SendHook$Context;", JsonConstants.KEY_REQUEST, "Lio/ktor/client/request/HttpRequestBuilder;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$1", f = "Logging.kt", l = {539, 547, 549, 560, 566}, m = "invokeSuspend", v = 1)
public final class LoggingKt$Logging$2$1 extends SuspendLambda implements Function3<SendHook.Context, HttpRequestBuilder, Continuation<? super Unit>, Object> {
    public ArrayList j;
    public int k;
    public /* synthetic */ SendHook.Context l;
    public /* synthetic */ HttpRequestBuilder m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ LoggerJvmKt$DEFAULT$1 o;
    public final /* synthetic */ List p;
    public final /* synthetic */ List q;
    public final /* synthetic */ LogLevel r;
    public final /* synthetic */ ClientPluginBuilder s;
    public final /* synthetic */ LogBodyFilter t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggingKt$Logging$2$1(boolean z, LoggerJvmKt$DEFAULT$1 loggerJvmKt$DEFAULT$1, List list, List list2, LogLevel logLevel, ClientPluginBuilder clientPluginBuilder, LogBodyFilter logBodyFilter, Continuation continuation) {
        super(3, continuation);
        this.n = z;
        this.o = loggerJvmKt$DEFAULT$1;
        this.p = list;
        this.q = list2;
        this.r = logLevel;
        this.s = clientPluginBuilder;
        this.t = logBodyFilter;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        ClientPluginBuilder clientPluginBuilder = this.s;
        LogBodyFilter logBodyFilter = this.t;
        LoggingKt$Logging$2$1 loggingKt$Logging$2$1 = new LoggingKt$Logging$2$1(this.n, this.o, this.p, this.q, this.r, clientPluginBuilder, logBodyFilter, (Continuation) obj3);
        loggingKt$Logging$2$1.l = (SendHook.Context) obj;
        loggingKt$Logging$2$1.m = (HttpRequestBuilder) obj2;
        return loggingKt$Logging$2$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2 A[Catch: all -> 0x0040, TRY_ENTER, TryCatch #0 {all -> 0x0040, blocks: (B:18:0x003c, B:46:0x00c2, B:49:0x00d3), top: B:70:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:18:0x003c, B:46:0x00c2, B:49:0x00d3), top: B:70:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x010b A[Catch: all -> 0x002c, TRY_ENTER, TryCatch #2 {all -> 0x002c, blocks: (B:10:0x0028, B:61:0x010b, B:62:0x010d), top: B:70:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x011e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        Object objF;
        Object objG;
        ArrayList arrayList;
        OutgoingContent outgoingContent;
        LoggerJvmKt$DEFAULT$1 loggerJvmKt$DEFAULT$1 = this.o;
        org.slf4j.Logger logger = loggerJvmKt$DEFAULT$1.a;
        SendHook.Context context = this.l;
        HttpRequestBuilder httpRequestBuilder = this.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        LogLevel logLevel = this.r;
        Unit unit = Unit.a;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.b(obj);
                        AttributeKey attributeKey = LoggingKt.a;
                        List list = this.p;
                        if (!list.isEmpty()) {
                            if (!list.isEmpty()) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                    }
                                } while (!((Boolean) ((Function1) it.next()).i(httpRequestBuilder)).booleanValue());
                            }
                            httpRequestBuilder.f.g(LoggingKt.b, unit);
                            return unit;
                        }
                        if (this.n) {
                            ArrayList arrayList2 = new ArrayList();
                            this.l = context;
                            this.m = null;
                            this.j = arrayList2;
                            this.k = 1;
                            objG = LoggingKt.g(this.q, this.r, this.s, this.t, httpRequestBuilder, arrayList2, this);
                            if (objG != coroutineSingletons) {
                                arrayList = arrayList2;
                                outgoingContent = (OutgoingContent) objG;
                                if (arrayList.size() > 0) {
                                    logger.h(CollectionsKt.D(arrayList, "\n", null, null, null, 62));
                                }
                                if (outgoingContent != null) {
                                    this.l = null;
                                    this.m = null;
                                    this.j = null;
                                    this.k = 2;
                                    if (context.a.f(outgoingContent, this) == coroutineSingletons) {
                                    }
                                    return unit;
                                }
                                this.l = null;
                                this.m = null;
                                this.j = null;
                                this.k = 3;
                                if (context.a.e(this) == coroutineSingletons) {
                                    return unit;
                                }
                            }
                        } else {
                            List list2 = this.q;
                            this.l = context;
                            this.m = httpRequestBuilder;
                            this.k = 4;
                            objF = LoggingKt.f(loggerJvmKt$DEFAULT$1, logLevel, list2, httpRequestBuilder, this);
                            if (objF != coroutineSingletons) {
                                obj2 = (OutgoingContent) objF;
                                if (obj2 == null) {
                                    obj2 = httpRequestBuilder.d;
                                }
                                this.l = null;
                                this.m = httpRequestBuilder;
                                this.j = null;
                                this.k = 5;
                                if (context.a.f(obj2, this) == coroutineSingletons) {
                                    return unit;
                                }
                            }
                        }
                    } else if (i == 1) {
                        ArrayList arrayList3 = this.j;
                        ResultKt.b(obj);
                        arrayList = arrayList3;
                        objG = obj;
                        outgoingContent = (OutgoingContent) objG;
                        if (arrayList.size() > 0) {
                            logger.h(CollectionsKt.D(arrayList, "\n", null, null, null, 62));
                        }
                        if (outgoingContent != null) {
                            this.l = null;
                            this.m = null;
                            this.j = null;
                            this.k = 2;
                            if (context.a.f(outgoingContent, this) == coroutineSingletons) {
                            }
                            return unit;
                        }
                        this.l = null;
                        this.m = null;
                        this.j = null;
                        this.k = 3;
                        if (context.a.e(this) == coroutineSingletons) {
                            return unit;
                        }
                    } else {
                        if (i == 2 || i == 3) {
                            ResultKt.b(obj);
                            return unit;
                        }
                        if (i != 4) {
                            if (i != 5) {
                                j.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.b(obj);
                            return unit;
                        }
                        ResultKt.b(obj);
                        objF = obj;
                        obj2 = (OutgoingContent) objF;
                        if (obj2 == null) {
                            obj2 = httpRequestBuilder.d;
                        }
                        this.l = null;
                        this.m = httpRequestBuilder;
                        this.j = null;
                        this.k = 5;
                        if (context.a.f(obj2, this) == coroutineSingletons) {
                            return unit;
                        }
                    }
                } catch (Throwable th) {
                    logger.h("<-- HTTP FAILED: " + th);
                    throw th;
                }
            } catch (Throwable unused) {
                obj2 = null;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            AttributeKey attributeKey2 = LoggingKt.a;
            if (logLevel.f) {
                logger.h("REQUEST " + URLUtilsKt.b(httpRequestBuilder.a) + " failed with exception: " + th2);
            }
            throw th2;
        }
    }
}
