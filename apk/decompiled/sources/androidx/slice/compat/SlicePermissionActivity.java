package androidx.slice.compat;

import android.content.ContentProviderClient;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.Html;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.text.BidiFormatter;
import androidx.core.text.TextDirectionHeuristicCompat;
import androidx.core.text.TextDirectionHeuristicsCompat;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class SlicePermissionActivity extends AppCompatActivity implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {
    public Uri G;
    public String H;
    public String I;
    public AlertDialog J;

    public static CharSequence E(PackageManager packageManager, ApplicationInfo applicationInfo) {
        String string = Html.fromHtml(applicationInfo.loadLabel(packageManager).toString()).toString();
        int length = string.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = string.codePointAt(iCharCount);
            int type = Character.getType(iCodePointAt);
            if (type == 13 || type == 15 || type == 14) {
                string = string.substring(0, iCharCount);
                break;
            }
            if (type == 12) {
                string = string.substring(0, iCharCount) + " " + string.substring(Character.charCount(iCodePointAt) + iCharCount);
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strTrim = string.trim();
        if (strTrim.isEmpty()) {
            return applicationInfo.packageName;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(42.0f);
        return TextUtils.ellipsize(strTrim, textPaint, 500.0f, TextUtils.TruncateAt.END);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (i == -1) {
            String packageName = getPackageName();
            String str = this.H;
            Uri uriBuild = this.G.buildUpon().path("").build();
            try {
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    throw new IllegalArgumentException("No provider found for " + uriBuild);
                }
                SliceProviderCompat.ProviderHolder providerHolder = new SliceProviderCompat.ProviderHolder(contentProviderClientAcquireUnstableContentProviderClient);
                try {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("slice_uri", uriBuild);
                    bundle.putString("provider_pkg", packageName);
                    bundle.putString("pkg", str);
                    contentProviderClientAcquireUnstableContentProviderClient.call("grant_perms", "supports_versioned_parcelable", bundle);
                    providerHolder.close();
                } catch (Throwable th) {
                    try {
                        providerHolder.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (RemoteException e) {
                Log.e("SliceProviderCompat", "Unable to get slice descendants", e);
            }
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.G = (Uri) getIntent().getParcelableExtra("slice_uri");
        this.H = getIntent().getStringExtra("pkg");
        this.I = getIntent().getStringExtra("provider_pkg");
        try {
            PackageManager packageManager = getPackageManager();
            BidiFormatter bidiFormatterC = BidiFormatter.c();
            String string = E(packageManager, packageManager.getApplicationInfo(this.H, 0)).toString();
            bidiFormatterC.getClass();
            TextDirectionHeuristicCompat textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.a;
            String string2 = string == null ? null : bidiFormatterC.d(string).toString();
            BidiFormatter bidiFormatterC2 = BidiFormatter.c();
            String string3 = E(packageManager, packageManager.getApplicationInfo(this.I, 0)).toString();
            bidiFormatterC2.getClass();
            String string4 = string3 == null ? null : bidiFormatterC2.d(string3).toString();
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            AlertController.AlertParams alertParams = builder.a;
            alertParams.d = getString(R.string.abc_slice_permission_title, string2, string4);
            alertParams.s = null;
            alertParams.r = R.layout.abc_slice_permission_request;
            alertParams.i = alertParams.a.getText(R.string.abc_slice_permission_deny);
            alertParams.j = this;
            alertParams.g = alertParams.a.getText(R.string.abc_slice_permission_allow);
            alertParams.h = this;
            alertParams.m = this;
            AlertDialog alertDialogA = builder.a();
            alertDialogA.show();
            this.J = alertDialogA;
            ((TextView) alertDialogA.getWindow().getDecorView().findViewById(R.id.text1)).setText(getString(R.string.abc_slice_permission_text_1, string4));
            ((TextView) this.J.getWindow().getDecorView().findViewById(R.id.text2)).setText(getString(R.string.abc_slice_permission_text_2, string4));
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("SlicePermissionActivity", "Couldn't find package", e);
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AlertDialog alertDialog = this.J;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.J.cancel();
    }
}
