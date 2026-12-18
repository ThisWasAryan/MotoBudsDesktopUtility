package com.motorola.otalib.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.z;
import java.io.File;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.platform.AndroidBackgroundDownloader$startDownload$1", f = "PlatformActuals.kt", l = {233, 253, 256}, m = "invokeSuspend", v = 1)
final class AndroidBackgroundDownloader$startDownload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public File j;
    public long k;
    public int l;
    public final /* synthetic */ File m;
    public final /* synthetic */ AndroidBackgroundDownloader n;
    public final /* synthetic */ long o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ long q;
    public final /* synthetic */ String r;
    public final /* synthetic */ Map s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidBackgroundDownloader$startDownload$1(File file, AndroidBackgroundDownloader androidBackgroundDownloader, long j, boolean z, long j2, String str, Map map, Continuation continuation) {
        super(2, continuation);
        this.m = file;
        this.n = androidBackgroundDownloader;
        this.o = j;
        this.p = z;
        this.q = j2;
        this.r = str;
        this.s = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AndroidBackgroundDownloader$startDownload$1(this.m, this.n, this.o, this.p, this.q, this.r, this.s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidBackgroundDownloader$startDownload$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:131:0x023b A[Catch: all -> 0x01f4, TRY_LEAVE, TryCatch #14 {all -> 0x01f4, blocks: (B:129:0x0237, B:131:0x023b, B:134:0x0246, B:136:0x025b, B:139:0x0263, B:152:0x0295, B:141:0x026b, B:143:0x026f, B:145:0x0275, B:148:0x0285, B:149:0x028c, B:102:0x01d9, B:104:0x01ee, B:114:0x0204, B:120:0x0214), top: B:163:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0246 A[Catch: all -> 0x01f4, TRY_ENTER, TryCatch #14 {all -> 0x01f4, blocks: (B:129:0x0237, B:131:0x023b, B:134:0x0246, B:136:0x025b, B:139:0x0263, B:152:0x0295, B:141:0x026b, B:143:0x026f, B:145:0x0275, B:148:0x0285, B:149:0x028c, B:102:0x01d9, B:104:0x01ee, B:114:0x0204, B:120:0x0214), top: B:163:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:136:0x025b A[Catch: all -> 0x01f4, TryCatch #14 {all -> 0x01f4, blocks: (B:129:0x0237, B:131:0x023b, B:134:0x0246, B:136:0x025b, B:139:0x0263, B:152:0x0295, B:141:0x026b, B:143:0x026f, B:145:0x0275, B:148:0x0285, B:149:0x028c, B:102:0x01d9, B:104:0x01ee, B:114:0x0204, B:120:0x0214), top: B:163:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0261  */
    /* JADX WARN: Code duplicated, block: B:141:0x026b A[Catch: all -> 0x01f4, TryCatch #14 {all -> 0x01f4, blocks: (B:129:0x0237, B:131:0x023b, B:134:0x0246, B:136:0x025b, B:139:0x0263, B:152:0x0295, B:141:0x026b, B:143:0x026f, B:145:0x0275, B:148:0x0285, B:149:0x028c, B:102:0x01d9, B:104:0x01ee, B:114:0x0204, B:120:0x0214), top: B:163:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:143:0x026f A[Catch: all -> 0x01f4, TryCatch #14 {all -> 0x01f4, blocks: (B:129:0x0237, B:131:0x023b, B:134:0x0246, B:136:0x025b, B:139:0x0263, B:152:0x0295, B:141:0x026b, B:143:0x026f, B:145:0x0275, B:148:0x0285, B:149:0x028c, B:102:0x01d9, B:104:0x01ee, B:114:0x0204, B:120:0x0214), top: B:163:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0275 A[Catch: all -> 0x01f4, TryCatch #14 {all -> 0x01f4, blocks: (B:129:0x0237, B:131:0x023b, B:134:0x0246, B:136:0x025b, B:139:0x0263, B:152:0x0295, B:141:0x026b, B:143:0x026f, B:145:0x0275, B:148:0x0285, B:149:0x028c, B:102:0x01d9, B:104:0x01ee, B:114:0x0204, B:120:0x0214), top: B:163:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:149:0x028c A[Catch: all -> 0x01f4, TryCatch #14 {all -> 0x01f4, blocks: (B:129:0x0237, B:131:0x023b, B:134:0x0246, B:136:0x025b, B:139:0x0263, B:152:0x0295, B:141:0x026b, B:143:0x026f, B:145:0x0275, B:148:0x0285, B:149:0x028c, B:102:0x01d9, B:104:0x01ee, B:114:0x0204, B:120:0x0214), top: B:163:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0292  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a8 A[Catch: all -> 0x002d, Exception -> 0x01d1, TryCatch #7 {all -> 0x002d, blocks: (B:9:0x0029, B:21:0x004a, B:62:0x0127, B:64:0x0130, B:66:0x0133, B:67:0x013a, B:69:0x0141, B:94:0x01a4, B:96:0x01a8, B:98:0x01cb, B:27:0x0075, B:29:0x007d, B:30:0x0080, B:32:0x0089, B:34:0x008d, B:36:0x0093, B:44:0x00af, B:46:0x00c7, B:47:0x00e3, B:49:0x00ef, B:51:0x00fe, B:53:0x0113, B:55:0x0118), top: B:163:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01cb A[Catch: all -> 0x002d, Exception -> 0x01d1, TRY_LEAVE, TryCatch #7 {all -> 0x002d, blocks: (B:9:0x0029, B:21:0x004a, B:62:0x0127, B:64:0x0130, B:66:0x0133, B:67:0x013a, B:69:0x0141, B:94:0x01a4, B:96:0x01a8, B:98:0x01cb, B:27:0x0075, B:29:0x007d, B:30:0x0080, B:32:0x0089, B:34:0x008d, B:36:0x0093, B:44:0x00af, B:46:0x00c7, B:47:0x00e3, B:49:0x00ef, B:51:0x00fe, B:53:0x0113, B:55:0x0118), top: B:163:0x001f }] */
    /* JADX WARN: Instruction removed from duplicated block: B:134:0x0246, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x01a8, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        String str2;
        String str3;
        Object obj2;
        String message;
        String message2;
        String message3;
        Object obj3;
        String str4;
        long jCurrentTimeMillis;
        File file;
        int i;
        CoroutineSingletons coroutineSingletons;
        Map map;
        String str5;
        int i2;
        long j;
        File file2;
        Unit unit;
        Unit unit2;
        Map map2;
        Map map3;
        int i3;
        String str6;
        long j2;
        Unit unit3;
        long j3 = this.q;
        AndroidBackgroundDownloader androidBackgroundDownloader = this.n;
        CopyOnWriteArrayList copyOnWriteArrayList = androidBackgroundDownloader.f;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f;
        int i4 = this.l;
        Map map4 = this.s;
        File file3 = null;
        String str7 = "Downloader";
        Unit unit4 = Unit.a;
        try {
            try {
                try {
                    try {
                        if (i4 == 0) {
                            ResultKt.b(obj);
                            File file4 = this.m;
                            File parentFile = file4.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            androidBackgroundDownloader.d = file4.getAbsolutePath();
                            str4 = "Parallel Range failed (";
                            try {
                                long j4 = this.o;
                                str = "Download failed: ";
                                try {
                                    boolean z = this.p;
                                    str2 = "IOException: ";
                                    str3 = "timeout: ";
                                    try {
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                        int iA = DownloadTuning.a(j3);
                                        if (!z && j4 == 0 && j3 >= 10485760 && iA > 1) {
                                            AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$1 = AndroidBackgroundDownloader.g;
                                            Lazy lazy = AndroidBackgroundDownloader.i;
                                            if (AndroidParallelRangeDownloader.a((OkHttpClient) lazy.getValue(), this.r, map4, copyOnWriteArrayList)) {
                                                OTALogger.d("Downloader", "OTA_TIMING parallel Range initialWorkers=" + iA + " maxWorkers=16 size=" + j3 + " protocol=HTTP_1_1 adaptiveRamp=true");
                                                try {
                                                    OkHttpClient okHttpClient = (OkHttpClient) lazy.getValue();
                                                    String str8 = this.r;
                                                    try {
                                                        long j5 = this.q;
                                                        z zVar = new z(1, androidBackgroundDownloader);
                                                        this.j = file4;
                                                        this.k = jCurrentTimeMillis;
                                                        this.l = 1;
                                                        try {
                                                            str5 = "Downloader";
                                                            unit4 = unit4;
                                                            Map map5 = map4;
                                                            i2 = 2;
                                                            try {
                                                                AndroidParallelRangeDownloader$download$2 androidParallelRangeDownloader$download$2 = new AndroidParallelRangeDownloader$download$2(j5, file4, zVar, str8, map5, okHttpClient, copyOnWriteArrayList, null);
                                                                file = file4;
                                                                try {
                                                                    Object objC = CoroutineScopeKt.c(androidParallelRangeDownloader$download$2, this);
                                                                    if (objC != coroutineSingletons2) {
                                                                        objC = unit4;
                                                                    }
                                                                    if (objC == coroutineSingletons2) {
                                                                        return coroutineSingletons2;
                                                                    }
                                                                    j = jCurrentTimeMillis;
                                                                    file2 = file;
                                                                    map3 = map5;
                                                                    long length = file2.length();
                                                                    i3 = i2;
                                                                    str6 = str5;
                                                                    j2 = j;
                                                                    long j6 = this.q;
                                                                    String absolutePath = file2.getAbsolutePath();
                                                                    absolutePath.getClass();
                                                                    AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$2 = AndroidBackgroundDownloader.g;
                                                                    coroutineSingletons = coroutineSingletons2;
                                                                    androidBackgroundDownloader.c(j2, length, j6, absolutePath);
                                                                    unit3 = unit4;
                                                                    androidBackgroundDownloader = androidBackgroundDownloader;
                                                                } catch (Exception e) {
                                                                    e = e;
                                                                    str7 = str5;
                                                                    coroutineSingletons = coroutineSingletons2;
                                                                    str4 = str4;
                                                                    str = str;
                                                                    i = 2;
                                                                    map2 = map5;
                                                                    file3 = null;
                                                                    map = map2;
                                                                    if (!(e instanceof CancellationException)) {
                                                                        throw e;
                                                                    }
                                                                    OTALogger.g(str7, str4 + e.getMessage() + "); falling back to single stream");
                                                                    AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$3 = AndroidBackgroundDownloader.g;
                                                                    androidBackgroundDownloader.b();
                                                                    if (file.exists()) {
                                                                        file.delete();
                                                                    }
                                                                    unit = unit4;
                                                                    androidBackgroundDownloader = androidBackgroundDownloader;
                                                                    String str9 = this.r;
                                                                    long j7 = this.q;
                                                                    this.j = file3;
                                                                    this.l = i;
                                                                    unit2 = unit;
                                                                    AndroidBackgroundDownloader.a(androidBackgroundDownloader, str9, file, j7, map, 0L, false, jCurrentTimeMillis, this);
                                                                    unit3 = unit2;
                                                                    if (unit2 == coroutineSingletons) {
                                                                        return coroutineSingletons;
                                                                    }
                                                                    AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$4 = AndroidBackgroundDownloader.g;
                                                                    obj3 = unit3;
                                                                    androidBackgroundDownloader.b();
                                                                    return obj3;
                                                                    if (e instanceof CancellationException) {
                                                                        OTALogger.d(str7, "Download coroutine cancelled");
                                                                        AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$5 = AndroidBackgroundDownloader.g;
                                                                        androidBackgroundDownloader.b();
                                                                        return obj2;
                                                                    }
                                                                    OTALogger.b(str7, str + e);
                                                                    if (e instanceof SocketTimeoutException) {
                                                                        message3 = e.getMessage();
                                                                        if (message3 == null) {
                                                                            message3 = "socket timed out";
                                                                        }
                                                                        message = str3.concat(message3);
                                                                    } else if (e instanceof IOException) {
                                                                        message2 = e.getMessage();
                                                                        if (message2 == null) {
                                                                            message2 = "IO error";
                                                                        }
                                                                        message = str2.concat(message2);
                                                                    } else {
                                                                        message = e.getMessage();
                                                                        if (message == null) {
                                                                            message = "Download failed";
                                                                        }
                                                                    }
                                                                    androidBackgroundDownloader.c.setValue(new DownloadProgress(0L, this.q, 0, true, message, 4, (DefaultConstructorMarker) null));
                                                                    e.printStackTrace();
                                                                    obj3 = obj2;
                                                                    androidBackgroundDownloader.b();
                                                                    return obj3;
                                                                }
                                                            } catch (Exception e2) {
                                                                e = e2;
                                                                file = file4;
                                                            }
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            map = map4;
                                                            coroutineSingletons = coroutineSingletons2;
                                                            file = file4;
                                                            file3 = null;
                                                            str4 = str4;
                                                            str = str;
                                                            str7 = "Downloader";
                                                            unit4 = unit4;
                                                            i = 2;
                                                            if (!(e instanceof CancellationException)) {
                                                                throw e;
                                                            }
                                                            OTALogger.g(str7, str4 + e.getMessage() + "); falling back to single stream");
                                                            AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$6 = AndroidBackgroundDownloader.g;
                                                            androidBackgroundDownloader.b();
                                                            if (file.exists()) {
                                                                file.delete();
                                                            }
                                                            unit = unit4;
                                                            androidBackgroundDownloader = androidBackgroundDownloader;
                                                            String str10 = this.r;
                                                            long j8 = this.q;
                                                            this.j = file3;
                                                            this.l = i;
                                                            unit2 = unit;
                                                            AndroidBackgroundDownloader.a(androidBackgroundDownloader, str10, file, j8, map, 0L, false, jCurrentTimeMillis, this);
                                                            unit3 = unit2;
                                                            if (unit2 == coroutineSingletons) {
                                                                return coroutineSingletons;
                                                            }
                                                            if (e instanceof CancellationException) {
                                                                OTALogger.d(str7, "Download coroutine cancelled");
                                                                AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$7 = AndroidBackgroundDownloader.g;
                                                                androidBackgroundDownloader.b();
                                                                return obj2;
                                                            }
                                                            OTALogger.b(str7, str + e);
                                                            if (e instanceof SocketTimeoutException) {
                                                                message3 = e.getMessage();
                                                                if (message3 == null) {
                                                                    message3 = "socket timed out";
                                                                }
                                                                message = str3.concat(message3);
                                                            } else if (e instanceof IOException) {
                                                                message2 = e.getMessage();
                                                                if (message2 == null) {
                                                                    message2 = "IO error";
                                                                }
                                                                message = str2.concat(message2);
                                                            } else {
                                                                message = e.getMessage();
                                                                if (message == null) {
                                                                    message = "Download failed";
                                                                }
                                                            }
                                                            androidBackgroundDownloader.c.setValue(new DownloadProgress(0L, this.q, 0, true, message, 4, (DefaultConstructorMarker) null));
                                                            e.printStackTrace();
                                                            obj3 = obj2;
                                                            androidBackgroundDownloader.b();
                                                            return obj3;
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        str7 = "Downloader";
                                                        unit4 = unit4;
                                                        coroutineSingletons = coroutineSingletons2;
                                                        file = file4;
                                                        map = map4;
                                                        i = 2;
                                                        file3 = null;
                                                        str4 = str4;
                                                        str = str;
                                                    }
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    file = file4;
                                                    i = 2;
                                                    str4 = str4;
                                                    str = str;
                                                    coroutineSingletons = coroutineSingletons2;
                                                    map = map4;
                                                    if (!(e instanceof CancellationException)) {
                                                        throw e;
                                                    }
                                                    OTALogger.g(str7, str4 + e.getMessage() + "); falling back to single stream");
                                                    AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$8 = AndroidBackgroundDownloader.g;
                                                    androidBackgroundDownloader.b();
                                                    if (file.exists()) {
                                                        file.delete();
                                                    }
                                                    unit = unit4;
                                                    androidBackgroundDownloader = androidBackgroundDownloader;
                                                    String str11 = this.r;
                                                    long j9 = this.q;
                                                    this.j = file3;
                                                    this.l = i;
                                                    unit2 = unit;
                                                    AndroidBackgroundDownloader.a(androidBackgroundDownloader, str11, file, j9, map, 0L, false, jCurrentTimeMillis, this);
                                                    unit3 = unit2;
                                                    if (unit2 == coroutineSingletons) {
                                                        return coroutineSingletons;
                                                    }
                                                    AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$9 = AndroidBackgroundDownloader.g;
                                                    obj3 = unit3;
                                                    androidBackgroundDownloader.b();
                                                    return obj3;
                                                    if (e instanceof CancellationException) {
                                                        OTALogger.d(str7, "Download coroutine cancelled");
                                                        AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$10 = AndroidBackgroundDownloader.g;
                                                        androidBackgroundDownloader.b();
                                                        return obj2;
                                                    }
                                                    OTALogger.b(str7, str + e);
                                                    if (e instanceof SocketTimeoutException) {
                                                        message3 = e.getMessage();
                                                        if (message3 == null) {
                                                            message3 = "socket timed out";
                                                        }
                                                        message = str3.concat(message3);
                                                    } else if (e instanceof IOException) {
                                                        message2 = e.getMessage();
                                                        if (message2 == null) {
                                                            message2 = "IO error";
                                                        }
                                                        message = str2.concat(message2);
                                                    } else {
                                                        message = e.getMessage();
                                                        if (message == null) {
                                                            message = "Download failed";
                                                        }
                                                    }
                                                    androidBackgroundDownloader.c.setValue(new DownloadProgress(0L, this.q, 0, true, message, 4, (DefaultConstructorMarker) null));
                                                    e.printStackTrace();
                                                    obj3 = obj2;
                                                    androidBackgroundDownloader.b();
                                                    return obj3;
                                                }
                                            }
                                        }
                                        Unit unit5 = unit4;
                                        String str12 = this.r;
                                        long j10 = this.q;
                                        this.l = 3;
                                        AndroidBackgroundDownloader.a(androidBackgroundDownloader, str12, file4, j10, map4, j4, z, jCurrentTimeMillis, this);
                                        unit3 = unit5;
                                        if (unit5 == coroutineSingletons2) {
                                            return coroutineSingletons2;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        androidBackgroundDownloader = androidBackgroundDownloader;
                                        obj2 = unit4;
                                        if (e instanceof CancellationException) {
                                            OTALogger.d(str7, "Download coroutine cancelled");
                                            AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$11 = AndroidBackgroundDownloader.g;
                                            androidBackgroundDownloader.b();
                                            return obj2;
                                        }
                                        OTALogger.b(str7, str + e);
                                        if (e instanceof SocketTimeoutException) {
                                            message3 = e.getMessage();
                                            if (message3 == null) {
                                                message3 = "socket timed out";
                                            }
                                            message = str3.concat(message3);
                                        } else if (e instanceof IOException) {
                                            message2 = e.getMessage();
                                            if (message2 == null) {
                                                message2 = "IO error";
                                            }
                                            message = str2.concat(message2);
                                        } else {
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = "Download failed";
                                            }
                                        }
                                        androidBackgroundDownloader.c.setValue(new DownloadProgress(0L, this.q, 0, true, message, 4, (DefaultConstructorMarker) null));
                                        e.printStackTrace();
                                        obj3 = obj2;
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    str2 = "IOException: ";
                                    str3 = "timeout: ";
                                    obj2 = unit4;
                                    if (e instanceof CancellationException) {
                                        OTALogger.d(str7, "Download coroutine cancelled");
                                        AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$12 = AndroidBackgroundDownloader.g;
                                        androidBackgroundDownloader.b();
                                        return obj2;
                                    }
                                    OTALogger.b(str7, str + e);
                                    if (e instanceof SocketTimeoutException) {
                                        message3 = e.getMessage();
                                        if (message3 == null) {
                                            message3 = "socket timed out";
                                        }
                                        message = str3.concat(message3);
                                    } else if (e instanceof IOException) {
                                        message2 = e.getMessage();
                                        if (message2 == null && (message2 = Reflection.a(e.getClass()).j()) == null) {
                                            message2 = "IO error";
                                        }
                                        message = str2.concat(message2);
                                    } else {
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = "Download failed";
                                        }
                                    }
                                    androidBackgroundDownloader.c.setValue(new DownloadProgress(0L, this.q, 0, true, message, 4, (DefaultConstructorMarker) null));
                                    e.printStackTrace();
                                    obj3 = obj2;
                                    androidBackgroundDownloader.b();
                                    return obj3;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                str = "Download failed: ";
                            }
                        } else if (i4 == 1) {
                            j = this.k;
                            File file5 = this.j;
                            try {
                                ResultKt.b(obj);
                                str = "Download failed: ";
                                str4 = "Parallel Range failed (";
                                str2 = "IOException: ";
                                str3 = "timeout: ";
                                map3 = map4;
                                str5 = "Downloader";
                                file2 = file5;
                                i2 = 2;
                                unit4 = unit4;
                                try {
                                    long length2 = file2.length();
                                    i3 = i2;
                                    str6 = str5;
                                    j2 = j;
                                    try {
                                        long j11 = this.q;
                                        try {
                                            String absolutePath2 = file2.getAbsolutePath();
                                            absolutePath2.getClass();
                                            try {
                                                AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$13 = AndroidBackgroundDownloader.g;
                                                coroutineSingletons = coroutineSingletons2;
                                                try {
                                                    androidBackgroundDownloader.c(j2, length2, j11, absolutePath2);
                                                    unit3 = unit4;
                                                    androidBackgroundDownloader = androidBackgroundDownloader;
                                                } catch (Exception e9) {
                                                    e = e9;
                                                    file = file2;
                                                    str7 = str6;
                                                    jCurrentTimeMillis = j2;
                                                    i = i3;
                                                    map2 = map3;
                                                    file3 = null;
                                                    map = map2;
                                                    try {
                                                        if (!(e instanceof CancellationException)) {
                                                            throw e;
                                                        }
                                                        OTALogger.g(str7, str4 + e.getMessage() + "); falling back to single stream");
                                                        AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$14 = AndroidBackgroundDownloader.g;
                                                        androidBackgroundDownloader.b();
                                                        if (file.exists()) {
                                                            file.delete();
                                                        }
                                                        unit = unit4;
                                                        androidBackgroundDownloader = androidBackgroundDownloader;
                                                        try {
                                                            String str13 = this.r;
                                                            long j12 = this.q;
                                                            this.j = file3;
                                                            this.l = i;
                                                            unit2 = unit;
                                                            AndroidBackgroundDownloader.a(androidBackgroundDownloader, str13, file, j12, map, 0L, false, jCurrentTimeMillis, this);
                                                            unit3 = unit2;
                                                            if (unit2 == coroutineSingletons) {
                                                                return coroutineSingletons;
                                                            }
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            str7 = str7;
                                                            str = str;
                                                            obj2 = unit;
                                                            if (e instanceof CancellationException) {
                                                                OTALogger.d(str7, "Download coroutine cancelled");
                                                                AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$15 = AndroidBackgroundDownloader.g;
                                                                androidBackgroundDownloader.b();
                                                                return obj2;
                                                            }
                                                            OTALogger.b(str7, str + e);
                                                            if (e instanceof SocketTimeoutException) {
                                                                message3 = e.getMessage();
                                                                if (message3 == null) {
                                                                    message3 = "socket timed out";
                                                                }
                                                                message = str3.concat(message3);
                                                            } else if (e instanceof IOException) {
                                                                message2 = e.getMessage();
                                                                if (message2 == null) {
                                                                    message2 = "IO error";
                                                                }
                                                                message = str2.concat(message2);
                                                            } else {
                                                                message = e.getMessage();
                                                                if (message == null) {
                                                                    message = "Download failed";
                                                                }
                                                            }
                                                            androidBackgroundDownloader.c.setValue(new DownloadProgress(0L, this.q, 0, true, message, 4, (DefaultConstructorMarker) null));
                                                            e.printStackTrace();
                                                            obj3 = obj2;
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        str7 = str7;
                                                        str = str;
                                                        obj2 = unit4;
                                                        androidBackgroundDownloader = androidBackgroundDownloader;
                                                    }
                                                    if (e instanceof CancellationException) {
                                                        OTALogger.d(str7, "Download coroutine cancelled");
                                                        AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$16 = AndroidBackgroundDownloader.g;
                                                        androidBackgroundDownloader.b();
                                                        return obj2;
                                                    }
                                                    OTALogger.b(str7, str + e);
                                                    if (e instanceof SocketTimeoutException) {
                                                        message3 = e.getMessage();
                                                        if (message3 == null) {
                                                            message3 = "socket timed out";
                                                        }
                                                        message = str3.concat(message3);
                                                    } else if (e instanceof IOException) {
                                                        message2 = e.getMessage();
                                                        if (message2 == null) {
                                                            message2 = "IO error";
                                                        }
                                                        message = str2.concat(message2);
                                                    } else {
                                                        message = e.getMessage();
                                                        if (message == null) {
                                                            message = "Download failed";
                                                        }
                                                    }
                                                    androidBackgroundDownloader.c.setValue(new DownloadProgress(0L, this.q, 0, true, message, 4, (DefaultConstructorMarker) null));
                                                    e.printStackTrace();
                                                    obj3 = obj2;
                                                    androidBackgroundDownloader.b();
                                                    return obj3;
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                coroutineSingletons = coroutineSingletons2;
                                                file = file2;
                                                str7 = str6;
                                                jCurrentTimeMillis = j2;
                                                i = i3;
                                                map2 = map3;
                                                file3 = null;
                                                map = map2;
                                                if (!(e instanceof CancellationException)) {
                                                    throw e;
                                                }
                                                OTALogger.g(str7, str4 + e.getMessage() + "); falling back to single stream");
                                                AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$17 = AndroidBackgroundDownloader.g;
                                                androidBackgroundDownloader.b();
                                                if (file.exists()) {
                                                    file.delete();
                                                }
                                                unit = unit4;
                                                androidBackgroundDownloader = androidBackgroundDownloader;
                                                String str14 = this.r;
                                                long j13 = this.q;
                                                this.j = file3;
                                                this.l = i;
                                                unit2 = unit;
                                                AndroidBackgroundDownloader.a(androidBackgroundDownloader, str14, file, j13, map, 0L, false, jCurrentTimeMillis, this);
                                                unit3 = unit2;
                                                if (unit2 == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                                AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$18 = AndroidBackgroundDownloader.g;
                                                obj3 = unit3;
                                                androidBackgroundDownloader.b();
                                                return obj3;
                                                if (e instanceof CancellationException) {
                                                    OTALogger.d(str7, "Download coroutine cancelled");
                                                    AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$19 = AndroidBackgroundDownloader.g;
                                                    androidBackgroundDownloader.b();
                                                    return obj2;
                                                }
                                                OTALogger.b(str7, str + e);
                                                if (e instanceof SocketTimeoutException) {
                                                    message3 = e.getMessage();
                                                    if (message3 == null) {
                                                        message3 = "socket timed out";
                                                    }
                                                    message = str3.concat(message3);
                                                } else if (e instanceof IOException) {
                                                    message2 = e.getMessage();
                                                    if (message2 == null) {
                                                        message2 = "IO error";
                                                    }
                                                    message = str2.concat(message2);
                                                } else {
                                                    message = e.getMessage();
                                                    if (message == null) {
                                                        message = "Download failed";
                                                    }
                                                }
                                                androidBackgroundDownloader.c.setValue(new DownloadProgress(0L, this.q, 0, true, message, 4, (DefaultConstructorMarker) null));
                                                e.printStackTrace();
                                                obj3 = obj2;
                                                androidBackgroundDownloader.b();
                                                return obj3;
                                            }
                                        } catch (Exception e13) {
                                            e = e13;
                                            coroutineSingletons = coroutineSingletons2;
                                        }
                                    } catch (Exception e14) {
                                        e = e14;
                                        coroutineSingletons = coroutineSingletons2;
                                    }
                                } catch (Exception e15) {
                                    e = e15;
                                    i3 = i2;
                                    str6 = str5;
                                    coroutineSingletons = coroutineSingletons2;
                                    j2 = j;
                                }
                            } catch (Exception e16) {
                                e = e16;
                                str2 = "IOException: ";
                                str3 = "timeout: ";
                                str = "Download failed: ";
                                str4 = "Parallel Range failed (";
                                jCurrentTimeMillis = j;
                                i = 2;
                                file = file5;
                                coroutineSingletons = coroutineSingletons2;
                                map = map4;
                                if (!(e instanceof CancellationException)) {
                                    throw e;
                                }
                                OTALogger.g(str7, str4 + e.getMessage() + "); falling back to single stream");
                                AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$110 = AndroidBackgroundDownloader.g;
                                androidBackgroundDownloader.b();
                                if (file.exists()) {
                                    file.delete();
                                }
                                unit = unit4;
                                androidBackgroundDownloader = androidBackgroundDownloader;
                                String str15 = this.r;
                                long j14 = this.q;
                                this.j = file3;
                                this.l = i;
                                unit2 = unit;
                                AndroidBackgroundDownloader.a(androidBackgroundDownloader, str15, file, j14, map, 0L, false, jCurrentTimeMillis, this);
                                unit3 = unit2;
                                if (unit2 == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                if (e instanceof CancellationException) {
                                    OTALogger.d(str7, "Download coroutine cancelled");
                                    AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$111 = AndroidBackgroundDownloader.g;
                                    androidBackgroundDownloader.b();
                                    return obj2;
                                }
                                OTALogger.b(str7, str + e);
                                if (e instanceof SocketTimeoutException) {
                                    message3 = e.getMessage();
                                    if (message3 == null) {
                                        message3 = "socket timed out";
                                    }
                                    message = str3.concat(message3);
                                } else if (e instanceof IOException) {
                                    message2 = e.getMessage();
                                    if (message2 == null) {
                                        message2 = "IO error";
                                    }
                                    message = str2.concat(message2);
                                } else {
                                    message = e.getMessage();
                                    if (message == null) {
                                        message = "Download failed";
                                    }
                                }
                                androidBackgroundDownloader.c.setValue(new DownloadProgress(0L, this.q, 0, true, message, 4, (DefaultConstructorMarker) null));
                                e.printStackTrace();
                                obj3 = obj2;
                                androidBackgroundDownloader.b();
                                return obj3;
                            }
                        } else {
                            if (i4 != 2 && i4 != 3) {
                                j.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.b(obj);
                            androidBackgroundDownloader = androidBackgroundDownloader;
                            unit3 = unit4;
                        }
                        AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$112 = AndroidBackgroundDownloader.g;
                        obj3 = unit3;
                    } catch (Exception e17) {
                        e = e17;
                        obj2 = map4;
                    }
                } catch (Throwable th) {
                    th = th;
                    AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$20 = AndroidBackgroundDownloader.g;
                    androidBackgroundDownloader.b();
                    throw th;
                }
            } catch (Exception e18) {
                e = e18;
                str = "Download failed: ";
            }
            androidBackgroundDownloader.b();
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$21 = AndroidBackgroundDownloader.g;
            androidBackgroundDownloader.b();
            throw th;
        }
    }
}
