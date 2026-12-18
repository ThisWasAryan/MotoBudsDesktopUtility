package com.lenovo.quantum.sdk.apibridge.dataV1;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\fHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006,"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputDataInterface;", "command", "", "sessionId", "jobId", "", "data", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainer;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainer;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JLcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCommand", "()Ljava/lang/String;", "getSessionId", "getJobId", "()J", "getData", "()Lcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainer;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class InputData implements InputDataInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String command;

    @Nullable
    private final DataContainer data;
    private final long jobId;

    @NotNull
    private final String sessionId;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final KSerializer<InputData> serializer() {
            return InputData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InputData(int i, String str, String str2, long j, DataContainer dataContainer, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.a(i, 1, InputData$$serializer.INSTANCE.getB());
            throw null;
        }
        this.command = str;
        if ((i & 2) == 0) {
            this.sessionId = "";
        } else {
            this.sessionId = str2;
        }
        if ((i & 4) == 0) {
            this.jobId = -1L;
        } else {
            this.jobId = j;
        }
        if ((i & 8) == 0) {
            this.data = null;
        } else {
            this.data = dataContainer;
        }
    }

    public static /* synthetic */ InputData copy$default(InputData inputData, String str, String str2, long j, DataContainer dataContainer, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inputData.command;
        }
        if ((i & 2) != 0) {
            str2 = inputData.sessionId;
        }
        if ((i & 4) != 0) {
            j = inputData.jobId;
        }
        if ((i & 8) != 0) {
            dataContainer = inputData.data;
        }
        DataContainer dataContainer2 = dataContainer;
        return inputData.copy(str, str2, j, dataContainer2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(InputData self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.t(serialDesc, 0, self.getCommand());
        if (output.E(serialDesc) || !Intrinsics.a(self.getSessionId(), "")) {
            output.t(serialDesc, 1, self.getSessionId());
        }
        if (output.E(serialDesc) || self.getJobId() != -1) {
            output.D(serialDesc, 2, self.getJobId());
        }
        if (!output.E(serialDesc) && self.getData() == null) {
            return;
        }
        output.l(serialDesc, 3, DataContainer$$serializer.INSTANCE, self.getData());
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getJobId() {
        return this.jobId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DataContainer getData() {
        return this.data;
    }

    @NotNull
    public final InputData copy(@NotNull String command, @NotNull String sessionId, long jobId, @Nullable DataContainer data) {
        command.getClass();
        sessionId.getClass();
        return new InputData(command, sessionId, jobId, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputData)) {
            return false;
        }
        InputData inputData = (InputData) other;
        return Intrinsics.a(this.command, inputData.command) && Intrinsics.a(this.sessionId, inputData.sessionId) && this.jobId == inputData.jobId && Intrinsics.a(this.data, inputData.data);
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.InputDataInterface
    @NotNull
    public String getCommand() {
        return this.command;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.InputDataInterface
    public long getJobId() {
        return this.jobId;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.InputDataInterface
    @NotNull
    public String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        int iB = l.b(l.e(this.sessionId, this.command.hashCode() * 31, 31), 31, this.jobId);
        DataContainer dataContainer = this.data;
        return iB + (dataContainer == null ? 0 : dataContainer.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.command;
        String str2 = this.sessionId;
        long j = this.jobId;
        DataContainer dataContainer = this.data;
        StringBuilder sbT = l.t("InputData(command=", str, ", sessionId=", str2, ", jobId=");
        sbT.append(j);
        sbT.append(", data=");
        sbT.append(dataContainer);
        sbT.append(")");
        return sbT.toString();
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.InputDataInterface
    @Nullable
    public DataContainer getData() {
        return this.data;
    }

    public InputData(@NotNull String str, @NotNull String str2, long j, @Nullable DataContainer dataContainer) {
        str.getClass();
        str2.getClass();
        this.command = str;
        this.sessionId = str2;
        this.jobId = j;
        this.data = dataContainer;
    }

    public /* synthetic */ InputData(String str, String str2, long j, DataContainer dataContainer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? -1L : j, (i & 8) != 0 ? null : dataContainer);
    }
}
