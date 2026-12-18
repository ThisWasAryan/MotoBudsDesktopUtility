package com.lenovo.quantum.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"getQuantumClient", "Lcom/lenovo/quantum/sdk/QuantumClient;", "sdk_release"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class QuantumClient_androidKt {
    @NotNull
    public static final QuantumClient getQuantumClient() {
        return new AndroidQuantumClient();
    }
}
