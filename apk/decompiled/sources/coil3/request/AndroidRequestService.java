package coil3.request;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import coil3.Extras;
import coil3.ExtrasKt;
import coil3.RealImageLoader;
import coil3.size.Precision;
import coil3.size.Scale;
import coil3.size.Size;
import coil3.target.Target;
import coil3.target.ViewTarget;
import coil3.util.AndroidSystemCallbacks;
import coil3.util.HardwareBitmapService;
import coil3.util.HardwareBitmapsKt;
import coil3.util.Utils_androidKt;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.FileSystem;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/request/AndroidRequestService;", "Lcoil3/request/RequestService;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidRequestService implements RequestService {
    public final RealImageLoader a;
    public final HardwareBitmapService b = HardwareBitmapsKt.a();

    public AndroidRequestService(RealImageLoader realImageLoader, AndroidSystemCallbacks androidSystemCallbacks) {
        this.a = realImageLoader;
    }

    public static Lifecycle a(ImageRequest imageRequest) {
        Target target = imageRequest.c;
        Object context = target instanceof ViewTarget ? ((ViewTarget) target).d().getContext() : imageRequest.a;
        while (!(context instanceof LifecycleOwner)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return ((LifecycleOwner) context).getK();
    }

    public static boolean b(ImageRequest imageRequest, Bitmap.Config config) {
        if (config == Bitmap.Config.HARDWARE) {
            if (!((Boolean) ExtrasKt.a(imageRequest, ImageRequests_androidKt.h)).booleanValue()) {
                return false;
            }
            Target target = imageRequest.c;
            if (target instanceof ViewTarget) {
                View viewD = ((ViewTarget) target).d();
                if (viewD.isAttachedToWindow() && !viewD.isHardwareAccelerated()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final Options c(ImageRequest imageRequest, Size size) {
        boolean z;
        Context context = imageRequest.a;
        Scale scale = imageRequest.q;
        Precision precision = imageRequest.r;
        FileSystem fileSystem = imageRequest.e;
        CachePolicy cachePolicy = imageRequest.j;
        CachePolicy cachePolicy2 = imageRequest.k;
        CachePolicy cachePolicy3 = imageRequest.l;
        Extras.Key key = ImageRequests_androidKt.c;
        Bitmap.Config config = (Bitmap.Config) ExtrasKt.a(imageRequest, key);
        Extras.Key key2 = ImageRequests_androidKt.i;
        boolean zBooleanValue = ((Boolean) ExtrasKt.a(imageRequest, key2)).booleanValue();
        Extras.Key key3 = ImageRequests_androidKt.a;
        boolean z2 = ((List) ExtrasKt.a(imageRequest, key3)).isEmpty() || ArraysKt.h(Utils_androidKt.a, (Bitmap.Config) ExtrasKt.a(imageRequest, key));
        if (((Bitmap.Config) ExtrasKt.a(imageRequest, key)) != Bitmap.Config.HARDWARE) {
            z = true;
        } else if (b(imageRequest, (Bitmap.Config) ExtrasKt.a(imageRequest, key))) {
            this.b.getClass();
            z = true;
        } else {
            z = false;
        }
        if (!z2 || !z) {
            config = Bitmap.Config.ARGB_8888;
        }
        boolean z3 = zBooleanValue && ((List) ExtrasKt.a(imageRequest, key3)).isEmpty() && config != Bitmap.Config.ALPHA_8;
        Extras.Builder builder = new Extras.Builder(MapsKt.i(imageRequest.u.n.a, imageRequest.s.a));
        Bitmap.Config config2 = (Bitmap.Config) ExtrasKt.a(imageRequest, key);
        LinkedHashMap linkedHashMap = builder.a;
        if (config != config2) {
            if (config != null) {
                linkedHashMap.put(key, config);
            } else {
                linkedHashMap.remove(key);
            }
        }
        if (z3 != ((Boolean) ExtrasKt.a(imageRequest, key2)).booleanValue()) {
            linkedHashMap.put(key2, Boolean.valueOf(z3));
        }
        return new Options(context, size, scale, precision, null, fileSystem, cachePolicy, cachePolicy2, cachePolicy3, builder.a());
    }
}
