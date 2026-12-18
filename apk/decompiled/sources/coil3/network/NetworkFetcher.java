package coil3.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.content.ContextCompat;
import coil3.Extras;
import coil3.ExtrasKt;
import coil3.RealImageLoader;
import coil3.Uri;
import coil3.decode.FileImageSource;
import coil3.decode.ImageSourceKt;
import coil3.decode.SourceImageSource;
import coil3.disk.DiskCache;
import coil3.fetch.Fetcher;
import coil3.network.internal.SingleParameterLazy;
import coil3.network.internal.SingleParameterLazyKt;
import coil3.request.CachePolicy;
import coil3.request.Options;
import coil3.util.MimeTypeMap;
import defpackage.j;
import defpackage.o;
import defpackage.p9;
import defpackage.wa;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.Buffer;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSink;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/network/NetworkFetcher;", "Lcoil3/fetch/Fetcher;", "Factory", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NetworkFetcher implements Fetcher {
    public final String a;
    public final Options b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final ConnectivityChecker f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcoil3/network/NetworkFetcher$Factory;", "Lcoil3/fetch/Fetcher$Factory;", "Lcoil3/Uri;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Factory implements Fetcher.Factory<Uri> {
        public final Lazy a;
        public final Lazy b;
        public final SingleParameterLazy c;

        /* JADX INFO: renamed from: coil3.network.NetworkFetcher$Factory$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
        final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Context, ConnectivityChecker> {
            public static final AnonymousClass2 n = new AnonymousClass2(1, ConnectivityCheckerKt.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Context applicationContext = ((Context) obj).getApplicationContext();
                ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat.h(applicationContext, ConnectivityManager.class);
                if (connectivityManager != null && ContextCompat.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                    try {
                        return new ConnectivityCheckerApi23(connectivityManager);
                    } catch (Exception unused) {
                    }
                }
                return ConnectivityChecker.a;
            }
        }

        public Factory(p9 p9Var) {
            p9 p9Var2 = new p9(5);
            AnonymousClass2 anonymousClass2 = AnonymousClass2.n;
            this.a = LazyKt.b(p9Var);
            this.b = LazyKt.b(p9Var2);
            this.c = SingleParameterLazyKt.a(anonymousClass2);
        }

        @Override // coil3.fetch.Fetcher.Factory
        public final Fetcher a(Object obj, Options options, RealImageLoader realImageLoader) {
            Uri uri = (Uri) obj;
            if (!Intrinsics.a(uri.c, "http") && !Intrinsics.a(uri.c, "https")) {
                return null;
            }
            return new NetworkFetcher(uri.a, options, this.a, LazyKt.b(new o(29, realImageLoader)), this.b, (ConnectivityChecker) this.c.a(options.a));
        }
    }

    public NetworkFetcher(String str, Options options, Lazy lazy, Lazy lazy2, Lazy lazy3, ConnectivityChecker connectivityChecker) {
        this.a = str;
        this.b = options;
        this.c = lazy;
        this.d = lazy2;
        this.e = lazy3;
        this.f = connectivityChecker;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(NetworkFetcher networkFetcher, NetworkResponseBody networkResponseBody, ContinuationImpl continuationImpl) {
        NetworkFetcher$toImageSource$1 networkFetcher$toImageSource$1;
        Buffer buffer;
        if (continuationImpl instanceof NetworkFetcher$toImageSource$1) {
            networkFetcher$toImageSource$1 = (NetworkFetcher$toImageSource$1) continuationImpl;
            int i = networkFetcher$toImageSource$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                networkFetcher$toImageSource$1.m = i - Integer.MIN_VALUE;
            } else {
                networkFetcher$toImageSource$1 = new NetworkFetcher$toImageSource$1(networkFetcher, continuationImpl);
            }
        } else {
            networkFetcher$toImageSource$1 = new NetworkFetcher$toImageSource$1(networkFetcher, continuationImpl);
        }
        Object obj = networkFetcher$toImageSource$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = networkFetcher$toImageSource$1.m;
        if (i2 == 0) {
            ResultKt.b(obj);
            buffer = new Buffer();
            networkFetcher$toImageSource$1.i = networkFetcher;
            networkFetcher$toImageSource$1.j = buffer;
            networkFetcher$toImageSource$1.m = 1;
            networkResponseBody.v(buffer);
            if (Unit.a == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Buffer buffer2 = networkFetcher$toImageSource$1.j;
            NetworkFetcher networkFetcher2 = networkFetcher$toImageSource$1.i;
            ResultKt.b(obj);
            buffer = buffer2;
            networkFetcher = networkFetcher2;
        }
        return new SourceImageSource(buffer, networkFetcher.e(), null);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    public static final Object c(NetworkFetcher networkFetcher, DiskCache.Snapshot snapshot, NetworkResponse networkResponse, NetworkRequest networkRequest, NetworkResponse networkResponse2, ContinuationImpl continuationImpl) throws Exception {
        NetworkFetcher$writeToDiskCache$1 networkFetcher$writeToDiskCache$1;
        DiskCache.Editor editorA;
        DiskCache.Editor editor;
        NetworkResponse networkResponse3;
        NetworkResponse networkResponse4;
        NetworkResponseBody networkResponseBody;
        NetworkResponseBody networkResponseBody2;
        networkFetcher.getClass();
        if (continuationImpl instanceof NetworkFetcher$writeToDiskCache$1) {
            networkFetcher$writeToDiskCache$1 = (NetworkFetcher$writeToDiskCache$1) continuationImpl;
            int i = networkFetcher$writeToDiskCache$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                networkFetcher$writeToDiskCache$1.n = i - Integer.MIN_VALUE;
            } else {
                networkFetcher$writeToDiskCache$1 = new NetworkFetcher$writeToDiskCache$1(networkFetcher, continuationImpl);
            }
        } else {
            networkFetcher$writeToDiskCache$1 = new NetworkFetcher$writeToDiskCache$1(networkFetcher, continuationImpl);
        }
        Object objB = networkFetcher$writeToDiskCache$1.l;
        Object obj = CoroutineSingletons.f;
        int i2 = networkFetcher$writeToDiskCache$1.n;
        Throwable th = null;
        if (i2 == 0) {
            ResultKt.b(objB);
            if (networkFetcher.b.h.g) {
                CacheStrategy cacheStrategy = (CacheStrategy) networkFetcher.e.getValue();
                networkFetcher$writeToDiskCache$1.i = networkFetcher;
                networkFetcher$writeToDiskCache$1.j = snapshot;
                networkFetcher$writeToDiskCache$1.k = networkResponse2;
                networkFetcher$writeToDiskCache$1.n = 1;
                objB = cacheStrategy.b(networkResponse, networkResponse2);
                if (objB == obj) {
                    return obj;
                }
            } else if (snapshot != null) {
                try {
                    wa.m(snapshot);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return null;
            }
            return null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            editor = (DiskCache.Editor) networkFetcher$writeToDiskCache$1.k;
            networkResponse3 = (NetworkResponse) networkFetcher$writeToDiskCache$1.j;
            networkResponse4 = (NetworkResponse) networkFetcher$writeToDiskCache$1.i;
            try {
                ResultKt.b(objB);
                return editor.a();
            } catch (Exception e2) {
                e = e2;
                try {
                    editor.abort();
                } catch (Exception unused2) {
                }
                networkResponseBody = networkResponse4.e;
                if (networkResponseBody != null) {
                    try {
                        wa.m(networkResponseBody);
                    } catch (RuntimeException e3) {
                        throw e3;
                    } catch (Exception unused3) {
                    }
                }
                networkResponseBody2 = networkResponse3.e;
                if (networkResponseBody2 == null) {
                    throw e;
                }
                try {
                    wa.m(networkResponseBody2);
                    throw e;
                } catch (RuntimeException e4) {
                    throw e4;
                } catch (Exception unused4) {
                    throw e;
                }
            }
        }
        networkResponse2 = (NetworkResponse) networkFetcher$writeToDiskCache$1.k;
        snapshot = (DiskCache.Snapshot) networkFetcher$writeToDiskCache$1.j;
        networkFetcher = (NetworkFetcher) networkFetcher$writeToDiskCache$1.i;
        ResultKt.b(objB);
        NetworkResponse networkResponse5 = ((CacheStrategy.WriteResult) objB).a;
        if (networkResponse5 != null) {
            if (snapshot != null) {
                editorA = snapshot.F0();
            } else {
                DiskCache diskCache = (DiskCache) networkFetcher.d.getValue();
                if (diskCache != null) {
                    String str = networkFetcher.b.e;
                    if (str == null) {
                        str = networkFetcher.a;
                    }
                    editorA = diskCache.a(str);
                } else {
                    editorA = null;
                }
            }
            if (editorA != null) {
                try {
                    RealBufferedSink realBufferedSinkB = Okio.b(networkFetcher.e().M(editorA.j(), false));
                    try {
                        CacheNetworkResponse.b(networkResponse5, realBufferedSinkB);
                        try {
                            realBufferedSinkB.close();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            realBufferedSinkB.close();
                        } catch (Throwable th4) {
                            ExceptionsKt.a(th, th4);
                        }
                    }
                    if (th != null) {
                        throw th;
                    }
                    NetworkResponseBody networkResponseBody3 = networkResponse5.e;
                    if (networkResponseBody3 != null) {
                        FileSystem fileSystemE = networkFetcher.e();
                        Path data = editorA.getData();
                        networkFetcher$writeToDiskCache$1.i = networkResponse2;
                        networkFetcher$writeToDiskCache$1.j = networkResponse5;
                        networkFetcher$writeToDiskCache$1.k = editorA;
                        networkFetcher$writeToDiskCache$1.n = 2;
                        try {
                            networkResponseBody3.U0(fileSystemE, data);
                            if (Unit.a == obj) {
                                return obj;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            editor = editorA;
                            networkResponse3 = networkResponse5;
                            networkResponse4 = networkResponse2;
                            editor.abort();
                            networkResponseBody = networkResponse4.e;
                            if (networkResponseBody != null) {
                                wa.m(networkResponseBody);
                            }
                            networkResponseBody2 = networkResponse3.e;
                            if (networkResponseBody2 == null) {
                                throw e;
                            }
                            wa.m(networkResponseBody2);
                            throw e;
                        }
                    }
                    editor = editorA;
                    networkResponse3 = networkResponse5;
                    networkResponse4 = networkResponse2;
                    return editor.a();
                } catch (Exception e6) {
                    e = e6;
                    editor = editorA;
                    networkResponse3 = networkResponse5;
                    networkResponse4 = networkResponse2;
                    editor.abort();
                    networkResponseBody = networkResponse4.e;
                    if (networkResponseBody != null) {
                        wa.m(networkResponseBody);
                    }
                    networkResponseBody2 = networkResponse3.e;
                    if (networkResponseBody2 == null) {
                        throw e;
                    }
                    wa.m(networkResponseBody2);
                    throw e;
                }
            }
        }
        return null;
    }

    public static String f(String str, String str2) {
        String strB;
        if ((str2 == null || StringsKt.S(str2, "text/plain", false)) && (strB = MimeTypeMap.b(str)) != null) {
            return strB;
        }
        if (str2 != null) {
            return StringsKt.X(str2, ';');
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00fb A[Catch: Exception -> 0x00c4, TRY_LEAVE, TryCatch #4 {Exception -> 0x00c4, blocks: (B:54:0x00f5, B:56:0x00fb, B:38:0x008a, B:40:0x0091, B:49:0x00cb, B:51:0x00d7, B:43:0x00a6, B:45:0x00b0), top: B:87:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:65:0x013b A[Catch: Exception -> 0x0035, TryCatch #2 {Exception -> 0x0035, blocks: (B:14:0x0030, B:68:0x0151, B:21:0x0045, B:63:0x0137, B:65:0x013b), top: B:83:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0164  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:88:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014e, code lost:
    
        if (r15 == r1) goto L67;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [coil3.network.NetworkFetcher, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v12, types: [coil3.network.NetworkFetcher] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v27, types: [coil3.network.NetworkFetcher] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r9v4, types: [coil3.network.NetworkFetcher, java.lang.Object] */
    @Override // coil3.fetch.Fetcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.network.NetworkFetcher.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object d(NetworkRequest networkRequest, Function2 function2, Continuation continuation) {
        if (this.b.i.f && Intrinsics.a(Looper.myLooper(), Looper.getMainLooper())) {
            throw new NetworkOnMainThreadException();
        }
        return ((NetworkClient) this.c.getValue()).a(networkRequest, new NetworkFetcher$executeNetworkRequest$2(function2, null), continuation);
    }

    public final FileSystem e() {
        FileSystem fileSystem;
        DiskCache diskCache = (DiskCache) this.d.getValue();
        return (diskCache == null || (fileSystem = diskCache.getA()) == null) ? this.b.f : fileSystem;
    }

    public final NetworkRequest g() {
        Extras.Key key = ImageRequestsKt.b;
        Options options = this.b;
        NetworkHeaders networkHeaders = (NetworkHeaders) ExtrasKt.b(options, key);
        networkHeaders.getClass();
        NetworkHeaders.Builder builder = new NetworkHeaders.Builder(networkHeaders);
        CachePolicy cachePolicy = options.h;
        boolean z = cachePolicy.f;
        boolean z2 = options.i.f && this.f.a();
        if (!z2 && z) {
            builder.c("only-if-cached, max-stale=2147483647");
        } else if (!z2 || z) {
            if (!z2 && !z) {
                builder.c("no-cache, only-if-cached");
            }
        } else if (cachePolicy.g) {
            builder.c("no-cache");
        } else {
            builder.c("no-cache, no-store");
        }
        return new NetworkRequest(this.a, (String) ExtrasKt.b(options, ImageRequestsKt.a), builder.b(), (NetworkRequestBody) ExtrasKt.b(options, ImageRequestsKt.c));
    }

    public final FileImageSource h(DiskCache.Snapshot snapshot) {
        Path data = snapshot.getData();
        FileSystem fileSystemE = e();
        String str = this.b.e;
        if (str == null) {
            str = this.a;
        }
        return ImageSourceKt.a(data, fileSystemE, str, snapshot, 16);
    }

    public final NetworkResponse i(DiskCache.Snapshot snapshot) throws Throwable {
        Throwable th;
        NetworkResponse networkResponseA;
        try {
            RealBufferedSource realBufferedSourceC = Okio.c(e().O(snapshot.j()));
            try {
                networkResponseA = CacheNetworkResponse.a(realBufferedSourceC);
                try {
                    realBufferedSourceC.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    realBufferedSourceC.close();
                } catch (Throwable th4) {
                    ExceptionsKt.a(th3, th4);
                }
                th = th3;
                networkResponseA = null;
            }
            if (th == null) {
                return networkResponseA;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }
}
