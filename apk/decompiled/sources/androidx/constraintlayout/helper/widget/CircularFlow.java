package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.VirtualLayout;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {
    public static float A;
    public static int z;
    public ConstraintLayout p;
    public int q;
    public float[] r;
    public int[] s;
    public int t;
    public int u;
    public String v;
    public String w;
    public Float x;
    public Integer y;

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        this.u = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                o(str.substring(i).trim());
                return;
            } else {
                o(str.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        this.t = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                p(str.substring(i).trim());
                return;
            } else {
                p(str.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.r, this.u);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.s, this.t);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public final void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 33) {
                    this.q = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 29) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.v = string;
                    setAngles(string);
                } else if (index == 32) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.w = string2;
                    setRadius(string2);
                } else if (index == 30) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, A));
                    this.x = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == 31) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, z));
                    this.y = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void o(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.h == null || (fArr = this.r) == null) {
            return;
        }
        if (this.u + 1 > fArr.length) {
            this.r = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.r[this.u] = Integer.parseInt(str);
        this.u++;
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.v;
        if (str != null) {
            this.r = new float[1];
            setAngles(str);
        }
        String str2 = this.w;
        if (str2 != null) {
            this.s = new int[1];
            setRadius(str2);
        }
        setDefaultAngle(this.x.floatValue());
        setDefaultRadius(this.y.intValue());
        this.p = (ConstraintLayout) getParent();
        for (int i = 0; i < this.g; i++) {
            View viewA = this.p.a(this.f[i]);
            if (viewA != null) {
                int i2 = z;
                float f = A;
                int[] iArr = this.s;
                HashMap map = this.m;
                if (iArr != null && i < iArr.length) {
                    i2 = iArr[i];
                } else if (this.y.intValue() != -1) {
                    this.t++;
                    if (this.s == null) {
                        this.s = new int[1];
                    }
                    int[] radius = getRadius();
                    this.s = radius;
                    radius[this.t - 1] = i2;
                } else {
                    Log.e("CircularFlow", "Added radius to view with id: " + ((String) map.get(Integer.valueOf(viewA.getId()))));
                }
                float[] fArr = this.r;
                if (fArr != null && i < fArr.length) {
                    f = fArr[i];
                } else if (this.x.floatValue() != -1.0f) {
                    this.u++;
                    if (this.r == null) {
                        this.r = new float[1];
                    }
                    float[] angles = getAngles();
                    this.r = angles;
                    angles[this.u - 1] = f;
                } else {
                    Log.e("CircularFlow", "Added angle to view with id: " + ((String) map.get(Integer.valueOf(viewA.getId()))));
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewA.getLayoutParams();
                layoutParams.r = f;
                layoutParams.p = this.q;
                layoutParams.q = i2;
                viewA.setLayoutParams(layoutParams);
            }
        }
        d();
    }

    public final void p(String str) {
        Context context;
        int[] iArr;
        if (str == null || str.length() == 0 || (context = this.h) == null || (iArr = this.s) == null) {
            return;
        }
        if (this.t + 1 > iArr.length) {
            this.s = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.s[this.t] = (int) (Integer.parseInt(str) * context.getResources().getDisplayMetrics().density);
        this.t++;
    }

    public void setDefaultAngle(float f) {
        A = f;
    }

    public void setDefaultRadius(int i) {
        z = i;
    }
}
