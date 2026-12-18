package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.internal.ViewUtils;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {
    public final Calendar f;
    public final boolean g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            this.f.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.a);
            accessibilityNodeInfoCompat.k(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = UtcDates.g(null);
        if (MaterialDatePicker.v0(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.motorola.motobuds.R.id.cancel_button);
            setNextFocusRightId(com.motorola.motobuds.R.id.confirm_button);
        }
        this.g = MaterialDatePicker.v0(getContext(), com.motorola.motobuds.R.attr.nestedScrollable);
        ViewCompat.x(this, new AnonymousClass1());
    }

    public final MonthAdapter a() {
        return (MonthAdapter) super.getAdapter();
    }

    public final View b(int i) {
        return getChildAt(i - getFirstVisiblePosition());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (MonthAdapter) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((MonthAdapter) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iA;
        int width;
        int iA2;
        int width2;
        int width3;
        int i;
        int right;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        MonthAdapter monthAdapter = (MonthAdapter) super.getAdapter();
        DateSelector dateSelector = monthAdapter.g;
        Month month = monthAdapter.f;
        CalendarStyle calendarStyle = monthAdapter.i;
        int iMax = Math.max(monthAdapter.a(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(monthAdapter.d(), materialCalendarGridView.getLastVisiblePosition());
        Long item = monthAdapter.getItem(iMax);
        Long item2 = monthAdapter.getItem(iMin);
        ArrayList arrayListK = dateSelector.k();
        int size = arrayListK.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListK.get(i2);
            i2++;
            Pair pair = (Pair) obj;
            Object obj2 = pair.a;
            Object obj3 = pair.b;
            if (obj2 == null) {
                materialCalendarGridView = this;
            } else if (obj3 != null) {
                Long l = (Long) obj2;
                long jLongValue = l.longValue();
                Long l2 = (Long) obj3;
                long jLongValue2 = l2.longValue();
                if (item == null || item2 == null || l.longValue() > item2.longValue() || l2.longValue() < item.longValue()) {
                    materialCalendarGridView = this;
                    month = month;
                    i2 = i2;
                    arrayListK = arrayListK;
                    monthAdapter = monthAdapter;
                } else {
                    boolean zE = ViewUtils.e(materialCalendarGridView);
                    long jLongValue3 = item.longValue();
                    ArrayList arrayList = arrayListK;
                    Calendar calendar = materialCalendarGridView.f;
                    if (jLongValue < jLongValue3) {
                        if (iMax % month.i == 0) {
                            right = 0;
                        } else {
                            right = !zE ? materialCalendarGridView.b(iMax - 1).getRight() : materialCalendarGridView.b(iMax - 1).getLeft();
                        }
                        width = right;
                        iA = iMax;
                    } else {
                        calendar.setTimeInMillis(jLongValue);
                        iA = monthAdapter.a() + (calendar.get(5) - 1);
                        View viewB = materialCalendarGridView.b(iA);
                        width = (viewB.getWidth() / 2) + viewB.getLeft();
                    }
                    if (jLongValue2 > item2.longValue()) {
                        if ((iMin + 1) % month.i == 0) {
                            width2 = materialCalendarGridView.getWidth();
                        } else {
                            width2 = !zE ? materialCalendarGridView.b(iMin).getRight() : materialCalendarGridView.b(iMin).getLeft();
                        }
                        iA2 = iMin;
                    } else {
                        calendar.setTimeInMillis(jLongValue2);
                        iA2 = monthAdapter.a() + (calendar.get(5) - 1);
                        View viewB2 = materialCalendarGridView.b(iA2);
                        width2 = (viewB2.getWidth() / 2) + viewB2.getLeft();
                    }
                    int i3 = width2;
                    Month month2 = month;
                    int itemId = (int) monthAdapter.getItemId(iA);
                    int itemId2 = (int) monthAdapter.getItemId(iA2);
                    int i4 = itemId;
                    while (i4 <= itemId2) {
                        MonthAdapter monthAdapter2 = monthAdapter;
                        int numColumns = materialCalendarGridView.getNumColumns() * i4;
                        int i5 = itemId2;
                        int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                        View viewB3 = materialCalendarGridView.b(numColumns);
                        int top = viewB3.getTop() + calendarStyle.a.a.top;
                        int i6 = i4;
                        int bottom = viewB3.getBottom() - calendarStyle.a.a.bottom;
                        if (zE) {
                            int i7 = iA2 > numColumns2 ? 0 : i3;
                            width3 = numColumns > iA ? getWidth() : width;
                            i = i7;
                        } else {
                            i = numColumns > iA ? 0 : width;
                            width3 = iA2 > numColumns2 ? getWidth() : i3;
                        }
                        canvas.drawRect(i, top, width3, bottom, calendarStyle.h);
                        i4 = i6 + 1;
                        materialCalendarGridView = this;
                        monthAdapter = monthAdapter2;
                        itemId2 = i5;
                    }
                    materialCalendarGridView = this;
                    month = month2;
                    i2 = i2;
                    arrayListK = arrayList;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (!z) {
            super.onFocusChanged(false, i, rect);
            return;
        }
        if (i == 33) {
            setSelection(((MonthAdapter) super.getAdapter()).d());
        } else if (i == 130) {
            setSelection(((MonthAdapter) super.getAdapter()).a());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((MonthAdapter) super.getAdapter()).a()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(((MonthAdapter) super.getAdapter()).a());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.g) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof MonthAdapter)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), MonthAdapter.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i) {
        if (i < ((MonthAdapter) super.getAdapter()).a()) {
            super.setSelection(((MonthAdapter) super.getAdapter()).a());
        } else {
            super.setSelection(i);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (MonthAdapter) super.getAdapter();
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }
}
