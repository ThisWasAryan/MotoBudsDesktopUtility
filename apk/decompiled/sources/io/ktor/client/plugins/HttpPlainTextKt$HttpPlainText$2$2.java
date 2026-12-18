package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.TransformResponseBodyContext;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.core.StringsKt;
import java.io.Serializable;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Reflection;
import kotlinx.io.Source;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/api/TransformResponseBodyContext;", JsonConstants.KEY_RESPONSE, "Lio/ktor/client/statement/HttpResponse;", "content", "Lio/ktor/utils/io/ByteReadChannel;", "requestedType", "Lio/ktor/util/reflect/TypeInfo;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.HttpPlainTextKt$HttpPlainText$2$2", f = "HttpPlainText.kt", l = {151}, m = "invokeSuspend", v = 1)
public final class HttpPlainTextKt$HttpPlainText$2$2 extends SuspendLambda implements Function5<TransformResponseBodyContext, HttpResponse, ByteReadChannel, TypeInfo, Continuation<? super Object>, Object> {
    public int j;
    public /* synthetic */ HttpResponse k;
    public /* synthetic */ ByteReadChannel l;
    public /* synthetic */ TypeInfo m;
    public final /* synthetic */ Charset n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpPlainTextKt$HttpPlainText$2$2(Charset charset, Continuation continuation) {
        super(5, continuation);
        this.n = charset;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object d(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        HttpPlainTextKt$HttpPlainText$2$2 httpPlainTextKt$HttpPlainText$2$2 = new HttpPlainTextKt$HttpPlainText$2$2(this.n, (Continuation) serializable);
        httpPlainTextKt$HttpPlainText$2$2.k = (HttpResponse) obj2;
        httpPlainTextKt$HttpPlainText$2$2.l = (ByteReadChannel) obj3;
        httpPlainTextKt$HttpPlainText$2$2.m = (TypeInfo) obj4;
        return httpPlainTextKt$HttpPlainText$2$2.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpResponse httpResponse = this.k;
        ByteReadChannel byteReadChannel = this.l;
        TypeInfo typeInfo = this.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            if (!typeInfo.a.equals(Reflection.a(String.class))) {
                return null;
            }
            this.k = httpResponse;
            this.l = null;
            this.m = null;
            this.j = 1;
            obj = ByteReadChannelOperationsKt.y(byteReadChannel, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        Source source = (Source) obj;
        HttpClientCall f = httpResponse.getF();
        Logger logger = HttpPlainTextKt.a;
        ContentType contentTypeC = HttpMessagePropertiesKt.c(f.e());
        Charset charsetA = contentTypeC != null ? ContentTypesKt.a(contentTypeC) : null;
        if (charsetA == null) {
            charsetA = this.n;
        }
        HttpPlainTextKt.a.j("Reading response body for " + f.d().getG() + " as String with charset " + charsetA);
        return StringsKt.a(source, charsetA, 2);
    }
}
