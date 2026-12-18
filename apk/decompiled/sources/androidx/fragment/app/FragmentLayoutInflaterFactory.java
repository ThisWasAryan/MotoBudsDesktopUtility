package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import defpackage.j;
import defpackage.l;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {
    public final FragmentManager f;

    public FragmentLayoutInflaterFactory(FragmentManager fragmentManager) {
        this.f = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        final FragmentStateManager fragmentStateManagerH;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        FragmentManager fragmentManager = this.f;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, fragmentManager);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(FragmentFactory.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentG = resourceId != -1 ? fragmentManager.G(resourceId) : null;
                    if (fragmentG == null && string != null) {
                        fragmentG = fragmentManager.H(string);
                    }
                    if (fragmentG == null && id != -1) {
                        fragmentG = fragmentManager.G(id);
                    }
                    if (fragmentG == null) {
                        fragmentG = fragmentManager.M().a(context.getClassLoader(), attributeValue);
                        fragmentG.u = true;
                        fragmentG.D = resourceId != 0 ? resourceId : id;
                        fragmentG.E = id;
                        fragmentG.F = string;
                        fragmentG.v = true;
                        fragmentG.z = fragmentManager;
                        FragmentHostCallback fragmentHostCallback = fragmentManager.w;
                        fragmentG.A = fragmentHostCallback;
                        fragmentG.Q(fragmentHostCallback.g, attributeSet, fragmentG.g);
                        fragmentStateManagerH = fragmentManager.a(fragmentG);
                        if (FragmentManager.P(2)) {
                            Log.v("FragmentManager", "Fragment " + fragmentG + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (fragmentG.v) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        fragmentG.v = true;
                        fragmentG.z = fragmentManager;
                        FragmentHostCallback fragmentHostCallback2 = fragmentManager.w;
                        fragmentG.A = fragmentHostCallback2;
                        fragmentG.Q(fragmentHostCallback2.g, attributeSet, fragmentG.g);
                        fragmentStateManagerH = fragmentManager.h(fragmentG);
                        if (FragmentManager.P(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + fragmentG + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    FragmentStrictMode.Policy policy = FragmentStrictMode.a;
                    FragmentStrictMode.b(new FragmentTagUsageViolation(fragmentG, "Attempting to use <fragment> tag to add fragment " + fragmentG + " to container " + viewGroup));
                    FragmentStrictMode.a(fragmentG).getClass();
                    fragmentG.N = viewGroup;
                    fragmentStateManagerH.k();
                    fragmentStateManagerH.j();
                    View view2 = fragmentG.O;
                    if (view2 == null) {
                        j.m(l.k("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragmentG.O.getTag() == null) {
                        fragmentG.O.setTag(string);
                    }
                    fragmentG.O.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.fragment.app.FragmentLayoutInflaterFactory.1
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view3) {
                            FragmentStateManager fragmentStateManager = fragmentStateManagerH;
                            Fragment fragment = fragmentStateManager.c;
                            fragmentStateManager.k();
                            SpecialEffectsController.i((ViewGroup) fragment.O.getParent(), FragmentLayoutInflaterFactory.this.f).h();
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view3) {
                        }
                    });
                    return fragmentG.O;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
