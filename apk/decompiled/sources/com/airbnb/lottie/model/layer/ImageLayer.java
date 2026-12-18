package com.airbnb.lottie.model.layer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ImageLayer extends BaseLayer {
    public final LPaint C;
    public final Rect D;
    public final Rect E;
    public final LottieImageAsset F;
    public ValueCallbackKeyframeAnimation G;
    public ValueCallbackKeyframeAnimation H;

    public ImageLayer(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.C = new LPaint(3);
        this.D = new Rect();
        this.E = new Rect();
        String str = layer.g;
        LottieComposition lottieComposition = lottieDrawable.f;
        this.F = lottieComposition == null ? null : (LottieImageAsset) lottieComposition.d.get(str);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        LottieImageAsset lottieImageAsset = this.F;
        if (lottieImageAsset != null) {
            float fC = Utils.c();
            rectF.set(0.0f, 0.0f, lottieImageAsset.a * fC, lottieImageAsset.b * fC);
            this.n.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public final void f(LottieValueCallback lottieValueCallback, Object obj) {
        super.f(lottieValueCallback, obj);
        if (obj == LottieProperty.F) {
            this.G = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
        } else if (obj == LottieProperty.I) {
            this.H = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x011b  */
    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public final void k(Canvas canvas, Matrix matrix, int i) {
        ImageAssetManager imageAssetManager;
        Bitmap bitmap;
        Bitmap bitmapDecodeStream;
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.H;
        LottieDrawable lottieDrawable = this.o;
        LottieImageAsset lottieImageAsset = this.F;
        if (valueCallbackKeyframeAnimation == null || (bitmap = (Bitmap) valueCallbackKeyframeAnimation.f()) == null) {
            String str = this.p.g;
            if (lottieDrawable.getCallback() == null) {
                imageAssetManager = null;
            } else {
                ImageAssetManager imageAssetManager2 = lottieDrawable.m;
                if (imageAssetManager2 != null) {
                    Drawable.Callback callback = lottieDrawable.getCallback();
                    Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                    Context context2 = imageAssetManager2.a;
                    if ((context != null || context2 != null) && !context2.equals(context)) {
                        lottieDrawable.m = null;
                    }
                }
                if (lottieDrawable.m == null) {
                    lottieDrawable.m = new ImageAssetManager(lottieDrawable.getCallback(), lottieDrawable.n, lottieDrawable.o, lottieDrawable.f.d);
                }
                imageAssetManager = lottieDrawable.m;
            }
            if (imageAssetManager != null) {
                String str2 = imageAssetManager.b;
                LottieImageAsset lottieImageAsset2 = (LottieImageAsset) imageAssetManager.d.get(str);
                if (lottieImageAsset2 == null) {
                    bitmap = null;
                } else {
                    Bitmap bitmap2 = lottieImageAsset2.d;
                    if (bitmap2 != null) {
                        bitmap = bitmap2;
                    } else {
                        ImageAssetDelegate imageAssetDelegate = imageAssetManager.c;
                        if (imageAssetDelegate != null) {
                            bitmapDecodeStream = imageAssetDelegate.a();
                            if (bitmapDecodeStream != null) {
                                imageAssetManager.a(str, bitmapDecodeStream);
                            }
                        } else {
                            String str3 = lottieImageAsset2.c;
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = true;
                            options.inDensity = 160;
                            if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                                try {
                                    if (TextUtils.isEmpty(str2)) {
                                        throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                    }
                                    try {
                                        bitmapDecodeStream = BitmapFactory.decodeStream(imageAssetManager.a.getAssets().open(str2 + str3), null, options);
                                        int i2 = lottieImageAsset2.a;
                                        int i3 = lottieImageAsset2.b;
                                        ThreadLocal threadLocal = Utils.a;
                                        if (bitmapDecodeStream.getWidth() != i2 || bitmapDecodeStream.getHeight() != i3) {
                                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i2, i3, true);
                                            bitmapDecodeStream.recycle();
                                            bitmapDecodeStream = bitmapCreateScaledBitmap;
                                        }
                                        imageAssetManager.a(str, bitmapDecodeStream);
                                    } catch (IllegalArgumentException e) {
                                        Logger.c("Unable to decode image.", e);
                                        bitmap = null;
                                    }
                                } catch (IOException e2) {
                                    Logger.c("Unable to open asset.", e2);
                                }
                            } else {
                                try {
                                    byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                    bitmapDecodeStream = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                    imageAssetManager.a(str, bitmapDecodeStream);
                                } catch (IllegalArgumentException e3) {
                                    Logger.c("data URL did not have correct base64 format.", e3);
                                    bitmap = null;
                                }
                            }
                        }
                        bitmap = bitmapDecodeStream;
                    }
                }
            } else {
                bitmap = null;
            }
            if (bitmap == null) {
                bitmap = lottieImageAsset != null ? lottieImageAsset.d : null;
            }
        }
        if (bitmap == null || bitmap.isRecycled() || lottieImageAsset == null) {
            return;
        }
        float fC = Utils.c();
        LPaint lPaint = this.C;
        lPaint.setAlpha(i);
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = this.G;
        if (valueCallbackKeyframeAnimation2 != null) {
            lPaint.setColorFilter((ColorFilter) valueCallbackKeyframeAnimation2.f());
        }
        canvas.save();
        canvas.concat(matrix);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Rect rect = this.D;
        rect.set(0, 0, width, height);
        boolean z = lottieDrawable.t;
        Rect rect2 = this.E;
        if (z) {
            rect2.set(0, 0, (int) (lottieImageAsset.a * fC), (int) (lottieImageAsset.b * fC));
        } else {
            rect2.set(0, 0, (int) (bitmap.getWidth() * fC), (int) (bitmap.getHeight() * fC));
        }
        canvas.drawBitmap(bitmap, rect, rect2, lPaint);
        canvas.restore();
    }
}
