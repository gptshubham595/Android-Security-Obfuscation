package d1;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static final a f1616a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static final u3.l f1617b = b.f1619n;

    /* renamed from: c, reason: collision with root package name */
    private static final u3.l f1618c = c.f1620n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements c1.j {
        a() {
        }

        @Override // c1.j
        public Object d(c1.c cVar) {
            return cVar.a().a();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final b f1619n = new b();

        b() {
            super(1);
        }

        public final void c(d1.c cVar) {
            cVar.y1();
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((d1.c) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final c f1620n = new c();

        c() {
            super(1);
        }

        public final void c(d1.c cVar) {
            cVar.B1();
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((d1.c) obj);
            return i3.x.f2830a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(d1.c cVar) {
        k.c cVarO = k.j(cVar).r0().o();
        v3.n.c(cVarO, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return ((y1) cVarO).w1();
    }
}
