package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.common.metaData.MetaData;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/otalib/main/LibCussm$downloadConfigFiles$1", "Lcom/motorola/otalib/common/Environment/ApplicationEnv$Database$Descriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class LibCussm$downloadConfigFiles$1 implements ApplicationEnv.Database.Descriptor {
    @Override // com.motorola.otalib.common.Environment.ApplicationEnv.Database.Descriptor
    public final String a() {
        return "";
    }

    @Override // com.motorola.otalib.common.Environment.ApplicationEnv.Database.Descriptor
    public final MetaData b() {
        MetaData metaData = new MetaData();
        metaData.E(null);
        metaData.F("config");
        return metaData;
    }

    @Override // com.motorola.otalib.common.Environment.ApplicationEnv.Database.Descriptor
    public final ApplicationEnv.PackageState getState() {
        return ApplicationEnv.PackageState.j;
    }

    @Override // com.motorola.otalib.common.Environment.ApplicationEnv.Database.Descriptor
    public final String getStatus() {
        return "RS_OK";
    }
}
