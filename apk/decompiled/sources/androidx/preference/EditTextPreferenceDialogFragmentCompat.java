package androidx.preference;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class EditTextPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {
    public EditText F0;
    public CharSequence G0;
    public final Runnable H0 = new Runnable() { // from class: androidx.preference.EditTextPreferenceDialogFragmentCompat.1
        @Override // java.lang.Runnable
        public final void run() {
            EditTextPreferenceDialogFragmentCompat editTextPreferenceDialogFragmentCompat = EditTextPreferenceDialogFragmentCompat.this;
            Runnable runnable = editTextPreferenceDialogFragmentCompat.H0;
            long j = editTextPreferenceDialogFragmentCompat.I0;
            if (j == -1 || j + 1000 <= SystemClock.currentThreadTimeMillis()) {
                return;
            }
            EditText editText = editTextPreferenceDialogFragmentCompat.F0;
            if (editText == null || !editText.isFocused()) {
                editTextPreferenceDialogFragmentCompat.I0 = -1L;
            } else if (((InputMethodManager) editTextPreferenceDialogFragmentCompat.F0.getContext().getSystemService("input_method")).showSoftInput(editTextPreferenceDialogFragmentCompat.F0, 0)) {
                editTextPreferenceDialogFragmentCompat.I0 = -1L;
            } else {
                editTextPreferenceDialogFragmentCompat.F0.removeCallbacks(runnable);
                editTextPreferenceDialogFragmentCompat.F0.postDelayed(runnable, 50L);
            }
        }
    };
    public long I0 = -1;

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        if (bundle == null) {
            this.G0 = ((EditTextPreference) t0()).G;
        } else {
            this.G0 = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void U(Bundle bundle) {
        super.U(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.G0);
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void u0(View view) {
        super.u0(view);
        EditText editText = (EditText) view.findViewById(android.R.id.edit);
        this.F0 = editText;
        if (editText == null) {
            j.m("Dialog view must contain an EditText with id @android:id/edit");
            return;
        }
        editText.requestFocus();
        this.F0.setText(this.G0);
        EditText editText2 = this.F0;
        editText2.setSelection(editText2.getText().length());
        ((EditTextPreference) t0()).getClass();
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void v0(boolean z) {
        if (z) {
            String string = this.F0.getText().toString();
            EditTextPreference editTextPreference = (EditTextPreference) t0();
            editTextPreference.getClass();
            editTextPreference.n(string);
        }
    }
}
