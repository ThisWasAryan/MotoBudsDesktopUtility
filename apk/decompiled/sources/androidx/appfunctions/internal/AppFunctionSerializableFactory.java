package androidx.appfunctions.internal;

import android.app.appsearch.GenericDocument;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appfunctions.AppFunctionData;
import androidx.appfunctions.AppFunctionDataSpec;
import androidx.appfunctions.metadata.AppFunctionAllOfTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionDataTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionObjectTypeMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bg\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Landroidx/appfunctions/internal/AppFunctionSerializableFactory;", "", "T", "TypeParameter", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RequiresApi
@RestrictTo
public interface AppFunctionSerializableFactory<T> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0004\u0003\u0004\u0005\u0006\u0082\u0001\u0004\u0007\b\t\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter;", "T", "", "PrimitiveTypeParameter", "PrimitiveListTypeParameter", "SerializableTypeParameter", "SerializableListTypeParameter", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter$PrimitiveListTypeParameter;", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter$PrimitiveTypeParameter;", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter$SerializableListTypeParameter;", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter$SerializableTypeParameter;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public interface TypeParameter<T> {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u000e\b\u0003\u0010\u0003*\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0012\u0004\u0012\u00028\u00030\u0004¨\u0006\u0005"}, d2 = {"Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter$PrimitiveListTypeParameter;", "I", "", "T", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static final /* data */ class PrimitiveListTypeParameter<I, T extends List<?>> implements TypeParameter<T> {
            @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory.TypeParameter
            public final void a(AppFunctionData.Builder builder, Object obj) {
                List list = (List) obj;
                if (list == null) {
                    return;
                }
                if (String.class.equals(String.class)) {
                    builder.k("value", list);
                } else {
                    h9.k(String.class, "Unsupported item type for primitive list: ");
                }
            }

            @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory.TypeParameter
            public final Object b(AppFunctionData appFunctionData) {
                if (String.class.equals(String.class)) {
                    return appFunctionData.p("value");
                }
                h9.k(String.class, "Unsupported item type for primitive list: ");
                return null;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof PrimitiveListTypeParameter) && String.class.equals(String.class);
            }

            public final int hashCode() {
                return String.class.hashCode();
            }

            public final String toString() {
                return "PrimitiveListTypeParameter(itemClazz=" + String.class + ')';
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter$PrimitiveTypeParameter;", "T", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static final /* data */ class PrimitiveTypeParameter<T> implements TypeParameter<T> {
            public final Class a;

            public PrimitiveTypeParameter(Class cls) {
                cls.getClass();
                this.a = cls;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory.TypeParameter
            public final void a(AppFunctionData.Builder builder, Object obj) {
                GenericDocument.Builder builder2 = builder.c;
                AppFunctionDataSpec appFunctionDataSpec = builder.b;
                if (obj == null) {
                    return;
                }
                Class cls = Integer.TYPE;
                Class cls2 = this.a;
                if (Intrinsics.a(cls2, cls)) {
                    builder.g(((Integer) obj).intValue(), "value");
                    return;
                }
                Class cls3 = Long.TYPE;
                if (Intrinsics.a(cls2, cls3)) {
                    builder.i(((Long) obj).longValue(), "value");
                    return;
                }
                Class cls4 = Float.TYPE;
                if (Intrinsics.a(cls2, cls4)) {
                    Float f = (Float) obj;
                    float fFloatValue = f.floatValue();
                    if (appFunctionDataSpec != null) {
                        appFunctionDataSpec.j("value", cls4, false, f);
                    }
                    builder2.setPropertyDouble("value", fFloatValue);
                    return;
                }
                Class cls5 = Double.TYPE;
                if (Intrinsics.a(cls2, cls5)) {
                    builder.e("value", ((Double) obj).doubleValue());
                    return;
                }
                Class cls6 = Boolean.TYPE;
                if (Intrinsics.a(cls2, cls6)) {
                    builder.d("value", ((Boolean) obj).booleanValue());
                    return;
                }
                if (Intrinsics.a(cls2, String.class)) {
                    builder.j("value", (String) obj);
                    return;
                }
                if (Intrinsics.a(cls2, int[].class)) {
                    builder.h("value", (int[]) obj);
                    return;
                }
                if (Intrinsics.a(cls2, long[].class)) {
                    long[] jArr = (long[]) obj;
                    if (appFunctionDataSpec != null) {
                        appFunctionDataSpec.j("value", cls3, true, jArr);
                    }
                    builder2.setPropertyLong("value", Arrays.copyOf(jArr, jArr.length));
                    return;
                }
                if (Intrinsics.a(cls2, float[].class)) {
                    builder.f("value", (float[]) obj);
                    return;
                }
                if (Intrinsics.a(cls2, double[].class)) {
                    double[] dArr = (double[]) obj;
                    if (appFunctionDataSpec != null) {
                        appFunctionDataSpec.j("value", cls5, true, dArr);
                    }
                    builder2.setPropertyDouble("value", Arrays.copyOf(dArr, dArr.length));
                    return;
                }
                if (Intrinsics.a(cls2, boolean[].class)) {
                    boolean[] zArr = (boolean[]) obj;
                    if (appFunctionDataSpec != null) {
                        appFunctionDataSpec.j("value", cls6, true, zArr);
                    }
                    builder2.setPropertyBoolean("value", Arrays.copyOf(zArr, zArr.length));
                    return;
                }
                if (!Intrinsics.a(cls2, byte[].class)) {
                    h9.k(cls2, "Unsupported primitive type: ");
                    return;
                }
                byte[] bArr = (byte[]) obj;
                if (appFunctionDataSpec != null) {
                    appFunctionDataSpec.j("value", Byte.TYPE, true, bArr);
                }
                builder2.setPropertyBytes("value", bArr);
            }

            @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory.TypeParameter
            public final Object b(AppFunctionData appFunctionData) {
                Class cls = Integer.TYPE;
                Class cls2 = this.a;
                if (Intrinsics.a(cls2, cls)) {
                    Integer numL = appFunctionData.l("value");
                    return Integer.valueOf(numL != null ? numL.intValue() : 0);
                }
                if (Intrinsics.a(cls2, Long.TYPE)) {
                    Long lN = appFunctionData.n("value");
                    return Long.valueOf(lN != null ? lN.longValue() : 0L);
                }
                if (Intrinsics.a(cls2, Float.TYPE)) {
                    Float fJ = appFunctionData.j("value");
                    return Float.valueOf(fJ != null ? fJ.floatValue() : 0.0f);
                }
                if (Intrinsics.a(cls2, Double.TYPE)) {
                    Double dH = appFunctionData.h("value");
                    return Double.valueOf(dH != null ? dH.doubleValue() : 0.0d);
                }
                if (Intrinsics.a(cls2, Boolean.TYPE)) {
                    Boolean boolE = appFunctionData.e("value");
                    return Boolean.valueOf(boolE != null ? boolE.booleanValue() : false);
                }
                if (Intrinsics.a(cls2, String.class)) {
                    return appFunctionData.q("value");
                }
                if (Intrinsics.a(cls2, int[].class)) {
                    return appFunctionData.k("value");
                }
                if (Intrinsics.a(cls2, long[].class)) {
                    return appFunctionData.m("value");
                }
                if (Intrinsics.a(cls2, float[].class)) {
                    return appFunctionData.i("value");
                }
                if (Intrinsics.a(cls2, double[].class)) {
                    return appFunctionData.g("value");
                }
                if (Intrinsics.a(cls2, boolean[].class)) {
                    return appFunctionData.d("value");
                }
                if (Intrinsics.a(cls2, byte[].class)) {
                    return appFunctionData.f("value");
                }
                h9.k(cls2, "Unsupported primitive type: ");
                return null;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof PrimitiveTypeParameter) && Intrinsics.a(this.a, ((PrimitiveTypeParameter) obj).a);
            }

            public final int hashCode() {
                return this.a.hashCode();
            }

            public final String toString() {
                return "PrimitiveTypeParameter(clazz=" + this.a + ')';
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\u000e\b\u0003\u0010\u0004*\b\u0012\u0002\b\u0003\u0018\u00010\u00032\b\u0012\u0004\u0012\u00028\u00030\u0005¨\u0006\u0006"}, d2 = {"Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter$SerializableListTypeParameter;", "", "I", "", "T", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public static final /* data */ class SerializableListTypeParameter<I, T extends List<?>> implements TypeParameter<T> {
            public final Class a;
            public final AppFunctionSerializableFactory b;

            public SerializableListTypeParameter(Class cls, AppFunctionSerializableFactory appFunctionSerializableFactory) {
                this.a = cls;
                this.b = appFunctionSerializableFactory;
            }

            @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory.TypeParameter
            public final void a(AppFunctionData.Builder builder, Object obj) {
                List list = (List) obj;
                if (list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
                for (T t : list) {
                    t.getClass();
                    arrayList.add(this.b.toAppFunctionData(t));
                }
                builder.c("value", arrayList);
            }

            @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory.TypeParameter
            public final Object b(AppFunctionData appFunctionData) {
                ArrayList arrayListC = appFunctionData.c("value");
                if (arrayListC == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(CollectionsKt.o(arrayListC, 10));
                int size = arrayListC.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListC.get(i);
                    i++;
                    arrayList.add(this.b.fromAppFunctionData((AppFunctionData) obj));
                }
                return arrayList;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SerializableListTypeParameter)) {
                    return false;
                }
                SerializableListTypeParameter serializableListTypeParameter = (SerializableListTypeParameter) obj;
                return this.a.equals(serializableListTypeParameter.a) && this.b.equals(serializableListTypeParameter.b);
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.a.hashCode() * 31);
            }

            public final String toString() {
                return "SerializableListTypeParameter(itemClazz=" + this.a + ", serializableFactory=" + this.b + ')';
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\n\b\u0003\u0010\u0003*\u0004\u0018\u00018\u00022\b\u0012\u0004\u0012\u00028\u00030\u0004¨\u0006\u0005"}, d2 = {"Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter$SerializableTypeParameter;", "", "I", "T", "Landroidx/appfunctions/internal/AppFunctionSerializableFactory$TypeParameter;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static final /* data */ class SerializableTypeParameter<I, T extends I> implements TypeParameter<T> {
            public final Class a;
            public final AppFunctionSerializableFactory b;

            public SerializableTypeParameter(Class cls, AppFunctionSerializableFactory appFunctionSerializableFactory) {
                this.a = cls;
                this.b = appFunctionSerializableFactory;
            }

            @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory.TypeParameter
            public final void a(AppFunctionData.Builder builder, Object obj) {
                if (obj == null) {
                    return;
                }
                builder.b(this.b.toAppFunctionData(obj), "value");
            }

            @Override // androidx.appfunctions.internal.AppFunctionSerializableFactory.TypeParameter
            public final Object b(AppFunctionData appFunctionData) {
                AppFunctionData appFunctionDataB = appFunctionData.b("value");
                if (appFunctionDataB != null) {
                    return this.b.fromAppFunctionData(appFunctionDataB);
                }
                return null;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SerializableTypeParameter)) {
                    return false;
                }
                SerializableTypeParameter serializableTypeParameter = (SerializableTypeParameter) obj;
                return this.a.equals(serializableTypeParameter.a) && this.b.equals(serializableTypeParameter.b);
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.a.hashCode() * 31);
            }

            public final String toString() {
                return "SerializableTypeParameter(clazz=" + this.a + ", serializableFactory=" + this.b + ')';
            }
        }

        void a(AppFunctionData.Builder builder, Object obj);

        Object b(AppFunctionData appFunctionData);
    }

    static AppFunctionComponentsMetadata a() {
        AppFunctionComponentsMetadata componentsMetadata;
        AppFunctionInventory appFunctionInventory = (AppFunctionInventory) Dependencies.d.getValue();
        return (appFunctionInventory == null || (componentsMetadata = appFunctionInventory.getA()) == null) ? new AppFunctionComponentsMetadata() : componentsMetadata;
    }

    Object fromAppFunctionData(AppFunctionData appFunctionData);

    default AppFunctionData.Builder getAppFunctionDataBuilder(String str) {
        str.getClass();
        AppFunctionComponentsMetadata appFunctionComponentsMetadataA = a();
        AppFunctionDataTypeMetadata appFunctionDataTypeMetadata = (AppFunctionDataTypeMetadata) appFunctionComponentsMetadataA.a.get(str);
        if (appFunctionDataTypeMetadata == null) {
            return new AppFunctionData.Builder(str);
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionObjectTypeMetadata) {
            return new AppFunctionData.Builder(AppFunctionDataSpec.Companion.a((AppFunctionObjectTypeMetadata) appFunctionDataTypeMetadata, appFunctionComponentsMetadataA));
        }
        if (appFunctionDataTypeMetadata instanceof AppFunctionAllOfTypeMetadata) {
            return new AppFunctionData.Builder(AppFunctionDataSpec.Companion.a(((AppFunctionAllOfTypeMetadata) appFunctionDataTypeMetadata).a(appFunctionComponentsMetadataA), appFunctionComponentsMetadataA));
        }
        h9.m("Unable to serialize ", str, " with ", appFunctionDataTypeMetadata);
        return null;
    }

    default AppFunctionData getAppFunctionDataWithSpec(AppFunctionData appFunctionData, String str) {
        appFunctionData.getClass();
        str.getClass();
        AppFunctionComponentsMetadata appFunctionComponentsMetadataA = a();
        Object obj = appFunctionComponentsMetadataA.a.get(str);
        AppFunctionObjectTypeMetadata appFunctionObjectTypeMetadata = obj instanceof AppFunctionObjectTypeMetadata ? (AppFunctionObjectTypeMetadata) obj : null;
        return appFunctionObjectTypeMetadata == null ? appFunctionData : new AppFunctionData(AppFunctionDataSpec.Companion.a(appFunctionObjectTypeMetadata, appFunctionComponentsMetadataA), appFunctionData.b, appFunctionData.c);
    }

    AppFunctionData toAppFunctionData(Object obj);
}
