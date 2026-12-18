package androidx.appsearch.platformstorage.converter;

import android.annotation.SuppressLint;
import android.app.appsearch.SearchSpec;
import android.content.Context;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.EmbeddingVector;
import androidx.appsearch.app.JoinSpec;
import androidx.appsearch.platformstorage.util.AppSearchVersionUtil;
import androidx.collection.ArrayMap;
import defpackage.b1;
import defpackage.x4;
import defpackage.y5;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class SearchSpecToPlatformConverter {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @SuppressLint({"NewApi"})
    public static class ApiHelperForB {
        @DoNotInline
        public static void a(SearchSpec.Builder builder, List<EmbeddingVector> list) {
            android.app.appsearch.EmbeddingVector[] embeddingVectorArr = new android.app.appsearch.EmbeddingVector[list.size()];
            for (int i = 0; i < list.size(); i++) {
                b1.B();
                embeddingVectorArr[i] = b1.i(list.get(i).g, list.get(i).f);
            }
            builder.addEmbeddingParameters(embeddingVectorArr);
        }

        @DoNotInline
        public static void b(SearchSpec.Builder builder, List<String> list) {
            builder.addInformationalRankingExpressions(list);
        }

        @DoNotInline
        @SuppressLint({"WrongConstant"})
        public static void c(SearchSpec.Builder builder, int i) {
            builder.setDefaultEmbeddingSearchMetricType(i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForU {
        @DoNotInline
        public static void a(SearchSpec.Builder builder, androidx.appsearch.app.SearchSpec searchSpec) {
            List list = searchSpec.q;
            List list2 = searchSpec.q;
            if (list.contains("NUMERIC_SEARCH")) {
                builder.setNumericSearchEnabled(true);
            }
            if (list2.contains("VERBATIM_SEARCH")) {
                builder.setVerbatimSearchEnabled(true);
            }
            if (list2.contains("LIST_FILTER_QUERY_LANGUAGE")) {
                builder.setListFilterQueryLanguageEnabled(true);
            }
        }

        @DoNotInline
        public static void b(Context context, SearchSpec.Builder builder, JoinSpec joinSpec) {
            context.getClass();
            joinSpec.getClass();
            x4.m();
            builder.setJoinSpec(x4.f(null).setNestedSearch(null, SearchSpecToPlatformConverter.a(context, null)).setMaxJoinedResultCount(0).setAggregationScoringStrategy(0).build());
        }

        @DoNotInline
        public static void c(SearchSpec.Builder builder, Map<String, Map<String, Double>> map) {
            for (Map.Entry<String, Map<String, Double>> entry : map.entrySet()) {
                builder.setPropertyWeights(entry.getKey(), entry.getValue());
            }
        }

        @DoNotInline
        public static void d(SearchSpec.Builder builder, String str) {
            builder.setRankingStrategy(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForV {
        @DoNotInline
        public static void a(SearchSpec.Builder builder, Map<String, List<String>> map) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                builder.addFilterProperties(entry.getKey(), entry.getValue());
            }
        }

        @DoNotInline
        public static void b(SearchSpec.Builder builder, androidx.appsearch.app.SearchSpec searchSpec) {
            if (searchSpec.q.contains("LIST_FILTER_HAS_PROPERTY_FUNCTION")) {
                builder.setListFilterHasPropertyFunctionEnabled(true);
            }
        }

        @DoNotInline
        public static void c(SearchSpec.Builder builder, String str) {
            builder.setSearchSourceLogTag(str);
        }
    }

    public static SearchSpec a(Context context, androidx.appsearch.app.SearchSpec searchSpec) {
        context.getClass();
        searchSpec.getClass();
        List list = searchSpec.t;
        List list2 = searchSpec.r;
        List list3 = searchSpec.q;
        SearchSpec.Builder builder = new SearchSpec.Builder();
        String str = searchSpec.p;
        if (str.isEmpty()) {
            builder.setRankingStrategy(0);
        } else {
            if (Build.VERSION.SDK_INT < 34) {
                y5.s("SEARCH_SPEC_ADVANCED_RANKING_EXPRESSION is not available on this AppSearch implementation.");
                return null;
            }
            ApiHelperForU.d(builder, str);
        }
        SearchSpec.Builder termMatch = builder.setTermMatch(searchSpec.f);
        List list4 = searchSpec.g;
        if (list4 == null) {
            list4 = Collections.EMPTY_LIST;
        }
        SearchSpec.Builder builderAddFilterSchemas = termMatch.addFilterSchemas(list4);
        List list5 = searchSpec.h;
        if (list5 == null) {
            list5 = Collections.EMPTY_LIST;
        }
        SearchSpec.Builder builderAddFilterNamespaces = builderAddFilterSchemas.addFilterNamespaces(list5);
        List list6 = searchSpec.j;
        if (list6 == null) {
            list6 = Collections.EMPTY_LIST;
        }
        builderAddFilterNamespaces.addFilterPackageNames(list6).setResultCountPerPage(searchSpec.k).setOrder(0).setSnippetCount(0).setSnippetCountPerProperty(searchSpec.l).setMaxSnippetSize(0);
        if (Build.VERSION.SDK_INT >= 34 || AppSearchVersionUtil.a(context) >= 340800000) {
            for (Map.Entry entry : ((ArrayMap) searchSpec.c()).entrySet()) {
                builder.addProjection((String) entry.getKey(), (Collection) entry.getValue());
            }
        }
        if (!searchSpec.d().isEmpty()) {
            if (Build.VERSION.SDK_INT < 34) {
                y5.s("Property weights are not supported with this backend/Android API level combination.");
                return null;
            }
            ApiHelperForU.c(builder, searchSpec.d());
        }
        if (!list3.isEmpty()) {
            if (list3.contains("NUMERIC_SEARCH") || list3.contains("VERBATIM_SEARCH") || list3.contains("LIST_FILTER_QUERY_LANGUAGE")) {
                if (Build.VERSION.SDK_INT < 34) {
                    y5.s("Advanced query features (NUMERIC_SEARCH, VERBATIM_SEARCH and LIST_FILTER_QUERY_LANGUAGE) are not supported with this backend/Android API level combination.");
                    return null;
                }
                ApiHelperForU.a(builder, searchSpec);
            }
            if (list3.contains("LIST_FILTER_HAS_PROPERTY_FUNCTION")) {
                if (Build.VERSION.SDK_INT < 35) {
                    y5.s("LIST_FILTER_HAS_PROPERTY_FUNCTION is not available on this AppSearch implementation.");
                    return null;
                }
                ApiHelperForV.b(builder, searchSpec);
            }
            if (list3.contains("LIST_FILTER_MATCH_SCORE_EXPRESSION_FUNCTION")) {
                y5.s("LIST_FILTER_MATCH_SCORE_EXPRESSION_FUNCTION is not available on this AppSearch implementation.");
                return null;
            }
        }
        if (!list2.isEmpty()) {
            if (!AppSearchVersionUtil.b()) {
                y5.s("SCHEMA_EMBEDDING_PROPERTY_CONFIG is not available on this AppSearch implementation.");
                return null;
            }
            ApiHelperForB.a(builder, list2);
            ApiHelperForB.c(builder, searchSpec.s);
        }
        if (!searchSpec.u.isEmpty()) {
            y5.s("SEARCH_SPEC_SEARCH_STRING_PARAMETERS is not available on this AppSearch implementation.");
            return null;
        }
        JoinSpec joinSpec = searchSpec.o;
        if (joinSpec != null) {
            if (Build.VERSION.SDK_INT < 34) {
                y5.s("JoinSpec is not available on this AppSearch implementation.");
                return null;
            }
            ApiHelperForU.b(context, builder, joinSpec);
        }
        if (!searchSpec.a().isEmpty()) {
            if (Build.VERSION.SDK_INT < 35) {
                y5.s("SEARCH_SPEC_ADD_FILTER_PROPERTIES is not available on this AppSearch implementation.");
                return null;
            }
            ApiHelperForV.a(builder, searchSpec.a());
        }
        if (!list.isEmpty()) {
            if (!AppSearchVersionUtil.b()) {
                y5.s("SEARCH_SPEC_ADD_INFORMATIONAL_RANKING_EXPRESSIONS are not available on this AppSearch implementation.");
                return null;
            }
            ApiHelperForB.b(builder, list);
        }
        if (!searchSpec.v.isEmpty()) {
            y5.s("SEARCH_SPEC_ADD_FILTER_DOCUMENT_IDS is not available on this AppSearch implementation.");
            return null;
        }
        if (!list3.contains("SCHEMA_SCORABLE_PROPERTY_CONFIG")) {
            return builder.build();
        }
        y5.s("SCHEMA_SCORABLE_PROPERTY_CONFIG is not available on this AppSearch implementation.");
        return null;
    }
}
