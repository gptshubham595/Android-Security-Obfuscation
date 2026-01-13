package d1;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class z0 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ x.c f1884n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x.c cVar) {
            super(1);
            this.f1884n = cVar;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(k.b bVar) {
            this.f1884n.b(bVar);
            return Boolean.TRUE;
        }
    }

    public static final int c(k.b bVar, k.b bVar2) {
        if (v3.n.a(bVar, bVar2)) {
            return 2;
        }
        return i0.c.a(bVar, bVar2) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x.c d(i0.k kVar, x.c cVar, x.c cVar2) {
        cVar2.b(kVar);
        a aVar = null;
        while (cVar2.k() != 0) {
            i0.k kVar2 = (i0.k) cVar2.p(cVar2.k() - 1);
            if (kVar2 instanceof i0.f) {
                i0.f fVar = (i0.f) kVar2;
                cVar2.b(fVar.f());
                cVar2.b(fVar.g());
            } else if (kVar2 instanceof k.b) {
                cVar.b(kVar2);
            } else {
                if (aVar == null) {
                    aVar = new a(cVar);
                }
                kVar2.a(aVar);
                aVar = aVar;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(u0 u0Var, k.c cVar) {
        v3.n.c(cVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        u0Var.g(cVar);
    }
}
