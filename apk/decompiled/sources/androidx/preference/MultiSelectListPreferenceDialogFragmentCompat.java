package androidx.preference;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {
    public final HashSet F0 = new HashSet();
    public boolean G0;
    public CharSequence[] H0;
    public CharSequence[] I0;

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        HashSet hashSet = this.F0;
        hashSet.clear();
        hashSet.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
        this.G0 = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
        this.H0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
        this.I0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void U(Bundle bundle) {
        super.U(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.F0));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.G0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.H0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.I0);
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void v0(boolean z) {
        if (z && this.G0) {
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) t0();
            multiSelectListPreference.getClass();
            HashSet hashSet = multiSelectListPreference.I;
            hashSet.clear();
            hashSet.addAll(this.F0);
            multiSelectListPreference.d();
        }
        this.G0 = false;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void w0(AlertDialog.Builder builder) {
        int length = this.I0.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = this.F0.contains(this.I0[i].toString());
        }
        CharSequence[] charSequenceArr = this.H0;
        DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener = new DialogInterface.OnMultiChoiceClickListener() { // from class: androidx.preference.MultiSelectListPreferenceDialogFragmentCompat.1
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public final void onClick(DialogInterface dialogInterface, int i2, boolean z) {
                MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat = MultiSelectListPreferenceDialogFragmentCompat.this;
                HashSet hashSet = multiSelectListPreferenceDialogFragmentCompat.F0;
                boolean z2 = multiSelectListPreferenceDialogFragmentCompat.G0;
                if (z) {
                    multiSelectListPreferenceDialogFragmentCompat.G0 = hashSet.add(multiSelectListPreferenceDialogFragmentCompat.I0[i2].toString()) | z2;
                } else {
                    multiSelectListPreferenceDialogFragmentCompat.G0 = hashSet.remove(multiSelectListPreferenceDialogFragmentCompat.I0[i2].toString()) | z2;
                }
            }
        };
        AlertController.AlertParams alertParams = builder.a;
        alertParams.o = charSequenceArr;
        alertParams.x = onMultiChoiceClickListener;
        alertParams.t = zArr;
        alertParams.u = true;
    }
}
