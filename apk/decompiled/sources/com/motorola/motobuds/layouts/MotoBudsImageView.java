package com.motorola.motobuds.layouts;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import coil3.Extras;
import coil3.ImageLoader;
import coil3.Image_androidKt;
import coil3.SingletonImageLoader;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import coil3.target.ImageViewTarget;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.Logger;
import defpackage.d8;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/motorola/motobuds/layouts/MotoBudsImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "modelId", "", "setModelId", "(Ljava/lang/String;)V", "colorId", "setColorId", "Lcom/motorola/motobuds/common/AssetManagerUtil$IMAGE;", "src", "setImageSrc", "(Lcom/motorola/motobuds/common/AssetManagerUtil$IMAGE;)V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoBudsImageView extends AppCompatImageView {
    public static final String l;
    public AssetManagerUtil.MODEL i;
    public AssetManagerUtil.IMAGE j;
    public int k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/layouts/MotoBudsImageView$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        l = Logger.Companion.a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsImageView(Context context) {
        super(context);
        context.getClass();
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        this.i = AssetManagerUtil.MODEL.e;
        this.j = AssetManagerUtil.IMAGE.CASE_CLOSED;
        this.k = -1;
        c(null);
    }

    public final void c(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.e);
        typedArrayObtainStyledAttributes.getClass();
        try {
            String string = typedArrayObtainStyledAttributes.getString(3);
            if (string == null) {
                string = "";
            }
            AssetManagerUtil.IMAGE image = AssetManagerUtil.IMAGE.CASE_CLOSED;
            int i = typedArrayObtainStyledAttributes.getInt(2, 1);
            for (AssetManagerUtil.IMAGE image2 : (AbstractList) AssetManagerUtil.IMAGE.n) {
                if (image2.ordinal() == i) {
                    image = image2;
                    break;
                }
            }
            this.j = image;
            d(string, String.valueOf(typedArrayObtainStyledAttributes.getInt(1, 0)));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void d(String str, String str2) throws IOException {
        int i;
        str.getClass();
        str2.getClass();
        Log.d(l, "setDeviceData: modelId: " + str + ", colorId: " + str2);
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        this.i = AssetManagerUtil.MODEL.Companion.b(str, 6, null);
        try {
            i = Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            i = 0;
        }
        this.k = i;
        e();
    }

    public final void e() throws IOException {
        AssetManager assets = getContext().getAssets();
        AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
        String strH = AssetManagerUtil.h(this.i, this.k, this.j);
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        String strH2 = AssetManagerUtil.h(AssetManagerUtil.MODEL.Companion.a(this.i), this.k, this.j);
        assets.getClass();
        boolean zB = AssetManagerUtil.b(assets, strH);
        String str = l;
        if (zB) {
            setImageDrawable(AssetManagerUtil.g(assets, strH));
        } else {
            Context applicationContext = getContext().getApplicationContext();
            applicationContext.getClass();
            assetManagerUtil.k(applicationContext, this.i, this.k);
            strH = AssetManagerUtil.i(this.i, this.k, this.j);
            Drawable drawableG = AssetManagerUtil.g(assets, strH2);
            Log.d(str, "setImageForModelId: Imageurl: " + strH);
            ImageLoader imageLoaderA = SingletonImageLoader.a(getContext());
            ImageRequest.Builder builder = new ImageRequest.Builder(getContext());
            builder.c = strH;
            Extras.Key key = ImageRequests_androidKt.a;
            builder.d = new ImageViewTarget(this);
            int i = 1;
            builder.i = new d8(i, drawableG != null ? Image_androidKt.b(drawableG) : null);
            builder.g = new d8(i, drawableG != null ? Image_androidKt.b(drawableG) : null);
            builder.h = new d8(i, drawableG != null ? Image_androidKt.b(drawableG) : null);
            imageLoaderA.a(builder.a());
            if (strH == null) {
                strH = strH2;
            }
        }
        Log.d(str, "setImageForModelId: model: " + this.i + " color: " + this.k + " img: " + this.j + " path: " + strH);
    }

    public final void setColorId(@NotNull String colorId) throws IOException {
        int i;
        colorId.getClass();
        try {
            i = Integer.parseInt(colorId);
        } catch (NumberFormatException unused) {
            i = 0;
        }
        this.k = i;
        e();
    }

    public final void setImageSrc(@NotNull AssetManagerUtil.IMAGE src) throws IOException {
        src.getClass();
        Log.d(l, "setImageSrc: src: " + src);
        this.j = src;
        e();
    }

    public final void setModelId(@NotNull String modelId) throws IOException {
        modelId.getClass();
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        this.i = AssetManagerUtil.MODEL.Companion.b(modelId, 6, null);
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        this.i = AssetManagerUtil.MODEL.e;
        this.j = AssetManagerUtil.IMAGE.CASE_CLOSED;
        this.k = -1;
        c(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        this.i = AssetManagerUtil.MODEL.e;
        this.j = AssetManagerUtil.IMAGE.CASE_CLOSED;
        this.k = -1;
        c(attributeSet);
    }
}
