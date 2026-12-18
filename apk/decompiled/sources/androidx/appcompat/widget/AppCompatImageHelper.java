package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class AppCompatImageHelper {
    public final ImageView a;
    public TintInfo b;
    public int c = 0;

    public AppCompatImageHelper(ImageView imageView) {
        this.a = imageView;
    }

    public final void a() {
        TintInfo tintInfo;
        ImageView imageView = this.a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            Rect rect = DrawableUtils.a;
        }
        if (drawable == null || (tintInfo = this.b) == null) {
            return;
        }
        AppCompatDrawableManager.e(drawable, tintInfo, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = this.a;
        Context context = imageView.getContext();
        int[] iArr = R.styleable.f;
        TintTypedArray tintTypedArrayE = TintTypedArray.e(context, attributeSet, iArr, i);
        TypedArray typedArray = tintTypedArrayE.b;
        ViewCompat.w(imageView, imageView.getContext(), iArr, attributeSet, tintTypedArrayE.b, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AppCompatResources.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                Rect rect = DrawableUtils.a;
            }
            if (typedArray.hasValue(2)) {
                ImageViewCompat.a(imageView, tintTypedArrayE.a(2));
            }
            if (typedArray.hasValue(3)) {
                ImageViewCompat.b(imageView, DrawableUtils.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            tintTypedArrayE.f();
        }
    }
}
