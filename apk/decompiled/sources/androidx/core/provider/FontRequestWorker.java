package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.graphics.TypefaceCompat;
import com.lenovo.quantum.sdk.windows.NamedPipeClient;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class FontRequestWorker {
    public static final LruCache a = new LruCache(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final SimpleArrayMap d;

    /* JADX INFO: renamed from: androidx.core.provider.FontRequestWorker$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 implements Callable<TypefaceResult> {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ FontRequest c;
        public final /* synthetic */ int d;

        public AnonymousClass3(String str, Context context, FontRequest fontRequest, int i) {
            this.a = str;
            this.b = context;
            this.c = fontRequest;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        public final TypefaceResult call() {
            try {
                return FontRequestWorker.a(this.a, this.b, this.c, this.d);
            } catch (Throwable unused) {
                return new TypefaceResult(-3);
            }
        }
    }

    static {
        RequestExecutor.DefaultThreadFactory defaultThreadFactory = new RequestExecutor.DefaultThreadFactory();
        defaultThreadFactory.a = "fonts-androidx";
        defaultThreadFactory.b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, NamedPipeClient.JOB_ID_TIMEOUT, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), defaultThreadFactory);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new SimpleArrayMap(0);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[EDGE_INSN: B:10:0x001e->B:24:0x003b BREAK  A[LOOP:0: B:17:0x002b->B:23:0x0038]] */
    public static TypefaceResult a(String str, Context context, FontRequest fontRequest, int i) {
        LruCache lruCache = a;
        Typeface typeface = (Typeface) lruCache.c(str);
        if (typeface != null) {
            return new TypefaceResult(typeface);
        }
        try {
            FontsContractCompat.FontFamilyResult fontFamilyResultA = FontProvider.a(context, fontRequest);
            FontsContractCompat.FontInfo[] fontInfoArr = fontFamilyResultA.b;
            int i2 = fontFamilyResultA.a;
            int i3 = 1;
            if (i2 != 0) {
                if (i2 != 1) {
                    i3 = -3;
                    break;
                }
                i3 = -2;
            } else if (fontInfoArr != null && fontInfoArr.length != 0) {
                i3 = 0;
                for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
                    int i4 = fontInfo.e;
                    if (i4 != 0) {
                        if (i4 >= 0) {
                            i3 = i4;
                            break;
                        }
                        i3 = -3;
                        break;
                    }
                }
            }
            if (i3 != 0) {
                return new TypefaceResult(i3);
            }
            Typeface typefaceA = TypefaceCompat.a(context, fontInfoArr, i);
            if (typefaceA == null) {
                return new TypefaceResult(-3);
            }
            lruCache.d(str, typefaceA);
            return new TypefaceResult(typefaceA);
        } catch (PackageManager.NameNotFoundException unused) {
            return new TypefaceResult(-1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class TypefaceResult {
        public final Typeface a;
        public final int b;

        public TypefaceResult(int i) {
            this.a = null;
            this.b = i;
        }

        public TypefaceResult(Typeface typeface) {
            this.a = typeface;
            this.b = 0;
        }
    }
}
