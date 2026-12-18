package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
abstract class PickerFragment<S> extends Fragment {
    public final LinkedHashSet h0 = new LinkedHashSet();

    public void m0(OnSelectionChangedListener onSelectionChangedListener) {
        this.h0.add(onSelectionChangedListener);
    }
}
