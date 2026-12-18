package io.ktor.client.plugins.contentnegotiation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.plugins.sse.ClientSSESession;
import io.ktor.client.plugins.sse.ClientSSESessionWithDeserialization;
import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.serialization.ContentConverterKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KClass;
import kotlin.reflect.KTypeProjection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-content-negotiation"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ContentNegotiationKt {
    public static final Logger a = LoggerFactory.b("io.ktor.client.plugins.contentnegotiation.ContentNegotiation");
    public static final Set b = ArraysKt.Z(new KClass[]{Reflection.a(byte[].class), Reflection.a(String.class), Reflection.a(HttpStatusCode.class), Reflection.a(ByteReadChannel.class), Reflection.a(OutgoingContent.class), Reflection.a(ClientSSESession.class), Reflection.a(ClientSSESessionWithDeserialization.class)});
    public static final AttributeKey c;
    public static final ClientPlugin d;

    static {
        TypeReference typeReferenceC;
        ClassReference classReferenceA = Reflection.a(List.class);
        try {
            KTypeProjection kTypeProjection = KTypeProjection.c;
            typeReferenceC = Reflection.c(List.class, KTypeProjection.Companion.a(Reflection.b(ContentType.class)));
        } catch (Throwable unused) {
            typeReferenceC = null;
        }
        c = new AttributeKey("ExcludedContentTypesAttr", new TypeInfo(classReferenceA, typeReferenceC));
        d = CreatePluginUtilsKt.a("ContentNegotiation", ContentNegotiationKt$ContentNegotiation$1.n, new a());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x024d  */
    /* JADX WARN: Code duplicated, block: B:104:0x026c  */
    /* JADX WARN: Code duplicated, block: B:105:0x026f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:89:0x0203  */
    /* JADX WARN: Code duplicated, block: B:91:0x0211  */
    /* JADX WARN: Code duplicated, block: B:94:0x022a  */
    /* JADX WARN: Code duplicated, block: B:95:0x022c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0243 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x0244  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x0244 -> B:100:0x0249). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(java.util.List r17, java.util.Set r18, io.ktor.client.plugins.api.ClientPluginBuilder r19, io.ktor.client.request.HttpRequestBuilder r20, java.lang.Object r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 733
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt.a(java.util.List, java.util.Set, io.ktor.client.plugins.api.ClientPluginBuilder, io.ktor.client.request.HttpRequestBuilder, java.lang.Object, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(Set set, List list, Url url, TypeInfo typeInfo, Object obj, ContentType contentType, Charset charset, ContinuationImpl continuationImpl) {
        ContentNegotiationKt$ContentNegotiation$2$convertResponse$1 contentNegotiationKt$ContentNegotiation$2$convertResponse$1;
        if (continuationImpl instanceof ContentNegotiationKt$ContentNegotiation$2$convertResponse$1) {
            contentNegotiationKt$ContentNegotiation$2$convertResponse$1 = (ContentNegotiationKt$ContentNegotiation$2$convertResponse$1) continuationImpl;
            int i = contentNegotiationKt$ContentNegotiation$2$convertResponse$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                contentNegotiationKt$ContentNegotiation$2$convertResponse$1.k = i - Integer.MIN_VALUE;
            } else {
                contentNegotiationKt$ContentNegotiation$2$convertResponse$1 = new ContentNegotiationKt$ContentNegotiation$2$convertResponse$1(continuationImpl);
            }
        } else {
            contentNegotiationKt$ContentNegotiation$2$convertResponse$1 = new ContentNegotiationKt$ContentNegotiation$2$convertResponse$1(continuationImpl);
        }
        Object objA = contentNegotiationKt$ContentNegotiation$2$convertResponse$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = contentNegotiationKt$ContentNegotiation$2$convertResponse$1.k;
        Logger logger = a;
        if (i2 == 0) {
            ResultKt.b(objA);
            if (!(obj instanceof ByteReadChannel)) {
                logger.j("Response body is already transformed. Skipping ContentNegotiation for " + url + '.');
                return null;
            }
            if (set.contains(typeInfo.a)) {
                logger.j("Response body type " + typeInfo.a + " is in ignored types. Skipping ContentNegotiation for " + url + '.');
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((ContentNegotiationConfig.ConverterRegistration) obj2).c.a(contentType)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList.get(i3);
                i3++;
                arrayList2.add(((ContentNegotiationConfig.ConverterRegistration) obj3).a);
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 == null) {
                logger.j("None of the registered converters match response with Content-Type=" + contentType + ". Skipping ContentNegotiation for " + url + '.');
                return null;
            }
            contentNegotiationKt$ContentNegotiation$2$convertResponse$1.i = url;
            contentNegotiationKt$ContentNegotiation$2$convertResponse$1.k = 1;
            objA = ContentConverterKt.a(arrayList2, (ByteReadChannel) obj, typeInfo, charset, contentNegotiationKt$ContentNegotiation$2$convertResponse$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            url = contentNegotiationKt$ContentNegotiation$2$convertResponse$1.i;
            ResultKt.b(objA);
        }
        if (!(objA instanceof ByteReadChannel)) {
            logger.j("Response body was converted to " + Reflection.a(objA.getClass()) + " for " + url + '.');
        }
        return objA;
    }
}
