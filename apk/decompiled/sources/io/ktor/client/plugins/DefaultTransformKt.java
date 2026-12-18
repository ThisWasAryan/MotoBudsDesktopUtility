package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.util.pipeline.PipelinePhase;
import kotlin.Metadata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DefaultTransformKt {
    public static final Logger a = LoggerFactory.b("io.ktor.client.plugins.defaultTransformers");

    public static final void a(HttpClient httpClient) {
        httpClient.getClass();
        httpClient.i.g(HttpRequestPipeline.j, new DefaultTransformKt$defaultTransformers$1(3, null));
        HttpResponsePipeline httpResponsePipeline = httpClient.j;
        DefaultTransformKt$defaultTransformers$2 defaultTransformKt$defaultTransformers$2 = new DefaultTransformKt$defaultTransformers$2(httpClient, null);
        PipelinePhase pipelinePhase = HttpResponsePipeline.h;
        httpResponsePipeline.g(pipelinePhase, defaultTransformKt$defaultTransformers$2);
        httpResponsePipeline.g(pipelinePhase, new DefaultTransformersJvmKt$platformResponseDefaultTransformers$1(3, null));
    }
}
