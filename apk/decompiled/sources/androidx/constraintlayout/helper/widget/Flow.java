package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.VirtualLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {
    public androidx.constraintlayout.core.widgets.Flow p;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public final void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        androidx.constraintlayout.core.widgets.Flow flow = new androidx.constraintlayout.core.widgets.Flow();
        flow.E0 = -1;
        flow.F0 = -1;
        flow.G0 = -1;
        flow.H0 = -1;
        flow.I0 = -1;
        flow.J0 = -1;
        flow.K0 = 0.5f;
        flow.L0 = 0.5f;
        flow.M0 = 0.5f;
        flow.N0 = 0.5f;
        flow.O0 = 0.5f;
        flow.P0 = 0.5f;
        flow.Q0 = 0;
        flow.R0 = 0;
        flow.S0 = 2;
        flow.T0 = 2;
        flow.U0 = 0;
        flow.V0 = -1;
        flow.W0 = 0;
        flow.X0 = new ArrayList();
        flow.Y0 = null;
        flow.Z0 = null;
        flow.a1 = null;
        flow.c1 = 0;
        this.p = flow;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.p.W0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    androidx.constraintlayout.core.widgets.Flow flow2 = this.p;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    flow2.t0 = dimensionPixelSize;
                    flow2.u0 = dimensionPixelSize;
                    flow2.v0 = dimensionPixelSize;
                    flow2.w0 = dimensionPixelSize;
                } else if (index == 18) {
                    androidx.constraintlayout.core.widgets.Flow flow3 = this.p;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    flow3.v0 = dimensionPixelSize2;
                    flow3.x0 = dimensionPixelSize2;
                    flow3.y0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.p.w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.p.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.p.t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.p.y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.p.u0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.p.U0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.p.E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.p.F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.p.G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.p.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.p.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.p.J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.p.K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.p.M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.p.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.p.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.p.P0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.p.L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.p.S0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.p.T0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.p.Q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.p.R0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.p.V0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.i = this.p;
        m();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void j(ConstraintWidget constraintWidget, boolean z) {
        androidx.constraintlayout.core.widgets.Flow flow = this.p;
        int i = flow.v0;
        if (i > 0 || flow.w0 > 0) {
            if (z) {
                flow.x0 = flow.w0;
                flow.y0 = i;
            } else {
                flow.x0 = i;
                flow.y0 = flow.w0;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public final void n(androidx.constraintlayout.core.widgets.VirtualLayout virtualLayout, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (virtualLayout == null) {
            setMeasuredDimension(0, 0);
        } else {
            virtualLayout.T(mode, size, mode2, size2);
            setMeasuredDimension(virtualLayout.A0, virtualLayout.B0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onMeasure(int i, int i2) {
        n(this.p, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.p.M0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.p.G0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.p.N0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.p.H0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.p.S0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.p.K0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.p.Q0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.p.E0 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.p.O0 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.p.I0 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.p.P0 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.p.J0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.p.V0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.p.W0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        androidx.constraintlayout.core.widgets.Flow flow = this.p;
        flow.t0 = i;
        flow.u0 = i;
        flow.v0 = i;
        flow.w0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.p.u0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.p.x0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.p.y0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.p.t0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.p.T0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.p.L0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.p.R0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.p.F0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.p.U0 = i;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
