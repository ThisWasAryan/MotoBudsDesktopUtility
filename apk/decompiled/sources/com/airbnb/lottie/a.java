package com.airbnb.lottie;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.network.DefaultLottieFetchResult;
import com.airbnb.lottie.network.DefaultLottieNetworkFetcher;
import com.airbnb.lottie.network.FileExtension;
import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import com.airbnb.lottie.network.NetworkCache;
import com.airbnb.lottie.network.NetworkFetcher;
import com.airbnb.lottie.utils.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Callable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(Context context, String str, String str2) {
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        Pair pair;
        LottieComposition lottieComposition;
        LottieResult lottieResult;
        Object obj;
        NetworkCache networkCache;
        Context context = this.a;
        String str = this.b;
        String str2 = this.c;
        HashMap map = LottieCompositionFactory.a;
        NetworkFetcher networkFetcher = L.b;
        if (networkFetcher == null) {
            synchronized (NetworkFetcher.class) {
                try {
                    networkFetcher = L.b;
                    if (networkFetcher == null) {
                        Context applicationContext = context.getApplicationContext();
                        NetworkCache networkCache2 = L.c;
                        if (networkCache2 == null) {
                            synchronized (NetworkCache.class) {
                                try {
                                    networkCache = L.c;
                                    if (networkCache == null) {
                                        networkCache = new NetworkCache(new LottieNetworkCacheProvider() { // from class: com.airbnb.lottie.L.1
                                            public final /* synthetic */ Context a;

                                            public AnonymousClass1() {
                                                context = applicationContext;
                                            }

                                            @Override // com.airbnb.lottie.network.LottieNetworkCacheProvider
                                            public final File a() {
                                                return new File(context.getCacheDir(), "lottie_network_cache");
                                            }
                                        });
                                        L.c = networkCache;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            networkCache2 = networkCache;
                        }
                        networkFetcher = new NetworkFetcher(networkCache2, new DefaultLottieNetworkFetcher());
                        L.b = networkFetcher;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        FileExtension fileExtension = FileExtension.ZIP;
        Closeable closeable = null;
        if (str2 == null) {
            lottieComposition = null;
        } else {
            NetworkCache networkCache3 = networkFetcher.a;
            try {
                File fileB = networkCache3.b();
                FileExtension fileExtension2 = FileExtension.JSON;
                File file = new File(fileB, NetworkCache.a(str, fileExtension2, false));
                if (!file.exists()) {
                    file = new File(networkCache3.b(), NetworkCache.a(str, fileExtension, false));
                    if (!file.exists()) {
                        file = null;
                    }
                }
                if (file == null) {
                    pair = null;
                } else {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    if (file.getAbsolutePath().endsWith(".zip")) {
                        fileExtension2 = fileExtension;
                    }
                    file.getAbsolutePath();
                    Logger.a();
                    pair = new Pair(fileExtension2, fileInputStream);
                }
            } catch (FileNotFoundException unused) {
            }
            if (pair == null) {
                lottieComposition = null;
            } else {
                FileExtension fileExtension3 = (FileExtension) pair.first;
                InputStream inputStream = (InputStream) pair.second;
                Object obj2 = (fileExtension3 == fileExtension ? LottieCompositionFactory.g(new ZipInputStream(inputStream), str) : LottieCompositionFactory.c(inputStream, str)).a;
                if (obj2 != null) {
                    lottieComposition = (LottieComposition) obj2;
                } else {
                    lottieComposition = null;
                }
            }
        }
        if (lottieComposition != null) {
            lottieResult = new LottieResult(lottieComposition);
        } else {
            Logger.a();
            Logger.a();
            try {
                try {
                    DefaultLottieFetchResult defaultLottieFetchResultA = networkFetcher.b.a(str);
                    if (defaultLottieFetchResultA.c()) {
                        lottieResult = networkFetcher.a(str, defaultLottieFetchResultA.f.getInputStream(), defaultLottieFetchResultA.f.getContentType(), str2);
                        Logger.a();
                    } else {
                        lottieResult = new LottieResult((Throwable) new IllegalArgumentException(defaultLottieFetchResultA.a()));
                    }
                    try {
                        defaultLottieFetchResultA.close();
                    } catch (IOException e) {
                        Logger.c("LottieFetchResult close failed ", e);
                    }
                } catch (Exception e2) {
                    LottieResult lottieResult2 = new LottieResult((Throwable) e2);
                    if (0 != 0) {
                        try {
                            closeable.close();
                        } catch (IOException e3) {
                            Logger.c("LottieFetchResult close failed ", e3);
                        }
                    }
                    lottieResult = lottieResult2;
                }
            } catch (Throwable th3) {
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e4) {
                        Logger.c("LottieFetchResult close failed ", e4);
                    }
                }
                throw th3;
            }
        }
        if (str2 != null && (obj = lottieResult.a) != null) {
            LottieCompositionCache.b.a.d(str2, (LottieComposition) obj);
        }
        return lottieResult;
    }
}
