package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.Attributes;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.io.ByteReadChannelKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponse;", JsonConstants.KEY_RESPONSE}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.DoubleReceivePluginKt$SaveBody$1$1", f = "SaveBody.kt", l = {DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER, 52}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
public final class DoubleReceivePluginKt$SaveBody$1$1 extends SuspendLambda implements Function3<PipelineContext<HttpResponse, Unit>, HttpResponse, Continuation<? super Unit>, Object> {
    public Attributes j;
    public int k;
    public /* synthetic */ PipelineContext l;
    public /* synthetic */ HttpResponse m;

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        DoubleReceivePluginKt$SaveBody$1$1 doubleReceivePluginKt$SaveBody$1$1 = new DoubleReceivePluginKt$SaveBody$1$1(3, (Continuation) obj3);
        doubleReceivePluginKt$SaveBody$1$1.l = (PipelineContext) obj;
        doubleReceivePluginKt$SaveBody$1$1.m = (HttpResponse) obj2;
        return doubleReceivePluginKt$SaveBody$1$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Attributes attributes;
        Object failure;
        PipelineContext pipelineContext = this.l;
        HttpResponse httpResponse = this.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        Object failure2 = Unit.a;
        try {
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    HttpClientCall f = httpResponse.getF();
                    Attributes attributes2 = f.getAttributes();
                    if (!attributes2.c(DoubleReceivePluginKt.a)) {
                        Logger loggerA = DoubleReceivePluginKt.a();
                        if (LoggerJvmKt.a(loggerA)) {
                            loggerA.j("Saving body for " + f.d().getG());
                        }
                        this.l = pipelineContext;
                        this.m = httpResponse;
                        this.j = attributes2;
                        this.k = 1;
                        obj = SavedCallKt.a(f, this);
                        if (obj != coroutineSingletons) {
                            attributes = attributes2;
                        }
                    }
                    Logger loggerA2 = DoubleReceivePluginKt.a();
                    if (LoggerJvmKt.a(loggerA2)) {
                        loggerA2.j("Skipping body saving for " + f.d().getG());
                        return failure2;
                    }
                }
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.b(obj);
                        return failure2;
                    }
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                attributes = this.j;
                ResultKt.b(obj);
                ByteReadChannelKt.a(httpResponse.getL());
                failure = failure2;
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
            HttpResponse httpResponseE = ((HttpClientCall) obj).e();
            Throwable thA = Result.a(failure);
            if (thA != null) {
                DoubleReceivePluginKt.a().g("Failed to cancel response body", thA);
            }
            attributes.g(DoubleReceivePluginKt.b, failure2);
            this.l = null;
            this.m = null;
            this.j = null;
            this.k = 2;
            return pipelineContext.f(httpResponseE, this) == coroutineSingletons ? coroutineSingletons : failure2;
        } catch (Throwable th2) {
            try {
                ByteReadChannelKt.a(httpResponse.getL());
            } catch (Throwable th3) {
                failure2 = new Result.Failure(th3);
            }
            Throwable thA2 = Result.a(failure2);
            if (thA2 == null) {
                throw th2;
            }
            DoubleReceivePluginKt.a().g("Failed to cancel response body", thA2);
            throw th2;
        }
    }
}
