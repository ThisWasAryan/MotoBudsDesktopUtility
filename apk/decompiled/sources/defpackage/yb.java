package defpackage;

import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import androidx.arch.core.util.Function;
import androidx.compose.foundation.gestures.snapping.SnapPositionInLayout;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.customview.poolingcontainer.PoolingContainerListener;
import androidx.work.impl.model.WorkSpec;
import com.caverock.androidsvg.SVGParseException;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.messaging.GmsRpc;
import java.io.IOException;
import java.util.List;
import okhttp3.EventListener;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yb implements DoubleFunction, SnapPositionInLayout, TextInputLayout.LengthCounter, TransportScheduleCallback, ComponentFactory, PoolingContainerListener, VisualTransformation, Function, EventListener.Factory, Continuation {
    public final /* synthetic */ int f;

    public /* synthetic */ yb(GmsRpc gmsRpc) {
        this.f = 22;
    }

    public static /* synthetic */ void g() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void h(float f, String str) {
        throw new IllegalStateException((str + f).toString());
    }

    public static /* synthetic */ void i(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void k(String str) throws SVGParseException {
        throw new SVGParseException(str);
    }

    public static /* synthetic */ void l(String str, float f, Object obj, float f2, Object obj2) {
        throw new IllegalArgumentException(str + f + obj + f2 + obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m(String str, int i, Object obj, int i2, int i3) {
        throw new IllegalArgumentException((str + i + obj + i2 + ((char) i3)).toString());
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    public static /* synthetic */ void o(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void p(StringBuilder sb, int i, int i2) {
        sb.append(i);
        sb.append((char) i2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void q(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    @Override // com.google.firebase.components.ComponentFactory
    public Object a(ComponentContainer componentContainer) {
        switch (this.f) {
            case 12:
                return TransportRegistrar.lambda$getComponents$0(componentContainer);
            case 13:
                return TransportRegistrar.lambda$getComponents$1(componentContainer);
            default:
                return TransportRegistrar.lambda$getComponents$2(componentContainer);
        }
    }

    @Override // androidx.arch.core.util.Function
    public Object apply(Object obj) {
        return WorkSpec.WORK_INFO_MAPPER$lambda$1((List) obj);
    }

    @Override // com.google.android.material.textfield.TextInputLayout.LengthCounter
    public int b(Editable editable) {
        int[][] iArr = TextInputLayout.H0;
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object c(Task task) throws IOException {
        Bundle bundle = (Bundle) task.j();
        if (bundle == null) {
            y5.j("SERVICE_NOT_AVAILABLE");
            return null;
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            y5.j("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            y5.j(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        y5.j("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override // androidx.compose.foundation.gestures.snapping.SnapPositionInLayout
    public int e(int i, int i2, int i3, int i4) {
        return (((i - i3) - i4) / 2) - (i2 / 2);
    }

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public TransformedText f(AnnotatedString annotatedString) {
        return new TransformedText(annotatedString, OffsetMapping.Companion.a);
    }

    public /* synthetic */ yb(int i) {
        this.f = i;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double d(double d) {
        return d;
    }
}
