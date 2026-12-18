package com.lenovo.quantum.sdk.apibridge.status;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponse;", "Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponseImpl;", "Failure", "LocalModelStatus", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class UseCaseResponse extends UseCaseResponseImpl {

    @NotNull
    public static final UseCaseResponse INSTANCE = new UseCaseResponse();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponse$Failure;", "Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponseImpl$Failure;", "Safety", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Failure extends UseCaseResponseImpl.Failure {

        @NotNull
        public static final Failure INSTANCE = new Failure();

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponse$Failure$Safety;", "Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponseImpl$Failure$Safety;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
        public static final class Safety extends UseCaseResponseImpl.Failure.Safety {

            @NotNull
            public static final Safety INSTANCE = new Safety();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponse$LocalModelStatus;", "Lcom/lenovo/quantum/sdk/apibridge/status/UseCaseResponseImpl$LocalModelAvailability;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class LocalModelStatus extends UseCaseResponseImpl.LocalModelAvailability {

        @NotNull
        public static final LocalModelStatus INSTANCE = new LocalModelStatus();
    }
}
