package g3;

import d0.f;
import i0.k;
import i3.x;
import m.m;
import u3.p;
import u3.q;
import v.l;
import v.v;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2294a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static q f2295b = f.b(453742250, false, C0042a.f2299m);

    /* renamed from: c, reason: collision with root package name */
    public static p f2296c = f.b(1693496857, false, b.f2300m);

    /* renamed from: d, reason: collision with root package name */
    public static p f2297d = f.b(811840967, false, c.f2301m);

    /* renamed from: e, reason: collision with root package name */
    public static p f2298e = f.b(494849050, false, d.f2302m);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: g3.a$a, reason: collision with other inner class name */
    static final class C0042a implements q {

        /* renamed from: m, reason: collision with root package name */
        public static final C0042a f2299m = new C0042a();

        C0042a() {
        }

        public final void c(m mVar, l lVar, int i5) {
            n.e(mVar, "innerPadding");
            if ((i5 & 6) == 0) {
                i5 |= lVar.L(mVar) ? 4 : 2;
            }
            if ((i5 & 19) == 18 && lVar.C()) {
                lVar.f();
                return;
            }
            if (v.L()) {
                v.U(453742250, i5, -1, "com.example.sample.ComposableSingletons$MainActivityKt.lambda-1.<anonymous> (MainActivity.kt:22)");
            }
            g3.c.b("Android", androidx.compose.foundation.layout.b.d(k.f2749a, mVar), lVar, 6, 0);
            if (v.L()) {
                v.T();
            }
        }

        @Override // u3.q
        public /* bridge */ /* synthetic */ Object e(Object obj, Object obj2, Object obj3) {
            c((m) obj, (l) obj2, ((Number) obj3).intValue());
            return x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b implements p {

        /* renamed from: m, reason: collision with root package name */
        public static final b f2300m = new b();

        b() {
        }

        public final void c(l lVar, int i5) {
            if ((i5 & 3) == 2 && lVar.C()) {
                lVar.f();
                return;
            }
            if (v.L()) {
                v.U(1693496857, i5, -1, "com.example.sample.ComposableSingletons$MainActivityKt.lambda-2.<anonymous> (MainActivity.kt:21)");
            }
            s.p.a(androidx.compose.foundation.layout.d.b(k.f2749a, 0.0f, 1, null), null, null, null, null, 0, 0L, 0L, null, a.f2294a.a(), lVar, 805306374, 510);
            if (v.L()) {
                v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((l) obj, ((Number) obj2).intValue());
            return x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c implements p {

        /* renamed from: m, reason: collision with root package name */
        public static final c f2301m = new c();

        c() {
        }

        public final void c(l lVar, int i5) {
            if ((i5 & 3) == 2 && lVar.C()) {
                lVar.f();
                return;
            }
            if (v.L()) {
                v.U(811840967, i5, -1, "com.example.sample.ComposableSingletons$MainActivityKt.lambda-3.<anonymous> (MainActivity.kt:20)");
            }
            h3.c.b(false, false, a.f2294a.b(), lVar, 384, 3);
            if (v.L()) {
                v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((l) obj, ((Number) obj2).intValue());
            return x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d implements p {

        /* renamed from: m, reason: collision with root package name */
        public static final d f2302m = new d();

        d() {
        }

        public final void c(l lVar, int i5) {
            if ((i5 & 3) == 2 && lVar.C()) {
                lVar.f();
                return;
            }
            if (v.L()) {
                v.U(494849050, i5, -1, "com.example.sample.ComposableSingletons$MainActivityKt.lambda-4.<anonymous> (MainActivity.kt:44)");
            }
            g3.c.b("Android", null, lVar, 6, 2);
            if (v.L()) {
                v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((l) obj, ((Number) obj2).intValue());
            return x.f2830a;
        }
    }

    public final q a() {
        return f2295b;
    }

    public final p b() {
        return f2296c;
    }

    public final p c() {
        return f2297d;
    }
}
