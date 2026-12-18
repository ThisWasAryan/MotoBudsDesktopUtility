package com.motorola.otalib.db;

import androidx.compose.foundation.layout.WindowInsetsSides;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlPreparedStatement;
import defpackage.aa;
import defpackage.d8;
import defpackage.va;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/otalib/db/OTALibQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "GetDescriptionQuery", "GetStatusByIdQuery", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class OTALibQueries extends TransacterImpl {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/otalib/db/OTALibQueries$GetDescriptionQuery;", "", "T", "Lapp/cash/sqldelight/Query;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public final class GetDescriptionQuery<T> extends Query<T> {
        public final String b;
        public final /* synthetic */ OTALibQueries c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetDescriptionQuery(OTALibQueries oTALibQueries, String str, d8 d8Var) {
            super(d8Var);
            str.getClass();
            this.c = oTALibQueries;
            this.b = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v0, types: [com.motorola.otalib.db.a] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // app.cash.sqldelight.ExecutableQuery
        public final QueryResult a(Function1 function1) {
            return this.c.a.d(-1771163802, "SELECT * FROM VersionEntity WHERE version = ?", function1, 1, new Function1() { // from class: com.motorola.otalib.db.a
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    SqlPreparedStatement sqlPreparedStatement = (SqlPreparedStatement) obj;
                    sqlPreparedStatement.getClass();
                    sqlPreparedStatement.n(0, this.f.b);
                    return Unit.a;
                }
            });
        }

        public final String toString() {
            return "OTALib.sq:getDescription";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/otalib/db/OTALibQueries$GetStatusByIdQuery;", "", "T", "Lapp/cash/sqldelight/Query;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public final class GetStatusByIdQuery<T> extends Query<T> {
        @Override // app.cash.sqldelight.ExecutableQuery
        public final QueryResult a(Function1 function1) {
            throw null;
        }

        public final String toString() {
            return "OTALib.sq:getStatusById";
        }
    }

    public final Query e(String str) {
        str.getClass();
        return new GetDescriptionQuery(this, str, new d8(13, new va()));
    }

    public final void f(final Long l, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11) {
        str.getClass();
        str4.getClass();
        this.a.a(-2132943701, "INSERT INTO StatusEntity (time, dev, src, dest, state, status, info, repository, reportingTag, trackingId, srcSha1, targetSha1, updateVia)\nVALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", new Function1() { // from class: ta
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                SqlPreparedStatement sqlPreparedStatement = (SqlPreparedStatement) obj;
                sqlPreparedStatement.getClass();
                sqlPreparedStatement.a(0, l);
                sqlPreparedStatement.n(1, str);
                sqlPreparedStatement.n(2, str2);
                sqlPreparedStatement.n(3, str3);
                sqlPreparedStatement.n(4, str4);
                sqlPreparedStatement.n(5, str5);
                sqlPreparedStatement.n(6, str6);
                sqlPreparedStatement.n(7, str7);
                sqlPreparedStatement.n(8, str8);
                sqlPreparedStatement.n(9, str9);
                sqlPreparedStatement.n(10, str10);
                sqlPreparedStatement.n(11, str11);
                sqlPreparedStatement.a(12, 0L);
                return Unit.a;
            }
        });
        b(-2132943701, new aa(15));
    }

    public final void g(final Long l, final String str, final String str2, final String str3, final Boolean bool, final String str4) {
        str.getClass();
        str4.getClass();
        this.a.a(-432455889, "UPDATE VersionEntity SET time = ?, state = ?, status = ?, info = ?, dirty = ? WHERE version = ?", new Function1() { // from class: sa
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                SqlPreparedStatement sqlPreparedStatement = (SqlPreparedStatement) obj;
                sqlPreparedStatement.getClass();
                sqlPreparedStatement.a(0, l);
                sqlPreparedStatement.n(1, str);
                sqlPreparedStatement.n(2, str2);
                sqlPreparedStatement.n(3, str3);
                sqlPreparedStatement.e(4, bool);
                sqlPreparedStatement.n(5, str4);
                return Unit.a;
            }
        });
        b(-432455889, new aa(14));
    }
}
