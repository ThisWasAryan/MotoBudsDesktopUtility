package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import defpackage.j;
import defpackage.y5;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ListFragment extends Fragment {
    public final Handler h0 = new Handler();
    public final Runnable i0 = new Runnable() { // from class: androidx.fragment.app.ListFragment.1
        @Override // java.lang.Runnable
        public final void run() {
            ListView listView = ListFragment.this.k0;
            listView.focusableViewAvailable(listView);
        }
    };
    public final AdapterView.OnItemClickListener j0 = new AnonymousClass2();
    public ListView k0;
    public View l0;
    public View m0;
    public View n0;
    public boolean o0;

    /* JADX INFO: renamed from: androidx.fragment.app.ListFragment$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 implements AdapterView.OnItemClickListener {
        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextD0 = d0();
        FrameLayout frameLayout = new FrameLayout(contextD0);
        LinearLayout linearLayout = new LinearLayout(contextD0);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextD0, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextD0);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(contextD0);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextD0);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.h0.removeCallbacks(this.i0);
        this.k0 = null;
        this.o0 = false;
        this.n0 = null;
        this.m0 = null;
        this.l0 = null;
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        m0();
    }

    public final void m0() {
        if (this.k0 != null) {
            return;
        }
        View view = this.O;
        if (view == null) {
            j.m("Content view not yet created");
            return;
        }
        if (view instanceof ListView) {
            this.k0 = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            if (textView == null) {
                this.l0 = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.m0 = view.findViewById(16711682);
            this.n0 = view.findViewById(16711683);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById == null) {
                    y5.u("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                    return;
                } else {
                    y5.u("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                    return;
                }
            }
            ListView listView = (ListView) viewFindViewById;
            this.k0 = listView;
            View view2 = this.l0;
            if (view2 != null) {
                listView.setEmptyView(view2);
            }
        }
        this.o0 = true;
        this.k0.setOnItemClickListener(this.j0);
        if (this.m0 != null) {
            m0();
            View view3 = this.m0;
            if (view3 == null) {
                j.m("Can't be used with a custom content view");
            } else if (this.o0) {
                this.o0 = false;
                view3.clearAnimation();
                this.n0.clearAnimation();
                this.m0.setVisibility(0);
                this.n0.setVisibility(8);
            }
        }
        this.h0.post(this.i0);
    }
}
