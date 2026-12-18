package androidx.fragment.app;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.PrintWriter;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/fragment/app/FragmentHostCallback;", "H", "Landroidx/fragment/app/FragmentContainer;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class FragmentHostCallback<H> extends FragmentContainer {
    public final AppCompatActivity f;
    public final AppCompatActivity g;
    public final Handler h;
    public final FragmentManager i;

    public FragmentHostCallback(AppCompatActivity appCompatActivity) {
        Handler handler = new Handler();
        this.f = appCompatActivity;
        this.g = appCompatActivity;
        this.h = handler;
        this.i = new FragmentManagerImpl();
    }

    @Override // androidx.fragment.app.FragmentContainer
    public View e(int i) {
        return null;
    }

    @Override // androidx.fragment.app.FragmentContainer
    public boolean i() {
        return true;
    }

    public abstract FragmentActivity u();

    public LayoutInflater v() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.g);
        layoutInflaterFrom.getClass();
        return layoutInflaterFrom;
    }

    public void w() {
    }

    public void j(PrintWriter printWriter, String[] strArr) {
    }
}
