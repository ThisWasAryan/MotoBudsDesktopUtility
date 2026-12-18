package com.motorola.otalib.main.Downloader;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.OTALibraryDelegate;
import com.motorola.otalib.common.Environment.AndroidDB;
import com.motorola.otalib.common.Environment.AndroidDB$getDescription$1;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.common.backoff.IncrementalBackoffValueProvider;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.main.LibCussm;
import com.motorola.otalib.main.Settings.LibConfigs;
import com.motorola.otalib.main.Settings.LibSettings;
import com.motorola.otalib.main.checkUpdate.CheckRequestObj;
import com.motorola.otalib.main.checkUpdate.UpdateSessionInfo;
import com.motorola.otalib.platform.AndroidBackgroundDownloader;
import com.motorola.otalib.platform.AndroidKeyValueStorage;
import com.motorola.otalib.platform.DownloadProgress;
import com.motorola.otalib.platform.OTALogger;
import com.motorola.otalib.platform.PlatformActualsKt;
import defpackage.aa;
import defpackage.j;
import defpackage.wa;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.datetime.Clock;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.main.Downloader.LibDownloadHandler$transferUpgrade$1", f = "LibDownloadHandler.kt", l = {299}, m = "invokeSuspend", v = 1)
final class LibDownloadHandler$transferUpgrade$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ AndroidBackgroundDownloader l;
    public final /* synthetic */ LibDownloadHandler m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibDownloadHandler$transferUpgrade$1(AndroidBackgroundDownloader androidBackgroundDownloader, LibDownloadHandler libDownloadHandler, Continuation continuation) {
        super(2, continuation);
        this.l = androidBackgroundDownloader;
        this.m = libDownloadHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LibDownloadHandler$transferUpgrade$1 libDownloadHandler$transferUpgrade$1 = new LibDownloadHandler$transferUpgrade$1(this.l, this.m, continuation);
        libDownloadHandler$transferUpgrade$1.k = obj;
        return libDownloadHandler$transferUpgrade$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LibDownloadHandler$transferUpgrade$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return Unit.a;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        final CoroutineScope coroutineScope = (CoroutineScope) this.k;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.f = -1L;
        MutableStateFlow mutableStateFlow = this.l.c;
        final LibDownloadHandler libDownloadHandler = this.m;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.otalib.main.Downloader.LibDownloadHandler$transferUpgrade$1.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v12 */
            /* JADX WARN: Type inference failed for: r12v19 */
            /* JADX WARN: Type inference failed for: r12v5 */
            /* JADX WARN: Type inference failed for: r12v6, types: [kotlinx.coroutines.CoroutineScope] */
            /* JADX WARN: Type inference failed for: r12v7 */
            /* JADX WARN: Type inference failed for: r12v9 */
            /* JADX WARN: Type inference failed for: r17v1, types: [com.motorola.otalib.platform.DownloadProgress] */
            /* JADX WARN: Type inference failed for: r17v10 */
            /* JADX WARN: Type inference failed for: r17v11 */
            /* JADX WARN: Type inference failed for: r17v12 */
            /* JADX WARN: Type inference failed for: r17v13 */
            /* JADX WARN: Type inference failed for: r17v14 */
            /* JADX WARN: Type inference failed for: r17v15 */
            /* JADX WARN: Type inference failed for: r17v16 */
            /* JADX WARN: Type inference failed for: r17v17 */
            /* JADX WARN: Type inference failed for: r17v18 */
            /* JADX WARN: Type inference failed for: r17v19 */
            /* JADX WARN: Type inference failed for: r17v2 */
            /* JADX WARN: Type inference failed for: r17v20 */
            /* JADX WARN: Type inference failed for: r17v3 */
            /* JADX WARN: Type inference failed for: r17v4 */
            /* JADX WARN: Type inference failed for: r17v5 */
            /* JADX WARN: Type inference failed for: r17v6 */
            /* JADX WARN: Type inference failed for: r17v7 */
            /* JADX WARN: Type inference failed for: r17v8 */
            /* JADX WARN: Type inference failed for: r17v9 */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) throws Throwable {
                long j;
                long bytesDownloaded;
                ?? r17;
                long j2;
                ?? r18;
                ?? r19;
                ?? r110;
                String strJ;
                int i2;
                CancellationException cancellationException;
                CoroutineStart coroutineStart;
                int i3;
                Ref.LongRef longRef2;
                Job jobC;
                String str;
                DownloadProgress downloadProgress = (DownloadProgress) obj2;
                Unit unit = Unit.a;
                CoroutineScope coroutineScope2 = coroutineScope;
                long jA = Clock.System.a().a();
                LibDownloadHandler libDownloadHandler2 = libDownloadHandler;
                long j3 = libDownloadHandler2.r;
                AtomicBoolean atomicBoolean = libDownloadHandler2.p;
                LibCussm libCussm = libDownloadHandler2.b;
                String str2 = libDownloadHandler2.h;
                long j4 = jA - j3;
                if (jA - libDownloadHandler2.s >= 5000 || downloadProgress.getFailed()) {
                    libDownloadHandler2.s = jA;
                    if (j4 > 0) {
                        bytesDownloaded = ((downloadProgress.getBytesDownloaded() * 1000) / j4) / 1024;
                        j = 0;
                    } else {
                        j = 0;
                        bytesDownloaded = 0;
                    }
                    long bytesDownloaded2 = downloadProgress.getBytesDownloaded();
                    long totalBytes = downloadProgress.getTotalBytes();
                    DownloadProgress downloadProgress2 = downloadProgress;
                    boolean failed = downloadProgress2.getFailed();
                    StringBuilder sbI = wa.i(bytesDownloaded2, "OTA_TIMING progress bytesDownloaded=", ", totalBytes=");
                    sbI.append(totalBytes);
                    sbI.append(", elapsedMs=");
                    sbI.append(j4);
                    sbI.append(", throughputKBps=");
                    sbI.append(bytesDownloaded);
                    sbI.append(", failed=");
                    sbI.append(failed);
                    OTALogger.d("LibDownloadHandler", sbI.toString());
                    r17 = downloadProgress2;
                } else {
                    r17 = downloadProgress;
                    j = 0;
                }
                String str3 = "DOWNLOAD_FAILED_PACKAGE_OTHER.";
                if (!r17.getFailed()) {
                    ?? r12 = coroutineScope2;
                    long bytesDownloaded3 = r17.getTotalBytes() > j ? (r17.getBytesDownloaded() * 100) / r17.getTotalBytes() : r17.getPercentage() > 0 ? r17.getPercentage() : j;
                    if (bytesDownloaded3 > j) {
                        Ref.LongRef longRef3 = longRef;
                        j2 = 100;
                        if (bytesDownloaded3 != longRef3.f) {
                            longRef3.f = bytesDownloaded3;
                            OTALibraryDelegate oTALibraryDelegate = libCussm.h;
                            if (oTALibraryDelegate != null) {
                                oTALibraryDelegate.c(bytesDownloaded3);
                            }
                            libDownloadHandler2.d(200, "Downloading", new Double(bytesDownloaded3));
                            OTALogger.d("LibDownloadHandler", "[Downloader] PROGRESS: " + bytesDownloaded3 + "%");
                        }
                    } else {
                        j2 = 100;
                    }
                    if (r17.getTotalBytes() <= j ? !(bytesDownloaded3 >= j2 || r17.getPercentage() >= 100) : !(r17.getBytesDownloaded() >= r17.getTotalBytes() && r17.getBytesDownloaded() > j)) {
                        return unit;
                    }
                    OTALogger.d("LibDownloadHandler", "[Downloader] 100% Complete. Finalizing...");
                    LibSettings libSettings = libDownloadHandler2.o;
                    AndroidDB androidDB = libDownloadHandler2.m;
                    AndroidKeyValueStorage androidKeyValueStorage = libDownloadHandler2.c;
                    long jA2 = Clock.System.a().a() - libDownloadHandler2.r;
                    OTALogger.d("LibDownloadHandler", "[Downloader] Download Successfully Landed in Cache.");
                    OTALogger.d("LibDownloadHandler", "OTA_TIMING download finished elapsedMs=" + jA2 + " primaryKey=" + str2);
                    AndroidBackgroundDownloader androidBackgroundDownloader = PlatformActualsKt.b;
                    if (androidBackgroundDownloader == null) {
                        j.m("Downloader not initialized. Call initializeDownloader first.");
                        return null;
                    }
                    String str4 = androidBackgroundDownloader.d;
                    String strConcat = (str4 == null || StringsKt.B(str4)) ? "DOWNLOAD_SUCCESS" : "DOWNLOAD_SUCCESS_PATH:".concat(str4);
                    OTALogger.d("LibDownloadHandler", "[Downloader] Stored package path: ".concat(str4 == null ? "unknown" : str4));
                    AndroidDB$getDescription$1 androidDB$getDescription$1A = androidDB.a(str2);
                    if (androidDB$getDescription$1A == null || androidDB$getDescription$1A.getState() != ApplicationEnv.PackageState.k) {
                        r18 = r12;
                        libDownloadHandler2.b("Notification received in invalid state", 306, "DOWNLOAD_FAILED_PACKAGE_OTHER.");
                    } else {
                        MetaData metaDataB = androidDB$getDescription$1A.b();
                        String str5 = metaDataB != null ? metaDataB.get_md5Checksum() : null;
                        if (str4 == null || StringsKt.B(str4)) {
                            str4 = libDownloadHandler2.q;
                        }
                        if (str4 == null || StringsKt.B(str4) || str5 == null || StringsKt.B(str5)) {
                            r19 = r12;
                        } else {
                            if (StringsKt.S(str4, "/mock/", false) || StringsKt.m(str4, "otalib_test_files", false)) {
                                r110 = r12;
                                strJ = "d41d8cd98f00b204e9800998ecf8427e";
                            } else {
                                File file = new File(str4);
                                if (file.exists()) {
                                    try {
                                        try {
                                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                                            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 262144);
                                            try {
                                                byte[] bArr = new byte[262144];
                                                r12 = r12;
                                                while (true) {
                                                    int i4 = bufferedInputStream.read(bArr);
                                                    if (i4 <= 0) {
                                                        break;
                                                    }
                                                    r17 = r12;
                                                    try {
                                                        messageDigest.update(bArr, 0, i4);
                                                        r12 = r17;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        Throwable th2 = th;
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th3) {
                                                            CloseableKt.a(bufferedInputStream, th2);
                                                            throw th3;
                                                        }
                                                    }
                                                }
                                                r110 = r12;
                                                bufferedInputStream.close();
                                                byte[] bArrDigest = messageDigest.digest();
                                                bArrDigest.getClass();
                                                strJ = ArraysKt.J(bArrDigest, "", new aa(27), 30);
                                            } catch (Throwable th4) {
                                                th = th4;
                                                r17 = r12;
                                            }
                                        } catch (Exception unused) {
                                            r17 = r12;
                                            strJ = null;
                                            r110 = r17;
                                        }
                                    } catch (Exception unused2) {
                                        strJ = null;
                                        r110 = r17;
                                    }
                                } else {
                                    r17 = r12;
                                    strJ = null;
                                    r110 = r17;
                                }
                            }
                            if (strJ != null) {
                                r19 = r110;
                                if (!strJ.equalsIgnoreCase(str5)) {
                                }
                            }
                            libDownloadHandler2.b("MD5 miss match", 305, "DOWNLOAD_FAILED_PACKAGE_OTHER.");
                            r18 = r110;
                        }
                        libCussm.k(str2);
                        LibConfigs[] libConfigsArr = LibConfigs.f;
                        libSettings.a.remove("otalib.service.update.retry_attempts");
                        LibConfigs[] libConfigsArr2 = LibConfigs.f;
                        libSettings.a.remove("otalib.service.update.exception_retry_attempts");
                        androidKeyValueStorage.remove(libDownloadHandler2.x);
                        androidKeyValueStorage.remove(libDownloadHandler2.z);
                        androidKeyValueStorage.remove(libDownloadHandler2.A);
                        UpdateSessionInfo.INSTANCE.getClass();
                        CheckRequestObj checkRequestObj = UpdateSessionInfo.Companion.b(androidKeyValueStorage, str2).getCheckRequestObj();
                        androidDB.g(str2, (checkRequestObj == null || !checkRequestObj.getForceInstall()) ? ApplicationEnv.PackageState.m : ApplicationEnv.PackageState.l, strConcat);
                        libDownloadHandler2.d(200, "Download complete", Double.valueOf(100.0d));
                        OTALibraryDelegate oTALibraryDelegate2 = libCussm.h;
                        if (oTALibraryDelegate2 != null) {
                            oTALibraryDelegate2.c(j2);
                        }
                        AndroidDB$getDescription$1 androidDB$getDescription$1A2 = libCussm.c.a(str2);
                        if (androidDB$getDescription$1A2 != null) {
                            libCussm.s(str2, androidDB$getDescription$1A2);
                        }
                        atomicBoolean._value = 0;
                        libCussm.u();
                        r18 = r19;
                    }
                    CoroutineScopeKt.b(r18, null);
                    return unit;
                }
                String errorMessage = r17.getErrorMessage();
                if (errorMessage == null) {
                    errorMessage = "Download failed";
                }
                OTALogger.b("LibDownloadHandler", "[Downloader] Download failed for " + str2 + ": " + errorMessage);
                atomicBoolean._value = 0;
                if (StringsKt.m(errorMessage, "disconnected", true) || StringsKt.m(errorMessage, "lost", true) || StringsKt.m(errorMessage, "out of range", true)) {
                    boolean zM = StringsKt.m(errorMessage, "out of range", true);
                    libDownloadHandler2.b("Device disconnected during download: ".concat(errorMessage), zM ? 314 : 313, zM ? "DEVICE_OUT_OF_RANGE." : "NETWORK_DISCONNECTED.");
                    CoroutineScopeKt.b(coroutineScope2, null);
                    return unit;
                }
                if (!libDownloadHandler2.d.a()) {
                    libDownloadHandler.d(201, "No network", null);
                    AndroidDB$getDescription$1 androidDB$getDescription$1A3 = libCussm.c.a(str2);
                    if (androidDB$getDescription$1A3 != null) {
                        libCussm.s(str2, androidDB$getDescription$1A3);
                    }
                    CoroutineScopeKt.b(coroutineScope2, null);
                    return unit;
                }
                if (StringsKt.m(errorMessage, "ENOSPC", true) || StringsKt.m(errorMessage, "no space", true) || StringsKt.m(errorMessage, "out of space", true)) {
                    libDownloadHandler2.b("Not enough free space", 306, "DATA_OUT_OF_SPACE.");
                    CoroutineScopeKt.b(coroutineScope2, null);
                    return unit;
                }
                MatchResult matchResultB = Regex.b(new Regex("\\b(4\\d{2}|5\\d{2})\\b"), errorMessage);
                Integer numD0 = (matchResultB == null || (str = (String) CollectionsKt.B(1, matchResultB.a())) == null) ? null : StringsKt.d0(str);
                if (numD0 != null) {
                    if (libDownloadHandler2.u.contains(numD0)) {
                        if (libDownloadHandler2.c(numD0.intValue(), "HTTP " + numD0 + " during package file download")) {
                            CoroutineScopeKt.b(coroutineScope2, null);
                            return unit;
                        }
                    }
                    int iIntValue = numD0.intValue();
                    if (400 <= iIntValue && iIntValue < 500) {
                        str3 = "DOWNLOAD_FAILED_PACKAGE_4XX.";
                    } else if (500 <= iIntValue && iIntValue < 600) {
                        str3 = "DOWNLOAD_FAILED_5XX.";
                    }
                    libDownloadHandler2.b(errorMessage, 306, str3);
                    CoroutineScopeKt.b(coroutineScope2, null);
                    return unit;
                }
                if (StringsKt.m(errorMessage, "ioexception", true) || StringsKt.m(errorMessage, "timeout", true) || StringsKt.m(errorMessage, "connection", true)) {
                    if (libDownloadHandler2.w == null) {
                        Intrinsics.f("ioExceptionHandler");
                        throw null;
                    }
                    boolean z = ResetSMToGettingDescriptorExceptionHandler.e;
                    i2 = 1;
                    LibDownloadHandler libDownloadHandler3 = libDownloadHandler;
                    if (z) {
                        libDownloadHandler3.d(202, "Retry pending", null);
                        CoroutineScopeKt.b(coroutineScope2, null);
                        return unit;
                    }
                    ResetSMToGettingDescriptorExceptionHandler resetSMToGettingDescriptorExceptionHandler = libDownloadHandler3.w;
                    if (resetSMToGettingDescriptorExceptionHandler == null) {
                        Intrinsics.f("ioExceptionHandler");
                        throw null;
                    }
                    String strConcat2 = "IOException:".concat(errorMessage);
                    String strConcat3 = errorMessage.concat(" during package file download");
                    LibSettings libSettings2 = resetSMToGettingDescriptorExceptionHandler.b;
                    if (StringsKt.m(strConcat2, "IOException", false)) {
                        LibConfigs[] libConfigsArr3 = LibConfigs.f;
                        AndroidKeyValueStorage androidKeyValueStorage2 = libSettings2.a;
                        androidKeyValueStorage2.f(androidKeyValueStorage2.d("otalib.service.update.exception_retry_attempts") + 1, "otalib.service.update.exception_retry_attempts");
                        Ref.LongRef longRef4 = new Ref.LongRef();
                        int iD = libSettings2.a.d("otalib.service.update.exception_retry_attempts");
                        if (iD <= 2) {
                            ResetSMToGettingDescriptorExceptionHandler.e = true;
                            LibConfigs[] libConfigsArr4 = LibConfigs.f;
                            IncrementalBackoffValueProvider incrementalBackoffValueProvider = new IncrementalBackoffValueProvider(libSettings2.a.b("otalib.service.update.backoff_values"));
                            for (int i5 = 0; i5 < iD; i5++) {
                                longRef4.f = incrementalBackoffValueProvider.a();
                            }
                            if (longRef4.f <= j) {
                                longRef4.f = 30L;
                            }
                            Job job = ResetSMToGettingDescriptorExceptionHandler.f;
                            if (job != null) {
                                coroutineStart = null;
                                ((JobSupport) job).i(null);
                            } else {
                                coroutineStart = null;
                            }
                            ContextScope contextScope = ResetSMToGettingDescriptorExceptionHandlerKt.b;
                            if (contextScope != null) {
                                DefaultScheduler defaultScheduler = ResetSMToGettingDescriptorExceptionHandlerKt.a;
                                ResetSMToGettingDescriptorExceptionHandler$handleException$1 resetSMToGettingDescriptorExceptionHandler$handleException$1 = new ResetSMToGettingDescriptorExceptionHandler$handleException$1(longRef4, iD, strConcat3, resetSMToGettingDescriptorExceptionHandler, null);
                                longRef2 = longRef4;
                                i3 = iD;
                                jobC = BuildersKt.c(contextScope, defaultScheduler, coroutineStart, resetSMToGettingDescriptorExceptionHandler$handleException$1, 2);
                            } else {
                                i3 = iD;
                                longRef2 = longRef4;
                                jobC = null;
                            }
                            ResetSMToGettingDescriptorExceptionHandler.f = jobC;
                            OTALogger.a("ResetSMToGettingDescriptorEH", "exception retry. RetryCount = " + i3 + " RetryInterval= " + longRef2.f);
                            libDownloadHandler.d(202, "Retry pending", null);
                            CoroutineScopeKt.b(coroutineScope2, null);
                            return unit;
                        }
                        String str6 = "ResetSMToGettingDescriptorExceptionHandler.handleException,  Aborting the OTA process as exception (" + strConcat3 + ") retries have maxed out,for retryCount : " + iD;
                        OTALogger.d("ResetSMToGettingDescriptorEH", str6);
                        ResetSMToGettingDescriptorExceptionHandler.e = false;
                        resetSMToGettingDescriptorExceptionHandler.c.m(306, resetSMToGettingDescriptorExceptionHandler.a, str6, "DOWNLOAD_FAILED_PACKAGE_EXCEPTION.");
                    }
                    cancellationException = null;
                } else {
                    i2 = 1;
                    cancellationException = null;
                }
                String strConcat4 = "download_interrupt_retry_".concat(str2);
                AndroidKeyValueStorage androidKeyValueStorage3 = libCussm.b;
                int iD2 = androidKeyValueStorage3.d(strConcat4);
                int i6 = i2;
                if (iD2 >= i6) {
                    libDownloadHandler2.b(errorMessage, 306, "DOWNLOAD_FAILED_PACKAGE_OTHER.");
                    CoroutineScopeKt.b(coroutineScope2, cancellationException);
                    return unit;
                }
                androidKeyValueStorage3.f(iD2 + i6, strConcat4);
                libCussm.c.g(str2, ApplicationEnv.PackageState.j, "Retry after interrupted download");
                libCussm.u();
                OTALogger.g("LibDownloadHandler", "[Downloader] Scheduled single retry for interrupted download on ".concat(str2));
                CoroutineScopeKt.b(coroutineScope2, null);
                return unit;
            }
        };
        this.j = 1;
        mutableStateFlow.b(flowCollector, this);
        return coroutineSingletons;
    }
}
