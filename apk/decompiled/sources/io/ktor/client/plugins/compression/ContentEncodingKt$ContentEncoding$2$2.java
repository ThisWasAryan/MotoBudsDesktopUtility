package io.ktor.client.plugins.compression;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.URLBuilder;
import io.ktor.http.content.CompressedContentKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import io.ktor.util.CaseInsensitiveMap;
import io.ktor.util.ContentEncoder;
import io.ktor.util.logging.LoggerJvmKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lio/ktor/http/content/OutgoingContent;", JsonConstants.KEY_REQUEST, "Lio/ktor/client/request/HttpRequestBuilder;", "content"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.compression.ContentEncodingKt$ContentEncoding$2$2", f = "ContentEncoding.kt", l = {}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
public final class ContentEncodingKt$ContentEncoding$2$2 extends SuspendLambda implements Function3<HttpRequestBuilder, OutgoingContent, Continuation<? super OutgoingContent>, Object> {
    public /* synthetic */ HttpRequestBuilder j;
    public /* synthetic */ OutgoingContent k;
    public final /* synthetic */ ContentEncodingConfig.Mode l;
    public final /* synthetic */ ClientPluginBuilder m;
    public final /* synthetic */ CaseInsensitiveMap n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentEncodingKt$ContentEncoding$2$2(ContentEncodingConfig.Mode mode, ClientPluginBuilder clientPluginBuilder, CaseInsensitiveMap caseInsensitiveMap, Continuation continuation) {
        super(3, continuation);
        this.l = mode;
        this.m = clientPluginBuilder;
        this.n = caseInsensitiveMap;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        ClientPluginBuilder clientPluginBuilder = this.m;
        CaseInsensitiveMap caseInsensitiveMap = this.n;
        ContentEncodingKt$ContentEncoding$2$2 contentEncodingKt$ContentEncoding$2$2 = new ContentEncodingKt$ContentEncoding$2$2(this.l, clientPluginBuilder, caseInsensitiveMap, (Continuation) obj3);
        contentEncodingKt$ContentEncoding$2$2.j = (HttpRequestBuilder) obj;
        contentEncodingKt$ContentEncoding$2$2.k = (OutgoingContent) obj2;
        return contentEncodingKt$ContentEncoding$2$2.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpRequestBuilder httpRequestBuilder = this.j;
        OutgoingContent outgoingContent = this.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        if (this.l.f) {
            Attributes attributes = httpRequestBuilder.f;
            URLBuilder uRLBuilder = httpRequestBuilder.a;
            List<String> list = (List) attributes.e(ContentEncodingKt.c);
            if (list == null) {
                Logger logger = ContentEncodingKt.a;
                if (LoggerJvmKt.a(logger)) {
                    logger.j("Skipping request compression for " + uRLBuilder + " because no compressions set");
                    return null;
                }
            } else {
                Logger logger2 = ContentEncodingKt.a;
                if (LoggerJvmKt.a(logger2)) {
                    logger2.j("Compressing request body for " + uRLBuilder + " using " + list);
                }
                ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
                for (String str : list) {
                    ContentEncoder contentEncoder = (ContentEncoder) this.n.get(str);
                    if (contentEncoder == null) {
                        throw new UnsupportedContentEncodingException(str);
                    }
                    arrayList.add(contentEncoder);
                }
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        OutgoingContent outgoingContentA = CompressedContentKt.a(outgoingContent, (ContentEncoder) obj2, httpRequestBuilder.e);
                        if (outgoingContentA != null) {
                            outgoingContent = outgoingContentA;
                        }
                    }
                    return outgoingContent;
                }
            }
        }
        return null;
    }
}
