package androidx.appfunctions;

import android.os.Parcelable;
import androidx.appfunctions.metadata.AppFunctionAllOfTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionArrayTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBooleanTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBytesTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionDataTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionDoubleTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionFloatTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionIntTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionLongTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionObjectTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionOneOfTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionParameterMetadata;
import androidx.appfunctions.metadata.AppFunctionParcelableTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionReferenceTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionResponseMetadata;
import androidx.appfunctions.metadata.AppFunctionStringTypeMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.y5;
import defpackage.yb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/appfunctions/AppFunctionDataSpec;", "", "ObjectSpec", "ParametersSpec", "Companion", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public abstract class AppFunctionDataSpec {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/AppFunctionDataSpec$Companion;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static AppFunctionDataSpec a(AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata, AppFunctionComponentsMetadata appFunctionComponentsMetadata) {
            return new ObjectSpec(appFunctionObjectTypeMetadata, appFunctionComponentsMetadata);
        }

        public static AppFunctionDataSpec b(AppFunctionResponseMetadata appFunctionResponseMetadata, AppFunctionComponentsMetadata appFunctionComponentsMetadata) {
            appFunctionResponseMetadata.getClass();
            appFunctionComponentsMetadata.getClass();
            return new ObjectSpec(new AppFunctionObjectTypeMetadata(MapsKt.f(new Pair("androidAppfunctionsReturnValue", appFunctionResponseMetadata.a)), CollectionsKt.G("androidAppfunctionsReturnValue"), null, false, ""), appFunctionComponentsMetadata);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/AppFunctionDataSpec$ObjectSpec;", "Landroidx/appfunctions/AppFunctionDataSpec;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ObjectSpec extends AppFunctionDataSpec {
        public final AppFunctionObjectTypeMetadata a;
        public final AppFunctionComponentsMetadata b;

        public ObjectSpec(AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata, AppFunctionComponentsMetadata appFunctionComponentsMetadata) {
            appFunctionObjectTypeMetadata.getClass();
            appFunctionComponentsMetadata.getClass();
            this.a = appFunctionObjectTypeMetadata;
            this.b = appFunctionComponentsMetadata;
        }

        @Override // androidx.appfunctions.AppFunctionDataSpec
        /* JADX INFO: renamed from: b, reason: from getter */
        public final AppFunctionComponentsMetadata getB() {
            return this.b;
        }

        @Override // androidx.appfunctions.AppFunctionDataSpec
        public final AppFunctionDataTypeMetadata c(String str) {
            str.getClass();
            return (AppFunctionDataTypeMetadata) this.a.c.get(str);
        }

        @Override // androidx.appfunctions.AppFunctionDataSpec
        public final String d() {
            String str = this.a.e;
            return str == null ? "" : str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ObjectSpec)) {
                return false;
            }
            return Intrinsics.a(this.a, ((ObjectSpec) obj).a);
        }

        @Override // androidx.appfunctions.AppFunctionDataSpec
        public final boolean g(String str) {
            str.getClass();
            AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata = this.a;
            boolean zContains = appFunctionObjectTypeMetadata.d.contains(str);
            AppFunctionDataTypeMetadata appFunctionDataTypeMetadata = (AppFunctionDataTypeMetadata) appFunctionObjectTypeMetadata.c.get(str);
            return zContains && !(appFunctionDataTypeMetadata != null ? appFunctionDataTypeMetadata.a : true);
        }

        public final int hashCode() {
            return Objects.hash(this.a);
        }

        public final String toString() {
            return "ObjectSpec(objectTypeMetadata=" + this.a + ", componentMetadata=" + this.b + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/AppFunctionDataSpec$ParametersSpec;", "Landroidx/appfunctions/AppFunctionDataSpec;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final /* data */ class ParametersSpec extends AppFunctionDataSpec {
        public final List a;
        public final AppFunctionComponentsMetadata b;

        public ParametersSpec(List list, AppFunctionComponentsMetadata appFunctionComponentsMetadata) {
            list.getClass();
            appFunctionComponentsMetadata.getClass();
            this.a = list;
            this.b = appFunctionComponentsMetadata;
        }

        @Override // androidx.appfunctions.AppFunctionDataSpec
        /* JADX INFO: renamed from: b, reason: from getter */
        public final AppFunctionComponentsMetadata getB() {
            return this.b;
        }

        @Override // androidx.appfunctions.AppFunctionDataSpec
        public final AppFunctionDataTypeMetadata c(String str) {
            Object next;
            str.getClass();
            Iterator it = this.a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.a(((AppFunctionParameterMetadata) next).a, str));
            AppFunctionParameterMetadata appFunctionParameterMetadata = (AppFunctionParameterMetadata) next;
            if (appFunctionParameterMetadata != null) {
                return appFunctionParameterMetadata.c;
            }
            return null;
        }

        @Override // androidx.appfunctions.AppFunctionDataSpec
        public final String d() {
            return "";
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParametersSpec)) {
                return false;
            }
            return Intrinsics.a(this.a, ((ParametersSpec) obj).a);
        }

        @Override // androidx.appfunctions.AppFunctionDataSpec
        public final boolean g(String str) {
            Object obj;
            Object next;
            str.getClass();
            List list = this.a;
            Iterator it = list.iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.a(((AppFunctionParameterMetadata) next).a, str));
            AppFunctionParameterMetadata appFunctionParameterMetadata = (AppFunctionParameterMetadata) next;
            boolean z = appFunctionParameterMetadata != null ? appFunctionParameterMetadata.b : false;
            for (Object obj2 : list) {
                if (Intrinsics.a(((AppFunctionParameterMetadata) obj2).a, str)) {
                    obj = obj2;
                    break;
                }
            }
            AppFunctionParameterMetadata appFunctionParameterMetadata2 = (AppFunctionParameterMetadata) obj;
            return z && !(appFunctionParameterMetadata2 != null ? appFunctionParameterMetadata2.c.a : true);
        }

        public final int hashCode() {
            return Objects.hash(this.a);
        }

        public final String toString() {
            return "ParametersSpec(parameterMetadataList=" + this.a + ", componentMetadata=" + this.b + ')';
        }
    }

    public static boolean a(AppFunctionDataTypeMetadata appFunctionDataTypeMetadata, Class cls, boolean z) {
        appFunctionDataTypeMetadata.getClass();
        cls.getClass();
        if (appFunctionDataTypeMetadata instanceof AppFunctionIntTypeMetadata) {
            if (!z && cls.equals(Integer.TYPE)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionLongTypeMetadata) {
            if (!z && cls.equals(Long.TYPE)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionFloatTypeMetadata) {
            if (!z && cls.equals(Float.TYPE)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionDoubleTypeMetadata) {
            if (!z && cls.equals(Double.TYPE)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionBooleanTypeMetadata) {
            if (!z && cls.equals(Boolean.TYPE)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionStringTypeMetadata) {
            if (!z && cls.equals(String.class)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionBytesTypeMetadata) {
            if (z && cls.equals(Byte.TYPE)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionParcelableTypeMetadata) {
            if (!z && Parcelable.class.isAssignableFrom(cls) && cls.getName().equals(((AppFunctionParcelableTypeMetadata) appFunctionDataTypeMetadata).c)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionArrayTypeMetadata) {
            if (z && a(((AppFunctionArrayTypeMetadata) appFunctionDataTypeMetadata).c, cls, false)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionObjectTypeMetadata) {
            if (!z && cls.equals(AppFunctionData.class)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionAllOfTypeMetadata) {
            if (!z && cls.equals(AppFunctionData.class)) {
                return true;
            }
        } else if (appFunctionDataTypeMetadata instanceof AppFunctionReferenceTypeMetadata) {
            if (!z && cls.equals(AppFunctionData.class)) {
                return true;
            }
        } else {
            if (!(appFunctionDataTypeMetadata instanceof AppFunctionOneOfTypeMetadata)) {
                yb.j(appFunctionDataTypeMetadata.getClass(), "Unexpected data type ");
                return false;
            }
            if (!z && cls.equals(AppFunctionData.class)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public abstract AppFunctionComponentsMetadata getB();

    public abstract AppFunctionDataTypeMetadata c(String str);

    public abstract String d();

    public final AppFunctionDataSpec e(AppFunctionDataTypeMetadata appFunctionDataTypeMetadata, String str) {
        boolean zA;
        if (appFunctionDataTypeMetadata instanceof AppFunctionArrayTypeMetadata) {
            return e(((AppFunctionArrayTypeMetadata) appFunctionDataTypeMetadata).c, str);
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionObjectTypeMetadata) {
            return new ObjectSpec((AppFunctionObjectTypeMetadata) appFunctionDataTypeMetadata, getB());
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionReferenceTypeMetadata) {
            Map map = getB().a;
            String str2 = ((AppFunctionReferenceTypeMetadata) appFunctionDataTypeMetadata).c;
            AppFunctionDataTypeMetadata appFunctionDataTypeMetadata2 = (AppFunctionDataTypeMetadata) map.get(str2);
            if (appFunctionDataTypeMetadata2 != null) {
                return e(appFunctionDataTypeMetadata2, str);
            }
            j.m(l.j("Unable to resolve data type for ", str2));
            return null;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionAllOfTypeMetadata) {
            return new ObjectSpec(((AppFunctionAllOfTypeMetadata) appFunctionDataTypeMetadata).a(getB()), getB());
        }
        if (!(appFunctionDataTypeMetadata instanceof AppFunctionOneOfTypeMetadata)) {
            j.k(appFunctionDataTypeMetadata, "Unexpected data type ");
            return null;
        }
        ArrayList arrayList = ((AppFunctionOneOfTypeMetadata) appFunctionDataTypeMetadata).c;
        int size = arrayList.size();
        boolean z = false;
        Object obj = null;
        int i = 0;
        while (true) {
            if (i >= size) {
                if (!z) {
                    break;
                }
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            AppFunctionDataTypeMetadata appFunctionDataTypeMetadata3 = (AppFunctionDataTypeMetadata) obj2;
            if (appFunctionDataTypeMetadata3 instanceof AppFunctionObjectTypeMetadata) {
                zA = Intrinsics.a(((AppFunctionObjectTypeMetadata) appFunctionDataTypeMetadata3).e, str);
            } else if (appFunctionDataTypeMetadata3 instanceof AppFunctionReferenceTypeMetadata) {
                zA = Intrinsics.a(((AppFunctionReferenceTypeMetadata) appFunctionDataTypeMetadata3).c, str);
            } else {
                if (!(appFunctionDataTypeMetadata3 instanceof AppFunctionAllOfTypeMetadata)) {
                    y5.o(appFunctionDataTypeMetadata3, " for one of type", "Unexpected data type ");
                    return null;
                }
                zA = Intrinsics.a(((AppFunctionAllOfTypeMetadata) appFunctionDataTypeMetadata3).d, str);
            }
            if (zA) {
                if (!z) {
                    z = true;
                    obj = obj2;
                }
            }
            obj = null;
            break;
        }
        AppFunctionDataTypeMetadata appFunctionDataTypeMetadata4 = (AppFunctionDataTypeMetadata) obj;
        if (appFunctionDataTypeMetadata4 != null) {
            return e(appFunctionDataTypeMetadata4, str);
        }
        j.x(str.concat(" does not match any of the oneOf types"));
        return null;
    }

    public final AppFunctionDataSpec f(String str, String str2) {
        str.getClass();
        AppFunctionDataTypeMetadata appFunctionDataTypeMetadataC = c(str);
        if (appFunctionDataTypeMetadataC != null) {
            return e(appFunctionDataTypeMetadataC, str2);
        }
        j.x(l.k("Value associated with ", str, " is not an object"));
        return null;
    }

    public abstract boolean g(String str);

    public final void h(AppFunctionDataTypeMetadata appFunctionDataTypeMetadata, String str, Object obj) {
        if (obj == null && g(str)) {
            j.v(l.k("\"", str, "\" cannot be set to a null value."));
            return;
        }
        if (obj == null) {
            return;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionIntTypeMetadata) {
            Set set = ((AppFunctionIntTypeMetadata) appFunctionDataTypeMetadata).c;
            if (set == null || CollectionsKt.p(set, obj)) {
                return;
            }
            j.r("Invalid value for \"", str, "\" got \"", obj, "\", expecting one of ", set);
            return;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionStringTypeMetadata) {
            Set set2 = ((AppFunctionStringTypeMetadata) appFunctionDataTypeMetadata).c;
            if (set2 == null || CollectionsKt.p(set2, obj)) {
                return;
            }
            j.r("Invalid value for \"", str, "\" got \"", obj, "\", expecting one of ", set2);
            return;
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionArrayTypeMetadata) {
            AppFunctionDataTypeMetadata appFunctionDataTypeMetadata2 = ((AppFunctionArrayTypeMetadata) appFunctionDataTypeMetadata).c;
            if (appFunctionDataTypeMetadata2 instanceof AppFunctionIntTypeMetadata) {
                int[] iArr = obj instanceof int[] ? (int[]) obj : null;
                if (iArr == null) {
                    iArr = new int[0];
                }
                for (int i : iArr) {
                    h(appFunctionDataTypeMetadata2, str, Integer.valueOf(i));
                }
                return;
            }
            if (appFunctionDataTypeMetadata2 instanceof AppFunctionStringTypeMetadata) {
                List list = obj instanceof List ? (List) obj : null;
                if (list == null) {
                    list = EmptyList.f;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    h(appFunctionDataTypeMetadata2, str, (String) it.next());
                }
            }
        }
    }

    public final void i(String str, Class cls, boolean z, Object obj) {
        String str2;
        str.getClass();
        cls.getClass();
        AppFunctionDataTypeMetadata appFunctionDataTypeMetadataC = c(str);
        if (appFunctionDataTypeMetadataC == null) {
            j.x("No value should be set at ".concat(str));
            return;
        }
        if (a(appFunctionDataTypeMetadataC, cls, z)) {
            h(appFunctionDataTypeMetadataC, str, obj);
            return;
        }
        if (z) {
            str2 = "Unexpected read for " + str + ": expecting collection of " + cls + ", the actual value should be " + appFunctionDataTypeMetadataC;
        } else {
            str2 = "Unexpected read for " + str + ": expecting " + cls + ", the actual value should be " + appFunctionDataTypeMetadataC;
        }
        j.v(str2);
    }

    public final void j(String str, Class cls, boolean z, Object obj) {
        String str2;
        str.getClass();
        cls.getClass();
        obj.getClass();
        AppFunctionDataTypeMetadata appFunctionDataTypeMetadataC = c(str);
        if (appFunctionDataTypeMetadataC == null) {
            j.x("No value should be set at ".concat(str));
            return;
        }
        if (a(appFunctionDataTypeMetadataC, cls, z)) {
            h(appFunctionDataTypeMetadataC, str, obj);
            return;
        }
        if (z) {
            str2 = "Invalid value for " + str + ": got collection of " + cls + ", expecting a value matching " + appFunctionDataTypeMetadataC;
        } else {
            str2 = "Invalid value for " + str + ": got " + cls + ", expecting a value matching " + appFunctionDataTypeMetadataC;
        }
        j.v(str2);
    }
}
