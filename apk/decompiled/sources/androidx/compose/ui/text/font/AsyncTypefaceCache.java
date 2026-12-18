package androidx.compose.ui.text.font;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.caches.ContainerHelpersKt;
import androidx.compose.ui.text.caches.LruCache;
import androidx.compose.ui.text.caches.SimpleArrayMap;
import androidx.compose.ui.text.platform.SynchronizedObject;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "", "AsyncTypefaceResult", "Key", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AsyncTypefaceCache {
    public final LruCache a = new LruCache();
    public final SimpleArrayMap b;
    public final SynchronizedObject c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0081@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u0004\u0018\u00010\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache$AsyncTypefaceResult;", "", "result", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @JvmInline
    public static final class AsyncTypefaceResult {
        public final Object a;

        public /* synthetic */ AsyncTypefaceResult(Object obj) {
            this.a = obj;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof AsyncTypefaceResult) {
                return Intrinsics.a(this.a, ((AsyncTypefaceResult) obj).a);
            }
            return false;
        }

        public final int hashCode() {
            Object obj = this.a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public final String toString() {
            return "AsyncTypefaceResult(result=" + this.a + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache$Key;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class Key {
        public final Font a;
        public final Object b;

        public Key(Font font, Object obj) {
            this.a = font;
            this.b = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return Intrinsics.a(this.a, key.a) && Intrinsics.a(this.b, key.b);
        }

        public final int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            Object obj = this.b;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        public final String toString() {
            return "Key(font=" + this.a + ", loaderKey=" + this.b + ')';
        }
    }

    public AsyncTypefaceCache() {
        SimpleArrayMap simpleArrayMap = new SimpleArrayMap();
        simpleArrayMap.a = ContainerHelpersKt.a;
        simpleArrayMap.b = ContainerHelpersKt.b;
        simpleArrayMap.c = 0;
        this.b = simpleArrayMap;
        this.c = new SynchronizedObject();
    }

    public static void a(AsyncTypefaceCache asyncTypefaceCache, Font font, PlatformFontLoader platformFontLoader, Object obj) {
        asyncTypefaceCache.getClass();
        platformFontLoader.getClass();
        Object obj2 = null;
        Key key = new Key(font, null);
        synchronized (asyncTypefaceCache.c) {
            try {
                if (obj == null) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Font font, PlatformFontLoader platformFontLoader, boolean z, Function1 function1, ContinuationImpl continuationImpl) {
        AsyncTypefaceCache$runCached$1 asyncTypefaceCache$runCached$1;
        Key key;
        Object objI;
        if (continuationImpl instanceof AsyncTypefaceCache$runCached$1) {
            asyncTypefaceCache$runCached$1 = (AsyncTypefaceCache$runCached$1) continuationImpl;
            int i = asyncTypefaceCache$runCached$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                asyncTypefaceCache$runCached$1.n = i - Integer.MIN_VALUE;
            } else {
                asyncTypefaceCache$runCached$1 = new AsyncTypefaceCache$runCached$1(this, continuationImpl);
            }
        } else {
            asyncTypefaceCache$runCached$1 = new AsyncTypefaceCache$runCached$1(this, continuationImpl);
        }
        Object obj = asyncTypefaceCache$runCached$1.l;
        Object obj2 = CoroutineSingletons.f;
        int i2 = asyncTypefaceCache$runCached$1.n;
        Object obj3 = null;
        if (i2 == 0) {
            ResultKt.b(obj);
            platformFontLoader.getClass();
            key = new Key(font, null);
            synchronized (this.c) {
                try {
                    AsyncTypefaceResult asyncTypefaceResult = (AsyncTypefaceResult) this.a.a(key);
                    if (asyncTypefaceResult == null) {
                        asyncTypefaceResult = (AsyncTypefaceResult) this.b.a(key);
                    }
                    if (asyncTypefaceResult != null) {
                        return asyncTypefaceResult.a;
                    }
                    asyncTypefaceCache$runCached$1.i = this;
                    asyncTypefaceCache$runCached$1.j = key;
                    asyncTypefaceCache$runCached$1.k = z;
                    asyncTypefaceCache$runCached$1.n = 1;
                    objI = function1.i(asyncTypefaceCache$runCached$1);
                    if (objI == obj2) {
                        return obj2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = asyncTypefaceCache$runCached$1.k;
            Key key2 = asyncTypefaceCache$runCached$1.j;
            AsyncTypefaceCache asyncTypefaceCache = asyncTypefaceCache$runCached$1.i;
            ResultKt.b(obj);
            key = key2;
            this = asyncTypefaceCache;
            objI = obj;
        }
        synchronized (this.c) {
            try {
                if (objI == null) {
                    this.b.d(key, new AsyncTypefaceResult(obj3));
                } else if (z) {
                    this.b.d(key, new AsyncTypefaceResult(objI));
                } else {
                    this.a.b(key, new AsyncTypefaceResult(objI));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objI;
    }
}
