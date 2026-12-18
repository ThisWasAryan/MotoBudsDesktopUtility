package androidx.preference;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceDialogFragmentCompat extends DialogFragment implements DialogInterface.OnClickListener {
    public CharSequence A0;
    public CharSequence B0;
    public int C0;
    public BitmapDrawable D0;
    public int E0;
    public DialogPreference x0;
    public CharSequence y0;
    public CharSequence z0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api30Impl {
        @DoNotInline
        public static void a(@NonNull Window window) {
            window.getDecorView().getWindowInsetsController().show(WindowInsets.Type.ime());
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void K(Bundle bundle) {
        super.K(bundle);
        ActivityResultCaller activityResultCallerZ = z(true);
        if (!(activityResultCallerZ instanceof DialogPreference.TargetFragment)) {
            j.m("Target fragment must implement TargetFragment interface");
            return;
        }
        DialogPreference.TargetFragment targetFragment = (DialogPreference.TargetFragment) activityResultCallerZ;
        c0().getString("key");
        if (bundle == null) {
            targetFragment.f();
            this.x0 = null;
            throw null;
        }
        this.y0 = bundle.getCharSequence("PreferenceDialogFragment.title");
        this.z0 = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
        this.A0 = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
        this.B0 = bundle.getCharSequence("PreferenceDialogFragment.message");
        this.C0 = bundle.getInt("PreferenceDialogFragment.layout", 0);
        Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
        if (bitmap != null) {
            this.D0 = new BitmapDrawable(w(), bitmap);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void U(Bundle bundle) {
        super.U(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.y0);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.z0);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.A0);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.B0);
        bundle.putInt("PreferenceDialogFragment.layout", this.C0);
        BitmapDrawable bitmapDrawable = this.D0;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.E0 = i;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        v0(this.E0 == -1);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog p0(Bundle bundle) {
        this.E0 = -2;
        AlertDialog.Builder builder = new AlertDialog.Builder(d0());
        CharSequence charSequence = this.y0;
        AlertController.AlertParams alertParams = builder.a;
        alertParams.d = charSequence;
        alertParams.c = this.D0;
        builder.b(this.z0, this);
        alertParams.i = this.A0;
        alertParams.j = this;
        d0();
        int i = this.C0;
        View viewInflate = i != 0 ? t().inflate(i, (ViewGroup) null) : null;
        if (viewInflate != null) {
            u0(viewInflate);
            alertParams.s = viewInflate;
            alertParams.r = 0;
        } else {
            alertParams.f = this.B0;
        }
        w0(builder);
        AlertDialog alertDialogA = builder.a();
        if (this instanceof EditTextPreferenceDialogFragmentCompat) {
            Api30Impl.a(alertDialogA.getWindow());
        }
        return alertDialogA;
    }

    public final DialogPreference t0() {
        if (this.x0 == null) {
            c0().getString("key");
            ((DialogPreference.TargetFragment) z(true)).f();
            this.x0 = null;
        }
        return this.x0;
    }

    public void u0(View view) {
        int i;
        View viewFindViewById = view.findViewById(android.R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.B0;
            if (TextUtils.isEmpty(charSequence)) {
                i = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i = 0;
            }
            if (viewFindViewById.getVisibility() != i) {
                viewFindViewById.setVisibility(i);
            }
        }
    }

    public abstract void v0(boolean z);

    public void w0(AlertDialog.Builder builder) {
    }
}
