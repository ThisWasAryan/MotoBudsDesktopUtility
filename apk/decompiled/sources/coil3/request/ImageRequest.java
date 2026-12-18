package coil3.request;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.Extras;
import coil3.decode.Decoder;
import coil3.size.Precision;
import coil3.size.Scale;
import coil3.size.SizeResolver;
import coil3.target.Target;
import coil3.util.Collections_jvmCommonKt;
import coil3.util.UtilsKt;
import defpackage.h9;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okio.FileSystem;
import okio.JvmSystemFileSystem;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcoil3/request/ImageRequest;", "", "Listener", "Defined", "Defaults", "Builder", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ImageRequest {
    public final Context a;
    public final Object b;
    public final Target c;
    public final Map d;
    public final FileSystem e;
    public final Decoder.Factory f;
    public final CoroutineContext g;
    public final CoroutineContext h;
    public final CoroutineContext i;
    public final CachePolicy j;
    public final CachePolicy k;
    public final CachePolicy l;
    public final Function1 m;
    public final Function1 n;
    public final Function1 o;
    public final SizeResolver p;
    public final Scale q;
    public final Precision r;
    public final Extras s;
    public final Defined t;
    public final Defaults u;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/request/ImageRequest$Defaults;", "", "Companion", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Defaults {
        public static final Defaults o;
        public final FileSystem a;
        public final CoroutineContext b;
        public final CoroutineContext c;
        public final CoroutineContext d;
        public final CachePolicy e;
        public final CachePolicy f;
        public final CachePolicy g;
        public final Function1 h;
        public final Function1 i;
        public final Function1 j;
        public final SizeResolver k;
        public final Scale l;
        public final Precision m;
        public final Extras n;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcoil3/request/ImageRequest$Defaults$Companion;", "", "Lcoil3/request/ImageRequest$Defaults;", "DEFAULT", "Lcoil3/request/ImageRequest$Defaults;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        static {
            JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
            DefaultScheduler defaultScheduler = Dispatchers.a;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
            CachePolicy cachePolicy = CachePolicy.h;
            o = new Defaults(jvmSystemFileSystem, EmptyCoroutineContext.f, defaultIoScheduler, defaultIoScheduler, cachePolicy, cachePolicy, cachePolicy, UtilsKt.b(), UtilsKt.b(), UtilsKt.b(), SizeResolver.a, Scale.g, Precision.f, Extras.b);
        }

        public Defaults(FileSystem fileSystem, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, Function1 function1, Function1 function2, Function1 function3, SizeResolver sizeResolver, Scale scale, Precision precision, Extras extras) {
            this.a = fileSystem;
            this.b = coroutineContext;
            this.c = coroutineContext2;
            this.d = coroutineContext3;
            this.e = cachePolicy;
            this.f = cachePolicy2;
            this.g = cachePolicy3;
            this.h = function1;
            this.i = function2;
            this.j = function3;
            this.k = sizeResolver;
            this.l = scale;
            this.m = precision;
            this.n = extras;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Defaults)) {
                return false;
            }
            Defaults defaults = (Defaults) obj;
            return Intrinsics.a(this.a, defaults.a) && Intrinsics.a(this.b, defaults.b) && Intrinsics.a(this.c, defaults.c) && Intrinsics.a(this.d, defaults.d) && this.e == defaults.e && this.f == defaults.f && this.g == defaults.g && Intrinsics.a(this.h, defaults.h) && Intrinsics.a(this.i, defaults.i) && Intrinsics.a(this.j, defaults.j) && Intrinsics.a(this.k, defaults.k) && this.l == defaults.l && this.m == defaults.m && Intrinsics.a(this.n, defaults.n);
        }

        public final int hashCode() {
            return this.n.a.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "Defaults(fileSystem=" + this.a + ", interceptorCoroutineContext=" + this.b + ", fetcherCoroutineContext=" + this.c + ", decoderCoroutineContext=" + this.d + ", memoryCachePolicy=" + this.e + ", diskCachePolicy=" + this.f + ", networkCachePolicy=" + this.g + ", placeholderFactory=" + this.h + ", errorFactory=" + this.i + ", fallbackFactory=" + this.j + ", sizeResolver=" + this.k + ", scale=" + this.l + ", precision=" + this.m + ", extras=" + this.n + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/request/ImageRequest$Defined;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Defined {
        public final Function1 a;
        public final Function1 b;
        public final Function1 c;
        public final SizeResolver d;
        public final Scale e;
        public final Precision f;

        public Defined(Function1 function1, Function1 function2, Function1 function3, SizeResolver sizeResolver, Scale scale, Precision precision) {
            this.a = function1;
            this.b = function2;
            this.c = function3;
            this.d = sizeResolver;
            this.e = scale;
            this.f = precision;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Defined)) {
                return false;
            }
            Defined defined = (Defined) obj;
            return Intrinsics.a(this.a, defined.a) && Intrinsics.a(this.b, defined.b) && Intrinsics.a(this.c, defined.c) && Intrinsics.a(this.d, defined.d) && this.e == defined.e && this.f == defined.f;
        }

        public final int hashCode() {
            Function1 function1 = this.a;
            int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
            Function1 function2 = this.b;
            int iHashCode2 = (iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
            Function1 function3 = this.c;
            int iHashCode3 = (iHashCode2 + (function3 == null ? 0 : function3.hashCode())) * 31;
            SizeResolver sizeResolver = this.d;
            int iHashCode4 = (iHashCode3 + (sizeResolver == null ? 0 : sizeResolver.hashCode())) * 31;
            Scale scale = this.e;
            int iHashCode5 = (iHashCode4 + (scale == null ? 0 : scale.hashCode())) * 31;
            Precision precision = this.f;
            return iHashCode5 + (precision != null ? precision.hashCode() : 0);
        }

        public final String toString() {
            return "Defined(fileSystem=null, interceptorCoroutineContext=null, fetcherCoroutineContext=null, decoderCoroutineContext=null, memoryCachePolicy=null, diskCachePolicy=null, networkCachePolicy=null, placeholderFactory=" + this.a + ", errorFactory=" + this.b + ", fallbackFactory=" + this.c + ", sizeResolver=" + this.d + ", scale=" + this.e + ", precision=" + this.f + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcoil3/request/ImageRequest$Listener;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public interface Listener {
    }

    public ImageRequest(Context context, Object obj, Target target, Map map, FileSystem fileSystem, Decoder.Factory factory, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, Function1 function1, Function1 function2, Function1 function3, SizeResolver sizeResolver, Scale scale, Precision precision, Extras extras, Defined defined, Defaults defaults) {
        this.a = context;
        this.b = obj;
        this.c = target;
        this.d = map;
        this.e = fileSystem;
        this.f = factory;
        this.g = coroutineContext;
        this.h = coroutineContext2;
        this.i = coroutineContext3;
        this.j = cachePolicy;
        this.k = cachePolicy2;
        this.l = cachePolicy3;
        this.m = function1;
        this.n = function2;
        this.o = function3;
        this.p = sizeResolver;
        this.q = scale;
        this.r = precision;
        this.s = extras;
        this.t = defined;
        this.u = defaults;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageRequest)) {
            return false;
        }
        ImageRequest imageRequest = (ImageRequest) obj;
        return Intrinsics.a(this.a, imageRequest.a) && this.b.equals(imageRequest.b) && Intrinsics.a(this.c, imageRequest.c) && this.d.equals(imageRequest.d) && Intrinsics.a(this.e, imageRequest.e) && Intrinsics.a(this.f, imageRequest.f) && Intrinsics.a(this.g, imageRequest.g) && Intrinsics.a(this.h, imageRequest.h) && Intrinsics.a(this.i, imageRequest.i) && this.j == imageRequest.j && this.k == imageRequest.k && this.l == imageRequest.l && Intrinsics.a(this.m, imageRequest.m) && Intrinsics.a(this.n, imageRequest.n) && Intrinsics.a(this.o, imageRequest.o) && Intrinsics.a(this.p, imageRequest.p) && this.q == imageRequest.q && this.r == imageRequest.r && this.s.equals(imageRequest.s) && this.t.equals(imageRequest.t) && Intrinsics.a(this.u, imageRequest.u);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Target target = this.c;
        int iHashCode2 = (this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (target == null ? 0 : target.hashCode())) * 29791)) * 961)) * 961;
        Decoder.Factory factory = this.f;
        return this.u.hashCode() + ((this.t.hashCode() + ((this.s.a.hashCode() + ((this.r.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((iHashCode2 + (factory != null ? factory.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ImageRequest(context=" + this.a + ", data=" + this.b + ", target=" + this.c + ", listener=null, memoryCacheKey=null, memoryCacheKeyExtras=" + this.d + ", diskCacheKey=null, fileSystem=" + this.e + ", fetcherFactory=null, decoderFactory=" + this.f + ", interceptorCoroutineContext=" + this.g + ", fetcherCoroutineContext=" + this.h + ", decoderCoroutineContext=" + this.i + ", memoryCachePolicy=" + this.j + ", diskCachePolicy=" + this.k + ", networkCachePolicy=" + this.l + ", placeholderMemoryCacheKey=null, placeholderFactory=" + this.m + ", errorFactory=" + this.n + ", fallbackFactory=" + this.o + ", sizeResolver=" + this.p + ", scale=" + this.q + ", precision=" + this.r + ", extras=" + this.s + ", defined=" + this.t + ", defaults=" + this.u + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/request/ImageRequest$Builder;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder {
        public final Context a;
        public Defaults b;
        public Object c;
        public Target d;
        public final Map e;
        public Decoder.Factory f;
        public Function1 g;
        public Function1 h;
        public Function1 i;
        public SizeResolver j;
        public Scale k;
        public Precision l;
        public final Object m;

        public Builder(ImageRequest imageRequest, Context context) {
            this.a = context;
            this.b = imageRequest.u;
            this.c = imageRequest.b;
            this.d = imageRequest.c;
            this.e = imageRequest.d;
            Defined defined = imageRequest.t;
            this.f = imageRequest.f;
            this.g = defined.a;
            this.h = defined.b;
            this.i = defined.c;
            this.j = defined.d;
            this.k = defined.e;
            this.l = defined.f;
            this.m = imageRequest.s;
        }

        public final ImageRequest a() {
            Extras extrasA;
            Object obj = this.c;
            if (obj == null) {
                obj = NullRequestData.a;
            }
            Object obj2 = obj;
            Target target = this.d;
            Boolean bool = Boolean.FALSE;
            Map mapB = this.e;
            if (Intrinsics.a(mapB, bool)) {
                mapB.getClass();
                mapB = Collections_jvmCommonKt.b(TypeIntrinsics.b(mapB));
            } else if (mapB == null) {
                h9.q();
                return null;
            }
            Map map = mapB;
            map.getClass();
            Defaults defaults = this.b;
            FileSystem fileSystem = defaults.a;
            Decoder.Factory factory = this.f;
            CachePolicy cachePolicy = defaults.e;
            CachePolicy cachePolicy2 = defaults.f;
            CachePolicy cachePolicy3 = defaults.g;
            CoroutineContext coroutineContext = defaults.b;
            CoroutineContext coroutineContext2 = defaults.c;
            CoroutineContext coroutineContext3 = defaults.d;
            Function1 function1 = this.g;
            if (function1 == null) {
                function1 = defaults.h;
            }
            Function1 function2 = function1;
            Function1 function3 = this.h;
            if (function3 == null) {
                function3 = defaults.i;
            }
            Function1 function4 = function3;
            Function1 function5 = this.i;
            if (function5 == null) {
                function5 = defaults.j;
            }
            Function1 function6 = function5;
            SizeResolver sizeResolver = this.j;
            if (sizeResolver == null) {
                sizeResolver = defaults.k;
            }
            SizeResolver sizeResolver2 = sizeResolver;
            Scale scale = this.k;
            if (scale == null) {
                scale = defaults.l;
            }
            Scale scale2 = scale;
            Precision precision = this.l;
            if (precision == null) {
                precision = defaults.m;
            }
            Precision precision2 = precision;
            Object obj3 = this.m;
            if (obj3 instanceof Extras.Builder) {
                extrasA = ((Extras.Builder) obj3).a();
            } else {
                if (!(obj3 instanceof Extras)) {
                    h9.q();
                    return null;
                }
                extrasA = (Extras) obj3;
            }
            return new ImageRequest(this.a, obj2, target, map, fileSystem, factory, coroutineContext, coroutineContext2, coroutineContext3, cachePolicy, cachePolicy2, cachePolicy3, function2, function4, function6, sizeResolver2, scale2, precision2, extrasA, new Defined(this.g, this.h, this.i, this.j, this.k, this.l), this.b);
        }

        public Builder(Context context) {
            this.a = context;
            this.b = Defaults.o;
            this.c = null;
            this.d = null;
            this.e = EmptyMap.f;
            this.f = null;
            this.g = UtilsKt.b();
            this.h = UtilsKt.b();
            this.i = UtilsKt.b();
            this.j = null;
            this.k = null;
            this.l = null;
            this.m = Extras.b;
        }
    }
}
