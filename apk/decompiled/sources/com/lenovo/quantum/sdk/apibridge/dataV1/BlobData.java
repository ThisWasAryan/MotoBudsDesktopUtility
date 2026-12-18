package com.lenovo.quantum.sdk.apibridge.dataV1;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ByteArraySerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\tH\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/dataV1/BlobData;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/BlobDataInterface;", "mime", "", "data", "", "<init>", "(Ljava/lang/String;[B)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;[BLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMime", "()Ljava/lang/String;", "getData", "()[B", "equals", "", "other", "", "hashCode", "component1", "component2", "copy", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class BlobData implements BlobDataInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final byte[] data;

    @NotNull
    private final String mime;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/lenovo/quantum/sdk/apibridge/dataV1/BlobData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/BlobData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final KSerializer<BlobData> serializer() {
            return BlobData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ BlobData(int i, String str, byte[] bArr, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.a(i, 3, BlobData$$serializer.INSTANCE.getB());
            throw null;
        }
        this.mime = str;
        this.data = bArr;
    }

    public static /* synthetic */ BlobData copy$default(BlobData blobData, String str, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = blobData.mime;
        }
        if ((i & 2) != 0) {
            bArr = blobData.data;
        }
        return blobData.copy(str, bArr);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(BlobData self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.t(serialDesc, 0, self.getMime());
        output.y(serialDesc, 1, ByteArraySerializer.c, self.getData());
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    @NotNull
    public final BlobData copy(@NotNull String mime, @NotNull byte[] data) {
        mime.getClass();
        data.getClass();
        return new BlobData(mime, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        other.getClass();
        BlobData blobData = (BlobData) other;
        if (Intrinsics.a(getMime(), blobData.getMime())) {
            return Arrays.equals(getData(), blobData.getData());
        }
        return false;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.BlobDataInterface
    @NotNull
    public byte[] getData() {
        return this.data;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.BlobDataInterface
    @NotNull
    public String getMime() {
        return this.mime;
    }

    public int hashCode() {
        return Arrays.hashCode(getData()) + (getMime().hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return e3.m("BlobData(mime=", this.mime, ", data=", Arrays.toString(this.data), ")");
    }

    public BlobData(@NotNull String str, @NotNull byte[] bArr) {
        str.getClass();
        bArr.getClass();
        this.mime = str;
        this.data = bArr;
    }
}
