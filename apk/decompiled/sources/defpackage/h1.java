package defpackage;

import android.util.Log;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.motorola.motobuds.common.AssetManagerUtil;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h1 implements LottieListener {
    public final /* synthetic */ int a;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        switch (this.a) {
            case 0:
                Log.d(AssetManagerUtil.c, "Animation successfully loaded");
                return;
            case 1:
                Log.e(AssetManagerUtil.c, "Animation could not be loaded", (Throwable) obj);
                return;
            default:
                Throwable th = (Throwable) obj;
                h1 h1Var = LottieAnimationView.w;
                ThreadLocal threadLocal = Utils.a;
                if (!(th instanceof SocketException) && !(th instanceof ClosedChannelException) && !(th instanceof InterruptedIOException) && !(th instanceof ProtocolException) && !(th instanceof SSLException) && !(th instanceof UnknownHostException) && !(th instanceof UnknownServiceException)) {
                    throw new IllegalStateException("Unable to parse composition", th);
                }
                Logger.c("Unable to load composition.", th);
                return;
        }
    }
}
