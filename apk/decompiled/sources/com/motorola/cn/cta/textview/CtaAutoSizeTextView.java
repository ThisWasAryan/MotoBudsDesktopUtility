package com.motorola.cn.cta.textview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.motorola.cn.cta.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CtaAutoSizeTextView extends AppCompatTextView {
    public boolean l;
    public float m;
    public float n;
    public float o;
    public float p;
    public boolean q;

    public CtaAutoSizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = false;
        this.q = false;
        q(attributeSet);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int id = getId();
        if (id != -1) {
            try {
                Resources resources = getContext().getResources();
                Integer.toHexString(id);
                resources.getResourceTypeName(id);
                resources.getResourceEntryName(id);
            } catch (Resources.NotFoundException unused) {
            }
        }
        super.onMeasure(i, i2);
        View.MeasureSpec.getMode(i);
        int mode = View.MeasureSpec.getMode(i2);
        View.MeasureSpec.getSize(i);
        View.MeasureSpec.getSize(i2);
        getMeasuredWidth();
        getMeasuredHeight();
        String.format("0x%x", Integer.valueOf(getMeasuredState()));
        int i3 = (int) (this.p + 0.5f);
        if (!this.l || getMeasuredHeight() <= i3 || this.q) {
            return;
        }
        this.q = true;
        setAutoSizeTextTypeUniformWithConfiguration((int) (this.m + 0.5f), (int) (this.n + 0.5f), (int) (this.o + 0.5f), 0);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i3;
        setLayoutParams(layoutParams);
        super.onMeasure(i, mode != 1073741824 ? View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(i3, mode));
        getMeasuredWidth();
        getMeasuredHeight();
        String.format("0x%x", Integer.valueOf(getMeasuredState()));
    }

    public final void q(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.a);
        this.m = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.n = typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        this.o = typedArrayObtainStyledAttributes.getDimension(3, -1.0f);
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        this.p = dimension;
        if (this.m >= 0.0f && this.n >= 0.0f && this.o >= 0.0f && dimension >= 0.0f) {
            this.l = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public CtaAutoSizeTextView(Context context) {
        this(context, null);
    }

    public CtaAutoSizeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = false;
        this.q = false;
        q(attributeSet);
    }
}
