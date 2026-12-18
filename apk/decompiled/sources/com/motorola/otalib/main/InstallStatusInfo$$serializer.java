package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.j;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/main/InstallStatusInfo.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/main/InstallStatusInfo;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class InstallStatusInfo$$serializer implements GeneratedSerializer<InstallStatusInfo> {
    public static final InstallStatusInfo$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        InstallStatusInfo$$serializer installStatusInfo$$serializer = new InstallStatusInfo$$serializer();
        a = installStatusInfo$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.main.InstallStatusInfo", installStatusInfo$$serializer, 19);
        pluginGeneratedSerialDescriptor.l("sourceSha1", true);
        pluginGeneratedSerialDescriptor.l("targetSha1", true);
        pluginGeneratedSerialDescriptor.l("sourceVersion", true);
        pluginGeneratedSerialDescriptor.l("targetVersion", true);
        pluginGeneratedSerialDescriptor.l("displayBuildId", true);
        pluginGeneratedSerialDescriptor.l("accSerialNumber", true);
        pluginGeneratedSerialDescriptor.l("state", true);
        pluginGeneratedSerialDescriptor.l("progress", true);
        pluginGeneratedSerialDescriptor.l("statusCode", true);
        pluginGeneratedSerialDescriptor.l("statusMessage", true);
        pluginGeneratedSerialDescriptor.l("size", true);
        pluginGeneratedSerialDescriptor.l("critical", true);
        pluginGeneratedSerialDescriptor.l("wifiOnly", true);
        pluginGeneratedSerialDescriptor.l("forceDownloadTime", true);
        pluginGeneratedSerialDescriptor.l("forceInstallTime", true);
        pluginGeneratedSerialDescriptor.l("md5", true);
        pluginGeneratedSerialDescriptor.l("preDownloadNote", true);
        pluginGeneratedSerialDescriptor.l("reportingError", true);
        pluginGeneratedSerialDescriptor.l("keepPackage", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = InstallStatusInfo.$childSerializers;
        StringSerializer stringSerializer = StringSerializer.a;
        LongSerializer longSerializer = LongSerializer.a;
        BooleanSerializer booleanSerializer = BooleanSerializer.a;
        DoubleSerializer doubleSerializer = DoubleSerializer.a;
        return new KSerializer[]{BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), longSerializer, longSerializer, BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), lazyArr[6].getValue(), longSerializer, IntSerializer.a, BuiltinSerializersKt.a(stringSerializer), longSerializer, booleanSerializer, booleanSerializer, doubleSerializer, doubleSerializer, BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a((KSerializer) lazyArr[17].getValue()), booleanSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        int i;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr2 = InstallStatusInfo.$childSerializers;
        long jI = 0;
        long jI2 = 0;
        long jI3 = 0;
        long jI4 = 0;
        double dY = 0.0d;
        double dY2 = 0.0d;
        PublicUtilityMethods.STATUS_CODE status_code = null;
        String str = null;
        String str2 = null;
        boolean z = true;
        String str3 = null;
        String str4 = null;
        PublicUtilityMethods.OtaState otaState = null;
        String str5 = null;
        int i2 = 0;
        String str6 = null;
        String str7 = null;
        int iM = 0;
        boolean zQ = false;
        boolean zQ2 = false;
        boolean zQ3 = false;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    break;
                case 0:
                    lazyArr = lazyArr2;
                    z = z;
                    str6 = (String) compositeDecoderC.t(serialDescriptor, 0, StringSerializer.a, str6);
                    i2 |= 1;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 1:
                    lazyArr = lazyArr2;
                    z = z;
                    str7 = (String) compositeDecoderC.t(serialDescriptor, 1, StringSerializer.a, str7);
                    i2 |= 2;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 2:
                    jI = compositeDecoderC.i(serialDescriptor, 2);
                    i2 |= 4;
                    lazyArr2 = lazyArr2;
                    break;
                case 3:
                    jI2 = compositeDecoderC.i(serialDescriptor, 3);
                    i2 |= 8;
                    lazyArr2 = lazyArr2;
                    break;
                case 4:
                    lazyArr = lazyArr2;
                    z = z;
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 4, StringSerializer.a, str3);
                    i2 |= 16;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 5:
                    lazyArr = lazyArr2;
                    z = z;
                    str4 = (String) compositeDecoderC.t(serialDescriptor, 5, StringSerializer.a, str4);
                    i2 |= 32;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 6:
                    lazyArr = lazyArr2;
                    z = z;
                    otaState = (PublicUtilityMethods.OtaState) compositeDecoderC.n(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), otaState);
                    i2 |= 64;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 7:
                    jI3 = compositeDecoderC.i(serialDescriptor, 7);
                    i2 |= 128;
                    lazyArr2 = lazyArr2;
                    break;
                case 8:
                    iM = compositeDecoderC.m(serialDescriptor, 8);
                    i2 |= 256;
                    lazyArr2 = lazyArr2;
                    break;
                case 9:
                    lazyArr = lazyArr2;
                    z = z;
                    str5 = (String) compositeDecoderC.t(serialDescriptor, 9, StringSerializer.a, str5);
                    i2 |= 512;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 10:
                    jI4 = compositeDecoderC.i(serialDescriptor, 10);
                    i2 |= 1024;
                    lazyArr2 = lazyArr2;
                    break;
                case 11:
                    zQ = compositeDecoderC.q(serialDescriptor, 11);
                    i2 |= 2048;
                    lazyArr2 = lazyArr2;
                    break;
                case 12:
                    zQ2 = compositeDecoderC.q(serialDescriptor, 12);
                    i2 |= 4096;
                    lazyArr2 = lazyArr2;
                    break;
                case 13:
                    dY = compositeDecoderC.y(serialDescriptor, 13);
                    i2 |= 8192;
                    lazyArr2 = lazyArr2;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    dY2 = compositeDecoderC.y(serialDescriptor, 14);
                    i2 |= 16384;
                    lazyArr2 = lazyArr2;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    lazyArr = lazyArr2;
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 15, StringSerializer.a, str2);
                    i = LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    i2 |= i;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 16:
                    lazyArr = lazyArr2;
                    str = (String) compositeDecoderC.t(serialDescriptor, 16, StringSerializer.a, str);
                    i = 65536;
                    i2 |= i;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 17:
                    lazyArr = lazyArr2;
                    status_code = (PublicUtilityMethods.STATUS_CODE) compositeDecoderC.t(serialDescriptor, 17, (DeserializationStrategy) lazyArr[17].getValue(), status_code);
                    i = 131072;
                    i2 |= i;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    zQ3 = compositeDecoderC.q(serialDescriptor, 18);
                    i2 |= 262144;
                    lazyArr2 = lazyArr2;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new InstallStatusInfo(i2, str6, str7, jI, jI2, str3, str4, otaState, jI3, iM, str5, jI4, zQ, zQ2, dY, dY2, str2, str, status_code, zQ3, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        InstallStatusInfo installStatusInfo = (InstallStatusInfo) obj;
        installStatusInfo.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        InstallStatusInfo.E(installStatusInfo, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
