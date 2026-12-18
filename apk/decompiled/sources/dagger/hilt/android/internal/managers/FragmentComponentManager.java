package dagger.hilt.android.internal.managers;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentHostCallback;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.Preconditions;
import defpackage.h9;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentComponentManager implements GeneratedComponentManager<Object> {
    public volatile FragmentComponent f;
    public final Object g = new Object();
    public final Fragment h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @EntryPoint
    @InstallIn
    public interface FragmentComponentBuilderEntryPoint {
        FragmentComponentBuilder l();
    }

    public FragmentComponentManager(Fragment fragment) {
        this.h = fragment;
    }

    public static final Context b(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    public final FragmentComponent a() {
        Fragment fragment = this.h;
        FragmentHostCallback fragmentHostCallback = fragment.A;
        if ((fragmentHostCallback == null ? null : fragmentHostCallback.u()) == null) {
            h9.l("Hilt Fragments must be attached before creating the component.");
            return null;
        }
        FragmentHostCallback fragmentHostCallback2 = fragment.A;
        boolean z = (fragmentHostCallback2 == null ? null : fragmentHostCallback2.u()) instanceof GeneratedComponentManager;
        FragmentHostCallback fragmentHostCallback3 = fragment.A;
        Preconditions.a(z, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", (fragmentHostCallback3 == null ? null : fragmentHostCallback3.u()).getClass());
        FragmentHostCallback fragmentHostCallback4 = fragment.A;
        FragmentComponentBuilder fragmentComponentBuilderL = ((FragmentComponentBuilderEntryPoint) EntryPoints.a(fragmentHostCallback4 != null ? fragmentHostCallback4.u() : null, FragmentComponentBuilderEntryPoint.class)).l();
        fragmentComponentBuilderL.a(fragment);
        return fragmentComponentBuilderL.build();
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object d() {
        if (this.f == null) {
            synchronized (this.g) {
                try {
                    if (this.f == null) {
                        this.f = a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f;
    }
}
