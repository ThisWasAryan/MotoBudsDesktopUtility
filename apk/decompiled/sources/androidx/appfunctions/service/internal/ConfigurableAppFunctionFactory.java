package androidx.appfunctions.service.internal;

import android.content.Context;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.appfunctions.service.AppFunctionConfiguration;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/appfunctions/service/internal/ConfigurableAppFunctionFactory;", "", "T", "AppFunctionInstantiationException", "appfunctions-service"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class ConfigurableAppFunctionFactory<T> {
    public final Context a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Landroidx/appfunctions/service/internal/ConfigurableAppFunctionFactory$AppFunctionInstantiationException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "appfunctions-service"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class AppFunctionInstantiationException extends RuntimeException {
    }

    public ConfigurableAppFunctionFactory(Context context) {
        context.getClass();
        this.a = context;
    }

    public final Object a() {
        Object applicationContext = this.a.getApplicationContext();
        AppFunctionConfiguration.Provider provider = applicationContext instanceof AppFunctionConfiguration.Provider ? (AppFunctionConfiguration.Provider) applicationContext : null;
        Function0 function0 = provider != null ? (Function0) provider.a().a.get(DeviceStateAppFunctions.class) : null;
        if (function0 != null) {
            Object objInvoke = function0.invoke();
            objInvoke.getClass();
            return objInvoke;
        }
        Log.d("AppFunctions", "Unable to find custom factory for [" + DeviceStateAppFunctions.class + ']');
        throw new AppFunctionInstantiationException("Unable to instantiate " + DeviceStateAppFunctions.class + ". Either setup a custom factory with AppFunctionConfiguration or provide a public no-arg constructor.");
    }
}
