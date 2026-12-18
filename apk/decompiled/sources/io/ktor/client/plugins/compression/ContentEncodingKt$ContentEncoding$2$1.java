package io.ktor.client.plugins.compression;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.l;
import io.ktor.client.plugins.api.OnRequestContext;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.HeadersBuilder;
import io.ktor.util.logging.LoggerJvmKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/api/OnRequestContext;", JsonConstants.KEY_REQUEST, "Lio/ktor/client/request/HttpRequestBuilder;", "<unused var>", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.compression.ContentEncodingKt$ContentEncoding$2$1", f = "ContentEncoding.kt", l = {}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
public final class ContentEncodingKt$ContentEncoding$2$1 extends SuspendLambda implements Function4<OnRequestContext, HttpRequestBuilder, Object, Continuation<? super Unit>, Object> {
    public /* synthetic */ HttpRequestBuilder j;
    public final /* synthetic */ ContentEncodingConfig.Mode k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentEncodingKt$ContentEncoding$2$1(ContentEncodingConfig.Mode mode, String str, Continuation continuation) {
        super(4, continuation);
        this.k = mode;
        this.l = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpRequestBuilder httpRequestBuilder = this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        boolean z = this.k.g;
        Unit unit = Unit.a;
        if (z) {
            HeadersBuilder headersBuilder = httpRequestBuilder.c;
            headersBuilder.getClass();
            if (!headersBuilder.a.containsKey("Accept-Encoding")) {
                Logger logger = ContentEncodingKt.a;
                boolean zA = LoggerJvmKt.a(logger);
                String str = this.l;
                if (zA) {
                    StringBuilder sbS = l.s("Adding Accept-Encoding=", str, " for ");
                    sbS.append(httpRequestBuilder.a);
                    logger.j(sbS.toString());
                }
                httpRequestBuilder.c.i("Accept-Encoding", str);
                return unit;
            }
        }
        return unit;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4) {
        ContentEncodingKt$ContentEncoding$2$1 contentEncodingKt$ContentEncoding$2$1 = new ContentEncodingKt$ContentEncoding$2$1(this.k, this.l, (Continuation) obj4);
        contentEncodingKt$ContentEncoding$2$1.j = (HttpRequestBuilder) obj2;
        Unit unit = Unit.a;
        contentEncodingKt$ContentEncoding$2$1.invokeSuspend(unit);
        return unit;
    }
}
