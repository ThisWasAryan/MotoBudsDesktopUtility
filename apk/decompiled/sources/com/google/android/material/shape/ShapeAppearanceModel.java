package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.RestrictTo;
import com.google.android.material.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ShapeAppearanceModel {
    public CornerTreatment a = new RoundedCornerTreatment();
    public CornerTreatment b = new RoundedCornerTreatment();
    public CornerTreatment c = new RoundedCornerTreatment();
    public CornerTreatment d = new RoundedCornerTreatment();
    public CornerSize e = new AbsoluteCornerSize(0.0f);
    public CornerSize f = new AbsoluteCornerSize(0.0f);
    public CornerSize g = new AbsoluteCornerSize(0.0f);
    public CornerSize h = new AbsoluteCornerSize(0.0f);
    public EdgeTreatment i = new EdgeTreatment();
    public EdgeTreatment j = new EdgeTreatment();
    public EdgeTreatment k = new EdgeTreatment();
    public EdgeTreatment l = new EdgeTreatment();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public CornerTreatment a = new RoundedCornerTreatment();
        public CornerTreatment b = new RoundedCornerTreatment();
        public CornerTreatment c = new RoundedCornerTreatment();
        public CornerTreatment d = new RoundedCornerTreatment();
        public CornerSize e = new AbsoluteCornerSize(0.0f);
        public CornerSize f = new AbsoluteCornerSize(0.0f);
        public CornerSize g = new AbsoluteCornerSize(0.0f);
        public CornerSize h = new AbsoluteCornerSize(0.0f);
        public EdgeTreatment i = new EdgeTreatment();
        public EdgeTreatment j = new EdgeTreatment();
        public EdgeTreatment k = new EdgeTreatment();
        public EdgeTreatment l = new EdgeTreatment();

        public final ShapeAppearanceModel a() {
            ShapeAppearanceModel shapeAppearanceModel = new ShapeAppearanceModel();
            shapeAppearanceModel.a = this.a;
            shapeAppearanceModel.b = this.b;
            shapeAppearanceModel.c = this.c;
            shapeAppearanceModel.d = this.d;
            shapeAppearanceModel.e = this.e;
            shapeAppearanceModel.f = this.f;
            shapeAppearanceModel.g = this.g;
            shapeAppearanceModel.h = this.h;
            shapeAppearanceModel.i = this.i;
            shapeAppearanceModel.j = this.j;
            shapeAppearanceModel.k = this.k;
            shapeAppearanceModel.l = this.l;
            return shapeAppearanceModel;
        }

        public final void b(float f) {
            e(f);
            f(f);
            d(f);
            c(f);
        }

        public final void c(float f) {
            this.h = new AbsoluteCornerSize(f);
        }

        public final void d(float f) {
            this.g = new AbsoluteCornerSize(f);
        }

        public final void e(float f) {
            this.e = new AbsoluteCornerSize(f);
        }

        public final void f(float f) {
            this.f = new AbsoluteCornerSize(f);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    public interface CornerSizeUnaryOperator {
        CornerSize a(CornerSize cornerSize);
    }

    public static Builder a(Context context, int i, int i2) {
        return b(context, i, i2, new AbsoluteCornerSize(0.0f));
    }

    public static Builder b(Context context, int i, int i2, AbsoluteCornerSize absoluteCornerSize) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(R.styleable.H);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            CornerSize cornerSizeD = d(typedArrayObtainStyledAttributes, 5, absoluteCornerSize);
            CornerSize cornerSizeD2 = d(typedArrayObtainStyledAttributes, 8, cornerSizeD);
            CornerSize cornerSizeD3 = d(typedArrayObtainStyledAttributes, 9, cornerSizeD);
            CornerSize cornerSizeD4 = d(typedArrayObtainStyledAttributes, 7, cornerSizeD);
            CornerSize cornerSizeD5 = d(typedArrayObtainStyledAttributes, 6, cornerSizeD);
            Builder builder = new Builder();
            builder.a = MaterialShapeUtils.a(i4);
            builder.e = cornerSizeD2;
            builder.b = MaterialShapeUtils.a(i5);
            builder.f = cornerSizeD3;
            builder.c = MaterialShapeUtils.a(i6);
            builder.g = cornerSizeD4;
            builder.d = MaterialShapeUtils.a(i7);
            builder.h = cornerSizeD5;
            return builder;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static Builder c(Context context, AttributeSet attributeSet, int i, int i2) {
        AbsoluteCornerSize absoluteCornerSize = new AbsoluteCornerSize(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.z, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, absoluteCornerSize);
    }

    public static CornerSize d(TypedArray typedArray, int i, CornerSize cornerSize) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new AbsoluteCornerSize(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new RelativeCornerSize(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cornerSize;
    }

    public final boolean e(RectF rectF) {
        boolean z = this.l.getClass().equals(EdgeTreatment.class) && this.j.getClass().equals(EdgeTreatment.class) && this.i.getClass().equals(EdgeTreatment.class) && this.k.getClass().equals(EdgeTreatment.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof RoundedCornerTreatment) && (this.a instanceof RoundedCornerTreatment) && (this.c instanceof RoundedCornerTreatment) && (this.d instanceof RoundedCornerTreatment));
    }

    public final Builder f() {
        Builder builder = new Builder();
        builder.a = this.a;
        builder.b = this.b;
        builder.c = this.c;
        builder.d = this.d;
        builder.e = this.e;
        builder.f = this.f;
        builder.g = this.g;
        builder.h = this.h;
        builder.i = this.i;
        builder.j = this.j;
        builder.k = this.k;
        builder.l = this.l;
        return builder;
    }

    public final ShapeAppearanceModel g(CornerSizeUnaryOperator cornerSizeUnaryOperator) {
        Builder builderF = f();
        builderF.e = cornerSizeUnaryOperator.a(this.e);
        builderF.f = cornerSizeUnaryOperator.a(this.f);
        builderF.h = cornerSizeUnaryOperator.a(this.h);
        builderF.g = cornerSizeUnaryOperator.a(this.g);
        return builderF.a();
    }
}
