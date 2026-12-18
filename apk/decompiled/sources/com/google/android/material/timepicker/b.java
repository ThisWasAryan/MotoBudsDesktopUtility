package com.google.android.material.timepicker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                TimePickerPresenter timePickerPresenter = ((MaterialTimePicker) obj).F0;
                if (timePickerPresenter instanceof TimePickerTextInputPresenter) {
                    ((TimePickerTextInputPresenter) timePickerPresenter).d();
                }
                break;
            default:
                ((RadialViewGroup) obj).i();
                break;
        }
    }
}
