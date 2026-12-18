package androidx.navigation.fragment;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import defpackage.e3;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"navigation-fragment_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class FragmentKt {
    public static final NavController a(Fragment fragment) {
        Dialog dialog;
        Window window;
        fragment.getClass();
        for (Fragment fragment2 = fragment; fragment2 != null; fragment2 = fragment2.C) {
            if (fragment2 instanceof NavHostFragment) {
                return ((NavHostFragment) fragment2).m0();
            }
            Fragment fragment3 = fragment2.v().z;
            if (fragment3 instanceof NavHostFragment) {
                return ((NavHostFragment) fragment3).m0();
            }
        }
        View view = fragment.O;
        if (view != null) {
            return Navigation.a(view);
        }
        DialogFragment dialogFragment = fragment instanceof DialogFragment ? (DialogFragment) fragment : null;
        View decorView = (dialogFragment == null || (dialog = dialogFragment.s0) == null || (window = dialog.getWindow()) == null) ? null : window.getDecorView();
        if (decorView != null) {
            return Navigation.a(decorView);
        }
        j.m(e3.k("Fragment ", fragment, " does not have a NavController set"));
        return null;
    }
}
