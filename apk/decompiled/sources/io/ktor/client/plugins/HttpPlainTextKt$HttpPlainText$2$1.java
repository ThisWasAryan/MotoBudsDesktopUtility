package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.l;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import java.nio.charset.Charset;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lio/ktor/http/content/OutgoingContent;", JsonConstants.KEY_REQUEST, "Lio/ktor/client/request/HttpRequestBuilder;", "content", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.HttpPlainTextKt$HttpPlainText$2$1", f = "HttpPlainText.kt", l = {}, m = "invokeSuspend", v = 1)
public final class HttpPlainTextKt$HttpPlainText$2$1 extends SuspendLambda implements Function3<HttpRequestBuilder, Object, Continuation<? super OutgoingContent>, Object> {
    public /* synthetic */ HttpRequestBuilder j;
    public /* synthetic */ Object k;
    public final /* synthetic */ String l;
    public final /* synthetic */ Charset m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpPlainTextKt$HttpPlainText$2$1(String str, Charset charset, Continuation continuation) {
        super(3, continuation);
        this.l = str;
        this.m = charset;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        HttpPlainTextKt$HttpPlainText$2$1 httpPlainTextKt$HttpPlainText$2$1 = new HttpPlainTextKt$HttpPlainText$2$1(this.l, this.m, (Continuation) obj3);
        httpPlainTextKt$HttpPlainText$2$1.j = (HttpRequestBuilder) obj;
        httpPlainTextKt$HttpPlainText$2$1.k = obj2;
        return httpPlainTextKt$HttpPlainText$2$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Charset charsetA;
        HttpRequestBuilder httpRequestBuilder = this.j;
        Object obj2 = this.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        Logger logger = HttpPlainTextKt.a;
        String str = this.l;
        if (str != null && httpRequestBuilder.c.h("Accept-Charset") == null) {
            Logger logger2 = HttpPlainTextKt.a;
            StringBuilder sbS = l.s("Adding Accept-Charset=", str, " to ");
            sbS.append(httpRequestBuilder.a);
            logger2.j(sbS.toString());
            httpRequestBuilder.c.i("Accept-Charset", str);
        }
        if (!(obj2 instanceof String)) {
            return null;
        }
        ContentType contentTypeD = HttpMessagePropertiesKt.d(httpRequestBuilder);
        if (contentTypeD != null && !Intrinsics.a(contentTypeD.c, ContentType.Text.a.c)) {
            return null;
        }
        String str2 = (String) obj2;
        ContentType contentType = contentTypeD == null ? ContentType.Text.a : contentTypeD;
        if (contentTypeD == null || (charsetA = ContentTypesKt.a(contentTypeD)) == null) {
            charsetA = this.m;
        }
        HttpPlainTextKt.a.j("Sending request body to " + httpRequestBuilder.a + " as text/plain with charset " + charsetA);
        Set set = ContentTypesKt.a;
        contentType.getClass();
        charsetA.getClass();
        String strName = charsetA.name();
        strName.getClass();
        return new TextContent(str2, contentType.c(strName));
    }
}
