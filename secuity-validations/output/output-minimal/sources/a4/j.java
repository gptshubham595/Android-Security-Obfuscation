package a4;

import java.util.Iterator;
import v3.n;
import v3.o;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j extends i {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f66a;

        public a(Iterator it) {
            this.f66a = it;
        }

        @Override // a4.d
        public Iterator iterator() {
            return this.f66a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Object f67n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Object obj) {
            super(0);
            this.f67n = obj;
        }

        @Override // u3.a
        public final Object a() {
            return this.f67n;
        }
    }

    public static d c(Iterator it) {
        n.e(it, "<this>");
        return d(new a(it));
    }

    public static final d d(d dVar) {
        n.e(dVar, "<this>");
        return dVar instanceof a4.a ? dVar : new a4.a(dVar);
    }

    public static d e(Object obj, u3.l lVar) {
        n.e(lVar, "nextFunction");
        return obj == null ? a4.b.f55a : new c(new b(obj), lVar);
    }
}
