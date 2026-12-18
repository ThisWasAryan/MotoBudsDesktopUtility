package defpackage;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.motorola.motobuds.audioshare.AudioShareBudBeacon;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.layouts.MotoBudsAnimationView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l1 implements Function1 {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ l1(String str, String str2, boolean z) {
        this.g = z;
        this.h = str;
        this.i = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        Object obj2 = this.i;
        final boolean z = this.g;
        Object obj3 = this.h;
        switch (i) {
            case 0:
                String str = (String) obj3;
                String str2 = (String) obj2;
                MotoBudsAnimationView motoBudsAnimationView = (MotoBudsAnimationView) obj;
                motoBudsAnimationView.getClass();
                AssetManagerUtil.ANIMATION animation = z ? AssetManagerUtil.ANIMATION.AUDIO_SHARE_DARK : AssetManagerUtil.ANIMATION.AUDIO_SHARE;
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                motoBudsAnimationView.g(str, str2);
                motoBudsAnimationView.setAnimationSrc(animation);
                break;
            default:
                final List list = (List) obj3;
                final Function1 function1 = (Function1) obj2;
                LazyListScope lazyListScope = (LazyListScope) obj;
                lazyListScope.getClass();
                lazyListScope.b(list.size(), new Function1<Integer, Object>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerContentKt$AudioSharerContentUI$lambda$1$0$0$3$0$$inlined$items$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj4) {
                        list.get(((Number) obj4).intValue());
                        return null;
                    }
                }, new ComposableLambdaImpl(-632812321, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerContentKt$AudioSharerContentUI$lambda$1$0$0$3$0$$inlined$items$default$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public final Object k(Object obj4, Object obj5, Object obj6, Object obj7) {
                        int i2;
                        LazyItemScope lazyItemScope = (LazyItemScope) obj4;
                        int iIntValue = ((Number) obj5).intValue();
                        Composer composer = (Composer) obj6;
                        int iIntValue2 = ((Number) obj7).intValue();
                        if ((iIntValue2 & 14) == 0) {
                            i2 = (composer.I(lazyItemScope) ? 4 : 2) | iIntValue2;
                        } else {
                            i2 = iIntValue2;
                        }
                        if ((iIntValue2 & 112) == 0) {
                            i2 |= composer.h(iIntValue) ? 32 : 16;
                        }
                        if ((i2 & 731) == 146 && composer.r()) {
                            composer.v();
                        } else {
                            AudioShareBudBeacon audioShareBudBeacon = (AudioShareBudBeacon) list.get(iIntValue);
                            composer.e(-1399516379);
                            composer.e(5004770);
                            final Function1 function2 = function1;
                            boolean zI = composer.I(function2);
                            Object objF = composer.f();
                            if (zI || objF == Composer.Companion.a) {
                                objF = new Function1<AudioShareBudBeacon, Unit>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerContentKt$AudioSharerContentUI$1$1$1$4$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj8) {
                                        AudioShareBudBeacon audioShareBudBeacon2 = (AudioShareBudBeacon) obj8;
                                        audioShareBudBeacon2.getClass();
                                        function2.i(audioShareBudBeacon2);
                                        return Unit.a;
                                    }
                                };
                                composer.C(objF);
                            }
                            composer.G();
                            AudioSharerContentKt.c(audioShareBudBeacon, z, (Function1) objF, composer, 0);
                            composer.G();
                        }
                        return Unit.a;
                    }
                }, true));
                break;
        }
        return unit;
    }

    public /* synthetic */ l1(List list, boolean z, Function1 function1) {
        this.h = list;
        this.g = z;
        this.i = function1;
    }
}
