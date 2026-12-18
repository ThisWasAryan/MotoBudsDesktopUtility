package androidx.core.provider;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.BaseColumns;
import androidx.annotation.RestrictTo;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.Consumer;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class FontsContractCompat {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Columns implements BaseColumns {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class FontFamilyResult {
        public final int a;
        public final FontInfo[] b;

        public FontFamilyResult(int i, FontInfo[] fontInfoArr) {
            this.a = i;
            this.b = fontInfoArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class FontInfo {
        public final Uri a;
        public final int b;
        public final int c;
        public final boolean d;
        public final int e;

        public FontInfo(Uri uri, int i, int i2, boolean z, int i3) {
            uri.getClass();
            this.a = uri;
            this.b = i;
            this.c = i2;
            this.d = z;
            this.e = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class FontRequestCallback {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface FontRequestFailReason {
        }
    }

    public static FontFamilyResult a(Context context, FontRequest fontRequest) {
        return FontProvider.a(context, fontRequest);
    }

    public static Typeface b(final Context context, final FontRequest fontRequest, final int i, boolean z, int i2, Handler handler, TypefaceCompat.ResourcesCallbackAdapter resourcesCallbackAdapter) {
        final CallbackWithHandler callbackWithHandler = new CallbackWithHandler(resourcesCallbackAdapter, handler);
        if (z) {
            LruCache lruCache = FontRequestWorker.a;
            final String str = fontRequest.e + "-" + i;
            Typeface typeface = (Typeface) FontRequestWorker.a.c(str);
            if (typeface != null) {
                callbackWithHandler.a(new FontRequestWorker.TypefaceResult(typeface));
                return typeface;
            }
            if (i2 == -1) {
                FontRequestWorker.TypefaceResult typefaceResultA = FontRequestWorker.a(str, context, fontRequest, i);
                callbackWithHandler.a(typefaceResultA);
                return typefaceResultA.a;
            }
            try {
                try {
                    try {
                        FontRequestWorker.TypefaceResult typefaceResult = (FontRequestWorker.TypefaceResult) FontRequestWorker.b.submit(new Callable<FontRequestWorker.TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.1
                            public final /* synthetic */ String a;
                            public final /* synthetic */ Context b;
                            public final /* synthetic */ FontRequest c;
                            public final /* synthetic */ int d;

                            public AnonymousClass1() {
                                str = str;
                                context = context;
                                fontRequest = fontRequest;
                                i = i;
                            }

                            @Override // java.util.concurrent.Callable
                            public final TypefaceResult call() {
                                return FontRequestWorker.a(str, context, fontRequest, i);
                            }
                        }).get(i2, TimeUnit.MILLISECONDS);
                        callbackWithHandler.a(typefaceResult);
                        return typefaceResult.a;
                    } catch (InterruptedException e) {
                        throw e;
                    }
                } catch (ExecutionException e2) {
                    throw new RuntimeException(e2);
                } catch (TimeoutException unused) {
                    throw new InterruptedException("timeout");
                }
            } catch (InterruptedException unused2) {
                callbackWithHandler.a(new FontRequestWorker.TypefaceResult(-3));
                return null;
            }
        }
        LruCache lruCache2 = FontRequestWorker.a;
        final String str2 = fontRequest.e + "-" + i;
        Typeface typeface2 = (Typeface) FontRequestWorker.a.c(str2);
        if (typeface2 != null) {
            callbackWithHandler.a(new FontRequestWorker.TypefaceResult(typeface2));
            return typeface2;
        }
        Consumer<FontRequestWorker.TypefaceResult> consumer = new Consumer<FontRequestWorker.TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.2
            public AnonymousClass2() {
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                TypefaceResult typefaceResult2 = (TypefaceResult) obj;
                if (typefaceResult2 == null) {
                    typefaceResult2 = new TypefaceResult(-3);
                }
                callbackWithHandler.a(typefaceResult2);
            }
        };
        synchronized (FontRequestWorker.c) {
            try {
                SimpleArrayMap simpleArrayMap = FontRequestWorker.d;
                ArrayList arrayList = (ArrayList) simpleArrayMap.get(str2);
                if (arrayList != null) {
                    arrayList.add(consumer);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(consumer);
                simpleArrayMap.put(str2, arrayList2);
                FontRequestWorker.AnonymousClass3 anonymousClass3 = new FontRequestWorker.AnonymousClass3(str2, context, fontRequest, i);
                ThreadPoolExecutor threadPoolExecutor = FontRequestWorker.b;
                Consumer<FontRequestWorker.TypefaceResult> consumer2 = new Consumer<FontRequestWorker.TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.4
                    public final /* synthetic */ String f;

                    public AnonymousClass4() {
                        str = str2;
                    }

                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj) {
                        TypefaceResult typefaceResult2 = (TypefaceResult) obj;
                        synchronized (FontRequestWorker.c) {
                            try {
                                SimpleArrayMap simpleArrayMap2 = FontRequestWorker.d;
                                ArrayList arrayList3 = (ArrayList) simpleArrayMap2.get(str);
                                if (arrayList3 == null) {
                                    return;
                                }
                                simpleArrayMap2.remove(str);
                                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                    ((Consumer) arrayList3.get(i3)).accept(typefaceResult2);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                };
                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                RequestExecutor.ReplyRunnable replyRunnable = new RequestExecutor.ReplyRunnable();
                replyRunnable.f = anonymousClass3;
                replyRunnable.g = consumer2;
                replyRunnable.h = handler2;
                threadPoolExecutor.execute(replyRunnable);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
