package defpackage;

import android.content.Context;
import coil3.ComponentRegistry;
import coil3.Extras;
import coil3.ImageLoader;
import coil3.RealImageLoader;
import coil3.SingletonImageLoader;
import coil3.SingletonImageLoaderKt;
import coil3.request.ImageRequest;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kc implements SingletonImageLoader.Factory {
    @Override // coil3.SingletonImageLoader.Factory
    public final RealImageLoader a(Context context) {
        kc kcVar = SingletonImageLoaderKt.a;
        ImageLoader.Builder builder = new ImageLoader.Builder(context);
        Extras.Key key = SingletonImageLoaderKt.b;
        Unit unit = Unit.a;
        Extras.Builder builder2 = builder.c;
        builder2.a.put(key, unit);
        Extras extrasA = builder2.a();
        ImageRequest.Defaults defaults = builder.b;
        ImageRequest.Defaults defaults2 = new ImageRequest.Defaults(defaults.a, defaults.b, defaults.c, defaults.d, defaults.e, defaults.f, defaults.g, defaults.h, defaults.i, defaults.j, defaults.k, defaults.l, defaults.m, extrasA);
        Lazy lazyB = LazyKt.b(new o(18, builder));
        Lazy lazyB2 = LazyKt.b(new v5(17));
        EmptyList emptyList = EmptyList.f;
        return new RealImageLoader(new RealImageLoader.Options(builder.a, defaults2, lazyB, lazyB2, new ComponentRegistry(emptyList, emptyList, emptyList, emptyList, emptyList)));
    }
}
