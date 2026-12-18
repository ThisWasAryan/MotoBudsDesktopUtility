package com.tbuonomo.viewpagerdotsindicator;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.e3;
import defpackage.k5;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rR*\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\rR\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator;", "Lcom/tbuonomo/viewpagerdotsindicator/BaseDotsIndicator;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "", "setSelectedPointColor", "(I)V", "value", "r", "I", "getSelectedDotColor", "()I", "setSelectedDotColor", "selectedDotColor", "Lcom/tbuonomo/viewpagerdotsindicator/BaseDotsIndicator$Type;", "getType", "()Lcom/tbuonomo/viewpagerdotsindicator/BaseDotsIndicator$Type;", "type", "Companion", "viewpagerdotsindicator_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class DotsIndicator extends BaseDotsIndicator {
    public static final /* synthetic */ int t = 0;
    public final LinearLayout n;
    public final float o;
    public final boolean p;
    public final float q;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public int selectedDotColor;
    public final ArgbEvaluator s;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator$Companion;", "", "", "DEFAULT_WIDTH_FACTOR", "F", "viewpagerdotsindicator_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotsIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.s = new ArgbEvaluator();
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        LinearLayout linearLayout2 = this.n;
        if (linearLayout2 == null) {
            Intrinsics.f("linearLayout");
            throw null;
        }
        addView(linearLayout2, -2, -2);
        this.o = 2.5f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.a);
            typedArrayObtainStyledAttributes.getClass();
            setSelectedDotColor(typedArrayObtainStyledAttributes.getColor(8, -16711681));
            float f = typedArrayObtainStyledAttributes.getFloat(6, 2.5f);
            this.o = f;
            if (f < 1.0f) {
                Log.w("DotsIndicator", "The dotsWidthFactor can't be set under 1.0f, please set an higher value");
                this.o = 1.0f;
            }
            this.p = typedArrayObtainStyledAttributes.getBoolean(7, false);
            this.q = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (isInEditMode()) {
            for (int i2 = 0; i2 < 5; i2++) {
                a(i2);
            }
            e();
        }
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator
    public final void a(int i) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(com.motorola.motobuds.R.layout.dot_layout, (ViewGroup) this, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(com.motorola.motobuds.R.id.dot);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.getClass();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        viewInflate.setLayoutDirection(0);
        int dotsSize = (int) getDotsSize();
        layoutParams2.height = dotsSize;
        layoutParams2.width = dotsSize;
        layoutParams2.setMargins((int) getDotsSpacing(), 0, (int) getDotsSpacing(), 0);
        DotsGradientDrawable dotsGradientDrawable = new DotsGradientDrawable();
        dotsGradientDrawable.setCornerRadius(getDotsCornerRadius());
        if (isInEditMode()) {
            dotsGradientDrawable.setColor(i == 0 ? this.selectedDotColor : getDotsColor());
        } else {
            BaseDotsIndicator.Pager pager = getPager();
            pager.getClass();
            dotsGradientDrawable.setColor(pager.a() == i ? this.selectedDotColor : getDotsColor());
        }
        imageView.setBackground(dotsGradientDrawable);
        viewInflate.setOnClickListener(new k5(this, i, 0));
        float f = this.q;
        int i2 = (int) (0.8f * f);
        viewInflate.setPadding(i2, viewInflate.getPaddingTop(), i2, viewInflate.getPaddingBottom());
        int i3 = (int) (2.0f * f);
        viewInflate.setPadding(viewInflate.getPaddingLeft(), i3, viewInflate.getPaddingRight(), i3);
        imageView.setElevation(f);
        this.f.add(imageView);
        LinearLayout linearLayout = this.n;
        if (linearLayout != null) {
            linearLayout.addView(viewInflate);
        } else {
            Intrinsics.f("linearLayout");
            throw null;
        }
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator
    public final OnPageChangeListenerHelper c() {
        return new OnPageChangeListenerHelper() { // from class: com.tbuonomo.viewpagerdotsindicator.DotsIndicator$buildOnPageChangedListener$1
            @Override // com.tbuonomo.viewpagerdotsindicator.OnPageChangeListenerHelper
            public final int a() {
                return this.c.f.size();
            }

            /* JADX WARN: Code duplicated, block: B:13:0x00c9  */
            @Override // com.tbuonomo.viewpagerdotsindicator.OnPageChangeListenerHelper
            public final void c(float f, int i, int i2) {
                DotsIndicator dotsIndicator = this.c;
                ArgbEvaluator argbEvaluator = dotsIndicator.s;
                ArrayList arrayList = dotsIndicator.f;
                Object obj = arrayList.get(i);
                obj.getClass();
                ImageView imageView = (ImageView) obj;
                imageView.getLayoutParams().width = (int) e3.a(1.0f, f, (dotsIndicator.o - 1.0f) * dotsIndicator.getDotsSize(), dotsIndicator.getDotsSize());
                imageView.requestLayout();
                arrayList.getClass();
                if (i2 >= 0 && i2 < arrayList.size()) {
                    Object obj2 = arrayList.get(i2);
                    obj2.getClass();
                    ImageView imageView2 = (ImageView) obj2;
                    imageView2.getLayoutParams().width = (int) (((dotsIndicator.o - 1.0f) * dotsIndicator.getDotsSize() * f) + dotsIndicator.getDotsSize());
                    imageView2.requestLayout();
                    Drawable background = imageView.getBackground();
                    background.getClass();
                    DotsGradientDrawable dotsGradientDrawable = (DotsGradientDrawable) background;
                    Drawable background2 = imageView2.getBackground();
                    background2.getClass();
                    DotsGradientDrawable dotsGradientDrawable2 = (DotsGradientDrawable) background2;
                    if (dotsIndicator.getSelectedDotColor() != dotsIndicator.getDotsColor()) {
                        Object objEvaluate = argbEvaluator.evaluate(f, Integer.valueOf(dotsIndicator.getSelectedDotColor()), Integer.valueOf(dotsIndicator.getDotsColor()));
                        objEvaluate.getClass();
                        int iIntValue = ((Integer) objEvaluate).intValue();
                        Object objEvaluate2 = argbEvaluator.evaluate(f, Integer.valueOf(dotsIndicator.getDotsColor()), Integer.valueOf(dotsIndicator.getSelectedDotColor()));
                        objEvaluate2.getClass();
                        dotsGradientDrawable2.setColor(((Integer) objEvaluate2).intValue());
                        if (dotsIndicator.p) {
                            BaseDotsIndicator.Pager pager = dotsIndicator.getPager();
                            pager.getClass();
                            if (i <= pager.a()) {
                                dotsGradientDrawable.setColor(dotsIndicator.getSelectedDotColor());
                            } else {
                                dotsGradientDrawable.setColor(iIntValue);
                            }
                        } else {
                            dotsGradientDrawable.setColor(iIntValue);
                        }
                    }
                }
                dotsIndicator.invalidate();
            }

            @Override // com.tbuonomo.viewpagerdotsindicator.OnPageChangeListenerHelper
            public final void d(int i) {
                DotsIndicator dotsIndicator = this.c;
                Object obj = dotsIndicator.f.get(i);
                obj.getClass();
                View view = (View) obj;
                view.getLayoutParams().width = (int) dotsIndicator.getDotsSize();
                view.requestLayout();
                dotsIndicator.d(i);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator
    public final void d(int i) {
        Object obj = this.f.get(i);
        obj.getClass();
        ImageView imageView = (ImageView) obj;
        Drawable background = imageView.getBackground();
        DotsGradientDrawable dotsGradientDrawable = background instanceof DotsGradientDrawable ? (DotsGradientDrawable) background : null;
        if (dotsGradientDrawable != null) {
            BaseDotsIndicator.Pager pager = getPager();
            pager.getClass();
            if (i == pager.a()) {
                dotsGradientDrawable.setColor(this.selectedDotColor);
            } else {
                if (this.p) {
                    BaseDotsIndicator.Pager pager2 = getPager();
                    pager2.getClass();
                    if (i < pager2.a()) {
                        dotsGradientDrawable.setColor(this.selectedDotColor);
                    }
                }
                dotsGradientDrawable.setColor(getDotsColor());
            }
        }
        imageView.setBackground(dotsGradientDrawable);
        imageView.invalidate();
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator
    public final void g() {
        LinearLayout linearLayout = this.n;
        if (linearLayout == null) {
            Intrinsics.f("linearLayout");
            throw null;
        }
        if (linearLayout == null) {
            Intrinsics.f("linearLayout");
            throw null;
        }
        linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
        ArrayList arrayList = this.f;
        arrayList.remove(arrayList.size() - 1);
    }

    public final int getSelectedDotColor() {
        return this.selectedDotColor;
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator
    @NotNull
    public BaseDotsIndicator.Type getType() {
        return BaseDotsIndicator.Type.DEFAULT;
    }

    public final void setSelectedDotColor(int i) {
        this.selectedDotColor = i;
        f();
    }

    @Deprecated
    public final void setSelectedPointColor(int color) {
        setSelectedDotColor(color);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DotsIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ DotsIndicator(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DotsIndicator(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
