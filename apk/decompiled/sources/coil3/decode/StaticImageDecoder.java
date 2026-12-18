package coil3.decode;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Size;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.BitmapImage;
import coil3.Extras;
import coil3.ExtrasKt;
import coil3.fetch.SourceFetchResult;
import coil3.request.ImageRequestsKt;
import coil3.request.ImageRequests_androidKt;
import coil3.request.Options;
import coil3.size.Precision;
import defpackage.e8;
import defpackage.j;
import defpackage.sc;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreAndMutexImpl;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/decode/StaticImageDecoder;", "Lcoil3/decode/Decoder;", "Factory", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class StaticImageDecoder implements Decoder {
    public final ImageDecoder.Source a;
    public final AutoCloseable b;
    public final Options c;
    public final Semaphore d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/decode/StaticImageDecoder$Factory;", "Lcoil3/decode/Decoder$Factory;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Factory implements Decoder.Factory {
        public final Semaphore a;

        public Factory(Semaphore semaphore) {
            this.a = semaphore;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x007b  */
        /* JADX WARN: Code duplicated, block: B:25:0x007f  */
        /* JADX WARN: Code duplicated, block: B:26:0x0088  */
        @Override // coil3.decode.Decoder.Factory
        public final Decoder a(SourceFetchResult sourceFetchResult, Options options) {
            ImageDecoder.Source sourceCreateSource;
            Path pathK1;
            Bitmap.Config configA = ImageRequests_androidKt.a(options);
            Context context = options.a;
            if (configA == Bitmap.Config.ARGB_8888 || configA == Bitmap.Config.HARDWARE) {
                ImageSource imageSource = sourceFetchResult.a;
                if (imageSource.getF() != FileSystem.f || (pathK1 = imageSource.k1()) == null) {
                    ImageSource.Metadata g = imageSource.getG();
                    if (g instanceof AssetMetadata) {
                        sourceCreateSource = ImageDecoder.createSource(context.getAssets(), ((AssetMetadata) g).a);
                    } else if (g instanceof ContentMetadata) {
                        try {
                            AssetFileDescriptor assetFileDescriptor = ((ContentMetadata) g).a;
                            Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                            sourceCreateSource = ImageDecoder.createSource(new e8(3, assetFileDescriptor));
                        } catch (ErrnoException unused) {
                            sourceCreateSource = null;
                        }
                    } else if (g instanceof ResourceMetadata) {
                        ResourceMetadata resourceMetadata = (ResourceMetadata) g;
                        if (resourceMetadata.a.equals(context.getPackageName())) {
                            sourceCreateSource = ImageDecoder.createSource(context.getResources(), resourceMetadata.b);
                        } else if (g instanceof ByteBufferMetadata) {
                            sourceCreateSource = ImageDecoder.createSource(((ByteBufferMetadata) g).a);
                        } else {
                            sourceCreateSource = null;
                        }
                    } else if (g instanceof ByteBufferMetadata) {
                        sourceCreateSource = ImageDecoder.createSource(((ByteBufferMetadata) g).a);
                    } else {
                        sourceCreateSource = null;
                    }
                } else {
                    sourceCreateSource = ImageDecoder.createSource(pathK1.toFile());
                }
                if (sourceCreateSource != null) {
                    return new StaticImageDecoder(sourceCreateSource, sourceFetchResult.a, options, this.a);
                }
            }
            return null;
        }
    }

    public StaticImageDecoder(ImageDecoder.Source source, AutoCloseable autoCloseable, Options options, Semaphore semaphore) {
        this.a = source;
        this.b = autoCloseable;
        this.c = options;
        this.d = semaphore;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // coil3.decode.Decoder
    public final Object a(Continuation continuation) throws DispatchException {
        StaticImageDecoder$decode$1 staticImageDecoder$decode$1;
        ?? r6;
        if (continuation instanceof StaticImageDecoder$decode$1) {
            staticImageDecoder$decode$1 = (StaticImageDecoder$decode$1) continuation;
            int i = staticImageDecoder$decode$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                staticImageDecoder$decode$1.m = i - Integer.MIN_VALUE;
            } else {
                staticImageDecoder$decode$1 = new StaticImageDecoder$decode$1(this, (ContinuationImpl) continuation);
            }
        } else {
            staticImageDecoder$decode$1 = new StaticImageDecoder$decode$1(this, (ContinuationImpl) continuation);
        }
        Object obj = staticImageDecoder$decode$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = staticImageDecoder$decode$1.m;
        if (i2 == 0) {
            ResultKt.b(obj);
            staticImageDecoder$decode$1.i = this;
            Object obj2 = this.d;
            staticImageDecoder$decode$1.j = obj2;
            staticImageDecoder$decode$1.m = 1;
            Object objB = ((SemaphoreAndMutexImpl) obj2).b(staticImageDecoder$decode$1);
            r6 = obj2;
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Semaphore semaphore = (Semaphore) staticImageDecoder$decode$1.j;
            StaticImageDecoder staticImageDecoder = staticImageDecoder$decode$1.i;
            ResultKt.b(obj);
            r6 = semaphore;
            this = staticImageDecoder;
        }
        try {
            AutoCloseable autoCloseable = this.b;
            try {
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                DecodeResult decodeResult = new DecodeResult(new BitmapImage(ImageDecoder.decodeBitmap(this.a, new ImageDecoder.OnHeaderDecodedListener() { // from class: coil3.decode.StaticImageDecoder$decode$lambda$2$lambda$1$$inlined$decodeBitmap$1
                    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                        Size size = imageInfo.getSize();
                        int width = size.getWidth();
                        int height = size.getHeight();
                        Options options = this.a.c;
                        long jA = DecodeUtils.a(width, height, options.b, options.c, (coil3.size.Size) ExtrasKt.b(options, ImageRequestsKt.a));
                        int i3 = (int) (jA >> 32);
                        int i4 = (int) (jA & 4294967295L);
                        if (width > 0 && height > 0 && (width != i3 || height != i4)) {
                            double dB = DecodeUtils.b(width, height, i3, i4, options.c);
                            boolean z = dB < 1.0d;
                            booleanRef.f = z;
                            if (z || options.d == Precision.f) {
                                imageDecoder.setTargetSize(MathKt.a(((double) width) * dB), MathKt.a(dB * ((double) height)));
                            }
                        }
                        imageDecoder.setOnPartialImageListener(new sc());
                        imageDecoder.setAllocator(ImageRequests_androidKt.a(options) == Bitmap.Config.HARDWARE ? 3 : 1);
                        imageDecoder.setMemorySizePolicy(!((Boolean) ExtrasKt.b(options, ImageRequests_androidKt.i)).booleanValue() ? 1 : 0);
                        Extras.Key key = ImageRequests_androidKt.d;
                        if (((ColorSpace) ExtrasKt.b(options, key)) != null) {
                            imageDecoder.setTargetColorSpace((ColorSpace) ExtrasKt.b(options, key));
                        }
                        imageDecoder.setUnpremultipliedRequired(!((Boolean) ExtrasKt.b(options, ImageRequests_androidKt.e)).booleanValue());
                    }
                })), booleanRef.f);
                AutoCloseableKt.a(autoCloseable, null);
                r6.c();
                return decodeResult;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.a(autoCloseable, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            r6.c();
            throw th3;
        }
    }
}
