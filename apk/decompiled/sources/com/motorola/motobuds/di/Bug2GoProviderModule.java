package com.motorola.motobuds.di;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.features.BudsFeatureManager;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@EntryPoint
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/di/Bug2GoProviderModule;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@InstallIn
public interface Bug2GoProviderModule {
    BudsFeatureManager a();

    MotoBudsPreferencesManager f();

    BudsDatabaseManager g();

    DeviceClientImpl j();
}
