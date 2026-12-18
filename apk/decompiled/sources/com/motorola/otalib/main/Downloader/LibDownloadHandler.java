package com.motorola.otalib.main.Downloader;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.Environment.AndroidDB;
import com.motorola.otalib.common.Environment.AndroidDB$getDescription$1;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.common.Environment.DownloadHandler;
import com.motorola.otalib.common.backoff.IncrementalBackoffValueProvider;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.main.InstallStatusInfo;
import com.motorola.otalib.main.LibCussm;
import com.motorola.otalib.main.PublicUtilityMethods;
import com.motorola.otalib.main.Settings.LibConfigs;
import com.motorola.otalib.main.Settings.LibSettings;
import com.motorola.otalib.main.checkUpdate.UpdateSessionInfo;
import com.motorola.otalib.platform.AndroidBackgroundDownloader;
import com.motorola.otalib.platform.AndroidFileSystem;
import com.motorola.otalib.platform.AndroidKeyValueStorage;
import com.motorola.otalib.platform.AndroidNetworkMonitor;
import com.motorola.otalib.platform.OTALogger;
import com.motorola.otalib.platform.OtaContext;
import com.motorola.otalib.platform.PlatformActualsKt;
import defpackage.j;
import defpackage.l;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.datetime.Clock;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/main/Downloader/LibDownloadHandler;", "Lcom/motorola/otalib/common/Environment/DownloadHandler;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LibDownloadHandler implements DownloadHandler {
    public final String A;
    public final OtaContext a;
    public final LibCussm b;
    public final AndroidKeyValueStorage c;
    public final AndroidNetworkMonitor d;
    public final AndroidFileSystem e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final ApplicationEnv.Database.Descriptor l;
    public final AndroidDB m;
    public final CoroutineScope n = (CoroutineScope) LibDownloadHandlerKt.b.getValue();
    public final LibSettings o;
    public final AtomicBoolean p;
    public String q;
    public long r;
    public long s;
    public final int t;
    public final Set u;
    public final HashMap v;
    public ResetSMToGettingDescriptorExceptionHandler w;
    public final String x;
    public final long y;
    public final String z;

    public LibDownloadHandler(OtaContext otaContext, LibCussm libCussm, AndroidKeyValueStorage androidKeyValueStorage, AndroidNetworkMonitor androidNetworkMonitor, AndroidFileSystem androidFileSystem, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, ApplicationEnv.Database.Descriptor descriptor, AndroidDB androidDB) {
        this.a = otaContext;
        this.b = libCussm;
        this.c = androidKeyValueStorage;
        this.d = androidNetworkMonitor;
        this.e = androidFileSystem;
        this.f = str;
        this.g = str3;
        this.h = str4;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = descriptor;
        this.m = androidDB;
        this.o = new LibSettings(androidKeyValueStorage);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        atomicBoolean._value = 0;
        this.p = atomicBoolean;
        this.t = 429;
        this.u = ArraysKt.Z(new Integer[]{400, 401, 403, 404, 410, 412, 429, 502, 503, 504});
        this.v = new HashMap();
        this.x = "otalib.download.descriptor.time";
        this.y = 600000L;
        this.z = "com.motorola.ccc.ota.botaplugin.download_descriptor";
        this.A = "com.motorola.ccc.ota.botaplugin.download_descriptor_time";
    }

    public static final void a(LibDownloadHandler libDownloadHandler, String str, int i, String str2, boolean z) {
        libDownloadHandler.v.put(Integer.valueOf(i), new ResetSMToGettingDescriptor(libDownloadHandler.a, str2, libDownloadHandler.h, str, z, libDownloadHandler.o, libDownloadHandler.b, libDownloadHandler.e, libDownloadHandler.m));
    }

    public final void b(String str, int i, String str2) throws Throwable {
        String str3 = this.h;
        OTALogger.g("LibDownloadHandler", "OTA_TIMING download failed statusCode=" + i + " elapsedMs=" + (this.r > 0 ? Clock.System.a().a() - this.r : 0L) + " primaryKey=" + str3);
        UpdateSessionInfo.Companion companion = UpdateSessionInfo.INSTANCE;
        AndroidKeyValueStorage androidKeyValueStorage = this.c;
        companion.getClass();
        UpdateSessionInfo updateSessionInfoB = UpdateSessionInfo.Companion.b(androidKeyValueStorage, str3);
        updateSessionInfoB.t(i);
        updateSessionInfoB.u(str);
        UpdateSessionInfo.Companion.c(androidKeyValueStorage, str3, updateSessionInfoB, true);
        this.b.m(i, str3, str, str2);
        this.p._value = 0;
    }

    public final boolean c(int i, String str) throws Throwable {
        ResetSMToGettingDescriptor resetSMToGettingDescriptor = (ResetSMToGettingDescriptor) this.v.get(Integer.valueOf(i));
        boolean z = false;
        if (resetSMToGettingDescriptor == null) {
            return false;
        }
        if (ResetSMToGettingDescriptor.h) {
            d(202, "Retry pending", null);
            return true;
        }
        LibSettings libSettings = resetSMToGettingDescriptor.e;
        if (resetSMToGettingDescriptor.d) {
            new File(resetSMToGettingDescriptor.c).delete();
        }
        LibConfigs[] libConfigsArr = LibConfigs.f;
        AndroidKeyValueStorage androidKeyValueStorage = libSettings.a;
        AndroidKeyValueStorage androidKeyValueStorage2 = libSettings.a;
        androidKeyValueStorage.f(androidKeyValueStorage.d("otalib.service.update.retry_attempts") + 1, "otalib.service.update.retry_attempts");
        Ref.LongRef longRef = new Ref.LongRef();
        int iD = androidKeyValueStorage2.d("otalib.service.update.retry_attempts");
        if (iD > 2) {
            ResetSMToGettingDescriptor.h = false;
            LibCussm libCussm = resetSMToGettingDescriptor.f;
            String str2 = resetSMToGettingDescriptor.b;
            StringBuilder sbT = l.t("Aborting OTA process as the retry for ", str, "(", resetSMToGettingDescriptor.a, ") have maxed out , retryCount : ");
            sbT.append(iD);
            libCussm.m(306, str2, sbT.toString(), "DOWNLOAD_FAILED_PACKAGE_4XX.");
        } else {
            ResetSMToGettingDescriptor.h = true;
            LibConfigs[] libConfigsArr2 = LibConfigs.f;
            IncrementalBackoffValueProvider incrementalBackoffValueProvider = new IncrementalBackoffValueProvider(androidKeyValueStorage2.b("otalib.service.update.backoff_values"));
            for (int i2 = 0; i2 < iD; i2++) {
                longRef.f = incrementalBackoffValueProvider.a();
            }
            if (longRef.f <= 0) {
                longRef.f = 30L;
            }
            Job job = ResetSMToGettingDescriptor.i;
            if (job != null) {
                ((JobSupport) job).i(null);
            }
            ResetSMToGettingDescriptor.i = BuildersKt.c(GlobalScope.f, Dispatchers.a, null, new ResetSMToGettingDescriptor$shouldRetry$1(longRef, resetSMToGettingDescriptor, str, null), 2);
            OTALogger.a("ResetSMToGettingDescriptor", "4xx retry. RetryCount = " + iD + " RetryInterval= " + longRef.f);
            z = true;
        }
        if (z) {
            d(202, "Error retrying", null);
        }
        return z;
    }

    public final void d(int i, String str, Double d) throws Throwable {
        LibCussm libCussm = this.b;
        String str2 = this.h;
        if (i == -1) {
            libCussm.m(306, str2, str, "DOWNLOAD_FAILED_PACKAGE_OTHER.");
            return;
        }
        UpdateSessionInfo.INSTANCE.getClass();
        AndroidKeyValueStorage androidKeyValueStorage = this.c;
        UpdateSessionInfo updateSessionInfoB = UpdateSessionInfo.Companion.b(androidKeyValueStorage, str2);
        ApplicationEnv.Database.Descriptor descriptorA = this.m.a(str2);
        if (descriptorA == null) {
            descriptorA = this.l;
        }
        InstallStatusInfo installStatusInfo = new InstallStatusInfo(this.a, str2, androidKeyValueStorage, descriptorA, i, this.e);
        installStatusInfo.A(str);
        updateSessionInfoB.t(i);
        updateSessionInfoB.u(str);
        double dFloor = Math.floor(updateSessionInfoB.getMProgressPercentage());
        double dFloor2 = Math.floor(d != null ? d.doubleValue() : installStatusInfo.getProgress());
        if (i != 200 || dFloor2 > dFloor) {
            updateSessionInfoB.q(d != null ? d.doubleValue() : installStatusInfo.getProgress());
        }
        UpdateSessionInfo.Companion.c(androidKeyValueStorage, str2, updateSessionInfoB, libCussm.q(str2));
    }

    public final void e(ApplicationEnv.Database.Descriptor descriptor) {
        String strO;
        String string;
        String str;
        boolean z;
        LibCussm libCussm = this.b;
        AndroidNetworkMonitor androidNetworkMonitor = this.d;
        String str2 = this.h;
        AtomicBoolean atomicBoolean = this.p;
        if (!atomicBoolean.a()) {
            OTALogger.g("LibDownloadHandler", "[Downloader] Ignoring duplicate transfer request for " + str2 + " while download is already active");
            return;
        }
        MetaData metaDataB = descriptor.b();
        if (metaDataB == null || (strO = metaDataB.o()) == null) {
            strO = "";
        }
        String str3 = strO;
        if (str3.length() == 0) {
            OTALogger.b("LibDownloadHandler", "[Downloader] Critical Failure: No URL found in Metadata.");
            b("No URL", 306, "DOWNLOAD_URL_NULL.");
            return;
        }
        String str4 = this.g;
        if (str4 == null) {
            str4 = "unknown";
        }
        OtaContext otaContext = this.a;
        String str5 = this.f;
        if (str5 == null || (string = StringsKt.f0(str5).toString()) == null) {
            string = "ota";
        }
        String strB = PublicUtilityMethods.b(otaContext, string, str4);
        this.q = strB;
        this.w = new ResetSMToGettingDescriptorExceptionHandler(this.a, this.h, this.o, this.b, this.m);
        a(this, strB, 400, "400 Bad Request", false);
        a(this, strB, 401, "401 Unauthorized", false);
        a(this, strB, 403, "403 Forbidden", false);
        a(this, strB, 404, "404 Not Found", true);
        a(this, strB, 410, "410 Gone", true);
        a(this, strB, 412, "412 Precondition Failed", true);
        a(this, strB, this.t, "429 Too Many Requests", true);
        a(this, strB, 502, "502 Bad Gateway", false);
        a(this, strB, 503, "503 Service Unavailable", false);
        a(this, strB, 504, "504 Gateway Timeout", false);
        if (!androidNetworkMonitor.a()) {
            b("No network", 201, "DOWNLOAD_FAILED_PACKAGE_OTHER.");
            return;
        }
        if (this.j) {
            if (!androidNetworkMonitor.c()) {
                d(205, "Download paused, wifiOnly package.", null);
                atomicBoolean._value = 0;
                AndroidDB$getDescription$1 androidDB$getDescription$1A = libCussm.c.a(str2);
                if (androidDB$getDescription$1A != null) {
                    libCussm.s(str2, androidDB$getDescription$1A);
                    return;
                }
                return;
            }
        } else if (!this.k && androidNetworkMonitor.b()) {
            d(206, "Download paused, metered network.", null);
            atomicBoolean._value = 0;
            AndroidDB$getDescription$1 androidDB$getDescription$1A2 = libCussm.c.a(str2);
            if (androidDB$getDescription$1A2 != null) {
                libCussm.s(str2, androidDB$getDescription$1A2);
                return;
            }
            return;
        }
        if (!this.i) {
            ConnectivityManager connectivityManager = androidNetworkMonitor.a.a;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (!(networkCapabilities != null ? networkCapabilities.hasCapability(18) : true)) {
                d(203, "Suspended on roaming", null);
                atomicBoolean._value = 0;
                AndroidDB$getDescription$1 androidDB$getDescription$1A3 = libCussm.c.a(str2);
                if (androidDB$getDescription$1A3 != null) {
                    libCussm.s(str2, androidDB$getDescription$1A3);
                    return;
                }
                return;
            }
        }
        long jA = Clock.System.a().a();
        AndroidKeyValueStorage androidKeyValueStorage = this.c;
        String str6 = this.x;
        Long lE0 = StringsKt.e0(androidKeyValueStorage.b(str6));
        if (lE0 == null) {
            androidKeyValueStorage.a(str6, String.valueOf(jA));
            str = str3;
            z = false;
        } else {
            str = str3;
            z = jA - lE0.longValue() >= this.y;
            if (z) {
                androidKeyValueStorage.a(str6, String.valueOf(jA));
            }
        }
        if (z) {
            boolean zC = c(403, "URL timeout during package file download");
            atomicBoolean._value = 0;
            if (zC) {
                return;
            }
            b("Descriptor URL expired and no retry handler is configured", 306, "DOWNLOAD_FAILED_PACKAGE_OTHER.");
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("User-Agent", "motorola-ota-client");
        linkedHashMap.put("Accept", "*/*");
        String str7 = str;
        OTALogger.d("LibDownloadHandler", "[Downloader] Starting Physical Transfer. URL: ".concat(str7));
        AndroidBackgroundDownloader androidBackgroundDownloader = PlatformActualsKt.b;
        if (androidBackgroundDownloader == null) {
            j.m("Downloader not initialized. Call initializeDownloader first.");
            return;
        }
        long jA2 = Clock.System.a().a();
        this.r = jA2;
        this.s = jA2;
        metaDataB.getClass();
        OTALogger.d("LibDownloadHandler", "OTA_TIMING download started at " + jA2 + " primaryKey=" + str2 + " expectedSize=" + metaDataB.i());
        androidBackgroundDownloader.d(str7, strB, metaDataB.i(), linkedHashMap);
        BuildersKt.c(this.n, null, null, new LibDownloadHandler$transferUpgrade$1(androidBackgroundDownloader, this, null), 3);
    }
}
