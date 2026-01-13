package y2;

import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: i, reason: collision with root package name */
    public static final a f6164i = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private c f6165a;

    /* renamed from: b, reason: collision with root package name */
    private final p f6166b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6167c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f6168d;

    /* renamed from: e, reason: collision with root package name */
    private final h f6169e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f6170f;

    /* renamed from: g, reason: collision with root package name */
    private final Set f6171g;

    /* renamed from: h, reason: collision with root package name */
    private final Set f6172h;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    private c(c cVar, p pVar) {
        h hVar;
        this.f6165a = cVar;
        this.f6166b = pVar;
        this.f6168d = true;
        this.f6169e = (cVar == null || (hVar = cVar.f6169e) == null) ? new h() : hVar;
        this.f6170f = new LinkedHashSet();
        this.f6171g = new LinkedHashSet();
        this.f6172h = new LinkedHashSet();
        c cVar2 = this.f6165a;
        if (cVar2 != null) {
            cVar2.f6170f.add(this);
        }
    }

    private final void c() {
        if (h()) {
            throw new IllegalStateException("This NavigationEventDispatcher has already been disposed and cannot be used.");
        }
    }

    private final boolean h() {
        c cVar = this.f6165a;
        if (cVar == null || !cVar.h()) {
            return this.f6167c;
        }
        return true;
    }

    public final void a(g gVar) {
        v3.n.e(gVar, "input");
        c();
        if (this.f6172h.add(gVar)) {
            this.f6169e.a(this, gVar, -1);
        }
    }

    public final void b(g gVar, int i5) {
        v3.n.e(gVar, "input");
        c();
        if (i5 == 1 || i5 == 0) {
            if (this.f6172h.add(gVar)) {
                this.f6169e.a(this, gVar, i5);
            }
        } else {
            throw new IllegalArgumentException(("Unsupported priority value: " + i5).toString());
        }
    }

    public final void d(g gVar, int i5) {
        v3.n.e(gVar, "input");
        c();
        if (i()) {
            this.f6169e.b(gVar, i5);
        }
    }

    public final void e(g gVar, int i5) {
        v3.n.e(gVar, "input");
        c();
        if (i()) {
            this.f6169e.c(gVar, i5, this.f6166b);
        }
    }

    public final void f(g gVar, int i5, b bVar) {
        v3.n.e(gVar, "input");
        v3.n.e(bVar, "event");
        c();
        if (i()) {
            this.f6169e.d(gVar, i5, bVar);
        }
    }

    public final void g(g gVar, int i5, b bVar) {
        v3.n.e(gVar, "input");
        c();
        if (i()) {
            this.f6169e.e(gVar, i5, bVar);
        }
    }

    public final boolean i() {
        c cVar = this.f6165a;
        if (cVar == null || cVar.i()) {
            return this.f6168d;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(p pVar) {
        this(null, pVar);
        v3.n.e(pVar, "onBackCompletedFallback");
    }
}
