package com.motorola.otalib.main;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import app.cash.sqldelight.db.AfterVersion;
import app.cash.sqldelight.driver.android.AndroidSqliteDriver;
import com.motorola.otalib.OTALibrary;
import com.motorola.otalib.common.Environment.AndroidDB;
import com.motorola.otalib.data.db.DatabaseDriverFactory;
import com.motorola.otalib.db.OTALibDatabase;
import com.motorola.otalib.db.shared.OTALibDatabaseImplKt;
import com.motorola.otalib.platform.AndroidFileSystem;
import com.motorola.otalib.platform.AndroidKeyValueStorage;
import com.motorola.otalib.platform.AndroidNetworkClient;
import com.motorola.otalib.platform.AndroidNetworkMonitor;
import com.motorola.otalib.platform.OtaContext;
import com.motorola.otalib.platform.PlatformActualsKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/main/OtaLibService;", "", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class OtaLibService {
    public final OTALibrary a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/main/OtaLibService$Companion;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static OtaLibService a() {
            Context context = PlatformActualsKt.a;
            if (context == null) {
                j.m("Android Context not initialized. Call OtaLibService.init(context) first.");
                return null;
            }
            OtaContext otaContext = new OtaContext(context);
            AndroidKeyValueStorage androidKeyValueStorage = new AndroidKeyValueStorage(context);
            DatabaseDriverFactory databaseDriverFactory = new DatabaseDriverFactory();
            Reflection.a(OTALibDatabase.class);
            FrameworkSQLiteOpenHelperFactory frameworkSQLiteOpenHelperFactory = new FrameworkSQLiteOpenHelperFactory();
            AndroidSqliteDriver.Callback callback = new AndroidSqliteDriver.Callback(new AfterVersion[0]);
            SupportSQLiteOpenHelper.Configuration.Builder builder = new SupportSQLiteOpenHelper.Configuration.Builder(context);
            builder.c = callback;
            builder.b = "otalib.db";
            builder.d = false;
            return new OtaLibService(otaContext, androidKeyValueStorage, databaseDriverFactory, new AndroidDB(OTALibDatabaseImplKt.a(Reflection.a(OTALibDatabase.class), new AndroidSqliteDriver(frameworkSQLiteOpenHelperFactory.h(builder.a()), null, 20))), new AndroidNetworkMonitor(context), new AndroidNetworkClient(), new AndroidFileSystem());
        }
    }

    public OtaLibService(OtaContext otaContext, AndroidKeyValueStorage androidKeyValueStorage, DatabaseDriverFactory databaseDriverFactory, AndroidDB androidDB, AndroidNetworkMonitor androidNetworkMonitor, AndroidNetworkClient androidNetworkClient, AndroidFileSystem androidFileSystem) {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        MainCoroutineDispatcher mainCoroutineDispatcher = MainDispatcherLoader.a;
        CompletableJob completableJobB = SupervisorKt.b();
        mainCoroutineDispatcher.getClass();
        this.a = new OTALibrary(otaContext, androidKeyValueStorage, databaseDriverFactory, androidDB, androidNetworkMonitor, androidNetworkClient, androidFileSystem, CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(mainCoroutineDispatcher, completableJobB)));
    }
}
