package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.common.utils.UpgradeUtils;
import com.motorola.otalib.main.checkUpdate.CheckRequestObj;
import com.motorola.otalib.main.checkUpdate.UpdateSessionInfo;
import com.motorola.otalib.platform.IFileSystem;
import com.motorola.otalib.platform.IKeyValueStorage;
import defpackage.g8;
import defpackage.u4;
import defpackage.v5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 62\u00020\u0001:\u000267B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003BA\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000fBÅ\u0001\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0013\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001c\u001a\u00020\u0013\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010\"\u001a\u00020 \u0012\b\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u0012\u0006\u0010'\u001a\u00020\u001d\u0012\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b\u0002\u0010*R\u001a\u0010,\u001a\u00020+8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b,\u0010-\u0012\u0004\b.\u0010\u0003R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010/R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010/R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00100R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00100R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010/R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010/R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00101R\u0016\u0010\u001a\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00100R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00102R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010/R\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00100R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00103R\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00103R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00104R\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00104R\u0018\u0010#\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010/R\u0018\u0010$\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010/R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00105R\u0016\u0010'\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00103¨\u00068"}, d2 = {"Lcom/motorola/otalib/main/InstallStatusInfo;", "", "<init>", "()V", "context", "", "primaryKey", "Lcom/motorola/otalib/platform/IKeyValueStorage;", "settings", "Lcom/motorola/otalib/common/Environment/ApplicationEnv$Database$Descriptor;", "d", "", "statusCode", "Lcom/motorola/otalib/platform/IFileSystem;", "fileSystem", "(Ljava/lang/Object;Ljava/lang/String;Lcom/motorola/otalib/platform/IKeyValueStorage;Lcom/motorola/otalib/common/Environment/ApplicationEnv$Database$Descriptor;ILcom/motorola/otalib/platform/IFileSystem;)V", "seen0", "sourceSha1", "targetSha1", "", "sourceVersion", "targetVersion", "displayBuildId", "accSerialNumber", "Lcom/motorola/otalib/main/PublicUtilityMethods$OtaState;", "state", "progress", "statusMessage", "size", "", "critical", "wifiOnly", "", "forceDownloadTime", "forceInstallTime", "md5", "preDownloadNote", "Lcom/motorola/otalib/main/PublicUtilityMethods$STATUS_CODE;", "reportingError", "keepPackage", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Lcom/motorola/otalib/main/PublicUtilityMethods$OtaState;JILjava/lang/String;JZZDDLjava/lang/String;Ljava/lang/String;Lcom/motorola/otalib/main/PublicUtilityMethods$STATUS_CODE;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Lkotlinx/serialization/json/Json;", "serializerJson", "Lkotlinx/serialization/json/Json;", "getSerializerJson$annotations", "Ljava/lang/String;", "J", "Lcom/motorola/otalib/main/PublicUtilityMethods$OtaState;", "I", "Z", "D", "Lcom/motorola/otalib/main/PublicUtilityMethods$STATUS_CODE;", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
@SourceDebugExtension
public final class InstallStatusInfo {

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private String accSerialNumber;
    private boolean critical;

    @Nullable
    private String displayBuildId;
    private double forceDownloadTime;
    private double forceInstallTime;
    private boolean keepPackage;

    @Nullable
    private String md5;

    @Nullable
    private String preDownloadNote;
    private long progress;

    @Nullable
    private PublicUtilityMethods.STATUS_CODE reportingError;

    @NotNull
    private final Json serializerJson;
    private long size;

    @Nullable
    private String sourceSha1;
    private long sourceVersion;

    @NotNull
    private PublicUtilityMethods.OtaState state;
    private int statusCode;

    @Nullable
    private String statusMessage;

    @Nullable
    private String targetSha1;
    private long targetVersion;
    private boolean wifiOnly;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/main/InstallStatusInfo$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/main/InstallStatusInfo;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static InstallStatusInfo a(String str) {
            if (str.length() == 0) {
                return null;
            }
            try {
                Json.Default r0 = Json.d;
                r0.getClass();
                return (InstallStatusInfo) r0.a(InstallStatusInfo.INSTANCE.serializer(), str);
            } catch (Exception unused) {
                return null;
            }
        }

        @NotNull
        public final KSerializer<InstallStatusInfo> serializer() {
            return InstallStatusInfo$$serializer.a;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f;
        $childSerializers = new Lazy[]{null, null, null, null, null, null, LazyKt.a(lazyThreadSafetyMode, new v5(18)), null, null, null, null, null, null, null, null, null, null, LazyKt.a(lazyThreadSafetyMode, new v5(19)), null};
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x0102  */
    /* JADX WARN: Code duplicated, block: B:75:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0113  */
    /* JADX WARN: Code duplicated, block: B:79:0x011c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX WARN: Code duplicated, block: B:83:0x012e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0137  */
    /* JADX WARN: Code duplicated, block: B:89:0x0143  */
    /* JADX WARN: Code duplicated, block: B:90:0x0148  */
    /* JADX WARN: Code duplicated, block: B:93:0x0151  */
    public InstallStatusInfo(@Nullable Object obj, @NotNull String str, @NotNull IKeyValueStorage iKeyValueStorage, @Nullable ApplicationEnv.Database.Descriptor descriptor, int i, @Nullable IFileSystem iFileSystem) {
        MetaData metaDataB;
        String str2;
        long j;
        MetaData metaDataB2;
        String str3;
        String str4;
        MetaData metaDataB3;
        String strValueOf;
        String strB;
        long jA;
        MetaData metaDataB4;
        long jI;
        MetaData metaDataB5;
        String str5;
        MetaData metaDataB6;
        boolean zT;
        MetaData metaDataB7;
        double d;
        String internalName;
        str.getClass();
        iKeyValueStorage.getClass();
        this.serializerJson = JsonKt.a(new u4(29));
        PublicUtilityMethods.OtaState otaState = PublicUtilityMethods.OtaState.IDLE;
        this.state = otaState;
        this.forceDownloadTime = -1.0d;
        this.forceInstallTime = -1.0d;
        UpdateSessionInfo.INSTANCE.getClass();
        UpdateSessionInfo updateSessionInfoB = UpdateSessionInfo.Companion.b(iKeyValueStorage, str);
        this.statusCode = i;
        if (updateSessionInfoB == null) {
            this.state = otaState;
            return;
        }
        CheckRequestObj checkRequestObj = updateSessionInfoB.getCheckRequestObj();
        if (checkRequestObj != null) {
            this.accSerialNumber = checkRequestObj.getAccsSerialNumber();
            this.sourceVersion = checkRequestObj.getSourceVersion();
            String sourceSha1 = checkRequestObj.getSourceSha1();
            if (sourceSha1 != null && sourceSha1.length() != 0) {
                this.sourceSha1 = checkRequestObj.getSourceSha1();
            }
        }
        if (descriptor == null || descriptor.b() == null) {
            this.state = otaState;
            return;
        }
        MetaData metaDataB8 = descriptor.b();
        if (metaDataB8 == null || (str2 = metaDataB8.get_displayVersion()) == null) {
            metaDataB = descriptor.b();
            if (metaDataB != null || (str2 = metaDataB.get_version()) == null || StringsKt.B(str2)) {
                str2 = null;
            }
        } else {
            str2 = StringsKt.B(str2) ? null : str2;
            if (str2 == null) {
                metaDataB = descriptor.b();
                if (metaDataB != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
            }
        }
        if (str2 != null) {
            try {
                j = Long.parseLong(str2);
            } catch (Exception unused) {
                j = 0;
                this.displayBuildId = str2;
                metaDataB2 = descriptor.b();
                if (metaDataB2 != null) {
                    str3 = metaDataB2.get_targetSha1();
                } else {
                    str3 = null;
                }
                this.targetSha1 = str3;
                str4 = "";
                if (j > 0) {
                    strValueOf = String.valueOf(j);
                } else {
                    metaDataB3 = descriptor.b();
                    if (metaDataB3 != null) {
                        strValueOf = "";
                    } else {
                        strValueOf = "";
                    }
                }
                if (checkRequestObj != null) {
                    str4 = internalName;
                }
                strB = PublicUtilityMethods.b(obj, str4, strValueOf);
                if (iFileSystem != null) {
                    jA = iFileSystem.a(strB);
                } else {
                    jA = 0;
                }
                metaDataB4 = descriptor.b();
                if (metaDataB4 != null) {
                    jI = metaDataB4.i();
                } else {
                    jI = 0;
                }
                this.progress = (jA * 100) / (jI < 1 ? 1L : jI);
                this.state = UpgradeUtils.a(descriptor.getState());
                this.statusMessage = descriptor.a();
                MetaData metaDataB9 = descriptor.b();
                this.size = metaDataB9 != null ? metaDataB9.i() : 0L;
                metaDataB5 = descriptor.b();
                if (metaDataB5 != null) {
                    str5 = metaDataB5.get_md5Checksum();
                } else {
                    str5 = null;
                }
                this.md5 = str5;
                MetaData metaDataB10 = descriptor.b();
                this.preDownloadNote = metaDataB10 != null ? metaDataB10.get_upgradeNotification() : null;
                metaDataB6 = descriptor.b();
                if (metaDataB6 != null) {
                    zT = metaDataB6.t();
                } else {
                    zT = false;
                }
                this.critical = zT;
                MetaData metaDataB11 = descriptor.b();
                this.wifiOnly = metaDataB11 != null ? metaDataB11.v() : false;
                metaDataB7 = descriptor.b();
                if (metaDataB7 != null) {
                    d = metaDataB7.get_forceDownloadTime();
                } else {
                    d = -1.0d;
                }
                this.forceDownloadTime = d;
                MetaData metaDataB12 = descriptor.b();
                this.forceInstallTime = metaDataB12 != null ? metaDataB12.get_forceInstallTime() : -1.0d;
            }
        } else {
            j = 0;
        }
        try {
            this.targetVersion = j;
        } catch (Exception unused2) {
            this.displayBuildId = str2;
        }
        metaDataB2 = descriptor.b();
        if (metaDataB2 != null) {
            str3 = metaDataB2.get_targetSha1();
        } else {
            str3 = null;
        }
        this.targetSha1 = str3;
        str4 = "";
        if (j > 0) {
            strValueOf = String.valueOf(j);
        } else {
            metaDataB3 = descriptor.b();
            if (metaDataB3 != null || (strValueOf = metaDataB3.get_targetSha1()) == null) {
                strValueOf = "";
            }
        }
        if (checkRequestObj != null && (internalName = checkRequestObj.getInternalName()) != null) {
            str4 = internalName;
        }
        strB = PublicUtilityMethods.b(obj, str4, strValueOf);
        if (iFileSystem != null) {
            jA = iFileSystem.a(strB);
        } else {
            jA = 0;
        }
        metaDataB4 = descriptor.b();
        if (metaDataB4 != null) {
            jI = metaDataB4.i();
        } else {
            jI = 0;
        }
        this.progress = (jA * 100) / (jI < 1 ? 1L : jI);
        this.state = UpgradeUtils.a(descriptor.getState());
        this.statusMessage = descriptor.a();
        MetaData metaDataB13 = descriptor.b();
        this.size = metaDataB13 != null ? metaDataB13.i() : 0L;
        metaDataB5 = descriptor.b();
        if (metaDataB5 != null) {
            str5 = metaDataB5.get_md5Checksum();
        } else {
            str5 = null;
        }
        this.md5 = str5;
        MetaData metaDataB14 = descriptor.b();
        this.preDownloadNote = metaDataB14 != null ? metaDataB14.get_upgradeNotification() : null;
        metaDataB6 = descriptor.b();
        if (metaDataB6 != null) {
            zT = metaDataB6.t();
        } else {
            zT = false;
        }
        this.critical = zT;
        MetaData metaDataB15 = descriptor.b();
        this.wifiOnly = metaDataB15 != null ? metaDataB15.v() : false;
        metaDataB7 = descriptor.b();
        if (metaDataB7 != null) {
            d = metaDataB7.get_forceDownloadTime();
        } else {
            d = -1.0d;
        }
        this.forceDownloadTime = d;
        MetaData metaDataB16 = descriptor.b();
        this.forceInstallTime = metaDataB16 != null ? metaDataB16.get_forceInstallTime() : -1.0d;
    }

    public static final /* synthetic */ void E(InstallStatusInfo installStatusInfo, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.sourceSha1 != null) {
            compositeEncoder.l(serialDescriptor, 0, StringSerializer.a, installStatusInfo.sourceSha1);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.targetSha1 != null) {
            compositeEncoder.l(serialDescriptor, 1, StringSerializer.a, installStatusInfo.targetSha1);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.sourceVersion != 0) {
            compositeEncoder.D(serialDescriptor, 2, installStatusInfo.sourceVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.targetVersion != 0) {
            compositeEncoder.D(serialDescriptor, 3, installStatusInfo.targetVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.displayBuildId != null) {
            compositeEncoder.l(serialDescriptor, 4, StringSerializer.a, installStatusInfo.displayBuildId);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.accSerialNumber != null) {
            compositeEncoder.l(serialDescriptor, 5, StringSerializer.a, installStatusInfo.accSerialNumber);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.state != PublicUtilityMethods.OtaState.IDLE) {
            compositeEncoder.y(serialDescriptor, 6, (SerializationStrategy) lazyArr[6].getValue(), installStatusInfo.state);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.progress != 0) {
            compositeEncoder.D(serialDescriptor, 7, installStatusInfo.progress);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.statusCode != 0) {
            compositeEncoder.n(8, installStatusInfo.statusCode, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.statusMessage != null) {
            compositeEncoder.l(serialDescriptor, 9, StringSerializer.a, installStatusInfo.statusMessage);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.size != 0) {
            compositeEncoder.D(serialDescriptor, 10, installStatusInfo.size);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.critical) {
            compositeEncoder.s(serialDescriptor, 11, installStatusInfo.critical);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.wifiOnly) {
            compositeEncoder.s(serialDescriptor, 12, installStatusInfo.wifiOnly);
        }
        if (compositeEncoder.E(serialDescriptor) || Double.compare(installStatusInfo.forceDownloadTime, -1.0d) != 0) {
            compositeEncoder.B(serialDescriptor, 13, installStatusInfo.forceDownloadTime);
        }
        if (compositeEncoder.E(serialDescriptor) || Double.compare(installStatusInfo.forceInstallTime, -1.0d) != 0) {
            compositeEncoder.B(serialDescriptor, 14, installStatusInfo.forceInstallTime);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.md5 != null) {
            compositeEncoder.l(serialDescriptor, 15, StringSerializer.a, installStatusInfo.md5);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.preDownloadNote != null) {
            compositeEncoder.l(serialDescriptor, 16, StringSerializer.a, installStatusInfo.preDownloadNote);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.reportingError != null) {
            compositeEncoder.l(serialDescriptor, 17, (SerializationStrategy) lazyArr[17].getValue(), installStatusInfo.reportingError);
        }
        if (compositeEncoder.E(serialDescriptor) || installStatusInfo.keepPackage) {
            compositeEncoder.s(serialDescriptor, 18, installStatusInfo.keepPackage);
        }
    }

    public final void A(String str) {
        this.statusMessage = str;
    }

    public final void B(String str) {
        this.targetSha1 = str;
    }

    public final void C(long j) {
        this.targetVersion = j;
    }

    public final String D() {
        return this.serializerJson.b(INSTANCE.serializer(), this);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAccSerialNumber() {
        return this.accSerialNumber;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDisplayBuildId() {
        return this.displayBuildId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPreDownloadNote() {
        return this.preDownloadNote;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final PublicUtilityMethods.STATUS_CODE getReportingError() {
        return this.reportingError;
    }

    public final ApplicationEnv.PackageState h() {
        PublicUtilityMethods.OtaState otaState = this.state;
        otaState.getClass();
        switch (UpgradeUtils.WhenMappings.a[otaState.ordinal()]) {
            case 1:
                return ApplicationEnv.PackageState.f;
            case 2:
                return ApplicationEnv.PackageState.g;
            case 3:
                return ApplicationEnv.PackageState.h;
            case 4:
                return ApplicationEnv.PackageState.i;
            case 5:
                return ApplicationEnv.PackageState.i;
            case 6:
                return ApplicationEnv.PackageState.j;
            case 7:
                return ApplicationEnv.PackageState.k;
            case 8:
                return ApplicationEnv.PackageState.m;
            case 9:
                return ApplicationEnv.PackageState.l;
            case 10:
                return ApplicationEnv.PackageState.n;
            case 11:
                return ApplicationEnv.PackageState.o;
            default:
                return ApplicationEnv.PackageState.f;
        }
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSourceSha1() {
        return this.sourceSha1;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getSourceVersion() {
        return this.sourceVersion;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final PublicUtilityMethods.OtaState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getTargetSha1() {
        return this.targetSha1;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getTargetVersion() {
        return this.targetVersion;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getCritical() {
        return this.critical;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getKeepPackage() {
        return this.keepPackage;
    }

    public final void s(String str) {
        this.accSerialNumber = str;
    }

    public final void t(boolean z) {
        this.keepPackage = z;
    }

    public final String toString() {
        return this.serializerJson.b(INSTANCE.serializer(), this);
    }

    public final void u() {
        this.progress = -1L;
    }

    public final void v(PublicUtilityMethods.STATUS_CODE status_code) {
        this.reportingError = status_code;
    }

    public final void w(String str) {
        this.sourceSha1 = str;
    }

    public final void x(long j) {
        this.sourceVersion = j;
    }

    public final void y(PublicUtilityMethods.OtaState otaState) {
        otaState.getClass();
        this.state = otaState;
    }

    public final void z(int i) {
        this.statusCode = i;
    }

    public InstallStatusInfo() {
        this.serializerJson = JsonKt.a(new u4(29));
        this.state = PublicUtilityMethods.OtaState.IDLE;
        this.forceDownloadTime = -1.0d;
        this.forceInstallTime = -1.0d;
    }

    public /* synthetic */ InstallStatusInfo(int i, String str, String str2, long j, long j2, String str3, String str4, PublicUtilityMethods.OtaState otaState, long j3, int i2, String str5, long j4, boolean z, boolean z2, double d, double d2, String str6, String str7, PublicUtilityMethods.STATUS_CODE status_code, boolean z3, SerializationConstructorMarker serializationConstructorMarker) {
        this.serializerJson = JsonKt.a(new g8(0));
        if ((i & 1) == 0) {
            this.sourceSha1 = null;
        } else {
            this.sourceSha1 = str;
        }
        if ((i & 2) == 0) {
            this.targetSha1 = null;
        } else {
            this.targetSha1 = str2;
        }
        if ((i & 4) == 0) {
            this.sourceVersion = 0L;
        } else {
            this.sourceVersion = j;
        }
        if ((i & 8) == 0) {
            this.targetVersion = 0L;
        } else {
            this.targetVersion = j2;
        }
        if ((i & 16) == 0) {
            this.displayBuildId = null;
        } else {
            this.displayBuildId = str3;
        }
        if ((i & 32) == 0) {
            this.accSerialNumber = null;
        } else {
            this.accSerialNumber = str4;
        }
        if ((i & 64) == 0) {
            this.state = PublicUtilityMethods.OtaState.IDLE;
        } else {
            this.state = otaState;
        }
        if ((i & 128) == 0) {
            this.progress = 0L;
        } else {
            this.progress = j3;
        }
        if ((i & 256) == 0) {
            this.statusCode = 0;
        } else {
            this.statusCode = i2;
        }
        if ((i & 512) == 0) {
            this.statusMessage = null;
        } else {
            this.statusMessage = str5;
        }
        if ((i & 1024) == 0) {
            this.size = 0L;
        } else {
            this.size = j4;
        }
        if ((i & 2048) == 0) {
            this.critical = false;
        } else {
            this.critical = z;
        }
        if ((i & 4096) == 0) {
            this.wifiOnly = false;
        } else {
            this.wifiOnly = z2;
        }
        if ((i & 8192) == 0) {
            this.forceDownloadTime = -1.0d;
        } else {
            this.forceDownloadTime = d;
        }
        if ((i & 16384) == 0) {
            this.forceInstallTime = -1.0d;
        } else {
            this.forceInstallTime = d2;
        }
        if ((32768 & i) == 0) {
            this.md5 = null;
        } else {
            this.md5 = str6;
        }
        if ((65536 & i) == 0) {
            this.preDownloadNote = null;
        } else {
            this.preDownloadNote = str7;
        }
        if ((131072 & i) == 0) {
            this.reportingError = null;
        } else {
            this.reportingError = status_code;
        }
        if ((i & 262144) == 0) {
            this.keepPackage = false;
        } else {
            this.keepPackage = z3;
        }
    }

    public /* synthetic */ InstallStatusInfo(Object obj, String str, IKeyValueStorage iKeyValueStorage, ApplicationEnv.Database.Descriptor descriptor, int i, IFileSystem iFileSystem, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, str, iKeyValueStorage, descriptor, i, (i2 & 32) != 0 ? null : iFileSystem);
    }
}
