package com.motorola.motobuds.databinding;

import android.view.View;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentOpenSourceBinding extends ViewDataBinding {
    public final WebView A;
    public final RelativeLayout z;

    public FragmentOpenSourceBinding(DataBindingComponent dataBindingComponent, View view, RelativeLayout relativeLayout, WebView webView) {
        super(dataBindingComponent, view, 0);
        this.z = relativeLayout;
        this.A = webView;
    }
}
