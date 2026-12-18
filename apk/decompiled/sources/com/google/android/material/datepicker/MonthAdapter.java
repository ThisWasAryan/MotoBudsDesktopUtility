package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.core.util.Pair;
import com.motorola.motobuds.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class MonthAdapter extends BaseAdapter {
    public static final int l = UtcDates.g(null).getMaximum(4);
    public static final int m = (UtcDates.g(null).getMaximum(7) + UtcDates.g(null).getMaximum(5)) - 1;
    public final Month f;
    public final DateSelector g;
    public Collection h;
    public CalendarStyle i;
    public final CalendarConstraints j;
    public final DayViewDecorator k;

    public MonthAdapter(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f = month;
        this.g = dateSelector;
        this.j = calendarConstraints;
        this.k = dayViewDecorator;
        this.h = dateSelector.R();
    }

    public final int a() {
        int firstDayOfWeek = this.j.j;
        Month month = this.f;
        Calendar calendar = month.f;
        int i = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i2 = i - firstDayOfWeek;
        return i2 < 0 ? i2 + month.i : i2;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        if (i < a() || i > d()) {
            return null;
        }
        int iA = (i - a()) + 1;
        Calendar calendarC = UtcDates.c(this.f.f);
        calendarC.set(5, iA);
        return Long.valueOf(calendarC.getTimeInMillis());
    }

    public final int d() {
        return (a() + this.f.j) - 1;
    }

    public final void e(TextView textView, long j, int i) {
        boolean z;
        boolean z2;
        CalendarItemStyle calendarItemStyle;
        boolean z3;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        boolean z4 = UtcDates.f().getTimeInMillis() == j;
        DateSelector dateSelector = this.g;
        ArrayList arrayListK = dateSelector.k();
        int size = arrayListK.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = false;
                break;
            }
            Object obj = arrayListK.get(i2);
            i2++;
            Object obj2 = ((Pair) obj).a;
            if (obj2 != null && ((Long) obj2).longValue() == j) {
                z = true;
                break;
            }
        }
        ArrayList arrayListK2 = dateSelector.k();
        int size2 = arrayListK2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                z2 = false;
                break;
            }
            Object obj3 = arrayListK2.get(i3);
            i3++;
            Object obj4 = ((Pair) obj3).b;
            if (obj4 != null && ((Long) obj4).longValue() == j) {
                z2 = true;
                break;
            }
        }
        Calendar calendarF = UtcDates.f();
        Calendar calendarG = UtcDates.g(null);
        calendarG.setTimeInMillis(j);
        String str = calendarF.get(1) == calendarG.get(1) ? UtcDates.b("MMMMEEEEd", Locale.getDefault()).format(new Date(j)) : UtcDates.b("yMMMMEEEEd", Locale.getDefault()).format(new Date(j));
        if (z4) {
            str = String.format(context.getString(R.string.mtrl_picker_today_description), str);
        }
        if (z) {
            str = String.format(context.getString(R.string.mtrl_picker_start_date_description), str);
        } else if (z2) {
            str = String.format(context.getString(R.string.mtrl_picker_end_date_description), str);
        }
        textView.setContentDescription(str);
        if (this.j.h.M(j)) {
            textView.setEnabled(true);
            ArrayList arrayListR = dateSelector.R();
            int size3 = arrayListR.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size3) {
                    z3 = false;
                    break;
                }
                Object obj5 = arrayListR.get(i4);
                i4++;
                if (UtcDates.a(j) == UtcDates.a(((Long) obj5).longValue())) {
                    z3 = true;
                    break;
                }
            }
            textView.setSelected(z3);
            if (z3) {
                calendarItemStyle = this.i.b;
            } else {
                boolean z5 = UtcDates.f().getTimeInMillis() == j;
                CalendarStyle calendarStyle = this.i;
                calendarItemStyle = z5 ? calendarStyle.c : calendarStyle.a;
            }
        } else {
            textView.setEnabled(false);
            calendarItemStyle = this.i.g;
        }
        if (this.k == null || i == -1) {
            calendarItemStyle.b(textView);
            return;
        }
        int i5 = this.f.h;
        calendarItemStyle.b(textView);
        textView.setCompoundDrawables(null, null, null, null);
        textView.setContentDescription(str);
    }

    public final void f(MaterialCalendarGridView materialCalendarGridView, long j) {
        Month monthB = Month.b(j);
        Month month = this.f;
        if (monthB.equals(month)) {
            Calendar calendarC = UtcDates.c(month.f);
            calendarC.setTimeInMillis(j);
            int i = calendarC.get(5);
            e((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().a() + (i - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j, i);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return m;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.f.i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        Context context = viewGroup.getContext();
        if (this.i == null) {
            this.i = new CalendarStyle(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iA = i - a();
        if (iA >= 0) {
            Month month = this.f;
            if (iA >= month.j) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i2 = -1;
            } else {
                i2 = iA + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i2 = -1;
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        e(textView, item.longValue(), i2);
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
