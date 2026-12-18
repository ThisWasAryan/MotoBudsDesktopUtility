package com.motorola.motobuds.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.FragmentOpenSourceBinding;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/OpenSourceFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentOpenSourceBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class OpenSourceFragment extends BaseFragment<FragmentOpenSourceBinding> {
    public WebView m0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/OpenSourceFragment$Companion;", "", "", "ARG_URL", "Ljava/lang/String;", "ARG_TITLE", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        WebSettings settings;
        WebSettings settings2;
        layoutInflater.getClass();
        this.l0 = DataBindingUtil.b(layoutInflater, R.layout.fragment_open_source, viewGroup, false, null);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(c0().getInt("title"));
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        WebView webView = ((FragmentOpenSourceBinding) viewDataBinding).A;
        this.m0 = webView;
        if (webView != null && (settings2 = webView.getSettings()) != null) {
            settings2.setJavaScriptEnabled(true);
        }
        WebView webView2 = this.m0;
        if (webView2 != null && (settings = webView2.getSettings()) != null) {
            settings.setCacheMode(1);
        }
        WebView webView3 = this.m0;
        if (webView3 != null) {
            String string = c0().getString("url");
            if (string == null) {
                j.x("Argument url required");
                return null;
            }
            webView3.loadUrl(string);
        }
        WebView webView4 = this.m0;
        if (webView4 != null) {
            webView4.setWebViewClient(new OpenSourceFragment$onCreateView$1());
        }
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentOpenSourceBinding) viewDataBinding2).w(A());
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        return ((FragmentOpenSourceBinding) viewDataBinding3).j;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        o0().j.i("");
        WebView webView = this.m0;
        if (webView != null) {
            webView.destroy();
        }
        this.m0 = null;
        super.N();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        o0().r(false);
    }
}
