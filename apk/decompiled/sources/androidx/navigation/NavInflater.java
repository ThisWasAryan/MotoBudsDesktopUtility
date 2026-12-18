package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.os.BundleKt;
import androidx.navigation.internal.NavDestinationImpl;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import defpackage.oa;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/navigation/NavInflater;", "", "Companion", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NavInflater {
    public static final ThreadLocal c = new ThreadLocal();
    public final Context a;
    public final NavigatorProvider b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0087T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/navigation/NavInflater$Companion;", "", "", "TAG_ARGUMENT", "Ljava/lang/String;", "TAG_DEEP_LINK", "TAG_ACTION", "TAG_INCLUDE", "APPLICATION_ID_PLACEHOLDER", "Ljava/lang/ThreadLocal;", "Landroid/util/TypedValue;", "sTmpValue", "Ljava/lang/ThreadLocal;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static NavType a(TypedValue typedValue, NavType navType, NavType navType2, String str, String str2) throws XmlPullParserException {
            if (navType == null || navType == navType2) {
                return navType == null ? navType2 : navType;
            }
            StringBuilder sbT = l.t("Type is ", str, " but found ", str2, ": ");
            sbT.append(typedValue.data);
            throw new XmlPullParserException(sbT.toString());
        }
    }

    public NavInflater(Context context, NavigatorProvider navigatorProvider) {
        navigatorProvider.getClass();
        this.a = context;
        this.b = navigatorProvider;
    }

    /* JADX WARN: Code duplicated, block: B:190:0x0335  */
    /* JADX WARN: Code duplicated, block: B:192:0x033f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0352  */
    /* JADX WARN: Code duplicated, block: B:195:0x0363  */
    /* JADX WARN: Code duplicated, block: B:197:0x0367  */
    /* JADX WARN: Code duplicated, block: B:198:0x0371  */
    /* JADX WARN: Code duplicated, block: B:200:0x0375  */
    /* JADX WARN: Code duplicated, block: B:201:0x037f  */
    /* JADX WARN: Code duplicated, block: B:203:0x0383  */
    /* JADX WARN: Code duplicated, block: B:204:0x038d  */
    public static NavArgument c(TypedArray typedArray, Resources resources, int i) throws XmlPullParserException {
        BoolArrayNavType boolArrayNavType;
        LongArrayNavType longArrayNavType;
        IntArrayNavType intArrayNavType;
        NavType navTypeA;
        LongNavType longNavType;
        Object objG;
        NavType serializableType;
        Class<?> componentType;
        NavType navType;
        NavArgument.Builder builder = new NavArgument.Builder();
        builder.b = typedArray.getBoolean(3, false);
        ThreadLocal threadLocal = c;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(2);
        NavType navTypeA2 = NavType.c;
        FloatArrayNavType floatArrayNavType = NavType.j;
        StringArrayNavType stringArrayNavType = NavType.p;
        BoolArrayNavType boolArrayNavType2 = NavType.m;
        LongArrayNavType longArrayNavType2 = NavType.g;
        IntArrayNavType intArrayNavType2 = NavType.d;
        LongNavType longNavType2 = NavType.f;
        BoolNavType boolNavType = NavType.l;
        StringNavType stringNavType = NavType.o;
        NavType navType2 = NavType.i;
        IntNavType intNavType = NavType.b;
        if (string != null) {
            boolArrayNavType = boolArrayNavType2;
            String resourcePackageName = resources.getResourcePackageName(i);
            longArrayNavType = longArrayNavType2;
            if ("integer".equals(string)) {
                intArrayNavType = intArrayNavType2;
                navTypeA = intNavType;
            } else {
                intArrayNavType = intArrayNavType2;
                if ("integer[]".equals(string)) {
                    navTypeA = intArrayNavType;
                } else if ("List<Int>".equals(string)) {
                    navTypeA = NavType.e;
                } else if ("long".equals(string)) {
                    navTypeA = longNavType2;
                } else if ("long[]".equals(string)) {
                    navTypeA = longArrayNavType;
                } else if ("List<Long>".equals(string)) {
                    navTypeA = NavType.h;
                } else if ("boolean".equals(string)) {
                    navTypeA = boolNavType;
                } else if ("boolean[]".equals(string)) {
                    navTypeA = boolArrayNavType;
                } else if ("List<Boolean>".equals(string)) {
                    navTypeA = NavType.n;
                } else if ("string".equals(string)) {
                    navTypeA = stringNavType;
                } else if ("string[]".equals(string)) {
                    navTypeA = stringArrayNavType;
                } else if ("List<String>".equals(string)) {
                    navTypeA = NavType.q;
                } else if ("float".equals(string)) {
                    navTypeA = navType2;
                } else if ("float[]".equals(string)) {
                    navTypeA = floatArrayNavType;
                } else {
                    navTypeA = "List<Float>".equals(string) ? NavType.k : null;
                }
            }
            if (navTypeA == null) {
                if ("reference".equals(string)) {
                    builder = builder;
                    longNavType2 = longNavType2;
                    navTypeA = navTypeA2;
                } else if (string.length() == 0) {
                    navTypeA = stringNavType;
                } else {
                    try {
                        builder = builder;
                        String strConcat = (!StringsKt.S(string, ".", false) || resourcePackageName == null) ? string : resourcePackageName.concat(string);
                        boolean zT = StringsKt.t(string, "[]", false);
                        if (zT) {
                            strConcat = strConcat.substring(0, strConcat.length() - 2);
                        }
                        navTypeA = NavType.Companion.a(Class.forName(strConcat), zT);
                        if (navTypeA == null) {
                            throw new IllegalArgumentException(strConcat.concat(" is not Serializable or Parcelable.").toString());
                        }
                    } catch (ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            longNavType2 = longNavType2;
        } else {
            builder = builder;
            longNavType2 = longNavType2;
            boolArrayNavType = boolArrayNavType2;
            longArrayNavType = longArrayNavType2;
            intArrayNavType = intArrayNavType2;
            navTypeA = null;
        }
        if (typedArray.getValue(1, typedValue)) {
            int i2 = typedValue.resourceId;
            if (navTypeA != navTypeA2) {
                if (i2 != 0) {
                    if (navTypeA != null) {
                        StringBuilder sb = new StringBuilder("unsupported value '");
                        sb.append((Object) typedValue.string);
                        String strB = navTypeA.b();
                        sb.append("' for ");
                        sb.append(strB);
                        sb.append(". You must use a \"reference\" type to reference other resources.");
                        throw new XmlPullParserException(sb.toString());
                    }
                    objG = Integer.valueOf(i2);
                } else if (navTypeA == stringNavType) {
                    objG = typedArray.getString(1);
                } else {
                    int i3 = typedValue.type;
                    if (i3 == 3) {
                        String string2 = typedValue.string.toString();
                        if (navTypeA == null) {
                            string2.getClass();
                            try {
                                intNavType.g(string2);
                                navType = intNavType;
                                longNavType = longNavType2;
                            } catch (IllegalArgumentException unused) {
                                longNavType = longNavType2;
                                try {
                                    try {
                                        try {
                                            longNavType.g(string2);
                                            navType = longNavType;
                                        } catch (IllegalArgumentException unused2) {
                                            navType = stringNavType;
                                        }
                                    } catch (IllegalArgumentException unused3) {
                                        boolNavType.g(string2);
                                        navType = boolNavType;
                                    }
                                } catch (IllegalArgumentException unused4) {
                                    navType2.g(string2);
                                    navType = navType2;
                                }
                            }
                            navTypeA2 = navType;
                        } else {
                            longNavType = longNavType2;
                            navTypeA2 = navTypeA;
                        }
                        objG = navTypeA2.g(string2);
                    } else if (i3 == 4) {
                        navTypeA2 = Companion.a(typedValue, navTypeA, navType2, string, "float");
                        objG = Float.valueOf(typedValue.getFloat());
                    } else if (i3 == 5) {
                        navTypeA2 = Companion.a(typedValue, navTypeA, intNavType, string, "dimension");
                        objG = Integer.valueOf((int) typedValue.getDimension(resources.getDisplayMetrics()));
                    } else if (i3 == 18) {
                        navTypeA2 = Companion.a(typedValue, navTypeA, boolNavType, string, "boolean");
                        objG = Boolean.valueOf(typedValue.data != 0);
                    } else {
                        if (i3 < 16 || i3 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue.type);
                        }
                        if (navTypeA == navType2) {
                            navTypeA2 = Companion.a(typedValue, navTypeA, navType2, string, "float");
                            objG = Float.valueOf(typedValue.data);
                        } else {
                            navTypeA2 = Companion.a(typedValue, navTypeA, intNavType, string, "integer");
                            objG = Integer.valueOf(typedValue.data);
                        }
                    }
                }
                longNavType = longNavType2;
            } else if (i2 != 0) {
                objG = Integer.valueOf(i2);
            } else {
                if (typedValue.type != 16 || typedValue.data != 0) {
                    StringBuilder sb2 = new StringBuilder("unsupported value '");
                    sb2.append((Object) typedValue.string);
                    String strB2 = navTypeA.b();
                    sb2.append("' for ");
                    sb2.append(strB2);
                    sb2.append(". Must be a reference to a resource.");
                    throw new XmlPullParserException(sb2.toString());
                }
                objG = 0;
            }
            navTypeA2 = navTypeA;
            longNavType = longNavType2;
        } else {
            longNavType = longNavType2;
            navTypeA2 = navTypeA;
            objG = null;
        }
        NavArgument.Builder builder2 = builder;
        if (objG != null) {
            builder2.c = objG;
            builder2.d = true;
        }
        if (navTypeA2 != null) {
            builder2.a = navTypeA2;
        }
        NavType navType3 = builder2.a;
        if (navType3 == null) {
            Object obj = builder2.c;
            if (obj instanceof Integer) {
                navType2 = intNavType;
            } else if (obj instanceof int[]) {
                navType2 = intArrayNavType;
            } else if (obj instanceof Long) {
                navType2 = longNavType;
            } else if (obj instanceof long[]) {
                navType2 = longArrayNavType;
            } else if (!(obj instanceof Float)) {
                if (obj instanceof float[]) {
                    navType2 = floatArrayNavType;
                } else if (obj instanceof Boolean) {
                    navType2 = boolNavType;
                } else if (obj instanceof boolean[]) {
                    navType2 = boolArrayNavType;
                } else {
                    navType2 = ((obj instanceof String) || obj == null) ? stringNavType : null;
                }
            }
            if (navType2 != null) {
                serializableType = navType2;
            } else if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                serializableType = stringArrayNavType;
            } else {
                obj.getClass();
                if (obj.getClass().isArray()) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    componentType2.getClass();
                    if (Parcelable.class.isAssignableFrom(componentType2)) {
                        Class<?> componentType3 = obj.getClass().getComponentType();
                        componentType3.getClass();
                        serializableType = new NavType.ParcelableArrayType(componentType3);
                    } else if (obj.getClass().isArray()) {
                        componentType = obj.getClass().getComponentType();
                        componentType.getClass();
                        if (Serializable.class.isAssignableFrom(componentType)) {
                            Class<?> componentType4 = obj.getClass().getComponentType();
                            componentType4.getClass();
                            serializableType = new NavType.SerializableArrayType(componentType4);
                        } else if (obj instanceof Parcelable) {
                            serializableType = new NavType.ParcelableType(obj.getClass());
                        } else if (obj instanceof Enum) {
                            serializableType = new NavType.EnumType(obj.getClass());
                        } else {
                            if (obj instanceof Serializable) {
                                h9.s(obj.getClass().getName(), " is not supported for navigation arguments.", "Object of type ");
                                return null;
                            }
                            serializableType = new NavType.SerializableType(obj.getClass());
                        }
                    } else if (obj instanceof Parcelable) {
                        serializableType = new NavType.ParcelableType(obj.getClass());
                    } else if (obj instanceof Enum) {
                        serializableType = new NavType.EnumType(obj.getClass());
                    } else {
                        if (obj instanceof Serializable) {
                            h9.s(obj.getClass().getName(), " is not supported for navigation arguments.", "Object of type ");
                            return null;
                        }
                        serializableType = new NavType.SerializableType(obj.getClass());
                    }
                } else if (obj.getClass().isArray()) {
                    componentType = obj.getClass().getComponentType();
                    componentType.getClass();
                    if (Serializable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType5 = obj.getClass().getComponentType();
                        componentType5.getClass();
                        serializableType = new NavType.SerializableArrayType(componentType5);
                    } else if (obj instanceof Parcelable) {
                        serializableType = new NavType.ParcelableType(obj.getClass());
                    } else if (obj instanceof Enum) {
                        serializableType = new NavType.EnumType(obj.getClass());
                    } else {
                        if (obj instanceof Serializable) {
                            h9.s(obj.getClass().getName(), " is not supported for navigation arguments.", "Object of type ");
                            return null;
                        }
                        serializableType = new NavType.SerializableType(obj.getClass());
                    }
                } else if (obj instanceof Parcelable) {
                    serializableType = new NavType.ParcelableType(obj.getClass());
                } else if (obj instanceof Enum) {
                    serializableType = new NavType.EnumType(obj.getClass());
                } else {
                    if (obj instanceof Serializable) {
                        h9.s(obj.getClass().getName(), " is not supported for navigation arguments.", "Object of type ");
                        return null;
                    }
                    serializableType = new NavType.SerializableType(obj.getClass());
                }
            }
            navType3 = serializableType;
        }
        return new NavArgument(navType3, builder2.b, builder2.c, builder2.d);
    }

    public final NavDestination a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i) throws XmlPullParserException, IOException {
        int depth;
        Context context;
        NavDestinationImpl navDestinationImpl;
        int i2;
        int depth2;
        Object obj;
        int i3 = i;
        String name = xmlResourceParser.getName();
        name.getClass();
        NavDestination navDestinationA = this.b.b(name).a();
        Context context2 = this.a;
        navDestinationA.j(context2, attributeSet);
        NavDestinationImpl navDestinationImpl2 = navDestinationA.g;
        int i4 = 1;
        int depth3 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == i4 || ((depth = xmlResourceParser.getDepth()) < depth3 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth3) {
                String name2 = xmlResourceParser.getName();
                boolean zEquals = "argument".equals(name2);
                int[] iArr = androidx.navigation.common.R.styleable.b;
                if (zEquals) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
                    typedArrayObtainAttributes.getClass();
                    String string = typedArrayObtainAttributes.getString(0);
                    if (string == null) {
                        throw new XmlPullParserException("Arguments must have a name");
                    }
                    NavArgument navArgumentC = c(typedArrayObtainAttributes, resources, i3);
                    navDestinationImpl2.getClass();
                    navDestinationImpl2.d.put(string, navArgumentC);
                    typedArrayObtainAttributes.recycle();
                } else {
                    if ("deepLink".equals(name2)) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, androidx.navigation.common.R.styleable.c);
                        typedArrayObtainAttributes2.getClass();
                        String string2 = typedArrayObtainAttributes2.getString(3);
                        String string3 = typedArrayObtainAttributes2.getString(i4);
                        String string4 = typedArrayObtainAttributes2.getString(2);
                        if ((string2 == null || string2.length() == 0) && ((string3 == null || string3.length() == 0) && (string4 == null || string4.length() == 0))) {
                            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
                        }
                        NavDeepLink.Builder builder = new NavDeepLink.Builder();
                        if (string2 != null) {
                            String packageName = context2.getPackageName();
                            packageName.getClass();
                            builder.a = StringsKt.M(string2, "${applicationId}", packageName);
                        }
                        if (string3 != null && string3.length() != 0) {
                            String packageName2 = context2.getPackageName();
                            packageName2.getClass();
                            String strM = StringsKt.M(string3, "${applicationId}", packageName2);
                            if (strM.length() <= 0) {
                                j.x("The NavDeepLink cannot have an empty action.");
                                return null;
                            }
                            builder.b = strM;
                        }
                        if (string4 != null) {
                            String packageName3 = context2.getPackageName();
                            packageName3.getClass();
                            builder.c = StringsKt.M(string4, "${applicationId}", packageName3);
                        }
                        String str = builder.a;
                        NavDeepLink navDeepLink = new NavDeepLink(str, builder.b, builder.c);
                        navDestinationImpl2.getClass();
                        ArrayList arrayListA = NavArgumentKt.a(navDestinationImpl2.d, new oa(navDeepLink, 0));
                        if (!arrayListA.isEmpty()) {
                            StringBuilder sbS = l.s("Deep link ", str, " can't be used to open destination ");
                            sbS.append(navDestinationImpl2.a);
                            sbS.append(".\nFollowing required arguments are missing: ");
                            sbS.append(arrayListA);
                            throw new IllegalArgumentException(sbS.toString().toString());
                        }
                        navDestinationImpl2.c.add(navDeepLink);
                        typedArrayObtainAttributes2.recycle();
                    } else {
                        if ("action".equals(name2)) {
                            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, androidx.navigation.common.R.styleable.a, 0, 0);
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                            NavAction navAction = new NavAction(typedArrayObtainStyledAttributes.getResourceId(1, 0));
                            NavOptions.Builder builder2 = new NavOptions.Builder();
                            context = context2;
                            builder2.a = typedArrayObtainStyledAttributes.getBoolean(4, false);
                            builder2.b = typedArrayObtainStyledAttributes.getBoolean(10, false);
                            navDestinationImpl = navDestinationImpl2;
                            i2 = depth3;
                            builder2.b(typedArrayObtainStyledAttributes.getResourceId(7, -1), typedArrayObtainStyledAttributes.getBoolean(8, false), typedArrayObtainStyledAttributes.getBoolean(9, false));
                            builder2.f = typedArrayObtainStyledAttributes.getResourceId(2, -1);
                            builder2.g = typedArrayObtainStyledAttributes.getResourceId(3, -1);
                            builder2.h = typedArrayObtainStyledAttributes.getResourceId(5, -1);
                            builder2.i = typedArrayObtainStyledAttributes.getResourceId(6, -1);
                            navAction.b = builder2.a();
                            Bundle bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            int i5 = 1;
                            int depth4 = xmlResourceParser.getDepth() + 1;
                            while (true) {
                                int next2 = xmlResourceParser.next();
                                if (next2 == i5 || ((depth2 = xmlResourceParser.getDepth()) < depth4 && next2 == 3)) {
                                    break;
                                }
                                if (next2 == 2 && depth2 <= depth4) {
                                    if ("argument".equals(xmlResourceParser.getName())) {
                                        TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(attributeSet, iArr);
                                        typedArrayObtainAttributes3.getClass();
                                        String string5 = typedArrayObtainAttributes3.getString(0);
                                        if (string5 == null) {
                                            throw new XmlPullParserException("Arguments must have a name");
                                        }
                                        NavArgument navArgumentC2 = c(typedArrayObtainAttributes3, resources, i3);
                                        boolean z = navArgumentC2.c;
                                        if (z && z && (obj = navArgumentC2.d) != null) {
                                            navArgumentC2.a.e(bundleA, string5, obj);
                                        }
                                        typedArrayObtainAttributes3.recycle();
                                    }
                                    i3 = i;
                                }
                                i5 = 1;
                            }
                            if (!bundleA.isEmpty()) {
                                navAction.c = bundleA;
                            }
                            if (navDestinationA instanceof ActivityNavigator.Destination) {
                                throw new UnsupportedOperationException("Cannot add action " + resourceId + " to " + navDestinationA + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
                            }
                            if (resourceId == 0) {
                                j.x("Cannot have an action with actionId 0");
                                return null;
                            }
                            navDestinationA.j.d(resourceId, navAction);
                            typedArrayObtainStyledAttributes.recycle();
                        } else {
                            context = context2;
                            navDestinationImpl = navDestinationImpl2;
                            i2 = depth3;
                            if ("include".equals(name2) && (navDestinationA instanceof NavGraph)) {
                                TypedArray typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSet, R.styleable.c);
                                typedArrayObtainAttributes4.getClass();
                                ((NavGraph) navDestinationA).k(b(typedArrayObtainAttributes4.getResourceId(0, 0)));
                                typedArrayObtainAttributes4.recycle();
                            } else if (navDestinationA instanceof NavGraph) {
                                ((NavGraph) navDestinationA).k(a(resources, xmlResourceParser, attributeSet, i));
                            }
                        }
                        i3 = i;
                        context2 = context;
                        navDestinationImpl2 = navDestinationImpl;
                        depth3 = i2;
                    }
                    i4 = 1;
                }
            }
        }
        return navDestinationA;
    }

    public final NavGraph b(int i) {
        int next;
        Resources resources = this.a.getResources();
        XmlResourceParser xml = resources.getXml(i);
        xml.getClass();
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i) + " line " + xml.getLineNumber(), e);
                }
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        attributeSetAsAttributeSet.getClass();
        NavDestination navDestinationA = a(resources, xml, attributeSetAsAttributeSet, i);
        if (navDestinationA instanceof NavGraph) {
            NavGraph navGraph = (NavGraph) navDestinationA;
            xml.close();
            return navGraph;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
