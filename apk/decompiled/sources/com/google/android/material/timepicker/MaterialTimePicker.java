package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.motorola.motobuds.R;
import defpackage.j;
import defpackage.wa;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class MaterialTimePicker extends DialogFragment implements TimePickerView.OnDoubleTapListener {
    public TimePickerView B0;
    public ViewStub C0;
    public TimePickerClockPresenter D0;
    public TimePickerTextInputPresenter E0;
    public TimePickerPresenter F0;
    public int G0;
    public int H0;
    public CharSequence J0;
    public CharSequence L0;
    public CharSequence N0;
    public MaterialButton O0;
    public Button P0;
    public TimeModel R0;
    public final LinkedHashSet x0 = new LinkedHashSet();
    public final LinkedHashSet y0 = new LinkedHashSet();
    public final LinkedHashSet z0 = new LinkedHashSet();
    public final LinkedHashSet A0 = new LinkedHashSet();
    public int I0 = 0;
    public int K0 = 0;
    public int M0 = 0;
    public int Q0 = 0;
    public int S0 = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        if (bundle == null) {
            bundle = this.l;
        }
        if (bundle == null) {
            return;
        }
        TimeModel timeModel = (TimeModel) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.R0 = timeModel;
        if (timeModel == null) {
            this.R0 = new TimeModel(0, 0, 10, 0);
        }
        this.Q0 = bundle.getInt("TIME_PICKER_INPUT_MODE", this.R0.h != 1 ? 0 : 1);
        this.I0 = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.J0 = bundle.getCharSequence("TIME_PICKER_TITLE_TEXT");
        this.K0 = bundle.getInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", 0);
        this.L0 = bundle.getCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT");
        this.M0 = bundle.getInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", 0);
        this.N0 = bundle.getCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT");
        this.S0 = bundle.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.material_timepicker_dialog, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(R.id.material_timepicker_view);
        this.B0 = timePickerView;
        timePickerView.E = this;
        this.C0 = (ViewStub) viewGroup2.findViewById(R.id.material_textinput_timepicker);
        this.O0 = (MaterialButton) viewGroup2.findViewById(R.id.material_timepicker_mode_button);
        TextView textView = (TextView) viewGroup2.findViewById(R.id.header_title);
        int i = this.I0;
        if (i != 0) {
            textView.setText(i);
        } else if (!TextUtils.isEmpty(this.J0)) {
            textView.setText(this.J0);
        }
        t0(this.O0);
        Button button = (Button) viewGroup2.findViewById(R.id.material_timepicker_ok_button);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.MaterialTimePicker.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
                Iterator it = materialTimePicker.x0.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                materialTimePicker.o0(false, false);
            }
        });
        int i2 = this.K0;
        if (i2 != 0) {
            button.setText(i2);
        } else if (!TextUtils.isEmpty(this.L0)) {
            button.setText(this.L0);
        }
        Button button2 = (Button) viewGroup2.findViewById(R.id.material_timepicker_cancel_button);
        this.P0 = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.MaterialTimePicker.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
                Iterator it = materialTimePicker.y0.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                materialTimePicker.o0(false, false);
            }
        });
        int i3 = this.M0;
        if (i3 != 0) {
            this.P0.setText(i3);
        } else if (!TextUtils.isEmpty(this.N0)) {
            this.P0.setText(this.N0);
        }
        Button button3 = this.P0;
        if (button3 != null) {
            button3.setVisibility(this.n0 ? 0 : 8);
        }
        this.O0.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.MaterialTimePicker.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
                materialTimePicker.Q0 = materialTimePicker.Q0 == 0 ? 1 : 0;
                materialTimePicker.t0(materialTimePicker.O0);
            }
        });
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void N() {
        super.N();
        this.F0 = null;
        this.D0 = null;
        this.E0 = null;
        TimePickerView timePickerView = this.B0;
        if (timePickerView != null) {
            timePickerView.E = null;
            this.B0 = null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void U(Bundle bundle) {
        super.U(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.R0);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.Q0);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.I0);
        bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", this.J0);
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", this.K0);
        bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", this.L0);
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", this.M0);
        bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", this.N0);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.S0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        if (this.F0 instanceof TimePickerTextInputPresenter) {
            view.postDelayed(new b(0, this), 100L);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.z0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.A0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog p0(Bundle bundle) {
        Context contextD0 = d0();
        int i = this.S0;
        if (i == 0) {
            TypedValue typedValueA = MaterialAttributes.a(d0(), R.attr.materialTimePickerTheme);
            i = typedValueA == null ? 0 : typedValueA.data;
        }
        Dialog dialog = new Dialog(contextD0, i);
        Context context = dialog.getContext();
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context, null, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, com.google.android.material.R.styleable.D, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
        this.H0 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        this.G0 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        materialShapeDrawable.j(context);
        materialShapeDrawable.m(ColorStateList.valueOf(color));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(materialShapeDrawable);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        materialShapeDrawable.l(ViewCompat.i(window.getDecorView()));
        return dialog;
    }

    public final void t0(MaterialButton materialButton) {
        TimePickerPresenter timePickerPresenter;
        Pair pair;
        if (materialButton == null || this.B0 == null || this.C0 == null) {
            return;
        }
        TimePickerPresenter timePickerPresenter2 = this.F0;
        if (timePickerPresenter2 != null) {
            timePickerPresenter2.b();
        }
        int i = this.Q0;
        TimePickerView timePickerView = this.B0;
        ViewStub viewStub = this.C0;
        if (i == 0) {
            TimePickerClockPresenter timePickerClockPresenter = this.D0;
            TimePickerClockPresenter timePickerClockPresenter2 = timePickerClockPresenter;
            if (timePickerClockPresenter == null) {
                timePickerClockPresenter2 = new TimePickerClockPresenter(timePickerView, this.R0);
            }
            this.D0 = timePickerClockPresenter2;
            timePickerPresenter = timePickerClockPresenter2;
        } else {
            if (this.E0 == null) {
                this.E0 = new TimePickerTextInputPresenter((LinearLayout) viewStub.inflate(), this.R0);
            }
            TimePickerTextInputPresenter timePickerTextInputPresenter = this.E0;
            timePickerTextInputPresenter.j.setChecked(false);
            timePickerTextInputPresenter.k.setChecked(false);
            timePickerPresenter = this.E0;
        }
        this.F0 = timePickerPresenter;
        timePickerPresenter.a();
        this.F0.invalidate();
        int i2 = this.Q0;
        if (i2 == 0) {
            pair = new Pair(Integer.valueOf(this.G0), Integer.valueOf(R.string.material_timepicker_text_input_mode_description));
        } else {
            if (i2 != 1) {
                j.x(wa.e(i2, "no icon for mode: "));
                return;
            }
            pair = new Pair(Integer.valueOf(this.H0), Integer.valueOf(R.string.material_timepicker_clock_mode_description));
        }
        materialButton.setIconResource(((Integer) pair.first).intValue());
        materialButton.setContentDescription(w().getString(((Integer) pair.second).intValue()));
        materialButton.sendAccessibilityEvent(4);
    }
}
