package androidx.core.view;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.Insets;
import defpackage.j;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Field;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class WindowInsetsCompat {
    public static final WindowInsetsCompat b = Impl30.l;
    public final Impl a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @SuppressLint({"SoonBlockedPrivateApi"})
    public static class Api21ReflectionHolder {
        public static final Field a;
        public static final Field b;
        public static final Field c;
        public static final boolean d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                c = declaredField3;
                declaredField3.setAccessible(true);
                d = true;
            } catch (ReflectiveOperationException e) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class BuilderImpl20 extends BuilderImpl {
        public WindowInsets b;

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        public void d(@NonNull Insets insets) {
            WindowInsets windowInsets = this.b;
            if (windowInsets != null) {
                this.b = windowInsets.replaceSystemWindowInsets(insets.a, insets.b, insets.c, insets.d);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Impl20 extends Impl {
        public final WindowInsets c;
        public Insets[] d;
        public Insets e;
        public WindowInsetsCompat f;
        public Insets g;

        public Impl20(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat);
            this.e = null;
            this.c = windowInsets;
        }

        @NonNull
        @SuppressLint({"WrongConstant"})
        private Insets s(int i, boolean z) {
            Insets insetsA = Insets.e;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    Insets insetsT = t(i2, z);
                    insetsA = Insets.a(Math.max(insetsA.a, insetsT.a), Math.max(insetsA.b, insetsT.b), Math.max(insetsA.c, insetsT.c), Math.max(insetsA.d, insetsT.d));
                }
            }
            return insetsA;
        }

        private Insets u() {
            WindowInsetsCompat windowInsetsCompat = this.f;
            return windowInsetsCompat != null ? windowInsetsCompat.a.i() : Insets.e;
        }

        @Nullable
        private Insets v(@NonNull View view) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public void d(@NonNull View view) {
            Insets insetsV = v(view);
            if (insetsV == null) {
                insetsV = Insets.e;
            }
            x(insetsV);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.g, ((Impl20) obj).g);
            }
            return false;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public Insets f(int i) {
            return s(i, false);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public Insets g(int i) {
            return s(i, true);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public final Insets k() {
            if (this.e == null) {
                WindowInsets windowInsets = this.c;
                this.e = Insets.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            }
            return this.e;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public WindowInsetsCompat m(int i, int i2, int i3, int i4) {
            Builder builder = new Builder(WindowInsetsCompat.r(this.c, null));
            builder.b(WindowInsetsCompat.m(k(), i, i2, i3, i4));
            Insets insetsM = WindowInsetsCompat.m(i(), i, i2, i3, i4);
            BuilderImpl30 builderImpl30 = builder.a;
            builderImpl30.g(insetsM);
            return builderImpl30.f();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public boolean o() {
            return this.c.isRound();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @SuppressLint({"WrongConstant"})
        public boolean p(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0 && !w(i2)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public void q(Insets[] insetsArr) {
            this.d = insetsArr;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public void r(@Nullable WindowInsetsCompat windowInsetsCompat) {
            this.f = windowInsetsCompat;
        }

        @NonNull
        public Insets t(int i, boolean z) {
            Insets insetsI;
            int i2;
            if (i == 1) {
                return z ? Insets.a(0, Math.max(u().b, k().b), 0, 0) : Insets.a(0, k().b, 0, 0);
            }
            if (i == 2) {
                if (z) {
                    Insets insetsU = u();
                    Insets insetsI2 = i();
                    return Insets.a(Math.max(insetsU.a, insetsI2.a), 0, Math.max(insetsU.c, insetsI2.c), Math.max(insetsU.d, insetsI2.d));
                }
                Insets insetsK = k();
                WindowInsetsCompat windowInsetsCompat = this.f;
                insetsI = windowInsetsCompat != null ? windowInsetsCompat.a.i() : null;
                int iMin = insetsK.d;
                if (insetsI != null) {
                    iMin = Math.min(iMin, insetsI.d);
                }
                return Insets.a(insetsK.a, 0, insetsK.c, iMin);
            }
            Insets insets = Insets.e;
            if (i == 8) {
                Insets[] insetsArr = this.d;
                insetsI = insetsArr != null ? insetsArr[3] : null;
                if (insetsI != null) {
                    return insetsI;
                }
                Insets insetsK2 = k();
                Insets insetsU2 = u();
                int i3 = insetsK2.d;
                if (i3 > insetsU2.d) {
                    return Insets.a(0, 0, 0, i3);
                }
                Insets insets2 = this.g;
                if (insets2 != null && !insets2.equals(insets) && (i2 = this.g.d) > insetsU2.d) {
                    return Insets.a(0, 0, 0, i2);
                }
            } else {
                if (i == 16) {
                    return j();
                }
                if (i == 32) {
                    return h();
                }
                if (i == 64) {
                    return l();
                }
                if (i == 128) {
                    WindowInsetsCompat windowInsetsCompat2 = this.f;
                    DisplayCutoutCompat displayCutoutCompatE = windowInsetsCompat2 != null ? windowInsetsCompat2.a.e() : e();
                    if (displayCutoutCompatE != null) {
                        DisplayCutout displayCutout = displayCutoutCompatE.a;
                        return Insets.a(DisplayCutoutCompat.Api28Impl.d(displayCutout), DisplayCutoutCompat.Api28Impl.f(displayCutout), DisplayCutoutCompat.Api28Impl.e(displayCutout), DisplayCutoutCompat.Api28Impl.c(displayCutout));
                    }
                }
            }
            return insets;
        }

        public boolean w(int i) {
            if (i != 1 && i != 2) {
                if (i == 4) {
                    return false;
                }
                if (i != 8 && i != 128) {
                    return true;
                }
            }
            return !t(i, false).equals(Insets.e);
        }

        public void x(@NonNull Insets insets) {
            this.g = insets;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Impl21 extends Impl20 {
        public Insets h;

        public Impl21(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.h = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public WindowInsetsCompat b() {
            return WindowInsetsCompat.r(this.c.consumeStableInsets(), null);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public WindowInsetsCompat c() {
            return WindowInsetsCompat.r(this.c.consumeSystemWindowInsets(), null);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public final Insets i() {
            if (this.h == null) {
                WindowInsets windowInsets = this.c;
                this.h = Insets.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            }
            return this.h;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public boolean n() {
            return this.c.isConsumed();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Impl28 extends Impl21 {
        public Impl28(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public WindowInsetsCompat a() {
            return WindowInsetsCompat.r(this.c.consumeDisplayCutout(), null);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @Nullable
        public DisplayCutoutCompat e() {
            DisplayCutout displayCutout = this.c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new DisplayCutoutCompat(displayCutout);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impl28)) {
                return false;
            }
            Impl28 impl28 = (Impl28) obj;
            return Objects.equals(this.c, impl28.c) && Objects.equals(this.g, impl28.g);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public int hashCode() {
            return this.c.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Impl29 extends Impl28 {
        public Insets i;
        public Insets j;
        public Insets k;

        public Impl29(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.i = null;
            this.j = null;
            this.k = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public Insets h() {
            if (this.j == null) {
                this.j = Insets.b(this.c.getMandatorySystemGestureInsets());
            }
            return this.j;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public Insets j() {
            if (this.i == null) {
                this.i = Insets.b(this.c.getSystemGestureInsets());
            }
            return this.i;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public Insets l() {
            if (this.k == null) {
                this.k = Insets.b(this.c.getTappableElementInsets());
            }
            return this.k;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public WindowInsetsCompat m(int i, int i2, int i3, int i4) {
            return WindowInsetsCompat.r(this.c.inset(i, i2, i3, i4), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Type {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface InsetsType {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static final class TypeImpl30 {
        public static int a(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    public WindowInsetsCompat(WindowInsets windowInsets) {
        this.a = new Impl30(this, windowInsets);
    }

    public static Insets m(Insets insets, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, insets.a - i);
        int iMax2 = Math.max(0, insets.b - i2);
        int iMax3 = Math.max(0, insets.c - i3);
        int iMax4 = Math.max(0, insets.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? insets : Insets.a(iMax, iMax2, iMax3, iMax4);
    }

    public static WindowInsetsCompat r(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = ViewCompat.a;
            WindowInsetsCompat windowInsetsCompatA = ViewCompat.Api23Impl.a(view);
            Impl impl = windowInsetsCompat.a;
            impl.r(windowInsetsCompatA);
            impl.d(view.getRootView());
        }
        return windowInsetsCompat;
    }

    public final WindowInsetsCompat a() {
        return this.a.a();
    }

    public final WindowInsetsCompat b() {
        return this.a.b();
    }

    public final WindowInsetsCompat c() {
        return this.a.c();
    }

    public final DisplayCutoutCompat d() {
        return this.a.e();
    }

    public final Insets e(int i) {
        return this.a.f(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WindowInsetsCompat) {
            return Objects.equals(this.a, ((WindowInsetsCompat) obj).a);
        }
        return false;
    }

    public final Insets f(int i) {
        return this.a.g(i);
    }

    public final Insets g() {
        return this.a.j();
    }

    public final int h() {
        return this.a.k().d;
    }

    public final int hashCode() {
        Impl impl = this.a;
        if (impl == null) {
            return 0;
        }
        return impl.hashCode();
    }

    public final int i() {
        return this.a.k().a;
    }

    public final int j() {
        return this.a.k().c;
    }

    public final int k() {
        return this.a.k().b;
    }

    public final WindowInsetsCompat l(int i, int i2, int i3, int i4) {
        return this.a.m(i, i2, i3, i4);
    }

    public final boolean n() {
        return this.a.n();
    }

    public final boolean o(int i) {
        return this.a.p(i);
    }

    public final WindowInsetsCompat p(int i, int i2, int i3, int i4) {
        Builder builder = new Builder(this);
        Insets insetsA = Insets.a(i, i2, i3, i4);
        BuilderImpl30 builderImpl30 = builder.a;
        builderImpl30.d(insetsA);
        return builderImpl30.f();
    }

    public final WindowInsets q() {
        Impl impl = this.a;
        if (impl instanceof Impl20) {
            return ((Impl20) impl).c;
        }
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class BuilderImpl30 extends BuilderImpl29 {
        public BuilderImpl30() {
        }

        public void h(int i, @NonNull Insets insets) {
            this.b.setInsets(TypeImpl30.a(i), insets.c());
        }

        public BuilderImpl30(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class BuilderImpl {
        public final WindowInsetsCompat a;

        public BuilderImpl() {
            this(new WindowInsetsCompat());
        }

        public BuilderImpl(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.a = windowInsetsCompat;
        }

        public final void a() {
        }

        public void b(@NonNull Insets insets) {
        }

        public void c(@NonNull Insets insets) {
        }

        public void d(@NonNull Insets insets) {
        }

        public void e(@NonNull Insets insets) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public final BuilderImpl30 a;

        public Builder() {
            this.a = new BuilderImpl30();
        }

        public final WindowInsetsCompat a() {
            return this.a.f();
        }

        public final void b(Insets insets) {
            this.a.d(insets);
        }

        public Builder(WindowInsetsCompat windowInsetsCompat) {
            this.a = new BuilderImpl30(windowInsetsCompat);
        }
    }

    public WindowInsetsCompat() {
        this.a = new Impl(this);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Impl {
        public static final WindowInsetsCompat b = new Builder().a.f().a.a().a.b().a.c();
        public final WindowInsetsCompat a;

        public Impl(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.a = windowInsetsCompat;
        }

        @NonNull
        public WindowInsetsCompat a() {
            return this.a;
        }

        @NonNull
        public WindowInsetsCompat b() {
            return this.a;
        }

        @NonNull
        public WindowInsetsCompat c() {
            return this.a;
        }

        @Nullable
        public DisplayCutoutCompat e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impl)) {
                return false;
            }
            Impl impl = (Impl) obj;
            return o() == impl.o() && n() == impl.n() && Objects.equals(k(), impl.k()) && Objects.equals(i(), impl.i()) && Objects.equals(e(), impl.e());
        }

        @NonNull
        public Insets f(int i) {
            return Insets.e;
        }

        @NonNull
        public Insets g(int i) {
            if ((i & 8) == 0) {
                return Insets.e;
            }
            j.x("Unable to query the maximum insets for IME");
            return null;
        }

        @NonNull
        public Insets h() {
            return k();
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
        }

        @NonNull
        public Insets i() {
            return Insets.e;
        }

        @NonNull
        public Insets j() {
            return k();
        }

        @NonNull
        public Insets k() {
            return Insets.e;
        }

        @NonNull
        public Insets l() {
            return k();
        }

        @NonNull
        public WindowInsetsCompat m(int i, int i2, int i3, int i4) {
            return b;
        }

        public boolean n() {
            return false;
        }

        public boolean o() {
            return false;
        }

        public boolean p(int i) {
            return true;
        }

        public void d(@NonNull View view) {
        }

        public void q(Insets[] insetsArr) {
        }

        public void r(@Nullable WindowInsetsCompat windowInsetsCompat) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Impl30 extends Impl29 {
        public static final WindowInsetsCompat l = WindowInsetsCompat.r(WindowInsets.CONSUMED, null);

        public Impl30(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public Insets f(int i) {
            return Insets.b(this.c.getInsets(TypeImpl30.a(i)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        public Insets g(int i) {
            return Insets.b(this.c.getInsetsIgnoringVisibility(TypeImpl30.a(i)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        public boolean p(int i) {
            return this.c.isVisible(TypeImpl30.a(i));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        public final void d(@NonNull View view) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class BuilderImpl29 extends BuilderImpl {
        public final WindowInsets.Builder b;

        public BuilderImpl29(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            WindowInsets windowInsetsQ = windowInsetsCompat.q();
            this.b = windowInsetsQ != null ? new WindowInsets.Builder(windowInsetsQ) : new WindowInsets.Builder();
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        public void b(@NonNull Insets insets) {
            this.b.setMandatorySystemGestureInsets(insets.c());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        public void c(@NonNull Insets insets) {
            this.b.setSystemGestureInsets(insets.c());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        public void d(@NonNull Insets insets) {
            this.b.setSystemWindowInsets(insets.c());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        public void e(@NonNull Insets insets) {
            this.b.setTappableElementInsets(insets.c());
        }

        @NonNull
        public WindowInsetsCompat f() {
            a();
            WindowInsetsCompat windowInsetsCompatR = WindowInsetsCompat.r(this.b.build(), null);
            windowInsetsCompatR.a.q(null);
            return windowInsetsCompatR;
        }

        public void g(@NonNull Insets insets) {
            this.b.setStableInsets(insets.c());
        }

        public BuilderImpl29() {
            this.b = new WindowInsets.Builder();
        }
    }
}
