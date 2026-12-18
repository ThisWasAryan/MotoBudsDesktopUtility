package androidx.lifecycle.viewmodel.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.ViewModel;
import defpackage.yb;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/viewmodel/internal/JvmViewModelProviders;", "", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class JvmViewModelProviders {
    public static ViewModel a(Class cls) throws InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            objNewInstance.getClass();
            return (ViewModel) objNewInstance;
        } catch (IllegalAccessException e) {
            yb.o("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            yb.o("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            yb.o("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
