package androidx.databinding;

import android.view.View;
import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class DataBinderMapper {
    public List a() {
        return Collections.EMPTY_LIST;
    }

    public abstract ViewDataBinding b(DataBindingComponent dataBindingComponent, View view, int i);

    public abstract ViewDataBinding c(DataBindingComponent dataBindingComponent, View[] viewArr, int i);
}
