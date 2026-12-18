package com.motorola.cn.cta.ctadialog;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import com.motorola.cn.cta.ctadialog.MotoCtaAdvanceDialog;
import com.motorola.cn.cta.ctadialog.MotoCtaDialog;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import defpackage.ca;
import defpackage.j;
import defpackage.m8;
import defpackage.o8;
import java.util.Comparator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MotoCtaDialog extends AppCompatDialog {
    public static final /* synthetic */ int z = 0;
    public LinearLayout k;
    public TextView l;
    public int m;
    public String n;
    public String o;
    public m8 p;
    public String q;
    public final LinkedHashMap r;
    public final LinkedHashMap s;
    public String t;
    public o8 u;
    public String v;
    public o8 w;
    public final LandingPageActivity x;
    public int y;

    public MotoCtaDialog(LandingPageActivity landingPageActivity) {
        super(landingPageActivity, R.style.MotoCta_Dialog_Full_DayNight);
        this.m = 0;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = new LinkedHashMap();
        this.s = new LinkedHashMap();
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.y = 0;
        this.x = landingPageActivity;
        e().v(1);
        if (((-16777216) & R.style.MotoCta_Dialog_Full_DayNight) == 0 || (16711680 & R.style.MotoCta_Dialog_Full_DayNight) == 0) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.cta_color_primary});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (color != 0) {
            return;
        }
        j.m("The alert dialog theme must be MotoCtaAppTheme.Dialog.Alert.DayNight (or descendant)");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:48:0x013d  */
    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        CtaLayoutUtils.LayoutType layoutType;
        float f;
        float f2;
        int dimensionPixelSize;
        NestedScrollView nestedScrollView;
        int i;
        super.onCreate(bundle);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.cta_color_primary});
        final int i2 = 0;
        this.y = typedArrayObtainStyledAttributes.getColor(0, getContext().getColor(R.color.cta_dialog_message_link_color));
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        Configuration configuration = context.getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        int i4 = configuration.screenHeightDp;
        int iMin = Math.min(i3, i4);
        float fMax = Math.max(i3, i4) / Math.min(i3, i4);
        CtaLayoutUtils.LayoutType layoutType2 = CtaLayoutUtils.LayoutType.j;
        if (iMin >= 720 && fMax < 1.2f) {
            layoutType = context.getResources().getConfiguration().orientation == 2 ? CtaLayoutUtils.LayoutType.i : CtaLayoutUtils.LayoutType.h;
        } else if (iMin < 600 || fMax < 1.2f || fMax > 1.6f) {
            layoutType = i4 < 600 ? layoutType2 : CtaLayoutUtils.LayoutType.k;
        } else {
            layoutType = context.getResources().getConfiguration().orientation == 2 ? CtaLayoutUtils.LayoutType.g : CtaLayoutUtils.LayoutType.f;
        }
        final int i5 = 1;
        if (layoutType == layoutType2) {
            setContentView(R.layout.cta_dialog_small);
        } else {
            setContentView(R.layout.cta_dialog_normal);
            Space space = (Space) findViewById(R.id.space_content_start);
            Space space2 = (Space) findViewById(R.id.space_content_end);
            Space space3 = (Space) findViewById(R.id.space_button_start);
            Space space4 = (Space) findViewById(R.id.space_button_end);
            if (space3 != null && space4 != null && space != null && space2 != null) {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                int iOrdinal = layoutType.ordinal();
                if (iOrdinal == 0) {
                    f = displayMetrics.widthPixels;
                    f2 = 0.09756f;
                } else if (iOrdinal == 1) {
                    f = displayMetrics.widthPixels;
                    f2 = 0.07111f;
                } else if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        dimensionPixelSize = 0;
                    } else {
                        f = displayMetrics.widthPixels;
                        f2 = 0.06772f;
                    }
                    if (dimensionPixelSize == 0) {
                        dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cta_dialog_content_margin_horizon);
                    }
                    ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
                    layoutParams.width = dimensionPixelSize;
                    space.setLayoutParams(layoutParams);
                    ViewGroup.LayoutParams layoutParams2 = space2.getLayoutParams();
                    layoutParams2.width = dimensionPixelSize;
                    space2.setLayoutParams(layoutParams2);
                    ViewGroup.LayoutParams layoutParams3 = space3.getLayoutParams();
                    layoutParams3.width = dimensionPixelSize;
                    space3.setLayoutParams(layoutParams3);
                    ViewGroup.LayoutParams layoutParams4 = space4.getLayoutParams();
                    layoutParams4.width = dimensionPixelSize;
                    space4.setLayoutParams(layoutParams4);
                    nestedScrollView = (NestedScrollView) findViewById(R.id.message_scroller);
                    if (nestedScrollView != null) {
                        nestedScrollView.setClipToPadding(false);
                        nestedScrollView.setPadding(dimensionPixelSize, nestedScrollView.getPaddingTop(), dimensionPixelSize, nestedScrollView.getPaddingBottom());
                    }
                } else {
                    f = displayMetrics.widthPixels;
                    f2 = 0.07529f;
                }
                dimensionPixelSize = (int) (f * f2);
                if (dimensionPixelSize == 0) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cta_dialog_content_margin_horizon);
                }
                ViewGroup.LayoutParams layoutParams5 = space.getLayoutParams();
                layoutParams5.width = dimensionPixelSize;
                space.setLayoutParams(layoutParams5);
                ViewGroup.LayoutParams layoutParams6 = space2.getLayoutParams();
                layoutParams6.width = dimensionPixelSize;
                space2.setLayoutParams(layoutParams6);
                ViewGroup.LayoutParams layoutParams7 = space3.getLayoutParams();
                layoutParams7.width = dimensionPixelSize;
                space3.setLayoutParams(layoutParams7);
                ViewGroup.LayoutParams layoutParams8 = space4.getLayoutParams();
                layoutParams8.width = dimensionPixelSize;
                space4.setLayoutParams(layoutParams8);
                nestedScrollView = (NestedScrollView) findViewById(R.id.message_scroller);
                if (nestedScrollView != null) {
                    nestedScrollView.setClipToPadding(false);
                    nestedScrollView.setPadding(dimensionPixelSize, nestedScrollView.getPaddingTop(), dimensionPixelSize, nestedScrollView.getPaddingBottom());
                }
            }
        }
        Window window = getWindow();
        if (CommonUtils.a(getContext()) && window != null) {
            View decorView = window.getDecorView();
            final int paddingLeft = decorView.getPaddingLeft();
            final int paddingTop = decorView.getPaddingTop();
            final int paddingRight = decorView.getPaddingRight();
            final int paddingBottom = decorView.getPaddingBottom();
            ViewCompat.E(decorView, new OnApplyWindowInsetsListener() { // from class: ea
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat) {
                    int i6 = MotoCtaDialog.z;
                    Insets insetsE = windowInsetsCompat.e(7);
                    Insets insetsE2 = windowInsetsCompat.e(128);
                    int iMax = Math.max(insetsE.b, insetsE2.b);
                    int iMax2 = Math.max(insetsE.d, insetsE2.d);
                    view.setPadding(paddingLeft + Math.max(insetsE.a, insetsE2.a), paddingTop + iMax, paddingRight + Math.max(insetsE.c, insetsE2.c), paddingBottom + iMax2);
                    return windowInsetsCompat;
                }
            });
            ViewCompat.v(decorView);
        }
        LinkedHashMap linkedHashMap = this.r;
        boolean zIsEmpty = linkedHashMap.isEmpty();
        LinkedHashMap linkedHashMap2 = this.s;
        if (zIsEmpty && linkedHashMap2.isEmpty()) {
            j.x("Must set basic permission description map or advance permission description map");
            return;
        }
        ImageView imageView = (ImageView) findViewById(R.id.app_icon);
        TextView textView = (TextView) findViewById(android.R.id.title);
        Button button = (Button) findViewById(android.R.id.button1);
        Button button2 = (Button) findViewById(android.R.id.button2);
        this.k = (LinearLayout) findViewById(R.id.contentParent);
        this.l = (TextView) findViewById(R.id.button_message);
        Context context2 = getContext();
        if (imageView != null && (i = this.m) != 0) {
            imageView.setImageDrawable(AppCompatResources.a(context2, i));
        }
        if (textView != null) {
            if (TextUtils.isEmpty(null)) {
                textView.setText(getContext().getString(R.string.use_full_title, TextUtils.isEmpty(this.n) ? "" : this.n));
            } else {
                textView.setText((CharSequence) null);
            }
        }
        if (button != null) {
            if (TextUtils.isEmpty(null)) {
                button.setText(R.string.agree);
            } else {
                button.setText((CharSequence) null);
            }
            button.setOnClickListener(new View.OnClickListener(this) { // from class: fa
                public final /* synthetic */ MotoCtaDialog g;

                {
                    this.g = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i2;
                    MotoCtaDialog motoCtaDialog = this.g;
                    switch (i6) {
                        case 0:
                            o8 o8Var = motoCtaDialog.u;
                            if (o8Var != null) {
                                o8Var.onClick(motoCtaDialog, -102);
                            }
                            motoCtaDialog.dismiss();
                            break;
                        default:
                            LinkedHashMap linkedHashMap3 = motoCtaDialog.r;
                            if (linkedHashMap3.isEmpty() || motoCtaDialog.s.isEmpty()) {
                                o8 o8Var2 = motoCtaDialog.w;
                                if (o8Var2 != null) {
                                    o8Var2.onClick(motoCtaDialog, -100);
                                }
                                motoCtaDialog.dismiss();
                            } else {
                                MotoCtaAdvanceDialog motoCtaAdvanceDialog = new MotoCtaAdvanceDialog(motoCtaDialog.x);
                                motoCtaAdvanceDialog.l = true;
                                motoCtaAdvanceDialog.m = true;
                                linkedHashMap3.entrySet().stream().sorted(Comparator.comparingInt(new da())).forEach(new b9(1, motoCtaAdvanceDialog));
                                motoCtaAdvanceDialog.p = motoCtaDialog.t;
                                int i7 = 0;
                                motoCtaAdvanceDialog.r = new ha(motoCtaDialog, i7);
                                motoCtaAdvanceDialog.s = new ha(motoCtaDialog, 1);
                                motoCtaAdvanceDialog.setOnDismissListener(new ia(i7, motoCtaDialog));
                                if (TextUtils.isEmpty(null)) {
                                    motoCtaAdvanceDialog.q = motoCtaAdvanceDialog.getContext().getString(R.string.button_message_for_only_basic);
                                } else {
                                    motoCtaAdvanceDialog.q = null;
                                }
                                if (!TextUtils.isEmpty(motoCtaDialog.q) && linkedHashMap3.containsKey(1001)) {
                                    motoCtaAdvanceDialog.n = motoCtaDialog.q;
                                }
                                motoCtaAdvanceDialog.show();
                            }
                            break;
                    }
                }
            });
        }
        if (button2 != null) {
            if (TextUtils.isEmpty(this.v)) {
                button2.setText(linkedHashMap2.isEmpty() ? R.string.exit_app : R.string.disagree);
            } else {
                button2.setText(this.v);
            }
            button2.setOnClickListener(new View.OnClickListener(this) { // from class: fa
                public final /* synthetic */ MotoCtaDialog g;

                {
                    this.g = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i5;
                    MotoCtaDialog motoCtaDialog = this.g;
                    switch (i6) {
                        case 0:
                            o8 o8Var = motoCtaDialog.u;
                            if (o8Var != null) {
                                o8Var.onClick(motoCtaDialog, -102);
                            }
                            motoCtaDialog.dismiss();
                            break;
                        default:
                            LinkedHashMap linkedHashMap3 = motoCtaDialog.r;
                            if (linkedHashMap3.isEmpty() || motoCtaDialog.s.isEmpty()) {
                                o8 o8Var2 = motoCtaDialog.w;
                                if (o8Var2 != null) {
                                    o8Var2.onClick(motoCtaDialog, -100);
                                }
                                motoCtaDialog.dismiss();
                            } else {
                                MotoCtaAdvanceDialog motoCtaAdvanceDialog = new MotoCtaAdvanceDialog(motoCtaDialog.x);
                                motoCtaAdvanceDialog.l = true;
                                motoCtaAdvanceDialog.m = true;
                                linkedHashMap3.entrySet().stream().sorted(Comparator.comparingInt(new da())).forEach(new b9(1, motoCtaAdvanceDialog));
                                motoCtaAdvanceDialog.p = motoCtaDialog.t;
                                int i7 = 0;
                                motoCtaAdvanceDialog.r = new ha(motoCtaDialog, i7);
                                motoCtaAdvanceDialog.s = new ha(motoCtaDialog, 1);
                                motoCtaAdvanceDialog.setOnDismissListener(new ia(i7, motoCtaDialog));
                                if (TextUtils.isEmpty(null)) {
                                    motoCtaAdvanceDialog.q = motoCtaAdvanceDialog.getContext().getString(R.string.button_message_for_only_basic);
                                } else {
                                    motoCtaAdvanceDialog.q = null;
                                }
                                if (!TextUtils.isEmpty(motoCtaDialog.q) && linkedHashMap3.containsKey(1001)) {
                                    motoCtaAdvanceDialog.n = motoCtaDialog.q;
                                }
                                motoCtaAdvanceDialog.show();
                            }
                            break;
                    }
                }
            });
        }
        if (this.l != null) {
            if (!TextUtils.isEmpty(null)) {
                this.l.setText((CharSequence) null);
            } else if (!linkedHashMap.isEmpty() && !linkedHashMap2.isEmpty()) {
                this.l.setText(R.string.button_message_for_complete_with_privacy);
            } else if (!linkedHashMap.isEmpty()) {
                this.l.setText(R.string.button_message_for_only_basic_with_privacy);
            } else if (!linkedHashMap2.isEmpty()) {
                this.l.setText(R.string.button_message_for_only_full_with_privacy);
            }
        }
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        if (this.k != null && (!linkedHashMap.isEmpty() || !linkedHashMap2.isEmpty())) {
            TextView textView2 = (TextView) LayoutInflater.from(context2).inflate(R.layout.permission_summary_text_view, (ViewGroup) this.k, false);
            if (TextUtils.isEmpty(this.q)) {
                textView2.setText(R.string.permission_summary);
            } else {
                textView2.setText(this.q);
            }
            this.k.addView(textView2);
            if (!linkedHashMap.isEmpty()) {
                linkedHashMap.forEach(new ca(this, context2, 1));
            }
            if (!linkedHashMap2.isEmpty()) {
                linkedHashMap2.forEach(new ca(this, context2, 1));
            }
        }
        if (this.k != null && !TextUtils.isEmpty(this.t)) {
            TextView textView3 = (TextView) LayoutInflater.from(context2).inflate(R.layout.permission_supplement_text_view, (ViewGroup) this.k, false);
            textView3.setText(this.t);
            this.k.addView(textView3);
        }
        if (this.k == null) {
            return;
        }
        TextView textView4 = (TextView) LayoutInflater.from(context2).inflate(R.layout.privacy_agreement_text_view, (ViewGroup) this.k, false);
        if (TextUtils.isEmpty(null)) {
            String string = TextUtils.isEmpty(this.o) ? context2.getString(R.string.privacy_file_link_title) : this.o.toString();
            String string2 = context2.getString(R.string.privacy_agreement, string);
            SpannableString spannableString = new SpannableString(string2);
            int iIndexOf = string2.indexOf(string);
            if (iIndexOf >= 0) {
                spannableString.setSpan(new ClickableSpan() { // from class: com.motorola.cn.cta.ctadialog.MotoCtaDialog.1
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View view) {
                        m8 m8Var = MotoCtaDialog.this.p;
                        if (m8Var != null) {
                            m8Var.onClick(view);
                        }
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        textPaint.setColor(MotoCtaDialog.this.y);
                        textPaint.setUnderlineText(true);
                    }
                }, iIndexOf, string.length() + iIndexOf, 17);
            }
            textView4.setText(spannableString);
            textView4.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            textView4.setText((CharSequence) null);
        }
        this.k.addView(textView4);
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
