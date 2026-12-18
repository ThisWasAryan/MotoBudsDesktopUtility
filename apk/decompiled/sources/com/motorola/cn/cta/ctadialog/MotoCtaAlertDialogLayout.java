package com.motorola.cn.cta.ctadialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewCompat;
import com.motorola.motobuds.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MotoCtaAlertDialogLayout extends LinearLayoutCompat {
    public MotoCtaAlertDialogLayout(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int paddingLeft = getPaddingLeft();
        int i8 = i3 - i;
        int paddingRight = i8 - getPaddingRight();
        int paddingRight2 = (i8 - paddingLeft) - getPaddingRight();
        int measuredHeight = getMeasuredHeight();
        int childCount = getChildCount();
        int gravity = getGravity();
        int i9 = gravity & 112;
        int i10 = gravity & 8388615;
        int paddingTop = i9 != 16 ? i9 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - measuredHeight : (((i4 - i2) - measuredHeight) / 2) + getPaddingTop();
        Drawable dividerDrawable = getDividerDrawable();
        if (dividerDrawable != null) {
            dividerDrawable.getIntrinsicHeight();
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) childAt.getLayoutParams();
                int i12 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                if (i12 < 0) {
                    i12 = i10;
                }
                WeakHashMap weakHashMap = ViewCompat.a;
                int absoluteGravity = Gravity.getAbsoluteGravity(i12, getLayoutDirection()) & 7;
                if (absoluteGravity != 1) {
                    if (absoluteGravity != 5) {
                        i7 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + paddingLeft;
                    } else {
                        i5 = paddingRight - measuredWidth;
                        i6 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    }
                    int i13 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    childAt.layout(i7, i13, measuredWidth + i7, i13 + measuredHeight2);
                    paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + i13;
                } else {
                    i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                    i6 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                }
                i7 = i5 - i6;
                int i14 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                childAt.layout(i7, i14, measuredWidth + i7, i14 + measuredHeight2);
                paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + i14;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i, int i2) {
        int iCombineMeasuredStates;
        int measuredHeight;
        int measuredHeight2;
        int measuredHeight3;
        int i3;
        MotoCtaAlertDialogLayout motoCtaAlertDialogLayout = this;
        int i4 = motoCtaAlertDialogLayout.getResources().getConfiguration().orientation;
        int childCount = motoCtaAlertDialogLayout.getChildCount();
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = motoCtaAlertDialogLayout.getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                int id = childAt.getId();
                if (id == R.id.topContainer) {
                    view = childAt;
                } else if (id == R.id.buttonContainer) {
                    view2 = childAt;
                } else {
                    if (id != R.id.contentContainer || view3 != null) {
                        super.onMeasure(i, i2);
                        return;
                    }
                    view3 = childAt;
                }
            }
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        View.MeasureSpec.getSize(i);
        int paddingBottom = motoCtaAlertDialogLayout.getPaddingBottom() + motoCtaAlertDialogLayout.getPaddingTop();
        motoCtaAlertDialogLayout.getPaddingTop();
        motoCtaAlertDialogLayout.getPaddingBottom();
        if (view != null) {
            view.measure(i, 0);
            view.getMeasuredHeight();
            measuredHeight = view.getMeasuredHeight();
            paddingBottom += measuredHeight;
            iCombineMeasuredStates = View.combineMeasuredStates(0, view.getMeasuredState());
            String.format("0x%x", Integer.valueOf(iCombineMeasuredStates));
        } else {
            iCombineMeasuredStates = 0;
            measuredHeight = 0;
        }
        if (view2 != null) {
            view2.measure(i, 0);
            view2.getMeasuredHeight();
            measuredHeight2 = view2.getMeasuredHeight();
            paddingBottom += measuredHeight2;
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
            String.format("0x%x", Integer.valueOf(iCombineMeasuredStates));
        } else {
            measuredHeight2 = 0;
        }
        if (view3 != null) {
            view3.measure(i, mode == 0 ? 0 : View.MeasureSpec.makeMeasureSpec(Math.max(0, size - paddingBottom), mode));
            view3.getMeasuredHeight();
            measuredHeight3 = view3.getMeasuredHeight();
            paddingBottom += measuredHeight3;
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
            String.format("0x%x", Integer.valueOf(iCombineMeasuredStates));
        } else {
            measuredHeight3 = 0;
        }
        DisplayMetrics displayMetrics = motoCtaAlertDialogLayout.getContext().getResources().getDisplayMetrics();
        if (view3 != null && paddingBottom > (i3 = (int) (displayMetrics.heightPixels * 0.7f))) {
            int i6 = paddingBottom - measuredHeight3;
            view3.measure(i, mode == 0 ? 0 : View.MeasureSpec.makeMeasureSpec((i3 - measuredHeight) - measuredHeight2, mode));
            view3.getMeasuredHeight();
            paddingBottom = i6 + view3.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
            String.format("0x%x", Integer.valueOf(iCombineMeasuredStates));
        }
        int iMax = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt2 = motoCtaAlertDialogLayout.getChildAt(i7);
            if (childAt2.getVisibility() != 8) {
                iMax = Math.max(iMax, childAt2.getMeasuredWidth());
            }
        }
        int iResolveSizeAndState = View.resolveSizeAndState(motoCtaAlertDialogLayout.getPaddingRight() + motoCtaAlertDialogLayout.getPaddingLeft() + iMax, i, iCombineMeasuredStates);
        int i8 = i2;
        int iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i8, 0);
        String.format("0x%x", Integer.valueOf(iResolveSizeAndState));
        String.format("0x%x", Integer.valueOf(iResolveSizeAndState2));
        motoCtaAlertDialogLayout.setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
        if (mode2 != 1073741824) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(motoCtaAlertDialogLayout.getMeasuredWidth(), 1073741824);
            int i9 = 0;
            while (i9 < childCount) {
                View childAt3 = motoCtaAlertDialogLayout.getChildAt(i9);
                if (childAt3.getVisibility() != 8) {
                    LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) childAt3.getLayoutParams();
                    if (((LinearLayout.LayoutParams) layoutParams).width == -1) {
                        int i10 = ((LinearLayout.LayoutParams) layoutParams).height;
                        ((LinearLayout.LayoutParams) layoutParams).height = childAt3.getMeasuredHeight();
                        motoCtaAlertDialogLayout.measureChildWithMargins(childAt3, iMakeMeasureSpec, 0, i8, 0);
                        ((LinearLayout.LayoutParams) layoutParams).height = i10;
                    }
                }
                i9++;
                motoCtaAlertDialogLayout = this;
                i8 = i2;
            }
        }
    }

    public MotoCtaAlertDialogLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
