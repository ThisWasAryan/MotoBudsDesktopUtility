package com.motorola.otalib.cdsservice;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.platform.AndroidNetworkClient;
import com.motorola.otalib.platform.OTALogger;
import com.motorola.otalib.platform.PlatformInputStream;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/cdsservice/WebService;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WebService {
    public WebService(AndroidNetworkClient androidNetworkClient) {
    }

    public static final String a(WebService webService, PlatformInputStream platformInputStream) throws IOException {
        InputStream inputStream = platformInputStream.a;
        byte[] bArr = new byte[8192];
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = inputStream.read(bArr, 0, 8192);
            i2++;
            if (i4 <= 0) {
                if (i4 >= 0) {
                    OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), wa.e(i2, "readStream completed bytesRead=0 loops="));
                    break;
                }
                OTALogger.g(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), e3.e(i4, i2, "readStream reached error/EOF bytesRead=", " loops="));
                break;
            }
            arrayList.add(Arrays.copyOf(bArr, i4));
            i3 += i4;
            if (i2 > 50000) {
                OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), wa.e(i2, "readStream safety break hit at loops="));
                break;
            }
        }
        inputStream.close();
        if (i3 == 0) {
            return "";
        }
        byte[] bArr2 = new byte[i3];
        int size = arrayList.size();
        int length = 0;
        while (i < size) {
            int i5 = i + 1;
            byte[] bArr3 = (byte[]) arrayList.get(i);
            ArraysKt.q(bArr3, bArr2, length, 0, 0, 12);
            length += bArr3.length;
            i = i5;
        }
        return StringsKt.p(bArr2);
    }

    public static void b(WebService webService, String str, String str2) {
        if (str2.length() == 0) {
            OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), str.concat(": <empty>"));
            return;
        }
        int length = (str2.length() + 349) / 350;
        int i = 0;
        int i2 = 1;
        while (i < str2.length()) {
            int iMin = Math.min(i + 350, str2.length());
            String strSubstring = str2.substring(i, iMin);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" chunk ");
            sb.append(i2);
            sb.append("/");
            sb.append(length);
            OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("WebService"), l.p(sb, ": ", strSubstring));
            i2++;
            i = iMin;
        }
    }

    public final Object c(String str, String str2, Map map, ContinuationImpl continuationImpl) {
        return BuildersKt.f(WebServiceKt.a, new WebService$performCall$2(this, str, map, str2, null), continuationImpl);
    }
}
