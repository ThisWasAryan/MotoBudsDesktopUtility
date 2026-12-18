package com.google.android.material.textfield;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ EndIconDelegate g;

    public /* synthetic */ d(EndIconDelegate endIconDelegate, int i) {
        this.f = i;
        this.g = endIconDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        EndIconDelegate endIconDelegate = this.g;
        switch (i) {
            case 0:
                ((ClearTextEndIconDelegate) endIconDelegate).s(true);
                break;
            default:
                DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = (DropdownMenuEndIconDelegate) endIconDelegate;
                boolean zIsPopupShowing = dropdownMenuEndIconDelegate.h.isPopupShowing();
                dropdownMenuEndIconDelegate.s(zIsPopupShowing);
                dropdownMenuEndIconDelegate.m = zIsPopupShowing;
                break;
        }
    }
}
