package io.ktor.client.plugins.api;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.t3;
import io.ktor.util.AttributeKey;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/client/plugins/api/ClientPluginInstance;", "", "PluginConfig", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ClientPluginInstance<PluginConfig> implements Closeable {
    public final AttributeKey f;
    public final Object g;
    public final Function1 h;
    public Function0 i;

    public ClientPluginInstance(AttributeKey attributeKey, Object obj, Function1 function1) {
        attributeKey.getClass();
        obj.getClass();
        this.f = attributeKey;
        this.g = obj;
        this.h = function1;
        this.i = new t3(8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.invoke();
    }
}
