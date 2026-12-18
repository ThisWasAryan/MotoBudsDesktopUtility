package com.google.android.material.textfield;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnFocusChangeListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ EndIconDelegate g;

    public /* synthetic */ b(EndIconDelegate endIconDelegate, int i) {
        this.f = i;
        this.g = endIconDelegate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.f;
        EndIconDelegate endIconDelegate = this.g;
        switch (i) {
            case 0:
                ClearTextEndIconDelegate clearTextEndIconDelegate = (ClearTextEndIconDelegate) endIconDelegate;
                clearTextEndIconDelegate.s(clearTextEndIconDelegate.t());
                break;
            default:
                DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = (DropdownMenuEndIconDelegate) endIconDelegate;
                dropdownMenuEndIconDelegate.l = z;
                dropdownMenuEndIconDelegate.p();
                if (!z) {
                    dropdownMenuEndIconDelegate.s(false);
                    dropdownMenuEndIconDelegate.m = false;
                }
                break;
        }
    }
}
