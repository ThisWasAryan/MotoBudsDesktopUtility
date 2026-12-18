package androidx.preference;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ListPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {
    public int F0;
    public CharSequence[] G0;
    public CharSequence[] H0;

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        if (bundle != null) {
            this.F0 = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.G0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.H0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) t0();
        CharSequence[] charSequenceArr = listPreference.G;
        CharSequence[] charSequenceArr2 = listPreference.H;
        if (charSequenceArr == null || charSequenceArr2 == null) {
            j.m("ListPreference requires an entries array and an entryValues array.");
            return;
        }
        this.F0 = listPreference.n(listPreference.I);
        this.G0 = listPreference.G;
        this.H0 = charSequenceArr2;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void U(Bundle bundle) {
        super.U(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.F0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.G0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.H0);
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void v0(boolean z) {
        int i;
        if (!z || (i = this.F0) < 0) {
            return;
        }
        String string = this.H0[i].toString();
        ListPreference listPreference = (ListPreference) t0();
        listPreference.getClass();
        listPreference.o(string);
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void w0(AlertDialog.Builder builder) {
        CharSequence[] charSequenceArr = this.G0;
        int i = this.F0;
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: androidx.preference.ListPreferenceDialogFragmentCompat.1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ListPreferenceDialogFragmentCompat listPreferenceDialogFragmentCompat = ListPreferenceDialogFragmentCompat.this;
                listPreferenceDialogFragmentCompat.F0 = i2;
                listPreferenceDialogFragmentCompat.E0 = -1;
                dialogInterface.dismiss();
            }
        };
        AlertController.AlertParams alertParams = builder.a;
        alertParams.o = charSequenceArr;
        alertParams.q = onClickListener;
        alertParams.w = i;
        alertParams.v = true;
        builder.b(null, null);
    }
}
