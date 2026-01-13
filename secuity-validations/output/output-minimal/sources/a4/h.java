package a4;

import java.util.Iterator;
import u3.p;
import v3.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f65a;

        public a(p pVar) {
            this.f65a = pVar;
        }

        @Override // a4.d
        public Iterator iterator() {
            return h.a(this.f65a);
        }
    }

    public static Iterator a(p pVar) {
        n.e(pVar, "block");
        e eVar = new e();
        eVar.i(n3.b.a(pVar, eVar, eVar));
        return eVar;
    }

    public static d b(p pVar) {
        n.e(pVar, "block");
        return new a(pVar);
    }
}
