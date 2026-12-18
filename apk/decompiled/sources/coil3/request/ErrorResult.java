package coil3.request;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/request/ErrorResult;", "Lcoil3/request/ImageResult;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ErrorResult implements ImageResult {
    public final Image a;
    public final ImageRequest b;
    public final Throwable c;

    public ErrorResult(Image image, ImageRequest imageRequest, Throwable th) {
        this.a = image;
        this.b = imageRequest;
        this.c = th;
    }

    @Override // coil3.request.ImageResult
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ImageRequest getB() {
        return this.b;
    }

    @Override // coil3.request.ImageResult
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Image getA() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorResult)) {
            return false;
        }
        ErrorResult errorResult = (ErrorResult) obj;
        return Intrinsics.a(this.a, errorResult.a) && Intrinsics.a(this.b, errorResult.b) && this.c.equals(errorResult.c);
    }

    public final int hashCode() {
        Image image = this.a;
        int iHashCode = image == null ? 0 : image.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ErrorResult(image=" + this.a + ", request=" + this.b + ", throwable=" + this.c + ')';
    }
}
