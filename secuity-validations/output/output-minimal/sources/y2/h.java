package y2;

import f4.f0;
import f4.h0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import y2.i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final f4.s f6177a;

    /* renamed from: b, reason: collision with root package name */
    private final f0 f6178b;

    /* renamed from: c, reason: collision with root package name */
    private final f4.s f6179c;

    /* renamed from: d, reason: collision with root package name */
    private final f0 f6180d;

    /* renamed from: e, reason: collision with root package name */
    private final j3.j f6181e;

    /* renamed from: f, reason: collision with root package name */
    private final j3.j f6182f;

    /* renamed from: g, reason: collision with root package name */
    private int f6183g;

    /* renamed from: h, reason: collision with root package name */
    private g f6184h;

    /* renamed from: i, reason: collision with root package name */
    private final Set f6185i;

    /* renamed from: j, reason: collision with root package name */
    private final Set f6186j;

    /* renamed from: k, reason: collision with root package name */
    private final Set f6187k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f6188l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f6189m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f6190n;

    public h() {
        f4.s sVarA = h0.a(i.b.f6192b);
        this.f6177a = sVarA;
        this.f6178b = f4.e.a(sVarA);
        f4.s sVarA2 = h0.a(new f());
        this.f6179c = sVarA2;
        this.f6180d = f4.e.a(sVarA2);
        this.f6181e = new j3.j();
        this.f6182f = new j3.j();
        this.f6185i = new LinkedHashSet();
        this.f6186j = new LinkedHashSet();
        this.f6187k = new LinkedHashSet();
    }

    private final e f(int i5) {
        if (i5 == -1) {
            Iterator<E> it = this.f6181e.iterator();
            if (it.hasNext()) {
                e.b.a(it.next());
                throw null;
            }
            e.b.a(null);
            Iterator<E> it2 = this.f6182f.iterator();
            if (it2.hasNext()) {
                e.b.a(it2.next());
                throw null;
            }
            e.b.a(null);
            return null;
        }
        if (i5 == 0) {
            Iterator<E> it3 = this.f6181e.iterator();
            if (it3.hasNext()) {
                e.b.a(it3.next());
                throw null;
            }
            e.b.a(null);
            Iterator<E> it4 = this.f6182f.iterator();
            if (it4.hasNext()) {
                e.b.a(it4.next());
                throw null;
            }
            e.b.a(null);
            return null;
        }
        if (i5 != 1) {
            throw new IllegalStateException(("Unsupported direction: '" + i5 + "'.").toString());
        }
        Iterator<E> it5 = this.f6181e.iterator();
        if (it5.hasNext()) {
            e.b.a(it5.next());
            throw null;
        }
        e.b.a(null);
        Iterator<E> it6 = this.f6182f.iterator();
        if (it6.hasNext()) {
            e.b.a(it6.next());
            throw null;
        }
        e.b.a(null);
        return null;
    }

    public final void a(c cVar, g gVar, int i5) {
        v3.n.e(cVar, "dispatcher");
        v3.n.e(gVar, "input");
        if (gVar.h() == null) {
            (i5 != 0 ? i5 != 1 ? this.f6185i : this.f6186j : this.f6187k).add(gVar);
            gVar.l(cVar);
            gVar.e(cVar);
            gVar.g((f) this.f6180d.getValue());
            gVar.f(i5 != 0 ? i5 != 1 ? this.f6190n : this.f6188l : this.f6189m);
            return;
        }
        throw new IllegalArgumentException(("Input '" + gVar + "' is already added to dispatcher " + gVar.h() + '.').toString());
    }

    public final void b(g gVar, int i5) {
        v3.n.e(gVar, "input");
        if (v3.n.a(gVar, this.f6184h) && i5 == this.f6183g) {
            f(i5);
            this.f6183g = 0;
            this.f6184h = null;
            this.f6177a.setValue(i.b.f6192b);
        }
    }

    public final void c(g gVar, int i5, p pVar) {
        v3.n.e(gVar, "input");
        if (v3.n.a(gVar, this.f6184h) && i5 == this.f6183g) {
            f(i5);
            this.f6183g = 0;
            this.f6184h = null;
            if (i5 == -1 && pVar != null) {
                pVar.a();
            }
            this.f6177a.setValue(i.b.f6192b);
        }
    }

    public final void d(g gVar, int i5, b bVar) {
        v3.n.e(gVar, "input");
        v3.n.e(bVar, "event");
        if (v3.n.a(gVar, this.f6184h) && i5 == this.f6183g) {
            f(i5);
            this.f6177a.setValue(new i.c(bVar, i5));
        }
    }

    public final void e(g gVar, int i5, b bVar) {
        v3.n.e(gVar, "input");
        if (this.f6183g != 0) {
            return;
        }
        f(i5);
        this.f6183g = i5;
        this.f6184h = gVar;
        if (bVar != null) {
            this.f6177a.setValue(new i.c(bVar, i5));
        }
    }
}
