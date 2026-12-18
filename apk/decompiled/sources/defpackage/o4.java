package defpackage;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import com.motorola.metrics.network.RestApiClient;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.theme.TypeKt;
import io.ktor.client.network.sockets.ConnectTimeoutException;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.client.plugins.HttpRetryShouldRetryContext;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import java.net.SocketTimeoutException;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o4 implements Function3 {
    public final /* synthetic */ int f;

    public /* synthetic */ o4(int i) {
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.f;
        Unit unit = Unit.a;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                if ((iIntValue & 17) == 16 && composer.r()) {
                    composer.v();
                } else {
                    TextKt.b(StringResources_androidKt.a(R.string.ambient_sound_cancel, composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer).k, MaterialTheme.a(composer).q, 0L, FontWeight.m, null, 0L, 0L, null, 16777210), composer, 0, 0, 65534);
                }
                return unit;
            case 1:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                if ((iIntValue2 & 17) == 16 && composer2.r()) {
                    composer2.v();
                } else {
                    TextKt.b(StringResources_androidKt.a(R.string.ambient_sound_start, composer2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer2).k, MaterialTheme.a(composer2).p, 0L, FontWeight.m, null, 0L, 0L, null, 16777210), composer2, 0, 0, 65534);
                }
                return unit;
            case 2:
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                if ((iIntValue3 & 17) == 16 && composer3.r()) {
                    composer3.v();
                } else {
                    TextKt.b(StringResources_androidKt.a(R.string.qira_dialog_complete_setup, composer3), null, Color.c, TextUnitKt.b(14), null, null, TypeKt.b, TextUnitKt.a(0.1d), null, null, TextUnitKt.b(20), 0, false, 0, 0, null, null, composer3, 14159232, 6, 129842);
                }
                return unit;
            case 3:
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                if ((iIntValue4 & 17) == 16 && composer4.r()) {
                    composer4.v();
                } else {
                    TextKt.b(StringResources_androidKt.a(R.string.qira_dialog_do_later, composer4), null, MaterialTheme.a(composer4).q, TextUnitKt.b(14), null, null, TypeKt.b, TextUnitKt.a(0.1d), null, null, TextUnitKt.b(20), 0, false, 0, 0, null, null, composer4, 14158848, 6, 129842);
                }
                return unit;
            case 4:
                Throwable th = (Throwable) obj3;
                ((HttpRetryShouldRetryContext) obj).getClass();
                ((HttpRequestBuilder) obj2).getClass();
                th.getClass();
                Logger logger = HttpRequestRetryKt.a;
                Throwable thA = ExceptionUtilsJvmKt.a(th);
                return Boolean.valueOf(((thA instanceof HttpRequestTimeoutException) || (thA instanceof ConnectTimeoutException) || (thA instanceof SocketTimeoutException) || (th instanceof CancellationException)) ? false : true);
            case 5:
                HttpResponse httpResponse = (HttpResponse) obj3;
                ((HttpRetryShouldRetryContext) obj).getClass();
                ((HttpRequest) obj2).getClass();
                httpResponse.getClass();
                int i2 = httpResponse.getH().f;
                return Boolean.valueOf(500 <= i2 && i2 < 600);
            default:
                HttpResponse httpResponse2 = (HttpResponse) obj3;
                Lazy lazy = RestApiClient.b;
                ((HttpRetryShouldRetryContext) obj).getClass();
                ((HttpRequest) obj2).getClass();
                httpResponse2.getClass();
                int i3 = httpResponse2.getH().f;
                return Boolean.valueOf(500 <= i3 && i3 < 600);
        }
    }
}
