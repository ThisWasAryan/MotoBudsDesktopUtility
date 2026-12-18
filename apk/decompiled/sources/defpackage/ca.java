package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.motorola.cn.cta.ctadialog.MotoCtaAdvanceDialog;
import com.motorola.cn.cta.ctadialog.MotoCtaDialog;
import com.motorola.cn.cta.ctadialog.PermissionUtils;
import com.motorola.motobuds.R;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ca implements BiConsumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ AppCompatDialog c;

    public /* synthetic */ ca(AppCompatDialog appCompatDialog, Context context, int i) {
        this.a = i;
        this.c = appCompatDialog;
        this.b = context;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.a;
        Context context = this.b;
        AppCompatDialog appCompatDialog = this.c;
        switch (i) {
            case 0:
                MotoCtaAdvanceDialog motoCtaAdvanceDialog = (MotoCtaAdvanceDialog) appCompatDialog;
                Integer num = (Integer) obj;
                CharSequence charSequence = (CharSequence) obj2;
                int i2 = MotoCtaAdvanceDialog.v;
                int iIntValue = PermissionUtils.a(num.intValue()).intValue();
                if (iIntValue != -1) {
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.permission_item, (ViewGroup) motoCtaAdvanceDialog.k, false);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.permission_title);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.permission_desc);
                    textView.setText(iIntValue);
                    textView2.setText(charSequence);
                    motoCtaAdvanceDialog.k.addView(viewInflate);
                } else if (num.intValue() > 0) {
                    try {
                        String string = context.getString(num.intValue());
                        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.permission_item, (ViewGroup) motoCtaAdvanceDialog.k, false);
                        TextView textView3 = (TextView) viewInflate2.findViewById(R.id.permission_title);
                        TextView textView4 = (TextView) viewInflate2.findViewById(R.id.permission_desc);
                        textView3.setText(string);
                        textView4.setText(charSequence);
                        motoCtaAdvanceDialog.k.addView(viewInflate2);
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                MotoCtaDialog motoCtaDialog = (MotoCtaDialog) appCompatDialog;
                Integer num2 = (Integer) obj;
                CharSequence charSequence2 = (CharSequence) obj2;
                int i3 = MotoCtaDialog.z;
                int iIntValue2 = PermissionUtils.a(num2.intValue()).intValue();
                if (iIntValue2 != -1) {
                    View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.permission_item, (ViewGroup) motoCtaDialog.k, false);
                    TextView textView5 = (TextView) viewInflate3.findViewById(R.id.permission_title);
                    TextView textView6 = (TextView) viewInflate3.findViewById(R.id.permission_desc);
                    textView5.setText(iIntValue2);
                    textView6.setText(charSequence2);
                    motoCtaDialog.k.addView(viewInflate3);
                } else if (num2.intValue() > 0) {
                    try {
                        String string2 = context.getString(num2.intValue());
                        View viewInflate4 = LayoutInflater.from(context).inflate(R.layout.permission_item, (ViewGroup) motoCtaDialog.k, false);
                        TextView textView7 = (TextView) viewInflate4.findViewById(R.id.permission_title);
                        TextView textView8 = (TextView) viewInflate4.findViewById(R.id.permission_desc);
                        textView7.setText(string2);
                        textView8.setText(charSequence2);
                        motoCtaDialog.k.addView(viewInflate4);
                    } catch (Exception unused2) {
                        return;
                    }
                }
                break;
        }
    }
}
