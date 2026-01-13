package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.lifecycle.k;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class l3 implements v.w, androidx.lifecycle.m {

    /* renamed from: m, reason: collision with root package name */
    private final AndroidComposeView f690m;

    /* renamed from: n, reason: collision with root package name */
    private final v.w f691n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f692o;

    /* renamed from: p, reason: collision with root package name */
    private androidx.lifecycle.k f693p;

    /* renamed from: q, reason: collision with root package name */
    private u3.p f694q = n1.f741a.a();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f696o;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: androidx.compose.ui.platform.l3$a$a, reason: collision with other inner class name */
        static final class C0011a extends v3.o implements u3.p {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ l3 f697n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ u3.p f698o;

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: androidx.compose.ui.platform.l3$a$a$a, reason: collision with other inner class name */
            static final class C0012a extends o3.l implements u3.p {

                /* renamed from: q, reason: collision with root package name */
                int f699q;

                /* renamed from: r, reason: collision with root package name */
                final /* synthetic */ l3 f700r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0012a(l3 l3Var, m3.d dVar) {
                    super(2, dVar);
                    this.f700r = l3Var;
                }

                @Override // o3.a
                public final m3.d o(Object obj, m3.d dVar) {
                    return new C0012a(this.f700r, dVar);
                }

                @Override // o3.a
                public final Object r(Object obj) {
                    Object objE = n3.b.e();
                    int i5 = this.f699q;
                    if (i5 == 0) {
                        i3.q.b(obj);
                        AndroidComposeView androidComposeViewK = this.f700r.K();
                        this.f699q = 1;
                        if (androidComposeViewK.j0(this) == objE) {
                            return objE;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i3.q.b(obj);
                    }
                    return i3.x.f2830a;
                }

                @Override // u3.p
                /* renamed from: u, reason: merged with bridge method [inline-methods] */
                public final Object f(c4.g0 g0Var, m3.d dVar) {
                    return ((C0012a) o(g0Var, dVar)).r(i3.x.f2830a);
                }
            }

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: androidx.compose.ui.platform.l3$a$a$b */
            static final class b extends o3.l implements u3.p {

                /* renamed from: q, reason: collision with root package name */
                int f701q;

                /* renamed from: r, reason: collision with root package name */
                final /* synthetic */ l3 f702r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(l3 l3Var, m3.d dVar) {
                    super(2, dVar);
                    this.f702r = l3Var;
                }

                @Override // o3.a
                public final m3.d o(Object obj, m3.d dVar) {
                    return new b(this.f702r, dVar);
                }

                @Override // o3.a
                public final Object r(Object obj) {
                    Object objE = n3.b.e();
                    int i5 = this.f701q;
                    if (i5 == 0) {
                        i3.q.b(obj);
                        AndroidComposeView androidComposeViewK = this.f702r.K();
                        this.f701q = 1;
                        if (androidComposeViewK.k0(this) == objE) {
                            return objE;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i3.q.b(obj);
                    }
                    return i3.x.f2830a;
                }

                @Override // u3.p
                /* renamed from: u, reason: merged with bridge method [inline-methods] */
                public final Object f(c4.g0 g0Var, m3.d dVar) {
                    return ((b) o(g0Var, dVar)).r(i3.x.f2830a);
                }
            }

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: androidx.compose.ui.platform.l3$a$a$c */
            static final class c extends v3.o implements u3.p {

                /* renamed from: n, reason: collision with root package name */
                final /* synthetic */ l3 f703n;

                /* renamed from: o, reason: collision with root package name */
                final /* synthetic */ u3.p f704o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(l3 l3Var, u3.p pVar) {
                    super(2);
                    this.f703n = l3Var;
                    this.f704o = pVar;
                }

                public final void c(v.l lVar, int i5) {
                    if (!lVar.i((i5 & 3) != 2, i5 & 1)) {
                        lVar.f();
                        return;
                    }
                    if (v.v.L()) {
                        v.v.U(-280240369, i5, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous>.<anonymous> (Wrapper.android.kt:139)");
                    }
                    n0.a(this.f703n.K(), this.f704o, lVar, 0);
                    if (v.v.L()) {
                        v.v.T();
                    }
                }

                @Override // u3.p
                public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                    c((v.l) obj, ((Number) obj2).intValue());
                    return i3.x.f2830a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0011a(l3 l3Var, u3.p pVar) {
                super(2);
                this.f697n = l3Var;
                this.f698o = pVar;
            }

            public final void c(v.l lVar, int i5) {
                if (!lVar.i((i5 & 3) != 2, i5 & 1)) {
                    lVar.f();
                    return;
                }
                if (v.v.L()) {
                    v.v.U(1330788943, i5, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:123)");
                }
                Object tag = this.f697n.K().getTag(i0.n.K);
                Set set = v3.d0.i(tag) ? (Set) tag : null;
                if (set == null) {
                    Object parent = this.f697n.K().getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    Object tag2 = view != null ? view.getTag(i0.n.K) : null;
                    set = v3.d0.i(tag2) ? (Set) tag2 : null;
                }
                if (set != null) {
                    set.add(lVar.n());
                    lVar.a();
                }
                AndroidComposeView androidComposeViewK = this.f697n.K();
                boolean zO = lVar.o(this.f697n);
                l3 l3Var = this.f697n;
                Object objJ = lVar.j();
                if (zO || objJ == v.l.f5366a.a()) {
                    objJ = new C0012a(l3Var, null);
                    lVar.A(objJ);
                }
                v.z0.b(androidComposeViewK, (u3.p) objJ, lVar, 0);
                AndroidComposeView androidComposeViewK2 = this.f697n.K();
                boolean zO2 = lVar.o(this.f697n);
                l3 l3Var2 = this.f697n;
                Object objJ2 = lVar.j();
                if (zO2 || objJ2 == v.l.f5366a.a()) {
                    objJ2 = new b(l3Var2, null);
                    lVar.A(objJ2);
                }
                v.z0.b(androidComposeViewK2, (u3.p) objJ2, lVar, 0);
                v.h0.c(h0.o.c().d(set), d0.f.d(-280240369, true, new c(this.f697n, this.f698o), lVar, 54), lVar, v.t2.f5476i | 48);
                if (v.v.L()) {
                    v.v.T();
                }
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                c((v.l) obj, ((Number) obj2).intValue());
                return i3.x.f2830a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(u3.p pVar) {
            super(1);
            this.f696o = pVar;
        }

        public final void c(AndroidComposeView.b bVar) {
            if (l3.this.f692o) {
                return;
            }
            androidx.lifecycle.k kVarF = bVar.a().f();
            l3.this.f694q = this.f696o;
            if (l3.this.f693p == null) {
                l3.this.f693p = kVarF;
                kVarF.a(l3.this);
            } else if (kVarF.b().b(k.b.f1123o)) {
                l3.this.J().j(d0.f.b(1330788943, true, new C0011a(l3.this, this.f696o)));
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((AndroidComposeView.b) obj);
            return i3.x.f2830a;
        }
    }

    public l3(AndroidComposeView androidComposeView, v.w wVar) {
        this.f690m = androidComposeView;
        this.f691n = wVar;
    }

    public final v.w J() {
        return this.f691n;
    }

    public final AndroidComposeView K() {
        return this.f690m;
    }

    @Override // v.w
    public void a() {
        if (!this.f692o) {
            this.f692o = true;
            this.f690m.getView().setTag(i0.n.L, null);
            androidx.lifecycle.k kVar = this.f693p;
            if (kVar != null) {
                kVar.c(this);
            }
        }
        this.f691n.a();
    }

    @Override // v.w
    public void j(u3.p pVar) {
        this.f690m.setOnViewTreeOwnersAvailable(new a(pVar));
    }

    @Override // androidx.lifecycle.m
    public void n(androidx.lifecycle.o oVar, k.a aVar) {
        if (aVar == k.a.ON_DESTROY) {
            a();
        } else {
            if (aVar != k.a.ON_CREATE || this.f692o) {
                return;
            }
            j(this.f694q);
        }
    }
}
