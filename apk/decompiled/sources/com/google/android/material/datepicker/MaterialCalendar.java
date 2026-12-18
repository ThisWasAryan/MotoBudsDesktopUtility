package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class MaterialCalendar<S> extends PickerFragment<S> {
    public int i0;
    public DateSelector j0;
    public CalendarConstraints k0;
    public DayViewDecorator l0;
    public Month m0;
    public CalendarSelector n0;
    public CalendarStyle o0;
    public RecyclerView p0;
    public RecyclerView q0;
    public View r0;
    public View s0;
    public View t0;
    public View u0;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.MaterialCalendar$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            this.f.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.a);
            accessibilityNodeInfoCompat.k(null);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.MaterialCalendar$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 implements OnDayClickListener {
        public AnonymousClass3() {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.MaterialCalendar$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass4 extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            this.f.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.a);
            accessibilityNodeInfoCompat.n(false);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class CalendarSelector {
        public static final CalendarSelector f;
        public static final CalendarSelector g;
        public static final /* synthetic */ CalendarSelector[] h;

        static {
            CalendarSelector calendarSelector = new CalendarSelector("DAY", 0);
            f = calendarSelector;
            CalendarSelector calendarSelector2 = new CalendarSelector("YEAR", 1);
            g = calendarSelector2;
            h = new CalendarSelector[]{calendarSelector, calendarSelector2};
        }

        public static CalendarSelector valueOf(String str) {
            return (CalendarSelector) Enum.valueOf(CalendarSelector.class, str);
        }

        public static CalendarSelector[] values() {
            return (CalendarSelector[]) h.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface OnDayClickListener {
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        if (bundle == null) {
            bundle = this.l;
        }
        this.i0 = bundle.getInt("THEME_RES_ID_KEY");
        this.j0 = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.k0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.l0 = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.m0 = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        final int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(s(), this.i0);
        this.o0 = new CalendarStyle(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month month = this.k0.f;
        if (MaterialDatePicker.v0(contextThemeWrapper, R.attr.windowFullscreen)) {
            i = com.motorola.motobuds.R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = com.motorola.motobuds.R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        Resources resources = d0().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.motorola.motobuds.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.motorola.motobuds.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.motorola.motobuds.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.motorola.motobuds.R.dimen.mtrl_calendar_days_of_week_height);
        int i3 = MonthAdapter.l;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.motorola.motobuds.R.dimen.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(com.motorola.motobuds.R.dimen.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(com.motorola.motobuds.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.motorola.motobuds.R.id.mtrl_calendar_days_of_week);
        ViewCompat.x(gridView, new AnonymousClass1());
        int i4 = this.k0.j;
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new DaysOfWeekAdapter(i4) : new DaysOfWeekAdapter()));
        gridView.setNumColumns(month.i);
        gridView.setEnabled(false);
        this.q0 = (RecyclerView) viewInflate.findViewById(com.motorola.motobuds.R.id.mtrl_calendar_months);
        this.q0.setLayoutManager(new SmoothCalendarLayoutManager(i2) { // from class: com.google.android.material.datepicker.MaterialCalendar.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public final void G0(RecyclerView.State state, int[] iArr) {
                MaterialCalendar materialCalendar = MaterialCalendar.this;
                RecyclerView recyclerView = materialCalendar.q0;
                if (i2 == 0) {
                    iArr[0] = recyclerView.getWidth();
                    iArr[1] = materialCalendar.q0.getWidth();
                } else {
                    iArr[0] = recyclerView.getHeight();
                    iArr[1] = materialCalendar.q0.getHeight();
                }
            }
        });
        this.q0.setTag("MONTHS_VIEW_GROUP_TAG");
        final MonthsPagerAdapter monthsPagerAdapter = new MonthsPagerAdapter(contextThemeWrapper, this.j0, this.k0, this.l0, new AnonymousClass3());
        this.q0.setAdapter(monthsPagerAdapter);
        int integer = contextThemeWrapper.getResources().getInteger(com.motorola.motobuds.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.motorola.motobuds.R.id.mtrl_calendar_year_selector_frame);
        this.p0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.p0.setLayoutManager(new GridLayoutManager(integer));
            this.p0.setAdapter(new YearGridAdapter(this));
            this.p0.g(new RecyclerView.ItemDecoration() { // from class: com.google.android.material.datepicker.MaterialCalendar.5
                public final Calendar a = UtcDates.g(null);
                public final Calendar b = UtcDates.g(null);

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void g(Canvas canvas, RecyclerView recyclerView2) {
                    AnonymousClass5 anonymousClass5 = this;
                    if ((recyclerView2.getAdapter() instanceof YearGridAdapter) && (recyclerView2.getLayoutManager() instanceof GridLayoutManager)) {
                        YearGridAdapter yearGridAdapter = (YearGridAdapter) recyclerView2.getAdapter();
                        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView2.getLayoutManager();
                        MaterialCalendar materialCalendar = MaterialCalendar.this;
                        ArrayList arrayListK = materialCalendar.j0.k();
                        int size = arrayListK.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayListK.get(i5);
                            i5++;
                            Pair pair = (Pair) obj;
                            Object obj2 = pair.a;
                            Object obj3 = pair.b;
                            if (obj2 != null) {
                                if (obj3 != null) {
                                    long jLongValue = ((Long) obj2).longValue();
                                    Calendar calendar = anonymousClass5.a;
                                    calendar.setTimeInMillis(jLongValue);
                                    long jLongValue2 = ((Long) obj3).longValue();
                                    Calendar calendar2 = anonymousClass5.b;
                                    calendar2.setTimeInMillis(jLongValue2);
                                    int i6 = calendar.get(1) - yearGridAdapter.c.k0.f.h;
                                    int i7 = calendar2.get(1) - yearGridAdapter.c.k0.f.h;
                                    View viewQ = gridLayoutManager.q(i6);
                                    View viewQ2 = gridLayoutManager.q(i7);
                                    int i8 = gridLayoutManager.F;
                                    int i9 = i6 / i8;
                                    int i10 = i7 / i8;
                                    for (int i11 = i9; i11 <= i10; i11++) {
                                        View viewQ3 = gridLayoutManager.q(gridLayoutManager.F * i11);
                                        if (viewQ3 != null) {
                                            int top = viewQ3.getTop() + materialCalendar.o0.d.a.top;
                                            int bottom = viewQ3.getBottom() - materialCalendar.o0.d.a.bottom;
                                            canvas.drawRect((i11 != i9 || viewQ == null) ? 0 : (viewQ.getWidth() / 2) + viewQ.getLeft(), top, (i11 != i10 || viewQ2 == null) ? recyclerView2.getWidth() : (viewQ2.getWidth() / 2) + viewQ2.getLeft(), bottom, materialCalendar.o0.h);
                                        }
                                    }
                                }
                            }
                            anonymousClass5 = this;
                        }
                    }
                }
            });
        }
        if (viewInflate.findViewById(com.motorola.motobuds.R.id.month_navigation_fragment_toggle) != null) {
            final MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.motorola.motobuds.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            ViewCompat.x(materialButton, new AccessibilityDelegateCompat() { // from class: com.google.android.material.datepicker.MaterialCalendar.6
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.a;
                    this.f.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    MaterialCalendar materialCalendar = MaterialCalendar.this;
                    accessibilityNodeInfo.setHintText(materialCalendar.u0.getVisibility() == 0 ? materialCalendar.x(com.motorola.motobuds.R.string.mtrl_picker_toggle_to_year_selection) : materialCalendar.x(com.motorola.motobuds.R.string.mtrl_picker_toggle_to_day_selection));
                }
            });
            View viewFindViewById = viewInflate.findViewById(com.motorola.motobuds.R.id.month_navigation_previous);
            this.r0 = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.motorola.motobuds.R.id.month_navigation_next);
            this.s0 = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.t0 = viewInflate.findViewById(com.motorola.motobuds.R.id.mtrl_calendar_year_selector_frame);
            this.u0 = viewInflate.findViewById(com.motorola.motobuds.R.id.mtrl_calendar_day_selector_frame);
            o0(CalendarSelector.f);
            materialButton.setText(this.m0.c());
            this.q0.h(new RecyclerView.OnScrollListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.7
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void a(int i5, RecyclerView recyclerView2) {
                    if (i5 == 0) {
                        recyclerView2.announceForAccessibility(materialButton.getText());
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void b(RecyclerView recyclerView2, int i5, int i6) {
                    CalendarConstraints calendarConstraints = monthsPagerAdapter.c;
                    MaterialCalendar materialCalendar = MaterialCalendar.this;
                    RecyclerView recyclerView3 = materialCalendar.q0;
                    int iQ0 = i5 < 0 ? ((LinearLayoutManager) recyclerView3.getLayoutManager()).Q0() : ((LinearLayoutManager) recyclerView3.getLayoutManager()).R0();
                    Calendar calendarC = UtcDates.c(calendarConstraints.f.f);
                    calendarC.add(2, iQ0);
                    materialCalendar.m0 = new Month(calendarC);
                    Calendar calendarC2 = UtcDates.c(calendarConstraints.f.f);
                    calendarC2.add(2, iQ0);
                    materialButton.setText(new Month(calendarC2).c());
                }
            });
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MaterialCalendar materialCalendar = MaterialCalendar.this;
                    CalendarSelector calendarSelector = materialCalendar.n0;
                    CalendarSelector calendarSelector2 = CalendarSelector.f;
                    CalendarSelector calendarSelector3 = CalendarSelector.g;
                    if (calendarSelector == calendarSelector3) {
                        materialCalendar.o0(calendarSelector2);
                    } else if (calendarSelector == calendarSelector2) {
                        materialCalendar.o0(calendarSelector3);
                    }
                }
            });
            this.s0.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MaterialCalendar materialCalendar = MaterialCalendar.this;
                    int iQ0 = ((LinearLayoutManager) materialCalendar.q0.getLayoutManager()).Q0() + 1;
                    if (iQ0 < materialCalendar.q0.getAdapter().e()) {
                        Calendar calendarC = UtcDates.c(monthsPagerAdapter.c.f.f);
                        calendarC.add(2, iQ0);
                        materialCalendar.n0(new Month(calendarC));
                    }
                }
            });
            this.r0.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MaterialCalendar materialCalendar = MaterialCalendar.this;
                    int iR0 = ((LinearLayoutManager) materialCalendar.q0.getLayoutManager()).R0() - 1;
                    if (iR0 >= 0) {
                        Calendar calendarC = UtcDates.c(monthsPagerAdapter.c.f.f);
                        calendarC.add(2, iR0);
                        materialCalendar.n0(new Month(calendarC));
                    }
                }
            });
        }
        if (!MaterialDatePicker.v0(contextThemeWrapper, R.attr.windowFullscreen)) {
            new PagerSnapHelper().b(this.q0);
        }
        this.q0.e0(monthsPagerAdapter.c.f.d(this.m0));
        ViewCompat.x(this.q0, new AnonymousClass4());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void U(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.i0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.j0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.k0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.l0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.m0);
    }

    @Override // com.google.android.material.datepicker.PickerFragment
    public final void m0(OnSelectionChangedListener onSelectionChangedListener) {
        this.h0.add(onSelectionChangedListener);
    }

    public final void n0(Month month) {
        MonthsPagerAdapter monthsPagerAdapter = (MonthsPagerAdapter) this.q0.getAdapter();
        final int iD = monthsPagerAdapter.c.f.d(month);
        int iD2 = iD - monthsPagerAdapter.c.f.d(this.m0);
        boolean z = Math.abs(iD2) > 3;
        boolean z2 = iD2 > 0;
        this.m0 = month;
        if (z && z2) {
            this.q0.e0(iD - 3);
            this.q0.post(new Runnable() { // from class: com.google.android.material.datepicker.MaterialCalendar.11
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialCalendar.this.q0.h0(iD);
                }
            });
            return;
        }
        RecyclerView recyclerView = this.q0;
        if (!z) {
            recyclerView.post(new Runnable() { // from class: com.google.android.material.datepicker.MaterialCalendar.11
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialCalendar.this.q0.h0(iD);
                }
            });
        } else {
            recyclerView.e0(iD + 3);
            this.q0.post(new Runnable() { // from class: com.google.android.material.datepicker.MaterialCalendar.11
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialCalendar.this.q0.h0(iD);
                }
            });
        }
    }

    public final void o0(CalendarSelector calendarSelector) {
        this.n0 = calendarSelector;
        if (calendarSelector == CalendarSelector.g) {
            this.p0.getLayoutManager().t0(this.m0.h - ((YearGridAdapter) this.p0.getAdapter()).c.k0.f.h);
            this.t0.setVisibility(0);
            this.u0.setVisibility(8);
            this.r0.setVisibility(8);
            this.s0.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.f) {
            this.t0.setVisibility(8);
            this.u0.setVisibility(0);
            this.r0.setVisibility(0);
            this.s0.setVisibility(0);
            n0(this.m0);
        }
    }
}
