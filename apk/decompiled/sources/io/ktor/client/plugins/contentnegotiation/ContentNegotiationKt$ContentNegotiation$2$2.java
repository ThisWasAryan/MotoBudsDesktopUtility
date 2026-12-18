package io.ktor.client.plugins.contentnegotiation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.TransformResponseBodyContext;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.Url;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/api/TransformResponseBodyContext;", JsonConstants.KEY_RESPONSE, "Lio/ktor/client/statement/HttpResponse;", "body", "Lio/ktor/utils/io/ByteReadChannel;", "info", "Lio/ktor/util/reflect/TypeInfo;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt$ContentNegotiation$2$2", f = "ContentNegotiation.kt", l = {299}, m = "invokeSuspend", v = 1)
public final class ContentNegotiationKt$ContentNegotiation$2$2 extends SuspendLambda implements Function5<TransformResponseBodyContext, HttpResponse, ByteReadChannel, TypeInfo, Continuation<? super Object>, Object> {
    public int j;
    public /* synthetic */ HttpResponse k;
    public /* synthetic */ ByteReadChannel l;
    public /* synthetic */ TypeInfo m;
    public final /* synthetic */ Set n;
    public final /* synthetic */ List o;
    public final /* synthetic */ ClientPluginBuilder p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentNegotiationKt$ContentNegotiation$2$2(ClientPluginBuilder clientPluginBuilder, List list, Set set, Continuation continuation) {
        super(5, continuation);
        this.n = set;
        this.o = list;
        this.p = clientPluginBuilder;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object d(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        List list = this.o;
        ContentNegotiationKt$ContentNegotiation$2$2 contentNegotiationKt$ContentNegotiation$2$2 = new ContentNegotiationKt$ContentNegotiation$2$2(this.p, list, this.n, (Continuation) serializable);
        contentNegotiationKt$ContentNegotiation$2$2.k = (HttpResponse) obj2;
        contentNegotiationKt$ContentNegotiation$2$2.l = (ByteReadChannel) obj3;
        contentNegotiationKt$ContentNegotiation$2$2.m = (TypeInfo) obj4;
        return contentNegotiationKt$ContentNegotiation$2$2.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpResponse httpResponse = this.k;
        ByteReadChannel byteReadChannel = this.l;
        TypeInfo typeInfo = this.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        ContentType contentTypeC = HttpMessagePropertiesKt.c(httpResponse);
        if (contentTypeC == null) {
            return null;
        }
        Charset charsetA = ContentTypesKt.a(contentTypeC);
        if (charsetA == null) {
            charsetA = Charsets.a;
        }
        Charset charset = charsetA;
        Url g = httpResponse.getF().d().getG();
        this.k = null;
        this.l = null;
        this.m = null;
        this.j = 1;
        Object objB = ContentNegotiationKt.b(this.n, this.o, g, typeInfo, byteReadChannel, contentTypeC, charset, this);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }
}
