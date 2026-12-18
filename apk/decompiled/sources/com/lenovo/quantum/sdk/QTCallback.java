package com.lenovo.quantum.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.apibridge.dataV1.OutputData;
import com.lenovo.quantum.sdk.connection.ConnectionStatus;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/lenovo/quantum/sdk/QTCallback;", "", "onConnectionStatus", "", "status", "Lcom/lenovo/quantum/sdk/connection/ConnectionStatus;", "onResult", "result", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/OutputData;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public interface QTCallback {
    void onConnectionStatus(@NotNull ConnectionStatus status);

    void onResult(@NotNull OutputData result);
}
