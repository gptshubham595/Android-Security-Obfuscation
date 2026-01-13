package m;

import android.view.View;
import android.view.WindowInsets;
import androidx.compose.ui.platform.n0;
import java.util.WeakHashMap;
import k2.c0;
import v.v;
import v.v0;
import v.w0;
import v.z0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r {
    private static boolean A;

    /* renamed from: x, reason: collision with root package name */
    public static final a f3491x = new a(null);

    /* renamed from: y, reason: collision with root package name */
    public static final int f3492y = 8;

    /* renamed from: z, reason: collision with root package name */
    private static final WeakHashMap f3493z = new WeakHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final m.a f3494a;

    /* renamed from: b, reason: collision with root package name */
    private final m.a f3495b;

    /* renamed from: c, reason: collision with root package name */
    private final m.a f3496c;

    /* renamed from: d, reason: collision with root package name */
    private final m.a f3497d;

    /* renamed from: e, reason: collision with root package name */
    private final m.a f3498e;

    /* renamed from: f, reason: collision with root package name */
    private final m.a f3499f;

    /* renamed from: g, reason: collision with root package name */
    private final m.a f3500g;

    /* renamed from: h, reason: collision with root package name */
    private final m.a f3501h;

    /* renamed from: i, reason: collision with root package name */
    private final m.a f3502i;

    /* renamed from: j, reason: collision with root package name */
    private final p f3503j;

    /* renamed from: k, reason: collision with root package name */
    private final q f3504k;

    /* renamed from: l, reason: collision with root package name */
    private final q f3505l;

    /* renamed from: m, reason: collision with root package name */
    private final q f3506m;

    /* renamed from: n, reason: collision with root package name */
    private final p f3507n;

    /* renamed from: o, reason: collision with root package name */
    private final p f3508o;

    /* renamed from: p, reason: collision with root package name */
    private final p f3509p;

    /* renamed from: q, reason: collision with root package name */
    private final p f3510q;

    /* renamed from: r, reason: collision with root package name */
    private final p f3511r;

    /* renamed from: s, reason: collision with root package name */
    private final p f3512s;

    /* renamed from: t, reason: collision with root package name */
    private final p f3513t;

    /* renamed from: u, reason: collision with root package name */
    private final boolean f3514u;

    /* renamed from: v, reason: collision with root package name */
    private int f3515v;

    /* renamed from: w, reason: collision with root package name */
    private final j f3516w;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: m.r$a$a, reason: collision with other inner class name */
        static final class C0066a extends v3.o implements u3.l {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ r f3517n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ View f3518o;

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: m.r$a$a$a, reason: collision with other inner class name */
            public static final class C0067a implements v0 {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ r f3519a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f3520b;

                public C0067a(r rVar, View view) {
                    this.f3519a = rVar;
                    this.f3520b = view;
                }

                @Override // v.v0
                public void a() {
                    this.f3519a.b(this.f3520b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0066a(r rVar, View view) {
                super(1);
                this.f3517n = rVar;
                this.f3518o = view;
            }

            @Override // u3.l
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final v0 i(w0 w0Var) {
                this.f3517n.e(this.f3518o);
                return new C0067a(this.f3517n, this.f3518o);
            }
        }

        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private final r d(View view) {
            r rVar;
            synchronized (r.f3493z) {
                try {
                    WeakHashMap weakHashMap = r.f3493z;
                    Object obj = weakHashMap.get(view);
                    Object obj2 = obj;
                    if (obj == null) {
                        r rVar2 = new r(null, view, false ? 1 : 0);
                        weakHashMap.put(view, rVar2);
                        obj2 = rVar2;
                    }
                    rVar = (r) obj2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return rVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final m.a e(c0 c0Var, int i5, String str) {
            m.a aVar = new m.a(i5, str);
            if (c0Var != null) {
                aVar.h(c0Var, i5);
            }
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final p f(c0 c0Var, int i5, String str) {
            e2.e eVarG;
            if (c0Var == null || (eVarG = c0Var.g(i5)) == null) {
                eVarG = e2.e.f1916e;
            }
            return u.a(eVarG, str);
        }

        public final r c(v.l lVar, int i5) {
            if (v.L()) {
                v.U(-1366542614, i5, -1, "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:626)");
            }
            View view = (View) lVar.q(n0.h());
            r rVarD = d(view);
            boolean zO = lVar.o(rVarD) | lVar.o(view);
            Object objJ = lVar.j();
            if (zO || objJ == v.l.f5366a.a()) {
                objJ = new C0066a(rVarD, view);
                lVar.A(objJ);
            }
            z0.a(rVarD, (u3.l) objJ, lVar, 0);
            if (v.L()) {
                v.T();
            }
            return rVarD;
        }

        private a() {
        }
    }

    public /* synthetic */ r(c0 c0Var, View view, v3.h hVar) {
        this(c0Var, view);
    }

    public static /* synthetic */ void g(r rVar, c0 c0Var, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        rVar.f(c0Var, i5);
    }

    public final void b(View view) {
        int i5 = this.f3515v - 1;
        this.f3515v = i5;
        if (i5 == 0) {
            k2.k.q(view, null);
            k2.k.r(view, null);
            view.removeOnAttachStateChangeListener(this.f3516w);
        }
    }

    public final boolean c() {
        return this.f3514u;
    }

    public final m.a d() {
        return this.f3500g;
    }

    public final void e(View view) {
        if (this.f3515v == 0) {
            k2.k.q(view, this.f3516w);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.f3516w);
            k2.k.r(view, this.f3516w);
        }
        this.f3515v++;
    }

    public final void f(c0 c0Var, int i5) {
        if (A) {
            WindowInsets windowInsetsP = c0Var.p();
            v3.n.b(windowInsetsP);
            c0Var = c0.q(windowInsetsP);
        }
        this.f3494a.h(c0Var, i5);
        this.f3496c.h(c0Var, i5);
        this.f3495b.h(c0Var, i5);
        this.f3498e.h(c0Var, i5);
        this.f3499f.h(c0Var, i5);
        this.f3500g.h(c0Var, i5);
        this.f3501h.h(c0Var, i5);
        this.f3502i.h(c0Var, i5);
        this.f3497d.h(c0Var, i5);
        if (i5 == 0) {
            this.f3507n.f(u.c(c0Var.g(c0.p.a())));
            this.f3508o.f(u.c(c0Var.g(c0.p.f())));
            this.f3509p.f(u.c(c0Var.g(c0.p.g())));
            this.f3510q.f(u.c(c0Var.g(c0.p.h())));
            this.f3511r.f(u.c(c0Var.g(c0.p.j())));
            k2.c cVarE = c0Var.e();
            if (cVarE != null) {
                this.f3503j.f(u.c(cVarE.f()));
            }
        }
        f0.l.f2063e.m();
    }

    public final void h(c0 c0Var) {
        this.f3513t.f(u.c(c0Var.f(c0.p.c())));
    }

    public final void i(c0 c0Var) {
        this.f3512s.f(u.c(c0Var.f(c0.p.c())));
    }

    private r(c0 c0Var, View view) {
        k2.c cVarE;
        e2.e eVarF;
        a aVar = f3491x;
        this.f3494a = aVar.e(c0Var, c0.p.a(), "captionBar");
        m.a aVarE = aVar.e(c0Var, c0.p.b(), "displayCutout");
        this.f3495b = aVarE;
        m.a aVarE2 = aVar.e(c0Var, c0.p.c(), "ime");
        this.f3496c = aVarE2;
        m.a aVarE3 = aVar.e(c0Var, c0.p.e(), "mandatorySystemGestures");
        this.f3497d = aVarE3;
        this.f3498e = aVar.e(c0Var, c0.p.f(), "navigationBars");
        this.f3499f = aVar.e(c0Var, c0.p.g(), "statusBars");
        m.a aVarE4 = aVar.e(c0Var, c0.p.h(), "systemBars");
        this.f3500g = aVarE4;
        m.a aVarE5 = aVar.e(c0Var, c0.p.i(), "systemGestures");
        this.f3501h = aVarE5;
        m.a aVarE6 = aVar.e(c0Var, c0.p.j(), "tappableElement");
        this.f3502i = aVarE6;
        p pVarA = u.a((c0Var == null || (cVarE = c0Var.e()) == null || (eVarF = cVarE.f()) == null) ? e2.e.f1916e : eVarF, "waterfall");
        this.f3503j = pVarA;
        q qVarD = s.d(s.d(aVarE4, aVarE2), aVarE);
        this.f3504k = qVarD;
        q qVarD2 = s.d(s.d(s.d(aVarE6, aVarE3), aVarE5), pVarA);
        this.f3505l = qVarD2;
        this.f3506m = s.d(qVarD, qVarD2);
        this.f3507n = aVar.f(c0Var, c0.p.a(), "captionBarIgnoringVisibility");
        this.f3508o = aVar.f(c0Var, c0.p.f(), "navigationBarsIgnoringVisibility");
        this.f3509p = aVar.f(c0Var, c0.p.g(), "statusBarsIgnoringVisibility");
        this.f3510q = aVar.f(c0Var, c0.p.h(), "systemBarsIgnoringVisibility");
        this.f3511r = aVar.f(c0Var, c0.p.j(), "tappableElementIgnoringVisibility");
        this.f3512s = aVar.f(c0Var, c0.p.c(), "imeAnimationTarget");
        this.f3513t = aVar.f(c0Var, c0.p.c(), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(i0.n.I) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f3514u = bool != null ? bool.booleanValue() : true;
        this.f3516w = new j(this);
    }
}
