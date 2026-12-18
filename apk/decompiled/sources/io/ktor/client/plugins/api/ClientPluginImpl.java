package io.ktor.client.plugins.api;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ReflectionFactory;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeParameterReference;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/api/ClientPluginImpl;", "", "PluginConfigT", "Lio/ktor/client/plugins/api/ClientPlugin;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class ClientPluginImpl<PluginConfigT> implements ClientPlugin<PluginConfigT> {
    public final Function0 a;
    public final Function1 b;
    public final AttributeKey c;

    public ClientPluginImpl(String str, Function0 function0, Function1 function1) {
        TypeReference typeReferenceC;
        function0.getClass();
        this.a = function0;
        this.b = function1;
        ClassReference classReferenceA = Reflection.a(ClientPluginInstance.class);
        try {
            KTypeProjection kTypeProjection = KTypeProjection.c;
            ClassReference classReferenceA2 = Reflection.a(ClientPluginImpl.class);
            KVariance kVariance = KVariance.f;
            Reflection.a.getClass();
            TypeParameterReference typeParameterReference = new TypeParameterReference(classReferenceA2);
            TypeReference typeReferenceB = Reflection.b(Object.class);
            ReflectionFactory reflectionFactory = Reflection.a;
            List listSingletonList = Collections.singletonList(typeReferenceB);
            reflectionFactory.getClass();
            listSingletonList.getClass();
            if (typeParameterReference.j == null) {
                typeParameterReference.j = listSingletonList;
            } else {
                h9.y(typeParameterReference, "' have already been initialized.", "Upper bounds of type parameter '");
            }
            List list = Collections.EMPTY_LIST;
            list.getClass();
            typeReferenceC = Reflection.c(ClientPluginInstance.class, KTypeProjection.Companion.a(new TypeReference(typeParameterReference, list, 0)));
        } catch (Throwable unused) {
            typeReferenceC = null;
        }
        this.c = new AttributeKey(str, new TypeInfo(classReferenceA, typeReferenceC));
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public final void a(Object obj, HttpClient httpClient) {
        ClientPluginInstance clientPluginInstance = (ClientPluginInstance) obj;
        clientPluginInstance.getClass();
        httpClient.getClass();
        ClientPluginBuilder clientPluginBuilder = new ClientPluginBuilder(clientPluginInstance.f, httpClient, clientPluginInstance.g);
        clientPluginInstance.h.i(clientPluginBuilder);
        clientPluginInstance.i = clientPluginBuilder.d;
        ArrayList arrayList = clientPluginBuilder.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            HookHandler hookHandler = (HookHandler) obj2;
            hookHandler.getClass();
            hookHandler.a.a(httpClient, hookHandler.b);
        }
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public final Object b(Function1 function1) {
        Object objInvoke = this.a.invoke();
        function1.i(objInvoke);
        return new ClientPluginInstance(this.c, objInvoke, this.b);
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    /* JADX INFO: renamed from: getKey, reason: from getter */
    public final AttributeKey getC() {
        return this.c;
    }
}
