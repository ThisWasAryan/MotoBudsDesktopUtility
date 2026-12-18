package androidx.appfunctions;

import android.app.AppInteractionAttribution;
import android.app.appsearch.GenericDocument;
import android.os.Build;
import android.os.Bundle;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/appfunctions/ExecuteAppFunctionRequest;", "", "Companion", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class ExecuteAppFunctionRequest {
    public final String a;
    public final String b;
    public final AppFunctionData c;
    public final boolean d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/appfunctions/ExecuteAppFunctionRequest$Companion;", "", "", "EXTRA_PARAMETERS", "Ljava/lang/String;", "EXTRA_USE_JETPACK_SCHEMA", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static ExecuteAppFunctionRequest a(com.android.extensions.appfunctions.ExecuteAppFunctionRequest executeAppFunctionRequest, AppFunctionMetadata appFunctionMetadata) {
            String targetPackageName = executeAppFunctionRequest.getTargetPackageName();
            targetPackageName.getClass();
            String functionIdentifier = executeAppFunctionRequest.getFunctionIdentifier();
            functionIdentifier.getClass();
            GenericDocument parameters = executeAppFunctionRequest.getParameters();
            parameters.getClass();
            Bundle bundle = executeAppFunctionRequest.getExtras().getBundle("androidXAppfunctionsExtraParameters");
            if (bundle == null) {
                bundle = Bundle.EMPTY;
            }
            bundle.getClass();
            new AppFunctionData(null, parameters, bundle);
            List list = appFunctionMetadata.e;
            AppFunctionComponentsMetadata appFunctionComponentsMetadata = appFunctionMetadata.g;
            list.getClass();
            appFunctionComponentsMetadata.getClass();
            return new ExecuteAppFunctionRequest(targetPackageName, functionIdentifier, new AppFunctionData(new AppFunctionDataSpec.ParametersSpec(list, appFunctionComponentsMetadata), parameters, bundle), null, executeAppFunctionRequest.getExtras().getBoolean("androidXAppfunctionsExtraUseJetpackSchema", false));
        }

        public static ExecuteAppFunctionRequest b(android.app.appfunctions.ExecuteAppFunctionRequest executeAppFunctionRequest, AppFunctionMetadata appFunctionMetadata) {
            String targetPackageName = executeAppFunctionRequest.getTargetPackageName();
            targetPackageName.getClass();
            String functionIdentifier = executeAppFunctionRequest.getFunctionIdentifier();
            functionIdentifier.getClass();
            GenericDocument parameters = executeAppFunctionRequest.getParameters();
            parameters.getClass();
            Bundle bundle = executeAppFunctionRequest.getExtras().getBundle("androidXAppfunctionsExtraParameters");
            if (bundle == null) {
                bundle = Bundle.EMPTY;
            }
            bundle.getClass();
            new AppFunctionData(null, parameters, bundle);
            List list = appFunctionMetadata.e;
            AppFunctionComponentsMetadata appFunctionComponentsMetadata = appFunctionMetadata.g;
            list.getClass();
            appFunctionComponentsMetadata.getClass();
            return new ExecuteAppFunctionRequest(targetPackageName, functionIdentifier, new AppFunctionData(new AppFunctionDataSpec.ParametersSpec(list, appFunctionComponentsMetadata), parameters, bundle), Build.VERSION.SDK_INT >= 37 ? executeAppFunctionRequest.getAttribution() : null, executeAppFunctionRequest.getExtras().getBoolean("androidXAppfunctionsExtraUseJetpackSchema", false));
        }
    }

    public ExecuteAppFunctionRequest(String str, String str2, AppFunctionData appFunctionData, AppInteractionAttribution appInteractionAttribution, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = appFunctionData;
        this.d = z;
    }

    public final String toString() {
        return "ExecuteAppFunctionRequest(functionMetadata.packageName=" + this.a + ", functionMetadata.id=" + this.b + ", functionParameters=" + this.c + ')';
    }
}
