package com.motorola.buds.core;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.content.ContextCompat;
import androidx.datastore.preferences.core.PreferenceDataStore;
import com.motorola.buds.core.analytics.FirmwareAnalyticsController;
import com.motorola.buds.core.analytics.FirmwareAnalyticsRepository;
import com.motorola.buds.core.database.AndroidBudsDatabase;
import com.motorola.buds.core.database.BudsDatabase;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.BudsRepository;
import com.motorola.buds.core.firmware.AndroidPlatformInteractionsKt$createNotificationProvider$1;
import com.motorola.buds.core.firmware.BackgroundPresenceManager;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.buds.core.firmware.FirmwareRepository;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.buds.core.prefs.AndroidDataStoreFactory;
import com.motorola.buds.core.prefs.MetricsPreferences;
import com.motorola.buds.core.utils.AndroidResourceReader;
import com.motorola.budslib.kmp.utils.CommonFlow;
import com.motorola.otalib.platform.OTALogger;
import com.motorola.otalib.platform.PlatformActualsKt;
import defpackage.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/BudsCore;", "", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsCore {
    public static final Object i = new Object();
    public static BudsCore j;
    public final FirmwareController a;
    public final FirmwareRepository b;
    public final FirmwareAnalyticsController c;
    public final FirmwareAnalyticsRepository d;
    public final BudsDatabaseManager e;
    public final MetricsPreferences f;
    public final BudsDatabase g;
    public final Lazy h = LazyKt.b(new o(9, this));

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/buds/core/BudsCore$Companion;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "lock", "Ljava/lang/Object;", "Lcom/motorola/buds/core/BudsCore;", "instance", "Lcom/motorola/buds/core/BudsCore;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static BudsCore a() {
            BudsCore budsCore;
            synchronized (BudsCore.i) {
                budsCore = BudsCore.j;
                if (budsCore == null) {
                    throw new IllegalStateException("BudsCore must be initialized first. Call initialize() in your AppDelegate or Application class.");
                }
            }
            return budsCore;
        }

        public static BudsCore b(Object obj, String str) {
            BudsCore budsCore;
            synchronized (BudsCore.i) {
                try {
                    budsCore = BudsCore.j;
                    if (budsCore == null) {
                        try {
                            OTALogger.d("OtaLibService", ">>> KMP ENGINE INITIALIZING Heartbeat >>>");
                            if (obj instanceof Context) {
                                PlatformActualsKt.a = ((Context) obj).getApplicationContext();
                            }
                        } catch (Exception unused) {
                        }
                        PreferenceDataStore preferenceDataStoreA = AndroidDataStoreFactory.a(obj, "buds_firmware.preferences_pb");
                        PreferenceDataStore preferenceDataStoreA2 = AndroidDataStoreFactory.a(obj, "buds_metrics.preferences_pb");
                        FirmwareRepository firmwareRepository = new FirmwareRepository(preferenceDataStoreA);
                        FirmwareAnalyticsRepository firmwareAnalyticsRepository = new FirmwareAnalyticsRepository(preferenceDataStoreA2);
                        MetricsPreferences metricsPreferences = new MetricsPreferences(preferenceDataStoreA2);
                        if (!(obj instanceof Context)) {
                            throw new IllegalArgumentException("Android ResourceReader requires a Context");
                        }
                        AndroidResourceReader androidResourceReader = new AndroidResourceReader((Context) obj);
                        final Context context = (Context) obj;
                        BackgroundPresenceManager backgroundPresenceManager = new BackgroundPresenceManager() { // from class: com.motorola.buds.core.firmware.AndroidPlatformInteractionsKt$createBackgroundPresenceManager$2
                            @Override // com.motorola.buds.core.firmware.BackgroundPresenceManager
                            public final void a(String str2) {
                                Context context2 = context;
                                try {
                                    Intent intent = new Intent(context2, (Class<?>) MotoBudsFirmwareService.class);
                                    intent.setAction("ACTION_START_BACKGROUND_EXECUTION");
                                    intent.putExtra("EXTRA_TASK_NAME", str2);
                                    context2.startService(intent);
                                } catch (Exception e) {
                                    Log.e("AndroidPlatformInteractions", "Failed to start background execution", e);
                                }
                            }

                            @Override // com.motorola.buds.core.firmware.BackgroundPresenceManager
                            public final boolean b(FirmwareDevice firmwareDevice, String str2) {
                                Context context2 = context;
                                firmwareDevice.getClass();
                                try {
                                    Intent intent = new Intent(context2, (Class<?>) MotoBudsFirmwareService.class);
                                    intent.setAction("ACTION_START_INSTALL_OTA");
                                    intent.putExtra("EXTRA_DEVICE_ADDRESS", firmwareDevice.a.a);
                                    intent.putExtra("EXTRA_FIRMWARE_PATH", str2);
                                    intent.putExtra("EXTRA_MODEL_ID", firmwareDevice.b);
                                    intent.putExtra("EXTRA_MODEL_NAME", firmwareDevice.c);
                                    intent.putExtra("EXTRA_INTERNAL_NAME", firmwareDevice.d);
                                    intent.putExtra("EXTRA_COLOR_ID", firmwareDevice.e);
                                    intent.putExtra("EXTRA_CHANNEL_ID", firmwareDevice.f);
                                    intent.putExtra("EXTRA_CURRENT_VERSION", firmwareDevice.g);
                                    ContextCompat.i(context2, intent);
                                    return true;
                                } catch (Exception e) {
                                    Log.e("AndroidPlatformInteractions", "Failed to delegate OTA install to service", e);
                                    return false;
                                }
                            }

                            @Override // com.motorola.buds.core.firmware.BackgroundPresenceManager
                            public final void c() {
                                Context context2 = context;
                                try {
                                    Intent intent = new Intent(context2, (Class<?>) MotoBudsFirmwareService.class);
                                    intent.setAction("ACTION_STOP_BACKGROUND_EXECUTION");
                                    context2.stopService(intent);
                                } catch (Exception e) {
                                    Log.e("AndroidPlatformInteractions", "Failed to stop background execution", e);
                                }
                            }
                        };
                        AndroidPlatformInteractionsKt$createNotificationProvider$1 androidPlatformInteractionsKt$createNotificationProvider$1 = new AndroidPlatformInteractionsKt$createNotificationProvider$1();
                        BudsDatabase budsDatabase = (BudsDatabase) AndroidBudsDatabase.a(obj).b();
                        BudsDatabaseManager budsDatabaseManager = new BudsDatabaseManager(new BudsRepository(budsDatabase.z()));
                        String str2 = Path.g;
                        BudsCore budsCore2 = new BudsCore(new FirmwareController(firmwareRepository, androidResourceReader, Path.Companion.a(str, false), budsDatabaseManager, backgroundPresenceManager, androidPlatformInteractionsKt$createNotificationProvider$1), firmwareRepository, new FirmwareAnalyticsController(firmwareAnalyticsRepository, budsDatabaseManager), firmwareAnalyticsRepository, budsDatabaseManager, metricsPreferences, budsDatabase);
                        BudsCore.j = budsCore2;
                        budsCore = budsCore2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return budsCore;
        }
    }

    public BudsCore(FirmwareController firmwareController, FirmwareRepository firmwareRepository, FirmwareAnalyticsController firmwareAnalyticsController, FirmwareAnalyticsRepository firmwareAnalyticsRepository, BudsDatabaseManager budsDatabaseManager, MetricsPreferences metricsPreferences, BudsDatabase budsDatabase) {
        this.a = firmwareController;
        this.b = firmwareRepository;
        this.c = firmwareAnalyticsController;
        this.d = firmwareAnalyticsRepository;
        this.e = budsDatabaseManager;
        this.f = metricsPreferences;
        this.g = budsDatabase;
        new CommonFlow(budsDatabaseManager.a.a.h());
    }

    public final MetricsManager a() {
        return (MetricsManager) this.h.getValue();
    }
}
