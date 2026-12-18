package androidx.preference;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class MultiSelectListPreferenceDialogFragment extends PreferenceDialogFragment {
    public final HashSet n = new HashSet();
    public boolean o;
    public CharSequence[] p;
    public CharSequence[] q;

    @Override // androidx.preference.PreferenceDialogFragment
    public final void c(boolean z) {
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) a();
        if (z && this.o) {
            multiSelectListPreference.getClass();
            HashSet hashSet = multiSelectListPreference.I;
            hashSet.clear();
            hashSet.addAll(this.n);
            multiSelectListPreference.d();
        }
        this.o = false;
    }

    @Override // androidx.preference.PreferenceDialogFragment
    public final void d(AlertDialog.Builder builder) {
        int length = this.q.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = this.n.contains(this.q[i].toString());
        }
        builder.setMultiChoiceItems(this.p, zArr, new DialogInterface.OnMultiChoiceClickListener() { // from class: androidx.preference.MultiSelectListPreferenceDialogFragment.1
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public final void onClick(DialogInterface dialogInterface, int i2, boolean z) {
                MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment = MultiSelectListPreferenceDialogFragment.this;
                HashSet hashSet = multiSelectListPreferenceDialogFragment.n;
                boolean z2 = multiSelectListPreferenceDialogFragment.o;
                if (z) {
                    multiSelectListPreferenceDialogFragment.o = hashSet.add(multiSelectListPreferenceDialogFragment.q[i2].toString()) | z2;
                } else {
                    multiSelectListPreferenceDialogFragment.o = hashSet.remove(multiSelectListPreferenceDialogFragment.q[i2].toString()) | z2;
                }
            }
        });
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        HashSet hashSet = this.n;
        hashSet.clear();
        hashSet.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragment.values"));
        this.o = bundle.getBoolean("MultiSelectListPreferenceDialogFragment.changed", false);
        this.p = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragment.entries");
        this.q = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragment.entryValues");
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragment.values", new ArrayList<>(this.n));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragment.changed", this.o);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragment.entries", this.p);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragment.entryValues", this.q);
    }
}
