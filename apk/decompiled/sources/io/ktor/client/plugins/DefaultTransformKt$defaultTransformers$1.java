package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.jvm.javaio.ReadingKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "body"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1", f = "DefaultTransform.kt", l = {64}, m = "invokeSuspend", v = 1)
final class DefaultTransformKt$defaultTransformers$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ PipelineContext k;
    public /* synthetic */ Object l;

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        DefaultTransformKt$defaultTransformers$1 defaultTransformKt$defaultTransformers$1 = new DefaultTransformKt$defaultTransformers$1(3, (Continuation) obj3);
        defaultTransformKt$defaultTransformers$1.k = (PipelineContext) obj;
        defaultTransformKt$defaultTransformers$1.l = obj2;
        return defaultTransformKt$defaultTransformers$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OutgoingContent textContent;
        final PipelineContext pipelineContext = this.k;
        final Object obj2 = this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            Object obj3 = pipelineContext.f;
            if (((HttpRequestBuilder) obj3).c.h("Accept") == null) {
                ((HttpRequestBuilder) obj3).c.d("Accept", "*/*");
            }
            final ContentType contentTypeD = HttpMessagePropertiesKt.d((HttpMessageBuilder) obj3);
            if (obj2 instanceof String) {
                String str = (String) obj2;
                if (contentTypeD == null) {
                    contentTypeD = ContentType.Text.a;
                }
                textContent = new TextContent(str, contentTypeD);
            } else if (obj2 instanceof byte[]) {
                textContent = new OutgoingContent.ByteArrayContent(contentTypeD, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$1
                    public final ContentType a;
                    public final long b;
                    public final /* synthetic */ Object c;

                    {
                        this.c = obj2;
                        if (contentTypeD == null) {
                            ContentType contentType = ContentType.Application.a;
                            contentType = ContentType.Application.b;
                        }
                        this.a = contentType;
                        this.b = ((byte[]) obj2).length;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: a */
                    public final Long getA() {
                        return Long.valueOf(this.b);
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final ContentType getB() {
                        return this.a;
                    }

                    @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
                    /* JADX INFO: renamed from: e */
                    public final byte[] getC() {
                        return (byte[]) this.c;
                    }
                };
            } else if (obj2 instanceof ByteReadChannel) {
                textContent = new OutgoingContent.ReadChannelContent(pipelineContext, contentTypeD, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$2
                    public final Long a;
                    public final ContentType b;
                    public final /* synthetic */ Object c;

                    {
                        this.c = obj2;
                        String strH = ((HttpRequestBuilder) pipelineContext.f).c.h("Content-Length");
                        this.a = strH != null ? Long.valueOf(Long.parseLong(strH)) : null;
                        if (contentTypeD == null) {
                            ContentType contentType = ContentType.Application.a;
                            contentType = ContentType.Application.b;
                        }
                        this.b = contentType;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public final Long getA() {
                        return this.a;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final ContentType getB() {
                        return this.b;
                    }

                    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                    /* JADX INFO: renamed from: e */
                    public final ByteReadChannel getA() {
                        return (ByteReadChannel) this.c;
                    }
                };
            } else if (obj2 instanceof OutgoingContent) {
                textContent = (OutgoingContent) obj2;
            } else {
                final HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) obj3;
                httpRequestBuilder.getClass();
                obj2.getClass();
                textContent = obj2 instanceof InputStream ? new OutgoingContent.ReadChannelContent(httpRequestBuilder, contentTypeD, obj2) { // from class: io.ktor.client.plugins.DefaultTransformersJvmKt$platformRequestDefaultTransform$1
                    public final Long a;
                    public final ContentType b;
                    public final /* synthetic */ Object c;

                    {
                        this.c = obj2;
                        String strH = httpRequestBuilder.c.h("Content-Length");
                        this.a = strH != null ? Long.valueOf(Long.parseLong(strH)) : null;
                        if (contentTypeD == null) {
                            ContentType contentType = ContentType.Application.a;
                            contentType = ContentType.Application.b;
                        }
                        this.b = contentType;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public final Long getA() {
                        return this.a;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final ContentType getB() {
                        return this.b;
                    }

                    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                    /* JADX INFO: renamed from: e */
                    public final ByteReadChannel getA() {
                        return ReadingKt.a((InputStream) this.c);
                    }
                } : null;
            }
            if ((textContent != null ? textContent.getB() : null) != null) {
                HttpRequestBuilder httpRequestBuilder2 = (HttpRequestBuilder) obj3;
                HeadersBuilder headersBuilder = httpRequestBuilder2.c;
                headersBuilder.getClass();
                headersBuilder.a.remove("Content-Type");
                DefaultTransformKt.a.j("Transformed with default transformers request body for " + httpRequestBuilder2.a + " from " + Reflection.a(obj2.getClass()));
                this.k = null;
                this.l = null;
                this.j = 1;
                if (pipelineContext.f(textContent, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        return Unit.a;
    }
}
