package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.parser.LottieCompositionMoshiParser;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import defpackage.e8;
import defpackage.f9;
import defpackage.l;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.Okio;
import okio.PeekSource;
import okio.RealBufferedSource;
import okio.RealBufferedSource$inputStream$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LottieCompositionFactory {
    public static final HashMap a = new HashMap();
    public static final byte[] b = {80, 75, 3, 4};

    public static LottieTask a(String str, Callable callable) {
        LottieComposition lottieComposition = str == null ? null : (LottieComposition) LottieCompositionCache.b.a.c(str);
        int i = 0;
        if (lottieComposition != null) {
            return new LottieTask(new e8(2, lottieComposition), false);
        }
        HashMap map = a;
        if (str != null && map.containsKey(str)) {
            return (LottieTask) map.get(str);
        }
        LottieTask lottieTask = new LottieTask(callable, false);
        if (str != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            lottieTask.b(new f9(str, atomicBoolean, i));
            lottieTask.a(new f9(str, atomicBoolean, 1));
            if (!atomicBoolean.get()) {
                map.put(str, lottieTask);
            }
        }
        return lottieTask;
    }

    public static LottieResult b(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return c(context.getAssets().open(str), str2);
            }
            return g(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new LottieResult((Throwable) e);
        }
    }

    public static LottieResult c(InputStream inputStream, String str) {
        try {
            return d(JsonReader.G(new RealBufferedSource(Okio.f(inputStream))), str, true);
        } finally {
            Utils.b(inputStream);
        }
    }

    public static LottieResult d(JsonReader jsonReader, String str, boolean z) {
        try {
            LottieComposition lottieCompositionA = LottieCompositionMoshiParser.a(jsonReader);
            if (str != null) {
                LottieCompositionCache.b.a.d(str, lottieCompositionA);
            }
            return new LottieResult(lottieCompositionA);
        } catch (Exception e) {
            return new LottieResult((Throwable) e);
        } finally {
            if (z) {
                Utils.b(jsonReader);
            }
        }
    }

    public static LottieResult e(int i, Context context, String str) {
        Boolean bool;
        try {
            RealBufferedSource realBufferedSource = new RealBufferedSource(Okio.f(context.getResources().openRawResource(i)));
            try {
                try {
                    RealBufferedSource realBufferedSource2 = new RealBufferedSource(new PeekSource(realBufferedSource));
                    byte[] bArr = b;
                    int length = bArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            realBufferedSource2.close();
                            bool = Boolean.TRUE;
                            break;
                        }
                        if (realBufferedSource2.readByte() != bArr[i2]) {
                            bool = Boolean.FALSE;
                            break;
                        }
                        i2++;
                    }
                } catch (Exception unused) {
                    Logger.a.getClass();
                    bool = Boolean.FALSE;
                }
            } catch (NoSuchMethodError unused2) {
                bool = Boolean.FALSE;
            }
            return bool.booleanValue() ? g(new ZipInputStream(new RealBufferedSource$inputStream$1(realBufferedSource)), str) : c(new RealBufferedSource$inputStream$1(realBufferedSource), str);
        } catch (Resources.NotFoundException e) {
            return new LottieResult((Throwable) e);
        }
    }

    public static LottieTask f(Context context, String str) {
        String strJ = l.j("url_", str);
        return a(strJ, new a(context, str, strJ));
    }

    public static LottieResult g(ZipInputStream zipInputStream, String str) {
        try {
            return h(zipInputStream, str);
        } finally {
            Utils.b(zipInputStream);
        }
    }

    public static LottieResult h(ZipInputStream zipInputStream, String str) {
        LottieImageAsset lottieImageAsset;
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            LottieComposition lottieComposition = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    lottieComposition = (LottieComposition) d(JsonReader.G(new RealBufferedSource(Okio.f(zipInputStream))), null, false).a;
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (lottieComposition == null) {
                return new LottieResult((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterator it = lottieComposition.d.values().iterator();
                do {
                    if (!it.hasNext()) {
                        lottieImageAsset = null;
                        break;
                    }
                    lottieImageAsset = (LottieImageAsset) it.next();
                } while (!lottieImageAsset.c.equals(str2));
                if (lottieImageAsset != null) {
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    int i = lottieImageAsset.a;
                    int i2 = lottieImageAsset.b;
                    ThreadLocal threadLocal = Utils.a;
                    if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                        bitmap.recycle();
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    lottieImageAsset.d = bitmap;
                }
            }
            for (Map.Entry entry2 : lottieComposition.d.entrySet()) {
                if (((LottieImageAsset) entry2.getValue()).d == null) {
                    return new LottieResult((Throwable) new IllegalStateException("There is no image for ".concat(((LottieImageAsset) entry2.getValue()).c)));
                }
            }
            if (str != null) {
                LottieCompositionCache.b.a.d(str, lottieComposition);
            }
            return new LottieResult(lottieComposition);
        } catch (IOException e) {
            return new LottieResult((Throwable) e);
        }
    }

    public static String i(Context context, int i) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }
}
