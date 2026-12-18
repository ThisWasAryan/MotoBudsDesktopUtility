package coil3.fetch;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.TypedValue;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.content.res.ResourcesCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import coil3.ExtrasKt;
import coil3.Image_androidKt;
import coil3.RealImageLoader;
import coil3.Uri;
import coil3.UriKt;
import coil3.decode.DataSource;
import coil3.decode.ResourceMetadata;
import coil3.decode.SourceImageSource;
import coil3.request.ImageRequests_androidKt;
import coil3.request.Options;
import coil3.size.Precision;
import coil3.util.ContextsKt;
import coil3.util.DrawableUtils;
import coil3.util.MimeTypeMap;
import coil3.util.Utils_androidKt;
import defpackage.h9;
import defpackage.j;
import defpackage.wa;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.Okio;
import okio.RealBufferedSource;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/fetch/ResourceUriFetcher;", "Lcoil3/fetch/Fetcher;", "Factory", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ResourceUriFetcher implements Fetcher {
    public final Uri a;
    public final Options b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcoil3/fetch/ResourceUriFetcher$Factory;", "Lcoil3/fetch/Fetcher$Factory;", "Lcoil3/Uri;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Factory implements Fetcher.Factory<Uri> {
        @Override // coil3.fetch.Fetcher.Factory
        public final Fetcher a(Object obj, Options options, RealImageLoader realImageLoader) {
            Uri uri = (Uri) obj;
            if (Intrinsics.a(uri.c, "android.resource")) {
                return new ResourceUriFetcher(uri, options);
            }
            return null;
        }
    }

    public ResourceUriFetcher(Uri uri, Options options) {
        this.a = uri;
        this.b = options;
    }

    @Override // coil3.fetch.Fetcher
    public final Object a(Continuation continuation) throws XmlPullParserException, IOException {
        Integer numD0;
        Drawable bitmapDrawable;
        Uri uri = this.a;
        String str = uri.d;
        if (str != null) {
            if (StringsKt.B(str)) {
                str = null;
            }
            if (str != null) {
                String str2 = (String) CollectionsKt.F(UriKt.c(uri));
                if (str2 == null || (numD0 = StringsKt.d0(str2)) == null) {
                    j.k(uri, "Invalid android.resource URI: ");
                    return null;
                }
                int iIntValue = numD0.intValue();
                Options options = this.b;
                Context context = options.a;
                Resources resources = str.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                String strB = MimeTypeMap.b(typedValue.string.toString());
                if (!Intrinsics.a(strB, "text/xml")) {
                    return new SourceFetchResult(new SourceImageSource(new RealBufferedSource(Okio.f(resources.openRawResource(iIntValue, new TypedValue()))), options.f, new ResourceMetadata(str, iIntValue)), strB, DataSource.h);
                }
                if (str.equals(context.getPackageName())) {
                    bitmapDrawable = ContextsKt.a(context, iIntValue);
                } else {
                    XmlResourceParser xml = resources.getXml(iIntValue);
                    int next = xml.next();
                    while (next != 2 && next != 1) {
                        next = xml.next();
                    }
                    if (next != 2) {
                        throw new XmlPullParserException("No start tag found.");
                    }
                    Drawable drawableB = ResourcesCompat.b(resources, iIntValue, context.getTheme());
                    if (drawableB == null) {
                        h9.g(wa.e(iIntValue, "Invalid resource ID: "));
                        return null;
                    }
                    bitmapDrawable = drawableB;
                }
                Bitmap.Config[] configArr = Utils_androidKt.a;
                boolean z = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof VectorDrawableCompat);
                if (z) {
                    bitmapDrawable = new BitmapDrawable(context.getResources(), DrawableUtils.a(bitmapDrawable, (Bitmap.Config) ExtrasKt.b(options, ImageRequests_androidKt.c), options.b, options.c, options.d == Precision.g));
                }
                return new ImageFetchResult(Image_androidKt.b(bitmapDrawable), z, DataSource.h);
            }
        }
        j.k(uri, "Invalid android.resource URI: ");
        return null;
    }
}
