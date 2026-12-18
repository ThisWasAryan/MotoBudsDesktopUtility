package io.ktor.client.plugins.cookies;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.g;
import defpackage.j;
import io.ktor.http.Cookie;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.MutexImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/cookies/AcceptAllCookiesStorage;", "Lio/ktor/client/plugins/cookies/CookiesStorage;", "CookieWithTimestamp", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AcceptAllCookiesStorage implements CookiesStorage {
    public final Function0 f = new g(0);
    public final ArrayList g = new ArrayList();

    @NotNull
    private volatile /* synthetic */ long oldestCookie = 0;
    public final MutexImpl h = new MutexImpl();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cookies/AcceptAllCookiesStorage$CookieWithTimestamp;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class CookieWithTimestamp {
        public final Cookie a;
        public final long b;

        public CookieWithTimestamp(Cookie cookie, long j) {
            this.a = cookie;
            this.b = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CookieWithTimestamp)) {
                return false;
            }
            CookieWithTimestamp cookieWithTimestamp = (CookieWithTimestamp) obj;
            return this.a.equals(cookieWithTimestamp.a) && this.b == cookieWithTimestamp.b;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (this.a.hashCode() * 31);
        }

        public final String toString() {
            return "CookieWithTimestamp(cookie=" + this.a + ", createdAt=" + this.b + ')';
        }
    }

    public static Long a(Cookie cookie, long j) {
        Integer num = cookie.i;
        if (num != null) {
            return Long.valueOf((((long) num.intValue()) * 1000) + j);
        }
        GMTDate gMTDate = cookie.j;
        if (gMTDate != null) {
            return Long.valueOf(gMTDate.n);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cookies.CookiesStorage
    public final Object C(Url url, Continuation continuation) {
        AcceptAllCookiesStorage$get$1 acceptAllCookiesStorage$get$1;
        MutexImpl mutexImpl;
        if (continuation instanceof AcceptAllCookiesStorage$get$1) {
            acceptAllCookiesStorage$get$1 = (AcceptAllCookiesStorage$get$1) continuation;
            int i = acceptAllCookiesStorage$get$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                acceptAllCookiesStorage$get$1.m = i - Integer.MIN_VALUE;
            } else {
                acceptAllCookiesStorage$get$1 = new AcceptAllCookiesStorage$get$1(this, (ContinuationImpl) continuation);
            }
        } else {
            acceptAllCookiesStorage$get$1 = new AcceptAllCookiesStorage$get$1(this, (ContinuationImpl) continuation);
        }
        Object obj = acceptAllCookiesStorage$get$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = acceptAllCookiesStorage$get$1.m;
        if (i2 == 0) {
            ResultKt.b(obj);
            mutexImpl = this.h;
            acceptAllCookiesStorage$get$1.i = url;
            acceptAllCookiesStorage$get$1.j = mutexImpl;
            acceptAllCookiesStorage$get$1.m = 1;
            if (mutexImpl.a(acceptAllCookiesStorage$get$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            MutexImpl mutexImpl2 = acceptAllCookiesStorage$get$1.j;
            Url url2 = acceptAllCookiesStorage$get$1.i;
            ResultKt.b(obj);
            mutexImpl = mutexImpl2;
            url = url2;
        }
        try {
            final long jLongValue = ((Number) this.f.invoke()).longValue();
            int i3 = 0;
            if (jLongValue >= this.oldestCookie) {
                CollectionsKt.R(this.g, new Function1(this) { // from class: io.ktor.client.plugins.cookies.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        AcceptAllCookiesStorage.CookieWithTimestamp cookieWithTimestamp = (AcceptAllCookiesStorage.CookieWithTimestamp) obj2;
                        cookieWithTimestamp.getClass();
                        Long lA = AcceptAllCookiesStorage.a(cookieWithTimestamp.a, cookieWithTimestamp.b);
                        return Boolean.valueOf(lA != null && lA.longValue() < jLongValue);
                    }
                });
                ArrayList arrayList = this.g;
                int size = arrayList.size();
                long jMin = Long.MAX_VALUE;
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    CookieWithTimestamp cookieWithTimestamp = (CookieWithTimestamp) obj2;
                    Long lA = a(cookieWithTimestamp.a, cookieWithTimestamp.b);
                    if (lA != null) {
                        jMin = Math.min(jMin, lA.longValue());
                    }
                }
                this.oldestCookie = jMin;
            }
            ArrayList arrayList2 = this.g;
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj3 = arrayList2.get(i5);
                i5++;
                if (CookiesStorageKt.a(((CookieWithTimestamp) obj3).a, url)) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.o(arrayList3, 10));
            int size3 = arrayList3.size();
            while (i3 < size3) {
                Object obj4 = arrayList3.get(i3);
                i3++;
                arrayList4.add(((CookieWithTimestamp) obj4).a);
            }
            return arrayList4;
        } finally {
            mutexImpl.d(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // io.ktor.client.plugins.cookies.CookiesStorage
    public final Object Z(final Url url, final Cookie cookie, ContinuationImpl continuationImpl) {
        AcceptAllCookiesStorage$addCookie$1 acceptAllCookiesStorage$addCookie$1;
        MutexImpl mutexImpl;
        Unit unit = Unit.a;
        if (continuationImpl instanceof AcceptAllCookiesStorage$addCookie$1) {
            acceptAllCookiesStorage$addCookie$1 = (AcceptAllCookiesStorage$addCookie$1) continuationImpl;
            int i = acceptAllCookiesStorage$addCookie$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                acceptAllCookiesStorage$addCookie$1.n = i - Integer.MIN_VALUE;
            } else {
                acceptAllCookiesStorage$addCookie$1 = new AcceptAllCookiesStorage$addCookie$1(this, continuationImpl);
            }
        } else {
            acceptAllCookiesStorage$addCookie$1 = new AcceptAllCookiesStorage$addCookie$1(this, continuationImpl);
        }
        Object obj = acceptAllCookiesStorage$addCookie$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = acceptAllCookiesStorage$addCookie$1.n;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (StringsKt.B(cookie.f)) {
                return unit;
            }
            mutexImpl = this.h;
            acceptAllCookiesStorage$addCookie$1.i = url;
            acceptAllCookiesStorage$addCookie$1.j = cookie;
            acceptAllCookiesStorage$addCookie$1.k = mutexImpl;
            acceptAllCookiesStorage$addCookie$1.n = 1;
            if (mutexImpl.a(acceptAllCookiesStorage$addCookie$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            MutexImpl mutexImpl2 = acceptAllCookiesStorage$addCookie$1.k;
            cookie = acceptAllCookiesStorage$addCookie$1.j;
            Url url2 = acceptAllCookiesStorage$addCookie$1.i;
            ResultKt.b(obj);
            mutexImpl = mutexImpl2;
            url = url2;
        }
        try {
            CollectionsKt.R(this.g, new Function1() { // from class: io.ktor.client.plugins.cookies.a
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    AcceptAllCookiesStorage.CookieWithTimestamp cookieWithTimestamp = (AcceptAllCookiesStorage.CookieWithTimestamp) obj2;
                    cookieWithTimestamp.getClass();
                    Cookie cookie2 = cookieWithTimestamp.a;
                    return Boolean.valueOf(Intrinsics.a(cookie2.f, cookie.f) && CookiesStorageKt.a(cookie2, url));
                }
            });
            long jLongValue = ((Number) this.f.invoke()).longValue();
            ArrayList arrayList = this.g;
            cookie.getClass();
            url.getClass();
            String str = cookie.l;
            Cookie cookieA = (str == null || !StringsKt.S(str, "/", false)) ? Cookie.a(cookie, null, (String) url.p.getValue(), 959) : cookie;
            String str2 = cookieA.k;
            if (str2 == null || StringsKt.B(str2)) {
                cookieA = Cookie.a(cookieA, url.f, null, 991);
            }
            arrayList.add(new CookieWithTimestamp(cookieA, jLongValue));
            Long lA = a(cookie, jLongValue);
            if (lA != null) {
                long jLongValue2 = lA.longValue();
                if (this.oldestCookie > jLongValue2) {
                    this.oldestCookie = jLongValue2;
                }
            }
            return unit;
        } finally {
            mutexImpl.d(null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
