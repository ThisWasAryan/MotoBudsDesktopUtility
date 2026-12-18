package defpackage;

import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import coil3.EventListener;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.fragment.DevicesListFragment;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements ActivityResultCallback, DoubleFunction, ComponentRegistrarProcessor, OnApplyWindowInsetsListener, EventListener.Factory {
    public final /* synthetic */ int f;

    public /* synthetic */ j(int i) {
        this.f = i;
    }

    public static /* synthetic */ void A(Object obj, String str) {
        throw new IllegalStateException((str + obj + '\'').toString());
    }

    public static /* synthetic */ void B(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void b() {
        throw new ConcurrentModificationException();
    }

    public static void e(int i) {
        throw new UnknownFieldException(wa.e(i, "An unknown field for index "));
    }

    public static /* synthetic */ void f(int i, String str, Object obj) {
        throw new IllegalArgumentException((str + i + ((Object) ") is out of the years range of ") + obj + '.').toString());
    }

    public static /* synthetic */ void h(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void i(Object obj) {
        throw new AssertionError(obj);
    }

    public static /* synthetic */ void j(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void l(Object obj, StringBuilder sb) {
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void m(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void n(String str, float f, Object obj, float f2) {
        throw new IllegalStateException(str + f + obj + f2 + ((Object) ")"));
    }

    public static /* synthetic */ void o(String str, int i, Object obj, int i2, Object obj2) {
        throw new IllegalArgumentException((str + i + obj + i2 + obj2).toString());
    }

    public static /* synthetic */ void p(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(String str, Object obj, Object obj2, Object obj3, int i) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i));
    }

    public static /* synthetic */ void r(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + obj4 + obj5).toString());
    }

    public static /* synthetic */ void s(StringBuilder sb, Object obj, Throwable th) {
        sb.append(obj);
        throw new JsonSyntaxException(sb.toString(), th);
    }

    public static /* synthetic */ void t() {
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ void u(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static /* synthetic */ void v(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void w(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void x(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void y(Object obj, String str) {
        throw new JsonIOException(str + ((Object) obj.toString()));
    }

    public static /* synthetic */ void z(String str) {
        throw new NoSuchElementException(str);
    }

    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    public List a(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void c(Object obj) {
        String str = BaseActivity.N;
        ((ActivityResult) obj).getClass();
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double d(double d) {
        switch (this.f) {
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                float[] fArr = ColorSpaces.a;
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            default:
                float[] fArr2 = ColorSpaces.a;
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
        }
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat) {
        String str = DevicesListFragment.E0;
        view.getClass();
        Insets insetsE = windowInsetsCompat.e(7);
        insetsE.getClass();
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), insetsE.d);
        return windowInsetsCompat;
    }
}
