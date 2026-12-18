package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.annotation.RestrictTo;
import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayKt$valueIterator$1;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.os.BundleKt;
import androidx.navigation.NavDeepLink;
import androidx.navigation.internal.NavContext;
import androidx.navigation.internal.NavDestinationImpl;
import androidx.os.SavedStateReader;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import defpackage.o;
import defpackage.oa;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/navigation/NavDestination;", "", "ClassType", "DeepLinkMatch", "Companion", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class NavDestination {
    public static final /* synthetic */ int k = 0;
    public final String f;
    public final NavDestinationImpl g;
    public NavGraph h;
    public CharSequence i;
    public final SparseArrayCompat j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/navigation/NavDestination$ClassType;", "", "Lkotlin/reflect/KClass;", "value", "<init>", "(Lkotlin/reflect/KClass;)V", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @kotlin.annotation.Target
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention
    public @interface ClassType {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R$\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/NavDestination$Companion;", "", "", "", "Ljava/lang/Class;", "classes", "Ljava/util/Map;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static String a(NavContext navContext, int i) {
            navContext.getClass();
            if (i <= 16777215) {
                return String.valueOf(i);
            }
            try {
                String resourceName = navContext.a.getResources().getResourceName(i);
                resourceName.getClass();
                return resourceName;
            } catch (Resources.NotFoundException unused) {
                return String.valueOf(i);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavDestination$DeepLinkMatch;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @RestrictTo
    @SourceDebugExtension
    public static final class DeepLinkMatch implements Comparable<DeepLinkMatch> {
        public final NavDestination f;
        public final Bundle g;
        public final boolean h;
        public final int i;
        public final boolean j;
        public final int k;

        public DeepLinkMatch(NavDestination navDestination, Bundle bundle, boolean z, int i, boolean z2, int i2) {
            this.f = navDestination;
            this.g = bundle;
            this.h = z;
            this.i = i;
            this.j = z2;
            this.k = i2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compareTo(DeepLinkMatch deepLinkMatch) {
            deepLinkMatch.getClass();
            boolean z = deepLinkMatch.j;
            boolean z2 = deepLinkMatch.h;
            Bundle bundle = deepLinkMatch.g;
            boolean z3 = this.h;
            if (z3 && !z2) {
                return 1;
            }
            if (!z3 && z2) {
                return -1;
            }
            int i = this.i - deepLinkMatch.i;
            if (i > 0) {
                return 1;
            }
            if (i < 0) {
                return -1;
            }
            Bundle bundle2 = this.g;
            if (bundle2 != null && bundle == null) {
                return 1;
            }
            if (bundle2 == null && bundle != null) {
                return -1;
            }
            if (bundle2 != null) {
                bundle2.getClass();
                int size = bundle2.size();
                bundle.getClass();
                int size2 = size - bundle.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z4 = this.j;
            if (z4 && !z) {
                return 1;
            }
            if (z4 || !z) {
                return this.k - deepLinkMatch.k;
            }
            return -1;
        }
    }

    static {
        new LinkedHashMap();
    }

    public NavDestination(String str) {
        this.f = str;
        this.g = new NavDestinationImpl(this);
        this.j = new SparseArrayCompat(0);
    }

    public final Bundle b(Bundle bundle) {
        Object obj;
        LinkedHashMap linkedHashMap = this.g.d;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            NavArgument navArgument = (NavArgument) entry.getValue();
            navArgument.getClass();
            str.getClass();
            if (navArgument.c && (obj = navArgument.d) != null) {
                navArgument.a.e(bundleA, str, obj);
            }
        }
        if (bundle != null) {
            bundleA.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                NavArgument navArgument2 = (NavArgument) entry2.getValue();
                navArgument2.getClass();
                NavType navType = navArgument2.a;
                str2.getClass();
                if (navArgument2.b || !bundleA.containsKey(str2) || !SavedStateReader.m(str2, bundleA)) {
                    try {
                        navType.a(str2, bundleA);
                    } catch (IllegalStateException unused) {
                    }
                }
                h9.p(l.s("Wrong argument type for '", str2, "' in argument savedState. "), navType.b(), " expected.");
                return null;
            }
        }
        return bundleA;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    public final int[] c(NavDestination navDestination) {
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            NavDestinationImpl navDestinationImpl = this.g;
            NavGraph navGraph = this.h;
            if ((navDestination != null ? navDestination.h : null) != null) {
                NavGraph navGraph2 = navDestination.h;
                navGraph2.getClass();
                if (navGraph2.l(navDestinationImpl.e) != this) {
                    if (navGraph != null || navGraph.l.c != navDestinationImpl.e) {
                        arrayDeque.addFirst(this);
                    }
                    if (!Intrinsics.a(navGraph, navDestination) || navGraph == null) {
                        break;
                    }
                    this = navGraph;
                } else {
                    arrayDeque.addFirst(this);
                    break;
                }
            } else {
                if (navGraph != null) {
                    arrayDeque.addFirst(this);
                } else {
                    arrayDeque.addFirst(this);
                }
                if (!Intrinsics.a(navGraph, navDestination)) {
                    break;
                }
                this = navGraph;
            }
        }
        List listK0 = CollectionsKt.k0(arrayDeque);
        ArrayList arrayList = new ArrayList(CollectionsKt.o(listK0, 10));
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((NavDestination) it.next()).g.e));
        }
        return CollectionsKt.j0(arrayList);
    }

    public final NavAction e(int i) {
        SparseArrayCompat sparseArrayCompat = this.j;
        NavAction navAction = sparseArrayCompat.f() == 0 ? null : (NavAction) sparseArrayCompat.b(i);
        if (navAction != null) {
            return navAction;
        }
        NavGraph navGraph = this.h;
        if (navGraph != null) {
            return navGraph.e(i);
        }
        return null;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this != obj) {
            if (obj != null && (obj instanceof NavDestination)) {
                NavDestinationImpl navDestinationImpl = this.g;
                ArrayList arrayList = navDestinationImpl.c;
                NavDestination navDestination = (NavDestination) obj;
                SparseArrayCompat sparseArrayCompat = navDestination.j;
                NavDestinationImpl navDestinationImpl2 = navDestination.g;
                boolean zA = Intrinsics.a(arrayList, navDestinationImpl2.c);
                final SparseArrayCompat sparseArrayCompat2 = this.j;
                if (sparseArrayCompat2.f() != sparseArrayCompat.f()) {
                    z = false;
                    break;
                }
                Iterator it = SequencesKt.a(new IntIterator() { // from class: androidx.collection.SparseArrayKt$keyIterator$1
                    public int f;

                    @Override // java.util.Iterator
                    public final boolean hasNext() {
                        return this.f < sparseArrayCompat2.f();
                    }

                    @Override // kotlin.collections.IntIterator
                    public final int nextInt() {
                        int i = this.f;
                        this.f = i + 1;
                        return sparseArrayCompat2.c(i);
                    }
                }).getA();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!Intrinsics.a(sparseArrayCompat2.b(iIntValue), sparseArrayCompat.b(iIntValue))) {
                        z = false;
                        break;
                    }
                }
                if (g().size() != navDestination.g().size()) {
                    z2 = false;
                    break;
                }
                Set setEntrySet = g().entrySet();
                setEntrySet.getClass();
                Iterator it2 = setEntrySet.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!navDestination.g().containsKey(entry.getKey()) || !Intrinsics.a(navDestination.g().get(entry.getKey()), entry.getValue())) {
                        z2 = false;
                        break;
                    }
                }
                if (navDestinationImpl.e != navDestinationImpl2.e || !Intrinsics.a(navDestinationImpl.f, navDestinationImpl2.f) || !zA || !z || !z2) {
                }
            }
            return false;
        }
        return true;
    }

    public final Map g() {
        return MapsKt.m(this.g.d);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r23v2 */
    public DeepLinkMatch h(NavDeepLinkRequest navDeepLinkRequest) throws Throwable {
        boolean zF;
        boolean z;
        ArrayList arrayList;
        int i;
        int i2;
        ?? r23;
        int size;
        int iCompareTo;
        Regex regex;
        MatchResult matchResultE;
        Object obj;
        MatchResult matchResultE2;
        MatchResult matchResultE3;
        ?? r10;
        boolean zF2;
        NavDestinationImpl navDestinationImpl = this.g;
        LinkedHashMap linkedHashMap = navDestinationImpl.d;
        String str = navDeepLinkRequest.c;
        Object obj2 = navDeepLinkRequest.b;
        Uri uri = navDeepLinkRequest.a;
        ArrayList arrayList2 = navDestinationImpl.c;
        Throwable th = null;
        if (arrayList2.isEmpty()) {
            return null;
        }
        int size2 = arrayList2.size();
        DeepLinkMatch deepLinkMatch = null;
        for (int i3 = 0; i3 < size2; i3 = i2) {
            Object obj3 = arrayList2.get(i3);
            int i4 = i3 + 1;
            NavDeepLink navDeepLink = (NavDeepLink) obj3;
            navDeepLink.getClass();
            Lazy lazy = navDeepLink.o;
            String str2 = navDeepLink.c;
            Lazy lazy2 = navDeepLink.f;
            String str3 = navDeepLink.b;
            th = th;
            if (((Regex) lazy2.getValue()) == null) {
                zF = true;
            } else if (uri == null) {
                zF = false;
            } else {
                Regex regex2 = (Regex) lazy2.getValue();
                regex2.getClass();
                zF = regex2.f(uri.toString());
            }
            if (zF) {
                if (str3 == null ? true : obj2 == null ? false : str3.equals(obj2)) {
                    if (str2 == null) {
                        zF2 = true;
                    } else if (str == null) {
                        zF2 = false;
                    } else {
                        Regex regex3 = (Regex) lazy.getValue();
                        regex3.getClass();
                        zF2 = regex3.f(str);
                    }
                    if (zF2) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                if (uri != null) {
                    uri.getClass();
                    linkedHashMap.getClass();
                    Regex regex4 = (Regex) navDeepLink.f.getValue();
                    if (regex4 == null || (matchResultE2 = regex4.e(uri.toString())) == null) {
                        arrayList = arrayList2;
                    } else {
                        arrayList = arrayList2;
                        final Bundle bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        if (navDeepLink.c(matchResultE2, bundleA, linkedHashMap) && (!((Boolean) navDeepLink.g.getValue()).booleanValue() || navDeepLink.d(uri, bundleA, linkedHashMap))) {
                            String fragment = uri.getFragment();
                            Regex regex5 = (Regex) navDeepLink.m.getValue();
                            if (regex5 == null || (matchResultE3 = regex5.e(String.valueOf(fragment))) == null) {
                                i = size2;
                            } else {
                                List list = (List) navDeepLink.k.getValue();
                                i = size2;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.o(list, 10));
                                Iterator it = list.iterator();
                                int i5 = 0;
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    Iterator it2 = it;
                                    int i6 = i5 + 1;
                                    if (i5 < 0) {
                                        CollectionsKt.e0();
                                        throw th;
                                    }
                                    String str4 = (String) next;
                                    i2 = i4;
                                    MatchGroup matchGroupC = matchResultE3.getC().c(i6);
                                    if (matchGroupC != null) {
                                        String strDecode = Uri.decode(matchGroupC.a);
                                        strDecode.getClass();
                                        r10 = strDecode;
                                    } else {
                                        r10 = th;
                                    }
                                    if (r10 == 0) {
                                        r10 = "";
                                    }
                                    try {
                                        NavDeepLink.e(bundleA, str4, r10, (NavArgument) linkedHashMap.get(str4));
                                        arrayList3.add(Unit.a);
                                        i4 = i2;
                                        it = it2;
                                        i5 = i6;
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }
                            }
                            i2 = i4;
                            final int i7 = 0;
                            boolean zIsEmpty = NavArgumentKt.a(linkedHashMap, new Function1() { // from class: ma
                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj4) {
                                    boolean zContainsKey;
                                    int i8 = i7;
                                    Bundle bundle = bundleA;
                                    String str5 = (String) obj4;
                                    switch (i8) {
                                        case 0:
                                            Regex regex6 = NavDeepLink.q;
                                            str5.getClass();
                                            zContainsKey = bundle.containsKey(str5);
                                            break;
                                        default:
                                            str5.getClass();
                                            zContainsKey = bundle.containsKey(str5);
                                            break;
                                    }
                                    return Boolean.valueOf(!zContainsKey);
                                }
                            }).isEmpty();
                            obj = bundleA;
                            if (!zIsEmpty) {
                            }
                            r23 = obj;
                        }
                        obj = th;
                        r23 = obj;
                    }
                    i = size2;
                    i2 = i4;
                    obj = th;
                    r23 = obj;
                } else {
                    arrayList = arrayList2;
                    i = size2;
                    i2 = i4;
                    r23 = th;
                }
                String str5 = navDeepLink.a;
                if (uri == null || str5 == null) {
                    size = 0;
                } else {
                    List<String> pathSegments = uri.getPathSegments();
                    Uri uri2 = Uri.parse(str5);
                    uri2.getClass();
                    List<String> pathSegments2 = uri2.getPathSegments();
                    pathSegments.getClass();
                    pathSegments2.getClass();
                    Collection collectionQ = CollectionsKt.q(pathSegments2);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (Object obj4 : pathSegments) {
                        if (collectionQ.contains(obj4)) {
                            linkedHashSet.add(obj4);
                        }
                    }
                    size = linkedHashSet.size();
                }
                boolean z2 = obj2 != null && obj2.equals(str3);
                if (str == null || str2 == null) {
                    iCompareTo = -1;
                } else {
                    Regex regex6 = (Regex) lazy.getValue();
                    regex6.getClass();
                    if (regex6.f(str)) {
                        iCompareTo = new NavDeepLink.MimeType(str2).compareTo(new NavDeepLink.MimeType(str));
                    } else {
                        iCompareTo = -1;
                    }
                }
                if (r23 == 0) {
                    if (z2 || iCompareTo > -1) {
                        linkedHashMap.getClass();
                        final Bundle bundleA2 = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        if (uri != null && (regex = (Regex) lazy2.getValue()) != null && (matchResultE = regex.e(uri.toString())) != null) {
                            navDeepLink.c(matchResultE, bundleA2, linkedHashMap);
                            if (((Boolean) navDeepLink.g.getValue()).booleanValue()) {
                                navDeepLink.d(uri, bundleA2, linkedHashMap);
                            }
                        }
                        final int i8 = 1;
                        if (NavArgumentKt.a(linkedHashMap, new Function1() { // from class: ma
                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj5) {
                                boolean zContainsKey;
                                int i9 = i8;
                                Bundle bundle = bundleA2;
                                String str6 = (String) obj5;
                                switch (i9) {
                                    case 0:
                                        Regex regex7 = NavDeepLink.q;
                                        str6.getClass();
                                        zContainsKey = bundle.containsKey(str6);
                                        break;
                                    default:
                                        str6.getClass();
                                        zContainsKey = bundle.containsKey(str6);
                                        break;
                                }
                                return Boolean.valueOf(!zContainsKey);
                            }
                        }).isEmpty()) {
                        }
                        arrayList2 = arrayList;
                        size2 = i;
                    }
                    arrayList2 = arrayList;
                    size2 = i;
                }
                DeepLinkMatch deepLinkMatch2 = new DeepLinkMatch(navDestinationImpl.a, r23, navDeepLink.p, size, z2, iCompareTo);
                if (deepLinkMatch == null || deepLinkMatch2.compareTo(deepLinkMatch) > 0) {
                    deepLinkMatch = deepLinkMatch2;
                }
                arrayList2 = arrayList;
                size2 = i;
            } else {
                arrayList = arrayList2;
                i = size2;
                i2 = i4;
            }
            arrayList2 = arrayList;
            size2 = i;
        }
        return deepLinkMatch;
    }

    public int hashCode() {
        NavDestinationImpl navDestinationImpl = this.g;
        int i = navDestinationImpl.e * 31;
        String str = navDestinationImpl.f;
        int iHashCode = i + (str != null ? str.hashCode() : 0);
        ArrayList arrayList = navDestinationImpl.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            NavDeepLink navDeepLink = (NavDeepLink) obj;
            int i3 = iHashCode * 31;
            String str2 = navDeepLink.a;
            int iHashCode2 = (i3 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = navDeepLink.b;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = navDeepLink.c;
            iHashCode = iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }
        SparseArrayCompat sparseArrayCompat = this.j;
        sparseArrayCompat.getClass();
        SparseArrayKt$valueIterator$1 sparseArrayKt$valueIterator$1 = new SparseArrayKt$valueIterator$1(sparseArrayCompat);
        while (sparseArrayKt$valueIterator$1.hasNext()) {
            NavAction navAction = (NavAction) sparseArrayKt$valueIterator$1.next();
            int i4 = ((iHashCode * 31) + navAction.a) * 31;
            NavOptions navOptions = navAction.b;
            iHashCode = i4 + (navOptions != null ? navOptions.hashCode() : 0);
            Bundle bundle = navAction.c;
            if (bundle != null) {
                iHashCode = SavedStateReader.b(bundle) + (iHashCode * 31);
            }
        }
        for (String str5 : g().keySet()) {
            int iE = l.e(str5, iHashCode * 31, 31);
            Object obj2 = g().get(str5);
            iHashCode = iE + (obj2 != null ? obj2.hashCode() : 0);
        }
        return iHashCode;
    }

    public void j(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, androidx.navigation.common.R.styleable.e);
        typedArrayObtainAttributes.getClass();
        String string = typedArrayObtainAttributes.getString(2);
        NavDestinationImpl navDestinationImpl = this.g;
        if (string == null) {
            navDestinationImpl.e = 0;
            navDestinationImpl.b = null;
        } else {
            navDestinationImpl.getClass();
            if (StringsKt.B(string)) {
                j.x("Cannot have an empty route");
                return;
            }
            String strConcat = "android-app://androidx.navigation/".concat(string);
            NavDeepLink.Builder builder = new NavDeepLink.Builder();
            builder.a = strConcat;
            ArrayList arrayListA = NavArgumentKt.a(navDestinationImpl.d, new oa(new NavDeepLink(builder.a, builder.b, builder.c), 1));
            if (!arrayListA.isEmpty()) {
                StringBuilder sbS = l.s("Cannot set route \"", string, "\" for destination ");
                sbS.append(navDestinationImpl.a);
                sbS.append(". Following required arguments are missing: ");
                sbS.append(arrayListA);
                throw new IllegalArgumentException(sbS.toString().toString());
            }
            navDestinationImpl.g = LazyKt.b(new o(27, strConcat));
            navDestinationImpl.e = strConcat.hashCode();
            navDestinationImpl.b = null;
        }
        navDestinationImpl.f = string;
        if (typedArrayObtainAttributes.hasValue(1)) {
            int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
            navDestinationImpl.e = resourceId;
            navDestinationImpl.b = null;
            navDestinationImpl.b = Companion.a(new NavContext(context), resourceId);
        }
        this.i = typedArrayObtainAttributes.getText(0);
        typedArrayObtainAttributes.recycle();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        NavDestinationImpl navDestinationImpl = this.g;
        String str = navDestinationImpl.b;
        if (str == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(navDestinationImpl.e));
        } else {
            sb.append(str);
        }
        sb.append(")");
        String str2 = navDestinationImpl.f;
        if (str2 != null && !StringsKt.B(str2)) {
            sb.append(" route=");
            sb.append(navDestinationImpl.f);
        }
        if (this.i != null) {
            sb.append(" label=");
            sb.append(this.i);
        }
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavDestination(Navigator navigator) {
        this(NavigatorProvider.Companion.a(navigator.getClass()));
        navigator.getClass();
        LinkedHashMap linkedHashMap = NavigatorProvider.b;
    }
}
