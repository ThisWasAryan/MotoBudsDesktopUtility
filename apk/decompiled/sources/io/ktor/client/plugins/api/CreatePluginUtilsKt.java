package io.ktor.client.plugins.api;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.t3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CreatePluginUtilsKt {
    public static final ClientPlugin a(String str, Function0 function0, Function1 function1) {
        function0.getClass();
        return new ClientPluginImpl(str, function0, function1);
    }

    public static final ClientPlugin b(String str, Function1 function1) {
        return new ClientPluginImpl(str, new t3(8), function1);
    }
}
