package defpackage;

import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.DialogUserNoticeGenericBinding;
import com.motorola.motobuds.databinding.FragmentFindMyEarbudsBinding;
import com.motorola.motobuds.ui.fragment.FindMyBudsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b6 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ FindMyBudsFragment g;

    public /* synthetic */ b6(FindMyBudsFragment findMyBudsFragment, int i) {
        this.f = i;
        this.g = findMyBudsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        FindMyBudsFragment findMyBudsFragment = this.g;
        switch (i) {
            case 0:
                ViewDataBinding viewDataBinding = findMyBudsFragment.l0;
                viewDataBinding.getClass();
                ((FragmentFindMyEarbudsBinding) viewDataBinding).A((Boolean) obj);
                break;
            case 1:
                Integer num = (Integer) obj;
                if (num != null) {
                    int iIntValue = num.intValue();
                    ViewDataBinding viewDataBinding2 = findMyBudsFragment.l0;
                    viewDataBinding2.getClass();
                    ((FragmentFindMyEarbudsBinding) viewDataBinding2).B(Boolean.valueOf(iIntValue >= 0));
                }
                break;
            case 2:
                Integer num2 = (Integer) obj;
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    ViewDataBinding viewDataBinding3 = findMyBudsFragment.l0;
                    viewDataBinding3.getClass();
                    ((FragmentFindMyEarbudsBinding) viewDataBinding3).C(Boolean.valueOf(iIntValue2 >= 0));
                }
                break;
            default:
                View view = (View) obj;
                view.getClass();
                int i2 = DialogUserNoticeGenericBinding.A;
                ((DialogUserNoticeGenericBinding) DataBindingUtil.a.b(null, view, R.layout.dialog_user_notice_generic)).z.setOnClickListener(new c6(findMyBudsFragment, 2));
                break;
        }
        return unit;
    }
}
