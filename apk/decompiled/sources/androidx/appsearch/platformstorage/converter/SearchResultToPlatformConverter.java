package androidx.appsearch.platformstorage.converter;

import android.annotation.SuppressLint;
import android.app.appsearch.SearchResult;
import android.os.Build;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.platformstorage.util.AppSearchVersionUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class SearchResultToPlatformConverter {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForB {
        @DoNotInline
        @SuppressLint({"NewApi"})
        public static List<Double> a(SearchResult searchResult) {
            return searchResult.getInformationalRankingSignals();
        }

        @DoNotInline
        public static Map<String, List<String>> b(SearchResult searchResult) {
            return searchResult.getParentTypeMap();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForT {
        @DoNotInline
        public static int a(SearchResult.MatchInfo matchInfo) {
            return matchInfo.getSubmatchRange().getEnd();
        }

        @DoNotInline
        public static int b(SearchResult.MatchInfo matchInfo) {
            return matchInfo.getSubmatchRange().getStart();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForU {
        @DoNotInline
        public static List<SearchResult> a(SearchResult searchResult) {
            return searchResult.getJoinedResults();
        }
    }

    public static androidx.appsearch.app.SearchResult a(SearchResult searchResult) {
        searchResult.getClass();
        GenericDocument genericDocumentA = GenericDocumentToPlatformConverter.a(searchResult.getGenericDocument());
        androidx.appsearch.app.SearchResult.Builder builder = new androidx.appsearch.app.SearchResult.Builder(searchResult.getPackageName(), searchResult.getDatabaseName());
        builder.b();
        builder.d = genericDocumentA;
        double rankingSignal = searchResult.getRankingSignal();
        builder.b();
        builder.e = rankingSignal;
        List<SearchResult.MatchInfo> matchInfos = searchResult.getMatchInfos();
        for (int i = 0; i < matchInfos.size(); i++) {
            SearchResult.MatchInfo matchInfo = matchInfos.get(i);
            matchInfo.getClass();
            androidx.appsearch.app.SearchResult.MatchInfo.Builder builder2 = new androidx.appsearch.app.SearchResult.MatchInfo.Builder(matchInfo.getPropertyPath());
            builder2.b = new androidx.appsearch.app.SearchResult.MatchRange(matchInfo.getExactMatchRange().getStart(), matchInfo.getExactMatchRange().getEnd());
            builder2.d = new androidx.appsearch.app.SearchResult.MatchRange(matchInfo.getSnippetRange().getStart(), matchInfo.getSnippetRange().getEnd());
            if (Build.VERSION.SDK_INT >= 33) {
                builder2.c = new androidx.appsearch.app.SearchResult.MatchRange(ApiHelperForT.b(matchInfo), ApiHelperForT.a(matchInfo));
            }
            builder.a(builder2.a());
        }
        if (Build.VERSION.SDK_INT >= 34) {
            Iterator<SearchResult> it = ApiHelperForU.a(searchResult).iterator();
            while (it.hasNext()) {
                androidx.appsearch.app.SearchResult searchResultA = a(it.next());
                builder.b();
                builder.h.add(searchResultA);
            }
        }
        if (AppSearchVersionUtil.b()) {
            List<Double> listA = ApiHelperForB.a(searchResult);
            for (int i2 = 0; i2 < listA.size(); i2++) {
                Double d = listA.get(i2);
                d.getClass();
                builder.b();
                builder.f.add(d);
            }
            try {
                builder.c(ApiHelperForB.b(searchResult));
            } catch (NoSuchMethodError e) {
                Log.e("AppSearchSearchResPlatC", "Failed to set parent type map.", e);
            }
        }
        builder.i = true;
        return new androidx.appsearch.app.SearchResult(builder.d.a, builder.c, builder.a, builder.b, builder.e, builder.h, builder.f, builder.g);
    }
}
