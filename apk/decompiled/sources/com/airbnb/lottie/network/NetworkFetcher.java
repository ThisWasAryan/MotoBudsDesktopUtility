package com.airbnb.lottie.network;

import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieResult;
import com.airbnb.lottie.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class NetworkFetcher {
    public final NetworkCache a;
    public final DefaultLottieNetworkFetcher b;

    public NetworkFetcher(NetworkCache networkCache, DefaultLottieNetworkFetcher defaultLottieNetworkFetcher) {
        this.a = networkCache;
        this.b = defaultLottieNetworkFetcher;
    }

    public final LottieResult a(String str, InputStream inputStream, String str2, String str3) {
        FileExtension fileExtension;
        LottieResult lottieResultG;
        if (str2 == null) {
            str2 = "application/json";
        }
        boolean zContains = str2.contains("application/zip");
        NetworkCache networkCache = this.a;
        if (zContains || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            Logger.a();
            fileExtension = FileExtension.ZIP;
            lottieResultG = str3 == null ? LottieCompositionFactory.g(new ZipInputStream(inputStream), null) : LottieCompositionFactory.g(new ZipInputStream(new FileInputStream(networkCache.c(str, inputStream, fileExtension))), str);
        } else {
            Logger.a();
            fileExtension = FileExtension.JSON;
            lottieResultG = str3 == null ? LottieCompositionFactory.c(inputStream, null) : LottieCompositionFactory.c(new FileInputStream(networkCache.c(str, inputStream, fileExtension).getAbsolutePath()), str);
        }
        if (str3 != null && lottieResultG.a != null) {
            File file = new File(networkCache.b(), NetworkCache.a(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            Logger.a();
            if (!zRenameTo) {
                Logger.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return lottieResultG;
    }
}
