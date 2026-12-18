package androidx.appfunctions;

import android.os.Build;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.b1;
import defpackage.c;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/appfunctions/ExecuteAppFunctionResponse;", "", "Success", "Error", "Landroidx/appfunctions/ExecuteAppFunctionResponse$Error;", "Landroidx/appfunctions/ExecuteAppFunctionResponse$Success;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public interface ExecuteAppFunctionResponse {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/ExecuteAppFunctionResponse$Error;", "Landroidx/appfunctions/ExecuteAppFunctionResponse;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Error implements ExecuteAppFunctionResponse {
        public final AppFunctionException a;

        public Error(AppFunctionException appFunctionException) {
            this.a = appFunctionException;
        }

        public final String toString() {
            return "AppFunctionResponse.Error(error=" + this.a + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/appfunctions/ExecuteAppFunctionResponse$Success;", "Landroidx/appfunctions/ExecuteAppFunctionResponse;", "Companion", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Success implements ExecuteAppFunctionResponse {
        public final AppFunctionData a;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/appfunctions/ExecuteAppFunctionResponse$Success$Companion;", "", "", "PROPERTY_RETURN_VALUE", "Ljava/lang/String;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        public Success(AppFunctionData appFunctionData) {
            appFunctionData.getClass();
            this.a = appFunctionData;
        }

        public final android.app.appfunctions.ExecuteAppFunctionResponse a() {
            int i = Build.VERSION.SDK_INT;
            AppFunctionData appFunctionData = this.a;
            if (i < 37) {
                b1.A();
                return b1.d(appFunctionData.b, appFunctionData.c);
            }
            ListBuilder listBuilderR = CollectionsKt.r();
            appFunctionData.t(new c(21, listBuilderR));
            return new android.app.appfunctions.ExecuteAppFunctionResponse(appFunctionData.b, appFunctionData.c, CollectionsKt.n(listBuilderR));
        }

        public final com.android.extensions.appfunctions.ExecuteAppFunctionResponse b() {
            AppFunctionData appFunctionData = this.a;
            return new com.android.extensions.appfunctions.ExecuteAppFunctionResponse(appFunctionData.b, appFunctionData.c);
        }
    }
}
