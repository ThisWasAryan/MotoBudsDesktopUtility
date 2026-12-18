package com.motorola.otalib.platform;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.g;
import defpackage.wa;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.RealCall;
import okio.Buffer;
import okio.BufferedSource;
import okio.Okio;
import okio.RealBufferedSink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/platform/AndroidBackgroundDownloader;", "Lcom/motorola/otalib/platform/BackgroundDownloader;", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidBackgroundDownloader implements BackgroundDownloader {
    public static final AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 g = new SocketFactory() { // from class: com.motorola.otalib.platform.AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1
        public final SocketFactory a = SocketFactory.getDefault();

        public static void a(Socket socket) {
            try {
                socket.setReceiveBufferSize(2097152);
                socket.setSendBufferSize(2097152);
                socket.setTcpNoDelay(true);
            } catch (Throwable th) {
                new Result.Failure(th);
            }
        }

        @Override // javax.net.SocketFactory
        public final Socket createSocket() throws IOException {
            Socket socketCreateSocket = this.a.createSocket();
            socketCreateSocket.getClass();
            a(socketCreateSocket);
            return socketCreateSocket;
        }

        @Override // javax.net.SocketFactory
        public final Socket createSocket(String str, int i2) throws IOException {
            Socket socketCreateSocket = this.a.createSocket(str, i2);
            socketCreateSocket.getClass();
            a(socketCreateSocket);
            return socketCreateSocket;
        }

        @Override // javax.net.SocketFactory
        public final Socket createSocket(String str, int i2, InetAddress inetAddress, int i3) throws IOException {
            Socket socketCreateSocket = this.a.createSocket(str, i2, inetAddress, i3);
            socketCreateSocket.getClass();
            a(socketCreateSocket);
            return socketCreateSocket;
        }

        @Override // javax.net.SocketFactory
        public final Socket createSocket(InetAddress inetAddress, int i2) throws IOException {
            Socket socketCreateSocket = this.a.createSocket(inetAddress, i2);
            socketCreateSocket.getClass();
            a(socketCreateSocket);
            return socketCreateSocket;
        }

        @Override // javax.net.SocketFactory
        public final Socket createSocket(InetAddress inetAddress, int i2, InetAddress inetAddress2, int i3) throws IOException {
            Socket socketCreateSocket = this.a.createSocket(inetAddress, i2, inetAddress2, i3);
            socketCreateSocket.getClass();
            a(socketCreateSocket);
            return socketCreateSocket;
        }
    };
    public static final Lazy h = LazyKt.b(new g(1));
    public static final Lazy i = LazyKt.b(new g(2));
    public final Context a;
    public final ContextScope b;
    public final MutableStateFlow c;
    public String d;
    public Job e;
    public final CopyOnWriteArrayList f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/otalib/platform/AndroidBackgroundDownloader$Companion;", "", "com/motorola/otalib/platform/AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1", "largeBufferSocketFactory", "Lcom/motorola/otalib/platform/AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final OkHttpClient a(boolean z) {
            AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$1 = AndroidBackgroundDownloader.g;
            Dispatcher dispatcher = new Dispatcher();
            synchronized (dispatcher) {
            }
            Dispatcher.c(dispatcher, null, null, null, 7);
            synchronized (dispatcher) {
                dispatcher.a = 32;
            }
            Dispatcher.c(dispatcher, null, null, null, 7);
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.a = dispatcher;
            builder.b = new ConnectionPool(32);
            AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$2 = AndroidBackgroundDownloader.g;
            androidBackgroundDownloader$Companion$largeBufferSocketFactory$2.getClass();
            if (!androidBackgroundDownloader$Companion$largeBufferSocketFactory$2.equals(builder.o)) {
                builder.B = null;
            }
            builder.o = androidBackgroundDownloader$Companion$largeBufferSocketFactory$2;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            timeUnit.getClass();
            builder.w = _UtilJvmKt.b(30L, timeUnit);
            builder.x = _UtilJvmKt.b(120L, timeUnit);
            builder.y = _UtilJvmKt.b(120L, timeUnit);
            builder.f = true;
            if (z) {
                builder.a(CollectionsKt.G(Protocol.HTTP_1_1));
            }
            return new OkHttpClient(builder);
        }
    }

    public AndroidBackgroundDownloader(Context context) {
        this.a = context;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        CompletableJob completableJobB = SupervisorKt.b();
        defaultIoScheduler.getClass();
        this.b = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, completableJobB));
        this.c = StateFlowKt.a(new DownloadProgress(0L, 0L, 0, false, (String) null, 28, (DefaultConstructorMarker) null));
        this.f = new CopyOnWriteArrayList();
    }

    public static final void a(AndroidBackgroundDownloader androidBackgroundDownloader, String str, File file, long j, Map map, long j2, boolean z, long j3, Continuation continuation) throws IOException {
        long j4;
        MutableStateFlow mutableStateFlow = androidBackgroundDownloader.c;
        Request.Builder builder = new Request.Builder();
        builder.c(str);
        builder.a("Connection", "Keep-Alive");
        builder.a("Accept-Encoding", "identity");
        CacheControl.Builder builder2 = new CacheControl.Builder();
        builder2.b = true;
        String string = builder2.a().toString();
        if (string.length() == 0) {
            builder.c.b("Cache-Control");
        } else {
            builder.a("Cache-Control", string);
        }
        for (Map.Entry entry : map.entrySet()) {
            builder.a((String) entry.getKey(), (String) entry.getValue());
        }
        if (z) {
            j4 = j2;
            builder.a("Range", wa.f(j4, "bytes=", "-"));
        } else {
            j4 = j2;
        }
        OkHttpClient okHttpClient = (OkHttpClient) h.getValue();
        Request request = new Request(builder);
        okHttpClient.getClass();
        RealCall realCall = new RealCall(okHttpClient, request, false);
        androidBackgroundDownloader.f.add(realCall);
        Response responseF = realCall.f();
        OTALogger.d("Downloader", "OTA_TIMING connected: connectElapsedMs=" + (System.currentTimeMillis() - j3));
        try {
            boolean z2 = responseF.u;
            ResponseBody responseBody = responseF.l;
            int i2 = responseF.i;
            if (!z2) {
                OTALogger.b("Downloader", "Download failed with HTTP " + i2);
                mutableStateFlow.setValue(new DownloadProgress(0L, j, 0, true, "HTTP " + i2, 4, (DefaultConstructorMarker) null));
                responseF.close();
                return;
            }
            boolean z3 = z && i2 == 206;
            if (!z3) {
                j4 = 0;
            }
            long h2 = responseBody != null ? responseBody.getH() : -1L;
            long j5 = j > 0 ? j : h2 > 0 ? j4 + h2 : 0L;
            OTALogger.d("Downloader", "expectedSize=" + j + ", contentLength=" + h2 + ", resumedFrom=" + j4 + ", appendMode=" + z3 + ", effectiveTotalSize=" + j5);
            long j6 = j5;
            long j7 = j4;
            long j8 = -1;
            long j9 = j6;
            mutableStateFlow.setValue(new DownloadProgress(j7, j6, 0, false, (String) null, 28, (DefaultConstructorMarker) null));
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.f = j7;
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.f = -1L;
            Ref.LongRef longRef3 = new Ref.LongRef();
            longRef3.f = j7;
            if (responseBody == null) {
                throw new IOException("Empty response body");
            }
            Buffer buffer = new Buffer();
            BufferedSource bufferedSourceI1 = responseBody.I1();
            try {
                RealBufferedSink realBufferedSink = new RealBufferedSink(Okio.d(file, z3));
                while (JobKt.i(continuation.getJ())) {
                    try {
                        long j10 = j8;
                        long jP1 = bufferedSourceI1.p1(buffer, 262144L);
                        if (jP1 == j10) {
                            break;
                        }
                        realBufferedSink.X0(buffer, jP1);
                        long j11 = longRef.f + jP1;
                        longRef.f = j11;
                        long j12 = j9 > 0 ? (100 * j11) / j9 : 0L;
                        if (j12 != longRef2.f || j11 - longRef3.f >= 262144 || (j9 > 0 && j11 >= j9)) {
                            longRef2.f = j12;
                            longRef3.f = longRef.f;
                            mutableStateFlow.setValue(new DownloadProgress(longRef.f, j9, 0, false, (String) null, 28, (DefaultConstructorMarker) null));
                            j9 = j9;
                        }
                        j8 = j10;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.a(realBufferedSink, th);
                            throw th2;
                        }
                    }
                }
                long j13 = j9;
                if (j13 > 0) {
                    long j14 = longRef.f;
                    if (j14 < j13) {
                        throw new IOException("Stream terminated prematurely: received " + j14 + " bytes, expected " + j13 + " bytes");
                    }
                }
                realBufferedSink.flush();
                realBufferedSink.close();
                CloseableKt.a(bufferedSourceI1, null);
                if (!JobKt.i(continuation.getJ())) {
                    OTALogger.g("Downloader", "Download cancelled while reading stream");
                    responseF.close();
                    return;
                }
                long j15 = longRef.f;
                String absolutePath = file.getAbsolutePath();
                absolutePath.getClass();
                androidBackgroundDownloader.c(j3, j15, j13, absolutePath);
                responseF.close();
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.a(bufferedSourceI1, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                CloseableKt.a(responseF, th5);
                throw th6;
            }
        }
    }

    public final void b() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Call) it.next()).cancel();
            } catch (Throwable th) {
                new Result.Failure(th);
            }
        }
        copyOnWriteArrayList.clear();
    }

    public final void c(long j, long j2, long j3, String str) {
        this.c.setValue(new DownloadProgress(j2, j3 > 0 ? j3 : j2, 0, false, (String) null, 28, (DefaultConstructorMarker) null));
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        long j4 = jCurrentTimeMillis > 0 ? ((1000 * j2) / jCurrentTimeMillis) / 1024 : 0L;
        StringBuilder sbI = wa.i(jCurrentTimeMillis, "OTA_TIMING transfer complete: elapsedMs=", ", bytes=");
        sbI.append(j2);
        sbI.append(", throughputKBps=");
        sbI.append(j4);
        sbI.append(", targetKBps=16384");
        OTALogger.d("Downloader", sbI.toString());
        OTALogger.d("Downloader", "Download complete: ".concat(str));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e  */
    public final void d(String str, String str2, long j, Map map) {
        long length;
        str.getClass();
        str2.getClass();
        OTALogger.d("Downloader", "startDownload: URL=".concat(str));
        Job job = this.e;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        b();
        boolean z = false;
        File file = StringsKt.S(str2, "/", false) ? new File(str2) : new File(this.a.getCacheDir(), str2);
        if (file.exists()) {
            length = file.length();
            if (length < 0) {
                length = 0;
            }
        } else {
            length = 0;
        }
        if (length > 0 && (j <= 0 || length < j)) {
            z = true;
        }
        this.c.setValue(new DownloadProgress(z ? length : 0L, j, 0, false, (String) null, 28, (DefaultConstructorMarker) null));
        this.e = BuildersKt.c(this.b, null, null, new AndroidBackgroundDownloader$startDownload$1(file, this, length, z, j, str, map, null), 3);
    }
}
