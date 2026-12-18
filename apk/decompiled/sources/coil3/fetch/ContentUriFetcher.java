package coil3.fetch;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.RealImageLoader;
import coil3.Uri;
import coil3.UriKt;
import coil3.decode.ContentMetadata;
import coil3.decode.DataSource;
import coil3.decode.SourceImageSource;
import coil3.request.Options;
import coil3.size.Dimension;
import coil3.size.Size;
import defpackage.j;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Okio;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/fetch/ContentUriFetcher;", "Lcoil3/fetch/Fetcher;", "Factory", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ContentUriFetcher implements Fetcher {
    public final Uri a;
    public final Options b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcoil3/fetch/ContentUriFetcher$Factory;", "Lcoil3/fetch/Fetcher$Factory;", "Lcoil3/Uri;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Factory implements Fetcher.Factory<Uri> {
        @Override // coil3.fetch.Fetcher.Factory
        public final Fetcher a(Object obj, Options options, RealImageLoader realImageLoader) {
            Uri uri = (Uri) obj;
            if (Intrinsics.a(uri.c, "content")) {
                return new ContentUriFetcher(uri, options);
            }
            return null;
        }
    }

    public ContentUriFetcher(Uri uri, Options options) {
        this.a = uri;
        this.b = options;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    @Override // coil3.fetch.Fetcher
    public final Object a(Continuation continuation) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        List listC;
        int size;
        Bundle bundle;
        Uri uri = this.a;
        android.net.Uri uri2 = android.net.Uri.parse(uri.a);
        Options options = this.b;
        ContentResolver contentResolver = options.a.getContentResolver();
        String str = uri.d;
        if (Intrinsics.a(str, "com.android.contacts") && Intrinsics.a(CollectionsKt.F(UriKt.c(uri)), "display_photo")) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri2, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                j.j(uri2, "'.", "Unable to find a contact photo associated with '");
                return null;
            }
        } else if (Intrinsics.a(str, "media") && (size = (listC = UriKt.c(uri)).size()) >= 3 && Intrinsics.a(listC.get(size - 3), "audio") && Intrinsics.a(listC.get(size - 2), "albums")) {
            Size size2 = options.b;
            Dimension dimension = size2.a;
            Dimension.Pixels pixels = dimension instanceof Dimension.Pixels ? (Dimension.Pixels) dimension : null;
            if (pixels != null) {
                int i = pixels.a;
                Dimension dimension2 = size2.b;
                Dimension.Pixels pixels2 = dimension2 instanceof Dimension.Pixels ? (Dimension.Pixels) dimension2 : null;
                if (pixels2 != null) {
                    int i2 = pixels2.a;
                    bundle = new Bundle(1);
                    bundle.putParcelable("android.content.extra.SIZE", new Point(i, i2));
                } else {
                    bundle = null;
                }
            } else {
                bundle = null;
            }
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uri2, "image/*", bundle, null);
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                j.j(uri2, "'.", "Unable to find a music thumbnail associated with '");
                return null;
            }
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri2, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                j.j(uri2, "'.", "Unable to open '");
                return null;
            }
        }
        return new SourceFetchResult(new SourceImageSource(new RealBufferedSource(Okio.f(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), options.f, new ContentMetadata(assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uri2), DataSource.h);
    }
}
