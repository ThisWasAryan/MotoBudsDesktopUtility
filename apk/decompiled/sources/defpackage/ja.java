package defpackage;

import androidx.navigation.NavController;
import androidx.navigation.NavController$onBackPressedCallback$1;
import androidx.navigation.NavInflater;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ja implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ NavController g;

    public /* synthetic */ ja(NavController navController, int i) {
        this.f = i;
        this.g = navController;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i = this.f;
        NavController navController = this.g;
        switch (i) {
            case 0:
                NavController$onBackPressedCallback$1 navController$onBackPressedCallback$1 = navController.f;
                if (navController.g) {
                    z = navController.b() > 1;
                }
                navController$onBackPressedCallback$1.i(z);
                return Unit.a;
            default:
                return new NavInflater(navController.a, navController.b.t);
        }
    }
}
