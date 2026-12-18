package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.chip.Chip;
import com.motorola.motobuds.R;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class TimePickerClockPresenter implements ClockHandView.OnRotateListener, TimePickerView.OnSelectionChange, TimePickerView.OnPeriodChangeListener, ClockHandView.OnActionUpListener, TimePickerPresenter {
    public static final String[] k = {"12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};
    public static final String[] l = {"00", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};
    public static final String[] m = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};
    public final TimePickerView f;
    public final TimeModel g;
    public float h;
    public float i;
    public boolean j = false;

    public TimePickerClockPresenter(TimePickerView timePickerView, TimeModel timeModel) {
        this.f = timePickerView;
        this.g = timeModel;
        if (timeModel.h == 0) {
            timePickerView.B.setVisibility(0);
        }
        timePickerView.z.o.add(this);
        timePickerView.D = this;
        timePickerView.C = this;
        timePickerView.z.w = this;
        for (int i = 0; i < 12; i++) {
            Resources resources = this.f.getResources();
            String[] strArr = k;
            strArr[i] = TimeModel.a(resources, strArr[i], "%d");
        }
        for (int i2 = 0; i2 < 12; i2++) {
            Resources resources2 = this.f.getResources();
            String[] strArr2 = m;
            strArr2[i2] = TimeModel.a(resources2, strArr2[i2], "%02d");
        }
        invalidate();
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public final void a() {
        this.f.setVisibility(0);
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public final void b() {
        this.f.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OnRotateListener
    public final void c(float f, boolean z) {
        if (this.j) {
            return;
        }
        TimeModel timeModel = this.g;
        int i = timeModel.i;
        int i2 = timeModel.j;
        int iRound = Math.round(f);
        int i3 = timeModel.k;
        TimePickerView timePickerView = this.f;
        if (i3 == 12) {
            int i4 = ((iRound + 3) / 6) % 60;
            timeModel.j = i4;
            this.h = (float) Math.floor(i4 * 6);
        } else {
            int i5 = (iRound + 15) / 30;
            if (timeModel.h == 1) {
                i5 %= 12;
                if (timePickerView.A.A.z == 2) {
                    i5 += 12;
                }
            }
            timeModel.c(i5);
            this.i = (timeModel.b() * 30) % 360;
        }
        if (z) {
            return;
        }
        e();
        if (timeModel.j == i2 && timeModel.i == i) {
            return;
        }
        timePickerView.performHapticFeedback(4);
    }

    public final void d(int i, boolean z) {
        String[] strArr;
        int i2;
        boolean z2 = i == 12;
        TimePickerView timePickerView = this.f;
        ClockHandView clockHandView = timePickerView.z;
        Chip chip = timePickerView.y;
        Chip chip2 = timePickerView.x;
        ClockFaceView clockFaceView = timePickerView.A;
        clockHandView.i = z2;
        TimeModel timeModel = this.g;
        timeModel.k = i;
        int i3 = timeModel.h;
        if (z2) {
            strArr = m;
        } else {
            strArr = i3 == 1 ? l : k;
        }
        if (z2) {
            i2 = R.string.material_minute_suffix;
        } else {
            i2 = i3 == 1 ? R.string.material_hour_24h_suffix : R.string.material_hour_suffix;
        }
        clockFaceView.q(i2, strArr);
        int i4 = (timeModel.k == 10 && i3 == 1 && timeModel.i >= 12) ? 2 : 1;
        ClockHandView clockHandView2 = clockFaceView.A;
        clockHandView2.z = i4;
        clockHandView2.invalidate();
        timePickerView.z.b(z2 ? this.h : this.i, z);
        boolean z3 = i == 12;
        chip2.setChecked(z3);
        int i5 = z3 ? 2 : 0;
        WeakHashMap weakHashMap = ViewCompat.a;
        chip2.setAccessibilityLiveRegion(i5);
        boolean z4 = i == 10;
        chip.setChecked(z4);
        chip.setAccessibilityLiveRegion(z4 ? 2 : 0);
        ViewCompat.x(chip, new ClickActionDelegate(timePickerView.getContext()) { // from class: com.google.android.material.timepicker.TimePickerClockPresenter.1
            @Override // com.google.android.material.timepicker.ClickActionDelegate, androidx.core.view.AccessibilityDelegateCompat
            public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.d(view, accessibilityNodeInfoCompat);
                Resources resources = view.getResources();
                TimeModel timeModel2 = TimePickerClockPresenter.this.g;
                accessibilityNodeInfoCompat.m(resources.getString(timeModel2.h == 1 ? R.string.material_hour_24h_suffix : R.string.material_hour_suffix, String.valueOf(timeModel2.b())));
            }
        });
        ViewCompat.x(chip2, new ClickActionDelegate(timePickerView.getContext()) { // from class: com.google.android.material.timepicker.TimePickerClockPresenter.2
            @Override // com.google.android.material.timepicker.ClickActionDelegate, androidx.core.view.AccessibilityDelegateCompat
            public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.d(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m(view.getResources().getString(R.string.material_minute_suffix, String.valueOf(TimePickerClockPresenter.this.g.j)));
            }
        });
    }

    public final void e() {
        TimeModel timeModel = this.g;
        int i = timeModel.l;
        int iB = timeModel.b();
        int i2 = timeModel.j;
        TimePickerView timePickerView = this.f;
        Chip chip = timePickerView.y;
        Chip chip2 = timePickerView.x;
        timePickerView.B.b(i == 1 ? R.id.material_clock_period_pm_button : R.id.material_clock_period_am_button, true);
        Locale locale = timePickerView.getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(i2));
        String str2 = String.format(locale, "%02d", Integer.valueOf(iB));
        if (!TextUtils.equals(chip2.getText(), str)) {
            chip2.setText(str);
        }
        if (TextUtils.equals(chip.getText(), str2)) {
            return;
        }
        chip.setText(str2);
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public final void invalidate() {
        TimeModel timeModel = this.g;
        this.i = (timeModel.b() * 30) % 360;
        this.h = timeModel.j * 6;
        d(timeModel.k, false);
        e();
    }
}
