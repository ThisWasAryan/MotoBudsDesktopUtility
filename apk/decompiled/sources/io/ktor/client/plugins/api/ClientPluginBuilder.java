package io.ktor.client.plugins.api;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.t3;
import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.utils.io.KtorDsl;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@KtorDsl
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/api/ClientPluginBuilder;", "", "PluginConfig", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ClientPluginBuilder<PluginConfig> {
    public final HttpClient a;
    public final Object b;
    public final ArrayList c;
    public final t3 d;

    public ClientPluginBuilder(AttributeKey attributeKey, HttpClient httpClient, Object obj) {
        attributeKey.getClass();
        httpClient.getClass();
        obj.getClass();
        this.a = httpClient;
        this.b = obj;
        this.c = new ArrayList();
        this.d = new t3(8);
    }

    public final void a(ClientHook clientHook, SuspendLambda suspendLambda) {
        clientHook.getClass();
        this.c.add(new HookHandler(clientHook, suspendLambda));
    }
}
