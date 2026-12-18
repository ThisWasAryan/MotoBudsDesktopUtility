package coil3.memory;

import android.graphics.Bitmap;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.BitmapImage;
import coil3.EventListener;
import coil3.ExtrasKt;
import coil3.Image;
import coil3.RealImageLoader;
import coil3.key.Keyer;
import coil3.request.AndroidRequestService;
import coil3.request.CachePolicy;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import coil3.request.ImageRequests_androidKt;
import coil3.request.Options;
import coil3.size.Dimension;
import coil3.size.Precision;
import coil3.size.Scale;
import coil3.size.Size;
import defpackage.y5;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/memory/MemoryCacheService;", "", "Companion", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MemoryCacheService {
    public final RealImageLoader a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcoil3/memory/MemoryCacheService$Companion;", "", "", "TAG", "Ljava/lang/String;", "EXTRA_SIZE", "EXTRA_IS_SAMPLED", "EXTRA_DISK_CACHE_KEY", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[Scale.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Scale scale = Scale.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Precision.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                Precision precision = Precision.f;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MemoryCacheService(RealImageLoader realImageLoader, AndroidRequestService androidRequestService) {
        this.a = realImageLoader;
    }

    public final MemoryCache.Value a(ImageRequest imageRequest, MemoryCache.Key key, Size size, Scale scale) {
        boolean zB;
        int iAbs;
        CachePolicy cachePolicy = imageRequest.j;
        Precision precision = imageRequest.r;
        if (cachePolicy.f) {
            MemoryCache memoryCacheC = this.a.c();
            MemoryCache.Value valueB = memoryCacheC != null ? memoryCacheC.b(key) : null;
            if (valueB != null) {
                Image image = valueB.a;
                BitmapImage bitmapImage = image instanceof BitmapImage ? (BitmapImage) image : null;
                if (bitmapImage == null) {
                    zB = true;
                } else {
                    Bitmap.Config config = bitmapImage.a.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    zB = AndroidRequestService.b(imageRequest, config);
                }
                if (zB) {
                    String str = (String) key.b.get("coil#size");
                    if (str == null) {
                        Object obj = valueB.b.get("coil#is_sampled");
                        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                        if ((bool != null ? bool.booleanValue() : false) || (!Intrinsics.a(size, Size.c) && precision != Precision.g)) {
                            int c = image.getC();
                            int d = image.getD();
                            Size size2 = image instanceof BitmapImage ? (Size) ExtrasKt.a(imageRequest, ImageRequestsKt.a) : Size.c;
                            Dimension dimension = size.a;
                            int i = dimension instanceof Dimension.Pixels ? ((Dimension.Pixels) dimension).a : Integer.MAX_VALUE;
                            Dimension dimension2 = size2.a;
                            int iMin = Math.min(i, dimension2 instanceof Dimension.Pixels ? ((Dimension.Pixels) dimension2).a : Integer.MAX_VALUE);
                            Dimension dimension3 = size.b;
                            int i2 = dimension3 instanceof Dimension.Pixels ? ((Dimension.Pixels) dimension3).a : Integer.MAX_VALUE;
                            Dimension dimension4 = size2.b;
                            int iMin2 = Math.min(i2, dimension4 instanceof Dimension.Pixels ? ((Dimension.Pixels) dimension4).a : Integer.MAX_VALUE);
                            double d2 = ((double) iMin) / ((double) c);
                            double d3 = ((double) iMin2) / ((double) d);
                            int iOrdinal = ((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? Scale.g : scale).ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != 1) {
                                    y5.d();
                                    return null;
                                }
                                if (d2 < d3) {
                                    iAbs = Math.abs(iMin - c);
                                } else {
                                    iAbs = Math.abs(iMin2 - d);
                                    d2 = d3;
                                }
                            } else if (d2 > d3) {
                                iAbs = Math.abs(iMin - c);
                            } else {
                                iAbs = Math.abs(iMin2 - d);
                                d2 = d3;
                            }
                            if (iAbs > 1) {
                                int iOrdinal2 = precision.ordinal();
                                if (iOrdinal2 != 0) {
                                    if (iOrdinal2 != 1) {
                                        y5.d();
                                        return null;
                                    }
                                    if (d2 <= 1.0d) {
                                    }
                                } else if (d2 == 1.0d) {
                                }
                            }
                        }
                        return valueB;
                    }
                    if (str.equals(size.toString())) {
                        return valueB;
                    }
                }
            }
        }
        return null;
    }

    public final MemoryCache.Key b(ImageRequest imageRequest, Object obj, Options options, EventListener eventListener) {
        String strA;
        Map map = imageRequest.d;
        List list = this.a.d.c;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                strA = null;
                break;
            }
            Pair pair = (Pair) list.get(i);
            Keyer keyer = (Keyer) pair.f;
            if (((KClass) pair.g).p(obj)) {
                keyer.getClass();
                strA = keyer.a(obj, options);
                if (strA != null) {
                    break;
                }
            }
            i++;
        }
        if (strA == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        if (!((List) ExtrasKt.a(imageRequest, ImageRequests_androidKt.a)).isEmpty()) {
            linkedHashMap.put("coil#size", options.b.toString());
        }
        return new MemoryCache.Key(strA, linkedHashMap);
    }
}
