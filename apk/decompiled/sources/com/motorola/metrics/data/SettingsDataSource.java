package com.motorola.metrics.data;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.common.PreferenceStore;
import com.motorola.metrics.models.Environment;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/data/SettingsDataSource;", "", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SettingsDataSource {
    public static final Companion b = new Companion();
    public static volatile SettingsDataSource c;
    public final PreferenceStore a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/metrics/data/SettingsDataSource$Companion;", "", "Lcom/motorola/metrics/data/SettingsDataSource;", "inst", "Lcom/motorola/metrics/data/SettingsDataSource;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public final SettingsDataSource a(Context context) {
            SettingsDataSource settingsDataSource;
            context.getClass();
            SettingsDataSource settingsDataSource2 = SettingsDataSource.c;
            if (settingsDataSource2 != null) {
                return settingsDataSource2;
            }
            synchronized (this) {
                settingsDataSource = SettingsDataSource.c;
                if (settingsDataSource == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    settingsDataSource = new SettingsDataSource(applicationContext);
                    SettingsDataSource.c = settingsDataSource;
                }
            }
            return settingsDataSource;
        }
    }

    public SettingsDataSource(Context context) {
        this.a = new PreferenceStore(context, "mot_mc_settings_preference");
    }

    public final Environment a() {
        PreferenceStore preferenceStore = this.a;
        preferenceStore.getClass();
        String string = preferenceStore.a.getString("environment", null);
        if (string == null) {
            string = "DEVELOPMENT";
        }
        return Environment.valueOf(string);
    }
}
