package defpackage;

import android.text.TextWatcher;
import android.text.method.TextKeyListener;
import android.widget.EditText;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.internal.tls.CertificateChainCleaner;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p3 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ p3(int i, Object obj, Object obj2, Object obj3) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EditText editText;
        EditText editText2;
        int i = this.f;
        Unit unit = Unit.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (i) {
            case 0:
                Ref.ObjectRef objectRef = (Ref.ObjectRef) obj3;
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) obj2;
                BudsDetailedInfoActivity budsDetailedInfoActivity = (BudsDetailedInfoActivity) obj;
                String str = BudsDetailedInfoActivity.t0;
                WeakReference weakReference = (WeakReference) objectRef.f;
                if (weakReference != null && (editText = (EditText) weakReference.get()) != null) {
                    try {
                        TextWatcher textWatcher = (TextWatcher) objectRef2.f;
                        if (textWatcher != null) {
                            editText.removeTextChangedListener(textWatcher);
                        }
                        objectRef2.f = null;
                        TextKeyListener.clear(editText.getText());
                        editText.setKeyListener(null);
                        break;
                    } catch (Exception unused) {
                    }
                }
                objectRef.f = null;
                objectRef2.f = null;
                budsDetailedInfoActivity.U = null;
                budsDetailedInfoActivity.O().C.k(null);
                budsDetailedInfoActivity.O().o();
                return unit;
            case 1:
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) obj3;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) obj2;
                BudsDetailedInfoActivity budsDetailedInfoActivity2 = (BudsDetailedInfoActivity) obj;
                String str2 = BudsDetailedInfoActivity.t0;
                WeakReference weakReference2 = (WeakReference) objectRef3.f;
                if (weakReference2 != null && (editText2 = (EditText) weakReference2.get()) != null) {
                    try {
                        TextWatcher textWatcher2 = (TextWatcher) objectRef4.f;
                        if (textWatcher2 != null) {
                            editText2.removeTextChangedListener(textWatcher2);
                        }
                        objectRef4.f = null;
                        TextKeyListener.clear(editText2.getText());
                        editText2.setKeyListener(null);
                        break;
                    } catch (Exception unused2) {
                    }
                }
                objectRef3.f = null;
                objectRef4.f = null;
                budsDetailedInfoActivity2.U = null;
                budsDetailedInfoActivity2.O().o();
                return unit;
            default:
                CertificateChainCleaner certificateChainCleaner = ((CertificatePinner) obj3).b;
                certificateChainCleaner.getClass();
                return certificateChainCleaner.a(((Address) obj).h.d, ((Handshake) obj2).a());
        }
    }
}
