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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/dataV1/OutputData;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/OutputDataInterface;", "jobId", "", "status", "", "data", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainer;", "<init>", "(JLjava/lang/String;Lcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainer;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Lcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getJobId", "()J", "getStatus", "()Ljava/lang/String;", "getData", "()Lcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainer;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class OutputData implements OutputDataInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final DataContainer data;
    private final long jobId;

    @NotNull
    private final String status;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/dataV1/OutputData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/OutputData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final KSerializer<OutputData> serializer() {
            return OutputData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ OutputData(int i, long j, String str, DataContainer dataContainer, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.a(i, 3, OutputData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.jobId = j;
        this.status = str;
        if ((i & 4) == 0) {
            this.data = null;
        } else {
            this.data = dataContainer;
        }
    }

    public static /* synthetic */ OutputData copy$default(OutputData outputData, long j, String str, DataContainer dataContainer, int i, Object obj) {
        if ((i & 1) != 0) {
            j = outputData.jobId;
        }
        if ((i & 2) != 0) {
            str = outputData.status;
        }
        if ((i & 4) != 0) {
            dataContainer = outputData.data;
        }
        return outputData.copy(j, str, dataContainer);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(OutputData self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.D(serialDesc, 0, self.getJobId());
        output.t(serialDesc, 1, self.getStatus());
        if (!output.E(serialDesc) && self.getData() == null) {
            return;
        }
        output.l(serialDesc, 2, DataContainer$$serializer.INSTANCE, self.getData());
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getJobId() {
        return this.jobId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DataContainer getData() {
        return this.data;
    }

    @NotNull
    public final OutputData copy(long jobId, @NotNull String status, @Nullable DataContainer data) {
        status.getClass();
        return new OutputData(jobId, status, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutputData)) {
            return false;
        }
        OutputData outputData = (OutputData) other;
        return this.jobId == outputData.jobId && Intrinsics.a(this.status, outputData.status) && Intrinsics.a(this.data, outputData.data);
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.OutputDataInterface
    public long getJobId() {
        return this.jobId;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.OutputDataInterface
    @NotNull
    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iE = l.e(this.status, Long.hashCode(this.jobId) * 31, 31);
        DataContainer dataContainer = this.data;
        return iE + (dataContainer == null ? 0 : dataContainer.hashCode());
    }

    @NotNull
    public String toString() {
        return "OutputData(jobId=" + this.jobId + ", status=" + this.status + ", data=" + this.data + ")";
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.OutputDataInterface
    @Nullable
    public DataContainer getData() {
        return this.data;
    }

    public OutputData(long j, @NotNull String str, @Nullable DataContainer dataContainer) {
        str.getClass();
        this.jobId = j;
        this.status = str;
        this.data = dataContainer;
    }

    public /* synthetic */ OutputData(long j, String str, DataContainer dataContainer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? null : dataContainer);
    }
}
