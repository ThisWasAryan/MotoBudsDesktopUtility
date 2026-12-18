package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class PagerAdapter {
    public final DataSetObservable a = new DataSetObservable();
    public DataSetObserver b;

    public void a(ViewPager viewPager, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public abstract int c();

    public int d(Object obj) {
        return -1;
    }

    public Object e(ViewPager viewPager, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    public abstract boolean f(View view, Object obj);

    public Parcelable h() {
        return null;
    }

    public void b() {
    }

    public void i(Object obj) {
    }

    public void j(ViewPager viewPager) {
    }

    public void g(Parcelable parcelable, ClassLoader classLoader) {
    }
}
