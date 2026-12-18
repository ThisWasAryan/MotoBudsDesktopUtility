package androidx.appsearch.platformstorage;

import android.app.appsearch.AppSearchResult;
import android.app.appsearch.GlobalSearchSession;
import android.app.appsearch.SearchResult;
import android.os.Build;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.app.SearchSpec;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.appsearch.platformstorage.converter.SearchResultToPlatformConverter;
import androidx.appsearch.platformstorage.util.AppSearchVersionUtil;
import androidx.appsearch.safeparcel.GenericDocumentParcel;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.collection.SimpleArrayMap;
import androidx.concurrent.futures.ResolvableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer {
    public final /* synthetic */ int f = 1;
    public final /* synthetic */ ResolvableFuture g;
    public final /* synthetic */ Object h;

    public /* synthetic */ a(SearchResultsImpl searchResultsImpl, ResolvableFuture resolvableFuture) {
        this.h = searchResultsImpl;
        this.g = resolvableFuture;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z;
        int i = this.f;
        ResolvableFuture resolvableFuture = this.g;
        Object obj2 = this.h;
        switch (i) {
            case 0:
                PlatformStorage.GlobalSearchContext globalSearchContext = (PlatformStorage.GlobalSearchContext) obj2;
                AppSearchResult appSearchResult = (AppSearchResult) obj;
                ExecutorService executorService = PlatformStorage.a;
                if (appSearchResult.isSuccess()) {
                    resolvableFuture.k(new GlobalSearchSessionImpl((GlobalSearchSession) appSearchResult.getResultValue(), globalSearchContext.b, globalSearchContext.a));
                } else {
                    resolvableFuture.l(new AppSearchException(appSearchResult.getResultCode(), appSearchResult.getErrorMessage(), null));
                }
                break;
            default:
                SearchResultsImpl searchResultsImpl = (SearchResultsImpl) obj2;
                AppSearchResult appSearchResult2 = (AppSearchResult) obj;
                SearchSpec searchSpec = searchResultsImpl.g;
                if (appSearchResult2.isSuccess()) {
                    List list = (List) appSearchResult2.getResultValue();
                    ArrayList arrayList = new ArrayList(list.size());
                    Object objC = searchSpec.c();
                    List list2 = searchSpec.h;
                    boolean z2 = (Build.VERSION.SDK_INT < 34) && ((AppSearchVersionUtil.a(searchResultsImpl.i) > 340800000L ? 1 : (AppSearchVersionUtil.a(searchResultsImpl.i) == 340800000L ? 0 : -1)) < 0) && !((SimpleArrayMap) objC).isEmpty();
                    int i2 = 0;
                    while (i2 < list.size()) {
                        int i3 = Build.VERSION.SDK_INT;
                        if ((i3 == 31 || i3 == 32) && i2 == 0) {
                            if (!(list2 == null ? Collections.EMPTY_LIST : list2).isEmpty()) {
                                if (!(list2 == null ? Collections.EMPTY_LIST : list2).contains(((SearchResult) list.get(i2)).getGenericDocument().getNamespace())) {
                                    resolvableFuture.k(Collections.EMPTY_LIST);
                                }
                            }
                        }
                        androidx.appsearch.app.SearchResult searchResultA = SearchResultToPlatformConverter.a((SearchResult) list.get(i2));
                        if (z2) {
                            GenericDocument genericDocumentA = searchResultA.a();
                            GenericDocument.Builder builder = new GenericDocument.Builder(genericDocumentA);
                            GenericDocumentParcel genericDocumentParcel = genericDocumentA.a;
                            ArrayMap arrayMap = (ArrayMap) objC;
                            List list3 = (List) arrayMap.get(genericDocumentParcel.h);
                            List list4 = (List) arrayMap.get("*");
                            ArraySet arraySet = list3 != null ? new ArraySet(list3) : list4 != null ? new ArraySet(list4) : null;
                            GenericDocumentParcel.Builder builder2 = builder.a;
                            if (arraySet != null) {
                                for (String str : Collections.unmodifiableSet(genericDocumentParcel.n.keySet())) {
                                    boolean z3 = z2;
                                    GenericDocument genericDocumentD = genericDocumentA.d(str);
                                    if (genericDocumentD != null) {
                                        SearchResultsImpl.a(builder, genericDocumentD, str, arraySet);
                                    } else if (!arraySet.contains(str)) {
                                        builder2.getClass();
                                        builder2.g.remove(str);
                                    }
                                    z2 = z3;
                                }
                            }
                            z = z2;
                            androidx.appsearch.app.SearchResult.Builder builder3 = new androidx.appsearch.app.SearchResult.Builder(searchResultA);
                            GenericDocument genericDocument = new GenericDocument(builder2.a());
                            builder3.b();
                            builder3.d = genericDocument;
                            List<androidx.appsearch.app.SearchResult.MatchInfo> listC = searchResultA.c();
                            if (!listC.isEmpty()) {
                                builder3.b();
                                builder3.c.clear();
                            }
                            for (androidx.appsearch.app.SearchResult.MatchInfo matchInfo : listC) {
                                String str2 = matchInfo.f;
                                boolean z4 = list3 != null && list3.contains(str2);
                                boolean z5 = list4 != null && list4.contains(str2);
                                if (z4 || z5) {
                                    builder3.a(new androidx.appsearch.app.SearchResult.MatchInfo.Builder(matchInfo).a());
                                }
                            }
                            builder3.i = true;
                            arrayList.add(new androidx.appsearch.app.SearchResult(builder3.d.a, builder3.c, builder3.a, builder3.b, builder3.e, builder3.h, builder3.f, builder3.g));
                        } else {
                            z = z2;
                            arrayList.add(searchResultA);
                        }
                        i2++;
                        z2 = z;
                        break;
                    }
                    resolvableFuture.k(arrayList);
                } else {
                    resolvableFuture.l(new AppSearchException(appSearchResult2.getResultCode(), appSearchResult2.getErrorMessage(), null));
                }
                break;
        }
    }

    public /* synthetic */ a(ResolvableFuture resolvableFuture, PlatformStorage.GlobalSearchContext globalSearchContext) {
        this.g = resolvableFuture;
        this.h = globalSearchContext;
    }
}
