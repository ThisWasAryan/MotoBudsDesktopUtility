package com.motorola.otalib.common.Environment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.db.StatusEntity;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/otalib/common/Environment/AndroidDB$entityToStatus$1", "Lcom/motorola/otalib/common/Environment/ApplicationEnv$Database$Status;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class AndroidDB$entityToStatus$1 implements ApplicationEnv.Database.Status {
    public final /* synthetic */ StatusEntity a;

    public AndroidDB$entityToStatus$1(StatusEntity statusEntity) {
        this.a = statusEntity;
    }

    @Override // com.motorola.otalib.common.Environment.ApplicationEnv.Database.Status
    public final String a() {
        return this.a.c;
    }

    public final String b() {
        String str = this.a.h;
        return str == null ? "" : str;
    }

    public final String c() {
        String str = this.a.g;
        return str == null ? "" : str;
    }

    @Override // com.motorola.otalib.common.Environment.ApplicationEnv.Database.Status
    public final int getId() {
        return (int) this.a.a;
    }
}
