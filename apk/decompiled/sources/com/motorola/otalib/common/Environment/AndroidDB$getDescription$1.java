package com.motorola.otalib.common.Environment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.common.metaData.builder.MetaDataBuilder;
import com.motorola.otalib.db.VersionEntity;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/otalib/common/Environment/AndroidDB$getDescription$1", "Lcom/motorola/otalib/common/Environment/ApplicationEnv$Database$Descriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class AndroidDB$getDescription$1 implements ApplicationEnv.Database.Descriptor {
    public final /* synthetic */ VersionEntity a;

    public AndroidDB$getDescription$1(VersionEntity versionEntity) {
        this.a = versionEntity;
    }

    @Override // com.motorola.otalib.common.Environment.ApplicationEnv.Database.Descriptor
    public final String a() {
        String str = this.a.g;
        return str == null ? "" : str;
    }

    @Override // com.motorola.otalib.common.Environment.ApplicationEnv.Database.Descriptor
    public final MetaData b() {
        Json json = MetaDataBuilder.a;
        byte[] bArr = this.a.e;
        return MetaDataBuilder.a(bArr != null ? StringsKt.p(bArr) : "");
    }

    @Override // com.motorola.otalib.common.Environment.ApplicationEnv.Database.Descriptor
    public final ApplicationEnv.PackageState getState() {
        try {
            return ApplicationEnv.PackageState.valueOf(this.a.c);
        } catch (Exception unused) {
            return ApplicationEnv.PackageState.g;
        }
    }

    @Override // com.motorola.otalib.common.Environment.ApplicationEnv.Database.Descriptor
    public final String getStatus() {
        String str = this.a.f;
        return str == null ? "" : str;
    }
}
