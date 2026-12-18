package com.motorola.otalib.downloadservice;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.downloadservice.download.DownloadProcessor;
import com.motorola.otalib.downloadservice.download.policy.DownloadPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/otalib/downloadservice/DownloadService;", "", "Companion", "DLProcessor", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DownloadService {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/motorola/otalib/downloadservice/DownloadService$Companion;", "", "", "TAG", "Ljava/lang/String;", "clientCallBack", "Ljava/lang/Object;", "", "retryCount", "I", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/downloadservice/DownloadService$DLProcessor;", "Lcom/motorola/otalib/downloadservice/download/DownloadProcessor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public final class DLProcessor implements DownloadProcessor {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[DownloadPolicy.DownloadingChoices.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                DownloadPolicy.DownloadingChoices[] downloadingChoicesArr = DownloadPolicy.DownloadingChoices.f;
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                DownloadPolicy.DownloadingChoices[] downloadingChoicesArr2 = DownloadPolicy.DownloadingChoices.f;
                iArr[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                DownloadPolicy.DownloadingChoices[] downloadingChoicesArr3 = DownloadPolicy.DownloadingChoices.f;
                iArr[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                DownloadPolicy.DownloadingChoices[] downloadingChoicesArr4 = DownloadPolicy.DownloadingChoices.f;
                iArr[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }
}
