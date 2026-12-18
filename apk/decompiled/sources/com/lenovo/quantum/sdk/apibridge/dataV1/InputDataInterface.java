package com.lenovo.quantum.sdk.apibridge.dataV1;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputDataInterface;", "", "command", "", "getCommand", "()Ljava/lang/String;", "sessionId", "getSessionId", "jobId", "", "getJobId", "()J", "data", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainerInterface;", "getData", "()Lcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainerInterface;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public interface InputDataInterface {
    @NotNull
    String getCommand();

    @Nullable
    DataContainerInterface getData();

    long getJobId();

    @NotNull
    String getSessionId();
}
