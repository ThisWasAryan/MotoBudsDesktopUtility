package com.motorola.motobuds.layouts;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieTask;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.Logger;
import defpackage.d9;
import defpackage.e3;
import defpackage.f9;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/motorola/motobuds/layouts/MotoBudsAnimationView;", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "modelId", "", "setModelId", "(Ljava/lang/String;)V", "colorId", "setColorId", "Lcom/motorola/motobuds/common/AssetManagerUtil$ANIMATION;", "src", "setAnimationSrc", "(Lcom/motorola/motobuds/common/AssetManagerUtil$ANIMATION;)V", "Lcom/motorola/motobuds/common/AssetManagerUtil$IMAGE;", "setPlaceHolderSrc", "(Lcom/motorola/motobuds/common/AssetManagerUtil$IMAGE;)V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class MotoBudsAnimationView extends LottieAnimationView {
    public static final String C;
    public int A;
    public String B;
    public AssetManagerUtil.MODEL x;
    public AssetManagerUtil.ANIMATION y;
    public AssetManagerUtil.IMAGE z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/layouts/MotoBudsAnimationView$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        C = Logger.Companion.a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsAnimationView(Context context) {
        super(context);
        context.getClass();
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        this.x = AssetManagerUtil.MODEL.e;
        this.y = AssetManagerUtil.ANIMATION.BUDS_PAIRED;
        this.z = AssetManagerUtil.IMAGE.LEFT_BUD;
        this.A = -1;
        this.B = "";
        f(null);
    }

    public final void f(AttributeSet attributeSet) {
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        setRepeatMode(1);
        setRepeatCount(-1);
        setCacheComposition(false);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.e);
        typedArrayObtainStyledAttributes.getClass();
        try {
            String string = typedArrayObtainStyledAttributes.getString(3);
            if (string == null) {
                string = "";
            }
            AssetManagerUtil.ANIMATION animation = AssetManagerUtil.ANIMATION.BUDS_PAIRED;
            int i = typedArrayObtainStyledAttributes.getInt(0, 3);
            for (AssetManagerUtil.ANIMATION animation2 : (AbstractList) AssetManagerUtil.ANIMATION.n) {
                if (animation2.ordinal() == i) {
                    animation = animation2;
                    break;
                }
            }
            this.y = animation;
            g(string, String.valueOf(typedArrayObtainStyledAttributes.getInt(1, 0)));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void g(String str, String str2) {
        int i;
        str2.getClass();
        Log.d(C, "setDeviceData: modelId: " + str + ", colorId: " + str2);
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        this.x = AssetManagerUtil.MODEL.Companion.b(str, 6, null);
        try {
            i = Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            i = 0;
        }
        this.A = i;
        h();
    }

    public final void h() {
        AssetManager assets = getContext().getAssets();
        AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
        String strC = AssetManagerUtil.c(this.x, this.A, this.y);
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        String strC2 = AssetManagerUtil.c(AssetManagerUtil.MODEL.Companion.a(this.x), this.A, this.y);
        assets.getClass();
        if (AssetManagerUtil.b(assets, strC)) {
            this.B = strC;
            setAnimation(strC);
            e();
            strC2 = this.B;
        } else {
            Context applicationContext = getContext().getApplicationContext();
            applicationContext.getClass();
            assetManagerUtil.k(applicationContext, this.x, this.A);
            String strD = AssetManagerUtil.d(this.x, this.A, this.y);
            if (strD != null) {
                LottieTask lottieTaskF = LottieCompositionFactory.f(getContext(), strD);
                lottieTaskF.b(new d9(this, 1));
                lottieTaskF.a(new f9(this, strC2));
            } else {
                setAnimation(strC2);
                e();
            }
            if (strD != null) {
                strC2 = strD;
            }
        }
        if (!Intrinsics.a(strC2, this.B)) {
            this.B = strC2;
        }
        e3.z("setAnimationForModelId : currentPath : ", this.B, C);
    }

    public final void setAnimationSrc(@NotNull AssetManagerUtil.ANIMATION src) {
        src.getClass();
        Log.d(C, "setAnimationSrc: src: " + src);
        this.y = src;
        h();
    }

    public final void setColorId(@NotNull String colorId) {
        int i;
        colorId.getClass();
        try {
            i = Integer.parseInt(colorId);
        } catch (NumberFormatException unused) {
            i = 0;
        }
        this.A = i;
        h();
    }

    public final void setModelId(@NotNull String modelId) {
        modelId.getClass();
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        this.x = AssetManagerUtil.MODEL.Companion.b(modelId, 6, null);
        h();
    }

    public final void setPlaceHolderSrc(@NotNull AssetManagerUtil.IMAGE src) {
        src.getClass();
        String str = C;
        Log.d(str, "setPlaceHolderSrc: src: " + src);
        this.z = src;
        AssetManager assets = getContext().getAssets();
        AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
        String strH = AssetManagerUtil.h(this.x, this.A, this.z);
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        String strH2 = AssetManagerUtil.h(AssetManagerUtil.MODEL.Companion.a(this.x), this.A, this.z);
        assets.getClass();
        if (!AssetManagerUtil.b(assets, strH)) {
            strH = strH2;
        }
        Log.d(str, "setPlaceHolderImage: model: " + this.x + " color: " + this.A + " img: " + this.z + " path: " + strH);
        if (strH.equals(this.B)) {
            return;
        }
        this.B = strH;
        setImageDrawable(AssetManagerUtil.g(assets, strH));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        this.x = AssetManagerUtil.MODEL.e;
        this.y = AssetManagerUtil.ANIMATION.BUDS_PAIRED;
        this.z = AssetManagerUtil.IMAGE.LEFT_BUD;
        this.A = -1;
        this.B = "";
        f(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        this.x = AssetManagerUtil.MODEL.e;
        this.y = AssetManagerUtil.ANIMATION.BUDS_PAIRED;
        this.z = AssetManagerUtil.IMAGE.LEFT_BUD;
        this.A = -1;
        this.B = "";
        f(attributeSet);
    }
}
