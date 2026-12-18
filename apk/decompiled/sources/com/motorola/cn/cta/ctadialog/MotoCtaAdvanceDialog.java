package com.motorola.cn.cta.ctadialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.motorola.cn.cta.ctadialog.MotoCtaAdvanceDialog;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import defpackage.ca;
import defpackage.ha;
import defpackage.j;
import defpackage.p;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MotoCtaAdvanceDialog extends AppCompatDialog {
    public static final /* synthetic */ int v = 0;
    public LinearLayout k;
    public boolean l;
    public boolean m;
    public String n;
    public final LinkedHashMap o;
    public String p;
    public String q;
    public ha r;
    public ha s;
    public final int t;
    public int u;

    public MotoCtaAdvanceDialog(LandingPageActivity landingPageActivity) {
        super(landingPageActivity, R.style.MotoCta_Dialog_Advance_DayNight);
        this.l = false;
        this.m = false;
        this.n = null;
        this.o = new LinkedHashMap();
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = 0;
        this.u = 0;
        setOwnerActivity(landingPageActivity);
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.cta_color_surface_container, typedValue, true);
        int i = typedValue.resourceId;
        if (i != 0) {
            this.t = ContextCompat.c(landingPageActivity, i);
        }
        e().v(1);
        if (((-16777216) & R.style.MotoCta_Dialog_Advance_DayNight) == 0 || (16711680 & R.style.MotoCta_Dialog_Advance_DayNight) == 0) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.cta_color_primary});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (color != 0) {
            return;
        }
        j.m("The theme id must be Theme.MyUI.DayNight.Dialog.Alert(or descendant)");
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.cta_color_primary});
        final int i = 0;
        this.u = typedArrayObtainStyledAttributes.getColor(0, getContext().getColor(R.color.cta_dialog_message_link_color));
        typedArrayObtainStyledAttributes.recycle();
        setContentView(R.layout.cta_advance_dialog);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.parentPanel);
        Window window = getWindow();
        if (CommonUtils.a(getContext()) && viewGroup != null && window != null) {
            View decorView = window.getDecorView();
            ViewCompat.E(viewGroup, new p(this, 3, new Rect(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom())));
        }
        final int i2 = 1;
        if (window != null) {
            window.getDecorView().setSystemUiVisibility(1024);
            int i3 = this.t;
            new WindowInsetsControllerCompat(window, window.getDecorView()).c(i3 != 0 && androidx.core.graphics.ColorUtils.c(i3) > 0.5d);
            window.setGravity(81);
        }
        LinkedHashMap linkedHashMap = this.o;
        if (linkedHashMap.isEmpty()) {
            j.x("Must set advance permission description map");
            return;
        }
        TextView textView = (TextView) findViewById(R.id.alertTitle);
        this.k = (LinearLayout) findViewById(R.id.contentParent);
        TextView textView2 = (TextView) findViewById(R.id.button_message);
        Button button = (Button) findViewById(android.R.id.button1);
        Button button2 = (Button) findViewById(android.R.id.button2);
        Context context = getContext();
        if (textView != null) {
            if (this.l) {
                textView.setText(R.string.use_basic_title);
            } else {
                textView.setText(R.string.use_advance_title);
            }
        }
        if (button != null) {
            if (TextUtils.isEmpty(null)) {
                button.setText(R.string.agree);
            } else {
                button.setText((CharSequence) null);
            }
            button.setOnClickListener(new View.OnClickListener(this) { // from class: ba
                public final /* synthetic */ MotoCtaAdvanceDialog g;

                {
                    this.g = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i;
                    MotoCtaAdvanceDialog motoCtaAdvanceDialog = this.g;
                    switch (i4) {
                        case 0:
                            ha haVar = motoCtaAdvanceDialog.r;
                            if (haVar != null) {
                                haVar.onClick(motoCtaAdvanceDialog, -1);
                            }
                            motoCtaAdvanceDialog.dismiss();
                            break;
                        default:
                            ha haVar2 = motoCtaAdvanceDialog.s;
                            if (haVar2 != null) {
                                haVar2.onClick(motoCtaAdvanceDialog, -2);
                            }
                            motoCtaAdvanceDialog.dismiss();
                            break;
                    }
                }
            });
        }
        if (button2 != null) {
            if (!TextUtils.isEmpty(null)) {
                button2.setText((CharSequence) null);
            } else if (this.l) {
                button2.setText(R.string.exit_app);
            } else {
                button2.setText(R.string.disagree);
            }
            button2.setOnClickListener(new View.OnClickListener(this) { // from class: ba
                public final /* synthetic */ MotoCtaAdvanceDialog g;

                {
                    this.g = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i2;
                    MotoCtaAdvanceDialog motoCtaAdvanceDialog = this.g;
                    switch (i4) {
                        case 0:
                            ha haVar = motoCtaAdvanceDialog.r;
                            if (haVar != null) {
                                haVar.onClick(motoCtaAdvanceDialog, -1);
                            }
                            motoCtaAdvanceDialog.dismiss();
                            break;
                        default:
                            ha haVar2 = motoCtaAdvanceDialog.s;
                            if (haVar2 != null) {
                                haVar2.onClick(motoCtaAdvanceDialog, -2);
                            }
                            motoCtaAdvanceDialog.dismiss();
                            break;
                    }
                }
            });
        }
        if (textView2 != null) {
            if (!TextUtils.isEmpty(this.q)) {
                textView2.setText(this.q);
            } else if (this.m) {
                textView2.setText(R.string.button_message_for_complete);
            } else {
                textView2.setText(R.string.button_message_for_complete_with_privacy);
            }
        }
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        if (this.k != null && !linkedHashMap.isEmpty()) {
            TextView textView3 = (TextView) LayoutInflater.from(context).inflate(R.layout.permission_summary_text_view, (ViewGroup) this.k, false);
            if (TextUtils.isEmpty(this.n)) {
                textView3.setText(R.string.permission_summary);
            } else {
                textView3.setText(this.n);
            }
            this.k.addView(textView3);
            linkedHashMap.forEach(new ca(this, context, 0));
        }
        if (this.k != null && !TextUtils.isEmpty(this.p)) {
            TextView textView4 = (TextView) LayoutInflater.from(context).inflate(R.layout.permission_supplement_text_view, (ViewGroup) this.k, false);
            textView4.setText(this.p);
            this.k.addView(textView4);
        }
        if (this.m || this.k == null) {
            return;
        }
        TextView textView5 = (TextView) LayoutInflater.from(context).inflate(R.layout.privacy_agreement_text_view, (ViewGroup) this.k, false);
        if (!TextUtils.isEmpty(null)) {
            textView5.setText((CharSequence) null);
        } else {
            if (!TextUtils.isEmpty(null)) {
                throw null;
            }
            String string = context.getString(R.string.privacy_file_link_title);
            String string2 = context.getString(R.string.privacy_agreement, string);
            SpannableString spannableString = new SpannableString(string2);
            int iIndexOf = string2.indexOf(string);
            if (iIndexOf >= 0) {
                spannableString.setSpan(new ClickableSpan() { // from class: com.motorola.cn.cta.ctadialog.MotoCtaAdvanceDialog.1
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View view) {
                        int i4 = MotoCtaAdvanceDialog.v;
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        textPaint.setColor(MotoCtaAdvanceDialog.this.u);
                        textPaint.setUnderlineText(true);
                    }
                }, iIndexOf, string.length() + iIndexOf, 17);
            }
            textView5.setText(spannableString);
            textView5.setMovementMethod(LinkMovementMethod.getInstance());
        }
        this.k.addView(textView5);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class ClickableSpanWrapper extends ClickableSpan {
        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint textPaint) {
            throw null;
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View view) {
        }
    }
}
