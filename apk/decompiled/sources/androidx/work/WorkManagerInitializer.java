package androidx.work;

import android.content.Context;
import androidx.startup.Initializer;
import androidx.work.impl.WorkManagerImpl;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements Initializer<WorkManager> {
    public static final String a = Logger.g("WrkMgrInitializer");

    @Override // androidx.startup.Initializer
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.startup.Initializer
    public final Object b(Context context) {
        Logger.e().a(a, "Initializing WorkManager with default configuration.");
        Configuration configuration = new Configuration(new Configuration.Builder());
        context.getClass();
        WorkManagerImpl.d(context, configuration);
        WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
        workManagerImplC.getClass();
        return workManagerImplC;
    }
}
