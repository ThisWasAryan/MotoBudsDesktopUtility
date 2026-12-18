package com.google.android.material.datepicker;

import android.app.DatePickerDialog;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.google.android.material.dialog.InsetDialogOnTouchListener;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class MaterialStyledDatePickerDialog extends DatePickerDialog {
    @Override // android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(null);
        getWindow().getDecorView().setOnTouchListener(new InsetDialogOnTouchListener(this, null));
    }
}
