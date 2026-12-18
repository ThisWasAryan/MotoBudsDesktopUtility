package androidx.appfunctions;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/AppFunctionFunctionNotFoundException;", "Landroidx/appfunctions/AppFunctionRequestException;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class AppFunctionFunctionNotFoundException extends AppFunctionRequestException {
    /* JADX WARN: Illegal instructions before constructor call */
    public AppFunctionFunctionNotFoundException(String str) {
        Bundle bundle = Bundle.EMPTY;
        bundle.getClass();
        super(str, 1003, bundle);
    }
}
