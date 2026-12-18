package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.QuantumUtils;
import com.motorola.motobuds.ui.fragment.QiraOobeFragment;
import com.motorola.motobuds.ui.theme.ThemeKt;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nb implements Function2 {
    public final /* synthetic */ int f;
    public final /* synthetic */ QiraOobeFragment g;

    public /* synthetic */ nb(QiraOobeFragment qiraOobeFragment, int i) {
        this.f = i;
        this.g = qiraOobeFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f;
        Unit unit = Unit.a;
        final int i2 = 1;
        final int i3 = 0;
        final int i4 = 2;
        final int i5 = 3;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                if ((3 & ((Integer) obj2).intValue()) == 2 && composer.r()) {
                    composer.v();
                } else {
                    ThemeKt.a(false, ComposableLambdaKt.b(composer, -576180810, new nb(this.g, i2)), composer, 384);
                }
                break;
            default:
                final QiraOobeFragment qiraOobeFragment = this.g;
                ViewModelLazy viewModelLazy = qiraOobeFragment.s0;
                Composer composer2 = (Composer) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && composer2.r()) {
                    composer2.v();
                } else {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = qiraOobeFragment.t0;
                    String str = (String) ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).n1.g;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = (String) ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).p1.g;
                    if (str2 == null) {
                        str2 = "0";
                    }
                    QiraOobeFragment.QiraOobeStep qiraOobeStep = (QiraOobeFragment.QiraOobeStep) parcelableSnapshotMutableState.getF();
                    composer2.e(5004770);
                    boolean zK = composer2.k(qiraOobeFragment);
                    Object objF = composer2.f();
                    Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                    if (zK || objF == composer$Companion$Empty$1) {
                        objF = new d8(19, qiraOobeFragment);
                        composer2.C(objF);
                    }
                    Function1 function1 = (Function1) objF;
                    composer2.G();
                    composer2.e(5004770);
                    boolean zK2 = composer2.k(qiraOobeFragment);
                    Object objF2 = composer2.f();
                    if (zK2 || objF2 == composer$Companion$Empty$1) {
                        objF2 = new Function0() { // from class: ob
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() throws Throwable {
                                int i6 = i3;
                                Unit unit2 = Unit.a;
                                QiraOobeFragment qiraOobeFragment2 = qiraOobeFragment;
                                switch (i6) {
                                    case 0:
                                        if (qiraOobeFragment2.t0.getF() != QiraOobeFragment.QiraOobeStep.g) {
                                            qiraOobeFragment2.w0();
                                        } else {
                                            qiraOobeFragment2.x0().B(true);
                                            if (!FragmentKt.a(qiraOobeFragment2).b.l(R.id.fragment_buds_details, false)) {
                                                FragmentKt.a(qiraOobeFragment2).e();
                                            }
                                        }
                                        break;
                                    case 1:
                                        qiraOobeFragment2.w0();
                                        break;
                                    case 2:
                                        Context contextD0 = qiraOobeFragment2.d0();
                                        Intent intentB = QuantumUtils.b(contextD0);
                                        if (intentB == null) {
                                            qiraOobeFragment2.u0 = false;
                                            Toast.makeText(contextD0, qiraOobeFragment2.x(R.string.qira_setup_unavailable), 0).show();
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.lenovo.qira"));
                                                intent.setPackage("com.android.vending");
                                                intent.addFlags(268435456);
                                                contextD0.startActivity(intent);
                                            } catch (ActivityNotFoundException unused) {
                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.lenovo.qira"));
                                                intent2.addFlags(268435456);
                                                contextD0.startActivity(intent2);
                                            }
                                        } else {
                                            try {
                                                qiraOobeFragment2.l0(intentB);
                                                qiraOobeFragment2.u0 = true;
                                            } catch (Exception unused2) {
                                                String str3 = QuantumUtils.a;
                                                try {
                                                    Intent intentB2 = QuantumUtils.b(contextD0);
                                                    if (intentB2 == null) {
                                                        Log.w(str3, "Unable to resolve Qira setup screen intent");
                                                        qiraOobeFragment2.u0 = false;
                                                        Toast.makeText(contextD0, qiraOobeFragment2.x(R.string.qira_setup_unavailable), 0).show();
                                                    } else {
                                                        intentB2.addFlags(268435456);
                                                        Log.i(str3, "Launching Qira setup screen with intent: " + intentB2);
                                                        contextD0.startActivity(intentB2);
                                                        qiraOobeFragment2.u0 = true;
                                                    }
                                                } catch (Exception e) {
                                                    Log.e(str3, "Failed to launch Qira setup screen", e);
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        qiraOobeFragment2.x0().B(true);
                                        if (!FragmentKt.a(qiraOobeFragment2).b.l(R.id.fragment_buds_details, false)) {
                                            FragmentKt.a(qiraOobeFragment2).e();
                                        }
                                        break;
                                }
                                return unit2;
                                return unit2;
                            }
                        };
                        composer2.C(objF2);
                    }
                    Function0 function0 = (Function0) objF2;
                    composer2.G();
                    composer2.e(5004770);
                    boolean zK3 = composer2.k(qiraOobeFragment);
                    Object objF3 = composer2.f();
                    if (zK3 || objF3 == composer$Companion$Empty$1) {
                        objF3 = new Function0() { // from class: ob
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() throws Throwable {
                                int i6 = i2;
                                Unit unit2 = Unit.a;
                                QiraOobeFragment qiraOobeFragment2 = qiraOobeFragment;
                                switch (i6) {
                                    case 0:
                                        if (qiraOobeFragment2.t0.getF() != QiraOobeFragment.QiraOobeStep.g) {
                                            qiraOobeFragment2.w0();
                                        } else {
                                            qiraOobeFragment2.x0().B(true);
                                            if (!FragmentKt.a(qiraOobeFragment2).b.l(R.id.fragment_buds_details, false)) {
                                                FragmentKt.a(qiraOobeFragment2).e();
                                            }
                                        }
                                        break;
                                    case 1:
                                        qiraOobeFragment2.w0();
                                        break;
                                    case 2:
                                        Context contextD0 = qiraOobeFragment2.d0();
                                        Intent intentB = QuantumUtils.b(contextD0);
                                        if (intentB == null) {
                                            qiraOobeFragment2.u0 = false;
                                            Toast.makeText(contextD0, qiraOobeFragment2.x(R.string.qira_setup_unavailable), 0).show();
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.lenovo.qira"));
                                                intent.setPackage("com.android.vending");
                                                intent.addFlags(268435456);
                                                contextD0.startActivity(intent);
                                            } catch (ActivityNotFoundException unused) {
                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.lenovo.qira"));
                                                intent2.addFlags(268435456);
                                                contextD0.startActivity(intent2);
                                            }
                                        } else {
                                            try {
                                                qiraOobeFragment2.l0(intentB);
                                                qiraOobeFragment2.u0 = true;
                                            } catch (Exception unused2) {
                                                String str3 = QuantumUtils.a;
                                                try {
                                                    Intent intentB2 = QuantumUtils.b(contextD0);
                                                    if (intentB2 == null) {
                                                        Log.w(str3, "Unable to resolve Qira setup screen intent");
                                                        qiraOobeFragment2.u0 = false;
                                                        Toast.makeText(contextD0, qiraOobeFragment2.x(R.string.qira_setup_unavailable), 0).show();
                                                    } else {
                                                        intentB2.addFlags(268435456);
                                                        Log.i(str3, "Launching Qira setup screen with intent: " + intentB2);
                                                        contextD0.startActivity(intentB2);
                                                        qiraOobeFragment2.u0 = true;
                                                    }
                                                } catch (Exception e) {
                                                    Log.e(str3, "Failed to launch Qira setup screen", e);
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        qiraOobeFragment2.x0().B(true);
                                        if (!FragmentKt.a(qiraOobeFragment2).b.l(R.id.fragment_buds_details, false)) {
                                            FragmentKt.a(qiraOobeFragment2).e();
                                        }
                                        break;
                                }
                                return unit2;
                                return unit2;
                            }
                        };
                        composer2.C(objF3);
                    }
                    Function0 function2 = (Function0) objF3;
                    composer2.G();
                    composer2.e(5004770);
                    boolean zK4 = composer2.k(qiraOobeFragment);
                    Object objF4 = composer2.f();
                    if (zK4 || objF4 == composer$Companion$Empty$1) {
                        objF4 = new Function0() { // from class: ob
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() throws Throwable {
                                int i6 = i4;
                                Unit unit2 = Unit.a;
                                QiraOobeFragment qiraOobeFragment2 = qiraOobeFragment;
                                switch (i6) {
                                    case 0:
                                        if (qiraOobeFragment2.t0.getF() != QiraOobeFragment.QiraOobeStep.g) {
                                            qiraOobeFragment2.w0();
                                        } else {
                                            qiraOobeFragment2.x0().B(true);
                                            if (!FragmentKt.a(qiraOobeFragment2).b.l(R.id.fragment_buds_details, false)) {
                                                FragmentKt.a(qiraOobeFragment2).e();
                                            }
                                        }
                                        break;
                                    case 1:
                                        qiraOobeFragment2.w0();
                                        break;
                                    case 2:
                                        Context contextD0 = qiraOobeFragment2.d0();
                                        Intent intentB = QuantumUtils.b(contextD0);
                                        if (intentB == null) {
                                            qiraOobeFragment2.u0 = false;
                                            Toast.makeText(contextD0, qiraOobeFragment2.x(R.string.qira_setup_unavailable), 0).show();
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.lenovo.qira"));
                                                intent.setPackage("com.android.vending");
                                                intent.addFlags(268435456);
                                                contextD0.startActivity(intent);
                                            } catch (ActivityNotFoundException unused) {
                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.lenovo.qira"));
                                                intent2.addFlags(268435456);
                                                contextD0.startActivity(intent2);
                                            }
                                        } else {
                                            try {
                                                qiraOobeFragment2.l0(intentB);
                                                qiraOobeFragment2.u0 = true;
                                            } catch (Exception unused2) {
                                                String str3 = QuantumUtils.a;
                                                try {
                                                    Intent intentB2 = QuantumUtils.b(contextD0);
                                                    if (intentB2 == null) {
                                                        Log.w(str3, "Unable to resolve Qira setup screen intent");
                                                        qiraOobeFragment2.u0 = false;
                                                        Toast.makeText(contextD0, qiraOobeFragment2.x(R.string.qira_setup_unavailable), 0).show();
                                                    } else {
                                                        intentB2.addFlags(268435456);
                                                        Log.i(str3, "Launching Qira setup screen with intent: " + intentB2);
                                                        contextD0.startActivity(intentB2);
                                                        qiraOobeFragment2.u0 = true;
                                                    }
                                                } catch (Exception e) {
                                                    Log.e(str3, "Failed to launch Qira setup screen", e);
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        qiraOobeFragment2.x0().B(true);
                                        if (!FragmentKt.a(qiraOobeFragment2).b.l(R.id.fragment_buds_details, false)) {
                                            FragmentKt.a(qiraOobeFragment2).e();
                                        }
                                        break;
                                }
                                return unit2;
                                return unit2;
                            }
                        };
                        composer2.C(objF4);
                    }
                    Function0 function3 = (Function0) objF4;
                    composer2.G();
                    composer2.e(5004770);
                    boolean zK5 = composer2.k(qiraOobeFragment);
                    Object objF5 = composer2.f();
                    if (zK5 || objF5 == composer$Companion$Empty$1) {
                        objF5 = new Function0() { // from class: ob
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() throws Throwable {
                                int i6 = i5;
                                Unit unit2 = Unit.a;
                                QiraOobeFragment qiraOobeFragment2 = qiraOobeFragment;
                                switch (i6) {
                                    case 0:
                                        if (qiraOobeFragment2.t0.getF() != QiraOobeFragment.QiraOobeStep.g) {
                                            qiraOobeFragment2.w0();
                                        } else {
                                            qiraOobeFragment2.x0().B(true);
                                            if (!FragmentKt.a(qiraOobeFragment2).b.l(R.id.fragment_buds_details, false)) {
                                                FragmentKt.a(qiraOobeFragment2).e();
                                            }
                                        }
                                        break;
                                    case 1:
                                        qiraOobeFragment2.w0();
                                        break;
                                    case 2:
                                        Context contextD0 = qiraOobeFragment2.d0();
                                        Intent intentB = QuantumUtils.b(contextD0);
                                        if (intentB == null) {
                                            qiraOobeFragment2.u0 = false;
                                            Toast.makeText(contextD0, qiraOobeFragment2.x(R.string.qira_setup_unavailable), 0).show();
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.lenovo.qira"));
                                                intent.setPackage("com.android.vending");
                                                intent.addFlags(268435456);
                                                contextD0.startActivity(intent);
                                            } catch (ActivityNotFoundException unused) {
                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.lenovo.qira"));
                                                intent2.addFlags(268435456);
                                                contextD0.startActivity(intent2);
                                            }
                                        } else {
                                            try {
                                                qiraOobeFragment2.l0(intentB);
                                                qiraOobeFragment2.u0 = true;
                                            } catch (Exception unused2) {
                                                String str3 = QuantumUtils.a;
                                                try {
                                                    Intent intentB2 = QuantumUtils.b(contextD0);
                                                    if (intentB2 == null) {
                                                        Log.w(str3, "Unable to resolve Qira setup screen intent");
                                                        qiraOobeFragment2.u0 = false;
                                                        Toast.makeText(contextD0, qiraOobeFragment2.x(R.string.qira_setup_unavailable), 0).show();
                                                    } else {
                                                        intentB2.addFlags(268435456);
                                                        Log.i(str3, "Launching Qira setup screen with intent: " + intentB2);
                                                        contextD0.startActivity(intentB2);
                                                        qiraOobeFragment2.u0 = true;
                                                    }
                                                } catch (Exception e) {
                                                    Log.e(str3, "Failed to launch Qira setup screen", e);
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        qiraOobeFragment2.x0().B(true);
                                        if (!FragmentKt.a(qiraOobeFragment2).b.l(R.id.fragment_buds_details, false)) {
                                            FragmentKt.a(qiraOobeFragment2).e();
                                        }
                                        break;
                                }
                                return unit2;
                                return unit2;
                            }
                        };
                        composer2.C(objF5);
                    }
                    composer2.G();
                    qiraOobeFragment.v0(str, str2, qiraOobeStep, function1, 0, 0, function0, function2, function3, (Function0) objF5, composer2, 0);
                }
                break;
        }
        return unit;
    }
}
