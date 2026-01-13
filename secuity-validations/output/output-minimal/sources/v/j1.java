package v;

import i3.p;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f5336a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private List f5337b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private List f5338c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private boolean f5339d = true;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ c4.k f5341n;

        a(c4.k kVar) {
            this.f5341n = kVar;
        }

        public final void c(Throwable th) {
            Object obj = j1.this.f5336a;
            j1 j1Var = j1.this;
            c4.k kVar = this.f5341n;
            synchronized (obj) {
                j1Var.f5337b.remove(kVar);
                i3.x xVar = i3.x.f2830a;
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((Throwable) obj);
            return i3.x.f2830a;
        }
    }

    public final Object c(m3.d dVar) {
        if (e()) {
            return i3.x.f2830a;
        }
        c4.l lVar = new c4.l(n3.b.c(dVar), 1);
        lVar.B();
        synchronized (this.f5336a) {
            this.f5337b.add(lVar);
        }
        lVar.G(new a(lVar));
        Object objT = lVar.t();
        if (objT == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objT == n3.b.e() ? objT : i3.x.f2830a;
    }

    public final void d() {
        synchronized (this.f5336a) {
            this.f5339d = false;
            i3.x xVar = i3.x.f2830a;
        }
    }

    public final boolean e() {
        boolean z4;
        synchronized (this.f5336a) {
            z4 = this.f5339d;
        }
        return z4;
    }

    public final void f() {
        synchronized (this.f5336a) {
            try {
                if (e()) {
                    return;
                }
                List list = this.f5337b;
                this.f5337b = this.f5338c;
                this.f5338c = list;
                this.f5339d = true;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    m3.d dVar = (m3.d) list.get(i5);
                    p.a aVar = i3.p.f2818m;
                    dVar.v(i3.p.a(i3.x.f2830a));
                }
                list.clear();
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
