package androidx.appfunctions.metadata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionPackageMetadata;", "", "Companion", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class AppFunctionPackageMetadata {
    public final String a;
    public final List b;
    public final AppFunctionComponentsMetadata c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionPackageMetadata$Companion;", "", "", "APP_METADATA_XML_PROPERTY", "Ljava/lang/String;", "APP_METADATA_ATTRIBUTE_NAMESPACE", "APP_METADATA_APPFUNCTIONS_LIBRARY_ATTRIBUTE_NAMESPACE", "DISPLAY_DESCRIPTION_ATTRIBUTE_NAME", "DESCRIPTION_ATTRIBUTE_NAME", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public AppFunctionPackageMetadata(String str, AppFunctionComponentsMetadata appFunctionComponentsMetadata) {
        appFunctionComponentsMetadata.getClass();
        this.a = str;
        this.b = EmptyList.f;
        this.c = appFunctionComponentsMetadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AppFunctionPackageMetadata.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        AppFunctionPackageMetadata appFunctionPackageMetadata = (AppFunctionPackageMetadata) obj;
        return Intrinsics.a(this.a, appFunctionPackageMetadata.a) && Intrinsics.a(this.b, appFunctionPackageMetadata.b) && Intrinsics.a(this.c, appFunctionPackageMetadata.c);
    }

    public final int hashCode() {
        return Objects.hashCode(this.c.a) + l.f(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AppFunctionPackageMetadata(packageName='" + this.a + "', appFunctions=" + this.b + ", components=" + this.c + ')';
    }
}
