package coil3.decode;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.exifinterface.media.ExifInterface;
import coil3.Extras;
import coil3.ExtrasKt;
import coil3.Image_androidKt;
import coil3.fetch.SourceFetchResult;
import coil3.request.ImageRequestsKt;
import coil3.request.ImageRequests_androidKt;
import coil3.request.Options;
import coil3.size.Precision;
import coil3.size.Scale;
import coil3.size.Size;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreAndMutexImpl;
import okio.Buffer;
import okio.ForwardingSource;
import okio.PeekSource;
import okio.RealBufferedSource;
import okio.RealBufferedSource$inputStream$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcoil3/decode/BitmapFactoryDecoder;", "Lcoil3/decode/Decoder;", "Factory", "ExceptionCatchingSource", "Companion", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BitmapFactoryDecoder implements Decoder {
    public final ImageSource a;
    public final Options b;
    public final Semaphore c;
    public final ExifOrientationStrategy d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcoil3/decode/BitmapFactoryDecoder$Companion;", "", "", "DEFAULT_MAX_PARALLELISM", "I", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/decode/BitmapFactoryDecoder$ExceptionCatchingSource;", "Lokio/ForwardingSource;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class ExceptionCatchingSource extends ForwardingSource {
        public Exception g;

        @Override // okio.ForwardingSource, okio.Source
        public final long p1(Buffer buffer, long j) throws Exception {
            try {
                return super.p1(buffer, j);
            } catch (Exception e) {
                this.g = e;
                throw e;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/decode/BitmapFactoryDecoder$Factory;", "Lcoil3/decode/Decoder$Factory;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Factory implements Decoder.Factory {
        public final Semaphore a;
        public final ExifOrientationStrategy b;

        public Factory(Semaphore semaphore, ExifOrientationStrategy exifOrientationStrategy) {
            this.a = semaphore;
            this.b = exifOrientationStrategy;
        }

        @Override // coil3.decode.Decoder.Factory
        public final Decoder a(SourceFetchResult sourceFetchResult, Options options) {
            return new BitmapFactoryDecoder(sourceFetchResult.a, options, this.a, this.b);
        }
    }

    public BitmapFactoryDecoder(ImageSource imageSource, Options options, Semaphore semaphore, ExifOrientationStrategy exifOrientationStrategy) {
        this.a = imageSource;
        this.b = options;
        this.c = semaphore;
        this.d = exifOrientationStrategy;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v15, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [kotlinx.coroutines.sync.Semaphore] */
    @Override // coil3.decode.Decoder
    public final Object a(Continuation continuation) throws Throwable {
        BitmapFactoryDecoder$decode$1 bitmapFactoryDecoder$decode$1;
        Object obj;
        Throwable th;
        ?? r7;
        if (continuation instanceof BitmapFactoryDecoder$decode$1) {
            bitmapFactoryDecoder$decode$1 = (BitmapFactoryDecoder$decode$1) continuation;
            int i = bitmapFactoryDecoder$decode$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                bitmapFactoryDecoder$decode$1.m = i - Integer.MIN_VALUE;
            } else {
                bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, (ContinuationImpl) continuation);
            }
        } else {
            bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, (ContinuationImpl) continuation);
        }
        Object obj2 = bitmapFactoryDecoder$decode$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = bitmapFactoryDecoder$decode$1.m;
        try {
            if (i2 == 0) {
                ResultKt.b(obj2);
                bitmapFactoryDecoder$decode$1.i = this;
                obj = this.c;
                bitmapFactoryDecoder$decode$1.j = obj;
                bitmapFactoryDecoder$decode$1.m = 1;
                if (((SemaphoreAndMutexImpl) obj).b(bitmapFactoryDecoder$decode$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r7 = (Semaphore) bitmapFactoryDecoder$decode$1.i;
                try {
                    ResultKt.b(obj2);
                    r7 = r7;
                    DecodeResult decodeResult = (DecodeResult) obj2;
                    r7.c();
                    return decodeResult;
                } catch (Throwable th2) {
                    th = th2;
                    r7.c();
                    throw th;
                }
            }
            Semaphore semaphore = (Semaphore) bitmapFactoryDecoder$decode$1.j;
            BitmapFactoryDecoder bitmapFactoryDecoder = (BitmapFactoryDecoder) bitmapFactoryDecoder$decode$1.i;
            ResultKt.b(obj2);
            obj = semaphore;
            this = bitmapFactoryDecoder;
            Function0 function0 = new Function0() { // from class: coil3.decode.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws Exception {
                    ExifData exifData;
                    Rect rect;
                    boolean z;
                    Bitmap bitmapCreateBitmap;
                    int i3;
                    int iMin;
                    double dMax;
                    int i4;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    BitmapFactoryDecoder bitmapFactoryDecoder2 = this.f;
                    Options options2 = bitmapFactoryDecoder2.b;
                    BitmapFactoryDecoder.ExceptionCatchingSource exceptionCatchingSource = new BitmapFactoryDecoder.ExceptionCatchingSource(bitmapFactoryDecoder2.a.I1());
                    RealBufferedSource realBufferedSource = new RealBufferedSource(exceptionCatchingSource);
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(new RealBufferedSource$inputStream$1(new RealBufferedSource(new PeekSource(realBufferedSource))), null, options);
                    Exception exc = exceptionCatchingSource.g;
                    if (exc != null) {
                        throw exc;
                    }
                    options.inJustDecodeBounds = false;
                    Paint paint = ExifUtils.a;
                    if (bitmapFactoryDecoder2.d.a(options.outMimeType)) {
                        ExifInterface exifInterface = new ExifInterface(new ExifInterfaceInputStream(new RealBufferedSource$inputStream$1(new RealBufferedSource(new PeekSource(realBufferedSource)))));
                        int iC = exifInterface.c();
                        boolean z2 = iC == 2 || iC == 7 || iC == 4 || iC == 5;
                        switch (exifInterface.c()) {
                            case 3:
                            case 4:
                                i4 = 180;
                                break;
                            case 5:
                            case 8:
                                i4 = 270;
                                break;
                            case 6:
                            case 7:
                                i4 = 90;
                                break;
                            default:
                                i4 = 0;
                                break;
                        }
                        exifData = new ExifData(i4, z2);
                    } else {
                        exifData = ExifData.c;
                    }
                    int i5 = exifData.b;
                    boolean z3 = exifData.a;
                    Exception exc2 = exceptionCatchingSource.g;
                    if (exc2 != null) {
                        throw exc2;
                    }
                    options.inMutable = false;
                    Extras.Key key = ImageRequests_androidKt.d;
                    ColorSpace colorSpace = (ColorSpace) ExtrasKt.b(options2, key);
                    Context context = options2.a;
                    if (colorSpace != null) {
                        options.inPreferredColorSpace = (ColorSpace) ExtrasKt.b(options2, key);
                    }
                    options.inPremultiplied = ((Boolean) ExtrasKt.b(options2, ImageRequests_androidKt.e)).booleanValue();
                    Bitmap.Config config = (Bitmap.Config) ExtrasKt.b(options2, ImageRequests_androidKt.c);
                    if ((z3 || i5 > 0) && (config == null || config == Bitmap.Config.HARDWARE)) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    if (((Boolean) ExtrasKt.b(options2, ImageRequests_androidKt.i)).booleanValue() && config == Bitmap.Config.ARGB_8888 && Intrinsics.a(options.outMimeType, "image/jpeg")) {
                        config = Bitmap.Config.RGB_565;
                    }
                    Bitmap.Config config2 = options.outConfig;
                    Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
                    if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
                        config = config3;
                    }
                    options.inPreferredConfig = config;
                    int i6 = options.outWidth;
                    if (i6 <= 0 || (i3 = options.outHeight) <= 0) {
                        rect = null;
                        options.inSampleSize = 1;
                        z = false;
                        options.inScaled = false;
                    } else {
                        int i7 = (i5 == 90 || i5 == 270) ? i3 : i6;
                        if (i5 != 90 && i5 != 270) {
                            i6 = i3;
                        }
                        Size size = options2.b;
                        Scale scale = options2.c;
                        long jA = DecodeUtils.a(i7, i6, size, scale, (Size) ExtrasKt.b(options2, ImageRequestsKt.a));
                        int i8 = (int) (jA >> 32);
                        int i9 = (int) (jA & 4294967295L);
                        int iHighestOneBit = Integer.highestOneBit(i7 / i8);
                        int iHighestOneBit2 = Integer.highestOneBit(i6 / i9);
                        rect = null;
                        int iOrdinal = scale.ordinal();
                        if (iOrdinal == 0) {
                            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                        } else {
                            if (iOrdinal != 1) {
                                y5.d();
                                return null;
                            }
                            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                        }
                        if (iMin < 1) {
                            iMin = 1;
                        }
                        options.inSampleSize = iMin;
                        double d = iMin;
                        double d2 = ((double) i6) / d;
                        double d3 = ((double) i8) / (((double) i7) / d);
                        double d4 = ((double) i9) / d2;
                        int iOrdinal2 = scale.ordinal();
                        if (iOrdinal2 == 0) {
                            dMax = Math.max(d3, d4);
                        } else {
                            if (iOrdinal2 != 1) {
                                y5.d();
                                return null;
                            }
                            dMax = Math.min(d3, d4);
                        }
                        if (options2.d == Precision.g && dMax > 1.0d) {
                            dMax = 1.0d;
                        }
                        boolean z4 = dMax == 1.0d;
                        options.inScaled = !z4;
                        if (!z4) {
                            if (dMax > 1.0d) {
                                options.inDensity = MathKt.a(2.147483647E9d / dMax);
                                options.inTargetDensity = Integer.MAX_VALUE;
                            } else {
                                options.inDensity = Integer.MAX_VALUE;
                                options.inTargetDensity = MathKt.a(2.147483647E9d * dMax);
                            }
                        }
                        z = false;
                    }
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new RealBufferedSource$inputStream$1(realBufferedSource), rect, options);
                        realBufferedSource.close();
                        Exception exc3 = exceptionCatchingSource.g;
                        if (exc3 != null) {
                            throw exc3;
                        }
                        if (bitmapDecodeStream == null) {
                            j.m("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                            return null;
                        }
                        bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                        if (z3 != 0 || i5 > 0) {
                            Matrix matrix = new Matrix();
                            float width = bitmapDecodeStream.getWidth() / 2.0f;
                            float height = bitmapDecodeStream.getHeight() / 2.0f;
                            if (z3) {
                                matrix.postScale(-1.0f, 1.0f, width, height);
                            }
                            if (i5 > 0) {
                                matrix.postRotate(i5, width, height);
                            }
                            RectF rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                            matrix.mapRect(rectF);
                            float f = rectF.left;
                            if (f != 0.0f || rectF.top != 0.0f) {
                                matrix.postTranslate(-f, -rectF.top);
                            }
                            if (i5 == 90 || i5 == 270) {
                                int height2 = bitmapDecodeStream.getHeight();
                                int width2 = bitmapDecodeStream.getWidth();
                                Bitmap.Config config4 = bitmapDecodeStream.getConfig();
                                if (config4 == null) {
                                    config4 = Bitmap.Config.ARGB_8888;
                                }
                                bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config4);
                            } else {
                                int width3 = bitmapDecodeStream.getWidth();
                                int height3 = bitmapDecodeStream.getHeight();
                                Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                                if (config5 == null) {
                                    config5 = Bitmap.Config.ARGB_8888;
                                }
                                bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                            }
                            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, ExifUtils.a);
                            bitmapDecodeStream.recycle();
                            bitmapDecodeStream = bitmapCreateBitmap;
                        }
                        return new DecodeResult(Image_androidKt.b(new BitmapDrawable(context.getResources(), bitmapDecodeStream)), (options.inSampleSize > 1 || options.inScaled) ? true : z);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.a(realBufferedSource, th3);
                            throw th4;
                        }
                    }
                }
            };
            bitmapFactoryDecoder$decode$1.i = obj;
            bitmapFactoryDecoder$decode$1.j = null;
            bitmapFactoryDecoder$decode$1.m = 2;
            Object objA = InterruptibleKt.a(EmptyCoroutineContext.f, function0, bitmapFactoryDecoder$decode$1);
            if (objA != coroutineSingletons) {
                Object obj3 = obj;
                obj2 = objA;
                r7 = obj3;
                DecodeResult decodeResult2 = (DecodeResult) obj2;
                r7.c();
                return decodeResult2;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Object obj4 = obj;
            th = th3;
            r7 = obj4;
            r7.c();
            throw th;
        }
    }
}
