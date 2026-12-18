package androidx.appfunctions.internal;

import android.content.Context;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.metadata.AppFunctionMetadata;
import androidx.appfunctions.metadata.AppFunctionName;
import androidx.appfunctions.metadata.AppFunctionPackageMetadata;
import androidx.appfunctions.metadata.AppFunctionResponseMetadata;
import androidx.appfunctions.metadata.AppFunctionSchemaMetadata;
import androidx.appfunctions.metadata.CompileTimeAppFunctionMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/internal/AppFunctionMetadataUtils;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class AppFunctionMetadataUtils {
    public static Object a(Context context, String str, SuspendLambda suspendLambda) {
        AppFunctionInventory appFunctionInventory = (AppFunctionInventory) Dependencies.d.getValue();
        if (appFunctionInventory == null) {
            AppSearchAppFunctionReader appSearchAppFunctionReader = new AppSearchAppFunctionReader(context, (SchemaAppFunctionInventory) Dependencies.b.getValue());
            String packageName = context.getPackageName();
            packageName.getClass();
            return appSearchAppFunctionReader.a(str, packageName, suspendLambda);
        }
        CompileTimeAppFunctionMetadata compileTimeAppFunctionMetadata = (CompileTimeAppFunctionMetadata) appFunctionInventory.getA().get(str);
        if (compileTimeAppFunctionMetadata == null) {
            return null;
        }
        String packageName2 = context.getPackageName();
        packageName2.getClass();
        AppFunctionName appFunctionName = new AppFunctionName(packageName2, compileTimeAppFunctionMetadata.a);
        AppFunctionSchemaMetadata appFunctionSchemaMetadata = compileTimeAppFunctionMetadata.c;
        List list = compileTimeAppFunctionMetadata.d;
        AppFunctionResponseMetadata appFunctionResponseMetadata = compileTimeAppFunctionMetadata.e;
        String packageName3 = context.getPackageName();
        packageName3.getClass();
        return new AppFunctionMetadata(appFunctionName, appFunctionSchemaMetadata, list, appFunctionResponseMetadata, new AppFunctionPackageMetadata(packageName3, appFunctionInventory.getA()), compileTimeAppFunctionMetadata.b, compileTimeAppFunctionMetadata.g, null);
    }
}
