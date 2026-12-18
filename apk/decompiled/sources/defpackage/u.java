package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.ViewModelLazy;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.service.AmbientSoundService;
import com.motorola.motobuds.ui.fragment.AmbientSoundFragment;
import com.motorola.motobuds.ui.fragment.AmbientSoundFragmentKt;
import com.motorola.motobuds.ui.fragment.AudioJoinerContentKt;
import com.motorola.motobuds.ui.theme.ThemeKt;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import io.ktor.http.HeadersBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements Function2 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ u(BudsDetailedInfoViewModel budsDetailedInfoViewModel, Function0 function0, int i) {
        this.f = 1;
        this.g = budsDetailedInfoViewModel;
        this.h = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f;
        Unit unit = Unit.a;
        Object obj3 = this.h;
        Object obj4 = this.g;
        switch (i) {
            case 0:
                ComposeView composeView = (ComposeView) obj4;
                final AmbientSoundFragment ambientSoundFragment = (AmbientSoundFragment) obj3;
                ViewModelLazy viewModelLazy = ambientSoundFragment.q0;
                Composer composer = (Composer) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && composer.r()) {
                    composer.v();
                } else {
                    final long jB = ColorKt.b(BudsAccentColorManager.a((String) ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).n1.g, (String) ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).p1.g, (composeView.getResources().getConfiguration().uiMode & 48) == 32));
                    ThemeKt.a(false, ComposableLambdaKt.b(composer, 427125596, new Function2() { // from class: v
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj5, Object obj6) {
                            Composer composer2 = (Composer) obj5;
                            if ((((Integer) obj6).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                AmbientSoundFragment ambientSoundFragment2 = ambientSoundFragment;
                                AmbientSoundService ambientSoundService = (AmbientSoundService) ambientSoundFragment2.s0.getF();
                                MotoBudsPreferencesManager motoBudsPreferencesManager = ambientSoundFragment2.t0;
                                if (motoBudsPreferencesManager == null) {
                                    Intrinsics.f("mMotoBudsPreferencesManager");
                                    throw null;
                                }
                                AmbientSoundFragmentKt.a(ambientSoundService, motoBudsPreferencesManager, e3.g((BudsDetailedInfoViewModel) ambientSoundFragment2.q0.getValue()), jB, composer2, 0);
                            }
                            return Unit.a;
                        }
                    }), composer, 384);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                AudioJoinerContentKt.a((BudsDetailedInfoViewModel) obj4, (Function0) obj3, (Composer) obj, RecomposeScopeImplKt.a(1));
                break;
            default:
                HeadersBuilder headersBuilder = (HeadersBuilder) obj4;
                Function2 function2 = (Function2) obj3;
                String str = (String) obj;
                List list = (List) obj2;
                str.getClass();
                list.getClass();
                ArrayList arrayList = new ArrayList(list.size());
                for (Object obj5 : list) {
                    if (((Boolean) function2.invoke(str, (String) obj5)).booleanValue()) {
                        arrayList.add(obj5);
                    }
                }
                if (!arrayList.isEmpty()) {
                    headersBuilder.c(str, arrayList);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ u(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }
}
